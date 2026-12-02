// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.models

import com.x_twitter_scraper.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource

internal class ErrorNextStepTest {

    @Test
    fun readsNextStep() {
        val error = jsonMapper().readValue(WITH_STEP, Error::class.java)

        assertThat(error.nextStep()).isEqualTo(STEP)
    }

    @Test
    fun readsNoNextStepWhenTheAnswerLeavesItOut() {
        val error = jsonMapper().readValue("""{"error":"internal_error"}""", Error::class.java)

        assertThat(error.nextStep()).isNull()
    }

    @ParameterizedTest
    @MethodSource("codes")
    fun readsEachNewCodeAsKnown(code: String) {
        val legacy = jsonMapper().readValue("""{"error":"$code"}""", Error::class.java)
        val structured = jsonMapper().readValue(structuredJson(code), Error::class.java)

        val name = code.uppercase()

        assertThat(legacy.error().legacyErrorCode()?.known()?.name).isEqualTo(name)
        assertThat(structured.error().structured()?.code()?.known()?.name).isEqualTo(name)
    }

    companion object {

        private const val STEP = "Send a league the API lists, then send the request again."

        private val WITH_STEP =
            """{"error":"invalid_league","message":"Unknown league.","next_step":"$STEP"}"""

        private fun structuredJson(code: String) =
            """{"error":{"code":"$code","message":"m","type":"invalid_request_error"}}"""

        @JvmStatic
        fun codes(): List<String> =
            listOf(
                "invalid_language",
                "invalid_league",
                "invalid_game_id",
                "unsupported_league",
                "game_not_found",
            )
    }
}
