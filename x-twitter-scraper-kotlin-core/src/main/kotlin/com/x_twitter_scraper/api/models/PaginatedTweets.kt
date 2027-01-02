// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.models

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.x_twitter_scraper.api.core.ExcludeMissing
import com.x_twitter_scraper.api.core.JsonField
import com.x_twitter_scraper.api.core.JsonMissing
import com.x_twitter_scraper.api.core.JsonValue
import com.x_twitter_scraper.api.core.checkKnown
import com.x_twitter_scraper.api.core.checkRequired
import com.x_twitter_scraper.api.core.toImmutable
import com.x_twitter_scraper.api.errors.XTwitterScraperInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects

/**
 * Follow next_cursor while the response reports more pages. A page can hold fewer rows than its
 * limit & still report more. That report decides, not the row count. A page can be empty & still
 * report more, filtered or not. Automatic search, user Tweet & reply coverage keeps shape, filters,
 * aliases & billing. Unprefixed cursors are legacy.
 */
open class PaginatedTweets
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val hasNextPage: JsonField<Boolean>,
    private val nextCursor: JsonField<String>,
    private val nextStep: JsonField<String>,
    private val tweets: JsonField<List<SearchTweet>>,
    private val filteredCount: JsonField<Long>,
    private val readBackTo: JsonField<OffsetDateTime>,
    private val searchContext: JsonField<SearchContext>,
    private val searchedQuery: JsonField<String>,
    private val hiddenTimeline: JsonField<Boolean>,
    private val endReason: JsonField<CoverageEndReason>,
    private val windowComplete: JsonField<Boolean>,
    private val complete: JsonField<Boolean>,
    private val skipped: JsonField<List<Skipped>>,
    private val topicFilter: JsonField<TopicFilterSummary>,
    private val imageFilter: JsonField<ImageFilterSummary>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("has_next_page")
        @ExcludeMissing
        hasNextPage: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("next_cursor")
        @ExcludeMissing
        nextCursor: JsonField<String> = JsonMissing.of(),
        @JsonProperty("next_step") @ExcludeMissing nextStep: JsonField<String> = JsonMissing.of(),
        @JsonProperty("tweets")
        @ExcludeMissing
        tweets: JsonField<List<SearchTweet>> = JsonMissing.of(),
        @JsonProperty("filtered_count")
        @ExcludeMissing
        filteredCount: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("readBackTo")
        @ExcludeMissing
        readBackTo: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("searchContext")
        @ExcludeMissing
        searchContext: JsonField<SearchContext> = JsonMissing.of(),
        @JsonProperty("searchedQuery")
        @ExcludeMissing
        searchedQuery: JsonField<String> = JsonMissing.of(),
        @JsonProperty("hiddenTimeline")
        @ExcludeMissing
        hiddenTimeline: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("endReason")
        @ExcludeMissing
        endReason: JsonField<CoverageEndReason> = JsonMissing.of(),
        @JsonProperty("windowComplete")
        @ExcludeMissing
        windowComplete: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("complete") @ExcludeMissing complete: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("skipped")
        @ExcludeMissing
        skipped: JsonField<List<Skipped>> = JsonMissing.of(),
        @JsonProperty("topicFilter")
        @ExcludeMissing
        topicFilter: JsonField<TopicFilterSummary> = JsonMissing.of(),
        @JsonProperty("imageFilter")
        @ExcludeMissing
        imageFilter: JsonField<ImageFilterSummary> = JsonMissing.of(),
    ) : this(
        hasNextPage,
        nextCursor,
        nextStep,
        tweets,
        filteredCount,
        readBackTo,
        searchContext,
        searchedQuery,
        hiddenTimeline,
        endReason,
        windowComplete,
        complete,
        skipped,
        topicFilter,
        imageFilter,
        mutableMapOf(),
    )

    /**
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null.
     */
    fun hasNextPage(): Boolean = hasNextPage.getRequired("has_next_page")

    /**
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null.
     */
    fun nextCursor(): String = nextCursor.getRequired("next_cursor")

    /**
     * What to do next. Only a page with more pages has it, and a final page leaves it out.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun nextStep(): String? = nextStep.getNullable("next_step")

    /**
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null.
     */
    fun tweets(): List<SearchTweet> = tweets.getRequired("tweets")

    /**
     * Whole number from 0.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun filteredCount(): Long? = filteredCount.getNullable("filtered_count")

    /**
     * How far back a filtered Latest search has read, in UTC. Xquik checked every newer post, so an
     * empty page still moves this time back.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun readBackTo(): OffsetDateTime? = readBackTo.getNullable("readBackTo")

    /**
     * What X shows beside a search's posts that is the same for every reader. Present on a search
     * for a cashtag X has a card for, such as $BTC.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun searchContext(): SearchContext? = searchContext.getNullable("searchContext")

    /**
     * Search q as X ran it, when Xquik fixed it.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun searchedQuery(): String? = searchedQuery.getNullable("searchedQuery")

    /**
     * Present on an empty last page when X shows this account's timeline to nobody. The page is
     * empty because of that, so it doesn't mean the account posted nothing. A retry returns the
     * same page.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun hiddenTimeline(): Boolean? = hiddenTimeline.getNullable("hiddenTimeline")

    /**
     * Present on a last page that X cut short. `stalled` means X returned no new results 2 times in
     * a row, 30 s apart. The list may hold more. Read it again later without cursor.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun endReason(): CoverageEndReason? = endReason.getNullable("endReason")

    /**
     * Present on a last page whose sources all read past its start time.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun windowComplete(): Boolean? = windowComplete.getNullable("windowComplete")

    /**
     * False when X cut the read short before returning every matching post.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun complete(): Boolean? = complete.getNullable("complete")

    /**
     * Returns the raw JSON value of [hasNextPage].
     *
     * Unlike [hasNextPage], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("has_next_page")
    @ExcludeMissing
    fun _hasNextPage(): JsonField<Boolean> = hasNextPage

    /**
     * Returns the raw JSON value of [nextCursor].
     *
     * Unlike [nextCursor], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("next_cursor") @ExcludeMissing fun _nextCursor(): JsonField<String> = nextCursor

    /**
     * Returns the raw JSON value of [nextStep].
     *
     * Unlike [nextStep], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("next_step") @ExcludeMissing fun _nextStep(): JsonField<String> = nextStep

    /**
     * Returns the raw JSON value of [tweets].
     *
     * Unlike [tweets], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tweets") @ExcludeMissing fun _tweets(): JsonField<List<SearchTweet>> = tweets

    /**
     * Returns the raw JSON value of [filteredCount].
     *
     * Unlike [filteredCount], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("filtered_count")
    @ExcludeMissing
    fun _filteredCount(): JsonField<Long> = filteredCount

    /**
     * Returns the raw JSON value of [readBackTo].
     *
     * Unlike [readBackTo], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("readBackTo")
    @ExcludeMissing
    fun _readBackTo(): JsonField<OffsetDateTime> = readBackTo

    /**
     * Returns the raw JSON value of [searchContext].
     *
     * Unlike [searchContext], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("searchContext")
    @ExcludeMissing
    fun _searchContext(): JsonField<SearchContext> = searchContext

    /**
     * Returns the raw JSON value of [searchedQuery].
     *
     * Unlike [searchedQuery], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("searchedQuery")
    @ExcludeMissing
    fun _searchedQuery(): JsonField<String> = searchedQuery

    /**
     * Returns the raw JSON value of [hiddenTimeline].
     *
     * Unlike [hiddenTimeline], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("hiddenTimeline")
    @ExcludeMissing
    fun _hiddenTimeline(): JsonField<Boolean> = hiddenTimeline

    /**
     * Returns the raw JSON value of [endReason].
     *
     * Unlike [endReason], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("endReason")
    @ExcludeMissing
    fun _endReason(): JsonField<CoverageEndReason> = endReason

    /**
     * Returns the raw JSON value of [windowComplete].
     *
     * Unlike [windowComplete], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("windowComplete")
    @ExcludeMissing
    fun _windowComplete(): JsonField<Boolean> = windowComplete

    /**
     * Returns the raw JSON value of [complete].
     *
     * Unlike [complete], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("complete") @ExcludeMissing fun _complete(): JsonField<Boolean> = complete

    /** @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type. */
    fun skipped(): List<Skipped>? = skipped.getNullable("skipped")

    /**
     * Returns the raw JSON value of [skipped].
     *
     * Unlike [skipped], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("skipped") @ExcludeMissing fun _skipped(): JsonField<List<Skipped>> = skipped

    /**
     * What the topic filter asked & how many posts it kept. Present when the request sent topic.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun topicFilter(): TopicFilterSummary? = topicFilter.getNullable("topicFilter")

    /**
     * Returns the raw JSON value of [topicFilter].
     *
     * Unlike [topicFilter], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("topicFilter")
    @ExcludeMissing
    fun _topicFilter(): JsonField<TopicFilterSummary> = topicFilter

    /**
     * What the image filter asked & how many posts it kept. Present when the request sent
     * imageShows.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun imageFilter(): ImageFilterSummary? = imageFilter.getNullable("imageFilter")

    /**
     * Returns the raw JSON value of [imageFilter].
     *
     * Unlike [imageFilter], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("imageFilter")
    @ExcludeMissing
    fun _imageFilter(): JsonField<ImageFilterSummary> = imageFilter

    /** IDs to retry after a failed batch lookup, in request order. */
    fun failedIds(): List<String>? = _failedIds().getNullable("failed_ids")

    /** IDs to retry when the account has more credits, in request order. */
    fun unprocessedIds(): List<String>? = _unprocessedIds().getNullable("unprocessed_ids")

    open fun _failedIds(): JsonField<List<String>> = ids("failed_ids")

    open fun _unprocessedIds(): JsonField<List<String>> = ids("unprocessed_ids")

    private fun ids(name: String): JsonField<List<String>> {
        val raw = additionalProperties[name] ?: return JsonMissing.of()
        val values = raw.asArray() ?: return raw
        return JsonField.of(values.map { it.asString() ?: return raw }.toImmutable())
    }

    internal fun asBatch(): Batch = if (this is Batch) this else Batch(this)

    class Batch
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    internal constructor(page: PaginatedTweets) :
        PaginatedTweets(
            page.hasNextPage,
            page.nextCursor,
            page.nextStep,
            page.tweets,
            page.filteredCount,
            page.readBackTo,
            page.searchContext,
            page.searchedQuery,
            page.hiddenTimeline,
            page.endReason,
            page.windowComplete,
            page.complete,
            page.skipped,
            page.topicFilter,
            page.imageFilter,
            page.additionalProperties,
        ) {

        private val failedIds = page._failedIds()
        private val unprocessedIds = page._unprocessedIds()

        @JsonProperty("failed_ids")
        @ExcludeMissing
        override fun _failedIds(): JsonField<List<String>> = failedIds

        @JsonProperty("unprocessed_ids")
        @ExcludeMissing
        override fun _unprocessedIds(): JsonField<List<String>> = unprocessedIds

        @JsonAnyGetter
        @ExcludeMissing
        override fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(
                super._additionalProperties() - "failed_ids" - "unprocessed_ids"
            )

        internal override fun validity(): Int =
            super.validity() +
                (failedIds.asKnown()?.size ?: 0) +
                (unprocessedIds.asKnown()?.size ?: 0)

        override fun toString() =
            "Batch{page=${super.toString()}, failedIds=$failedIds, unprocessedIds=$unprocessedIds}"

        companion object {
            @JvmStatic fun builder() = Builder().apply { batch = true }
        }
    }

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    open fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [PaginatedTweets].
         *
         * The following fields are required:
         * ```kotlin
         * .hasNextPage()
         * .nextCursor()
         * .tweets()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [PaginatedTweets]. */
    class Builder internal constructor() {

        private var hasNextPage: JsonField<Boolean>? = null
        private var nextCursor: JsonField<String>? = null
        private var nextStep: JsonField<String> = JsonMissing.of()
        private var tweets: JsonField<MutableList<SearchTweet>>? = null
        private var filteredCount: JsonField<Long> = JsonMissing.of()
        private var readBackTo: JsonField<OffsetDateTime> = JsonMissing.of()
        private var searchContext: JsonField<SearchContext> = JsonMissing.of()
        private var searchedQuery: JsonField<String> = JsonMissing.of()
        private var hiddenTimeline: JsonField<Boolean> = JsonMissing.of()
        private var endReason: JsonField<CoverageEndReason> = JsonMissing.of()
        private var windowComplete: JsonField<Boolean> = JsonMissing.of()
        private var complete: JsonField<Boolean> = JsonMissing.of()
        private var skipped: JsonField<MutableList<Skipped>>? = null
        private var topicFilter: JsonField<TopicFilterSummary> = JsonMissing.of()
        private var imageFilter: JsonField<ImageFilterSummary> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        private var failedIds: JsonValue = JsonMissing.of()
        private var unprocessedIds: JsonValue = JsonMissing.of()
        internal var batch = false

        internal fun from(paginatedTweets: PaginatedTweets) = apply {
            batch = paginatedTweets is Batch
            hasNextPage = paginatedTweets.hasNextPage
            nextCursor = paginatedTweets.nextCursor
            nextStep = paginatedTweets.nextStep
            tweets = paginatedTweets.tweets.map { it.toMutableList() }
            filteredCount = paginatedTweets.filteredCount
            readBackTo = paginatedTweets.readBackTo
            searchContext = paginatedTweets.searchContext
            searchedQuery = paginatedTweets.searchedQuery
            hiddenTimeline = paginatedTweets.hiddenTimeline
            endReason = paginatedTweets.endReason
            windowComplete = paginatedTweets.windowComplete
            complete = paginatedTweets.complete
            skipped = paginatedTweets.skipped.map { it.toMutableList() }
            topicFilter = paginatedTweets.topicFilter
            imageFilter = paginatedTweets.imageFilter
            additionalProperties = paginatedTweets._additionalProperties().toMutableMap()
            if (batch) {
                failedIds = paginatedTweets.additionalProperties["failed_ids"] ?: JsonMissing.of()
                unprocessedIds =
                    paginatedTweets.additionalProperties["unprocessed_ids"] ?: JsonMissing.of()
            }
        }

        fun hasNextPage(hasNextPage: Boolean) = hasNextPage(JsonField.of(hasNextPage))

        /** Sets [Builder.hasNextPage] to an arbitrary JSON value. */
        fun hasNextPage(hasNextPage: JsonField<Boolean>) = apply { this.hasNextPage = hasNextPage }

        fun nextCursor(nextCursor: String) = nextCursor(JsonField.of(nextCursor))

        /** Sets [Builder.nextCursor] to an arbitrary JSON value. */
        fun nextCursor(nextCursor: JsonField<String>) = apply { this.nextCursor = nextCursor }

        /** What to do next. Only a page with more pages has it, and a final page leaves it out. */
        fun nextStep(nextStep: String) = nextStep(JsonField.of(nextStep))

        /** Sets [Builder.nextStep] to an arbitrary JSON value. */
        fun nextStep(nextStep: JsonField<String>) = apply { this.nextStep = nextStep }

        fun tweets(tweets: List<SearchTweet>) = tweets(JsonField.of(tweets))

        /** Sets [Builder.tweets] to an arbitrary JSON value. */
        fun tweets(tweets: JsonField<List<SearchTweet>>) = apply {
            this.tweets = tweets.map { it.toMutableList() }
        }

        /**
         * Adds a single [SearchTweet] to [tweets].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTweet(tweet: SearchTweet) = apply {
            tweets =
                (tweets ?: JsonField.of(mutableListOf())).also {
                    checkKnown("tweets", it).add(tweet)
                }
        }

        /** Whole number from 0. */
        fun filteredCount(filteredCount: Long) = filteredCount(JsonField.of(filteredCount))

        /** Sets [Builder.filteredCount] to an arbitrary JSON value. */
        fun filteredCount(filteredCount: JsonField<Long>) = apply {
            this.filteredCount = filteredCount
        }

        /**
         * How far back a filtered Latest search has read, in UTC. Xquik checked every newer post,
         * so an empty page still moves this time back.
         */
        fun readBackTo(readBackTo: OffsetDateTime) = readBackTo(JsonField.of(readBackTo))

        /** Sets [Builder.readBackTo] to an arbitrary JSON value. */
        fun readBackTo(readBackTo: JsonField<OffsetDateTime>) = apply {
            this.readBackTo = readBackTo
        }

        /**
         * What X shows beside a search's posts that is the same for every reader. Present on a
         * search for a cashtag X has a card for, such as $BTC.
         */
        fun searchContext(searchContext: SearchContext) = searchContext(JsonField.of(searchContext))

        /** Sets [Builder.searchContext] to an arbitrary JSON value. */
        fun searchContext(searchContext: JsonField<SearchContext>) = apply {
            this.searchContext = searchContext
        }

        /** Search q as X ran it, when Xquik fixed it. */
        fun searchedQuery(searchedQuery: String) = searchedQuery(JsonField.of(searchedQuery))

        /** Sets [Builder.searchedQuery] to an arbitrary JSON value. */
        fun searchedQuery(searchedQuery: JsonField<String>) = apply {
            this.searchedQuery = searchedQuery
        }

        /**
         * Present on an empty last page when X shows this account's timeline to nobody. The page is
         * empty because of that, so it doesn't mean the account posted nothing. A retry returns the
         * same page.
         */
        fun hiddenTimeline(hiddenTimeline: Boolean) = hiddenTimeline(JsonField.of(hiddenTimeline))

        /**
         * Present on a last page that X cut short. `stalled` means X returned no new results 2
         * times in a row, 30 s apart. The list may hold more. Read it again later without cursor.
         */
        fun endReason(endReason: CoverageEndReason) = endReason(JsonField.of(endReason))

        /** Present on a last page whose sources all read past its start time. */
        fun windowComplete(windowComplete: Boolean) = windowComplete(JsonField.of(windowComplete))

        /** Sets [Builder.hiddenTimeline] to an arbitrary JSON value. */
        fun hiddenTimeline(hiddenTimeline: JsonField<Boolean>) = apply {
            this.hiddenTimeline = hiddenTimeline
        }

        /** Sets [Builder.endReason] to an arbitrary JSON value. */
        fun endReason(endReason: JsonField<CoverageEndReason>) = apply {
            this.endReason = endReason
        }

        /** Sets [Builder.windowComplete] to an arbitrary JSON value. */
        fun windowComplete(windowComplete: JsonField<Boolean>) = apply {
            this.windowComplete = windowComplete
        }

        /** False when X cut the read short before returning every matching post. */
        fun complete(complete: Boolean) = complete(JsonField.of(complete))

        /** Sets [Builder.complete] to an arbitrary JSON value. */
        fun complete(complete: JsonField<Boolean>) = apply { this.complete = complete }

        fun skipped(skipped: List<Skipped>) = skipped(JsonField.of(skipped))

        /** Sets [Builder.skipped] to an arbitrary JSON value. */
        fun skipped(skipped: JsonField<List<Skipped>>) = apply {
            this.skipped = skipped.map { it.toMutableList() }
        }

        /** Adds a single [skipped] to [skipped]. */
        fun addSkipped(skipped: Skipped) = apply {
            this.skipped =
                (this.skipped ?: JsonField.of(mutableListOf())).also {
                    checkKnown("skipped", it).add(skipped)
                }
        }

        /**
         * What the topic filter asked & how many posts it kept. Present when the request sent
         * topic.
         */
        fun topicFilter(topicFilter: TopicFilterSummary) = topicFilter(JsonField.of(topicFilter))

        /** Sets [Builder.topicFilter] to an arbitrary JSON value. */
        fun topicFilter(topicFilter: JsonField<TopicFilterSummary>) = apply {
            this.topicFilter = topicFilter
        }

        /**
         * What the image filter asked & how many posts it kept. Present when the request sent
         * imageShows.
         */
        fun imageFilter(imageFilter: ImageFilterSummary) = imageFilter(JsonField.of(imageFilter))

        /** Sets [Builder.imageFilter] to an arbitrary JSON value. */
        fun imageFilter(imageFilter: JsonField<ImageFilterSummary>) = apply {
            this.imageFilter = imageFilter
        }

        fun failedIds(failedIds: List<String>) = failedIds(JsonField.of(failedIds))

        fun failedIds(failedIds: JsonField<List<String>>) = apply {
            batch = true
            this.failedIds = JsonValue.from(failedIds)
        }

        fun unprocessedIds(unprocessedIds: List<String>) =
            unprocessedIds(JsonField.of(unprocessedIds))

        fun unprocessedIds(unprocessedIds: JsonField<List<String>>) = apply {
            batch = true
            this.unprocessedIds = JsonValue.from(unprocessedIds)
        }

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        /**
         * Returns an immutable instance of [PaginatedTweets].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .hasNextPage()
         * .nextCursor()
         * .tweets()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): PaginatedTweets =
            PaginatedTweets(
                    checkRequired("hasNextPage", hasNextPage),
                    checkRequired("nextCursor", nextCursor),
                    nextStep,
                    checkRequired("tweets", tweets).map { it.toImmutable() },
                    filteredCount,
                    readBackTo,
                    searchContext,
                    searchedQuery,
                    hiddenTimeline,
                    endReason,
                    windowComplete,
                    complete,
                    (skipped ?: JsonMissing.of()).map { it.toImmutable() },
                    topicFilter,
                    imageFilter,
                    additionalProperties.toMutableMap().apply {
                        if (!failedIds.isMissing()) put("failed_ids", failedIds)
                        if (!unprocessedIds.isMissing()) put("unprocessed_ids", unprocessedIds)
                    },
                )
                .let { if (batch) it.asBatch() else it }
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws XTwitterScraperInvalidDataException if any value type in this object doesn't match
     *   its expected type.
     */
    fun validate(): PaginatedTweets = apply {
        if (validated) {
            return@apply
        }

        hasNextPage()
        nextCursor()
        nextStep()
        tweets().forEach { it.validate() }
        filteredCount()
        readBackTo()
        searchContext()?.validate()
        searchedQuery()
        hiddenTimeline()
        endReason()?.validate()
        windowComplete()
        complete()
        skipped()?.forEach { it.validate() }
        if (this is Batch) {
            failedIds()
            unprocessedIds()
        }
        topicFilter()?.validate()
        imageFilter()?.validate()
        validated = true
    }

    fun isValid(): Boolean =
        try {
            validate()
            true
        } catch (e: XTwitterScraperInvalidDataException) {
            false
        }

    internal open fun validity(): Int =
        (imageFilter.asKnown()?.validity() ?: 0) +
            (topicFilter.asKnown()?.validity() ?: 0) +
            (skipped.asKnown()?.sumOf { it.validity() } ?: 0) +
            (if (hasNextPage.asKnown() == null) 0 else 1) +
            (if (nextCursor.asKnown() == null) 0 else 1) +
            (if (nextStep.asKnown() == null) 0 else 1) +
            (tweets.asKnown()?.sumOf { it.validity() } ?: 0) +
            (if (filteredCount.asKnown() == null) 0 else 1) +
            (if (readBackTo.asKnown() == null) 0 else 1) +
            (searchContext.asKnown()?.validity() ?: 0) +
            (if (searchedQuery.asKnown() == null) 0 else 1) +
            (if (hiddenTimeline.asKnown() == null) 0 else 1) +
            (endReason.asKnown()?.validity() ?: 0) +
            (if (windowComplete.asKnown() == null) 0 else 1) +
            (if (complete.asKnown() == null) 0 else 1)

    /**
     * What X shows beside a search's posts that is the same for every reader. Present on a search
     * for a cashtag X has a card for, such as $BTC.
     */
    class SearchContext
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val smartTag: JsonField<SmartTag>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("smartTag")
            @ExcludeMissing
            smartTag: JsonField<SmartTag> = JsonMissing.of()
        ) : this(smartTag, mutableMapOf())

        /**
         * X's card for the cashtag the search names.
         *
         * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type or
         *   is unexpectedly missing or null.
         */
        fun smartTag(): SmartTag = smartTag.getRequired("smartTag")

        /**
         * Returns the raw JSON value of [smartTag].
         *
         * Unlike [smartTag], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("smartTag") @ExcludeMissing fun _smartTag(): JsonField<SmartTag> = smartTag

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [SearchContext].
             *
             * The following fields are required:
             * ```kotlin
             * .smartTag()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [SearchContext]. */
        class Builder internal constructor() {

            private var smartTag: JsonField<SmartTag>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(searchContext: SearchContext) = apply {
                smartTag = searchContext.smartTag
                additionalProperties = searchContext.additionalProperties.toMutableMap()
            }

            /** X's card for the cashtag the search names. */
            fun smartTag(smartTag: SmartTag) = smartTag(JsonField.of(smartTag))

            /** Sets [Builder.smartTag] to an arbitrary JSON value. */
            fun smartTag(smartTag: JsonField<SmartTag>) = apply { this.smartTag = smartTag }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [SearchContext].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .smartTag()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): SearchContext =
                SearchContext(
                    checkRequired("smartTag", smartTag),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws XTwitterScraperInvalidDataException if any value type in this object doesn't
         *   match its expected type.
         */
        fun validate(): SearchContext = apply {
            if (validated) {
                return@apply
            }

            smartTag().validate()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: XTwitterScraperInvalidDataException) {
                false
            }

        internal fun validity(): Int = (smartTag.asKnown()?.validity() ?: 0)

        /** X's card for the cashtag the search names. */
        class SmartTag
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val active: JsonField<Boolean>,
            private val supportsOhlc: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("active")
                @ExcludeMissing
                active: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("supportsOhlc")
                @ExcludeMissing
                supportsOhlc: JsonField<Boolean> = JsonMissing.of(),
            ) : this(id, active, supportsOhlc, mutableMapOf())

            /**
             * The ticker X matched.
             *
             * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type
             *   or is unexpectedly missing or null.
             */
            fun id(): String = id.getRequired("id")

            /**
             * Whether X lists the ticker as active.
             *
             * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
             */
            fun active(): Boolean? = active.getNullable("active")

            /**
             * Whether X charts the ticker with open, high, low & close prices.
             *
             * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
             */
            fun supportsOhlc(): Boolean? = supportsOhlc.getNullable("supportsOhlc")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [active].
             *
             * Unlike [active], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("active") @ExcludeMissing fun _active(): JsonField<Boolean> = active

            /**
             * Returns the raw JSON value of [supportsOhlc].
             *
             * Unlike [supportsOhlc], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("supportsOhlc")
            @ExcludeMissing
            fun _supportsOhlc(): JsonField<Boolean> = supportsOhlc

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [SmartTag].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .id()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [SmartTag]. */
            class Builder internal constructor() {

                private var id: JsonField<String>? = null
                private var active: JsonField<Boolean> = JsonMissing.of()
                private var supportsOhlc: JsonField<Boolean> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(smartTag: SmartTag) = apply {
                    id = smartTag.id
                    active = smartTag.active
                    supportsOhlc = smartTag.supportsOhlc
                    additionalProperties = smartTag.additionalProperties.toMutableMap()
                }

                /** The ticker X matched. */
                fun id(id: String) = id(JsonField.of(id))

                /** Sets [Builder.id] to an arbitrary JSON value. */
                fun id(id: JsonField<String>) = apply { this.id = id }

                /** Whether X lists the ticker as active. */
                fun active(active: Boolean) = active(JsonField.of(active))

                /** Sets [Builder.active] to an arbitrary JSON value. */
                fun active(active: JsonField<Boolean>) = apply { this.active = active }

                /** Whether X charts the ticker with open, high, low & close prices. */
                fun supportsOhlc(supportsOhlc: Boolean) = supportsOhlc(JsonField.of(supportsOhlc))

                /** Sets [Builder.supportsOhlc] to an arbitrary JSON value. */
                fun supportsOhlc(supportsOhlc: JsonField<Boolean>) = apply {
                    this.supportsOhlc = supportsOhlc
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [SmartTag].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .id()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): SmartTag =
                    SmartTag(
                        checkRequired("id", id),
                        active,
                        supportsOhlc,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws XTwitterScraperInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): SmartTag = apply {
                if (validated) {
                    return@apply
                }

                id()
                active()
                supportsOhlc()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: XTwitterScraperInvalidDataException) {
                    false
                }

            internal fun validity(): Int =
                (if (id.asKnown() == null) 0 else 1) +
                    (if (active.asKnown() == null) 0 else 1) +
                    (if (supportsOhlc.asKnown() == null) 0 else 1)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is SmartTag &&
                    id == other.id &&
                    active == other.active &&
                    supportsOhlc == other.supportsOhlc &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(id, active, supportsOhlc, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "SmartTag{id=$id, active=$active, supportsOhlc=$supportsOhlc, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SearchContext &&
                smartTag == other.smartTag &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(smartTag, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "SearchContext{smartTag=$smartTag, additionalProperties=$additionalProperties}"
    }

    class Skipped
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val entry: JsonField<String>,
        private val reason: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("entry") @ExcludeMissing entry: JsonField<String> = JsonMissing.of(),
            @JsonProperty("reason") @ExcludeMissing reason: JsonField<String> = JsonMissing.of(),
        ) : this(entry, reason, mutableMapOf())

        fun entry(): String = entry.getRequired("entry")

        fun reason(): String = reason.getRequired("reason")

        @JsonProperty("entry") @ExcludeMissing fun _entry(): JsonField<String> = entry

        @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonField<String> = reason

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            fun builder() = Builder()
        }

        class Builder internal constructor() {

            private var entry: JsonField<String>? = null
            private var reason: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(skipped: Skipped) = apply {
                entry = skipped.entry
                reason = skipped.reason
                additionalProperties = skipped.additionalProperties.toMutableMap()
            }

            fun entry(entry: String) = entry(JsonField.of(entry))

            fun entry(entry: JsonField<String>) = apply { this.entry = entry }

            fun reason(reason: String) = reason(JsonField.of(reason))

            fun reason(reason: JsonField<String>) = apply { this.reason = reason }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply {
                additionalProperties.remove(key)
            }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            fun build(): Skipped =
                Skipped(
                    checkRequired("entry", entry),
                    checkRequired("reason", reason),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        fun validate(): Skipped = apply {
            if (validated) {
                return@apply
            }

            entry()
            reason()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: XTwitterScraperInvalidDataException) {
                false
            }

        internal fun validity(): Int =
            (if (entry.asKnown() == null) 0 else 1) + (if (reason.asKnown() == null) 0 else 1)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Skipped &&
                entry == other.entry &&
                reason == other.reason &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(entry, reason, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Skipped{entry=$entry, reason=$reason, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is PaginatedTweets &&
            hasNextPage == other.hasNextPage &&
            nextCursor == other.nextCursor &&
            nextStep == other.nextStep &&
            tweets == other.tweets &&
            filteredCount == other.filteredCount &&
            readBackTo == other.readBackTo &&
            searchContext == other.searchContext &&
            searchedQuery == other.searchedQuery &&
            hiddenTimeline == other.hiddenTimeline &&
            endReason == other.endReason &&
            windowComplete == other.windowComplete &&
            complete == other.complete &&
            skipped == other.skipped &&
            topicFilter == other.topicFilter &&
            imageFilter == other.imageFilter &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            hasNextPage,
            nextCursor,
            nextStep,
            tweets,
            filteredCount,
            readBackTo,
            searchContext,
            searchedQuery,
            hiddenTimeline,
            endReason,
            windowComplete,
            complete,
            skipped,
            topicFilter,
            imageFilter,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "PaginatedTweets{hasNextPage=$hasNextPage, nextCursor=$nextCursor, nextStep=$nextStep, tweets=$tweets, filteredCount=$filteredCount, readBackTo=$readBackTo, searchContext=$searchContext, searchedQuery=$searchedQuery, hiddenTimeline=$hiddenTimeline, endReason=$endReason, windowComplete=$windowComplete, complete=$complete, skipped=$skipped, topicFilter=$topicFilter, imageFilter=$imageFilter, additionalProperties=$additionalProperties}"
}
