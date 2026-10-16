package androidx.transition;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import android.widget.FrameLayout;
import androidx.collection.ArrayMap;
import androidx.collection.LongSparseArray;
import androidx.collection.SimpleArrayMap;
import androidx.core.view.ViewCompat;
import androidx.emoji2.text.MetadataRepo;
import androidx.transition.Transition;
import com.portal.wg.lite.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class TransitionManager {
    public static final AutoTransition sDefaultTransition;
    public static final ArrayList sPendingTransitions;
    public static final ThreadLocal sRunningTransitions;

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.transition.Transition, androidx.transition.AutoTransition] */
    static {
        ?? transition = new Transition();
        transition.mTransitions = new ArrayList();
        transition.mStarted = false;
        transition.mChangeFlags = 0;
        transition.mPlayTogether = false;
        transition.addTransition(new Fade(2));
        transition.addTransition(new Transition());
        transition.addTransition(new Fade(1));
        sDefaultTransition = transition;
        sRunningTransitions = new ThreadLocal();
        sPendingTransitions = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.ViewTreeObserver$OnPreDrawListener, java.lang.Object, android.view.View$OnAttachStateChangeListener, androidx.transition.TransitionManager$MultiListener] */
    public static void beginDelayedTransition(FrameLayout frameLayout, Transition transition) {
        ArrayList arrayList = sPendingTransitions;
        if (!arrayList.contains(frameLayout)) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            if (ViewCompat.Api19Impl.isLaidOut(frameLayout)) {
                arrayList.add(frameLayout);
                if (transition == null) {
                    transition = sDefaultTransition;
                }
                Transition mo1clone = transition.mo1clone();
                ArrayList arrayList2 = (ArrayList) getRunningTransitions().get(frameLayout);
                if (arrayList2 != null && arrayList2.size() > 0) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((Transition) it.next()).pause(frameLayout);
                    }
                }
                if (mo1clone != null) {
                    mo1clone.captureValues(frameLayout, true);
                }
                if (frameLayout.getTag(R.id.transition_current_scene) == null) {
                    frameLayout.setTag(R.id.transition_current_scene, null);
                    if (mo1clone != null) {
                        ?? obj = new Object();
                        obj.mTransition = mo1clone;
                        obj.mSceneRoot = frameLayout;
                        frameLayout.addOnAttachStateChangeListener(obj);
                        frameLayout.getViewTreeObserver().addOnPreDrawListener(obj);
                        return;
                    }
                    return;
                }
                throw new ClassCastException();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, androidx.collection.SimpleArrayMap, androidx.collection.ArrayMap] */
    public static ArrayMap getRunningTransitions() {
        ArrayMap arrayMap;
        ThreadLocal threadLocal = sRunningTransitions;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (arrayMap = (ArrayMap) weakReference.get()) != null) {
            return arrayMap;
        }
        ?? simpleArrayMap = new SimpleArrayMap(0);
        threadLocal.set(new WeakReference(simpleArrayMap));
        return simpleArrayMap;
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class MultiListener implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
        public ViewGroup mSceneRoot;
        public Transition mTransition;

        /* JADX WARN: Removed duplicated region for block: B:116:0x01f6 A[EDGE_INSN: B:116:0x01f6->B:117:0x01f6 BREAK  A[LOOP:1: B:17:0x0085->B:29:0x01ec], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:11:0x004c  */
        /* JADX WARN: Removed duplicated region for block: B:120:0x01fd  */
        /* JADX WARN: Removed duplicated region for block: B:130:0x021e  */
        /* JADX WARN: Removed duplicated region for block: B:140:0x024c  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x008a  */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean onPreDraw() {
            ArrayList arrayList;
            int i;
            MetadataRepo metadataRepo;
            ArrayMap arrayMap;
            ArrayMap arrayMap2;
            int i2;
            int[] iArr;
            int i3;
            int i4;
            int i5;
            Transition.AnimationInfo animationInfo;
            View view;
            MetadataRepo metadataRepo2;
            boolean z;
            TransitionValues transitionValues;
            View view2;
            View view3;
            MetadataRepo metadataRepo3;
            boolean z2;
            Transition transition = this.mTransition;
            ViewGroup viewGroup = this.mSceneRoot;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            boolean z3 = true;
            if (!TransitionManager.sPendingTransitions.remove(viewGroup)) {
                return true;
            }
            final ArrayMap runningTransitions = TransitionManager.getRunningTransitions();
            ArrayList arrayList2 = (ArrayList) runningTransitions.get(viewGroup);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                runningTransitions.put(viewGroup, arrayList2);
            } else if (arrayList2.size() > 0) {
                arrayList = new ArrayList(arrayList2);
                arrayList2.add(transition);
                transition.addListener(new TransitionListenerAdapter() { // from class: androidx.transition.TransitionManager.MultiListener.1
                    @Override // androidx.transition.Transition.TransitionListener
                    public final void onTransitionEnd(Transition transition2) {
                        ((ArrayList) runningTransitions.get(MultiListener.this.mSceneRoot)).remove(transition2);
                        transition2.removeListener(this);
                    }
                });
                i = 0;
                transition.captureValues(viewGroup, false);
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((Transition) it.next()).resume(viewGroup);
                    }
                }
                transition.mStartValuesList = new ArrayList();
                transition.mEndValuesList = new ArrayList();
                MetadataRepo metadataRepo4 = transition.mStartValues;
                metadataRepo = transition.mEndValues;
                arrayMap = new ArrayMap((ArrayMap) metadataRepo4.mMetadataList);
                arrayMap2 = new ArrayMap((ArrayMap) metadataRepo.mMetadataList);
                i2 = 0;
                while (true) {
                    iArr = transition.mMatchOrder;
                    if (i2 < iArr.length) {
                        break;
                    }
                    int i6 = iArr[i2];
                    if (i6 != z3) {
                        if (i6 != 2) {
                            if (i6 != 3) {
                                if (i6 != 4) {
                                    metadataRepo2 = metadataRepo;
                                    z = z3;
                                } else {
                                    LongSparseArray longSparseArray = (LongSparseArray) metadataRepo4.mRootNode;
                                    LongSparseArray longSparseArray2 = (LongSparseArray) metadataRepo.mRootNode;
                                    int size = longSparseArray.size();
                                    int i7 = i;
                                    while (i7 < size) {
                                        View view4 = (View) longSparseArray.valueAt(i7);
                                        if (view4 != null && transition.isValidTarget(view4)) {
                                            metadataRepo3 = metadataRepo;
                                            View view5 = (View) longSparseArray2.get(longSparseArray.keyAt(i7));
                                            if (view5 != null && transition.isValidTarget(view5)) {
                                                TransitionValues transitionValues2 = (TransitionValues) arrayMap.get(view4);
                                                TransitionValues transitionValues3 = (TransitionValues) arrayMap2.get(view5);
                                                if (transitionValues2 != null && transitionValues3 != null) {
                                                    z2 = z3;
                                                    transition.mStartValuesList.add(transitionValues2);
                                                    transition.mEndValuesList.add(transitionValues3);
                                                    arrayMap.remove(view4);
                                                    arrayMap2.remove(view5);
                                                    i7++;
                                                    metadataRepo = metadataRepo3;
                                                    z3 = z2;
                                                }
                                            }
                                        } else {
                                            metadataRepo3 = metadataRepo;
                                        }
                                        z2 = z3;
                                        i7++;
                                        metadataRepo = metadataRepo3;
                                        z3 = z2;
                                    }
                                    z = z3;
                                    metadataRepo2 = metadataRepo;
                                }
                            } else {
                                z = z3;
                                SparseArray sparseArray = (SparseArray) metadataRepo4.mEmojiCharArray;
                                metadataRepo2 = metadataRepo;
                                SparseArray sparseArray2 = (SparseArray) metadataRepo2.mEmojiCharArray;
                                int size2 = sparseArray.size();
                                for (int i8 = 0; i8 < size2; i8++) {
                                    View view6 = (View) sparseArray.valueAt(i8);
                                    if (view6 != null && transition.isValidTarget(view6) && (view3 = (View) sparseArray2.get(sparseArray.keyAt(i8))) != null && transition.isValidTarget(view3)) {
                                        TransitionValues transitionValues4 = (TransitionValues) arrayMap.get(view6);
                                        TransitionValues transitionValues5 = (TransitionValues) arrayMap2.get(view3);
                                        if (transitionValues4 != null && transitionValues5 != null) {
                                            transition.mStartValuesList.add(transitionValues4);
                                            transition.mEndValuesList.add(transitionValues5);
                                            arrayMap.remove(view6);
                                            arrayMap2.remove(view3);
                                        }
                                    }
                                }
                            }
                        } else {
                            metadataRepo2 = metadataRepo;
                            z = z3;
                            ArrayMap arrayMap3 = (ArrayMap) metadataRepo4.mTypeface;
                            ArrayMap arrayMap4 = (ArrayMap) metadataRepo2.mTypeface;
                            int i9 = arrayMap3.size;
                            for (int i10 = 0; i10 < i9; i10++) {
                                View view7 = (View) arrayMap3.valueAt(i10);
                                if (view7 != null && transition.isValidTarget(view7) && (view2 = (View) arrayMap4.get(arrayMap3.keyAt(i10))) != null && transition.isValidTarget(view2)) {
                                    TransitionValues transitionValues6 = (TransitionValues) arrayMap.get(view7);
                                    TransitionValues transitionValues7 = (TransitionValues) arrayMap2.get(view2);
                                    if (transitionValues6 != null && transitionValues7 != null) {
                                        transition.mStartValuesList.add(transitionValues6);
                                        transition.mEndValuesList.add(transitionValues7);
                                        arrayMap.remove(view7);
                                        arrayMap2.remove(view2);
                                    }
                                }
                            }
                        }
                    } else {
                        metadataRepo2 = metadataRepo;
                        z = z3;
                        for (int i11 = arrayMap.size - 1; i11 >= 0; i11--) {
                            View view8 = (View) arrayMap.keyAt(i11);
                            if (view8 != null && transition.isValidTarget(view8) && (transitionValues = (TransitionValues) arrayMap2.remove(view8)) != null && transition.isValidTarget(transitionValues.view)) {
                                transition.mStartValuesList.add((TransitionValues) arrayMap.removeAt(i11));
                                transition.mEndValuesList.add(transitionValues);
                            }
                        }
                    }
                    i2++;
                    metadataRepo = metadataRepo2;
                    z3 = z;
                    i = 0;
                }
                boolean z4 = z3;
                for (i3 = 0; i3 < arrayMap.size; i3++) {
                    TransitionValues transitionValues8 = (TransitionValues) arrayMap.valueAt(i3);
                    if (transition.isValidTarget(transitionValues8.view)) {
                        transition.mStartValuesList.add(transitionValues8);
                        transition.mEndValuesList.add(null);
                    }
                }
                for (i4 = 0; i4 < arrayMap2.size; i4++) {
                    TransitionValues transitionValues9 = (TransitionValues) arrayMap2.valueAt(i4);
                    if (transition.isValidTarget(transitionValues9.view)) {
                        transition.mEndValuesList.add(transitionValues9);
                        transition.mStartValuesList.add(null);
                    }
                }
                ArrayMap runningAnimators = Transition.getRunningAnimators();
                int i12 = runningAnimators.size;
                ViewUtilsApi23 viewUtilsApi23 = ViewUtils.IMPL;
                WindowId windowId = viewGroup.getWindowId();
                i5 = i12 - 1;
                while (i5 >= 0) {
                    Animator animator = (Animator) runningAnimators.keyAt(i5);
                    if (animator != null && (animationInfo = (Transition.AnimationInfo) runningAnimators.get(animator)) != null && (view = animationInfo.mView) != null && animationInfo.mWindowId.mWindowId.equals(windowId)) {
                        TransitionValues transitionValues10 = animationInfo.mValues;
                        boolean z5 = z4;
                        TransitionValues transitionValues11 = transition.getTransitionValues(view, z5);
                        TransitionValues matchedTransitionValues = transition.getMatchedTransitionValues(view, z5);
                        if (transitionValues11 == null && matchedTransitionValues == null) {
                            matchedTransitionValues = (TransitionValues) ((ArrayMap) transition.mEndValues.mMetadataList).get(view);
                        }
                        if ((transitionValues11 != null || matchedTransitionValues != null) && animationInfo.mTransition.isTransitionRequired(transitionValues10, matchedTransitionValues)) {
                            if (!animator.isRunning() && !animator.isStarted()) {
                                runningAnimators.remove(animator);
                            } else {
                                animator.cancel();
                            }
                        }
                    }
                    i5--;
                    z4 = true;
                }
                transition.createAnimators(viewGroup, transition.mStartValues, transition.mEndValues, transition.mStartValuesList, transition.mEndValuesList);
                transition.runAnimators();
                return true;
            }
            arrayList = null;
            arrayList2.add(transition);
            transition.addListener(new TransitionListenerAdapter() { // from class: androidx.transition.TransitionManager.MultiListener.1
                @Override // androidx.transition.Transition.TransitionListener
                public final void onTransitionEnd(Transition transition2) {
                    ((ArrayList) runningTransitions.get(MultiListener.this.mSceneRoot)).remove(transition2);
                    transition2.removeListener(this);
                }
            });
            i = 0;
            transition.captureValues(viewGroup, false);
            if (arrayList != null) {
            }
            transition.mStartValuesList = new ArrayList();
            transition.mEndValuesList = new ArrayList();
            MetadataRepo metadataRepo42 = transition.mStartValues;
            metadataRepo = transition.mEndValues;
            arrayMap = new ArrayMap((ArrayMap) metadataRepo42.mMetadataList);
            arrayMap2 = new ArrayMap((ArrayMap) metadataRepo.mMetadataList);
            i2 = 0;
            while (true) {
                iArr = transition.mMatchOrder;
                if (i2 < iArr.length) {
                }
                i2++;
                metadataRepo = metadataRepo2;
                z3 = z;
                i = 0;
            }
            boolean z42 = z3;
            while (i3 < arrayMap.size) {
            }
            while (i4 < arrayMap2.size) {
            }
            ArrayMap runningAnimators2 = Transition.getRunningAnimators();
            int i122 = runningAnimators2.size;
            ViewUtilsApi23 viewUtilsApi232 = ViewUtils.IMPL;
            WindowId windowId2 = viewGroup.getWindowId();
            i5 = i122 - 1;
            while (i5 >= 0) {
            }
            transition.createAnimators(viewGroup, transition.mStartValues, transition.mEndValues, transition.mStartValuesList, transition.mEndValuesList);
            transition.runAnimators();
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            ViewGroup viewGroup = this.mSceneRoot;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            TransitionManager.sPendingTransitions.remove(viewGroup);
            ArrayList arrayList = (ArrayList) TransitionManager.getRunningTransitions().get(viewGroup);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).resume(viewGroup);
                }
            }
            this.mTransition.clearValues(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }
    }
}
