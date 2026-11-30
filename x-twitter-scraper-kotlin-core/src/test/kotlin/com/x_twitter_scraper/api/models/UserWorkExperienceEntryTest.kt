// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.x_twitter_scraper.api.core.JsonValue
import com.x_twitter_scraper.api.core.jsonMapper
import com.x_twitter_scraper.api.models.x.communities.CommunityRetrieveInfoResponse
import com.x_twitter_scraper.api.models.x.tweets.TweetAuthor
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UserWorkExperienceEntryTest {

    private val pastRoleJson =
        """{"id":"1453","title":"Staff Engineer","companyName":"Example Org","employmentType":"FullTime","location":"Toronto","description":"Led the search team.","startMonth":3,"startYear":2019,"endMonth":11,"endYear":2024,"companyImage":{"mediaId":"1880000000000000000","url":"https://pbs.twimg.com/media/company.jpg"},"companyUser":{"id":"9876543210","username":"exampleorg","name":"Example Org","profilePicture":"https://pbs.twimg.com/profile_images/1/logo_normal.jpg","profilePictureOriginal":"https://pbs.twimg.com/profile_images/1/logo.jpg","verifiedType":"Business"}}"""

    private val currentRoleJson =
        """{"id":"1454","title":"Founder","companyName":"New Co","startMonth":1,"startYear":2025}"""

    private val companyImage =
        UserWorkExperienceCompanyImage.builder()
            .mediaId("1880000000000000000")
            .url("https://pbs.twimg.com/media/company.jpg")
            .build()

    private val companyUser =
        UserWorkExperienceCompanyUser.builder()
            .id("9876543210")
            .name("Example Org")
            .profilePicture("https://pbs.twimg.com/profile_images/1/logo_normal.jpg")
            .profilePictureOriginal("https://pbs.twimg.com/profile_images/1/logo.jpg")
            .username("exampleorg")
            .verifiedType("Business")
            .build()

    private val pastRole =
        UserWorkExperienceEntry.builder()
            .companyImage(companyImage)
            .companyName("Example Org")
            .companyUser(companyUser)
            .description("Led the search team.")
            .employmentType("FullTime")
            .endMonth(11L)
            .endYear(2024L)
            .id("1453")
            .location("Toronto")
            .startMonth(3L)
            .startYear(2019L)
            .title("Staff Engineer")
            .build()

    private val currentRole =
        UserWorkExperienceEntry.builder()
            .companyName("New Co")
            .id("1454")
            .startMonth(1L)
            .startYear(2025L)
            .title("Founder")
            .build()

    private inline fun <reified T> read(json: String): T =
        jsonMapper().readValue(json, jacksonTypeRef<T>())

    @Test
    fun readsEachFieldOfAPastRole() {
        val role = read<UserWorkExperienceEntry>(pastRoleJson).validate()

        assertThat(role).isEqualTo(pastRole)
        assertThat(role.id()).isEqualTo("1453")
        assertThat(role.title()).isEqualTo("Staff Engineer")
        assertThat(role.companyName()).isEqualTo("Example Org")
        assertThat(role.employmentType()).isEqualTo("FullTime")
        assertThat(role.location()).isEqualTo("Toronto")
        assertThat(role.description()).isEqualTo("Led the search team.")
        assertThat(role.startMonth()).isEqualTo(3L)
        assertThat(role.startYear()).isEqualTo(2019L)
        assertThat(role.endMonth()).isEqualTo(11L)
        assertThat(role.endYear()).isEqualTo(2024L)
        val image = role.companyImage()!!
        assertThat(image.mediaId()).isEqualTo("1880000000000000000")
        assertThat(image.url()).isEqualTo("https://pbs.twimg.com/media/company.jpg")
        val user = role.companyUser()!!
        assertThat(user.id()).isEqualTo("9876543210")
        assertThat(user.username()).isEqualTo("exampleorg")
        assertThat(user.name()).isEqualTo("Example Org")
        assertThat(user.profilePicture())
            .isEqualTo("https://pbs.twimg.com/profile_images/1/logo_normal.jpg")
        assertThat(user.profilePictureOriginal())
            .isEqualTo("https://pbs.twimg.com/profile_images/1/logo.jpg")
        assertThat(user.verifiedType()).isEqualTo("Business")
    }

    @Test
    fun aCurrentRoleHasNoEndDateOrCompanyDetails() {
        val role = read<UserWorkExperienceEntry>(currentRoleJson).validate()

        assertThat(role).isEqualTo(currentRole)
        assertThat(role.endMonth()).isNull()
        assertThat(role.endYear()).isNull()
        assertThat(role.companyImage()).isNull()
        assertThat(role.companyUser()).isNull()
        assertThat(role.validity()).isEqualTo(5)
        assertThat(pastRole.validity()).isEqualTo(18)
    }

    @Test
    fun eachModelSurvivesAJsonRoundTripAndACopy() {
        val models = listOf(pastRole, currentRole, companyImage, companyUser)
        val read =
            listOf(
                read<UserWorkExperienceEntry>(jsonMapper().writeValueAsString(pastRole)),
                read<UserWorkExperienceEntry>(jsonMapper().writeValueAsString(currentRole)),
                read<UserWorkExperienceCompanyImage>(jsonMapper().writeValueAsString(companyImage)),
                read<UserWorkExperienceCompanyUser>(jsonMapper().writeValueAsString(companyUser)),
            )
        val copies =
            listOf(
                pastRole.toBuilder().build(),
                currentRole.toBuilder().build(),
                companyImage.toBuilder().build(),
                companyUser.toBuilder().build(),
            )

        assertThat(read).isEqualTo(models)
        assertThat(copies).isEqualTo(models)
        assertThat(copies.map { it.hashCode() }).isEqualTo(models.map { it.hashCode() })
        assertThat(copies.map { it.toString() }).isEqualTo(models.map { it.toString() })
        assertThat(pastRole.toString()).contains("title=Staff Engineer")
        assertThat(models.map { it == it }).containsOnly(true)
        assertThat(models.map { it.equals("not a model") }).containsOnly(false)
        assertThat(pastRole).isNotEqualTo(currentRole)
    }

    @Test
    fun aFieldOfTheWrongTypeFailsValidation() {
        val role = read<UserWorkExperienceEntry>("""{"startMonth":"March"}""")
        val image = read<UserWorkExperienceCompanyImage>("""{"url":{"href":"x"}}""")
        val user = read<UserWorkExperienceCompanyUser>("""{"id":[]}""")

        assertThat(listOf(role.isValid(), image.isValid(), user.isValid())).containsOnly(false)
        assertThat(listOf(pastRole.isValid(), companyImage.isValid(), companyUser.isValid()))
            .containsOnly(true)
        assertThat(pastRole.validate().validate()).isSameAs(pastRole)
        assertThat(companyImage.validate().validate()).isSameAs(companyImage)
        assertThat(companyUser.validate().validate()).isSameAs(companyUser)
    }

    @Test
    fun unknownFieldsAreKeptAndCanBeEdited() {
        val extra =
            mapOf("seniority" to JsonValue.from("Senior"), "team" to JsonValue.from("Search"))
        val role =
            pastRole
                .toBuilder()
                .additionalProperties(extra)
                .putAdditionalProperty("remote", JsonValue.from(true))
                .removeAdditionalProperty("team")
                .removeAllAdditionalProperties(setOf("remote"))
                .putAllAdditionalProperties(mapOf("level" to JsonValue.from(6)))
                .build()
        val image =
            companyImage
                .toBuilder()
                .additionalProperties(extra)
                .putAdditionalProperty("width", JsonValue.from(400))
                .removeAdditionalProperty("team")
                .removeAllAdditionalProperties(setOf("width"))
                .putAllAdditionalProperties(mapOf("height" to JsonValue.from(400)))
                .build()
        val user =
            companyUser
                .toBuilder()
                .additionalProperties(extra)
                .putAdditionalProperty("followers", JsonValue.from(10))
                .removeAdditionalProperty("team")
                .removeAllAdditionalProperties(setOf("followers"))
                .putAllAdditionalProperties(mapOf("location" to JsonValue.from("Toronto")))
                .build()

        assertThat(role._additionalProperties())
            .isEqualTo(mapOf("seniority" to JsonValue.from("Senior"), "level" to JsonValue.from(6)))
        assertThat(image._additionalProperties())
            .isEqualTo(
                mapOf("seniority" to JsonValue.from("Senior"), "height" to JsonValue.from(400))
            )
        assertThat(user._additionalProperties())
            .isEqualTo(
                mapOf(
                    "seniority" to JsonValue.from("Senior"),
                    "location" to JsonValue.from("Toronto"),
                )
            )
        assertThat(
                read<UserWorkExperienceEntry>("""{"id":"1","seniority":"Senior"}""")
                    ._additionalProperties()
            )
            .isEqualTo(mapOf("seniority" to JsonValue.from("Senior")))
    }

    @Test
    fun eachProfileModelReadsItsWorkHistory() {
        val history = """"workExperience":[$pastRoleJson,$currentRoleJson]"""
        val profile =
            read<UserProfile>("""{"id":"1","name":"Someone","username":"someone",$history}""")
                .validate()
        val author =
            read<TweetAuthor>("""{"id":"1","name":"Someone","username":"someone",$history}""")
                .validate()
        val creator =
            read<CommunityRetrieveInfoResponse.Community.Creator>(
                    """{"id":"1","username":"someone","verified":true,$history}"""
                )
                .validate()

        assertThat(profile.workExperience()).isEqualTo(listOf(pastRole, currentRole))
        assertThat(author.workExperience()).isEqualTo(listOf(pastRole, currentRole))
        assertThat(creator.workExperience()).isEqualTo(listOf(pastRole, currentRole))
        assertThat(profile.validity()).isEqualTo(3 + 18 + 5)
        assertThat(author.validity()).isGreaterThanOrEqualTo(3 + 18 + 5)
        assertThat(creator.validity()).isGreaterThanOrEqualTo(3 + 18 + 5)
    }

    @Test
    fun eachProfileModelBuildsItsWorkHistory() {
        val profile =
            UserProfile.builder()
                .id("1")
                .name("Someone")
                .username("someone")
                .addWorkExperience(pastRole)
                .addWorkExperience(currentRole)
                .build()
        val author =
            TweetAuthor.builder()
                .id("1")
                .name("Someone")
                .username("someone")
                .addWorkExperience(pastRole)
                .addWorkExperience(currentRole)
                .build()
        val creator =
            CommunityRetrieveInfoResponse.Community.Creator.builder()
                .id("1")
                .username("someone")
                .verified(true)
                .addWorkExperience(pastRole)
                .addWorkExperience(currentRole)
                .build()

        assertThat(profile)
            .isEqualTo(profile.toBuilder().workExperience(listOf(pastRole, currentRole)).build())
        assertThat(author)
            .isEqualTo(author.toBuilder().workExperience(listOf(pastRole, currentRole)).build())
        assertThat(creator)
            .isEqualTo(creator.toBuilder().workExperience(listOf(pastRole, currentRole)).build())
        assertThat(profile._workExperience().asKnown()).isEqualTo(listOf(pastRole, currentRole))
        assertThat(author._workExperience().asKnown()).isEqualTo(listOf(pastRole, currentRole))
        assertThat(creator._workExperience().asKnown()).isEqualTo(listOf(pastRole, currentRole))
        assertThat(profile.toString()).contains("workExperience=[")
        assertThat(read<UserProfile>(jsonMapper().writeValueAsString(profile))).isEqualTo(profile)
        assertThat(read<TweetAuthor>(jsonMapper().writeValueAsString(author))).isEqualTo(author)
        assertThat(
                read<CommunityRetrieveInfoResponse.Community.Creator>(
                    jsonMapper().writeValueAsString(creator)
                )
            )
            .isEqualTo(creator)
    }
}
