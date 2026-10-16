package com.google.android.material.elevation;

import android.content.Context;
import androidx.fragment.app.FragmentKt;
import com.portal.wg.lite.R;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ElevationOverlayProvider {
    public static final int OVERLAY_ACCENT_COLOR_ALPHA = (int) Math.round(5.1000000000000005d);
    public final int colorSurface;
    public final float displayDensity;
    public final int elevationOverlayAccentColor;
    public final int elevationOverlayColor;
    public final boolean elevationOverlayEnabled;

    public ElevationOverlayProvider(Context context) {
        boolean resolveBoolean = FragmentKt.resolveBoolean(context, R.attr.elevationOverlayEnabled, false);
        int color = FragmentKt.getColor(context, R.attr.elevationOverlayColor, 0);
        int color2 = FragmentKt.getColor(context, R.attr.elevationOverlayAccentColor, 0);
        int color3 = FragmentKt.getColor(context, R.attr.colorSurface, 0);
        float f = context.getResources().getDisplayMetrics().density;
        this.elevationOverlayEnabled = resolveBoolean;
        this.elevationOverlayColor = color;
        this.elevationOverlayAccentColor = color2;
        this.colorSurface = color3;
        this.displayDensity = f;
    }
}
