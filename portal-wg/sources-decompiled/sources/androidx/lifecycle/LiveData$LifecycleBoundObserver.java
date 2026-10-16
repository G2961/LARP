package androidx.lifecycle;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class LiveData$LifecycleBoundObserver extends LiveData$ObserverWrapper implements LifecycleEventObserver {
    public final LifecycleOwner mOwner;
    public final /* synthetic */ MutableLiveData this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveData$LifecycleBoundObserver(MutableLiveData mutableLiveData, LifecycleOwner lifecycleOwner, Observer observer) {
        super(mutableLiveData, observer);
        this.this$0 = mutableLiveData;
        this.mOwner = lifecycleOwner;
    }

    @Override // androidx.lifecycle.LiveData$ObserverWrapper
    public final void detachObserver() {
        this.mOwner.getLifecycle().removeObserver(this);
    }

    @Override // androidx.lifecycle.LiveData$ObserverWrapper
    public final boolean isAttachedTo(LifecycleOwner lifecycleOwner) {
        if (this.mOwner == lifecycleOwner) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle$Event lifecycle$Event) {
        LifecycleOwner lifecycleOwner2 = this.mOwner;
        Lifecycle$State lifecycle$State = lifecycleOwner2.getLifecycle().state;
        if (lifecycle$State == Lifecycle$State.DESTROYED) {
            this.this$0.removeObserver(this.mObserver);
            return;
        }
        Lifecycle$State lifecycle$State2 = null;
        while (lifecycle$State2 != lifecycle$State) {
            activeStateChanged(shouldBeActive());
            lifecycle$State2 = lifecycle$State;
            lifecycle$State = lifecycleOwner2.getLifecycle().state;
        }
    }

    @Override // androidx.lifecycle.LiveData$ObserverWrapper
    public final boolean shouldBeActive() {
        if (this.mOwner.getLifecycle().state.compareTo(Lifecycle$State.STARTED) >= 0) {
            return true;
        }
        return false;
    }
}
