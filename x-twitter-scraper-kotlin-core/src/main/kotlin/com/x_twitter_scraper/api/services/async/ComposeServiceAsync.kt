// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.services.async

import com.google.errorprone.annotations.MustBeClosed
import com.x_twitter_scraper.api.core.ClientOptions
import com.x_twitter_scraper.api.core.RequestOptions
import com.x_twitter_scraper.api.core.http.HttpResponseFor
import com.x_twitter_scraper.api.models.compose.ComposeCreateParams
import com.x_twitter_scraper.api.models.compose.ComposeCreateResponse

/** AI tweet composition, drafts, writing styles, and radar */
interface ComposeServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): ComposeServiceAsync

    /** Plan, draft, refine, or score a post. Use a target ID or text to reply or quote. */
    suspend fun create(
        params: ComposeCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ComposeCreateResponse

    /** @see create */
    suspend fun create(
        body: ComposeCreateParams.Body,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ComposeCreateResponse =
        create(ComposeCreateParams.builder().body(body).build(), requestOptions)

    /** @see create */
    suspend fun create(
        composePrepareRequest: ComposeCreateParams.Body.ComposePrepareRequest,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ComposeCreateResponse =
        create(
            ComposeCreateParams.Body.ofComposePrepareRequest(composePrepareRequest),
            requestOptions,
        )

    /** @see create */
    suspend fun create(
        composeRefineRequest: ComposeCreateParams.Body.ComposeRefineRequest,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ComposeCreateResponse =
        create(
            ComposeCreateParams.Body.ofComposeRefineRequest(composeRefineRequest),
            requestOptions,
        )

    /** @see create */
    suspend fun create(
        composeScoreRequest: ComposeCreateParams.Body.ComposeScoreRequest,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ComposeCreateResponse =
        create(ComposeCreateParams.Body.ofComposeScoreRequest(composeScoreRequest), requestOptions)

    /** @see create */
    suspend fun create(
        composeGenerateRequest: ComposeCreateParams.Body.ComposeGenerateRequest,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ComposeCreateResponse =
        create(
            ComposeCreateParams.Body.ofComposeGenerateRequest(composeGenerateRequest),
            requestOptions,
        )

    /** @see create */
    suspend fun create(
        composeTargetTextRequest: ComposeCreateParams.Body.ComposeTargetTextRequest,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ComposeCreateResponse =
        create(
            ComposeCreateParams.Body.ofComposeTargetTextRequest(composeTargetTextRequest),
            requestOptions,
        )

    /** @see create */
    suspend fun create(
        composeTargetIdRequest: ComposeCreateParams.Body.ComposeTargetIdRequest,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ComposeCreateResponse =
        create(
            ComposeCreateParams.Body.ofComposeTargetIdRequest(composeTargetIdRequest),
            requestOptions,
        )

    /** @see create */
    suspend fun create(
        composeHumanizeRequest: ComposeCreateParams.Body.ComposeHumanizeRequest,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ComposeCreateResponse =
        create(
            ComposeCreateParams.Body.ofComposeHumanizeRequest(composeHumanizeRequest),
            requestOptions,
        )

    /** @see create */
    suspend fun create(
        composeThreadRequest: ComposeCreateParams.Body.ComposeThreadRequest,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ComposeCreateResponse =
        create(
            ComposeCreateParams.Body.ofComposeThreadRequest(composeThreadRequest),
            requestOptions,
        )

    /** @see create */
    suspend fun create(
        composeHooksRequest: ComposeCreateParams.Body.ComposeHooksRequest,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ComposeCreateResponse =
        create(ComposeCreateParams.Body.ofComposeHooksRequest(composeHooksRequest), requestOptions)

    /**
     * A view of [ComposeServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): ComposeServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /compose`, but is otherwise the same as
         * [ComposeServiceAsync.create].
         */
        @MustBeClosed
        suspend fun create(
            params: ComposeCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ComposeCreateResponse>

        /** @see create */
        @MustBeClosed
        suspend fun create(
            body: ComposeCreateParams.Body,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ComposeCreateResponse> =
            create(ComposeCreateParams.builder().body(body).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        suspend fun create(
            composePrepareRequest: ComposeCreateParams.Body.ComposePrepareRequest,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ComposeCreateResponse> =
            create(
                ComposeCreateParams.Body.ofComposePrepareRequest(composePrepareRequest),
                requestOptions,
            )

        /** @see create */
        @MustBeClosed
        suspend fun create(
            composeRefineRequest: ComposeCreateParams.Body.ComposeRefineRequest,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ComposeCreateResponse> =
            create(
                ComposeCreateParams.Body.ofComposeRefineRequest(composeRefineRequest),
                requestOptions,
            )

        /** @see create */
        @MustBeClosed
        suspend fun create(
            composeScoreRequest: ComposeCreateParams.Body.ComposeScoreRequest,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ComposeCreateResponse> =
            create(
                ComposeCreateParams.Body.ofComposeScoreRequest(composeScoreRequest),
                requestOptions,
            )

        /** @see create */
        @MustBeClosed
        suspend fun create(
            composeGenerateRequest: ComposeCreateParams.Body.ComposeGenerateRequest,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ComposeCreateResponse> =
            create(
                ComposeCreateParams.Body.ofComposeGenerateRequest(composeGenerateRequest),
                requestOptions,
            )

        /** @see create */
        @MustBeClosed
        suspend fun create(
            composeTargetTextRequest: ComposeCreateParams.Body.ComposeTargetTextRequest,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ComposeCreateResponse> =
            create(
                ComposeCreateParams.Body.ofComposeTargetTextRequest(composeTargetTextRequest),
                requestOptions,
            )

        /** @see create */
        @MustBeClosed
        suspend fun create(
            composeTargetIdRequest: ComposeCreateParams.Body.ComposeTargetIdRequest,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ComposeCreateResponse> =
            create(
                ComposeCreateParams.Body.ofComposeTargetIdRequest(composeTargetIdRequest),
                requestOptions,
            )

        /** @see create */
        @MustBeClosed
        suspend fun create(
            composeHumanizeRequest: ComposeCreateParams.Body.ComposeHumanizeRequest,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ComposeCreateResponse> =
            create(
                ComposeCreateParams.Body.ofComposeHumanizeRequest(composeHumanizeRequest),
                requestOptions,
            )

        /** @see create */
        @MustBeClosed
        suspend fun create(
            composeThreadRequest: ComposeCreateParams.Body.ComposeThreadRequest,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ComposeCreateResponse> =
            create(
                ComposeCreateParams.Body.ofComposeThreadRequest(composeThreadRequest),
                requestOptions,
            )

        /** @see create */
        @MustBeClosed
        suspend fun create(
            composeHooksRequest: ComposeCreateParams.Body.ComposeHooksRequest,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ComposeCreateResponse> =
            create(
                ComposeCreateParams.Body.ofComposeHooksRequest(composeHooksRequest),
                requestOptions,
            )
    }
}
