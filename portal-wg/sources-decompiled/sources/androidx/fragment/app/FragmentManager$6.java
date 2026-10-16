package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultRegistry$CallbackAndContract;
import androidx.core.os.BundleKt;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class FragmentManager$6 implements LifecycleEventObserver {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;
    public final /* synthetic */ Object val$lifecycle;
    public final /* synthetic */ Object val$listener;
    public final /* synthetic */ String val$requestKey;

    public /* synthetic */ FragmentManager$6(Object obj, String str, Object obj2, Object obj3, int i) {
        this.$r8$classId = i;
        this.this$0 = obj;
        this.val$requestKey = str;
        this.val$listener = obj2;
        this.val$lifecycle = obj3;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle$Event lifecycle$Event) {
        Bundle bundle;
        switch (this.$r8$classId) {
            case 0:
                FragmentManagerImpl fragmentManagerImpl = (FragmentManagerImpl) this.this$0;
                Map map = fragmentManagerImpl.mResults;
                Lifecycle$Event lifecycle$Event2 = Lifecycle$Event.ON_START;
                String str = this.val$requestKey;
                if (lifecycle$Event == lifecycle$Event2 && (bundle = (Bundle) map.get(str)) != null) {
                    ((FragmentResultListener) this.val$listener).onFragmentResult(str, bundle);
                    map.remove(str);
                    if (FragmentManagerImpl.isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "Clearing fragment result with key ".concat(str));
                    }
                }
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    ((LifecycleRegistry) this.val$lifecycle).removeObserver(this);
                    fragmentManagerImpl.mResultListeners.remove(str);
                    return;
                }
                return;
            default:
                BundleKt bundleKt = (BundleKt) this.val$lifecycle;
                ActivityResultCallback activityResultCallback = (ActivityResultCallback) this.val$listener;
                ComponentActivity.AnonymousClass1 anonymousClass1 = (ComponentActivity.AnonymousClass1) this.this$0;
                boolean equals = Lifecycle$Event.ON_START.equals(lifecycle$Event);
                String str2 = this.val$requestKey;
                if (equals) {
                    HashMap hashMap = anonymousClass1.mKeyToCallback;
                    Bundle bundle2 = anonymousClass1.mPendingResults;
                    HashMap hashMap2 = anonymousClass1.mParsedPendingResults;
                    hashMap.put(str2, new ActivityResultRegistry$CallbackAndContract(activityResultCallback, bundleKt));
                    if (hashMap2.containsKey(str2)) {
                        Object obj = hashMap2.get(str2);
                        hashMap2.remove(str2);
                        activityResultCallback.onActivityResult(obj);
                    }
                    ActivityResult activityResult = (ActivityResult) bundle2.getParcelable(str2);
                    if (activityResult != null) {
                        bundle2.remove(str2);
                        activityResultCallback.onActivityResult(bundleKt.parseResult(activityResult.mResultCode, activityResult.mData));
                        return;
                    }
                    return;
                }
                if (Lifecycle$Event.ON_STOP.equals(lifecycle$Event)) {
                    anonymousClass1.mKeyToCallback.remove(str2);
                    return;
                } else {
                    if (Lifecycle$Event.ON_DESTROY.equals(lifecycle$Event)) {
                        anonymousClass1.unregister(str2);
                        return;
                    }
                    return;
                }
        }
    }
}
