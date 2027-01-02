// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.models.credits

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
import com.x_twitter_scraper.api.models.Currency
import java.util.Collections
import java.util.Objects

class CreditTopupBalanceResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val redirectUrl: JsonField<String>,
    private val url: JsonField<String>,
    private val chargedCurrency: JsonField<Currency>,
    private val chargedMinorUnits: JsonField<Long>,
    private val statusUrl: JsonField<String>,
    private val status: JsonField<Status>,
    private val pollAfterSeconds: JsonField<Long>,
    private val maxPollAttempts: JsonField<Long>,
    private val grantVisible: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("redirect_url")
        @ExcludeMissing
        redirectUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("url") @ExcludeMissing url: JsonField<String> = JsonMissing.of(),
        @JsonProperty("chargedCurrency")
        @ExcludeMissing
        chargedCurrency: JsonField<Currency> = JsonMissing.of(),
        @JsonProperty("chargedMinorUnits")
        @ExcludeMissing
        chargedMinorUnits: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("status_url") @ExcludeMissing statusUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
        @JsonProperty("poll_after_seconds")
        @ExcludeMissing
        pollAfterSeconds: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("maxPollAttempts")
        @ExcludeMissing
        maxPollAttempts: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("grantVisible")
        @ExcludeMissing
        grantVisible: JsonField<Boolean> = JsonMissing.of(),
    ) : this(
        redirectUrl,
        url,
        chargedCurrency,
        chargedMinorUnits,
        statusUrl,
        status,
        pollAfterSeconds,
        maxPollAttempts,
        grantVisible,
        mutableMapOf(),
    )

    /**
     * Stable Xquik redirect URL for the active checkout.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null.
     */
    fun redirectUrl(): String = redirectUrl.getRequired("redirect_url")

    /**
     * Same stable Xquik redirect URL as redirect_url. The response never exposes the hosted
     * checkout URL.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null.
     */
    fun url(): String = url.getRequired("url")

    /** Currency the checkout charges. */
    fun chargedCurrency(): Currency = chargedCurrency.getRequired("chargedCurrency")

    /**
     * Amount the checkout charges before tax, in the currency's smallest unit. JPY and KRW have no
     * decimals, so 1580 JPY is ¥1,580.
     */
    fun chargedMinorUnits(): Long = chargedMinorUnits.getRequired("chargedMinorUnits")

    /**
     * Status endpoint URL to poll for checkout completion.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun statusUrl(): String? = statusUrl.getNullable("status_url")

    /**
     * Current checkout status.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun status(): Status? = status.getNullable("status")

    /**
     * Whole seconds to wait before polling status again. Null when terminal.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun pollAfterSeconds(): Long? = pollAfterSeconds.getNullable("poll_after_seconds")

    /**
     * Maximum number of status polls before stopping.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun maxPollAttempts(): Long? = maxPollAttempts.getNullable("maxPollAttempts")

    /**
     * Whether the top-up grant is visible in the credit balance.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun grantVisible(): Boolean? = grantVisible.getNullable("grantVisible")

    /**
     * Returns the raw JSON value of [redirectUrl].
     *
     * Unlike [redirectUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("redirect_url")
    @ExcludeMissing
    fun _redirectUrl(): JsonField<String> = redirectUrl

    /**
     * Returns the raw JSON value of [url].
     *
     * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("url") @ExcludeMissing fun _url(): JsonField<String> = url

    /** Returns the raw JSON value of [chargedCurrency]. */
    @JsonProperty("chargedCurrency")
    @ExcludeMissing
    fun _chargedCurrency(): JsonField<Currency> = chargedCurrency

    /** Returns the raw JSON value of [chargedMinorUnits]. */
    @JsonProperty("chargedMinorUnits")
    @ExcludeMissing
    fun _chargedMinorUnits(): JsonField<Long> = chargedMinorUnits

    /** Returns the raw JSON value of [statusUrl]. */
    @JsonProperty("status_url") @ExcludeMissing fun _statusUrl(): JsonField<String> = statusUrl

    /** Returns the raw JSON value of [status]. */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

    /** Returns the raw JSON value of [pollAfterSeconds]. */
    @JsonProperty("poll_after_seconds")
    @ExcludeMissing
    fun _pollAfterSeconds(): JsonField<Long> = pollAfterSeconds

    /** Returns the raw JSON value of [maxPollAttempts]. */
    @JsonProperty("maxPollAttempts")
    @ExcludeMissing
    fun _maxPollAttempts(): JsonField<Long> = maxPollAttempts

    /** Returns the raw JSON value of [grantVisible]. */
    @JsonProperty("grantVisible")
    @ExcludeMissing
    fun _grantVisible(): JsonField<Boolean> = grantVisible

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
         * Returns a mutable builder for constructing an instance of [CreditTopupBalanceResponse].
         *
         * The following fields are required:
         * ```kotlin
         * .redirectUrl()
         * .url()
         * .chargedCurrency()
         * .chargedMinorUnits()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [CreditTopupBalanceResponse]. */
    class Builder internal constructor() {

        private var redirectUrl: JsonField<String>? = null
        private var url: JsonField<String>? = null
        private var chargedCurrency: JsonField<Currency>? = null
        private var chargedMinorUnits: JsonField<Long>? = null
        private var statusUrl: JsonField<String> = JsonMissing.of()
        private var status: JsonField<Status> = JsonMissing.of()
        private var pollAfterSeconds: JsonField<Long> = JsonMissing.of()
        private var maxPollAttempts: JsonField<Long> = JsonMissing.of()
        private var grantVisible: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(creditTopupBalanceResponse: CreditTopupBalanceResponse) = apply {
            redirectUrl = creditTopupBalanceResponse.redirectUrl
            url = creditTopupBalanceResponse.url
            chargedCurrency = creditTopupBalanceResponse.chargedCurrency
            chargedMinorUnits = creditTopupBalanceResponse.chargedMinorUnits
            statusUrl = creditTopupBalanceResponse.statusUrl
            status = creditTopupBalanceResponse.status
            pollAfterSeconds = creditTopupBalanceResponse.pollAfterSeconds
            maxPollAttempts = creditTopupBalanceResponse.maxPollAttempts
            grantVisible = creditTopupBalanceResponse.grantVisible
            additionalProperties = creditTopupBalanceResponse.additionalProperties.toMutableMap()
        }

        /** Stable Xquik redirect URL for the active checkout. */
        fun redirectUrl(redirectUrl: String) = redirectUrl(JsonField.of(redirectUrl))

        /** Sets [Builder.redirectUrl] to an arbitrary JSON value. */
        fun redirectUrl(redirectUrl: JsonField<String>) = apply { this.redirectUrl = redirectUrl }

        /**
         * Same stable Xquik redirect URL as redirect_url. The response never exposes the hosted
         * checkout URL.
         */
        fun url(url: String) = url(JsonField.of(url))

        /** Sets [Builder.url] to an arbitrary JSON value. */
        fun url(url: JsonField<String>) = apply { this.url = url }

        /** Currency the checkout charges. */
        fun chargedCurrency(chargedCurrency: Currency) =
            chargedCurrency(JsonField.of(chargedCurrency))

        /** Sets [Builder.chargedCurrency] to an arbitrary JSON value. */
        fun chargedCurrency(chargedCurrency: JsonField<Currency>) = apply {
            this.chargedCurrency = chargedCurrency
        }

        /**
         * Amount the checkout charges before tax, in the currency's smallest unit. JPY and KRW have
         * no decimals, so 1580 JPY is ¥1,580.
         */
        fun chargedMinorUnits(chargedMinorUnits: Long) =
            chargedMinorUnits(JsonField.of(chargedMinorUnits))

        /** Sets [Builder.chargedMinorUnits] to an arbitrary JSON value. */
        fun chargedMinorUnits(chargedMinorUnits: JsonField<Long>) = apply {
            this.chargedMinorUnits = chargedMinorUnits
        }

        /** Status endpoint URL to poll for checkout completion. */
        fun statusUrl(statusUrl: String) = statusUrl(JsonField.of(statusUrl))

        /** Sets [Builder.statusUrl] to an arbitrary JSON value. */
        fun statusUrl(statusUrl: JsonField<String>) = apply { this.statusUrl = statusUrl }

        /** Current checkout status. */
        fun status(status: Status) = status(JsonField.of(status))

        /** Sets [Builder.status] to an arbitrary JSON value. */
        fun status(status: JsonField<Status>) = apply { this.status = status }

        /** Whole seconds to wait before polling status again. Null when terminal. */
        fun pollAfterSeconds(pollAfterSeconds: Long?) =
            pollAfterSeconds(JsonField.ofNullable(pollAfterSeconds))

        /** Alias for [Builder.pollAfterSeconds]. */
        fun pollAfterSeconds(pollAfterSeconds: Long) = pollAfterSeconds(pollAfterSeconds as Long?)

        /** Sets [Builder.pollAfterSeconds] to an arbitrary JSON value. */
        fun pollAfterSeconds(pollAfterSeconds: JsonField<Long>) = apply {
            this.pollAfterSeconds = pollAfterSeconds
        }

        /** Maximum number of status polls before stopping. */
        fun maxPollAttempts(maxPollAttempts: Long) = maxPollAttempts(JsonField.of(maxPollAttempts))

        /** Sets [Builder.maxPollAttempts] to an arbitrary JSON value. */
        fun maxPollAttempts(maxPollAttempts: JsonField<Long>) = apply {
            this.maxPollAttempts = maxPollAttempts
        }

        /** Whether the top-up grant is visible in the credit balance. */
        fun grantVisible(grantVisible: Boolean) = grantVisible(JsonField.of(grantVisible))

        /** Sets [Builder.grantVisible] to an arbitrary JSON value. */
        fun grantVisible(grantVisible: JsonField<Boolean>) = apply {
            this.grantVisible = grantVisible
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
         * Returns an immutable instance of [CreditTopupBalanceResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .redirectUrl()
         * .url()
         * .chargedCurrency()
         * .chargedMinorUnits()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CreditTopupBalanceResponse =
            CreditTopupBalanceResponse(
                checkRequired("redirectUrl", redirectUrl),
                checkRequired("url", url),
                checkRequired("chargedCurrency", chargedCurrency),
                checkRequired("chargedMinorUnits", chargedMinorUnits),
                statusUrl,
                status,
                pollAfterSeconds,
                maxPollAttempts,
                grantVisible,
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
    fun validate(): CreditTopupBalanceResponse = apply {
        if (validated) {
            return@apply
        }

        redirectUrl()
        url()
        chargedCurrency().validate()
        chargedMinorUnits()
        statusUrl()
        status()?.validate()
        pollAfterSeconds()
        maxPollAttempts()
        grantVisible()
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
        (if (redirectUrl.asKnown() == null) 0 else 1) +
            (if (url.asKnown() == null) 0 else 1) +
            (chargedCurrency.asKnown()?.validity() ?: 0) +
            (if (chargedMinorUnits.asKnown() == null) 0 else 1) +
            (if (statusUrl.asKnown() == null) 0 else 1) +
            (status.asKnown()?.validity() ?: 0) +
            (if (pollAfterSeconds.asKnown() == null) 0 else 1) +
            (if (maxPollAttempts.asKnown() == null) 0 else 1) +
            (if (grantVisible.asKnown() == null) 0 else 1)

    class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /** Returns this class instance's raw value. */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            val PAID = of("paid")

            val PROCESSING = of("processing")

            val FAILED = of("failed")

            val EXPIRED = of("expired")

            fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            PAID,
            PROCESSING,
            FAILED,
            EXPIRED,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PAID,
            PROCESSING,
            FAILED,
            EXPIRED,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         */
        fun value(): Value =
            when (this) {
                PAID -> Value.PAID
                PROCESSING -> Value.PROCESSING
                FAILED -> Value.FAILED
                EXPIRED -> Value.EXPIRED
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
                PAID -> Known.PAID
                PROCESSING -> Known.PROCESSING
                FAILED -> Known.FAILED
                EXPIRED -> Known.EXPIRED
                else -> throw XTwitterScraperInvalidDataException("Unknown Status: $value")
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
        fun validate(): Status = apply {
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

            return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CreditTopupBalanceResponse &&
            redirectUrl == other.redirectUrl &&
            url == other.url &&
            chargedCurrency == other.chargedCurrency &&
            chargedMinorUnits == other.chargedMinorUnits &&
            statusUrl == other.statusUrl &&
            status == other.status &&
            pollAfterSeconds == other.pollAfterSeconds &&
            maxPollAttempts == other.maxPollAttempts &&
            grantVisible == other.grantVisible &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            redirectUrl,
            url,
            chargedCurrency,
            chargedMinorUnits,
            statusUrl,
            status,
            pollAfterSeconds,
            maxPollAttempts,
            grantVisible,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "CreditTopupBalanceResponse{redirectUrl=$redirectUrl, url=$url, chargedCurrency=$chargedCurrency, chargedMinorUnits=$chargedMinorUnits, statusUrl=$statusUrl, status=$status, pollAfterSeconds=$pollAfterSeconds, maxPollAttempts=$maxPollAttempts, grantVisible=$grantVisible, additionalProperties=$additionalProperties}"
}
