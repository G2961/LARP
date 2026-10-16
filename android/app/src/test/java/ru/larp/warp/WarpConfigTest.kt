package ru.larp.warp

import org.amnezia.awg.config.Config
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.BufferedReader
import java.io.StringReader

/**
 * Проверяет, что шаблон конфига WarpRegistrar (включая спец-пакет I1 и
 * AWG-параметры обфускации) корректно парсится парсером из tunnel-release.aar.
 */
class WarpConfigTest {

    @Test
    fun parseGeneratedWarpTemplate() {
        val text = ru.larp.warp.data.WarpRegistrar.buildConfig(
            privateKey = "IEoTHP3PyUke1Jumhab8Nu/f+MVAYYKzmCpO5Te99nM=",
            addressV4 = "172.16.0.2",
            addressV6 = "2606:4700:110:8d32:421b:157:1b68:866a",
        )

        assertTrue(text.contains("I1 = <b 0x"))
        val config = Config.parse(BufferedReader(StringReader(text)))
        assertNotNull(config)
        assertEquals(1, config.peers.size)

        val iface = config.getInterface()
        assertEquals(
            "bmXOC+F1FxEMF9dyiK2H5/1SUtzH0JuVo51h2wPfgyo=",
            config.peers.first().publicKey.toBase64(),
        )
        assertEquals(5, iface.junkPacketCount.get().toInt())
        assertEquals(100, iface.junkPacketMinSize.get().toInt())
        assertEquals(200, iface.junkPacketMaxSize.get().toInt())
        // Нулевые S1/S2 парсер осознанно схлопывает в Optional.empty()
        assertTrue(iface.initPacketJunkSize.isEmpty)
        assertTrue(iface.responsePacketJunkSize.isEmpty)
        assertEquals("1", iface.initPacketMagicHeader.get())
        assertEquals("2", iface.responsePacketMagicHeader.get())
        assertEquals("3", iface.underloadPacketMagicHeader.get())
        assertEquals("4", iface.transportPacketMagicHeader.get())
        assertTrue(iface.specialJunkI1.get().startsWith("<b 0xc7"))

        val endpoint = config.peers.first().endpoint.get()
        assertEquals("engage.cloudflareclient.com", endpoint.host)
        assertEquals(4500, endpoint.port)
    }

    @Test
    fun applyEndpointReplacesEndpointLine() {
        val config = ru.larp.warp.data.WarpRegistrar.buildConfig(
            privateKey = "IEoTHP3PyUke1Jumhab8Nu/f+MVAYYKzmCpO5Te99nM=",
            addressV4 = "172.16.0.2",
            addressV6 = "2606:4700:110:8d32:421b:157:1b68:866a",
        )
        val adjusted = ru.larp.warp.data.WarpEndpoints.applyEndpoint(config, "162.159.193.1:2408")

        assertTrue(adjusted.contains("Endpoint = 162.159.193.1:2408"))
        assertFalse(adjusted.contains("engage.cloudflareclient.com"))
        // Остальное не должно пострадать
        assertTrue(adjusted.contains("I1 = <b 0x"))
        assertTrue(adjusted.contains("AllowedIPs = 0.0.0.0/0, ::/0"))
        // Должен по-прежнему парситься
        val parsed = Config.parse(BufferedReader(StringReader(adjusted)))
        assertEquals("162.159.193.1", parsed.peers.first().endpoint.get().host)
        assertEquals(2408, parsed.peers.first().endpoint.get().port)
    }

    @Test
    fun applyEndpointAddsLineWhenMissing() {
        val withoutEndpoint = """
            [Interface]
            PrivateKey = IEoTHP3PyUke1Jumhab8Nu/f+MVAYYKzmCpO5Te99nM=

            [Peer]
            PublicKey = bmXOC+F1FxEMF9dyiK2H5/1SUtzH0JuVo51h2wPfgyo=
        """.trimIndent()
        val adjusted = ru.larp.warp.data.WarpEndpoints.applyEndpoint(withoutEndpoint, "162.159.192.3:2408")

        assertTrue(adjusted.contains("Endpoint = 162.159.192.3:2408"))
        val parsed = Config.parse(BufferedReader(StringReader(adjusted)))
        assertEquals("162.159.192.3", parsed.peers.first().endpoint.get().host)
    }
}
