package com.x_twitter_scraper.api.models.x.accountconnectionattempts

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.x_twitter_scraper.api.core.JsonMissing
import com.x_twitter_scraper.api.core.JsonValue
import com.x_twitter_scraper.api.core.jsonMapper
import com.x_twitter_scraper.api.errors.XTwitterScraperInvalidDataException
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class AccountConnectionAttemptRetrieveResponseTest {

    @Test
    fun ofPending() {
        val pending =
            AccountConnectionAttemptRetrieveResponse.Pending.builder()
                .id("xatt_0123456789abcdef0123456789abcdef")
                .pollAfterMs(3000L)
                .build()

        val accountConnectionAttemptRetrieveResponse =
            AccountConnectionAttemptRetrieveResponse.ofPending(pending)

        assertThat(accountConnectionAttemptRetrieveResponse.pending()).isEqualTo(pending)
        assertThat(accountConnectionAttemptRetrieveResponse.success()).isNull()
        assertThat(accountConnectionAttemptRetrieveResponse.failed()).isNull()
        assertThat(accountConnectionAttemptRetrieveResponse.requiresEmailCode()).isNull()
    }

    @Test
    fun ofPendingRoundtrip() {
        val jsonMapper = jsonMapper()
        val accountConnectionAttemptRetrieveResponse =
            AccountConnectionAttemptRetrieveResponse.ofPending(
                AccountConnectionAttemptRetrieveResponse.Pending.builder()
                    .id("xatt_0123456789abcdef0123456789abcdef")
                    .pollAfterMs(3000L)
                    .build()
            )

        val roundtrippedAccountConnectionAttemptRetrieveResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(accountConnectionAttemptRetrieveResponse),
                jacksonTypeRef<AccountConnectionAttemptRetrieveResponse>(),
            )

        assertThat(roundtrippedAccountConnectionAttemptRetrieveResponse)
            .isEqualTo(accountConnectionAttemptRetrieveResponse)
    }

    @Test
    fun ofSuccess() {
        val success =
            AccountConnectionAttemptRetrieveResponse.Success.builder()
                .id("xatt_0123456789abcdef0123456789abcdef")
                .accountId("42")
                .build()

        val accountConnectionAttemptRetrieveResponse =
            AccountConnectionAttemptRetrieveResponse.ofSuccess(success)

        assertThat(success.accountId()).isEqualTo("42")
        assertThat(accountConnectionAttemptRetrieveResponse.pending()).isNull()
        assertThat(accountConnectionAttemptRetrieveResponse.success()).isEqualTo(success)
        assertThat(accountConnectionAttemptRetrieveResponse.failed()).isNull()
        assertThat(accountConnectionAttemptRetrieveResponse.requiresEmailCode()).isNull()
    }

    @Test
    fun ofSuccessRoundtrip() {
        val jsonMapper = jsonMapper()
        val accountConnectionAttemptRetrieveResponse =
            AccountConnectionAttemptRetrieveResponse.ofSuccess(
                AccountConnectionAttemptRetrieveResponse.Success.builder()
                    .id("xatt_0123456789abcdef0123456789abcdef")
                    .accountId("42")
                    .build()
            )

        val roundtrippedAccountConnectionAttemptRetrieveResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(accountConnectionAttemptRetrieveResponse),
                jacksonTypeRef<AccountConnectionAttemptRetrieveResponse>(),
            )

        assertThat(roundtrippedAccountConnectionAttemptRetrieveResponse)
            .isEqualTo(accountConnectionAttemptRetrieveResponse)
    }

    @Test
    fun ofFailed() {
        val failed =
            AccountConnectionAttemptRetrieveResponse.Failed.builder()
                .id("xatt_0123456789abcdef0123456789abcdef")
                .error("service_unavailable")
                .retryable(true)
                .reason("wrong_password")
                .build()

        val accountConnectionAttemptRetrieveResponse =
            AccountConnectionAttemptRetrieveResponse.ofFailed(failed)

        assertThat(accountConnectionAttemptRetrieveResponse.pending()).isNull()
        assertThat(accountConnectionAttemptRetrieveResponse.success()).isNull()
        assertThat(accountConnectionAttemptRetrieveResponse.failed()).isEqualTo(failed)
        assertThat(accountConnectionAttemptRetrieveResponse.requiresEmailCode()).isNull()
    }

    @Test
    fun ofFailedRoundtrip() {
        val jsonMapper = jsonMapper()
        val accountConnectionAttemptRetrieveResponse =
            AccountConnectionAttemptRetrieveResponse.ofFailed(
                AccountConnectionAttemptRetrieveResponse.Failed.builder()
                    .id("xatt_0123456789abcdef0123456789abcdef")
                    .error("service_unavailable")
                    .retryable(true)
                    .reason("wrong_password")
                    .build()
            )

        val roundtrippedAccountConnectionAttemptRetrieveResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(accountConnectionAttemptRetrieveResponse),
                jacksonTypeRef<AccountConnectionAttemptRetrieveResponse>(),
            )

        assertThat(roundtrippedAccountConnectionAttemptRetrieveResponse)
            .isEqualTo(accountConnectionAttemptRetrieveResponse)
    }

    @Test
    fun ofRequiresEmailCode() {
        val requiresEmailCode =
            AccountConnectionAttemptRetrieveResponse.RequiresEmailCode.builder()
                .id("xch_8vGd8Y9JvH6dV0xA")
                .challengeId("xch_8vGd8Y9JvH6dV0xA")
                .expiresAt(OffsetDateTime.parse("2026-05-08T12:10:00Z"))
                .message("Enter the email verification code to continue.")
                .username("elonmusk")
                .build()

        val accountConnectionAttemptRetrieveResponse =
            AccountConnectionAttemptRetrieveResponse.ofRequiresEmailCode(requiresEmailCode)

        assertThat(accountConnectionAttemptRetrieveResponse.pending()).isNull()
        assertThat(accountConnectionAttemptRetrieveResponse.success()).isNull()
        assertThat(accountConnectionAttemptRetrieveResponse.failed()).isNull()
        assertThat(accountConnectionAttemptRetrieveResponse.requiresEmailCode())
            .isEqualTo(requiresEmailCode)
    }

    @Test
    fun ofRequiresEmailCodeRoundtrip() {
        val jsonMapper = jsonMapper()
        val accountConnectionAttemptRetrieveResponse =
            AccountConnectionAttemptRetrieveResponse.ofRequiresEmailCode(
                AccountConnectionAttemptRetrieveResponse.RequiresEmailCode.builder()
                    .id("xch_8vGd8Y9JvH6dV0xA")
                    .challengeId("xch_8vGd8Y9JvH6dV0xA")
                    .expiresAt(OffsetDateTime.parse("2026-05-08T12:10:00Z"))
                    .message("Enter the email verification code to continue.")
                    .username("elonmusk")
                    .build()
            )

        val roundtrippedAccountConnectionAttemptRetrieveResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(accountConnectionAttemptRetrieveResponse),
                jacksonTypeRef<AccountConnectionAttemptRetrieveResponse>(),
            )

        assertThat(roundtrippedAccountConnectionAttemptRetrieveResponse)
            .isEqualTo(accountConnectionAttemptRetrieveResponse)
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val accountConnectionAttemptRetrieveResponse =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<AccountConnectionAttemptRetrieveResponse>(),
                )

        val e =
            assertThrows<XTwitterScraperInvalidDataException> {
                accountConnectionAttemptRetrieveResponse.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    @Test
    fun readsAdditionalFields() {
        val jsonMapper = jsonMapper()

        val success0 =
            jsonMapper.readValue(
                """{"pollAfterMs":1}""",
                jacksonTypeRef<AccountConnectionAttemptRetrieveResponse.Success>(),
            )
        assertThat(success0.pollAfterMs()).isNotNull()
        assertThat(jsonMapper.readTree(jsonMapper.writeValueAsString(success0)))
            .isEqualTo(jsonMapper.readTree("""{"pollAfterMs":1}"""))
    }

    @Test
    fun keepsAdditionalFieldsOptional() {
        val success0 =
            AccountConnectionAttemptRetrieveResponse.Success.builder().id(JsonMissing.of()).build()
        assertThat(success0.pollAfterMs()).isNull()
        assertThat(success0.accountId()).isNull()
    }

    @Test
    fun successReadsConnectedAccountId() {
        val jsonMapper = jsonMapper()
        val body =
            """{"id":"xatt_0123456789abcdef0123456789abcdef","accountId":"42","object":"x_account_connection_attempt","status":"success"}"""

        val response =
            jsonMapper.readValue(body, jacksonTypeRef<AccountConnectionAttemptRetrieveResponse>())
        val success = response.success()!!
        val withoutAccountId = success.toBuilder().accountId(JsonMissing.of()).build()

        assertThat(response.isValid()).isTrue()
        assertThat(success.accountId()).isEqualTo("42")
        assertThat(success._accountId().asKnown()).isEqualTo("42")
        assertThat(jsonMapper.readTree(jsonMapper.writeValueAsString(response)))
            .isEqualTo(jsonMapper.readTree(body))
        assertThat(success.toBuilder().build()).isEqualTo(success)
        assertThat(success.toBuilder().build().hashCode()).isEqualTo(success.hashCode())
        assertThat(withoutAccountId).isNotEqualTo(success)
        assertThat(withoutAccountId.accountId()).isNull()
        assertThat(withoutAccountId.isValid()).isTrue()
        assertThat(success.toString()).contains("accountId=42")
    }

    @Test
    fun readsRetryDelayOnFailedAttempts() {
        val failure =
            jsonMapper()
                .readValue(
                    """{"object":"x_account_connection_attempt","id":"xatt_example","status":"failed","error":"login_cooldown","reason":"temporary_issue","retryable":true,"retryAfterMs":300000}""",
                    jacksonTypeRef<AccountConnectionAttemptRetrieveResponse>(),
                )
                .validate()
                .asFailed()
        assertThat(failure.retryAfterMs()).isEqualTo(300000L)
        assertThat(failure.retryable()).isTrue()
        assertThat(failure.reason()).isEqualTo("temporary_issue")
    }
}
