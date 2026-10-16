package androidx.lifecycle;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.ActionMenuPresenter;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.DropDownListView;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.biometric.FingerprintDialogFragment;
import androidx.core.view.ViewCompat;
import androidx.core.widget.AutoScrollHelper$ClampedScroller;
import androidx.core.widget.ListViewAutoScrollHelper;
import androidx.core.widget.ListViewCompat$Api19Impl;
import androidx.customview.widget.ViewDragHelper;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.WeakListener;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.preference.EditTextPreferenceDialogFragmentCompat;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceGroupAdapter;
import androidx.recyclerview.widget.FastScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import com.portal.wg.lite.R;
import java.lang.ref.Reference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class LiveData$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    public /* synthetic */ LiveData$1(int i, Object obj) {
        this.$r8$classId = i;
        this.this$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        ActionMenuPresenter actionMenuPresenter;
        switch (this.$r8$classId) {
            case 0:
                synchronized (((MutableLiveData) this.this$0).mDataLock) {
                    obj = ((MutableLiveData) this.this$0).mPendingData;
                    ((MutableLiveData) this.this$0).mPendingData = MutableLiveData.NOT_SET;
                }
                ((MutableLiveData) this.this$0).setValue(obj);
                return;
            case 1:
                try {
                    ComponentActivity.access$001((ComponentActivity) this.this$0);
                    return;
                } catch (IllegalStateException e) {
                    if (TextUtils.equals(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        return;
                    } else {
                        throw e;
                    }
                } catch (NullPointerException e2) {
                    if (!TextUtils.equals(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e2;
                    }
                    return;
                }
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                DropDownListView dropDownListView = (DropDownListView) this.this$0;
                dropDownListView.mResolveHoverRunnable = null;
                dropDownListView.drawableStateChanged();
                return;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                SearchView.SearchAutoComplete searchAutoComplete = (SearchView.SearchAutoComplete) this.this$0;
                if (searchAutoComplete.mHasPendingShowSoftInputRequest) {
                    ((InputMethodManager) searchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchAutoComplete, 0);
                    searchAutoComplete.mHasPendingShowSoftInputRequest = false;
                    return;
                }
                return;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                ActionMenuView actionMenuView = ((Toolbar) this.this$0).mMenuView;
                if (actionMenuView != null && (actionMenuPresenter = actionMenuView.mPresenter) != null) {
                    actionMenuPresenter.showOverflowMenu();
                    return;
                }
                return;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                FingerprintDialogFragment fingerprintDialogFragment = (FingerprintDialogFragment) this.this$0;
                Context context = fingerprintDialogFragment.getContext();
                if (context == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                } else {
                    fingerprintDialogFragment.mViewModel.setFingerprintDialogState(1);
                    fingerprintDialogFragment.mViewModel.setFingerprintDialogHelpMessage(context.getString(R.string.fingerprint_dialog_touch_sensor));
                    return;
                }
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                ListViewAutoScrollHelper listViewAutoScrollHelper = (ListViewAutoScrollHelper) this.this$0;
                DropDownListView dropDownListView2 = listViewAutoScrollHelper.mTarget$1;
                AutoScrollHelper$ClampedScroller autoScrollHelper$ClampedScroller = listViewAutoScrollHelper.mScroller;
                if (listViewAutoScrollHelper.mAnimating) {
                    if (listViewAutoScrollHelper.mNeedsReset) {
                        listViewAutoScrollHelper.mNeedsReset = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        autoScrollHelper$ClampedScroller.mStartTime = currentAnimationTimeMillis;
                        autoScrollHelper$ClampedScroller.mStopTime = -1L;
                        autoScrollHelper$ClampedScroller.mDeltaTime = currentAnimationTimeMillis;
                        autoScrollHelper$ClampedScroller.mStopValue = 0.5f;
                    }
                    if ((autoScrollHelper$ClampedScroller.mStopTime > 0 && AnimationUtils.currentAnimationTimeMillis() > autoScrollHelper$ClampedScroller.mStopTime + autoScrollHelper$ClampedScroller.mEffectiveRampDown) || !listViewAutoScrollHelper.shouldAnimate()) {
                        listViewAutoScrollHelper.mAnimating = false;
                        return;
                    }
                    if (listViewAutoScrollHelper.mNeedsCancel) {
                        listViewAutoScrollHelper.mNeedsCancel = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        dropDownListView2.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (autoScrollHelper$ClampedScroller.mDeltaTime != 0) {
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        float valueAt = autoScrollHelper$ClampedScroller.getValueAt(currentAnimationTimeMillis2);
                        long j = currentAnimationTimeMillis2 - autoScrollHelper$ClampedScroller.mDeltaTime;
                        autoScrollHelper$ClampedScroller.mDeltaTime = currentAnimationTimeMillis2;
                        ListViewCompat$Api19Impl.scrollListBy(listViewAutoScrollHelper.mTarget, (int) (((float) j) * ((valueAt * 4.0f) + ((-4.0f) * valueAt * valueAt)) * autoScrollHelper$ClampedScroller.mTargetVelocityY));
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        ViewCompat.Api16Impl.postOnAnimation(dropDownListView2, this);
                        return;
                    }
                    throw new RuntimeException("Cannot compute scroll delta before calling start()");
                }
                return;
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                ((ViewDragHelper) this.this$0).setDragState(0);
                return;
            case 8:
                synchronized (this) {
                    ((ViewDataBinding) this.this$0).mPendingRebind = false;
                }
                while (true) {
                    Reference poll = ViewDataBinding.sReferenceQueue.poll();
                    if (poll != null) {
                        if (poll instanceof WeakListener) {
                            ((WeakListener) poll).unregister();
                        }
                    } else {
                        if (!((ViewDataBinding) this.this$0).mRoot.isAttachedToWindow()) {
                            View view = ((ViewDataBinding) this.this$0).mRoot;
                            ViewDataBinding.AnonymousClass6 anonymousClass6 = ViewDataBinding.ROOT_REATTACHED_LISTENER;
                            view.removeOnAttachStateChangeListener(anonymousClass6);
                            ((ViewDataBinding) this.this$0).mRoot.addOnAttachStateChangeListener(anonymousClass6);
                            return;
                        }
                        ((ViewDataBinding) this.this$0).executePendingBindings();
                        return;
                    }
                }
            case 9:
                DialogFragment dialogFragment = (DialogFragment) this.this$0;
                dialogFragment.mOnDismissListener.onDismiss(dialogFragment.mDialog);
                return;
            case 10:
                Fragment fragment = (Fragment) this.this$0;
                if (fragment.mAnimationInfo != null) {
                    fragment.ensureAnimationInfo().getClass();
                    return;
                }
                return;
            case 11:
                ((FragmentManagerImpl) this.this$0).execPendingActions(true);
                return;
            case 12:
                ((EditTextPreferenceDialogFragmentCompat) this.this$0).scheduleShowSoftInputInner();
                return;
            case 13:
                RecyclerView recyclerView = ((PreferenceFragmentCompat) this.this$0).mList;
                recyclerView.focusableViewAvailable(recyclerView);
                return;
            case 14:
                synchronized (this) {
                    ((PreferenceGroup) this.this$0).mIdRecycleCache.clear();
                }
                return;
            case 15:
                ((PreferenceGroupAdapter) this.this$0).updatePreferences();
                return;
            case 16:
                FastScroller fastScroller = (FastScroller) this.this$0;
                ValueAnimator valueAnimator = fastScroller.mShowHideAnimator;
                int i = fastScroller.mAnimationState;
                if (i != 1) {
                    if (i != 2) {
                        return;
                    }
                } else {
                    valueAnimator.cancel();
                }
                fastScroller.mAnimationState = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                return;
            case 17:
                ((StaggeredGridLayoutManager) this.this$0).checkForGaps();
                return;
            case 18:
                SideSheetBehavior.StateSettlingTracker stateSettlingTracker = (SideSheetBehavior.StateSettlingTracker) this.this$0;
                stateSettlingTracker.isContinueSettlingRunnablePosted = false;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) stateSettlingTracker.this$0;
                ViewDragHelper viewDragHelper = bottomSheetBehavior.viewDragHelper;
                if (viewDragHelper != null && viewDragHelper.continueSettling()) {
                    stateSettlingTracker.continueSettlingToState(stateSettlingTracker.targetState);
                    return;
                } else {
                    if (bottomSheetBehavior.state == 2) {
                        bottomSheetBehavior.setStateInternal(stateSettlingTracker.targetState);
                        return;
                    }
                    return;
                }
            default:
                CheckableImageButton checkableImageButton = ((TextInputLayout) this.this$0).endLayout.endIconView;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                return;
        }
    }
}
