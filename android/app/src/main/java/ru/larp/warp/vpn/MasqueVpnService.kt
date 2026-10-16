package ru.larp.warp.vpn

import android.content.Intent
import android.net.VpnService
import android.os.ParcelFileDescriptor
import android.util.Log
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.withTimeoutOrNull
import org.json.JSONObject
import ru.larp.warp.tunnel.MasqueManager

/**
 * Мост между [MasqueVpnService] и [MasqueManager]: сервис создаёт TUN
 * через Builder и отдаёт fd, менеджер ждёт его и передаёт в Go.
 */
object MasqueRuntime {
    const val ACTION_STOP = "ru.larp.warp.MASQUE_STOP"

    data class Config(val configJson: String, val mtu: Int)

    @Volatile
    var pendingConfig: Config? = null

    /** Активный менеджер — для onRevoke от системы. */
    @Volatile
    var activeManager: MasqueManager? = null

    private var fdDeferred = CompletableDeferred<Int>()

    fun reset() {
        fdDeferred = CompletableDeferred()
    }

    fun onFdReady(fd: Int) {
        fdDeferred.complete(fd)
    }

    fun onFdFailed() {
        fdDeferred.complete(-1)
    }

    suspend fun awaitFd(timeoutMs: Long): Int =
        withTimeoutOrNull(timeoutMs) { fdDeferred.await() } ?: -1
}

/**
 * VpnService для MASQUE-туннеля: поднимает интерфейс с адресами из
 * конфига WARP-регистрации и отдаёт дескриптор в MasqueRuntime.
 */
class MasqueVpnService : VpnService() {

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // Сервис работает в главном потоке процесса: любое исключение здесь
        // валит всё приложение, поэтому глотаем всё с диагностикой
        return try {
            handleStart(intent)
        } catch (t: Throwable) {
            Log.w(TAG, "onStartCommand failed", t)
            MasqueRuntime.onFdFailed()
            stopSelf()
            START_NOT_STICKY
        }
    }

    private fun handleStart(intent: Intent?): Int {
        if (intent?.action == MasqueRuntime.ACTION_STOP) {
            stopSelf()
            return START_NOT_STICKY
        }

        val cfg = MasqueRuntime.pendingConfig
        if (cfg == null) {
            stopSelf()
            return START_NOT_STICKY
        }

        val pfd = establish(cfg)
        if (pfd == null) {
            Log.w(TAG, "establish() вернул null")
            MasqueRuntime.onFdFailed()
            stopSelf()
            return START_NOT_STICKY
        }

        // fd забирает Go-сторона и закрывает сама: detach, чтобы GC не закрыл раньше
        val fd = pfd.detachFd()
        MasqueRuntime.onFdReady(fd)
        return START_NOT_STICKY
    }

    private fun establish(cfg: MasqueRuntime.Config): ParcelFileDescriptor? {
        return try {
            val json = JSONObject(cfg.configJson)
            val ipv4 = json.optString("ipv4")
            val ipv6 = json.optString("ipv6")

            val builder = Builder()
                .setSession("LARP MASQUE")
                .setMtu(cfg.mtu)
            if (ipv4.isNotEmpty()) builder.addAddress(ipv4, 32)
            if (ipv6.isNotEmpty()) builder.addAddress(ipv6, 128)
            builder.addRoute("0.0.0.0", 0)
            if (ipv6.isNotEmpty()) builder.addRoute("::", 0)
            builder.addDnsServer("1.1.1.1")

            builder.establish()
        } catch (t: Throwable) {
            Log.w(TAG, "establish failed", t)
            null
        }
    }

    override fun onRevoke() {
        Log.i(TAG, "VPN revoked by system")
        MasqueRuntime.activeManager?.onSystemRevoke()
        stopSelf()
    }

    companion object {
        private const val TAG = "MasqueVpnService"
    }
}
