package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySetKt;
import androidx.collection.LongSparseArray;
import androidx.collection.SimpleArrayMap;
import androidx.collection.internal.ContainerHelpersKt;
import androidx.core.graphics.drawable.DrawableCompat$Api21Impl;
import androidx.core.os.BundleKt;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.emoji2.text.MetadataRepo;
import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import androidx.fragment.app.FragmentKt;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import com.google.android.material.R$styleable;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.floatingactionbutton.BaseMotionStrategy;
import com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop;
import com.google.android.material.motion.MaterialBottomContainerBackHelper;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.DropdownMenuEndIconDelegate;
import com.google.android.material.transformation.ExpandableTransformationBehavior;
import com.portal.wg.lite.R;
import com.portal.wg.lite.backend.AwgQuickBackend;
import com.portal.wg.lite.backend.Backend;
import com.portal.wg.lite.backend.GoBackend;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class Transition implements Cloneable {
    public static final int[] DEFAULT_MATCH_ORDER = {2, 1, 3, 4};
    public static final AnonymousClass1 STRAIGHT_PATH_MOTION = new Object();
    public static final ThreadLocal sRunningAnimators = new ThreadLocal();
    public ArrayList mEndValuesList;
    public ArrayList mStartValuesList;
    public final String mName = getClass().getName();
    public long mStartDelay = -1;
    public long mDuration = -1;
    public TimeInterpolator mInterpolator = null;
    public final ArrayList mTargetIds = new ArrayList();
    public final ArrayList mTargets = new ArrayList();
    public MetadataRepo mStartValues = new MetadataRepo(7);
    public MetadataRepo mEndValues = new MetadataRepo(7);
    public AutoTransition mParent = null;
    public final int[] mMatchOrder = DEFAULT_MATCH_ORDER;
    public final ArrayList mCurrentAnimators = new ArrayList();
    public int mNumInstances = 0;
    public boolean mPaused = false;
    public boolean mEnded = false;
    public ArrayList mListeners = null;
    public ArrayList mAnimators = new ArrayList();
    public AnonymousClass1 mPathMotion = STRAIGHT_PATH_MOTION;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.transition.Transition$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass1 {
        public static final String access$getBackendPrettyName(Context context, Backend backend) {
            String str;
            if (backend instanceof AwgQuickBackend) {
                str = context.getString(R.string.type_name_kernel_module);
            } else if (backend instanceof GoBackend) {
                str = context.getString(R.string.type_name_go_userspace);
            } else {
                str = "";
            }
            Intrinsics.checkNotNull(str);
            return str;
        }

        public static RectF calculateIndicatorWidthForTab(TabLayout tabLayout, View view) {
            if (view == null) {
                return new RectF();
            }
            if (!tabLayout.tabIndicatorFullWidth && (view instanceof TabLayout.TabView)) {
                TabLayout.TabView tabView = (TabLayout.TabView) view;
                View[] viewArr = {tabView.textView, tabView.iconView, tabView.customView};
                int i = 0;
                int i2 = 0;
                boolean z = false;
                for (int i3 = 0; i3 < 3; i3++) {
                    View view2 = viewArr[i3];
                    if (view2 != null && view2.getVisibility() == 0) {
                        if (z) {
                            i2 = Math.min(i2, view2.getLeft());
                        } else {
                            i2 = view2.getLeft();
                        }
                        if (z) {
                            i = Math.max(i, view2.getRight());
                        } else {
                            i = view2.getRight();
                        }
                        z = true;
                    }
                }
                int i4 = i - i2;
                View[] viewArr2 = {tabView.textView, tabView.iconView, tabView.customView};
                int i5 = 0;
                int i6 = 0;
                boolean z2 = false;
                for (int i7 = 0; i7 < 3; i7++) {
                    View view3 = viewArr2[i7];
                    if (view3 != null && view3.getVisibility() == 0) {
                        if (z2) {
                            i6 = Math.min(i6, view3.getTop());
                        } else {
                            i6 = view3.getTop();
                        }
                        if (z2) {
                            i5 = Math.max(i5, view3.getBottom());
                        } else {
                            i5 = view3.getBottom();
                        }
                        z2 = true;
                    }
                }
                int i8 = i5 - i6;
                int dpToPx = (int) com.google.android.material.internal.ViewUtils.dpToPx(tabView.getContext(), 24);
                if (i4 < dpToPx) {
                    i4 = dpToPx;
                }
                int right = (tabView.getRight() + tabView.getLeft()) / 2;
                int bottom = (tabView.getBottom() + tabView.getTop()) / 2;
                int i9 = i4 / 2;
                return new RectF(right - i9, bottom - (i8 / 2), i9 + right, (right / 2) + bottom);
            }
            return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }

        /* JADX WARN: Type inference failed for: r6v2, types: [androidx.transition.Transition$1, java.lang.Object] */
        public static AnonymousClass1 create(Context context, int i) {
            boolean z;
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            BundleKt.checkArgument("Cannot create a CalendarItemStyle with a styleResId of 0", z);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, R$styleable.MaterialCalendarItem);
            Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(0, 0), obtainStyledAttributes.getDimensionPixelOffset(2, 0), obtainStyledAttributes.getDimensionPixelOffset(1, 0), obtainStyledAttributes.getDimensionPixelOffset(3, 0));
            FragmentKt.getColorStateList(context, obtainStyledAttributes, 4);
            FragmentKt.getColorStateList(context, obtainStyledAttributes, 9);
            FragmentKt.getColorStateList(context, obtainStyledAttributes, 7);
            obtainStyledAttributes.getDimensionPixelSize(8, 0);
            ShapeAppearanceModel.builder(context, obtainStyledAttributes.getResourceId(5, 0), obtainStyledAttributes.getResourceId(6, 0), new AbsoluteCornerSize(0)).build();
            obtainStyledAttributes.recycle();
            ?? obj = new Object();
            BundleKt.checkArgumentNonnegative(rect.left);
            BundleKt.checkArgumentNonnegative(rect.top);
            BundleKt.checkArgumentNonnegative(rect.right);
            BundleKt.checkArgumentNonnegative(rect.bottom);
            return obj;
        }

        public static Path getPath(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }

        public void updateIndicatorForOffset(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
            RectF calculateIndicatorWidthForTab = calculateIndicatorWidthForTab(tabLayout, view);
            RectF calculateIndicatorWidthForTab2 = calculateIndicatorWidthForTab(tabLayout, view2);
            drawable.setBounds(AnimationUtils.lerp((int) calculateIndicatorWidthForTab.left, (int) calculateIndicatorWidthForTab2.left, f), drawable.getBounds().top, AnimationUtils.lerp((int) calculateIndicatorWidthForTab.right, (int) calculateIndicatorWidthForTab2.right, f), drawable.getBounds().bottom);
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.transition.Transition$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;
        public final /* synthetic */ Object val$runningAnimators;

        public /* synthetic */ AnonymousClass2(Object obj, View view, int i) {
            this.$r8$classId = i;
            this.val$runningAnimators = obj;
            this.this$0 = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            switch (this.$r8$classId) {
                case 1:
                    ((ViewPropertyAnimatorListener) this.val$runningAnimators).onAnimationCancel((View) this.this$0);
                    return;
                default:
                    super.onAnimationCancel(animator);
                    return;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    ((ArrayMap) this.val$runningAnimators).remove(animator);
                    ((Transition) this.this$0).mCurrentAnimators.remove(animator);
                    return;
                case 1:
                    ((ViewPropertyAnimatorListener) this.val$runningAnimators).onAnimationEnd();
                    return;
                default:
                    ((WindowInsetsAnimationCompat) this.val$runningAnimators).mImpl.setFraction(1.0f);
                    WindowInsetsAnimationCompat.Impl21.dispatchOnEnd((View) this.this$0);
                    return;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    ((Transition) this.this$0).mCurrentAnimators.add(animator);
                    return;
                case 1:
                    ((ViewPropertyAnimatorListener) this.val$runningAnimators).onAnimationStart();
                    return;
                default:
                    super.onAnimationStart(animator);
                    return;
            }
        }

        public AnonymousClass2(Transition transition, ArrayMap arrayMap) {
            this.$r8$classId = 0;
            this.this$0 = transition;
            this.val$runningAnimators = arrayMap;
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.transition.Transition$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass3 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass3(int i, Object obj) {
            this.$r8$classId = i;
            this.this$0 = obj;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            switch (this.$r8$classId) {
                case 1:
                    ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.this$0;
                    actionBarOverlayLayout.mCurrentActionBarTopAnimator = null;
                    actionBarOverlayLayout.mAnimatingForFling = false;
                    return;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    ((BaseMotionStrategy) this.this$0).onAnimationCancel();
                    return;
                default:
                    super.onAnimationCancel(animator);
                    return;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    ((Transition) this.this$0).end();
                    animator.removeListener(this);
                    return;
                case 1:
                    ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.this$0;
                    actionBarOverlayLayout.mCurrentActionBarTopAnimator = null;
                    actionBarOverlayLayout.mAnimatingForFling = false;
                    return;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    AnimatedVectorDrawableCompat animatedVectorDrawableCompat = (AnimatedVectorDrawableCompat) this.this$0;
                    ArrayList arrayList = new ArrayList(animatedVectorDrawableCompat.mAnimationCallbacks);
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ColorStateList colorStateList = ((MaterialCheckBox.AnonymousClass1) arrayList.get(i)).this$0.buttonTintList;
                        if (colorStateList != null) {
                            DrawableCompat$Api21Impl.setTintList(animatedVectorDrawableCompat, colorStateList);
                        }
                    }
                    return;
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    ((HideBottomViewOnScrollBehavior) this.this$0).currentAnimator = null;
                    return;
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.this$0;
                    bottomSheetBehavior.setStateInternal(5);
                    WeakReference weakReference = bottomSheetBehavior.viewRef;
                    if (weakReference != null && weakReference.get() != null) {
                        ((View) bottomSheetBehavior.viewRef.get()).requestLayout();
                        return;
                    }
                    return;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    ((BaseMotionStrategy) this.this$0).onAnimationEnd();
                    return;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    FloatingActionButtonImplLollipop floatingActionButtonImplLollipop = (FloatingActionButtonImplLollipop) this.this$0;
                    floatingActionButtonImplLollipop.animState = 0;
                    floatingActionButtonImplLollipop.currentAnimator = null;
                    return;
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    MenuHostHelper menuHostHelper = (MenuHostHelper) this.this$0;
                    if (((ValueAnimator) menuHostHelper.mMenuProviders) == animator) {
                        menuHostHelper.mMenuProviders = null;
                        return;
                    }
                    return;
                case 8:
                    MaterialBottomContainerBackHelper materialBottomContainerBackHelper = (MaterialBottomContainerBackHelper) this.this$0;
                    materialBottomContainerBackHelper.view.setTranslationY(0.0f);
                    materialBottomContainerBackHelper.updateBackProgress(0.0f);
                    return;
                case 9:
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.this$0;
                    sideSheetBehavior.setStateInternal(5);
                    WeakReference weakReference2 = sideSheetBehavior.viewRef;
                    if (weakReference2 != null && weakReference2.get() != null) {
                        ((View) sideSheetBehavior.viewRef.get()).requestLayout();
                        return;
                    }
                    return;
                case 10:
                    DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate = (DropdownMenuEndIconDelegate) this.this$0;
                    dropdownMenuEndIconDelegate.refreshIconState();
                    dropdownMenuEndIconDelegate.fadeInAnim.start();
                    return;
                default:
                    ((ExpandableTransformationBehavior) this.this$0).currentAnimation = null;
                    return;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    AnimatedVectorDrawableCompat animatedVectorDrawableCompat = (AnimatedVectorDrawableCompat) this.this$0;
                    ArrayList arrayList = new ArrayList(animatedVectorDrawableCompat.mAnimationCallbacks);
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        MaterialCheckBox materialCheckBox = ((MaterialCheckBox.AnonymousClass1) arrayList.get(i)).this$0;
                        ColorStateList colorStateList = materialCheckBox.buttonTintList;
                        if (colorStateList != null) {
                            DrawableCompat$Api21Impl.setTint(animatedVectorDrawableCompat, colorStateList.getColorForState(materialCheckBox.currentStateChecked, colorStateList.getDefaultColor()));
                        }
                    }
                    return;
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                default:
                    super.onAnimationStart(animator);
                    return;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    ((BaseMotionStrategy) this.this$0).onAnimationStart(animator);
                    return;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    FloatingActionButtonImplLollipop floatingActionButtonImplLollipop = (FloatingActionButtonImplLollipop) this.this$0;
                    floatingActionButtonImplLollipop.view.internalSetVisibility(0, false);
                    floatingActionButtonImplLollipop.animState = 2;
                    floatingActionButtonImplLollipop.currentAnimator = animator;
                    return;
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class AnimationInfo {
        public String mName;
        public Transition mTransition;
        public TransitionValues mValues;
        public View mView;
        public WindowIdApi18 mWindowId;
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public interface TransitionListener {
        void onTransitionCancel();

        void onTransitionEnd(Transition transition);

        void onTransitionPause();

        void onTransitionResume();

        void onTransitionStart(Transition transition);
    }

    public static void addViewValues(MetadataRepo metadataRepo, View view, TransitionValues transitionValues) {
        ArrayMap arrayMap = (ArrayMap) metadataRepo.mMetadataList;
        ArrayMap arrayMap2 = (ArrayMap) metadataRepo.mTypeface;
        SparseArray sparseArray = (SparseArray) metadataRepo.mEmojiCharArray;
        LongSparseArray longSparseArray = (LongSparseArray) metadataRepo.mRootNode;
        arrayMap.put(view, transitionValues);
        int id = view.getId();
        if (id >= 0) {
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        String transitionName = ViewCompat.Api21Impl.getTransitionName(view);
        if (transitionName != null) {
            if (arrayMap2.containsKey(transitionName)) {
                arrayMap2.put(transitionName, null);
            } else {
                arrayMap2.put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (longSparseArray.garbage) {
                    int i = longSparseArray.size;
                    long[] jArr = longSparseArray.keys;
                    Object[] objArr = longSparseArray.values;
                    int i2 = 0;
                    for (int i3 = 0; i3 < i; i3++) {
                        Object obj = objArr[i3];
                        if (obj != ArraySetKt.DELETED) {
                            if (i3 != i2) {
                                jArr[i2] = jArr[i3];
                                objArr[i2] = obj;
                                objArr[i3] = null;
                            }
                            i2++;
                        }
                    }
                    longSparseArray.garbage = false;
                    longSparseArray.size = i2;
                }
                if (ContainerHelpersKt.binarySearch(longSparseArray.keys, longSparseArray.size, itemIdAtPosition) >= 0) {
                    View view2 = (View) longSparseArray.get(itemIdAtPosition);
                    if (view2 != null) {
                        ViewCompat.Api16Impl.setHasTransientState(view2, false);
                        longSparseArray.put(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                ViewCompat.Api16Impl.setHasTransientState(view, true);
                longSparseArray.put(itemIdAtPosition, view);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, androidx.collection.SimpleArrayMap, androidx.collection.ArrayMap] */
    public static ArrayMap getRunningAnimators() {
        ThreadLocal threadLocal = sRunningAnimators;
        ArrayMap arrayMap = (ArrayMap) threadLocal.get();
        if (arrayMap == null) {
            ?? simpleArrayMap = new SimpleArrayMap(0);
            threadLocal.set(simpleArrayMap);
            return simpleArrayMap;
        }
        return arrayMap;
    }

    public static boolean isValueChanged(TransitionValues transitionValues, TransitionValues transitionValues2, String str) {
        Object obj = transitionValues.values.get(str);
        Object obj2 = transitionValues2.values.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void addListener(TransitionListener transitionListener) {
        if (this.mListeners == null) {
            this.mListeners = new ArrayList();
        }
        this.mListeners.add(transitionListener);
    }

    public void cancel() {
        ArrayList arrayList = this.mCurrentAnimators;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Animator) arrayList.get(size)).cancel();
        }
        ArrayList arrayList2 = this.mListeners;
        if (arrayList2 != null && arrayList2.size() > 0) {
            ArrayList arrayList3 = (ArrayList) this.mListeners.clone();
            int size2 = arrayList3.size();
            for (int i = 0; i < size2; i++) {
                ((TransitionListener) arrayList3.get(i)).onTransitionCancel();
            }
        }
    }

    public abstract void captureEndValues(TransitionValues transitionValues);

    public final void captureHierarchy(View view, boolean z) {
        if (view != null) {
            view.getId();
            if (view.getParent() instanceof ViewGroup) {
                TransitionValues transitionValues = new TransitionValues(view);
                if (z) {
                    captureStartValues(transitionValues);
                } else {
                    captureEndValues(transitionValues);
                }
                transitionValues.mTargetedTransitions.add(this);
                capturePropagationValues(transitionValues);
                if (z) {
                    addViewValues(this.mStartValues, view, transitionValues);
                } else {
                    addViewValues(this.mEndValues, view, transitionValues);
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    captureHierarchy(viewGroup.getChildAt(i), z);
                }
            }
        }
    }

    public abstract void captureStartValues(TransitionValues transitionValues);

    public final void captureValues(ViewGroup viewGroup, boolean z) {
        clearValues(z);
        ArrayList arrayList = this.mTargetIds;
        int size = arrayList.size();
        ArrayList arrayList2 = this.mTargets;
        if (size <= 0 && arrayList2.size() <= 0) {
            captureHierarchy(viewGroup, z);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View findViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (findViewById != null) {
                TransitionValues transitionValues = new TransitionValues(findViewById);
                if (z) {
                    captureStartValues(transitionValues);
                } else {
                    captureEndValues(transitionValues);
                }
                transitionValues.mTargetedTransitions.add(this);
                capturePropagationValues(transitionValues);
                if (z) {
                    addViewValues(this.mStartValues, findViewById, transitionValues);
                } else {
                    addViewValues(this.mEndValues, findViewById, transitionValues);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = (View) arrayList2.get(i2);
            TransitionValues transitionValues2 = new TransitionValues(view);
            if (z) {
                captureStartValues(transitionValues2);
            } else {
                captureEndValues(transitionValues2);
            }
            transitionValues2.mTargetedTransitions.add(this);
            capturePropagationValues(transitionValues2);
            if (z) {
                addViewValues(this.mStartValues, view, transitionValues2);
            } else {
                addViewValues(this.mEndValues, view, transitionValues2);
            }
        }
    }

    public final void clearValues(boolean z) {
        if (z) {
            ((ArrayMap) this.mStartValues.mMetadataList).clear();
            ((SparseArray) this.mStartValues.mEmojiCharArray).clear();
            ((LongSparseArray) this.mStartValues.mRootNode).clear();
        } else {
            ((ArrayMap) this.mEndValues.mMetadataList).clear();
            ((SparseArray) this.mEndValues.mEmojiCharArray).clear();
            ((LongSparseArray) this.mEndValues.mRootNode).clear();
        }
    }

    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [androidx.transition.Transition$AnimationInfo, java.lang.Object] */
    public void createAnimators(ViewGroup viewGroup, MetadataRepo metadataRepo, MetadataRepo metadataRepo2, ArrayList arrayList, ArrayList arrayList2) {
        Animator createAnimator;
        int i;
        int i2;
        View view;
        TransitionValues transitionValues;
        Animator animator;
        TransitionValues transitionValues2;
        ArrayMap runningAnimators = getRunningAnimators();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            TransitionValues transitionValues3 = (TransitionValues) arrayList.get(i3);
            TransitionValues transitionValues4 = (TransitionValues) arrayList2.get(i3);
            if (transitionValues3 != null && !transitionValues3.mTargetedTransitions.contains(this)) {
                transitionValues3 = null;
            }
            if (transitionValues4 != null && !transitionValues4.mTargetedTransitions.contains(this)) {
                transitionValues4 = null;
            }
            if ((transitionValues3 == null && transitionValues4 == null) || ((transitionValues3 != null && transitionValues4 != null && !isTransitionRequired(transitionValues3, transitionValues4)) || (createAnimator = createAnimator(viewGroup, transitionValues3, transitionValues4)) == null)) {
                i = size;
                i2 = i3;
            } else {
                String str = this.mName;
                if (transitionValues4 != null) {
                    view = transitionValues4.view;
                    String[] transitionProperties = getTransitionProperties();
                    if (transitionProperties != null && transitionProperties.length > 0) {
                        transitionValues2 = new TransitionValues(view);
                        TransitionValues transitionValues5 = (TransitionValues) ((ArrayMap) metadataRepo2.mMetadataList).get(view);
                        i = size;
                        if (transitionValues5 != null) {
                            int i4 = 0;
                            while (i4 < transitionProperties.length) {
                                String str2 = transitionProperties[i4];
                                transitionValues2.values.put(str2, transitionValues5.values.get(str2));
                                i4++;
                                i3 = i3;
                                transitionValues5 = transitionValues5;
                            }
                        }
                        i2 = i3;
                        int i5 = runningAnimators.size;
                        int i6 = 0;
                        while (true) {
                            if (i6 < i5) {
                                AnimationInfo animationInfo = (AnimationInfo) runningAnimators.get((Animator) runningAnimators.keyAt(i6));
                                if (animationInfo.mValues != null && animationInfo.mView == view && animationInfo.mName.equals(str) && animationInfo.mValues.equals(transitionValues2)) {
                                    animator = null;
                                    break;
                                }
                                i6++;
                            } else {
                                animator = createAnimator;
                                break;
                            }
                        }
                    } else {
                        i = size;
                        i2 = i3;
                        animator = createAnimator;
                        transitionValues2 = null;
                    }
                    createAnimator = animator;
                    transitionValues = transitionValues2;
                } else {
                    i = size;
                    i2 = i3;
                    view = transitionValues3.view;
                    transitionValues = null;
                }
                if (createAnimator != null) {
                    ViewUtilsApi23 viewUtilsApi23 = ViewUtils.IMPL;
                    WindowIdApi18 windowIdApi18 = new WindowIdApi18(viewGroup);
                    ?? obj = new Object();
                    obj.mView = view;
                    obj.mName = str;
                    obj.mValues = transitionValues;
                    obj.mWindowId = windowIdApi18;
                    obj.mTransition = this;
                    runningAnimators.put(createAnimator, obj);
                    this.mAnimators.add(createAnimator);
                }
            }
            i3 = i2 + 1;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i7 = 0; i7 < sparseIntArray.size(); i7++) {
                Animator animator2 = (Animator) this.mAnimators.get(sparseIntArray.keyAt(i7));
                animator2.setStartDelay(animator2.getStartDelay() + (sparseIntArray.valueAt(i7) - Long.MAX_VALUE));
            }
        }
    }

    public final void end() {
        int i = this.mNumInstances - 1;
        this.mNumInstances = i;
        if (i == 0) {
            ArrayList arrayList = this.mListeners;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((TransitionListener) arrayList2.get(i2)).onTransitionEnd(this);
                }
            }
            for (int i3 = 0; i3 < ((LongSparseArray) this.mStartValues.mRootNode).size(); i3++) {
                View view = (View) ((LongSparseArray) this.mStartValues.mRootNode).valueAt(i3);
                if (view != null) {
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    ViewCompat.Api16Impl.setHasTransientState(view, false);
                }
            }
            for (int i4 = 0; i4 < ((LongSparseArray) this.mEndValues.mRootNode).size(); i4++) {
                View view2 = (View) ((LongSparseArray) this.mEndValues.mRootNode).valueAt(i4);
                if (view2 != null) {
                    WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                    ViewCompat.Api16Impl.setHasTransientState(view2, false);
                }
            }
            this.mEnded = true;
        }
    }

    public final TransitionValues getMatchedTransitionValues(View view, boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        AutoTransition autoTransition = this.mParent;
        if (autoTransition != null) {
            return autoTransition.getMatchedTransitionValues(view, z);
        }
        if (z) {
            arrayList = this.mStartValuesList;
        } else {
            arrayList = this.mEndValuesList;
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    TransitionValues transitionValues = (TransitionValues) arrayList.get(i);
                    if (transitionValues != null) {
                        if (transitionValues.view == view) {
                            break;
                        }
                        i++;
                    } else {
                        return null;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                if (z) {
                    arrayList2 = this.mEndValuesList;
                } else {
                    arrayList2 = this.mStartValuesList;
                }
                return (TransitionValues) arrayList2.get(i);
            }
            return null;
        }
        return null;
    }

    public String[] getTransitionProperties() {
        return null;
    }

    public final TransitionValues getTransitionValues(View view, boolean z) {
        MetadataRepo metadataRepo;
        AutoTransition autoTransition = this.mParent;
        if (autoTransition != null) {
            return autoTransition.getTransitionValues(view, z);
        }
        if (z) {
            metadataRepo = this.mStartValues;
        } else {
            metadataRepo = this.mEndValues;
        }
        return (TransitionValues) ((ArrayMap) metadataRepo.mMetadataList).get(view);
    }

    public boolean isTransitionRequired(TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues != null && transitionValues2 != null) {
            String[] transitionProperties = getTransitionProperties();
            if (transitionProperties != null) {
                for (String str : transitionProperties) {
                    if (isValueChanged(transitionValues, transitionValues2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = transitionValues.values.keySet().iterator();
                while (it.hasNext()) {
                    if (isValueChanged(transitionValues, transitionValues2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean isValidTarget(View view) {
        int id = view.getId();
        ArrayList arrayList = this.mTargetIds;
        int size = arrayList.size();
        ArrayList arrayList2 = this.mTargets;
        if ((size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view)) {
            return true;
        }
        return false;
    }

    public void pause(View view) {
        if (!this.mEnded) {
            ArrayList arrayList = this.mCurrentAnimators;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Animator) arrayList.get(size)).pause();
            }
            ArrayList arrayList2 = this.mListeners;
            if (arrayList2 != null && arrayList2.size() > 0) {
                ArrayList arrayList3 = (ArrayList) this.mListeners.clone();
                int size2 = arrayList3.size();
                for (int i = 0; i < size2; i++) {
                    ((TransitionListener) arrayList3.get(i)).onTransitionPause();
                }
            }
            this.mPaused = true;
        }
    }

    public void removeListener(TransitionListener transitionListener) {
        ArrayList arrayList = this.mListeners;
        if (arrayList != null) {
            arrayList.remove(transitionListener);
            if (this.mListeners.size() == 0) {
                this.mListeners = null;
            }
        }
    }

    public void resume(View view) {
        if (this.mPaused) {
            if (!this.mEnded) {
                ArrayList arrayList = this.mCurrentAnimators;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((Animator) arrayList.get(size)).resume();
                }
                ArrayList arrayList2 = this.mListeners;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    ArrayList arrayList3 = (ArrayList) this.mListeners.clone();
                    int size2 = arrayList3.size();
                    for (int i = 0; i < size2; i++) {
                        ((TransitionListener) arrayList3.get(i)).onTransitionResume();
                    }
                }
            }
            this.mPaused = false;
        }
    }

    public void runAnimators() {
        start();
        ArrayMap runningAnimators = getRunningAnimators();
        Iterator it = this.mAnimators.iterator();
        while (it.hasNext()) {
            Animator animator = (Animator) it.next();
            if (runningAnimators.containsKey(animator)) {
                start();
                if (animator != null) {
                    animator.addListener(new AnonymousClass2(this, runningAnimators));
                    long j = this.mDuration;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.mStartDelay;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.mInterpolator;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new AnonymousClass3(0, this));
                    animator.start();
                }
            }
        }
        this.mAnimators.clear();
        end();
    }

    public void setDuration(long j) {
        this.mDuration = j;
    }

    public void setInterpolator(TimeInterpolator timeInterpolator) {
        this.mInterpolator = timeInterpolator;
    }

    public void setPathMotion(AnonymousClass1 anonymousClass1) {
        if (anonymousClass1 == null) {
            this.mPathMotion = STRAIGHT_PATH_MOTION;
        } else {
            this.mPathMotion = anonymousClass1;
        }
    }

    public void setStartDelay(long j) {
        this.mStartDelay = j;
    }

    public final void start() {
        if (this.mNumInstances == 0) {
            ArrayList arrayList = this.mListeners;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((TransitionListener) arrayList2.get(i)).onTransitionStart(this);
                }
            }
            this.mEnded = false;
        }
        this.mNumInstances++;
    }

    public final String toString() {
        return toString("");
    }

    @Override // 
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Transition mo1clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.mAnimators = new ArrayList();
            transition.mStartValues = new MetadataRepo(7);
            transition.mEndValues = new MetadataRepo(7);
            transition.mStartValuesList = null;
            transition.mEndValuesList = null;
            return transition;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public String toString(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.mDuration != -1) {
            str2 = str2 + "dur(" + this.mDuration + ") ";
        }
        if (this.mStartDelay != -1) {
            str2 = str2 + "dly(" + this.mStartDelay + ") ";
        }
        if (this.mInterpolator != null) {
            str2 = str2 + "interp(" + this.mInterpolator + ") ";
        }
        ArrayList arrayList = this.mTargetIds;
        int size = arrayList.size();
        ArrayList arrayList2 = this.mTargets;
        if (size <= 0 && arrayList2.size() <= 0) {
            return str2;
        }
        String m = Fragment$$ExternalSyntheticOutline0.m(str2, "tgts(");
        if (arrayList.size() > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (i > 0) {
                    m = Fragment$$ExternalSyntheticOutline0.m(m, ", ");
                }
                m = m + arrayList.get(i);
            }
        }
        if (arrayList2.size() > 0) {
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                if (i2 > 0) {
                    m = Fragment$$ExternalSyntheticOutline0.m(m, ", ");
                }
                m = m + arrayList2.get(i2);
            }
        }
        return Fragment$$ExternalSyntheticOutline0.m(m, ")");
    }

    public void capturePropagationValues(TransitionValues transitionValues) {
    }

    public void setEpicenterCallback(FragmentKt fragmentKt) {
    }

    public void setPropagation() {
    }
}
