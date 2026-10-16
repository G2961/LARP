package com.portal.wg.lite.config;

import java.net.Inet4Address;
import java.net.InetAddress;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class InetNetwork {
    public final InetAddress address;
    public final int mask;

    public InetNetwork(InetAddress inetAddress, int i) {
        this.address = inetAddress;
        this.mask = i;
    }

    public static InetNetwork parse(String str) {
        String str2;
        int i;
        int i2;
        int lastIndexOf = str.lastIndexOf(47);
        if (lastIndexOf >= 0) {
            str2 = str.substring(lastIndexOf + 1);
            try {
                i = Integer.parseInt(str2, 10);
                str = str.substring(0, lastIndexOf);
            } catch (NumberFormatException unused) {
                throw new ParseException(Integer.class, str2, null, null);
            }
        } else {
            str2 = "";
            i = -1;
        }
        InetAddress parse = InetAddresses.parse(str);
        if (parse instanceof Inet4Address) {
            i2 = 32;
        } else {
            i2 = 128;
        }
        if (i <= i2) {
            if (i < 0) {
                i = i2;
            }
            return new InetNetwork(parse, i);
        }
        throw new ParseException(InetNetwork.class, str2, "Invalid network mask", null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InetNetwork)) {
            return false;
        }
        InetNetwork inetNetwork = (InetNetwork) obj;
        if (!this.address.equals(inetNetwork.address) || this.mask != inetNetwork.mask) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.address.hashCode() ^ this.mask;
    }

    public final String toString() {
        return this.address.getHostAddress() + '/' + this.mask;
    }
}
