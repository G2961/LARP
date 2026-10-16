package com.google.android.material.materialswitch;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.drawable.DrawableCompat$Api21Impl;
import androidx.core.view.MenuHostHelper;
import com.google.android.material.R$styleable;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.portal.wg.lite.R;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class MaterialSwitch extends SwitchCompat {
    public static final int[] STATE_SET_WITH_ICON = {R.attr.state_with_icon};
    public int[] currentStateChecked;
    public int[] currentStateUnchecked;
    public final Drawable thumbDrawable;
    public final Drawable thumbIconDrawable;
    public final ColorStateList thumbIconTintList;
    public final ColorStateList thumbTintList;
    public final Drawable trackDecorationDrawable;
    public final ColorStateList trackDecorationTintList;
    public final Drawable trackDrawable;
    public final ColorStateList trackTintList;

    public MaterialSwitch(Context context, AttributeSet attributeSet) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, R.attr.materialSwitchStyle, R.style.Widget_Material3_CompoundButton_MaterialSwitch), attributeSet, R.attr.materialSwitchStyle);
        Context context2 = getContext();
        this.thumbDrawable = this.mThumbDrawable;
        ColorStateList colorStateList = this.mThumbTintList;
        this.thumbTintList = colorStateList;
        this.mThumbTintList = null;
        this.mHasThumbTint = true;
        applyThumbTint();
        this.trackDrawable = this.mTrackDrawable;
        ColorStateList colorStateList2 = this.mTrackTintList;
        this.trackTintList = colorStateList2;
        this.mTrackTintList = null;
        this.mHasTrackTint = true;
        applyTrackTint();
        ViewUtils.checkCompatibleTheme(context2, attributeSet, R.attr.materialSwitchStyle, R.style.Widget_Material3_CompoundButton_MaterialSwitch);
        int[] iArr = R$styleable.MaterialSwitch;
        ViewUtils.checkTextAppearance(context2, attributeSet, iArr, R.attr.materialSwitchStyle, R.style.Widget_Material3_CompoundButton_MaterialSwitch, new int[0]);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.materialSwitchStyle, R.style.Widget_Material3_CompoundButton_MaterialSwitch);
        MenuHostHelper menuHostHelper = new MenuHostHelper(context2, obtainStyledAttributes);
        this.thumbIconDrawable = menuHostHelper.getDrawable(0);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        ColorStateList colorStateList3 = menuHostHelper.getColorStateList(2);
        this.thumbIconTintList = colorStateList3;
        int i = obtainStyledAttributes.getInt(3, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        PorterDuff.Mode parseTintMode = ViewUtils.parseTintMode(i, mode);
        this.trackDecorationDrawable = menuHostHelper.getDrawable(4);
        ColorStateList colorStateList4 = menuHostHelper.getColorStateList(5);
        this.trackDecorationTintList = colorStateList4;
        PorterDuff.Mode parseTintMode2 = ViewUtils.parseTintMode(obtainStyledAttributes.getInt(6, -1), mode);
        menuHostHelper.recycle();
        this.mEnforceSwitchWidth = false;
        invalidate();
        this.thumbDrawable = DrawableUtils.createTintableMutatedDrawableIfNeeded$1(this.thumbDrawable, colorStateList, this.mThumbTintMode);
        this.thumbIconDrawable = DrawableUtils.createTintableMutatedDrawableIfNeeded$1(this.thumbIconDrawable, colorStateList3, parseTintMode);
        updateDrawableTints();
        Drawable compositeTwoLayeredDrawable = DrawableUtils.compositeTwoLayeredDrawable(this.thumbDrawable, this.thumbIconDrawable, dimensionPixelSize, dimensionPixelSize);
        Drawable drawable = this.mThumbDrawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.mThumbDrawable = compositeTwoLayeredDrawable;
        if (compositeTwoLayeredDrawable != null) {
            compositeTwoLayeredDrawable.setCallback(this);
        }
        requestLayout();
        refreshDrawableState();
        this.trackDrawable = DrawableUtils.createTintableMutatedDrawableIfNeeded$1(this.trackDrawable, colorStateList2, this.mTrackTintMode);
        this.trackDecorationDrawable = DrawableUtils.createTintableMutatedDrawableIfNeeded$1(this.trackDecorationDrawable, colorStateList4, parseTintMode2);
        updateDrawableTints();
        Drawable drawable2 = this.trackDrawable;
        if (drawable2 != null && this.trackDecorationDrawable != null) {
            drawable2 = new LayerDrawable(new Drawable[]{this.trackDrawable, this.trackDecorationDrawable});
        } else if (drawable2 == null) {
            drawable2 = this.trackDecorationDrawable;
        }
        if (drawable2 != null) {
            this.mSwitchMinWidth = drawable2.getIntrinsicWidth();
            requestLayout();
        }
        Drawable drawable3 = this.mTrackDrawable;
        if (drawable3 != null) {
            drawable3.setCallback(null);
        }
        this.mTrackDrawable = drawable2;
        if (drawable2 != null) {
            drawable2.setCallback(this);
        }
        requestLayout();
    }

    public static void setInterpolatedDrawableTintIfPossible(Drawable drawable, ColorStateList colorStateList, int[] iArr, int[] iArr2, float f) {
        if (drawable != null && colorStateList != null) {
            DrawableCompat$Api21Impl.setTint(drawable, ColorUtils.blendARGB(colorStateList.getColorForState(iArr, 0), colorStateList.getColorForState(iArr2, 0), f));
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        updateDrawableTints();
        super.invalidate();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (this.thumbIconDrawable != null) {
            View.mergeDrawableStates(onCreateDrawableState, STATE_SET_WITH_ICON);
        }
        int[] iArr = new int[onCreateDrawableState.length];
        int i2 = 0;
        for (int i3 : onCreateDrawableState) {
            if (i3 != 16842912) {
                iArr[i2] = i3;
                i2++;
            }
        }
        this.currentStateUnchecked = iArr;
        this.currentStateChecked = DrawableUtils.getCheckedState(onCreateDrawableState);
        return onCreateDrawableState;
    }

    public final void updateDrawableTints() {
        ColorStateList colorStateList = this.trackDecorationTintList;
        ColorStateList colorStateList2 = this.trackTintList;
        ColorStateList colorStateList3 = this.thumbIconTintList;
        ColorStateList colorStateList4 = this.thumbTintList;
        if (colorStateList4 != null || colorStateList3 != null || colorStateList2 != null || colorStateList != null) {
            float f = this.mThumbPosition;
            if (colorStateList4 != null) {
                setInterpolatedDrawableTintIfPossible(this.thumbDrawable, colorStateList4, this.currentStateUnchecked, this.currentStateChecked, f);
            }
            if (colorStateList3 != null) {
                setInterpolatedDrawableTintIfPossible(this.thumbIconDrawable, colorStateList3, this.currentStateUnchecked, this.currentStateChecked, f);
            }
            if (colorStateList2 != null) {
                setInterpolatedDrawableTintIfPossible(this.trackDrawable, colorStateList2, this.currentStateUnchecked, this.currentStateChecked, f);
            }
            if (colorStateList != null) {
                setInterpolatedDrawableTintIfPossible(this.trackDecorationDrawable, colorStateList, this.currentStateUnchecked, this.currentStateChecked, f);
            }
        }
    }
}
