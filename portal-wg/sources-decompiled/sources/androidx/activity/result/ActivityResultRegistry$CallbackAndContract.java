package androidx.activity.result;

import androidx.core.os.BundleKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ActivityResultRegistry$CallbackAndContract {
    public final ActivityResultCallback mCallback;
    public final BundleKt mContract;

    public ActivityResultRegistry$CallbackAndContract(ActivityResultCallback activityResultCallback, BundleKt bundleKt) {
        this.mCallback = activityResultCallback;
        this.mContract = bundleKt;
    }
}
