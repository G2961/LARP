package com.portal.wg.lite.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class MatrixRainView extends View {
    public float cellH;
    public float cellW;
    public float[][] charAlpha;
    public char[][] charBuffer;
    public final char[] chars;
    public final Choreographer choreographer;
    public int columns;
    public float deltaMs;
    public float[] dropSpeeds;
    public float[] drops;
    public final ViewDataBinding.AnonymousClass8 frameCallback;
    public boolean isHacker;
    public long lastFrameNanos;
    public final Paint overlayPaint;
    public final Paint paint;
    public int rainAlpha;
    public int rainColor;
    public final char[] singleChar;
    public final long targetIntervalNs;
    public int trailLen;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatrixRainView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        this.paint = paint;
        Paint paint2 = new Paint(1);
        this.overlayPaint = paint2;
        this.drops = new float[0];
        this.dropSpeeds = new float[0];
        this.charBuffer = new char[0];
        this.charAlpha = new float[0];
        this.rainColor = -1;
        this.rainAlpha = 16;
        this.trailLen = 7;
        this.choreographer = Choreographer.getInstance();
        this.targetIntervalNs = 33000000L;
        this.frameCallback = new ViewDataBinding.AnonymousClass8(1, this);
        this.deltaMs = 33.0f;
        this.singleChar = new char[1];
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789@#$%^&*!?|<>/\\".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        this.chars = charArray;
        paint.setTypeface(Typeface.MONOSPACE);
        paint2.setTextAlign(Paint.Align.CENTER);
        setClickable(false);
        setFocusable(false);
        setImportantForAccessibility(2);
        applyTheme();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void applyTheme() {
        boolean z;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String string = context.getSharedPreferences("portal_theme_prefs", 0).getString("app_theme", "amoled");
        if (string == null) {
            string = "amoled";
        }
        Log.d("PortalWG/Theme", "getTheme() = ".concat(string));
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        if ((getContext().getResources().getConfiguration().uiMode & 48) == 32) {
            z = true;
        } else {
            z = false;
        }
        int hashCode = string.hashCode();
        int i = 6;
        int i2 = 35;
        int i3 = -1;
        Paint paint = this.paint;
        switch (hashCode) {
            case -1413862040:
                if (string.equals("amoled")) {
                    this.rainColor = -1;
                    this.rainAlpha = 35;
                    this.isHacker = false;
                    this.trailLen = 6;
                    paint.setTextSize(displayMetrics.density * 12.0f);
                    break;
                }
                if (!z) {
                    i3 = Color.rgb(0, 55, 0);
                }
                this.rainColor = i3;
                if (!z) {
                    i2 = 8;
                }
                this.rainAlpha = i2;
                this.isHacker = false;
                if (!z) {
                    i = 5;
                }
                this.trailLen = i;
                paint.setTextSize(displayMetrics.density * 12.0f);
                break;
            case -1224898674:
                if (string.equals("hacker")) {
                    this.rainColor = Color.rgb(0, 255, 65);
                    this.rainAlpha = 50;
                    this.isHacker = true;
                    this.trailLen = 10;
                    paint.setTextSize(displayMetrics.density * 13.0f);
                    break;
                }
                if (!z) {
                }
                this.rainColor = i3;
                if (!z) {
                }
                this.rainAlpha = i2;
                this.isHacker = false;
                if (!z) {
                }
                this.trailLen = i;
                paint.setTextSize(displayMetrics.density * 12.0f);
                break;
            case 98436988:
                if (string.equals("glass")) {
                    this.rainColor = Color.rgb(20, 80, 200);
                    this.rainAlpha = 8;
                    this.isHacker = false;
                    this.trailLen = 5;
                    paint.setTextSize(displayMetrics.density * 12.0f);
                    break;
                }
                if (!z) {
                }
                this.rainColor = i3;
                if (!z) {
                }
                this.rainAlpha = i2;
                this.isHacker = false;
                if (!z) {
                }
                this.trailLen = i;
                paint.setTextSize(displayMetrics.density * 12.0f);
                break;
            case 113101865:
                if (string.equals("white")) {
                    this.rainColor = Color.rgb(0, 70, 0);
                    this.rainAlpha = 9;
                    this.isHacker = false;
                    this.trailLen = 5;
                    paint.setTextSize(displayMetrics.density * 12.0f);
                    break;
                }
                if (!z) {
                }
                this.rainColor = i3;
                if (!z) {
                }
                this.rainAlpha = i2;
                this.isHacker = false;
                if (!z) {
                }
                this.trailLen = i;
                paint.setTextSize(displayMetrics.density * 12.0f);
                break;
            default:
                if (!z) {
                }
                this.rainColor = i3;
                if (!z) {
                }
                this.rainAlpha = i2;
                this.isHacker = false;
                if (!z) {
                }
                this.trailLen = i;
                paint.setTextSize(displayMetrics.density * 12.0f);
                break;
        }
        this.cellW = paint.getTextSize() * 1.2f;
        this.cellH = paint.getTextSize() * 1.4f;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.lastFrameNanos = 0L;
        this.choreographer.postFrameCallback(this.frameCallback);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.choreographer.removeFrameCallback(this.frameCallback);
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0143 A[LOOP:2: B:33:0x0080->B:39:0x0143, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0151 A[EDGE_INSN: B:40:0x0151->B:41:0x0151 BREAK  A[LOOP:2: B:33:0x0080->B:39:0x0143], SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float[] fArr;
        float f;
        char[] cArr;
        float[] fArr2;
        int i;
        int i2;
        float f2;
        int i3;
        float f3;
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        super.onDraw(canvas);
        if (this.columns != 0) {
            float f4 = 0.0f;
            if (this.cellH != 0.0f && getWidth() != 0 && getHeight() != 0) {
                float f5 = this.deltaMs;
                int height = (int) (getHeight() / this.cellH);
                int i4 = this.columns;
                int i5 = 0;
                while (i5 < i4) {
                    float f6 = i5 * this.cellW;
                    float f7 = this.drops[i5];
                    char[] cArr2 = (char[]) ArraysKt.getOrNull(i5, this.charBuffer);
                    if (cArr2 == null || (fArr = (float[]) ArraysKt.getOrNull(i5, this.charAlpha)) == null) {
                        f = f4;
                    } else {
                        float f8 = 0.022f * f5;
                        int length = fArr.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            float f9 = fArr[i6];
                            if (f9 > f4) {
                                float f10 = f9 - f8;
                                if (f10 < f4) {
                                    f10 = f4;
                                }
                                fArr[i6] = f10;
                            }
                        }
                        float f11 = f5 * 0.09f;
                        int i7 = this.trailLen;
                        if (i7 >= 0) {
                            int i8 = 0;
                            while (true) {
                                int i9 = (int) (f7 - i8);
                                if (i9 >= 0) {
                                    f = f4;
                                    if (i9 >= cArr2.length) {
                                        cArr = cArr2;
                                        fArr2 = fArr;
                                        i = i7;
                                        i2 = i8;
                                    } else {
                                        float f12 = i9 * this.cellH;
                                        if (f12 < f || f12 > getHeight()) {
                                            cArr = cArr2;
                                            fArr2 = fArr;
                                            i = i7;
                                        } else {
                                            if (i8 == 0) {
                                                float f13 = this.rainAlpha;
                                                if (this.isHacker) {
                                                    f3 = 2.5f;
                                                } else {
                                                    f3 = 1.8f;
                                                }
                                                f2 = f13 * f3;
                                                if (f2 > 255.0f) {
                                                    f2 = 255.0f;
                                                }
                                            } else {
                                                f2 = (((r14 - i8) + 1.0f) * this.rainAlpha) / (this.trailLen + 1.0f);
                                            }
                                            float f14 = fArr[i9];
                                            if (f14 < f2) {
                                                float f15 = f14 + f11;
                                                if (f15 <= f2) {
                                                    f2 = f15;
                                                }
                                                fArr[i9] = f2;
                                            }
                                            int i10 = (int) fArr[i9];
                                            if (i10 > 1) {
                                                int i11 = this.rainColor;
                                                Paint paint = this.paint;
                                                paint.setColor(i11);
                                                paint.setAlpha(i10);
                                                char c = cArr2[i9];
                                                cArr = cArr2;
                                                char[] cArr3 = this.singleChar;
                                                cArr3[0] = c;
                                                i2 = i8;
                                                i3 = i9;
                                                i = i7;
                                                fArr2 = fArr;
                                                canvas2 = canvas;
                                                canvas2.drawText(cArr3, 0, 1, f6, f12, paint);
                                            } else {
                                                canvas2 = canvas;
                                                cArr = cArr2;
                                                fArr2 = fArr;
                                                i = i7;
                                                i2 = i8;
                                                i3 = i9;
                                            }
                                            if (i2 == 0) {
                                                Random.Default r2 = Random.Default;
                                                if (r2.nextInt(80) == 0) {
                                                    char[] cArr4 = this.chars;
                                                    cArr[i3] = cArr4[r2.nextInt(cArr4.length)];
                                                }
                                            }
                                        }
                                    }
                                    if (i2 != i) {
                                        break;
                                    }
                                    i8 = i2 + 1;
                                    cArr2 = cArr;
                                    i7 = i;
                                    f4 = f;
                                    fArr = fArr2;
                                } else {
                                    cArr = cArr2;
                                    fArr2 = fArr;
                                    i = i7;
                                    f = f4;
                                }
                                i2 = i8;
                                if (i2 != i) {
                                }
                            }
                        } else {
                            f = f4;
                        }
                        float[] fArr3 = this.drops;
                        float f16 = (this.dropSpeeds[i5] * f5 * 0.01f) + fArr3[i5];
                        fArr3[i5] = f16;
                        if (f16 > this.trailLen + height + 10) {
                            fArr3[i5] = -Random.Default.nextInt(30);
                            this.dropSpeeds[i5] = (Random.defaultRandom.getImpl().nextFloat() * 0.3f) + 0.3f;
                        }
                    }
                    i5++;
                    f4 = f;
                }
                float width = getWidth() / 2.0f;
                float height2 = getHeight() / 2.0f;
                DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
                int i12 = this.rainAlpha;
                int i13 = (int) (i12 * 0.5f);
                if (i13 < 3) {
                    i13 = 3;
                }
                if (i13 <= i12) {
                    i12 = i13;
                }
                int i14 = this.rainColor;
                Paint paint2 = this.overlayPaint;
                paint2.setColor(i14);
                paint2.setAlpha(i12);
                Typeface typeface = Typeface.MONOSPACE;
                paint2.setTypeface(Typeface.create(typeface, 1));
                paint2.setTextSize(displayMetrics.density * 20.0f);
                canvas2.drawText("STR BYPASS", width, height2 - (displayMetrics.density * 16.0f), paint2);
                paint2.setTypeface(typeface);
                paint2.setTextSize(displayMetrics.density * 10.0f);
                canvas2.drawText("https://t.me/STR_BYPASS", width, (displayMetrics.density * 6.0f) + height2, paint2);
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        super.onSizeChanged(i, i2, i3, i4);
        if (this.cellW <= 0.0f) {
            applyTheme();
        }
        float f = this.cellW;
        int i6 = 1;
        if (f > 0.0f) {
            i5 = ((int) (i / f)) + 1;
        } else {
            i5 = 0;
        }
        this.columns = i5;
        if (i5 > 0 && this.cellH > 0.0f) {
            int height = (int) (getHeight() / this.cellH);
            if (height < 1) {
                height = 1;
            }
            int i7 = this.columns;
            float[] fArr = new float[i7];
            for (int i8 = 0; i8 < i7; i8++) {
                fArr[i8] = -Random.Default.nextInt(height + 12);
            }
            this.drops = fArr;
            int i9 = this.columns;
            float[] fArr2 = new float[i9];
            for (int i10 = 0; i10 < i9; i10++) {
                Random.Default r2 = Random.Default;
                fArr2[i10] = (Random.defaultRandom.getImpl().nextFloat() * 0.3f) + 0.3f;
            }
            this.dropSpeeds = fArr2;
        }
        if (this.columns > 0 && this.cellH > 0.0f) {
            int height2 = (int) (getHeight() / this.cellH);
            if (height2 >= 1) {
                i6 = height2;
            }
            int i11 = i6 + this.trailLen + 8;
            int i12 = this.columns;
            char[][] cArr = new char[i12];
            for (int i13 = 0; i13 < i12; i13++) {
                char[] cArr2 = new char[i11];
                for (int i14 = 0; i14 < i11; i14++) {
                    Random.Default r4 = Random.Default;
                    char[] cArr3 = this.chars;
                    cArr2[i14] = cArr3[r4.nextInt(cArr3.length)];
                }
                cArr[i13] = cArr2;
            }
            this.charBuffer = cArr;
            int i15 = this.columns;
            float[][] fArr3 = new float[i15];
            for (int i16 = 0; i16 < i15; i16++) {
                float[] fArr4 = new float[i11];
                for (int i17 = 0; i17 < i11; i17++) {
                    fArr4[i17] = 0.0f;
                }
                fArr3[i16] = fArr4;
            }
            this.charAlpha = fArr3;
        }
    }
}
