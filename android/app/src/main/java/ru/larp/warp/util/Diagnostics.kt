package ru.larp.warp.util

import android.app.Application
import android.os.Handler
import android.os.Looper
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.concurrent.thread

/**
 * Локальная диагностика без adb: события жизненного цикла туннелей,
 * ANR-детектор (стек главного потока при зависании) — всё в файлы
 * filesDir/app.log и filesDir/anr.log. Показывается в Настройках.
 */
object Diagnostics {

    private const val MAX_LOG_BYTES = 96 * 1024

    // SimpleDateFormat is not thread-safe: event and the ANR watcher run concurrently.
    private fun timestamp(): String = SimpleDateFormat("HH:mm:ss", Locale.US).format(Date())

    private var logFile: File? = null
    private var anrFile: File? = null
    private val lock = Any()

    fun init(app: Application) {
        logFile = File(app.filesDir, "app.log")
        anrFile = File(app.filesDir, "anr.log")
        startAnrWatchdog()
    }

    /** Событие в app.log с таймстампом. Потокобезопасно. */
    fun event(message: String) {
        android.util.Log.i("LarpDiagnostics", message)
        synchronized(lock) {
            val file = logFile ?: return
            runCatching {
                val line = "[${timestamp()}] $message\n"
                if (file.length() > MAX_LOG_BYTES) file.writeText("")
                file.appendText(line)
            }
        }
    }

    /** Хвост событий для показа в UI. */
    fun tail(lines: Int = 12): String? {
        synchronized(lock) {
            val text = logFile?.takeIf { it.exists() }?.readText() ?: return null
            val all = text.lines().filter { it.isNotBlank() }
            if (all.isEmpty()) return null
            return all.takeLast(lines).joinToString("\n")
        }
    }

    /** Текст последнего зафиксированного ANR или null. */
    fun lastAnr(): String? = anrFile?.takeIf { it.exists() }?.readText()?.lineSequence()?.firstOrNull()

    fun clearAll() {
        synchronized(lock) {
            logFile?.delete()
            anrFile?.delete()
        }
    }

    /**
     * Детектор зависания главного потока: раз в секунду кидаем задачу в
     * главный Looper; если за 5 секунд она не выполнилась — поток заблокирован,
     * сохраняем его стек. Именно так ловится причина «приложение не отвечает».
     */
    private fun startAnrWatchdog() {
        val mainHandler = Handler(Looper.getMainLooper())
        val mainThread = Looper.getMainLooper().thread

        thread(name = "larp-anr-watchdog", isDaemon = true) {
            while (true) {
                val handled = AtomicBoolean(false)
                runCatching { mainHandler.post { handled.set(true) } }
                Thread.sleep(5_000)

                if (!handled.get()) {
                    val stack = runCatching {
                        mainThread.stackTrace.joinToString("\n") { "    at $it" }
                    }.getOrDefault("    <стек недоступен>")
                    val text = "[${timestamp()}] main thread blocked:\n$stack"
                    runCatching { anrFile?.writeText(text) }
                    // Пауза, чтобы не плодить записи, пока поток таки занят
                    Thread.sleep(30_000)
                }
            }
        }
    }
}
