package com.google.zxing.aztec;

import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class AztecDetectorResult {
    public final BitMatrix bits;
    public final boolean compact;
    public final int nbDatablocks;
    public final int nbLayers;
    public final ResultPoint[] points;

    public AztecDetectorResult(BitMatrix bitMatrix, ResultPoint[] resultPointArr, boolean z, int i, int i2) {
        this.bits = bitMatrix;
        this.points = resultPointArr;
        this.compact = z;
        this.nbDatablocks = i;
        this.nbLayers = i2;
    }
}
