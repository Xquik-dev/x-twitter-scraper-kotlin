// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.x_twitter_scraper.api.core.JsonMissing
import com.x_twitter_scraper.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PaginatedTweetsTest {

    @Test
    fun addSkipped() {
        val skipped =
            PaginatedTweets.Skipped.builder().entry("x.com/nasa").reason("profile link").build()
        val paginatedTweets =
            PaginatedTweets.builder()
                .hasNextPage(false)
                .nextCursor("")
                .tweets(emptyList())
                .addSkipped(skipped)
                .build()

        paginatedTweets.validate()
        assertThat(paginatedTweets.skipped()).containsExactly(skipped)
        assertThat(paginatedTweets.toBuilder().build()).isEqualTo(paginatedTweets)
        assertThat(paginatedTweets.toBuilder().build().hashCode())
            .isEqualTo(paginatedTweets.hashCode())
    }

    @Test
    fun create() {
        val paginatedTweets =
            PaginatedTweets.builder()
                .hasNextPage(true)
                .nextCursor("next_cursor")
                .addTweet(
                    SearchTweet.builder()
                        .id("id")
                        .bookmarkCount(0L)
                        .likeCount(0L)
                        .quoteCount(0L)
                        .replyCount(0L)
                        .retweetCount(0L)
                        .text("text")
                        .viewCount(0L)
                        .build()
                )
                .filteredCount(0L)
                .readBackTo(OffsetDateTime.parse("2026-10-04T10:07:00.000Z"))
                .searchContext(
                    PaginatedTweets.SearchContext.builder()
                        .smartTag(
                            PaginatedTweets.SearchContext.SmartTag.builder()
                                .id("BTC")
                                .active(true)
                                .supportsOhlc(false)
                                .build()
                        )
                        .build()
                )
                .searchedQuery("openai gpt")
                .windowComplete(true)
                .build()

        assertThat(paginatedTweets.hasNextPage()).isEqualTo(true)
        assertThat(paginatedTweets.nextCursor()).isEqualTo("next_cursor")
        assertThat(paginatedTweets.tweets())
            .containsExactly(
                SearchTweet.builder()
                    .id("id")
                    .bookmarkCount(0L)
                    .likeCount(0L)
                    .quoteCount(0L)
                    .replyCount(0L)
                    .retweetCount(0L)
                    .text("text")
                    .viewCount(0L)
                    .build()
            )
        assertThat(paginatedTweets.filteredCount()).isEqualTo(0L)
        assertThat(paginatedTweets.readBackTo())
            .isEqualTo(OffsetDateTime.parse("2026-10-04T10:07:00.000Z"))
        assertThat(paginatedTweets.searchContext())
            .isEqualTo(
                PaginatedTweets.SearchContext.builder()
                    .smartTag(
                        PaginatedTweets.SearchContext.SmartTag.builder()
                            .id("BTC")
                            .active(true)
                            .supportsOhlc(false)
                            .build()
                    )
                    .build()
            )
        assertThat(paginatedTweets.searchedQuery()).isEqualTo("openai gpt")
        assertThat(paginatedTweets.windowComplete()).isEqualTo(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val paginatedTweets =
            PaginatedTweets.builder()
                .hasNextPage(true)
                .nextCursor("next_cursor")
                .addTweet(
                    SearchTweet.builder()
                        .id("id")
                        .bookmarkCount(0L)
                        .likeCount(0L)
                        .quoteCount(0L)
                        .replyCount(0L)
                        .retweetCount(0L)
                        .text("text")
                        .viewCount(0L)
                        .build()
                )
                .filteredCount(0L)
                .readBackTo(OffsetDateTime.parse("2026-10-04T10:07:00.000Z"))
                .searchContext(
                    PaginatedTweets.SearchContext.builder()
                        .smartTag(
                            PaginatedTweets.SearchContext.SmartTag.builder()
                                .id("BTC")
                                .active(true)
                                .supportsOhlc(false)
                                .build()
                        )
                        .build()
                )
                .searchedQuery("openai gpt")
                .windowComplete(true)
                .build()

        val roundtrippedPaginatedTweets =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(paginatedTweets),
                jacksonTypeRef<PaginatedTweets>(),
            )

        assertThat(roundtrippedPaginatedTweets).isEqualTo(paginatedTweets)
    }

    @Test
    fun readsAdditionalFields() {
        val jsonMapper = jsonMapper()

        val paginatedTweets0 =
            jsonMapper.readValue(
                """{"skipped":[]}""",
                jacksonTypeRef<PaginatedTweets>(),
            )
        assertThat(paginatedTweets0.skipped()).isNotNull()
        assertThat(jsonMapper.readTree(jsonMapper.writeValueAsString(paginatedTweets0)))
            .isEqualTo(jsonMapper.readTree("""{"skipped":[]}"""))
    }

    @Test
    fun keepsAdditionalFieldsOptional() {
        val paginatedTweets0 =
            PaginatedTweets.builder()
                .hasNextPage(JsonMissing.of())
                .nextCursor(JsonMissing.of())
                .tweets(JsonMissing.of())
                .build()
        assertThat(paginatedTweets0.skipped()).isNull()
    }

    @Test
    fun batchPreservesOrderAndDistinguishesMissingFromEmptyLists() {
        val mapper = jsonMapper()
        val ids = mutableListOf("91", "17")
        val page =
            PaginatedTweets.Batch.builder()
                .hasNextPage(false)
                .nextCursor("")
                .tweets(emptyList())
                .failedIds(ids)
                .unprocessedIds(emptyList())
                .build()
        ids.clear()
        val json = mapper.writeValueAsString(page)
        val copy = mapper.readValue(json, jacksonTypeRef<PaginatedTweets.Batch>())
        assertThat(copy).isEqualTo(page)
        assertThat(copy.toBuilder().additionalProperties(emptyMap()).build()).isEqualTo(page)
        val withoutFailures = copy.toBuilder().failedIds(JsonMissing.of()).build()
        assertThat(withoutFailures.failedIds()).isNull()
        assertThat(withoutFailures.unprocessedIds()).isEmpty()
        assertThat(copy.failedIds()).containsExactly("91", "17")
        assertThat(copy.unprocessedIds()).isEmpty()
        assertThat(json.split("failed_ids")).hasSize(2)
        assertThat(json.split("unprocessed_ids")).hasSize(2)
        val full =
            mapper.readValue(
                """{"has_next_page":false,"next_cursor":"","tweets":[]}""",
                jacksonTypeRef<PaginatedTweets.Batch>(),
            )
        assertThat(full.validate().failedIds()).isNull()
        assertThat(full.unprocessedIds()).isNull()
    }

    @Test
    fun batchRejectsMalformedIdsAndRetainsUnrecognizedFields() {
        val mapper = jsonMapper()
        val json =
            """{"has_next_page":false,"next_cursor":"","tweets":[],"failed_ids":[1],"unprocessed_ids":"no","future":true}"""
        val batch = mapper.readValue(json, jacksonTypeRef<PaginatedTweets.Batch>())
        assertThat(batch.isValid()).isFalse()
        val ordinaryPage = mapper.readValue(json, jacksonTypeRef<PaginatedTweets>())
        assertThat(ordinaryPage.isValid()).isTrue()
        assertThat(ordinaryPage._additionalProperties())
            .containsKeys("failed_ids", "unprocessed_ids")
        assertThat(batch._failedIds().asUnknown()).isNotNull()
        assertThat(batch._unprocessedIds().asUnknown()).isNotNull()
        assertThat(batch._additionalProperties().keys).containsExactly("future")
        assertThat(mapper.readTree(mapper.writeValueAsString(batch.toBuilder().build())))
            .isEqualTo(mapper.readTree(json))
    }
}
