// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.models.drafts

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.x_twitter_scraper.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DraftListResponseTest {

    @Test
    fun create() {
        val draftListResponse =
            DraftListResponse.builder()
                .addDraft(
                    Draft.builder()
                        .id("42")
                        .createdAt(OffsetDateTime.parse("2025-01-15T12:00:00Z"))
                        .updatedAt(OffsetDateTime.parse("2025-01-16T09:30:00Z"))
                        .text("Draft tweet about AI trends")
                        .goal("Engagement")
                        .topic("Technology")
                        .build()
                )
                .hasMore(false)
                .nextCursor("abc123")
                .build()

        assertThat(draftListResponse.drafts())
            .containsExactly(
                Draft.builder()
                    .id("42")
                    .createdAt(OffsetDateTime.parse("2025-01-15T12:00:00Z"))
                    .updatedAt(OffsetDateTime.parse("2025-01-16T09:30:00Z"))
                    .text("Draft tweet about AI trends")
                    .goal("Engagement")
                    .topic("Technology")
                    .build()
            )
        assertThat(draftListResponse.hasMore()).isEqualTo(false)
        assertThat(draftListResponse.nextCursor()).isEqualTo("abc123")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val draftListResponse =
            DraftListResponse.builder()
                .addDraft(
                    Draft.builder()
                        .id("42")
                        .createdAt(OffsetDateTime.parse("2025-01-15T12:00:00Z"))
                        .updatedAt(OffsetDateTime.parse("2025-01-16T09:30:00Z"))
                        .text("Draft tweet about AI trends")
                        .goal("Engagement")
                        .topic("Technology")
                        .build()
                )
                .hasMore(false)
                .nextCursor("abc123")
                .build()

        val roundtrippedDraftListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(draftListResponse),
                jacksonTypeRef<DraftListResponse>(),
            )

        assertThat(roundtrippedDraftListResponse).isEqualTo(draftListResponse)
    }

    @Test
    fun listedDraftKeepsTheEditTimeSeparateFromCreation() {
        val page =
            jsonMapper()
                .readValue(
                    """{"drafts":[{"id":"42","text":"Revised","createdAt":"2025-01-15T12:00:00Z","updatedAt":"2025-01-16T09:30:00Z"}],"hasMore":false}""",
                    jacksonTypeRef<DraftListResponse>(),
                )
                .validate()
        assertThat(page.drafts().single().updatedAt())
            .isEqualTo(OffsetDateTime.parse("2025-01-16T09:30:00Z"))
    }
}
