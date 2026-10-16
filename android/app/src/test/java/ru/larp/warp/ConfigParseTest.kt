package ru.larp.warp

import org.amnezia.awg.config.BadConfigException
import org.amnezia.awg.config.Config
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.BufferedReader
import java.io.StringReader

class ConfigParseTest {

    @Test
    fun parseStandardWireGuardConfig() {
        val conf = """
            [Interface]
            Address = 10.0.0.2/32
            PrivateKey = AQEBAQEBAQEBAQEBAQEBAQEBAQEBAQEBAQEBAQEBAQE=
            DNS = 1.1.1.1

            [Peer]
            PublicKey = AgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgI=
            Endpoint = 198.51.100.1:51820
            AllowedIPs = 0.0.0.0/0
        """.trimIndent()

        val parsed = Config.parse(BufferedReader(StringReader(conf)))
        assertNotNull(parsed)
        assertEquals(1, parsed.peers.size)
        val peer = parsed.peers.first()
        val endpoint = peer.endpoint.orElse(null)
        assertNotNull(endpoint)
        assertEquals("198.51.100.1", endpoint.host)
        assertEquals(51820, endpoint.port)
    }

    @Test
    fun parseAmneziaWgConfigWithJunkHeaders() {
        val conf = """
            # Name = Тестовый AWG узел
            [Interface]
            Address = 10.136.1.53/32
            PrivateKey = IEoTHP3PyUke1Jumhab8Nu/f+MVAYYKzmCpO5Te99nM=
            DNS = 8.8.4.4, 1.1.1.1
            Jc = 43
            Jmin = 147
            Jmax = 937
            S1 = 110
            S2 = 120
            H1 = 1593635057
            H2 = 430880481
            H3 = 1214405368
            H4 = 1739253821

            [Peer]
            PublicKey = hXvwetCANoEol0j80d8XuDmgNGwP+Ui25BH2MKxGJBE=
            Endpoint = nl03awg.kcufwfgnkr.net:60136
            AllowedIPs = 0.0.0.0/0
        """.trimIndent()

        val parsed = Config.parse(BufferedReader(StringReader(conf)))
        assertNotNull(parsed)
        val iface = parsed.`interface`
        assertEquals(43, iface.junkPacketCount.orElse(-1))
        assertEquals(147, iface.junkPacketMinSize.orElse(-1))
        assertEquals(937, iface.junkPacketMaxSize.orElse(-1))
        assertEquals(110, iface.initPacketJunkSize.orElse(-1))
        assertEquals(120, iface.responsePacketJunkSize.orElse(-1))
        assertEquals("1593635057", iface.initPacketMagicHeader.orElse(""))

        // Проверяем преобразование в amneziawg-go формат для нативного ядра
        val goConfig = parsed.toAwgUserspaceString()
        assertTrue("Go-конфиг должен содержать jc", goConfig.contains("jc=43"))
        assertTrue("Go-конфиг должен содержать h1", goConfig.contains("h1=1593635057"))
    }

    @Test
    fun parseAmneziaWg31Features() {
        val conf31 = """
            # Name = AWG 3.1 Конфиг
            [Interface]
            Address = 10.136.1.53/32
            PrivateKey = IEoTHP3PyUke1Jumhab8Nu/f+MVAYYKzmCpO5Te99nM=
            DNS = 1.1.1.1
            Jc = 4
            Jmin = 40
            Jmax = 70
            S1 = 15
            S2 = 25
            H1 = 1
            H2 = 2
            H3 = 3
            H4 = 4
            RandomTrailers = on
            DisableCookies = on

            [Peer]
            PublicKey = hXvwetCANoEol0j80d8XuDmgNGwP+Ui25BH2MKxGJBE=
            Endpoint = 198.51.100.1:51820
            AllowedIPs = 0.0.0.0/0
        """.trimIndent()

        val parsed = Config.parse(BufferedReader(StringReader(conf31)))
        assertNotNull(parsed)
        val iface = parsed.`interface`
        assertEquals("on", iface.randomTrailers.orElse(""))
        assertEquals("on", iface.disableCookies.orElse(""))

        val goConfig = parsed.toAwgUserspaceString()
        assertTrue("AWG 3.1 UAPI должно содержать random_trailers=1", goConfig.contains("random_trailers=1"))
        assertTrue("AWG 3.1 UAPI должно содержать disable_cookies=1", goConfig.contains("disable_cookies=1"))
    }

    @Test(expected = BadConfigException::class)
    fun parseInvalidConfigThrowsException() {
        val broken = """
            [Interface]
            Address = not_an_ip
        """.trimIndent()
        Config.parse(BufferedReader(StringReader(broken)))
    }
}
