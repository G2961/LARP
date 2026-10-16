package com.google.android.material.radiobutton;

import android.R;
import android.content.res.ColorStateList;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.CompoundButtonCompat$Api21Impl;
import androidx.fragment.app.FragmentKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class MaterialRadioButton extends AppCompatRadioButton {
    public static final int[][] ENABLED_CHECKED_STATES = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList materialThemeColorsTintList;
    public boolean useMaterialThemeColors;

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.useMaterialThemeColors && CompoundButtonCompat$Api21Impl.getButtonTintList(this) == null) {
            this.useMaterialThemeColors = true;
            if (this.materialThemeColorsTintList == null) {
                int color = FragmentKt.getColor(this, com.portal.wg.lite.R.attr.colorControlActivated);
                int color2 = FragmentKt.getColor(this, com.portal.wg.lite.R.attr.colorOnSurface);
                int color3 = FragmentKt.getColor(this, com.portal.wg.lite.R.attr.colorSurface);
                this.materialThemeColorsTintList = new ColorStateList(ENABLED_CHECKED_STATES, new int[]{FragmentKt.layer(color3, color, 1.0f), FragmentKt.layer(color3, color2, 0.54f), FragmentKt.layer(color3, color2, 0.38f), FragmentKt.layer(color3, color2, 0.38f)});
            }
            CompoundButtonCompat$Api21Impl.setButtonTintList(this, this.materialThemeColorsTintList);
        }
    }
}
