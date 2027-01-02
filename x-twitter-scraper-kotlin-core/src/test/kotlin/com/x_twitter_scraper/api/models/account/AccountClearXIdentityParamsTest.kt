// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.models.account

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AccountClearXIdentityParamsTest {

    @Test
    fun create() {
        val params = AccountClearXIdentityParams.builder().build()

        assertThat(params).isEqualTo(AccountClearXIdentityParams.none())
        assertThat(params.toBuilder().build()).isEqualTo(params)
        assertThat(params.hashCode()).isEqualTo(AccountClearXIdentityParams.none().hashCode())
        assertThat(params.toString()).contains("AccountClearXIdentityParams")
    }
}
