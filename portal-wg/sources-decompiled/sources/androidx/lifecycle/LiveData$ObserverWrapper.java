package androidx.lifecycle;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class LiveData$ObserverWrapper {
    public boolean mActive;
    public int mLastVersion = -1;
    public final Observer mObserver;
    public final /* synthetic */ MutableLiveData this$0;

    public LiveData$ObserverWrapper(MutableLiveData mutableLiveData, Observer observer) {
        this.this$0 = mutableLiveData;
        this.mObserver = observer;
    }

    public final void activeStateChanged(boolean z) {
        int i;
        if (z != this.mActive) {
            this.mActive = z;
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            MutableLiveData mutableLiveData = this.this$0;
            int i2 = mutableLiveData.mActiveCount;
            mutableLiveData.mActiveCount = i + i2;
            if (!mutableLiveData.mChangingActiveState) {
                mutableLiveData.mChangingActiveState = true;
                while (true) {
                    try {
                        int i3 = mutableLiveData.mActiveCount;
                        if (i2 == i3) {
                            break;
                        } else {
                            i2 = i3;
                        }
                    } finally {
                        mutableLiveData.mChangingActiveState = false;
                    }
                }
            }
            if (this.mActive) {
                mutableLiveData.dispatchingValue(this);
            }
        }
    }

    public boolean isAttachedTo(LifecycleOwner lifecycleOwner) {
        return false;
    }

    public abstract boolean shouldBeActive();

    public void detachObserver() {
    }
}
