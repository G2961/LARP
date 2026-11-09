package ru.larp.warp.tunnel

import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class TunnelMonitorTest {
    private class Fixture(private val scope: TestScope) {
        var sample: TunnelSample? = TunnelSample(100, 100, 1, false)
        val published = mutableListOf<TunnelSample>()
        val missingReports = mutableListOf<Int>()
        var recoveries = 0
        var acceptRecovery = false
        var current = true
        var probe: suspend () -> Boolean = { false }
        var periodicProbeMs: Long? = null
        var trustIncomingTraffic = true

        fun start(): Job = scope.backgroundScope.launch {
            TunnelMonitor(
                nowMs = { scope.testScheduler.currentTime },
                read = { sample },
                isCurrent = { current },
                publish = { published += it },
                probeAlive = { probe() },
                recover = { recoveries++; acceptRecovery },
                healthy = {}, unhealthy = {},
                missingStats = { missingReports += it },
                periodicProbeMs = periodicProbeMs,
                trustIncomingTraffic = trustIncomingTraffic,
            ).run()
        }
    }

    @Test fun warpKeepalivesCannotHideBrokenDataChannel() = runTest {
        val f = Fixture(this)
        f.periodicProbeMs = 30_000L
        f.trustIncomingTraffic = false
        f.acceptRecovery = true
        val probe = CompletableDeferred<Boolean>()
        f.probe = { probe.await() }
        f.start()
        repeat(31) { i ->
            f.sample = TunnelSample(100L + i * 32, 100L + i * 100, 1, false)
            advanceTimeBy(1_000)
            runCurrent()
        }
        f.sample = f.sample!!.copy(rxBytes = 5_000)
        probe.complete(false)
        advanceTimeBy(1_000)
        runCurrent()
        assertEquals(1, f.recoveries)
    }

    @Test fun periodicWarpProbeSuccessDoesNotReconnect() = runTest {
        val f = Fixture(this)
        f.periodicProbeMs = 30_000L
        f.trustIncomingTraffic = false
        var probes = 0
        f.probe = { probes++; true }
        f.start()
        advanceTimeBy(65_000)
        runCurrent()
        assertEquals(2, probes)
        assertEquals(0, f.recoveries)
    }

    @Test fun firstSampleIsImmediateAndStatsContinueDuringStartupGrace() = runTest {
        val f = Fixture(this)
        f.start()
        runCurrent()
        assertEquals(100L, f.published.single().rxBytes)
        repeat(3) {
            f.sample = f.sample!!.copy(rxBytes = 200L + it)
            advanceTimeBy(1_000)
            runCurrent()
        }
        assertEquals(4, f.published.size)
        assertEquals(202L, f.published.last().rxBytes)
        assertEquals(0, f.recoveries)
    }

    @Test fun refusedRecoveryKeepsSamplingAndRetriesUntilAccepted() = runTest {
        val f = Fixture(this)
        f.sample = f.sample!!.copy(backendDown = true)
        val job = f.start()
        runCurrent()
        assertEquals(1, f.recoveries)
        advanceTimeBy(1_000)
        runCurrent()
        assertTrue(job.isActive)
        assertEquals(2, f.published.size)
        assertEquals(2, f.recoveries)
        f.acceptRecovery = true
        advanceTimeBy(1_000)
        runCurrent()
        assertEquals(3, f.recoveries)
        assertTrue(job.isCompleted)
    }

    @Test fun slowProbeDoesNotFreezeStatsAndIncomingTrafficVetoesTimeout() = runTest {
        val f = Fixture(this)
        val probe = CompletableDeferred<Boolean>()
        f.probe = { probe.await() }
        f.start()
        advanceTimeBy(5_000)
        runCurrent()
        f.sample = f.sample!!.copy(txBytes = 2_000)
        advanceTimeBy(15_000)
        runCurrent()
        val before = f.published.size
        advanceTimeBy(3_000)
        runCurrent()
        assertEquals(before + 3, f.published.size)
        f.sample = f.sample!!.copy(rxBytes = 101)
        probe.complete(false)
        advanceTimeBy(1_000)
        runCurrent()
        assertEquals(0, f.recoveries)
    }

    @Test fun absentStatsAreNotPublishedAsZerosAndDeadBackendIsRecovered() = runTest {
        val f = Fixture(this)
        f.sample = null
        f.acceptRecovery = true
        val job = f.start()
        advanceTimeBy(31_000)
        runCurrent()
        assertTrue(f.published.isEmpty())
        assertEquals(listOf(30), f.missingReports)
        assertEquals(1, f.recoveries)
        assertTrue(job.isCompleted)
    }

    @Test fun staleSessionCannotPublishOrRecoverAfterManualCommand() = runTest {
        val f = Fixture(this)
        val job = f.start()
        runCurrent()
        f.current = false
        f.sample = f.sample!!.copy(backendDown = true)
        advanceTimeBy(1_000)
        runCurrent()
        assertEquals(1, f.published.size)
        assertEquals(0, f.recoveries)
        assertTrue(job.isCompleted)
    }

    @Test fun receivedTrafficAfterMissingStatsVetoesAFailedProbe() = runTest {
        val f = Fixture(this)
        val probe = CompletableDeferred<Boolean>()
        f.probe = { probe.await() }
        f.start()
        runCurrent()
        f.sample = null
        advanceTimeBy(31_000)
        runCurrent()
        assertEquals(listOf(30), f.missingReports)
        f.sample = TunnelSample(200, 200, 1, false)
        probe.complete(false)
        advanceTimeBy(1_000)
        runCurrent()
        assertEquals(200L, f.published.last().rxBytes)
        assertEquals(0, f.recoveries)
    }
}
