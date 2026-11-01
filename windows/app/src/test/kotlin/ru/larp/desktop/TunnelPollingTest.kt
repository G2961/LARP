package ru.larp.desktop

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class TunnelPollingTest {
    @Test fun transientFailuresDoNotLoseTheServiceObserver() = runTest {
        var calls = 0
        var failures = 0
        var published = 0
        val job = backgroundScope.launch {
            pollTunnel(
                refresh = {
                    calls++
                    if (calls <= 2) error("temporary stats read failure")
                    published = calls
                },
                onFailure = { failures++ },
            )
        }
        runCurrent()
        advanceTimeBy(3_000)
        runCurrent()
        assertTrue(job.isActive)
        assertEquals(2, failures)
        assertEquals(4, published)
    }

    @Test fun cancellationStopsPollingInsteadOfBeingRetried() = runTest {
        var failures = 0
        val job = backgroundScope.launch {
            pollTunnel(refresh = { throw CancellationException("shutdown") }, onFailure = { failures++ })
        }
        runCurrent()
        advanceTimeBy(3_000)
        runCurrent()
        assertTrue(job.isCancelled)
        assertEquals(0, failures)
    }
}
