package com.portal.wg.lite.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.portal.wg.lite.Application$$ExternalSyntheticLambda1;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.AwaitKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class NetworkState {
    public final SynchronizedLazyImpl connectivityManager$delegate;
    public final Context context;
    public Network currentNetwork;
    public boolean isListenerBound;
    public final SynchronizedLazyImpl networkCallback$delegate;
    public final Application$$ExternalSyntheticLambda1 onNetworkChange;
    public boolean validated;
    public NetworkType currentNetworkType = NetworkType.NONE;
    public final SynchronizedLazyImpl handler$delegate = new SynchronizedLazyImpl(new NetworkState$$ExternalSyntheticLambda0(0));
    public final SynchronizedLazyImpl networkRequest$delegate = new SynchronizedLazyImpl(new NetworkState$$ExternalSyntheticLambda0(2));

    public NetworkState(Context context, Application$$ExternalSyntheticLambda1 application$$ExternalSyntheticLambda1) {
        this.context = context;
        this.onNetworkChange = application$$ExternalSyntheticLambda1;
        final int i = 0;
        this.connectivityManager$delegate = new SynchronizedLazyImpl(new Function0(this) { // from class: com.portal.wg.lite.util.NetworkState$$ExternalSyntheticLambda1
            public final /* synthetic */ NetworkState f$0;

            {
                this.f$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        Object systemService = ContextCompat.Api23Impl.getSystemService(this.f$0.context, ConnectivityManager.class);
                        Intrinsics.checkNotNull(systemService);
                        return (ConnectivityManager) systemService;
                    default:
                        final NetworkState networkState = this.f$0;
                        return new ConnectivityManager.NetworkCallback() { // from class: com.portal.wg.lite.util.NetworkState$networkCallback$2$1
                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public final void onAvailable(Network network) {
                                Intrinsics.checkNotNullParameter(network, "network");
                                Log.d("AmneziaWG/NetworkState", "onAvailable: " + network);
                            }

                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                                NetworkType networkType;
                                Intrinsics.checkNotNullParameter(network, "network");
                                Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
                                boolean hasTransport = networkCapabilities.hasTransport(1);
                                NetworkType networkType2 = NetworkType.OTHER;
                                NetworkType networkType3 = NetworkType.CELLULAR;
                                NetworkType networkType4 = NetworkType.WIFI;
                                if (hasTransport) {
                                    networkType = networkType4;
                                } else if (networkCapabilities.hasTransport(0)) {
                                    networkType = networkType3;
                                } else {
                                    networkType = networkType2;
                                }
                                Log.d("AmneziaWG/NetworkState", "onCapabilitiesChanged: network=" + network + ", type=" + networkType + ", validated=" + networkCapabilities.hasCapability(16));
                                if (networkCapabilities.hasTransport(1)) {
                                    networkType2 = networkType4;
                                } else if (networkCapabilities.hasTransport(0)) {
                                    networkType2 = networkType3;
                                }
                                boolean hasCapability = networkCapabilities.hasCapability(16);
                                NetworkState networkState2 = NetworkState.this;
                                Network network2 = networkState2.currentNetwork;
                                if (network2 == null) {
                                    networkState2.currentNetwork = network;
                                    networkState2.currentNetworkType = networkType2;
                                    networkState2.validated = hasCapability;
                                    Log.d("AmneziaWG/NetworkState", "Initial network: " + networkType2 + ", validated: " + hasCapability);
                                    return;
                                }
                                if (network2.equals(network) && networkState2.currentNetworkType == networkType2) {
                                    if (!networkState2.validated && hasCapability) {
                                        networkState2.validated = true;
                                        Log.d("AmneziaWG/NetworkState", "Network validated: " + networkType2);
                                        networkState2.getHandler().post(new NetworkState$networkCallback$2$1$$ExternalSyntheticLambda0(networkState2, networkType2, 1));
                                        return;
                                    }
                                    return;
                                }
                                NetworkType networkType5 = networkState2.currentNetworkType;
                                networkState2.currentNetwork = network;
                                networkState2.currentNetworkType = networkType2;
                                networkState2.validated = false;
                                Log.d("AmneziaWG/NetworkState", "Network changed: " + networkType5 + " -> " + networkType2);
                                if (hasCapability) {
                                    networkState2.validated = true;
                                    networkState2.getHandler().post(new NetworkState$networkCallback$2$1$$ExternalSyntheticLambda1(0, networkState2, networkType5, networkType2));
                                }
                            }

                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public final void onLost(Network network) {
                                Intrinsics.checkNotNullParameter(network, "network");
                                NetworkState networkState2 = NetworkState.this;
                                Log.d("AmneziaWG/NetworkState", "onLost: " + network + ", currentNetwork: " + networkState2.currentNetwork);
                                if (Intrinsics.areEqual(networkState2.currentNetwork, network)) {
                                    NetworkType networkType = networkState2.currentNetworkType;
                                    networkState2.currentNetwork = null;
                                    networkState2.currentNetworkType = NetworkType.NONE;
                                    networkState2.validated = false;
                                    Log.d("AmneziaWG/NetworkState", "Network lost: " + networkType + " -> NONE");
                                    networkState2.getHandler().post(new NetworkState$networkCallback$2$1$$ExternalSyntheticLambda0(networkState2, networkType, 0));
                                }
                            }
                        };
                }
            }
        });
        final int i2 = 1;
        this.networkCallback$delegate = new SynchronizedLazyImpl(new Function0(this) { // from class: com.portal.wg.lite.util.NetworkState$$ExternalSyntheticLambda1
            public final /* synthetic */ NetworkState f$0;

            {
                this.f$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        Object systemService = ContextCompat.Api23Impl.getSystemService(this.f$0.context, ConnectivityManager.class);
                        Intrinsics.checkNotNull(systemService);
                        return (ConnectivityManager) systemService;
                    default:
                        final NetworkState networkState = this.f$0;
                        return new ConnectivityManager.NetworkCallback() { // from class: com.portal.wg.lite.util.NetworkState$networkCallback$2$1
                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public final void onAvailable(Network network) {
                                Intrinsics.checkNotNullParameter(network, "network");
                                Log.d("AmneziaWG/NetworkState", "onAvailable: " + network);
                            }

                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                                NetworkType networkType;
                                Intrinsics.checkNotNullParameter(network, "network");
                                Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
                                boolean hasTransport = networkCapabilities.hasTransport(1);
                                NetworkType networkType2 = NetworkType.OTHER;
                                NetworkType networkType3 = NetworkType.CELLULAR;
                                NetworkType networkType4 = NetworkType.WIFI;
                                if (hasTransport) {
                                    networkType = networkType4;
                                } else if (networkCapabilities.hasTransport(0)) {
                                    networkType = networkType3;
                                } else {
                                    networkType = networkType2;
                                }
                                Log.d("AmneziaWG/NetworkState", "onCapabilitiesChanged: network=" + network + ", type=" + networkType + ", validated=" + networkCapabilities.hasCapability(16));
                                if (networkCapabilities.hasTransport(1)) {
                                    networkType2 = networkType4;
                                } else if (networkCapabilities.hasTransport(0)) {
                                    networkType2 = networkType3;
                                }
                                boolean hasCapability = networkCapabilities.hasCapability(16);
                                NetworkState networkState2 = NetworkState.this;
                                Network network2 = networkState2.currentNetwork;
                                if (network2 == null) {
                                    networkState2.currentNetwork = network;
                                    networkState2.currentNetworkType = networkType2;
                                    networkState2.validated = hasCapability;
                                    Log.d("AmneziaWG/NetworkState", "Initial network: " + networkType2 + ", validated: " + hasCapability);
                                    return;
                                }
                                if (network2.equals(network) && networkState2.currentNetworkType == networkType2) {
                                    if (!networkState2.validated && hasCapability) {
                                        networkState2.validated = true;
                                        Log.d("AmneziaWG/NetworkState", "Network validated: " + networkType2);
                                        networkState2.getHandler().post(new NetworkState$networkCallback$2$1$$ExternalSyntheticLambda0(networkState2, networkType2, 1));
                                        return;
                                    }
                                    return;
                                }
                                NetworkType networkType5 = networkState2.currentNetworkType;
                                networkState2.currentNetwork = network;
                                networkState2.currentNetworkType = networkType2;
                                networkState2.validated = false;
                                Log.d("AmneziaWG/NetworkState", "Network changed: " + networkType5 + " -> " + networkType2);
                                if (hasCapability) {
                                    networkState2.validated = true;
                                    networkState2.getHandler().post(new NetworkState$networkCallback$2$1$$ExternalSyntheticLambda1(0, networkState2, networkType5, networkType2));
                                }
                            }

                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public final void onLost(Network network) {
                                Intrinsics.checkNotNullParameter(network, "network");
                                NetworkState networkState2 = NetworkState.this;
                                Log.d("AmneziaWG/NetworkState", "onLost: " + network + ", currentNetwork: " + networkState2.currentNetwork);
                                if (Intrinsics.areEqual(networkState2.currentNetwork, network)) {
                                    NetworkType networkType = networkState2.currentNetworkType;
                                    networkState2.currentNetwork = null;
                                    networkState2.currentNetworkType = NetworkType.NONE;
                                    networkState2.validated = false;
                                    Log.d("AmneziaWG/NetworkState", "Network lost: " + networkType + " -> NONE");
                                    networkState2.getHandler().post(new NetworkState$networkCallback$2$1$$ExternalSyntheticLambda0(networkState2, networkType, 0));
                                }
                            }
                        };
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0079 A[Catch: Exception -> 0x0096, SecurityException -> 0x0098, TRY_ENTER, TryCatch #2 {SecurityException -> 0x0098, Exception -> 0x0096, blocks: (B:12:0x006b, B:15:0x0079, B:16:0x00d3, B:23:0x009e, B:24:0x00bb), top: B:11:0x006b }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object bindNetworkListener(ContinuationImpl continuationImpl) {
        NetworkState$bindNetworkListener$1 networkState$bindNetworkListener$1;
        int i;
        Unit unit;
        int i2;
        Object delay;
        CoroutineSingletons coroutineSingletons;
        int i3;
        if (continuationImpl instanceof NetworkState$bindNetworkListener$1) {
            networkState$bindNetworkListener$1 = (NetworkState$bindNetworkListener$1) continuationImpl;
            int i4 = networkState$bindNetworkListener$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                networkState$bindNetworkListener$1.label = i4 - Integer.MIN_VALUE;
                Object obj = networkState$bindNetworkListener$1.result;
                i = networkState$bindNetworkListener$1.label;
                unit = Unit.INSTANCE;
                if (i == 0) {
                    if (i == 1) {
                        int i5 = networkState$bindNetworkListener$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        i2 = i5;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    if (this.isListenerBound) {
                        Log.d("AmneziaWG/NetworkState", "Network listener already bound");
                        return unit;
                    }
                    if (ContextCompat.checkSelfPermission(this.context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
                        Log.e("AmneziaWG/NetworkState", "ACCESS_NETWORK_STATE permission not granted, cannot bind network listener");
                        return unit;
                    }
                    Log.i("AmneziaWG/NetworkState", "Binding network listener (SDK " + Build.VERSION.SDK_INT + ")");
                    i2 = 0;
                }
                do {
                    try {
                        i3 = Build.VERSION.SDK_INT;
                        SynchronizedLazyImpl synchronizedLazyImpl = this.networkCallback$delegate;
                        SynchronizedLazyImpl synchronizedLazyImpl2 = this.networkRequest$delegate;
                        SynchronizedLazyImpl synchronizedLazyImpl3 = this.connectivityManager$delegate;
                        if (i3 < 31) {
                            ConnectivityManager connectivityManager = (ConnectivityManager) synchronizedLazyImpl3.getValue();
                            Object value = synchronizedLazyImpl2.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                            connectivityManager.registerBestMatchingNetworkCallback((NetworkRequest) value, (ConnectivityManager.NetworkCallback) synchronizedLazyImpl.getValue(), getHandler());
                        } else if (i3 >= 26) {
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) synchronizedLazyImpl3.getValue();
                            Object value2 = synchronizedLazyImpl2.getValue();
                            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                            connectivityManager2.registerNetworkCallback((NetworkRequest) value2, (ConnectivityManager.NetworkCallback) synchronizedLazyImpl.getValue(), getHandler());
                        } else {
                            ConnectivityManager connectivityManager3 = (ConnectivityManager) synchronizedLazyImpl3.getValue();
                            Object value3 = synchronizedLazyImpl2.getValue();
                            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                            connectivityManager3.registerNetworkCallback((NetworkRequest) value3, (ConnectivityManager.NetworkCallback) synchronizedLazyImpl.getValue());
                        }
                        this.isListenerBound = true;
                        Log.i("AmneziaWG/NetworkState", "Network listener bound successfully");
                        return unit;
                    } catch (SecurityException e) {
                        Log.e("AmneziaWG/NetworkState", "Failed to bind network listener: " + e);
                        String message = e.getMessage();
                        if (message != null && StringsKt__StringsKt.startsWith(message, "Package android does not belong to", false)) {
                            i2++;
                            if (i2 < 5) {
                                networkState$bindNetworkListener$1.I$0 = i2;
                                networkState$bindNetworkListener$1.label = 1;
                                delay = AwaitKt.delay(1000L, networkState$bindNetworkListener$1);
                                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            } else {
                                throw e;
                            }
                        } else {
                            throw e;
                        }
                    } catch (Exception e2) {
                        Log.e("AmneziaWG/NetworkState", "Failed to bind network listener", e2);
                        throw e2;
                    }
                } while (delay != coroutineSingletons);
                return coroutineSingletons;
            }
        }
        networkState$bindNetworkListener$1 = new NetworkState$bindNetworkListener$1(this, continuationImpl);
        Object obj2 = networkState$bindNetworkListener$1.result;
        i = networkState$bindNetworkListener$1.label;
        unit = Unit.INSTANCE;
        if (i == 0) {
        }
        do {
            i3 = Build.VERSION.SDK_INT;
            SynchronizedLazyImpl synchronizedLazyImpl4 = this.networkCallback$delegate;
            SynchronizedLazyImpl synchronizedLazyImpl22 = this.networkRequest$delegate;
            SynchronizedLazyImpl synchronizedLazyImpl32 = this.connectivityManager$delegate;
            if (i3 < 31) {
            }
            this.isListenerBound = true;
            Log.i("AmneziaWG/NetworkState", "Network listener bound successfully");
            return unit;
        } while (delay != coroutineSingletons);
        return coroutineSingletons;
    }

    public final Handler getHandler() {
        return (Handler) this.handler$delegate.getValue();
    }
}
