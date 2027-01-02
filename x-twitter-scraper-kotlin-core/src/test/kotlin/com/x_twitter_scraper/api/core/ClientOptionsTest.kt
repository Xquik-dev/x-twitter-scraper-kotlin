// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.core

import com.x_twitter_scraper.api.core.http.Headers
import com.x_twitter_scraper.api.core.http.HttpClient
import com.x_twitter_scraper.api.core.http.HttpMethod
import com.x_twitter_scraper.api.core.http.HttpRequest
import com.x_twitter_scraper.api.core.http.HttpResponse
import java.io.ByteArrayInputStream
import java.io.InputStream
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.mock
import org.mockito.kotlin.never
import org.mockito.kotlin.verify

@ExtendWith(MockitoExtension::class)
internal class ClientOptionsTest {

    private val httpClient = mock<HttpClient>()

    @Test
    fun putHeader_canOverwriteDefaultHeader() {
        val clientOptions =
            ClientOptions.builder()
                .httpClient(httpClient)
                .putHeader("User-Agent", "My User Agent")
                .apiKey("My API Key")
                .bearerToken("My Bearer Token")
                .build()

        assertThat(clientOptions.headers.values("User-Agent")).containsExactly("My User Agent")
    }

    @Test
    fun toBuilder_whenOriginalClientOptionsGarbageCollected_doesNotCloseOriginalClient() {
        var clientOptions =
            ClientOptions.builder()
                .httpClient(httpClient)
                .apiKey("My API Key")
                .bearerToken("My Bearer Token")
                .build()
        verify(httpClient, never()).close()

        clientOptions = clientOptions.toBuilder().build()
        System.gc()
        Thread.sleep(100)

        verify(httpClient, never()).close()
        assertThat(clientOptions).isEqualTo(clientOptions)
    }

    @Test
    fun httpClient_sendsUuid4IdempotencyKeyOnPostAndOmitsOnGet() {
        val captured = mutableListOf<HttpRequest>()
        val recordingClient =
            object : HttpClient {
                override fun execute(
                    request: HttpRequest,
                    requestOptions: RequestOptions,
                ): HttpResponse {
                    captured.add(request)
                    return object : HttpResponse {
                        override fun statusCode(): Int = 200

                        override fun headers(): Headers = Headers.builder().build()

                        override fun body(): InputStream = ByteArrayInputStream(ByteArray(0))

                        override fun close() {}
                    }
                }

                override suspend fun executeAsync(
                    request: HttpRequest,
                    requestOptions: RequestOptions,
                ): HttpResponse = execute(request, requestOptions)

                override fun close() {}
            }

        val clientOptions =
            ClientOptions.builder().httpClient(recordingClient).apiKey("My API Key").build()

        val safeMethods =
            listOf(HttpMethod.GET, HttpMethod.HEAD, HttpMethod.OPTIONS, HttpMethod.TRACE)
        for (method in safeMethods) {
            clientOptions.httpClient.execute(
                HttpRequest.builder()
                    .method(method)
                    .baseUrl("https://api.example.test/v1")
                    .addPathSegment("account")
                    .build()
            )
        }
        clientOptions.httpClient.execute(
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://api.example.test/v1")
                .addPathSegment("draws")
                .build()
        )

        for (index in 0..3) {
            assertThat(captured[index].headers.values("Idempotency-Key")).isEmpty()
        }
        assertThat(captured[4].headers.values("Idempotency-Key")).hasSize(1)
        assertThat(captured[4].headers.values("Idempotency-Key")[0])
            .matches("^[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}$")
    }
}
