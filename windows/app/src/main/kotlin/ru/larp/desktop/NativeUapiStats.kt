package ru.larp.desktop

import com.sun.jna.Memory
import com.sun.jna.Native
import com.sun.jna.Platform
import com.sun.jna.Pointer
import com.sun.jna.platform.win32.Kernel32
import com.sun.jna.platform.win32.WinBase
import com.sun.jna.platform.win32.WinNT
import com.sun.jna.ptr.IntByReference
import com.sun.jna.win32.W32APIOptions
import java.io.ByteArrayOutputStream

/** Read-only get=1, like the existing helper. ACLs are unchanged; a denied read
 * falls back to stats.txt. Overlapped IO bounds waits without blocking on ReadFile.
 */
internal class NativeUapiStats(
    private val pipe: String = "\\\\.\\pipe\\ProtectedPrefix\\Administrators\\AmneziaWG\\LARP",
    private val timeoutMs: Int = 150,
) {
    private var accessDenied = false

    fun read(): TunnelStats? {
        if (!Platform.isWindows() || accessDenied) return null
        return runCatching {
            val api = pipeApi
            val handle = api.CreateFile(pipe, WinNT.GENERIC_READ or WinNT.GENERIC_WRITE, 0, null,
                WinNT.OPEN_EXISTING, 0x40000000, null)
            if (handle == null || handle == WinBase.INVALID_HANDLE_VALUE) {
                if (Native.getLastError() == 5) accessDenied = true
                return null
            }
            try {
                val deadline = System.nanoTime() + timeoutMs * 1_000_000L
                val request = "get=1\n\n".toByteArray(Charsets.US_ASCII)
                Memory(request.size.toLong()).use { memory ->
                    memory.write(0, request, 0, request.size)
                    if (transfer(api, handle, memory, request.size, true, deadline) != request.size) return null
                }
                val output = ByteArrayOutputStream()
                Memory(65536).use { memory ->
                    try {
                        while (output.size() < 65536) {
                            val count = transfer(api, handle, memory, 65536 - output.size(), false, deadline) ?: return null
                            if (count <= 0) return null
                            output.write(memory.getByteArray(0, count))
                            val text = output.toString(Charsets.UTF_8)
                            if (text.endsWith("\n\n")) return parseUapiStats(text)
                        }
                    } finally { memory.clear() }
                }
                null
            } finally { api.CloseHandle(handle) }
        }.getOrNull()
    }

    private fun transfer(api: UapiKernel32, handle: WinNT.HANDLE, memory: Memory, size: Int,
        write: Boolean, deadline: Long): Int? {
        val event = api.CreateEvent(null, true, false, null) ?: return null
        val operation = WinBase.OVERLAPPED().apply { hEvent = event; write() }
        try {
            // Use pointers: JNA must not free a marshalled byte[] or auto-write
            // stale OVERLAPPED fields while the kernel still owns the operation.
            val completed = if (write) api.WriteFile(handle, memory, size, null, operation.pointer)
                else api.ReadFile(handle, memory, size, null, operation.pointer)
            if (!completed && Native.getLastError() != 997) return null
            val remainingMs = ((deadline - System.nanoTime()) / 1_000_000).coerceAtLeast(0).toInt()
            if (!completed && api.WaitForSingleObject(event, remainingMs) != 0) {
                api.CancelIoEx(handle, operation.pointer)
                // Drain cancellation before releasing native buffers/OVERLAPPED.
                api.GetOverlappedResult(handle, operation.pointer, IntByReference(), true)
                return null
            }
            val transferred = IntByReference()
            return if (api.GetOverlappedResult(handle, operation.pointer, transferred, false)) transferred.value else null
        } finally { api.CloseHandle(event) }
    }

    private companion object {
        val pipeApi: UapiKernel32 by lazy {
            Native.load("kernel32", UapiKernel32::class.java, W32APIOptions.DEFAULT_OPTIONS)
        }
    }
}

internal fun parseUapiStats(text: String): TunnelStats? {
    if (!text.endsWith("\n\n")) return null
    var rx = 0L
    var tx = 0L
    var handshake = 0L
    var haveRx = false
    var haveTx = false
    var haveHandshake = false
    var errno: String? = null
    var endpoint = "—"
    for (line in text.lineSequence()) {
        val key = line.substringBefore('=', "")
        val value = line.substringAfter('=', "")
        when (key) {
            "rx_bytes" -> { val n = value.toLongOrNull()?.takeIf { it >= 0 } ?: return null; rx += n; haveRx = true }
            "tx_bytes" -> { val n = value.toLongOrNull()?.takeIf { it >= 0 } ?: return null; tx += n; haveTx = true }
            "last_handshake_time_sec" -> { val n = value.toLongOrNull()?.takeIf { it >= 0 } ?: return null; handshake = maxOf(handshake, n); haveHandshake = true }
            "endpoint" -> if (endpoint == "—" && value.isNotBlank()) endpoint = value
            "errno" -> errno = value
        }
    }
    if (errno != "0" || !haveRx || !haveTx || !haveHandshake || rx < 0 || tx < 0) return null
    return TunnelStats(rxBytes = rx, txBytes = tx, lastHandshakeSec = handshake, endpoint = endpoint)
}

internal interface UapiKernel32 : Kernel32 {
    fun ReadFile(handle: WinNT.HANDLE, buffer: Pointer, size: Int, transferred: IntByReference?, operation: Pointer): Boolean
    fun WriteFile(handle: WinNT.HANDLE, buffer: Pointer, size: Int, transferred: IntByReference?, operation: Pointer): Boolean
    fun CancelIoEx(handle: WinNT.HANDLE, operation: Pointer): Boolean
    fun GetOverlappedResult(handle: WinNT.HANDLE, operation: Pointer, transferred: IntByReference, wait: Boolean): Boolean
}
