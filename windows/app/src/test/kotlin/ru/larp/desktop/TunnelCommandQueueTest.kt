package ru.larp.desktop

import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.withContext
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlinx.coroutines.ExperimentalCoroutinesApi

@OptIn(ExperimentalCoroutinesApi::class)
class TunnelCommandQueueTest {
    @Test
    fun replacementWaitsForCancellationCleanup() = runTest {
        val queue = TunnelCommandQueue(backgroundScope)
        val cleanup = CompletableDeferred<Unit>()
        val events = mutableListOf<String>()
        queue.replace {
            try {
                events += "connecting"
                awaitCancellation()
            } finally {
                withContext(NonCancellable) {
                    cleanup.await()
                    events += "cleanup"
                }
            }
        }
        queue.replace { events += "reconnect" }
        runCurrent()
        assertEquals(listOf("connecting"), events)
        cleanup.complete(Unit)
        runCurrent()
        assertEquals(listOf("connecting", "cleanup", "reconnect"), events)
    }

    @Test
    fun cancellingAnIntermediateWaitDoesNotBypassTheStop() = runTest {
        val queue = TunnelCommandQueue(backgroundScope)
        val stopped = CompletableDeferred<Unit>()
        val events = mutableListOf<String>()
        queue.replace {
            withContext(NonCancellable) {
                stopped.await()
                events += "stopped"
            }
        }
        queue.replace { events += "obsolete start" }
        queue.replace { events += "latest start" }
        runCurrent()
        assertEquals(emptyList(), events)
        stopped.complete(Unit)
        runCurrent()
        assertEquals(listOf("stopped", "latest start"), events)
    }
}
