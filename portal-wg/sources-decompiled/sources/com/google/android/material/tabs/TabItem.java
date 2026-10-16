package com.google.android.material.tabs;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.MenuHostHelper;
import com.google.android.material.R$styleable;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class TabItem extends View {
    public final int customLayout;
    public final Drawable icon;
    public final CharSequence text;

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        MenuHostHelper obtainStyledAttributes = MenuHostHelper.obtainStyledAttributes(context, attributeSet, R$styleable.TabItem);
        TypedArray typedArray = (TypedArray) obtainStyledAttributes.mMenuProviders;
        this.text = typedArray.getText(2);
        this.icon = obtainStyledAttributes.getDrawable(0);
        this.customLayout = typedArray.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
    }
}
