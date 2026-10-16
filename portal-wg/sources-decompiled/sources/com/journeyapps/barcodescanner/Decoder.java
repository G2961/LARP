package com.journeyapps.barcodescanner;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.RGBLuminanceSource;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.HybridBinarizer;
import java.util.ArrayList;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class Decoder implements ResultPointCallback {
    public final ArrayList possibleResultPoints = new ArrayList();
    public final MultiFormatReader reader;

    public Decoder(MultiFormatReader multiFormatReader) {
        this.reader = multiFormatReader;
    }

    @Override // com.google.zxing.ResultPointCallback
    public final void foundPossibleResultPoint(ResultPoint resultPoint) {
        this.possibleResultPoints.add(resultPoint);
    }

    public BinaryBitmap toBitmap(RGBLuminanceSource rGBLuminanceSource) {
        return new BinaryBitmap(new HybridBinarizer(rGBLuminanceSource));
    }
}
