package com.portal.wg.lite.widget;

import android.animation.ObjectAnimator;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.FloatProperty;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class SlashDrawable extends Drawable {
    public static final float CORNER_RADIUS;
    public static final SlashDrawable$Companion$mSlashLengthProp$1 mSlashLengthProp;
    public float mCurrentSlashLength;
    public final Drawable mDrawable;
    public boolean mSlashed;
    public final Paint mPaint = new Paint(1);
    public final Path mPath = new Path();
    public final RectF mSlashRect = new RectF();
    public boolean mAnimationEnabled = true;

    /* JADX WARN: Type inference failed for: r0v3, types: [com.portal.wg.lite.widget.SlashDrawable$Companion$mSlashLengthProp$1, android.util.FloatProperty] */
    static {
        float f;
        if (Build.VERSION.SDK_INT < 26) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        CORNER_RADIUS = f;
        mSlashLengthProp = new FloatProperty("slashLength");
    }

    public SlashDrawable(Drawable drawable) {
        this.mDrawable = drawable;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        Matrix matrix = new Matrix();
        int width = getBounds().width();
        int height = getBounds().height();
        float f = width;
        float f2 = CORNER_RADIUS;
        float f3 = height;
        RectF rectF = this.mSlashRect;
        rectF.left = 0.40544835f * f;
        rectF.top = (-0.088781714f) * f3;
        rectF.right = 0.4820516f * f;
        rectF.bottom = (this.mCurrentSlashLength - 0.088781714f) * f3;
        Path path = this.mPath;
        path.reset();
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f2 * f, f2 * f3, direction);
        float f4 = f / 2.0f;
        float f5 = f3 / 2.0f;
        matrix.setRotate(-45.0f, f4, f5);
        path.transform(matrix);
        canvas.drawPath(path, this.mPaint);
        matrix.setRotate(45.0f, f4, f5);
        path.transform(matrix);
        matrix.setTranslate(rectF.width(), 0.0f);
        path.transform(matrix);
        path.addRoundRect(rectF, f * 1.0f, f3 * 1.0f, direction);
        matrix.setRotate(-45.0f, f4, f5);
        path.transform(matrix);
        if (Build.VERSION.SDK_INT < 26) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
        } else {
            canvas.clipOutPath(path);
        }
        this.mDrawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.mDrawable.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.mDrawable.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.mDrawable.setBounds(bounds);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.mDrawable.setAlpha(i);
        this.mPaint.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.mDrawable.setColorFilter(colorFilter);
        this.mPaint.setColorFilter(colorFilter);
    }

    public final void setSlashed(boolean z) {
        float f;
        if (this.mSlashed == z) {
            return;
        }
        this.mSlashed = z;
        float f2 = 0.0f;
        if (z) {
            f = 1.1666666f;
        } else {
            f = 0.0f;
        }
        if (!z) {
            f2 = 1.1666666f;
        }
        if (this.mAnimationEnabled) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, mSlashLengthProp, f2, f);
            ofFloat.addUpdateListener(new SlashDrawable$$ExternalSyntheticLambda0(0, this));
            ofFloat.setDuration(350L);
            ofFloat.start();
            return;
        }
        this.mCurrentSlashLength = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        super.setTint(i);
        this.mDrawable.setTint(i);
        this.mPaint.setColor(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        int i;
        super.setTintList(colorStateList);
        this.mDrawable.setTintList(colorStateList);
        if (colorStateList != null) {
            i = colorStateList.getDefaultColor();
        } else {
            i = 0;
        }
        this.mPaint.setColor(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        super.setTintMode(mode);
        this.mDrawable.setTintMode(mode);
    }
}
