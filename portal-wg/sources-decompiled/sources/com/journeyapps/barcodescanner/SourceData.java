package com.journeyapps.barcodescanner;

import android.graphics.Rect;
import com.google.zxing.common.BitSource;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class SourceData {
    public Rect cropRect;
    public final BitSource data;
    public final int imageFormat;
    public boolean previewMirrored;
    public final int rotation;

    public SourceData(byte[] bArr, int i, int i2, int i3, int i4) {
        this.data = new BitSource(bArr, i, i2);
        this.rotation = i4;
        this.imageFormat = i3;
        if (i * i2 <= bArr.length) {
            return;
        }
        throw new IllegalArgumentException("Image data does not match the resolution. " + i + "x" + i2 + " > " + bArr.length);
    }
}
