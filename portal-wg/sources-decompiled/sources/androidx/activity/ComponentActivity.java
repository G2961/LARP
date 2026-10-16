package androidx.activity;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.contextaware.ContextAwareHelper;
import androidx.activity.contextaware.OnContextAvailableListener;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistry$2;
import androidx.activity.result.ActivityResultRegistry$CallbackAndContract;
import androidx.activity.result.ActivityResultRegistry$LifecycleContainer;
import androidx.activity.result.IntentSenderRequest;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.MultiWindowModeChangedInfo;
import androidx.core.app.PictureInPictureModeChangedInfo;
import androidx.core.os.BundleKt;
import androidx.core.util.Consumer;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.MenuProvider;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.Fragment$$ExternalSyntheticLambda1;
import androidx.fragment.app.FragmentManager$6;
import androidx.fragment.app.FragmentViewLifecycleOwner;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData$1;
import androidx.lifecycle.ReportFragment;
import androidx.lifecycle.SavedStateHandleSupport$DEFAULT_ARGS_KEY$1;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.lifecycle.ViewModelProvider$Factory;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import androidx.savedstate.Recreator;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.tracing.Trace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.portal.wg.lite.Application$$ExternalSyntheticLambda0;
import com.portal.wg.lite.fragment.BaseFragment;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.random.Random;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class ComponentActivity extends androidx.core.app.ComponentActivity implements ViewModelStoreOwner, HasDefaultViewModelProviderFactory, SavedStateRegistryOwner {
    public final AnonymousClass1 mActivityResultRegistry;
    public final ContextAwareHelper mContextAwareHelper;
    public SavedStateViewModelFactory mDefaultFactory;
    public boolean mDispatchingOnMultiWindowModeChanged;
    public boolean mDispatchingOnPictureInPictureModeChanged;
    public final FullyDrawnReporter mFullyDrawnReporter;
    public final LifecycleRegistry mLifecycleRegistry;
    public final MenuHostHelper mMenuHostHelper;
    public final AtomicInteger mNextLocalRequestCode;
    public OnBackPressedDispatcher mOnBackPressedDispatcher;
    public final CopyOnWriteArrayList mOnConfigurationChangedListeners;
    public final CopyOnWriteArrayList mOnMultiWindowModeChangedListeners;
    public final CopyOnWriteArrayList mOnNewIntentListeners;
    public final CopyOnWriteArrayList mOnPictureInPictureModeChangedListeners;
    public final CopyOnWriteArrayList mOnTrimMemoryListeners;
    public final ReportFullyDrawnExecutorApi16Impl mReportFullyDrawnExecutor;
    public final FullyDrawnReporter mSavedStateRegistryController;
    public ViewModelStore mViewModelStore;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.activity.ComponentActivity$2 */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements LifecycleEventObserver {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ AppCompatActivity this$0;

        public /* synthetic */ AnonymousClass2(AppCompatActivity appCompatActivity, int i) {
            r2 = i;
            r1 = appCompatActivity;
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle$Event lifecycle$Event) {
            View view;
            switch (r2) {
                case 0:
                    if (lifecycle$Event == Lifecycle$Event.ON_STOP) {
                        Window window = r1.getWindow();
                        if (window != null) {
                            view = window.peekDecorView();
                        } else {
                            view = null;
                        }
                        if (view != null) {
                            view.cancelPendingInputEvents();
                            return;
                        }
                        return;
                    }
                    return;
                case 1:
                    if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                        r1.mContextAwareHelper.context = null;
                        if (!r1.isChangingConfigurations()) {
                            r1.getViewModelStore().clear();
                        }
                        ReportFullyDrawnExecutorApi16Impl reportFullyDrawnExecutorApi16Impl = r1.mReportFullyDrawnExecutor;
                        AppCompatActivity appCompatActivity = reportFullyDrawnExecutorApi16Impl.this$0;
                        appCompatActivity.getWindow().getDecorView().removeCallbacks(reportFullyDrawnExecutorApi16Impl);
                        appCompatActivity.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(reportFullyDrawnExecutorApi16Impl);
                        return;
                    }
                    return;
                default:
                    AppCompatActivity appCompatActivity2 = r1;
                    if (appCompatActivity2.mViewModelStore == null) {
                        NonConfigurationInstances nonConfigurationInstances = (NonConfigurationInstances) appCompatActivity2.getLastNonConfigurationInstance();
                        if (nonConfigurationInstances != null) {
                            appCompatActivity2.mViewModelStore = nonConfigurationInstances.viewModelStore;
                        }
                        if (appCompatActivity2.mViewModelStore == null) {
                            appCompatActivity2.mViewModelStore = new ViewModelStore();
                        }
                    }
                    ((ComponentActivity) appCompatActivity2).mLifecycleRegistry.removeObserver(this);
                    return;
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class Api33Impl {
        public static OnBackInvokedDispatcher getOnBackInvokedDispatcher(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class NonConfigurationInstances {
        public ViewModelStore viewModelStore;
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class ReportFullyDrawnExecutorApi16Impl implements Executor, ViewTreeObserver.OnDrawListener, Runnable {
        public final long mEndWatchTimeMillis = SystemClock.uptimeMillis() + 10000;
        public Runnable mRunnable;
        public final /* synthetic */ AppCompatActivity this$0;

        public ReportFullyDrawnExecutorApi16Impl(AppCompatActivity appCompatActivity) {
            this.this$0 = appCompatActivity;
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.mRunnable = runnable;
            this.this$0.getWindow().getDecorView().postOnAnimation(new Fragment$$ExternalSyntheticLambda1(2, this));
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public final void onDraw() {
            boolean z;
            Runnable runnable = this.mRunnable;
            if (runnable != null) {
                runnable.run();
                this.mRunnable = null;
                FullyDrawnReporter fullyDrawnReporter = this.this$0.mFullyDrawnReporter;
                synchronized (fullyDrawnReporter.lock) {
                    z = fullyDrawnReporter.reportedFullyDrawn;
                }
                if (z) {
                    this.this$0.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            if (SystemClock.uptimeMillis() > this.mEndWatchTimeMillis) {
                this.this$0.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }
    }

    public ComponentActivity() {
        super.mLifecycleRegistry = new LifecycleRegistry(this);
        this.mContextAwareHelper = new ContextAwareHelper();
        AppCompatActivity appCompatActivity = (AppCompatActivity) this;
        this.mMenuHostHelper = new MenuHostHelper(new Fragment$$ExternalSyntheticLambda1(1, appCompatActivity));
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.mLifecycleRegistry = lifecycleRegistry;
        FullyDrawnReporter fullyDrawnReporter = new FullyDrawnReporter(this);
        this.mSavedStateRegistryController = fullyDrawnReporter;
        this.mOnBackPressedDispatcher = null;
        ReportFullyDrawnExecutorApi16Impl reportFullyDrawnExecutorApi16Impl = new ReportFullyDrawnExecutorApi16Impl(appCompatActivity);
        this.mReportFullyDrawnExecutor = reportFullyDrawnExecutorApi16Impl;
        this.mFullyDrawnReporter = new FullyDrawnReporter(reportFullyDrawnExecutorApi16Impl, new Application$$ExternalSyntheticLambda0(appCompatActivity, 1));
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mActivityResultRegistry = new AnonymousClass1(appCompatActivity);
        this.mOnConfigurationChangedListeners = new CopyOnWriteArrayList();
        this.mOnTrimMemoryListeners = new CopyOnWriteArrayList();
        this.mOnNewIntentListeners = new CopyOnWriteArrayList();
        this.mOnMultiWindowModeChangedListeners = new CopyOnWriteArrayList();
        this.mOnPictureInPictureModeChangedListeners = new CopyOnWriteArrayList();
        this.mDispatchingOnMultiWindowModeChanged = false;
        this.mDispatchingOnPictureInPictureModeChanged = false;
        lifecycleRegistry.addObserver(new LifecycleEventObserver() { // from class: androidx.activity.ComponentActivity.2
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ AppCompatActivity this$0;

            public /* synthetic */ AnonymousClass2(AppCompatActivity appCompatActivity2, int i) {
                r2 = i;
                r1 = appCompatActivity2;
            }

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle$Event lifecycle$Event) {
                View view;
                switch (r2) {
                    case 0:
                        if (lifecycle$Event == Lifecycle$Event.ON_STOP) {
                            Window window = r1.getWindow();
                            if (window != null) {
                                view = window.peekDecorView();
                            } else {
                                view = null;
                            }
                            if (view != null) {
                                view.cancelPendingInputEvents();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                            r1.mContextAwareHelper.context = null;
                            if (!r1.isChangingConfigurations()) {
                                r1.getViewModelStore().clear();
                            }
                            ReportFullyDrawnExecutorApi16Impl reportFullyDrawnExecutorApi16Impl2 = r1.mReportFullyDrawnExecutor;
                            AppCompatActivity appCompatActivity2 = reportFullyDrawnExecutorApi16Impl2.this$0;
                            appCompatActivity2.getWindow().getDecorView().removeCallbacks(reportFullyDrawnExecutorApi16Impl2);
                            appCompatActivity2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(reportFullyDrawnExecutorApi16Impl2);
                            return;
                        }
                        return;
                    default:
                        AppCompatActivity appCompatActivity22 = r1;
                        if (appCompatActivity22.mViewModelStore == null) {
                            NonConfigurationInstances nonConfigurationInstances = (NonConfigurationInstances) appCompatActivity22.getLastNonConfigurationInstance();
                            if (nonConfigurationInstances != null) {
                                appCompatActivity22.mViewModelStore = nonConfigurationInstances.viewModelStore;
                            }
                            if (appCompatActivity22.mViewModelStore == null) {
                                appCompatActivity22.mViewModelStore = new ViewModelStore();
                            }
                        }
                        ((ComponentActivity) appCompatActivity22).mLifecycleRegistry.removeObserver(this);
                        return;
                }
            }
        });
        lifecycleRegistry.addObserver(new LifecycleEventObserver() { // from class: androidx.activity.ComponentActivity.2
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ AppCompatActivity this$0;

            public /* synthetic */ AnonymousClass2(AppCompatActivity appCompatActivity2, int i) {
                r2 = i;
                r1 = appCompatActivity2;
            }

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle$Event lifecycle$Event) {
                View view;
                switch (r2) {
                    case 0:
                        if (lifecycle$Event == Lifecycle$Event.ON_STOP) {
                            Window window = r1.getWindow();
                            if (window != null) {
                                view = window.peekDecorView();
                            } else {
                                view = null;
                            }
                            if (view != null) {
                                view.cancelPendingInputEvents();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                            r1.mContextAwareHelper.context = null;
                            if (!r1.isChangingConfigurations()) {
                                r1.getViewModelStore().clear();
                            }
                            ReportFullyDrawnExecutorApi16Impl reportFullyDrawnExecutorApi16Impl2 = r1.mReportFullyDrawnExecutor;
                            AppCompatActivity appCompatActivity2 = reportFullyDrawnExecutorApi16Impl2.this$0;
                            appCompatActivity2.getWindow().getDecorView().removeCallbacks(reportFullyDrawnExecutorApi16Impl2);
                            appCompatActivity2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(reportFullyDrawnExecutorApi16Impl2);
                            return;
                        }
                        return;
                    default:
                        AppCompatActivity appCompatActivity22 = r1;
                        if (appCompatActivity22.mViewModelStore == null) {
                            NonConfigurationInstances nonConfigurationInstances = (NonConfigurationInstances) appCompatActivity22.getLastNonConfigurationInstance();
                            if (nonConfigurationInstances != null) {
                                appCompatActivity22.mViewModelStore = nonConfigurationInstances.viewModelStore;
                            }
                            if (appCompatActivity22.mViewModelStore == null) {
                                appCompatActivity22.mViewModelStore = new ViewModelStore();
                            }
                        }
                        ((ComponentActivity) appCompatActivity22).mLifecycleRegistry.removeObserver(this);
                        return;
                }
            }
        });
        lifecycleRegistry.addObserver(new LifecycleEventObserver() { // from class: androidx.activity.ComponentActivity.2
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ AppCompatActivity this$0;

            public /* synthetic */ AnonymousClass2(AppCompatActivity appCompatActivity2, int i) {
                r2 = i;
                r1 = appCompatActivity2;
            }

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle$Event lifecycle$Event) {
                View view;
                switch (r2) {
                    case 0:
                        if (lifecycle$Event == Lifecycle$Event.ON_STOP) {
                            Window window = r1.getWindow();
                            if (window != null) {
                                view = window.peekDecorView();
                            } else {
                                view = null;
                            }
                            if (view != null) {
                                view.cancelPendingInputEvents();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                            r1.mContextAwareHelper.context = null;
                            if (!r1.isChangingConfigurations()) {
                                r1.getViewModelStore().clear();
                            }
                            ReportFullyDrawnExecutorApi16Impl reportFullyDrawnExecutorApi16Impl2 = r1.mReportFullyDrawnExecutor;
                            AppCompatActivity appCompatActivity2 = reportFullyDrawnExecutorApi16Impl2.this$0;
                            appCompatActivity2.getWindow().getDecorView().removeCallbacks(reportFullyDrawnExecutorApi16Impl2);
                            appCompatActivity2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(reportFullyDrawnExecutorApi16Impl2);
                            return;
                        }
                        return;
                    default:
                        AppCompatActivity appCompatActivity22 = r1;
                        if (appCompatActivity22.mViewModelStore == null) {
                            NonConfigurationInstances nonConfigurationInstances = (NonConfigurationInstances) appCompatActivity22.getLastNonConfigurationInstance();
                            if (nonConfigurationInstances != null) {
                                appCompatActivity22.mViewModelStore = nonConfigurationInstances.viewModelStore;
                            }
                            if (appCompatActivity22.mViewModelStore == null) {
                                appCompatActivity22.mViewModelStore = new ViewModelStore();
                            }
                        }
                        ((ComponentActivity) appCompatActivity22).mLifecycleRegistry.removeObserver(this);
                        return;
                }
            }
        });
        fullyDrawnReporter.performAttach();
        LifecycleOwnerKt.enableSavedStateHandles(this);
        ((SavedStateRegistry) fullyDrawnReporter.onReportCallbacks).registerSavedStateProvider("android:support:activity-result", new ComponentActivity$$ExternalSyntheticLambda2(appCompatActivity2, 0));
        addOnContextAvailableListener(new ComponentActivity$$ExternalSyntheticLambda3(appCompatActivity2, 0));
    }

    public static /* synthetic */ void access$001(ComponentActivity componentActivity) {
        super.onBackPressed();
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.core.view.MenuHostHelper$$ExternalSyntheticLambda0] */
    public final void addMenuProvider(MenuProvider menuProvider, FragmentViewLifecycleOwner fragmentViewLifecycleOwner) {
        MenuHostHelper menuHostHelper = this.mMenuHostHelper;
        menuHostHelper.getClass();
        fragmentViewLifecycleOwner.initialize();
        LifecycleRegistry lifecycleRegistry = fragmentViewLifecycleOwner.mLifecycleRegistry;
        HashMap hashMap = (HashMap) menuHostHelper.mProviderToLifecycleContainers;
        MenuHostHelper.LifecycleContainer lifecycleContainer = (MenuHostHelper.LifecycleContainer) hashMap.remove(menuProvider);
        if (lifecycleContainer != null) {
            lifecycleContainer.mLifecycle.removeObserver(lifecycleContainer.mObserver);
            lifecycleContainer.mObserver = null;
        }
        hashMap.put(menuProvider, new MenuHostHelper.LifecycleContainer(lifecycleRegistry, new LifecycleEventObserver(menuProvider) { // from class: androidx.core.view.MenuHostHelper$$ExternalSyntheticLambda0
            public final /* synthetic */ BaseFragment f$2;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.f$2 = (BaseFragment) menuProvider;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v0, types: [androidx.core.view.MenuProvider, com.portal.wg.lite.fragment.BaseFragment, java.lang.Object] */
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle$Event lifecycle$Event) {
                MenuHostHelper menuHostHelper2 = MenuHostHelper.this;
                menuHostHelper2.getClass();
                Runnable runnable = (Runnable) menuHostHelper2.mOnInvalidateMenuCallback;
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) menuHostHelper2.mMenuProviders;
                Lifecycle$Event.Companion.getClass();
                Lifecycle$Event lifecycle$Event2 = Lifecycle$Event.ON_RESUME;
                ?? r3 = this.f$2;
                if (lifecycle$Event == lifecycle$Event2) {
                    copyOnWriteArrayList.add(r3);
                    runnable.run();
                } else if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    menuHostHelper2.removeMenuProvider(r3);
                } else if (lifecycle$Event == Lifecycle$Event.ON_PAUSE) {
                    copyOnWriteArrayList.remove((Object) r3);
                    runnable.run();
                }
            }
        }));
    }

    public final void addOnConfigurationChangedListener(Consumer consumer) {
        this.mOnConfigurationChangedListeners.add(consumer);
    }

    public final void addOnContextAvailableListener(OnContextAvailableListener onContextAvailableListener) {
        ContextAwareHelper contextAwareHelper = this.mContextAwareHelper;
        contextAwareHelper.getClass();
        if (contextAwareHelper.context != null) {
            onContextAvailableListener.onContextAvailable();
        }
        contextAwareHelper.listeners.add(onContextAvailableListener);
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final MutableCreationExtras getDefaultViewModelCreationExtras() {
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras();
        Application application = getApplication();
        LinkedHashMap linkedHashMap = mutableCreationExtras.map;
        if (application != null) {
            linkedHashMap.put(SavedStateHandleSupport$DEFAULT_ARGS_KEY$1.INSTANCE, getApplication());
        }
        linkedHashMap.put(LifecycleOwnerKt.SAVED_STATE_REGISTRY_OWNER_KEY, this);
        linkedHashMap.put(LifecycleOwnerKt.VIEW_MODEL_STORE_OWNER_KEY, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(LifecycleOwnerKt.DEFAULT_ARGS_KEY, getIntent().getExtras());
        }
        return mutableCreationExtras;
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider$Factory getDefaultViewModelProviderFactory() {
        Bundle bundle;
        if (this.mDefaultFactory == null) {
            Application application = getApplication();
            if (getIntent() != null) {
                bundle = getIntent().getExtras();
            } else {
                bundle = null;
            }
            this.mDefaultFactory = new SavedStateViewModelFactory(application, this, bundle);
        }
        return this.mDefaultFactory;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final LifecycleRegistry getLifecycle() {
        return this.mLifecycleRegistry;
    }

    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        if (this.mOnBackPressedDispatcher == null) {
            this.mOnBackPressedDispatcher = new OnBackPressedDispatcher(new LiveData$1(1, this));
            this.mLifecycleRegistry.addObserver(new Recreator(1, this));
        }
        return this.mOnBackPressedDispatcher;
    }

    @Override // androidx.savedstate.SavedStateRegistryOwner
    public final SavedStateRegistry getSavedStateRegistry() {
        return (SavedStateRegistry) this.mSavedStateRegistryController.onReportCallbacks;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        if (getApplication() != null) {
            if (this.mViewModelStore == null) {
                NonConfigurationInstances nonConfigurationInstances = (NonConfigurationInstances) getLastNonConfigurationInstance();
                if (nonConfigurationInstances != null) {
                    this.mViewModelStore = nonConfigurationInstances.viewModelStore;
                }
                if (this.mViewModelStore == null) {
                    this.mViewModelStore = new ViewModelStore();
                }
            }
            return this.mViewModelStore;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (!this.mActivityResultRegistry.dispatchResult(i, i2, intent)) {
            super.onActivityResult(i, i2, intent);
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        getOnBackPressedDispatcher().onBackPressed();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.mOnConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).accept(configuration);
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.mSavedStateRegistryController.performRestore(bundle);
        ContextAwareHelper contextAwareHelper = this.mContextAwareHelper;
        contextAwareHelper.getClass();
        contextAwareHelper.context = this;
        Iterator it = contextAwareHelper.listeners.iterator();
        while (it.hasNext()) {
            ((OnContextAvailableListener) it.next()).onContextAvailable();
        }
        super.onCreate(bundle);
        int i = ReportFragment.$r8$clinit;
        LifecycleOwnerKt.injectIfNeededIn(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            super.onCreatePanelMenu(i, menu);
            MenuInflater menuInflater = getMenuInflater();
            Iterator it = ((CopyOnWriteArrayList) this.mMenuHostHelper.mMenuProviders).iterator();
            while (it.hasNext()) {
                ((MenuProvider) it.next()).onCreateMenu(menu, menuInflater);
            }
            return true;
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.mMenuHostHelper.mMenuProviders).iterator();
            while (it.hasNext()) {
                if (((MenuProvider) it.next()).onMenuItemSelected(menuItem)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.mDispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator it = this.mOnMultiWindowModeChangedListeners.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).accept(new MultiWindowModeChangedInfo(z));
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.mOnNewIntentListeners.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.mMenuHostHelper.mMenuProviders).iterator();
        while (it.hasNext()) {
            ((MenuProvider) it.next()).onMenuClosed(menu);
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.mDispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator it = this.mOnPictureInPictureModeChangedListeners.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).accept(new PictureInPictureModeChangedInfo(z));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        if (i == 0) {
            super.onPreparePanel(i, view, menu);
            Iterator it = ((CopyOnWriteArrayList) this.mMenuHostHelper.mMenuProviders).iterator();
            while (it.hasNext()) {
                ((MenuProvider) it.next()).onPrepareMenu(menu);
            }
            return true;
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (!this.mActivityResultRegistry.dispatchResult(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            super.onRequestPermissionsResult(i, strArr, iArr);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.activity.ComponentActivity$NonConfigurationInstances, java.lang.Object] */
    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        NonConfigurationInstances nonConfigurationInstances;
        ViewModelStore viewModelStore = this.mViewModelStore;
        if (viewModelStore == null && (nonConfigurationInstances = (NonConfigurationInstances) getLastNonConfigurationInstance()) != null) {
            viewModelStore = nonConfigurationInstances.viewModelStore;
        }
        if (viewModelStore == null) {
            return null;
        }
        ?? obj = new Object();
        obj.viewModelStore = viewModelStore;
        return obj;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        LifecycleRegistry lifecycleRegistry = this.mLifecycleRegistry;
        if (lifecycleRegistry != null) {
            lifecycleRegistry.setCurrentState();
        }
        super.onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.performSave(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.mOnTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final ActivityResultLauncher registerForActivityResult(ActivityResultCallback activityResultCallback, BundleKt bundleKt) {
        return this.mActivityResultRegistry.register("activity_rq#" + this.mNextLocalRequestCode.getAndIncrement(), this, bundleKt, activityResultCallback);
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (Trace.isEnabled()) {
                android.os.Trace.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            FullyDrawnReporter fullyDrawnReporter = this.mFullyDrawnReporter;
            synchronized (fullyDrawnReporter.lock) {
                try {
                    fullyDrawnReporter.reportedFullyDrawn = true;
                    Iterator it = ((ArrayList) fullyDrawnReporter.onReportCallbacks).iterator();
                    while (it.hasNext()) {
                        ((Function0) it.next()).invoke();
                    }
                    ((ArrayList) fullyDrawnReporter.onReportCallbacks).clear();
                } finally {
                }
            }
            android.os.Trace.endSection();
        } catch (Throwable th) {
            android.os.Trace.endSection();
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.mDispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.mDispatchingOnMultiWindowModeChanged = false;
            Iterator it = this.mOnMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                ((Consumer) it.next()).accept(new MultiWindowModeChangedInfo(0, z));
            }
        } catch (Throwable th) {
            this.mDispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.mDispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.mDispatchingOnPictureInPictureModeChanged = false;
            Iterator it = this.mOnPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                ((Consumer) it.next()).accept(new PictureInPictureModeChangedInfo(0, z));
            }
        } catch (Throwable th) {
            this.mDispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.activity.ComponentActivity$1 */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 {
        public final /* synthetic */ AppCompatActivity this$0;
        public final HashMap mRcToKey = new HashMap();
        public final HashMap mKeyToRc = new HashMap();
        public final HashMap mKeyToLifecycleContainers = new HashMap();
        public ArrayList mLaunchedKeys = new ArrayList();
        public final transient HashMap mKeyToCallback = new HashMap();
        public final HashMap mParsedPendingResults = new HashMap();
        public final Bundle mPendingResults = new Bundle();

        /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
        /* renamed from: androidx.activity.ComponentActivity$1$1 */
        /* loaded from: classes.dex */
        public final class RunnableC00001 implements Runnable {
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ Object this$1;
            public final /* synthetic */ int val$requestCode;
            public final /* synthetic */ Object val$synchronousResult;

            public /* synthetic */ RunnableC00001(AnonymousClass1 anonymousClass1, int i, Object obj, int i2) {
                this.$r8$classId = i2;
                this.this$1 = anonymousClass1;
                this.val$requestCode = i;
                this.val$synchronousResult = obj;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (this.$r8$classId) {
                    case 0:
                        AnonymousClass1 anonymousClass1 = (AnonymousClass1) this.this$1;
                        Serializable serializable = (Serializable) ((Fragment.AnonymousClass7) this.val$synchronousResult).this$0;
                        String str = (String) anonymousClass1.mRcToKey.get(Integer.valueOf(this.val$requestCode));
                        if (str != null) {
                            ActivityResultRegistry$CallbackAndContract activityResultRegistry$CallbackAndContract = (ActivityResultRegistry$CallbackAndContract) anonymousClass1.mKeyToCallback.get(str);
                            if (activityResultRegistry$CallbackAndContract != null) {
                                ActivityResultCallback activityResultCallback = activityResultRegistry$CallbackAndContract.mCallback;
                                if (anonymousClass1.mLaunchedKeys.remove(str)) {
                                    activityResultCallback.onActivityResult(serializable);
                                    return;
                                }
                                return;
                            }
                            anonymousClass1.mPendingResults.remove(str);
                            anonymousClass1.mParsedPendingResults.put(str, serializable);
                            return;
                        }
                        return;
                    case 1:
                        ((AnonymousClass1) this.this$1).dispatchResult(this.val$requestCode, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.val$synchronousResult));
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        ((TextView) this.val$synchronousResult).setTypeface((Typeface) this.this$1, this.val$requestCode);
                        return;
                    default:
                        ((BottomSheetBehavior) this.this$1).startSettling((View) this.val$synchronousResult, this.val$requestCode, false);
                        return;
                }
            }

            public RunnableC00001(TextView textView, Typeface typeface, int i) {
                this.$r8$classId = 2;
                this.val$synchronousResult = textView;
                this.this$1 = typeface;
                this.val$requestCode = i;
            }

            public RunnableC00001(BottomSheetBehavior bottomSheetBehavior, View view, int i) {
                this.$r8$classId = 3;
                this.this$1 = bottomSheetBehavior;
                this.val$synchronousResult = view;
                this.val$requestCode = i;
            }
        }

        public AnonymousClass1(AppCompatActivity appCompatActivity) {
            this.this$0 = appCompatActivity;
        }

        public final boolean dispatchResult(int i, int i2, Intent intent) {
            String str = (String) this.mRcToKey.get(Integer.valueOf(i));
            if (str == null) {
                return false;
            }
            ActivityResultRegistry$CallbackAndContract activityResultRegistry$CallbackAndContract = (ActivityResultRegistry$CallbackAndContract) this.mKeyToCallback.get(str);
            if (activityResultRegistry$CallbackAndContract != null) {
                ActivityResultCallback activityResultCallback = activityResultRegistry$CallbackAndContract.mCallback;
                if (this.mLaunchedKeys.contains(str)) {
                    activityResultCallback.onActivityResult(activityResultRegistry$CallbackAndContract.mContract.parseResult(i2, intent));
                    this.mLaunchedKeys.remove(str);
                    return true;
                }
            }
            this.mParsedPendingResults.remove(str);
            this.mPendingResults.putParcelable(str, new ActivityResult(i2, intent));
            return true;
        }

        public final void onLaunch(int i, BundleKt bundleKt, Object obj) {
            Bundle bundle;
            int i2;
            AppCompatActivity appCompatActivity = this.this$0;
            Fragment.AnonymousClass7 synchronousResult = bundleKt.getSynchronousResult(appCompatActivity, obj);
            if (synchronousResult != null) {
                new Handler(Looper.getMainLooper()).post(new RunnableC00001(this, i, synchronousResult, 0));
                return;
            }
            Intent createIntent = bundleKt.createIntent(appCompatActivity, obj);
            if (createIntent.getExtras() != null && createIntent.getExtras().getClassLoader() == null) {
                createIntent.setExtrasClassLoader(appCompatActivity.getClassLoader());
            }
            if (createIntent.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                bundle = createIntent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                createIntent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            } else {
                bundle = null;
            }
            Bundle bundle2 = bundle;
            if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(createIntent.getAction())) {
                String[] stringArrayExtra = createIntent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                ActivityCompat.requestPermissions(appCompatActivity, stringArrayExtra, i);
                return;
            }
            if ("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(createIntent.getAction())) {
                IntentSenderRequest intentSenderRequest = (IntentSenderRequest) createIntent.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
                try {
                    i2 = i;
                    try {
                        ActivityCompat.Api16Impl.startIntentSenderForResult(appCompatActivity, intentSenderRequest.intentSender, i2, intentSenderRequest.fillInIntent, intentSenderRequest.flagsMask, intentSenderRequest.flagsValues, 0, bundle2);
                    } catch (IntentSender.SendIntentException e) {
                        e = e;
                        new Handler(Looper.getMainLooper()).post(new RunnableC00001(this, i2, e, 1));
                    }
                } catch (IntentSender.SendIntentException e2) {
                    e = e2;
                    i2 = i;
                }
            } else {
                ActivityCompat.Api16Impl.startActivityForResult(appCompatActivity, createIntent, i, bundle2);
            }
        }

        public final ActivityResultRegistry$2 register(String str, LifecycleOwner lifecycleOwner, BundleKt bundleKt, ActivityResultCallback activityResultCallback) {
            LifecycleRegistry lifecycle = lifecycleOwner.getLifecycle();
            if (lifecycle.state.compareTo(Lifecycle$State.STARTED) < 0) {
                registerKey(str);
                HashMap hashMap = this.mKeyToLifecycleContainers;
                ActivityResultRegistry$LifecycleContainer activityResultRegistry$LifecycleContainer = (ActivityResultRegistry$LifecycleContainer) hashMap.get(str);
                if (activityResultRegistry$LifecycleContainer == null) {
                    activityResultRegistry$LifecycleContainer = new ActivityResultRegistry$LifecycleContainer(lifecycle);
                }
                FragmentManager$6 fragmentManager$6 = new FragmentManager$6(this, str, activityResultCallback, bundleKt, 1);
                activityResultRegistry$LifecycleContainer.mLifecycle.addObserver(fragmentManager$6);
                activityResultRegistry$LifecycleContainer.mObservers.add(fragmentManager$6);
                hashMap.put(str, activityResultRegistry$LifecycleContainer);
                return new ActivityResultRegistry$2(this, str, bundleKt, 0);
            }
            throw new IllegalStateException("LifecycleOwner " + lifecycleOwner + " is attempting to register while current state is " + lifecycle.state + ". LifecycleOwners must call register before they are STARTED.");
        }

        public final void registerKey(String str) {
            HashMap hashMap = this.mKeyToRc;
            if (((Integer) hashMap.get(str)) != null) {
                return;
            }
            int nextInt = Random.Default.nextInt(2147418112);
            while (true) {
                int i = nextInt + 65536;
                Integer valueOf = Integer.valueOf(i);
                HashMap hashMap2 = this.mRcToKey;
                if (hashMap2.containsKey(valueOf)) {
                    nextInt = Random.Default.nextInt(2147418112);
                } else {
                    hashMap2.put(Integer.valueOf(i), str);
                    hashMap.put(str, Integer.valueOf(i));
                    return;
                }
            }
        }

        public final void unregister(String str) {
            Integer num;
            if (!this.mLaunchedKeys.contains(str) && (num = (Integer) this.mKeyToRc.remove(str)) != null) {
                this.mRcToKey.remove(num);
            }
            this.mKeyToCallback.remove(str);
            HashMap hashMap = this.mParsedPendingResults;
            if (hashMap.containsKey(str)) {
                Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + hashMap.get(str));
                hashMap.remove(str);
            }
            Bundle bundle = this.mPendingResults;
            if (bundle.containsKey(str)) {
                Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + bundle.getParcelable(str));
                bundle.remove(str);
            }
            HashMap hashMap2 = this.mKeyToLifecycleContainers;
            ActivityResultRegistry$LifecycleContainer activityResultRegistry$LifecycleContainer = (ActivityResultRegistry$LifecycleContainer) hashMap2.get(str);
            if (activityResultRegistry$LifecycleContainer != null) {
                ArrayList arrayList = activityResultRegistry$LifecycleContainer.mObservers;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    activityResultRegistry$LifecycleContainer.mLifecycle.removeObserver((LifecycleEventObserver) it.next());
                }
                arrayList.clear();
                hashMap2.remove(str);
            }
        }

        public final ActivityResultRegistry$2 register(String str, BundleKt bundleKt, ActivityResultCallback activityResultCallback) {
            registerKey(str);
            this.mKeyToCallback.put(str, new ActivityResultRegistry$CallbackAndContract(activityResultCallback, bundleKt));
            HashMap hashMap = this.mParsedPendingResults;
            if (hashMap.containsKey(str)) {
                Object obj = hashMap.get(str);
                hashMap.remove(str);
                activityResultCallback.onActivityResult(obj);
            }
            Bundle bundle = this.mPendingResults;
            ActivityResult activityResult = (ActivityResult) bundle.getParcelable(str);
            if (activityResult != null) {
                bundle.remove(str);
                activityResultCallback.onActivityResult(bundleKt.parseResult(activityResult.mResultCode, activityResult.mData));
            }
            return new ActivityResultRegistry$2(this, str, bundleKt, 1);
        }
    }
}
