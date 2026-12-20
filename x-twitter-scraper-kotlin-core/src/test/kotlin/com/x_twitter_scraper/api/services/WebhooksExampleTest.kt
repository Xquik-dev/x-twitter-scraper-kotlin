// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.services

import com.github.tomakehurst.wiremock.client.WireMock.equalToJson
import com.github.tomakehurst.wiremock.client.WireMock.okJson
import com.github.tomakehurst.wiremock.client.WireMock.post
import com.github.tomakehurst.wiremock.client.WireMock.postRequestedFor
import com.github.tomakehurst.wiremock.client.WireMock.stubFor
import com.github.tomakehurst.wiremock.client.WireMock.urlPathEqualTo
import com.github.tomakehurst.wiremock.client.WireMock.verify
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import com.x_twitter_scraper.api.client.XTwitterScraperClient
import com.x_twitter_scraper.api.client.okhttp.XTwitterScraperOkHttpClient
import com.x_twitter_scraper.api.errors.XTwitterScraperInvalidDataException
import com.x_twitter_scraper.api.models.EventType
import com.x_twitter_scraper.api.models.webhooks.WebhookCreateTelegramLinkParams
import com.x_twitter_scraper.api.models.webhooks.WebhookReplayParams
import java.time.OffsetDateTime
import kotlin.test.assertFailsWith
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.parallel.ResourceLock

@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class WebhooksExampleTest {

    private val replayPath = "/webhooks/wh_123/replay"
    private val from = OffsetDateTime.parse("2026-12-10T09:00:00Z")
    private val to = OffsetDateTime.parse("2026-12-10T10:00:00Z")
    private lateinit var client: XTwitterScraperClient

    @BeforeEach
    fun beforeEach(wmRuntimeInfo: WireMockRuntimeInfo) {
        client =
            XTwitterScraperOkHttpClient.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .apiKey("My API Key")
                .bearerToken("My Bearer Token")
                .responseValidation(true)
                .build()
    }

    @Test
    suspend fun createTelegramLink() {
        stubFor(
            post(urlPathEqualTo("/webhooks/telegram"))
                .willReturn(
                    okJson(ExampleResponses.read("examples/webhooks/createTelegramLink.json"))
                )
        )
        val params = WebhookCreateTelegramLinkParams.builder().build()

        val responses =
            listOf(
                client.webhooks().createTelegramLink(params),
                client.async().webhooks().createTelegramLink(params),
            )

        verify(
            2,
            postRequestedFor(urlPathEqualTo("/webhooks/telegram"))
                .withRequestBody(equalToJson("{}")),
        )
        responses.forEach { response ->
            assertThat(response.expiresAt())
                .isEqualTo(OffsetDateTime.parse("2025-01-15T12:15:00.000Z"))
            assertThat(response.url())
                .isEqualTo("https://t.me/XquikBot?start=Q2hhdExpbmtDb2RlRXhhbXBsZTAx")
        }
    }

    @Test
    suspend fun replaySendsTheWindowStatusAndEventTypes() {
        stubFor(
            post(urlPathEqualTo(replayPath))
                .willReturn(okJson(ExampleResponses.read("examples/webhooks/replay.json")))
        )
        val params =
            WebhookReplayParams.builder()
                .from(from)
                .to(to)
                .status(WebhookReplayParams.Status.EXHAUSTED)
                .addEventType(EventType.TWEET_NEW)
                .addEventType(EventType.POST_REPLY_NEW)
                .build()
        val paramsWithId = params.toBuilder().id("wh_123").build()

        val responses =
            listOf(
                client.webhooks().replay("wh_123", params),
                client.async().webhooks().replay(paramsWithId),
                client.webhooks().withRawResponse().replay(paramsWithId).use {
                    assertThat(it.statusCode()).isEqualTo(200)
                    it.parse()
                },
                client.async().webhooks().withRawResponse().replay("wh_123", params).use {
                    assertThat(it.statusCode()).isEqualTo(200)
                    it.parse()
                },
            )

        verify(
            4,
            postRequestedFor(urlPathEqualTo(replayPath))
                .withRequestBody(
                    equalToJson(
                        """{
                            "from":"2026-12-10T09:00:00Z",
                            "to":"2026-12-10T10:00:00Z",
                            "status":"exhausted",
                            "eventTypes":["tweet.new","post.reply.new"]
                        }"""
                    )
                ),
        )
        responses.forEach { assertThat(it.queued()).isEqualTo(3L) }
    }

    @Test
    suspend fun replayOmitsTheEventFilterAndAcceptsZeroQueued() {
        stubFor(post(urlPathEqualTo(replayPath)).willReturn(okJson("""{"queued":0}""")))
        val params =
            WebhookReplayParams.builder()
                .from(from)
                .to(to)
                .status(WebhookReplayParams.Status.ALL)
                .build()

        val blocking =
            client.webhooks().withRawResponse().replay("wh_123", params).use { it.parse() }
        val async = client.async().webhooks().replay("wh_123", params)

        verify(
            2,
            postRequestedFor(urlPathEqualTo(replayPath))
                .withRequestBody(
                    equalToJson(
                        """{"from":"2026-12-10T09:00:00Z","to":"2026-12-10T10:00:00Z","status":"all"}"""
                    )
                ),
        )
        assertThat(blocking.queued()).isZero()
        assertThat(async.queued()).isZero()
    }

    @Test
    suspend fun replayRequiresTheWebhookId() {
        val status = WebhookReplayParams.Status.DELIVERED
        val params = WebhookReplayParams.builder().from(from).to(to).status(status).build()
        assertFailsWith<IllegalStateException> { client.webhooks().replay(params) }
        assertFailsWith<IllegalStateException> { client.async().webhooks().replay(params) }
    }

    @Test
    suspend fun replayRejectsAnInvalidQueuedCountWhenValidationIsEnabled() {
        val params =
            WebhookReplayParams.builder()
                .id("wh_123")
                .from(from)
                .to(to)
                .status(WebhookReplayParams.Status.DELIVERED)
                .build()

        stubFor(post(urlPathEqualTo(replayPath)).willReturn(okJson("""{"queued":-1}""")))
        assertFailsWith<XTwitterScraperInvalidDataException> { client.webhooks().replay(params) }

        stubFor(post(urlPathEqualTo(replayPath)).willReturn(okJson("{}")))
        assertFailsWith<XTwitterScraperInvalidDataException> {
            client.async().webhooks().withRawResponse().replay(params).use { it.parse() }
        }
    }
}
