package ru.larp.desktop

import com.sun.jna.Platform
import com.sun.jna.platform.win32.IPHlpAPI
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class TrafficAndWatchdogTest {
    @Test
    fun statsUseOnlyPayloadAndDoNotSwitchToStaleHelperSample() {
        val tracker = PayloadTrafficAccounting()
        tracker.reset()
        assertEquals(PayloadTotals(0, 1100), tracker.sample(InterfaceTraffic(1, 0, 1100), null))
        assertEquals(PayloadTotals(900, 1200), tracker.sample(InterfaceTraffic(1, 900, 1200), TunnelStats(rxBytes = 10, txBytes = 100)))
        assertEquals(PayloadTotals(900, 1200), tracker.sample(null, TunnelStats(rxBytes = 0, txBytes = 0)))
        assertEquals(PayloadTotals(1000, 1500), tracker.sample(InterfaceTraffic(1, 1000, 1500), null))
    }

    @Test
    fun noMeasurementDoesNotInventHandshakeOrJunkBytes() {
        val tracker = PayloadTrafficAccounting()
        tracker.reset()
        assertEquals(PayloadTotals(), tracker.sample(null, null))
        assertEquals("WAITING", tracker.sourceName())
        assertEquals(PayloadTotals(92, 1100), tracker.sample(InterfaceTraffic(1, 92, 1100), null))
        assertEquals("INTERFACE", tracker.sourceName())
    }

    @Test
    fun oldAdapterBaselineAndInternalCounterResetAreAccountedWithinSession() {
        val tracker = PayloadTrafficAccounting()
        tracker.reset(InterfaceTraffic(1, 10000, 20000))
        assertEquals(PayloadTotals(100, 200), tracker.sample(InterfaceTraffic(1, 10100, 20200), null))
        assertEquals(PayloadTotals(120, 240), tracker.sample(InterfaceTraffic(1, 20, 40), null))
        tracker.reset(InterfaceTraffic(1, 10100, 20200))
        assertEquals(PayloadTotals(30, 50), tracker.sample(InterfaceTraffic(2, 30, 50), null))
    }

    @Test
    fun helperFallbackIsOneStableSourceAndResetsOnNewConnection() {
        val tracker = PayloadTrafficAccounting()
        assertEquals(PayloadTotals(900, 1100), tracker.sample(null, TunnelStats(rxBytes = 900, txBytes = 1100)))
        assertEquals(PayloadTotals(1000, 1200), tracker.sample(InterfaceTraffic(1, 100000, 200000), TunnelStats(rxBytes = 1000, txBytes = 1200)))
        tracker.reset()
        assertEquals(PayloadTotals(), tracker.sample(null, null))
    }

    @Test
    fun idleConnectionIsNotRestartedAndInitialStabilizationHasGrace() {
        assertEquals(ProbeLevel.NONE, DataChannelMonitor(0, TunnelStats()).probeLevel(6000, TunnelStats(txBytes = 5000)))
        assertEquals(ProbeLevel.NONE, DataChannelMonitor(0, TunnelStats()).probeLevel(20000, TunnelStats()))
        assertEquals(ProbeLevel.FULL, DataChannelMonitor(0, TunnelStats()).probeLevel(20000, TunnelStats(txBytes = 5000)))
        // Пассивный туннель проверяется дёшево и периодически.
        assertEquals(ProbeLevel.LIGHT, DataChannelMonitor(0, TunnelStats()).probeLevel(30000, TunnelStats()))
    }

    @Test
    fun oneFailedProbeDoesNotRestartAndSecondFailureMustWaitForCooldown() {
        val stats = TunnelStats(txBytes = 5000)
        val monitor = DataChannelMonitor(0, TunnelStats())
        assertEquals(ProbeLevel.FULL, monitor.probeLevel(10000, stats))
        assertFalse(monitor.finishProbe(11000, 0, stats, false))
        assertEquals(ProbeLevel.NONE, monitor.probeLevel(12000, stats))
        assertEquals(ProbeLevel.FULL, monitor.probeLevel(14000, stats))
        assertTrue(monitor.finishProbe(15000, 0, stats, false))
    }

    @Test
    fun tinyReceivedPayloadOrTrafficDuringProbeCancelsFalseFailure() {
        val monitor = DataChannelMonitor(0, TunnelStats())
        val stats = TunnelStats(txBytes = 5000)
        assertFalse(monitor.finishProbe(11000, 0, stats, false))
        assertEquals(ProbeLevel.NONE, monitor.probeLevel(14000, stats.copy(rxBytes = 60)))
        assertEquals(0, monitor.failureCount())
        assertFalse(monitor.finishProbe(20000, 60, stats.copy(rxBytes = 900), false))
        assertEquals(0, monitor.failureCount())
    }

    @Test
    fun successfulTcpProbeIsEnoughEvenIfHttpTraceIsBlocked() {
        val monitor = DataChannelMonitor(0, TunnelStats())
        assertFalse(monitor.finishProbe(11000, 0, TunnelStats(txBytes = 5000), true))
        assertEquals(0, monitor.failureCount())
    }

    @Test
    fun noAlternativeEndpointBacksOffInsteadOfTightLoopingProbes() {
        val monitor = DataChannelMonitor(0, TunnelStats())
        assertEquals(ProbeLevel.FULL, monitor.probeLevel(10000, TunnelStats(txBytes = 5000)))
        assertFalse(monitor.finishProbe(11000, 0, TunnelStats(txBytes = 5000), false))
        assertEquals(ProbeLevel.FULL, monitor.probeLevel(14000, TunnelStats(txBytes = 5000)))
        assertTrue(monitor.finishProbe(15000, 0, TunnelStats(txBytes = 5000), false))
        // Нет альтернативного эндпоинта: проверка откладывается, а не крутится по кругу.
        monitor.defer(16000, 30_000)
        assertEquals(0, monitor.failureCount())
        assertEquals(ProbeLevel.NONE, monitor.probeLevel(45_000, TunnelStats(txBytes = 9000)))
    }

    @Test
    fun knownHostnameAliasAndLiteralAreNotAlternatedAsDifferentRecoveryNodes() {
        val aliases = ObservedEndpointAliases { 0 }
        aliases.record("engage.cloudflareclient.com:500", "162.159.192.1:500")
        aliases.record("engage.cloudflareclient.com:4500", "162.159.192.1:4500")
        assertEquals(listOf("162.159.192.1:1701", "engage.cloudflareclient.com:4500"),
            aliases.recoveryOrder(listOf("162.159.192.1:500", "162.159.192.1:1701", "engage.cloudflareclient.com:4500", "162.159.192.1:4500"),
                "engage.cloudflareclient.com:500", "162.159.192.1:500"))
    }

    @Test
    fun unknownOrExpiredDnsAliasIsNotGuessedOrPermanentlyBlacklisted() {
        var now = 0L
        val aliases = ObservedEndpointAliases { now }
        aliases.record("engage.cloudflareclient.com:500", "162.159.192.1:500")
        now = 600001
        assertEquals(listOf("engage.cloudflareclient.com:500"),
            aliases.recoveryOrder(listOf("engage.cloudflareclient.com:500"), "162.159.192.1:500", "162.159.192.1:500"))
    }

    @Test
    fun interfaceCounterBindingMatchesWindowsAbiAndMissingAliasIsUnavailable() {
        if (!Platform.isWindows()) return
        assertEquals(1352, IPHlpAPI.MIB_IF_ROW2().size())
        assertNull(WindowsInterfaceTraffic("LARP-no-such-interface-test").read())
    }

    @Test
    fun localReadOnlyInterfaceSamplingWorksWithoutTouchingVpn() {
        org.junit.Assume.assumeTrue(Platform.isWindows() && System.getenv("LARP_NATIVE_SERVICE_TEST") == "1")
        // Existing physical interface, read-only IP Helper query only.
        val traffic = WindowsInterfaceTraffic("Ethernet 4").read()
        kotlin.test.assertNotNull(traffic)
        assertTrue(traffic.identity != 0L)
        assertTrue(traffic.rxBytes >= 0 && traffic.txBytes >= 0)
    }

    @Test
    fun diagnosticTcpSourceUsesTunnelAddressNotDnsOrEndpoint() {
        assertEquals("10.8.1.5", tunnelProbeIpv4("[Interface]\nAddress = 2606:4700::1/128, 10.8.1.5/32\nDNS = 1.1.1.1\n[Peer]\nEndpoint = 45.80.229.25:500"))
        assertEquals("172.16.0.2", tunnelProbeIpv4("[Interface]\n address = 172.16.0.2 # note\n"))
        assertNull(tunnelProbeIpv4("Address = 127.0.0.1/32"))
        assertNull(tunnelProbeIpv4("Address = 0.0.0.0/0"))
        assertNull(tunnelProbeIpv4("Address = 999.16.0.2/32"))
        assertNull(tunnelProbeIpv4("DNS = 1.1.1.1\nEndpoint = 162.159.192.1:500"))
    }

    @Test
    fun delayedHelperFileCannotUndoAcceptedHandshakeMetadata() {
        val accepted = TunnelStats(lastHandshakeSec = 100, endpoint = "162.159.192.1:500")
        val stale = TunnelStats(rxBytes = 0, txBytes = 10, lastHandshakeSec = 0)
        val merged = mergeSessionMetadata(stale, accepted)
        assertEquals(100, merged.lastHandshakeSec)
        assertEquals(accepted.endpoint, merged.endpoint)
        assertEquals(accepted, mergeSessionMetadata(null, accepted))
    }
}
