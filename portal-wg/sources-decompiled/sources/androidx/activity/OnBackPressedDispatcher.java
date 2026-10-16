package androidx.activity;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.Toolbar$Api33Impl$$ExternalSyntheticLambda0;
import androidx.fragment.app.FragmentManager$1;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {
    public boolean backInvokedCallbackRegistered;
    public final Runnable fallbackOnBackPressed;
    public boolean hasEnabledCallbacks;
    public FragmentManager$1 inProgressCallback;
    public OnBackInvokedDispatcher invokedDispatcher;
    public final OnBackInvokedCallback onBackInvokedCallback;
    public final ArrayDeque onBackPressedCallbacks = new ArrayDeque();

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class Api33Impl {
        public static final Api33Impl INSTANCE = new Object();

        public final OnBackInvokedCallback createOnBackInvokedCallback(Function0 onBackInvoked) {
            Intrinsics.checkNotNullParameter(onBackInvoked, "onBackInvoked");
            return new Toolbar$Api33Impl$$ExternalSyntheticLambda0(1, onBackInvoked);
        }

        public final void registerOnBackInvokedCallback(Object dispatcher, int i, Object callback) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) callback);
        }

        public final void unregisterOnBackInvokedCallback(Object dispatcher, Object callback) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).unregisterOnBackInvokedCallback((OnBackInvokedCallback) callback);
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class Api34Impl {
        public static final Api34Impl INSTANCE = new Object();

        public final OnBackInvokedCallback createOnBackAnimationCallback(final Function1 onBackStarted, final Function1 onBackProgressed, final Function0 onBackInvoked, final Function0 onBackCancelled) {
            Intrinsics.checkNotNullParameter(onBackStarted, "onBackStarted");
            Intrinsics.checkNotNullParameter(onBackProgressed, "onBackProgressed");
            Intrinsics.checkNotNullParameter(onBackInvoked, "onBackInvoked");
            Intrinsics.checkNotNullParameter(onBackCancelled, "onBackCancelled");
            return new OnBackAnimationCallback() { // from class: androidx.activity.OnBackPressedDispatcher$Api34Impl$createOnBackAnimationCallback$1
                public final void onBackCancelled() {
                    onBackCancelled.invoke();
                }

                public final void onBackInvoked() {
                    onBackInvoked.invoke();
                }

                public final void onBackProgressed(BackEvent backEvent) {
                    Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                    onBackProgressed.invoke(new BackEventCompat(backEvent));
                }

                public final void onBackStarted(BackEvent backEvent) {
                    Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                    Function1.this.invoke(new BackEventCompat(backEvent));
                }
            };
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class LifecycleOnBackPressedCancellable implements LifecycleEventObserver, Cancellable {
        public OnBackPressedCancellable currentCancellable;
        public final LifecycleRegistry lifecycle;
        public final FragmentManager$1 onBackPressedCallback;
        public final /* synthetic */ OnBackPressedDispatcher this$0;

        public LifecycleOnBackPressedCancellable(OnBackPressedDispatcher onBackPressedDispatcher, LifecycleRegistry lifecycleRegistry, FragmentManager$1 onBackPressedCallback) {
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
            this.this$0 = onBackPressedDispatcher;
            this.lifecycle = lifecycleRegistry;
            this.onBackPressedCallback = onBackPressedCallback;
            lifecycleRegistry.addObserver(this);
        }

        @Override // androidx.activity.Cancellable
        public final void cancel() {
            this.lifecycle.removeObserver(this);
            this.onBackPressedCallback.cancellables.remove(this);
            OnBackPressedCancellable onBackPressedCancellable = this.currentCancellable;
            if (onBackPressedCancellable != null) {
                onBackPressedCancellable.cancel();
            }
            this.currentCancellable = null;
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle$Event lifecycle$Event) {
            if (lifecycle$Event == Lifecycle$Event.ON_START) {
                OnBackPressedDispatcher onBackPressedDispatcher = this.this$0;
                onBackPressedDispatcher.getClass();
                FragmentManager$1 onBackPressedCallback = this.onBackPressedCallback;
                Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
                onBackPressedDispatcher.onBackPressedCallbacks.addLast(onBackPressedCallback);
                OnBackPressedCancellable onBackPressedCancellable = new OnBackPressedCancellable(onBackPressedDispatcher, onBackPressedCallback);
                onBackPressedCallback.cancellables.add(onBackPressedCancellable);
                onBackPressedDispatcher.updateEnabledCallbacks();
                onBackPressedCallback.enabledChangedCallback = new OnBackPressedDispatcher$addCallback$1(0, onBackPressedDispatcher, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0, 1);
                this.currentCancellable = onBackPressedCancellable;
                return;
            }
            if (lifecycle$Event == Lifecycle$Event.ON_STOP) {
                OnBackPressedCancellable onBackPressedCancellable2 = this.currentCancellable;
                if (onBackPressedCancellable2 != null) {
                    onBackPressedCancellable2.cancel();
                    return;
                }
                return;
            }
            if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                cancel();
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class OnBackPressedCancellable implements Cancellable {
        public final FragmentManager$1 onBackPressedCallback;
        public final /* synthetic */ OnBackPressedDispatcher this$0;

        public OnBackPressedCancellable(OnBackPressedDispatcher onBackPressedDispatcher, FragmentManager$1 onBackPressedCallback) {
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
            this.this$0 = onBackPressedDispatcher;
            this.onBackPressedCallback = onBackPressedCallback;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.internal.FunctionReferenceImpl, kotlin.jvm.functions.Function0] */
        @Override // androidx.activity.Cancellable
        public final void cancel() {
            OnBackPressedDispatcher onBackPressedDispatcher = this.this$0;
            ArrayDeque arrayDeque = onBackPressedDispatcher.onBackPressedCallbacks;
            FragmentManager$1 fragmentManager$1 = this.onBackPressedCallback;
            arrayDeque.remove(fragmentManager$1);
            if (Intrinsics.areEqual(onBackPressedDispatcher.inProgressCallback, fragmentManager$1)) {
                fragmentManager$1.getClass();
                onBackPressedDispatcher.inProgressCallback = null;
            }
            fragmentManager$1.cancellables.remove(this);
            ?? r0 = fragmentManager$1.enabledChangedCallback;
            if (r0 != 0) {
                r0.invoke();
            }
            fragmentManager$1.enabledChangedCallback = null;
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        OnBackInvokedCallback createOnBackInvokedCallback;
        this.fallbackOnBackPressed = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                final int i2 = 0;
                final int i3 = 1;
                final int i4 = 0;
                final int i5 = 1;
                createOnBackInvokedCallback = Api34Impl.INSTANCE.createOnBackAnimationCallback(new Function1(this) { // from class: androidx.activity.OnBackPressedDispatcher.1
                    public final /* synthetic */ OnBackPressedDispatcher this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                        this.this$0 = this;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Object obj2;
                        Object obj3;
                        switch (i2) {
                            case 0:
                                BackEventCompat backEvent = (BackEventCompat) obj;
                                Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                                OnBackPressedDispatcher onBackPressedDispatcher = this.this$0;
                                ArrayDeque arrayDeque = onBackPressedDispatcher.onBackPressedCallbacks;
                                ListIterator listIterator = arrayDeque.listIterator(arrayDeque.size());
                                while (true) {
                                    if (listIterator.hasPrevious()) {
                                        obj2 = listIterator.previous();
                                        if (((FragmentManager$1) obj2).isEnabled) {
                                        }
                                    } else {
                                        obj2 = null;
                                    }
                                }
                                onBackPressedDispatcher.inProgressCallback = (FragmentManager$1) obj2;
                                return Unit.INSTANCE;
                            default:
                                BackEventCompat backEvent2 = (BackEventCompat) obj;
                                Intrinsics.checkNotNullParameter(backEvent2, "backEvent");
                                OnBackPressedDispatcher onBackPressedDispatcher2 = this.this$0;
                                if (onBackPressedDispatcher2.inProgressCallback == null) {
                                    ArrayDeque arrayDeque2 = onBackPressedDispatcher2.onBackPressedCallbacks;
                                    ListIterator listIterator2 = arrayDeque2.listIterator(arrayDeque2.size());
                                    while (true) {
                                        if (listIterator2.hasPrevious()) {
                                            obj3 = listIterator2.previous();
                                            if (((FragmentManager$1) obj3).isEnabled) {
                                            }
                                        } else {
                                            obj3 = null;
                                        }
                                    }
                                }
                                return Unit.INSTANCE;
                        }
                    }
                }, new Function1(this) { // from class: androidx.activity.OnBackPressedDispatcher.1
                    public final /* synthetic */ OnBackPressedDispatcher this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                        this.this$0 = this;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Object obj2;
                        Object obj3;
                        switch (i3) {
                            case 0:
                                BackEventCompat backEvent = (BackEventCompat) obj;
                                Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                                OnBackPressedDispatcher onBackPressedDispatcher = this.this$0;
                                ArrayDeque arrayDeque = onBackPressedDispatcher.onBackPressedCallbacks;
                                ListIterator listIterator = arrayDeque.listIterator(arrayDeque.size());
                                while (true) {
                                    if (listIterator.hasPrevious()) {
                                        obj2 = listIterator.previous();
                                        if (((FragmentManager$1) obj2).isEnabled) {
                                        }
                                    } else {
                                        obj2 = null;
                                    }
                                }
                                onBackPressedDispatcher.inProgressCallback = (FragmentManager$1) obj2;
                                return Unit.INSTANCE;
                            default:
                                BackEventCompat backEvent2 = (BackEventCompat) obj;
                                Intrinsics.checkNotNullParameter(backEvent2, "backEvent");
                                OnBackPressedDispatcher onBackPressedDispatcher2 = this.this$0;
                                if (onBackPressedDispatcher2.inProgressCallback == null) {
                                    ArrayDeque arrayDeque2 = onBackPressedDispatcher2.onBackPressedCallbacks;
                                    ListIterator listIterator2 = arrayDeque2.listIterator(arrayDeque2.size());
                                    while (true) {
                                        if (listIterator2.hasPrevious()) {
                                            obj3 = listIterator2.previous();
                                            if (((FragmentManager$1) obj3).isEnabled) {
                                            }
                                        } else {
                                            obj3 = null;
                                        }
                                    }
                                }
                                return Unit.INSTANCE;
                        }
                    }
                }, new Function0(this) { // from class: androidx.activity.OnBackPressedDispatcher.3
                    public final /* synthetic */ OnBackPressedDispatcher this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                        this.this$0 = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Object obj;
                        switch (i4) {
                            case 0:
                                this.this$0.onBackPressed();
                                return Unit.INSTANCE;
                            case 1:
                                OnBackPressedDispatcher onBackPressedDispatcher = this.this$0;
                                if (onBackPressedDispatcher.inProgressCallback == null) {
                                    ArrayDeque arrayDeque = onBackPressedDispatcher.onBackPressedCallbacks;
                                    ListIterator listIterator = arrayDeque.listIterator(arrayDeque.size());
                                    while (true) {
                                        if (listIterator.hasPrevious()) {
                                            obj = listIterator.previous();
                                            if (((FragmentManager$1) obj).isEnabled) {
                                            }
                                        } else {
                                            obj = null;
                                        }
                                    }
                                }
                                onBackPressedDispatcher.inProgressCallback = null;
                                return Unit.INSTANCE;
                            default:
                                this.this$0.onBackPressed();
                                return Unit.INSTANCE;
                        }
                    }
                }, new Function0(this) { // from class: androidx.activity.OnBackPressedDispatcher.3
                    public final /* synthetic */ OnBackPressedDispatcher this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                        this.this$0 = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Object obj;
                        switch (i5) {
                            case 0:
                                this.this$0.onBackPressed();
                                return Unit.INSTANCE;
                            case 1:
                                OnBackPressedDispatcher onBackPressedDispatcher = this.this$0;
                                if (onBackPressedDispatcher.inProgressCallback == null) {
                                    ArrayDeque arrayDeque = onBackPressedDispatcher.onBackPressedCallbacks;
                                    ListIterator listIterator = arrayDeque.listIterator(arrayDeque.size());
                                    while (true) {
                                        if (listIterator.hasPrevious()) {
                                            obj = listIterator.previous();
                                            if (((FragmentManager$1) obj).isEnabled) {
                                            }
                                        } else {
                                            obj = null;
                                        }
                                    }
                                }
                                onBackPressedDispatcher.inProgressCallback = null;
                                return Unit.INSTANCE;
                            default:
                                this.this$0.onBackPressed();
                                return Unit.INSTANCE;
                        }
                    }
                });
            } else {
                final int i6 = 2;
                createOnBackInvokedCallback = Api33Impl.INSTANCE.createOnBackInvokedCallback(new Function0(this) { // from class: androidx.activity.OnBackPressedDispatcher.3
                    public final /* synthetic */ OnBackPressedDispatcher this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                        this.this$0 = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Object obj;
                        switch (i6) {
                            case 0:
                                this.this$0.onBackPressed();
                                return Unit.INSTANCE;
                            case 1:
                                OnBackPressedDispatcher onBackPressedDispatcher = this.this$0;
                                if (onBackPressedDispatcher.inProgressCallback == null) {
                                    ArrayDeque arrayDeque = onBackPressedDispatcher.onBackPressedCallbacks;
                                    ListIterator listIterator = arrayDeque.listIterator(arrayDeque.size());
                                    while (true) {
                                        if (listIterator.hasPrevious()) {
                                            obj = listIterator.previous();
                                            if (((FragmentManager$1) obj).isEnabled) {
                                            }
                                        } else {
                                            obj = null;
                                        }
                                    }
                                }
                                onBackPressedDispatcher.inProgressCallback = null;
                                return Unit.INSTANCE;
                            default:
                                this.this$0.onBackPressed();
                                return Unit.INSTANCE;
                        }
                    }
                });
            }
            this.onBackInvokedCallback = createOnBackInvokedCallback;
        }
    }

    public final void addCallback(LifecycleOwner lifecycleOwner, FragmentManager$1 onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        LifecycleRegistry lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.state == Lifecycle$State.DESTROYED) {
            return;
        }
        onBackPressedCallback.cancellables.add(new LifecycleOnBackPressedCancellable(this, lifecycle, onBackPressedCallback));
        updateEnabledCallbacks();
        onBackPressedCallback.enabledChangedCallback = new OnBackPressedDispatcher$addCallback$1(0, this, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void onBackPressed() {
        FragmentManager$1 fragmentManager$1;
        FragmentManager$1 fragmentManager$12 = this.inProgressCallback;
        if (fragmentManager$12 == null) {
            ArrayDeque arrayDeque = this.onBackPressedCallbacks;
            arrayDeque.getClass();
            ListIterator listIterator = arrayDeque.listIterator(arrayDeque.size);
            while (true) {
                if (listIterator.hasPrevious()) {
                    fragmentManager$1 = listIterator.previous();
                    if (((FragmentManager$1) fragmentManager$1).isEnabled) {
                        break;
                    }
                } else {
                    fragmentManager$1 = 0;
                    break;
                }
            }
            fragmentManager$12 = fragmentManager$1;
        }
        this.inProgressCallback = null;
        if (fragmentManager$12 != null) {
            switch (fragmentManager$12.$r8$classId) {
                case 0:
                    FragmentManagerImpl fragmentManagerImpl = (FragmentManagerImpl) fragmentManager$12.this$0;
                    fragmentManagerImpl.execPendingActions(true);
                    if (fragmentManagerImpl.mOnBackPressedCallback.isEnabled) {
                        fragmentManagerImpl.popBackStackImmediate();
                        return;
                    } else {
                        fragmentManagerImpl.mOnBackPressedDispatcher.onBackPressed();
                        return;
                    }
                default:
                    ((Function1) fragmentManager$12.this$0).invoke(fragmentManager$12);
                    return;
            }
        }
        this.fallbackOnBackPressed.run();
    }

    public final void updateBackInvokedCallbackState(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.invokedDispatcher;
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.onBackInvokedCallback) != null) {
            Api33Impl api33Impl = Api33Impl.INSTANCE;
            if (z && !this.backInvokedCallbackRegistered) {
                api33Impl.registerOnBackInvokedCallback(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                this.backInvokedCallbackRegistered = true;
            } else if (!z && this.backInvokedCallbackRegistered) {
                api33Impl.unregisterOnBackInvokedCallback(onBackInvokedDispatcher, onBackInvokedCallback);
                this.backInvokedCallbackRegistered = false;
            }
        }
    }

    public final void updateEnabledCallbacks() {
        boolean z = this.hasEnabledCallbacks;
        boolean z2 = false;
        ArrayDeque arrayDeque = this.onBackPressedCallbacks;
        if (arrayDeque == null || !arrayDeque.isEmpty()) {
            Iterator it = arrayDeque.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((FragmentManager$1) it.next()).isEnabled) {
                    z2 = true;
                    break;
                }
            }
        }
        this.hasEnabledCallbacks = z2;
        if (z2 != z && Build.VERSION.SDK_INT >= 33) {
            updateBackInvokedCallbackState(z2);
        }
    }
}
