package ru.larp.desktop

import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class WarpSettingsTest {
    private class Fixture(scope: TestScope, auto: Boolean = true) {
        val status = MutableStateFlow<TunnelStatus>(TunnelStatus.Up)
        val endpoint = MutableStateFlow<String?>("162.159.192.1:500")
        val dns = MutableStateFlow<String?>(null)
        val customDns = MutableStateFlow("")
        val profile = Profile("test", "Test", if (auto) WarpRegistrar.AUTO_SOURCE else "imported",
            "[Interface]\nDNS = 1.1.1.1\n[Peer]\nEndpoint = 162.159.192.1:500")
        val store = mockk<ProfileStore>()
        val tunnel = mockk<ServiceTunnel>(relaxed = true)
        val vm: LarpViewModel
        init {
            every { tunnel.status } returns status
            every { tunnel.stats } returns MutableStateFlow(TunnelStats())
            every { store.profilesFlow } returns MutableStateFlow(listOf(profile))
            every { store.activeIdFlow } returns MutableStateFlow(profile.id)
            every { store.warpEndpointFlow } returns endpoint
            every { store.warpDnsFlow } returns dns
            every { store.warpDnsCustomFlow } returns customDns
            coEvery { store.setWarpEndpoint(any()) } coAnswers { endpoint.value = firstArg() }
            coEvery { store.setWarpDns(any()) } coAnswers { dns.value = firstArg() }
            coEvery { store.setWarpDnsCustom(any()) } coAnswers { customDns.value = firstArg<String>().trim() }
            coEvery { tunnel.connectWithFallback(any(), any(), any()) } coAnswers {
                status.value = TunnelStatus.Up
                firstArg<List<ServiceTunnel.ConnectAttempt>>().first()
            }
            coEvery { tunnel.disconnect() } coAnswers { status.value = TunnelStatus.Down }
            vm = LarpViewModel(scope.backgroundScope, store, tunnel, StandardTestDispatcher(scope.testScheduler))
        }
    }

    @Test fun endpointSelectionReconnectsUsingTheNewEndpoint() = runTest {
        val f = Fixture(this)
        runCurrent()
        f.vm.selectWarpEndpoint("engage.cloudflareclient.com:2408")
        runCurrent()
        coVerify(exactly = 1) { f.tunnel.connectWithFallback(match {
            it.first().endpoint == "engage.cloudflareclient.com:2408" && it.first().conf.contains("Endpoint = engage.cloudflareclient.com:2408")
        }, any(), any()) }
    }

    @Test fun unchangedSettingsDoNotRestartTheTunnel() = runTest {
        val f = Fixture(this)
        runCurrent()
        f.vm.selectWarpEndpoint(f.endpoint.value)
        f.vm.selectWarpDns(null)
        f.vm.setWarpDnsCustom("")
        runCurrent()
        coVerify(exactly = 0) { f.tunnel.connectWithFallback(any(), any(), any()) }
    }

    @Test fun customDnsChangeDoesNotRestartAnImportedTunnel() = runTest {
        val f = Fixture(this, auto = false)
        f.dns.value = WarpDns.CUSTOM_ID
        runCurrent()
        f.vm.setWarpDnsCustom("8.8.8.8")
        runCurrent()
        assertEquals("8.8.8.8", f.customDns.value)
        coVerify(exactly = 0) { f.tunnel.connectWithFallback(any(), any(), any()) }
    }

    @Test fun customDnsReconnectUsesTheSavedServers() = runTest {
        val f = Fixture(this)
        f.dns.value = WarpDns.CUSTOM_ID
        runCurrent()
        f.vm.setWarpDnsCustom("8.8.8.8, 1.0.0.1")
        runCurrent()
        coVerify(exactly = 1) { f.tunnel.connectWithFallback(match {
            it.first().conf.contains("DNS = 8.8.8.8, 1.0.0.1")
        }, any(), any()) }
    }

    @Test fun changingEndpointDuringConnectReplacesTheOldAttempt() = runTest {
        val f = Fixture(this)
        f.status.value = TunnelStatus.Down
        var starts = 0
        coEvery { f.tunnel.connectWithFallback(any(), any(), any()) } coAnswers {
            starts++
            if (starts == 1) {
                f.status.value = TunnelStatus.Connecting
                awaitCancellation()
            }
            f.status.value = TunnelStatus.Up
            firstArg<List<ServiceTunnel.ConnectAttempt>>().first()
        }
        runCurrent()
        f.vm.onToggle()
        runCurrent()
        f.vm.selectWarpEndpoint("engage.cloudflareclient.com:2408")
        runCurrent()
        assertEquals(2, starts)
        assertEquals(ToggleState.ON, f.vm.toggleState.value)
    }

    @Test fun rapidEndpointChangesAreSavedInOrderAndManualStopWins() = runTest {
        val f = Fixture(this)
        val saved = CompletableDeferred<Unit>()
        coEvery { f.store.setWarpEndpoint("engage.cloudflareclient.com:2408") } coAnswers {
            saved.await()
            f.endpoint.value = "engage.cloudflareclient.com:2408"
        }
        runCurrent()
        f.vm.selectWarpEndpoint("engage.cloudflareclient.com:2408")
        f.vm.selectWarpEndpoint("engage.cloudflareclient.com:4500")
        runCurrent()
        f.vm.onToggle()
        runCurrent()
        saved.complete(Unit)
        runCurrent()
        assertEquals("engage.cloudflareclient.com:4500", f.endpoint.value)
        assertEquals(ToggleState.OFF, f.vm.toggleState.value)
        coVerify(exactly = 0) { f.tunnel.connectWithFallback(any(), any(), any()) }
    }
}
