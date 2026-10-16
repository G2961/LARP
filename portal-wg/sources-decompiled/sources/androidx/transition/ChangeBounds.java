package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.tracing.Trace;
import androidx.transition.Transition;
import androidx.transition.ViewUtils;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.floatingactionbutton.BaseMotionStrategy;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.util.HashMap;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ChangeBounds extends Transition {
    public static final ViewUtils.AnonymousClass1 BOTTOM_RIGHT_ONLY_PROPERTY;
    public static final ViewUtils.AnonymousClass1 BOTTOM_RIGHT_PROPERTY;
    public static final ViewUtils.AnonymousClass1 POSITION_PROPERTY;
    public static final ViewUtils.AnonymousClass1 TOP_LEFT_ONLY_PROPERTY;
    public static final ViewUtils.AnonymousClass1 TOP_LEFT_PROPERTY;
    public static final String[] sTransitionProperties = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.transition.ChangeBounds$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 extends Property {
        public final /* synthetic */ int $r8$classId = 1;
        public Object mBounds;

        public /* synthetic */ AnonymousClass1(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    ((Drawable) obj).copyBounds((Rect) this.mBounds);
                    return new PointF(r0.left, r0.top);
                case 1:
                    Matrix matrix = (Matrix) this.mBounds;
                    matrix.set(((ImageView) obj).getImageMatrix());
                    return matrix;
                default:
                    ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) obj;
                    return Float.valueOf(AnimationUtils.lerp(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.originalTextCsl.getColorForState(extendedFloatingActionButton.getDrawableState(), ((BaseMotionStrategy) this.mBounds).fab.originalTextCsl.getDefaultColor()))));
            }
        }

        @Override // android.util.Property
        public final void set(Object obj, Object obj2) {
            switch (this.$r8$classId) {
                case 0:
                    Drawable drawable = (Drawable) obj;
                    PointF pointF = (PointF) obj2;
                    Rect rect = (Rect) this.mBounds;
                    drawable.copyBounds(rect);
                    rect.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
                    drawable.setBounds(rect);
                    return;
                case 1:
                    ((ImageView) obj).setImageMatrix((Matrix) obj2);
                    return;
                default:
                    ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) obj;
                    Float f = (Float) obj2;
                    int colorForState = extendedFloatingActionButton.originalTextCsl.getColorForState(extendedFloatingActionButton.getDrawableState(), ((BaseMotionStrategy) this.mBounds).fab.originalTextCsl.getDefaultColor());
                    ColorStateList valueOf = ColorStateList.valueOf(Color.argb((int) (AnimationUtils.lerp(0.0f, Color.alpha(colorForState) / 255.0f, f.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
                    if (f.floatValue() == 1.0f) {
                        extendedFloatingActionButton.silentlyUpdateTextColor(extendedFloatingActionButton.originalTextCsl);
                        return;
                    } else {
                        extendedFloatingActionButton.silentlyUpdateTextColor(valueOf);
                        return;
                    }
            }
        }

        public AnonymousClass1() {
            super(Matrix.class, "imageMatrixProperty");
            this.mBounds = new Matrix();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BaseMotionStrategy baseMotionStrategy) {
            super(Float.class, "LABEL_OPACITY_PROPERTY");
            this.mBounds = baseMotionStrategy;
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class ViewBounds {
        public int mBottom;
        public int mBottomRightCalls;
        public int mLeft;
        public int mRight;
        public int mTop;
        public int mTopLeftCalls;
        public View mView;
    }

    static {
        new AnonymousClass1(PointF.class, "boundsOrigin").mBounds = new Rect();
        TOP_LEFT_PROPERTY = new ViewUtils.AnonymousClass1(2, PointF.class, "topLeft");
        BOTTOM_RIGHT_PROPERTY = new ViewUtils.AnonymousClass1(3, PointF.class, "bottomRight");
        BOTTOM_RIGHT_ONLY_PROPERTY = new ViewUtils.AnonymousClass1(4, PointF.class, "bottomRight");
        TOP_LEFT_ONLY_PROPERTY = new ViewUtils.AnonymousClass1(5, PointF.class, "topLeft");
        POSITION_PROPERTY = new ViewUtils.AnonymousClass1(6, PointF.class, "position");
    }

    public static void captureValues(TransitionValues transitionValues) {
        View view = transitionValues.view;
        HashMap hashMap = transitionValues.values;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        if (!ViewCompat.Api19Impl.isLaidOut(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        hashMap.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        hashMap.put("android:changeBounds:parent", view.getParent());
    }

    @Override // androidx.transition.Transition
    public final void captureEndValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    @Override // androidx.transition.Transition
    public final void captureStartValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object, androidx.transition.ChangeBounds$ViewBounds] */
    @Override // androidx.transition.Transition
    public final Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        int i;
        ChangeBounds changeBounds;
        ObjectAnimator ofObject;
        if (transitionValues != null) {
            HashMap hashMap = transitionValues.values;
            if (transitionValues2 != null) {
                HashMap hashMap2 = transitionValues2.values;
                ViewGroup viewGroup2 = (ViewGroup) hashMap.get("android:changeBounds:parent");
                ViewGroup viewGroup3 = (ViewGroup) hashMap2.get("android:changeBounds:parent");
                if (viewGroup2 != null && viewGroup3 != null) {
                    View view = transitionValues2.view;
                    Rect rect = (Rect) hashMap.get("android:changeBounds:bounds");
                    Rect rect2 = (Rect) hashMap2.get("android:changeBounds:bounds");
                    int i2 = rect.left;
                    int i3 = rect2.left;
                    int i4 = rect.top;
                    int i5 = rect2.top;
                    int i6 = rect.right;
                    int i7 = rect2.right;
                    int i8 = rect.bottom;
                    int i9 = rect2.bottom;
                    int i10 = i6 - i2;
                    int i11 = i8 - i4;
                    int i12 = i7 - i3;
                    int i13 = i9 - i5;
                    Rect rect3 = (Rect) hashMap.get("android:changeBounds:clip");
                    Rect rect4 = (Rect) hashMap2.get("android:changeBounds:clip");
                    if ((i10 != 0 && i11 != 0) || (i12 != 0 && i13 != 0)) {
                        if (i2 == i3 && i4 == i5) {
                            i = 0;
                        } else {
                            i = 1;
                        }
                        if (i6 != i7 || i8 != i9) {
                            i++;
                        }
                    } else {
                        i = 0;
                    }
                    if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
                        i++;
                    }
                    int i14 = i;
                    if (i14 > 0) {
                        ViewUtils.setLeftTopRightBottom(view, i2, i4, i6, i8);
                        if (i14 == 2) {
                            if (i10 == i12 && i11 == i13) {
                                changeBounds = this;
                                changeBounds.mPathMotion.getClass();
                                ofObject = ObjectAnimator.ofObject(view, POSITION_PROPERTY, (TypeConverter) null, Transition.AnonymousClass1.getPath(i2, i4, i3, i5));
                            } else {
                                changeBounds = this;
                                ?? obj = new Object();
                                obj.mView = view;
                                changeBounds.mPathMotion.getClass();
                                ObjectAnimator ofObject2 = ObjectAnimator.ofObject(obj, TOP_LEFT_PROPERTY, (TypeConverter) null, Transition.AnonymousClass1.getPath(i2, i4, i3, i5));
                                changeBounds.mPathMotion.getClass();
                                ObjectAnimator ofObject3 = ObjectAnimator.ofObject(obj, BOTTOM_RIGHT_PROPERTY, (TypeConverter) null, Transition.AnonymousClass1.getPath(i6, i8, i7, i9));
                                AnimatorSet animatorSet = new AnimatorSet();
                                animatorSet.playTogether(ofObject2, ofObject3);
                                animatorSet.addListener(new AnimatorListenerAdapter(obj) { // from class: androidx.transition.ChangeBounds.7
                                    private ViewBounds mViewBounds;

                                    {
                                        this.mViewBounds = obj;
                                    }
                                });
                                ofObject = animatorSet;
                            }
                        } else {
                            changeBounds = this;
                            if (i2 == i3 && i4 == i5) {
                                changeBounds.mPathMotion.getClass();
                                ofObject = ObjectAnimator.ofObject(view, BOTTOM_RIGHT_ONLY_PROPERTY, (TypeConverter) null, Transition.AnonymousClass1.getPath(i6, i8, i7, i9));
                            } else {
                                changeBounds.mPathMotion.getClass();
                                ofObject = ObjectAnimator.ofObject(view, TOP_LEFT_ONLY_PROPERTY, (TypeConverter) null, Transition.AnonymousClass1.getPath(i2, i4, i3, i5));
                            }
                        }
                        if (view.getParent() instanceof ViewGroup) {
                            final ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                            Trace.suppressLayout(viewGroup4, true);
                            changeBounds.addListener(new TransitionListenerAdapter() { // from class: androidx.transition.ChangeBounds.9
                                public boolean mCanceled = false;

                                @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                                public final void onTransitionCancel() {
                                    Trace.suppressLayout(viewGroup4, false);
                                    this.mCanceled = true;
                                }

                                @Override // androidx.transition.Transition.TransitionListener
                                public final void onTransitionEnd(Transition transition) {
                                    if (!this.mCanceled) {
                                        Trace.suppressLayout(viewGroup4, false);
                                    }
                                    transition.removeListener(this);
                                }

                                @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                                public final void onTransitionPause() {
                                    Trace.suppressLayout(viewGroup4, false);
                                }

                                @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                                public final void onTransitionResume() {
                                    Trace.suppressLayout(viewGroup4, true);
                                }
                            });
                        }
                        return ofObject;
                    }
                }
            }
        }
        return null;
    }

    @Override // androidx.transition.Transition
    public final String[] getTransitionProperties() {
        return sTransitionProperties;
    }
}
