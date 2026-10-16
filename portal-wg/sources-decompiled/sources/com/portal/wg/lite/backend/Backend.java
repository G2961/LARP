package com.portal.wg.lite.backend;

import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.config.Config;
import java.util.Set;
import kotlinx.coroutines.flow.SafeFlow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public interface Backend {
    Set getRunningTunnelNames();

    Tunnel.State getState(Tunnel tunnel);

    Statistics getStatistics(Tunnel tunnel);

    String getVersion();

    Tunnel.State setState(Tunnel.State state, Tunnel tunnel, Config config);

    void setStatusCallback(SafeFlow safeFlow);
}
