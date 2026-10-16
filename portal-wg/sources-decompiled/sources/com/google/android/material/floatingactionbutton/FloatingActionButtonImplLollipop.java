package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.core.os.BundleKt;
import androidx.core.view.MenuHostHelper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentKt;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.transition.ChangeBounds;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.portal.wg.lite.R;
import java.util.ArrayList;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class FloatingActionButtonImplLollipop {
    public BorderDrawable borderDrawable;
    public LayerDrawable contentBackground;
    public Animator currentAnimator;
    public float elevation;
    public boolean ensureMinTouchTargetSize;
    public MotionSpec hideMotionSpec;
    public float hoveredFocusedTranslationZ;
    public int maxImageSize;
    public int minTouchTargetSize;
    public float pressedTranslationZ;
    public Drawable rippleDrawable;
    public final Fragment.AnonymousClass7 shadowViewDelegate;
    public ShapeAppearanceModel shapeAppearance;
    public MaterialShapeDrawable shapeDrawable;
    public MotionSpec showMotionSpec;
    public StateListAnimator stateListAnimator;
    public final FloatingActionButton view;
    public static final FastOutSlowInInterpolator ELEVATION_ANIM_INTERPOLATOR = AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR;
    public static final int SHOW_ANIM_DURATION_ATTR = R.attr.motionDurationLong2;
    public static final int SHOW_ANIM_EASING_ATTR = R.attr.motionEasingEmphasizedInterpolator;
    public static final int HIDE_ANIM_DURATION_ATTR = R.attr.motionDurationMedium1;
    public static final int HIDE_ANIM_EASING_ATTR = R.attr.motionEasingEmphasizedAccelerateInterpolator;
    public static final int[] PRESSED_ENABLED_STATE_SET = {android.R.attr.state_pressed, android.R.attr.state_enabled};
    public static final int[] HOVERED_FOCUSED_ENABLED_STATE_SET = {android.R.attr.state_hovered, android.R.attr.state_focused, android.R.attr.state_enabled};
    public static final int[] FOCUSED_ENABLED_STATE_SET = {android.R.attr.state_focused, android.R.attr.state_enabled};
    public static final int[] HOVERED_ENABLED_STATE_SET = {android.R.attr.state_hovered, android.R.attr.state_enabled};
    public static final int[] ENABLED_STATE_SET = {android.R.attr.state_enabled};
    public static final int[] EMPTY_STATE_SET = new int[0];
    public float imageMatrixScale = 1.0f;
    public int animState = 0;
    public final Rect tmpRect = new Rect();
    public final RectF tmpRectF1 = new RectF();
    public final RectF tmpRectF2 = new RectF();
    public final Matrix tmpMatrix = new Matrix();

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class AlwaysStatefulMaterialShapeDrawable extends MaterialShapeDrawable {
        @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
        public final boolean isStateful() {
            return true;
        }
    }

    public FloatingActionButtonImplLollipop(FloatingActionButton floatingActionButton, Fragment.AnonymousClass7 anonymousClass7) {
        this.view = floatingActionButton;
        this.shadowViewDelegate = anonymousClass7;
        MenuHostHelper menuHostHelper = new MenuHostHelper(11);
        final int i = 2;
        menuHostHelper.addState(PRESSED_ENABLED_STATE_SET, createElevationAnimator(new FloatingActionButtonImpl$ShadowAnimatorImpl(this) { // from class: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ResetElevationAnimation
            public final /* synthetic */ FloatingActionButtonImplLollipop this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                this.this$0 = this;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0002. Please report as an issue. */
            @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl
            public final float getTargetShadowSize() {
                float f;
                float f2;
                switch (i) {
                    case 0:
                        return this.this$0.elevation;
                    case 1:
                        FloatingActionButtonImplLollipop floatingActionButtonImplLollipop = this.this$0;
                        f = floatingActionButtonImplLollipop.elevation;
                        f2 = floatingActionButtonImplLollipop.hoveredFocusedTranslationZ;
                        return f + f2;
                    default:
                        FloatingActionButtonImplLollipop floatingActionButtonImplLollipop2 = this.this$0;
                        f = floatingActionButtonImplLollipop2.elevation;
                        f2 = floatingActionButtonImplLollipop2.pressedTranslationZ;
                        return f + f2;
                }
            }
        }));
        final int i2 = 1;
        menuHostHelper.addState(HOVERED_FOCUSED_ENABLED_STATE_SET, createElevationAnimator(new FloatingActionButtonImpl$ShadowAnimatorImpl(this) { // from class: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ResetElevationAnimation
            public final /* synthetic */ FloatingActionButtonImplLollipop this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                this.this$0 = this;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0002. Please report as an issue. */
            @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl
            public final float getTargetShadowSize() {
                float f;
                float f2;
                switch (i2) {
                    case 0:
                        return this.this$0.elevation;
                    case 1:
                        FloatingActionButtonImplLollipop floatingActionButtonImplLollipop = this.this$0;
                        f = floatingActionButtonImplLollipop.elevation;
                        f2 = floatingActionButtonImplLollipop.hoveredFocusedTranslationZ;
                        return f + f2;
                    default:
                        FloatingActionButtonImplLollipop floatingActionButtonImplLollipop2 = this.this$0;
                        f = floatingActionButtonImplLollipop2.elevation;
                        f2 = floatingActionButtonImplLollipop2.pressedTranslationZ;
                        return f + f2;
                }
            }
        }));
        final int i3 = 1;
        menuHostHelper.addState(FOCUSED_ENABLED_STATE_SET, createElevationAnimator(new FloatingActionButtonImpl$ShadowAnimatorImpl(this) { // from class: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ResetElevationAnimation
            public final /* synthetic */ FloatingActionButtonImplLollipop this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                this.this$0 = this;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0002. Please report as an issue. */
            @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl
            public final float getTargetShadowSize() {
                float f;
                float f2;
                switch (i3) {
                    case 0:
                        return this.this$0.elevation;
                    case 1:
                        FloatingActionButtonImplLollipop floatingActionButtonImplLollipop = this.this$0;
                        f = floatingActionButtonImplLollipop.elevation;
                        f2 = floatingActionButtonImplLollipop.hoveredFocusedTranslationZ;
                        return f + f2;
                    default:
                        FloatingActionButtonImplLollipop floatingActionButtonImplLollipop2 = this.this$0;
                        f = floatingActionButtonImplLollipop2.elevation;
                        f2 = floatingActionButtonImplLollipop2.pressedTranslationZ;
                        return f + f2;
                }
            }
        }));
        final int i4 = 1;
        menuHostHelper.addState(HOVERED_ENABLED_STATE_SET, createElevationAnimator(new FloatingActionButtonImpl$ShadowAnimatorImpl(this) { // from class: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ResetElevationAnimation
            public final /* synthetic */ FloatingActionButtonImplLollipop this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                this.this$0 = this;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0002. Please report as an issue. */
            @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl
            public final float getTargetShadowSize() {
                float f;
                float f2;
                switch (i4) {
                    case 0:
                        return this.this$0.elevation;
                    case 1:
                        FloatingActionButtonImplLollipop floatingActionButtonImplLollipop = this.this$0;
                        f = floatingActionButtonImplLollipop.elevation;
                        f2 = floatingActionButtonImplLollipop.hoveredFocusedTranslationZ;
                        return f + f2;
                    default:
                        FloatingActionButtonImplLollipop floatingActionButtonImplLollipop2 = this.this$0;
                        f = floatingActionButtonImplLollipop2.elevation;
                        f2 = floatingActionButtonImplLollipop2.pressedTranslationZ;
                        return f + f2;
                }
            }
        }));
        final int i5 = 0;
        menuHostHelper.addState(ENABLED_STATE_SET, createElevationAnimator(new FloatingActionButtonImpl$ShadowAnimatorImpl(this) { // from class: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ResetElevationAnimation
            public final /* synthetic */ FloatingActionButtonImplLollipop this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                this.this$0 = this;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0002. Please report as an issue. */
            @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl
            public final float getTargetShadowSize() {
                float f;
                float f2;
                switch (i5) {
                    case 0:
                        return this.this$0.elevation;
                    case 1:
                        FloatingActionButtonImplLollipop floatingActionButtonImplLollipop = this.this$0;
                        f = floatingActionButtonImplLollipop.elevation;
                        f2 = floatingActionButtonImplLollipop.hoveredFocusedTranslationZ;
                        return f + f2;
                    default:
                        FloatingActionButtonImplLollipop floatingActionButtonImplLollipop2 = this.this$0;
                        f = floatingActionButtonImplLollipop2.elevation;
                        f2 = floatingActionButtonImplLollipop2.pressedTranslationZ;
                        return f + f2;
                }
            }
        }));
        menuHostHelper.addState(EMPTY_STATE_SET, createElevationAnimator(new FloatingActionButtonImpl$ShadowAnimatorImpl(this)));
        floatingActionButton.getRotation();
    }

    public final void calculateImageMatrixFromScale(float f, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.view.getDrawable();
        if (drawable != null && this.maxImageSize != 0) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = drawable.getIntrinsicHeight();
            RectF rectF = this.tmpRectF1;
            rectF.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
            float f2 = this.maxImageSize;
            RectF rectF2 = this.tmpRectF2;
            rectF2.set(0.0f, 0.0f, f2, f2);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            float f3 = this.maxImageSize / 2.0f;
            matrix.postScale(f, f, f3, f3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.animation.TypeEvaluator, java.lang.Object, com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$5] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.animation.TypeEvaluator, java.lang.Object, com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$5] */
    public final AnimatorSet createAnimator(MotionSpec motionSpec, float f, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f};
        FloatingActionButton floatingActionButton = this.view;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        motionSpec.getTiming("opacity").apply(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f2);
        motionSpec.getTiming("scale").apply(ofFloat2);
        int i = Build.VERSION.SDK_INT;
        if (i == 26) {
            ?? obj = new Object();
            obj.floatEvaluator = new FloatEvaluator();
            ofFloat2.setEvaluator(obj);
        }
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f2);
        motionSpec.getTiming("scale").apply(ofFloat3);
        if (i == 26) {
            ?? obj2 = new Object();
            obj2.floatEvaluator = new FloatEvaluator();
            ofFloat3.setEvaluator(obj2);
        }
        arrayList.add(ofFloat3);
        Matrix matrix = this.tmpMatrix;
        calculateImageMatrixFromScale(f3, matrix);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(floatingActionButton, new ChangeBounds.AnonymousClass1(), new TypeEvaluator() { // from class: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$3
            public final float[] tempStartValues = new float[9];
            public final float[] tempEndValues = new float[9];
            public final Matrix tempMatrix = new Matrix();

            @Override // android.animation.TypeEvaluator
            public final Object evaluate(float f4, Object obj3, Object obj4) {
                FloatingActionButtonImplLollipop.this.imageMatrixScale = f4;
                float[] fArr2 = this.tempStartValues;
                ((Matrix) obj3).getValues(fArr2);
                float[] fArr3 = this.tempEndValues;
                ((Matrix) obj4).getValues(fArr3);
                for (int i2 = 0; i2 < 9; i2++) {
                    float f5 = fArr3[i2];
                    float f6 = fArr2[i2];
                    fArr3[i2] = ((f5 - f6) * f4) + f6;
                }
                Matrix matrix2 = this.tempMatrix;
                matrix2.setValues(fArr3);
                return matrix2;
            }
        }, new Matrix(matrix));
        motionSpec.getTiming("iconScale").apply(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        FragmentKt.playTogether(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet createDefaultAnimator(final float f, final float f2, final float f3, int i, int i2) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        FloatingActionButton floatingActionButton = this.view;
        final float alpha = floatingActionButton.getAlpha();
        final float scaleX = floatingActionButton.getScaleX();
        final float scaleY = floatingActionButton.getScaleY();
        final float f4 = this.imageMatrixScale;
        final Matrix matrix = new Matrix(this.tmpMatrix);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FloatingActionButtonImplLollipop floatingActionButtonImplLollipop = FloatingActionButtonImplLollipop.this;
                floatingActionButtonImplLollipop.view.setAlpha(AnimationUtils.lerp(alpha, f, 0.0f, 0.2f, floatValue));
                FloatingActionButton floatingActionButton2 = floatingActionButtonImplLollipop.view;
                float f5 = scaleX;
                float f6 = f2;
                floatingActionButton2.setScaleX(AnimationUtils.lerp(f5, f6, floatValue));
                floatingActionButtonImplLollipop.view.setScaleY(AnimationUtils.lerp(scaleY, f6, floatValue));
                float f7 = f4;
                float f8 = f3;
                floatingActionButtonImplLollipop.imageMatrixScale = AnimationUtils.lerp(f7, f8, floatValue);
                float lerp = AnimationUtils.lerp(f7, f8, floatValue);
                Matrix matrix2 = matrix;
                floatingActionButtonImplLollipop.calculateImageMatrixFromScale(lerp, matrix2);
                floatingActionButtonImplLollipop.view.setImageMatrix(matrix2);
            }
        });
        arrayList.add(ofFloat);
        FragmentKt.playTogether(animatorSet, arrayList);
        animatorSet.setDuration(FragmentKt.resolveThemeDuration(floatingActionButton.getContext(), i, floatingActionButton.getContext().getResources().getInteger(R.integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(FragmentKt.resolveThemeInterpolator(floatingActionButton.getContext(), i2, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
        return animatorSet;
    }

    public final AnimatorSet createElevationAnimator(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        float[] fArr = {f};
        FloatingActionButton floatingActionButton = this.view;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", fArr).setDuration(0L)).with(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(ELEVATION_ANIM_INTERPOLATOR);
        return animatorSet;
    }

    public final void onElevationsChanged(float f, float f2, float f3) {
        int i = Build.VERSION.SDK_INT;
        FloatingActionButton floatingActionButton = this.view;
        if (floatingActionButton.getStateListAnimator() == this.stateListAnimator) {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(PRESSED_ENABLED_STATE_SET, createElevationAnimator(f, f3));
            stateListAnimator.addState(HOVERED_FOCUSED_ENABLED_STATE_SET, createElevationAnimator(f, f2));
            stateListAnimator.addState(FOCUSED_ENABLED_STATE_SET, createElevationAnimator(f, f2));
            stateListAnimator.addState(HOVERED_ENABLED_STATE_SET, createElevationAnimator(f, f2));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f).setDuration(0L));
            if (i <= 24) {
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(ELEVATION_ANIM_INTERPOLATOR);
            stateListAnimator.addState(ENABLED_STATE_SET, animatorSet);
            stateListAnimator.addState(EMPTY_STATE_SET, createElevationAnimator(0.0f, 0.0f));
            this.stateListAnimator = stateListAnimator;
            floatingActionButton.setStateListAnimator(stateListAnimator);
        }
        if (shouldAddPadding()) {
            updatePadding();
        }
    }

    public final void setShapeAppearance(ShapeAppearanceModel shapeAppearanceModel) {
        this.shapeAppearance = shapeAppearanceModel;
        MaterialShapeDrawable materialShapeDrawable = this.shapeDrawable;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(shapeAppearanceModel);
        }
        Object obj = this.rippleDrawable;
        if (obj instanceof Shapeable) {
            ((Shapeable) obj).setShapeAppearanceModel(shapeAppearanceModel);
        }
        BorderDrawable borderDrawable = this.borderDrawable;
        if (borderDrawable != null) {
            borderDrawable.shapeAppearanceModel = shapeAppearanceModel;
            borderDrawable.invalidateSelf();
        }
    }

    public final boolean shouldAddPadding() {
        if (!((FloatingActionButton) this.shadowViewDelegate.this$0).compatPadding) {
            if (this.ensureMinTouchTargetSize) {
                FloatingActionButton floatingActionButton = this.view;
                if (floatingActionButton.getSizeDimension(floatingActionButton.size) >= this.minTouchTargetSize) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void updatePadding() {
        boolean z = ((FloatingActionButton) this.shadowViewDelegate.this$0).compatPadding;
        Rect rect = this.tmpRect;
        if (z) {
            int i = 0;
            if (this.ensureMinTouchTargetSize) {
                int i2 = this.minTouchTargetSize;
                FloatingActionButton floatingActionButton = this.view;
                i = Math.max((i2 - floatingActionButton.getSizeDimension(floatingActionButton.size)) / 2, 0);
            }
            int max = Math.max(i, (int) Math.ceil(this.view.getElevation() + this.pressedTranslationZ));
            int max2 = Math.max(i, (int) Math.ceil(r0 * 1.5f));
            rect.set(max, max2, max, max2);
        } else {
            if (this.ensureMinTouchTargetSize) {
                FloatingActionButton floatingActionButton2 = this.view;
                int sizeDimension = floatingActionButton2.getSizeDimension(floatingActionButton2.size);
                int i3 = this.minTouchTargetSize;
                if (sizeDimension < i3) {
                    int sizeDimension2 = (i3 - floatingActionButton2.getSizeDimension(floatingActionButton2.size)) / 2;
                    rect.set(sizeDimension2, sizeDimension2, sizeDimension2, sizeDimension2);
                }
            }
            rect.set(0, 0, 0, 0);
        }
        BundleKt.checkNotNull(this.contentBackground, "Didn't initialize content background");
        boolean shouldAddPadding = shouldAddPadding();
        Fragment.AnonymousClass7 anonymousClass7 = this.shadowViewDelegate;
        if (shouldAddPadding) {
            FloatingActionButton.access$101((FloatingActionButton) anonymousClass7.this$0, new InsetDrawable((Drawable) this.contentBackground, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            LayerDrawable layerDrawable = this.contentBackground;
            if (layerDrawable != null) {
                FloatingActionButton.access$101((FloatingActionButton) anonymousClass7.this$0, layerDrawable);
            } else {
                anonymousClass7.getClass();
            }
        }
        int i4 = rect.left;
        int i5 = rect.top;
        int i6 = rect.right;
        int i7 = rect.bottom;
        FloatingActionButton floatingActionButton3 = (FloatingActionButton) anonymousClass7.this$0;
        floatingActionButton3.shadowPadding.set(i4, i5, i6, i7);
        int i8 = floatingActionButton3.imagePadding;
        floatingActionButton3.setPadding(i4 + i8, i5 + i8, i6 + i8, i7 + i8);
    }

    public static ValueAnimator createElevationAnimator(FloatingActionButtonImpl$ShadowAnimatorImpl floatingActionButtonImpl$ShadowAnimatorImpl) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(ELEVATION_ANIM_INTERPOLATOR);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(floatingActionButtonImpl$ShadowAnimatorImpl);
        valueAnimator.addUpdateListener(floatingActionButtonImpl$ShadowAnimatorImpl);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }
}
