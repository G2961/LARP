package ru.larp.desktop

import com.sun.jna.Memory
import com.sun.jna.Native
import com.sun.jna.Platform
import com.sun.jna.Pointer
import com.sun.jna.Structure
import com.sun.jna.platform.win32.Advapi32
import com.sun.jna.platform.win32.Kernel32
import com.sun.jna.platform.win32.W32ServiceManager
import com.sun.jna.platform.win32.Win32Exception
import com.sun.jna.platform.win32.WinNT
import com.sun.jna.platform.win32.Winsvc
import com.sun.jna.ptr.IntByReference
import com.sun.jna.win32.W32APIOptions
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import java.io.Closeable
import java.nio.file.Files
import java.nio.file.Path
import kotlin.coroutines.coroutineContext

/** Native SCM calls avoid starting PowerShell/sc.exe for every status read and reconnect.
 * No permissions are granted here: insufficient rights always use the existing UAC path.
 */
internal object WindowsTunnelService {
    private val api: TunnelAdvapi32 by lazy {
        Native.load("advapi32", TunnelAdvapi32::class.java, W32APIOptions.DEFAULT_OPTIONS)
    }

    fun runningTunnels(): List<String>? = runCatching {
        if (!Platform.isWindows()) return null
        W32ServiceManager(Winsvc.SC_MANAGER_CONNECT or Winsvc.SC_MANAGER_ENUMERATE_SERVICE).use { manager ->
            manager.enumServicesStatusExProcess(0x30, Winsvc.SERVICE_ACTIVE, null)
                .filter { it.ServiceStatusProcess.dwCurrentState == Winsvc.SERVICE_RUNNING &&
                    (it.lpServiceName.startsWith("AmneziaWGTunnel$", true) ||
                        it.lpServiceName.startsWith("WireGuardTunnel$", true)) }
                .map { it.lpDisplayName }
        }
    }.getOrNull()

    /** null means native status is unavailable, not that the service is stopped. */
    fun isRunning(): Boolean? = runCatching {
        if (!Platform.isWindows()) return null
        val manager = api.OpenSCManager(null, null, Winsvc.SC_MANAGER_CONNECT) ?: return null
        try {
            val service = api.OpenService(manager, "LARP", Winsvc.SERVICE_QUERY_STATUS)
            if (service == null) return if (Native.getLastError() == 1060) false else null
            try { status(service).dwCurrentState == Winsvc.SERVICE_RUNNING }
            finally { api.CloseServiceHandle(service) }
        } finally { api.CloseServiceHandle(manager) }
    }.getOrNull()

    /** Only reuses the exact installed command and unrestricted SID created by our installer. */
    fun openReusable(expectedCommand: String, diagnostic: (String) -> Unit = {}): Session? = runCatching {
        if (!Platform.isWindows()) return null
        val manager = api.OpenSCManager(null, null, Winsvc.SC_MANAGER_CONNECT) ?: return null
        val access = Winsvc.SERVICE_QUERY_CONFIG or Winsvc.SERVICE_QUERY_STATUS or Winsvc.SERVICE_START or Winsvc.SERVICE_STOP
        val service = api.OpenService(manager, "LARP", access)
        if (service == null) { api.CloseServiceHandle(manager); return null }
        val session = Session(manager, service, diagnostic)
        try {
            val required = IntByReference()
            api.QueryServiceConfigW(service, null, 0, required)
            if (required.value !in 1..65536) { session.close(); return null }
            val command = Memory(required.value.toLong()).use { memory ->
                if (!api.QueryServiceConfigW(service, memory, required.value, required)) {
                    session.close(); return null
                }
                NativeServiceConfig(memory).apply { read() }.binaryPath?.getWideString(0)
            }
            val sid = Memory(4).use { memory ->
                if (!api.QueryServiceConfig2(service, 5, memory, 4, required)) {
                    session.close(); return null
                }
                memory.getInt(0)
            }
            if (!matchesInstalledService(command, expectedCommand, sid)) { session.close(); return null }
            session
        } catch (t: Throwable) { session.close(); throw t }
    }.getOrNull()

