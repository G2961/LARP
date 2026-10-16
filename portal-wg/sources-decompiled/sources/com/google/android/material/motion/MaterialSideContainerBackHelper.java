package com.google.android.material.motion;

import android.content.res.Resources;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.google.android.material.animation.AnimationUtils;
import com.portal.wg.lite.R;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class MaterialSideContainerBackHelper extends MaterialBackAnimationHelper {
    public final float maxScaleXDistanceGrow;
    public final float maxScaleXDistanceShrink;
    public final float maxScaleYDistance;

    public MaterialSideContainerBackHelper(View view) {
        super(view);
        Resources resources = view.getResources();
        this.maxScaleXDistanceShrink = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.maxScaleXDistanceGrow = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.maxScaleYDistance = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
    }

    public final void updateBackProgress(float f, boolean z, int i) {
        boolean z2;
        float f2;
        float f3;
        float f4;
        float interpolation = this.progressInterpolator.getInterpolation(f);
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        View view = this.view;
        boolean z3 = true;
        if ((Gravity.getAbsoluteGravity(i, ViewCompat.Api17Impl.getLayoutDirection(view)) & 3) == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z != z2) {
            z3 = false;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        float f5 = width;
        if (f5 > 0.0f) {
            float f6 = height;
            if (f6 > 0.0f) {
                float f7 = this.maxScaleXDistanceShrink / f5;
                float f8 = this.maxScaleXDistanceGrow / f5;
                float f9 = this.maxScaleYDistance / f6;
                if (z2) {
                    f5 = 0.0f;
                }
                view.setPivotX(f5);
                if (!z3) {
                    f8 = -f7;
                }
                float lerp = AnimationUtils.lerp(0.0f, f8, interpolation);
                float f10 = lerp + 1.0f;
                view.setScaleX(f10);
                float lerp2 = 1.0f - AnimationUtils.lerp(0.0f, f9, interpolation);
                view.setScaleY(lerp2);
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (z2) {
                            f2 = childAt.getWidth() + (width - childAt.getRight());
                        } else {
                            f2 = -childAt.getLeft();
                        }
                        childAt.setPivotX(f2);
                        childAt.setPivotY(-childAt.getTop());
                        if (z3) {
                            f3 = 1.0f - lerp;
                        } else {
                            f3 = 1.0f;
                        }
                        if (lerp2 != 0.0f) {
                            f4 = (f10 / lerp2) * f3;
                        } else {
                            f4 = 1.0f;
                        }
                        childAt.setScaleX(f3);
                        childAt.setScaleY(f4);
                    }
                }
            }
        }
    }
}
