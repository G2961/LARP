package ru.larp.desktop

import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.ExperimentalCoroutinesApi
import java.nio.file.Files
import java.nio.file.Path
import java.security.MessageDigest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/** Freeze working config/transport code; startup orchestration has separate timing/retry tests. */
@OptIn(ExperimentalCoroutinesApi::class)
class ReleaseBaselineTest {
    @Test
    fun configAndTransportSourcesMatchRelease6bfc935() {
        val hashes = mapOf(
            "ProfileStore.kt" to "e237e06dab8e7989743756eb10d45644b0751e29ee3c2c592b8df74774f4ac31",
            "WarpRegistrar.kt" to "0e8a9482c66e3789ff9e5365e2b9394aa2bd7505e143c82f64b69a89dc49c157",
            // Список/порядок кандидатов возвращены к релизу. Изменён только
            // комментарий: порядок fallback не доказывает доступность портов.
            "WarpEndpoints.kt" to "4f43490a1a48eaa1f3ecb623c7fd8c2baea8ae6d46a0101542f6c9fda8ff2d03",
            // DNS catalog is maintained separately and checked against Android below.
            "TunnelCommandQueue.kt" to "bd204e3c5ffb950e833f36f4c5773699ca8e0e90a445a87825cc84321ccdac41",
        )
        for ((name, expected) in hashes) {
            val source = Files.readString(Path.of("src/main/kotlin/ru/larp/desktop", name)).replace("\r\n", "\n")
            val actual = MessageDigest.getInstance("SHA-256").digest(source.toByteArray(Charsets.UTF_8))
                .joinToString("") { "%02x".format(it.toInt() and 0xff) }
            assertEquals(expected, actual, "$name drifted from verified release 6bfc935")
        }
    }

    @Test
    fun dnsCatalogStaysInSyncWithAndroid() {
        val desktop = Files.readString(Path.of("src/main/kotlin/ru/larp/desktop/WarpDns.kt"))
        val android = Files.readString(Path.of("../../android/app/src/main/java/ru/larp/warp/data/WarpDns.kt"))
        assertEquals(android.replace("\r\n", "\n").substringAfter("object WarpDns"),
            desktop.replace("\r\n", "\n").substringAfter("object WarpDns"))
        assertEquals(WarpDns.PRESETS.size, WarpDns.PRESETS.map { it.id }.toSet().size)
    }

    @Test
    fun warpConfigUsesReleaseWireFormatAndSplitRoutes() {
        val config = WarpRegistrar.buildConfig("test-private-key", "172.16.0.2", "2606:4700::1")
        for (line in listOf("S1 = 0", "S2 = 0", "Jc = 5", "Jmin = 100", "Jmax = 200",
            "H1 = 1", "H2 = 2", "H3 = 3", "H4 = 4", "MTU = 1280",
            "AllowedIPs = 0.0.0.0/1, 128.0.0.0/1, ::/1, 8000::/1")) {
            assertTrue(config.lineSequence().any { it == line }, line)
        }
        assertTrue(config.contains("I1 = <b 0xc7000000"))
        assertFalse(config.contains("LARP-WARP-Reserved"))
    }

    @Test
    fun fallbackOrderKeepsVerifiedReleaseOrderAndUserChoiceFirst() {
        assertEquals(listOf(WarpRegistrar.DEFAULT_ENDPOINT, "162.159.192.1:500",
            "engage.cloudflareclient.com:500", "162.159.192.1:1701"),
            WarpEndpoints.attemptOrder(WarpRegistrar.DEFAULT_ENDPOINT))
        assertEquals("engage.cloudflareclient.com:2408",
            WarpEndpoints.attemptOrder("engage.cloudflareclient.com:2408").first())
    }

    @Test
    fun importedConfigIsPassedToServiceWithoutRouteMtuOrEndpointRewrites() = runTest {
        val text = """
            [Interface]
            Address = 10.8.1.5/32
            DNS = 1.1.1.1, 1.0.0.1
            Jc = 4
            S4 = 12
            I1 = <b 0xc7>
            HeaderProtectionKey = test-key
            [Peer]
            AllowedIPs = 0.0.0.0/0, ::/0
            Endpoint = vpn.example:49561
        """.trimIndent()
        val profile = Profile("imported", "Imported", "clipboard", text)
        val store = mockk<ProfileStore>()
        val tunnel = mockk<ServiceTunnel>()
        val status = MutableStateFlow<TunnelStatus>(TunnelStatus.Down)
        every { store.profilesFlow } returns MutableStateFlow(listOf(profile))
        every { store.activeIdFlow } returns MutableStateFlow(profile.id)
        every { store.warpEndpointFlow } returns MutableStateFlow(null)
        every { store.warpDnsFlow } returns MutableStateFlow(null)
        every { store.warpDnsCustomFlow } returns MutableStateFlow("")
        every { tunnel.status } returns status
        every { tunnel.stats } returns MutableStateFlow(TunnelStats())
        coEvery { tunnel.connectWithFallback(any(), any(), any()) } coAnswers {
            val attempt = firstArg<List<ServiceTunnel.ConnectAttempt>>().single()
            assertEquals(text, attempt.conf)
            status.value = TunnelStatus.Up
            attempt
        }
        val vm = LarpViewModel(backgroundScope, store, tunnel, StandardTestDispatcher(testScheduler))
        runCurrent()
        vm.onToggle()
        runCurrent()
        coVerify(exactly = 1) { tunnel.connectWithFallback(any(), any(), any()) }
    }

    @Test
    fun autoAttemptsOnlyChangeSelectedDnsAndEndpointNotAwgOrRoutes() = runTest {
        val text = WarpRegistrar.buildConfig("test-private-key", "172.16.0.2", "2606:4700::1")
        val profile = Profile("auto", "WARP", WarpRegistrar.AUTO_SOURCE, text)
        val store = mockk<ProfileStore>()
        val tunnel = mockk<ServiceTunnel>()
        val status = MutableStateFlow<TunnelStatus>(TunnelStatus.Down)
        every { store.profilesFlow } returns MutableStateFlow(listOf(profile))
        every { store.activeIdFlow } returns MutableStateFlow(profile.id)
        every { store.warpEndpointFlow } returns MutableStateFlow(null)
        every { store.warpDnsFlow } returns MutableStateFlow(null)
        every { store.warpDnsCustomFlow } returns MutableStateFlow("")
        every { tunnel.status } returns status
        every { tunnel.stats } returns MutableStateFlow(TunnelStats())
        coEvery { tunnel.connectWithFallback(any(), any(), any()) } coAnswers {
            val attempts = firstArg<List<ServiceTunnel.ConnectAttempt>>()
            for (attempt in attempts) {
                val expected = WarpDns.applyDns(WarpEndpoints.applyEndpoint(text, attempt.endpoint!!), WarpDns.DEFAULT_SERVERS)
                assertEquals(expected, attempt.conf)
            }
            status.value = TunnelStatus.Up
            attempts.first()
        }
        val vm = LarpViewModel(backgroundScope, store, tunnel, StandardTestDispatcher(testScheduler))
        runCurrent()
        vm.onToggle()
        runCurrent()
        coVerify(exactly = 1) { tunnel.connectWithFallback(any(), any(), any()) }
    }
}
