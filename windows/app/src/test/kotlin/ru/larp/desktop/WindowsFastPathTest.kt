package ru.larp.desktop

import com.sun.jna.Native
import com.sun.jna.Platform
import com.sun.jna.platform.win32.Advapi32
import com.sun.jna.platform.win32.Kernel32
import com.sun.jna.platform.win32.WinBase
import com.sun.jna.platform.win32.Winsvc
import com.sun.jna.ptr.IntByReference
import java.nio.file.Files
import java.nio.file.Path
import java.util.UUID
import java.util.concurrent.CompletableFuture
import java.util.concurrent.TimeUnit
import kotlin.concurrent.thread
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class WindowsFastPathTest {
    @Test
    fun serviceReuseRequiresExpectedCommandAndUnrestrictedSid() {
        assertTrue(matchesInstalledService(" C:\\ProgramData\\LARP\\helper.exe -name LARP ", "c:\\programdata\\larp\\helper.exe -name LARP", 1))
        assertFalse(matchesInstalledService("different.exe", "helper.exe", 1))
        assertFalse(matchesInstalledService("helper.exe", "helper.exe", 0))
        assertFalse(matchesInstalledService("helper.exe -different-config", "helper.exe", 1))
        assertFalse(matchesInstalledService(null, "helper.exe", 1))
    }

    @Test
    fun reuseComparesActualBytesNotOnlySizeOrTimestamp() {
        val directory = Files.createTempDirectory(Path.of("build"), "asset-match-")
        val source = Files.createDirectory(directory.resolve("source"))
        val installed = Files.createDirectory(directory.resolve("installed"))
        val names = listOf("larp-helper.exe", "tunnel.dll", "wintun.dll")
        try {
            for (name in names) {
                Files.write(source.resolve(name), byteArrayOf(1, 2, 3))
                Files.write(installed.resolve(name), byteArrayOf(1, 2, 3))
            }
            assertTrue(installedAssetsMatch(source, installed))
            Files.write(installed.resolve("tunnel.dll"), byteArrayOf(1, 9, 3))
            assertFalse(installedAssetsMatch(source, installed))
            Files.delete(installed.resolve("wintun.dll"))
            assertFalse(installedAssetsMatch(source, installed))
        } finally {
            for (name in names) { Files.deleteIfExists(source.resolve(name)); Files.deleteIfExists(installed.resolve(name)) }
            Files.delete(source); Files.delete(installed); Files.delete(directory)
        }
    }

    @Test
    fun uapiParserRequiresCompleteSuccessfulResponseAndIgnoresPrivateKeys() {
        val response = "private_key=never-log-this\nrx_bytes=10\ntx_bytes=20\nlast_handshake_time_sec=100\nendpoint=192.0.2.1:500\nerrno=0\n\n"
        assertEquals(TunnelStats(10, 20, 100, "192.0.2.1:500"), parseUapiStats(response))
        assertNull(parseUapiStats(response.trimEnd()))
        assertNull(parseUapiStats(response.replace("errno=0", "errno=5")))
        assertNull(parseUapiStats(response.replace("rx_bytes=10", "rx_bytes=bad")))
        assertNull(parseUapiStats("errno=0\n\n"))
    }

    @Test
    fun processWaitFallsBackToReadOnlyQueryWithoutRequestingMoreRights() {
        val requested = mutableListOf<Int>()
        val result = selectServiceProcessHandle<String> { access ->
            requested += access
            if (access == 0x100000) null to 5 else "query-handle" to 0
        }
        assertEquals(listOf(0x100000, 0x1000), requested)
        assertEquals("query-handle", result.handle)
        assertTrue(result.queryOnly)
        assertEquals(0, result.errorCode)
    }

    @Test
    fun processWaitPrefersSynchronizationAndPreservesRealAccessDenial() {
        var calls = 0
        val direct = selectServiceProcessHandle { _: Int -> calls++; "sync-handle" to 0 }
        assertEquals(1, calls)
        assertFalse(direct.queryOnly)
        val denied = selectServiceProcessHandle<String> { null to 5 }
        assertNull(denied.handle)
        assertTrue(denied.queryOnly)
        assertEquals(5, denied.errorCode)
    }

    @Test
    fun alreadyExitedProcessIsNotConfusedWithPermissionFailure() {
        var calls = 0
        val gone = selectServiceProcessHandle<String> { calls++; null to 87 }
        assertEquals(1, calls)
        assertNull(gone.handle)
        assertEquals(0, gone.errorCode)
        val invalid = selectServiceProcessHandle<String> { null to 0 }
        assertNull(invalid.handle)
        assertEquals(6, invalid.errorCode)
    }

    @Test
    fun nativeScmQueriesAreReadOnlyAndConfigStructureMatchesAbi() {
        if (!Platform.isWindows()) return
        assertEquals(if (Native.POINTER_SIZE == 8) 64 else 36, NativeServiceConfig().size())
        assertNotNull(WindowsTunnelService.isRunning())
        assertNotNull(WindowsTunnelService.runningTunnels())
        // Deliberately incompatible command: cannot stop/start any real service.
        assertNull(WindowsTunnelService.openReusable("not-the-installed-LARP-command"))
    }

    @Test
    fun localInstalledServiceCanBeOpenedForReuseWithoutStartingIt() {
        org.junit.Assume.assumeTrue(Platform.isWindows() && System.getenv("LARP_NATIVE_SERVICE_TEST") == "1")
        val directory = Path.of(System.getenv("ProgramData") ?: "C:\\ProgramData", "LARP")
        val command = "${directory.resolve("bin/larp-helper.exe")} -confFile ${directory.resolve("larp.conf")} -name LARP -stats ${directory.resolve("stats.txt")} -log ${directory.resolve("larp-helper.log")}"
        val session = WindowsTunnelService.openReusable(command)
        assertNotNull(session, "Installed command/SID/permissions did not qualify for native reuse")
        session.close() // Never call start/stop in this read-only host test.
    }

    @Test
    fun nativeElevationReturnsExitCodeOfHarmlessProcess() {
        org.junit.Assume.assumeTrue(Platform.isWindows() && System.getenv("LARP_NATIVE_SERVICE_TEST") == "1")
        assertEquals(23, WindowsElevation.run("exit 23", 15)?.exit)
    }

    @Test
    fun nativeStartStopWorksWithIsolatedProbeServiceNotVpn() {
        org.junit.Assume.assumeTrue(Platform.isWindows() && System.getenv("LARP_NATIVE_SERVICE_TEST") == "1")
        // Explicit opt-in: unique temporary SCM service, original helper -probe.
        // -probe never calls the tunnel export or changes adapters/routes/DNS.
        val helper = Path.of("../build/release-6bfc935/extracted/LARP/tunnel/larp-helper.exe").toAbsolutePath().normalize()
        assertTrue(Files.isRegularFile(helper))
        val api = Advapi32.INSTANCE
        val manager = api.OpenSCManager(null, null, Winsvc.SC_MANAGER_CONNECT or Winsvc.SC_MANAGER_CREATE_SERVICE)
        assertNotNull(manager)
        val name = "LARP-Probe-${UUID.randomUUID()}"
        val service = api.CreateService(manager, name, name, Winsvc.SERVICE_ALL_ACCESS,
            0x10, 3, 1, // SERVICE_WIN32_OWN_PROCESS, DEMAND_START, ERROR_NORMAL
            "\"$helper\" -probe -name $name", null, null, null, null, null)
        if (service == null) { api.CloseServiceHandle(manager); error("Create probe service: ${Native.getLastError()}") }
        val session = WindowsTunnelService.Session(manager, service)
        try {
            val started = System.nanoTime()
            runBlocking { session.startAndWait(); session.stopAndWait() }
            println("Native SCM probe start+stop: ${TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - started)} ms; no VPN operations")
        } finally {
            runCatching { runBlocking { session.stopAndWait() } }
            api.DeleteService(service) // Only the uniquely named service created above.
            session.close()
        }
    }

    @Test
    fun directUapiReadsThroughRealIsolatedNamedPipeWithoutStartingVpn() {
        if (!Platform.isWindows()) return
        withTestPipe(0) { name ->
            assertEquals(123, NativeUapiStats(name, 1000).read()?.lastHandshakeSec)
        }
    }

    @Test
    fun unresponsivePipeTimesOutWithoutWaitingForServerOrLeakingIo() {
        if (!Platform.isWindows()) return
        withTestPipe(1500) { name ->
            val started = System.nanoTime()
            assertNull(NativeUapiStats(name, 150).read())
            assertTrue(TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - started) < 1000)
        }
    }

    private fun withTestPipe(responseDelayMs: Long, action: (String) -> Unit) {
        val kernel = Kernel32.INSTANCE
        val name = "\\\\.\\pipe\\larp-stats-test-${UUID.randomUUID()}"
        val server = kernel.CreateNamedPipe(name, 3, 0, 1, 4096, 4096, 0, null)
        assertTrue(server != WinBase.INVALID_HANDLE_VALUE)
        val completed = CompletableFuture<String>()
        thread(isDaemon = true, name = "larp-test-pipe") {
            try {
                val connected = kernel.ConnectNamedPipe(server, null)
                check(connected || Native.getLastError() == 535)
                val request = ByteArray(64)
                val count = IntByReference()
                check(kernel.ReadFile(server, request, request.size, count, null))
                val received = String(request, 0, count.value, Charsets.US_ASCII)
                if (responseDelayMs > 0) Thread.sleep(responseDelayMs)
                val response = "rx_bytes=10\ntx_bytes=20\nlast_handshake_time_sec=123\nendpoint=192.0.2.1:500\nerrno=0\n\n".toByteArray()
                kernel.WriteFile(server, response, response.size, IntByReference(), null)
                completed.complete(received)
            } catch (t: Throwable) { completed.completeExceptionally(t) }
        }
        try {
            action(name)
            assertEquals("get=1\n\n", completed.get(4, TimeUnit.SECONDS))
        } finally { kernel.CloseHandle(server) }
    }
}
