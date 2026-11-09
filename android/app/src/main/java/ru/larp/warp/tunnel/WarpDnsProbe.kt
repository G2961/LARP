package ru.larp.warp.tunnel

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress
import kotlin.random.Random

/** A fresh UDP query checks forwarding beyond Cloudflare's own HTTPS service. */
internal object WarpDnsProbe {
    suspend fun check(server: InetAddress?, port: Int = 53, timeoutMs: Int = 1_500): Boolean =
        withContext(Dispatchers.IO) {
            if (server == null) return@withContext false
            currentCoroutineContext().ensureActive()
            val query = query(Random.nextInt(65_536))
            val alive = runCatching {
                DatagramSocket().use { socket ->
                    socket.soTimeout = timeoutMs
                    socket.connect(server, port)
                    socket.send(DatagramPacket(query, query.size))
                    val response = DatagramPacket(ByteArray(4096), 4096)
                    socket.receive(response)
                    validResponse(query, response.data.copyOf(response.length))
                }
            }.getOrDefault(false)
            currentCoroutineContext().ensureActive()
            alive
        }

    internal fun query(id: Int): ByteArray = byteArrayOf(
        (id shr 8).toByte(), id.toByte(), 1, 0, 0, 1, 0, 0, 0, 0, 0, 0,
        6, 103, 105, 116, 104, 117, 98, 3, 99, 111, 109, 0, 0, 1, 0, 1,
    )

    internal fun validResponse(query: ByteArray, response: ByteArray): Boolean {
        if (response.size < query.size + 16) return false
        if (response[0] != query[0] || response[1] != query[1]) return false
        val flags = ((response[2].toInt() and 255) shl 8) or (response[3].toInt() and 255)
        if (flags and 0x8000 == 0 || flags and 0x020f != 0) return false
        if (response[4] != 0.toByte() || response[5] != 1.toByte()) return false
        if (response[6] == 0.toByte() && response[7] == 0.toByte()) return false
        return response.copyOfRange(12, query.size).contentEquals(query.copyOfRange(12, query.size))
    }
}
