package androidx.lifecycle;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class LiveData$AlwaysActiveObserver extends LiveData$ObserverWrapper {
    @Override // androidx.lifecycle.LiveData$ObserverWrapper
    public final boolean shouldBeActive() {
        return true;
    }
}
