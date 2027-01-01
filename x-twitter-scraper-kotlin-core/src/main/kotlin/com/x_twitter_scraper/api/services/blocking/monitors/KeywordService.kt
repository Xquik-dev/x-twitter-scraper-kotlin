// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.services.blocking.monitors

import com.google.errorprone.annotations.MustBeClosed
import com.x_twitter_scraper.api.core.ClientOptions
import com.x_twitter_scraper.api.core.RequestOptions
import com.x_twitter_scraper.api.core.http.HttpResponseFor
import com.x_twitter_scraper.api.models.monitors.keywords.KeywordCreateParams
import com.x_twitter_scraper.api.models.monitors.keywords.KeywordCreateResponse
import com.x_twitter_scraper.api.models.monitors.keywords.KeywordDeactivateParams
import com.x_twitter_scraper.api.models.monitors.keywords.KeywordDeactivateResponse
import com.x_twitter_scraper.api.models.monitors.keywords.KeywordListParams
import com.x_twitter_scraper.api.models.monitors.keywords.KeywordListResponse
import com.x_twitter_scraper.api.models.monitors.keywords.KeywordRetrieveParams
import com.x_twitter_scraper.api.models.monitors.keywords.KeywordRetrieveResponse
import com.x_twitter_scraper.api.models.monitors.keywords.KeywordUpdateParams
import com.x_twitter_scraper.api.models.monitors.keywords.KeywordUpdateResponse

/** X account, keyword and post monitoring */
interface KeywordService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): KeywordService

    /**
     * Creates a keyword monitor. Keyword monitors are unlimited. X limits search, so a keyword
     * monitor can take an hour or more between checks. Active monitors cost 60 credits per hour.
     * Events and webhook deliveries are included. Creation requires available credits for the first
     * hourly charge.
     */
    fun create(
        params: KeywordCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): KeywordCreateResponse

    /** Get keyword monitor */
    fun retrieve(
        id: String,
        params: KeywordRetrieveParams = KeywordRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): KeywordRetrieveResponse = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        params: KeywordRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): KeywordRetrieveResponse

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): KeywordRetrieveResponse =
        retrieve(id, KeywordRetrieveParams.none(), requestOptions)

    /** Update keyword monitor */
    fun update(
        id: String,
        params: KeywordUpdateParams = KeywordUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): KeywordUpdateResponse = update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    fun update(
        params: KeywordUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): KeywordUpdateResponse

    /** @see update */
    fun update(id: String, requestOptions: RequestOptions): KeywordUpdateResponse =
        update(id, KeywordUpdateParams.none(), requestOptions)

    /** List keyword monitors */
    fun list(
        params: KeywordListParams = KeywordListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): KeywordListResponse

    /** @see list */
    fun list(requestOptions: RequestOptions): KeywordListResponse =
        list(KeywordListParams.none(), requestOptions)

    /** Delete keyword monitor */
    fun deactivate(
        id: String,
        params: KeywordDeactivateParams = KeywordDeactivateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): KeywordDeactivateResponse = deactivate(params.toBuilder().id(id).build(), requestOptions)

    /** @see deactivate */
    fun deactivate(
        params: KeywordDeactivateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): KeywordDeactivateResponse

    /** @see deactivate */
    fun deactivate(id: String, requestOptions: RequestOptions): KeywordDeactivateResponse =
        deactivate(id, KeywordDeactivateParams.none(), requestOptions)

    /** A view of [KeywordService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: (ClientOptions.Builder) -> Unit): KeywordService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /monitors/keywords`, but is otherwise the same as
         * [KeywordService.create].
         */
        @MustBeClosed
        fun create(
            params: KeywordCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<KeywordCreateResponse>

        /**
         * Returns a raw HTTP response for `get /monitors/keywords/{id}`, but is otherwise the same
         * as [KeywordService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: KeywordRetrieveParams = KeywordRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<KeywordRetrieveResponse> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: KeywordRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<KeywordRetrieveResponse>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<KeywordRetrieveResponse> =
            retrieve(id, KeywordRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /monitors/keywords/{id}`, but is otherwise the
         * same as [KeywordService.update].
         */
        @MustBeClosed
        fun update(
            id: String,
            params: KeywordUpdateParams = KeywordUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<KeywordUpdateResponse> =
            update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            params: KeywordUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<KeywordUpdateResponse>

        /** @see update */
        @MustBeClosed
        fun update(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<KeywordUpdateResponse> =
            update(id, KeywordUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /monitors/keywords`, but is otherwise the same as
         * [KeywordService.list].
         */
        @MustBeClosed
        fun list(
            params: KeywordListParams = KeywordListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<KeywordListResponse>

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<KeywordListResponse> =
            list(KeywordListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /monitors/keywords/{id}`, but is otherwise the
         * same as [KeywordService.deactivate].
         */
        @MustBeClosed
        fun deactivate(
            id: String,
            params: KeywordDeactivateParams = KeywordDeactivateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<KeywordDeactivateResponse> =
            deactivate(params.toBuilder().id(id).build(), requestOptions)

        /** @see deactivate */
        @MustBeClosed
        fun deactivate(
            params: KeywordDeactivateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<KeywordDeactivateResponse>

        /** @see deactivate */
        @MustBeClosed
        fun deactivate(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<KeywordDeactivateResponse> =
            deactivate(id, KeywordDeactivateParams.none(), requestOptions)
    }
}
