package kotlinx.coroutines;

import com.portal.wg.lite.util.TunnelImporter$importTunnel$2;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public interface Deferred extends Job {
    Object await(TunnelImporter$importTunnel$2 tunnelImporter$importTunnel$2);

    Object getCompleted();
}
