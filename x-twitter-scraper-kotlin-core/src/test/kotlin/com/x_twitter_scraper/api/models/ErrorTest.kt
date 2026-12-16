// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.x_twitter_scraper.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ErrorTest {

    @Test
    fun create() {
        val error =
            Error.builder()
                .error(Error.InnerError.LegacyErrorCode.INVALID_INPUT)
                .message("Invalid input. Check the request body.")
                .reason("temporary_issue")
                .retryAfter(60L)
                .retryAfterMs(60000L)
                .build()

        assertThat(error.error())
            .isEqualTo(
                Error.InnerError.ofLegacyErrorCode(Error.InnerError.LegacyErrorCode.INVALID_INPUT)
            )
        assertThat(error.message()).isEqualTo("Invalid input. Check the request body.")
        assertThat(error.reason()).isEqualTo("temporary_issue")
        assertThat(error.retryAfter()).isEqualTo(60L)
        assertThat(error.retryAfterMs()).isEqualTo(60000L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val error =
            Error.builder()
                .error(Error.InnerError.LegacyErrorCode.INVALID_INPUT)
                .message("Invalid input. Check the request body.")
                .reason("temporary_issue")
                .retryAfter(60L)
                .retryAfterMs(60000L)
                .build()

        val roundtrippedError =
            jsonMapper.readValue(jsonMapper.writeValueAsString(error), jacksonTypeRef<Error>())

        assertThat(roundtrippedError).isEqualTo(error)
    }

    @Test
    fun readsTheRemovedTooManyCodesAsUnknown() {
        listOf("too_many_ids", "too_many_tweets").forEach { code ->
            assertThat(Error.InnerError.LegacyErrorCode.of(code).value())
                .isEqualTo(Error.InnerError.LegacyErrorCode.Value._UNKNOWN)
            assertThat(Error.InnerError.StructuredError.Code.of(code).value())
                .isEqualTo(Error.InnerError.StructuredError.Code.Value._UNKNOWN)
        }
    }

    @Test
    fun readsTheConnectionLinkCodesAsKnown() {
        listOf("x_account_connect_permission_required", "x_account_mismatch").forEach { code ->
            val name = code.uppercase()
            assertThat(Error.InnerError.LegacyErrorCode.of(code).value().name).isEqualTo(name)
            assertThat(Error.InnerError.LegacyErrorCode.of(code).known().name).isEqualTo(name)
            assertThat(Error.InnerError.StructuredError.Code.of(code).value().name).isEqualTo(name)
            assertThat(Error.InnerError.StructuredError.Code.of(code).known().name).isEqualTo(name)
        }
    }

    @Test
    fun reportsTheRejectedParameterAndTheSuggestedField() {
        val mapper = jsonMapper()
        val filters =
            mapper
                .readValue(
                    """{"error":"unsupported_cursor_parameter","parameter":"max_id","required":["cursor"]}""",
                    jacksonTypeRef<Error>(),
                )
                .validate()
        assertThat(filters.error().asLegacyErrorCode())
            .isEqualTo(Error.InnerError.LegacyErrorCode.UNSUPPORTED_CURSOR_PARAMETER)
        assertThat(filters.parameter()).isEqualTo("max_id")
        assertThat(filters.required()).containsExactly("cursor")

        val selection =
            mapper
                .readValue(
                    """{"error":{"code":"unknown_field","type":"invalid_request_error","message":"Unknown field","reason":"invalid_field","next_step":"Use author.username."},"allowedFields":["author.username"],"fieldErrors":[{"code":"unknown_field","field":"author.usrname","message":"Unknown field","path":"query.fields","suggestion":"author.username"}]}""",
                    jacksonTypeRef<Error>(),
                )
                .validate()
        assertThat(selection.error().asStructured().reason()).isEqualTo("invalid_field")
        assertThat(selection.error().asStructured().nextStep()).isEqualTo("Use author.username.")
        assertThat(selection.fieldErrors()?.single()?.suggestion()).isEqualTo("author.username")
        assertThat(selection.allowedFields()).containsExactly("author.username")
    }

    @Test
    fun invalidBatchExplainsWhichEntryWasSkipped() {
        val error =
            jsonMapper()
                .readValue(
                    """{"error":"invalid_tweet_id","skipped":[{"entry":"x.com/example","reason":"Expected a post URL."}]}""",
                    jacksonTypeRef<Error>(),
                )
                .validate()
        val entry = requireNotNull(error.skipped()).single()
        assertThat(entry.entry()).isEqualTo("x.com/example")
        assertThat(entry.reason()).isEqualTo("Expected a post URL.")
    }
}
