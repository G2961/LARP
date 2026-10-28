package ru.larp.warp.tunnel

import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.withContext
import org.junit.Assert.*
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class TunnelCommandQueueTest {
    @Test fun replacementWaitsForCleanupAndServiceDestruction() = runTest {
        val queue = TunnelCommandQueue(backgroundScope)
        val destroyed = CompletableDeferred<Unit>()
        val events = mutableListOf<String>()
        backgroundScope.launch {
            queue.run {
                try { events += "old UP"; awaitCancellation() }
                finally {
                    withContext(NonCancellable) {
                        events += "DOWN requested"
                        destroyed.await()
                        events += "onDestroy"
                    }
                }
            }
        }
        runCurrent()
        backgroundScope.launch { queue.run { events += "new UP" } }
        runCurrent()
        assertEquals(listOf("old UP", "DOWN requested"), events)
        destroyed.complete(Unit)
        runCurrent()
        assertEquals(listOf("old UP", "DOWN requested", "onDestroy", "new UP"), events)
    }

    @Test fun rapidStopStartDoesNotBreakCleanupChain() = runTest {
        val queue = TunnelCommandQueue(backgroundScope)
        val cleanup = CompletableDeferred<Unit>()
        val events = mutableListOf<String>()
        backgroundScope.launch {
            queue.run {
                try { awaitCancellation() }
                finally { withContext(NonCancellable) { cleanup.await(); events += "cleanup" } }
            }
        }
        runCurrent()
        backgroundScope.launch { queue.run { events += "intermediate stop" } }
        runCurrent()
        backgroundScope.launch { queue.run { events += "latest start" } }
        runCurrent()
        assertTrue(events.isEmpty())
        cleanup.complete(Unit)
        runCurrent()
        assertEquals(listOf("cleanup", "latest start"), events)
    }

    @Test fun staleNetworkEventCannotUndoManualStop() = runTest {
        val queue = TunnelCommandQueue(backgroundScope)
        queue.run { }
        val oldSession = queue.generation()
        queue.run { }
        assertNull(queue.recover(oldSession) { fail("stale recovery") })
    }

    @Test fun watchdogCannotOverlapConnectOrAnotherRecovery() = runTest {
        val queue = TunnelCommandQueue(backgroundScope)
        val first = backgroundScope.launch { queue.run { awaitCancellation() } }
        runCurrent()
        assertNull(queue.recover(queue.generation()) { fail("overlapping recovery") })
        first.cancel()
        runCurrent()
        val token = queue.generation()
        assertNotNull(queue.recover(token) { awaitCancellation() })
        assertNull(queue.recover(token) { fail("duplicate recovery") })
    }

    @Test fun cancellingScanWaitsBeforeNewTunnelAndDoesNotPublishLateResult() = runTest {
        val queue = TunnelCommandQueue(backgroundScope)
        val destroyed = CompletableDeferred<Unit>()
        val events = mutableListOf<String>()
        backgroundScope.launch {
            queue.run {
                try { awaitCancellation(); events += "stale scan result" }
                finally { withContext(NonCancellable) { destroyed.await(); events += "probe DOWN" } }
            }
        }
        runCurrent()
        backgroundScope.launch { queue.run { events += "user UP" } }
        runCurrent()
        destroyed.complete(Unit)
        runCurrent()
        assertEquals(listOf("probe DOWN", "user UP"), events)
    }
}
