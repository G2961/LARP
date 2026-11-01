package ru.larp.desktop

import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class WatchdogIntegrationTest {
    private class Fixture(scope: TestScope, auto: Boolean = true) {
        val stats = MutableStateFlow(TunnelStats(txBytes = 0, endpoint = "162.159.192.1:500"))
        val status = MutableStateFlow<TunnelStatus>(TunnelStatus.Down)
        val tunnel = mockk<ServiceTunnel>(relaxed = true)
        val store = mockk<ProfileStore>()
        val profile = Profile("auto", "WARP", if (auto) WarpRegistrar.AUTO_SOURCE else "imported",
            WarpEndpoints.applyEndpoint(WarpRegistrar.buildConfig("test", "172.16.0.2", "2606:4700::1"), "162.159.192.1:500"))
        val vm: LarpViewModel
        init {
            every { tunnel.status } returns status
            every { tunnel.stats } returns stats
            every { store.profilesFlow } returns MutableStateFlow(listOf(profile))
            every { store.activeIdFlow } returns MutableStateFlow(profile.id)
            every { store.warpEndpointFlow } returns MutableStateFlow("162.159.192.1:500")
            every { store.warpDnsFlow } returns MutableStateFlow(null)
            every { store.warpDnsCustomFlow } returns MutableStateFlow("")
            coEvery { store.setWarpEndpoint(any()) } returns Unit
            every { tunnel.recoveryEndpoints(any(), any()) } answers { firstArg() }
            coEvery { tunnel.connectWithFallback(any(), any(), any()) } coAnswers {
                status.value = TunnelStatus.Up
                firstArg<List<ServiceTunnel.ConnectAttempt>>().first()
            }
            coEvery { tunnel.currentPayloadSnapshot() } coAnswers { stats.value }
            coEvery { tunnel.disconnect() } coAnswers { status.value = TunnelStatus.Down }
            vm = LarpViewModel(scope.backgroundScope, store, tunnel, StandardTestDispatcher(scope.testScheduler),
                monotonicMs = { scope.testScheduler.currentTime })
        }
    }

    @Test
    fun oneFailedDiagnosticNeverRestartsConnectedTunnel() = runTest {
        val f = Fixture(this)
        coEvery { f.tunnel.isDataChannelAlive(any()) } coAnswers { delay(1000); false }
        f.vm.onToggle()
        runCurrent()
        f.stats.value = f.stats.value.copy(txBytes = 5000)
        advanceTimeBy(11_000)
        runCurrent()
        coVerify(exactly = 1) { f.tunnel.connectWithFallback(any(), any(), any()) }
        coVerify(exactly = 0) { f.tunnel.logWatchdogReconnect(any()) }
        // Без подтверждённых входящих данных эндпоинт не запоминается.
        coVerify(exactly = 0) { f.store.setWarpEndpoint(any()) }
        advanceTimeBy(5_000)
        runCurrent()
        coVerify(exactly = 2) { f.tunnel.connectWithFallback(any(), any(), any()) }
        coVerify(exactly = 1) { f.tunnel.logWatchdogReconnect(any()) }
    }

    @Test
    fun realReceiveGrowthDuringFailedDiagnosticPreventsAutoReconnect() = runTest {
        val f = Fixture(this)
        coEvery { f.tunnel.isDataChannelAlive(any()) } coAnswers {
            delay(1000)
            f.stats.value = f.stats.value.copy(rxBytes = f.stats.value.rxBytes + 60)
            false
        }
        f.vm.onToggle()
        runCurrent()
        f.stats.value = f.stats.value.copy(txBytes = 5000)
        advanceTimeBy(25_000)
        runCurrent()
        coVerify(exactly = 1) { f.tunnel.connectWithFallback(any(), any(), any()) }
        coVerify(exactly = 0) { f.tunnel.logWatchdogReconnect(any()) }
    }

    @Test
    fun endpointIsRememberedOnlyAfterPayloadActuallyFlows() = runTest {
        val f = Fixture(this)
        coEvery { f.tunnel.connectWithFallback(any(), any(), any()) } coAnswers {
            f.status.value = TunnelStatus.Up
            ServiceTunnel.ConnectAttempt("engage.cloudflareclient.com:4500", "[Interface]\n[Peer]")
        }
        f.vm.onToggle()
        runCurrent()
        coVerify(exactly = 0) { f.store.setWarpEndpoint(any()) }
        f.stats.value = f.stats.value.copy(rxBytes = 1200)
        advanceTimeBy(2_000)
        runCurrent()
        coVerify(exactly = 1) { f.store.setWarpEndpoint("engage.cloudflareclient.com:4500") }
    }

    @Test fun deadImportedTunnelRetriesItsOriginalConfig() = runTest {
        val f = Fixture(this, auto = false)
        coEvery { f.tunnel.isDataChannelAlive(any()) } returns false
        f.vm.onToggle()
        runCurrent()
        f.stats.value = f.stats.value.copy(txBytes = 5000)
        advanceTimeBy(15_000)
        runCurrent()
        coVerify(exactly = 2) { f.tunnel.connectWithFallback(match { it.single().conf == f.profile.text }, any(), any()) }
    }

    @Test fun manualStopDuringProbeCannotBeUndoneByItsLateResult() = runTest {
        val f = Fixture(this)
        val probe = CompletableDeferred<Boolean>()
        coEvery { f.tunnel.isDataChannelAlive(any()) } coAnswers { probe.await() }
        f.vm.onToggle()
        runCurrent()
        f.stats.value = f.stats.value.copy(txBytes = 5000)
        advanceTimeBy(10_000)
        runCurrent()
        f.vm.onToggle()
        runCurrent()
        probe.complete(false)
        advanceTimeBy(20_000)
        runCurrent()
        coVerify(exactly = 1) { f.tunnel.connectWithFallback(any(), any(), any()) }
        assertEquals(ToggleState.OFF, f.vm.toggleState.value)
    }

    @Test fun restoredWarpSessionCanRecoverWithoutRememberedStartAttempt() = runTest {
        val f = Fixture(this)
        coEvery { f.tunnel.isDataChannelAlive(any()) } returns false
        f.status.value = TunnelStatus.Up
        runCurrent()
        f.stats.value = f.stats.value.copy(txBytes = 5000)
        advanceTimeBy(15_000)
        runCurrent()
        coVerify(exactly = 1) { f.tunnel.connectWithFallback(any(), any(), any()) }
    }
}
