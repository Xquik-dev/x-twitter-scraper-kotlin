// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.core.http

import com.x_twitter_scraper.api.core.LogLevel
import com.x_twitter_scraper.api.core.RequestOptions
import com.x_twitter_scraper.api.core.checkRequired
import com.x_twitter_scraper.api.core.toImmutable
import java.io.InputStream
import java.io.OutputStream
import java.net.URI
import java.net.URISyntaxException
import java.time.Clock
import java.time.Duration
import java.time.OffsetDateTime
import java.util.SortedSet
import kotlin.time.toKotlinDuration

/** A wrapper [HttpClient] around [httpClient] that logs request and response information. */
class LoggingHttpClient
private constructor(
    /** The underlying [HttpClient] for making requests. */
    val httpClient: HttpClient,
    /**
     * Additional header names whose values are masked as `██` in logs.
     *
     * By default, only a fixed list of metadata header values is shown, and all other header values
     * are masked as `██`.
     */
    val redactedHeaders: SortedSet<String>,
    /**
     * The clock to use for measuring request and response durations.
     *
     * Defaults to [Clock.systemUTC].
     */
    val clock: Clock,
    /**
     * The log level to use.
     *
     * Pass [LogLevel.fromEnv] to read from environment variables.
     */
    val level: LogLevel,
) : HttpClient {

    override fun execute(request: HttpRequest, requestOptions: RequestOptions): HttpResponse {
        val loggingRequest = logRequest(request)

        val before = OffsetDateTime.now(clock)
        val response =
            try {
                httpClient.execute(loggingRequest, requestOptions)
            } catch (e: Throwable) {
                logFailure(e, Duration.between(before, OffsetDateTime.now(clock)))
                throw e
            }

        val took = Duration.between(before, OffsetDateTime.now(clock))
        return logResponse(response, took)
    }

    override suspend fun executeAsync(
        request: HttpRequest,
        requestOptions: RequestOptions,
    ): HttpResponse {
        val loggingRequest = logRequest(request)

        val before = OffsetDateTime.now(clock)
        val response =
            try {
                httpClient.executeAsync(loggingRequest, requestOptions)
            } catch (e: Throwable) {
                logFailure(e, Duration.between(before, OffsetDateTime.now(clock)))
                throw e
            }

        val took = Duration.between(before, OffsetDateTime.now(clock))
        return logResponse(response, took)
    }

    private fun logRequest(request: HttpRequest): HttpRequest {
        if (!level.shouldLog(LogLevel.INFO)) {
            return request
        }

        System.err.println(
            buildString {
                append("--> ${request.method} ${redactUrl(request.url())}")
                request.body?.let {
                    val length = it.contentLength()
                    append(if (length >= 0) " ($length-byte body)" else " (unknown-length body)")
                }
            }
        )

        if (!level.shouldLog(LogLevel.DEBUG)) {
            return request
        }

        logHeaders(request.headers)

        if (request.body == null) {
            System.err.println("--> END ${request.method}")
            System.err.println()
            return request
        }

        return request
            .toBuilder()
            .body(LoggingHttpRequestBody(request.method, request.body))
            .build()
    }

    private fun logResponse(response: HttpResponse, took: Duration): HttpResponse {
        if (!level.shouldLog(LogLevel.INFO)) {
            return response
        }

        val contentLength = response.headers().values("Content-Length").firstOrNull()?.toIntOrNull()
        System.err.println(
            "<-- ${response.statusCode()} (${
                buildString {
                    append(took.format())
                    contentLength?.let { append(", $contentLength-byte body") }
                }
            })"
        )

        if (!level.shouldLog(LogLevel.DEBUG)) {
            return response
        }

        logHeaders(response.headers())
        return LoggingHttpResponse(response)
    }

    private fun logFailure(error: Throwable, took: Duration) {
        if (!level.shouldLog(LogLevel.ERROR)) {
            return
        }

        System.err.println(
            buildString {
                append("<-- !! ${error.javaClass.simpleName}")
                error.cause?.let { append(": ${it.javaClass.simpleName}") }
                append(" (${took.format()})")
            }
        )
    }

    private fun logHeaders(headers: Headers) =
        headers.names().forEach { name ->
            headers.values(name).forEach { value ->
                val isLogged =
                    name.lowercase() in HEADERS_LOGGED_BY_VALUE && name !in redactedHeaders
                System.err.println("$name: ${if (isLogged) value else REDACTED}")
            }
        }

    override fun close() = httpClient.close()

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [LoggingHttpClient].
         *
         * The following fields are required:
         * ```kotlin
         * .httpClient()
         * .level()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [LoggingHttpClient]. */
    class Builder internal constructor() {

        private var httpClient: HttpClient? = null
        private var redactedHeaders: Set<String> =
            setOf("authorization", "api-key", "x-api-key", "cookie", "set-cookie")
        private var clock: Clock = Clock.systemUTC()
        private var level: LogLevel? = null

        internal fun from(loggingHttpClient: LoggingHttpClient) = apply {
            httpClient = loggingHttpClient.httpClient
            redactedHeaders = loggingHttpClient.redactedHeaders
            clock = loggingHttpClient.clock
            level = loggingHttpClient.level
        }

        /** The underlying [HttpClient] for making requests. */
        fun httpClient(httpClient: HttpClient) = apply { this.httpClient = httpClient }

        /**
         * Additional header names whose values are masked as `██` in logs.
         *
         * By default, only a fixed list of metadata header values is shown, and all other header
         * values are masked as `██`.
         */
        fun redactedHeaders(redactedHeaders: Set<String>) = apply {
            this.redactedHeaders = redactedHeaders
        }

        /**
         * The clock to use for measuring request and response durations.
         *
         * Defaults to [Clock.systemUTC].
         */
        fun clock(clock: Clock) = apply { this.clock = clock }

        /**
         * The log level to use.
         *
         * Pass [LogLevel.fromEnv] to read from environment variables.
         */
        fun level(level: LogLevel) = apply { this.level = level }

        /**
         * Returns an immutable instance of [LoggingHttpClient].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .httpClient()
         * .level()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): LoggingHttpClient =
            LoggingHttpClient(
                checkRequired("httpClient", httpClient),
                redactedHeaders.toSortedSet(String.CASE_INSENSITIVE_ORDER).toImmutable(),
                clock,
                checkRequired("level", level),
            )
    }
}

private class LoggingHttpRequestBody(
    private val method: HttpMethod,
    private val body: HttpRequestBody,
) : HttpRequestBody {

    override fun writeTo(outputStream: OutputStream) {
        val countingOutputStream = CountingOutputStream(outputStream)
        body.writeTo(countingOutputStream)

        countingOutputStream.flush()
        System.err.println("--> END $method (${countingOutputStream.count}-byte body)")
        System.err.println()
    }

    override fun contentType(): String? = body.contentType()

    override fun contentLength(): Long = body.contentLength()

    override fun repeatable(): Boolean = body.repeatable()

    override fun close() = body.close()
}

private class CountingOutputStream(private val outputStream: OutputStream) : OutputStream() {

    var count = 0
        private set

    override fun write(b: Int) {
        outputStream.write(b)
        count++
    }

    override fun write(b: ByteArray, off: Int, len: Int) {
        outputStream.write(b, off, len)
        count += len
    }

    override fun flush() = outputStream.flush()

    override fun close() = outputStream.close()
}

private class LoggingHttpResponse(private val response: HttpResponse) : HttpResponse {

    private val loggingBody: Lazy<InputStream> = lazy { LoggingInputStream(response.body()) }

    override fun statusCode(): Int = response.statusCode()

    override fun headers(): Headers = response.headers()

    override fun body(): InputStream = loggingBody.value

    override fun close() {
        if (loggingBody.isInitialized()) {
            loggingBody.value.close()
        }
        response.close()
    }
}

private class LoggingInputStream(private val inputStream: InputStream) : InputStream() {

    private var isDone = false
    private var count = 0

    override fun read(): Int {
        if (isDone) {
            return -1
        }

        val b = inputStream.read()

        if (b == -1) {
            markDone()
            return b
        }

        count++
        return b
    }

    override fun read(b: ByteArray, off: Int, len: Int): Int {
        if (isDone) {
            return -1
        }

        val bytesRead = inputStream.read(b, off, len)

        if (bytesRead == -1) {
            markDone()
            return bytesRead
        }

        count += bytesRead
        return bytesRead
    }

    override fun close() {
        if (!isDone) {
            markDone(closedEarly = true)
        }
        inputStream.close()
    }

    private fun markDone(closedEarly: Boolean = false) {
        isDone = true
        val suffix = if (closedEarly) ", closed early" else ""
        System.err.println("<-- END HTTP ($count-byte body$suffix)")
        System.err.println()
    }
}

private const val REDACTED = "██"

private val HEADERS_LOGGED_BY_VALUE =
    setOf(
        "accept",
        "content-length",
        "content-type",
        "date",
        "retry-after",
        "retry-after-ms",
        "user-agent",
        "x-request-id",
        "x-should-retry",
        "x-stainless-arch",
        "x-stainless-kotlin-version",
        "x-stainless-lang",
        "x-stainless-os",
        "x-stainless-os-version",
        "x-stainless-package-version",
        "x-stainless-read-timeout",
        "x-stainless-retry-count",
        "x-stainless-runtime",
        "x-stainless-runtime-version",
        "x-stainless-timeout",
        "x-xquik-sdk",
    )

private fun redactUrl(url: String): String {
    val uri =
        try {
            URI(url)
        } catch (e: URISyntaxException) {
            return REDACTED
        }
    val authority = uri.rawAuthority ?: return REDACTED
    val names = uri.rawQuery?.split("&")?.map { it.substringBefore("=") }?.distinct().orEmpty()
    val query = names.joinToString("&") { "$it=$REDACTED" }
    return "${uri.scheme}://${authority.substringAfterLast("@")}${uri.rawPath}" +
        if (query.isEmpty()) "" else "?$query"
}

private fun Duration.format(): String =
    toKotlinDuration().toComponents { days, hours, minutes, seconds, nanoseconds ->
        buildString {
            val milliseconds = nanoseconds / 1_000_000
            if (days > 0) {
                append("${days}d")
            }
            if (hours > 0) {
                if (isNotEmpty()) {
                    append(" ")
                }
                append("${hours}h")
            }
            if (minutes > 0) {
                if (isNotEmpty()) {
                    append(" ")
                }
                append("${minutes}m")
            }
            if (seconds > 0) {
                if (isNotEmpty()) {
                    append(" ")
                }
                append("${seconds}s")
            }
            if (milliseconds > 0) {
                if (isNotEmpty()) {
                    append(" ")
                }
                append("${milliseconds}ms")
            }

            if (isEmpty()) {
                append("0s")
            }
        }
    }
