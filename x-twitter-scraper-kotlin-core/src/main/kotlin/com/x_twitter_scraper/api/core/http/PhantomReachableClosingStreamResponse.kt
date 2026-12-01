// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.core.http

import com.x_twitter_scraper.api.core.closeWhenPhantomReachable
import com.x_twitter_scraper.api.core.reachabilityFence

internal class PhantomReachableClosingStreamResponse<T>(
    private val streamResponse: StreamResponse<T>
) : StreamResponse<T> {

    private val reachabilityTracker = Any()

    init {
        closeWhenPhantomReachable(reachabilityTracker, streamResponse)
    }

    override fun asSequence(): Sequence<T> {
        val sequence = streamResponse.asSequence()
        val tracker = reachabilityTracker
        return Sequence { TrackedIterator(sequence.iterator(), tracker) }
    }

    override fun close() = streamResponse.close()
}

private class TrackedIterator<T>(
    private val iterator: Iterator<T>,
    private val reachabilityTracker: Any,
) : Iterator<T> {

    override fun hasNext(): Boolean {
        val hasNext = iterator.hasNext()
        reachabilityFence(reachabilityTracker)
        return hasNext
    }

    override fun next(): T {
        val next = iterator.next()
        reachabilityFence(reachabilityTracker)
        return next
    }
}
