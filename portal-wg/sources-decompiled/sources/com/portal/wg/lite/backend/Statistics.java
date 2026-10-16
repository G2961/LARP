package com.portal.wg.lite.backend;

import android.os.SystemClock;
import com.portal.wg.lite.crypto.Key;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Statistics {
    public final HashMap stats = new HashMap();
    public long lastTouched = SystemClock.elapsedRealtime();

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class PeerStats {
        public final long latestHandshakeEpochMillis;
        public final long rxBytes;
        public final long txBytes;

        public PeerStats(long j, long j2, long j3) {
            this.rxBytes = j;
            this.txBytes = j2;
            this.latestHandshakeEpochMillis = j3;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof PeerStats) {
                PeerStats peerStats = (PeerStats) obj;
                if (this.rxBytes == peerStats.rxBytes && this.txBytes == peerStats.txBytes && this.latestHandshakeEpochMillis == peerStats.latestHandshakeEpochMillis) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.latestHandshakeEpochMillis) + ((Long.hashCode(this.txBytes) + (Long.hashCode(this.rxBytes) * 31)) * 31);
        }

        public final String toString() {
            String[] split;
            Object[] objArr = {Long.valueOf(this.rxBytes), Long.valueOf(this.txBytes), Long.valueOf(this.latestHandshakeEpochMillis)};
            if ("rxBytes;txBytes;latestHandshakeEpochMillis".length() == 0) {
                split = new String[0];
            } else {
                split = "rxBytes;txBytes;latestHandshakeEpochMillis".split(";");
            }
            StringBuilder sb = new StringBuilder();
            sb.append(PeerStats.class.getSimpleName());
            sb.append("[");
            for (int i = 0; i < split.length; i++) {
                sb.append(split[i]);
                sb.append("=");
                sb.append(objArr[i]);
                if (i != split.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }

    public final void add(Key key, long j, long j2, long j3) {
        this.stats.put(key, new PeerStats(j, j2, j3));
        this.lastTouched = SystemClock.elapsedRealtime();
    }

    public final long totalRx() {
        Iterator it = this.stats.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            j += ((PeerStats) it.next()).rxBytes;
        }
        return j;
    }

    public final long totalTx() {
        Iterator it = this.stats.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            j += ((PeerStats) it.next()).txBytes;
        }
        return j;
    }
}
