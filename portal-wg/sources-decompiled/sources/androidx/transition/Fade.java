package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.datastore.preferences.PreferencesProto$Value;
import com.portal.wg.lite.R;
import java.util.HashMap;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Fade extends Transition {
    public static final String[] sTransitionProperties = {"android:visibility:visibility", "android:visibility:parent"};
    public final int mMode;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.transition.Fade$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 extends TransitionListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public Object val$view;

        public /* synthetic */ AnonymousClass1() {
            this.$r8$classId = 2;
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void onTransitionEnd(Transition transition) {
            switch (this.$r8$classId) {
                case 0:
                    View view = (View) this.val$view;
                    ViewUtilsApi23 viewUtilsApi23 = ViewUtils.IMPL;
                    viewUtilsApi23.setTransitionAlpha(view, 1.0f);
                    viewUtilsApi23.getClass();
                    transition.removeListener(this);
                    return;
                case 1:
                    ((Transition) this.val$view).runAnimators();
                    transition.removeListener(this);
                    return;
                default:
                    AutoTransition autoTransition = (AutoTransition) this.val$view;
                    int i = autoTransition.mCurrentListeners - 1;
                    autoTransition.mCurrentListeners = i;
                    if (i == 0) {
                        autoTransition.mStarted = false;
                        autoTransition.end();
                    }
                    transition.removeListener(this);
                    return;
            }
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            switch (this.$r8$classId) {
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    AutoTransition autoTransition = (AutoTransition) this.val$view;
                    if (!autoTransition.mStarted) {
                        autoTransition.start();
                        autoTransition.mStarted = true;
                        return;
                    }
                    return;
                default:
                    return;
            }
        }

        public /* synthetic */ AnonymousClass1(int i, Object obj) {
            this.$r8$classId = i;
            this.val$view = obj;
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class FadeAnimatorListener extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public boolean mLayerTypeChanged;
        public final View mView;

        public FadeAnimatorListener(View view, boolean z) {
            this.$r8$classId = 1;
            this.mLayerTypeChanged = z;
            this.mView = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    ViewUtilsApi23 viewUtilsApi23 = ViewUtils.IMPL;
                    View view = this.mView;
                    viewUtilsApi23.setTransitionAlpha(view, 1.0f);
                    if (this.mLayerTypeChanged) {
                        view.setLayerType(0, null);
                        return;
                    }
                    return;
                default:
                    if (!this.mLayerTypeChanged) {
                        this.mView.setVisibility(4);
                        return;
                    }
                    return;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            int i = this.$r8$classId;
            View view = this.mView;
            switch (i) {
                case 0:
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    if (ViewCompat.Api16Impl.hasOverlappingRendering(view) && view.getLayerType() == 0) {
                        this.mLayerTypeChanged = true;
                        view.setLayerType(2, null);
                        return;
                    }
                    return;
                default:
                    if (this.mLayerTypeChanged) {
                        view.setVisibility(0);
                        return;
                    }
                    return;
            }
        }

        public FadeAnimatorListener(View view) {
            this.$r8$classId = 0;
            this.mLayerTypeChanged = false;
            this.mView = view;
        }
    }

    public Fade(int i) {
        this();
        this.mMode = i;
    }

    public static void captureValues$1(TransitionValues transitionValues) {
        View view = transitionValues.view;
        int visibility = view.getVisibility();
        HashMap hashMap = transitionValues.values;
        hashMap.put("android:visibility:visibility", Integer.valueOf(visibility));
        hashMap.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        hashMap.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.transition.Visibility$VisibilityInfo, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Visibility$VisibilityInfo getVisibilityChangeInfo(TransitionValues transitionValues, TransitionValues transitionValues2) {
        ?? obj = new Object();
        obj.mVisibilityChange = false;
        obj.mFadeIn = false;
        if (transitionValues != null) {
            HashMap hashMap = transitionValues.values;
            if (hashMap.containsKey("android:visibility:visibility")) {
                obj.mStartVisibility = ((Integer) hashMap.get("android:visibility:visibility")).intValue();
                obj.mStartParent = (ViewGroup) hashMap.get("android:visibility:parent");
                if (transitionValues2 != null) {
                    HashMap hashMap2 = transitionValues2.values;
                    if (hashMap2.containsKey("android:visibility:visibility")) {
                        obj.mEndVisibility = ((Integer) hashMap2.get("android:visibility:visibility")).intValue();
                        obj.mEndParent = (ViewGroup) hashMap2.get("android:visibility:parent");
                        if (transitionValues == null && transitionValues2 != null) {
                            int i = obj.mStartVisibility;
                            int i2 = obj.mEndVisibility;
                            if (i != i2 || obj.mStartParent != obj.mEndParent) {
                                if (i != i2) {
                                    if (i == 0) {
                                        obj.mFadeIn = false;
                                        obj.mVisibilityChange = true;
                                        return obj;
                                    }
                                    if (i2 == 0) {
                                        obj.mFadeIn = true;
                                        obj.mVisibilityChange = true;
                                        return obj;
                                    }
                                } else {
                                    if (obj.mEndParent == null) {
                                        obj.mFadeIn = false;
                                        obj.mVisibilityChange = true;
                                        return obj;
                                    }
                                    if (obj.mStartParent == null) {
                                        obj.mFadeIn = true;
                                        obj.mVisibilityChange = true;
                                        return obj;
                                    }
                                }
                            }
                        } else {
                            if (transitionValues != null && obj.mEndVisibility == 0) {
                                obj.mFadeIn = true;
                                obj.mVisibilityChange = true;
                                return obj;
                            }
                            if (transitionValues2 == null && obj.mStartVisibility == 0) {
                                obj.mFadeIn = false;
                                obj.mVisibilityChange = true;
                            }
                        }
                        return obj;
                    }
                }
                obj.mEndVisibility = -1;
                obj.mEndParent = null;
                if (transitionValues == null) {
                }
                if (transitionValues != null) {
                }
                if (transitionValues2 == null) {
                    obj.mFadeIn = false;
                    obj.mVisibilityChange = true;
                }
                return obj;
            }
        }
        obj.mStartVisibility = -1;
        obj.mStartParent = null;
        if (transitionValues2 != null) {
        }
        obj.mEndVisibility = -1;
        obj.mEndParent = null;
        if (transitionValues == null) {
        }
        if (transitionValues != null) {
        }
        if (transitionValues2 == null) {
        }
        return obj;
    }

    @Override // androidx.transition.Transition
    public final void captureEndValues(TransitionValues transitionValues) {
        captureValues$1(transitionValues);
    }

    @Override // androidx.transition.Transition
    public final void captureStartValues(TransitionValues transitionValues) {
        captureValues$1(transitionValues);
        transitionValues.values.put("android:fade:transitionAlpha", Float.valueOf(ViewUtils.IMPL.getTransitionAlpha(transitionValues.view)));
    }

    public final ObjectAnimator createAnimation(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        ViewUtils.IMPL.setTransitionAlpha(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, ViewUtils.TRANSITION_ALPHA, f2);
        ofFloat.addListener(new FadeAnimatorListener(view));
        addListener(new AnonymousClass1(0, view));
        return ofFloat;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        if (getVisibilityChangeInfo(getMatchedTransitionValues(r3, false), getTransitionValues(r3, false)).mVisibilityChange != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ac  */
    @Override // androidx.transition.Transition
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Animator createAnimator(final ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        View view;
        boolean z;
        View view2;
        Animator animator;
        View view3;
        boolean z2;
        float f;
        float f2;
        float f3;
        Float f4;
        Visibility$VisibilityInfo visibilityChangeInfo = getVisibilityChangeInfo(transitionValues, transitionValues2);
        if (visibilityChangeInfo.mVisibilityChange && (visibilityChangeInfo.mStartParent != null || visibilityChangeInfo.mEndParent != null)) {
            float f5 = 0.0f;
            if (visibilityChangeInfo.mFadeIn) {
                if ((this.mMode & 1) == 1 && transitionValues2 != null) {
                    View view4 = transitionValues2.view;
                    if (transitionValues == null) {
                        View view5 = (View) view4.getParent();
                    }
                    if (transitionValues != null && (f4 = (Float) transitionValues.values.get("android:fade:transitionAlpha")) != null) {
                        f3 = f4.floatValue();
                    } else {
                        f3 = 0.0f;
                    }
                    if (f3 != 1.0f) {
                        f5 = f3;
                    }
                    return createAnimation(view4, f5, 1.0f);
                }
            } else {
                int i = visibilityChangeInfo.mEndVisibility;
                if ((this.mMode & 2) == 2 && transitionValues != null) {
                    HashMap hashMap = transitionValues.values;
                    final View view6 = transitionValues.view;
                    if (transitionValues2 != null) {
                        view = transitionValues2.view;
                    } else {
                        view = null;
                    }
                    final View view7 = (View) view6.getTag(R.id.save_overlay_view);
                    if (view7 != null) {
                        z2 = true;
                        view3 = null;
                        animator = null;
                    } else {
                        if (view != null && view.getParent() != null) {
                            if (i == 4 || view6 == view) {
                                view2 = view;
                                z = false;
                                view = null;
                                if (z) {
                                }
                                animator = null;
                                view3 = view2;
                                view7 = view;
                                z2 = false;
                            }
                        } else if (view != null) {
                            z = false;
                            view2 = null;
                            if (z) {
                                if (view6.getParent() == null) {
                                    z2 = false;
                                    view3 = view2;
                                    animator = null;
                                    view7 = view6;
                                } else if (view6.getParent() instanceof View) {
                                    View view8 = (View) view6.getParent();
                                    animator = null;
                                    if (!getVisibilityChangeInfo(getTransitionValues(view8, true), getMatchedTransitionValues(view8, true)).mVisibilityChange) {
                                        view = TransitionUtils.copyViewImage(viewGroup, view6, view8);
                                    } else {
                                        int id = view8.getId();
                                        if (view8.getParent() == null && id != -1) {
                                            viewGroup.findViewById(id);
                                        }
                                    }
                                    view3 = view2;
                                    view7 = view;
                                    z2 = false;
                                }
                            }
                            animator = null;
                            view3 = view2;
                            view7 = view;
                            z2 = false;
                        }
                        z = true;
                        view = null;
                        view2 = null;
                        if (z) {
                        }
                        animator = null;
                        view3 = view2;
                        view7 = view;
                        z2 = false;
                    }
                    if (view7 != null) {
                        if (!z2) {
                            int[] iArr = (int[]) hashMap.get("android:visibility:screenLocation");
                            int i2 = iArr[0];
                            int i3 = iArr[1];
                            int[] iArr2 = new int[2];
                            viewGroup.getLocationOnScreen(iArr2);
                            view7.offsetLeftAndRight((i2 - iArr2[0]) - view7.getLeft());
                            view7.offsetTopAndBottom((i3 - iArr2[1]) - view7.getTop());
                            viewGroup.getOverlay().add(view7);
                        }
                        ViewUtils.IMPL.getClass();
                        Float f6 = (Float) hashMap.get("android:fade:transitionAlpha");
                        if (f6 != null) {
                            f2 = f6.floatValue();
                        } else {
                            f2 = 1.0f;
                        }
                        ObjectAnimator createAnimation = createAnimation(view7, f2, 0.0f);
                        if (!z2) {
                            if (createAnimation == null) {
                                viewGroup.getOverlay().remove(view7);
                                return createAnimation;
                            }
                            view6.setTag(R.id.save_overlay_view, view7);
                            addListener(new TransitionListenerAdapter() { // from class: androidx.transition.Visibility$1
                                @Override // androidx.transition.Transition.TransitionListener
                                public final void onTransitionEnd(Transition transition) {
                                    view6.setTag(R.id.save_overlay_view, null);
                                    viewGroup.getOverlay().remove(view7);
                                    transition.removeListener(this);
                                }

                                @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                                public final void onTransitionPause() {
                                    viewGroup.getOverlay().remove(view7);
                                }

                                @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                                public final void onTransitionResume() {
                                    View view9 = view7;
                                    if (view9.getParent() == null) {
                                        viewGroup.getOverlay().add(view9);
                                    } else {
                                        Fade.this.cancel();
                                    }
                                }
                            });
                        }
                        return createAnimation;
                    }
                    if (view3 != null) {
                        int visibility = view3.getVisibility();
                        ViewUtilsApi23 viewUtilsApi23 = ViewUtils.IMPL;
                        viewUtilsApi23.setTransitionVisibility(view3, 0);
                        viewUtilsApi23.getClass();
                        Float f7 = (Float) hashMap.get("android:fade:transitionAlpha");
                        if (f7 != null) {
                            f = f7.floatValue();
                        } else {
                            f = 1.0f;
                        }
                        ObjectAnimator createAnimation2 = createAnimation(view3, f, 0.0f);
                        if (createAnimation2 != null) {
                            Visibility$DisappearListener visibility$DisappearListener = new Visibility$DisappearListener(view3, i);
                            createAnimation2.addListener(visibility$DisappearListener);
                            createAnimation2.addPauseListener(visibility$DisappearListener);
                            addListener(visibility$DisappearListener);
                            return createAnimation2;
                        }
                        viewUtilsApi23.setTransitionVisibility(view3, visibility);
                        return createAnimation2;
                    }
                    return animator;
                }
            }
        }
        return null;
    }

    @Override // androidx.transition.Transition
    public final String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    @Override // androidx.transition.Transition
    public final boolean isTransitionRequired(TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues != null || transitionValues2 != null) {
            if (transitionValues == null || transitionValues2 == null || transitionValues2.values.containsKey("android:visibility:visibility") == transitionValues.values.containsKey("android:visibility:visibility")) {
                Visibility$VisibilityInfo visibilityChangeInfo = getVisibilityChangeInfo(transitionValues, transitionValues2);
                if (visibilityChangeInfo.mVisibilityChange) {
                    if (visibilityChangeInfo.mStartVisibility == 0 || visibilityChangeInfo.mEndVisibility == 0) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public Fade() {
        this.mMode = 3;
    }
}
