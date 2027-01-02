// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.models.account

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.x_twitter_scraper.api.core.JsonValue
import com.x_twitter_scraper.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AccountClearXIdentityResponseTest {

    @Test
    fun create() {
        val response = AccountClearXIdentityResponse.builder().build()

        assertThat(response._success()).isEqualTo(JsonValue.from(true))
        assertThat(response.validate()).isSameAs(response)
        assertThat(response.isValid()).isTrue()
        assertThat(response.toBuilder().build()).isEqualTo(response)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val response = AccountClearXIdentityResponse.builder().build()

        val roundtripped =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(response),
                jacksonTypeRef<AccountClearXIdentityResponse>(),
            )

        assertThat(roundtripped).isEqualTo(response)
        assertThat(roundtripped.hashCode()).isEqualTo(response.hashCode())
    }
}
