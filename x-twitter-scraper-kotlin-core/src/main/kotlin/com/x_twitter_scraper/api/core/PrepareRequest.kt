// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.core

import com.x_twitter_scraper.api.core.http.HttpRequest
import com.x_twitter_scraper.api.errors.XTwitterScraperInvalidDataException

internal fun HttpRequest.prepare(
    clientOptions: ClientOptions,
    params: Params,
    security: SecurityOptions = SecurityOptions.all(),
): HttpRequest {
    if (pathSegments.any { it.isEmpty() || it == "." || it == ".." }) {
        throw XTwitterScraperInvalidDataException(
            "Path parameters must not be empty, `.` or `..`, found in $pathSegments."
        )
    }
    return toBuilder()
        .putAllQueryParams(clientOptions.queryParams)
        .replaceAllQueryParams(params._queryParams())
        .putAllHeaders(clientOptions.securityHeaders(security))
        .putAllHeaders(clientOptions.headers)
        .replaceAllHeaders(params._headers())
        .build()
}

internal suspend fun HttpRequest.prepareAsync(
    clientOptions: ClientOptions,
    params: Params,
    security: SecurityOptions = SecurityOptions.all(),
) = prepare(clientOptions, params, security)
