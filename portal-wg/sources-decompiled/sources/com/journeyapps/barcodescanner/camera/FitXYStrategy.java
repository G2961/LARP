package com.journeyapps.barcodescanner.camera;

import android.graphics.Rect;
import android.util.Log;
import androidx.fragment.app.FragmentKt;
import com.journeyapps.barcodescanner.Size;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class FitXYStrategy extends FragmentKt {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ FitXYStrategy(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.fragment.app.FragmentKt
    public final float getScore(Size size, Size size2) {
        switch (this.$r8$classId) {
            case 0:
                int i = size.width;
                int i2 = size.height;
                if (i > 0 && i2 > 0) {
                    int i3 = size2.width;
                    int i4 = size2.height;
                    float f = (i * 1.0f) / i3;
                    if (f < 1.0f) {
                        f = 1.0f / f;
                    }
                    float f2 = i2;
                    float f3 = i4;
                    float f4 = (f2 * 1.0f) / f3;
                    if (f4 < 1.0f) {
                        f4 = 1.0f / f4;
                    }
                    float f5 = (1.0f / f) / f4;
                    float f6 = ((i * 1.0f) / f2) / ((i3 * 1.0f) / f3);
                    if (f6 < 1.0f) {
                        f6 = 1.0f / f6;
                    }
                    return (((1.0f / f6) / f6) / f6) * f5;
                }
                return 0.0f;
            case 1:
                if (size.width > 0 && size.height > 0) {
                    Size scaleCrop = size.scaleCrop(size2);
                    float f7 = scaleCrop.width * 1.0f;
                    float f8 = f7 / size.width;
                    if (f8 > 1.0f) {
                        f8 = (float) Math.pow(1.0f / f8, 1.1d);
                    }
                    float f9 = ((scaleCrop.height * 1.0f) / size2.height) + (f7 / size2.width);
                    return ((1.0f / f9) / f9) * f8;
                }
                return 0.0f;
            default:
                if (size.width > 0 && size.height > 0) {
                    float f10 = size.scaleFit(size2).width;
                    float f11 = (f10 * 1.0f) / size.width;
                    if (f11 > 1.0f) {
                        f11 = (float) Math.pow(1.0f / f11, 1.1d);
                    }
                    float f12 = ((size2.height * 1.0f) / r0.height) * ((size2.width * 1.0f) / f10);
                    return (((1.0f / f12) / f12) / f12) * f11;
                }
                return 0.0f;
        }
    }

    @Override // androidx.fragment.app.FragmentKt
    public final Rect scalePreview(Size size, Size size2) {
        switch (this.$r8$classId) {
            case 0:
                return new Rect(0, 0, size2.width, size2.height);
            case 1:
                Size scaleCrop = size.scaleCrop(size2);
                Log.i("CenterCropStrategy", "Preview: " + size + "; Scaled: " + scaleCrop + "; Want: " + size2);
                int i = scaleCrop.width;
                int i2 = (i - size2.width) / 2;
                int i3 = scaleCrop.height;
                int i4 = (i3 - size2.height) / 2;
                return new Rect(-i2, -i4, i - i2, i3 - i4);
            default:
                Size scaleFit = size.scaleFit(size2);
                Log.i("FitCenterStrategy", "Preview: " + size + "; Scaled: " + scaleFit + "; Want: " + size2);
                int i5 = scaleFit.width;
                int i6 = (i5 - size2.width) / 2;
                int i7 = scaleFit.height;
                int i8 = (i7 - size2.height) / 2;
                return new Rect(-i6, -i8, i5 - i6, i7 - i8);
        }
    }
}
