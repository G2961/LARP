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
}
