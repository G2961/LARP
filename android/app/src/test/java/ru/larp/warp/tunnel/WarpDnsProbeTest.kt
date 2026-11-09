package ru.larp.warp.tunnel

import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress
import kotlin.concurrent.thread

class WarpDnsProbeTest {
    private val query = WarpDnsProbe.query(1234)
    private fun answer(): ByteArray = query.copyOf().also {
        it[2] = 0x81.toByte(); it[3] = 0x80.toByte(); it[7] = 1
    } + byteArrayOf(0xc0.toByte(), 12, 0, 1, 0, 1, 0, 0, 0, 60, 0, 4, 127, 0, 0, 1)

    @Test fun acceptsMatchingDnsAnswerButNotUnrelatedOrFailedResponses() {
        assertTrue(WarpDnsProbe.validResponse(query, answer()))
        assertFalse(WarpDnsProbe.validResponse(query, answer().also { it[0] = 99 }))
        assertFalse(WarpDnsProbe.validResponse(query, answer().also { it[3] = 0x82.toByte() }))
        assertFalse(WarpDnsProbe.validResponse(query, answer().also { it[2] = 0x83.toByte() }))
        assertFalse(WarpDnsProbe.validResponse(query, answer().also { it[7] = 0 }))
        assertFalse(WarpDnsProbe.validResponse(query, answer().also { it[13] = 99 }))
        assertFalse(WarpDnsProbe.validResponse(query, byteArrayOf(1, 2)))
    }

    @Test fun sendsRealUdpQueryAndAcceptsResponse() = runTest {
        val local = InetAddress.getByName("127.0.0.1")
        DatagramSocket(0, local).use { server ->
            server.soTimeout = 2_000
            val responder = thread {
                val request = DatagramPacket(ByteArray(512), 512)
                server.receive(request)
                val reply = answer().also { it[0] = request.data[0]; it[1] = request.data[1] }
                server.send(DatagramPacket(reply, reply.size, request.socketAddress))
            }
            assertTrue(WarpDnsProbe.check(local, server.localPort, 1_000))
            responder.join(2_000)
            assertFalse(responder.isAlive)
        }
    }

    @Test fun silentDnsCannotConfirmReadiness() = runTest {
        val local = InetAddress.getByName("127.0.0.1")
        DatagramSocket(0, local).use { server ->
            assertFalse(WarpDnsProbe.check(local, server.localPort, 100))
        }
        assertFalse(WarpDnsProbe.check(null))
    }
}
