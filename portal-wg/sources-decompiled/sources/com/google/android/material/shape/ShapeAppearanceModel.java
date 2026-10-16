package com.google.android.material.shape;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.collection.internal.Lock;
import androidx.fragment.app.FragmentKt;
import com.google.android.material.R$styleable;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ShapeAppearanceModel {
    public static final RelativeCornerSize PILL = new RelativeCornerSize(0.5f);
    public Lock bottomEdge;
    public FragmentKt bottomLeftCorner;
    public CornerSize bottomLeftCornerSize;
    public FragmentKt bottomRightCorner;
    public CornerSize bottomRightCornerSize;
    public Lock leftEdge;
    public Lock rightEdge;
    public Lock topEdge;
    public FragmentKt topLeftCorner;
    public CornerSize topLeftCornerSize;
    public FragmentKt topRightCorner;
    public CornerSize topRightCornerSize;

    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.fragment.app.FragmentKt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13, types: [androidx.fragment.app.FragmentKt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14, types: [androidx.fragment.app.FragmentKt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15, types: [androidx.fragment.app.FragmentKt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v16, types: [androidx.fragment.app.FragmentKt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.fragment.app.FragmentKt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.fragment.app.FragmentKt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.fragment.app.FragmentKt, java.lang.Object] */
    public ShapeAppearanceModel(int i) {
        switch (i) {
            case 1:
                this.topLeftCorner = new Object();
                this.topRightCorner = new Object();
                this.bottomRightCorner = new Object();
                this.bottomLeftCorner = new Object();
                this.topLeftCornerSize = new AbsoluteCornerSize(0.0f);
                this.topRightCornerSize = new AbsoluteCornerSize(0.0f);
                this.bottomRightCornerSize = new AbsoluteCornerSize(0.0f);
                this.bottomLeftCornerSize = new AbsoluteCornerSize(0.0f);
                int i2 = 1;
                this.topEdge = new Lock(i2);
                this.rightEdge = new Lock(i2);
                this.bottomEdge = new Lock(i2);
                this.leftEdge = new Lock(i2);
                return;
            default:
                this.topLeftCorner = new Object();
                this.topRightCorner = new Object();
                this.bottomRightCorner = new Object();
                this.bottomLeftCorner = new Object();
                this.topLeftCornerSize = new AbsoluteCornerSize(0.0f);
                this.topRightCornerSize = new AbsoluteCornerSize(0.0f);
                this.bottomRightCornerSize = new AbsoluteCornerSize(0.0f);
                this.bottomLeftCornerSize = new AbsoluteCornerSize(0.0f);
                int i3 = 1;
                this.topEdge = new Lock(i3);
                this.rightEdge = new Lock(i3);
                this.bottomEdge = new Lock(i3);
                this.leftEdge = new Lock(i3);
                return;
        }
    }

    public static ShapeAppearanceModel builder(Context context, AttributeSet attributeSet, int i, int i2) {
        return builder(context, attributeSet, i, i2, new AbsoluteCornerSize(0));
    }

    public static CornerSize getCornerSize(TypedArray typedArray, int i, CornerSize cornerSize) {
        TypedValue peekValue = typedArray.peekValue(i);
        if (peekValue != null) {
            int i2 = peekValue.type;
            if (i2 == 5) {
                return new AbsoluteCornerSize(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new RelativeCornerSize(peekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cornerSize;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, com.google.android.material.shape.ShapeAppearanceModel] */
    public ShapeAppearanceModel build() {
        ?? obj = new Object();
        obj.topLeftCorner = this.topLeftCorner;
        obj.topRightCorner = this.topRightCorner;
        obj.bottomRightCorner = this.bottomRightCorner;
        obj.bottomLeftCorner = this.bottomLeftCorner;
        obj.topLeftCornerSize = this.topLeftCornerSize;
        obj.topRightCornerSize = this.topRightCornerSize;
        obj.bottomRightCornerSize = this.bottomRightCornerSize;
        obj.bottomLeftCornerSize = this.bottomLeftCornerSize;
        obj.topEdge = this.topEdge;
        obj.rightEdge = this.rightEdge;
        obj.bottomEdge = this.bottomEdge;
        obj.leftEdge = this.leftEdge;
        return obj;
    }

    public boolean isRoundRect(RectF rectF) {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.leftEdge.getClass().equals(Lock.class) && this.rightEdge.getClass().equals(Lock.class) && this.topEdge.getClass().equals(Lock.class) && this.bottomEdge.getClass().equals(Lock.class)) {
            z = true;
        } else {
            z = false;
        }
        float cornerSize = this.topLeftCornerSize.getCornerSize(rectF);
        if (this.topRightCornerSize.getCornerSize(rectF) == cornerSize && this.bottomLeftCornerSize.getCornerSize(rectF) == cornerSize && this.bottomRightCornerSize.getCornerSize(rectF) == cornerSize) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((this.topRightCorner instanceof RoundedCornerTreatment) && (this.topLeftCorner instanceof RoundedCornerTreatment) && (this.bottomRightCorner instanceof RoundedCornerTreatment) && (this.bottomLeftCorner instanceof RoundedCornerTreatment)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z || !z2 || !z3) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, com.google.android.material.shape.ShapeAppearanceModel] */
    public ShapeAppearanceModel toBuilder() {
        ?? obj = new Object();
        obj.topLeftCorner = this.topLeftCorner;
        obj.topRightCorner = this.topRightCorner;
        obj.bottomRightCorner = this.bottomRightCorner;
        obj.bottomLeftCorner = this.bottomLeftCorner;
        obj.topLeftCornerSize = this.topLeftCornerSize;
        obj.topRightCornerSize = this.topRightCornerSize;
        obj.bottomRightCornerSize = this.bottomRightCornerSize;
        obj.bottomLeftCornerSize = this.bottomLeftCornerSize;
        obj.topEdge = this.topEdge;
        obj.rightEdge = this.rightEdge;
        obj.bottomEdge = this.bottomEdge;
        obj.leftEdge = this.leftEdge;
        return obj;
    }

    public static ShapeAppearanceModel builder(Context context, AttributeSet attributeSet, int i, int i2, CornerSize cornerSize) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MaterialShape, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return builder(context, resourceId, resourceId2, cornerSize);
    }

    public static ShapeAppearanceModel builder(Context context, int i, int i2, CornerSize cornerSize) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i2);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(R$styleable.ShapeAppearance);
        try {
            int i3 = obtainStyledAttributes.getInt(0, 0);
            int i4 = obtainStyledAttributes.getInt(3, i3);
            int i5 = obtainStyledAttributes.getInt(4, i3);
            int i6 = obtainStyledAttributes.getInt(2, i3);
            int i7 = obtainStyledAttributes.getInt(1, i3);
            CornerSize cornerSize2 = getCornerSize(obtainStyledAttributes, 5, cornerSize);
            CornerSize cornerSize3 = getCornerSize(obtainStyledAttributes, 8, cornerSize2);
            CornerSize cornerSize4 = getCornerSize(obtainStyledAttributes, 9, cornerSize2);
            CornerSize cornerSize5 = getCornerSize(obtainStyledAttributes, 7, cornerSize2);
            CornerSize cornerSize6 = getCornerSize(obtainStyledAttributes, 6, cornerSize2);
            ShapeAppearanceModel shapeAppearanceModel = new ShapeAppearanceModel(1);
            shapeAppearanceModel.topLeftCorner = FragmentKt.createCornerTreatment(i4);
            shapeAppearanceModel.topLeftCornerSize = cornerSize3;
            shapeAppearanceModel.topRightCorner = FragmentKt.createCornerTreatment(i5);
            shapeAppearanceModel.topRightCornerSize = cornerSize4;
            shapeAppearanceModel.bottomRightCorner = FragmentKt.createCornerTreatment(i6);
            shapeAppearanceModel.bottomRightCornerSize = cornerSize5;
            shapeAppearanceModel.bottomLeftCorner = FragmentKt.createCornerTreatment(i7);
            shapeAppearanceModel.bottomLeftCornerSize = cornerSize6;
            return shapeAppearanceModel;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
