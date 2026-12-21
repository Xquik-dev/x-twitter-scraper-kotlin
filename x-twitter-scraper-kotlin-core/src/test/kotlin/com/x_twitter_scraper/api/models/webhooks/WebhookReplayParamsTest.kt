// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.models.webhooks

import com.x_twitter_scraper.api.models.EventType
import java.time.OffsetDateTime
import kotlin.test.assertFailsWith
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WebhookReplayParamsTest {

    private val from = OffsetDateTime.parse("2026-12-10T09:00:00+02:00")
    private val to = OffsetDateTime.parse("2026-12-10T10:00:00+02:00")
    private val status = WebhookReplayParams.Status.DELIVERED

    @Test
    fun requiresBothTimestampsAndStatus() {
        assertFailsWith<IllegalStateException> {
            WebhookReplayParams.builder().to(to).status(status).build()
        }
        assertFailsWith<IllegalStateException> {
            WebhookReplayParams.builder().from(from).status(status).build()
        }
        assertFailsWith<IllegalStateException> {
            WebhookReplayParams.builder().from(from).to(to).build()
        }
    }

    @Test
    fun changingTheFilterOnACopyPreservesTheOriginalWindowAndFilter() {
        val params =
            WebhookReplayParams.builder()
                .from(from)
                .to(to)
                .status(status)
                .addEventType(EventType.TWEET_NEW)
                .build()

        val copy = params.toBuilder().addEventType(EventType.POST_EDITED).build()

        assertThat(copy.from()).isEqualTo(from)
        assertThat(copy.to()).isEqualTo(to)
        assertThat(copy.status().asString()).isEqualTo("delivered")
        assertThat(copy.eventTypes()).containsExactly(EventType.TWEET_NEW, EventType.POST_EDITED)
        assertThat(params.eventTypes()).containsExactly(EventType.TWEET_NEW)
    }
}
