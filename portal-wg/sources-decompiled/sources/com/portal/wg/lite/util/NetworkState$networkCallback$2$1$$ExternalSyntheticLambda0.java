package com.portal.wg.lite.util;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class NetworkState$networkCallback$2$1$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ NetworkState f$0;
    public final /* synthetic */ NetworkType f$1;

    public /* synthetic */ NetworkState$networkCallback$2$1$$ExternalSyntheticLambda0(NetworkState networkState, NetworkType networkType, int i) {
        this.$r8$classId = i;
        this.f$0 = networkState;
        this.f$1 = networkType;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.onNetworkChange.invoke(this.f$1, NetworkType.NONE);
                return;
            default:
                NetworkState networkState = this.f$0;
                networkState.onNetworkChange.invoke(networkState.currentNetworkType, this.f$1);
                return;
        }
    }
}
