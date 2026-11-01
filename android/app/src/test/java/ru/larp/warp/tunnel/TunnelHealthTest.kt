package ru.larp.warp.tunnel

import org.junit.Assert.*
import org.junit.Test

class TunnelHealthTest {
    @Test fun peerHandshakeMillisecondsAreConvertedAndAllPeersAreConsidered() {
        assertEquals(1_700_000_001L, latestHandshakeSeconds(0, listOf(0, 1_700_000_001_999L)))
        assertEquals(1_700_000_002L, latestHandshakeSeconds(1_700_000_002L, emptyList()))
    }
    @Test fun requiresActualHandshakeTimestamp() {
        assertFalse(handshakeConfirmed(-3))
        assertFalse(handshakeConfirmed(0))
        assertTrue(handshakeConfirmed(1_700_000_000L))
    }

    @Test fun idleAndKeepaliveTrafficDoNotTriggerRecovery() {
        assertFalse(needsRecovery(0, 60_000, false))
        assertFalse(needsRecovery(32, 60_000, false))
        assertFalse(needsRecovery(511, 60_000, false))
    }

    @Test fun successfulProbeAlwaysVetoesRecoveryEvenAfterManySuspicions() {
        repeat(10) { assertFalse(needsRecovery(10_000, 60_000, true)) }
    }

    @Test fun shortSilenceIsNotDeadButSustainedUnansweredTrafficIs() {
        assertFalse(needsRecovery(512, 2_500, false))
        assertTrue(needsRecovery(512, 15_000, false))
    }

    @Test fun trafficWindowRequiresSustainedUnansweredData() {
        val window = TrafficWindow(0, 100, 100)
        assertFalse(window.suspicious(14_999, 100, 612))
        assertTrue(window.suspicious(15_000, 100, 612))
        assertFalse(window.suspicious(16_000, 101, 700))
        assertFalse(window.suspicious(30_999, 101, 1300))
        assertTrue(window.suspicious(31_000, 101, 1300))
    }

    @Test fun keepalivesDoNotAccumulateAcrossIdleWindows() {
        val window = TrafficWindow(0, 100, 100)
        repeat(100) { i -> assertFalse(window.suspicious((i + 1) * 25_000L, 100, 100 + (i + 1) * 32L)) }
    }

    @Test fun counterResetStartsANewWindow() {
        val window = TrafficWindow(0, 1000, 1000)
        assertFalse(window.suspicious(15_000, 10, 10))
        assertFalse(window.suspicious(29_999, 10, 1000))
        assertTrue(window.suspicious(30_000, 10, 1000))
    }

    @Test fun recoveryBudgetResetsAfterStableOperationForRepeatedOutages() {
        val budget = RecoveryBudget()
        repeat(10) { outage ->
            val now = outage * 100_000L
            assertEquals(0, budget.nextStage())
            assertEquals(1, budget.nextStage())
            assertEquals(2, budget.nextStage())
            assertNull(budget.nextStage())
            budget.connected(now)
            budget.healthy(now + 59_999)
            assertNull(budget.nextStage())
            budget.healthy(now + 60_000)
        }
    }

    @Test fun unstableTunnelDoesNotRegainRecoveryBudget() {
        val budget = RecoveryBudget()
        budget.nextStage()
        budget.connected(0)
        budget.unhealthy(59_000)
        budget.healthy(60_000)
        assertEquals(1, budget.nextStage())
    }
}
