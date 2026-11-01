package ru.larp.desktop

import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.withContext
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class LarpViewModelTest {
    private class Fixture(scope: TestScope, initialStatus: TunnelStatus) {
        val status = MutableStateFlow(initialStatus)
        val tunnel = mockk<ServiceTunnel>()
        val store = mockk<ProfileStore>()
        val profile = Profile("test", "Test", "imported", "[Interface]\n[Peer]\nEndpoint = 192.0.2.1:500")
        val vm: LarpViewModel

        init {
            every { tunnel.status } returns status
            every { tunnel.stats } returns MutableStateFlow(TunnelStats())
            every { store.profilesFlow } returns MutableStateFlow(listOf(profile))
            every { store.activeIdFlow } returns MutableStateFlow(profile.id)
            every { store.warpEndpointFlow } returns MutableStateFlow(null)
            every { store.warpDnsFlow } returns MutableStateFlow(null)
            every { store.warpDnsCustomFlow } returns MutableStateFlow("")
            coEvery { tunnel.disconnect() } coAnswers { status.value = TunnelStatus.Down }
            coEvery { tunnel.connectWithFallback(any(), any(), any()) } coAnswers {
                status.value = TunnelStatus.Up
                firstArg<List<ServiceTunnel.ConnectAttempt>>().first()
            }
            vm = LarpViewModel(scope.backgroundScope, store, tunnel, StandardTestDispatcher(scope.testScheduler),
                monotonicMs = { scope.testScheduler.currentTime })
        }
    }

    @Test
    fun reconnectDuringStopIsNotDroppedOrResetByOldDownStatus() = runTest {
        val f = Fixture(this, TunnelStatus.Up)
        val stop = CompletableDeferred<Unit>()
        val handshake = CompletableDeferred<Unit>()
        coEvery { f.tunnel.disconnect() } coAnswers {
            stop.await()
            f.status.value = TunnelStatus.Down
        }
        coEvery { f.tunnel.connectWithFallback(any(), any(), any()) } coAnswers {
            f.status.value = TunnelStatus.Connecting
            handshake.await()
            f.status.value = TunnelStatus.Up
            firstArg<List<ServiceTunnel.ConnectAttempt>>().first()
        }
        runCurrent()
        assertEquals(ToggleState.ON, f.vm.toggleState.value)
        f.vm.onToggle()
        runCurrent()
        f.vm.onToggle()
        runCurrent()
        coVerify(exactly = 0) { f.tunnel.connectWithFallback(any(), any(), any()) }
        stop.complete(Unit)
        runCurrent()
        coVerify(exactly = 1) { f.tunnel.connectWithFallback(any(), any(), any()) }
        assertEquals(ToggleState.CONNECTING, f.vm.toggleState.value)
        handshake.complete(Unit)
        runCurrent()
        assertEquals(ToggleState.ON, f.vm.toggleState.value)
    }

    @Test
    fun rapidOffOnOffOnKeepsOnlyTheLatestStartAfterStop() = runTest {
        val f = Fixture(this, TunnelStatus.Up)
        val stop = CompletableDeferred<Unit>()
        coEvery { f.tunnel.disconnect() } coAnswers {
            stop.await()
            f.status.value = TunnelStatus.Down
        }
        runCurrent()
        repeat(4) { f.vm.onToggle() }
        runCurrent()
        coVerify(exactly = 0) { f.tunnel.connectWithFallback(any(), any(), any()) }
        stop.complete(Unit)
        runCurrent()
        coVerify(exactly = 1) { f.tunnel.disconnect() }
        coVerify(exactly = 1) { f.tunnel.connectWithFallback(any(), any(), any()) }
        assertEquals(ToggleState.ON, f.vm.toggleState.value)
    }

    @Test
    fun stopWaitsForCancelledConnectBeforeTouchingTheService() = runTest {
        val f = Fixture(this, TunnelStatus.Down)
        val cleanup = CompletableDeferred<Unit>()
        coEvery { f.tunnel.connectWithFallback(any(), any(), any()) } coAnswers {
            f.status.value = TunnelStatus.Connecting
            try {
                awaitCancellation()
            } finally {
                withContext(NonCancellable) { cleanup.await() }
            }
        }
        runCurrent()
        f.vm.onToggle()
        runCurrent()
        f.vm.onToggle()
        runCurrent()
        coVerify(exactly = 0) { f.tunnel.disconnect() }
        cleanup.complete(Unit)
        runCurrent()
        coVerify(exactly = 1) { f.tunnel.disconnect() }
        assertEquals(ToggleState.OFF, f.vm.toggleState.value)
    }

    @Test
    fun failedConnectShowsErrorAndAllowsRetry() = runTest {
        val f = Fixture(this, TunnelStatus.Down)
        coEvery { f.tunnel.connectWithFallback(any(), any(), any()) } coAnswers {
            f.status.value = TunnelStatus.Failed("test handshake timeout")
            null
        }
        runCurrent()
        f.vm.onToggle()
        runCurrent()
        assertEquals(ToggleState.OFF, f.vm.toggleState.value)
        assertEquals("test handshake timeout", f.vm.errorMessage.value)
        coEvery { f.tunnel.connectWithFallback(any(), any(), any()) } coAnswers {
            f.status.value = TunnelStatus.Up
            firstArg<List<ServiceTunnel.ConnectAttempt>>().first()
        }
        f.vm.onToggle()
        runCurrent()
        assertEquals(ToggleState.ON, f.vm.toggleState.value)
    }

    @Test fun unexpectedServiceStopRestartsTheSameImportedConfig() = runTest {
        val f = Fixture(this, TunnelStatus.Up)
        runCurrent()
        f.status.value = TunnelStatus.Down
        runCurrent()
        coVerify(exactly = 1) { f.tunnel.connectWithFallback(match { it.single().conf == f.profile.text }, any(), any()) }
        assertEquals(ToggleState.ON, f.vm.toggleState.value)
    }

    @Test fun automaticServiceRestartsAreBoundedAndManualRetryResetsBudget() = runTest {
        val f = Fixture(this, TunnelStatus.Up)
        runCurrent()
        repeat(4) {
            f.status.value = TunnelStatus.Down
            runCurrent()
        }
        coVerify(exactly = 3) { f.tunnel.connectWithFallback(any(), any(), any()) }
        assertEquals(ToggleState.OFF, f.vm.toggleState.value)
        f.vm.onToggle()
        runCurrent()
        assertEquals(ToggleState.ON, f.vm.toggleState.value)
        f.status.value = TunnelStatus.Down
        runCurrent()
        coVerify(exactly = 5) { f.tunnel.connectWithFallback(any(), any(), any()) }
    }

    @Test fun stableTunnelRegainsBudgetForLaterServiceOutages() = runTest {
        val f = Fixture(this, TunnelStatus.Up)
        coEvery { f.tunnel.isDataChannelAlive(any()) } returns true
        coEvery { f.tunnel.currentPayloadSnapshot() } returns TunnelStats()
        every { f.tunnel.logDataChannelDecision(any(), any(), any(), any(), any(), any()) } returns Unit
        runCurrent()
        repeat(3) {
            f.status.value = TunnelStatus.Down
            runCurrent()
        }
        advanceTimeBy(61_000)
        runCurrent()
        f.status.value = TunnelStatus.Down
        runCurrent()
        coVerify(exactly = 4) { f.tunnel.connectWithFallback(any(), any(), any()) }
        assertEquals(ToggleState.ON, f.vm.toggleState.value)
    }
}
