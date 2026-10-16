package com.google.zxing.aztec.detector;

import androidx.fragment.app.FragmentKt;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.aztec.AztecDetectorResult;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.PerspectiveTransform;
import com.google.zxing.common.detector.WhiteRectangleDetector;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.qrcode.decoder.Version;
import kotlinx.coroutines.flow.SafeFlow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Detector {
    public static final int[] EXPECTED_CORNER_BITS = {3808, 476, 2107, 1799};
    public boolean compact;
    public final BitMatrix image;
    public int nbCenterLayers;
    public int nbDataBlocks;
    public int nbLayers;
    public int shift;

    public Detector(BitMatrix bitMatrix) {
        this.image = bitMatrix;
    }

    public static ResultPoint[] expandSquare(ResultPoint[] resultPointArr, int i, int i2) {
        float f = i2 / (i * 2.0f);
        ResultPoint resultPoint = resultPointArr[0];
        float f2 = resultPoint.x;
        ResultPoint resultPoint2 = resultPointArr[2];
        float f3 = resultPoint2.x;
        float f4 = f2 - f3;
        float f5 = resultPoint.y;
        float f6 = resultPoint2.y;
        float f7 = f5 - f6;
        float f8 = (f2 + f3) / 2.0f;
        float f9 = (f5 + f6) / 2.0f;
        float f10 = f4 * f;
        float f11 = f7 * f;
        ResultPoint resultPoint3 = new ResultPoint(f8 + f10, f9 + f11);
        ResultPoint resultPoint4 = new ResultPoint(f8 - f10, f9 - f11);
        ResultPoint resultPoint5 = resultPointArr[1];
        float f12 = resultPoint5.x;
        ResultPoint resultPoint6 = resultPointArr[3];
        float f13 = resultPoint6.x;
        float f14 = f12 - f13;
        float f15 = resultPoint5.y;
        float f16 = resultPoint6.y;
        float f17 = f15 - f16;
        float f18 = (f12 + f13) / 2.0f;
        float f19 = (f15 + f16) / 2.0f;
        float f20 = f14 * f;
        float f21 = f * f17;
        return new ResultPoint[]{resultPoint3, new ResultPoint(f18 + f20, f19 + f21), resultPoint4, new ResultPoint(f18 - f20, f19 - f21)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AztecDetectorResult detect(boolean z) {
        ResultPoint resultPoint;
        ResultPoint resultPoint2;
        ResultPoint resultPoint3;
        ResultPoint resultPoint4;
        char c;
        ResultPoint resultPoint5;
        ResultPoint resultPoint6;
        ResultPoint resultPoint7;
        ResultPoint resultPoint8;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z2;
        int i7;
        int i8;
        long j;
        int i9;
        Version.ECB ecb;
        BitMatrix bitMatrix = this.image;
        int i10 = -1;
        int i11 = 1;
        int i12 = 0;
        try {
            ResultPoint[] detect = new WhiteRectangleDetector(bitMatrix).detect();
            resultPoint3 = detect[0];
            resultPoint4 = detect[1];
            resultPoint2 = detect[2];
            resultPoint = detect[3];
        } catch (NotFoundException unused) {
            int i13 = bitMatrix.width / 2;
            int i14 = bitMatrix.height / 2;
            int i15 = i13 + 7;
            int i16 = i14 - 7;
            ResultPoint resultPoint9 = getFirstDifferent(new Version.ECB(i15, i16, 3), false, 1, -1).toResultPoint();
            int i17 = i14 + 7;
            ResultPoint resultPoint10 = getFirstDifferent(new Version.ECB(i15, i17, 3), false, 1, 1).toResultPoint();
            int i18 = i13 - 7;
            ResultPoint resultPoint11 = getFirstDifferent(new Version.ECB(i18, i17, 3), false, -1, 1).toResultPoint();
            resultPoint = getFirstDifferent(new Version.ECB(i18, i16, 3), false, -1, -1).toResultPoint();
            resultPoint2 = resultPoint11;
            resultPoint3 = resultPoint9;
            resultPoint4 = resultPoint10;
        }
        int round = FragmentKt.round((((resultPoint3.x + resultPoint.x) + resultPoint4.x) + resultPoint2.x) / 4.0f);
        int round2 = FragmentKt.round((((resultPoint3.y + resultPoint.y) + resultPoint4.y) + resultPoint2.y) / 4.0f);
        char c2 = 15;
        try {
            ResultPoint[] detect2 = new WhiteRectangleDetector(bitMatrix, 15, round, round2).detect();
            resultPoint8 = detect2[0];
            resultPoint7 = detect2[1];
            resultPoint5 = detect2[2];
            resultPoint6 = detect2[3];
            c = 3;
        } catch (NotFoundException unused2) {
            int i19 = round + 7;
            int i20 = round2 - 7;
            ResultPoint resultPoint12 = getFirstDifferent(new Version.ECB(i19, i20, 3), false, 1, -1).toResultPoint();
            int i21 = round2 + 7;
            c = 3;
            ResultPoint resultPoint13 = getFirstDifferent(new Version.ECB(i19, i21, 3), false, 1, 1).toResultPoint();
            int i22 = round - 7;
            resultPoint5 = getFirstDifferent(new Version.ECB(i22, i21, 3), false, -1, 1).toResultPoint();
            resultPoint6 = getFirstDifferent(new Version.ECB(i22, i20, 3), false, -1, -1).toResultPoint();
            resultPoint7 = resultPoint13;
            resultPoint8 = resultPoint12;
        }
        Version.ECB ecb2 = new Version.ECB(FragmentKt.round((((resultPoint8.x + resultPoint6.x) + resultPoint7.x) + resultPoint5.x) / 4.0f), FragmentKt.round((((resultPoint8.y + resultPoint6.y) + resultPoint7.y) + resultPoint5.y) / 4.0f), 3);
        this.nbCenterLayers = 1;
        boolean z3 = true;
        Version.ECB ecb3 = ecb2;
        Version.ECB ecb4 = ecb3;
        Version.ECB ecb5 = ecb4;
        while (true) {
            i = ecb5.dataCodewords;
            i2 = ecb5.count;
            i3 = ecb2.dataCodewords;
            i4 = i12;
            i5 = ecb2.count;
            char c3 = c2;
            if (this.nbCenterLayers < 9) {
                Version.ECB firstDifferent = getFirstDifferent(ecb2, z3, i11, i10);
                int i23 = firstDifferent.dataCodewords;
                int i24 = firstDifferent.count;
                Version.ECB firstDifferent2 = getFirstDifferent(ecb3, z3, i11, i11);
                Version.ECB firstDifferent3 = getFirstDifferent(ecb4, z3, i10, i11);
                Version.ECB firstDifferent4 = getFirstDifferent(ecb5, z3, i10, i10);
                int i25 = firstDifferent4.dataCodewords;
                i6 = i11;
                int i26 = firstDifferent4.count;
                boolean z4 = z3;
                if (this.nbCenterLayers > 2) {
                    double distance = (FragmentKt.distance(i26, i25, i24, i23) * this.nbCenterLayers) / (FragmentKt.distance(i2, i, i5, i3) * (this.nbCenterLayers + 2));
                    if (distance < 0.75d || distance > 1.25d) {
                        break;
                    }
                    Version.ECB ecb6 = new Version.ECB(i24 - 3, i23 + 3, 3);
                    Version.ECB ecb7 = new Version.ECB(firstDifferent2.count - 3, firstDifferent2.dataCodewords - 3, 3);
                    ecb = firstDifferent2;
                    Version.ECB ecb8 = new Version.ECB(firstDifferent3.count + 3, firstDifferent3.dataCodewords - 3, 3);
                    Version.ECB ecb9 = new Version.ECB(i26 + 3, i25 + 3, 3);
                    int color = getColor(ecb9, ecb6);
                    if (color == 0 || getColor(ecb6, ecb7) != color || getColor(ecb7, ecb8) != color || getColor(ecb8, ecb9) != color) {
                        break;
                    }
                } else {
                    ecb = firstDifferent2;
                }
                z3 = !z4;
                this.nbCenterLayers++;
                ecb4 = firstDifferent3;
                i12 = i4;
                c2 = c3;
                ecb2 = firstDifferent;
                i11 = i6;
                ecb5 = firstDifferent4;
                ecb3 = ecb;
                i10 = -1;
            } else {
                i6 = i11;
                break;
            }
        }
        int i27 = this.nbCenterLayers;
        if (i27 != 5 && i27 != 7) {
            throw NotFoundException.INSTANCE;
        }
        if (i27 == 5) {
            z2 = i6;
        } else {
            z2 = i4;
        }
        this.compact = z2;
        int i28 = i27 * 2;
        ResultPoint[] expandSquare = expandSquare(new ResultPoint[]{new ResultPoint(i5 + 0.5f, i3 - 0.5f), new ResultPoint(ecb3.count + 0.5f, ecb3.dataCodewords + 0.5f), new ResultPoint(ecb4.count - 0.5f, ecb4.dataCodewords + 0.5f), new ResultPoint(i2 - 0.5f, i - 0.5f)}, i28 - 3, i28);
        if (z) {
            ResultPoint resultPoint14 = expandSquare[i4];
            expandSquare[i4] = expandSquare[2];
            expandSquare[2] = resultPoint14;
        }
        if (isValid(expandSquare[i4]) && isValid(expandSquare[i6]) && isValid(expandSquare[2]) && isValid(expandSquare[c])) {
            int i29 = this.nbCenterLayers * 2;
            int[] iArr = {sampleLine(expandSquare[i4], expandSquare[i6], i29), sampleLine(expandSquare[i6], expandSquare[2], i29), sampleLine(expandSquare[2], expandSquare[c], i29), sampleLine(expandSquare[c], expandSquare[i4], i29)};
            int i30 = i4;
            int i31 = i30;
            while (i30 < 4) {
                int i32 = iArr[i30];
                i31 = (i31 << 3) + ((i32 >> (i29 - 2)) << 1) + (i32 & 1);
                i30++;
            }
            int i33 = ((i31 & 1) << 11) + (i31 >> 1);
            for (int i34 = i4; i34 < 4; i34++) {
                if (Integer.bitCount(EXPECTED_CORNER_BITS[i34] ^ i33) <= 2) {
                    this.shift = i34;
                    long j2 = 0;
                    int i35 = i4;
                    while (true) {
                        i7 = 10;
                        if (i35 >= 4) {
                            break;
                        }
                        int i36 = iArr[(this.shift + i35) % 4];
                        if (this.compact) {
                            j = j2 << 7;
                            i9 = (i36 >> 1) & 127;
                        } else {
                            j = j2 << 10;
                            i9 = ((i36 >> 2) & 992) + ((i36 >> 1) & 31);
                        }
                        j2 = j + i9;
                        i35++;
                    }
                    if (this.compact) {
                        i7 = 7;
                        i8 = 2;
                    } else {
                        i8 = 4;
                    }
                    int i37 = i7 - i8;
                    int[] iArr2 = new int[i7];
                    for (int i38 = i7 - 1; i38 >= 0; i38--) {
                        iArr2[i38] = ((int) j2) & 15;
                        j2 >>= 4;
                    }
                    try {
                        new SafeFlow(3, GenericGF.AZTEC_PARAM).decode(iArr2, i37);
                        int i39 = i4;
                        for (int i40 = i39; i40 < i8; i40++) {
                            i39 = (i39 << 4) + iArr2[i40];
                        }
                        if (this.compact) {
                            this.nbLayers = (i39 >> 6) + 1;
                            this.nbDataBlocks = (i39 & 63) + 1;
                        } else {
                            this.nbLayers = (i39 >> 11) + 1;
                            this.nbDataBlocks = (i39 & 2047) + 1;
                        }
                        int i41 = this.shift;
                        ResultPoint resultPoint15 = expandSquare[i41 % 4];
                        ResultPoint resultPoint16 = expandSquare[(i41 + 1) % 4];
                        ResultPoint resultPoint17 = expandSquare[(i41 + 2) % 4];
                        ResultPoint resultPoint18 = expandSquare[(i41 + 3) % 4];
                        int dimension = getDimension();
                        float f = dimension / 2.0f;
                        float f2 = this.nbCenterLayers;
                        float f3 = f - f2;
                        float f4 = f + f2;
                        return new AztecDetectorResult(FragmentKt.sampleGrid(bitMatrix, dimension, dimension, PerspectiveTransform.quadrilateralToQuadrilateral(f3, f3, f4, f3, f4, f4, f3, f4, resultPoint15.x, resultPoint15.y, resultPoint16.x, resultPoint16.y, resultPoint17.x, resultPoint17.y, resultPoint18.x, resultPoint18.y)), expandSquare(expandSquare, this.nbCenterLayers * 2, getDimension()), this.compact, this.nbDataBlocks, this.nbLayers);
                    } catch (ReedSolomonException unused3) {
                        throw NotFoundException.INSTANCE;
                    }
                }
            }
            throw NotFoundException.INSTANCE;
        }
        throw NotFoundException.INSTANCE;
    }

    public final int getColor(Version.ECB ecb, Version.ECB ecb2) {
        int i = ecb.count;
        int i2 = ecb.dataCodewords;
        float distance = FragmentKt.distance(i, i2, ecb2.count, ecb2.dataCodewords);
        float f = (r1 - i) / distance;
        float f2 = (r13 - i2) / distance;
        float f3 = i;
        float f4 = i2;
        BitMatrix bitMatrix = this.image;
        boolean z = bitMatrix.get(i, i2);
        int ceil = (int) Math.ceil(distance);
        boolean z2 = false;
        int i3 = 0;
        for (int i4 = 0; i4 < ceil; i4++) {
            f3 += f;
            f4 += f2;
            if (bitMatrix.get(FragmentKt.round(f3), FragmentKt.round(f4)) != z) {
                i3++;
            }
        }
        float f5 = i3 / distance;
        if (f5 > 0.1f && f5 < 0.9f) {
            return 0;
        }
        if (f5 <= 0.1f) {
            z2 = true;
        }
        if (z2 == z) {
            return 1;
        }
        return -1;
    }

    public final int getDimension() {
        if (this.compact) {
            return (this.nbLayers * 4) + 11;
        }
        int i = this.nbLayers;
        if (i <= 4) {
            return (i * 4) + 15;
        }
        return ((((i - 4) / 8) + 1) * 2) + (i * 4) + 15;
    }

    public final Version.ECB getFirstDifferent(Version.ECB ecb, boolean z, int i, int i2) {
        BitMatrix bitMatrix;
        int i3 = ecb.count + i;
        int i4 = ecb.dataCodewords;
        while (true) {
            i4 += i2;
            boolean isValid = isValid(i3, i4);
            bitMatrix = this.image;
            if (!isValid || bitMatrix.get(i3, i4) != z) {
                break;
            }
            i3 += i;
        }
        int i5 = i3 - i;
        int i6 = i4 - i2;
        while (isValid(i5, i6) && bitMatrix.get(i5, i6) == z) {
            i5 += i;
        }
        int i7 = i5 - i;
        while (isValid(i7, i6) && bitMatrix.get(i7, i6) == z) {
            i6 += i2;
        }
        return new Version.ECB(i7, i6 - i2, 3);
    }

    public final boolean isValid(ResultPoint resultPoint) {
        return isValid(FragmentKt.round(resultPoint.x), FragmentKt.round(resultPoint.y));
    }

    public final int sampleLine(ResultPoint resultPoint, ResultPoint resultPoint2, int i) {
        float f = resultPoint.x;
        float f2 = resultPoint.y;
        float f3 = resultPoint2.x;
        float f4 = resultPoint2.y;
        float distance = FragmentKt.distance(f, f2, f3, f4);
        float f5 = distance / i;
        float f6 = resultPoint.x;
        float f7 = ((resultPoint2.x - f6) * f5) / distance;
        float f8 = ((f4 - f2) * f5) / distance;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f9 = i3;
            if (this.image.get(FragmentKt.round((f9 * f7) + f6), FragmentKt.round((f9 * f8) + f2))) {
                i2 |= 1 << ((i - i3) - 1);
            }
        }
        return i2;
    }

    public final boolean isValid(int i, int i2) {
        if (i < 0) {
            return false;
        }
        BitMatrix bitMatrix = this.image;
        return i < bitMatrix.width && i2 > 0 && i2 < bitMatrix.height;
    }
}
