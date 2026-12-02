// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.models

import com.x_twitter_scraper.api.core.jsonMapper
import com.x_twitter_scraper.api.models.x.XGetNotificationsResponse
import com.x_twitter_scraper.api.models.x.XGetTrendsHistoryResponse
import com.x_twitter_scraper.api.models.x.analysis.TweetAnalysisPage
import com.x_twitter_scraper.api.models.x.bookmarks.BookmarkRetrieveFoldersResponse
import com.x_twitter_scraper.api.models.x.communitynotes.CommunityNoteListContributorDeletedNotesResponse
import com.x_twitter_scraper.api.models.x.communitynotes.CommunityNoteListContributorNotesResponse
import com.x_twitter_scraper.api.models.x.dm.DmRetrieveHistoryResponse
import com.x_twitter_scraper.api.models.x.jobs.JobSearchResponse
import com.x_twitter_scraper.api.models.x.lists.ListRetrieveSearchResponse
import com.x_twitter_scraper.api.models.x.spaces.SpaceSearchResponse
import com.x_twitter_scraper.api.models.x.sports.SportsGamePosts
import com.x_twitter_scraper.api.models.x.tweets.TweetGetRepliesResponse
import com.x_twitter_scraper.api.models.x.tweets.TweetGetRetweeterIdsResponse
import com.x_twitter_scraper.api.models.x.tweets.TweetSearchResponse.TweetSearchCoverageResponse
import com.x_twitter_scraper.api.models.x.users.UserRetrieveFollowerIdsResponse
import com.x_twitter_scraper.api.models.x.users.UserRetrieveFollowersResponse.UserListCoverageResponse as FollowersCoverage
import com.x_twitter_scraper.api.models.x.users.UserRetrieveFollowingIdsResponse
import com.x_twitter_scraper.api.models.x.users.UserRetrieveFollowingResponse.UserListCoverageResponse as FollowingCoverage
import com.x_twitter_scraper.api.models.x.users.UserRetrieveListMembershipsResponse
import com.x_twitter_scraper.api.models.x.users.UserRetrieveListsResponse
import com.x_twitter_scraper.api.models.x.users.UserRetrieveVerifiedFollowersResponse.UserListCoverageResponse as VerifiedFollowersCoverage
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource

internal class PageNextStepTest {

    class Page<T : Any>(private val type: Class<T>, private val nextStep: (T) -> String?) {

        fun read(json: String): String? = nextStep(jsonMapper().readValue(json, type))

        override fun toString(): String = type.simpleName
    }

    @ParameterizedTest
    @MethodSource("pages")
    fun readsNextStepOnAPageWithMore(page: Page<*>) {
        assertThat(page.read(MORE)).isEqualTo(STEP)
    }

    @ParameterizedTest
    @MethodSource("pages")
    fun readsNoNextStepOnALastPage(page: Page<*>) {
        assertThat(page.read(LAST)).isNull()
    }

    @Test
    fun writesNextStepBackUnderItsWireName() {
        val page =
            PaginatedTweets.builder()
                .hasNextPage(true)
                .nextCursor("DAACCgACGRElMJcAAA")
                .tweets(listOf())
                .nextStep(STEP)
                .build()

        val json = jsonMapper().writeValueAsString(page)

        assertThat(json).contains("\"next_step\":\"$STEP\"")
        assertThat(jsonMapper().readValue(json, PaginatedTweets::class.java)).isEqualTo(page)
        assertThat(page.toBuilder().build().nextStep()).isEqualTo(STEP)
    }

    companion object {

        private const val STEP =
            "Send the same request again with cursor set to next_cursor to get the next page."

        private val MORE =
            """{"has_next_page":true,"next_cursor":"DAACCgACGRElMJcAAA","next_step":"$STEP"}"""

        private const val LAST = """{"has_next_page":false,"next_cursor":""}"""

        private inline fun <reified T : Any> page(noinline nextStep: (T) -> String?) =
            Page(T::class.java, nextStep)

        @JvmStatic
        fun pages(): List<Page<*>> =
            listOf(
                page<PaginatedTweets> { it.nextStep() },
                page<PaginatedUsers> { it.nextStep() },
                page<CommunityPage> { it.nextStep() },
                page<XGetNotificationsResponse> { it.nextStep() },
                page<XGetTrendsHistoryResponse> { it.nextStep() },
                page<BookmarkRetrieveFoldersResponse> { it.nextStep() },
                page<CommunityNoteListContributorDeletedNotesResponse> { it.nextStep() },
                page<CommunityNoteListContributorNotesResponse> { it.nextStep() },
                page<DmRetrieveHistoryResponse> { it.nextStep() },
                page<JobSearchResponse> { it.nextStep() },
                page<ListRetrieveSearchResponse> { it.nextStep() },
                page<SpaceSearchResponse> { it.nextStep() },
                page<SportsGamePosts> { it.nextStep() },
                page<TweetGetRepliesResponse> { it.nextStep() },
                page<TweetGetRetweeterIdsResponse> { it.nextStep() },
                page<TweetSearchCoverageResponse> { it.nextStep() },
                page<UserRetrieveFollowerIdsResponse> { it.nextStep() },
                page<FollowersCoverage> { it.nextStep() },
                page<UserRetrieveFollowingIdsResponse> { it.nextStep() },
                page<FollowingCoverage> { it.nextStep() },
                page<UserRetrieveListMembershipsResponse> { it.nextStep() },
                page<UserRetrieveListsResponse> { it.nextStep() },
                page<VerifiedFollowersCoverage> { it.nextStep() },
                page<TweetAnalysisPage> { it.nextStep() },
            )
    }
}
