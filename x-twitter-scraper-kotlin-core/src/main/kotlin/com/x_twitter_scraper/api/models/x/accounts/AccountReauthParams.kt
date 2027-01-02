// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.models.x.accounts

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.x_twitter_scraper.api.core.ExcludeMissing
import com.x_twitter_scraper.api.core.JsonField
import com.x_twitter_scraper.api.core.JsonMissing
import com.x_twitter_scraper.api.core.JsonValue
import com.x_twitter_scraper.api.core.Params
import com.x_twitter_scraper.api.core.checkRequired
import com.x_twitter_scraper.api.core.http.Headers
import com.x_twitter_scraper.api.core.http.QueryParams
import com.x_twitter_scraper.api.errors.XTwitterScraperInvalidDataException
import java.util.Collections
import java.util.Objects

/** Re-authenticate X account */
class AccountReauthParams
private constructor(
    private val id: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun id(): String? = id

    /**
     * Updated account password
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null.
     */
    fun password(): String = body.password()

    /**
     * Email for the X account (updates stored email)
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun email(): String? = body.email()

    /**
     * Replacement Authenticator App TOTP secret. Omit it to reuse the saved secret.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun totpSecret(): String? = body.totpSecret()

    /**
     * An ID you generate to read this reconnect's status, even if the response never reaches you.
     * Leave it out to get one in a pending response.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun connectionAttemptId(): String? = body.connectionAttemptId()

    /**
     * Confirm that you unlocked the account on x.com before reconnecting.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun manualUnlockConfirmed(): Boolean? = body.manualUnlockConfirmed()

    /**
     * Returns the raw JSON value of [password].
     *
     * Unlike [password], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _password(): JsonField<String> = body._password()

    /**
     * Returns the raw JSON value of [email].
     *
     * Unlike [email], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _email(): JsonField<String> = body._email()

    /**
     * Returns the raw JSON value of [totpSecret].
     *
     * Unlike [totpSecret], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _totpSecret(): JsonField<String> = body._totpSecret()

    /**
     * Returns the raw JSON value of [connectionAttemptId].
     *
     * Unlike [connectionAttemptId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _connectionAttemptId(): JsonField<String> = body._connectionAttemptId()

    /**
     * Returns the raw JSON value of [manualUnlockConfirmed].
     *
     * Unlike [manualUnlockConfirmed], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _manualUnlockConfirmed(): JsonField<Boolean> = body._manualUnlockConfirmed()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [AccountReauthParams].
         *
         * The following fields are required:
         * ```kotlin
         * .password()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [AccountReauthParams]. */
    class Builder internal constructor() {

        private var id: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        internal fun from(accountReauthParams: AccountReauthParams) = apply {
            id = accountReauthParams.id
            body = accountReauthParams.body.toBuilder()
            additionalHeaders = accountReauthParams.additionalHeaders.toBuilder()
            additionalQueryParams = accountReauthParams.additionalQueryParams.toBuilder()
        }

        fun id(id: String?) = apply { this.id = id }

        /** Sets the entire request body. */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** Updated account password */
        fun password(password: String) = apply { body.password(password) }

        /** Sets [Builder.password] to an arbitrary JSON value. */
        fun password(password: JsonField<String>) = apply { body.password(password) }

        /** Email for the X account (updates stored email) */
        fun email(email: String) = apply { body.email(email) }

        /** Sets [Builder.email] to an arbitrary JSON value. */
        fun email(email: JsonField<String>) = apply { body.email(email) }

        /** Replacement Authenticator App TOTP secret. Omit it to reuse the saved secret. */
        fun totpSecret(totpSecret: String) = apply { body.totpSecret(totpSecret) }

        /** Sets [Builder.totpSecret] to an arbitrary JSON value. */
        fun totpSecret(totpSecret: JsonField<String>) = apply { body.totpSecret(totpSecret) }

        /**
         * An ID you generate to read this reconnect's status, even if the response never reaches
         * you. Leave it out to get one in a pending response.
         */
        fun connectionAttemptId(connectionAttemptId: String) = apply {
            body.connectionAttemptId(connectionAttemptId)
        }

        /** Sets [Builder.connectionAttemptId] to an arbitrary JSON value. */
        fun connectionAttemptId(connectionAttemptId: JsonField<String>) = apply {
            body.connectionAttemptId(connectionAttemptId)
        }

        /** Confirm that you unlocked the account on x.com before reconnecting. */
        fun manualUnlockConfirmed(manualUnlockConfirmed: Boolean) = apply {
            body.manualUnlockConfirmed(manualUnlockConfirmed)
        }

        /** Sets [Builder.manualUnlockConfirmed] to an arbitrary JSON value. */
        fun manualUnlockConfirmed(manualUnlockConfirmed: JsonField<Boolean>) = apply {
            body.manualUnlockConfirmed(manualUnlockConfirmed)
        }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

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
         * Returns an immutable instance of [AccountReauthParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .password()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AccountReauthParams =
            AccountReauthParams(
                id,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> id ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val password: JsonField<String>,
        private val email: JsonField<String>,
        private val totpSecret: JsonField<String>,
        private val connectionAttemptId: JsonField<String>,
        private val manualUnlockConfirmed: JsonField<Boolean>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("password")
            @ExcludeMissing
            password: JsonField<String> = JsonMissing.of(),
            @JsonProperty("email") @ExcludeMissing email: JsonField<String> = JsonMissing.of(),
            @JsonProperty("totp_secret")
            @ExcludeMissing
            totpSecret: JsonField<String> = JsonMissing.of(),
            @JsonProperty("connection_attempt_id")
            @ExcludeMissing
            connectionAttemptId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("manual_unlock_confirmed")
            @ExcludeMissing
            manualUnlockConfirmed: JsonField<Boolean> = JsonMissing.of(),
        ) : this(
            password,
            email,
            totpSecret,
            connectionAttemptId,
            manualUnlockConfirmed,
            mutableMapOf(),
        )

        /**
         * Updated account password
         *
         * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type or
         *   is unexpectedly missing or null.
         */
        fun password(): String = password.getRequired("password")

        /**
         * Email for the X account (updates stored email)
         *
         * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
         */
        fun email(): String? = email.getNullable("email")

        /**
         * Replacement Authenticator App TOTP secret. Omit it to reuse the saved secret.
         *
         * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
         */
        fun totpSecret(): String? = totpSecret.getNullable("totp_secret")

        /**
         * An ID you generate to read this reconnect's status, even if the response never reaches
         * you. Leave it out to get one in a pending response.
         *
         * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
         */
        fun connectionAttemptId(): String? =
            connectionAttemptId.getNullable("connection_attempt_id")

        /**
         * Confirm that you unlocked the account on x.com before reconnecting.
         *
         * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
         */
        fun manualUnlockConfirmed(): Boolean? =
            manualUnlockConfirmed.getNullable("manual_unlock_confirmed")

        /**
         * Returns the raw JSON value of [password].
         *
         * Unlike [password], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("password") @ExcludeMissing fun _password(): JsonField<String> = password

        /**
         * Returns the raw JSON value of [email].
         *
         * Unlike [email], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("email") @ExcludeMissing fun _email(): JsonField<String> = email

        /**
         * Returns the raw JSON value of [totpSecret].
         *
         * Unlike [totpSecret], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("totp_secret")
        @ExcludeMissing
        fun _totpSecret(): JsonField<String> = totpSecret

        /**
         * Returns the raw JSON value of [connectionAttemptId].
         *
         * Unlike [connectionAttemptId], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("connection_attempt_id")
        @ExcludeMissing
        fun _connectionAttemptId(): JsonField<String> = connectionAttemptId

        /**
         * Returns the raw JSON value of [manualUnlockConfirmed].
         *
         * Unlike [manualUnlockConfirmed], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("manual_unlock_confirmed")
        @ExcludeMissing
        fun _manualUnlockConfirmed(): JsonField<Boolean> = manualUnlockConfirmed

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
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```kotlin
             * .password()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var password: JsonField<String>? = null
            private var email: JsonField<String> = JsonMissing.of()
            private var totpSecret: JsonField<String> = JsonMissing.of()
            private var connectionAttemptId: JsonField<String> = JsonMissing.of()
            private var manualUnlockConfirmed: JsonField<Boolean> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(body: Body) = apply {
                password = body.password
                email = body.email
                totpSecret = body.totpSecret
                connectionAttemptId = body.connectionAttemptId
                manualUnlockConfirmed = body.manualUnlockConfirmed
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** Updated account password */
            fun password(password: String) = password(JsonField.of(password))

            /** Sets [Builder.password] to an arbitrary JSON value. */
            fun password(password: JsonField<String>) = apply { this.password = password }

            /** Email for the X account (updates stored email) */
            fun email(email: String) = email(JsonField.of(email))

            /** Sets [Builder.email] to an arbitrary JSON value. */
            fun email(email: JsonField<String>) = apply { this.email = email }

            /** Replacement Authenticator App TOTP secret. Omit it to reuse the saved secret. */
            fun totpSecret(totpSecret: String) = totpSecret(JsonField.of(totpSecret))

            /** Sets [Builder.totpSecret] to an arbitrary JSON value. */
            fun totpSecret(totpSecret: JsonField<String>) = apply { this.totpSecret = totpSecret }

            /**
             * An ID you generate to read this reconnect's status, even if the response never
             * reaches you. Leave it out to get one in a pending response.
             */
            fun connectionAttemptId(connectionAttemptId: String) =
                connectionAttemptId(JsonField.of(connectionAttemptId))

            /** Sets [Builder.connectionAttemptId] to an arbitrary JSON value. */
            fun connectionAttemptId(connectionAttemptId: JsonField<String>) = apply {
                this.connectionAttemptId = connectionAttemptId
            }

            /** Confirm that you unlocked the account on x.com before reconnecting. */
            fun manualUnlockConfirmed(manualUnlockConfirmed: Boolean) =
                manualUnlockConfirmed(JsonField.of(manualUnlockConfirmed))

            /** Sets [Builder.manualUnlockConfirmed] to an arbitrary JSON value. */
            fun manualUnlockConfirmed(manualUnlockConfirmed: JsonField<Boolean>) = apply {
                this.manualUnlockConfirmed = manualUnlockConfirmed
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .password()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("password", password),
                    email,
                    totpSecret,
                    connectionAttemptId,
                    manualUnlockConfirmed,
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
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            password()
            email()
            totpSecret()
            connectionAttemptId()
            manualUnlockConfirmed()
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
            (if (password.asKnown() == null) 0 else 1) +
                (if (email.asKnown() == null) 0 else 1) +
                (if (totpSecret.asKnown() == null) 0 else 1) +
                (if (connectionAttemptId.asKnown() == null) 0 else 1) +
                (if (manualUnlockConfirmed.asKnown() == null) 0 else 1)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                password == other.password &&
                email == other.email &&
                totpSecret == other.totpSecret &&
                connectionAttemptId == other.connectionAttemptId &&
                manualUnlockConfirmed == other.manualUnlockConfirmed &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                password,
                email,
                totpSecret,
                connectionAttemptId,
                manualUnlockConfirmed,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{password=$password, email=$email, totpSecret=$totpSecret, connectionAttemptId=$connectionAttemptId, manualUnlockConfirmed=$manualUnlockConfirmed, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AccountReauthParams &&
            id == other.id &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(id, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "AccountReauthParams{id=$id, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
