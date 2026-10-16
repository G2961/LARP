package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.core.SolverVariable$Type$EnumUnboxingSharedUtility;
import androidx.core.os.CancellationSignal;
import androidx.core.view.inputmethod.InputConnectionCompat$$ExternalSyntheticLambda0;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class SpecialEffectsController$FragmentStateManagerOperation {
    public final ArrayList completionListeners;
    public int finalState;
    public final Fragment fragment;
    public final FragmentStateManager fragmentStateManager;
    public boolean isCanceled;
    public boolean isComplete;
    public int lifecycleImpact;
    public final LinkedHashSet specialEffectsSignals;

    public SpecialEffectsController$FragmentStateManagerOperation(int i, int i2, FragmentStateManager fragmentStateManager, CancellationSignal cancellationSignal) {
        Fragment$$ExternalSyntheticOutline0.m0m("finalState", i);
        Fragment$$ExternalSyntheticOutline0.m0m("lifecycleImpact", i2);
        Fragment fragment = fragmentStateManager.mFragment;
        Intrinsics.checkNotNullExpressionValue(fragment, "fragmentStateManager.fragment");
        Fragment$$ExternalSyntheticOutline0.m0m("finalState", i);
        Fragment$$ExternalSyntheticOutline0.m0m("lifecycleImpact", i2);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.finalState = i;
        this.lifecycleImpact = i2;
        this.fragment = fragment;
        this.completionListeners = new ArrayList();
        this.specialEffectsSignals = new LinkedHashSet();
        cancellationSignal.setOnCancelListener(new InputConnectionCompat$$ExternalSyntheticLambda0(1, this));
        this.fragmentStateManager = fragmentStateManager;
    }

    public final void cancel() {
        if (!this.isCanceled) {
            this.isCanceled = true;
            LinkedHashSet linkedHashSet = this.specialEffectsSignals;
            if (linkedHashSet.isEmpty()) {
                complete();
                return;
            }
            Iterator it = new LinkedHashSet(linkedHashSet).iterator();
            while (it.hasNext()) {
                ((CancellationSignal) it.next()).cancel();
            }
        }
    }

    public final void complete() {
        if (!this.isComplete) {
            if (FragmentManagerImpl.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.isComplete = true;
            Iterator it = this.completionListeners.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.fragmentStateManager.moveToExpectedState();
    }

    public final void mergeWith(int i, int i2) {
        Fragment$$ExternalSyntheticOutline0.m0m("finalState", i);
        Fragment$$ExternalSyntheticOutline0.m0m("lifecycleImpact", i2);
        int ordinal = SolverVariable$Type$EnumUnboxingSharedUtility.ordinal(i2);
        Fragment fragment = this.fragment;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    if (FragmentManagerImpl.isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + Fragment$$ExternalSyntheticOutline0.stringValueOf$2(this.finalState) + " -> REMOVED. mLifecycleImpact  = " + Fragment$$ExternalSyntheticOutline0.stringValueOf$1(this.lifecycleImpact) + " to REMOVING.");
                    }
                    this.finalState = 1;
                    this.lifecycleImpact = 3;
                    return;
                }
                return;
            }
            if (this.finalState == 1) {
                if (FragmentManagerImpl.isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + Fragment$$ExternalSyntheticOutline0.stringValueOf$1(this.lifecycleImpact) + " to ADDING.");
                }
                this.finalState = 2;
                this.lifecycleImpact = 2;
                return;
            }
            return;
        }
        if (this.finalState != 1) {
            if (FragmentManagerImpl.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + Fragment$$ExternalSyntheticOutline0.stringValueOf$2(this.finalState) + " -> " + Fragment$$ExternalSyntheticOutline0.stringValueOf$2(i) + '.');
            }
            this.finalState = i;
        }
    }

    public final void onStart() {
        float f;
        int i = this.lifecycleImpact;
        FragmentStateManager fragmentStateManager = this.fragmentStateManager;
        if (i == 2) {
            Fragment fragment = fragmentStateManager.mFragment;
            Intrinsics.checkNotNullExpressionValue(fragment, "fragmentStateManager.fragment");
            View findFocus = fragment.mView.findFocus();
            if (findFocus != null) {
                fragment.ensureAnimationInfo().mFocusedView = findFocus;
                if (FragmentManagerImpl.isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + fragment);
                }
            }
            View requireView = this.fragment.requireView();
            if (requireView.getParent() == null) {
                fragmentStateManager.addViewToContainer();
                requireView.setAlpha(0.0f);
            }
            if (requireView.getAlpha() == 0.0f && requireView.getVisibility() == 0) {
                requireView.setVisibility(4);
            }
            Fragment.AnimationInfo animationInfo = fragment.mAnimationInfo;
            if (animationInfo == null) {
                f = 1.0f;
            } else {
                f = animationInfo.mPostOnViewCreatedAlpha;
            }
            requireView.setAlpha(f);
            return;
        }
        if (i == 3) {
            Fragment fragment2 = fragmentStateManager.mFragment;
            Intrinsics.checkNotNullExpressionValue(fragment2, "fragmentStateManager.fragment");
            View requireView2 = fragment2.requireView();
            if (FragmentManagerImpl.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "Clearing focus " + requireView2.findFocus() + " on view " + requireView2 + " for Fragment " + fragment2);
            }
            requireView2.clearFocus();
        }
    }

    public final String toString() {
        return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + Fragment$$ExternalSyntheticOutline0.stringValueOf$2(this.finalState) + " lifecycleImpact = " + Fragment$$ExternalSyntheticOutline0.stringValueOf$1(this.lifecycleImpact) + " fragment = " + this.fragment + '}';
    }
}
