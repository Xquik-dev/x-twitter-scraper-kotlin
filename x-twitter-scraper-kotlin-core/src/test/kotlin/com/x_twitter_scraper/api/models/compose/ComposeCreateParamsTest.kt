// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.models.compose

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.x_twitter_scraper.api.core.jsonMapper
import com.x_twitter_scraper.api.models.compose.ComposeCreateParams.Body
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ComposeCreateParamsTest {

    @Test
    fun create() {
        ComposeCreateParams.builder()
            .body(
                ComposeCreateParams.Body.ComposePrepareRequest.builder()
                    .topic("PostgreSQL query planning")
                    .goal(ComposeCreateParams.Body.ComposePrepareRequest.Goal.ENGAGEMENT)
                    .styleUsername("x")
                    .build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            ComposeCreateParams.builder()
                .body(
                    ComposeCreateParams.Body.ComposePrepareRequest.builder()
                        .topic("PostgreSQL query planning")
                        .goal(ComposeCreateParams.Body.ComposePrepareRequest.Goal.ENGAGEMENT)
                        .styleUsername("x")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                ComposeCreateParams.Body.ofComposePrepareRequest(
                    ComposeCreateParams.Body.ComposePrepareRequest.builder()
                        .topic("PostgreSQL query planning")
                        .goal(ComposeCreateParams.Body.ComposePrepareRequest.Goal.ENGAGEMENT)
                        .styleUsername("x")
                        .build()
                )
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            ComposeCreateParams.builder()
                .body(
                    ComposeCreateParams.Body.ComposePrepareRequest.builder()
                        .topic("PostgreSQL query planning")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                ComposeCreateParams.Body.ofComposePrepareRequest(
                    ComposeCreateParams.Body.ComposePrepareRequest.builder()
                        .topic("PostgreSQL query planning")
                        .build()
                )
            )
    }

    @Test
    fun roundTripsEachWritingStepWithItsOwnInputs() {
        val mapper = jsonMapper()
        val requests =
            listOf(
                Body.ofComposePrepareRequest(
                    Body.ComposePrepareRequest.builder()
                        .topic("Indexes")
                        .generate(true)
                        .candidateCount(2)
                        .build()
                ),
                Body.ofComposeGenerateRequest(
                    Body.ComposeGenerateRequest.builder()
                        .topic("Indexes")
                        .goal(Body.ComposePrepareRequest.Goal.AUTHORITY)
                        .candidateCount(3)
                        .build()
                ),
                Body.ofComposeRefineRequest(
                    Body.ComposeRefineRequest.builder()
                        .topic("Indexes")
                        .tone("simple")
                        .goal(Body.ComposeRefineRequest.Goal.AUTHORITY)
                        .generate(true)
                        .candidateCount(4)
                        .build()
                ),
                Body.ofComposeScoreRequest(
                    Body.ComposeScoreRequest.builder().draft("Look at the plan.").build()
                ),
                Body.ofComposeTargetTextRequest(
                    Body.ComposeTargetTextRequest.builder()
                        .step(Body.TargetStep.REPLY)
                        .targetText("What is an index?")
                        .additionalContext("Use an analogy")
                        .tone("informal")
                        .build()
                ),
                Body.ofComposeTargetIdRequest(
                    Body.ComposeTargetIdRequest.builder()
                        .step(Body.TargetStep.QUOTE)
                        .tweetId("1900000000000000000")
                        .styleUsername("example_user")
                        .build()
                ),
                Body.ofComposeHumanizeRequest(
                    Body.ComposeHumanizeRequest.builder()
                        .draft("Look at the plan.")
                        .tone("formal")
                        .build()
                ),
                Body.ofComposeThreadRequest(
                    Body.ComposeThreadRequest.builder()
                        .topic("Indexes")
                        .tone("simple")
                        .additionalContext("Use SQL")
                        .count(2)
                        .build()
                ),
                Body.ofComposeHooksRequest(
                    Body.ComposeHooksRequest.builder().topic("Indexes").count(3).build()
                ),
            )
        requests.forEach { request ->
            val json = mapper.writeValueAsString(request)
            val actual = mapper.readValue(json, jacksonTypeRef<Body>())
            assertThat(actual.validate()).isEqualTo(request)
            assertThat(mapper.readTree(mapper.writeValueAsString(actual)))
                .isEqualTo(mapper.readTree(json))
        }
    }

    @Test
    fun rejectsAmbiguousAndMissingTargets() {
        val mapper = jsonMapper()
        listOf(
                """{"step":"reply","targetText":"Hello","tweetId":"33"}""",
                """{"step":"quote"}""",
            )
            .forEach { json ->
                val body = mapper.readValue(json, jacksonTypeRef<Body>())
                assertThat(body.isValid()).isFalse()
                assertThat(mapper.readTree(mapper.writeValueAsString(body)))
                    .isEqualTo(mapper.readTree(json))
            }
    }
}
