package com.google.android.material.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentKt;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.portal.wg.lite.R;
import com.portal.wg.lite.activity.SettingsActivity$SettingsFragment$onCreatePreferences$5$1$$ExternalSyntheticLambda0;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class MaterialAlertDialogBuilder extends AlertDialog.Builder {
    public final MaterialShapeDrawable background;
    public final Rect backgroundInsets;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialAlertDialogBuilder(Context context) {
        super(r6, r15);
        int i;
        int i2;
        int i3;
        TypedValue resolve = FragmentKt.resolve(context, R.attr.materialAlertDialogTheme);
        if (resolve == null) {
            i = 0;
        } else {
            i = resolve.data;
        }
        Context wrap = MaterialThemeOverlay.wrap(context, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        wrap = i != 0 ? new ContextThemeWrapper(wrap, i) : wrap;
        TypedValue resolve2 = FragmentKt.resolve(context, R.attr.materialAlertDialogTheme);
        if (resolve2 == null) {
            i2 = 0;
        } else {
            i2 = resolve2.data;
        }
        android.view.ContextThemeWrapper contextThemeWrapper = ((AlertController.AlertParams) this.P).mContext;
        Resources.Theme theme = contextThemeWrapper.getTheme();
        ViewUtils.checkCompatibleTheme(contextThemeWrapper, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int[] iArr = R$styleable.MaterialAlertDialog;
        ViewUtils.checkTextAppearance(contextThemeWrapper, null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents, new int[0]);
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(2, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_start));
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(3, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_top));
        int dimensionPixelSize3 = obtainStyledAttributes.getDimensionPixelSize(1, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_end));
        int dimensionPixelSize4 = obtainStyledAttributes.getDimensionPixelSize(0, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_bottom));
        obtainStyledAttributes.recycle();
        if (contextThemeWrapper.getResources().getConfiguration().getLayoutDirection() == 1) {
            dimensionPixelSize3 = dimensionPixelSize;
            dimensionPixelSize = dimensionPixelSize3;
        }
        this.backgroundInsets = new Rect(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
        TypedValue resolveTypedValueOrThrow = FragmentKt.resolveTypedValueOrThrow(contextThemeWrapper, R.attr.colorSurface, MaterialAlertDialogBuilder.class.getCanonicalName());
        int i4 = resolveTypedValueOrThrow.resourceId;
        if (i4 != 0) {
            i3 = ContextCompat.Api23Impl.getColor(contextThemeWrapper, i4);
        } else {
            i3 = resolveTypedValueOrThrow.data;
        }
        TypedArray obtainStyledAttributes2 = contextThemeWrapper.obtainStyledAttributes(null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int color = obtainStyledAttributes2.getColor(4, i3);
        obtainStyledAttributes2.recycle();
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(contextThemeWrapper, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        materialShapeDrawable.initializeElevationOverlay(contextThemeWrapper);
        materialShapeDrawable.setFillColor(ColorStateList.valueOf(color));
        if (Build.VERSION.SDK_INT >= 28) {
            TypedValue typedValue = new TypedValue();
            theme.resolveAttribute(android.R.attr.dialogCornerRadius, typedValue, true);
            float dimension = typedValue.getDimension(((AlertController.AlertParams) this.P).mContext.getResources().getDisplayMetrics());
            if (typedValue.type == 5 && dimension >= 0.0f) {
                ShapeAppearanceModel builder = materialShapeDrawable.drawableState.shapeAppearanceModel.toBuilder();
                builder.topLeftCornerSize = new AbsoluteCornerSize(dimension);
                builder.topRightCornerSize = new AbsoluteCornerSize(dimension);
                builder.bottomRightCornerSize = new AbsoluteCornerSize(dimension);
                builder.bottomLeftCornerSize = new AbsoluteCornerSize(dimension);
                materialShapeDrawable.setShapeAppearanceModel(builder.build());
            }
        }
        this.background = materialShapeDrawable;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog create() {
        AlertDialog create = super.create();
        Window window = create.getWindow();
        View decorView = window.getDecorView();
        MaterialShapeDrawable materialShapeDrawable = this.background;
        if (materialShapeDrawable != null) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            materialShapeDrawable.setElevation(ViewCompat.Api21Impl.getElevation(decorView));
        }
        Rect rect = this.backgroundInsets;
        window.setBackgroundDrawable(new InsetDrawable((Drawable) materialShapeDrawable, rect.left, rect.top, rect.right, rect.bottom));
        decorView.setOnTouchListener(new InsetDialogOnTouchListener(create, rect));
        return create;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final void setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.setPositiveButton((CharSequence) null, (DialogInterface.OnClickListener) null);
    }

    public final void setPositiveButton(String str, SettingsActivity$SettingsFragment$onCreatePreferences$5$1$$ExternalSyntheticLambda0 settingsActivity$SettingsFragment$onCreatePreferences$5$1$$ExternalSyntheticLambda0) {
        super.setPositiveButton((CharSequence) str, (DialogInterface.OnClickListener) settingsActivity$SettingsFragment$onCreatePreferences$5$1$$ExternalSyntheticLambda0);
    }
}
