package androidx.lifecycle;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.ConcurrencyHelpers$Handler28Impl;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.ClassesInfoCache;
import androidx.savedstate.SavedStateRegistry;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class DefaultLifecycleObserverAdapter implements LifecycleEventObserver {
    public final /* synthetic */ int $r8$classId;
    public final Object defaultLifecycleObserver;
    public final Object lifecycleEventObserver;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle$Event.values().length];
            try {
                iArr[Lifecycle$Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle$Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle$Event.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle$Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Lifecycle$Event.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Lifecycle$Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Lifecycle$Event.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ DefaultLifecycleObserverAdapter(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.defaultLifecycleObserver = obj;
        this.lifecycleEventObserver = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, java.lang.Runnable] */
    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle$Event lifecycle$Event) {
        Handler handler;
        switch (this.$r8$classId) {
            case 0:
                EmojiCompatInitializer.AnonymousClass1 anonymousClass1 = (EmojiCompatInitializer.AnonymousClass1) this.defaultLifecycleObserver;
                int i = WhenMappings.$EnumSwitchMapping$0[lifecycle$Event.ordinal()];
                if (i != 3) {
                    if (i == 7) {
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 28) {
                        handler = ConcurrencyHelpers$Handler28Impl.createAsync(Looper.getMainLooper());
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    handler.postDelayed(new Object(), 500L);
                    anonymousClass1.val$lifecycle.removeObserver(anonymousClass1);
                }
                LifecycleEventObserver lifecycleEventObserver = (LifecycleEventObserver) this.lifecycleEventObserver;
                if (lifecycleEventObserver != null) {
                    lifecycleEventObserver.onStateChanged(lifecycleOwner, lifecycle$Event);
                    return;
                }
                return;
            case 1:
                if (lifecycle$Event == Lifecycle$Event.ON_START) {
                    ((LifecycleRegistry) this.defaultLifecycleObserver).removeObserver(this);
                    ((SavedStateRegistry) this.lifecycleEventObserver).runOnNextRecreation();
                    return;
                }
                return;
            default:
                ClassesInfoCache.CallbackInfo callbackInfo = (ClassesInfoCache.CallbackInfo) this.lifecycleEventObserver;
                LifecycleObserver lifecycleObserver = (LifecycleObserver) this.defaultLifecycleObserver;
                HashMap hashMap = callbackInfo.mEventToHandlers;
                ClassesInfoCache.CallbackInfo.invokeMethodsForEvent((List) hashMap.get(lifecycle$Event), lifecycleOwner, lifecycle$Event, lifecycleObserver);
                ClassesInfoCache.CallbackInfo.invokeMethodsForEvent((List) hashMap.get(Lifecycle$Event.ON_ANY), lifecycleOwner, lifecycle$Event, lifecycleObserver);
                return;
        }
    }

    public DefaultLifecycleObserverAdapter(LifecycleObserver lifecycleObserver) {
        this.$r8$classId = 2;
        this.defaultLifecycleObserver = lifecycleObserver;
        ClassesInfoCache classesInfoCache = ClassesInfoCache.sInstance;
        Class<?> cls = lifecycleObserver.getClass();
        ClassesInfoCache.CallbackInfo callbackInfo = (ClassesInfoCache.CallbackInfo) classesInfoCache.mCallbackMap.get(cls);
        this.lifecycleEventObserver = callbackInfo == null ? classesInfoCache.createInfo(cls, null) : callbackInfo;
    }
}
