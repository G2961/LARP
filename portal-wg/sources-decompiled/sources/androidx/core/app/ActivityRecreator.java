package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import androidx.biometric.BiometricFragment;
import androidx.biometric.BiometricPrompt$AuthenticationResult;
import androidx.biometric.BiometricViewModel;
import androidx.core.content.res.CamUtils;
import androidx.core.provider.FontRequestWorker;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.fragment.app.Fragment;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.LimitedDispatcher;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class ActivityRecreator {
    public static final Class activityThreadClass;
    public static final Handler mainHandler = new Handler(Looper.getMainLooper());
    public static final Field mainThreadField;
    public static final Method performStopActivity2ParamsMethod;
    public static final Method performStopActivity3ParamsMethod;
    public static final Method requestRelaunchActivityMethod;
    public static final Field tokenField;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.core.app.ActivityRecreator$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public Object val$callbacks;
        public final /* synthetic */ Object val$token;

        public /* synthetic */ AnonymousClass1(Object obj, int i, Object obj2) {
            this.$r8$classId = i;
            this.val$token = obj;
            this.val$callbacks = obj2;
        }

        /* JADX WARN: Type inference failed for: r1v4, types: [androidx.core.os.BundleKt, java.lang.Object] */
        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ((LifecycleCheckCallbacks) this.val$callbacks).currentlyRecreatingToken = this.val$token;
                    return;
                case 1:
                    BiometricViewModel biometricViewModel = ((BiometricFragment) this.val$token).mViewModel;
                    if (biometricViewModel.mClientCallback == null) {
                        biometricViewModel.mClientCallback = new Object();
                    }
                    biometricViewModel.mClientCallback.onAuthenticationSucceeded((BiometricPrompt$AuthenticationResult) this.val$callbacks);
                    return;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    ((Application) this.val$token).unregisterActivityLifecycleCallbacks((LifecycleCheckCallbacks) this.val$callbacks);
                    return;
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    Object obj = this.val$callbacks;
                    try {
                        Method method = ActivityRecreator.performStopActivity3ParamsMethod;
                        Object obj2 = this.val$token;
                        if (method != null) {
                            method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                        } else {
                            ActivityRecreator.performStopActivity2ParamsMethod.invoke(obj2, obj, Boolean.FALSE);
                        }
                        return;
                    } catch (RuntimeException e) {
                        if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                            throw e;
                        }
                        return;
                    } catch (Throwable th) {
                        Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
                        return;
                    }
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    Fragment.AnonymousClass7 anonymousClass7 = (Fragment.AnonymousClass7) this.val$callbacks;
                    Typeface typeface = (Typeface) this.val$token;
                    CamUtils camUtils = (CamUtils) anonymousClass7.this$0;
                    if (camUtils != null) {
                        camUtils.onFontRetrieved(typeface);
                        return;
                    }
                    return;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    ((FontRequestWorker.AnonymousClass2) this.val$callbacks).accept(this.val$token);
                    return;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    ((CancellableContinuationImpl) this.val$callbacks).resumeUndispatched((HandlerContext) this.val$token);
                    return;
                default:
                    LimitedDispatcher limitedDispatcher = (LimitedDispatcher) this.val$token;
                    CoroutineDispatcher coroutineDispatcher = limitedDispatcher.dispatcher;
                    int i = 0;
                    while (true) {
                        try {
                            ((Runnable) this.val$callbacks).run();
                        } catch (Throwable th2) {
                            AwaitKt.handleCoroutineException(th2, EmptyCoroutineContext.INSTANCE);
                        }
                        Runnable obtainTaskOrDeallocateWorker = limitedDispatcher.obtainTaskOrDeallocateWorker();
                        if (obtainTaskOrDeallocateWorker != null) {
                            this.val$callbacks = obtainTaskOrDeallocateWorker;
                            i++;
                            if (i >= 16 && coroutineDispatcher.isDispatchNeeded()) {
                                coroutineDispatcher.dispatch(limitedDispatcher, this);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    break;
            }
        }

        public /* synthetic */ AnonymousClass1(Object obj, Object obj2, int i, boolean z) {
            this.$r8$classId = i;
            this.val$callbacks = obj;
            this.val$token = obj2;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:1|2|3|4|5|6|7|8|9|10|(12:33|34|13|(6:29|30|16|(3:24|25|26)|20|21)|15|16|(1:18)|24|25|26|20|21)|12|13|(0)|15|16|(0)|24|25|26|20|21) */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        Class<?> cls;
        Field field;
        Field field2;
        Method declaredMethod;
        Class cls2;
        Method declaredMethod2;
        Class cls3;
        int i;
        Method method = null;
        try {
            cls = Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            cls = null;
        }
        activityThreadClass = cls;
        try {
            field = Activity.class.getDeclaredField("mMainThread");
            field.setAccessible(true);
        } catch (Throwable unused2) {
            field = null;
        }
        mainThreadField = field;
        try {
            field2 = Activity.class.getDeclaredField("mToken");
            field2.setAccessible(true);
        } catch (Throwable unused3) {
            field2 = null;
        }
        tokenField = field2;
        Class cls4 = activityThreadClass;
        Class cls5 = Boolean.TYPE;
        if (cls4 != null) {
            try {
                declaredMethod = cls4.getDeclaredMethod("performStopActivity", IBinder.class, cls5, String.class);
                declaredMethod.setAccessible(true);
            } catch (Throwable unused4) {
            }
            performStopActivity3ParamsMethod = declaredMethod;
            cls2 = activityThreadClass;
            if (cls2 != null) {
                try {
                    declaredMethod2 = cls2.getDeclaredMethod("performStopActivity", IBinder.class, cls5);
                    declaredMethod2.setAccessible(true);
                } catch (Throwable unused5) {
                }
                performStopActivity2ParamsMethod = declaredMethod2;
                cls3 = activityThreadClass;
                i = Build.VERSION.SDK_INT;
                if ((i != 26 || i == 27) && cls3 != null) {
                    Class cls6 = Integer.TYPE;
                    Class cls7 = Boolean.TYPE;
                    Method declaredMethod3 = cls3.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls6, cls7, Configuration.class, Configuration.class, cls7, cls7);
                    declaredMethod3.setAccessible(true);
                    method = declaredMethod3;
                }
                requestRelaunchActivityMethod = method;
            }
            declaredMethod2 = null;
            performStopActivity2ParamsMethod = declaredMethod2;
            cls3 = activityThreadClass;
            i = Build.VERSION.SDK_INT;
            if (i != 26) {
            }
            Class cls62 = Integer.TYPE;
            Class cls72 = Boolean.TYPE;
            Method declaredMethod32 = cls3.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls62, cls72, Configuration.class, Configuration.class, cls72, cls72);
            declaredMethod32.setAccessible(true);
            method = declaredMethod32;
            requestRelaunchActivityMethod = method;
        }
        declaredMethod = null;
        performStopActivity3ParamsMethod = declaredMethod;
        cls2 = activityThreadClass;
        if (cls2 != null) {
        }
        declaredMethod2 = null;
        performStopActivity2ParamsMethod = declaredMethod2;
        cls3 = activityThreadClass;
        i = Build.VERSION.SDK_INT;
        if (i != 26) {
        }
        Class cls622 = Integer.TYPE;
        Class cls722 = Boolean.TYPE;
        Method declaredMethod322 = cls3.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls622, cls722, Configuration.class, Configuration.class, cls722, cls722);
        declaredMethod322.setAccessible(true);
        method = declaredMethod322;
        requestRelaunchActivityMethod = method;
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class LifecycleCheckCallbacks implements Application.ActivityLifecycleCallbacks {
        public Object currentlyRecreatingToken;
        public Activity mActivity;
        public final int mRecreatingHashCode;
        public boolean mStarted = false;
        public boolean mDestroyed = false;
        public boolean mStopQueued = false;

        public LifecycleCheckCallbacks(Activity activity) {
            this.mActivity = activity;
            this.mRecreatingHashCode = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            if (this.mActivity == activity) {
                this.mActivity = null;
                this.mDestroyed = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            if (this.mDestroyed && !this.mStopQueued && !this.mStarted) {
                Object obj = this.currentlyRecreatingToken;
                try {
                    Object obj2 = ActivityRecreator.tokenField.get(activity);
                    if (obj2 == obj && activity.hashCode() == this.mRecreatingHashCode) {
                        ActivityRecreator.mainHandler.postAtFrontOfQueue(new AnonymousClass1(ActivityRecreator.mainThreadField.get(activity), 3, obj2));
                        this.mStopQueued = true;
                        this.currentlyRecreatingToken = null;
                    }
                } catch (Throwable th) {
                    Log.e("ActivityRecreator", "Exception while fetching field values", th);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            if (this.mActivity == activity) {
                this.mStarted = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
