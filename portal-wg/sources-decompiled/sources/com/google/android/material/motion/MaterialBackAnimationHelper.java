package com.google.android.material.motion;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import androidx.activity.BackEventCompat;
import androidx.core.view.animation.PathInterpolatorCompat$Api21Impl;
import androidx.fragment.app.FragmentKt;
import com.portal.wg.lite.R;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class MaterialBackAnimationHelper {
    public BackEventCompat backEvent;
    public final int cancelDuration;
    public final int hideDurationMax;
    public final int hideDurationMin;
    public final TimeInterpolator progressInterpolator;
    public final View view;

    public MaterialBackAnimationHelper(View view) {
        this.view = view;
        Context context = view.getContext();
        this.progressInterpolator = FragmentKt.resolveThemeInterpolator(context, R.attr.motionEasingStandardDecelerateInterpolator, PathInterpolatorCompat$Api21Impl.createPathInterpolator(0.0f, 0.0f, 0.0f, 1.0f));
        this.hideDurationMax = FragmentKt.resolveThemeDuration(context, R.attr.motionDurationMedium2, 300);
        this.hideDurationMin = FragmentKt.resolveThemeDuration(context, R.attr.motionDurationShort3, 150);
        this.cancelDuration = FragmentKt.resolveThemeDuration(context, R.attr.motionDurationShort2, 100);
    }
}
