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
import com.x_twitter_scraper.api.models.compose.ComposeCreateParams.Body
import com.x_twitter_scraper.api.models.compose.ComposeCreateResponse.ComposeWritingResult
import kotlin.test.assertFailsWith
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.parallel.ResourceLock

@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class ComposeExampleTest {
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
    suspend fun humanizeReturnsScoresForTheOriginalAndVerifiedDraft() {
        stubFor(
            post(urlPathEqualTo("/compose"))
                .willReturn(okJson(ExampleResponses.read("examples/compose/humanize.json")))
        )
        val request =
            Body.ComposeHumanizeRequest.builder()
                .draft("The query spent most of its time on a sort.")
                .tone("simple")
                .build()
        val responses =
            listOf(client.compose().create(request), client.async().compose().create(request))
        verify(
            2,
            postRequestedFor(urlPathEqualTo("/compose"))
                .withRequestBody(
                    equalToJson(
                        """{"step":"humanize","draft":"The query spent most of its time on a sort.","tone":"simple"}"""
                    )
                ),
        )
        responses.forEach { response ->
            val result = response.asWritingResult()
            assertThat(result.step()).isEqualTo(ComposeWritingResult.Step.HUMANIZE)
            assertThat(result.generated()).isTrue()
            assertThat(result.creditsCharged()).isEqualTo(1L)
            assertThat(result.before()?.humanScore()).isEqualTo(43.5)
            assertThat(result.before()?.detectorScores()?.roberta()).isEqualTo(40.0)
            val draft = result.drafts().single()
            assertThat(draft.text())
                .isEqualTo("The query took longer because it spent most of its time sorting rows.")
            assertThat(draft.humanScore()).isEqualTo(85.0)
            assertThat(draft.detectorScores().modernbert()).isEqualTo(87.0)
            assertThat(draft.voiceGate()._passed().asBoolean()).isTrue()
            assertThat(draft.voiceGate().score()).isEqualTo(0.9)
            assertThat(result.fallbackReason()).isNull()
        }
    }

    @Test
    suspend fun generationWithNoDraftsReturnsTheNextStepAndZeroCredits() {
        stubFor(
            post(urlPathEqualTo("/compose"))
                .willReturn(okJson(ExampleResponses.read("examples/compose/generate.json")))
        )
        val request =
            Body.ComposeGenerateRequest.builder().topic("Indexes").candidateCount(2L).build()
        val responses =
            listOf(
                client.compose().withRawResponse().create(request).use { it.parse() },
                client.async().compose().withRawResponse().create(request).use { it.parse() },
            )
        verify(
            2,
            postRequestedFor(urlPathEqualTo("/compose"))
                .withRequestBody(
                    equalToJson("""{"step":"generate","topic":"Indexes","candidateCount":2}""")
                ),
        )
        responses.forEach { response ->
            val result = response.asGenerationResult()
            assertThat(result.generated()).isFalse()
            assertThat(result.creditsCharged()).isZero()
            assertThat(result.drafts()).isEmpty()
            assertThat(result.fallbackReason()).isEqualTo("all_candidates_rejected")
            assertThat(result.nextStep()).isEqualTo("refine")
        }
    }

    @Test
    fun replyUsesTheTargetTextAndReadsTheFallbackWithoutANextStep() {
        stubFor(
            post(urlPathEqualTo("/compose"))
                .willReturn(
                    okJson(
                        """{"step":"reply","generated":false,"creditsCharged":0,"drafts":[],"fallbackReason":"inference_unavailable"}"""
                    )
                )
        )
        val request =
            Body.ComposeTargetTextRequest.builder()
                .step(Body.TargetStep.REPLY)
                .targetText("How do indexes work?")
                .build()
        val result = client.compose().create(request).asWritingResult()
        verify(
            postRequestedFor(urlPathEqualTo("/compose"))
                .withRequestBody(
                    equalToJson("""{"step":"reply","targetText":"How do indexes work?"}""")
                )
        )
        assertThat(result.fallbackReason())
            .isEqualTo(ComposeWritingResult.FallbackReason.INFERENCE_UNAVAILABLE)
        assertThat(result.before()).isNull()
        assertThat(result.drafts()).isEmpty()
    }

    @Test
    fun rejectsADraftThatFailedTheVoiceCheck() {
        val json =
            ExampleResponses.read("examples/compose/humanize.json")
                .replace("\"passed\": true", "\"passed\": false")
        stubFor(post(urlPathEqualTo("/compose")).willReturn(okJson(json)))
        val request = Body.ComposeHumanizeRequest.builder().draft("Read the query plan.").build()
        assertFailsWith<XTwitterScraperInvalidDataException> { client.compose().create(request) }
    }
}
