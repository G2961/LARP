package ru.larp.warp.tunnel

import android.util.Log
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

/** Ответ cdn-cgi/trace: коло и IP, под которым запрос вышел наружу. */
internal data class TraceResult(val colo: String, val exitIp: String, val warp: String? = null) {
    val confirmsWarp: Boolean get() = warp == "on" || warp == "plus"
}

/**
 * Определение фактической точки выхода через cdn-cgi/trace.
 *
 * Запрашивать только при поднятом туннеле: на прямом маршруте ответ придёт
 * от провайдера и покажет чужую коло. 1.1.1.1 отвечает по IP без DNS, поэтому
 * его не ломает битый резолвер внутри туннеля.
 */
internal object CloudflareTrace {
    private const val TAG = "CloudflareTrace"
    private const val DEFAULT_TIMEOUT_MS = 8_000

    /** 1.1.1.1 первым: без DNS и с самым коротким путём до ответа. */
    private val IP_URL = "https://1.1.1.1/cdn-cgi/trace"
    private val URLS = listOf(IP_URL, "https://www.cloudflare.com/cdn-cgi/trace")

    private val COLO = Regex("^colo=(\\w+)$", RegexOption.MULTILINE)
    private val IP = Regex("^ip=(.+)$", RegexOption.MULTILINE)

    /**
     * Один проход по URL: первый же ответ с colo побеждает.
     * Возвращает null, если ни один адрес не ответил (или ответ без colo).
     */
    suspend fun fetch(
        urls: List<String> = URLS,
        timeoutMs: Int = DEFAULT_TIMEOUT_MS,
    ): TraceResult? = withContext(Dispatchers.IO) {
        for (url in urls) {
            currentCoroutineContext().ensureActive()
            try {
                readTrace(url, timeoutMs)?.let { return@withContext it }
            } catch (t: CancellationException) {
                throw t
            } catch (t: Exception) {
                Log.d(TAG, "Trace failed for $url: ${t.message}")
            }
        }
        null
    }

    suspend fun fetchSingle(timeoutMs: Int): TraceResult? =
        fetch(urls = listOf(IP_URL), timeoutMs = timeoutMs)

    /**
     * Быстрая проба коло для сканера: только 1.1.1.1 и короткий таймаут.
     * Handshake проходит на любом anycast-IP, а вот дата-канал бывает битым —
     * длинный таймаут на таком эндпоинте стопорит весь скан.
     */
    suspend fun probeColo(timeoutMs: Int): String? =
        fetch(urls = listOf(IP_URL), timeoutMs = timeoutMs)?.takeIf { it.confirmsWarp }?.colo

    /**
     * Сверяет exit-IP из trace с сервером из Endpoint конфига.
     * Совпадение означает, что трафик действительно выходит через VPN-сервер,
     * а не утекает мимо туннеля при частичном AllowedIPs.
     */
    fun exitMatchesServer(expectedHost: String, exitIp: String): Boolean {
        if (exitIp.isEmpty()) return false
        return runCatching {
            val exitAddress = java.net.InetAddress.getByName(exitIp)
            java.net.InetAddress.getAllByName(expectedHost).any { it == exitAddress }
        }.getOrDefault(false)
    }

    private fun readTrace(url: String, timeoutMs: Int): TraceResult? {
        val conn = URL(url).openConnection() as HttpURLConnection
        try {
            conn.requestMethod = "GET"
            conn.useCaches = false
            conn.setRequestProperty("Cache-Control", "no-cache, no-store")
            conn.connectTimeout = timeoutMs
            conn.readTimeout = timeoutMs
            if (conn.responseCode !in 200..299) return null
            val text = conn.inputStream.bufferedReader().use { it.readText() }
            return parse(text)
        } finally {
            conn.disconnect()
        }
    }

    internal fun parse(text: String): TraceResult? {
        val normalized = text.replace("\r\n", "\n")
        val colo = COLO.find(normalized)?.groupValues?.get(1) ?: return null
        val ip = IP.find(normalized)?.groupValues?.get(1)?.trim().orEmpty()
        if (ip.isEmpty()) return null
        val warp = normalized.lineSequence().firstOrNull { it.startsWith("warp=") }
            ?.substringAfter('=')?.trim()
        return TraceResult(colo, ip, warp)
    }
}
