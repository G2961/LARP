package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;
import androidx.cardview.widget.RoundRectDrawable;
import androidx.cardview.widget.RoundRectDrawableWithShadow;
import androidx.core.graphics.drawable.DrawableCompat$Api21Impl;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentKt;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.portal.wg.lite.crypto.KeyPair;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class MaterialCardView extends CardView implements Checkable, Shapeable {
    public static final int[] CHECKABLE_STATE_SET = {R.attr.state_checkable};
    public static final int[] CHECKED_STATE_SET = {R.attr.state_checked};
    public final MaterialCardViewHelper cardViewHelper;
    public boolean checked;
    public final boolean isParentCardViewDoneInitializing;

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, com.portal.wg.lite.R.attr.materialCardViewStyle, com.portal.wg.lite.R.style.Widget_MaterialComponents_CardView), attributeSet);
        float f;
        this.checked = false;
        this.isParentCardViewDoneInitializing = true;
        TypedArray obtainStyledAttributes = ViewUtils.obtainStyledAttributes(getContext(), attributeSet, R$styleable.MaterialCardView, com.portal.wg.lite.R.attr.materialCardViewStyle, com.portal.wg.lite.R.style.Widget_MaterialComponents_CardView, new int[0]);
        MaterialCardViewHelper materialCardViewHelper = new MaterialCardViewHelper(this, attributeSet);
        this.cardViewHelper = materialCardViewHelper;
        ColorStateList colorStateList = ((RoundRectDrawable) ((Drawable) this.mCardViewDelegate.privateKey)).mBackground;
        MaterialShapeDrawable materialShapeDrawable = materialCardViewHelper.bgDrawable;
        materialShapeDrawable.setFillColor(colorStateList);
        Rect rect = this.mContentPadding;
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        Rect rect2 = materialCardViewHelper.userContentPadding;
        rect2.set(i, i2, i3, i4);
        MaterialCardView materialCardView = materialCardViewHelper.materialCardView;
        boolean z = materialCardView.mPreventCornerOverlap;
        KeyPair keyPair = materialCardView.mCardViewDelegate;
        float f2 = 0.0f;
        if ((z && !materialShapeDrawable.drawableState.shapeAppearanceModel.isRoundRect(materialShapeDrawable.getBoundsAsRectF$1())) || materialCardViewHelper.shouldAddCornerPaddingOutsideCardBackground()) {
            f = materialCardViewHelper.calculateActualCornerPadding();
        } else {
            f = 0.0f;
        }
        if (materialCardView.mPreventCornerOverlap && materialCardView.mCompatPadding) {
            f2 = (float) ((1.0d - MaterialCardViewHelper.COS_45) * ((RoundRectDrawable) ((Drawable) keyPair.privateKey)).mRadius);
        }
        int i5 = (int) (f - f2);
        materialCardView.mContentPadding.set(rect2.left + i5, rect2.top + i5, rect2.right + i5, rect2.bottom + i5);
        if (!((CardView) keyPair.publicKey).mCompatPadding) {
            keyPair.setShadowPadding(0, 0, 0, 0);
        } else {
            RoundRectDrawable roundRectDrawable = (RoundRectDrawable) ((Drawable) keyPair.privateKey);
            float f3 = roundRectDrawable.mPadding;
            float f4 = roundRectDrawable.mRadius;
            int ceil = (int) Math.ceil(RoundRectDrawableWithShadow.calculateHorizontalPadding(f3, f4, r4.mPreventCornerOverlap));
            int ceil2 = (int) Math.ceil(RoundRectDrawableWithShadow.calculateVerticalPadding(f3, f4, ((CardView) keyPair.publicKey).mPreventCornerOverlap));
            keyPair.setShadowPadding(ceil, ceil2, ceil, ceil2);
        }
        ColorStateList colorStateList2 = FragmentKt.getColorStateList(materialCardView.getContext(), obtainStyledAttributes, 11);
        materialCardViewHelper.strokeColor = colorStateList2;
        if (colorStateList2 == null) {
            materialCardViewHelper.strokeColor = ColorStateList.valueOf(-1);
        }
        materialCardViewHelper.strokeWidth = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        boolean z2 = obtainStyledAttributes.getBoolean(0, false);
        materialCardViewHelper.checkable = z2;
        materialCardView.setLongClickable(z2);
        materialCardViewHelper.checkedIconTint = FragmentKt.getColorStateList(materialCardView.getContext(), obtainStyledAttributes, 6);
        Drawable drawable = FragmentKt.getDrawable(materialCardView.getContext(), obtainStyledAttributes, 2);
        if (drawable != null) {
            Drawable mutate = drawable.mutate();
            materialCardViewHelper.checkedIcon = mutate;
            DrawableCompat$Api21Impl.setTintList(mutate, materialCardViewHelper.checkedIconTint);
            materialCardViewHelper.setChecked(materialCardView.checked, false);
        } else {
            materialCardViewHelper.checkedIcon = MaterialCardViewHelper.CHECKED_ICON_NONE;
        }
        LayerDrawable layerDrawable = materialCardViewHelper.clickableForegroundDrawable;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(com.portal.wg.lite.R.id.mtrl_card_checked_layer_id, materialCardViewHelper.checkedIcon);
        }
        materialCardViewHelper.checkedIconSize = obtainStyledAttributes.getDimensionPixelSize(5, 0);
        materialCardViewHelper.checkedIconMargin = obtainStyledAttributes.getDimensionPixelSize(4, 0);
        materialCardViewHelper.checkedIconGravity = obtainStyledAttributes.getInteger(3, 8388661);
        ColorStateList colorStateList3 = FragmentKt.getColorStateList(materialCardView.getContext(), obtainStyledAttributes, 7);
        materialCardViewHelper.rippleColor = colorStateList3;
        if (colorStateList3 == null) {
            materialCardViewHelper.rippleColor = ColorStateList.valueOf(FragmentKt.getColor(materialCardView, com.portal.wg.lite.R.attr.colorControlHighlight));
        }
        ColorStateList colorStateList4 = FragmentKt.getColorStateList(materialCardView.getContext(), obtainStyledAttributes, 1);
        colorStateList4 = colorStateList4 == null ? ColorStateList.valueOf(0) : colorStateList4;
        MaterialShapeDrawable materialShapeDrawable2 = materialCardViewHelper.foregroundContentDrawable;
        materialShapeDrawable2.setFillColor(colorStateList4);
        RippleDrawable rippleDrawable = materialCardViewHelper.rippleDrawable;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(materialCardViewHelper.rippleColor);
        }
        materialShapeDrawable.setElevation(((CardView) materialCardView.mCardViewDelegate.publicKey).getElevation());
        float f5 = materialCardViewHelper.strokeWidth;
        ColorStateList colorStateList5 = materialCardViewHelper.strokeColor;
        materialShapeDrawable2.drawableState.strokeWidth = f5;
        materialShapeDrawable2.invalidateSelf();
        MaterialShapeDrawable.MaterialShapeDrawableState materialShapeDrawableState = materialShapeDrawable2.drawableState;
        if (materialShapeDrawableState.strokeColor != colorStateList5) {
            materialShapeDrawableState.strokeColor = colorStateList5;
            materialShapeDrawable2.onStateChange(materialShapeDrawable2.getState());
        }
        super.setBackgroundDrawable(materialCardViewHelper.insetDrawable(materialShapeDrawable));
        Drawable clickableForeground = materialCardViewHelper.shouldUseClickableForeground() ? materialCardViewHelper.getClickableForeground() : materialShapeDrawable2;
        materialCardViewHelper.fgDrawable = clickableForeground;
        materialCardView.setForeground(materialCardViewHelper.insetDrawable(clickableForeground));
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.checked;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialCardViewHelper materialCardViewHelper = this.cardViewHelper;
        materialCardViewHelper.updateClickable();
        FragmentKt.setParentAbsoluteElevation(this, materialCardViewHelper.bgDrawable);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 3);
        MaterialCardViewHelper materialCardViewHelper = this.cardViewHelper;
        if (materialCardViewHelper != null && materialCardViewHelper.checkable) {
            View.mergeDrawableStates(onCreateDrawableState, CHECKABLE_STATE_SET);
        }
        if (this.checked) {
            View.mergeDrawableStates(onCreateDrawableState, CHECKED_STATE_SET);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(this.checked);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        MaterialCardViewHelper materialCardViewHelper = this.cardViewHelper;
        if (materialCardViewHelper != null && materialCardViewHelper.checkable) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setCheckable(z);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.checked);
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        float f;
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        MaterialCardViewHelper materialCardViewHelper = this.cardViewHelper;
        MaterialCardView materialCardView = materialCardViewHelper.materialCardView;
        if (materialCardViewHelper.clickableForegroundDrawable != null) {
            if (materialCardView.mCompatPadding) {
                float f2 = ((RoundRectDrawable) ((Drawable) materialCardView.mCardViewDelegate.privateKey)).mPadding * 1.5f;
                float f3 = 0.0f;
                if (materialCardViewHelper.shouldAddCornerPaddingOutsideCardBackground()) {
                    f = materialCardViewHelper.calculateActualCornerPadding();
                } else {
                    f = 0.0f;
                }
                i3 = (int) Math.ceil((f2 + f) * 2.0f);
                float f4 = ((RoundRectDrawable) ((Drawable) materialCardViewHelper.materialCardView.mCardViewDelegate.privateKey)).mPadding;
                if (materialCardViewHelper.shouldAddCornerPaddingOutsideCardBackground()) {
                    f3 = materialCardViewHelper.calculateActualCornerPadding();
                }
                i4 = (int) Math.ceil((f4 + f3) * 2.0f);
            } else {
                i3 = 0;
                i4 = 0;
            }
            int i11 = materialCardViewHelper.checkedIconGravity;
            if ((i11 & 8388613) == 8388613) {
                i5 = ((measuredWidth - materialCardViewHelper.checkedIconMargin) - materialCardViewHelper.checkedIconSize) - i4;
            } else {
                i5 = materialCardViewHelper.checkedIconMargin;
            }
            if ((i11 & 80) == 80) {
                i6 = materialCardViewHelper.checkedIconMargin;
            } else {
                i6 = ((measuredHeight - materialCardViewHelper.checkedIconMargin) - materialCardViewHelper.checkedIconSize) - i3;
            }
            int i12 = i6;
            if ((i11 & 8388613) == 8388613) {
                i7 = materialCardViewHelper.checkedIconMargin;
            } else {
                i7 = ((measuredWidth - materialCardViewHelper.checkedIconMargin) - materialCardViewHelper.checkedIconSize) - i4;
            }
            if ((i11 & 80) == 80) {
                i8 = ((measuredHeight - materialCardViewHelper.checkedIconMargin) - materialCardViewHelper.checkedIconSize) - i3;
            } else {
                i8 = materialCardViewHelper.checkedIconMargin;
            }
            int i13 = i8;
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            if (ViewCompat.Api17Impl.getLayoutDirection(materialCardView) == 1) {
                i10 = i7;
                i9 = i5;
            } else {
                i9 = i7;
                i10 = i5;
            }
            materialCardViewHelper.clickableForegroundDrawable.setLayerInset(2, i10, i13, i9, i12);
        }
    }

    @Override // android.view.View
    public final void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public final void setBackgroundDrawable(Drawable drawable) {
        if (this.isParentCardViewDoneInitializing) {
            MaterialCardViewHelper materialCardViewHelper = this.cardViewHelper;
            if (!materialCardViewHelper.isBackgroundOverwritten) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                materialCardViewHelper.isBackgroundOverwritten = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Checkable
    public final void setChecked(boolean z) {
        if (this.checked != z) {
            toggle();
        }
    }

    @Override // android.view.View
    public final void setClickable(boolean z) {
        super.setClickable(z);
        MaterialCardViewHelper materialCardViewHelper = this.cardViewHelper;
        if (materialCardViewHelper != null) {
            materialCardViewHelper.updateClickable();
        }
    }

    @Override // com.google.android.material.shape.Shapeable
    public final void setShapeAppearanceModel(ShapeAppearanceModel shapeAppearanceModel) {
        RectF rectF = new RectF();
        MaterialCardViewHelper materialCardViewHelper = this.cardViewHelper;
        rectF.set(materialCardViewHelper.bgDrawable.getBounds());
        setClipToOutline(shapeAppearanceModel.isRoundRect(rectF));
        materialCardViewHelper.setShapeAppearanceModel(shapeAppearanceModel);
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        RippleDrawable rippleDrawable;
        MaterialCardViewHelper materialCardViewHelper = this.cardViewHelper;
        if (materialCardViewHelper != null && materialCardViewHelper.checkable && isEnabled()) {
            this.checked = !this.checked;
            refreshDrawableState();
            if (Build.VERSION.SDK_INT > 26 && (rippleDrawable = materialCardViewHelper.rippleDrawable) != null) {
                Rect bounds = rippleDrawable.getBounds();
                int i = bounds.bottom;
                materialCardViewHelper.rippleDrawable.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
                materialCardViewHelper.rippleDrawable.setBounds(bounds.left, bounds.top, bounds.right, i);
            }
            materialCardViewHelper.setChecked(this.checked, true);
        }
    }
}
