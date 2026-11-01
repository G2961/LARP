package ru.larp.desktop

import com.sun.jna.Native
import com.sun.jna.Platform
import com.sun.jna.platform.win32.Kernel32
import com.sun.jna.platform.win32.Shell32
import com.sun.jna.platform.win32.ShellAPI.SHELLEXECUTEINFO
import com.sun.jna.ptr.IntByReference
import java.nio.file.Paths

internal data class ElevatedResult(val exit: Int, val message: String = "")

/** Same Windows runas consent, without a second PowerShell running Start-Process. */
internal object WindowsElevation {
    fun run(script: String, timeoutSec: Long): ElevatedResult? {
        if (!Platform.isWindows()) return null
        val encoded = java.util.Base64.getEncoder().encodeToString(script.toByteArray(Charsets.UTF_16LE))
        val info = SHELLEXECUTEINFO().apply {
            fMask = Shell32.SEE_MASK_NOCLOSEPROCESS or 0x100 // SEE_MASK_NOASYNC
            lpVerb = "runas"
            lpFile = Paths.get(System.getenv("SystemRoot") ?: "C:\\Windows", "System32", "WindowsPowerShell", "v1.0", "powershell.exe").toString()
            lpParameters = "-NoProfile -ExecutionPolicy Bypass -EncodedCommand $encoded"
            nShow = 0
        }
        if (!Shell32.INSTANCE.ShellExecuteEx(info)) {
            val error = Native.getLastError()
            return ElevatedResult(error, "ShellExecuteEx Windows error $error")
        }
        val process = info.hProcess ?: return ElevatedResult(-1, "Windows не вернула handle повышенного процесса")
        try {
            val wait = Kernel32.INSTANCE.WaitForSingleObject(process, (timeoutSec * 1000).coerceAtMost(Int.MAX_VALUE.toLong()).toInt())
            if (wait == 258) {
                // Only this application's own timed-out installer process.
                Kernel32.INSTANCE.TerminateProcess(process, 1)
                Kernel32.INSTANCE.WaitForSingleObject(process, 5_000)
                return ElevatedResult(-1, "Оболочка не завершилась за ${timeoutSec}с")
            }
            if (wait != 0) return ElevatedResult(-1, "Ожидание PowerShell: Windows error ${Native.getLastError()}")
            val exit = IntByReference()
            return if (Kernel32.INSTANCE.GetExitCodeProcess(process, exit)) ElevatedResult(exit.value)
                else ElevatedResult(-1, "Не удалось получить exit code PowerShell")
        } finally { Kernel32.INSTANCE.CloseHandle(process) }
    }
}
