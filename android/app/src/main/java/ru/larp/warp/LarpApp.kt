package ru.larp.warp

import android.app.Application
import android.util.Log
import java.io.File
import java.io.PrintWriter
import java.io.StringWriter

/**
 * Точка инициализации приложения.
 *
 * Пишет необработанные сбои в files/crash.log: последняя ошибка
 * показывается в настройках (раздел «Диагностика»), чтобы видеть
 * причину вылетов без adb.
 */
class LarpApp : Application() {

    override fun onCreate() {
        super.onCreate()
        instance = this
        ru.larp.warp.ui.main.NebulaCache.warmUp()
        ru.larp.warp.util.Diagnostics.init(this)
        val previous = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
            runCatching {
                val sw = StringWriter()
                throwable.printStackTrace(PrintWriter(sw))
                File(filesDir, "crash.log")
                    .writeText("${System.currentTimeMillis()}\n${thread.name}\n$sw")
                Log.e("LarpCrash", "Uncaught on ${thread.name}", throwable)
            }
            previous?.uncaughtException(thread, throwable)
        }
    }

    companion object {
        /** Последний сбой из crash.log (первая строка стека) или null. */
        fun lastCrashSummary(): String? {
            val file = runCatching { File(getInstance()?.filesDir ?: return null, "crash.log") }.getOrNull() ?: return null
            val text = runCatching { file.readText() }.getOrNull() ?: return null
            val lines = text.lines().filter { it.isNotBlank() }
            if (lines.size < 3) return text.take(300)
            // timestamp \n thread \n java.lang.Throwable: message \n stack...
            val cause = lines.drop(2).firstOrNull() ?: return null
            return cause.take(300)
        }

        fun clearCrashLog() {
            runCatching {
                getInstance()?.filesDir?.let { File(it, "crash.log").delete() }
            }
        }

        @Volatile
        private var instance: LarpApp? = null

        fun getInstance(): LarpApp? = instance
    }
}
