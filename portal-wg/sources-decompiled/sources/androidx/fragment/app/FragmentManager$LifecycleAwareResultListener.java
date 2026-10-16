package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.LifecycleRegistry;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class FragmentManager$LifecycleAwareResultListener implements FragmentResultListener {
    public final LifecycleRegistry mLifecycle;
    public final FragmentResultListener mListener;
    public final FragmentManager$6 mObserver;

    public FragmentManager$LifecycleAwareResultListener(LifecycleRegistry lifecycleRegistry, FragmentResultListener fragmentResultListener, FragmentManager$6 fragmentManager$6) {
        this.mLifecycle = lifecycleRegistry;
        this.mListener = fragmentResultListener;
        this.mObserver = fragmentManager$6;
    }

    @Override // androidx.fragment.app.FragmentResultListener
    public final void onFragmentResult(String str, Bundle bundle) {
        this.mListener.onFragmentResult(str, bundle);
    }
}