    private fun status(service: Winsvc.SC_HANDLE): Winsvc.SERVICE_STATUS_PROCESS {
        val value = Winsvc.SERVICE_STATUS_PROCESS()
        if (!api.QueryServiceStatusEx(service, 0, value, value.size(), IntByReference())) {
            throw NativeServiceFailure("QueryServiceStatusEx", Native.getLastError())
        }
        return value
    }

    class Session internal constructor(private val manager: Winsvc.SC_HANDLE, private val service: Winsvc.SC_HANDLE,
        private val diagnostic: (String) -> Unit = {}) : Closeable {
        /** Preserve the old stop guarantee: wait for both SCM Stopped and helper process exit. */
        suspend fun stopAndWait() {
            var current = status(service)
            if (current.dwCurrentState == Winsvc.SERVICE_STOPPED) return
            val started = System.nanoTime()
            val pid = current.dwProcessId
            diagnostic("native stop begin pid=$pid state=${current.dwCurrentState}")
            val monitor = if (pid != 0) selectServiceProcessHandle<WinNT.HANDLE> { access ->
                val handle = Kernel32.INSTANCE.OpenProcess(access, false, pid)
                handle to if (handle == null) Native.getLastError() else 0
            } else ProcessHandleSelection<WinNT.HANDLE>(null, false, 0)
            if (monitor.errorCode != 0) {
                throw NativeServiceFailure(if (monitor.queryOnly) "OpenProcess(QUERY_LIMITED_INFORMATION)" else "OpenProcess(SYNCHRONIZE)", monitor.errorCode, pid)
            }
            if (monitor.queryOnly && monitor.handle != null) diagnostic("native process wait pid=$pid using read-only exit-code query (synchronize denied)")
            val process = monitor.handle
            try {
                val deadline = System.nanoTime() + 45_000_000_000L
                var stopSent = false
                while (current.dwCurrentState != Winsvc.SERVICE_STOPPED) {
                    coroutineContext.ensureActive()
                    if (!stopSent && current.dwCurrentState != Winsvc.SERVICE_STOP_PENDING && current.dwControlsAccepted and 1 != 0) {
                        if (!api.ControlService(service, Winsvc.SERVICE_CONTROL_STOP, Winsvc.SERVICE_STATUS())) {
                            val error = Native.getLastError()
                            if (error != 1062) throw NativeServiceFailure("ControlService(STOP)", error, pid)
                        }
                        stopSent = true
                    }
                    if (System.nanoTime() >= deadline) error("Служба LARP не остановилась за 45с")
                    delay(50)
                    current = status(service)
                }
                diagnostic("native SCM stopped pid=$pid afterMs=${(System.nanoTime() - started) / 1_000_000}")
                if (process != null) {
                    val exitDeadline = System.nanoTime() + 15_000_000_000L
                    while (true) {
                        val wait = if (monitor.queryOnly) {
                            val exit = IntByReference()
                            if (!Kernel32.INSTANCE.GetExitCodeProcess(process, exit)) throw NativeServiceFailure("GetExitCodeProcess", Native.getLastError(), pid)
                            if (exit.value == 259) 258 else 0
                        } else Kernel32.INSTANCE.WaitForSingleObject(process, 0)
                        when (wait) {
                            0 -> break
                            258 -> if (System.nanoTime() >= exitDeadline) error("Процесс службы LARP не завершился после остановки")
                            else -> throw NativeServiceFailure("WaitForSingleObject(helper)", Native.getLastError(), pid)
                        }
                        delay(50)
                    }
                }
                diagnostic("native helper exited pid=$pid afterMs=${(System.nanoTime() - started) / 1_000_000}")
            } finally { process?.let { Kernel32.INSTANCE.CloseHandle(it) } }
        }

        suspend fun startAndWait() {
            if (!api.StartService(service, 0, null)) {
                val error = Native.getLastError()
                if (error == 5) throw NativeServiceFailure("StartService", error)
                if (error != 1056) throw RetryableTunnelStartException("StartService LARP: Windows error $error")
            }
            val deadline = System.nanoTime() + 45_000_000_000L
            while (true) {
                coroutineContext.ensureActive()
                val current = status(service)
                if (current.dwCurrentState == Winsvc.SERVICE_RUNNING) return
                if (current.dwCurrentState == Winsvc.SERVICE_STOPPED && current.dwWin32ExitCode != 0) {
                    throw RetryableTunnelStartException("Служба LARP остановилась: Win32=${current.dwWin32ExitCode}, service=${current.dwServiceSpecificExitCode}")
                }
                if (System.nanoTime() >= deadline) throw RetryableTunnelStartException("Служба LARP не запустилась за 45с")
                delay(50)
            }
        }

        override fun close() { api.CloseServiceHandle(service); api.CloseServiceHandle(manager) }
    }
}

