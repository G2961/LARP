package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.google.android.material.shape.MaterialShapeDrawable;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class FloatingActionButtonImpl$ShadowAnimatorImpl extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
    public float shadowSizeEnd;
    public float shadowSizeStart;
    public final /* synthetic */ FloatingActionButtonImplLollipop this$0;
    public boolean validValues;

    public FloatingActionButtonImpl$ShadowAnimatorImpl(FloatingActionButtonImplLollipop floatingActionButtonImplLollipop) {
        this.this$0 = floatingActionButtonImplLollipop;
    }

    public abstract float getTargetShadowSize();

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f = (int) this.shadowSizeEnd;
        MaterialShapeDrawable materialShapeDrawable = this.this$0.shapeDrawable;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setElevation(f);
        }
        this.validValues = false;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        boolean z = this.validValues;
        FloatingActionButtonImplLollipop floatingActionButtonImplLollipop = this.this$0;
        if (!z) {
            MaterialShapeDrawable materialShapeDrawable = floatingActionButtonImplLollipop.shapeDrawable;
            if (materialShapeDrawable == null) {
                f = 0.0f;
            } else {
                f = materialShapeDrawable.drawableState.elevation;
            }
            this.shadowSizeStart = f;
            this.shadowSizeEnd = getTargetShadowSize();
            this.validValues = true;
        }
        float f2 = this.shadowSizeStart;
        float animatedFraction = (int) ((valueAnimator.getAnimatedFraction() * (this.shadowSizeEnd - f2)) + f2);
        MaterialShapeDrawable materialShapeDrawable2 = floatingActionButtonImplLollipop.shapeDrawable;
        if (materialShapeDrawable2 != null) {
            materialShapeDrawable2.setElevation(animatedFraction);
        }
    }
}
