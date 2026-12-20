// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.models.compose

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.x_twitter_scraper.api.core.BaseDeserializer
import com.x_twitter_scraper.api.core.BaseSerializer
import com.x_twitter_scraper.api.core.Enum
import com.x_twitter_scraper.api.core.ExcludeMissing
import com.x_twitter_scraper.api.core.JsonField
import com.x_twitter_scraper.api.core.JsonMissing
import com.x_twitter_scraper.api.core.JsonValue
import com.x_twitter_scraper.api.core.Params
import com.x_twitter_scraper.api.core.allMaxBy
import com.x_twitter_scraper.api.core.checkRequired
import com.x_twitter_scraper.api.core.getOrThrow
import com.x_twitter_scraper.api.core.http.Headers
import com.x_twitter_scraper.api.core.http.QueryParams
import com.x_twitter_scraper.api.errors.XTwitterScraperInvalidDataException
import java.util.Collections
import java.util.Objects

/** Plan, draft, refine, or score a post. Use a target ID or text to reply or quote. */
class ComposeCreateParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun body(): Body = body

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ComposeCreateParams].
         *
         * The following fields are required:
         * ```kotlin
         * .body()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [ComposeCreateParams]. */
    class Builder internal constructor() {

        private var body: Body? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        internal fun from(composeCreateParams: ComposeCreateParams) = apply {
            body = composeCreateParams.body
            additionalHeaders = composeCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = composeCreateParams.additionalQueryParams.toBuilder()
        }

        fun body(body: Body) = apply { this.body = body }

        /** Alias for calling [body] with `Body.ofComposePrepareRequest(composePrepareRequest)`. */
        fun body(composePrepareRequest: Body.ComposePrepareRequest) =
            body(Body.ofComposePrepareRequest(composePrepareRequest))

        /** Alias for calling [body] with `Body.ofComposeRefineRequest(composeRefineRequest)`. */
        fun body(composeRefineRequest: Body.ComposeRefineRequest) =
            body(Body.ofComposeRefineRequest(composeRefineRequest))

        /** Alias for calling [body] with `Body.ofComposeScoreRequest(composeScoreRequest)`. */
        fun body(composeScoreRequest: Body.ComposeScoreRequest) =
            body(Body.ofComposeScoreRequest(composeScoreRequest))

        fun body(composeGenerateRequest: Body.ComposeGenerateRequest) =
            body(Body.ofComposeGenerateRequest(composeGenerateRequest))

        fun body(composeTargetTextRequest: Body.ComposeTargetTextRequest) =
            body(Body.ofComposeTargetTextRequest(composeTargetTextRequest))

        fun body(composeTargetIdRequest: Body.ComposeTargetIdRequest) =
            body(Body.ofComposeTargetIdRequest(composeTargetIdRequest))

        fun body(composeHumanizeRequest: Body.ComposeHumanizeRequest) =
            body(Body.ofComposeHumanizeRequest(composeHumanizeRequest))

        fun body(composeThreadRequest: Body.ComposeThreadRequest) =
            body(Body.ofComposeThreadRequest(composeThreadRequest))

        fun body(composeHooksRequest: Body.ComposeHooksRequest) =
            body(Body.ofComposeHooksRequest(composeHooksRequest))

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [ComposeCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .body()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ComposeCreateParams =
            ComposeCreateParams(
                checkRequired("body", body),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    @JsonDeserialize(using = Body.Deserializer::class)
    @JsonSerialize(using = Body.Serializer::class)
    class Body
    private constructor(
        private val composePrepareRequest: ComposePrepareRequest? = null,
        private val composeRefineRequest: ComposeRefineRequest? = null,
        private val composeScoreRequest: ComposeScoreRequest? = null,
        private val composeGenerateRequest: ComposeGenerateRequest? = null,
        private val composeTargetTextRequest: ComposeTargetTextRequest? = null,
        private val composeTargetIdRequest: ComposeTargetIdRequest? = null,
        private val composeHumanizeRequest: ComposeHumanizeRequest? = null,
        private val composeThreadRequest: ComposeThreadRequest? = null,
        private val composeHooksRequest: ComposeHooksRequest? = null,
        private val _json: JsonValue? = null,
    ) {

        fun composePrepareRequest(): ComposePrepareRequest? = composePrepareRequest

        fun composeRefineRequest(): ComposeRefineRequest? = composeRefineRequest

        fun composeScoreRequest(): ComposeScoreRequest? = composeScoreRequest

        fun composeGenerateRequest(): ComposeGenerateRequest? = composeGenerateRequest

        fun composeTargetTextRequest(): ComposeTargetTextRequest? = composeTargetTextRequest

        fun composeTargetIdRequest(): ComposeTargetIdRequest? = composeTargetIdRequest

        fun composeHumanizeRequest(): ComposeHumanizeRequest? = composeHumanizeRequest

        fun composeThreadRequest(): ComposeThreadRequest? = composeThreadRequest

        fun composeHooksRequest(): ComposeHooksRequest? = composeHooksRequest

        fun isComposePrepareRequest(): Boolean = composePrepareRequest != null

        fun isComposeRefineRequest(): Boolean = composeRefineRequest != null

        fun isComposeScoreRequest(): Boolean = composeScoreRequest != null

        fun isComposeGenerateRequest(): Boolean = composeGenerateRequest != null

        fun isComposeTargetTextRequest(): Boolean = composeTargetTextRequest != null

        fun isComposeTargetIdRequest(): Boolean = composeTargetIdRequest != null

        fun isComposeHumanizeRequest(): Boolean = composeHumanizeRequest != null

        fun isComposeThreadRequest(): Boolean = composeThreadRequest != null

        fun isComposeHooksRequest(): Boolean = composeHooksRequest != null

        fun asComposePrepareRequest(): ComposePrepareRequest =
            composePrepareRequest.getOrThrow("composePrepareRequest")

        fun asComposeRefineRequest(): ComposeRefineRequest =
            composeRefineRequest.getOrThrow("composeRefineRequest")

        fun asComposeScoreRequest(): ComposeScoreRequest =
            composeScoreRequest.getOrThrow("composeScoreRequest")

        fun asComposeGenerateRequest(): ComposeGenerateRequest =
            composeGenerateRequest.getOrThrow("composeGenerateRequest")

        fun asComposeTargetTextRequest(): ComposeTargetTextRequest =
            composeTargetTextRequest.getOrThrow("composeTargetTextRequest")

        fun asComposeTargetIdRequest(): ComposeTargetIdRequest =
            composeTargetIdRequest.getOrThrow("composeTargetIdRequest")

        fun asComposeHumanizeRequest(): ComposeHumanizeRequest =
            composeHumanizeRequest.getOrThrow("composeHumanizeRequest")

        fun asComposeThreadRequest(): ComposeThreadRequest =
            composeThreadRequest.getOrThrow("composeThreadRequest")

        fun asComposeHooksRequest(): ComposeHooksRequest =
            composeHooksRequest.getOrThrow("composeHooksRequest")

        fun _json(): JsonValue? = _json

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * @throws XTwitterScraperInvalidDataException if [Visitor.unknown] is not overridden in
         *   [visitor] and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                composePrepareRequest != null ->
                    visitor.visitComposePrepareRequest(composePrepareRequest)
                composeRefineRequest != null ->
                    visitor.visitComposeRefineRequest(composeRefineRequest)
                composeScoreRequest != null -> visitor.visitComposeScoreRequest(composeScoreRequest)
                composeGenerateRequest != null ->
                    visitor.visitComposeGenerateRequest(composeGenerateRequest)
                composeTargetTextRequest != null ->
                    visitor.visitComposeTargetTextRequest(composeTargetTextRequest)
                composeTargetIdRequest != null ->
                    visitor.visitComposeTargetIdRequest(composeTargetIdRequest)
                composeHumanizeRequest != null ->
                    visitor.visitComposeHumanizeRequest(composeHumanizeRequest)
                composeThreadRequest != null ->
                    visitor.visitComposeThreadRequest(composeThreadRequest)
                composeHooksRequest != null -> visitor.visitComposeHooksRequest(composeHooksRequest)
                else -> visitor.unknown(_json)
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
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitComposePrepareRequest(
                        composePrepareRequest: ComposePrepareRequest
                    ) {
                        composePrepareRequest.validate()
                    }

                    override fun visitComposeRefineRequest(
                        composeRefineRequest: ComposeRefineRequest
                    ) {
                        composeRefineRequest.validate()
                    }

                    override fun visitComposeGenerateRequest(
                        composeGenerateRequest: ComposeGenerateRequest
                    ) {
                        composeGenerateRequest.validate()
                    }

                    override fun visitComposeTargetTextRequest(
                        composeTargetTextRequest: ComposeTargetTextRequest
                    ) {
                        composeTargetTextRequest.validate()
                    }

                    override fun visitComposeTargetIdRequest(
                        composeTargetIdRequest: ComposeTargetIdRequest
                    ) {
                        composeTargetIdRequest.validate()
                    }

                    override fun visitComposeHumanizeRequest(
                        composeHumanizeRequest: ComposeHumanizeRequest
                    ) {
                        composeHumanizeRequest.validate()
                    }

                    override fun visitComposeThreadRequest(
                        composeThreadRequest: ComposeThreadRequest
                    ) {
                        composeThreadRequest.validate()
                    }

                    override fun visitComposeHooksRequest(
                        composeHooksRequest: ComposeHooksRequest
                    ) {
                        composeHooksRequest.validate()
                    }

                    override fun visitComposeScoreRequest(
                        composeScoreRequest: ComposeScoreRequest
                    ) {
                        composeScoreRequest.validate()
                    }
                }
            )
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
            accept(
                object : Visitor<Int> {
                    override fun visitComposePrepareRequest(
                        composePrepareRequest: ComposePrepareRequest
                    ) = composePrepareRequest.validity()

                    override fun visitComposeRefineRequest(
                        composeRefineRequest: ComposeRefineRequest
                    ) = composeRefineRequest.validity()

                    override fun visitComposeScoreRequest(
                        composeScoreRequest: ComposeScoreRequest
                    ) = composeScoreRequest.validity()

                    override fun visitComposeGenerateRequest(
                        composeGenerateRequest: ComposeGenerateRequest
                    ) = composeGenerateRequest.validity()

                    override fun visitComposeTargetTextRequest(
                        composeTargetTextRequest: ComposeTargetTextRequest
                    ) = composeTargetTextRequest.validity()

                    override fun visitComposeTargetIdRequest(
                        composeTargetIdRequest: ComposeTargetIdRequest
                    ) = composeTargetIdRequest.validity()

                    override fun visitComposeHumanizeRequest(
                        composeHumanizeRequest: ComposeHumanizeRequest
                    ) = composeHumanizeRequest.validity()

                    override fun visitComposeThreadRequest(
                        composeThreadRequest: ComposeThreadRequest
                    ) = composeThreadRequest.validity()

                    override fun visitComposeHooksRequest(
                        composeHooksRequest: ComposeHooksRequest
                    ) = composeHooksRequest.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                composePrepareRequest == other.composePrepareRequest &&
                composeRefineRequest == other.composeRefineRequest &&
                composeGenerateRequest == other.composeGenerateRequest &&
                composeTargetTextRequest == other.composeTargetTextRequest &&
                composeTargetIdRequest == other.composeTargetIdRequest &&
                composeHumanizeRequest == other.composeHumanizeRequest &&
                composeThreadRequest == other.composeThreadRequest &&
                composeHooksRequest == other.composeHooksRequest &&
                composeScoreRequest == other.composeScoreRequest
        }

        override fun hashCode(): Int =
            Objects.hash(
                composePrepareRequest,
                composeRefineRequest,
                composeScoreRequest,
                composeGenerateRequest,
                composeTargetTextRequest,
                composeTargetIdRequest,
                composeHumanizeRequest,
                composeThreadRequest,
                composeHooksRequest,
            )

        override fun toString(): String =
            when {
                composePrepareRequest != null ->
                    "Body{composePrepareRequest=$composePrepareRequest}"
                composeRefineRequest != null -> "Body{composeRefineRequest=$composeRefineRequest}"
                composeScoreRequest != null -> "Body{composeScoreRequest=$composeScoreRequest}"
                composeGenerateRequest != null ->
                    "Body{composeGenerateRequest=$composeGenerateRequest}"
                composeTargetTextRequest != null ->
                    "Body{composeTargetTextRequest=$composeTargetTextRequest}"
                composeTargetIdRequest != null ->
                    "Body{composeTargetIdRequest=$composeTargetIdRequest}"
                composeHumanizeRequest != null ->
                    "Body{composeHumanizeRequest=$composeHumanizeRequest}"
                composeThreadRequest != null -> "Body{composeThreadRequest=$composeThreadRequest}"
                composeHooksRequest != null -> "Body{composeHooksRequest=$composeHooksRequest}"
                _json != null -> "Body{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Body")
            }

        companion object {

            fun ofComposePrepareRequest(composePrepareRequest: ComposePrepareRequest) =
                Body(composePrepareRequest = composePrepareRequest)

            fun ofComposeRefineRequest(composeRefineRequest: ComposeRefineRequest) =
                Body(composeRefineRequest = composeRefineRequest)

            fun ofComposeGenerateRequest(composeGenerateRequest: ComposeGenerateRequest) =
                Body(composeGenerateRequest = composeGenerateRequest)

            fun ofComposeTargetTextRequest(composeTargetTextRequest: ComposeTargetTextRequest) =
                Body(composeTargetTextRequest = composeTargetTextRequest)

            fun ofComposeTargetIdRequest(composeTargetIdRequest: ComposeTargetIdRequest) =
                Body(composeTargetIdRequest = composeTargetIdRequest)

            fun ofComposeHumanizeRequest(composeHumanizeRequest: ComposeHumanizeRequest) =
                Body(composeHumanizeRequest = composeHumanizeRequest)

            fun ofComposeThreadRequest(composeThreadRequest: ComposeThreadRequest) =
                Body(composeThreadRequest = composeThreadRequest)

            fun ofComposeHooksRequest(composeHooksRequest: ComposeHooksRequest) =
                Body(composeHooksRequest = composeHooksRequest)

            fun ofComposeScoreRequest(composeScoreRequest: ComposeScoreRequest) =
                Body(composeScoreRequest = composeScoreRequest)
        }

        /** An interface that defines how to map each variant of [Body] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitComposePrepareRequest(composePrepareRequest: ComposePrepareRequest): T

            fun visitComposeRefineRequest(composeRefineRequest: ComposeRefineRequest): T

            fun visitComposeScoreRequest(composeScoreRequest: ComposeScoreRequest): T

            fun visitComposeGenerateRequest(composeGenerateRequest: ComposeGenerateRequest): T =
                unknown(JsonValue.from(composeGenerateRequest))

            fun visitComposeTargetTextRequest(
                composeTargetTextRequest: ComposeTargetTextRequest
            ): T = unknown(JsonValue.from(composeTargetTextRequest))

            fun visitComposeTargetIdRequest(composeTargetIdRequest: ComposeTargetIdRequest): T =
                unknown(JsonValue.from(composeTargetIdRequest))

            fun visitComposeHumanizeRequest(composeHumanizeRequest: ComposeHumanizeRequest): T =
                unknown(JsonValue.from(composeHumanizeRequest))

            fun visitComposeThreadRequest(composeThreadRequest: ComposeThreadRequest): T =
                unknown(JsonValue.from(composeThreadRequest))

            fun visitComposeHooksRequest(composeHooksRequest: ComposeHooksRequest): T =
                unknown(JsonValue.from(composeHooksRequest))

            /**
             * Maps an unknown variant of [Body] to a value of type [T].
             *
             * An instance of [Body] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant.
             *
             * @throws XTwitterScraperInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw XTwitterScraperInvalidDataException("Unknown Body: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Body>(Body::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Body {
                val json = JsonValue.fromJsonNode(node)

                when (node.path("step").textValue()) {
                    "reply",
                    "quote" ->
                        return when {
                            node.has("targetText") && node.has("tweetId") -> Body(_json = json)
                            node.has("tweetId") ->
                                tryDeserialize(node, jacksonTypeRef<ComposeTargetIdRequest>())
                                    ?.let { Body(composeTargetIdRequest = it, _json = json) }
                                    ?: Body(_json = json)
                            else ->
                                tryDeserialize(node, jacksonTypeRef<ComposeTargetTextRequest>())
                                    ?.let { Body(composeTargetTextRequest = it, _json = json) }
                                    ?: Body(_json = json)
                        }
                    "generate" ->
                        return tryDeserialize(node, jacksonTypeRef<ComposeGenerateRequest>())?.let {
                            Body(composeGenerateRequest = it, _json = json)
                        } ?: Body(_json = json)
                    "humanize" ->
                        return tryDeserialize(node, jacksonTypeRef<ComposeHumanizeRequest>())?.let {
                            Body(composeHumanizeRequest = it, _json = json)
                        } ?: Body(_json = json)
                    "thread" ->
                        return tryDeserialize(node, jacksonTypeRef<ComposeThreadRequest>())?.let {
                            Body(composeThreadRequest = it, _json = json)
                        } ?: Body(_json = json)
                    "hooks" ->
                        return tryDeserialize(node, jacksonTypeRef<ComposeHooksRequest>())?.let {
                            Body(composeHooksRequest = it, _json = json)
                        } ?: Body(_json = json)
                }

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<ComposePrepareRequest>())?.let {
                                Body(composePrepareRequest = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<ComposeRefineRequest>())?.let {
                                Body(composeRefineRequest = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<ComposeScoreRequest>())?.let {
                                Body(composeScoreRequest = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    0 -> Body(_json = json)
                    1 -> bestMatches.single()
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<Body>(Body::class) {

            override fun serialize(
                value: Body,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.composePrepareRequest != null ->
                        generator.writeObject(value.composePrepareRequest)
                    value.composeRefineRequest != null ->
                        generator.writeObject(value.composeRefineRequest)
                    value.composeScoreRequest != null ->
                        generator.writeObject(value.composeScoreRequest)
                    value.composeGenerateRequest != null ->
                        generator.writeObject(value.composeGenerateRequest)
                    value.composeTargetTextRequest != null ->
                        generator.writeObject(value.composeTargetTextRequest)
                    value.composeTargetIdRequest != null ->
                        generator.writeObject(value.composeTargetIdRequest)
                    value.composeHumanizeRequest != null ->
                        generator.writeObject(value.composeHumanizeRequest)
                    value.composeThreadRequest != null ->
                        generator.writeObject(value.composeThreadRequest)
                    value.composeHooksRequest != null ->
                        generator.writeObject(value.composeHooksRequest)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Body")
                }
            }
        }

        class ComposePrepareRequest
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val step: JsonValue,
            private val topic: JsonField<String>,
            private val goal: JsonField<Goal>,
            private val styleUsername: JsonField<String>,
            private val generate: JsonField<Boolean>,
            private val candidateCount: JsonField<Long>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("step") @ExcludeMissing step: JsonValue = JsonMissing.of(),
                @JsonProperty("topic") @ExcludeMissing topic: JsonField<String> = JsonMissing.of(),
                @JsonProperty("goal") @ExcludeMissing goal: JsonField<Goal> = JsonMissing.of(),
                @JsonProperty("styleUsername")
                @ExcludeMissing
                styleUsername: JsonField<String> = JsonMissing.of(),
                @JsonProperty("generate")
                @ExcludeMissing
                generate: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("candidateCount")
                @ExcludeMissing
                candidateCount: JsonField<Long> = JsonMissing.of(),
            ) : this(step, topic, goal, styleUsername, generate, candidateCount, mutableMapOf())

            /**
             * Expected to always return the following:
             * ```kotlin
             * JsonValue.from("compose")
             * ```
             */
            @JsonProperty("step") @ExcludeMissing fun _step(): JsonValue = step

            /**
             * Subject for the post.
             *
             * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type
             *   or is unexpectedly missing or null.
             */
            fun topic(): String = topic.getRequired("topic")

            /**
             * Editorial goal used to order the rules and questions.
             *
             * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
             */
            fun goal(): Goal? = goal.getNullable("goal")

            /**
             * Username from a style analysis saved to this account.
             *
             * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
             */
            fun styleUsername(): String? = styleUsername.getNullable("styleUsername")

            /**
             * Returns the raw JSON value of [topic].
             *
             * Unlike [topic], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("topic") @ExcludeMissing fun _topic(): JsonField<String> = topic

            /**
             * Returns the raw JSON value of [goal].
             *
             * Unlike [goal], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("goal") @ExcludeMissing fun _goal(): JsonField<Goal> = goal

            /**
             * Returns the raw JSON value of [styleUsername].
             *
             * Unlike [styleUsername], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("styleUsername")
            @ExcludeMissing
            fun _styleUsername(): JsonField<String> = styleUsername

            fun generate(): Boolean? = generate.getNullable("generate")

            fun candidateCount(): Long? = candidateCount.getNullable("candidateCount")

            @JsonProperty("generate") @ExcludeMissing fun _generate(): JsonField<Boolean> = generate

            @JsonProperty("candidateCount")
            @ExcludeMissing
            fun _candidateCount(): JsonField<Long> = candidateCount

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
                 * Returns a mutable builder for constructing an instance of
                 * [ComposePrepareRequest].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .topic()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [ComposePrepareRequest]. */
            class Builder internal constructor() {

                private var step: JsonValue = JsonValue.from("compose")
                private var topic: JsonField<String>? = null
                private var goal: JsonField<Goal> = JsonMissing.of()
                private var styleUsername: JsonField<String> = JsonMissing.of()
                private var generate: JsonField<Boolean> = JsonMissing.of()
                private var candidateCount: JsonField<Long> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(composePrepareRequest: ComposePrepareRequest) = apply {
                    step = composePrepareRequest.step
                    topic = composePrepareRequest.topic
                    goal = composePrepareRequest.goal
                    styleUsername = composePrepareRequest.styleUsername
                    generate = composePrepareRequest.generate
                    candidateCount = composePrepareRequest.candidateCount
                    additionalProperties = composePrepareRequest.additionalProperties.toMutableMap()
                }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * Defaults to the following:
                 * ```kotlin
                 * JsonValue.from("compose")
                 * ```
                 */
                fun step(step: JsonValue) = apply { this.step = step }

                /** Subject for the post. */
                fun topic(topic: String) = topic(JsonField.of(topic))

                /** Sets [Builder.topic] to an arbitrary JSON value. */
                fun topic(topic: JsonField<String>) = apply { this.topic = topic }

                /** Editorial goal used to order the rules and questions. */
                fun goal(goal: Goal) = goal(JsonField.of(goal))

                /** Sets [Builder.goal] to an arbitrary JSON value. */
                fun goal(goal: JsonField<Goal>) = apply { this.goal = goal }

                /** Username from a style analysis saved to this account. */
                fun styleUsername(styleUsername: String) =
                    styleUsername(JsonField.of(styleUsername))

                /** Sets [Builder.styleUsername] to an arbitrary JSON value. */
                fun styleUsername(styleUsername: JsonField<String>) = apply {
                    this.styleUsername = styleUsername
                }

                fun generate(generate: Boolean) = generate(JsonField.of(generate))

                fun generate(generate: JsonField<Boolean>) = apply { this.generate = generate }

                fun candidateCount(candidateCount: Long) =
                    candidateCount(JsonField.of(candidateCount))

                fun candidateCount(candidateCount: JsonField<Long>) = apply {
                    this.candidateCount = candidateCount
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
                 * Returns an immutable instance of [ComposePrepareRequest].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .topic()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): ComposePrepareRequest =
                    ComposePrepareRequest(
                        step,
                        checkRequired("topic", topic),
                        goal,
                        styleUsername,
                        generate,
                        candidateCount,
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
            fun validate(): ComposePrepareRequest = apply {
                if (validated) {
                    return@apply
                }

                _step().let {
                    if (it != JsonValue.from("compose")) {
                        throw XTwitterScraperInvalidDataException("'step' is invalid, received $it")
                    }
                }
                topic()
                goal()?.validate()
                styleUsername()
                generate()
                candidateCount()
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
                (if (generate.asKnown() == null) 0 else 1) +
                    (if (candidateCount.asKnown() == null) 0 else 1) +
                    step.let { if (it == JsonValue.from("compose")) 1 else 0 } +
                    (if (topic.asKnown() == null) 0 else 1) +
                    (goal.asKnown()?.validity() ?: 0) +
                    (if (styleUsername.asKnown() == null) 0 else 1)

            /** Editorial goal used to order the rules and questions. */
            class Goal @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /** Returns this class instance's raw value. */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    val ENGAGEMENT = of("engagement")

                    val FOLLOWERS = of("followers")

                    val AUTHORITY = of("authority")

                    val CONVERSATION = of("conversation")

                    fun of(value: String) = Goal(JsonField.of(value))
                }

                /** An enum containing [Goal]'s known values. */
                enum class Known {
                    ENGAGEMENT,
                    FOLLOWERS,
                    AUTHORITY,
                    CONVERSATION,
                }

                /**
                 * An enum containing [Goal]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Goal] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    ENGAGEMENT,
                    FOLLOWERS,
                    AUTHORITY,
                    CONVERSATION,
                    /**
                     * An enum member indicating that [Goal] was instantiated with an unknown value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 */
                fun value(): Value =
                    when (this) {
                        ENGAGEMENT -> Value.ENGAGEMENT
                        FOLLOWERS -> Value.FOLLOWERS
                        AUTHORITY -> Value.AUTHORITY
                        CONVERSATION -> Value.CONVERSATION
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * @throws XTwitterScraperInvalidDataException if this class instance's value is a
                 *   not a known member.
                 */
                fun known(): Known =
                    when (this) {
                        ENGAGEMENT -> Known.ENGAGEMENT
                        FOLLOWERS -> Known.FOLLOWERS
                        AUTHORITY -> Known.AUTHORITY
                        CONVERSATION -> Known.CONVERSATION
                        else -> throw XTwitterScraperInvalidDataException("Unknown Goal: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * @throws XTwitterScraperInvalidDataException if this class instance's value does
                 *   not have the expected primitive type.
                 */
                fun asString(): String =
                    _value().asString()
                        ?: throw XTwitterScraperInvalidDataException("Value is not a String")

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws XTwitterScraperInvalidDataException if any value type in this object
                 *   doesn't match its expected type.
                 */
                fun validate(): Goal = apply {
                    if (validated) {
                        return@apply
                    }

                    known()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: XTwitterScraperInvalidDataException) {
                        false
                    }

                internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Goal && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ComposePrepareRequest &&
                    step == other.step &&
                    topic == other.topic &&
                    goal == other.goal &&
                    styleUsername == other.styleUsername &&
                    generate == other.generate &&
                    candidateCount == other.candidateCount &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    step,
                    topic,
                    goal,
                    styleUsername,
                    generate,
                    candidateCount,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "ComposePrepareRequest{step=$step, topic=$topic, goal=$goal, styleUsername=$styleUsername, generate=$generate, candidateCount=$candidateCount, additionalProperties=$additionalProperties}"
        }

        class ComposeRefineRequest
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val goal: JsonField<Goal>,
            private val step: JsonValue,
            private val tone: JsonField<String>,
            private val topic: JsonField<String>,
            private val additionalContext: JsonField<String>,
            private val callToAction: JsonField<String>,
            private val mediaType: JsonField<MediaType>,
            private val generate: JsonField<Boolean>,
            private val candidateCount: JsonField<Long>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("goal") @ExcludeMissing goal: JsonField<Goal> = JsonMissing.of(),
                @JsonProperty("step") @ExcludeMissing step: JsonValue = JsonMissing.of(),
                @JsonProperty("tone") @ExcludeMissing tone: JsonField<String> = JsonMissing.of(),
                @JsonProperty("topic") @ExcludeMissing topic: JsonField<String> = JsonMissing.of(),
                @JsonProperty("additionalContext")
                @ExcludeMissing
                additionalContext: JsonField<String> = JsonMissing.of(),
                @JsonProperty("callToAction")
                @ExcludeMissing
                callToAction: JsonField<String> = JsonMissing.of(),
                @JsonProperty("mediaType")
                @ExcludeMissing
                mediaType: JsonField<MediaType> = JsonMissing.of(),
                @JsonProperty("generate")
                @ExcludeMissing
                generate: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("candidateCount")
                @ExcludeMissing
                candidateCount: JsonField<Long> = JsonMissing.of(),
            ) : this(
                goal,
                step,
                tone,
                topic,
                additionalContext,
                callToAction,
                mediaType,
                generate,
                candidateCount,
                mutableMapOf(),
            )

            /**
             * Editorial goal for the guidance.
             *
             * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type
             *   or is unexpectedly missing or null.
             */
            fun goal(): Goal = goal.getRequired("goal")

            /**
             * Expected to always return the following:
             * ```kotlin
             * JsonValue.from("refine")
             * ```
             */
            @JsonProperty("step") @ExcludeMissing fun _step(): JsonValue = step

            /**
             * Requested writing tone.
             *
             * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type
             *   or is unexpectedly missing or null.
             */
            fun tone(): String = tone.getRequired("tone")

            /**
             * Subject for the post.
             *
             * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type
             *   or is unexpectedly missing or null.
             */
            fun topic(): String = topic.getRequired("topic")

            /**
             * Audience, constraints, sources, or other writing context.
             *
             * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
             */
            fun additionalContext(): String? = additionalContext.getNullable("additionalContext")

            /**
             * Specific action the draft should request.
             *
             * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
             */
            fun callToAction(): String? = callToAction.getNullable("callToAction")

            /**
             * Planned media type.
             *
             * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
             */
            fun mediaType(): MediaType? = mediaType.getNullable("mediaType")

            /**
             * Returns the raw JSON value of [goal].
             *
             * Unlike [goal], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("goal") @ExcludeMissing fun _goal(): JsonField<Goal> = goal

            /**
             * Returns the raw JSON value of [tone].
             *
             * Unlike [tone], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("tone") @ExcludeMissing fun _tone(): JsonField<String> = tone

            /**
             * Returns the raw JSON value of [topic].
             *
             * Unlike [topic], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("topic") @ExcludeMissing fun _topic(): JsonField<String> = topic

            /**
             * Returns the raw JSON value of [additionalContext].
             *
             * Unlike [additionalContext], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("additionalContext")
            @ExcludeMissing
            fun _additionalContext(): JsonField<String> = additionalContext

            /**
             * Returns the raw JSON value of [callToAction].
             *
             * Unlike [callToAction], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("callToAction")
            @ExcludeMissing
            fun _callToAction(): JsonField<String> = callToAction

            /**
             * Returns the raw JSON value of [mediaType].
             *
             * Unlike [mediaType], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("mediaType")
            @ExcludeMissing
            fun _mediaType(): JsonField<MediaType> = mediaType

            fun generate(): Boolean? = generate.getNullable("generate")

            fun candidateCount(): Long? = candidateCount.getNullable("candidateCount")

            @JsonProperty("generate") @ExcludeMissing fun _generate(): JsonField<Boolean> = generate

            @JsonProperty("candidateCount")
            @ExcludeMissing
            fun _candidateCount(): JsonField<Long> = candidateCount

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
                 * Returns a mutable builder for constructing an instance of [ComposeRefineRequest].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .goal()
                 * .tone()
                 * .topic()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [ComposeRefineRequest]. */
            class Builder internal constructor() {

                private var goal: JsonField<Goal>? = null
                private var step: JsonValue = JsonValue.from("refine")
                private var tone: JsonField<String>? = null
                private var topic: JsonField<String>? = null
                private var additionalContext: JsonField<String> = JsonMissing.of()
                private var callToAction: JsonField<String> = JsonMissing.of()
                private var mediaType: JsonField<MediaType> = JsonMissing.of()
                private var generate: JsonField<Boolean> = JsonMissing.of()
                private var candidateCount: JsonField<Long> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(composeRefineRequest: ComposeRefineRequest) = apply {
                    goal = composeRefineRequest.goal
                    step = composeRefineRequest.step
                    tone = composeRefineRequest.tone
                    topic = composeRefineRequest.topic
                    additionalContext = composeRefineRequest.additionalContext
                    callToAction = composeRefineRequest.callToAction
                    mediaType = composeRefineRequest.mediaType
                    generate = composeRefineRequest.generate
                    candidateCount = composeRefineRequest.candidateCount
                    additionalProperties = composeRefineRequest.additionalProperties.toMutableMap()
                }

                /** Editorial goal for the guidance. */
                fun goal(goal: Goal) = goal(JsonField.of(goal))

                /** Sets [Builder.goal] to an arbitrary JSON value. */
                fun goal(goal: JsonField<Goal>) = apply { this.goal = goal }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * Defaults to the following:
                 * ```kotlin
                 * JsonValue.from("refine")
                 * ```
                 */
                fun step(step: JsonValue) = apply { this.step = step }

                /** Requested writing tone. */
                fun tone(tone: String) = tone(JsonField.of(tone))

                /** Sets [Builder.tone] to an arbitrary JSON value. */
                fun tone(tone: JsonField<String>) = apply { this.tone = tone }

                /** Subject for the post. */
                fun topic(topic: String) = topic(JsonField.of(topic))

                /** Sets [Builder.topic] to an arbitrary JSON value. */
                fun topic(topic: JsonField<String>) = apply { this.topic = topic }

                /** Audience, constraints, sources, or other writing context. */
                fun additionalContext(additionalContext: String) =
                    additionalContext(JsonField.of(additionalContext))

                /** Sets [Builder.additionalContext] to an arbitrary JSON value. */
                fun additionalContext(additionalContext: JsonField<String>) = apply {
                    this.additionalContext = additionalContext
                }

                /** Specific action the draft should request. */
                fun callToAction(callToAction: String) = callToAction(JsonField.of(callToAction))

                /** Sets [Builder.callToAction] to an arbitrary JSON value. */
                fun callToAction(callToAction: JsonField<String>) = apply {
                    this.callToAction = callToAction
                }

                /** Planned media type. */
                fun mediaType(mediaType: MediaType) = mediaType(JsonField.of(mediaType))

                /** Sets [Builder.mediaType] to an arbitrary JSON value. */
                fun mediaType(mediaType: JsonField<MediaType>) = apply {
                    this.mediaType = mediaType
                }

                fun generate(generate: Boolean) = generate(JsonField.of(generate))

                fun generate(generate: JsonField<Boolean>) = apply { this.generate = generate }

                fun candidateCount(candidateCount: Long) =
                    candidateCount(JsonField.of(candidateCount))

                fun candidateCount(candidateCount: JsonField<Long>) = apply {
                    this.candidateCount = candidateCount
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
                 * Returns an immutable instance of [ComposeRefineRequest].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .goal()
                 * .tone()
                 * .topic()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): ComposeRefineRequest =
                    ComposeRefineRequest(
                        checkRequired("goal", goal),
                        step,
                        checkRequired("tone", tone),
                        checkRequired("topic", topic),
                        additionalContext,
                        callToAction,
                        mediaType,
                        generate,
                        candidateCount,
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
            fun validate(): ComposeRefineRequest = apply {
                if (validated) {
                    return@apply
                }

                goal().validate()
                _step().let {
                    if (it != JsonValue.from("refine")) {
                        throw XTwitterScraperInvalidDataException("'step' is invalid, received $it")
                    }
                }
                tone()
                topic()
                additionalContext()
                callToAction()
                mediaType()?.validate()
                generate()
                candidateCount()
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
                (if (generate.asKnown() == null) 0 else 1) +
                    (if (candidateCount.asKnown() == null) 0 else 1) +
                    (goal.asKnown()?.validity() ?: 0) +
                    step.let { if (it == JsonValue.from("refine")) 1 else 0 } +
                    (if (tone.asKnown() == null) 0 else 1) +
                    (if (topic.asKnown() == null) 0 else 1) +
                    (if (additionalContext.asKnown() == null) 0 else 1) +
                    (if (callToAction.asKnown() == null) 0 else 1) +
                    (mediaType.asKnown()?.validity() ?: 0)

            /** Editorial goal for the guidance. */
            class Goal @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /** Returns this class instance's raw value. */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    val ENGAGEMENT = of("engagement")

                    val FOLLOWERS = of("followers")

                    val AUTHORITY = of("authority")

                    val CONVERSATION = of("conversation")

                    fun of(value: String) = Goal(JsonField.of(value))
                }

                /** An enum containing [Goal]'s known values. */
                enum class Known {
                    ENGAGEMENT,
                    FOLLOWERS,
                    AUTHORITY,
                    CONVERSATION,
                }

                /**
                 * An enum containing [Goal]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Goal] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    ENGAGEMENT,
                    FOLLOWERS,
                    AUTHORITY,
                    CONVERSATION,
                    /**
                     * An enum member indicating that [Goal] was instantiated with an unknown value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 */
                fun value(): Value =
                    when (this) {
                        ENGAGEMENT -> Value.ENGAGEMENT
                        FOLLOWERS -> Value.FOLLOWERS
                        AUTHORITY -> Value.AUTHORITY
                        CONVERSATION -> Value.CONVERSATION
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * @throws XTwitterScraperInvalidDataException if this class instance's value is a
                 *   not a known member.
                 */
                fun known(): Known =
                    when (this) {
                        ENGAGEMENT -> Known.ENGAGEMENT
                        FOLLOWERS -> Known.FOLLOWERS
                        AUTHORITY -> Known.AUTHORITY
                        CONVERSATION -> Known.CONVERSATION
                        else -> throw XTwitterScraperInvalidDataException("Unknown Goal: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * @throws XTwitterScraperInvalidDataException if this class instance's value does
                 *   not have the expected primitive type.
                 */
                fun asString(): String =
                    _value().asString()
                        ?: throw XTwitterScraperInvalidDataException("Value is not a String")

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws XTwitterScraperInvalidDataException if any value type in this object
                 *   doesn't match its expected type.
                 */
                fun validate(): Goal = apply {
                    if (validated) {
                        return@apply
                    }

                    known()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: XTwitterScraperInvalidDataException) {
                        false
                    }

                internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Goal && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            /** Planned media type. */
            class MediaType @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /** Returns this class instance's raw value. */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    val PHOTO = of("photo")

                    val VIDEO = of("video")

                    val NONE = of("none")

                    fun of(value: String) = MediaType(JsonField.of(value))
                }

                /** An enum containing [MediaType]'s known values. */
                enum class Known {
                    PHOTO,
                    VIDEO,
                    NONE,
                }

                /**
                 * An enum containing [MediaType]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [MediaType] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    PHOTO,
                    VIDEO,
                    NONE,
                    /**
                     * An enum member indicating that [MediaType] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 */
                fun value(): Value =
                    when (this) {
                        PHOTO -> Value.PHOTO
                        VIDEO -> Value.VIDEO
                        NONE -> Value.NONE
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * @throws XTwitterScraperInvalidDataException if this class instance's value is a
                 *   not a known member.
                 */
                fun known(): Known =
                    when (this) {
                        PHOTO -> Known.PHOTO
                        VIDEO -> Known.VIDEO
                        NONE -> Known.NONE
                        else ->
                            throw XTwitterScraperInvalidDataException("Unknown MediaType: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * @throws XTwitterScraperInvalidDataException if this class instance's value does
                 *   not have the expected primitive type.
                 */
                fun asString(): String =
                    _value().asString()
                        ?: throw XTwitterScraperInvalidDataException("Value is not a String")

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws XTwitterScraperInvalidDataException if any value type in this object
                 *   doesn't match its expected type.
                 */
                fun validate(): MediaType = apply {
                    if (validated) {
                        return@apply
                    }

                    known()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: XTwitterScraperInvalidDataException) {
                        false
                    }

                internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is MediaType && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ComposeRefineRequest &&
                    goal == other.goal &&
                    step == other.step &&
                    tone == other.tone &&
                    topic == other.topic &&
                    additionalContext == other.additionalContext &&
                    callToAction == other.callToAction &&
                    mediaType == other.mediaType &&
                    generate == other.generate &&
                    candidateCount == other.candidateCount &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    goal,
                    step,
                    tone,
                    topic,
                    additionalContext,
                    callToAction,
                    mediaType,
                    generate,
                    candidateCount,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "ComposeRefineRequest{goal=$goal, step=$step, tone=$tone, topic=$topic, additionalContext=$additionalContext, callToAction=$callToAction, mediaType=$mediaType, generate=$generate, candidateCount=$candidateCount, additionalProperties=$additionalProperties}"
        }

        class ComposeScoreRequest
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val draft: JsonField<String>,
            private val step: JsonValue,
            private val hasLink: JsonField<Boolean>,
            private val hasMedia: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("draft") @ExcludeMissing draft: JsonField<String> = JsonMissing.of(),
                @JsonProperty("step") @ExcludeMissing step: JsonValue = JsonMissing.of(),
                @JsonProperty("hasLink")
                @ExcludeMissing
                hasLink: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("hasMedia")
                @ExcludeMissing
                hasMedia: JsonField<Boolean> = JsonMissing.of(),
            ) : this(draft, step, hasLink, hasMedia, mutableMapOf())

            /**
             * Full post text for deterministic editorial checks.
             *
             * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type
             *   or is unexpectedly missing or null.
             */
            fun draft(): String = draft.getRequired("draft")

            /**
             * Expected to always return the following:
             * ```kotlin
             * JsonValue.from("score")
             * ```
             */
            @JsonProperty("step") @ExcludeMissing fun _step(): JsonValue = step

            /**
             * True when a separate link card is attached.
             *
             * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
             */
            fun hasLink(): Boolean? = hasLink.getNullable("hasLink")

            /**
             * Accepted for backward compatibility. Text checks ignore this field.
             *
             * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
             */
            @Deprecated("Ignored. Remove this field. Use hasLink for a separate link card.")
            fun hasMedia(): Boolean? = hasMedia.getNullable("hasMedia")

            /**
             * Returns the raw JSON value of [draft].
             *
             * Unlike [draft], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("draft") @ExcludeMissing fun _draft(): JsonField<String> = draft

            /**
             * Returns the raw JSON value of [hasLink].
             *
             * Unlike [hasLink], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("hasLink") @ExcludeMissing fun _hasLink(): JsonField<Boolean> = hasLink

            /**
             * Returns the raw JSON value of [hasMedia].
             *
             * Unlike [hasMedia], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @Deprecated("Ignored. Remove this field. Use hasLink for a separate link card.")
            @JsonProperty("hasMedia")
            @ExcludeMissing
            fun _hasMedia(): JsonField<Boolean> = hasMedia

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
                 * Returns a mutable builder for constructing an instance of [ComposeScoreRequest].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .draft()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [ComposeScoreRequest]. */
            class Builder internal constructor() {

                private var draft: JsonField<String>? = null
                private var step: JsonValue = JsonValue.from("score")
                private var hasLink: JsonField<Boolean> = JsonMissing.of()
                private var hasMedia: JsonField<Boolean> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(composeScoreRequest: ComposeScoreRequest) = apply {
                    draft = composeScoreRequest.draft
                    step = composeScoreRequest.step
                    hasLink = composeScoreRequest.hasLink
                    hasMedia = composeScoreRequest.hasMedia
                    additionalProperties = composeScoreRequest.additionalProperties.toMutableMap()
                }

                /** Full post text for deterministic editorial checks. */
                fun draft(draft: String) = draft(JsonField.of(draft))

                /** Sets [Builder.draft] to an arbitrary JSON value. */
                fun draft(draft: JsonField<String>) = apply { this.draft = draft }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * Defaults to the following:
                 * ```kotlin
                 * JsonValue.from("score")
                 * ```
                 */
                fun step(step: JsonValue) = apply { this.step = step }

                /** True when a separate link card is attached. */
                fun hasLink(hasLink: Boolean) = hasLink(JsonField.of(hasLink))

                /** Sets [Builder.hasLink] to an arbitrary JSON value. */
                fun hasLink(hasLink: JsonField<Boolean>) = apply { this.hasLink = hasLink }

                /** Accepted for backward compatibility. Text checks ignore this field. */
                @Deprecated("Ignored. Remove this field. Use hasLink for a separate link card.")
                fun hasMedia(hasMedia: Boolean) = apply {
                    this.hasMedia = JsonField.of(hasMedia)
                }

                /** Sets [Builder.hasMedia] to an arbitrary JSON value. */
                @Deprecated("Ignored. Remove this field. Use hasLink for a separate link card.")
                fun hasMedia(hasMedia: JsonField<Boolean>) = apply { this.hasMedia = hasMedia }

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
                 * Returns an immutable instance of [ComposeScoreRequest].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .draft()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): ComposeScoreRequest =
                    ComposeScoreRequest(
                        checkRequired("draft", draft),
                        step,
                        hasLink,
                        hasMedia,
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
            fun validate(): ComposeScoreRequest = apply {
                if (validated) {
                    return@apply
                }

                draft()
                _step().let {
                    if (it != JsonValue.from("score")) {
                        throw XTwitterScraperInvalidDataException("'step' is invalid, received $it")
                    }
                }
                hasLink()
                hasMedia.getNullable("hasMedia")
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
                (if (draft.asKnown() == null) 0 else 1) +
                    step.let { if (it == JsonValue.from("score")) 1 else 0 } +
                    (if (hasLink.asKnown() == null) 0 else 1) +
                    (if (hasMedia.asKnown() == null) 0 else 1)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ComposeScoreRequest &&
                    draft == other.draft &&
                    step == other.step &&
                    hasLink == other.hasLink &&
                    hasMedia == other.hasMedia &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(draft, step, hasLink, hasMedia, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "ComposeScoreRequest{draft=$draft, step=$step, hasLink=$hasLink, hasMedia=$hasMedia, additionalProperties=$additionalProperties}"
        }

        class TargetStep @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {
                val REPLY = of("reply")
                val QUOTE = of("quote")

                fun of(value: String) = TargetStep(JsonField.of(value))
            }

            enum class Known {
                REPLY,
                QUOTE,
            }

            enum class Value {
                REPLY,
                QUOTE,
                _UNKNOWN,
            }

            fun value(): Value =
                when (this) {
                    REPLY -> Value.REPLY
                    QUOTE -> Value.QUOTE
                    else -> Value._UNKNOWN
                }

            fun known(): Known =
                when (this) {
                    REPLY -> Known.REPLY
                    QUOTE -> Known.QUOTE
                    else -> throw XTwitterScraperInvalidDataException("Unknown TargetStep $value")
                }

            fun asString(): String =
                _value().asString()
                    ?: throw XTwitterScraperInvalidDataException("Expected a string")

            fun validate(): TargetStep = apply { known() }

            fun isValid(): Boolean = value() != Value._UNKNOWN

            internal fun validity(): Int = if (isValid()) 1 else 0

            override fun equals(other: Any?) = other is TargetStep && value == other.value

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        class ComposeGenerateRequest
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val step: JsonValue,
            private val topic: JsonField<String>,
            private val goal: JsonField<ComposePrepareRequest.Goal>,
            private val styleUsername: JsonField<String>,
            private val generate: JsonField<Boolean>,
            private val candidateCount: JsonField<Long>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {
            @JsonCreator
            private constructor(
                @JsonProperty("step") @ExcludeMissing step: JsonValue = JsonMissing.of(),
                @JsonProperty("topic") @ExcludeMissing topic: JsonField<String> = JsonMissing.of(),
                @JsonProperty("goal")
                @ExcludeMissing
                goal: JsonField<ComposePrepareRequest.Goal> = JsonMissing.of(),
                @JsonProperty("styleUsername")
                @ExcludeMissing
                styleUsername: JsonField<String> = JsonMissing.of(),
                @JsonProperty("generate")
                @ExcludeMissing
                generate: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("candidateCount")
                @ExcludeMissing
                candidateCount: JsonField<Long> = JsonMissing.of(),
            ) : this(step, topic, goal, styleUsername, generate, candidateCount, mutableMapOf())

            fun topic(): String = topic.getRequired("topic")

            fun goal(): ComposePrepareRequest.Goal? = goal.getNullable("goal")

            fun styleUsername(): String? = styleUsername.getNullable("styleUsername")

            fun generate(): Boolean? = generate.getNullable("generate")

            fun candidateCount(): Long? = candidateCount.getNullable("candidateCount")

            @JsonProperty("step") @ExcludeMissing fun _step(): JsonValue = step

            @JsonProperty("topic") @ExcludeMissing fun _topic(): JsonField<String> = topic

            @JsonProperty("goal")
            @ExcludeMissing
            fun _goal(): JsonField<ComposePrepareRequest.Goal> = goal

            @JsonProperty("styleUsername")
            @ExcludeMissing
            fun _styleUsername(): JsonField<String> = styleUsername

            @JsonProperty("generate") @ExcludeMissing fun _generate(): JsonField<Boolean> = generate

            @JsonProperty("candidateCount")
            @ExcludeMissing
            fun _candidateCount(): JsonField<Long> = candidateCount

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
                private var step: JsonValue = JsonValue.from("generate")
                private var topic: JsonField<String>? = null
                private var goal: JsonField<ComposePrepareRequest.Goal> = JsonMissing.of()
                private var styleUsername: JsonField<String> = JsonMissing.of()
                private var generate: JsonField<Boolean> = JsonMissing.of()
                private var candidateCount: JsonField<Long> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(value: ComposeGenerateRequest) = apply {
                    step = value.step
                    topic = value.topic
                    goal = value.goal
                    styleUsername = value.styleUsername
                    generate = value.generate
                    candidateCount = value.candidateCount
                    additionalProperties = value.additionalProperties.toMutableMap()
                }

                fun step(step: JsonValue) = apply { this.step = step }

                fun topic(topic: String) = topic(JsonField.of(topic))

                fun topic(topic: JsonField<String>) = apply { this.topic = topic }

                fun goal(goal: ComposePrepareRequest.Goal) = goal(JsonField.of(goal))

                fun goal(goal: JsonField<ComposePrepareRequest.Goal>) = apply { this.goal = goal }

                fun styleUsername(styleUsername: String) =
                    styleUsername(JsonField.of(styleUsername))

                fun styleUsername(styleUsername: JsonField<String>) = apply {
                    this.styleUsername = styleUsername
                }

                fun generate(generate: Boolean) = generate(JsonField.of(generate))

                fun generate(generate: JsonField<Boolean>) = apply { this.generate = generate }

                fun candidateCount(candidateCount: Long) =
                    candidateCount(JsonField.of(candidateCount))

                fun candidateCount(candidateCount: JsonField<Long>) = apply {
                    this.candidateCount = candidateCount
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

                fun build(): ComposeGenerateRequest =
                    ComposeGenerateRequest(
                        step,
                        checkRequired("topic", topic),
                        goal,
                        styleUsername,
                        generate,
                        candidateCount,
                        additionalProperties.toMutableMap(),
                    )
            }

            fun validate(): ComposeGenerateRequest = apply {
                if (step != JsonValue.from("generate"))
                    throw XTwitterScraperInvalidDataException("Invalid step $step")
                topic()
                goal()?.validate()
                styleUsername()
                generate()
                candidateCount()
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: XTwitterScraperInvalidDataException) {
                    false
                }

            internal fun validity(): Int =
                (if (step == JsonValue.from("generate")) 1 else 0) +
                    (if (topic.asKnown() == null) 0 else 1) +
                    (goal.asKnown()?.validity() ?: 0) +
                    (if (styleUsername.asKnown() == null) 0 else 1) +
                    (if (generate.asKnown() == null) 0 else 1) +
                    (if (candidateCount.asKnown() == null) 0 else 1)

            override fun equals(other: Any?): Boolean =
                this === other ||
                    (other is ComposeGenerateRequest &&
                        step == other.step &&
                        topic == other.topic &&
                        goal == other.goal &&
                        styleUsername == other.styleUsername &&
                        generate == other.generate &&
                        candidateCount == other.candidateCount &&
                        additionalProperties == other.additionalProperties)

            override fun hashCode(): Int =
                Objects.hash(
                    step,
                    topic,
                    goal,
                    styleUsername,
                    generate,
                    candidateCount,
                    additionalProperties,
                )

            override fun toString() =
                "ComposeGenerateRequest{step=$step, topic=$topic, goal=$goal, styleUsername=$styleUsername, generate=$generate, candidateCount=$candidateCount, additionalProperties=$additionalProperties}"
        }

        class ComposeTargetTextRequest
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val step: JsonField<TargetStep>,
            private val targetText: JsonField<String>,
            private val additionalContext: JsonField<String>,
            private val styleUsername: JsonField<String>,
            private val tone: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {
            @JsonCreator
            private constructor(
                @JsonProperty("step")
                @ExcludeMissing
                step: JsonField<TargetStep> = JsonMissing.of(),
                @JsonProperty("targetText")
                @ExcludeMissing
                targetText: JsonField<String> = JsonMissing.of(),
                @JsonProperty("additionalContext")
                @ExcludeMissing
                additionalContext: JsonField<String> = JsonMissing.of(),
                @JsonProperty("styleUsername")
                @ExcludeMissing
                styleUsername: JsonField<String> = JsonMissing.of(),
                @JsonProperty("tone") @ExcludeMissing tone: JsonField<String> = JsonMissing.of(),
            ) : this(step, targetText, additionalContext, styleUsername, tone, mutableMapOf())

            fun step(): TargetStep = step.getRequired("step")

            fun targetText(): String = targetText.getRequired("targetText")

            fun additionalContext(): String? = additionalContext.getNullable("additionalContext")

            fun styleUsername(): String? = styleUsername.getNullable("styleUsername")

            fun tone(): String? = tone.getNullable("tone")

            @JsonProperty("step") @ExcludeMissing fun _step(): JsonField<TargetStep> = step

            @JsonProperty("targetText")
            @ExcludeMissing
            fun _targetText(): JsonField<String> = targetText

            @JsonProperty("additionalContext")
            @ExcludeMissing
            fun _additionalContext(): JsonField<String> = additionalContext

            @JsonProperty("styleUsername")
            @ExcludeMissing
            fun _styleUsername(): JsonField<String> = styleUsername

            @JsonProperty("tone") @ExcludeMissing fun _tone(): JsonField<String> = tone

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
                private var step: JsonField<TargetStep>? = null
                private var targetText: JsonField<String>? = null
                private var additionalContext: JsonField<String> = JsonMissing.of()
                private var styleUsername: JsonField<String> = JsonMissing.of()
                private var tone: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(value: ComposeTargetTextRequest) = apply {
                    step = value.step
                    targetText = value.targetText
                    additionalContext = value.additionalContext
                    styleUsername = value.styleUsername
                    tone = value.tone
                    additionalProperties = value.additionalProperties.toMutableMap()
                }

                fun step(step: TargetStep) = step(JsonField.of(step))

                fun step(step: JsonField<TargetStep>) = apply { this.step = step }

                fun targetText(targetText: String) = targetText(JsonField.of(targetText))

                fun targetText(targetText: JsonField<String>) = apply {
                    this.targetText = targetText
                }

                fun additionalContext(additionalContext: String) =
                    additionalContext(JsonField.of(additionalContext))

                fun additionalContext(additionalContext: JsonField<String>) = apply {
                    this.additionalContext = additionalContext
                }

                fun styleUsername(styleUsername: String) =
                    styleUsername(JsonField.of(styleUsername))

                fun styleUsername(styleUsername: JsonField<String>) = apply {
                    this.styleUsername = styleUsername
                }

                fun tone(tone: String) = tone(JsonField.of(tone))

                fun tone(tone: JsonField<String>) = apply { this.tone = tone }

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

                fun build(): ComposeTargetTextRequest =
                    ComposeTargetTextRequest(
                        checkRequired("step", step),
                        checkRequired("targetText", targetText),
                        additionalContext,
                        styleUsername,
                        tone,
                        additionalProperties.toMutableMap(),
                    )
            }

            fun validate(): ComposeTargetTextRequest = apply {
                step().validate()
                targetText()
                additionalContext()
                styleUsername()
                tone()
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: XTwitterScraperInvalidDataException) {
                    false
                }

            internal fun validity(): Int =
                (step.asKnown()?.validity() ?: 0) +
                    (if (targetText.asKnown() == null) 0 else 1) +
                    (if (additionalContext.asKnown() == null) 0 else 1) +
                    (if (styleUsername.asKnown() == null) 0 else 1) +
                    (if (tone.asKnown() == null) 0 else 1)

            override fun equals(other: Any?): Boolean =
                this === other ||
                    (other is ComposeTargetTextRequest &&
                        step == other.step &&
                        targetText == other.targetText &&
                        additionalContext == other.additionalContext &&
                        styleUsername == other.styleUsername &&
                        tone == other.tone &&
                        additionalProperties == other.additionalProperties)

            override fun hashCode(): Int =
                Objects.hash(
                    step,
                    targetText,
                    additionalContext,
                    styleUsername,
                    tone,
                    additionalProperties,
                )

            override fun toString() =
                "ComposeTargetTextRequest{step=$step, targetText=$targetText, additionalContext=$additionalContext, styleUsername=$styleUsername, tone=$tone, additionalProperties=$additionalProperties}"
        }

        class ComposeTargetIdRequest
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val step: JsonField<TargetStep>,
            private val tweetId: JsonField<String>,
            private val additionalContext: JsonField<String>,
            private val styleUsername: JsonField<String>,
            private val tone: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {
            @JsonCreator
            private constructor(
                @JsonProperty("step")
                @ExcludeMissing
                step: JsonField<TargetStep> = JsonMissing.of(),
                @JsonProperty("tweetId")
                @ExcludeMissing
                tweetId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("additionalContext")
                @ExcludeMissing
                additionalContext: JsonField<String> = JsonMissing.of(),
                @JsonProperty("styleUsername")
                @ExcludeMissing
                styleUsername: JsonField<String> = JsonMissing.of(),
                @JsonProperty("tone") @ExcludeMissing tone: JsonField<String> = JsonMissing.of(),
            ) : this(step, tweetId, additionalContext, styleUsername, tone, mutableMapOf())

            fun step(): TargetStep = step.getRequired("step")

            fun tweetId(): String = tweetId.getRequired("tweetId")

            fun additionalContext(): String? = additionalContext.getNullable("additionalContext")

            fun styleUsername(): String? = styleUsername.getNullable("styleUsername")

            fun tone(): String? = tone.getNullable("tone")

            @JsonProperty("step") @ExcludeMissing fun _step(): JsonField<TargetStep> = step

            @JsonProperty("tweetId") @ExcludeMissing fun _tweetId(): JsonField<String> = tweetId

            @JsonProperty("additionalContext")
            @ExcludeMissing
            fun _additionalContext(): JsonField<String> = additionalContext

            @JsonProperty("styleUsername")
            @ExcludeMissing
            fun _styleUsername(): JsonField<String> = styleUsername

            @JsonProperty("tone") @ExcludeMissing fun _tone(): JsonField<String> = tone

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
                private var step: JsonField<TargetStep>? = null
                private var tweetId: JsonField<String>? = null
                private var additionalContext: JsonField<String> = JsonMissing.of()
                private var styleUsername: JsonField<String> = JsonMissing.of()
                private var tone: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(value: ComposeTargetIdRequest) = apply {
                    step = value.step
                    tweetId = value.tweetId
                    additionalContext = value.additionalContext
                    styleUsername = value.styleUsername
                    tone = value.tone
                    additionalProperties = value.additionalProperties.toMutableMap()
                }

                fun step(step: TargetStep) = step(JsonField.of(step))

                fun step(step: JsonField<TargetStep>) = apply { this.step = step }

                fun tweetId(tweetId: String) = tweetId(JsonField.of(tweetId))

                fun tweetId(tweetId: JsonField<String>) = apply { this.tweetId = tweetId }

                fun additionalContext(additionalContext: String) =
                    additionalContext(JsonField.of(additionalContext))

                fun additionalContext(additionalContext: JsonField<String>) = apply {
                    this.additionalContext = additionalContext
                }

                fun styleUsername(styleUsername: String) =
                    styleUsername(JsonField.of(styleUsername))

                fun styleUsername(styleUsername: JsonField<String>) = apply {
                    this.styleUsername = styleUsername
                }

                fun tone(tone: String) = tone(JsonField.of(tone))

                fun tone(tone: JsonField<String>) = apply { this.tone = tone }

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

                fun build(): ComposeTargetIdRequest =
                    ComposeTargetIdRequest(
                        checkRequired("step", step),
                        checkRequired("tweetId", tweetId),
                        additionalContext,
                        styleUsername,
                        tone,
                        additionalProperties.toMutableMap(),
                    )
            }

            fun validate(): ComposeTargetIdRequest = apply {
                step().validate()
                tweetId()
                additionalContext()
                styleUsername()
                tone()
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: XTwitterScraperInvalidDataException) {
                    false
                }

            internal fun validity(): Int =
                (step.asKnown()?.validity() ?: 0) +
                    (if (tweetId.asKnown() == null) 0 else 1) +
                    (if (additionalContext.asKnown() == null) 0 else 1) +
                    (if (styleUsername.asKnown() == null) 0 else 1) +
                    (if (tone.asKnown() == null) 0 else 1)

            override fun equals(other: Any?): Boolean =
                this === other ||
                    (other is ComposeTargetIdRequest &&
                        step == other.step &&
                        tweetId == other.tweetId &&
                        additionalContext == other.additionalContext &&
                        styleUsername == other.styleUsername &&
                        tone == other.tone &&
                        additionalProperties == other.additionalProperties)

            override fun hashCode(): Int =
                Objects.hash(
                    step,
                    tweetId,
                    additionalContext,
                    styleUsername,
                    tone,
                    additionalProperties,
                )

            override fun toString() =
                "ComposeTargetIdRequest{step=$step, tweetId=$tweetId, additionalContext=$additionalContext, styleUsername=$styleUsername, tone=$tone, additionalProperties=$additionalProperties}"
        }

        class ComposeHumanizeRequest
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val step: JsonValue,
            private val draft: JsonField<String>,
            private val additionalContext: JsonField<String>,
            private val styleUsername: JsonField<String>,
            private val tone: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {
            @JsonCreator
            private constructor(
                @JsonProperty("step") @ExcludeMissing step: JsonValue = JsonMissing.of(),
                @JsonProperty("draft") @ExcludeMissing draft: JsonField<String> = JsonMissing.of(),
                @JsonProperty("additionalContext")
                @ExcludeMissing
                additionalContext: JsonField<String> = JsonMissing.of(),
                @JsonProperty("styleUsername")
                @ExcludeMissing
                styleUsername: JsonField<String> = JsonMissing.of(),
                @JsonProperty("tone") @ExcludeMissing tone: JsonField<String> = JsonMissing.of(),
            ) : this(step, draft, additionalContext, styleUsername, tone, mutableMapOf())

            fun draft(): String = draft.getRequired("draft")

            fun additionalContext(): String? = additionalContext.getNullable("additionalContext")

            fun styleUsername(): String? = styleUsername.getNullable("styleUsername")

            fun tone(): String? = tone.getNullable("tone")

            @JsonProperty("step") @ExcludeMissing fun _step(): JsonValue = step

            @JsonProperty("draft") @ExcludeMissing fun _draft(): JsonField<String> = draft

            @JsonProperty("additionalContext")
            @ExcludeMissing
            fun _additionalContext(): JsonField<String> = additionalContext

            @JsonProperty("styleUsername")
            @ExcludeMissing
            fun _styleUsername(): JsonField<String> = styleUsername

            @JsonProperty("tone") @ExcludeMissing fun _tone(): JsonField<String> = tone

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
                private var step: JsonValue = JsonValue.from("humanize")
                private var draft: JsonField<String>? = null
                private var additionalContext: JsonField<String> = JsonMissing.of()
                private var styleUsername: JsonField<String> = JsonMissing.of()
                private var tone: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(value: ComposeHumanizeRequest) = apply {
                    step = value.step
                    draft = value.draft
                    additionalContext = value.additionalContext
                    styleUsername = value.styleUsername
                    tone = value.tone
                    additionalProperties = value.additionalProperties.toMutableMap()
                }

                fun step(step: JsonValue) = apply { this.step = step }

                fun draft(draft: String) = draft(JsonField.of(draft))

                fun draft(draft: JsonField<String>) = apply { this.draft = draft }

                fun additionalContext(additionalContext: String) =
                    additionalContext(JsonField.of(additionalContext))

                fun additionalContext(additionalContext: JsonField<String>) = apply {
                    this.additionalContext = additionalContext
                }

                fun styleUsername(styleUsername: String) =
                    styleUsername(JsonField.of(styleUsername))

                fun styleUsername(styleUsername: JsonField<String>) = apply {
                    this.styleUsername = styleUsername
                }

                fun tone(tone: String) = tone(JsonField.of(tone))

                fun tone(tone: JsonField<String>) = apply { this.tone = tone }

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

                fun build(): ComposeHumanizeRequest =
                    ComposeHumanizeRequest(
                        step,
                        checkRequired("draft", draft),
                        additionalContext,
                        styleUsername,
                        tone,
                        additionalProperties.toMutableMap(),
                    )
            }

            fun validate(): ComposeHumanizeRequest = apply {
                if (step != JsonValue.from("humanize"))
                    throw XTwitterScraperInvalidDataException("Invalid step $step")
                draft()
                additionalContext()
                styleUsername()
                tone()
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: XTwitterScraperInvalidDataException) {
                    false
                }

            internal fun validity(): Int =
                (if (step == JsonValue.from("humanize")) 1 else 0) +
                    (if (draft.asKnown() == null) 0 else 1) +
                    (if (additionalContext.asKnown() == null) 0 else 1) +
                    (if (styleUsername.asKnown() == null) 0 else 1) +
                    (if (tone.asKnown() == null) 0 else 1)

            override fun equals(other: Any?): Boolean =
                this === other ||
                    (other is ComposeHumanizeRequest &&
                        step == other.step &&
                        draft == other.draft &&
                        additionalContext == other.additionalContext &&
                        styleUsername == other.styleUsername &&
                        tone == other.tone &&
                        additionalProperties == other.additionalProperties)

            override fun hashCode(): Int =
                Objects.hash(
                    step,
                    draft,
                    additionalContext,
                    styleUsername,
                    tone,
                    additionalProperties,
                )

            override fun toString() =
                "ComposeHumanizeRequest{step=$step, draft=$draft, additionalContext=$additionalContext, styleUsername=$styleUsername, tone=$tone, additionalProperties=$additionalProperties}"
        }

        class ComposeThreadRequest
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val step: JsonValue,
            private val topic: JsonField<String>,
            private val count: JsonField<Long>,
            private val additionalContext: JsonField<String>,
            private val styleUsername: JsonField<String>,
            private val tone: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {
            @JsonCreator
            private constructor(
                @JsonProperty("step") @ExcludeMissing step: JsonValue = JsonMissing.of(),
                @JsonProperty("topic") @ExcludeMissing topic: JsonField<String> = JsonMissing.of(),
                @JsonProperty("count") @ExcludeMissing count: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("additionalContext")
                @ExcludeMissing
                additionalContext: JsonField<String> = JsonMissing.of(),
                @JsonProperty("styleUsername")
                @ExcludeMissing
                styleUsername: JsonField<String> = JsonMissing.of(),
                @JsonProperty("tone") @ExcludeMissing tone: JsonField<String> = JsonMissing.of(),
            ) : this(step, topic, count, additionalContext, styleUsername, tone, mutableMapOf())

            fun topic(): String = topic.getRequired("topic")

            fun count(): Long? = count.getNullable("count")

            fun additionalContext(): String? = additionalContext.getNullable("additionalContext")

            fun styleUsername(): String? = styleUsername.getNullable("styleUsername")

            fun tone(): String? = tone.getNullable("tone")

            @JsonProperty("step") @ExcludeMissing fun _step(): JsonValue = step

            @JsonProperty("topic") @ExcludeMissing fun _topic(): JsonField<String> = topic

            @JsonProperty("count") @ExcludeMissing fun _count(): JsonField<Long> = count

            @JsonProperty("additionalContext")
            @ExcludeMissing
            fun _additionalContext(): JsonField<String> = additionalContext

            @JsonProperty("styleUsername")
            @ExcludeMissing
            fun _styleUsername(): JsonField<String> = styleUsername

            @JsonProperty("tone") @ExcludeMissing fun _tone(): JsonField<String> = tone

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
                private var step: JsonValue = JsonValue.from("thread")
                private var topic: JsonField<String>? = null
                private var count: JsonField<Long> = JsonMissing.of()
                private var additionalContext: JsonField<String> = JsonMissing.of()
                private var styleUsername: JsonField<String> = JsonMissing.of()
                private var tone: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(value: ComposeThreadRequest) = apply {
                    step = value.step
                    topic = value.topic
                    count = value.count
                    additionalContext = value.additionalContext
                    styleUsername = value.styleUsername
                    tone = value.tone
                    additionalProperties = value.additionalProperties.toMutableMap()
                }

                fun step(step: JsonValue) = apply { this.step = step }

                fun topic(topic: String) = topic(JsonField.of(topic))

                fun topic(topic: JsonField<String>) = apply { this.topic = topic }

                fun count(count: Long) = count(JsonField.of(count))

                fun count(count: JsonField<Long>) = apply { this.count = count }

                fun additionalContext(additionalContext: String) =
                    additionalContext(JsonField.of(additionalContext))

                fun additionalContext(additionalContext: JsonField<String>) = apply {
                    this.additionalContext = additionalContext
                }

                fun styleUsername(styleUsername: String) =
                    styleUsername(JsonField.of(styleUsername))

                fun styleUsername(styleUsername: JsonField<String>) = apply {
                    this.styleUsername = styleUsername
                }

                fun tone(tone: String) = tone(JsonField.of(tone))

                fun tone(tone: JsonField<String>) = apply { this.tone = tone }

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

                fun build(): ComposeThreadRequest =
                    ComposeThreadRequest(
                        step,
                        checkRequired("topic", topic),
                        count,
                        additionalContext,
                        styleUsername,
                        tone,
                        additionalProperties.toMutableMap(),
                    )
            }

            fun validate(): ComposeThreadRequest = apply {
                if (step != JsonValue.from("thread"))
                    throw XTwitterScraperInvalidDataException("Invalid step $step")
                topic()
                count()
                additionalContext()
                styleUsername()
                tone()
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: XTwitterScraperInvalidDataException) {
                    false
                }

            internal fun validity(): Int =
                (if (step == JsonValue.from("thread")) 1 else 0) +
                    (if (topic.asKnown() == null) 0 else 1) +
                    (if (count.asKnown() == null) 0 else 1) +
                    (if (additionalContext.asKnown() == null) 0 else 1) +
                    (if (styleUsername.asKnown() == null) 0 else 1) +
                    (if (tone.asKnown() == null) 0 else 1)

            override fun equals(other: Any?): Boolean =
                this === other ||
                    (other is ComposeThreadRequest &&
                        step == other.step &&
                        topic == other.topic &&
                        count == other.count &&
                        additionalContext == other.additionalContext &&
                        styleUsername == other.styleUsername &&
                        tone == other.tone &&
                        additionalProperties == other.additionalProperties)

            override fun hashCode(): Int =
                Objects.hash(
                    step,
                    topic,
                    count,
                    additionalContext,
                    styleUsername,
                    tone,
                    additionalProperties,
                )

            override fun toString() =
                "ComposeThreadRequest{step=$step, topic=$topic, count=$count, additionalContext=$additionalContext, styleUsername=$styleUsername, tone=$tone, additionalProperties=$additionalProperties}"
        }

        class ComposeHooksRequest
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val step: JsonValue,
            private val topic: JsonField<String>,
            private val count: JsonField<Long>,
            private val additionalContext: JsonField<String>,
            private val styleUsername: JsonField<String>,
            private val tone: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {
            @JsonCreator
            private constructor(
                @JsonProperty("step") @ExcludeMissing step: JsonValue = JsonMissing.of(),
                @JsonProperty("topic") @ExcludeMissing topic: JsonField<String> = JsonMissing.of(),
                @JsonProperty("count") @ExcludeMissing count: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("additionalContext")
                @ExcludeMissing
                additionalContext: JsonField<String> = JsonMissing.of(),
                @JsonProperty("styleUsername")
                @ExcludeMissing
                styleUsername: JsonField<String> = JsonMissing.of(),
                @JsonProperty("tone") @ExcludeMissing tone: JsonField<String> = JsonMissing.of(),
            ) : this(step, topic, count, additionalContext, styleUsername, tone, mutableMapOf())

            fun topic(): String = topic.getRequired("topic")

            fun count(): Long? = count.getNullable("count")

            fun additionalContext(): String? = additionalContext.getNullable("additionalContext")

            fun styleUsername(): String? = styleUsername.getNullable("styleUsername")

            fun tone(): String? = tone.getNullable("tone")

            @JsonProperty("step") @ExcludeMissing fun _step(): JsonValue = step

            @JsonProperty("topic") @ExcludeMissing fun _topic(): JsonField<String> = topic

            @JsonProperty("count") @ExcludeMissing fun _count(): JsonField<Long> = count

            @JsonProperty("additionalContext")
            @ExcludeMissing
            fun _additionalContext(): JsonField<String> = additionalContext

            @JsonProperty("styleUsername")
            @ExcludeMissing
            fun _styleUsername(): JsonField<String> = styleUsername

            @JsonProperty("tone") @ExcludeMissing fun _tone(): JsonField<String> = tone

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
                private var step: JsonValue = JsonValue.from("hooks")
                private var topic: JsonField<String>? = null
                private var count: JsonField<Long> = JsonMissing.of()
                private var additionalContext: JsonField<String> = JsonMissing.of()
                private var styleUsername: JsonField<String> = JsonMissing.of()
                private var tone: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(value: ComposeHooksRequest) = apply {
                    step = value.step
                    topic = value.topic
                    count = value.count
                    additionalContext = value.additionalContext
                    styleUsername = value.styleUsername
                    tone = value.tone
                    additionalProperties = value.additionalProperties.toMutableMap()
                }

                fun step(step: JsonValue) = apply { this.step = step }

                fun topic(topic: String) = topic(JsonField.of(topic))

                fun topic(topic: JsonField<String>) = apply { this.topic = topic }

                fun count(count: Long) = count(JsonField.of(count))

                fun count(count: JsonField<Long>) = apply { this.count = count }

                fun additionalContext(additionalContext: String) =
                    additionalContext(JsonField.of(additionalContext))

                fun additionalContext(additionalContext: JsonField<String>) = apply {
                    this.additionalContext = additionalContext
                }

                fun styleUsername(styleUsername: String) =
                    styleUsername(JsonField.of(styleUsername))

                fun styleUsername(styleUsername: JsonField<String>) = apply {
                    this.styleUsername = styleUsername
                }

                fun tone(tone: String) = tone(JsonField.of(tone))

                fun tone(tone: JsonField<String>) = apply { this.tone = tone }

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

                fun build(): ComposeHooksRequest =
                    ComposeHooksRequest(
                        step,
                        checkRequired("topic", topic),
                        count,
                        additionalContext,
                        styleUsername,
                        tone,
                        additionalProperties.toMutableMap(),
                    )
            }

            fun validate(): ComposeHooksRequest = apply {
                if (step != JsonValue.from("hooks"))
                    throw XTwitterScraperInvalidDataException("Invalid step $step")
                topic()
                count()
                additionalContext()
                styleUsername()
                tone()
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: XTwitterScraperInvalidDataException) {
                    false
                }

            internal fun validity(): Int =
                (if (step == JsonValue.from("hooks")) 1 else 0) +
                    (if (topic.asKnown() == null) 0 else 1) +
                    (if (count.asKnown() == null) 0 else 1) +
                    (if (additionalContext.asKnown() == null) 0 else 1) +
                    (if (styleUsername.asKnown() == null) 0 else 1) +
                    (if (tone.asKnown() == null) 0 else 1)

            override fun equals(other: Any?): Boolean =
                this === other ||
                    (other is ComposeHooksRequest &&
                        step == other.step &&
                        topic == other.topic &&
                        count == other.count &&
                        additionalContext == other.additionalContext &&
                        styleUsername == other.styleUsername &&
                        tone == other.tone &&
                        additionalProperties == other.additionalProperties)

            override fun hashCode(): Int =
                Objects.hash(
                    step,
                    topic,
                    count,
                    additionalContext,
                    styleUsername,
                    tone,
                    additionalProperties,
                )

            override fun toString() =
                "ComposeHooksRequest{step=$step, topic=$topic, count=$count, additionalContext=$additionalContext, styleUsername=$styleUsername, tone=$tone, additionalProperties=$additionalProperties}"
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ComposeCreateParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "ComposeCreateParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
