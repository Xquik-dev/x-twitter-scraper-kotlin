// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.core.http

import com.x_twitter_scraper.api.core.LogLevel
import com.x_twitter_scraper.api.core.RequestOptions
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.io.InputStream
import java.io.OutputStream
import java.io.PrintStream
import java.nio.charset.StandardCharsets
import java.time.Clock
import java.time.Instant
import java.time.ZoneOffset
import kotlinx.coroutines.runBlocking
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.parallel.ResourceLock
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

@ResourceLock("stderr")
internal class LoggingHttpClientTest {

    private lateinit var originalErr: PrintStream
    private lateinit var errContent: ByteArrayOutputStream

    @BeforeEach
    fun beforeEach() {
        originalErr = System.err
        errContent = ByteArrayOutputStream()
        System.setErr(PrintStream(errContent))
    }

    @AfterEach
    fun afterEach() {
        System.setErr(originalErr)
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun offLevel_noOutput(async: Boolean) {
        val client = loggingClient(fakeHttpClient(), LogLevel.OFF)

        val response = client.execute(simpleGetRequest(), async).apply { body().readBytes() }

        assertThat(response.statusCode()).isEqualTo(200)
        assertThat(stderrOutput()).isEmpty()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun infoLevel_logsGetRequest(async: Boolean) {
        val client = loggingClient(fakeHttpClient(), LogLevel.INFO)

        client.execute(simpleGetRequest(), async).body().readBytes()

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/v1/resources
                |<-- 200 (0s)
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun infoLevel_logsPostRequestWithBodySize(async: Boolean) {
        val client = loggingClient(fakeHttpClient(), LogLevel.INFO)

        client.execute(postRequestWithBody("""{"key":"value"}"""), async).body().readBytes()

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> POST https://api.example.com/v1/resources (15-byte body)
                |<-- 200 (0s)
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun infoLevel_logsRequestWithUnknownLengthBody(async: Boolean) {
        val client = loggingClient(fakeHttpClient(), LogLevel.INFO)

        client
            .execute(postRequestWithBody("""{"key":"value"}""", contentLength = -1L), async)
            .body()
            .readBytes()

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> POST https://api.example.com/v1/resources (unknown-length body)
                |<-- 200 (0s)
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun infoLevel_logsResponseStatusAndDuration(async: Boolean) {
        val clock =
            clockFrom(
                Instant.parse("1998-04-21T00:00:00Z"),
                Instant.parse("1998-04-21T00:00:01.234Z"),
            )
        val client = loggingClient(fakeHttpClient(statusCode = 201), LogLevel.INFO, clock)

        client.execute(simpleGetRequest(), async).body().readBytes()

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/v1/resources
                |<-- 201 (1s 234ms)
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun infoLevel_logsResponseContentLength(async: Boolean) {
        val headers =
            Headers.builder().put("Content-Length", "42").put("Content-Type", "text/plain").build()
        val client = loggingClient(fakeHttpClient(responseHeaders = headers), LogLevel.INFO)

        client.execute(simpleGetRequest(), async).body().readBytes()

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/v1/resources
                |<-- 200 (0s, 42-byte body)
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun infoLevel_doesNotLogHeaders(async: Boolean) {
        val headers = Headers.builder().put("X-Custom", "visible").build()
        val client = loggingClient(fakeHttpClient(responseHeaders = headers), LogLevel.INFO)

        client
            .execute(
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl("https://api.example.com")
                    .addPathSegment("v1")
                    .putHeader("X-Request-Custom", "req-value")
                    .build(),
                async,
            )
            .body()
            .readBytes()

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/v1
                |<-- 200 (0s)
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun debugLevel_logsGetWithEndMarker(async: Boolean) {
        val client = loggingClient(fakeHttpClient(), LogLevel.DEBUG)

        client.execute(simpleGetRequest(), async).body().readBytes()

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/v1/resources
                |--> END GET
                |
                |<-- 200 (0s)
                |<-- END HTTP (0-byte body)
                |
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun debugLevel_logsRequestAndResponseHeaders(async: Boolean) {
        val responseHeaders =
            Headers.builder()
                .put("X-Response-Id", "abc-123")
                .put("Content-Type", "text/plain")
                .build()
        val client =
            loggingClient(fakeHttpClient(responseHeaders = responseHeaders), LogLevel.DEBUG)

        client
            .execute(
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl("https://api.example.com")
                    .addPathSegment("test")
                    .putHeader("X-Custom", "my-value")
                    .build(),
                async,
            )
            .body()
            .readBytes()

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/test
                |X-Custom: ██
                |--> END GET
                |
                |<-- 200 (0s)
                |Content-Type: text/plain
                |X-Response-Id: ██
                |<-- END HTTP (0-byte body)
                |
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun debugLevel_redactsSensitiveHeaders(async: Boolean) {
        val client =
            loggingClient(
                fakeHttpClient(),
                LogLevel.DEBUG,
                redactedHeaders = setOf("Authorization", "User-Agent"),
            )

        client
            .execute(
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl("https://api.example.com")
                    .addPathSegment("test")
                    .putHeader("Authorization", "Bearer token-123")
                    .putHeader("User-Agent", "secret-value")
                    .putHeader("X-Request-Id", "public-value")
                    .build(),
                async,
            )
            .body()
            .readBytes()

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/test
                |Authorization: ██
                |User-Agent: ██
                |X-Request-Id: public-value
                |--> END GET
                |
                |<-- 200 (0s)
                |<-- END HTTP (0-byte body)
                |
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun debugLevel_redactsHeadersCaseInsensitively(async: Boolean) {
        val client =
            loggingClient(
                fakeHttpClient(),
                LogLevel.DEBUG,
                redactedHeaders = setOf("Authorization"),
            )

        client
            .execute(
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl("https://api.example.com")
                    .addPathSegment("test")
                    .putHeader("authorization", "Bearer secret")
                    .build(),
                async,
            )
            .body()
            .readBytes()

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/test
                |authorization: ██
                |--> END GET
                |
                |<-- 200 (0s)
                |<-- END HTTP (0-byte body)
                |
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun debugLevel_logsRequestBodySizeOnly(async: Boolean) {
        val client = loggingClient(fakeHttpClient(), LogLevel.DEBUG)
        val body = """{"name":"test","value":42}"""

        client.execute(postRequestWithBody(body), async).body().readBytes()

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> POST https://api.example.com/v1/resources (26-byte body)
                |--> END POST (26-byte body)
                |
                |<-- 200 (0s)
                |<-- END HTTP (0-byte body)
                |
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun debugLevel_logsResponseBodySizeOnly(async: Boolean) {
        val responseBody = """{"id":1,"status":"ok"}"""
        val headers = Headers.builder().put("Content-Type", "application/json").build()
        val client =
            loggingClient(
                fakeHttpClient(
                    responseHeaders = headers,
                    responseBody = responseBody.toByteArray(StandardCharsets.UTF_8),
                ),
                LogLevel.DEBUG,
            )

        val response = client.execute(simpleGetRequest(), async)
        val body = response.body().readBytes().toString(StandardCharsets.UTF_8)

        assertThat(body).isEqualTo(responseBody)
        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/v1/resources
                |--> END GET
                |
                |<-- 200 (0s)
                |Content-Type: application/json
                |<-- END HTTP (22-byte body)
                |
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun debugLevel_logsEmptyResponseBody(async: Boolean) {
        val client = loggingClient(fakeHttpClient(), LogLevel.DEBUG)

        client.execute(simpleGetRequest(), async).body().readBytes()

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/v1/resources
                |--> END GET
                |
                |<-- 200 (0s)
                |<-- END HTTP (0-byte body)
                |
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun debugLevel_logsEndHttpMarkerOnEarlyClose(async: Boolean) {
        val responseBody = """{"id":1,"status":"ok"}"""
        val headers = Headers.builder().put("Content-Type", "application/json").build()
        val client =
            loggingClient(
                fakeHttpClient(
                    responseHeaders = headers,
                    responseBody = responseBody.toByteArray(StandardCharsets.UTF_8),
                ),
                LogLevel.DEBUG,
            )

        val body = client.execute(simpleGetRequest(), async).body()
        body.read(ByteArray(5))
        body.close()

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/v1/resources
                |--> END GET
                |
                |<-- 200 (0s)
                |Content-Type: application/json
                |<-- END HTTP (5-byte body, closed early)
                |
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun debugLevel_logsEndHttpMarkerOnCloseWithoutReading(async: Boolean) {
        val responseBody = """{"id":1,"status":"ok"}"""
        val headers = Headers.builder().put("Content-Type", "application/json").build()
        val client =
            loggingClient(
                fakeHttpClient(
                    responseHeaders = headers,
                    responseBody = responseBody.toByteArray(StandardCharsets.UTF_8),
                ),
                LogLevel.DEBUG,
            )

        client.execute(simpleGetRequest(), async).body().close()

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/v1/resources
                |--> END GET
                |
                |<-- 200 (0s)
                |Content-Type: application/json
                |<-- END HTTP (0-byte body, closed early)
                |
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun debugLevel_logsEndHttpMarkerWhenResponseClosedAfterPartialRead(async: Boolean) {
        val responseBody = """{"id":1,"status":"ok"}"""
        val headers = Headers.builder().put("Content-Type", "application/json").build()
        val client =
            loggingClient(
                fakeHttpClient(
                    responseHeaders = headers,
                    responseBody = responseBody.toByteArray(StandardCharsets.UTF_8),
                ),
                LogLevel.DEBUG,
            )

        val response = client.execute(simpleGetRequest(), async)
        response.body().read(ByteArray(5))
        response.close()

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/v1/resources
                |--> END GET
                |
                |<-- 200 (0s)
                |Content-Type: application/json
                |<-- END HTTP (5-byte body, closed early)
                |
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun debugLevel_doesNotLogEndHttpMarkerWhenResponseClosedWithoutBodyAccess(async: Boolean) {
        val responseBody = """{"id":1,"status":"ok"}"""
        val headers = Headers.builder().put("Content-Type", "application/json").build()
        val client =
            loggingClient(
                fakeHttpClient(
                    responseHeaders = headers,
                    responseBody = responseBody.toByteArray(StandardCharsets.UTF_8),
                ),
                LogLevel.DEBUG,
            )

        client.execute(simpleGetRequest(), async).close()

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/v1/resources
                |--> END GET
                |
                |<-- 200 (0s)
                |Content-Type: application/json
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun infoLevel_omitsQueryValuesAndUserInfo(async: Boolean) {
        val client = loggingClient(fakeHttpClient(), LogLevel.INFO)

        client
            .execute(
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl("https://user:synthetic-marker-userinfo@api.example.com")
                    .addPathSegment("v1")
                    .putQueryParam("token", "synthetic-marker-query")
                    .putQueryParams("ids", listOf("synthetic-marker-one", "synthetic-marker-two"))
                    .build(),
                async,
            )
            .body()
            .readBytes()

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/v1?token=██&ids=██
                |<-- 200 (0s)
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(strings = ["https://api.example.com/{synthetic-marker}", "synthetic-marker"])
    fun infoLevel_omitsAUrlItCannotParse(baseUrl: String) {
        val client = loggingClient(fakeHttpClient(), LogLevel.INFO)

        client.execute(HttpRequest.builder().method(HttpMethod.GET).baseUrl(baseUrl).build())

        assertThat(stderrOutput()).startsWith("--> GET ██\n")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun debugLevel_logsNamedFieldsOnly(async: Boolean) {
        val responseBody = """{"api_key":"synthetic-marker-issued-key"}"""
        val client =
            LoggingHttpClient.builder()
                .httpClient(
                    fakeHttpClient(
                        responseHeaders =
                            Headers.builder()
                                .put("Location", "https://pay.test/synthetic-marker-location")
                                .put("X-Request-Id", "req_example")
                                .put("X-Session-Token", "synthetic-marker-session")
                                .build(),
                        responseBody = responseBody.toByteArray(StandardCharsets.UTF_8),
                    )
                )
                .level(LogLevel.DEBUG)
                .build()
        val request =
            postRequestWithBody("""{"password":"synthetic-marker-password"}""")
                .toBuilder()
                .putHeader("Idempotency-Key", "synthetic-marker-idempotency")
                .putHeader("Proxy-Authorization", "synthetic-marker-proxy")
                .putHeader("X-Gateway-Token", "synthetic-marker-gateway")
                .build()

        val body = client.execute(request, async).body().readBytes()

        assertThat(body.toString(StandardCharsets.UTF_8)).isEqualTo(responseBody)
        assertThat(stderrOutput())
            .doesNotContain("synthetic-marker")
            .contains("Idempotency-Key: ██", "Location: ██", "X-Request-Id: req_example")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun debugLevel_omitsAMalformedStreamEvent(async: Boolean) {
        val event = "data: {\"secret\":\"synthetic-marker-event\"\n\n"
        val client =
            loggingClient(
                fakeHttpClient(
                    responseHeaders =
                        Headers.builder().put("Content-Type", "text/event-stream").build(),
                    responseBody = event.toByteArray(StandardCharsets.UTF_8),
                ),
                LogLevel.DEBUG,
            )

        client.execute(simpleGetRequest(), async).body().readBytes()

        assertThat(stderrOutput())
            .doesNotContain("synthetic-marker")
            .contains("<-- END HTTP (${event.length}-byte body)")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun errorLevel_namesAFailureWithoutItsMessage(async: Boolean) {
        val error =
            IOException(
                "synthetic-marker-message",
                IllegalArgumentException("synthetic-marker-cause"),
            )
        val client = loggingClient(failingHttpClient(error), LogLevel.ERROR)

        assertThatThrownBy { client.execute(simpleGetRequest(), async) }

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/v1/resources
                |<-- !! IOException: IllegalArgumentException (0s)
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun errorLevel_logsRequestFailure(async: Boolean) {
        val clock =
            clockFrom(
                Instant.parse("1998-04-21T00:00:00Z"),
                Instant.parse("1998-04-21T00:00:01.234Z"),
            )
        val client =
            loggingClient(
                failingHttpClient(IOException("Connection refused")),
                LogLevel.ERROR,
                clock,
            )

        assertThatThrownBy { client.execute(simpleGetRequest(), async) }

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/v1/resources
                |<-- !! IOException (1s 234ms)
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun infoLevel_doesNotLogRequestFailure(async: Boolean) {
        val client =
            loggingClient(failingHttpClient(IOException("Connection refused")), LogLevel.INFO)

        assertThatThrownBy { client.execute(simpleGetRequest(), async) }

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/v1/resources
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun debugLevel_logsRequestFailureAfterHeaders(async: Boolean) {
        val client =
            loggingClient(failingHttpClient(IOException("Connection refused")), LogLevel.DEBUG)

        assertThatThrownBy { client.execute(simpleGetRequest(), async) }

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/v1/resources
                |--> END GET
                |
                |<-- !! IOException (0s)
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun errorLevel_logsRequestFailureWithoutMessage(async: Boolean) {
        val client = loggingClient(failingHttpClient(IOException()), LogLevel.ERROR)

        assertThatThrownBy { client.execute(simpleGetRequest(), async) }

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/v1/resources
                |<-- !! IOException (0s)
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun offLevel_doesNotLogRequestFailure(async: Boolean) {
        val client =
            loggingClient(failingHttpClient(IOException("Connection refused")), LogLevel.OFF)

        assertThatThrownBy { client.execute(simpleGetRequest(), async) }

        assertThat(stderrOutput()).isEmpty()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun durationFormat_seconds(async: Boolean) {
        val clock =
            clockFrom(
                Instant.parse("1998-04-21T00:00:00Z"),
                Instant.parse("1998-04-21T00:00:02.500Z"),
            )
        val client = loggingClient(fakeHttpClient(), LogLevel.INFO, clock)

        client.execute(simpleGetRequest(), async).body().readBytes()

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/v1/resources
                |<-- 200 (2s 500ms)
                |"""
                    .trimMargin()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun durationFormat_minutesAndSeconds(async: Boolean) {
        val clock =
            clockFrom(
                Instant.parse("1998-04-21T00:00:00Z"),
                Instant.parse("1998-04-21T00:01:40.467Z"),
            )
        val client = loggingClient(fakeHttpClient(), LogLevel.INFO, clock)

        client.execute(simpleGetRequest(), async).body().readBytes()

        assertThat(stderrOutput())
            .isEqualTo(
                """
                |--> GET https://api.example.com/v1/resources
                |<-- 200 (1m 40s 467ms)
                |"""
                    .trimMargin()
            )
    }

    @Test
    fun builder_toBuilder_roundtrips() {
        val delegate = fakeHttpClient()
        val clock = Clock.fixed(Instant.parse("1998-04-21T00:00:00Z"), ZoneOffset.UTC)
        val client =
            LoggingHttpClient.builder()
                .httpClient(delegate)
                .level(LogLevel.DEBUG)
                .redactedHeaders(setOf("X-Secret"))
                .clock(clock)
                .build()

        val rebuilt = client.toBuilder().build()

        assertThat(rebuilt.httpClient).isSameAs(delegate)
        assertThat(rebuilt.level).isEqualTo(LogLevel.DEBUG)
        assertThat(rebuilt.redactedHeaders).containsExactly("X-Secret")
        assertThat(rebuilt.clock).isEqualTo(clock)
    }

    @Test
    fun close_delegatesToUnderlyingClient() {
        var closed = false
        val delegate =
            object : HttpClient {
                override fun execute(
                    request: HttpRequest,
                    requestOptions: RequestOptions,
                ): HttpResponse = throw UnsupportedOperationException()

                override suspend fun executeAsync(
                    request: HttpRequest,
                    requestOptions: RequestOptions,
                ): HttpResponse = throw UnsupportedOperationException()

                override fun close() {
                    closed = true
                }
            }
        val client = loggingClient(delegate, LogLevel.OFF)

        client.close()

        assertThat(closed).isTrue()
    }

    private fun stderrOutput(): String = errContent.toString("UTF-8")

    private fun loggingClient(
        httpClient: HttpClient,
        level: LogLevel,
        clock: Clock = clockFrom(Instant.parse("1998-04-21T00:00:00Z")),
        redactedHeaders: Set<String> =
            setOf("authorization", "api-key", "x-api-key", "cookie", "set-cookie"),
    ): LoggingHttpClient =
        LoggingHttpClient.builder()
            .httpClient(httpClient)
            .level(level)
            .clock(clock)
            .redactedHeaders(redactedHeaders)
            .build()

    private fun simpleGetRequest(): HttpRequest =
        HttpRequest.builder()
            .method(HttpMethod.GET)
            .baseUrl("https://api.example.com")
            .addPathSegment("v1")
            .addPathSegment("resources")
            .build()

    private fun postRequestWithBody(
        body: String,
        contentType: String = "application/json",
        contentLength: Long? = null,
    ): HttpRequest =
        HttpRequest.builder()
            .method(HttpMethod.POST)
            .baseUrl("https://api.example.com")
            .addPathSegment("v1")
            .addPathSegment("resources")
            .body(
                object : HttpRequestBody {
                    private val bytes = body.toByteArray(StandardCharsets.UTF_8)

                    override fun writeTo(outputStream: OutputStream) {
                        outputStream.write(bytes)
                    }

                    override fun contentType(): String = contentType

                    override fun contentLength(): Long = contentLength ?: bytes.size.toLong()

                    override fun repeatable(): Boolean = true

                    override fun close() {}
                }
            )
            .build()

    private fun fakeHttpClient(
        statusCode: Int = 200,
        responseHeaders: Headers = Headers.builder().build(),
        responseBody: ByteArray = ByteArray(0),
    ): HttpClient =
        object : HttpClient {
            override fun execute(
                request: HttpRequest,
                requestOptions: RequestOptions,
            ): HttpResponse {
                request.body?.let {
                    val out = ByteArrayOutputStream()
                    it.writeTo(out)
                }
                return fakeResponse(statusCode, responseHeaders, responseBody)
            }

            override suspend fun executeAsync(
                request: HttpRequest,
                requestOptions: RequestOptions,
            ): HttpResponse = execute(request, requestOptions)

            override fun close() {}
        }

    private fun failingHttpClient(error: Throwable): HttpClient =
        object : HttpClient {
            override fun execute(
                request: HttpRequest,
                requestOptions: RequestOptions,
            ): HttpResponse {
                request.body?.let {
                    val out = ByteArrayOutputStream()
                    it.writeTo(out)
                }
                throw error
            }

            override suspend fun executeAsync(
                request: HttpRequest,
                requestOptions: RequestOptions,
            ): HttpResponse = throw error

            override fun close() {}
        }

    private fun fakeResponse(statusCode: Int, headers: Headers, body: ByteArray): HttpResponse =
        object : HttpResponse {
            override fun statusCode(): Int = statusCode

            override fun headers(): Headers = headers

            override fun body(): InputStream = ByteArrayInputStream(body)

            override fun close() {}
        }

    private fun clockFrom(vararg instants: Instant): Clock =
        object : Clock() {
            private var index = 0

            override fun getZone() = ZoneOffset.UTC

            override fun withZone(zone: java.time.ZoneId?) = this

            override fun instant(): Instant {
                val instant = instants[index % instants.size]
                index++
                return instant
            }
        }

    private fun HttpClient.execute(request: HttpRequest, async: Boolean): HttpResponse =
        if (async) runBlocking { executeAsync(request) } else execute(request)
}
