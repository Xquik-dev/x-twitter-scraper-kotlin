// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.x_twitter_scraper.api.core.jsonMapper
import com.x_twitter_scraper.api.models.account.AccountClearXIdentityParams
import com.x_twitter_scraper.api.models.account.AccountClearXIdentityResponse
import com.x_twitter_scraper.api.models.account.AccountRetrieveResponse
import com.x_twitter_scraper.api.models.credits.CreditRetrieveTopupStatusResponse
import com.x_twitter_scraper.api.models.credits.CreditTopupBalanceResponse
import com.x_twitter_scraper.api.models.draws.DrawExportParams
import com.x_twitter_scraper.api.models.extractions.ExtractionExportResultsParams
import com.x_twitter_scraper.api.models.x.XGetArticleResponse
import com.x_twitter_scraper.api.models.x.accounts.AccountReauthParams
import com.x_twitter_scraper.api.models.x.communities.CommunityCreateResponse
import com.x_twitter_scraper.api.models.x.communities.CommunityDeleteResponse
import com.x_twitter_scraper.api.models.x.communities.CommunityRetrieveInfoResponse
import com.x_twitter_scraper.api.models.x.communities.join.JoinCreateResponse
import com.x_twitter_scraper.api.models.x.communities.join.JoinDeleteAllResponse
import com.x_twitter_scraper.api.models.x.dm.DmDeleteMessageResponse
import com.x_twitter_scraper.api.models.x.dm.DmSendResponse
import com.x_twitter_scraper.api.models.x.media.MediaUploadResponse
import com.x_twitter_scraper.api.models.x.profile.ProfileUpdateAvatarResponse
import com.x_twitter_scraper.api.models.x.profile.ProfileUpdateBannerResponse
import com.x_twitter_scraper.api.models.x.profile.ProfileUpdateResponse
import com.x_twitter_scraper.api.models.x.sports.SportsGamePosts
import com.x_twitter_scraper.api.models.x.tweets.TweetAuthor
import com.x_twitter_scraper.api.models.x.tweets.TweetCreateResponse
import com.x_twitter_scraper.api.models.x.tweets.TweetDeleteResponse
import com.x_twitter_scraper.api.models.x.tweets.TweetDetail
import com.x_twitter_scraper.api.models.x.tweets.TweetGetRepliesResponse
import com.x_twitter_scraper.api.models.x.tweets.TweetSearchResponse
import com.x_twitter_scraper.api.models.x.tweets.bookmark.BookmarkCreateResponse
import com.x_twitter_scraper.api.models.x.tweets.bookmark.BookmarkDeleteResponse
import com.x_twitter_scraper.api.models.x.tweets.like.LikeCreateResponse
import com.x_twitter_scraper.api.models.x.tweets.like.LikeDeleteResponse
import com.x_twitter_scraper.api.models.x.tweets.retweet.RetweetCreateResponse
import com.x_twitter_scraper.api.models.x.tweets.retweet.RetweetDeleteResponse
import com.x_twitter_scraper.api.models.x.users.AuditedFollower
import com.x_twitter_scraper.api.models.x.users.FollowerAudit
import com.x_twitter_scraper.api.models.x.users.FollowerClass
import com.x_twitter_scraper.api.models.x.users.UserRemoveFollowerResponse
import com.x_twitter_scraper.api.models.x.users.block.BlockCreateResponse
import com.x_twitter_scraper.api.models.x.users.block.BlockDeleteResponse
import com.x_twitter_scraper.api.models.x.users.follow.FollowCreateResponse
import com.x_twitter_scraper.api.models.x.users.follow.FollowDeleteAllResponse
import com.x_twitter_scraper.api.models.x.users.mute.MuteCreateResponse
import com.x_twitter_scraper.api.models.x.users.mute.MuteDeleteResponse
import com.x_twitter_scraper.api.models.x.writeactions.WriteActionRetrieveResponse
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OpenApiParity0158baabTest {

    private val mapper = jsonMapper()

    @Test
    fun exportFormatsIncludeHtmlAndReauthAcceptsManualUnlockConfirmed() {
        assertThat(DrawExportParams.Format.HTML.asString()).isEqualTo("html")
        assertThat(DrawExportParams.Format.HTML.known())
            .isEqualTo(DrawExportParams.Format.Known.HTML)
        assertThat(DrawExportParams.Format.HTML.value())
            .isEqualTo(DrawExportParams.Format.Value.HTML)
        assertThat(ExtractionExportResultsParams.Format.HTML.asString()).isEqualTo("html")
        assertThat(ExtractionExportResultsParams.Format.HTML.known())
            .isEqualTo(ExtractionExportResultsParams.Format.Known.HTML)
        assertThat(ExtractionExportResultsParams.Format.HTML.value())
            .isEqualTo(ExtractionExportResultsParams.Format.Value.HTML)

        val reauth =
            AccountReauthParams.builder()
                .id("acc_1")
                .password("secret")
                .manualUnlockConfirmed(true)
                .build()
        assertThat(reauth.manualUnlockConfirmed()).isTrue()
        assertThat(reauth._manualUnlockConfirmed().asKnown()).isTrue()
        assertThat(reauth.toBuilder().build()).isEqualTo(reauth)
        assertThat(reauth._body().validate()).isSameAs(reauth._body())
    }

    @Test
    fun creditTopupPollingFieldsRoundtrip() {
        val topup =
            CreditTopupBalanceResponse.builder()
                .redirectUrl("https://xquik.com/topup/1")
                .url("https://xquik.com/topup/1")
                .chargedCurrency(Currency.USD)
                .chargedMinorUnits(1000L)
                .statusUrl("https://xquik.com/api/v1/credits/topup/status?session=1")
                .status(CreditTopupBalanceResponse.Status.PROCESSING)
                .pollAfterSeconds(2L)
                .maxPollAttempts(5L)
                .grantVisible(false)
                .build()
        val topupRoundtrip =
            mapper.readValue(
                mapper.writeValueAsString(topup),
                jacksonTypeRef<CreditTopupBalanceResponse>(),
            )
        assertThat(topupRoundtrip).isEqualTo(topup)
        assertThat(topupRoundtrip.status()?.known())
            .isEqualTo(CreditTopupBalanceResponse.Status.Known.PROCESSING)
        assertThat(topupRoundtrip.pollAfterSeconds()).isEqualTo(2L)
        assertThat(topupRoundtrip.maxPollAttempts()).isEqualTo(5L)
        assertThat(topupRoundtrip.grantVisible()).isFalse()
        assertThat(topupRoundtrip.validate()).isSameAs(topupRoundtrip)

        val status =
            CreditRetrieveTopupStatusResponse.builder()
                .status(CreditRetrieveTopupStatusResponse.Status.PAID)
                .pollAfterSeconds(null)
                .maxPollAttempts(0L)
                .grantVisible(true)
                .build()
        val statusRoundtrip =
            mapper.readValue(
                mapper.writeValueAsString(status),
                jacksonTypeRef<CreditRetrieveTopupStatusResponse>(),
            )
        assertThat(statusRoundtrip).isEqualTo(status)
        assertThat(statusRoundtrip.pollAfterSeconds()).isNull()
        assertThat(statusRoundtrip.maxPollAttempts()).isEqualTo(0L)
        assertThat(statusRoundtrip.grantVisible()).isTrue()
        assertThat(statusRoundtrip.validate()).isSameAs(statusRoundtrip)
    }

    @Test
    fun followerAuditUnknownCountsAndErrorParityFields() {
        val follower =
            AuditedFollower.builder()
                .class_(FollowerClass.LIKELY_REAL)
                .followers(0L)
                .following(0L)
                .id("1")
                .likes(0L)
                .name("Alice")
                .position(1L)
                .posts(0L)
                .score(10L)
                .signals(listOf())
                .unknownCounts(listOf(AuditedFollower.UnknownCount.FOLLOWERS))
                .addUnknownCount(AuditedFollower.UnknownCount.POSTS)
                .userName("alice")
                .build()
        assertThat(follower.unknownCounts())
            .containsExactly(
                AuditedFollower.UnknownCount.FOLLOWERS,
                AuditedFollower.UnknownCount.POSTS,
            )
        assertThat(follower.validate()).isSameAs(follower)

        val signal =
            FollowerAudit.Signal.builder()
                .count(2L)
                .id("no_posts")
                .percent(10.0)
                .points(15L)
                .unknownCounts(listOf(FollowerAudit.Signal.UnknownCount.LISTED))
                .addUnknownCount(FollowerAudit.Signal.UnknownCount.POSTS)
                .build()
        assertThat(signal.unknownCounts())
            .containsExactly(
                FollowerAudit.Signal.UnknownCount.LISTED,
                FollowerAudit.Signal.UnknownCount.POSTS,
            )
        assertThat(signal.validate()).isSameAs(signal)

        val structured =
            Error.InnerError.StructuredError.builder()
                .code(Error.InnerError.StructuredError.Code.X_NO_FREE_CONNECTION)
                .message("All connections busy")
                .type(Error.InnerError.StructuredError.Type.RATE_LIMIT_ERROR)
                .retryAfter(30L)
                .build()
        assertThat(structured.retryAfter()).isEqualTo(30L)
        assertThat(structured.code().known())
            .isEqualTo(Error.InnerError.StructuredError.Code.Known.X_NO_FREE_CONNECTION)
        assertThat(structured.validate()).isSameAs(structured)
        assertThat(Error.InnerError.LegacyErrorCode.WINDOW_UNREAD.asString())
            .isEqualTo("window_unread")
        assertThat(Error.InnerError.LegacyErrorCode.X_DM_ENCRYPTION_REQUIRED.asString())
            .isEqualTo("x_dm_encryption_required")
        assertThat(Error.InnerError.LegacyErrorCode.X_DM_PASSCODE_REQUIRED.asString())
            .isEqualTo("x_dm_passcode_required")
        assertThat(Error.InnerError.LegacyErrorCode.X_NO_FREE_CONNECTION.asString())
            .isEqualTo("x_no_free_connection")
    }

    @Test
    fun paginatedCompleteTweetAndProfileFailedFields() {
        val page =
            PaginatedTweets.builder()
                .hasNextPage(false)
                .nextCursor("")
                .tweets(listOf())
                .complete(false)
                .build()
        assertThat(page.complete()).isFalse()
        assertThat(page.validate()).isSameAs(page)

        val sports =
            SportsGamePosts.builder()
                .hasNextPage(false)
                .nextCursor("")
                .tweets(listOf())
                .query(null)
                .complete(false)
                .build()
        assertThat(sports.complete()).isFalse()
        assertThat(sports.validate()).isSameAs(sports)

        val replies =
            TweetGetRepliesResponse.builder()
                .hasNextPage(false)
                .nextCursor("")
                .tweets(listOf())
                .complete(false)
                .build()
        assertThat(replies.complete()).isFalse()
        assertThat(replies.validate()).isSameAs(replies)

        val coverage =
            mapper.readValue(
                """{"complete":false,"has_next_page":false,"next_cursor":"","tweets":[]}""",
                jacksonTypeRef<TweetSearchResponse.TweetSearchCoverageResponse>(),
            )
        assertThat(coverage.complete()).isFalse()

        val tweet =
            SearchTweet.builder()
                .id("1")
                .text("hi")
                .bookmarkCount(0L)
                .likeCount(0L)
                .quoteCount(0L)
                .replyCount(0L)
                .retweetCount(0L)
                .viewCount(0L)
                .failedFields(listOf("article"))
                .isCopy(true)
                .build()
        assertThat(tweet.failedFields()).containsExactly("article")
        assertThat(tweet.isCopy()).isTrue()

        val embedded =
            EmbeddedTweet.builder()
                .id("1")
                .text("hi")
                .bookmarkCount(0L)
                .likeCount(0L)
                .quoteCount(0L)
                .replyCount(0L)
                .retweetCount(0L)
                .viewCount(0L)
                .failedFields(listOf("article"))
                .isCopy(false)
                .build()
        assertThat(embedded.failedFields()).containsExactly("article")
        assertThat(embedded.isCopy()).isFalse()

        val detail =
            TweetDetail.builder()
                .id("1")
                .text("hi")
                .bookmarkCount(0L)
                .likeCount(0L)
                .quoteCount(0L)
                .replyCount(0L)
                .retweetCount(0L)
                .viewCount(0L)
                .failedFields(listOf("card"))
                .isCopy(true)
                .build()
        assertThat(detail.failedFields()).containsExactly("card")
        assertThat(detail.isCopy()).isTrue()

        val article = XGetArticleResponse.Article.builder().failedFields(listOf("cover")).build()
        assertThat(article.failedFields()).containsExactly("cover")

        val profile =
            UserProfile.builder()
                .id("1")
                .name("Alice")
                .username("alice")
                .failedFields(listOf("bio"))
                .build()
        assertThat(profile.failedFields()).containsExactly("bio")

        val author =
            TweetAuthor.builder()
                .id("1")
                .name("Alice")
                .username("alice")
                .failedFields(listOf("bio"))
                .build()
        assertThat(author.failedFields()).containsExactly("bio")

        val creator =
            CommunityRetrieveInfoResponse.Community.Creator.builder()
                .id("1")
                .username("alice")
                .verified(true)
                .failedFields(listOf("bio"))
                .build()
        assertThat(creator.failedFields()).containsExactly("bio")

        val clearParams = AccountClearXIdentityParams.none()
        val clearResponse = AccountClearXIdentityResponse.builder().build()
        assertThat(clearParams).isNotNull()
        assertThat(clearResponse.isValid()).isTrue()
        val rates =
            AccountRetrieveResponse.MonitorBilling.CreditsPerMonitorHour.builder()
                .account("40")
                .keyword("60")
                .post("40")
                .build()
        assertThat(rates.validate()).isSameAs(rates)
        assertThat(rates.toBuilder().build()).isEqualTo(rates)
    }

    @Test
    fun writeActionResponsesReadSignInCreditsAndTargetProfileFields() {
        val billingJson =
            """{"charged":true,"chargedCredits":"12","plannedCredits":"12","status":"charged","signInCredits":"10"}"""
        val targetJson =
            """{"id":"42","type":"user","affiliatesHighlightedLabel":{"description":"Acme"},"isBlueVerified":true,"name":"Alice","profilePicture":"https://example.com/a.jpg","username":"alice","verifiedType":"Business"}"""
        val classes =
            listOf(
                CommunityCreateResponse::class.java,
                CommunityDeleteResponse::class.java,
                JoinCreateResponse::class.java,
                JoinDeleteAllResponse::class.java,
                DmDeleteMessageResponse::class.java,
                DmSendResponse::class.java,
                MediaUploadResponse::class.java,
                ProfileUpdateAvatarResponse::class.java,
                ProfileUpdateBannerResponse::class.java,
                ProfileUpdateResponse::class.java,
                TweetCreateResponse::class.java,
                TweetDeleteResponse::class.java,
                BookmarkCreateResponse::class.java,
                BookmarkDeleteResponse::class.java,
                LikeCreateResponse::class.java,
                LikeDeleteResponse::class.java,
                RetweetCreateResponse::class.java,
                RetweetDeleteResponse::class.java,
                UserRemoveFollowerResponse::class.java,
                BlockCreateResponse::class.java,
                BlockDeleteResponse::class.java,
                FollowCreateResponse::class.java,
                FollowDeleteAllResponse::class.java,
                MuteCreateResponse::class.java,
                MuteDeleteResponse::class.java,
                WriteActionRetrieveResponse::class.java,
            )

        for (responseClass in classes) {
            val billingClass = responseClass.declaredClasses.single { it.simpleName == "Billing" }
            val targetClass = responseClass.declaredClasses.single { it.simpleName == "Target" }

            val billing = mapper.readValue(billingJson, billingClass)
            assertThat(billingClass.getMethod("signInCredits").invoke(billing)).isEqualTo("10")
            billingClass.getMethod("_signInCredits").invoke(billing)
            billingClass.getMethod("validate").invoke(billing)
            val billingCopy =
                billingClass.getMethod("toBuilder").invoke(billing).let { builder ->
                    builder.javaClass
                        .getMethod("signInCredits", String::class.java)
                        .invoke(builder, "10")
                    builder.javaClass.getMethod("build").invoke(builder)
                }
            assertThat(billingCopy).isEqualTo(billing)
            assertThat(billingCopy.hashCode()).isEqualTo(billing.hashCode())
            assertThat(billingCopy.toString()).contains("signInCredits")

            val target = mapper.readValue(targetJson, targetClass)
            assertThat(targetClass.getMethod("isBlueVerified").invoke(target)).isEqualTo(true)
            assertThat(targetClass.getMethod("name").invoke(target)).isEqualTo("Alice")
            assertThat(targetClass.getMethod("profilePicture").invoke(target))
                .isEqualTo("https://example.com/a.jpg")
            assertThat(targetClass.getMethod("username").invoke(target)).isEqualTo("alice")
            assertThat(targetClass.getMethod("verifiedType").invoke(target)).isEqualTo("Business")
            assertThat(targetClass.getMethod("affiliatesHighlightedLabel").invoke(target))
                .isNotNull()
            targetClass.getMethod("_affiliatesHighlightedLabel").invoke(target)
            targetClass.getMethod("_isBlueVerified").invoke(target)
            targetClass.getMethod("_name").invoke(target)
            targetClass.getMethod("_profilePicture").invoke(target)
            targetClass.getMethod("_username").invoke(target)
            targetClass.getMethod("_verifiedType").invoke(target)
            targetClass.getMethod("validate").invoke(target)
            val targetCopy =
                targetClass.getMethod("toBuilder").invoke(target).let { builder ->
                    builder.javaClass
                        .getMethod("isBlueVerified", Boolean::class.javaPrimitiveType)
                        .invoke(builder, true)
                    builder.javaClass.getMethod("name", String::class.java).invoke(builder, "Alice")
                    builder.javaClass
                        .getMethod("profilePicture", String::class.java)
                        .invoke(builder, "https://example.com/a.jpg")
                    builder.javaClass
                        .getMethod("username", String::class.java)
                        .invoke(builder, "alice")
                    builder.javaClass
                        .getMethod("verifiedType", String::class.java)
                        .invoke(builder, "Business")
                    builder.javaClass.getMethod("build").invoke(builder)
                }
            assertThat(targetCopy).isEqualTo(target)
            assertThat(targetCopy.hashCode()).isEqualTo(target.hashCode())
            assertThat(targetCopy.toString()).contains("verifiedType")
        }
    }
}
