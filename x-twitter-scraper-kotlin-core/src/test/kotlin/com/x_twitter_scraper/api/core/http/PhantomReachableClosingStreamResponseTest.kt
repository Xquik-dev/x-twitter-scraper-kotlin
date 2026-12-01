// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

package com.x_twitter_scraper.api.core.http

import com.x_twitter_scraper.api.core.closeWhenPhantomReachable
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PhantomReachableClosingStreamResponseTest {

    @Test
    fun aReaderThatOutlivesItsResponseReadsEveryEventThroughAGarbageCollection() {
        val events = RecordedEvents("first", "second", "third")
        val iterator = PhantomReachableClosingStreamResponse(events).asSequence().iterator()

        assertThat(iterator.next()).isEqualTo("first")
        val collected = AtomicBoolean()
        closeWhenPhantomReachable(Any()) { collected.set(true) }
        collectGarbageUntil { collected.get() }
        Thread.sleep(100)

        assertThat(events.closed.get()).isFalse()
        assertThat(iterator.asSequence().toList()).containsExactly("second", "third")
    }

    @Test
    fun aResponseNobodyReadsClosesItsStreamAfterAGarbageCollection() {
        val events = RecordedEvents("first")
        PhantomReachableClosingStreamResponse(events).asSequence().iterator()

        collectGarbageUntil { events.closed.get() }

        assertThat(events.closed.get()).isTrue()
    }

    private class RecordedEvents(vararg val values: String) : StreamResponse<String> {

        val closed = AtomicBoolean()

        override fun asSequence(): Sequence<String> = values.asSequence()

        override fun close() = closed.set(true)
    }

    private fun collectGarbageUntil(done: () -> Boolean) {
        val deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(10)
        while (!done() && System.nanoTime() < deadline) {
            System.gc()
            Thread.sleep(10)
        }
    }
}
