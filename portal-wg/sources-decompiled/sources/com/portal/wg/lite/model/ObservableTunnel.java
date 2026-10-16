package com.portal.wg.lite.model;

import android.util.Log;
import androidx.databinding.BaseObservable;
import com.portal.wg.lite.Application$onCreate$4;
import com.portal.wg.lite.backend.Statistics;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.config.Config;
import com.portal.wg.lite.databinding.Keyed;
import com.portal.wg.lite.model.TunnelManager$delete$2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ObservableTunnel extends BaseObservable implements Keyed, Tunnel {
    public Config config;
    public ConnectionStatus connectionStatus;
    public final TunnelManager manager;
    public String name;
    public Tunnel.State state;
    public Statistics statistics;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class ConnectionStatus {
        public static final /* synthetic */ ConnectionStatus[] $VALUES;
        public static final ConnectionStatus CONNECTED;
        public static final ConnectionStatus CONNECTING;
        public static final ConnectionStatus DISCONNECTED;

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, com.portal.wg.lite.model.ObservableTunnel$ConnectionStatus] */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, com.portal.wg.lite.model.ObservableTunnel$ConnectionStatus] */
        /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, com.portal.wg.lite.model.ObservableTunnel$ConnectionStatus] */
        static {
            ?? r0 = new Enum("DISCONNECTED", 0);
            DISCONNECTED = r0;
            ?? r1 = new Enum("CONNECTING", 1);
            CONNECTING = r1;
            ?? r2 = new Enum("CONNECTED", 2);
            CONNECTED = r2;
            $VALUES = new ConnectionStatus[]{r0, r1, r2};
        }

        public static ConnectionStatus valueOf(String str) {
            return (ConnectionStatus) Enum.valueOf(ConnectionStatus.class, str);
        }

        public static ConnectionStatus[] values() {
            return (ConnectionStatus[]) $VALUES.clone();
        }
    }

    public ObservableTunnel(TunnelManager tunnelManager, String name, Config config, Tunnel.State state) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.manager = tunnelManager;
        this.name = name;
        this.state = state;
        this.connectionStatus = ConnectionStatus.DISCONNECTED;
        this.config = config;
    }

    public final Config getConfig() {
        if (this.config == null) {
            AwaitKt.launch$default(ResultKt.getApplicationScope(this), null, new TunnelManager$delete$2.AnonymousClass1(this, null, 2), 3);
        }
        return this.config;
    }

    public final Object getConfigAsync(SuspendLambda suspendLambda) {
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        return AwaitKt.withContext(MainDispatcherLoader.dispatcher.immediate, new TunnelManager$delete$2.AnonymousClass1(this, null, 3), suspendLambda);
    }

    @Override // com.portal.wg.lite.databinding.Keyed
    public final String getKey() {
        return this.name;
    }

    public final Object getStatisticsAsync(ContinuationImpl continuationImpl) {
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        return AwaitKt.withContext(MainDispatcherLoader.dispatcher.immediate, new TunnelManager$delete$2.AnonymousClass1(this, null, 4), continuationImpl);
    }

    public final void onConnectionStatusChanged(ConnectionStatus connectionStatus) {
        if (connectionStatus != this.connectionStatus) {
            this.connectionStatus = connectionStatus;
            notifyPropertyChanged(7);
            Log.d("AmneziaWG/ObservableTunnel", "Connection status changed for " + this.name + ": " + connectionStatus);
        }
    }

    public final void onStateChanged(Tunnel.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Tunnel.State state2 = Tunnel.State.UP;
        ConnectionStatus connectionStatus = ConnectionStatus.DISCONNECTED;
        if (state != state2) {
            this.statistics = null;
            notifyPropertyChanged(45);
            onConnectionStatusChanged(connectionStatus);
        } else if (this.connectionStatus == connectionStatus) {
            onConnectionStatusChanged(ConnectionStatus.CONNECTING);
        }
        this.state = state;
        notifyPropertyChanged(44);
    }

    public final Object setConfigAsync(Config config, ContinuationImpl continuationImpl) {
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        return AwaitKt.withContext(MainDispatcherLoader.dispatcher.immediate, new ObservableTunnel$setConfigAsync$2(this, config, null, 0), continuationImpl);
    }

    public final Object setStateAsync(Tunnel.State state, SuspendLambda suspendLambda) {
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        return AwaitKt.withContext(MainDispatcherLoader.dispatcher.immediate, new Application$onCreate$4(state, this, (Continuation) null, 9), suspendLambda);
    }
}
