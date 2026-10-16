package com.journeyapps.barcodescanner;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.InvertedLuminanceSource;
import com.google.zxing.RGBLuminanceSource;
import com.google.zxing.common.HybridBinarizer;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class MixedDecoder extends Decoder {
    public boolean isInverted;

    @Override // com.journeyapps.barcodescanner.Decoder
    public final BinaryBitmap toBitmap(RGBLuminanceSource rGBLuminanceSource) {
        if (this.isInverted) {
            this.isInverted = false;
            return new BinaryBitmap(new HybridBinarizer(new InvertedLuminanceSource(rGBLuminanceSource)));
        }
        this.isInverted = true;
        return new BinaryBitmap(new HybridBinarizer(rGBLuminanceSource));
    }
}
