package androidx.fragment.app;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AndroidRuntimeException;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.menu.CascadingMenuPopup;
import androidx.appcompat.view.menu.StandardMenuPopup;
import androidx.collection.SparseArrayCompat;
import androidx.constraintlayout.core.SolverVariable$Type$EnumUnboxingSharedUtility;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityManagerCompat$Api19Impl;
import androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.emoji2.text.MetadataRepo;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.fragment.app.strictmode.Violation;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleRegistry;
import androidx.loader.app.LoaderManagerImpl$LoaderViewModel;
import androidx.savedstate.Recreator;
import com.google.android.material.textfield.EndCompoundLayout;
import com.portal.wg.lite.R;
import com.portal.wg.lite.crypto.KeyPair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class FragmentStateManager {
    public final KeyPair mDispatcher;
    public final Fragment mFragment;
    public final MetadataRepo mFragmentStore;
    public boolean mMovingToState = false;
    public int mFragmentManagerState = -1;

    public FragmentStateManager(KeyPair keyPair, MetadataRepo metadataRepo, Fragment fragment) {
        this.mDispatcher = keyPair;
        this.mFragmentStore = metadataRepo;
        this.mFragment = fragment;
    }

    public final void activityCreated() {
        Bundle bundle;
        boolean isLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
        Fragment fragment = this.mFragment;
        if (isLoggingEnabled) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + fragment);
        }
        Bundle bundle2 = fragment.mSavedFragmentState;
        if (bundle2 != null) {
            bundle2.getBundle("savedInstanceState");
        }
        fragment.mChildFragmentManager.noteStateNotSaved();
        fragment.mState = 3;
        fragment.mCalled = false;
        fragment.onActivityCreated();
        if (fragment.mCalled) {
            if (FragmentManagerImpl.isLoggingEnabled(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + fragment);
            }
            if (fragment.mView != null) {
                Bundle bundle3 = fragment.mSavedFragmentState;
                if (bundle3 != null) {
                    bundle = bundle3.getBundle("savedInstanceState");
                } else {
                    bundle = null;
                }
                SparseArray<Parcelable> sparseArray = fragment.mSavedViewState;
                if (sparseArray != null) {
                    fragment.mView.restoreHierarchyState(sparseArray);
                    fragment.mSavedViewState = null;
                }
                fragment.mCalled = false;
                fragment.onViewStateRestored(bundle);
                if (fragment.mCalled) {
                    if (fragment.mView != null) {
                        fragment.mViewLifecycleOwner.handleLifecycleEvent(Lifecycle$Event.ON_CREATE);
                    }
                } else {
                    throw new AndroidRuntimeException(Fragment$$ExternalSyntheticOutline0.m("Fragment ", fragment, " did not call through to super.onViewStateRestored()"));
                }
            }
            fragment.mSavedFragmentState = null;
            FragmentManagerImpl fragmentManagerImpl = fragment.mChildFragmentManager;
            fragmentManagerImpl.mStateSaved = false;
            fragmentManagerImpl.mStopped = false;
            fragmentManagerImpl.mNonConfig.mIsStateSaved = false;
            fragmentManagerImpl.dispatchStateChange(4);
            this.mDispatcher.dispatchOnFragmentActivityCreated(false);
            return;
        }
        throw new AndroidRuntimeException(Fragment$$ExternalSyntheticOutline0.m("Fragment ", fragment, " did not call through to super.onActivityCreated()"));
    }

    public final void addViewToContainer() {
        Fragment fragment;
        View view;
        View view2;
        Fragment fragment2;
        Fragment fragment3 = this.mFragment;
        View view3 = fragment3.mContainer;
        while (true) {
            fragment = null;
            if (view3 == null) {
                break;
            }
            Object tag = view3.getTag(R.id.fragment_container_view_tag);
            if (tag instanceof Fragment) {
                fragment2 = (Fragment) tag;
            } else {
                fragment2 = null;
            }
            if (fragment2 != null) {
                fragment = fragment2;
                break;
            }
            Object parent = view3.getParent();
            if (parent instanceof View) {
                view3 = (View) parent;
            } else {
                view3 = null;
            }
        }
        Fragment fragment4 = fragment3.mParentFragment;
        if (fragment != null && !fragment.equals(fragment4)) {
            int i = fragment3.mContainerId;
            FragmentStrictMode.Policy policy = FragmentStrictMode.defaultPolicy;
            FragmentStrictMode.logIfDebuggingEnabled(new Violation(fragment3, "Attempting to nest fragment " + fragment3 + " within the view of parent fragment " + fragment + " via container with ID " + i + " without using parent's childFragmentManager"));
            FragmentStrictMode.getNearestPolicy(fragment3).getClass();
        }
        ArrayList arrayList = (ArrayList) this.mFragmentStore.mMetadataList;
        ViewGroup viewGroup = fragment3.mContainer;
        int i2 = -1;
        if (viewGroup != null) {
            int indexOf = arrayList.indexOf(fragment3);
            int i3 = indexOf - 1;
            while (true) {
                if (i3 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= arrayList.size()) {
                            break;
                        }
                        Fragment fragment5 = (Fragment) arrayList.get(indexOf);
                        if (fragment5.mContainer == viewGroup && (view = fragment5.mView) != null) {
                            i2 = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    Fragment fragment6 = (Fragment) arrayList.get(i3);
                    if (fragment6.mContainer == viewGroup && (view2 = fragment6.mView) != null) {
                        i2 = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i3--;
                }
            }
        }
        fragment3.mContainer.addView(fragment3.mView, i2);
    }

    public final void attach() {
        boolean isLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
        Fragment fragment = this.mFragment;
        if (isLoggingEnabled) {
            Log.d("FragmentManager", "moveto ATTACHED: " + fragment);
        }
        Fragment fragment2 = fragment.mTarget;
        FragmentStateManager fragmentStateManager = null;
        MetadataRepo metadataRepo = this.mFragmentStore;
        if (fragment2 != null) {
            FragmentStateManager fragmentStateManager2 = (FragmentStateManager) ((HashMap) metadataRepo.mEmojiCharArray).get(fragment2.mWho);
            if (fragmentStateManager2 != null) {
                fragment.mTargetWho = fragment.mTarget.mWho;
                fragment.mTarget = null;
                fragmentStateManager = fragmentStateManager2;
            } else {
                throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTarget + " that does not belong to this FragmentManager!");
            }
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (fragmentStateManager = (FragmentStateManager) ((HashMap) metadataRepo.mEmojiCharArray).get(str)) == null) {
                throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTargetWho + " that does not belong to this FragmentManager!");
            }
        }
        if (fragmentStateManager != null) {
            fragmentStateManager.moveToExpectedState();
        }
        FragmentManagerImpl fragmentManagerImpl = fragment.mFragmentManager;
        fragment.mHost = fragmentManagerImpl.mHost;
        fragment.mParentFragment = fragmentManagerImpl.mParent;
        KeyPair keyPair = this.mDispatcher;
        keyPair.dispatchOnFragmentPreAttached(false);
        ArrayList arrayList = fragment.mOnPreAttachedListeners;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Fragment.OnPreAttachedListener) it.next()).onPreAttached();
        }
        arrayList.clear();
        fragment.mChildFragmentManager.attachController(fragment.mHost, fragment.createFragmentContainer(), fragment);
        fragment.mState = 0;
        fragment.mCalled = false;
        fragment.onAttach(fragment.mHost.mContext);
        if (fragment.mCalled) {
            Iterator it2 = fragment.mFragmentManager.mOnAttachListeners.iterator();
            while (it2.hasNext()) {
                ((FragmentOnAttachListener) it2.next()).onAttachFragment$1();
            }
            FragmentManagerImpl fragmentManagerImpl2 = fragment.mChildFragmentManager;
            fragmentManagerImpl2.mStateSaved = false;
            fragmentManagerImpl2.mStopped = false;
            fragmentManagerImpl2.mNonConfig.mIsStateSaved = false;
            fragmentManagerImpl2.dispatchStateChange(0);
            keyPair.dispatchOnFragmentAttached(false);
            return;
        }
        throw new AndroidRuntimeException(Fragment$$ExternalSyntheticOutline0.m("Fragment ", fragment, " did not call through to super.onAttach()"));
    }

    public final int computeExpectedState() {
        int i;
        Object obj;
        int i2;
        Fragment fragment = this.mFragment;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int i3 = this.mFragmentManagerState;
        int ordinal = fragment.mMaxState.ordinal();
        int i4 = 0;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        i3 = Math.min(i3, -1);
                    }
                } else {
                    i3 = Math.min(i3, 5);
                }
            } else {
                i3 = Math.min(i3, 1);
            }
        } else {
            i3 = Math.min(i3, 0);
        }
        if (fragment.mFromLayout) {
            if (fragment.mInLayout) {
                i3 = Math.max(this.mFragmentManagerState, 2);
                View view = fragment.mView;
                if (view != null && view.getParent() == null) {
                    i3 = Math.min(i3, 2);
                }
            } else {
                i3 = this.mFragmentManagerState < 4 ? Math.min(i3, fragment.mState) : Math.min(i3, 1);
            }
        }
        if (!fragment.mAdded) {
            i3 = Math.min(i3, 1);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            DefaultSpecialEffectsController orCreateController = DefaultSpecialEffectsController.getOrCreateController(viewGroup, fragment.getParentFragmentManager());
            SpecialEffectsController$FragmentStateManagerOperation findPendingOperation = orCreateController.findPendingOperation(fragment);
            if (findPendingOperation != null) {
                i = findPendingOperation.lifecycleImpact;
            } else {
                i = 0;
            }
            Iterator it = orCreateController.runningOperations.iterator();
            while (true) {
                if (it.hasNext()) {
                    obj = it.next();
                    SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) obj;
                    if (Intrinsics.areEqual(specialEffectsController$FragmentStateManagerOperation.fragment, fragment) && !specialEffectsController$FragmentStateManagerOperation.isCanceled) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation2 = (SpecialEffectsController$FragmentStateManagerOperation) obj;
            if (specialEffectsController$FragmentStateManagerOperation2 != null) {
                i4 = specialEffectsController$FragmentStateManagerOperation2.lifecycleImpact;
            }
            if (i == 0) {
                i2 = -1;
            } else {
                i2 = SpecialEffectsController$WhenMappings.$EnumSwitchMapping$0[SolverVariable$Type$EnumUnboxingSharedUtility.ordinal(i)];
            }
            if (i2 != -1 && i2 != 1) {
                i4 = i;
            }
        }
        if (i4 == 2) {
            i3 = Math.min(i3, 6);
        } else if (i4 == 3) {
            i3 = Math.max(i3, 3);
        } else if (fragment.mRemoving) {
            if (fragment.isInBackStack()) {
                i3 = Math.min(i3, 1);
            } else {
                i3 = Math.min(i3, -1);
            }
        }
        if (fragment.mDeferStart && fragment.mState < 5) {
            i3 = Math.min(i3, 4);
        }
        if (FragmentManagerImpl.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i3 + " for " + fragment);
        }
        return i3;
    }

    public final void create() {
        Bundle bundle;
        Bundle bundle2;
        boolean isLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
        Fragment fragment = this.mFragment;
        if (isLoggingEnabled) {
            Log.d("FragmentManager", "moveto CREATED: " + fragment);
        }
        Bundle bundle3 = fragment.mSavedFragmentState;
        if (bundle3 != null) {
            bundle = bundle3.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!fragment.mIsCreated) {
            KeyPair keyPair = this.mDispatcher;
            keyPair.dispatchOnFragmentPreCreated(false);
            fragment.mChildFragmentManager.noteStateNotSaved();
            fragment.mState = 1;
            fragment.mCalled = false;
            fragment.mLifecycleRegistry.addObserver(new Recreator(2, fragment));
            fragment.onCreate(bundle);
            fragment.mIsCreated = true;
            if (fragment.mCalled) {
                fragment.mLifecycleRegistry.handleLifecycleEvent(Lifecycle$Event.ON_CREATE);
                keyPair.dispatchOnFragmentCreated(false);
                return;
            }
            throw new AndroidRuntimeException(Fragment$$ExternalSyntheticOutline0.m("Fragment ", fragment, " did not call through to super.onCreate()"));
        }
        fragment.mState = 1;
        Bundle bundle4 = fragment.mSavedFragmentState;
        if (bundle4 != null && (bundle2 = bundle4.getBundle("childFragmentManager")) != null) {
            fragment.mChildFragmentManager.restoreSaveStateInternal(bundle2);
            FragmentManagerImpl fragmentManagerImpl = fragment.mChildFragmentManager;
            fragmentManagerImpl.mStateSaved = false;
            fragmentManagerImpl.mStopped = false;
            fragmentManagerImpl.mNonConfig.mIsStateSaved = false;
            fragmentManagerImpl.dispatchStateChange(1);
        }
    }

    public final void createView() {
        Bundle bundle;
        String str;
        Fragment fragment = this.mFragment;
        if (fragment.mFromLayout) {
            return;
        }
        if (FragmentManagerImpl.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
        }
        Bundle bundle2 = fragment.mSavedFragmentState;
        Bundle bundle3 = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater onGetLayoutInflater = fragment.onGetLayoutInflater(bundle);
        fragment.mLayoutInflater = onGetLayoutInflater;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            int i = fragment.mContainerId;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) fragment.mFragmentManager.mContainer.onFindViewById(i);
                    if (viewGroup == null) {
                        if (!fragment.mRestored) {
                            try {
                                str = fragment.getResources().getResourceName(fragment.mContainerId);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.mContainerId) + " (" + str + ") for fragment " + fragment);
                        }
                    } else if (!(viewGroup instanceof FragmentContainerView)) {
                        FragmentStrictMode.Policy policy = FragmentStrictMode.defaultPolicy;
                        FragmentStrictMode.logIfDebuggingEnabled(new Violation(fragment, "Attempting to add fragment " + fragment + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        FragmentStrictMode.getNearestPolicy(fragment).getClass();
                    }
                } else {
                    throw new IllegalArgumentException(Fragment$$ExternalSyntheticOutline0.m("Cannot create fragment ", fragment, " for a container view with no id"));
                }
            } else {
                viewGroup = null;
            }
        }
        fragment.mContainer = viewGroup;
        fragment.performCreateView(onGetLayoutInflater, viewGroup, bundle);
        if (fragment.mView != null) {
            if (FragmentManagerImpl.isLoggingEnabled(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + fragment);
            }
            int i2 = 0;
            fragment.mView.setSaveFromParentEnabled(false);
            fragment.mView.setTag(R.id.fragment_container_view_tag, fragment);
            if (viewGroup != null) {
                addViewToContainer();
            }
            if (fragment.mHidden) {
                fragment.mView.setVisibility(8);
            }
            View view = fragment.mView;
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            if (ViewCompat.Api19Impl.isAttachedToWindow(view)) {
                ViewCompat.Api20Impl.requestApplyInsets(fragment.mView);
            } else {
                View view2 = fragment.mView;
                view2.addOnAttachStateChangeListener(new AnonymousClass1(i2, view2));
            }
            Bundle bundle4 = fragment.mSavedFragmentState;
            if (bundle4 != null) {
                bundle3 = bundle4.getBundle("savedInstanceState");
            }
            fragment.onViewCreated(fragment.mView, bundle3);
            fragment.mChildFragmentManager.dispatchStateChange(2);
            this.mDispatcher.dispatchOnFragmentViewCreated(false);
            int visibility = fragment.mView.getVisibility();
            fragment.ensureAnimationInfo().mPostOnViewCreatedAlpha = fragment.mView.getAlpha();
            if (fragment.mContainer != null && visibility == 0) {
                View findFocus = fragment.mView.findFocus();
                if (findFocus != null) {
                    fragment.ensureAnimationInfo().mFocusedView = findFocus;
                    if (FragmentManagerImpl.isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + fragment);
                    }
                }
                fragment.mView.setAlpha(0.0f);
            }
        }
        fragment.mState = 2;
    }

    public final void destroy() {
        boolean z;
        boolean z2;
        boolean z3;
        Fragment findActiveFragment;
        boolean isLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
        Fragment fragment = this.mFragment;
        if (isLoggingEnabled) {
            Log.d("FragmentManager", "movefrom CREATED: " + fragment);
        }
        if (fragment.mRemoving && !fragment.isInBackStack()) {
            z = true;
        } else {
            z = false;
        }
        MetadataRepo metadataRepo = this.mFragmentStore;
        if (z) {
            metadataRepo.setSavedState(fragment.mWho, null);
        }
        if (!z) {
            FragmentManagerViewModel fragmentManagerViewModel = (FragmentManagerViewModel) metadataRepo.mTypeface;
            if (fragmentManagerViewModel.mRetainedFragments.containsKey(fragment.mWho) && fragmentManagerViewModel.mStateAutomaticallySaved) {
                z3 = fragmentManagerViewModel.mHasBeenCleared;
            } else {
                z3 = true;
            }
            if (!z3) {
                String str = fragment.mTargetWho;
                if (str != null && (findActiveFragment = metadataRepo.findActiveFragment(str)) != null && findActiveFragment.mRetainInstance) {
                    fragment.mTarget = findActiveFragment;
                }
                fragment.mState = 0;
                return;
            }
        }
        FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks = fragment.mHost;
        if (fragmentActivity$HostCallbacks != null) {
            z2 = ((FragmentManagerViewModel) metadataRepo.mTypeface).mHasBeenCleared;
        } else {
            AppCompatActivity appCompatActivity = fragmentActivity$HostCallbacks.mContext;
            if (appCompatActivity != null) {
                z2 = !appCompatActivity.isChangingConfigurations();
            } else {
                z2 = true;
            }
        }
        if (z || z2) {
            ((FragmentManagerViewModel) metadataRepo.mTypeface).clearNonConfigState(fragment, false);
        }
        fragment.mChildFragmentManager.dispatchDestroy();
        fragment.mLifecycleRegistry.handleLifecycleEvent(Lifecycle$Event.ON_DESTROY);
        fragment.mState = 0;
        fragment.mIsCreated = false;
        fragment.mCalled = true;
        this.mDispatcher.dispatchOnFragmentDestroyed(false);
        Iterator it = metadataRepo.getActiveFragmentStateManagers().iterator();
        while (it.hasNext()) {
            FragmentStateManager fragmentStateManager = (FragmentStateManager) it.next();
            if (fragmentStateManager != null) {
                Fragment fragment2 = fragmentStateManager.mFragment;
                if (fragment.mWho.equals(fragment2.mTargetWho)) {
                    fragment2.mTarget = fragment;
                    fragment2.mTargetWho = null;
                }
            }
        }
        String str2 = fragment.mTargetWho;
        if (str2 != null) {
            fragment.mTarget = metadataRepo.findActiveFragment(str2);
        }
        metadataRepo.makeInactive(this);
    }

    public final void destroyFragmentView() {
        View view;
        boolean isLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
        Fragment fragment = this.mFragment;
        if (isLoggingEnabled) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + fragment);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        fragment.mChildFragmentManager.dispatchStateChange(1);
        if (fragment.mView != null) {
            FragmentViewLifecycleOwner fragmentViewLifecycleOwner = fragment.mViewLifecycleOwner;
            fragmentViewLifecycleOwner.initialize();
            if (fragmentViewLifecycleOwner.mLifecycleRegistry.state.compareTo(Lifecycle$State.CREATED) >= 0) {
                fragment.mViewLifecycleOwner.handleLifecycleEvent(Lifecycle$Event.ON_DESTROY);
            }
        }
        fragment.mState = 1;
        fragment.mCalled = false;
        fragment.onDestroyView();
        if (fragment.mCalled) {
            SparseArrayCompat sparseArrayCompat = ((LoaderManagerImpl$LoaderViewModel) new MenuHostHelper(fragment.getViewModelStore(), LoaderManagerImpl$LoaderViewModel.FACTORY).get(LoaderManagerImpl$LoaderViewModel.class)).mLoaders;
            if (sparseArrayCompat.size <= 0) {
                fragment.mPerformedCreateView = false;
                this.mDispatcher.dispatchOnFragmentViewDestroyed(false);
                fragment.mContainer = null;
                fragment.mView = null;
                fragment.mViewLifecycleOwner = null;
                fragment.mViewLifecycleOwnerLiveData.setValue(null);
                fragment.mInLayout = false;
                return;
            }
            sparseArrayCompat.values[0].getClass();
            throw new ClassCastException();
        }
        throw new AndroidRuntimeException(Fragment$$ExternalSyntheticOutline0.m("Fragment ", fragment, " did not call through to super.onDestroyView()"));
    }

    public final void detach() {
        boolean z;
        boolean isLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
        Fragment fragment = this.mFragment;
        if (isLoggingEnabled) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + fragment);
        }
        fragment.mState = -1;
        fragment.mCalled = false;
        fragment.onDetach();
        fragment.mLayoutInflater = null;
        if (fragment.mCalled) {
            FragmentManagerImpl fragmentManagerImpl = fragment.mChildFragmentManager;
            if (!fragmentManagerImpl.mDestroyed) {
                fragmentManagerImpl.dispatchDestroy();
                fragment.mChildFragmentManager = new FragmentManagerImpl();
            }
            this.mDispatcher.dispatchOnFragmentDetached(false);
            fragment.mState = -1;
            fragment.mHost = null;
            fragment.mParentFragment = null;
            fragment.mFragmentManager = null;
            if (!fragment.mRemoving || fragment.isInBackStack()) {
                FragmentManagerViewModel fragmentManagerViewModel = (FragmentManagerViewModel) this.mFragmentStore.mTypeface;
                if (fragmentManagerViewModel.mRetainedFragments.containsKey(fragment.mWho) && fragmentManagerViewModel.mStateAutomaticallySaved) {
                    z = fragmentManagerViewModel.mHasBeenCleared;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (FragmentManagerImpl.isLoggingEnabled(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + fragment);
            }
            fragment.initState();
            return;
        }
        throw new AndroidRuntimeException(Fragment$$ExternalSyntheticOutline0.m("Fragment ", fragment, " did not call through to super.onDetach()"));
    }

    public final void ensureInflatedView() {
        Bundle bundle;
        Fragment fragment = this.mFragment;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManagerImpl.isLoggingEnabled(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
            }
            Bundle bundle2 = fragment.mSavedFragmentState;
            Bundle bundle3 = null;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            LayoutInflater onGetLayoutInflater = fragment.onGetLayoutInflater(bundle);
            fragment.mLayoutInflater = onGetLayoutInflater;
            fragment.performCreateView(onGetLayoutInflater, null, bundle);
            View view = fragment.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                fragment.mView.setTag(R.id.fragment_container_view_tag, fragment);
                if (fragment.mHidden) {
                    fragment.mView.setVisibility(8);
                }
                Bundle bundle4 = fragment.mSavedFragmentState;
                if (bundle4 != null) {
                    bundle3 = bundle4.getBundle("savedInstanceState");
                }
                fragment.onViewCreated(fragment.mView, bundle3);
                fragment.mChildFragmentManager.dispatchStateChange(2);
                this.mDispatcher.dispatchOnFragmentViewCreated(false);
                fragment.mState = 2;
            }
        }
    }

    public final void moveToExpectedState() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        MetadataRepo metadataRepo = this.mFragmentStore;
        boolean z = this.mMovingToState;
        Fragment fragment = this.mFragment;
        if (z) {
            if (FragmentManagerImpl.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + fragment);
                return;
            }
            return;
        }
        try {
            this.mMovingToState = true;
            boolean z2 = false;
            while (true) {
                int computeExpectedState = computeExpectedState();
                int i = fragment.mState;
                int i2 = 3;
                if (computeExpectedState != i) {
                    if (computeExpectedState > i) {
                        switch (i + 1) {
                            case 0:
                                attach();
                                break;
                            case 1:
                                create();
                                break;
                            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                                ensureInflatedView();
                                createView();
                                break;
                            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                                activityCreated();
                                break;
                            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                                if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                    DefaultSpecialEffectsController orCreateController = DefaultSpecialEffectsController.getOrCreateController(viewGroup3, fragment.getParentFragmentManager());
                                    int visibility = fragment.mView.getVisibility();
                                    if (visibility != 0) {
                                        if (visibility != 4) {
                                            if (visibility != 8) {
                                                throw new IllegalArgumentException("Unknown visibility " + visibility);
                                            }
                                        } else {
                                            i2 = 4;
                                        }
                                    } else {
                                        i2 = 2;
                                    }
                                    Fragment$$ExternalSyntheticOutline0.m0m("finalState", i2);
                                    if (FragmentManagerImpl.isLoggingEnabled(2)) {
                                        Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + fragment);
                                    }
                                    orCreateController.enqueue(i2, 2, this);
                                }
                                fragment.mState = 4;
                                break;
                            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                                start();
                                break;
                            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                                fragment.mState = 6;
                                break;
                            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                                resume();
                                break;
                        }
                    } else {
                        switch (i - 1) {
                            case -1:
                                detach();
                                break;
                            case 0:
                                destroy();
                                break;
                            case 1:
                                destroyFragmentView();
                                fragment.mState = 1;
                                break;
                            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                                fragment.mInLayout = false;
                                fragment.mState = 2;
                                break;
                            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                                if (FragmentManagerImpl.isLoggingEnabled(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + fragment);
                                }
                                if (fragment.mView != null && fragment.mSavedViewState == null) {
                                    saveViewState();
                                }
                                if (fragment.mView != null && (viewGroup2 = fragment.mContainer) != null) {
                                    DefaultSpecialEffectsController orCreateController2 = DefaultSpecialEffectsController.getOrCreateController(viewGroup2, fragment.getParentFragmentManager());
                                    if (FragmentManagerImpl.isLoggingEnabled(2)) {
                                        Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + fragment);
                                    }
                                    orCreateController2.enqueue(1, 3, this);
                                }
                                fragment.mState = 3;
                                break;
                            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                                stop();
                                break;
                            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                                fragment.mState = 5;
                                break;
                            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                                pause();
                                break;
                        }
                    }
                    z2 = true;
                } else {
                    if (!z2 && i == -1 && fragment.mRemoving && !fragment.isInBackStack()) {
                        if (FragmentManagerImpl.isLoggingEnabled(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + fragment);
                        }
                        ((FragmentManagerViewModel) metadataRepo.mTypeface).clearNonConfigState(fragment, true);
                        metadataRepo.makeInactive(this);
                        if (FragmentManagerImpl.isLoggingEnabled(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + fragment);
                        }
                        fragment.initState();
                    }
                    if (fragment.mHiddenChanged) {
                        if (fragment.mView != null && (viewGroup = fragment.mContainer) != null) {
                            DefaultSpecialEffectsController orCreateController3 = DefaultSpecialEffectsController.getOrCreateController(viewGroup, fragment.getParentFragmentManager());
                            if (fragment.mHidden) {
                                if (FragmentManagerImpl.isLoggingEnabled(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + fragment);
                                }
                                orCreateController3.enqueue(3, 1, this);
                            } else {
                                if (FragmentManagerImpl.isLoggingEnabled(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + fragment);
                                }
                                orCreateController3.enqueue(2, 1, this);
                            }
                        }
                        FragmentManagerImpl fragmentManagerImpl = fragment.mFragmentManager;
                        if (fragmentManagerImpl != null && fragment.mAdded && FragmentManagerImpl.isMenuAvailable(fragment)) {
                            fragmentManagerImpl.mNeedMenuInvalidate = true;
                        }
                        fragment.mHiddenChanged = false;
                        fragment.mChildFragmentManager.dispatchOnHiddenChanged();
                    }
                    this.mMovingToState = false;
                    return;
                }
            }
        } catch (Throwable th) {
            this.mMovingToState = false;
            throw th;
        }
    }

    public final void pause() {
        boolean isLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
        Fragment fragment = this.mFragment;
        if (isLoggingEnabled) {
            Log.d("FragmentManager", "movefrom RESUMED: " + fragment);
        }
        fragment.mChildFragmentManager.dispatchStateChange(5);
        if (fragment.mView != null) {
            fragment.mViewLifecycleOwner.handleLifecycleEvent(Lifecycle$Event.ON_PAUSE);
        }
        fragment.mLifecycleRegistry.handleLifecycleEvent(Lifecycle$Event.ON_PAUSE);
        fragment.mState = 6;
        fragment.mCalled = false;
        fragment.onPause();
        if (fragment.mCalled) {
            this.mDispatcher.dispatchOnFragmentPaused(false);
            return;
        }
        throw new AndroidRuntimeException(Fragment$$ExternalSyntheticOutline0.m("Fragment ", fragment, " did not call through to super.onPause()"));
    }

    public final void restoreState(ClassLoader classLoader) {
        Fragment fragment = this.mFragment;
        Bundle bundle = fragment.mSavedFragmentState;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (fragment.mSavedFragmentState.getBundle("savedInstanceState") == null) {
                fragment.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
            }
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
            fragment.mSavedViewRegistryState = fragment.mSavedFragmentState.getBundle("viewRegistryState");
            FragmentState fragmentState = (FragmentState) fragment.mSavedFragmentState.getParcelable("state");
            if (fragmentState != null) {
                fragment.mTargetWho = fragmentState.mTargetWho;
                fragment.mTargetRequestCode = fragmentState.mTargetRequestCode;
                fragment.mUserVisibleHint = fragmentState.mUserVisibleHint;
            }
            if (!fragment.mUserVisibleHint) {
                fragment.mDeferStart = true;
            }
        }
    }

    public final void resume() {
        View view;
        String str;
        boolean isLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
        Fragment fragment = this.mFragment;
        if (isLoggingEnabled) {
            Log.d("FragmentManager", "moveto RESUMED: " + fragment);
        }
        Fragment.AnimationInfo animationInfo = fragment.mAnimationInfo;
        if (animationInfo == null) {
            view = null;
        } else {
            view = animationInfo.mFocusedView;
        }
        if (view != null) {
            if (view != fragment.mView) {
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent != fragment.mView) {
                    }
                }
            }
            boolean requestFocus = view.requestFocus();
            if (FragmentManagerImpl.isLoggingEnabled(2)) {
                StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                sb.append(view);
                sb.append(" ");
                if (requestFocus) {
                    str = "succeeded";
                } else {
                    str = "failed";
                }
                sb.append(str);
                sb.append(" on Fragment ");
                sb.append(fragment);
                sb.append(" resulting in focused view ");
                sb.append(fragment.mView.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        fragment.ensureAnimationInfo().mFocusedView = null;
        fragment.mChildFragmentManager.noteStateNotSaved();
        fragment.mChildFragmentManager.execPendingActions(true);
        fragment.mState = 7;
        fragment.mCalled = false;
        fragment.onResume();
        if (fragment.mCalled) {
            LifecycleRegistry lifecycleRegistry = fragment.mLifecycleRegistry;
            Lifecycle$Event lifecycle$Event = Lifecycle$Event.ON_RESUME;
            lifecycleRegistry.handleLifecycleEvent(lifecycle$Event);
            if (fragment.mView != null) {
                fragment.mViewLifecycleOwner.mLifecycleRegistry.handleLifecycleEvent(lifecycle$Event);
            }
            FragmentManagerImpl fragmentManagerImpl = fragment.mChildFragmentManager;
            fragmentManagerImpl.mStateSaved = false;
            fragmentManagerImpl.mStopped = false;
            fragmentManagerImpl.mNonConfig.mIsStateSaved = false;
            fragmentManagerImpl.dispatchStateChange(7);
            this.mDispatcher.dispatchOnFragmentResumed(false);
            this.mFragmentStore.setSavedState(fragment.mWho, null);
            fragment.mSavedFragmentState = null;
            fragment.mSavedViewState = null;
            fragment.mSavedViewRegistryState = null;
            return;
        }
        throw new AndroidRuntimeException(Fragment$$ExternalSyntheticOutline0.m("Fragment ", fragment, " did not call through to super.onResume()"));
    }

    public final void saveViewState() {
        Fragment fragment = this.mFragment;
        if (fragment.mView != null) {
            if (FragmentManagerImpl.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "Saving view state for fragment " + fragment + " with view " + fragment.mView);
            }
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            fragment.mView.saveHierarchyState(sparseArray);
            if (sparseArray.size() > 0) {
                fragment.mSavedViewState = sparseArray;
            }
            Bundle bundle = new Bundle();
            fragment.mViewLifecycleOwner.mSavedStateRegistryController.performSave(bundle);
            if (!bundle.isEmpty()) {
                fragment.mSavedViewRegistryState = bundle;
            }
        }
    }

    public final void start() {
        boolean isLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
        Fragment fragment = this.mFragment;
        if (isLoggingEnabled) {
            Log.d("FragmentManager", "moveto STARTED: " + fragment);
        }
        fragment.mChildFragmentManager.noteStateNotSaved();
        fragment.mChildFragmentManager.execPendingActions(true);
        fragment.mState = 5;
        fragment.mCalled = false;
        fragment.onStart();
        if (fragment.mCalled) {
            LifecycleRegistry lifecycleRegistry = fragment.mLifecycleRegistry;
            Lifecycle$Event lifecycle$Event = Lifecycle$Event.ON_START;
            lifecycleRegistry.handleLifecycleEvent(lifecycle$Event);
            if (fragment.mView != null) {
                fragment.mViewLifecycleOwner.mLifecycleRegistry.handleLifecycleEvent(lifecycle$Event);
            }
            FragmentManagerImpl fragmentManagerImpl = fragment.mChildFragmentManager;
            fragmentManagerImpl.mStateSaved = false;
            fragmentManagerImpl.mStopped = false;
            fragmentManagerImpl.mNonConfig.mIsStateSaved = false;
            fragmentManagerImpl.dispatchStateChange(5);
            this.mDispatcher.dispatchOnFragmentStarted(false);
            return;
        }
        throw new AndroidRuntimeException(Fragment$$ExternalSyntheticOutline0.m("Fragment ", fragment, " did not call through to super.onStart()"));
    }

    public final void stop() {
        boolean isLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
        Fragment fragment = this.mFragment;
        if (isLoggingEnabled) {
            Log.d("FragmentManager", "movefrom STARTED: " + fragment);
        }
        FragmentManagerImpl fragmentManagerImpl = fragment.mChildFragmentManager;
        fragmentManagerImpl.mStopped = true;
        fragmentManagerImpl.mNonConfig.mIsStateSaved = true;
        fragmentManagerImpl.dispatchStateChange(4);
        if (fragment.mView != null) {
            fragment.mViewLifecycleOwner.handleLifecycleEvent(Lifecycle$Event.ON_STOP);
        }
        fragment.mLifecycleRegistry.handleLifecycleEvent(Lifecycle$Event.ON_STOP);
        fragment.mState = 4;
        fragment.mCalled = false;
        fragment.onStop();
        if (fragment.mCalled) {
            this.mDispatcher.dispatchOnFragmentStopped(false);
            return;
        }
        throw new AndroidRuntimeException(Fragment$$ExternalSyntheticOutline0.m("Fragment ", fragment, " did not call through to super.onStop()"));
    }

    public FragmentStateManager(KeyPair keyPair, MetadataRepo metadataRepo, ClassLoader classLoader, FragmentManager$3 fragmentManager$3, Bundle bundle) {
        this.mDispatcher = keyPair;
        this.mFragmentStore = metadataRepo;
        FragmentState fragmentState = (FragmentState) bundle.getParcelable("state");
        Fragment instantiate = fragmentManager$3.instantiate(fragmentState.mClassName);
        instantiate.mWho = fragmentState.mWho;
        instantiate.mFromLayout = fragmentState.mFromLayout;
        instantiate.mRestored = true;
        instantiate.mFragmentId = fragmentState.mFragmentId;
        instantiate.mContainerId = fragmentState.mContainerId;
        instantiate.mTag = fragmentState.mTag;
        instantiate.mRetainInstance = fragmentState.mRetainInstance;
        instantiate.mRemoving = fragmentState.mRemoving;
        instantiate.mDetached = fragmentState.mDetached;
        instantiate.mHidden = fragmentState.mHidden;
        instantiate.mMaxState = Lifecycle$State.values()[fragmentState.mMaxLifecycleState];
        instantiate.mTargetWho = fragmentState.mTargetWho;
        instantiate.mTargetRequestCode = fragmentState.mTargetRequestCode;
        instantiate.mUserVisibleHint = fragmentState.mUserVisibleHint;
        this.mFragment = instantiate;
        instantiate.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        instantiate.setArguments(bundle2);
        if (FragmentManagerImpl.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + instantiate);
        }
    }

    public FragmentStateManager(KeyPair keyPair, MetadataRepo metadataRepo, Fragment fragment, Bundle bundle) {
        this.mDispatcher = keyPair;
        this.mFragmentStore = metadataRepo;
        this.mFragment = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle("arguments");
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.fragment.app.FragmentStateManager$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object val$fragmentView;

        public /* synthetic */ AnonymousClass1(int i, Object obj) {
            this.$r8$classId = i;
            this.val$fragmentView = obj;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            int i = this.$r8$classId;
            Object obj = this.val$fragmentView;
            switch (i) {
                case 0:
                    View view2 = (View) obj;
                    view2.removeOnAttachStateChangeListener(this);
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    ViewCompat.Api20Impl.requestApplyInsets(view2);
                    return;
                case 1:
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    return;
                default:
                    EndCompoundLayout endCompoundLayout = (EndCompoundLayout) obj;
                    AccessibilityManager accessibilityManager = endCompoundLayout.accessibilityManager;
                    if (endCompoundLayout.touchExplorationStateChangeListener != null && accessibilityManager != null) {
                        WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                        if (ViewCompat.Api19Impl.isAttachedToWindow(endCompoundLayout)) {
                            AccessibilityManagerCompat$Api19Impl.addTouchExplorationStateChangeListenerWrapper(accessibilityManager, endCompoundLayout.touchExplorationStateChangeListener);
                            return;
                        }
                        return;
                    }
                    return;
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            AccessibilityManager accessibilityManager;
            switch (this.$r8$classId) {
                case 0:
                    return;
                case 1:
                    CascadingMenuPopup cascadingMenuPopup = (CascadingMenuPopup) this.val$fragmentView;
                    ViewTreeObserver viewTreeObserver = cascadingMenuPopup.mTreeObserver;
                    if (viewTreeObserver != null) {
                        if (!viewTreeObserver.isAlive()) {
                            cascadingMenuPopup.mTreeObserver = view.getViewTreeObserver();
                        }
                        cascadingMenuPopup.mTreeObserver.removeGlobalOnLayoutListener(cascadingMenuPopup.mGlobalLayoutListener);
                    }
                    view.removeOnAttachStateChangeListener(this);
                    return;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    StandardMenuPopup standardMenuPopup = (StandardMenuPopup) this.val$fragmentView;
                    ViewTreeObserver viewTreeObserver2 = standardMenuPopup.mTreeObserver;
                    if (viewTreeObserver2 != null) {
                        if (!viewTreeObserver2.isAlive()) {
                            standardMenuPopup.mTreeObserver = view.getViewTreeObserver();
                        }
                        standardMenuPopup.mTreeObserver.removeGlobalOnLayoutListener(standardMenuPopup.mGlobalLayoutListener);
                    }
                    view.removeOnAttachStateChangeListener(this);
                    return;
                default:
                    EndCompoundLayout endCompoundLayout = (EndCompoundLayout) this.val$fragmentView;
                    AccessibilityManagerCompat$TouchExplorationStateChangeListener accessibilityManagerCompat$TouchExplorationStateChangeListener = endCompoundLayout.touchExplorationStateChangeListener;
                    if (accessibilityManagerCompat$TouchExplorationStateChangeListener != null && (accessibilityManager = endCompoundLayout.accessibilityManager) != null) {
                        AccessibilityManagerCompat$Api19Impl.removeTouchExplorationStateChangeListenerWrapper(accessibilityManager, accessibilityManagerCompat$TouchExplorationStateChangeListener);
                        return;
                    }
                    return;
            }
        }

        private final void onViewAttachedToWindow$androidx$appcompat$view$menu$CascadingMenuPopup$2(View view) {
        }

        private final void onViewAttachedToWindow$androidx$appcompat$view$menu$StandardMenuPopup$2(View view) {
        }

        private final void onViewDetachedFromWindow$androidx$fragment$app$FragmentStateManager$1(View view) {
        }
    }
}
