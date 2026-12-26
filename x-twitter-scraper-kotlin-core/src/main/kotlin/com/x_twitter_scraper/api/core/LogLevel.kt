// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.core

/** The level at which to log request and response information. */
enum class LogLevel {
    /** No logging. */
    OFF,
    /** Minimal request and response summary logs. No headers or bodies are logged. */
    INFO,
    /** [INFO] logs plus details about request failures. */
    ERROR,
    /**
     * Request and response metadata logs, including method, path, query parameter names, status,
     * duration, header names, and body size. Values outside the built-in header list and all query
     * values show as `██`, and bodies are omitted.
     */
    DEBUG;

    /** Returns whether this level is at or higher than the given [level]. */
    fun shouldLog(level: LogLevel): Boolean = ordinal >= level.ordinal

    companion object {

        /** Returns a [LogLevel] based on the `X_TWITTER_SCRAPER_LOG` environment variable. */
        fun fromEnv() =
            when (System.getenv("X_TWITTER_SCRAPER_LOG")?.lowercase()) {
                "info" -> INFO
                "error" -> ERROR
                "debug" -> DEBUG
                else -> OFF
            }
    }
}
