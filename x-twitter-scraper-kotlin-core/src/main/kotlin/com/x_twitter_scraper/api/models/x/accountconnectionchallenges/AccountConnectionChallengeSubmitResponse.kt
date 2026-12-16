// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.models.x.accountconnectionchallenges

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.x_twitter_scraper.api.core.Enum
import com.x_twitter_scraper.api.core.ExcludeMissing
import com.x_twitter_scraper.api.core.JsonField
import com.x_twitter_scraper.api.core.JsonMissing
import com.x_twitter_scraper.api.core.JsonValue
import com.x_twitter_scraper.api.core.checkRequired
import com.x_twitter_scraper.api.errors.XTwitterScraperInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects

/** The connected account or another request for an email code. */
class AccountConnectionChallengeSubmitResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val health: JsonField<Health>,
    private val xUserId: JsonField<String>,
    private val xUsername: JsonField<String>,
    private val expiresAt: JsonField<OffsetDateTime>,
    private val message: JsonField<String>,
    private val object_: JsonField<String>,
    private val status: JsonValue,
    private val username: JsonField<String>,
    private val challengeId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("createdAt")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("health") @ExcludeMissing health: JsonField<Health> = JsonMissing.of(),
        @JsonProperty("xUserId") @ExcludeMissing xUserId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("xUsername") @ExcludeMissing xUsername: JsonField<String> = JsonMissing.of(),
        @JsonProperty("expiresAt")
        @ExcludeMissing
        expiresAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("message") @ExcludeMissing message: JsonField<String> = JsonMissing.of(),
        @JsonProperty("object") @ExcludeMissing object_: JsonField<String> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonValue = JsonMissing.of(),
        @JsonProperty("username") @ExcludeMissing username: JsonField<String> = JsonMissing.of(),
        @JsonProperty("challengeId")
        @ExcludeMissing
        challengeId: JsonField<String> = JsonMissing.of(),
    ) : this(
        id,
        createdAt,
        health,
        xUserId,
        xUsername,
        expiresAt,
        message,
        object_,
        status,
        username,
        challengeId,
        mutableMapOf(),
    )

    /**
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null.
     */
    fun id(): String = id.getRequired("id")

    /**
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null.
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("createdAt")

    /**
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null.
     */
    fun health(): Health = health.getRequired("health")

    /**
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null.
     */
    fun xUserId(): String = xUserId.getRequired("xUserId")

    /**
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null.
     */
    fun xUsername(): String = xUsername.getRequired("xUsername")

    /** @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type. */
    fun expiresAt(): OffsetDateTime? = expiresAt.getNullable("expiresAt")

    /** @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type. */
    fun message(): String? = message.getNullable("message")

    /** @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type. */
    fun object_(): String? = object_.getNullable("object")

    /** Returns `active` for a connected account or `requires_email_code` for another challenge. */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonValue = status

    /** @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type. */
    fun username(): String? = username.getNullable("username")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("createdAt")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [health].
     *
     * Unlike [health], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("health") @ExcludeMissing fun _health(): JsonField<Health> = health

    /**
     * Returns the raw JSON value of [xUserId].
     *
     * Unlike [xUserId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("xUserId") @ExcludeMissing fun _xUserId(): JsonField<String> = xUserId

    /**
     * Returns the raw JSON value of [xUsername].
     *
     * Unlike [xUsername], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("xUsername") @ExcludeMissing fun _xUsername(): JsonField<String> = xUsername

    /**
     * Returns the raw JSON value of [expiresAt].
     *
     * Unlike [expiresAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("expiresAt")
    @ExcludeMissing
    fun _expiresAt(): JsonField<OffsetDateTime> = expiresAt

    /**
     * Returns the raw JSON value of [message].
     *
     * Unlike [message], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("message") @ExcludeMissing fun _message(): JsonField<String> = message

    /**
     * Returns the raw JSON value of [object_].
     *
     * Unlike [object_], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("object") @ExcludeMissing fun _object_(): JsonField<String> = object_

    /**
     * Returns the raw JSON value of [username].
     *
     * Unlike [username], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("username") @ExcludeMissing fun _username(): JsonField<String> = username

    /** Use this ID to submit the email code. */
    fun challengeId(): String? = challengeId.getNullable("challengeId")

    @JsonProperty("challengeId") @ExcludeMissing fun _challengeId(): JsonField<String> = challengeId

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
         * [AccountConnectionChallengeSubmitResponse].
         *
         * Both responses require an ID. An active account also requires its creation time, health,
         * X user ID and username. For another email challenge, set the status to
         * `requires_email_code` and supply the challenge ID, expiry, message, object and username.
         */
        fun builder() = Builder()
    }

    /** A builder for [AccountConnectionChallengeSubmitResponse]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var health: JsonField<Health>? = null
        private var xUserId: JsonField<String>? = null
        private var xUsername: JsonField<String>? = null
        private var expiresAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var message: JsonField<String> = JsonMissing.of()
        private var object_: JsonField<String> = JsonMissing.of()
        private var status: JsonValue = JsonValue.from("active")
        private var username: JsonField<String> = JsonMissing.of()
        private var challengeId: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(
            accountConnectionChallengeSubmitResponse: AccountConnectionChallengeSubmitResponse
        ) = apply {
            id = accountConnectionChallengeSubmitResponse.id
            createdAt = accountConnectionChallengeSubmitResponse.createdAt
            health = accountConnectionChallengeSubmitResponse.health
            xUserId = accountConnectionChallengeSubmitResponse.xUserId
            xUsername = accountConnectionChallengeSubmitResponse.xUsername
            expiresAt = accountConnectionChallengeSubmitResponse.expiresAt
            message = accountConnectionChallengeSubmitResponse.message
            object_ = accountConnectionChallengeSubmitResponse.object_
            status = accountConnectionChallengeSubmitResponse.status
            username = accountConnectionChallengeSubmitResponse.username
            challengeId = accountConnectionChallengeSubmitResponse.challengeId
            additionalProperties =
                accountConnectionChallengeSubmitResponse.additionalProperties.toMutableMap()
        }

        fun id(id: String) = id(JsonField.of(id))

        /** Sets [Builder.id] to an arbitrary JSON value. */
        fun id(id: JsonField<String>) = apply { this.id = id }

        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /** Sets [Builder.createdAt] to an arbitrary JSON value. */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        fun health(health: Health) = health(JsonField.of(health))

        /** Sets [Builder.health] to an arbitrary JSON value. */
        fun health(health: JsonField<Health>) = apply { this.health = health }

        fun xUserId(xUserId: String) = xUserId(JsonField.of(xUserId))

        /** Sets [Builder.xUserId] to an arbitrary JSON value. */
        fun xUserId(xUserId: JsonField<String>) = apply { this.xUserId = xUserId }

        fun xUsername(xUsername: String) = xUsername(JsonField.of(xUsername))

        /** Sets [Builder.xUsername] to an arbitrary JSON value. */
        fun xUsername(xUsername: JsonField<String>) = apply { this.xUsername = xUsername }

        fun expiresAt(expiresAt: OffsetDateTime) = expiresAt(JsonField.of(expiresAt))

        /** Sets [Builder.expiresAt] to an arbitrary JSON value. */
        fun expiresAt(expiresAt: JsonField<OffsetDateTime>) = apply { this.expiresAt = expiresAt }

        fun message(message: String) = message(JsonField.of(message))

        /** Sets [Builder.message] to an arbitrary JSON value. */
        fun message(message: JsonField<String>) = apply { this.message = message }

        fun object_(object_: String) = object_(JsonField.of(object_))

        /** Sets [Builder.object_] to an arbitrary JSON value. */
        fun object_(object_: JsonField<String>) = apply { this.object_ = object_ }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * Defaults to the following:
         * ```kotlin
         * JsonValue.from("active")
         * ```
         */
        fun status(status: JsonValue) = apply { this.status = status }

        fun username(username: String) = username(JsonField.of(username))

        /** Sets [Builder.username] to an arbitrary JSON value. */
        fun username(username: JsonField<String>) = apply { this.username = username }

        fun challengeId(challengeId: String) = challengeId(JsonField.of(challengeId))

        fun challengeId(challengeId: JsonField<String>) = apply { this.challengeId = challengeId }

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

        private fun <T : Any> accountField(name: String, value: JsonField<T>?): JsonField<T> =
            if (status == JsonValue.from("requires_email_code")) value ?: JsonMissing.of()
            else checkRequired(name, value)

        /**
         * Returns an immutable instance of [AccountConnectionChallengeSubmitResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * Both responses require an ID. An active account also requires its creation time, health,
         * X user ID and username. For another email challenge, set the status to
         * `requires_email_code` and supply the challenge ID, expiry, message, object and username.
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AccountConnectionChallengeSubmitResponse =
            AccountConnectionChallengeSubmitResponse(
                checkRequired("id", id),
                accountField("createdAt", createdAt),
                accountField("health", health),
                accountField("xUserId", xUserId),
                accountField("xUsername", xUsername),
                expiresAt,
                message,
                object_,
                status,
                username,
                challengeId,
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
    fun validate(): AccountConnectionChallengeSubmitResponse = apply {
        if (validated) {
            return@apply
        }

        id()
        when (_status()) {
            JsonValue.from("active") -> {
                createdAt()
                health().validate()
                xUserId()
                xUsername()
            }
            JsonValue.from("requires_email_code") -> {
                challengeId.getRequired("challengeId")
                expiresAt.getRequired("expiresAt")
                message.getRequired("message")
                username.getRequired("username")
                if (object_() != "x_account_connection_challenge") {
                    throw XTwitterScraperInvalidDataException("Invalid challenge object")
                }
            }
            else -> throw XTwitterScraperInvalidDataException("Invalid connection status")
        }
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
        (if (challengeId.asKnown() == null) 0 else 1) +
            (if (id.asKnown() == null) 0 else 1) +
            (if (createdAt.asKnown() == null) 0 else 1) +
            (health.asKnown()?.validity() ?: 0) +
            (if (xUserId.asKnown() == null) 0 else 1) +
            (if (xUsername.asKnown() == null) 0 else 1) +
            (if (expiresAt.asKnown() == null) 0 else 1) +
            (if (message.asKnown() == null) 0 else 1) +
            (if (object_.asKnown() == null) 0 else 1) +
            status.let {
                if ((it == JsonValue.from("active") || it == JsonValue.from("requires_email_code")))
                    1
                else 0
            } +
            (if (username.asKnown() == null) 0 else 1)

    class Health @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /** Returns this class instance's raw value. */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            val HEALTHY = of("healthy")

            val LOCKED = of("locked")

            val NEEDS_REAUTH = of("needsReauth")

            val RECOVERING = of("recovering")

            val SUSPENDED = of("suspended")

            val TEMPORARY_ISSUE = of("temporaryIssue")

            fun of(value: String) = Health(JsonField.of(value))
        }

        /** An enum containing [Health]'s known values. */
        enum class Known {
            HEALTHY,
            LOCKED,
            NEEDS_REAUTH,
            RECOVERING,
            SUSPENDED,
            TEMPORARY_ISSUE,
        }

        /**
         * An enum containing [Health]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Health] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            HEALTHY,
            LOCKED,
            NEEDS_REAUTH,
            RECOVERING,
            SUSPENDED,
            TEMPORARY_ISSUE,
            /** An enum member indicating that [Health] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         */
        fun value(): Value =
            when (this) {
                HEALTHY -> Value.HEALTHY
                LOCKED -> Value.LOCKED
                NEEDS_REAUTH -> Value.NEEDS_REAUTH
                RECOVERING -> Value.RECOVERING
                SUSPENDED -> Value.SUSPENDED
                TEMPORARY_ISSUE -> Value.TEMPORARY_ISSUE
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
                HEALTHY -> Known.HEALTHY
                LOCKED -> Known.LOCKED
                NEEDS_REAUTH -> Known.NEEDS_REAUTH
                RECOVERING -> Known.RECOVERING
                SUSPENDED -> Known.SUSPENDED
                TEMPORARY_ISSUE -> Known.TEMPORARY_ISSUE
                else -> throw XTwitterScraperInvalidDataException("Unknown Health: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * @throws XTwitterScraperInvalidDataException if this class instance's value does not have
         *   the expected primitive type.
         */
        fun asString(): String =
            _value().asString()
                ?: throw XTwitterScraperInvalidDataException("Value is not a String")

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
        fun validate(): Health = apply {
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

            return other is Health && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AccountConnectionChallengeSubmitResponse &&
            id == other.id &&
            createdAt == other.createdAt &&
            health == other.health &&
            xUserId == other.xUserId &&
            xUsername == other.xUsername &&
            expiresAt == other.expiresAt &&
            message == other.message &&
            object_ == other.object_ &&
            status == other.status &&
            username == other.username &&
            challengeId == other.challengeId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            createdAt,
            health,
            xUserId,
            xUsername,
            expiresAt,
            message,
            object_,
            status,
            username,
            challengeId,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AccountConnectionChallengeSubmitResponse{id=$id, createdAt=$createdAt, health=$health, xUserId=$xUserId, xUsername=$xUsername, expiresAt=$expiresAt, message=$message, object_=$object_, status=$status, username=$username, challengeId=$challengeId, additionalProperties=$additionalProperties}"
}