internal fun matchesInstalledService(actual: String?, expected: String, sidType: Int): Boolean =
    sidType == 1 && actual?.trim()?.equals(expected.trim(), ignoreCase = true) == true

internal fun installedAssetsMatch(source: Path, installed: Path): Boolean = runCatching {
    listOf("larp-helper.exe", "tunnel.dll", "wintun.dll").all { name ->
        Files.isRegularFile(source.resolve(name)) && Files.isRegularFile(installed.resolve(name)) &&
            Files.mismatch(source.resolve(name), installed.resolve(name)) == -1L
    }
}.getOrDefault(false)

/** Prefer waiting on the process; if that right is denied, only query its exit
 * code. Both handles refer to the captured process, not a potentially reused PID.
 * No debug privilege, ACL edits or process-control rights are requested.
 */
internal data class ProcessHandleSelection<T>(val handle: T?, val queryOnly: Boolean, val errorCode: Int)

internal fun <T> selectServiceProcessHandle(open: (Int) -> Pair<T?, Int>): ProcessHandleSelection<T> {
    val (synchronize, syncError) = open(0x100000)
    if (synchronize != null) return ProcessHandleSelection(synchronize, false, 0)
    if (syncError == 87) return ProcessHandleSelection(null, false, 0) // Already exited.
    if (syncError != 5) return ProcessHandleSelection(null, false, if (syncError == 0) 6 else syncError)
    val (query, queryError) = open(0x1000)
    return ProcessHandleSelection(query, true, if (query != null || queryError == 87) 0 else if (queryError == 0) 6 else queryError)
}

internal class NativeServiceFailure(val operation: String, code: Int, val processId: Int? = null) : Win32Exception(code) {
    override val message: String get() = "$operation${processId?.let { " pid=$it" } ?: ""}: Windows error $errorCode"
}

internal interface TunnelAdvapi32 : Advapi32 {
    fun QueryServiceConfigW(service: Winsvc.SC_HANDLE, buffer: Pointer?, size: Int, needed: IntByReference): Boolean
}

@Structure.FieldOrder("serviceType", "startType", "errorControl", "binaryPath", "loadOrderGroup", "tagId", "dependencies", "startName", "displayName")
internal class NativeServiceConfig(pointer: Pointer? = null) : Structure(pointer) {
    @JvmField var serviceType: Int = 0
    @JvmField var startType: Int = 0
    @JvmField var errorControl: Int = 0
    @JvmField var binaryPath: Pointer? = null
    @JvmField var loadOrderGroup: Pointer? = null
    @JvmField var tagId: Int = 0
    @JvmField var dependencies: Pointer? = null
    @JvmField var startName: Pointer? = null
    @JvmField var displayName: Pointer? = null
}
