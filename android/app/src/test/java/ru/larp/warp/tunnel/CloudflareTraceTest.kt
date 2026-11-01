package ru.larp.warp.tunnel

import org.junit.Assert.*
import org.junit.Test

class CloudflareTraceTest {
    @Test fun equivalentIpv6SpellingsIdentifyTheSameExit() {
        assertTrue(CloudflareTrace.exitMatchesServer("2001:db8::1", "2001:0db8:0000:0000:0000:0000:0000:0001"))
        assertTrue(CloudflareTrace.exitMatchesServer("2001:0db8:0:0:0:0:0:1", "2001:db8::1"))
    }

    @Test fun differentExitAddressesCannotConfirmTheTunnel() {
        assertFalse(CloudflareTrace.exitMatchesServer("2001:db8::1", "2001:db8::2"))
        assertFalse(CloudflareTrace.exitMatchesServer("192.0.2.1", "192.0.2.2"))
        assertFalse(CloudflareTrace.exitMatchesServer("192.0.2.1", ""))
        assertTrue(CloudflareTrace.exitMatchesServer("192.0.2.1", "192.0.2.1"))
    }
}
