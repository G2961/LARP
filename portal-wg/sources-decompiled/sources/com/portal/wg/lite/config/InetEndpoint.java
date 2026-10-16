package com.portal.wg.lite.config;

import j$.time.Duration;
import j$.time.Instant;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.util.Optional;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class InetEndpoint {
    public static final Pattern BARE_IPV6 = Pattern.compile("^[^\\[\\]]*:[^\\[\\]]*");
    public static final Pattern FORBIDDEN_CHARACTERS = Pattern.compile("[/?#]");
    public final String host;
    public final boolean isResolved;
    public final int port;
    public InetEndpoint resolved;
    public final Object lock = new Object();
    public Instant lastResolution = Instant.EPOCH;

    public InetEndpoint(int i, String str, boolean z) {
        this.host = str;
        this.isResolved = z;
        this.port = i;
    }

    public static InetEndpoint parse(String str) {
        if (!FORBIDDEN_CHARACTERS.matcher(str).find()) {
            try {
                URI uri = new URI("awg://" + str);
                if (uri.getPort() >= 0 && uri.getPort() <= 65535) {
                    try {
                        InetAddresses.parse(uri.getHost());
                        return new InetEndpoint(uri.getPort(), uri.getHost(), true);
                    } catch (ParseException unused) {
                        return new InetEndpoint(uri.getPort(), uri.getHost(), false);
                    }
                }
                throw new ParseException(InetEndpoint.class, str, "Missing/invalid port number", null);
            } catch (URISyntaxException e) {
                throw new ParseException(InetEndpoint.class, str, null, e);
            }
        }
        throw new ParseException(InetEndpoint.class, str, "Forbidden characters", null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InetEndpoint)) {
            return false;
        }
        InetEndpoint inetEndpoint = (InetEndpoint) obj;
        if (!this.host.equals(inetEndpoint.host) || this.port != inetEndpoint.port) {
            return false;
        }
        return true;
    }

    public final Optional getResolved() {
        Optional ofNullable;
        if (this.isResolved) {
            return Optional.of(this);
        }
        synchronized (this.lock) {
            try {
                if (Duration.between(this.lastResolution, Instant.now()).toMinutes() > 1) {
                    try {
                        InetAddress[] allByName = InetAddress.getAllByName(this.host);
                        int i = 0;
                        InetAddress inetAddress = allByName[0];
                        int length = allByName.length;
                        while (true) {
                            if (i >= length) {
                                break;
                            }
                            InetAddress inetAddress2 = allByName[i];
                            if (inetAddress2 instanceof Inet4Address) {
                                inetAddress = inetAddress2;
                                break;
                            }
                            i++;
                        }
                        this.resolved = new InetEndpoint(this.port, inetAddress.getHostAddress(), true);
                        this.lastResolution = Instant.now();
                    } catch (UnknownHostException unused) {
                        this.resolved = null;
                    }
                }
                ofNullable = Optional.ofNullable(this.resolved);
            } catch (Throwable th) {
                throw th;
            }
        }
        return ofNullable;
    }

    public final int hashCode() {
        return this.host.hashCode() ^ this.port;
    }

    public final String toString() {
        boolean z;
        boolean z2 = this.isResolved;
        String str = this.host;
        if (z2 && BARE_IPV6.matcher(str).matches()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            str = "[" + str + ']';
        }
        sb.append(str);
        sb.append(':');
        sb.append(this.port);
        return sb.toString();
    }
}
