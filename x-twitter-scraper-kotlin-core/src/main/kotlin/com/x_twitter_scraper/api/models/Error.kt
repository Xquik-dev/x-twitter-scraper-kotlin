// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.models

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
import com.x_twitter_scraper.api.core.allMaxBy
import com.x_twitter_scraper.api.core.checkRequired
import com.x_twitter_scraper.api.core.getOrThrow
import com.x_twitter_scraper.api.core.toImmutable
import com.x_twitter_scraper.api.errors.XTwitterScraperInvalidDataException
import java.util.Collections
import java.util.Objects

/**
 * Error response. Default v1 returns a legacy string error code. Send `xquik-api-contract:
 * 2026-04-29` to receive the structured best-practice error object.
 */
class Error
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val error: JsonField<InnerError>,
    private val message: JsonField<String>,
    private val reason: JsonField<String>,
    private val retryAfter: JsonField<Long>,
    private val retryAfterMs: JsonField<Long>,
    private val nextStep: JsonField<String>,
    private val parameter: JsonField<String>,
    private val required: JsonField<List<String>>,
    private val requiredPermission: JsonField<String>,
    private val requiredScope: JsonField<String>,
    private val allowedFields: JsonField<List<String>>,
    private val fieldErrors: JsonField<List<FieldError>>,
    private val skipped: JsonField<List<PaginatedTweets.Skipped>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("error") @ExcludeMissing error: JsonField<InnerError> = JsonMissing.of(),
        @JsonProperty("message") @ExcludeMissing message: JsonField<String> = JsonMissing.of(),
        @JsonProperty("reason") @ExcludeMissing reason: JsonField<String> = JsonMissing.of(),
        @JsonProperty("retryAfter") @ExcludeMissing retryAfter: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("retryAfterMs")
        @ExcludeMissing
        retryAfterMs: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("next_step") @ExcludeMissing nextStep: JsonField<String> = JsonMissing.of(),
        @JsonProperty("parameter") @ExcludeMissing parameter: JsonField<String> = JsonMissing.of(),
        @JsonProperty("required")
        @ExcludeMissing
        required: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("requiredPermission")
        @ExcludeMissing
        requiredPermission: JsonField<String> = JsonMissing.of(),
        @JsonProperty("requiredScope")
        @ExcludeMissing
        requiredScope: JsonField<String> = JsonMissing.of(),
        @JsonProperty("allowedFields")
        @ExcludeMissing
        allowedFields: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("fieldErrors")
        @ExcludeMissing
        fieldErrors: JsonField<List<FieldError>> = JsonMissing.of(),
        @JsonProperty("skipped")
        @ExcludeMissing
        skipped: JsonField<List<PaginatedTweets.Skipped>> = JsonMissing.of(),
    ) : this(
        error,
        message,
        reason,
        retryAfter,
        retryAfterMs,
        nextStep,
        parameter,
        required,
        requiredPermission,
        requiredScope,
        allowedFields,
        fieldErrors,
        skipped,
        mutableMapOf(),
    )

    /**
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null.
     */
    fun error(): InnerError = error.getRequired("error")

    /**
     * Human-readable error guidance.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun message(): String? = message.getNullable("message")

    /**
     * Why the request failed.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun reason(): String? = reason.getNullable("reason")

    /**
     * Seconds until the next permitted request.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun retryAfter(): Long? = retryAfter.getNullable("retryAfter")

    /**
     * Required wait in milliseconds.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun retryAfterMs(): Long? = retryAfterMs.getNullable("retryAfterMs")

    /**
     * What to do next. Every JSON error answer has one, except 499 when the caller already hung up.
     * A temporary error says to wait, then send the same request again. Retry-After names the wait
     * when sent. Any other error names the change it needs and says the same request fails the same
     * way.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun nextStep(): String? = nextStep.getNullable("next_step")

    /**
     * Returns the raw JSON value of [error].
     *
     * Unlike [error], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("error") @ExcludeMissing fun _error(): JsonField<InnerError> = error

    /**
     * Returns the raw JSON value of [message].
     *
     * Unlike [message], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("message") @ExcludeMissing fun _message(): JsonField<String> = message

    /**
     * Returns the raw JSON value of [reason].
     *
     * Unlike [reason], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonField<String> = reason

    /**
     * Returns the raw JSON value of [retryAfter].
     *
     * Unlike [retryAfter], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("retryAfter") @ExcludeMissing fun _retryAfter(): JsonField<Long> = retryAfter

    /**
     * Returns the raw JSON value of [retryAfterMs].
     *
     * Unlike [retryAfterMs], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("retryAfterMs")
    @ExcludeMissing
    fun _retryAfterMs(): JsonField<Long> = retryAfterMs

    /**
     * Returns the raw JSON value of [nextStep].
     *
     * Unlike [nextStep], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("next_step") @ExcludeMissing fun _nextStep(): JsonField<String> = nextStep

    /** The invalid query parameter. */
    fun parameter(): String? = parameter.getNullable("parameter")

    @JsonProperty("parameter") @ExcludeMissing fun _parameter(): JsonField<String> = parameter

    /** Query parameters to send together. */
    fun required(): List<String>? = required.getNullable("required")

    @JsonProperty("required") @ExcludeMissing fun _required(): JsonField<List<String>> = required

    /** The API key permission the request needs. */
    fun requiredPermission(): String? = requiredPermission.getNullable("requiredPermission")

    @JsonProperty("requiredPermission")
    @ExcludeMissing
    fun _requiredPermission(): JsonField<String> = requiredPermission

    /** The API key scope the request needs. */
    fun requiredScope(): String? = requiredScope.getNullable("requiredScope")

    @JsonProperty("requiredScope")
    @ExcludeMissing
    fun _requiredScope(): JsonField<String> = requiredScope

    /** Valid names at the first unrecognized field. */
    fun allowedFields(): List<String>? = allowedFields.getNullable("allowedFields")

    @JsonProperty("allowedFields")
    @ExcludeMissing
    fun _allowedFields(): JsonField<List<String>> = allowedFields

    /** Invalid field selections and suggested names. */
    fun fieldErrors(): List<FieldError>? = fieldErrors.getNullable("fieldErrors")

    @JsonProperty("fieldErrors")
    @ExcludeMissing
    fun _fieldErrors(): JsonField<List<FieldError>> = fieldErrors

    /** Batch entries that did not identify a post. */
    fun skipped(): List<PaginatedTweets.Skipped>? = skipped.getNullable("skipped")

    @JsonProperty("skipped")
    @ExcludeMissing
    fun _skipped(): JsonField<List<PaginatedTweets.Skipped>> = skipped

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
         * Returns a mutable builder for constructing an instance of [Error].
         *
         * The following fields are required:
         * ```kotlin
         * .error()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [Error]. */
    class Builder internal constructor() {

        private var error: JsonField<InnerError>? = null
        private var message: JsonField<String> = JsonMissing.of()
        private var reason: JsonField<String> = JsonMissing.of()
        private var retryAfter: JsonField<Long> = JsonMissing.of()
        private var retryAfterMs: JsonField<Long> = JsonMissing.of()
        private var nextStep: JsonField<String> = JsonMissing.of()
        private var parameter: JsonField<String> = JsonMissing.of()
        private var required: JsonField<List<String>> = JsonMissing.of()
        private var requiredPermission: JsonField<String> = JsonMissing.of()
        private var requiredScope: JsonField<String> = JsonMissing.of()
        private var allowedFields: JsonField<List<String>> = JsonMissing.of()
        private var fieldErrors: JsonField<List<FieldError>> = JsonMissing.of()
        private var skipped: JsonField<List<PaginatedTweets.Skipped>> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(error: Error) = apply {
            this.error = error.error
            message = error.message
            reason = error.reason
            retryAfter = error.retryAfter
            retryAfterMs = error.retryAfterMs
            nextStep = error.nextStep
            parameter = error.parameter
            required = error.required
            requiredPermission = error.requiredPermission
            requiredScope = error.requiredScope
            allowedFields = error.allowedFields
            fieldErrors = error.fieldErrors
            skipped = error.skipped
            additionalProperties = error.additionalProperties.toMutableMap()
        }

        fun error(error: InnerError) = error(JsonField.of(error))

        /** Sets [Builder.error] to an arbitrary JSON value. */
        fun error(error: JsonField<InnerError>) = apply { this.error = error }

        /** Alias for calling [error] with `InnerError.ofLegacyErrorCode(legacyErrorCode)`. */
        fun error(legacyErrorCode: InnerError.LegacyErrorCode) =
            error(InnerError.ofLegacyErrorCode(legacyErrorCode))

        /** Alias for calling [error] with `InnerError.ofStructured(structured)`. */
        fun error(structured: InnerError.StructuredError) =
            error(InnerError.ofStructured(structured))

        /** Human-readable error guidance. */
        fun message(message: String) = message(JsonField.of(message))

        /** Sets [Builder.message] to an arbitrary JSON value. */
        fun message(message: JsonField<String>) = apply { this.message = message }

        /** Why the request failed. */
        fun reason(reason: String) = reason(JsonField.of(reason))

        /** Sets [Builder.reason] to an arbitrary JSON value. */
        fun reason(reason: JsonField<String>) = apply { this.reason = reason }

        /** Seconds until the next permitted request. */
        fun retryAfter(retryAfter: Long) = retryAfter(JsonField.of(retryAfter))

        /** Sets [Builder.retryAfter] to an arbitrary JSON value. */
        fun retryAfter(retryAfter: JsonField<Long>) = apply { this.retryAfter = retryAfter }

        /** Required wait in milliseconds. */
        fun retryAfterMs(retryAfterMs: Long) = retryAfterMs(JsonField.of(retryAfterMs))

        /** Sets [Builder.retryAfterMs] to an arbitrary JSON value. */
        fun retryAfterMs(retryAfterMs: JsonField<Long>) = apply { this.retryAfterMs = retryAfterMs }

        /**
         * What to do next. Every JSON error answer has one, except 499 when the caller already hung
         * up. A temporary error says to wait, then send the same request again. Retry-After names
         * the wait when sent. Any other error names the change it needs and says the same request
         * fails the same way.
         */
        fun nextStep(nextStep: String) = nextStep(JsonField.of(nextStep))

        /** Sets [Builder.nextStep] to an arbitrary JSON value. */
        fun nextStep(nextStep: JsonField<String>) = apply { this.nextStep = nextStep }

        fun parameter(parameter: String) = parameter(JsonField.of(parameter))

        fun parameter(parameter: JsonField<String>) = apply { this.parameter = parameter }

        fun required(required: List<String>) = required(JsonField.of(required))

        fun required(required: JsonField<List<String>>) = apply {
            this.required = required.map { it.toImmutable() }
        }

        fun requiredPermission(requiredPermission: String) =
            requiredPermission(JsonField.of(requiredPermission))

        fun requiredPermission(requiredPermission: JsonField<String>) = apply {
            this.requiredPermission = requiredPermission
        }

        fun requiredScope(requiredScope: String) = requiredScope(JsonField.of(requiredScope))

        fun requiredScope(requiredScope: JsonField<String>) = apply {
            this.requiredScope = requiredScope
        }

        fun allowedFields(allowedFields: List<String>) = allowedFields(JsonField.of(allowedFields))

        fun allowedFields(allowedFields: JsonField<List<String>>) = apply {
            this.allowedFields = allowedFields.map { it.toImmutable() }
        }

        fun fieldErrors(fieldErrors: List<FieldError>) = fieldErrors(JsonField.of(fieldErrors))

        fun fieldErrors(fieldErrors: JsonField<List<FieldError>>) = apply {
            this.fieldErrors = fieldErrors.map { it.toImmutable() }
        }

        fun skipped(skipped: List<PaginatedTweets.Skipped>) = skipped(JsonField.of(skipped))

        fun skipped(skipped: JsonField<List<PaginatedTweets.Skipped>>) = apply {
            this.skipped = skipped.map { it.toImmutable() }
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
         * Returns an immutable instance of [Error].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .error()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): Error =
            Error(
                checkRequired("error", error),
                message,
                reason,
                retryAfter,
                retryAfterMs,
                nextStep,
                parameter,
                required,
                requiredPermission,
                requiredScope,
                allowedFields,
                fieldErrors,
                skipped,
                additionalProperties.toMutableMap(),
            )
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
    fun validate(): Error = apply {
        if (validated) {
            return@apply
        }

        error().validate()
        message()
        reason()
        retryAfter()
        retryAfterMs()
        nextStep()
        parameter()
        required()
        requiredPermission()
        requiredScope()
        allowedFields()
        fieldErrors()?.forEach { it.validate() }
        skipped()?.forEach { it.validate() }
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
        (if (skipped.asKnown() == null) 0 else 1) +
            (if (fieldErrors.asKnown() == null) 0 else 1) +
            (if (allowedFields.asKnown() == null) 0 else 1) +
            (if (requiredScope.asKnown() == null) 0 else 1) +
            (if (requiredPermission.asKnown() == null) 0 else 1) +
            (if (required.asKnown() == null) 0 else 1) +
            (if (parameter.asKnown() == null) 0 else 1) +
            (error.asKnown()?.validity() ?: 0) +
            (if (message.asKnown() == null) 0 else 1) +
            (if (reason.asKnown() == null) 0 else 1) +
            (if (retryAfter.asKnown() == null) 0 else 1) +
            (if (retryAfterMs.asKnown() == null) 0 else 1) +
            (if (nextStep.asKnown() == null) 0 else 1)

    class FieldError
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val code: JsonField<String>,
        private val field: JsonField<String>,
        private val message: JsonField<String>,
        private val path: JsonField<String>,
        private val suggestion: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("code") @ExcludeMissing code: JsonField<String> = JsonMissing.of(),
            @JsonProperty("field") @ExcludeMissing field: JsonField<String> = JsonMissing.of(),
            @JsonProperty("message") @ExcludeMissing message: JsonField<String> = JsonMissing.of(),
            @JsonProperty("path") @ExcludeMissing path: JsonField<String> = JsonMissing.of(),
            @JsonProperty("suggestion")
            @ExcludeMissing
            suggestion: JsonField<String> = JsonMissing.of(),
        ) : this(code, field, message, path, suggestion, mutableMapOf())

        fun code(): String = code.getRequired("code")

        fun field(): String = field.getRequired("field")

        @JsonProperty("code") @ExcludeMissing fun _code(): JsonField<String> = code

        @JsonProperty("field") @ExcludeMissing fun _field(): JsonField<String> = field

        /** What to change in the field selection. */
        fun message(): String = message.getRequired("message")

        @JsonProperty("message") @ExcludeMissing fun _message(): JsonField<String> = message

        /** The parameter that contained the field name. */
        fun path(): String = path.getRequired("path")

        @JsonProperty("path") @ExcludeMissing fun _path(): JsonField<String> = path

        /** The closest valid field name. */
        fun suggestion(): String? = suggestion.getNullable("suggestion")

        @JsonProperty("suggestion")
        @ExcludeMissing
        fun _suggestion(): JsonField<String> = suggestion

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

            private var code: JsonField<String>? = null
            private var field: JsonField<String>? = null
            private var message: JsonField<String>? = null
            private var path: JsonField<String>? = null
            private var suggestion: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(fieldError: FieldError) = apply {
                code = fieldError.code
                field = fieldError.field
                message = fieldError.message
                path = fieldError.path
                suggestion = fieldError.suggestion
                additionalProperties = fieldError.additionalProperties.toMutableMap()
            }

            fun code(code: String) = code(JsonField.of(code))

            fun code(code: JsonField<String>) = apply { this.code = code }

            fun field(field: String) = field(JsonField.of(field))

            fun field(field: JsonField<String>) = apply { this.field = field }

            fun message(message: String) = message(JsonField.of(message))

            fun message(message: JsonField<String>) = apply { this.message = message }

            fun path(path: String) = path(JsonField.of(path))

            fun path(path: JsonField<String>) = apply { this.path = path }

            fun suggestion(suggestion: String) = suggestion(JsonField.of(suggestion))

            fun suggestion(suggestion: JsonField<String>) = apply { this.suggestion = suggestion }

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

            fun build(): FieldError =
                FieldError(
                    checkRequired("code", code),
                    checkRequired("field", field),
                    checkRequired("message", message),
                    checkRequired("path", path),
                    suggestion,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        fun validate(): FieldError = apply {
            if (validated) {
                return@apply
            }

            code()
            field()
            message()
            path()
            suggestion()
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
            (if (suggestion.asKnown() == null) 0 else 1) +
                (if (path.asKnown() == null) 0 else 1) +
                (if (message.asKnown() == null) 0 else 1) +
                (if (code.asKnown() == null) 0 else 1) +
                (if (field.asKnown() == null) 0 else 1)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is FieldError &&
                code == other.code &&
                field == other.field &&
                message == other.message &&
                path == other.path &&
                suggestion == other.suggestion &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(code, field, message, path, suggestion, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "FieldError{code=$code, field=$field, message=$message, path=$path, suggestion=$suggestion, additionalProperties=$additionalProperties}"
    }

    @JsonDeserialize(using = InnerError.Deserializer::class)
    @JsonSerialize(using = InnerError.Serializer::class)
    class InnerError
    private constructor(
        private val legacyErrorCode: LegacyErrorCode? = null,
        private val structured: StructuredError? = null,
        private val _json: JsonValue? = null,
    ) {

        fun legacyErrorCode(): LegacyErrorCode? = legacyErrorCode

        fun structured(): StructuredError? = structured

        fun isLegacyErrorCode(): Boolean = legacyErrorCode != null

        fun isStructured(): Boolean = structured != null

        fun asLegacyErrorCode(): LegacyErrorCode = legacyErrorCode.getOrThrow("legacyErrorCode")

        fun asStructured(): StructuredError = structured.getOrThrow("structured")

        fun _json(): JsonValue? = _json

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * @throws XTwitterScraperInvalidDataException if [Visitor.unknown] is not overridden in
         *   [visitor] and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                legacyErrorCode != null -> visitor.visitLegacyErrorCode(legacyErrorCode)
                structured != null -> visitor.visitStructured(structured)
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
        fun validate(): InnerError = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitLegacyErrorCode(legacyErrorCode: LegacyErrorCode) {
                        legacyErrorCode.validate()
                    }

                    override fun visitStructured(structured: StructuredError) {
                        structured.validate()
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
                    override fun visitLegacyErrorCode(legacyErrorCode: LegacyErrorCode) =
                        legacyErrorCode.validity()

                    override fun visitStructured(structured: StructuredError) =
                        structured.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is InnerError &&
                legacyErrorCode == other.legacyErrorCode &&
                structured == other.structured
        }

        override fun hashCode(): Int = Objects.hash(legacyErrorCode, structured)

        override fun toString(): String =
            when {
                legacyErrorCode != null -> "InnerError{legacyErrorCode=$legacyErrorCode}"
                structured != null -> "InnerError{structured=$structured}"
                _json != null -> "InnerError{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid InnerError")
            }

        companion object {

            fun ofLegacyErrorCode(legacyErrorCode: LegacyErrorCode) =
                InnerError(legacyErrorCode = legacyErrorCode)

            fun ofStructured(structured: StructuredError) = InnerError(structured = structured)
        }

        /**
         * An interface that defines how to map each variant of [InnerError] to a value of type [T].
         */
        interface Visitor<out T> {

            fun visitLegacyErrorCode(legacyErrorCode: LegacyErrorCode): T

            fun visitStructured(structured: StructuredError): T

            /**
             * Maps an unknown variant of [InnerError] to a value of type [T].
             *
             * An instance of [InnerError] can contain an unknown variant if it was deserialized
             * from data that doesn't match any known variant.
             *
             * @throws XTwitterScraperInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw XTwitterScraperInvalidDataException("Unknown InnerError: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<InnerError>(InnerError::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): InnerError {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<LegacyErrorCode>())?.let {
                                InnerError(legacyErrorCode = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<StructuredError>())?.let {
                                InnerError(structured = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    0 -> InnerError(_json = json)
                    1 -> bestMatches.single()
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<InnerError>(InnerError::class) {

            override fun serialize(
                value: InnerError,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.legacyErrorCode != null -> generator.writeObject(value.legacyErrorCode)
                    value.structured != null -> generator.writeObject(value.structured)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid InnerError")
                }
            }
        }

        class LegacyErrorCode
        @JsonCreator
        private constructor(private val value: JsonField<String>) : Enum {

            /** Returns this class instance's raw value. */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                val INTERNAL_ERROR = of("internal_error")

                val ACCOUNT_ALREADY_CONNECTED = of("account_already_connected")

                val X_ACCOUNT_CONNECT_PERMISSION_REQUIRED =
                    of("x_account_connect_permission_required")

                val X_ACCOUNT_MISMATCH = of("x_account_mismatch")

                val ACCOUNT_NEEDS_REAUTH = of("account_needs_reauth")

                val ACCOUNT_NOT_FOUND = of("account_not_found")

                val ACCOUNT_REQUIRED = of("account_required")

                val ACCOUNT_RESTRICTED = of("account_restricted")

                val API_KEY_EXPIRED = of("api_key_expired")

                val API_KEY_LIMIT_REACHED = of("api_key_limit_reached")

                val API_KEY_PAUSED = of("api_key_paused")

                val API_KEY_BUDGET_REACHED = of("api_key_budget_reached")

                val API_KEY_REVOKED = of("api_key_revoked")

                val IP_NOT_ALLOWED = of("ip_not_allowed")

                val ARTICLE_NOT_FOUND = of("article_not_found")

                val CLOSED = of("closed")

                val DM_NOT_PERMITTED = of("dm_not_permitted")

                val INVALID_FORMAT = of("invalid_format")

                val INVALID_ID = of("invalid_id")

                val INVALID_INPUT = of("invalid_input")

                val INVALID_MEDIA_URL = of("invalid_media_url")

                val INVALID_MESSAGE_ID = of("invalid_message_id")

                val INVALID_PARAMS = of("invalid_params")

                val INVALID_TOOL_TYPE = of("invalid_tool_type")

                val INVALID_TWEET_ID = of("invalid_tweet_id")

                val INVALID_TWEET_URL = of("invalid_tweet_url")

                val INVALID_USER_ID = of("invalid_user_id")

                val INVALID_USER_IDS = of("invalid_user_ids")

                val INVALID_USERNAME = of("invalid_username")

                val INVALID_JSON = of("invalid_json")

                val INVALID_LANGUAGE = of("invalid_language")

                val INVALID_LEAGUE = of("invalid_league")

                val INVALID_GAME_ID = of("invalid_game_id")

                val UNSUPPORTED_LEAGUE = of("unsupported_league")

                val GAME_NOT_FOUND = of("game_not_found")
                val X_USERNAME_TAKEN = of("x_username_taken")
                val UNSUPPORTED_CURSOR_PARAMETER = of("unsupported_cursor_parameter")

                val INSUFFICIENT_CREDITS = of("insufficient_credits")

                val INSUFFICIENT_SCOPE = of("insufficient_scope")

                val JOB_NOT_FOUND = of("job_not_found")

                val LOGIN_COOLDOWN = of("login_cooldown")

                val LOGIN_FAILED = of("login_failed")

                val MEDIA_DOWNLOAD_FAILED = of("media_download_failed")

                val MEDIA_NOT_UPLOADED = of("media_not_uploaded")

                val MEDIA_TOO_LARGE = of("media_too_large")

                val MEDIA_UNAVAILABLE = of("media_unavailable")

                val MISSING_PARAMS = of("missing_params")

                val MISSING_QUERY = of("missing_query")

                val MONITOR_ALREADY_EXISTS = of("monitor_already_exists")

                val MONITOR_PROFILE_UNAVAILABLE = of("monitor_profile_unavailable")

                val NO_MEDIA = of("no_media")

                val NO_CREDITS = of("no_credits")

                val NO_SUBSCRIPTION = of("no_subscription")

                val EXTRACTION_TERMINAL = of("extraction_terminal")

                val NOT_FOUND = of("not_found")

                val PAYMENT_FAILED = of("payment_failed")

                val POST_UNAVAILABLE = of("post_unavailable")

                val PRICE_CHANGED = of("price_changed")

                val RATE_LIMIT_EXCEEDED = of("rate_limit_exceeded")

                val SERVICE_UNAVAILABLE = of("service_unavailable")

                val SESSION_REQUIRED = of("session_required")

                val STYLE_NOT_FOUND = of("style_not_found")

                val SUBSCRIPTION_INACTIVE = of("subscription_inactive")

                val TWEET_NOT_FOUND = of("tweet_not_found")

                val UNAUTHENTICATED = of("unauthenticated")

                val UNSUPPORTED_FIELD = of("unsupported_field")

                val USER_NOT_FOUND = of("user_not_found")

                val BODY_TOO_LARGE = of("body_too_large")

                val BOOKMARK_FOLDERS_UNAVAILABLE = of("bookmark_folders_unavailable")

                val BROADCAST_NOT_FOUND = of("broadcast_not_found")

                val CHECKOUT_UNAVAILABLE = of("checkout_unavailable")

                val CONNECTION_CHALLENGE_EXPIRED = of("connection_challenge_expired")

                val CONNECTION_CHALLENGE_INACTIVE = of("connection_challenge_inactive")

                val CONTRIBUTOR_NOT_FOUND = of("contributor_not_found")

                val COVERAGE_CURSOR_GONE = of("coverage_cursor_gone")

                val COVERAGE_CURSOR_UNAVAILABLE = of("coverage_cursor_unavailable")

                val CURSOR_ACCOUNT_UNAVAILABLE = of("cursor_account_unavailable")

                val DRAFT_NOT_FOUND = of("draft_not_found")

                val DRAW_TOO_LARGE = of("draw_too_large")

                val EXPIRED = of("expired")

                val FAVORITERS_UNAVAILABLE = of("favoriters_unavailable")

                val FORBIDDEN = of("forbidden")

                val GUEST_WALLET_UNAVAILABLE = of("guest_wallet_unavailable")

                val GUEST_WALLETS_DISABLED = of("guest_wallets_disabled")

                val GUEST_WALLETS_UNAVAILABLE = of("guest_wallets_unavailable")

                val IDEMPOTENCY_CONFLICT = of("idempotency_conflict")

                val IDEMPOTENCY_IN_PROGRESS = of("idempotency_in_progress")

                val IDEMPOTENCY_KEY_CONFLICT = of("idempotency_key_conflict")

                val INVALID_BROADCAST_ID = of("invalid_broadcast_id")

                val INVALID_COMMUNITY_ID = of("invalid_community_id")

                val INVALID_COMMUNITY_TOPIC = of("invalid_community_topic")

                val INVALID_COMPLETE_REPLIES_REQUEST = of("invalid_complete_replies_request")

                val INVALID_CONTRIBUTOR_ALIAS = of("invalid_contributor_alias")

                val INVALID_COVERAGE_CURSOR = of("invalid_coverage_cursor")

                val INVALID_COVERAGE_REQUEST = of("invalid_coverage_request")

                val INVALID_CURSOR = of("invalid_cursor")

                val INVALID_IDEMPOTENCY_KEY = of("invalid_idempotency_key")

                val INVALID_JOB_FILTER = of("invalid_job_filter")

                val INVALID_JOB_ID = of("invalid_job_id")

                val INVALID_LIST_ID = of("invalid_list_id")

                val INVALID_NEWS_ID = of("invalid_news_id")

                val INVALID_OUTPUT_OPTIONS = of("invalid_output_options")

                val INVALID_PAYMENT_AMOUNT = of("invalid_payment_amount")

                val INVALID_RANGE = of("invalid_range")

                val INVALID_REPLY_OPTIONS = of("invalid_reply_options")

                val INVALID_SPACE_ID = of("invalid_space_id")

                val LIKES_UNAVAILABLE = of("likes_unavailable")

                val LIST_NOT_FOUND = of("list_not_found")

                val LOGIN_RATE_LIMITED = of("login_rate_limited")

                val LOGIN_SERVICE_UNAVAILABLE = of("login_service_unavailable")

                val MISSING_IDEMPOTENCY_KEY = of("missing_idempotency_key")

                val MISSING_IDS = of("missing_ids")

                val MISSING_URL = of("missing_url")

                val NEWS_NOT_FOUND = of("news_not_found")

                val NO_CACHED_STYLE = of("no_cached_style")

                val PAGINATION_STALLED = of("pagination_stalled")

                val PASSKEY_REQUIRED = of("passkey_required")

                val RATE_LIMITED = of("rate_limited")

                val READ_REQUEST_TIMEOUT = of("read_request_timeout")

                val REPLAY_UNAVAILABLE = of("replay_unavailable")

                val REPLIES_INCOMPLETE = of("replies_incomplete")

                val RETWEETERS_INCOMPLETE = of("retweeters_incomplete")

                val SEARCH_UNAVAILABLE = of("search_unavailable")

                val SPACE_CANCELED = of("space_canceled")

                val SPACE_NOT_ENDED = of("space_not_ended")

                val SUPPORT_MEDIA_RATE_LIMIT = of("support_media_rate_limit")

                val SUPPORT_REQUEST_RATE_LIMIT = of("support_request_rate_limit")

                val TELEGRAM_UNAVAILABLE = of("telegram_unavailable")

                val TOO_MANY_STREAMS = of("too_many_streams")

                val TOPUP_IN_PROGRESS = of("topup_in_progress")

                val UNKNOWN_FIELD = of("unknown_field")

                val UNSUPPORTED_MEDIA_COMBINATION = of("unsupported_media_combination")

                val UNSUPPORTED_MEDIA_TYPE = of("unsupported_media_type")

                val WEBHOOK_INACTIVE = of("webhook_inactive")

                val WINDOW_UNREAD = of("window_unread")

                val WRITE_TRACKING_UNAVAILABLE = of("write_tracking_unavailable")

                val X_WRITE_UNCONFIRMED = of("x_write_unconfirmed")

                val X_ACCOUNT_FEATURE_REQUIRED = of("x_account_feature_required")

                val X_ACCOUNT_PROTECTED = of("x_account_protected")

                val X_ACCOUNT_SUSPENDED = of("x_account_suspended")

                val X_API_RATE_LIMITED = of("x_api_rate_limited")

                val X_API_UNAVAILABLE = of("x_api_unavailable")

                val X_API_UNAUTHORIZED = of("x_api_unauthorized")

                val X_AUTH_FAILURE = of("x_auth_failure")

                val X_AUTOMATION_REFUSED = of("x_automation_refused")

                val X_COMMUNITY_CREATION_CLOSED = of("x_community_creation_closed")

                val X_COMMUNITY_NOT_JOINED = of("x_community_not_joined")

                val X_COMMUNITY_NOT_SELECTABLE = of("x_community_not_selectable")

                val X_COMMUNITY_POST_PUBLIC = of("x_community_post_public")

                val X_COMMUNITY_POST_REMOVED = of("x_community_post_removed")

                val X_CONTENT_TOO_LONG = of("x_content_too_long")

                val X_DAILY_LIMIT = of("x_daily_limit")

                val X_DM_ENCRYPTION_REQUIRED = of("x_dm_encryption_required")

                val X_DM_NOT_ALLOWED = of("x_dm_not_allowed")

                val X_DM_NOT_DELETED = of("x_dm_not_deleted")

                val X_DM_NOT_SENT = of("x_dm_not_sent")

                val X_DM_PASSCODE_REQUIRED = of("x_dm_passcode_required")

                val X_DUPLICATE_ACTION = of("x_duplicate_action")

                val X_LOGIN_AUTH_FAILED = of("x_login_auth_failed")

                val X_LOGIN_CHALLENGE = of("x_login_challenge")

                val X_LOGIN_DENIED = of("x_login_denied")

                val X_LOGIN_FAILED = of("x_login_failed")

                val X_LOGIN_RATE_LIMITED = of("x_login_rate_limited")

                val X_LOGIN_SERVICE_UNAVAILABLE = of("x_login_service_unavailable")

                val X_LOGIN_SUSPENDED = of("x_login_suspended")

                val X_IMAGE_INVALID = of("x_image_invalid")

                val X_MEDIA_REJECTED = of("x_media_rejected")

                val X_NO_FREE_CONNECTION = of("x_no_free_connection")

                val X_POST_NOT_SENT = of("x_post_not_sent")

                val X_RATE_LIMITED = of("x_rate_limited")

                val X_REJECTED = of("x_rejected")

                val X_REPLY_NOT_ALLOWED = of("x_reply_not_allowed")

                val X_REPLY_TARGET_UNAVAILABLE = of("x_reply_target_unavailable")

                val X_TARGET_NOT_FOUND = of("x_target_not_found")

                val X_TRANSIENT_ERROR = of("x_transient_error")

                val X_USER_LOOKUP_FAILED = of("x_user_lookup_failed")

                val X_VIDEO_TOO_LARGE = of("x_video_too_large")

                val X_VIDEO_TOO_LONG = of("x_video_too_long")

                val X_WRITE_AMBIGUOUS = of("x_write_ambiguous")

                val X_WRITE_FAILED = of("x_write_failed")

                fun of(value: String) = LegacyErrorCode(JsonField.of(value))
            }

            /** An enum containing [LegacyErrorCode]'s known values. */
            enum class Known {
                INTERNAL_ERROR,
                ACCOUNT_ALREADY_CONNECTED,
                X_ACCOUNT_CONNECT_PERMISSION_REQUIRED,
                X_ACCOUNT_MISMATCH,
                ACCOUNT_NEEDS_REAUTH,
                ACCOUNT_NOT_FOUND,
                ACCOUNT_REQUIRED,
                ACCOUNT_RESTRICTED,
                API_KEY_EXPIRED,
                API_KEY_LIMIT_REACHED,
                API_KEY_PAUSED,
                API_KEY_BUDGET_REACHED,
                API_KEY_REVOKED,
                IP_NOT_ALLOWED,
                ARTICLE_NOT_FOUND,
                CLOSED,
                DM_NOT_PERMITTED,
                INVALID_FORMAT,
                INVALID_ID,
                INVALID_INPUT,
                INVALID_MEDIA_URL,
                INVALID_MESSAGE_ID,
                INVALID_PARAMS,
                INVALID_TOOL_TYPE,
                INVALID_TWEET_ID,
                INVALID_TWEET_URL,
                INVALID_USER_ID,
                INVALID_USER_IDS,
                INVALID_USERNAME,
                INVALID_JSON,
                INVALID_LANGUAGE,
                INVALID_LEAGUE,
                INVALID_GAME_ID,
                UNSUPPORTED_LEAGUE,
                GAME_NOT_FOUND,
                X_USERNAME_TAKEN,
                UNSUPPORTED_CURSOR_PARAMETER,
                INSUFFICIENT_CREDITS,
                INSUFFICIENT_SCOPE,
                JOB_NOT_FOUND,
                LOGIN_COOLDOWN,
                LOGIN_FAILED,
                MEDIA_DOWNLOAD_FAILED,
                MEDIA_NOT_UPLOADED,
                MEDIA_TOO_LARGE,
                MEDIA_UNAVAILABLE,
                MISSING_PARAMS,
                MISSING_QUERY,
                MONITOR_ALREADY_EXISTS,
                MONITOR_PROFILE_UNAVAILABLE,
                NO_MEDIA,
                NO_CREDITS,
                NO_SUBSCRIPTION,
                EXTRACTION_TERMINAL,
                NOT_FOUND,
                PAYMENT_FAILED,
                POST_UNAVAILABLE,
                PRICE_CHANGED,
                RATE_LIMIT_EXCEEDED,
                SERVICE_UNAVAILABLE,
                SESSION_REQUIRED,
                STYLE_NOT_FOUND,
                SUBSCRIPTION_INACTIVE,
                TWEET_NOT_FOUND,
                UNAUTHENTICATED,
                UNSUPPORTED_FIELD,
                USER_NOT_FOUND,
                BODY_TOO_LARGE,
                BOOKMARK_FOLDERS_UNAVAILABLE,
                BROADCAST_NOT_FOUND,
                CHECKOUT_UNAVAILABLE,
                CONNECTION_CHALLENGE_EXPIRED,
                CONNECTION_CHALLENGE_INACTIVE,
                CONTRIBUTOR_NOT_FOUND,
                COVERAGE_CURSOR_GONE,
                COVERAGE_CURSOR_UNAVAILABLE,
                CURSOR_ACCOUNT_UNAVAILABLE,
                DRAFT_NOT_FOUND,
                DRAW_TOO_LARGE,
                EXPIRED,
                FAVORITERS_UNAVAILABLE,
                FORBIDDEN,
                GUEST_WALLET_UNAVAILABLE,
                GUEST_WALLETS_DISABLED,
                GUEST_WALLETS_UNAVAILABLE,
                IDEMPOTENCY_CONFLICT,
                IDEMPOTENCY_IN_PROGRESS,
                IDEMPOTENCY_KEY_CONFLICT,
                INVALID_BROADCAST_ID,
                INVALID_COMMUNITY_ID,
                INVALID_COMMUNITY_TOPIC,
                INVALID_COMPLETE_REPLIES_REQUEST,
                INVALID_CONTRIBUTOR_ALIAS,
                INVALID_COVERAGE_CURSOR,
                INVALID_COVERAGE_REQUEST,
                INVALID_CURSOR,
                INVALID_IDEMPOTENCY_KEY,
                INVALID_JOB_FILTER,
                INVALID_JOB_ID,
                INVALID_LIST_ID,
                INVALID_NEWS_ID,
                INVALID_OUTPUT_OPTIONS,
                INVALID_PAYMENT_AMOUNT,
                INVALID_RANGE,
                INVALID_REPLY_OPTIONS,
                INVALID_SPACE_ID,
                LIKES_UNAVAILABLE,
                LIST_NOT_FOUND,
                LOGIN_RATE_LIMITED,
                LOGIN_SERVICE_UNAVAILABLE,
                MISSING_IDEMPOTENCY_KEY,
                MISSING_IDS,
                MISSING_URL,
                NEWS_NOT_FOUND,
                NO_CACHED_STYLE,
                PAGINATION_STALLED,
                PASSKEY_REQUIRED,
                RATE_LIMITED,
                READ_REQUEST_TIMEOUT,
                REPLAY_UNAVAILABLE,
                REPLIES_INCOMPLETE,
                RETWEETERS_INCOMPLETE,
                SEARCH_UNAVAILABLE,
                SPACE_CANCELED,
                SPACE_NOT_ENDED,
                SUPPORT_MEDIA_RATE_LIMIT,
                SUPPORT_REQUEST_RATE_LIMIT,
                TELEGRAM_UNAVAILABLE,
                TOO_MANY_STREAMS,
                TOPUP_IN_PROGRESS,
                UNKNOWN_FIELD,
                UNSUPPORTED_MEDIA_COMBINATION,
                UNSUPPORTED_MEDIA_TYPE,
                WEBHOOK_INACTIVE,
                WINDOW_UNREAD,
                WRITE_TRACKING_UNAVAILABLE,
                X_WRITE_UNCONFIRMED,
                X_ACCOUNT_FEATURE_REQUIRED,
                X_ACCOUNT_PROTECTED,
                X_ACCOUNT_SUSPENDED,
                X_API_RATE_LIMITED,
                X_API_UNAVAILABLE,
                X_API_UNAUTHORIZED,
                X_AUTH_FAILURE,
                X_AUTOMATION_REFUSED,
                X_COMMUNITY_CREATION_CLOSED,
                X_COMMUNITY_NOT_JOINED,
                X_COMMUNITY_NOT_SELECTABLE,
                X_COMMUNITY_POST_PUBLIC,
                X_COMMUNITY_POST_REMOVED,
                X_CONTENT_TOO_LONG,
                X_DAILY_LIMIT,
                X_DM_ENCRYPTION_REQUIRED,
                X_DM_NOT_ALLOWED,
                X_DM_NOT_DELETED,
                X_DM_NOT_SENT,
                X_DM_PASSCODE_REQUIRED,
                X_DUPLICATE_ACTION,
                X_LOGIN_AUTH_FAILED,
                X_LOGIN_CHALLENGE,
                X_LOGIN_DENIED,
                X_LOGIN_FAILED,
                X_LOGIN_RATE_LIMITED,
                X_LOGIN_SERVICE_UNAVAILABLE,
                X_LOGIN_SUSPENDED,
                X_IMAGE_INVALID,
                X_MEDIA_REJECTED,
                X_NO_FREE_CONNECTION,
                X_POST_NOT_SENT,
                X_RATE_LIMITED,
                X_REJECTED,
                X_REPLY_NOT_ALLOWED,
                X_REPLY_TARGET_UNAVAILABLE,
                X_TARGET_NOT_FOUND,
                X_TRANSIENT_ERROR,
                X_USER_LOOKUP_FAILED,
                X_VIDEO_TOO_LARGE,
                X_VIDEO_TOO_LONG,
                X_WRITE_AMBIGUOUS,
                X_WRITE_FAILED,
            }

            /**
             * An enum containing [LegacyErrorCode]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [LegacyErrorCode] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                INTERNAL_ERROR,
                ACCOUNT_ALREADY_CONNECTED,
                X_ACCOUNT_CONNECT_PERMISSION_REQUIRED,
                X_ACCOUNT_MISMATCH,
                ACCOUNT_NEEDS_REAUTH,
                ACCOUNT_NOT_FOUND,
                ACCOUNT_REQUIRED,
                ACCOUNT_RESTRICTED,
                API_KEY_EXPIRED,
                API_KEY_LIMIT_REACHED,
                API_KEY_PAUSED,
                API_KEY_BUDGET_REACHED,
                API_KEY_REVOKED,
                IP_NOT_ALLOWED,
                ARTICLE_NOT_FOUND,
                CLOSED,
                DM_NOT_PERMITTED,
                INVALID_FORMAT,
                INVALID_ID,
                INVALID_INPUT,
                INVALID_MEDIA_URL,
                INVALID_MESSAGE_ID,
                INVALID_PARAMS,
                INVALID_TOOL_TYPE,
                INVALID_TWEET_ID,
                INVALID_TWEET_URL,
                INVALID_USER_ID,
                INVALID_USER_IDS,
                INVALID_USERNAME,
                INVALID_JSON,
                INVALID_LANGUAGE,
                INVALID_LEAGUE,
                INVALID_GAME_ID,
                UNSUPPORTED_LEAGUE,
                GAME_NOT_FOUND,
                X_USERNAME_TAKEN,
                UNSUPPORTED_CURSOR_PARAMETER,
                INSUFFICIENT_CREDITS,
                INSUFFICIENT_SCOPE,
                JOB_NOT_FOUND,
                LOGIN_COOLDOWN,
                LOGIN_FAILED,
                MEDIA_DOWNLOAD_FAILED,
                MEDIA_NOT_UPLOADED,
                MEDIA_TOO_LARGE,
                MEDIA_UNAVAILABLE,
                MISSING_PARAMS,
                MISSING_QUERY,
                MONITOR_ALREADY_EXISTS,
                MONITOR_PROFILE_UNAVAILABLE,
                NO_MEDIA,
                NO_CREDITS,
                NO_SUBSCRIPTION,
                EXTRACTION_TERMINAL,
                NOT_FOUND,
                PAYMENT_FAILED,
                POST_UNAVAILABLE,
                PRICE_CHANGED,
                RATE_LIMIT_EXCEEDED,
                SERVICE_UNAVAILABLE,
                SESSION_REQUIRED,
                STYLE_NOT_FOUND,
                SUBSCRIPTION_INACTIVE,
                TWEET_NOT_FOUND,
                UNAUTHENTICATED,
                UNSUPPORTED_FIELD,
                USER_NOT_FOUND,
                BODY_TOO_LARGE,
                BOOKMARK_FOLDERS_UNAVAILABLE,
                BROADCAST_NOT_FOUND,
                CHECKOUT_UNAVAILABLE,
                CONNECTION_CHALLENGE_EXPIRED,
                CONNECTION_CHALLENGE_INACTIVE,
                CONTRIBUTOR_NOT_FOUND,
                COVERAGE_CURSOR_GONE,
                COVERAGE_CURSOR_UNAVAILABLE,
                CURSOR_ACCOUNT_UNAVAILABLE,
                DRAFT_NOT_FOUND,
                DRAW_TOO_LARGE,
                EXPIRED,
                FAVORITERS_UNAVAILABLE,
                FORBIDDEN,
                GUEST_WALLET_UNAVAILABLE,
                GUEST_WALLETS_DISABLED,
                GUEST_WALLETS_UNAVAILABLE,
                IDEMPOTENCY_CONFLICT,
                IDEMPOTENCY_IN_PROGRESS,
                IDEMPOTENCY_KEY_CONFLICT,
                INVALID_BROADCAST_ID,
                INVALID_COMMUNITY_ID,
                INVALID_COMMUNITY_TOPIC,
                INVALID_COMPLETE_REPLIES_REQUEST,
                INVALID_CONTRIBUTOR_ALIAS,
                INVALID_COVERAGE_CURSOR,
                INVALID_COVERAGE_REQUEST,
                INVALID_CURSOR,
                INVALID_IDEMPOTENCY_KEY,
                INVALID_JOB_FILTER,
                INVALID_JOB_ID,
                INVALID_LIST_ID,
                INVALID_NEWS_ID,
                INVALID_OUTPUT_OPTIONS,
                INVALID_PAYMENT_AMOUNT,
                INVALID_RANGE,
                INVALID_REPLY_OPTIONS,
                INVALID_SPACE_ID,
                LIKES_UNAVAILABLE,
                LIST_NOT_FOUND,
                LOGIN_RATE_LIMITED,
                LOGIN_SERVICE_UNAVAILABLE,
                MISSING_IDEMPOTENCY_KEY,
                MISSING_IDS,
                MISSING_URL,
                NEWS_NOT_FOUND,
                NO_CACHED_STYLE,
                PAGINATION_STALLED,
                PASSKEY_REQUIRED,
                RATE_LIMITED,
                READ_REQUEST_TIMEOUT,
                REPLAY_UNAVAILABLE,
                REPLIES_INCOMPLETE,
                RETWEETERS_INCOMPLETE,
                SEARCH_UNAVAILABLE,
                SPACE_CANCELED,
                SPACE_NOT_ENDED,
                SUPPORT_MEDIA_RATE_LIMIT,
                SUPPORT_REQUEST_RATE_LIMIT,
                TELEGRAM_UNAVAILABLE,
                TOO_MANY_STREAMS,
                TOPUP_IN_PROGRESS,
                UNKNOWN_FIELD,
                UNSUPPORTED_MEDIA_COMBINATION,
                UNSUPPORTED_MEDIA_TYPE,
                WEBHOOK_INACTIVE,
                WINDOW_UNREAD,
                WRITE_TRACKING_UNAVAILABLE,
                X_WRITE_UNCONFIRMED,
                X_ACCOUNT_FEATURE_REQUIRED,
                X_ACCOUNT_PROTECTED,
                X_ACCOUNT_SUSPENDED,
                X_API_RATE_LIMITED,
                X_API_UNAVAILABLE,
                X_API_UNAUTHORIZED,
                X_AUTH_FAILURE,
                X_AUTOMATION_REFUSED,
                X_COMMUNITY_CREATION_CLOSED,
                X_COMMUNITY_NOT_JOINED,
                X_COMMUNITY_NOT_SELECTABLE,
                X_COMMUNITY_POST_PUBLIC,
                X_COMMUNITY_POST_REMOVED,
                X_CONTENT_TOO_LONG,
                X_DAILY_LIMIT,
                X_DM_ENCRYPTION_REQUIRED,
                X_DM_NOT_ALLOWED,
                X_DM_NOT_DELETED,
                X_DM_NOT_SENT,
                X_DM_PASSCODE_REQUIRED,
                X_DUPLICATE_ACTION,
                X_LOGIN_AUTH_FAILED,
                X_LOGIN_CHALLENGE,
                X_LOGIN_DENIED,
                X_LOGIN_FAILED,
                X_LOGIN_RATE_LIMITED,
                X_LOGIN_SERVICE_UNAVAILABLE,
                X_LOGIN_SUSPENDED,
                X_IMAGE_INVALID,
                X_MEDIA_REJECTED,
                X_NO_FREE_CONNECTION,
                X_POST_NOT_SENT,
                X_RATE_LIMITED,
                X_REJECTED,
                X_REPLY_NOT_ALLOWED,
                X_REPLY_TARGET_UNAVAILABLE,
                X_TARGET_NOT_FOUND,
                X_TRANSIENT_ERROR,
                X_USER_LOOKUP_FAILED,
                X_VIDEO_TOO_LARGE,
                X_VIDEO_TOO_LONG,
                X_WRITE_AMBIGUOUS,
                X_WRITE_FAILED,
                /**
                 * An enum member indicating that [LegacyErrorCode] was instantiated with an unknown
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
                    INTERNAL_ERROR -> Value.INTERNAL_ERROR
                    ACCOUNT_ALREADY_CONNECTED -> Value.ACCOUNT_ALREADY_CONNECTED
                    X_ACCOUNT_CONNECT_PERMISSION_REQUIRED ->
                        Value.X_ACCOUNT_CONNECT_PERMISSION_REQUIRED
                    X_ACCOUNT_MISMATCH -> Value.X_ACCOUNT_MISMATCH
                    ACCOUNT_NEEDS_REAUTH -> Value.ACCOUNT_NEEDS_REAUTH
                    ACCOUNT_NOT_FOUND -> Value.ACCOUNT_NOT_FOUND
                    ACCOUNT_REQUIRED -> Value.ACCOUNT_REQUIRED
                    ACCOUNT_RESTRICTED -> Value.ACCOUNT_RESTRICTED
                    API_KEY_EXPIRED -> Value.API_KEY_EXPIRED
                    API_KEY_LIMIT_REACHED -> Value.API_KEY_LIMIT_REACHED
                    API_KEY_PAUSED -> Value.API_KEY_PAUSED
                    API_KEY_BUDGET_REACHED -> Value.API_KEY_BUDGET_REACHED
                    API_KEY_REVOKED -> Value.API_KEY_REVOKED
                    IP_NOT_ALLOWED -> Value.IP_NOT_ALLOWED
                    ARTICLE_NOT_FOUND -> Value.ARTICLE_NOT_FOUND
                    CLOSED -> Value.CLOSED
                    DM_NOT_PERMITTED -> Value.DM_NOT_PERMITTED
                    INVALID_FORMAT -> Value.INVALID_FORMAT
                    INVALID_ID -> Value.INVALID_ID
                    INVALID_INPUT -> Value.INVALID_INPUT
                    INVALID_MEDIA_URL -> Value.INVALID_MEDIA_URL
                    INVALID_MESSAGE_ID -> Value.INVALID_MESSAGE_ID
                    INVALID_PARAMS -> Value.INVALID_PARAMS
                    INVALID_TOOL_TYPE -> Value.INVALID_TOOL_TYPE
                    INVALID_TWEET_ID -> Value.INVALID_TWEET_ID
                    INVALID_TWEET_URL -> Value.INVALID_TWEET_URL
                    INVALID_USER_ID -> Value.INVALID_USER_ID
                    INVALID_USER_IDS -> Value.INVALID_USER_IDS
                    INVALID_USERNAME -> Value.INVALID_USERNAME
                    INVALID_JSON -> Value.INVALID_JSON
                    INVALID_LANGUAGE -> Value.INVALID_LANGUAGE
                    INVALID_LEAGUE -> Value.INVALID_LEAGUE
                    INVALID_GAME_ID -> Value.INVALID_GAME_ID
                    UNSUPPORTED_LEAGUE -> Value.UNSUPPORTED_LEAGUE
                    GAME_NOT_FOUND -> Value.GAME_NOT_FOUND
                    X_USERNAME_TAKEN -> Value.X_USERNAME_TAKEN
                    UNSUPPORTED_CURSOR_PARAMETER -> Value.UNSUPPORTED_CURSOR_PARAMETER
                    INSUFFICIENT_CREDITS -> Value.INSUFFICIENT_CREDITS
                    INSUFFICIENT_SCOPE -> Value.INSUFFICIENT_SCOPE
                    JOB_NOT_FOUND -> Value.JOB_NOT_FOUND
                    LOGIN_COOLDOWN -> Value.LOGIN_COOLDOWN
                    LOGIN_FAILED -> Value.LOGIN_FAILED
                    MEDIA_DOWNLOAD_FAILED -> Value.MEDIA_DOWNLOAD_FAILED
                    MEDIA_NOT_UPLOADED -> Value.MEDIA_NOT_UPLOADED
                    MEDIA_TOO_LARGE -> Value.MEDIA_TOO_LARGE
                    MEDIA_UNAVAILABLE -> Value.MEDIA_UNAVAILABLE
                    MISSING_PARAMS -> Value.MISSING_PARAMS
                    MISSING_QUERY -> Value.MISSING_QUERY
                    MONITOR_ALREADY_EXISTS -> Value.MONITOR_ALREADY_EXISTS
                    MONITOR_PROFILE_UNAVAILABLE -> Value.MONITOR_PROFILE_UNAVAILABLE
                    NO_MEDIA -> Value.NO_MEDIA
                    NO_CREDITS -> Value.NO_CREDITS
                    NO_SUBSCRIPTION -> Value.NO_SUBSCRIPTION
                    EXTRACTION_TERMINAL -> Value.EXTRACTION_TERMINAL
                    NOT_FOUND -> Value.NOT_FOUND
                    PAYMENT_FAILED -> Value.PAYMENT_FAILED
                    POST_UNAVAILABLE -> Value.POST_UNAVAILABLE
                    PRICE_CHANGED -> Value.PRICE_CHANGED
                    RATE_LIMIT_EXCEEDED -> Value.RATE_LIMIT_EXCEEDED
                    SERVICE_UNAVAILABLE -> Value.SERVICE_UNAVAILABLE
                    SESSION_REQUIRED -> Value.SESSION_REQUIRED
                    STYLE_NOT_FOUND -> Value.STYLE_NOT_FOUND
                    SUBSCRIPTION_INACTIVE -> Value.SUBSCRIPTION_INACTIVE
                    TWEET_NOT_FOUND -> Value.TWEET_NOT_FOUND
                    UNAUTHENTICATED -> Value.UNAUTHENTICATED
                    UNSUPPORTED_FIELD -> Value.UNSUPPORTED_FIELD
                    USER_NOT_FOUND -> Value.USER_NOT_FOUND
                    BODY_TOO_LARGE -> Value.BODY_TOO_LARGE
                    BOOKMARK_FOLDERS_UNAVAILABLE -> Value.BOOKMARK_FOLDERS_UNAVAILABLE
                    BROADCAST_NOT_FOUND -> Value.BROADCAST_NOT_FOUND
                    CHECKOUT_UNAVAILABLE -> Value.CHECKOUT_UNAVAILABLE
                    CONNECTION_CHALLENGE_EXPIRED -> Value.CONNECTION_CHALLENGE_EXPIRED
                    CONNECTION_CHALLENGE_INACTIVE -> Value.CONNECTION_CHALLENGE_INACTIVE
                    CONTRIBUTOR_NOT_FOUND -> Value.CONTRIBUTOR_NOT_FOUND
                    COVERAGE_CURSOR_GONE -> Value.COVERAGE_CURSOR_GONE
                    COVERAGE_CURSOR_UNAVAILABLE -> Value.COVERAGE_CURSOR_UNAVAILABLE
                    CURSOR_ACCOUNT_UNAVAILABLE -> Value.CURSOR_ACCOUNT_UNAVAILABLE
                    DRAFT_NOT_FOUND -> Value.DRAFT_NOT_FOUND
                    DRAW_TOO_LARGE -> Value.DRAW_TOO_LARGE
                    EXPIRED -> Value.EXPIRED
                    FAVORITERS_UNAVAILABLE -> Value.FAVORITERS_UNAVAILABLE
                    FORBIDDEN -> Value.FORBIDDEN
                    GUEST_WALLET_UNAVAILABLE -> Value.GUEST_WALLET_UNAVAILABLE
                    GUEST_WALLETS_DISABLED -> Value.GUEST_WALLETS_DISABLED
                    GUEST_WALLETS_UNAVAILABLE -> Value.GUEST_WALLETS_UNAVAILABLE
                    IDEMPOTENCY_CONFLICT -> Value.IDEMPOTENCY_CONFLICT
                    IDEMPOTENCY_IN_PROGRESS -> Value.IDEMPOTENCY_IN_PROGRESS
                    IDEMPOTENCY_KEY_CONFLICT -> Value.IDEMPOTENCY_KEY_CONFLICT
                    INVALID_BROADCAST_ID -> Value.INVALID_BROADCAST_ID
                    INVALID_COMMUNITY_ID -> Value.INVALID_COMMUNITY_ID
                    INVALID_COMMUNITY_TOPIC -> Value.INVALID_COMMUNITY_TOPIC
                    INVALID_COMPLETE_REPLIES_REQUEST -> Value.INVALID_COMPLETE_REPLIES_REQUEST
                    INVALID_CONTRIBUTOR_ALIAS -> Value.INVALID_CONTRIBUTOR_ALIAS
                    INVALID_COVERAGE_CURSOR -> Value.INVALID_COVERAGE_CURSOR
                    INVALID_COVERAGE_REQUEST -> Value.INVALID_COVERAGE_REQUEST
                    INVALID_CURSOR -> Value.INVALID_CURSOR
                    INVALID_IDEMPOTENCY_KEY -> Value.INVALID_IDEMPOTENCY_KEY
                    INVALID_JOB_FILTER -> Value.INVALID_JOB_FILTER
                    INVALID_JOB_ID -> Value.INVALID_JOB_ID
                    INVALID_LIST_ID -> Value.INVALID_LIST_ID
                    INVALID_NEWS_ID -> Value.INVALID_NEWS_ID
                    INVALID_OUTPUT_OPTIONS -> Value.INVALID_OUTPUT_OPTIONS
                    INVALID_PAYMENT_AMOUNT -> Value.INVALID_PAYMENT_AMOUNT
                    INVALID_RANGE -> Value.INVALID_RANGE
                    INVALID_REPLY_OPTIONS -> Value.INVALID_REPLY_OPTIONS
                    INVALID_SPACE_ID -> Value.INVALID_SPACE_ID
                    LIKES_UNAVAILABLE -> Value.LIKES_UNAVAILABLE
                    LIST_NOT_FOUND -> Value.LIST_NOT_FOUND
                    LOGIN_RATE_LIMITED -> Value.LOGIN_RATE_LIMITED
                    LOGIN_SERVICE_UNAVAILABLE -> Value.LOGIN_SERVICE_UNAVAILABLE
                    MISSING_IDEMPOTENCY_KEY -> Value.MISSING_IDEMPOTENCY_KEY
                    MISSING_IDS -> Value.MISSING_IDS
                    MISSING_URL -> Value.MISSING_URL
                    NEWS_NOT_FOUND -> Value.NEWS_NOT_FOUND
                    NO_CACHED_STYLE -> Value.NO_CACHED_STYLE
                    PAGINATION_STALLED -> Value.PAGINATION_STALLED
                    PASSKEY_REQUIRED -> Value.PASSKEY_REQUIRED
                    RATE_LIMITED -> Value.RATE_LIMITED
                    READ_REQUEST_TIMEOUT -> Value.READ_REQUEST_TIMEOUT
                    REPLAY_UNAVAILABLE -> Value.REPLAY_UNAVAILABLE
                    REPLIES_INCOMPLETE -> Value.REPLIES_INCOMPLETE
                    RETWEETERS_INCOMPLETE -> Value.RETWEETERS_INCOMPLETE
                    SEARCH_UNAVAILABLE -> Value.SEARCH_UNAVAILABLE
                    SPACE_CANCELED -> Value.SPACE_CANCELED
                    SPACE_NOT_ENDED -> Value.SPACE_NOT_ENDED
                    SUPPORT_MEDIA_RATE_LIMIT -> Value.SUPPORT_MEDIA_RATE_LIMIT
                    SUPPORT_REQUEST_RATE_LIMIT -> Value.SUPPORT_REQUEST_RATE_LIMIT
                    TELEGRAM_UNAVAILABLE -> Value.TELEGRAM_UNAVAILABLE
                    TOO_MANY_STREAMS -> Value.TOO_MANY_STREAMS
                    TOPUP_IN_PROGRESS -> Value.TOPUP_IN_PROGRESS
                    UNKNOWN_FIELD -> Value.UNKNOWN_FIELD
                    UNSUPPORTED_MEDIA_COMBINATION -> Value.UNSUPPORTED_MEDIA_COMBINATION
                    UNSUPPORTED_MEDIA_TYPE -> Value.UNSUPPORTED_MEDIA_TYPE
                    WEBHOOK_INACTIVE -> Value.WEBHOOK_INACTIVE
                    WINDOW_UNREAD -> Value.WINDOW_UNREAD
                    WRITE_TRACKING_UNAVAILABLE -> Value.WRITE_TRACKING_UNAVAILABLE
                    X_WRITE_UNCONFIRMED -> Value.X_WRITE_UNCONFIRMED
                    X_ACCOUNT_FEATURE_REQUIRED -> Value.X_ACCOUNT_FEATURE_REQUIRED
                    X_ACCOUNT_PROTECTED -> Value.X_ACCOUNT_PROTECTED
                    X_ACCOUNT_SUSPENDED -> Value.X_ACCOUNT_SUSPENDED
                    X_API_RATE_LIMITED -> Value.X_API_RATE_LIMITED
                    X_API_UNAVAILABLE -> Value.X_API_UNAVAILABLE
                    X_API_UNAUTHORIZED -> Value.X_API_UNAUTHORIZED
                    X_AUTH_FAILURE -> Value.X_AUTH_FAILURE
                    X_AUTOMATION_REFUSED -> Value.X_AUTOMATION_REFUSED
                    X_COMMUNITY_CREATION_CLOSED -> Value.X_COMMUNITY_CREATION_CLOSED
                    X_COMMUNITY_NOT_JOINED -> Value.X_COMMUNITY_NOT_JOINED
                    X_COMMUNITY_NOT_SELECTABLE -> Value.X_COMMUNITY_NOT_SELECTABLE
                    X_COMMUNITY_POST_PUBLIC -> Value.X_COMMUNITY_POST_PUBLIC
                    X_COMMUNITY_POST_REMOVED -> Value.X_COMMUNITY_POST_REMOVED
                    X_CONTENT_TOO_LONG -> Value.X_CONTENT_TOO_LONG
                    X_DAILY_LIMIT -> Value.X_DAILY_LIMIT
                    X_DM_ENCRYPTION_REQUIRED -> Value.X_DM_ENCRYPTION_REQUIRED
                    X_DM_NOT_ALLOWED -> Value.X_DM_NOT_ALLOWED
                    X_DM_NOT_DELETED -> Value.X_DM_NOT_DELETED
                    X_DM_NOT_SENT -> Value.X_DM_NOT_SENT
                    X_DM_PASSCODE_REQUIRED -> Value.X_DM_PASSCODE_REQUIRED
                    X_DUPLICATE_ACTION -> Value.X_DUPLICATE_ACTION
                    X_LOGIN_AUTH_FAILED -> Value.X_LOGIN_AUTH_FAILED
                    X_LOGIN_CHALLENGE -> Value.X_LOGIN_CHALLENGE
                    X_LOGIN_DENIED -> Value.X_LOGIN_DENIED
                    X_LOGIN_FAILED -> Value.X_LOGIN_FAILED
                    X_LOGIN_RATE_LIMITED -> Value.X_LOGIN_RATE_LIMITED
                    X_LOGIN_SERVICE_UNAVAILABLE -> Value.X_LOGIN_SERVICE_UNAVAILABLE
                    X_LOGIN_SUSPENDED -> Value.X_LOGIN_SUSPENDED
                    X_IMAGE_INVALID -> Value.X_IMAGE_INVALID
                    X_MEDIA_REJECTED -> Value.X_MEDIA_REJECTED
                    X_NO_FREE_CONNECTION -> Value.X_NO_FREE_CONNECTION
                    X_POST_NOT_SENT -> Value.X_POST_NOT_SENT
                    X_RATE_LIMITED -> Value.X_RATE_LIMITED
                    X_REJECTED -> Value.X_REJECTED
                    X_REPLY_NOT_ALLOWED -> Value.X_REPLY_NOT_ALLOWED
                    X_REPLY_TARGET_UNAVAILABLE -> Value.X_REPLY_TARGET_UNAVAILABLE
                    X_TARGET_NOT_FOUND -> Value.X_TARGET_NOT_FOUND
                    X_TRANSIENT_ERROR -> Value.X_TRANSIENT_ERROR
                    X_USER_LOOKUP_FAILED -> Value.X_USER_LOOKUP_FAILED
                    X_VIDEO_TOO_LARGE -> Value.X_VIDEO_TOO_LARGE
                    X_VIDEO_TOO_LONG -> Value.X_VIDEO_TOO_LONG
                    X_WRITE_AMBIGUOUS -> Value.X_WRITE_AMBIGUOUS
                    X_WRITE_FAILED -> Value.X_WRITE_FAILED
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * @throws XTwitterScraperInvalidDataException if this class instance's value is a not a
             *   known member.
             */
            fun known(): Known =
                when (this) {
                    INTERNAL_ERROR -> Known.INTERNAL_ERROR
                    ACCOUNT_ALREADY_CONNECTED -> Known.ACCOUNT_ALREADY_CONNECTED
                    X_ACCOUNT_CONNECT_PERMISSION_REQUIRED ->
                        Known.X_ACCOUNT_CONNECT_PERMISSION_REQUIRED
                    X_ACCOUNT_MISMATCH -> Known.X_ACCOUNT_MISMATCH
                    ACCOUNT_NEEDS_REAUTH -> Known.ACCOUNT_NEEDS_REAUTH
                    ACCOUNT_NOT_FOUND -> Known.ACCOUNT_NOT_FOUND
                    ACCOUNT_REQUIRED -> Known.ACCOUNT_REQUIRED
                    ACCOUNT_RESTRICTED -> Known.ACCOUNT_RESTRICTED
                    API_KEY_EXPIRED -> Known.API_KEY_EXPIRED
                    API_KEY_LIMIT_REACHED -> Known.API_KEY_LIMIT_REACHED
                    API_KEY_PAUSED -> Known.API_KEY_PAUSED
                    API_KEY_BUDGET_REACHED -> Known.API_KEY_BUDGET_REACHED
                    API_KEY_REVOKED -> Known.API_KEY_REVOKED
                    IP_NOT_ALLOWED -> Known.IP_NOT_ALLOWED
                    ARTICLE_NOT_FOUND -> Known.ARTICLE_NOT_FOUND
                    CLOSED -> Known.CLOSED
                    DM_NOT_PERMITTED -> Known.DM_NOT_PERMITTED
                    INVALID_FORMAT -> Known.INVALID_FORMAT
                    INVALID_ID -> Known.INVALID_ID
                    INVALID_INPUT -> Known.INVALID_INPUT
                    INVALID_MEDIA_URL -> Known.INVALID_MEDIA_URL
                    INVALID_MESSAGE_ID -> Known.INVALID_MESSAGE_ID
                    INVALID_PARAMS -> Known.INVALID_PARAMS
                    INVALID_TOOL_TYPE -> Known.INVALID_TOOL_TYPE
                    INVALID_TWEET_ID -> Known.INVALID_TWEET_ID
                    INVALID_TWEET_URL -> Known.INVALID_TWEET_URL
                    INVALID_USER_ID -> Known.INVALID_USER_ID
                    INVALID_USER_IDS -> Known.INVALID_USER_IDS
                    INVALID_USERNAME -> Known.INVALID_USERNAME
                    INVALID_JSON -> Known.INVALID_JSON
                    INVALID_LANGUAGE -> Known.INVALID_LANGUAGE
                    INVALID_LEAGUE -> Known.INVALID_LEAGUE
                    INVALID_GAME_ID -> Known.INVALID_GAME_ID
                    UNSUPPORTED_LEAGUE -> Known.UNSUPPORTED_LEAGUE
                    GAME_NOT_FOUND -> Known.GAME_NOT_FOUND
                    X_USERNAME_TAKEN -> Known.X_USERNAME_TAKEN
                    UNSUPPORTED_CURSOR_PARAMETER -> Known.UNSUPPORTED_CURSOR_PARAMETER
                    INSUFFICIENT_CREDITS -> Known.INSUFFICIENT_CREDITS
                    INSUFFICIENT_SCOPE -> Known.INSUFFICIENT_SCOPE
                    JOB_NOT_FOUND -> Known.JOB_NOT_FOUND
                    LOGIN_COOLDOWN -> Known.LOGIN_COOLDOWN
                    LOGIN_FAILED -> Known.LOGIN_FAILED
                    MEDIA_DOWNLOAD_FAILED -> Known.MEDIA_DOWNLOAD_FAILED
                    MEDIA_NOT_UPLOADED -> Known.MEDIA_NOT_UPLOADED
                    MEDIA_TOO_LARGE -> Known.MEDIA_TOO_LARGE
                    MEDIA_UNAVAILABLE -> Known.MEDIA_UNAVAILABLE
                    MISSING_PARAMS -> Known.MISSING_PARAMS
                    MISSING_QUERY -> Known.MISSING_QUERY
                    MONITOR_ALREADY_EXISTS -> Known.MONITOR_ALREADY_EXISTS
                    MONITOR_PROFILE_UNAVAILABLE -> Known.MONITOR_PROFILE_UNAVAILABLE
                    NO_MEDIA -> Known.NO_MEDIA
                    NO_CREDITS -> Known.NO_CREDITS
                    NO_SUBSCRIPTION -> Known.NO_SUBSCRIPTION
                    EXTRACTION_TERMINAL -> Known.EXTRACTION_TERMINAL
                    NOT_FOUND -> Known.NOT_FOUND
                    PAYMENT_FAILED -> Known.PAYMENT_FAILED
                    POST_UNAVAILABLE -> Known.POST_UNAVAILABLE
                    PRICE_CHANGED -> Known.PRICE_CHANGED
                    RATE_LIMIT_EXCEEDED -> Known.RATE_LIMIT_EXCEEDED
                    SERVICE_UNAVAILABLE -> Known.SERVICE_UNAVAILABLE
                    SESSION_REQUIRED -> Known.SESSION_REQUIRED
                    STYLE_NOT_FOUND -> Known.STYLE_NOT_FOUND
                    SUBSCRIPTION_INACTIVE -> Known.SUBSCRIPTION_INACTIVE
                    TWEET_NOT_FOUND -> Known.TWEET_NOT_FOUND
                    UNAUTHENTICATED -> Known.UNAUTHENTICATED
                    UNSUPPORTED_FIELD -> Known.UNSUPPORTED_FIELD
                    USER_NOT_FOUND -> Known.USER_NOT_FOUND
                    BODY_TOO_LARGE -> Known.BODY_TOO_LARGE
                    BOOKMARK_FOLDERS_UNAVAILABLE -> Known.BOOKMARK_FOLDERS_UNAVAILABLE
                    BROADCAST_NOT_FOUND -> Known.BROADCAST_NOT_FOUND
                    CHECKOUT_UNAVAILABLE -> Known.CHECKOUT_UNAVAILABLE
                    CONNECTION_CHALLENGE_EXPIRED -> Known.CONNECTION_CHALLENGE_EXPIRED
                    CONNECTION_CHALLENGE_INACTIVE -> Known.CONNECTION_CHALLENGE_INACTIVE
                    CONTRIBUTOR_NOT_FOUND -> Known.CONTRIBUTOR_NOT_FOUND
                    COVERAGE_CURSOR_GONE -> Known.COVERAGE_CURSOR_GONE
                    COVERAGE_CURSOR_UNAVAILABLE -> Known.COVERAGE_CURSOR_UNAVAILABLE
                    CURSOR_ACCOUNT_UNAVAILABLE -> Known.CURSOR_ACCOUNT_UNAVAILABLE
                    DRAFT_NOT_FOUND -> Known.DRAFT_NOT_FOUND
                    DRAW_TOO_LARGE -> Known.DRAW_TOO_LARGE
                    EXPIRED -> Known.EXPIRED
                    FAVORITERS_UNAVAILABLE -> Known.FAVORITERS_UNAVAILABLE
                    FORBIDDEN -> Known.FORBIDDEN
                    GUEST_WALLET_UNAVAILABLE -> Known.GUEST_WALLET_UNAVAILABLE
                    GUEST_WALLETS_DISABLED -> Known.GUEST_WALLETS_DISABLED
                    GUEST_WALLETS_UNAVAILABLE -> Known.GUEST_WALLETS_UNAVAILABLE
                    IDEMPOTENCY_CONFLICT -> Known.IDEMPOTENCY_CONFLICT
                    IDEMPOTENCY_IN_PROGRESS -> Known.IDEMPOTENCY_IN_PROGRESS
                    IDEMPOTENCY_KEY_CONFLICT -> Known.IDEMPOTENCY_KEY_CONFLICT
                    INVALID_BROADCAST_ID -> Known.INVALID_BROADCAST_ID
                    INVALID_COMMUNITY_ID -> Known.INVALID_COMMUNITY_ID
                    INVALID_COMMUNITY_TOPIC -> Known.INVALID_COMMUNITY_TOPIC
                    INVALID_COMPLETE_REPLIES_REQUEST -> Known.INVALID_COMPLETE_REPLIES_REQUEST
                    INVALID_CONTRIBUTOR_ALIAS -> Known.INVALID_CONTRIBUTOR_ALIAS
                    INVALID_COVERAGE_CURSOR -> Known.INVALID_COVERAGE_CURSOR
                    INVALID_COVERAGE_REQUEST -> Known.INVALID_COVERAGE_REQUEST
                    INVALID_CURSOR -> Known.INVALID_CURSOR
                    INVALID_IDEMPOTENCY_KEY -> Known.INVALID_IDEMPOTENCY_KEY
                    INVALID_JOB_FILTER -> Known.INVALID_JOB_FILTER
                    INVALID_JOB_ID -> Known.INVALID_JOB_ID
                    INVALID_LIST_ID -> Known.INVALID_LIST_ID
                    INVALID_NEWS_ID -> Known.INVALID_NEWS_ID
                    INVALID_OUTPUT_OPTIONS -> Known.INVALID_OUTPUT_OPTIONS
                    INVALID_PAYMENT_AMOUNT -> Known.INVALID_PAYMENT_AMOUNT
                    INVALID_RANGE -> Known.INVALID_RANGE
                    INVALID_REPLY_OPTIONS -> Known.INVALID_REPLY_OPTIONS
                    INVALID_SPACE_ID -> Known.INVALID_SPACE_ID
                    LIKES_UNAVAILABLE -> Known.LIKES_UNAVAILABLE
                    LIST_NOT_FOUND -> Known.LIST_NOT_FOUND
                    LOGIN_RATE_LIMITED -> Known.LOGIN_RATE_LIMITED
                    LOGIN_SERVICE_UNAVAILABLE -> Known.LOGIN_SERVICE_UNAVAILABLE
                    MISSING_IDEMPOTENCY_KEY -> Known.MISSING_IDEMPOTENCY_KEY
                    MISSING_IDS -> Known.MISSING_IDS
                    MISSING_URL -> Known.MISSING_URL
                    NEWS_NOT_FOUND -> Known.NEWS_NOT_FOUND
                    NO_CACHED_STYLE -> Known.NO_CACHED_STYLE
                    PAGINATION_STALLED -> Known.PAGINATION_STALLED
                    PASSKEY_REQUIRED -> Known.PASSKEY_REQUIRED
                    RATE_LIMITED -> Known.RATE_LIMITED
                    READ_REQUEST_TIMEOUT -> Known.READ_REQUEST_TIMEOUT
                    REPLAY_UNAVAILABLE -> Known.REPLAY_UNAVAILABLE
                    REPLIES_INCOMPLETE -> Known.REPLIES_INCOMPLETE
                    RETWEETERS_INCOMPLETE -> Known.RETWEETERS_INCOMPLETE
                    SEARCH_UNAVAILABLE -> Known.SEARCH_UNAVAILABLE
                    SPACE_CANCELED -> Known.SPACE_CANCELED
                    SPACE_NOT_ENDED -> Known.SPACE_NOT_ENDED
                    SUPPORT_MEDIA_RATE_LIMIT -> Known.SUPPORT_MEDIA_RATE_LIMIT
                    SUPPORT_REQUEST_RATE_LIMIT -> Known.SUPPORT_REQUEST_RATE_LIMIT
                    TELEGRAM_UNAVAILABLE -> Known.TELEGRAM_UNAVAILABLE
                    TOO_MANY_STREAMS -> Known.TOO_MANY_STREAMS
                    TOPUP_IN_PROGRESS -> Known.TOPUP_IN_PROGRESS
                    UNKNOWN_FIELD -> Known.UNKNOWN_FIELD
                    UNSUPPORTED_MEDIA_COMBINATION -> Known.UNSUPPORTED_MEDIA_COMBINATION
                    UNSUPPORTED_MEDIA_TYPE -> Known.UNSUPPORTED_MEDIA_TYPE
                    WEBHOOK_INACTIVE -> Known.WEBHOOK_INACTIVE
                    WINDOW_UNREAD -> Known.WINDOW_UNREAD
                    WRITE_TRACKING_UNAVAILABLE -> Known.WRITE_TRACKING_UNAVAILABLE
                    X_WRITE_UNCONFIRMED -> Known.X_WRITE_UNCONFIRMED
                    X_ACCOUNT_FEATURE_REQUIRED -> Known.X_ACCOUNT_FEATURE_REQUIRED
                    X_ACCOUNT_PROTECTED -> Known.X_ACCOUNT_PROTECTED
                    X_ACCOUNT_SUSPENDED -> Known.X_ACCOUNT_SUSPENDED
                    X_API_RATE_LIMITED -> Known.X_API_RATE_LIMITED
                    X_API_UNAVAILABLE -> Known.X_API_UNAVAILABLE
                    X_API_UNAUTHORIZED -> Known.X_API_UNAUTHORIZED
                    X_AUTH_FAILURE -> Known.X_AUTH_FAILURE
                    X_AUTOMATION_REFUSED -> Known.X_AUTOMATION_REFUSED
                    X_COMMUNITY_CREATION_CLOSED -> Known.X_COMMUNITY_CREATION_CLOSED
                    X_COMMUNITY_NOT_JOINED -> Known.X_COMMUNITY_NOT_JOINED
                    X_COMMUNITY_NOT_SELECTABLE -> Known.X_COMMUNITY_NOT_SELECTABLE
                    X_COMMUNITY_POST_PUBLIC -> Known.X_COMMUNITY_POST_PUBLIC
                    X_COMMUNITY_POST_REMOVED -> Known.X_COMMUNITY_POST_REMOVED
                    X_CONTENT_TOO_LONG -> Known.X_CONTENT_TOO_LONG
                    X_DAILY_LIMIT -> Known.X_DAILY_LIMIT
                    X_DM_ENCRYPTION_REQUIRED -> Known.X_DM_ENCRYPTION_REQUIRED
                    X_DM_NOT_ALLOWED -> Known.X_DM_NOT_ALLOWED
                    X_DM_NOT_DELETED -> Known.X_DM_NOT_DELETED
                    X_DM_NOT_SENT -> Known.X_DM_NOT_SENT
                    X_DM_PASSCODE_REQUIRED -> Known.X_DM_PASSCODE_REQUIRED
                    X_DUPLICATE_ACTION -> Known.X_DUPLICATE_ACTION
                    X_LOGIN_AUTH_FAILED -> Known.X_LOGIN_AUTH_FAILED
                    X_LOGIN_CHALLENGE -> Known.X_LOGIN_CHALLENGE
                    X_LOGIN_DENIED -> Known.X_LOGIN_DENIED
                    X_LOGIN_FAILED -> Known.X_LOGIN_FAILED
                    X_LOGIN_RATE_LIMITED -> Known.X_LOGIN_RATE_LIMITED
                    X_LOGIN_SERVICE_UNAVAILABLE -> Known.X_LOGIN_SERVICE_UNAVAILABLE
                    X_LOGIN_SUSPENDED -> Known.X_LOGIN_SUSPENDED
                    X_IMAGE_INVALID -> Known.X_IMAGE_INVALID
                    X_MEDIA_REJECTED -> Known.X_MEDIA_REJECTED
                    X_NO_FREE_CONNECTION -> Known.X_NO_FREE_CONNECTION
                    X_POST_NOT_SENT -> Known.X_POST_NOT_SENT
                    X_RATE_LIMITED -> Known.X_RATE_LIMITED
                    X_REJECTED -> Known.X_REJECTED
                    X_REPLY_NOT_ALLOWED -> Known.X_REPLY_NOT_ALLOWED
                    X_REPLY_TARGET_UNAVAILABLE -> Known.X_REPLY_TARGET_UNAVAILABLE
                    X_TARGET_NOT_FOUND -> Known.X_TARGET_NOT_FOUND
                    X_TRANSIENT_ERROR -> Known.X_TRANSIENT_ERROR
                    X_USER_LOOKUP_FAILED -> Known.X_USER_LOOKUP_FAILED
                    X_VIDEO_TOO_LARGE -> Known.X_VIDEO_TOO_LARGE
                    X_VIDEO_TOO_LONG -> Known.X_VIDEO_TOO_LONG
                    X_WRITE_AMBIGUOUS -> Known.X_WRITE_AMBIGUOUS
                    X_WRITE_FAILED -> Known.X_WRITE_FAILED
                    else ->
                        throw XTwitterScraperInvalidDataException("Unknown LegacyErrorCode: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * @throws XTwitterScraperInvalidDataException if this class instance's value does not
             *   have the expected primitive type.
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
             * @throws XTwitterScraperInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): LegacyErrorCode = apply {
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

                return other is LegacyErrorCode && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        class StructuredError
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val code: JsonField<Code>,
            private val message: JsonField<String>,
            private val type: JsonField<Type>,
            private val reason: JsonField<String>,
            private val nextStep: JsonField<String>,
            private val retryAfter: JsonField<Long>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("code") @ExcludeMissing code: JsonField<Code> = JsonMissing.of(),
                @JsonProperty("message")
                @ExcludeMissing
                message: JsonField<String> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                @JsonProperty("reason")
                @ExcludeMissing
                reason: JsonField<String> = JsonMissing.of(),
                @JsonProperty("next_step")
                @ExcludeMissing
                nextStep: JsonField<String> = JsonMissing.of(),
                @JsonProperty("retry_after")
                @ExcludeMissing
                retryAfter: JsonField<Long> = JsonMissing.of(),
            ) : this(code, message, type, reason, nextStep, retryAfter, mutableMapOf())

            /**
             * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type
             *   or is unexpectedly missing or null.
             */
            fun code(): Code = code.getRequired("code")

            /**
             * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type
             *   or is unexpectedly missing or null.
             */
            fun message(): String = message.getRequired("message")

            /**
             * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type
             *   or is unexpectedly missing or null.
             */
            fun type(): Type = type.getRequired("type")

            /**
             * Returns the raw JSON value of [code].
             *
             * Unlike [code], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("code") @ExcludeMissing fun _code(): JsonField<Code> = code

            /**
             * Returns the raw JSON value of [message].
             *
             * Unlike [message], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("message") @ExcludeMissing fun _message(): JsonField<String> = message

            /**
             * Returns the raw JSON value of [type].
             *
             * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

            /** Why the request failed. */
            fun reason(): String? = reason.getNullable("reason")

            @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonField<String> = reason

            /** How to correct or retry the request. */
            fun nextStep(): String? = nextStep.getNullable("next_step")

            @JsonProperty("next_step") @ExcludeMissing fun _nextStep(): JsonField<String> = nextStep

            /** Whole seconds to wait before retrying. */
            fun retryAfter(): Long? = retryAfter.getNullable("retry_after")

            @JsonProperty("retry_after")
            @ExcludeMissing
            fun _retryAfter(): JsonField<Long> = retryAfter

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
                 * Returns a mutable builder for constructing an instance of [StructuredError].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .code()
                 * .message()
                 * .type()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [StructuredError]. */
            class Builder internal constructor() {

                private var code: JsonField<Code>? = null
                private var message: JsonField<String>? = null
                private var type: JsonField<Type>? = null
                private var reason: JsonField<String> = JsonMissing.of()
                private var nextStep: JsonField<String> = JsonMissing.of()
                private var retryAfter: JsonField<Long> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(structuredError: StructuredError) = apply {
                    code = structuredError.code
                    message = structuredError.message
                    type = structuredError.type
                    reason = structuredError.reason
                    nextStep = structuredError.nextStep
                    retryAfter = structuredError.retryAfter
                    additionalProperties = structuredError.additionalProperties.toMutableMap()
                }

                fun code(code: Code) = code(JsonField.of(code))

                /** Sets [Builder.code] to an arbitrary JSON value. */
                fun code(code: JsonField<Code>) = apply { this.code = code }

                fun message(message: String) = message(JsonField.of(message))

                /** Sets [Builder.message] to an arbitrary JSON value. */
                fun message(message: JsonField<String>) = apply { this.message = message }

                fun type(type: Type) = type(JsonField.of(type))

                /** Sets [Builder.type] to an arbitrary JSON value. */
                fun type(type: JsonField<Type>) = apply { this.type = type }

                fun reason(reason: String) = reason(JsonField.of(reason))

                fun reason(reason: JsonField<String>) = apply { this.reason = reason }

                fun nextStep(nextStep: String) = nextStep(JsonField.of(nextStep))

                fun nextStep(nextStep: JsonField<String>) = apply { this.nextStep = nextStep }

                /** Whole seconds to wait before retrying. */
                fun retryAfter(retryAfter: Long) = retryAfter(JsonField.of(retryAfter))

                fun retryAfter(retryAfter: JsonField<Long>) = apply { this.retryAfter = retryAfter }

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
                 * Returns an immutable instance of [StructuredError].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .code()
                 * .message()
                 * .type()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): StructuredError =
                    StructuredError(
                        checkRequired("code", code),
                        checkRequired("message", message),
                        checkRequired("type", type),
                        reason,
                        nextStep,
                        retryAfter,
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
            fun validate(): StructuredError = apply {
                if (validated) {
                    return@apply
                }

                code().validate()
                message()
                type().validate()
                reason()
                nextStep()
                retryAfter()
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
                (if (retryAfter.asKnown() == null) 0 else 1) +
                    (if (nextStep.asKnown() == null) 0 else 1) +
                    (if (reason.asKnown() == null) 0 else 1) +
                    (code.asKnown()?.validity() ?: 0) +
                    (if (message.asKnown() == null) 0 else 1) +
                    (type.asKnown()?.validity() ?: 0)

            class Code @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /** Returns this class instance's raw value. */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    val INTERNAL_ERROR = of("internal_error")

                    val ACCOUNT_ALREADY_CONNECTED = of("account_already_connected")

                    val X_ACCOUNT_CONNECT_PERMISSION_REQUIRED =
                        of("x_account_connect_permission_required")

                    val X_ACCOUNT_MISMATCH = of("x_account_mismatch")

                    val ACCOUNT_NEEDS_REAUTH = of("account_needs_reauth")

                    val ACCOUNT_NOT_FOUND = of("account_not_found")

                    val ACCOUNT_REQUIRED = of("account_required")

                    val ACCOUNT_RESTRICTED = of("account_restricted")

                    val API_KEY_EXPIRED = of("api_key_expired")

                    val API_KEY_LIMIT_REACHED = of("api_key_limit_reached")

                    val API_KEY_PAUSED = of("api_key_paused")

                    val API_KEY_BUDGET_REACHED = of("api_key_budget_reached")

                    val API_KEY_REVOKED = of("api_key_revoked")

                    val IP_NOT_ALLOWED = of("ip_not_allowed")

                    val ARTICLE_NOT_FOUND = of("article_not_found")

                    val CLOSED = of("closed")

                    val DM_NOT_PERMITTED = of("dm_not_permitted")

                    val INVALID_FORMAT = of("invalid_format")

                    val INVALID_ID = of("invalid_id")

                    val INVALID_INPUT = of("invalid_input")

                    val INVALID_MEDIA_URL = of("invalid_media_url")

                    val INVALID_MESSAGE_ID = of("invalid_message_id")

                    val INVALID_PARAMS = of("invalid_params")

                    val INVALID_TOOL_TYPE = of("invalid_tool_type")

                    val INVALID_TWEET_ID = of("invalid_tweet_id")

                    val INVALID_TWEET_URL = of("invalid_tweet_url")

                    val INVALID_USER_ID = of("invalid_user_id")

                    val INVALID_USER_IDS = of("invalid_user_ids")

                    val INVALID_USERNAME = of("invalid_username")

                    val INVALID_JSON = of("invalid_json")

                    val INVALID_LANGUAGE = of("invalid_language")

                    val INVALID_LEAGUE = of("invalid_league")

                    val INVALID_GAME_ID = of("invalid_game_id")

                    val UNSUPPORTED_LEAGUE = of("unsupported_league")

                    val GAME_NOT_FOUND = of("game_not_found")
                    val X_USERNAME_TAKEN = of("x_username_taken")
                    val UNSUPPORTED_CURSOR_PARAMETER = of("unsupported_cursor_parameter")

                    val INSUFFICIENT_CREDITS = of("insufficient_credits")

                    val INSUFFICIENT_SCOPE = of("insufficient_scope")

                    val JOB_NOT_FOUND = of("job_not_found")

                    val LOGIN_COOLDOWN = of("login_cooldown")

                    val LOGIN_FAILED = of("login_failed")

                    val MEDIA_DOWNLOAD_FAILED = of("media_download_failed")

                    val MEDIA_NOT_UPLOADED = of("media_not_uploaded")

                    val MEDIA_TOO_LARGE = of("media_too_large")

                    val MEDIA_UNAVAILABLE = of("media_unavailable")

                    val MISSING_PARAMS = of("missing_params")

                    val MISSING_QUERY = of("missing_query")

                    val MONITOR_ALREADY_EXISTS = of("monitor_already_exists")

                    val MONITOR_PROFILE_UNAVAILABLE = of("monitor_profile_unavailable")

                    val NO_MEDIA = of("no_media")

                    val NO_CREDITS = of("no_credits")

                    val NO_SUBSCRIPTION = of("no_subscription")

                    val EXTRACTION_TERMINAL = of("extraction_terminal")

                    val NOT_FOUND = of("not_found")

                    val PAYMENT_FAILED = of("payment_failed")

                    val POST_UNAVAILABLE = of("post_unavailable")

                    val PRICE_CHANGED = of("price_changed")

                    val RATE_LIMIT_EXCEEDED = of("rate_limit_exceeded")

                    val SERVICE_UNAVAILABLE = of("service_unavailable")

                    val SESSION_REQUIRED = of("session_required")

                    val STYLE_NOT_FOUND = of("style_not_found")

                    val SUBSCRIPTION_INACTIVE = of("subscription_inactive")

                    val TWEET_NOT_FOUND = of("tweet_not_found")

                    val UNAUTHENTICATED = of("unauthenticated")

                    val UNSUPPORTED_FIELD = of("unsupported_field")

                    val USER_NOT_FOUND = of("user_not_found")

                    val BODY_TOO_LARGE = of("body_too_large")

                    val BOOKMARK_FOLDERS_UNAVAILABLE = of("bookmark_folders_unavailable")

                    val BROADCAST_NOT_FOUND = of("broadcast_not_found")

                    val CHECKOUT_UNAVAILABLE = of("checkout_unavailable")

                    val CONNECTION_CHALLENGE_EXPIRED = of("connection_challenge_expired")

                    val CONNECTION_CHALLENGE_INACTIVE = of("connection_challenge_inactive")

                    val CONTRIBUTOR_NOT_FOUND = of("contributor_not_found")

                    val COVERAGE_CURSOR_GONE = of("coverage_cursor_gone")

                    val COVERAGE_CURSOR_UNAVAILABLE = of("coverage_cursor_unavailable")

                    val CURSOR_ACCOUNT_UNAVAILABLE = of("cursor_account_unavailable")

                    val DRAFT_NOT_FOUND = of("draft_not_found")

                    val DRAW_TOO_LARGE = of("draw_too_large")

                    val EXPIRED = of("expired")

                    val FAVORITERS_UNAVAILABLE = of("favoriters_unavailable")

                    val FORBIDDEN = of("forbidden")

                    val GUEST_WALLET_UNAVAILABLE = of("guest_wallet_unavailable")

                    val GUEST_WALLETS_DISABLED = of("guest_wallets_disabled")

                    val GUEST_WALLETS_UNAVAILABLE = of("guest_wallets_unavailable")

                    val IDEMPOTENCY_CONFLICT = of("idempotency_conflict")

                    val IDEMPOTENCY_IN_PROGRESS = of("idempotency_in_progress")

                    val IDEMPOTENCY_KEY_CONFLICT = of("idempotency_key_conflict")

                    val INVALID_BROADCAST_ID = of("invalid_broadcast_id")

                    val INVALID_COMMUNITY_ID = of("invalid_community_id")

                    val INVALID_COMMUNITY_TOPIC = of("invalid_community_topic")

                    val INVALID_COMPLETE_REPLIES_REQUEST = of("invalid_complete_replies_request")

                    val INVALID_CONTRIBUTOR_ALIAS = of("invalid_contributor_alias")

                    val INVALID_COVERAGE_CURSOR = of("invalid_coverage_cursor")

                    val INVALID_COVERAGE_REQUEST = of("invalid_coverage_request")

                    val INVALID_CURSOR = of("invalid_cursor")

                    val INVALID_IDEMPOTENCY_KEY = of("invalid_idempotency_key")

                    val INVALID_JOB_FILTER = of("invalid_job_filter")

                    val INVALID_JOB_ID = of("invalid_job_id")

                    val INVALID_LIST_ID = of("invalid_list_id")

                    val INVALID_NEWS_ID = of("invalid_news_id")

                    val INVALID_OUTPUT_OPTIONS = of("invalid_output_options")

                    val INVALID_PAYMENT_AMOUNT = of("invalid_payment_amount")

                    val INVALID_RANGE = of("invalid_range")

                    val INVALID_REPLY_OPTIONS = of("invalid_reply_options")

                    val INVALID_SPACE_ID = of("invalid_space_id")

                    val LIKES_UNAVAILABLE = of("likes_unavailable")

                    val LIST_NOT_FOUND = of("list_not_found")

                    val LOGIN_RATE_LIMITED = of("login_rate_limited")

                    val LOGIN_SERVICE_UNAVAILABLE = of("login_service_unavailable")

                    val MISSING_IDEMPOTENCY_KEY = of("missing_idempotency_key")

                    val MISSING_IDS = of("missing_ids")

                    val MISSING_URL = of("missing_url")

                    val NEWS_NOT_FOUND = of("news_not_found")

                    val NO_CACHED_STYLE = of("no_cached_style")

                    val PAGINATION_STALLED = of("pagination_stalled")

                    val PASSKEY_REQUIRED = of("passkey_required")

                    val RATE_LIMITED = of("rate_limited")

                    val READ_REQUEST_TIMEOUT = of("read_request_timeout")

                    val REPLAY_UNAVAILABLE = of("replay_unavailable")

                    val REPLIES_INCOMPLETE = of("replies_incomplete")

                    val RETWEETERS_INCOMPLETE = of("retweeters_incomplete")

                    val SEARCH_UNAVAILABLE = of("search_unavailable")

                    val SPACE_CANCELED = of("space_canceled")

                    val SPACE_NOT_ENDED = of("space_not_ended")

                    val SUPPORT_MEDIA_RATE_LIMIT = of("support_media_rate_limit")

                    val SUPPORT_REQUEST_RATE_LIMIT = of("support_request_rate_limit")

                    val TELEGRAM_UNAVAILABLE = of("telegram_unavailable")

                    val TOO_MANY_STREAMS = of("too_many_streams")

                    val TOPUP_IN_PROGRESS = of("topup_in_progress")

                    val UNKNOWN_FIELD = of("unknown_field")

                    val UNSUPPORTED_MEDIA_COMBINATION = of("unsupported_media_combination")

                    val UNSUPPORTED_MEDIA_TYPE = of("unsupported_media_type")

                    val WEBHOOK_INACTIVE = of("webhook_inactive")

                    val WINDOW_UNREAD = of("window_unread")

                    val WRITE_TRACKING_UNAVAILABLE = of("write_tracking_unavailable")

                    val X_WRITE_UNCONFIRMED = of("x_write_unconfirmed")

                    val X_ACCOUNT_FEATURE_REQUIRED = of("x_account_feature_required")

                    val X_ACCOUNT_PROTECTED = of("x_account_protected")

                    val X_ACCOUNT_SUSPENDED = of("x_account_suspended")

                    val X_API_RATE_LIMITED = of("x_api_rate_limited")

                    val X_API_UNAVAILABLE = of("x_api_unavailable")

                    val X_API_UNAUTHORIZED = of("x_api_unauthorized")

                    val X_AUTH_FAILURE = of("x_auth_failure")

                    val X_AUTOMATION_REFUSED = of("x_automation_refused")

                    val X_COMMUNITY_CREATION_CLOSED = of("x_community_creation_closed")

                    val X_COMMUNITY_NOT_JOINED = of("x_community_not_joined")

                    val X_COMMUNITY_NOT_SELECTABLE = of("x_community_not_selectable")

                    val X_COMMUNITY_POST_PUBLIC = of("x_community_post_public")

                    val X_COMMUNITY_POST_REMOVED = of("x_community_post_removed")

                    val X_CONTENT_TOO_LONG = of("x_content_too_long")

                    val X_DAILY_LIMIT = of("x_daily_limit")

                    val X_DM_ENCRYPTION_REQUIRED = of("x_dm_encryption_required")

                    val X_DM_NOT_ALLOWED = of("x_dm_not_allowed")

                    val X_DM_NOT_DELETED = of("x_dm_not_deleted")

                    val X_DM_NOT_SENT = of("x_dm_not_sent")

                    val X_DM_PASSCODE_REQUIRED = of("x_dm_passcode_required")

                    val X_DUPLICATE_ACTION = of("x_duplicate_action")

                    val X_LOGIN_AUTH_FAILED = of("x_login_auth_failed")

                    val X_LOGIN_CHALLENGE = of("x_login_challenge")

                    val X_LOGIN_DENIED = of("x_login_denied")

                    val X_LOGIN_FAILED = of("x_login_failed")

                    val X_LOGIN_RATE_LIMITED = of("x_login_rate_limited")

                    val X_LOGIN_SERVICE_UNAVAILABLE = of("x_login_service_unavailable")

                    val X_LOGIN_SUSPENDED = of("x_login_suspended")

                    val X_IMAGE_INVALID = of("x_image_invalid")

                    val X_MEDIA_REJECTED = of("x_media_rejected")

                    val X_NO_FREE_CONNECTION = of("x_no_free_connection")

                    val X_POST_NOT_SENT = of("x_post_not_sent")

                    val X_RATE_LIMITED = of("x_rate_limited")

                    val X_REJECTED = of("x_rejected")

                    val X_REPLY_NOT_ALLOWED = of("x_reply_not_allowed")

                    val X_REPLY_TARGET_UNAVAILABLE = of("x_reply_target_unavailable")

                    val X_TARGET_NOT_FOUND = of("x_target_not_found")

                    val X_TRANSIENT_ERROR = of("x_transient_error")

                    val X_USER_LOOKUP_FAILED = of("x_user_lookup_failed")

                    val X_VIDEO_TOO_LARGE = of("x_video_too_large")

                    val X_VIDEO_TOO_LONG = of("x_video_too_long")

                    val X_WRITE_AMBIGUOUS = of("x_write_ambiguous")

                    val X_WRITE_FAILED = of("x_write_failed")

                    fun of(value: String) = Code(JsonField.of(value))
                }

                /** An enum containing [Code]'s known values. */
                enum class Known {
                    INTERNAL_ERROR,
                    ACCOUNT_ALREADY_CONNECTED,
                    X_ACCOUNT_CONNECT_PERMISSION_REQUIRED,
                    X_ACCOUNT_MISMATCH,
                    ACCOUNT_NEEDS_REAUTH,
                    ACCOUNT_NOT_FOUND,
                    ACCOUNT_REQUIRED,
                    ACCOUNT_RESTRICTED,
                    API_KEY_EXPIRED,
                    API_KEY_LIMIT_REACHED,
                    API_KEY_PAUSED,
                    API_KEY_BUDGET_REACHED,
                    API_KEY_REVOKED,
                    IP_NOT_ALLOWED,
                    ARTICLE_NOT_FOUND,
                    CLOSED,
                    DM_NOT_PERMITTED,
                    INVALID_FORMAT,
                    INVALID_ID,
                    INVALID_INPUT,
                    INVALID_MEDIA_URL,
                    INVALID_MESSAGE_ID,
                    INVALID_PARAMS,
                    INVALID_TOOL_TYPE,
                    INVALID_TWEET_ID,
                    INVALID_TWEET_URL,
                    INVALID_USER_ID,
                    INVALID_USER_IDS,
                    INVALID_USERNAME,
                    INVALID_JSON,
                    INVALID_LANGUAGE,
                    INVALID_LEAGUE,
                    INVALID_GAME_ID,
                    UNSUPPORTED_LEAGUE,
                    GAME_NOT_FOUND,
                    X_USERNAME_TAKEN,
                    UNSUPPORTED_CURSOR_PARAMETER,
                    INSUFFICIENT_CREDITS,
                    INSUFFICIENT_SCOPE,
                    JOB_NOT_FOUND,
                    LOGIN_COOLDOWN,
                    LOGIN_FAILED,
                    MEDIA_DOWNLOAD_FAILED,
                    MEDIA_NOT_UPLOADED,
                    MEDIA_TOO_LARGE,
                    MEDIA_UNAVAILABLE,
                    MISSING_PARAMS,
                    MISSING_QUERY,
                    MONITOR_ALREADY_EXISTS,
                    MONITOR_PROFILE_UNAVAILABLE,
                    NO_MEDIA,
                    NO_CREDITS,
                    NO_SUBSCRIPTION,
                    EXTRACTION_TERMINAL,
                    NOT_FOUND,
                    PAYMENT_FAILED,
                    POST_UNAVAILABLE,
                    PRICE_CHANGED,
                    RATE_LIMIT_EXCEEDED,
                    SERVICE_UNAVAILABLE,
                    SESSION_REQUIRED,
                    STYLE_NOT_FOUND,
                    SUBSCRIPTION_INACTIVE,
                    TWEET_NOT_FOUND,
                    UNAUTHENTICATED,
                    UNSUPPORTED_FIELD,
                    USER_NOT_FOUND,
                    BODY_TOO_LARGE,
                    BOOKMARK_FOLDERS_UNAVAILABLE,
                    BROADCAST_NOT_FOUND,
                    CHECKOUT_UNAVAILABLE,
                    CONNECTION_CHALLENGE_EXPIRED,
                    CONNECTION_CHALLENGE_INACTIVE,
                    CONTRIBUTOR_NOT_FOUND,
                    COVERAGE_CURSOR_GONE,
                    COVERAGE_CURSOR_UNAVAILABLE,
                    CURSOR_ACCOUNT_UNAVAILABLE,
                    DRAFT_NOT_FOUND,
                    DRAW_TOO_LARGE,
                    EXPIRED,
                    FAVORITERS_UNAVAILABLE,
                    FORBIDDEN,
                    GUEST_WALLET_UNAVAILABLE,
                    GUEST_WALLETS_DISABLED,
                    GUEST_WALLETS_UNAVAILABLE,
                    IDEMPOTENCY_CONFLICT,
                    IDEMPOTENCY_IN_PROGRESS,
                    IDEMPOTENCY_KEY_CONFLICT,
                    INVALID_BROADCAST_ID,
                    INVALID_COMMUNITY_ID,
                    INVALID_COMMUNITY_TOPIC,
                    INVALID_COMPLETE_REPLIES_REQUEST,
                    INVALID_CONTRIBUTOR_ALIAS,
                    INVALID_COVERAGE_CURSOR,
                    INVALID_COVERAGE_REQUEST,
                    INVALID_CURSOR,
                    INVALID_IDEMPOTENCY_KEY,
                    INVALID_JOB_FILTER,
                    INVALID_JOB_ID,
                    INVALID_LIST_ID,
                    INVALID_NEWS_ID,
                    INVALID_OUTPUT_OPTIONS,
                    INVALID_PAYMENT_AMOUNT,
                    INVALID_RANGE,
                    INVALID_REPLY_OPTIONS,
                    INVALID_SPACE_ID,
                    LIKES_UNAVAILABLE,
                    LIST_NOT_FOUND,
                    LOGIN_RATE_LIMITED,
                    LOGIN_SERVICE_UNAVAILABLE,
                    MISSING_IDEMPOTENCY_KEY,
                    MISSING_IDS,
                    MISSING_URL,
                    NEWS_NOT_FOUND,
                    NO_CACHED_STYLE,
                    PAGINATION_STALLED,
                    PASSKEY_REQUIRED,
                    RATE_LIMITED,
                    READ_REQUEST_TIMEOUT,
                    REPLAY_UNAVAILABLE,
                    REPLIES_INCOMPLETE,
                    RETWEETERS_INCOMPLETE,
                    SEARCH_UNAVAILABLE,
                    SPACE_CANCELED,
                    SPACE_NOT_ENDED,
                    SUPPORT_MEDIA_RATE_LIMIT,
                    SUPPORT_REQUEST_RATE_LIMIT,
                    TELEGRAM_UNAVAILABLE,
                    TOO_MANY_STREAMS,
                    TOPUP_IN_PROGRESS,
                    UNKNOWN_FIELD,
                    UNSUPPORTED_MEDIA_COMBINATION,
                    UNSUPPORTED_MEDIA_TYPE,
                    WEBHOOK_INACTIVE,
                    WINDOW_UNREAD,
                    WRITE_TRACKING_UNAVAILABLE,
                    X_WRITE_UNCONFIRMED,
                    X_ACCOUNT_FEATURE_REQUIRED,
                    X_ACCOUNT_PROTECTED,
                    X_ACCOUNT_SUSPENDED,
                    X_API_RATE_LIMITED,
                    X_API_UNAVAILABLE,
                    X_API_UNAUTHORIZED,
                    X_AUTH_FAILURE,
                    X_AUTOMATION_REFUSED,
                    X_COMMUNITY_CREATION_CLOSED,
                    X_COMMUNITY_NOT_JOINED,
                    X_COMMUNITY_NOT_SELECTABLE,
                    X_COMMUNITY_POST_PUBLIC,
                    X_COMMUNITY_POST_REMOVED,
                    X_CONTENT_TOO_LONG,
                    X_DAILY_LIMIT,
                    X_DM_ENCRYPTION_REQUIRED,
                    X_DM_NOT_ALLOWED,
                    X_DM_NOT_DELETED,
                    X_DM_NOT_SENT,
                    X_DM_PASSCODE_REQUIRED,
                    X_DUPLICATE_ACTION,
                    X_LOGIN_AUTH_FAILED,
                    X_LOGIN_CHALLENGE,
                    X_LOGIN_DENIED,
                    X_LOGIN_FAILED,
                    X_LOGIN_RATE_LIMITED,
                    X_LOGIN_SERVICE_UNAVAILABLE,
                    X_LOGIN_SUSPENDED,
                    X_IMAGE_INVALID,
                    X_MEDIA_REJECTED,
                    X_NO_FREE_CONNECTION,
                    X_POST_NOT_SENT,
                    X_RATE_LIMITED,
                    X_REJECTED,
                    X_REPLY_NOT_ALLOWED,
                    X_REPLY_TARGET_UNAVAILABLE,
                    X_TARGET_NOT_FOUND,
                    X_TRANSIENT_ERROR,
                    X_USER_LOOKUP_FAILED,
                    X_VIDEO_TOO_LARGE,
                    X_VIDEO_TOO_LONG,
                    X_WRITE_AMBIGUOUS,
                    X_WRITE_FAILED,
                }

                /**
                 * An enum containing [Code]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Code] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    INTERNAL_ERROR,
                    ACCOUNT_ALREADY_CONNECTED,
                    X_ACCOUNT_CONNECT_PERMISSION_REQUIRED,
                    X_ACCOUNT_MISMATCH,
                    ACCOUNT_NEEDS_REAUTH,
                    ACCOUNT_NOT_FOUND,
                    ACCOUNT_REQUIRED,
                    ACCOUNT_RESTRICTED,
                    API_KEY_EXPIRED,
                    API_KEY_LIMIT_REACHED,
                    API_KEY_PAUSED,
                    API_KEY_BUDGET_REACHED,
                    API_KEY_REVOKED,
                    IP_NOT_ALLOWED,
                    ARTICLE_NOT_FOUND,
                    CLOSED,
                    DM_NOT_PERMITTED,
                    INVALID_FORMAT,
                    INVALID_ID,
                    INVALID_INPUT,
                    INVALID_MEDIA_URL,
                    INVALID_MESSAGE_ID,
                    INVALID_PARAMS,
                    INVALID_TOOL_TYPE,
                    INVALID_TWEET_ID,
                    INVALID_TWEET_URL,
                    INVALID_USER_ID,
                    INVALID_USER_IDS,
                    INVALID_USERNAME,
                    INVALID_JSON,
                    INVALID_LANGUAGE,
                    INVALID_LEAGUE,
                    INVALID_GAME_ID,
                    UNSUPPORTED_LEAGUE,
                    GAME_NOT_FOUND,
                    X_USERNAME_TAKEN,
                    UNSUPPORTED_CURSOR_PARAMETER,
                    INSUFFICIENT_CREDITS,
                    INSUFFICIENT_SCOPE,
                    JOB_NOT_FOUND,
                    LOGIN_COOLDOWN,
                    LOGIN_FAILED,
                    MEDIA_DOWNLOAD_FAILED,
                    MEDIA_NOT_UPLOADED,
                    MEDIA_TOO_LARGE,
                    MEDIA_UNAVAILABLE,
                    MISSING_PARAMS,
                    MISSING_QUERY,
                    MONITOR_ALREADY_EXISTS,
                    MONITOR_PROFILE_UNAVAILABLE,
                    NO_MEDIA,
                    NO_CREDITS,
                    NO_SUBSCRIPTION,
                    EXTRACTION_TERMINAL,
                    NOT_FOUND,
                    PAYMENT_FAILED,
                    POST_UNAVAILABLE,
                    PRICE_CHANGED,
                    RATE_LIMIT_EXCEEDED,
                    SERVICE_UNAVAILABLE,
                    SESSION_REQUIRED,
                    STYLE_NOT_FOUND,
                    SUBSCRIPTION_INACTIVE,
                    TWEET_NOT_FOUND,
                    UNAUTHENTICATED,
                    UNSUPPORTED_FIELD,
                    USER_NOT_FOUND,
                    BODY_TOO_LARGE,
                    BOOKMARK_FOLDERS_UNAVAILABLE,
                    BROADCAST_NOT_FOUND,
                    CHECKOUT_UNAVAILABLE,
                    CONNECTION_CHALLENGE_EXPIRED,
                    CONNECTION_CHALLENGE_INACTIVE,
                    CONTRIBUTOR_NOT_FOUND,
                    COVERAGE_CURSOR_GONE,
                    COVERAGE_CURSOR_UNAVAILABLE,
                    CURSOR_ACCOUNT_UNAVAILABLE,
                    DRAFT_NOT_FOUND,
                    DRAW_TOO_LARGE,
                    EXPIRED,
                    FAVORITERS_UNAVAILABLE,
                    FORBIDDEN,
                    GUEST_WALLET_UNAVAILABLE,
                    GUEST_WALLETS_DISABLED,
                    GUEST_WALLETS_UNAVAILABLE,
                    IDEMPOTENCY_CONFLICT,
                    IDEMPOTENCY_IN_PROGRESS,
                    IDEMPOTENCY_KEY_CONFLICT,
                    INVALID_BROADCAST_ID,
                    INVALID_COMMUNITY_ID,
                    INVALID_COMMUNITY_TOPIC,
                    INVALID_COMPLETE_REPLIES_REQUEST,
                    INVALID_CONTRIBUTOR_ALIAS,
                    INVALID_COVERAGE_CURSOR,
                    INVALID_COVERAGE_REQUEST,
                    INVALID_CURSOR,
                    INVALID_IDEMPOTENCY_KEY,
                    INVALID_JOB_FILTER,
                    INVALID_JOB_ID,
                    INVALID_LIST_ID,
                    INVALID_NEWS_ID,
                    INVALID_OUTPUT_OPTIONS,
                    INVALID_PAYMENT_AMOUNT,
                    INVALID_RANGE,
                    INVALID_REPLY_OPTIONS,
                    INVALID_SPACE_ID,
                    LIKES_UNAVAILABLE,
                    LIST_NOT_FOUND,
                    LOGIN_RATE_LIMITED,
                    LOGIN_SERVICE_UNAVAILABLE,
                    MISSING_IDEMPOTENCY_KEY,
                    MISSING_IDS,
                    MISSING_URL,
                    NEWS_NOT_FOUND,
                    NO_CACHED_STYLE,
                    PAGINATION_STALLED,
                    PASSKEY_REQUIRED,
                    RATE_LIMITED,
                    READ_REQUEST_TIMEOUT,
                    REPLAY_UNAVAILABLE,
                    REPLIES_INCOMPLETE,
                    RETWEETERS_INCOMPLETE,
                    SEARCH_UNAVAILABLE,
                    SPACE_CANCELED,
                    SPACE_NOT_ENDED,
                    SUPPORT_MEDIA_RATE_LIMIT,
                    SUPPORT_REQUEST_RATE_LIMIT,
                    TELEGRAM_UNAVAILABLE,
                    TOO_MANY_STREAMS,
                    TOPUP_IN_PROGRESS,
                    UNKNOWN_FIELD,
                    UNSUPPORTED_MEDIA_COMBINATION,
                    UNSUPPORTED_MEDIA_TYPE,
                    WEBHOOK_INACTIVE,
                    WINDOW_UNREAD,
                    WRITE_TRACKING_UNAVAILABLE,
                    X_WRITE_UNCONFIRMED,
                    X_ACCOUNT_FEATURE_REQUIRED,
                    X_ACCOUNT_PROTECTED,
                    X_ACCOUNT_SUSPENDED,
                    X_API_RATE_LIMITED,
                    X_API_UNAVAILABLE,
                    X_API_UNAUTHORIZED,
                    X_AUTH_FAILURE,
                    X_AUTOMATION_REFUSED,
                    X_COMMUNITY_CREATION_CLOSED,
                    X_COMMUNITY_NOT_JOINED,
                    X_COMMUNITY_NOT_SELECTABLE,
                    X_COMMUNITY_POST_PUBLIC,
                    X_COMMUNITY_POST_REMOVED,
                    X_CONTENT_TOO_LONG,
                    X_DAILY_LIMIT,
                    X_DM_ENCRYPTION_REQUIRED,
                    X_DM_NOT_ALLOWED,
                    X_DM_NOT_DELETED,
                    X_DM_NOT_SENT,
                    X_DM_PASSCODE_REQUIRED,
                    X_DUPLICATE_ACTION,
                    X_LOGIN_AUTH_FAILED,
                    X_LOGIN_CHALLENGE,
                    X_LOGIN_DENIED,
                    X_LOGIN_FAILED,
                    X_LOGIN_RATE_LIMITED,
                    X_LOGIN_SERVICE_UNAVAILABLE,
                    X_LOGIN_SUSPENDED,
                    X_IMAGE_INVALID,
                    X_MEDIA_REJECTED,
                    X_NO_FREE_CONNECTION,
                    X_POST_NOT_SENT,
                    X_RATE_LIMITED,
                    X_REJECTED,
                    X_REPLY_NOT_ALLOWED,
                    X_REPLY_TARGET_UNAVAILABLE,
                    X_TARGET_NOT_FOUND,
                    X_TRANSIENT_ERROR,
                    X_USER_LOOKUP_FAILED,
                    X_VIDEO_TOO_LARGE,
                    X_VIDEO_TOO_LONG,
                    X_WRITE_AMBIGUOUS,
                    X_WRITE_FAILED,
                    /**
                     * An enum member indicating that [Code] was instantiated with an unknown value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 */
                fun value(): Value =
                    when (this) {
                        INTERNAL_ERROR -> Value.INTERNAL_ERROR
                        ACCOUNT_ALREADY_CONNECTED -> Value.ACCOUNT_ALREADY_CONNECTED
                        X_ACCOUNT_CONNECT_PERMISSION_REQUIRED ->
                            Value.X_ACCOUNT_CONNECT_PERMISSION_REQUIRED
                        X_ACCOUNT_MISMATCH -> Value.X_ACCOUNT_MISMATCH
                        ACCOUNT_NEEDS_REAUTH -> Value.ACCOUNT_NEEDS_REAUTH
                        ACCOUNT_NOT_FOUND -> Value.ACCOUNT_NOT_FOUND
                        ACCOUNT_REQUIRED -> Value.ACCOUNT_REQUIRED
                        ACCOUNT_RESTRICTED -> Value.ACCOUNT_RESTRICTED
                        API_KEY_EXPIRED -> Value.API_KEY_EXPIRED
                        API_KEY_LIMIT_REACHED -> Value.API_KEY_LIMIT_REACHED
                        API_KEY_PAUSED -> Value.API_KEY_PAUSED
                        API_KEY_BUDGET_REACHED -> Value.API_KEY_BUDGET_REACHED
                        API_KEY_REVOKED -> Value.API_KEY_REVOKED
                        IP_NOT_ALLOWED -> Value.IP_NOT_ALLOWED
                        ARTICLE_NOT_FOUND -> Value.ARTICLE_NOT_FOUND
                        CLOSED -> Value.CLOSED
                        DM_NOT_PERMITTED -> Value.DM_NOT_PERMITTED
                        INVALID_FORMAT -> Value.INVALID_FORMAT
                        INVALID_ID -> Value.INVALID_ID
                        INVALID_INPUT -> Value.INVALID_INPUT
                        INVALID_MEDIA_URL -> Value.INVALID_MEDIA_URL
                        INVALID_MESSAGE_ID -> Value.INVALID_MESSAGE_ID
                        INVALID_PARAMS -> Value.INVALID_PARAMS
                        INVALID_TOOL_TYPE -> Value.INVALID_TOOL_TYPE
                        INVALID_TWEET_ID -> Value.INVALID_TWEET_ID
                        INVALID_TWEET_URL -> Value.INVALID_TWEET_URL
                        INVALID_USER_ID -> Value.INVALID_USER_ID
                        INVALID_USER_IDS -> Value.INVALID_USER_IDS
                        INVALID_USERNAME -> Value.INVALID_USERNAME
                        INVALID_JSON -> Value.INVALID_JSON
                        INVALID_LANGUAGE -> Value.INVALID_LANGUAGE
                        INVALID_LEAGUE -> Value.INVALID_LEAGUE
                        INVALID_GAME_ID -> Value.INVALID_GAME_ID
                        UNSUPPORTED_LEAGUE -> Value.UNSUPPORTED_LEAGUE
                        GAME_NOT_FOUND -> Value.GAME_NOT_FOUND
                        X_USERNAME_TAKEN -> Value.X_USERNAME_TAKEN
                        UNSUPPORTED_CURSOR_PARAMETER -> Value.UNSUPPORTED_CURSOR_PARAMETER
                        INSUFFICIENT_CREDITS -> Value.INSUFFICIENT_CREDITS
                        INSUFFICIENT_SCOPE -> Value.INSUFFICIENT_SCOPE
                        JOB_NOT_FOUND -> Value.JOB_NOT_FOUND
                        LOGIN_COOLDOWN -> Value.LOGIN_COOLDOWN
                        LOGIN_FAILED -> Value.LOGIN_FAILED
                        MEDIA_DOWNLOAD_FAILED -> Value.MEDIA_DOWNLOAD_FAILED
                        MEDIA_NOT_UPLOADED -> Value.MEDIA_NOT_UPLOADED
                        MEDIA_TOO_LARGE -> Value.MEDIA_TOO_LARGE
                        MEDIA_UNAVAILABLE -> Value.MEDIA_UNAVAILABLE
                        MISSING_PARAMS -> Value.MISSING_PARAMS
                        MISSING_QUERY -> Value.MISSING_QUERY
                        MONITOR_ALREADY_EXISTS -> Value.MONITOR_ALREADY_EXISTS
                        MONITOR_PROFILE_UNAVAILABLE -> Value.MONITOR_PROFILE_UNAVAILABLE
                        NO_MEDIA -> Value.NO_MEDIA
                        NO_CREDITS -> Value.NO_CREDITS
                        NO_SUBSCRIPTION -> Value.NO_SUBSCRIPTION
                        EXTRACTION_TERMINAL -> Value.EXTRACTION_TERMINAL
                        NOT_FOUND -> Value.NOT_FOUND
                        PAYMENT_FAILED -> Value.PAYMENT_FAILED
                        POST_UNAVAILABLE -> Value.POST_UNAVAILABLE
                        PRICE_CHANGED -> Value.PRICE_CHANGED
                        RATE_LIMIT_EXCEEDED -> Value.RATE_LIMIT_EXCEEDED
                        SERVICE_UNAVAILABLE -> Value.SERVICE_UNAVAILABLE
                        SESSION_REQUIRED -> Value.SESSION_REQUIRED
                        STYLE_NOT_FOUND -> Value.STYLE_NOT_FOUND
                        SUBSCRIPTION_INACTIVE -> Value.SUBSCRIPTION_INACTIVE
                        TWEET_NOT_FOUND -> Value.TWEET_NOT_FOUND
                        UNAUTHENTICATED -> Value.UNAUTHENTICATED
                        UNSUPPORTED_FIELD -> Value.UNSUPPORTED_FIELD
                        USER_NOT_FOUND -> Value.USER_NOT_FOUND
                        BODY_TOO_LARGE -> Value.BODY_TOO_LARGE
                        BOOKMARK_FOLDERS_UNAVAILABLE -> Value.BOOKMARK_FOLDERS_UNAVAILABLE
                        BROADCAST_NOT_FOUND -> Value.BROADCAST_NOT_FOUND
                        CHECKOUT_UNAVAILABLE -> Value.CHECKOUT_UNAVAILABLE
                        CONNECTION_CHALLENGE_EXPIRED -> Value.CONNECTION_CHALLENGE_EXPIRED
                        CONNECTION_CHALLENGE_INACTIVE -> Value.CONNECTION_CHALLENGE_INACTIVE
                        CONTRIBUTOR_NOT_FOUND -> Value.CONTRIBUTOR_NOT_FOUND
                        COVERAGE_CURSOR_GONE -> Value.COVERAGE_CURSOR_GONE
                        COVERAGE_CURSOR_UNAVAILABLE -> Value.COVERAGE_CURSOR_UNAVAILABLE
                        CURSOR_ACCOUNT_UNAVAILABLE -> Value.CURSOR_ACCOUNT_UNAVAILABLE
                        DRAFT_NOT_FOUND -> Value.DRAFT_NOT_FOUND
                        DRAW_TOO_LARGE -> Value.DRAW_TOO_LARGE
                        EXPIRED -> Value.EXPIRED
                        FAVORITERS_UNAVAILABLE -> Value.FAVORITERS_UNAVAILABLE
                        FORBIDDEN -> Value.FORBIDDEN
                        GUEST_WALLET_UNAVAILABLE -> Value.GUEST_WALLET_UNAVAILABLE
                        GUEST_WALLETS_DISABLED -> Value.GUEST_WALLETS_DISABLED
                        GUEST_WALLETS_UNAVAILABLE -> Value.GUEST_WALLETS_UNAVAILABLE
                        IDEMPOTENCY_CONFLICT -> Value.IDEMPOTENCY_CONFLICT
                        IDEMPOTENCY_IN_PROGRESS -> Value.IDEMPOTENCY_IN_PROGRESS
                        IDEMPOTENCY_KEY_CONFLICT -> Value.IDEMPOTENCY_KEY_CONFLICT
                        INVALID_BROADCAST_ID -> Value.INVALID_BROADCAST_ID
                        INVALID_COMMUNITY_ID -> Value.INVALID_COMMUNITY_ID
                        INVALID_COMMUNITY_TOPIC -> Value.INVALID_COMMUNITY_TOPIC
                        INVALID_COMPLETE_REPLIES_REQUEST -> Value.INVALID_COMPLETE_REPLIES_REQUEST
                        INVALID_CONTRIBUTOR_ALIAS -> Value.INVALID_CONTRIBUTOR_ALIAS
                        INVALID_COVERAGE_CURSOR -> Value.INVALID_COVERAGE_CURSOR
                        INVALID_COVERAGE_REQUEST -> Value.INVALID_COVERAGE_REQUEST
                        INVALID_CURSOR -> Value.INVALID_CURSOR
                        INVALID_IDEMPOTENCY_KEY -> Value.INVALID_IDEMPOTENCY_KEY
                        INVALID_JOB_FILTER -> Value.INVALID_JOB_FILTER
                        INVALID_JOB_ID -> Value.INVALID_JOB_ID
                        INVALID_LIST_ID -> Value.INVALID_LIST_ID
                        INVALID_NEWS_ID -> Value.INVALID_NEWS_ID
                        INVALID_OUTPUT_OPTIONS -> Value.INVALID_OUTPUT_OPTIONS
                        INVALID_PAYMENT_AMOUNT -> Value.INVALID_PAYMENT_AMOUNT
                        INVALID_RANGE -> Value.INVALID_RANGE
                        INVALID_REPLY_OPTIONS -> Value.INVALID_REPLY_OPTIONS
                        INVALID_SPACE_ID -> Value.INVALID_SPACE_ID
                        LIKES_UNAVAILABLE -> Value.LIKES_UNAVAILABLE
                        LIST_NOT_FOUND -> Value.LIST_NOT_FOUND
                        LOGIN_RATE_LIMITED -> Value.LOGIN_RATE_LIMITED
                        LOGIN_SERVICE_UNAVAILABLE -> Value.LOGIN_SERVICE_UNAVAILABLE
                        MISSING_IDEMPOTENCY_KEY -> Value.MISSING_IDEMPOTENCY_KEY
                        MISSING_IDS -> Value.MISSING_IDS
                        MISSING_URL -> Value.MISSING_URL
                        NEWS_NOT_FOUND -> Value.NEWS_NOT_FOUND
                        NO_CACHED_STYLE -> Value.NO_CACHED_STYLE
                        PAGINATION_STALLED -> Value.PAGINATION_STALLED
                        PASSKEY_REQUIRED -> Value.PASSKEY_REQUIRED
                        RATE_LIMITED -> Value.RATE_LIMITED
                        READ_REQUEST_TIMEOUT -> Value.READ_REQUEST_TIMEOUT
                        REPLAY_UNAVAILABLE -> Value.REPLAY_UNAVAILABLE
                        REPLIES_INCOMPLETE -> Value.REPLIES_INCOMPLETE
                        RETWEETERS_INCOMPLETE -> Value.RETWEETERS_INCOMPLETE
                        SEARCH_UNAVAILABLE -> Value.SEARCH_UNAVAILABLE
                        SPACE_CANCELED -> Value.SPACE_CANCELED
                        SPACE_NOT_ENDED -> Value.SPACE_NOT_ENDED
                        SUPPORT_MEDIA_RATE_LIMIT -> Value.SUPPORT_MEDIA_RATE_LIMIT
                        SUPPORT_REQUEST_RATE_LIMIT -> Value.SUPPORT_REQUEST_RATE_LIMIT
                        TELEGRAM_UNAVAILABLE -> Value.TELEGRAM_UNAVAILABLE
                        TOO_MANY_STREAMS -> Value.TOO_MANY_STREAMS
                        TOPUP_IN_PROGRESS -> Value.TOPUP_IN_PROGRESS
                        UNKNOWN_FIELD -> Value.UNKNOWN_FIELD
                        UNSUPPORTED_MEDIA_COMBINATION -> Value.UNSUPPORTED_MEDIA_COMBINATION
                        UNSUPPORTED_MEDIA_TYPE -> Value.UNSUPPORTED_MEDIA_TYPE
                        WEBHOOK_INACTIVE -> Value.WEBHOOK_INACTIVE
                        WINDOW_UNREAD -> Value.WINDOW_UNREAD
                        WRITE_TRACKING_UNAVAILABLE -> Value.WRITE_TRACKING_UNAVAILABLE
                        X_WRITE_UNCONFIRMED -> Value.X_WRITE_UNCONFIRMED
                        X_ACCOUNT_FEATURE_REQUIRED -> Value.X_ACCOUNT_FEATURE_REQUIRED
                        X_ACCOUNT_PROTECTED -> Value.X_ACCOUNT_PROTECTED
                        X_ACCOUNT_SUSPENDED -> Value.X_ACCOUNT_SUSPENDED
                        X_API_RATE_LIMITED -> Value.X_API_RATE_LIMITED
                        X_API_UNAVAILABLE -> Value.X_API_UNAVAILABLE
                        X_API_UNAUTHORIZED -> Value.X_API_UNAUTHORIZED
                        X_AUTH_FAILURE -> Value.X_AUTH_FAILURE
                        X_AUTOMATION_REFUSED -> Value.X_AUTOMATION_REFUSED
                        X_COMMUNITY_CREATION_CLOSED -> Value.X_COMMUNITY_CREATION_CLOSED
                        X_COMMUNITY_NOT_JOINED -> Value.X_COMMUNITY_NOT_JOINED
                        X_COMMUNITY_NOT_SELECTABLE -> Value.X_COMMUNITY_NOT_SELECTABLE
                        X_COMMUNITY_POST_PUBLIC -> Value.X_COMMUNITY_POST_PUBLIC
                        X_COMMUNITY_POST_REMOVED -> Value.X_COMMUNITY_POST_REMOVED
                        X_CONTENT_TOO_LONG -> Value.X_CONTENT_TOO_LONG
                        X_DAILY_LIMIT -> Value.X_DAILY_LIMIT
                        X_DM_ENCRYPTION_REQUIRED -> Value.X_DM_ENCRYPTION_REQUIRED
                        X_DM_NOT_ALLOWED -> Value.X_DM_NOT_ALLOWED
                        X_DM_NOT_DELETED -> Value.X_DM_NOT_DELETED
                        X_DM_NOT_SENT -> Value.X_DM_NOT_SENT
                        X_DM_PASSCODE_REQUIRED -> Value.X_DM_PASSCODE_REQUIRED
                        X_DUPLICATE_ACTION -> Value.X_DUPLICATE_ACTION
                        X_LOGIN_AUTH_FAILED -> Value.X_LOGIN_AUTH_FAILED
                        X_LOGIN_CHALLENGE -> Value.X_LOGIN_CHALLENGE
                        X_LOGIN_DENIED -> Value.X_LOGIN_DENIED
                        X_LOGIN_FAILED -> Value.X_LOGIN_FAILED
                        X_LOGIN_RATE_LIMITED -> Value.X_LOGIN_RATE_LIMITED
                        X_LOGIN_SERVICE_UNAVAILABLE -> Value.X_LOGIN_SERVICE_UNAVAILABLE
                        X_LOGIN_SUSPENDED -> Value.X_LOGIN_SUSPENDED
                        X_IMAGE_INVALID -> Value.X_IMAGE_INVALID
                        X_MEDIA_REJECTED -> Value.X_MEDIA_REJECTED
                        X_NO_FREE_CONNECTION -> Value.X_NO_FREE_CONNECTION
                        X_POST_NOT_SENT -> Value.X_POST_NOT_SENT
                        X_RATE_LIMITED -> Value.X_RATE_LIMITED
                        X_REJECTED -> Value.X_REJECTED
                        X_REPLY_NOT_ALLOWED -> Value.X_REPLY_NOT_ALLOWED
                        X_REPLY_TARGET_UNAVAILABLE -> Value.X_REPLY_TARGET_UNAVAILABLE
                        X_TARGET_NOT_FOUND -> Value.X_TARGET_NOT_FOUND
                        X_TRANSIENT_ERROR -> Value.X_TRANSIENT_ERROR
                        X_USER_LOOKUP_FAILED -> Value.X_USER_LOOKUP_FAILED
                        X_VIDEO_TOO_LARGE -> Value.X_VIDEO_TOO_LARGE
                        X_VIDEO_TOO_LONG -> Value.X_VIDEO_TOO_LONG
                        X_WRITE_AMBIGUOUS -> Value.X_WRITE_AMBIGUOUS
                        X_WRITE_FAILED -> Value.X_WRITE_FAILED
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
                        INTERNAL_ERROR -> Known.INTERNAL_ERROR
                        ACCOUNT_ALREADY_CONNECTED -> Known.ACCOUNT_ALREADY_CONNECTED
                        X_ACCOUNT_CONNECT_PERMISSION_REQUIRED ->
                            Known.X_ACCOUNT_CONNECT_PERMISSION_REQUIRED
                        X_ACCOUNT_MISMATCH -> Known.X_ACCOUNT_MISMATCH
                        ACCOUNT_NEEDS_REAUTH -> Known.ACCOUNT_NEEDS_REAUTH
                        ACCOUNT_NOT_FOUND -> Known.ACCOUNT_NOT_FOUND
                        ACCOUNT_REQUIRED -> Known.ACCOUNT_REQUIRED
                        ACCOUNT_RESTRICTED -> Known.ACCOUNT_RESTRICTED
                        API_KEY_EXPIRED -> Known.API_KEY_EXPIRED
                        API_KEY_LIMIT_REACHED -> Known.API_KEY_LIMIT_REACHED
                        API_KEY_PAUSED -> Known.API_KEY_PAUSED
                        API_KEY_BUDGET_REACHED -> Known.API_KEY_BUDGET_REACHED
                        API_KEY_REVOKED -> Known.API_KEY_REVOKED
                        IP_NOT_ALLOWED -> Known.IP_NOT_ALLOWED
                        ARTICLE_NOT_FOUND -> Known.ARTICLE_NOT_FOUND
                        CLOSED -> Known.CLOSED
                        DM_NOT_PERMITTED -> Known.DM_NOT_PERMITTED
                        INVALID_FORMAT -> Known.INVALID_FORMAT
                        INVALID_ID -> Known.INVALID_ID
                        INVALID_INPUT -> Known.INVALID_INPUT
                        INVALID_MEDIA_URL -> Known.INVALID_MEDIA_URL
                        INVALID_MESSAGE_ID -> Known.INVALID_MESSAGE_ID
                        INVALID_PARAMS -> Known.INVALID_PARAMS
                        INVALID_TOOL_TYPE -> Known.INVALID_TOOL_TYPE
                        INVALID_TWEET_ID -> Known.INVALID_TWEET_ID
                        INVALID_TWEET_URL -> Known.INVALID_TWEET_URL
                        INVALID_USER_ID -> Known.INVALID_USER_ID
                        INVALID_USER_IDS -> Known.INVALID_USER_IDS
                        INVALID_USERNAME -> Known.INVALID_USERNAME
                        INVALID_JSON -> Known.INVALID_JSON
                        INVALID_LANGUAGE -> Known.INVALID_LANGUAGE
                        INVALID_LEAGUE -> Known.INVALID_LEAGUE
                        INVALID_GAME_ID -> Known.INVALID_GAME_ID
                        UNSUPPORTED_LEAGUE -> Known.UNSUPPORTED_LEAGUE
                        GAME_NOT_FOUND -> Known.GAME_NOT_FOUND
                        X_USERNAME_TAKEN -> Known.X_USERNAME_TAKEN
                        UNSUPPORTED_CURSOR_PARAMETER -> Known.UNSUPPORTED_CURSOR_PARAMETER
                        INSUFFICIENT_CREDITS -> Known.INSUFFICIENT_CREDITS
                        INSUFFICIENT_SCOPE -> Known.INSUFFICIENT_SCOPE
                        JOB_NOT_FOUND -> Known.JOB_NOT_FOUND
                        LOGIN_COOLDOWN -> Known.LOGIN_COOLDOWN
                        LOGIN_FAILED -> Known.LOGIN_FAILED
                        MEDIA_DOWNLOAD_FAILED -> Known.MEDIA_DOWNLOAD_FAILED
                        MEDIA_NOT_UPLOADED -> Known.MEDIA_NOT_UPLOADED
                        MEDIA_TOO_LARGE -> Known.MEDIA_TOO_LARGE
                        MEDIA_UNAVAILABLE -> Known.MEDIA_UNAVAILABLE
                        MISSING_PARAMS -> Known.MISSING_PARAMS
                        MISSING_QUERY -> Known.MISSING_QUERY
                        MONITOR_ALREADY_EXISTS -> Known.MONITOR_ALREADY_EXISTS
                        MONITOR_PROFILE_UNAVAILABLE -> Known.MONITOR_PROFILE_UNAVAILABLE
                        NO_MEDIA -> Known.NO_MEDIA
                        NO_CREDITS -> Known.NO_CREDITS
                        NO_SUBSCRIPTION -> Known.NO_SUBSCRIPTION
                        EXTRACTION_TERMINAL -> Known.EXTRACTION_TERMINAL
                        NOT_FOUND -> Known.NOT_FOUND
                        PAYMENT_FAILED -> Known.PAYMENT_FAILED
                        POST_UNAVAILABLE -> Known.POST_UNAVAILABLE
                        PRICE_CHANGED -> Known.PRICE_CHANGED
                        RATE_LIMIT_EXCEEDED -> Known.RATE_LIMIT_EXCEEDED
                        SERVICE_UNAVAILABLE -> Known.SERVICE_UNAVAILABLE
                        SESSION_REQUIRED -> Known.SESSION_REQUIRED
                        STYLE_NOT_FOUND -> Known.STYLE_NOT_FOUND
                        SUBSCRIPTION_INACTIVE -> Known.SUBSCRIPTION_INACTIVE
                        TWEET_NOT_FOUND -> Known.TWEET_NOT_FOUND
                        UNAUTHENTICATED -> Known.UNAUTHENTICATED
                        UNSUPPORTED_FIELD -> Known.UNSUPPORTED_FIELD
                        USER_NOT_FOUND -> Known.USER_NOT_FOUND
                        BODY_TOO_LARGE -> Known.BODY_TOO_LARGE
                        BOOKMARK_FOLDERS_UNAVAILABLE -> Known.BOOKMARK_FOLDERS_UNAVAILABLE
                        BROADCAST_NOT_FOUND -> Known.BROADCAST_NOT_FOUND
                        CHECKOUT_UNAVAILABLE -> Known.CHECKOUT_UNAVAILABLE
                        CONNECTION_CHALLENGE_EXPIRED -> Known.CONNECTION_CHALLENGE_EXPIRED
                        CONNECTION_CHALLENGE_INACTIVE -> Known.CONNECTION_CHALLENGE_INACTIVE
                        CONTRIBUTOR_NOT_FOUND -> Known.CONTRIBUTOR_NOT_FOUND
                        COVERAGE_CURSOR_GONE -> Known.COVERAGE_CURSOR_GONE
                        COVERAGE_CURSOR_UNAVAILABLE -> Known.COVERAGE_CURSOR_UNAVAILABLE
                        CURSOR_ACCOUNT_UNAVAILABLE -> Known.CURSOR_ACCOUNT_UNAVAILABLE
                        DRAFT_NOT_FOUND -> Known.DRAFT_NOT_FOUND
                        DRAW_TOO_LARGE -> Known.DRAW_TOO_LARGE
                        EXPIRED -> Known.EXPIRED
                        FAVORITERS_UNAVAILABLE -> Known.FAVORITERS_UNAVAILABLE
                        FORBIDDEN -> Known.FORBIDDEN
                        GUEST_WALLET_UNAVAILABLE -> Known.GUEST_WALLET_UNAVAILABLE
                        GUEST_WALLETS_DISABLED -> Known.GUEST_WALLETS_DISABLED
                        GUEST_WALLETS_UNAVAILABLE -> Known.GUEST_WALLETS_UNAVAILABLE
                        IDEMPOTENCY_CONFLICT -> Known.IDEMPOTENCY_CONFLICT
                        IDEMPOTENCY_IN_PROGRESS -> Known.IDEMPOTENCY_IN_PROGRESS
                        IDEMPOTENCY_KEY_CONFLICT -> Known.IDEMPOTENCY_KEY_CONFLICT
                        INVALID_BROADCAST_ID -> Known.INVALID_BROADCAST_ID
                        INVALID_COMMUNITY_ID -> Known.INVALID_COMMUNITY_ID
                        INVALID_COMMUNITY_TOPIC -> Known.INVALID_COMMUNITY_TOPIC
                        INVALID_COMPLETE_REPLIES_REQUEST -> Known.INVALID_COMPLETE_REPLIES_REQUEST
                        INVALID_CONTRIBUTOR_ALIAS -> Known.INVALID_CONTRIBUTOR_ALIAS
                        INVALID_COVERAGE_CURSOR -> Known.INVALID_COVERAGE_CURSOR
                        INVALID_COVERAGE_REQUEST -> Known.INVALID_COVERAGE_REQUEST
                        INVALID_CURSOR -> Known.INVALID_CURSOR
                        INVALID_IDEMPOTENCY_KEY -> Known.INVALID_IDEMPOTENCY_KEY
                        INVALID_JOB_FILTER -> Known.INVALID_JOB_FILTER
                        INVALID_JOB_ID -> Known.INVALID_JOB_ID
                        INVALID_LIST_ID -> Known.INVALID_LIST_ID
                        INVALID_NEWS_ID -> Known.INVALID_NEWS_ID
                        INVALID_OUTPUT_OPTIONS -> Known.INVALID_OUTPUT_OPTIONS
                        INVALID_PAYMENT_AMOUNT -> Known.INVALID_PAYMENT_AMOUNT
                        INVALID_RANGE -> Known.INVALID_RANGE
                        INVALID_REPLY_OPTIONS -> Known.INVALID_REPLY_OPTIONS
                        INVALID_SPACE_ID -> Known.INVALID_SPACE_ID
                        LIKES_UNAVAILABLE -> Known.LIKES_UNAVAILABLE
                        LIST_NOT_FOUND -> Known.LIST_NOT_FOUND
                        LOGIN_RATE_LIMITED -> Known.LOGIN_RATE_LIMITED
                        LOGIN_SERVICE_UNAVAILABLE -> Known.LOGIN_SERVICE_UNAVAILABLE
                        MISSING_IDEMPOTENCY_KEY -> Known.MISSING_IDEMPOTENCY_KEY
                        MISSING_IDS -> Known.MISSING_IDS
                        MISSING_URL -> Known.MISSING_URL
                        NEWS_NOT_FOUND -> Known.NEWS_NOT_FOUND
                        NO_CACHED_STYLE -> Known.NO_CACHED_STYLE
                        PAGINATION_STALLED -> Known.PAGINATION_STALLED
                        PASSKEY_REQUIRED -> Known.PASSKEY_REQUIRED
                        RATE_LIMITED -> Known.RATE_LIMITED
                        READ_REQUEST_TIMEOUT -> Known.READ_REQUEST_TIMEOUT
                        REPLAY_UNAVAILABLE -> Known.REPLAY_UNAVAILABLE
                        REPLIES_INCOMPLETE -> Known.REPLIES_INCOMPLETE
                        RETWEETERS_INCOMPLETE -> Known.RETWEETERS_INCOMPLETE
                        SEARCH_UNAVAILABLE -> Known.SEARCH_UNAVAILABLE
                        SPACE_CANCELED -> Known.SPACE_CANCELED
                        SPACE_NOT_ENDED -> Known.SPACE_NOT_ENDED
                        SUPPORT_MEDIA_RATE_LIMIT -> Known.SUPPORT_MEDIA_RATE_LIMIT
                        SUPPORT_REQUEST_RATE_LIMIT -> Known.SUPPORT_REQUEST_RATE_LIMIT
                        TELEGRAM_UNAVAILABLE -> Known.TELEGRAM_UNAVAILABLE
                        TOO_MANY_STREAMS -> Known.TOO_MANY_STREAMS
                        TOPUP_IN_PROGRESS -> Known.TOPUP_IN_PROGRESS
                        UNKNOWN_FIELD -> Known.UNKNOWN_FIELD
                        UNSUPPORTED_MEDIA_COMBINATION -> Known.UNSUPPORTED_MEDIA_COMBINATION
                        UNSUPPORTED_MEDIA_TYPE -> Known.UNSUPPORTED_MEDIA_TYPE
                        WEBHOOK_INACTIVE -> Known.WEBHOOK_INACTIVE
                        WINDOW_UNREAD -> Known.WINDOW_UNREAD
                        WRITE_TRACKING_UNAVAILABLE -> Known.WRITE_TRACKING_UNAVAILABLE
                        X_WRITE_UNCONFIRMED -> Known.X_WRITE_UNCONFIRMED
                        X_ACCOUNT_FEATURE_REQUIRED -> Known.X_ACCOUNT_FEATURE_REQUIRED
                        X_ACCOUNT_PROTECTED -> Known.X_ACCOUNT_PROTECTED
                        X_ACCOUNT_SUSPENDED -> Known.X_ACCOUNT_SUSPENDED
                        X_API_RATE_LIMITED -> Known.X_API_RATE_LIMITED
                        X_API_UNAVAILABLE -> Known.X_API_UNAVAILABLE
                        X_API_UNAUTHORIZED -> Known.X_API_UNAUTHORIZED
                        X_AUTH_FAILURE -> Known.X_AUTH_FAILURE
                        X_AUTOMATION_REFUSED -> Known.X_AUTOMATION_REFUSED
                        X_COMMUNITY_CREATION_CLOSED -> Known.X_COMMUNITY_CREATION_CLOSED
                        X_COMMUNITY_NOT_JOINED -> Known.X_COMMUNITY_NOT_JOINED
                        X_COMMUNITY_NOT_SELECTABLE -> Known.X_COMMUNITY_NOT_SELECTABLE
                        X_COMMUNITY_POST_PUBLIC -> Known.X_COMMUNITY_POST_PUBLIC
                        X_COMMUNITY_POST_REMOVED -> Known.X_COMMUNITY_POST_REMOVED
                        X_CONTENT_TOO_LONG -> Known.X_CONTENT_TOO_LONG
                        X_DAILY_LIMIT -> Known.X_DAILY_LIMIT
                        X_DM_ENCRYPTION_REQUIRED -> Known.X_DM_ENCRYPTION_REQUIRED
                        X_DM_NOT_ALLOWED -> Known.X_DM_NOT_ALLOWED
                        X_DM_NOT_DELETED -> Known.X_DM_NOT_DELETED
                        X_DM_NOT_SENT -> Known.X_DM_NOT_SENT
                        X_DM_PASSCODE_REQUIRED -> Known.X_DM_PASSCODE_REQUIRED
                        X_DUPLICATE_ACTION -> Known.X_DUPLICATE_ACTION
                        X_LOGIN_AUTH_FAILED -> Known.X_LOGIN_AUTH_FAILED
                        X_LOGIN_CHALLENGE -> Known.X_LOGIN_CHALLENGE
                        X_LOGIN_DENIED -> Known.X_LOGIN_DENIED
                        X_LOGIN_FAILED -> Known.X_LOGIN_FAILED
                        X_LOGIN_RATE_LIMITED -> Known.X_LOGIN_RATE_LIMITED
                        X_LOGIN_SERVICE_UNAVAILABLE -> Known.X_LOGIN_SERVICE_UNAVAILABLE
                        X_LOGIN_SUSPENDED -> Known.X_LOGIN_SUSPENDED
                        X_IMAGE_INVALID -> Known.X_IMAGE_INVALID
                        X_MEDIA_REJECTED -> Known.X_MEDIA_REJECTED
                        X_NO_FREE_CONNECTION -> Known.X_NO_FREE_CONNECTION
                        X_POST_NOT_SENT -> Known.X_POST_NOT_SENT
                        X_RATE_LIMITED -> Known.X_RATE_LIMITED
                        X_REJECTED -> Known.X_REJECTED
                        X_REPLY_NOT_ALLOWED -> Known.X_REPLY_NOT_ALLOWED
                        X_REPLY_TARGET_UNAVAILABLE -> Known.X_REPLY_TARGET_UNAVAILABLE
                        X_TARGET_NOT_FOUND -> Known.X_TARGET_NOT_FOUND
                        X_TRANSIENT_ERROR -> Known.X_TRANSIENT_ERROR
                        X_USER_LOOKUP_FAILED -> Known.X_USER_LOOKUP_FAILED
                        X_VIDEO_TOO_LARGE -> Known.X_VIDEO_TOO_LARGE
                        X_VIDEO_TOO_LONG -> Known.X_VIDEO_TOO_LONG
                        X_WRITE_AMBIGUOUS -> Known.X_WRITE_AMBIGUOUS
                        X_WRITE_FAILED -> Known.X_WRITE_FAILED
                        else -> throw XTwitterScraperInvalidDataException("Unknown Code: $value")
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
                fun validate(): Code = apply {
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

                    return other is Code && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /** Returns this class instance's raw value. */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    val API_ERROR = of("api_error")

                    val AUTHENTICATION_ERROR = of("authentication_error")

                    val BILLING_ERROR = of("billing_error")

                    val DEPENDENCY_ERROR = of("dependency_error")

                    val INVALID_REQUEST_ERROR = of("invalid_request_error")

                    val PERMISSION_ERROR = of("permission_error")

                    val RATE_LIMIT_ERROR = of("rate_limit_error")

                    fun of(value: String) = Type(JsonField.of(value))
                }

                /** An enum containing [Type]'s known values. */
                enum class Known {
                    API_ERROR,
                    AUTHENTICATION_ERROR,
                    BILLING_ERROR,
                    DEPENDENCY_ERROR,
                    INVALID_REQUEST_ERROR,
                    PERMISSION_ERROR,
                    RATE_LIMIT_ERROR,
                }

                /**
                 * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Type] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    API_ERROR,
                    AUTHENTICATION_ERROR,
                    BILLING_ERROR,
                    DEPENDENCY_ERROR,
                    INVALID_REQUEST_ERROR,
                    PERMISSION_ERROR,
                    RATE_LIMIT_ERROR,
                    /**
                     * An enum member indicating that [Type] was instantiated with an unknown value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 */
                fun value(): Value =
                    when (this) {
                        API_ERROR -> Value.API_ERROR
                        AUTHENTICATION_ERROR -> Value.AUTHENTICATION_ERROR
                        BILLING_ERROR -> Value.BILLING_ERROR
                        DEPENDENCY_ERROR -> Value.DEPENDENCY_ERROR
                        INVALID_REQUEST_ERROR -> Value.INVALID_REQUEST_ERROR
                        PERMISSION_ERROR -> Value.PERMISSION_ERROR
                        RATE_LIMIT_ERROR -> Value.RATE_LIMIT_ERROR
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
                        API_ERROR -> Known.API_ERROR
                        AUTHENTICATION_ERROR -> Known.AUTHENTICATION_ERROR
                        BILLING_ERROR -> Known.BILLING_ERROR
                        DEPENDENCY_ERROR -> Known.DEPENDENCY_ERROR
                        INVALID_REQUEST_ERROR -> Known.INVALID_REQUEST_ERROR
                        PERMISSION_ERROR -> Known.PERMISSION_ERROR
                        RATE_LIMIT_ERROR -> Known.RATE_LIMIT_ERROR
                        else -> throw XTwitterScraperInvalidDataException("Unknown Type: $value")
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
                fun validate(): Type = apply {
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

                    return other is Type && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is StructuredError &&
                    code == other.code &&
                    message == other.message &&
                    type == other.type &&
                    reason == other.reason &&
                    nextStep == other.nextStep &&
                    retryAfter == other.retryAfter &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    code,
                    message,
                    type,
                    reason,
                    nextStep,
                    retryAfter,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "StructuredError{code=$code, message=$message, type=$type, reason=$reason, nextStep=$nextStep, retryAfter=$retryAfter, additionalProperties=$additionalProperties}"
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is Error &&
            error == other.error &&
            message == other.message &&
            reason == other.reason &&
            retryAfter == other.retryAfter &&
            retryAfterMs == other.retryAfterMs &&
            nextStep == other.nextStep &&
            parameter == other.parameter &&
            required == other.required &&
            requiredPermission == other.requiredPermission &&
            requiredScope == other.requiredScope &&
            allowedFields == other.allowedFields &&
            fieldErrors == other.fieldErrors &&
            skipped == other.skipped &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            error,
            message,
            reason,
            retryAfter,
            retryAfterMs,
            nextStep,
            parameter,
            required,
            requiredPermission,
            requiredScope,
            allowedFields,
            fieldErrors,
            skipped,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "Error{error=$error, message=$message, reason=$reason, retryAfter=$retryAfter, retryAfterMs=$retryAfterMs, nextStep=$nextStep, parameter=$parameter, required=$required, requiredPermission=$requiredPermission, requiredScope=$requiredScope, allowedFields=$allowedFields, fieldErrors=$fieldErrors, skipped=$skipped, additionalProperties=$additionalProperties}"
}
