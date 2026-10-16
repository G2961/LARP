package androidx.fragment.app;

import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.Cancellable;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultRegistry$2;
import androidx.appcompat.app.AppCompatActivity;
import androidx.collection.SparseArrayCompat;
import androidx.collection.internal.Lock;
import androidx.core.app.MultiWindowModeChangedInfo;
import androidx.core.app.PictureInPictureModeChangedInfo;
import androidx.core.util.Consumer;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.MenuProvider;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.emoji2.text.MetadataRepo;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData$1;
import androidx.lifecycle.SavedStateHandle$$ExternalSyntheticLambda0;
import androidx.loader.app.LoaderManagerImpl$LoaderViewModel;
import androidx.savedstate.SavedStateRegistry;
import com.journeyapps.barcodescanner.ScanContract;
import com.portal.wg.lite.R;
import com.portal.wg.lite.activity.MainActivity;
import com.portal.wg.lite.crypto.KeyPair;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class FragmentManagerImpl {
    public ArrayList mBackStack;
    public ArrayList mBackStackChangeListeners;
    public FragmentKt mContainer;
    public ArrayList mCreatedMenus;
    public boolean mDestroyed;
    public boolean mExecutingActions;
    public boolean mHavePendingDeferredStart;
    public FragmentActivity$HostCallbacks mHost;
    public boolean mNeedMenuInvalidate;
    public FragmentManagerViewModel mNonConfig;
    public OnBackPressedDispatcher mOnBackPressedDispatcher;
    public final FragmentManager$$ExternalSyntheticLambda0 mOnConfigurationChangedListener;
    public final FragmentManager$$ExternalSyntheticLambda0 mOnMultiWindowModeChangedListener;
    public final FragmentManager$$ExternalSyntheticLambda0 mOnPictureInPictureModeChangedListener;
    public final FragmentManager$$ExternalSyntheticLambda0 mOnTrimMemoryListener;
    public Fragment mParent;
    public Fragment mPrimaryNav;
    public ActivityResultRegistry$2 mRequestPermissions;
    public ActivityResultRegistry$2 mStartActivityForResult;
    public ActivityResultRegistry$2 mStartIntentSenderForResult;
    public boolean mStateSaved;
    public boolean mStopped;
    public ArrayList mTmpAddedFragments;
    public ArrayList mTmpIsPop;
    public ArrayList mTmpRecords;
    public final ArrayList mPendingActions = new ArrayList();
    public final MetadataRepo mFragmentStore = new MetadataRepo(5);
    public final FragmentLayoutInflaterFactory mLayoutInflaterFactory = new FragmentLayoutInflaterFactory(this);
    public final FragmentManager$1 mOnBackPressedCallback = new FragmentManager$1(this);
    public final AtomicInteger mBackStackIndex = new AtomicInteger();
    public final Map mBackStackStates = Collections.synchronizedMap(new HashMap());
    public final Map mResults = Collections.synchronizedMap(new HashMap());
    public final Map mResultListeners = Collections.synchronizedMap(new HashMap());
    public final KeyPair mLifecycleCallbacksDispatcher = new KeyPair(this);
    public final CopyOnWriteArrayList mOnAttachListeners = new CopyOnWriteArrayList();
    public final FragmentManager$2 mMenuProvider = new MenuProvider() { // from class: androidx.fragment.app.FragmentManager$2
        @Override // androidx.core.view.MenuProvider
        public final void onCreateMenu(Menu menu, MenuInflater menuInflater) {
            FragmentManagerImpl.this.dispatchCreateOptionsMenu();
        }

        @Override // androidx.core.view.MenuProvider
        public final void onMenuClosed(Menu menu) {
            FragmentManagerImpl.this.dispatchOptionsMenuClosed();
        }

        @Override // androidx.core.view.MenuProvider
        public final boolean onMenuItemSelected(MenuItem menuItem) {
            return FragmentManagerImpl.this.dispatchOptionsItemSelected();
        }

        @Override // androidx.core.view.MenuProvider
        public final void onPrepareMenu(Menu menu) {
            FragmentManagerImpl.this.dispatchPrepareOptionsMenu();
        }
    };
    public int mCurState = -1;
    public final FragmentManager$3 mHostFragmentFactory = new FragmentManager$3(this);
    public final Lock mDefaultSpecialEffectsControllerFactory = new Lock(21);
    public ArrayDeque mLaunchedFragments = new ArrayDeque();
    public final LiveData$1 mExecCommit = new LiveData$1(11, this);

    /* JADX WARN: Type inference failed for: r0v13, types: [androidx.fragment.app.FragmentManager$$ExternalSyntheticLambda0] */
    /* JADX WARN: Type inference failed for: r0v14, types: [androidx.fragment.app.FragmentManager$$ExternalSyntheticLambda0] */
    /* JADX WARN: Type inference failed for: r0v15, types: [androidx.fragment.app.FragmentManager$$ExternalSyntheticLambda0] */
    /* JADX WARN: Type inference failed for: r0v16, types: [androidx.fragment.app.FragmentManager$$ExternalSyntheticLambda0] */
    /* JADX WARN: Type inference failed for: r0v17, types: [androidx.fragment.app.FragmentManager$2] */
    public FragmentManagerImpl() {
        final int i = 0;
        this.mOnConfigurationChangedListener = new Consumer(this) { // from class: androidx.fragment.app.FragmentManager$$ExternalSyntheticLambda0
            public final /* synthetic */ FragmentManagerImpl f$0;

            {
                this.f$0 = this;
            }

            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                switch (i) {
                    case 0:
                        FragmentManagerImpl fragmentManagerImpl = this.f$0;
                        if (fragmentManagerImpl.isParentAdded()) {
                            fragmentManagerImpl.dispatchConfigurationChanged(false);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        FragmentManagerImpl fragmentManagerImpl2 = this.f$0;
                        if (fragmentManagerImpl2.isParentAdded() && num.intValue() == 80) {
                            fragmentManagerImpl2.dispatchLowMemory(false);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        MultiWindowModeChangedInfo multiWindowModeChangedInfo = (MultiWindowModeChangedInfo) obj;
                        FragmentManagerImpl fragmentManagerImpl3 = this.f$0;
                        if (fragmentManagerImpl3.isParentAdded()) {
                            boolean z = multiWindowModeChangedInfo.mIsInMultiWindowMode;
                            fragmentManagerImpl3.dispatchMultiWindowModeChanged(false);
                            return;
                        }
                        return;
                    default:
                        PictureInPictureModeChangedInfo pictureInPictureModeChangedInfo = (PictureInPictureModeChangedInfo) obj;
                        FragmentManagerImpl fragmentManagerImpl4 = this.f$0;
                        if (fragmentManagerImpl4.isParentAdded()) {
                            boolean z2 = pictureInPictureModeChangedInfo.mIsInPictureInPictureMode;
                            fragmentManagerImpl4.dispatchPictureInPictureModeChanged(false);
                            return;
                        }
                        return;
                }
            }
        };
        final int i2 = 1;
        this.mOnTrimMemoryListener = new Consumer(this) { // from class: androidx.fragment.app.FragmentManager$$ExternalSyntheticLambda0
            public final /* synthetic */ FragmentManagerImpl f$0;

            {
                this.f$0 = this;
            }

            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                switch (i2) {
                    case 0:
                        FragmentManagerImpl fragmentManagerImpl = this.f$0;
                        if (fragmentManagerImpl.isParentAdded()) {
                            fragmentManagerImpl.dispatchConfigurationChanged(false);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        FragmentManagerImpl fragmentManagerImpl2 = this.f$0;
                        if (fragmentManagerImpl2.isParentAdded() && num.intValue() == 80) {
                            fragmentManagerImpl2.dispatchLowMemory(false);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        MultiWindowModeChangedInfo multiWindowModeChangedInfo = (MultiWindowModeChangedInfo) obj;
                        FragmentManagerImpl fragmentManagerImpl3 = this.f$0;
                        if (fragmentManagerImpl3.isParentAdded()) {
                            boolean z = multiWindowModeChangedInfo.mIsInMultiWindowMode;
                            fragmentManagerImpl3.dispatchMultiWindowModeChanged(false);
                            return;
                        }
                        return;
                    default:
                        PictureInPictureModeChangedInfo pictureInPictureModeChangedInfo = (PictureInPictureModeChangedInfo) obj;
                        FragmentManagerImpl fragmentManagerImpl4 = this.f$0;
                        if (fragmentManagerImpl4.isParentAdded()) {
                            boolean z2 = pictureInPictureModeChangedInfo.mIsInPictureInPictureMode;
                            fragmentManagerImpl4.dispatchPictureInPictureModeChanged(false);
                            return;
                        }
                        return;
                }
            }
        };
        final int i3 = 2;
        this.mOnMultiWindowModeChangedListener = new Consumer(this) { // from class: androidx.fragment.app.FragmentManager$$ExternalSyntheticLambda0
            public final /* synthetic */ FragmentManagerImpl f$0;

            {
                this.f$0 = this;
            }

            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                switch (i3) {
                    case 0:
                        FragmentManagerImpl fragmentManagerImpl = this.f$0;
                        if (fragmentManagerImpl.isParentAdded()) {
                            fragmentManagerImpl.dispatchConfigurationChanged(false);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        FragmentManagerImpl fragmentManagerImpl2 = this.f$0;
                        if (fragmentManagerImpl2.isParentAdded() && num.intValue() == 80) {
                            fragmentManagerImpl2.dispatchLowMemory(false);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        MultiWindowModeChangedInfo multiWindowModeChangedInfo = (MultiWindowModeChangedInfo) obj;
                        FragmentManagerImpl fragmentManagerImpl3 = this.f$0;
                        if (fragmentManagerImpl3.isParentAdded()) {
                            boolean z = multiWindowModeChangedInfo.mIsInMultiWindowMode;
                            fragmentManagerImpl3.dispatchMultiWindowModeChanged(false);
                            return;
                        }
                        return;
                    default:
                        PictureInPictureModeChangedInfo pictureInPictureModeChangedInfo = (PictureInPictureModeChangedInfo) obj;
                        FragmentManagerImpl fragmentManagerImpl4 = this.f$0;
                        if (fragmentManagerImpl4.isParentAdded()) {
                            boolean z2 = pictureInPictureModeChangedInfo.mIsInPictureInPictureMode;
                            fragmentManagerImpl4.dispatchPictureInPictureModeChanged(false);
                            return;
                        }
                        return;
                }
            }
        };
        final int i4 = 3;
        this.mOnPictureInPictureModeChangedListener = new Consumer(this) { // from class: androidx.fragment.app.FragmentManager$$ExternalSyntheticLambda0
            public final /* synthetic */ FragmentManagerImpl f$0;

            {
                this.f$0 = this;
            }

            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                switch (i4) {
                    case 0:
                        FragmentManagerImpl fragmentManagerImpl = this.f$0;
                        if (fragmentManagerImpl.isParentAdded()) {
                            fragmentManagerImpl.dispatchConfigurationChanged(false);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        FragmentManagerImpl fragmentManagerImpl2 = this.f$0;
                        if (fragmentManagerImpl2.isParentAdded() && num.intValue() == 80) {
                            fragmentManagerImpl2.dispatchLowMemory(false);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        MultiWindowModeChangedInfo multiWindowModeChangedInfo = (MultiWindowModeChangedInfo) obj;
                        FragmentManagerImpl fragmentManagerImpl3 = this.f$0;
                        if (fragmentManagerImpl3.isParentAdded()) {
                            boolean z = multiWindowModeChangedInfo.mIsInMultiWindowMode;
                            fragmentManagerImpl3.dispatchMultiWindowModeChanged(false);
                            return;
                        }
                        return;
                    default:
                        PictureInPictureModeChangedInfo pictureInPictureModeChangedInfo = (PictureInPictureModeChangedInfo) obj;
                        FragmentManagerImpl fragmentManagerImpl4 = this.f$0;
                        if (fragmentManagerImpl4.isParentAdded()) {
                            boolean z2 = pictureInPictureModeChangedInfo.mIsInPictureInPictureMode;
                            fragmentManagerImpl4.dispatchPictureInPictureModeChanged(false);
                            return;
                        }
                        return;
                }
            }
        };
    }

    public static boolean isLoggingEnabled(int i) {
        if (Log.isLoggable("FragmentManager", i)) {
            return true;
        }
        return false;
    }

    public static boolean isMenuAvailable(Fragment fragment) {
        fragment.getClass();
        Iterator it = fragment.mChildFragmentManager.mFragmentStore.getActiveFragments().iterator();
        boolean z = false;
        while (it.hasNext()) {
            Fragment fragment2 = (Fragment) it.next();
            if (fragment2 != null) {
                z = isMenuAvailable(fragment2);
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean isParentMenuVisible(Fragment fragment) {
        if (fragment != null) {
            if (fragment.mMenuVisible) {
                if (fragment.mFragmentManager == null || isParentMenuVisible(fragment.mParentFragment)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean isPrimaryNavigation(Fragment fragment) {
        if (fragment != null) {
            FragmentManagerImpl fragmentManagerImpl = fragment.mFragmentManager;
            if (fragment.equals(fragmentManagerImpl.mPrimaryNav) && isPrimaryNavigation(fragmentManagerImpl.mParent)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void showFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    public final FragmentStateManager addFragment(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            FragmentStrictMode.onFragmentReuse(fragment, str);
        }
        if (isLoggingEnabled(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        FragmentStateManager createOrGetFragmentStateManager = createOrGetFragmentStateManager(fragment);
        fragment.mFragmentManager = this;
        MetadataRepo metadataRepo = this.mFragmentStore;
        metadataRepo.makeActive(createOrGetFragmentStateManager);
        if (!fragment.mDetached) {
            metadataRepo.addFragment(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (isMenuAvailable(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
        }
        return createOrGetFragmentStateManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void attachController(FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks, FragmentKt fragmentKt, final Fragment fragment) {
        String str;
        FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks2;
        if (this.mHost == null) {
            this.mHost = fragmentActivity$HostCallbacks;
            this.mContainer = fragmentKt;
            this.mParent = fragment;
            CopyOnWriteArrayList copyOnWriteArrayList = this.mOnAttachListeners;
            if (fragment != 0) {
                copyOnWriteArrayList.add(new FragmentOnAttachListener() { // from class: androidx.fragment.app.FragmentManager$7
                    @Override // androidx.fragment.app.FragmentOnAttachListener
                    public final void onAttachFragment$1() {
                        Fragment.this.getClass();
                    }
                });
            } else if (fragmentActivity$HostCallbacks != null) {
                copyOnWriteArrayList.add(fragmentActivity$HostCallbacks);
            }
            if (this.mParent != null) {
                updateOnBackPressedCallbackEnabled();
            }
            if (fragmentActivity$HostCallbacks != null) {
                OnBackPressedDispatcher onBackPressedDispatcher = fragmentActivity$HostCallbacks.this$0.getOnBackPressedDispatcher();
                this.mOnBackPressedDispatcher = onBackPressedDispatcher;
                if (fragment != 0) {
                    fragmentActivity$HostCallbacks2 = fragment;
                } else {
                    fragmentActivity$HostCallbacks2 = fragmentActivity$HostCallbacks;
                }
                onBackPressedDispatcher.addCallback(fragmentActivity$HostCallbacks2, this.mOnBackPressedCallback);
            }
            if (fragment != 0) {
                FragmentManagerViewModel fragmentManagerViewModel = fragment.mFragmentManager.mNonConfig;
                HashMap hashMap = fragmentManagerViewModel.mChildNonConfigs;
                FragmentManagerViewModel fragmentManagerViewModel2 = (FragmentManagerViewModel) hashMap.get(fragment.mWho);
                if (fragmentManagerViewModel2 == null) {
                    fragmentManagerViewModel2 = new FragmentManagerViewModel(fragmentManagerViewModel.mStateAutomaticallySaved);
                    hashMap.put(fragment.mWho, fragmentManagerViewModel2);
                }
                this.mNonConfig = fragmentManagerViewModel2;
            } else if (fragmentActivity$HostCallbacks != null) {
                this.mNonConfig = (FragmentManagerViewModel) new MenuHostHelper(fragmentActivity$HostCallbacks.this$0.getViewModelStore(), FragmentManagerViewModel.FACTORY).get(FragmentManagerViewModel.class);
            } else {
                this.mNonConfig = new FragmentManagerViewModel(false);
            }
            this.mNonConfig.mIsStateSaved = isStateSaved();
            this.mFragmentStore.mTypeface = this.mNonConfig;
            FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks3 = this.mHost;
            if (fragmentActivity$HostCallbacks3 != null && fragment == 0) {
                SavedStateRegistry savedStateRegistry = fragmentActivity$HostCallbacks3.getSavedStateRegistry();
                savedStateRegistry.registerSavedStateProvider("android:support:fragments", new SavedStateHandle$$ExternalSyntheticLambda0(1, this));
                Bundle consumeRestoredStateForKey = savedStateRegistry.consumeRestoredStateForKey("android:support:fragments");
                if (consumeRestoredStateForKey != null) {
                    restoreSaveStateInternal(consumeRestoredStateForKey);
                }
            }
            FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks4 = this.mHost;
            if (fragmentActivity$HostCallbacks4 != null) {
                ComponentActivity.AnonymousClass1 anonymousClass1 = fragmentActivity$HostCallbacks4.this$0.mActivityResultRegistry;
                if (fragment != 0) {
                    str = fragment.mWho + ":";
                } else {
                    str = "";
                }
                String str2 = "FragmentManager:" + str;
                final int i = 0;
                this.mStartActivityForResult = anonymousClass1.register(Fragment$$ExternalSyntheticOutline0.m(str2, "StartActivityForResult"), new ScanContract(4), new ActivityResultCallback(this) { // from class: androidx.fragment.app.FragmentManager$8
                    public final /* synthetic */ FragmentManagerImpl this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override // androidx.activity.result.ActivityResultCallback
                    public final void onActivityResult(Object obj) {
                        int i2;
                        switch (i) {
                            case 0:
                                ActivityResult activityResult = (ActivityResult) obj;
                                FragmentManagerImpl fragmentManagerImpl = this.this$0;
                                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = (FragmentManager$LaunchedFragmentInfo) fragmentManagerImpl.mLaunchedFragments.pollLast();
                                if (fragmentManager$LaunchedFragmentInfo == null) {
                                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                                    return;
                                }
                                String str3 = fragmentManager$LaunchedFragmentInfo.mWho;
                                int i3 = fragmentManager$LaunchedFragmentInfo.mRequestCode;
                                Fragment findFragmentByWho = fragmentManagerImpl.mFragmentStore.findFragmentByWho(str3);
                                if (findFragmentByWho == null) {
                                    Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str3);
                                    return;
                                }
                                findFragmentByWho.onActivityResult(i3, activityResult.mResultCode, activityResult.mData);
                                return;
                            case 1:
                                Map map = (Map) obj;
                                ArrayList arrayList = new ArrayList(map.values());
                                int[] iArr = new int[arrayList.size()];
                                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                                    if (((Boolean) arrayList.get(i4)).booleanValue()) {
                                        i2 = 0;
                                    } else {
                                        i2 = -1;
                                    }
                                    iArr[i4] = i2;
                                }
                                FragmentManagerImpl fragmentManagerImpl2 = this.this$0;
                                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo2 = (FragmentManager$LaunchedFragmentInfo) fragmentManagerImpl2.mLaunchedFragments.pollFirst();
                                if (fragmentManager$LaunchedFragmentInfo2 == null) {
                                    Log.w("FragmentManager", "No permissions were requested for " + this);
                                    return;
                                }
                                String str4 = fragmentManager$LaunchedFragmentInfo2.mWho;
                                if (fragmentManagerImpl2.mFragmentStore.findFragmentByWho(str4) == null) {
                                    Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str4);
                                    return;
                                }
                                return;
                            default:
                                ActivityResult activityResult2 = (ActivityResult) obj;
                                FragmentManagerImpl fragmentManagerImpl3 = this.this$0;
                                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo3 = (FragmentManager$LaunchedFragmentInfo) fragmentManagerImpl3.mLaunchedFragments.pollFirst();
                                if (fragmentManager$LaunchedFragmentInfo3 == null) {
                                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                                    return;
                                }
                                String str5 = fragmentManager$LaunchedFragmentInfo3.mWho;
                                int i5 = fragmentManager$LaunchedFragmentInfo3.mRequestCode;
                                Fragment findFragmentByWho2 = fragmentManagerImpl3.mFragmentStore.findFragmentByWho(str5);
                                if (findFragmentByWho2 == null) {
                                    Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str5);
                                    return;
                                }
                                findFragmentByWho2.onActivityResult(i5, activityResult2.mResultCode, activityResult2.mData);
                                return;
                        }
                    }
                });
                final int i2 = 2;
                this.mStartIntentSenderForResult = anonymousClass1.register(Fragment$$ExternalSyntheticOutline0.m(str2, "StartIntentSenderForResult"), new ScanContract(5), new ActivityResultCallback(this) { // from class: androidx.fragment.app.FragmentManager$8
                    public final /* synthetic */ FragmentManagerImpl this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override // androidx.activity.result.ActivityResultCallback
                    public final void onActivityResult(Object obj) {
                        int i22;
                        switch (i2) {
                            case 0:
                                ActivityResult activityResult = (ActivityResult) obj;
                                FragmentManagerImpl fragmentManagerImpl = this.this$0;
                                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = (FragmentManager$LaunchedFragmentInfo) fragmentManagerImpl.mLaunchedFragments.pollLast();
                                if (fragmentManager$LaunchedFragmentInfo == null) {
                                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                                    return;
                                }
                                String str3 = fragmentManager$LaunchedFragmentInfo.mWho;
                                int i3 = fragmentManager$LaunchedFragmentInfo.mRequestCode;
                                Fragment findFragmentByWho = fragmentManagerImpl.mFragmentStore.findFragmentByWho(str3);
                                if (findFragmentByWho == null) {
                                    Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str3);
                                    return;
                                }
                                findFragmentByWho.onActivityResult(i3, activityResult.mResultCode, activityResult.mData);
                                return;
                            case 1:
                                Map map = (Map) obj;
                                ArrayList arrayList = new ArrayList(map.values());
                                int[] iArr = new int[arrayList.size()];
                                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                                    if (((Boolean) arrayList.get(i4)).booleanValue()) {
                                        i22 = 0;
                                    } else {
                                        i22 = -1;
                                    }
                                    iArr[i4] = i22;
                                }
                                FragmentManagerImpl fragmentManagerImpl2 = this.this$0;
                                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo2 = (FragmentManager$LaunchedFragmentInfo) fragmentManagerImpl2.mLaunchedFragments.pollFirst();
                                if (fragmentManager$LaunchedFragmentInfo2 == null) {
                                    Log.w("FragmentManager", "No permissions were requested for " + this);
                                    return;
                                }
                                String str4 = fragmentManager$LaunchedFragmentInfo2.mWho;
                                if (fragmentManagerImpl2.mFragmentStore.findFragmentByWho(str4) == null) {
                                    Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str4);
                                    return;
                                }
                                return;
                            default:
                                ActivityResult activityResult2 = (ActivityResult) obj;
                                FragmentManagerImpl fragmentManagerImpl3 = this.this$0;
                                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo3 = (FragmentManager$LaunchedFragmentInfo) fragmentManagerImpl3.mLaunchedFragments.pollFirst();
                                if (fragmentManager$LaunchedFragmentInfo3 == null) {
                                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                                    return;
                                }
                                String str5 = fragmentManager$LaunchedFragmentInfo3.mWho;
                                int i5 = fragmentManager$LaunchedFragmentInfo3.mRequestCode;
                                Fragment findFragmentByWho2 = fragmentManagerImpl3.mFragmentStore.findFragmentByWho(str5);
                                if (findFragmentByWho2 == null) {
                                    Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str5);
                                    return;
                                }
                                findFragmentByWho2.onActivityResult(i5, activityResult2.mResultCode, activityResult2.mData);
                                return;
                        }
                    }
                });
                final int i3 = 1;
                this.mRequestPermissions = anonymousClass1.register(Fragment$$ExternalSyntheticOutline0.m(str2, "RequestPermissions"), new ScanContract(2), new ActivityResultCallback(this) { // from class: androidx.fragment.app.FragmentManager$8
                    public final /* synthetic */ FragmentManagerImpl this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override // androidx.activity.result.ActivityResultCallback
                    public final void onActivityResult(Object obj) {
                        int i22;
                        switch (i3) {
                            case 0:
                                ActivityResult activityResult = (ActivityResult) obj;
                                FragmentManagerImpl fragmentManagerImpl = this.this$0;
                                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = (FragmentManager$LaunchedFragmentInfo) fragmentManagerImpl.mLaunchedFragments.pollLast();
                                if (fragmentManager$LaunchedFragmentInfo == null) {
                                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                                    return;
                                }
                                String str3 = fragmentManager$LaunchedFragmentInfo.mWho;
                                int i32 = fragmentManager$LaunchedFragmentInfo.mRequestCode;
                                Fragment findFragmentByWho = fragmentManagerImpl.mFragmentStore.findFragmentByWho(str3);
                                if (findFragmentByWho == null) {
                                    Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str3);
                                    return;
                                }
                                findFragmentByWho.onActivityResult(i32, activityResult.mResultCode, activityResult.mData);
                                return;
                            case 1:
                                Map map = (Map) obj;
                                ArrayList arrayList = new ArrayList(map.values());
                                int[] iArr = new int[arrayList.size()];
                                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                                    if (((Boolean) arrayList.get(i4)).booleanValue()) {
                                        i22 = 0;
                                    } else {
                                        i22 = -1;
                                    }
                                    iArr[i4] = i22;
                                }
                                FragmentManagerImpl fragmentManagerImpl2 = this.this$0;
                                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo2 = (FragmentManager$LaunchedFragmentInfo) fragmentManagerImpl2.mLaunchedFragments.pollFirst();
                                if (fragmentManager$LaunchedFragmentInfo2 == null) {
                                    Log.w("FragmentManager", "No permissions were requested for " + this);
                                    return;
                                }
                                String str4 = fragmentManager$LaunchedFragmentInfo2.mWho;
                                if (fragmentManagerImpl2.mFragmentStore.findFragmentByWho(str4) == null) {
                                    Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str4);
                                    return;
                                }
                                return;
                            default:
                                ActivityResult activityResult2 = (ActivityResult) obj;
                                FragmentManagerImpl fragmentManagerImpl3 = this.this$0;
                                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo3 = (FragmentManager$LaunchedFragmentInfo) fragmentManagerImpl3.mLaunchedFragments.pollFirst();
                                if (fragmentManager$LaunchedFragmentInfo3 == null) {
                                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                                    return;
                                }
                                String str5 = fragmentManager$LaunchedFragmentInfo3.mWho;
                                int i5 = fragmentManager$LaunchedFragmentInfo3.mRequestCode;
                                Fragment findFragmentByWho2 = fragmentManagerImpl3.mFragmentStore.findFragmentByWho(str5);
                                if (findFragmentByWho2 == null) {
                                    Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str5);
                                    return;
                                }
                                findFragmentByWho2.onActivityResult(i5, activityResult2.mResultCode, activityResult2.mData);
                                return;
                        }
                    }
                });
            }
            FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks5 = this.mHost;
            if (fragmentActivity$HostCallbacks5 != null) {
                fragmentActivity$HostCallbacks5.this$0.addOnConfigurationChangedListener(this.mOnConfigurationChangedListener);
            }
            FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks6 = this.mHost;
            if (fragmentActivity$HostCallbacks6 != null) {
                fragmentActivity$HostCallbacks6.this$0.mOnTrimMemoryListeners.add(this.mOnTrimMemoryListener);
            }
            FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks7 = this.mHost;
            if (fragmentActivity$HostCallbacks7 != null) {
                fragmentActivity$HostCallbacks7.this$0.mOnMultiWindowModeChangedListeners.add(this.mOnMultiWindowModeChangedListener);
            }
            FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks8 = this.mHost;
            if (fragmentActivity$HostCallbacks8 != null) {
                fragmentActivity$HostCallbacks8.this$0.mOnPictureInPictureModeChangedListeners.add(this.mOnPictureInPictureModeChangedListener);
            }
            FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks9 = this.mHost;
            if (fragmentActivity$HostCallbacks9 != null && fragment == 0) {
                MenuHostHelper menuHostHelper = fragmentActivity$HostCallbacks9.this$0.mMenuHostHelper;
                ((CopyOnWriteArrayList) menuHostHelper.mMenuProviders).add(this.mMenuProvider);
                ((Runnable) menuHostHelper.mOnInvalidateMenuCallback).run();
                return;
            }
            return;
        }
        throw new IllegalStateException("Already attached");
    }

    public final void attachFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (!fragment.mAdded) {
                this.mFragmentStore.addFragment(fragment);
                if (isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "add from attach: " + fragment);
                }
                if (isMenuAvailable(fragment)) {
                    this.mNeedMenuInvalidate = true;
                }
            }
        }
    }

    public final void cleanupExec() {
        this.mExecutingActions = false;
        this.mTmpIsPop.clear();
        this.mTmpRecords.clear();
    }

    public final HashSet collectAllSpecialEffectsController() {
        DefaultSpecialEffectsController defaultSpecialEffectsController;
        HashSet hashSet = new HashSet();
        Iterator it = this.mFragmentStore.getActiveFragmentStateManagers().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((FragmentStateManager) it.next()).mFragment.mContainer;
            if (viewGroup != null) {
                Lock factory = getSpecialEffectsControllerFactory();
                Intrinsics.checkNotNullParameter(factory, "factory");
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof DefaultSpecialEffectsController) {
                    defaultSpecialEffectsController = (DefaultSpecialEffectsController) tag;
                } else {
                    defaultSpecialEffectsController = new DefaultSpecialEffectsController(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, defaultSpecialEffectsController);
                }
                hashSet.add(defaultSpecialEffectsController);
            }
        }
        return hashSet;
    }

    public final FragmentStateManager createOrGetFragmentStateManager(Fragment fragment) {
        String str = fragment.mWho;
        MetadataRepo metadataRepo = this.mFragmentStore;
        FragmentStateManager fragmentStateManager = (FragmentStateManager) ((HashMap) metadataRepo.mEmojiCharArray).get(str);
        if (fragmentStateManager != null) {
            return fragmentStateManager;
        }
        FragmentStateManager fragmentStateManager2 = new FragmentStateManager(this.mLifecycleCallbacksDispatcher, metadataRepo, fragment);
        fragmentStateManager2.restoreState(this.mHost.mContext.getClassLoader());
        fragmentStateManager2.mFragmentManagerState = this.mCurState;
        return fragmentStateManager2;
    }

    public final void detachFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (!fragment.mDetached) {
            fragment.mDetached = true;
            if (fragment.mAdded) {
                if (isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "remove from detach: " + fragment);
                }
                MetadataRepo metadataRepo = this.mFragmentStore;
                synchronized (((ArrayList) metadataRepo.mMetadataList)) {
                    ((ArrayList) metadataRepo.mMetadataList).remove(fragment);
                }
                fragment.mAdded = false;
                if (isMenuAvailable(fragment)) {
                    this.mNeedMenuInvalidate = true;
                }
                setVisibleRemovingFragment(fragment);
            }
        }
    }

    public final void dispatchConfigurationChanged(boolean z) {
        if (z && this.mHost != null) {
            throwException(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null) {
                fragment.mCalled = true;
                if (z) {
                    fragment.mChildFragmentManager.dispatchConfigurationChanged(true);
                }
            }
        }
    }

    public final boolean dispatchContextItemSelected() {
        boolean z;
        if (this.mCurState >= 1) {
            for (Fragment fragment : this.mFragmentStore.getFragments()) {
                if (fragment != null) {
                    if (!fragment.mHidden) {
                        z = fragment.mChildFragmentManager.dispatchContextItemSelected();
                    } else {
                        z = false;
                    }
                    if (z) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean dispatchCreateOptionsMenu() {
        boolean z;
        if (this.mCurState < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z2 = false;
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null && isParentMenuVisible(fragment)) {
                if (!fragment.mHidden) {
                    z = fragment.mChildFragmentManager.dispatchCreateOptionsMenu();
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(fragment);
                    z2 = true;
                }
            }
        }
        if (this.mCreatedMenus != null) {
            for (int i = 0; i < this.mCreatedMenus.size(); i++) {
                Fragment fragment2 = (Fragment) this.mCreatedMenus.get(i);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.getClass();
                }
            }
        }
        this.mCreatedMenus = arrayList;
        return z2;
    }

    public final void dispatchDestroy() {
        boolean z = true;
        this.mDestroyed = true;
        execPendingActions(true);
        Iterator it = collectAllSpecialEffectsController().iterator();
        while (it.hasNext()) {
            ((DefaultSpecialEffectsController) it.next()).forceCompleteAllOperations();
        }
        FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks = this.mHost;
        MetadataRepo metadataRepo = this.mFragmentStore;
        if (fragmentActivity$HostCallbacks != null) {
            z = ((FragmentManagerViewModel) metadataRepo.mTypeface).mHasBeenCleared;
        } else {
            AppCompatActivity appCompatActivity = fragmentActivity$HostCallbacks.mContext;
            if (appCompatActivity != null) {
                z = true ^ appCompatActivity.isChangingConfigurations();
            }
        }
        if (z) {
            Iterator it2 = this.mBackStackStates.values().iterator();
            while (it2.hasNext()) {
                Iterator it3 = ((BackStackState) it2.next()).mFragments.iterator();
                while (it3.hasNext()) {
                    ((FragmentManagerViewModel) metadataRepo.mTypeface).clearNonConfigState((String) it3.next(), false);
                }
            }
        }
        dispatchStateChange(-1);
        FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks2 = this.mHost;
        if (fragmentActivity$HostCallbacks2 != null) {
            fragmentActivity$HostCallbacks2.this$0.mOnTrimMemoryListeners.remove(this.mOnTrimMemoryListener);
        }
        FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks3 = this.mHost;
        if (fragmentActivity$HostCallbacks3 != null) {
            fragmentActivity$HostCallbacks3.this$0.mOnConfigurationChangedListeners.remove(this.mOnConfigurationChangedListener);
        }
        FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks4 = this.mHost;
        if (fragmentActivity$HostCallbacks4 != null) {
            fragmentActivity$HostCallbacks4.this$0.mOnMultiWindowModeChangedListeners.remove(this.mOnMultiWindowModeChangedListener);
        }
        FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks5 = this.mHost;
        if (fragmentActivity$HostCallbacks5 != null) {
            fragmentActivity$HostCallbacks5.this$0.mOnPictureInPictureModeChangedListeners.remove(this.mOnPictureInPictureModeChangedListener);
        }
        FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks6 = this.mHost;
        if (fragmentActivity$HostCallbacks6 != null && this.mParent == null) {
            fragmentActivity$HostCallbacks6.this$0.mMenuHostHelper.removeMenuProvider(this.mMenuProvider);
        }
        this.mHost = null;
        this.mContainer = null;
        this.mParent = null;
        if (this.mOnBackPressedDispatcher != null) {
            Iterator it4 = this.mOnBackPressedCallback.cancellables.iterator();
            while (it4.hasNext()) {
                ((Cancellable) it4.next()).cancel();
            }
            this.mOnBackPressedDispatcher = null;
        }
        ActivityResultRegistry$2 activityResultRegistry$2 = this.mStartActivityForResult;
        if (activityResultRegistry$2 != null) {
            activityResultRegistry$2.unregister();
            this.mStartIntentSenderForResult.unregister();
            this.mRequestPermissions.unregister();
        }
    }

    public final void dispatchLowMemory(boolean z) {
        if (z && this.mHost != null) {
            throwException(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null) {
                fragment.mCalled = true;
                if (z) {
                    fragment.mChildFragmentManager.dispatchLowMemory(true);
                }
            }
        }
    }

    public final void dispatchMultiWindowModeChanged(boolean z) {
        if (z && this.mHost != null) {
            throwException(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null && z) {
                fragment.mChildFragmentManager.dispatchMultiWindowModeChanged(true);
            }
        }
    }

    public final void dispatchOnHiddenChanged() {
        Iterator it = this.mFragmentStore.getActiveFragments().iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null) {
                fragment.isHidden();
                fragment.mChildFragmentManager.dispatchOnHiddenChanged();
            }
        }
    }

    public final boolean dispatchOptionsItemSelected() {
        boolean z;
        if (this.mCurState >= 1) {
            for (Fragment fragment : this.mFragmentStore.getFragments()) {
                if (fragment != null) {
                    if (!fragment.mHidden) {
                        z = fragment.mChildFragmentManager.dispatchOptionsItemSelected();
                    } else {
                        z = false;
                    }
                    if (z) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void dispatchOptionsMenuClosed() {
        if (this.mCurState >= 1) {
            for (Fragment fragment : this.mFragmentStore.getFragments()) {
                if (fragment != null && !fragment.mHidden) {
                    fragment.mChildFragmentManager.dispatchOptionsMenuClosed();
                }
            }
        }
    }

    public final void dispatchParentPrimaryNavigationFragmentChanged(Fragment fragment) {
        if (fragment != null) {
            if (fragment.equals(this.mFragmentStore.findActiveFragment(fragment.mWho))) {
                fragment.mFragmentManager.getClass();
                boolean isPrimaryNavigation = isPrimaryNavigation(fragment);
                Boolean bool = fragment.mIsPrimaryNavigationFragment;
                if (bool == null || bool.booleanValue() != isPrimaryNavigation) {
                    fragment.mIsPrimaryNavigationFragment = Boolean.valueOf(isPrimaryNavigation);
                    FragmentManagerImpl fragmentManagerImpl = fragment.mChildFragmentManager;
                    fragmentManagerImpl.updateOnBackPressedCallbackEnabled();
                    fragmentManagerImpl.dispatchParentPrimaryNavigationFragmentChanged(fragmentManagerImpl.mPrimaryNav);
                }
            }
        }
    }

    public final void dispatchPictureInPictureModeChanged(boolean z) {
        if (z && this.mHost != null) {
            throwException(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null && z) {
                fragment.mChildFragmentManager.dispatchPictureInPictureModeChanged(true);
            }
        }
    }

    public final boolean dispatchPrepareOptionsMenu() {
        boolean z;
        if (this.mCurState < 1) {
            return false;
        }
        boolean z2 = false;
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null && isParentMenuVisible(fragment)) {
                if (!fragment.mHidden) {
                    z = fragment.mChildFragmentManager.dispatchPrepareOptionsMenu();
                } else {
                    z = false;
                }
                if (z) {
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void dispatchStateChange(int i) {
        try {
            this.mExecutingActions = true;
            for (FragmentStateManager fragmentStateManager : ((HashMap) this.mFragmentStore.mEmojiCharArray).values()) {
                if (fragmentStateManager != null) {
                    fragmentStateManager.mFragmentManagerState = i;
                }
            }
            moveToState(i, false);
            Iterator it = collectAllSpecialEffectsController().iterator();
            while (it.hasNext()) {
                ((DefaultSpecialEffectsController) it.next()).forceCompleteAllOperations();
            }
            this.mExecutingActions = false;
            execPendingActions(true);
        } catch (Throwable th) {
            this.mExecutingActions = false;
            throw th;
        }
    }

    public final void doPendingDeferredStart() {
        if (this.mHavePendingDeferredStart) {
            this.mHavePendingDeferredStart = false;
            startPendingDeferredFragments();
        }
    }

    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String m = Fragment$$ExternalSyntheticOutline0.m(str, "    ");
        MetadataRepo metadataRepo = this.mFragmentStore;
        ArrayList arrayList = (ArrayList) metadataRepo.mMetadataList;
        String m2 = Fragment$$ExternalSyntheticOutline0.m(str, "    ");
        HashMap hashMap = (HashMap) metadataRepo.mEmojiCharArray;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (FragmentStateManager fragmentStateManager : hashMap.values()) {
                printWriter.print(str);
                if (fragmentStateManager != null) {
                    Fragment fragment = fragmentStateManager.mFragment;
                    printWriter.println(fragment);
                    fragment.getClass();
                    printWriter.print(m2);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(fragment.mFragmentId));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(fragment.mContainerId));
                    printWriter.print(" mTag=");
                    printWriter.println(fragment.mTag);
                    printWriter.print(m2);
                    printWriter.print("mState=");
                    printWriter.print(fragment.mState);
                    printWriter.print(" mWho=");
                    printWriter.print(fragment.mWho);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(fragment.mBackStackNesting);
                    printWriter.print(m2);
                    printWriter.print("mAdded=");
                    printWriter.print(fragment.mAdded);
                    printWriter.print(" mRemoving=");
                    printWriter.print(fragment.mRemoving);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(fragment.mFromLayout);
                    printWriter.print(" mInLayout=");
                    printWriter.println(fragment.mInLayout);
                    printWriter.print(m2);
                    printWriter.print("mHidden=");
                    printWriter.print(fragment.mHidden);
                    printWriter.print(" mDetached=");
                    printWriter.print(fragment.mDetached);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(fragment.mMenuVisible);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(m2);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(fragment.mRetainInstance);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(fragment.mUserVisibleHint);
                    if (fragment.mFragmentManager != null) {
                        printWriter.print(m2);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(fragment.mFragmentManager);
                    }
                    if (fragment.mHost != null) {
                        printWriter.print(m2);
                        printWriter.print("mHost=");
                        printWriter.println(fragment.mHost);
                    }
                    if (fragment.mParentFragment != null) {
                        printWriter.print(m2);
                        printWriter.print("mParentFragment=");
                        printWriter.println(fragment.mParentFragment);
                    }
                    if (fragment.mArguments != null) {
                        printWriter.print(m2);
                        printWriter.print("mArguments=");
                        printWriter.println(fragment.mArguments);
                    }
                    if (fragment.mSavedFragmentState != null) {
                        printWriter.print(m2);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(fragment.mSavedFragmentState);
                    }
                    if (fragment.mSavedViewState != null) {
                        printWriter.print(m2);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(fragment.mSavedViewState);
                    }
                    if (fragment.mSavedViewRegistryState != null) {
                        printWriter.print(m2);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(fragment.mSavedViewRegistryState);
                    }
                    Object targetFragment = fragment.getTargetFragment(false);
                    if (targetFragment != null) {
                        printWriter.print(m2);
                        printWriter.print("mTarget=");
                        printWriter.print(targetFragment);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(fragment.mTargetRequestCode);
                    }
                    printWriter.print(m2);
                    printWriter.print("mPopDirection=");
                    Fragment.AnimationInfo animationInfo = fragment.mAnimationInfo;
                    printWriter.println(animationInfo == null ? false : animationInfo.mIsPop);
                    Fragment.AnimationInfo animationInfo2 = fragment.mAnimationInfo;
                    if ((animationInfo2 == null ? 0 : animationInfo2.mEnterAnim) != 0) {
                        printWriter.print(m2);
                        printWriter.print("getEnterAnim=");
                        Fragment.AnimationInfo animationInfo3 = fragment.mAnimationInfo;
                        printWriter.println(animationInfo3 == null ? 0 : animationInfo3.mEnterAnim);
                    }
                    Fragment.AnimationInfo animationInfo4 = fragment.mAnimationInfo;
                    if ((animationInfo4 == null ? 0 : animationInfo4.mExitAnim) != 0) {
                        printWriter.print(m2);
                        printWriter.print("getExitAnim=");
                        Fragment.AnimationInfo animationInfo5 = fragment.mAnimationInfo;
                        printWriter.println(animationInfo5 == null ? 0 : animationInfo5.mExitAnim);
                    }
                    Fragment.AnimationInfo animationInfo6 = fragment.mAnimationInfo;
                    if ((animationInfo6 == null ? 0 : animationInfo6.mPopEnterAnim) != 0) {
                        printWriter.print(m2);
                        printWriter.print("getPopEnterAnim=");
                        Fragment.AnimationInfo animationInfo7 = fragment.mAnimationInfo;
                        printWriter.println(animationInfo7 == null ? 0 : animationInfo7.mPopEnterAnim);
                    }
                    Fragment.AnimationInfo animationInfo8 = fragment.mAnimationInfo;
                    if ((animationInfo8 == null ? 0 : animationInfo8.mPopExitAnim) != 0) {
                        printWriter.print(m2);
                        printWriter.print("getPopExitAnim=");
                        Fragment.AnimationInfo animationInfo9 = fragment.mAnimationInfo;
                        printWriter.println(animationInfo9 == null ? 0 : animationInfo9.mPopExitAnim);
                    }
                    if (fragment.mContainer != null) {
                        printWriter.print(m2);
                        printWriter.print("mContainer=");
                        printWriter.println(fragment.mContainer);
                    }
                    if (fragment.mView != null) {
                        printWriter.print(m2);
                        printWriter.print("mView=");
                        printWriter.println(fragment.mView);
                    }
                    if (fragment.getContext() != null) {
                        SparseArrayCompat sparseArrayCompat = ((LoaderManagerImpl$LoaderViewModel) new MenuHostHelper(fragment.getViewModelStore(), LoaderManagerImpl$LoaderViewModel.FACTORY).get(LoaderManagerImpl$LoaderViewModel.class)).mLoaders;
                        if (sparseArrayCompat.size > 0) {
                            printWriter.print(m2);
                            printWriter.println("Loaders:");
                            if (sparseArrayCompat.size > 0) {
                                if (sparseArrayCompat.values[0] == null) {
                                    printWriter.print(m2);
                                    printWriter.print("  #");
                                    printWriter.print(sparseArrayCompat.keys[0]);
                                    printWriter.print(": ");
                                    throw null;
                                }
                                throw new ClassCastException();
                            }
                        }
                    }
                    printWriter.print(m2);
                    printWriter.println("Child " + fragment.mChildFragmentManager + ":");
                    fragment.mChildFragmentManager.dump(Fragment$$ExternalSyntheticOutline0.m(m2, "  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                Fragment fragment2 = (Fragment) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList arrayList2 = this.mCreatedMenus;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                Fragment fragment3 = (Fragment) this.mCreatedMenus.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
            }
        }
        ArrayList arrayList3 = this.mBackStack;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                BackStackRecord backStackRecord = (BackStackRecord) this.mBackStack.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(backStackRecord.toString());
                backStackRecord.dump(m, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.mBackStackIndex.get());
        synchronized (this.mPendingActions) {
            try {
                int size4 = this.mPendingActions.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (FragmentManager$OpGenerator) this.mPendingActions.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.mHost);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.mContainer);
        if (this.mParent != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.mParent);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.mCurState);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.mStateSaved);
        printWriter.print(" mStopped=");
        printWriter.print(this.mStopped);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.mDestroyed);
        if (this.mNeedMenuInvalidate) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.mNeedMenuInvalidate);
        }
    }

    public final void enqueueAction(FragmentManager$OpGenerator fragmentManager$OpGenerator, boolean z) {
        if (!z) {
            if (this.mHost == null) {
                if (this.mDestroyed) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            if (isStateSaved()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.mPendingActions) {
            try {
                if (this.mHost == null) {
                    if (z) {
                    } else {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.mPendingActions.add(fragmentManager$OpGenerator);
                    scheduleCommit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void ensureExecReady(boolean z) {
        if (!this.mExecutingActions) {
            if (this.mHost == null) {
                if (this.mDestroyed) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            if (Looper.myLooper() == this.mHost.mHandler.getLooper()) {
                if (!z && isStateSaved()) {
                    throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
                }
                if (this.mTmpRecords == null) {
                    this.mTmpRecords = new ArrayList();
                    this.mTmpIsPop = new ArrayList();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        throw new IllegalStateException("FragmentManager is already executing transactions");
    }

    public final boolean execPendingActions(boolean z) {
        boolean z2;
        ensureExecReady(z);
        boolean z3 = false;
        while (true) {
            ArrayList arrayList = this.mTmpRecords;
            ArrayList arrayList2 = this.mTmpIsPop;
            synchronized (this.mPendingActions) {
                if (this.mPendingActions.isEmpty()) {
                    z2 = false;
                } else {
                    try {
                        int size = this.mPendingActions.size();
                        z2 = false;
                        for (int i = 0; i < size; i++) {
                            z2 |= ((FragmentManager$OpGenerator) this.mPendingActions.get(i)).generateOps(arrayList, arrayList2);
                        }
                    } finally {
                    }
                }
            }
            if (z2) {
                z3 = true;
                this.mExecutingActions = true;
                try {
                    removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
                } finally {
                    cleanupExec();
                }
            } else {
                updateOnBackPressedCallbackEnabled();
                doPendingDeferredStart();
                ((HashMap) this.mFragmentStore.mEmojiCharArray).values().removeAll(Collections.singleton(null));
                return z3;
            }
        }
    }

    public final void execSingleAction(BackStackRecord backStackRecord, boolean z) {
        if (z && (this.mHost == null || this.mDestroyed)) {
            return;
        }
        ensureExecReady(z);
        backStackRecord.generateOps(this.mTmpRecords, this.mTmpIsPop);
        this.mExecutingActions = true;
        try {
            removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
            cleanupExec();
            updateOnBackPressedCallbackEnabled();
            doPendingDeferredStart();
            ((HashMap) this.mFragmentStore.mEmojiCharArray).values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            cleanupExec();
            throw th;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:141:0x0249. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:175:0x031f. Please report as an issue. */
    public final void executeOpsTogether(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        Object obj;
        ViewGroup viewGroup;
        ArrayList arrayList3;
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        boolean z4;
        boolean z5;
        int i6;
        MetadataRepo metadataRepo = this.mFragmentStore;
        boolean z6 = ((BackStackRecord) arrayList.get(i)).mReorderingAllowed;
        ArrayList arrayList4 = this.mTmpAddedFragments;
        if (arrayList4 == null) {
            this.mTmpAddedFragments = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.mTmpAddedFragments.addAll(metadataRepo.getFragments());
        Fragment fragment = this.mPrimaryNav;
        int i7 = i;
        boolean z7 = false;
        while (true) {
            int i8 = 1;
            if (i7 < i2) {
                BackStackRecord backStackRecord = (BackStackRecord) arrayList.get(i7);
                if (!((Boolean) arrayList2.get(i7)).booleanValue()) {
                    ArrayList arrayList5 = this.mTmpAddedFragments;
                    ArrayList arrayList6 = backStackRecord.mOps;
                    int i9 = 0;
                    while (i9 < arrayList6.size()) {
                        FragmentTransaction$Op fragmentTransaction$Op = (FragmentTransaction$Op) arrayList6.get(i9);
                        int i10 = fragmentTransaction$Op.mCmd;
                        if (i10 != i8) {
                            z3 = z6;
                            if (i10 != 2) {
                                if (i10 == 3 || i10 == 6) {
                                    arrayList5.remove(fragmentTransaction$Op.mFragment);
                                    Fragment fragment2 = fragmentTransaction$Op.mFragment;
                                    if (fragment2 == fragment) {
                                        arrayList6.add(i9, new FragmentTransaction$Op(9, fragment2));
                                        i9++;
                                        i5 = i7;
                                        z4 = z7;
                                        i4 = 1;
                                        fragment = null;
                                    }
                                } else if (i10 == 7) {
                                    i4 = 1;
                                } else if (i10 == 8) {
                                    arrayList6.add(i9, new FragmentTransaction$Op(9, fragment, 0));
                                    fragmentTransaction$Op.mFromExpandedOp = true;
                                    i9++;
                                    fragment = fragmentTransaction$Op.mFragment;
                                }
                                i5 = i7;
                                z4 = z7;
                                i4 = 1;
                            } else {
                                Fragment fragment3 = fragmentTransaction$Op.mFragment;
                                int i11 = fragment3.mContainerId;
                                int size = arrayList5.size() - 1;
                                boolean z8 = false;
                                while (size >= 0) {
                                    int i12 = size;
                                    Fragment fragment4 = (Fragment) arrayList5.get(size);
                                    int i13 = i7;
                                    if (fragment4.mContainerId != i11) {
                                        z5 = z7;
                                    } else if (fragment4 == fragment3) {
                                        z5 = z7;
                                        z8 = true;
                                    } else {
                                        if (fragment4 == fragment) {
                                            z5 = z7;
                                            i6 = 0;
                                            arrayList6.add(i9, new FragmentTransaction$Op(9, fragment4, 0));
                                            i9++;
                                            fragment = null;
                                        } else {
                                            z5 = z7;
                                            i6 = 0;
                                        }
                                        FragmentTransaction$Op fragmentTransaction$Op2 = new FragmentTransaction$Op(3, fragment4, i6);
                                        fragmentTransaction$Op2.mEnterAnim = fragmentTransaction$Op.mEnterAnim;
                                        fragmentTransaction$Op2.mPopEnterAnim = fragmentTransaction$Op.mPopEnterAnim;
                                        fragmentTransaction$Op2.mExitAnim = fragmentTransaction$Op.mExitAnim;
                                        fragmentTransaction$Op2.mPopExitAnim = fragmentTransaction$Op.mPopExitAnim;
                                        arrayList6.add(i9, fragmentTransaction$Op2);
                                        arrayList5.remove(fragment4);
                                        i9++;
                                        fragment = fragment;
                                    }
                                    size = i12 - 1;
                                    z7 = z5;
                                    i7 = i13;
                                }
                                i5 = i7;
                                z4 = z7;
                                i4 = 1;
                                if (z8) {
                                    arrayList6.remove(i9);
                                    i9--;
                                } else {
                                    fragmentTransaction$Op.mCmd = 1;
                                    fragmentTransaction$Op.mFromExpandedOp = true;
                                    arrayList5.add(fragment3);
                                }
                            }
                            i9 += i4;
                            i8 = i4;
                            z6 = z3;
                            z7 = z4;
                            i7 = i5;
                        } else {
                            z3 = z6;
                            i4 = i8;
                        }
                        i5 = i7;
                        z4 = z7;
                        arrayList5.add(fragmentTransaction$Op.mFragment);
                        i9 += i4;
                        i8 = i4;
                        z6 = z3;
                        z7 = z4;
                        i7 = i5;
                    }
                    z = z6;
                    i3 = i7;
                    z2 = z7;
                } else {
                    z = z6;
                    i3 = i7;
                    z2 = z7;
                    int i14 = 1;
                    ArrayList arrayList7 = this.mTmpAddedFragments;
                    ArrayList arrayList8 = backStackRecord.mOps;
                    int size2 = arrayList8.size() - 1;
                    while (size2 >= 0) {
                        FragmentTransaction$Op fragmentTransaction$Op3 = (FragmentTransaction$Op) arrayList8.get(size2);
                        int i15 = fragmentTransaction$Op3.mCmd;
                        if (i15 != i14) {
                            if (i15 != 3) {
                                switch (i15) {
                                    case 8:
                                        fragment = null;
                                        break;
                                    case 9:
                                        fragment = fragmentTransaction$Op3.mFragment;
                                        break;
                                    case 10:
                                        fragmentTransaction$Op3.mCurrentMaxState = fragmentTransaction$Op3.mOldMaxState;
                                        break;
                                }
                                size2--;
                                i14 = 1;
                            }
                            arrayList7.add(fragmentTransaction$Op3.mFragment);
                            size2--;
                            i14 = 1;
                        }
                        arrayList7.remove(fragmentTransaction$Op3.mFragment);
                        size2--;
                        i14 = 1;
                    }
                }
                z7 = z2 || backStackRecord.mAddToBackStack;
                i7 = i3 + 1;
                z6 = z;
            } else {
                boolean z9 = z6;
                boolean z10 = z7;
                this.mTmpAddedFragments.clear();
                if (!z9 && this.mCurState >= 1) {
                    for (int i16 = i; i16 < i2; i16++) {
                        Iterator it = ((BackStackRecord) arrayList.get(i16)).mOps.iterator();
                        while (it.hasNext()) {
                            Fragment fragment5 = ((FragmentTransaction$Op) it.next()).mFragment;
                            if (fragment5 != null && fragment5.mFragmentManager != null) {
                                metadataRepo.makeActive(createOrGetFragmentStateManager(fragment5));
                            }
                        }
                    }
                }
                for (int i17 = i; i17 < i2; i17++) {
                    BackStackRecord backStackRecord2 = (BackStackRecord) arrayList.get(i17);
                    if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                        backStackRecord2.bumpBackStackNesting(-1);
                        FragmentManagerImpl fragmentManagerImpl = backStackRecord2.mManager;
                        ArrayList arrayList9 = backStackRecord2.mOps;
                        boolean z11 = true;
                        for (int size3 = arrayList9.size() - 1; size3 >= 0; size3--) {
                            FragmentTransaction$Op fragmentTransaction$Op4 = (FragmentTransaction$Op) arrayList9.get(size3);
                            Fragment fragment6 = fragmentTransaction$Op4.mFragment;
                            if (fragment6 != null) {
                                if (fragment6.mAnimationInfo != null) {
                                    fragment6.ensureAnimationInfo().mIsPop = z11;
                                }
                                int i18 = backStackRecord2.mTransition;
                                int i19 = 8194;
                                int i20 = 4097;
                                if (i18 != 4097) {
                                    if (i18 != 8194) {
                                        i19 = 4100;
                                        i20 = 8197;
                                        if (i18 != 8197) {
                                            if (i18 == 4099) {
                                                i19 = 4099;
                                            } else if (i18 != 4100) {
                                                i19 = 0;
                                            }
                                        }
                                    }
                                    i19 = i20;
                                }
                                if (fragment6.mAnimationInfo != null || i19 != 0) {
                                    fragment6.ensureAnimationInfo();
                                    fragment6.mAnimationInfo.mNextTransition = i19;
                                }
                                fragment6.ensureAnimationInfo();
                                fragment6.mAnimationInfo.getClass();
                            }
                            switch (fragmentTransaction$Op4.mCmd) {
                                case 1:
                                    fragment6.setAnimations(fragmentTransaction$Op4.mEnterAnim, fragmentTransaction$Op4.mExitAnim, fragmentTransaction$Op4.mPopEnterAnim, fragmentTransaction$Op4.mPopExitAnim);
                                    z11 = true;
                                    fragmentManagerImpl.setExitAnimationOrder(fragment6, true);
                                    fragmentManagerImpl.removeFragment(fragment6);
                                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + fragmentTransaction$Op4.mCmd);
                                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                                    fragment6.setAnimations(fragmentTransaction$Op4.mEnterAnim, fragmentTransaction$Op4.mExitAnim, fragmentTransaction$Op4.mPopEnterAnim, fragmentTransaction$Op4.mPopExitAnim);
                                    fragmentManagerImpl.addFragment(fragment6);
                                    z11 = true;
                                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                                    fragment6.setAnimations(fragmentTransaction$Op4.mEnterAnim, fragmentTransaction$Op4.mExitAnim, fragmentTransaction$Op4.mPopEnterAnim, fragmentTransaction$Op4.mPopExitAnim);
                                    fragmentManagerImpl.getClass();
                                    showFragment(fragment6);
                                    z11 = true;
                                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                                    fragment6.setAnimations(fragmentTransaction$Op4.mEnterAnim, fragmentTransaction$Op4.mExitAnim, fragmentTransaction$Op4.mPopEnterAnim, fragmentTransaction$Op4.mPopExitAnim);
                                    fragmentManagerImpl.setExitAnimationOrder(fragment6, true);
                                    fragmentManagerImpl.hideFragment(fragment6);
                                    z11 = true;
                                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                                    fragment6.setAnimations(fragmentTransaction$Op4.mEnterAnim, fragmentTransaction$Op4.mExitAnim, fragmentTransaction$Op4.mPopEnterAnim, fragmentTransaction$Op4.mPopExitAnim);
                                    fragmentManagerImpl.attachFragment(fragment6);
                                    z11 = true;
                                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                                    fragment6.setAnimations(fragmentTransaction$Op4.mEnterAnim, fragmentTransaction$Op4.mExitAnim, fragmentTransaction$Op4.mPopEnterAnim, fragmentTransaction$Op4.mPopExitAnim);
                                    fragmentManagerImpl.setExitAnimationOrder(fragment6, true);
                                    fragmentManagerImpl.detachFragment(fragment6);
                                    z11 = true;
                                case 8:
                                    fragmentManagerImpl.setPrimaryNavigationFragment(null);
                                    z11 = true;
                                case 9:
                                    fragmentManagerImpl.setPrimaryNavigationFragment(fragment6);
                                    z11 = true;
                                case 10:
                                    fragmentManagerImpl.setMaxLifecycle(fragment6, fragmentTransaction$Op4.mOldMaxState);
                                    z11 = true;
                            }
                        }
                    } else {
                        backStackRecord2.bumpBackStackNesting(1);
                        FragmentManagerImpl fragmentManagerImpl2 = backStackRecord2.mManager;
                        ArrayList arrayList10 = backStackRecord2.mOps;
                        int size4 = arrayList10.size();
                        for (int i21 = 0; i21 < size4; i21++) {
                            FragmentTransaction$Op fragmentTransaction$Op5 = (FragmentTransaction$Op) arrayList10.get(i21);
                            Fragment fragment7 = fragmentTransaction$Op5.mFragment;
                            if (fragment7 != null) {
                                if (fragment7.mAnimationInfo != null) {
                                    fragment7.ensureAnimationInfo().mIsPop = false;
                                }
                                int i22 = backStackRecord2.mTransition;
                                if (fragment7.mAnimationInfo != null || i22 != 0) {
                                    fragment7.ensureAnimationInfo();
                                    fragment7.mAnimationInfo.mNextTransition = i22;
                                }
                                fragment7.ensureAnimationInfo();
                                fragment7.mAnimationInfo.getClass();
                            }
                            switch (fragmentTransaction$Op5.mCmd) {
                                case 1:
                                    fragment7.setAnimations(fragmentTransaction$Op5.mEnterAnim, fragmentTransaction$Op5.mExitAnim, fragmentTransaction$Op5.mPopEnterAnim, fragmentTransaction$Op5.mPopExitAnim);
                                    fragmentManagerImpl2.setExitAnimationOrder(fragment7, false);
                                    fragmentManagerImpl2.addFragment(fragment7);
                                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + fragmentTransaction$Op5.mCmd);
                                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                                    fragment7.setAnimations(fragmentTransaction$Op5.mEnterAnim, fragmentTransaction$Op5.mExitAnim, fragmentTransaction$Op5.mPopEnterAnim, fragmentTransaction$Op5.mPopExitAnim);
                                    fragmentManagerImpl2.removeFragment(fragment7);
                                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                                    fragment7.setAnimations(fragmentTransaction$Op5.mEnterAnim, fragmentTransaction$Op5.mExitAnim, fragmentTransaction$Op5.mPopEnterAnim, fragmentTransaction$Op5.mPopExitAnim);
                                    fragmentManagerImpl2.hideFragment(fragment7);
                                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                                    fragment7.setAnimations(fragmentTransaction$Op5.mEnterAnim, fragmentTransaction$Op5.mExitAnim, fragmentTransaction$Op5.mPopEnterAnim, fragmentTransaction$Op5.mPopExitAnim);
                                    fragmentManagerImpl2.setExitAnimationOrder(fragment7, false);
                                    showFragment(fragment7);
                                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                                    fragment7.setAnimations(fragmentTransaction$Op5.mEnterAnim, fragmentTransaction$Op5.mExitAnim, fragmentTransaction$Op5.mPopEnterAnim, fragmentTransaction$Op5.mPopExitAnim);
                                    fragmentManagerImpl2.detachFragment(fragment7);
                                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                                    fragment7.setAnimations(fragmentTransaction$Op5.mEnterAnim, fragmentTransaction$Op5.mExitAnim, fragmentTransaction$Op5.mPopEnterAnim, fragmentTransaction$Op5.mPopExitAnim);
                                    fragmentManagerImpl2.setExitAnimationOrder(fragment7, false);
                                    fragmentManagerImpl2.attachFragment(fragment7);
                                case 8:
                                    fragmentManagerImpl2.setPrimaryNavigationFragment(fragment7);
                                case 9:
                                    fragmentManagerImpl2.setPrimaryNavigationFragment(null);
                                case 10:
                                    fragmentManagerImpl2.setMaxLifecycle(fragment7, fragmentTransaction$Op5.mCurrentMaxState);
                            }
                        }
                    }
                }
                boolean booleanValue = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
                if (z10 && (arrayList3 = this.mBackStackChangeListeners) != null && !arrayList3.isEmpty()) {
                    LinkedHashSet<Fragment> linkedHashSet = new LinkedHashSet();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        BackStackRecord backStackRecord3 = (BackStackRecord) it2.next();
                        HashSet hashSet = new HashSet();
                        for (int i23 = 0; i23 < backStackRecord3.mOps.size(); i23++) {
                            Fragment fragment8 = ((FragmentTransaction$Op) backStackRecord3.mOps.get(i23)).mFragment;
                            if (fragment8 != null && backStackRecord3.mAddToBackStack) {
                                hashSet.add(fragment8);
                            }
                        }
                        linkedHashSet.addAll(hashSet);
                    }
                    Iterator it3 = this.mBackStackChangeListeners.iterator();
                    while (it3.hasNext()) {
                        FragmentManager$OnBackStackChangedListener fragmentManager$OnBackStackChangedListener = (FragmentManager$OnBackStackChangedListener) it3.next();
                        for (Fragment fragment9 : linkedHashSet) {
                            fragmentManager$OnBackStackChangedListener.getClass();
                        }
                    }
                    Iterator it4 = this.mBackStackChangeListeners.iterator();
                    while (it4.hasNext()) {
                        FragmentManager$OnBackStackChangedListener fragmentManager$OnBackStackChangedListener2 = (FragmentManager$OnBackStackChangedListener) it4.next();
                        for (Fragment fragment10 : linkedHashSet) {
                            fragmentManager$OnBackStackChangedListener2.getClass();
                        }
                    }
                }
                for (int i24 = i; i24 < i2; i24++) {
                    BackStackRecord backStackRecord4 = (BackStackRecord) arrayList.get(i24);
                    if (booleanValue) {
                        for (int size5 = backStackRecord4.mOps.size() - 1; size5 >= 0; size5--) {
                            Fragment fragment11 = ((FragmentTransaction$Op) backStackRecord4.mOps.get(size5)).mFragment;
                            if (fragment11 != null) {
                                createOrGetFragmentStateManager(fragment11).moveToExpectedState();
                            }
                        }
                    } else {
                        Iterator it5 = backStackRecord4.mOps.iterator();
                        while (it5.hasNext()) {
                            Fragment fragment12 = ((FragmentTransaction$Op) it5.next()).mFragment;
                            if (fragment12 != null) {
                                createOrGetFragmentStateManager(fragment12).moveToExpectedState();
                            }
                        }
                    }
                }
                moveToState(this.mCurState, true);
                HashSet hashSet2 = new HashSet();
                for (int i25 = i; i25 < i2; i25++) {
                    Iterator it6 = ((BackStackRecord) arrayList.get(i25)).mOps.iterator();
                    while (it6.hasNext()) {
                        Fragment fragment13 = ((FragmentTransaction$Op) it6.next()).mFragment;
                        if (fragment13 != null && (viewGroup = fragment13.mContainer) != null) {
                            hashSet2.add(DefaultSpecialEffectsController.getOrCreateController(viewGroup, this));
                        }
                    }
                }
                Iterator it7 = hashSet2.iterator();
                while (it7.hasNext()) {
                    DefaultSpecialEffectsController defaultSpecialEffectsController = (DefaultSpecialEffectsController) it7.next();
                    defaultSpecialEffectsController.operationDirectionIsPop = booleanValue;
                    synchronized (defaultSpecialEffectsController.pendingOperations) {
                        try {
                            defaultSpecialEffectsController.updateFinalState();
                            ArrayList arrayList11 = defaultSpecialEffectsController.pendingOperations;
                            ListIterator listIterator = arrayList11.listIterator(arrayList11.size());
                            while (true) {
                                if (listIterator.hasPrevious()) {
                                    obj = listIterator.previous();
                                    SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) obj;
                                    View view = specialEffectsController$FragmentStateManagerOperation.fragment.mView;
                                    Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
                                    char c = 4;
                                    if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                                        int visibility = view.getVisibility();
                                        if (visibility == 0) {
                                            c = 2;
                                        } else if (visibility != 4) {
                                            if (visibility != 8) {
                                                throw new IllegalArgumentException("Unknown visibility " + visibility);
                                            }
                                            c = 3;
                                        }
                                    }
                                    if (specialEffectsController$FragmentStateManagerOperation.finalState != 2 || c == 2) {
                                    }
                                } else {
                                    obj = null;
                                }
                            }
                            defaultSpecialEffectsController.isContainerPostponed = false;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    defaultSpecialEffectsController.executePendingOperations();
                }
                for (int i26 = i; i26 < i2; i26++) {
                    BackStackRecord backStackRecord5 = (BackStackRecord) arrayList.get(i26);
                    if (((Boolean) arrayList2.get(i26)).booleanValue() && backStackRecord5.mIndex >= 0) {
                        backStackRecord5.mIndex = -1;
                    }
                    backStackRecord5.getClass();
                }
                if (!z10 || this.mBackStackChangeListeners == null) {
                    return;
                }
                for (int i27 = 0; i27 < this.mBackStackChangeListeners.size(); i27++) {
                    ((MainActivity) ((FragmentManager$OnBackStackChangedListener) this.mBackStackChangeListeners.get(i27))).onBackStackChanged();
                }
                return;
            }
        }
    }

    public final Fragment findFragmentById(int i) {
        MetadataRepo metadataRepo = this.mFragmentStore;
        ArrayList arrayList = (ArrayList) metadataRepo.mMetadataList;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && fragment.mFragmentId == i) {
                return fragment;
            }
        }
        for (FragmentStateManager fragmentStateManager : ((HashMap) metadataRepo.mEmojiCharArray).values()) {
            if (fragmentStateManager != null) {
                Fragment fragment2 = fragmentStateManager.mFragment;
                if (fragment2.mFragmentId == i) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final Fragment findFragmentByTag(String str) {
        MetadataRepo metadataRepo = this.mFragmentStore;
        ArrayList arrayList = (ArrayList) metadataRepo.mMetadataList;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && str.equals(fragment.mTag)) {
                return fragment;
            }
        }
        for (FragmentStateManager fragmentStateManager : ((HashMap) metadataRepo.mEmojiCharArray).values()) {
            if (fragmentStateManager != null) {
                Fragment fragment2 = fragmentStateManager.mFragment;
                if (str.equals(fragment2.mTag)) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final void forcePostponedTransactions() {
        Iterator it = collectAllSpecialEffectsController().iterator();
        while (it.hasNext()) {
            DefaultSpecialEffectsController defaultSpecialEffectsController = (DefaultSpecialEffectsController) it.next();
            if (defaultSpecialEffectsController.isContainerPostponed) {
                if (isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                defaultSpecialEffectsController.isContainerPostponed = false;
                defaultSpecialEffectsController.executePendingOperations();
            }
        }
    }

    public final ViewGroup getFragmentContainer(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.mContainer.onHasView()) {
            View onFindViewById = this.mContainer.onFindViewById(fragment.mContainerId);
            if (onFindViewById instanceof ViewGroup) {
                return (ViewGroup) onFindViewById;
            }
            return null;
        }
        return null;
    }

    public final FragmentManager$3 getFragmentFactory() {
        Fragment fragment = this.mParent;
        if (fragment != null) {
            return fragment.mFragmentManager.getFragmentFactory();
        }
        return this.mHostFragmentFactory;
    }

    public final Lock getSpecialEffectsControllerFactory() {
        Fragment fragment = this.mParent;
        if (fragment != null) {
            return fragment.mFragmentManager.getSpecialEffectsControllerFactory();
        }
        return this.mDefaultSpecialEffectsControllerFactory;
    }

    public final void hideFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (!fragment.mHidden) {
            fragment.mHidden = true;
            fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
            setVisibleRemovingFragment(fragment);
        }
    }

    public final boolean isParentAdded() {
        Fragment fragment = this.mParent;
        if (fragment == null) {
            return true;
        }
        if (fragment.isAdded() && this.mParent.getParentFragmentManager().isParentAdded()) {
            return true;
        }
        return false;
    }

    public final boolean isStateSaved() {
        if (!this.mStateSaved && !this.mStopped) {
            return false;
        }
        return true;
    }

    public final void moveToState(int i, boolean z) {
        FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks;
        if (this.mHost == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i != this.mCurState) {
            this.mCurState = i;
            MetadataRepo metadataRepo = this.mFragmentStore;
            HashMap hashMap = (HashMap) metadataRepo.mEmojiCharArray;
            Iterator it = ((ArrayList) metadataRepo.mMetadataList).iterator();
            while (it.hasNext()) {
                FragmentStateManager fragmentStateManager = (FragmentStateManager) hashMap.get(((Fragment) it.next()).mWho);
                if (fragmentStateManager != null) {
                    fragmentStateManager.moveToExpectedState();
                }
            }
            for (FragmentStateManager fragmentStateManager2 : hashMap.values()) {
                if (fragmentStateManager2 != null) {
                    fragmentStateManager2.moveToExpectedState();
                    Fragment fragment = fragmentStateManager2.mFragment;
                    if (fragment.mRemoving && !fragment.isInBackStack()) {
                        metadataRepo.makeInactive(fragmentStateManager2);
                    }
                }
            }
            startPendingDeferredFragments();
            if (this.mNeedMenuInvalidate && (fragmentActivity$HostCallbacks = this.mHost) != null && this.mCurState == 7) {
                fragmentActivity$HostCallbacks.this$0.invalidateOptionsMenu();
                this.mNeedMenuInvalidate = false;
            }
        }
    }

    public final void noteStateNotSaved() {
        if (this.mHost != null) {
            this.mStateSaved = false;
            this.mStopped = false;
            this.mNonConfig.mIsStateSaved = false;
            for (Fragment fragment : this.mFragmentStore.getFragments()) {
                if (fragment != null) {
                    fragment.mChildFragmentManager.noteStateNotSaved();
                }
            }
        }
    }

    public final boolean popBackStackImmediate() {
        return popBackStackImmediate(-1, 0);
    }

    public final boolean popBackStackState(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z;
        if ((i2 & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList3 = this.mBackStack;
        int i3 = -1;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            if (i < 0) {
                i3 = z ? 0 : this.mBackStack.size() - 1;
            } else {
                int size = this.mBackStack.size() - 1;
                while (size >= 0) {
                    BackStackRecord backStackRecord = (BackStackRecord) this.mBackStack.get(size);
                    if (i >= 0 && i == backStackRecord.mIndex) {
                        break;
                    }
                    size--;
                }
                if (size < 0) {
                    i3 = size;
                } else if (z) {
                    i3 = size;
                    while (i3 > 0) {
                        BackStackRecord backStackRecord2 = (BackStackRecord) this.mBackStack.get(i3 - 1);
                        if (i < 0 || i != backStackRecord2.mIndex) {
                            break;
                        }
                        i3--;
                    }
                } else if (size != this.mBackStack.size() - 1) {
                    i3 = size + 1;
                }
            }
        }
        if (i3 < 0) {
            return false;
        }
        for (int size2 = this.mBackStack.size() - 1; size2 >= i3; size2--) {
            arrayList.add((BackStackRecord) this.mBackStack.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void removeFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean isInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && isInBackStack) {
            return;
        }
        MetadataRepo metadataRepo = this.mFragmentStore;
        synchronized (((ArrayList) metadataRepo.mMetadataList)) {
            ((ArrayList) metadataRepo.mMetadataList).remove(fragment);
        }
        fragment.mAdded = false;
        if (isMenuAvailable(fragment)) {
            this.mNeedMenuInvalidate = true;
        }
        fragment.mRemoving = true;
        setVisibleRemovingFragment(fragment);
    }

    public final void removeRedundantOperationsAndExecute(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    if (!((BackStackRecord) arrayList.get(i)).mReorderingAllowed) {
                        if (i2 != i) {
                            executeOpsTogether(arrayList, arrayList2, i2, i);
                        }
                        i2 = i + 1;
                        if (((Boolean) arrayList2.get(i)).booleanValue()) {
                            while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((BackStackRecord) arrayList.get(i2)).mReorderingAllowed) {
                                i2++;
                            }
                        }
                        executeOpsTogether(arrayList, arrayList2, i, i2);
                        i = i2 - 1;
                    }
                    i++;
                }
                if (i2 != size) {
                    executeOpsTogether(arrayList, arrayList2, i2, size);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error with the back stack records");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [androidx.fragment.app.FragmentTransaction$Op, java.lang.Object] */
    public final void restoreSaveStateInternal(Bundle bundle) {
        KeyPair keyPair;
        int i;
        boolean z;
        int i2;
        boolean z2;
        FragmentStateManager fragmentStateManager;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.mHost.mContext.getClassLoader());
                this.mResults.put(str.substring(7), bundle3);
            }
        }
        HashMap hashMap = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.mHost.mContext.getClassLoader());
                hashMap.put(str2.substring(9), bundle2);
            }
        }
        MetadataRepo metadataRepo = this.mFragmentStore;
        HashMap hashMap2 = (HashMap) metadataRepo.mRootNode;
        HashMap hashMap3 = (HashMap) metadataRepo.mEmojiCharArray;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        hashMap3.clear();
        Iterator it = fragmentManagerState.mActive.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            keyPair = this.mLifecycleCallbacksDispatcher;
            i = 2;
            if (!hasNext) {
                break;
            }
            Bundle savedState = metadataRepo.setSavedState((String) it.next(), null);
            if (savedState != null) {
                Fragment fragment = (Fragment) this.mNonConfig.mRetainedFragments.get(((FragmentState) savedState.getParcelable("state")).mWho);
                if (fragment != null) {
                    if (isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragment);
                    }
                    fragmentStateManager = new FragmentStateManager(keyPair, metadataRepo, fragment, savedState);
                } else {
                    fragmentStateManager = new FragmentStateManager(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, this.mHost.mContext.getClassLoader(), getFragmentFactory(), savedState);
                }
                Fragment fragment2 = fragmentStateManager.mFragment;
                fragment2.mSavedFragmentState = savedState;
                fragment2.mFragmentManager = this;
                if (isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragment2.mWho + "): " + fragment2);
                }
                fragmentStateManager.restoreState(this.mHost.mContext.getClassLoader());
                metadataRepo.makeActive(fragmentStateManager);
                fragmentStateManager.mFragmentManagerState = this.mCurState;
            }
        }
        FragmentManagerViewModel fragmentManagerViewModel = this.mNonConfig;
        fragmentManagerViewModel.getClass();
        Iterator it2 = new ArrayList(fragmentManagerViewModel.mRetainedFragments.values()).iterator();
        while (true) {
            z = true;
            if (!it2.hasNext()) {
                break;
            }
            Fragment fragment3 = (Fragment) it2.next();
            if (hashMap3.get(fragment3.mWho) == null) {
                if (isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment3 + " that was not found in the set of active Fragments " + fragmentManagerState.mActive);
                }
                this.mNonConfig.removeRetainedFragment(fragment3);
                fragment3.mFragmentManager = this;
                FragmentStateManager fragmentStateManager2 = new FragmentStateManager(keyPair, metadataRepo, fragment3);
                fragmentStateManager2.mFragmentManagerState = 1;
                fragmentStateManager2.moveToExpectedState();
                fragment3.mRemoving = true;
                fragmentStateManager2.moveToExpectedState();
            }
        }
        ArrayList<String> arrayList = fragmentManagerState.mAdded;
        ((ArrayList) metadataRepo.mMetadataList).clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                Fragment findActiveFragment = metadataRepo.findActiveFragment(str3);
                if (findActiveFragment != null) {
                    if (isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + findActiveFragment);
                    }
                    metadataRepo.addFragment(findActiveFragment);
                } else {
                    throw new IllegalStateException("No instantiated fragment for (" + str3 + ")");
                }
            }
        }
        if (fragmentManagerState.mBackStack != null) {
            this.mBackStack = new ArrayList(fragmentManagerState.mBackStack.length);
            int i3 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.mBackStack;
                if (i3 >= backStackRecordStateArr.length) {
                    break;
                }
                BackStackRecordState backStackRecordState = backStackRecordStateArr[i3];
                ArrayList arrayList2 = backStackRecordState.mFragmentWhos;
                BackStackRecord backStackRecord = new BackStackRecord(this);
                int[] iArr = backStackRecordState.mOps;
                int i4 = 0;
                int i5 = 0;
                while (i4 < iArr.length) {
                    ?? obj = new Object();
                    int i6 = i4 + 1;
                    int i7 = i;
                    obj.mCmd = iArr[i4];
                    if (isLoggingEnabled(i7)) {
                        Log.v("FragmentManager", "Instantiate " + backStackRecord + " op #" + i5 + " base fragment #" + iArr[i6]);
                    }
                    obj.mOldMaxState = Lifecycle$State.values()[backStackRecordState.mOldMaxLifecycleStates[i5]];
                    obj.mCurrentMaxState = Lifecycle$State.values()[backStackRecordState.mCurrentMaxLifecycleStates[i5]];
                    int i8 = i4 + 2;
                    if (iArr[i6] != 0) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    obj.mFromExpandedOp = z2;
                    int i9 = iArr[i8];
                    obj.mEnterAnim = i9;
                    int i10 = iArr[i4 + 3];
                    obj.mExitAnim = i10;
                    int i11 = i4 + 5;
                    int i12 = iArr[i4 + 4];
                    obj.mPopEnterAnim = i12;
                    i4 += 6;
                    int[] iArr2 = iArr;
                    int i13 = iArr2[i11];
                    obj.mPopExitAnim = i13;
                    backStackRecord.mEnterAnim = i9;
                    backStackRecord.mExitAnim = i10;
                    backStackRecord.mPopEnterAnim = i12;
                    backStackRecord.mPopExitAnim = i13;
                    backStackRecord.addOp(obj);
                    i5++;
                    i = i7;
                    iArr = iArr2;
                    z = true;
                }
                int i14 = i;
                backStackRecord.mTransition = backStackRecordState.mTransition;
                backStackRecord.mName = backStackRecordState.mName;
                backStackRecord.mAddToBackStack = true;
                backStackRecord.mBreadCrumbTitleRes = backStackRecordState.mBreadCrumbTitleRes;
                backStackRecord.mBreadCrumbTitleText = backStackRecordState.mBreadCrumbTitleText;
                backStackRecord.mBreadCrumbShortTitleRes = backStackRecordState.mBreadCrumbShortTitleRes;
                backStackRecord.mBreadCrumbShortTitleText = backStackRecordState.mBreadCrumbShortTitleText;
                backStackRecord.mSharedElementSourceNames = backStackRecordState.mSharedElementSourceNames;
                backStackRecord.mSharedElementTargetNames = backStackRecordState.mSharedElementTargetNames;
                backStackRecord.mReorderingAllowed = backStackRecordState.mReorderingAllowed;
                backStackRecord.mIndex = backStackRecordState.mIndex;
                for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                    String str4 = (String) arrayList2.get(i15);
                    if (str4 != null) {
                        ((FragmentTransaction$Op) backStackRecord.mOps.get(i15)).mFragment = metadataRepo.findActiveFragment(str4);
                    }
                }
                backStackRecord.bumpBackStackNesting(1);
                if (isLoggingEnabled(i14)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i3 + " (index " + backStackRecord.mIndex + "): " + backStackRecord);
                    PrintWriter printWriter = new PrintWriter(new LogWriter());
                    backStackRecord.dump("  ", printWriter, false);
                    printWriter.close();
                }
                this.mBackStack.add(backStackRecord);
                i3++;
                i = i14;
                z = true;
            }
            i2 = 0;
        } else {
            i2 = 0;
            this.mBackStack = null;
        }
        this.mBackStackIndex.set(fragmentManagerState.mBackStackIndex);
        String str5 = fragmentManagerState.mPrimaryNavActiveWho;
        if (str5 != null) {
            Fragment findActiveFragment2 = metadataRepo.findActiveFragment(str5);
            this.mPrimaryNav = findActiveFragment2;
            dispatchParentPrimaryNavigationFragmentChanged(findActiveFragment2);
        }
        ArrayList arrayList3 = fragmentManagerState.mBackStackStateKeys;
        if (arrayList3 != null) {
            for (int i16 = i2; i16 < arrayList3.size(); i16++) {
                this.mBackStackStates.put((String) arrayList3.get(i16), (BackStackState) fragmentManagerState.mBackStackStates.get(i16));
            }
        }
        this.mLaunchedFragments = new ArrayDeque(fragmentManagerState.mLaunchedFragments);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [android.os.Parcelable, androidx.fragment.app.FragmentManagerState, java.lang.Object] */
    public final Bundle saveAllStateInternal() {
        int i;
        ArrayList arrayList;
        BackStackRecordState[] backStackRecordStateArr;
        int size;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        forcePostponedTransactions();
        Iterator it = collectAllSpecialEffectsController().iterator();
        while (it.hasNext()) {
            ((DefaultSpecialEffectsController) it.next()).forceCompleteAllOperations();
        }
        execPendingActions(true);
        this.mStateSaved = true;
        this.mNonConfig.mIsStateSaved = true;
        MetadataRepo metadataRepo = this.mFragmentStore;
        metadataRepo.getClass();
        HashMap hashMap = (HashMap) metadataRepo.mEmojiCharArray;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it2 = hashMap.values().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            FragmentStateManager fragmentStateManager = (FragmentStateManager) it2.next();
            if (fragmentStateManager != null) {
                Fragment fragment = fragmentStateManager.mFragment;
                String str = fragment.mWho;
                Bundle bundle3 = new Bundle();
                Fragment fragment2 = fragmentStateManager.mFragment;
                if (fragment2.mState == -1 && (bundle = fragment2.mSavedFragmentState) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new FragmentState(fragment2));
                if (fragment2.mState > -1) {
                    Bundle bundle4 = new Bundle();
                    fragment2.onSaveInstanceState(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    fragmentStateManager.mDispatcher.dispatchOnFragmentSaveInstanceState(false);
                    Bundle bundle5 = new Bundle();
                    fragment2.mSavedStateRegistryController.performSave(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle saveAllStateInternal = fragment2.mChildFragmentManager.saveAllStateInternal();
                    if (!saveAllStateInternal.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", saveAllStateInternal);
                    }
                    if (fragment2.mView != null) {
                        fragmentStateManager.saveViewState();
                    }
                    SparseArray<? extends Parcelable> sparseArray = fragment2.mSavedViewState;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = fragment2.mSavedViewRegistryState;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = fragment2.mArguments;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                metadataRepo.setSavedState(str, bundle3);
                arrayList2.add(fragment.mWho);
                if (isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragment + ": " + fragment.mSavedFragmentState);
                }
            }
        }
        HashMap hashMap2 = (HashMap) this.mFragmentStore.mRootNode;
        if (hashMap2.isEmpty()) {
            if (isLoggingEnabled(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
                return bundle2;
            }
        } else {
            MetadataRepo metadataRepo2 = this.mFragmentStore;
            synchronized (((ArrayList) metadataRepo2.mMetadataList)) {
                try {
                    if (((ArrayList) metadataRepo2.mMetadataList).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) metadataRepo2.mMetadataList).size());
                        Iterator it3 = ((ArrayList) metadataRepo2.mMetadataList).iterator();
                        while (it3.hasNext()) {
                            Fragment fragment3 = (Fragment) it3.next();
                            arrayList.add(fragment3.mWho);
                            if (isLoggingEnabled(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment3.mWho + "): " + fragment3);
                            }
                        }
                    }
                } finally {
                }
            }
            ArrayList arrayList3 = this.mBackStack;
            if (arrayList3 != null && (size = arrayList3.size()) > 0) {
                backStackRecordStateArr = new BackStackRecordState[size];
                for (i = 0; i < size; i++) {
                    backStackRecordStateArr[i] = new BackStackRecordState((BackStackRecord) this.mBackStack.get(i));
                    if (isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i + ": " + this.mBackStack.get(i));
                    }
                }
            } else {
                backStackRecordStateArr = null;
            }
            ?? obj = new Object();
            obj.mPrimaryNavActiveWho = null;
            ArrayList arrayList4 = new ArrayList();
            obj.mBackStackStateKeys = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            obj.mBackStackStates = arrayList5;
            obj.mActive = arrayList2;
            obj.mAdded = arrayList;
            obj.mBackStack = backStackRecordStateArr;
            obj.mBackStackIndex = this.mBackStackIndex.get();
            Fragment fragment4 = this.mPrimaryNav;
            if (fragment4 != null) {
                obj.mPrimaryNavActiveWho = fragment4.mWho;
            }
            arrayList4.addAll(this.mBackStackStates.keySet());
            arrayList5.addAll(this.mBackStackStates.values());
            obj.mLaunchedFragments = new ArrayList(this.mLaunchedFragments);
            bundle2.putParcelable("state", obj);
            for (String str2 : this.mResults.keySet()) {
                bundle2.putBundle("result_" + str2, (Bundle) this.mResults.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle("fragment_" + str3, (Bundle) hashMap2.get(str3));
            }
        }
        return bundle2;
    }

    public final void scheduleCommit() {
        synchronized (this.mPendingActions) {
            try {
                if (this.mPendingActions.size() == 1) {
                    this.mHost.mHandler.removeCallbacks(this.mExecCommit);
                    this.mHost.mHandler.post(this.mExecCommit);
                    updateOnBackPressedCallbackEnabled();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setExitAnimationOrder(Fragment fragment, boolean z) {
        ViewGroup fragmentContainer = getFragmentContainer(fragment);
        if (fragmentContainer != null && (fragmentContainer instanceof FragmentContainerView)) {
            ((FragmentContainerView) fragmentContainer).drawDisappearingViewsFirst = !z;
        }
    }

    public final void setFragmentResultListener(String str, LifecycleOwner lifecycleOwner, FragmentResultListener fragmentResultListener) {
        LifecycleRegistry lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.state == Lifecycle$State.DESTROYED) {
            return;
        }
        FragmentManager$6 fragmentManager$6 = new FragmentManager$6(this, str, fragmentResultListener, lifecycle, 0);
        FragmentManager$LifecycleAwareResultListener fragmentManager$LifecycleAwareResultListener = (FragmentManager$LifecycleAwareResultListener) this.mResultListeners.put(str, new FragmentManager$LifecycleAwareResultListener(lifecycle, fragmentResultListener, fragmentManager$6));
        if (fragmentManager$LifecycleAwareResultListener != null) {
            fragmentManager$LifecycleAwareResultListener.mLifecycle.removeObserver(fragmentManager$LifecycleAwareResultListener.mObserver);
        }
        if (isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Setting FragmentResultListener with key " + str + " lifecycleOwner " + lifecycle + " and listener " + fragmentResultListener);
        }
        lifecycle.addObserver(fragmentManager$6);
    }

    public final void setMaxLifecycle(Fragment fragment, Lifecycle$State lifecycle$State) {
        if (fragment.equals(this.mFragmentStore.findActiveFragment(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = lifecycle$State;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public final void setPrimaryNavigationFragment(Fragment fragment) {
        if (fragment != null) {
            if (!fragment.equals(this.mFragmentStore.findActiveFragment(fragment.mWho)) || (fragment.mHost != null && fragment.mFragmentManager != this)) {
                throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
            }
        }
        Fragment fragment2 = this.mPrimaryNav;
        this.mPrimaryNav = fragment;
        dispatchParentPrimaryNavigationFragmentChanged(fragment2);
        dispatchParentPrimaryNavigationFragmentChanged(this.mPrimaryNav);
    }

    public final void setVisibleRemovingFragment(Fragment fragment) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup fragmentContainer = getFragmentContainer(fragment);
        if (fragmentContainer != null) {
            Fragment.AnimationInfo animationInfo = fragment.mAnimationInfo;
            boolean z = false;
            if (animationInfo == null) {
                i = 0;
            } else {
                i = animationInfo.mEnterAnim;
            }
            if (animationInfo == null) {
                i2 = 0;
            } else {
                i2 = animationInfo.mExitAnim;
            }
            int i5 = i2 + i;
            if (animationInfo == null) {
                i3 = 0;
            } else {
                i3 = animationInfo.mPopEnterAnim;
            }
            int i6 = i3 + i5;
            if (animationInfo == null) {
                i4 = 0;
            } else {
                i4 = animationInfo.mPopExitAnim;
            }
            if (i4 + i6 > 0) {
                if (fragmentContainer.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    fragmentContainer.setTag(R.id.visible_removing_fragment_view_tag, fragment);
                }
                Fragment fragment2 = (Fragment) fragmentContainer.getTag(R.id.visible_removing_fragment_view_tag);
                Fragment.AnimationInfo animationInfo2 = fragment.mAnimationInfo;
                if (animationInfo2 != null) {
                    z = animationInfo2.mIsPop;
                }
                if (fragment2.mAnimationInfo != null) {
                    fragment2.ensureAnimationInfo().mIsPop = z;
                }
            }
        }
    }

    public final void startPendingDeferredFragments() {
        Iterator it = this.mFragmentStore.getActiveFragmentStateManagers().iterator();
        while (it.hasNext()) {
            FragmentStateManager fragmentStateManager = (FragmentStateManager) it.next();
            Fragment fragment = fragmentStateManager.mFragment;
            if (fragment.mDeferStart) {
                if (this.mExecutingActions) {
                    this.mHavePendingDeferredStart = true;
                } else {
                    fragment.mDeferStart = false;
                    fragmentStateManager.moveToExpectedState();
                }
            }
        }
    }

    public final void throwException(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new LogWriter());
        FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks = this.mHost;
        if (fragmentActivity$HostCallbacks != null) {
            try {
                fragmentActivity$HostCallbacks.this$0.dump("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.mParent;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.mParent)));
            sb.append("}");
        } else {
            FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks = this.mHost;
            if (fragmentActivity$HostCallbacks != null) {
                sb.append(fragmentActivity$HostCallbacks.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.mHost)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void updateOnBackPressedCallbackEnabled() {
        int i;
        synchronized (this.mPendingActions) {
            try {
                boolean z = true;
                if (!this.mPendingActions.isEmpty()) {
                    this.mOnBackPressedCallback.setEnabled(true);
                    return;
                }
                FragmentManager$1 fragmentManager$1 = this.mOnBackPressedCallback;
                ArrayList arrayList = this.mBackStack;
                if (arrayList != null) {
                    i = arrayList.size();
                } else {
                    i = 0;
                }
                if (i <= 0 || !isPrimaryNavigation(this.mParent)) {
                    z = false;
                }
                fragmentManager$1.setEnabled(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean popBackStackImmediate(int i, int i2) {
        execPendingActions(false);
        ensureExecReady(true);
        Fragment fragment = this.mPrimaryNav;
        if (fragment != null && i < 0 && fragment.getChildFragmentManager().popBackStackImmediate()) {
            return true;
        }
        boolean popBackStackState = popBackStackState(this.mTmpRecords, this.mTmpIsPop, i, i2);
        if (popBackStackState) {
            this.mExecutingActions = true;
            try {
                removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
            } finally {
                cleanupExec();
            }
        }
        updateOnBackPressedCallbackEnabled();
        doPendingDeferredStart();
        ((HashMap) this.mFragmentStore.mEmojiCharArray).values().removeAll(Collections.singleton(null));
        return popBackStackState;
    }
}
