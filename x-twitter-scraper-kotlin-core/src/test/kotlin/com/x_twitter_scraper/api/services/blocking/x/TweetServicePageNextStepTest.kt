// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.services.blocking.x

import com.github.tomakehurst.wiremock.client.WireMock.get
import com.github.tomakehurst.wiremock.client.WireMock.okJson
import com.github.tomakehurst.wiremock.client.WireMock.stubFor
import com.github.tomakehurst.wiremock.client.WireMock.urlPathEqualTo
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import com.x_twitter_scraper.api.client.XTwitterScraperClient
import com.x_twitter_scraper.api.client.XTwitterScraperClientAsync
import com.x_twitter_scraper.api.client.okhttp.XTwitterScraperOkHttpClient
import com.x_twitter_scraper.api.client.okhttp.XTwitterScraperOkHttpClientAsync
import kotlinx.coroutines.runBlocking
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.parallel.ResourceLock

@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class TweetServicePageNextStepTest {

    private lateinit var client: XTwitterScraperClient
    private lateinit var asyncClient: XTwitterScraperClientAsync

    @BeforeEach
    fun beforeEach(wmRuntimeInfo: WireMockRuntimeInfo) {
        client =
            XTwitterScraperOkHttpClient.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .apiKey("My API Key")
                .responseValidation(true)
                .build()
        asyncClient =
            XTwitterScraperOkHttpClientAsync.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .apiKey("My API Key")
                .responseValidation(true)
                .build()
    }

    @Test
    fun getQuotesReadsTheNextStepOfAPageWithMore() {
        stubFor(get(urlPathEqualTo(PATH)).willReturn(okJson(MORE)))

        val page = client.x().tweets().getQuotes(TWEET_ID)
        val asyncPage = runBlocking { asyncClient.x().tweets().getQuotes(TWEET_ID) }

        assertThat(page.nextStep()).isEqualTo(STEP)
        assertThat(asyncPage).isEqualTo(page)
    }

    @Test
    fun getQuotesReadsNoNextStepOnALastPage() {
        stubFor(get(urlPathEqualTo(PATH)).willReturn(okJson(LAST)))

        val page = client.x().tweets().getQuotes(TWEET_ID)
        val asyncPage = runBlocking { asyncClient.x().tweets().getQuotes(TWEET_ID) }

        assertThat(page.nextStep()).isNull()
        assertThat(asyncPage).isEqualTo(page)
    }

    companion object {

        private const val TWEET_ID = "1880000000000000000"

        private const val PATH = "/x/tweets/1880000000000000000/quotes"

        private const val STEP =
            "Send the same request again with cursor set to next_cursor to get the next page."

        private val MORE =
            """{"has_next_page":true,"next_cursor":"DAACCgACGRElMJcAAA","next_step":"$STEP","tweets":[]}"""

        private const val LAST = """{"has_next_page":false,"next_cursor":"","tweets":[]}"""
    }
}
