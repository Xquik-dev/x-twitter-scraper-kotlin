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
import com.x_twitter_scraper.api.errors.XTwitterScraperInvalidDataException
import java.util.Collections
import java.util.Objects

/** Public work experience entry shown on an X profile. */
class UserWorkExperienceEntry
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val companyImage: JsonField<UserWorkExperienceCompanyImage>,
    private val companyName: JsonField<String>,
    private val companyUser: JsonField<UserWorkExperienceCompanyUser>,
    private val description: JsonField<String>,
    private val employmentType: JsonField<String>,
    private val endMonth: JsonField<Long>,
    private val endYear: JsonField<Long>,
    private val id: JsonField<String>,
    private val location: JsonField<String>,
    private val startMonth: JsonField<Long>,
    private val startYear: JsonField<Long>,
    private val title: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("companyImage")
        @ExcludeMissing
        companyImage: JsonField<UserWorkExperienceCompanyImage> = JsonMissing.of(),
        @JsonProperty("companyName")
        @ExcludeMissing
        companyName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("companyUser")
        @ExcludeMissing
        companyUser: JsonField<UserWorkExperienceCompanyUser> = JsonMissing.of(),
        @JsonProperty("description")
        @ExcludeMissing
        description: JsonField<String> = JsonMissing.of(),
        @JsonProperty("employmentType")
        @ExcludeMissing
        employmentType: JsonField<String> = JsonMissing.of(),
        @JsonProperty("endMonth") @ExcludeMissing endMonth: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("endYear") @ExcludeMissing endYear: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("location") @ExcludeMissing location: JsonField<String> = JsonMissing.of(),
        @JsonProperty("startMonth") @ExcludeMissing startMonth: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("startYear") @ExcludeMissing startYear: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("title") @ExcludeMissing title: JsonField<String> = JsonMissing.of(),
    ) : this(
        companyImage,
        companyName,
        companyUser,
        description,
        employmentType,
        endMonth,
        endYear,
        id,
        location,
        startMonth,
        startYear,
        title,
        mutableMapOf(),
    )

    /**
     * Company logo image attached to a work experience entry.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun companyImage(): UserWorkExperienceCompanyImage? = companyImage.getNullable("companyImage")

    /**
     * Employer or organization name.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun companyName(): String? = companyName.getNullable("companyName")

    /**
     * X account linked to a work experience entry.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun companyUser(): UserWorkExperienceCompanyUser? = companyUser.getNullable("companyUser")

    /**
     * Role summary text.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun description(): String? = description.getNullable("description")

    /**
     * Employment type reported by X.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun employmentType(): String? = employmentType.getNullable("employmentType")

    /**
     * End month from 1 to 12. Omitted for current roles.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun endMonth(): Long? = endMonth.getNullable("endMonth")

    /**
     * End year. Omitted for current roles.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun endYear(): Long? = endYear.getNullable("endYear")

    /**
     * Entry ID assigned by X.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun id(): String? = id.getNullable("id")

    /**
     * Job location text.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun location(): String? = location.getNullable("location")

    /**
     * Start month from 1 to 12.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun startMonth(): Long? = startMonth.getNullable("startMonth")

    /**
     * Start year.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun startYear(): Long? = startYear.getNullable("startYear")

    /**
     * Job title or role.
     *
     * @throws XTwitterScraperInvalidDataException if the JSON field has an unexpected type.
     */
    fun title(): String? = title.getNullable("title")

    /**
     * Returns the raw JSON value of [companyImage].
     *
     * Unlike [companyImage], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("companyImage")
    @ExcludeMissing
    fun _companyImage(): JsonField<UserWorkExperienceCompanyImage> = companyImage

    /**
     * Returns the raw JSON value of [companyName].
     *
     * Unlike [companyName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("companyName") @ExcludeMissing fun _companyName(): JsonField<String> = companyName

    /**
     * Returns the raw JSON value of [companyUser].
     *
     * Unlike [companyUser], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("companyUser")
    @ExcludeMissing
    fun _companyUser(): JsonField<UserWorkExperienceCompanyUser> = companyUser

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("description") @ExcludeMissing fun _description(): JsonField<String> = description

    /**
     * Returns the raw JSON value of [employmentType].
     *
     * Unlike [employmentType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("employmentType")
    @ExcludeMissing
    fun _employmentType(): JsonField<String> = employmentType

    /**
     * Returns the raw JSON value of [endMonth].
     *
     * Unlike [endMonth], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("endMonth") @ExcludeMissing fun _endMonth(): JsonField<Long> = endMonth

    /**
     * Returns the raw JSON value of [endYear].
     *
     * Unlike [endYear], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("endYear") @ExcludeMissing fun _endYear(): JsonField<Long> = endYear

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [location].
     *
     * Unlike [location], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("location") @ExcludeMissing fun _location(): JsonField<String> = location

    /**
     * Returns the raw JSON value of [startMonth].
     *
     * Unlike [startMonth], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("startMonth") @ExcludeMissing fun _startMonth(): JsonField<Long> = startMonth

    /**
     * Returns the raw JSON value of [startYear].
     *
     * Unlike [startYear], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("startYear") @ExcludeMissing fun _startYear(): JsonField<Long> = startYear

    /**
     * Returns the raw JSON value of [title].
     *
     * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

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

        /** Returns a mutable builder for constructing an instance of [UserWorkExperienceEntry]. */
        fun builder() = Builder()
    }

    /** A builder for [UserWorkExperienceEntry]. */
    class Builder internal constructor() {

        private var companyImage: JsonField<UserWorkExperienceCompanyImage> = JsonMissing.of()
        private var companyName: JsonField<String> = JsonMissing.of()
        private var companyUser: JsonField<UserWorkExperienceCompanyUser> = JsonMissing.of()
        private var description: JsonField<String> = JsonMissing.of()
        private var employmentType: JsonField<String> = JsonMissing.of()
        private var endMonth: JsonField<Long> = JsonMissing.of()
        private var endYear: JsonField<Long> = JsonMissing.of()
        private var id: JsonField<String> = JsonMissing.of()
        private var location: JsonField<String> = JsonMissing.of()
        private var startMonth: JsonField<Long> = JsonMissing.of()
        private var startYear: JsonField<Long> = JsonMissing.of()
        private var title: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(userWorkExperienceEntry: UserWorkExperienceEntry) = apply {
            companyImage = userWorkExperienceEntry.companyImage
            companyName = userWorkExperienceEntry.companyName
            companyUser = userWorkExperienceEntry.companyUser
            description = userWorkExperienceEntry.description
            employmentType = userWorkExperienceEntry.employmentType
            endMonth = userWorkExperienceEntry.endMonth
            endYear = userWorkExperienceEntry.endYear
            id = userWorkExperienceEntry.id
            location = userWorkExperienceEntry.location
            startMonth = userWorkExperienceEntry.startMonth
            startYear = userWorkExperienceEntry.startYear
            title = userWorkExperienceEntry.title
            additionalProperties = userWorkExperienceEntry.additionalProperties.toMutableMap()
        }

        /** Company logo image attached to a work experience entry. */
        fun companyImage(companyImage: UserWorkExperienceCompanyImage) =
            companyImage(JsonField.of(companyImage))

        /**
         * Sets [Builder.companyImage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.companyImage] with a well-typed
         * [UserWorkExperienceCompanyImage] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun companyImage(companyImage: JsonField<UserWorkExperienceCompanyImage>) = apply {
            this.companyImage = companyImage
        }

        /** Employer or organization name. */
        fun companyName(companyName: String) = companyName(JsonField.of(companyName))

        /**
         * Sets [Builder.companyName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.companyName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun companyName(companyName: JsonField<String>) = apply { this.companyName = companyName }

        /** X account linked to a work experience entry. */
        fun companyUser(companyUser: UserWorkExperienceCompanyUser) =
            companyUser(JsonField.of(companyUser))

        /**
         * Sets [Builder.companyUser] to an arbitrary JSON value.
         *
         * You should usually call [Builder.companyUser] with a well-typed
         * [UserWorkExperienceCompanyUser] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun companyUser(companyUser: JsonField<UserWorkExperienceCompanyUser>) = apply {
            this.companyUser = companyUser
        }

        /** Role summary text. */
        fun description(description: String) = description(JsonField.of(description))

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { this.description = description }

        /** Employment type reported by X. */
        fun employmentType(employmentType: String) = employmentType(JsonField.of(employmentType))

        /**
         * Sets [Builder.employmentType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.employmentType] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun employmentType(employmentType: JsonField<String>) = apply {
            this.employmentType = employmentType
        }

        /** End month from 1 to 12. Omitted for current roles. */
        fun endMonth(endMonth: Long) = endMonth(JsonField.of(endMonth))

        /**
         * Sets [Builder.endMonth] to an arbitrary JSON value.
         *
         * You should usually call [Builder.endMonth] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun endMonth(endMonth: JsonField<Long>) = apply { this.endMonth = endMonth }

        /** End year. Omitted for current roles. */
        fun endYear(endYear: Long) = endYear(JsonField.of(endYear))

        /**
         * Sets [Builder.endYear] to an arbitrary JSON value.
         *
         * You should usually call [Builder.endYear] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun endYear(endYear: JsonField<Long>) = apply { this.endYear = endYear }

        /** Entry ID assigned by X. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** Job location text. */
        fun location(location: String) = location(JsonField.of(location))

        /**
         * Sets [Builder.location] to an arbitrary JSON value.
         *
         * You should usually call [Builder.location] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun location(location: JsonField<String>) = apply { this.location = location }

        /** Start month from 1 to 12. */
        fun startMonth(startMonth: Long) = startMonth(JsonField.of(startMonth))

        /**
         * Sets [Builder.startMonth] to an arbitrary JSON value.
         *
         * You should usually call [Builder.startMonth] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun startMonth(startMonth: JsonField<Long>) = apply { this.startMonth = startMonth }

        /** Start year. */
        fun startYear(startYear: Long) = startYear(JsonField.of(startYear))

        /**
         * Sets [Builder.startYear] to an arbitrary JSON value.
         *
         * You should usually call [Builder.startYear] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun startYear(startYear: JsonField<Long>) = apply { this.startYear = startYear }

        /** Job title or role. */
        fun title(title: String) = title(JsonField.of(title))

        /**
         * Sets [Builder.title] to an arbitrary JSON value.
         *
         * You should usually call [Builder.title] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun title(title: JsonField<String>) = apply { this.title = title }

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
         * Returns an immutable instance of [UserWorkExperienceEntry].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): UserWorkExperienceEntry =
            UserWorkExperienceEntry(
                companyImage,
                companyName,
                companyUser,
                description,
                employmentType,
                endMonth,
                endYear,
                id,
                location,
                startMonth,
                startYear,
                title,
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * @throws XTwitterScraperInvalidDataException if any value type in this object doesn't match
     *   its expected type.
     */
    fun validate(): UserWorkExperienceEntry = apply {
        if (validated) {
            return@apply
        }

        companyImage()?.validate()
        companyName()
        companyUser()?.validate()
        description()
        employmentType()
        endMonth()
        endYear()
        id()
        location()
        startMonth()
        startYear()
        title()
        validated = true
    }

    fun isValid(): Boolean =
        try {
            validate()
            true
        } catch (e: XTwitterScraperInvalidDataException) {
            false
        }

    /**
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    internal fun validity(): Int =
        (companyImage.asKnown()?.validity() ?: 0) +
            (if (companyName.asKnown() == null) 0 else 1) +
            (companyUser.asKnown()?.validity() ?: 0) +
            (if (description.asKnown() == null) 0 else 1) +
            (if (employmentType.asKnown() == null) 0 else 1) +
            (if (endMonth.asKnown() == null) 0 else 1) +
            (if (endYear.asKnown() == null) 0 else 1) +
            (if (id.asKnown() == null) 0 else 1) +
            (if (location.asKnown() == null) 0 else 1) +
            (if (startMonth.asKnown() == null) 0 else 1) +
            (if (startYear.asKnown() == null) 0 else 1) +
            (if (title.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UserWorkExperienceEntry &&
            companyImage == other.companyImage &&
            companyName == other.companyName &&
            companyUser == other.companyUser &&
            description == other.description &&
            employmentType == other.employmentType &&
            endMonth == other.endMonth &&
            endYear == other.endYear &&
            id == other.id &&
            location == other.location &&
            startMonth == other.startMonth &&
            startYear == other.startYear &&
            title == other.title &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            companyImage,
            companyName,
            companyUser,
            description,
            employmentType,
            endMonth,
            endYear,
            id,
            location,
            startMonth,
            startYear,
            title,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "UserWorkExperienceEntry{companyImage=$companyImage, companyName=$companyName, companyUser=$companyUser, description=$description, employmentType=$employmentType, endMonth=$endMonth, endYear=$endYear, id=$id, location=$location, startMonth=$startMonth, startYear=$startYear, title=$title, additionalProperties=$additionalProperties}"
}
