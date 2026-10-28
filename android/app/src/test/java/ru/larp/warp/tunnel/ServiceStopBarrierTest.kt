package ru.larp.warp.tunnel

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.async
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ServiceStopBarrierTest {
    @Test fun downDoesNotMeanServiceIsDestroyed() = runTest {
        var destroyed = false
        val wait = async { awaitServiceStop { destroyed } }
        runCurrent()
        advanceTimeBy(1_000)
        assertFalse(wait.isCompleted)
        destroyed = true
        advanceTimeBy(25)
        runCurrent()
        wait.await()
    }

    @Test fun missingDestructionFailsInsteadOfStartingOverOldService() = runTest {
        var started = false
        try {
            awaitServiceStop(timeoutMs = 100) { false }
            started = true
            fail("expected timeout")
        } catch (_: TimeoutCancellationException) { }
        assertFalse(started)
    }
}
