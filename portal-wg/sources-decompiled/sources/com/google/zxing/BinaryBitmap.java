package com.google.zxing;

import com.google.zxing.common.BitArray;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.HybridBinarizer;
import java.lang.reflect.Array;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class BinaryBitmap {
    public final HybridBinarizer binarizer;
    public BitMatrix matrix;

    public BinaryBitmap(HybridBinarizer hybridBinarizer) {
        this.binarizer = hybridBinarizer;
    }

    public final BitMatrix getBlackMatrix() {
        int min;
        int min2;
        if (this.matrix == null) {
            HybridBinarizer hybridBinarizer = this.binarizer;
            int[] iArr = hybridBinarizer.buckets;
            BitMatrix bitMatrix = hybridBinarizer.matrix;
            if (bitMatrix == null) {
                LuminanceSource luminanceSource = hybridBinarizer.source;
                int i = luminanceSource.width;
                int i2 = luminanceSource.height;
                boolean z = true;
                int i3 = 0;
                if (i >= 40 && i2 >= 40) {
                    byte[] matrix = luminanceSource.getMatrix();
                    int i4 = i >> 3;
                    if ((i & 7) != 0) {
                        i4++;
                    }
                    int i5 = i2 >> 3;
                    if ((i2 & 7) != 0) {
                        i5++;
                    }
                    int i6 = i2 - 8;
                    int i7 = i - 8;
                    int i8 = 2;
                    int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i5, i4);
                    int i9 = 0;
                    while (true) {
                        int i10 = 8;
                        if (i9 >= i5) {
                            break;
                        }
                        boolean z2 = z;
                        int i11 = i9 << 3;
                        if (i11 > i6) {
                            i11 = i6;
                        }
                        int i12 = i3;
                        while (i3 < i4) {
                            int i13 = i8;
                            int i14 = i3 << 3;
                            if (i14 > i7) {
                                i14 = i7;
                            }
                            int i15 = (i11 * i) + i14;
                            int i16 = i12;
                            int i17 = i16;
                            int i18 = i17;
                            int i19 = 255;
                            while (i16 < i10) {
                                byte[] bArr = matrix;
                                int i20 = i11;
                                int i21 = i12;
                                int i22 = i18;
                                int i23 = i19;
                                while (i21 < i10) {
                                    int i24 = i21;
                                    int i25 = bArr[i15 + i21] & 255;
                                    i17 += i25;
                                    if (i25 < i23) {
                                        i23 = i25;
                                    }
                                    if (i25 > i22) {
                                        i22 = i25;
                                    }
                                    i21 = i24 + 1;
                                    i10 = 8;
                                }
                                if (i22 - i23 > 24) {
                                    while (true) {
                                        i16++;
                                        i15 += i;
                                        if (i16 < 8) {
                                            int i26 = i12;
                                            for (int i27 = 8; i26 < i27; i27 = 8) {
                                                i17 += bArr[i15 + i26] & 255;
                                                i26++;
                                                i23 = i23;
                                            }
                                        }
                                    }
                                }
                                i16++;
                                i15 += i;
                                i19 = i23;
                                matrix = bArr;
                                i11 = i20;
                                i10 = 8;
                                i18 = i22;
                            }
                            byte[] bArr2 = matrix;
                            int i28 = i11;
                            int i29 = i17 >> 6;
                            int i30 = i19;
                            if (i18 - i30 <= 24) {
                                i29 = i30 / 2;
                                if (i9 > 0 && i3 > 0) {
                                    int[] iArr3 = iArr2[i9 - 1];
                                    int i31 = i3 - 1;
                                    int i32 = (((iArr2[i9][i31] * 2) + iArr3[i3]) + iArr3[i31]) / 4;
                                    if (i30 < i32) {
                                        i29 = i32;
                                    }
                                }
                            }
                            iArr2[i9][i3] = i29;
                            i3++;
                            i8 = i13;
                            matrix = bArr2;
                            i11 = i28;
                            i10 = 8;
                        }
                        i9++;
                        z = z2;
                        i3 = i12;
                    }
                    byte[] bArr3 = matrix;
                    int i33 = i3;
                    int i34 = i8;
                    BitMatrix bitMatrix2 = new BitMatrix(i, i2);
                    int i35 = i33;
                    while (i35 < i5) {
                        int i36 = i35 << 3;
                        if (i36 > i6) {
                            i36 = i6;
                        }
                        int i37 = i5 - 3;
                        if (i35 < i34) {
                            min = 2;
                        } else {
                            min = Math.min(i35, i37);
                        }
                        int i38 = i33;
                        while (i38 < i4) {
                            int i39 = i38 << 3;
                            if (i39 > i7) {
                                i39 = i7;
                            }
                            int i40 = i4 - 3;
                            if (i38 < 2) {
                                min2 = 2;
                            } else {
                                min2 = Math.min(i38, i40);
                            }
                            int i41 = i4;
                            int i42 = -2;
                            int i43 = i33;
                            for (int i44 = 2; i42 <= i44; i44 = 2) {
                                int[] iArr4 = iArr2[min + i42];
                                i43 = iArr4[min2 - 2] + iArr4[min2 - 1] + iArr4[min2] + iArr4[min2 + 1] + iArr4[min2 + 2] + i43;
                                i42++;
                            }
                            int i45 = i43 / 25;
                            int i46 = (i36 * i) + i39;
                            int i47 = i35;
                            int i48 = i33;
                            while (true) {
                                if (i48 < 8) {
                                    int i49 = i36;
                                    int i50 = i33;
                                    for (int i51 = 8; i50 < i51; i51 = 8) {
                                        int i52 = i50;
                                        if ((bArr3[i46 + i50] & 255) <= i45) {
                                            bitMatrix2.set(i39 + i52, i49 + i48);
                                        }
                                        i50 = i52 + 1;
                                    }
                                    i48++;
                                    i46 += i;
                                    i36 = i49;
                                }
                            }
                            i38++;
                            i35 = i47;
                            i4 = i41;
                        }
                        i34 = 2;
                        i35++;
                    }
                    hybridBinarizer.matrix = bitMatrix2;
                } else {
                    BitMatrix bitMatrix3 = new BitMatrix(i, i2);
                    if (hybridBinarizer.luminances.length < i) {
                        hybridBinarizer.luminances = new byte[i];
                    }
                    for (int i53 = 0; i53 < 32; i53++) {
                        iArr[i53] = 0;
                    }
                    for (int i54 = 1; i54 < 5; i54++) {
                        byte[] row = luminanceSource.getRow((i2 * i54) / 5, hybridBinarizer.luminances);
                        int i55 = (i << 2) / 5;
                        for (int i56 = i / 5; i56 < i55; i56++) {
                            int i57 = (row[i56] & 255) >> 3;
                            iArr[i57] = iArr[i57] + 1;
                        }
                    }
                    int estimateBlackPoint = HybridBinarizer.estimateBlackPoint(iArr);
                    byte[] matrix2 = luminanceSource.getMatrix();
                    for (int i58 = 0; i58 < i2; i58++) {
                        int i59 = i58 * i;
                        for (int i60 = 0; i60 < i; i60++) {
                            if ((matrix2[i59 + i60] & 255) < estimateBlackPoint) {
                                bitMatrix3.set(i60, i58);
                            }
                        }
                    }
                    hybridBinarizer.matrix = bitMatrix3;
                }
                bitMatrix = hybridBinarizer.matrix;
            }
            this.matrix = bitMatrix;
        }
        return this.matrix;
    }

    public final BitArray getBlackRow(BitArray bitArray, int i) {
        HybridBinarizer hybridBinarizer = this.binarizer;
        int[] iArr = hybridBinarizer.buckets;
        LuminanceSource luminanceSource = hybridBinarizer.source;
        int i2 = luminanceSource.width;
        if (bitArray.size < i2) {
            bitArray = new BitArray(i2);
        } else {
            int length = bitArray.bits.length;
            for (int i3 = 0; i3 < length; i3++) {
                bitArray.bits[i3] = 0;
            }
        }
        if (hybridBinarizer.luminances.length < i2) {
            hybridBinarizer.luminances = new byte[i2];
        }
        for (int i4 = 0; i4 < 32; i4++) {
            iArr[i4] = 0;
        }
        byte[] row = luminanceSource.getRow(i, hybridBinarizer.luminances);
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = (row[i5] & 255) >> 3;
            iArr[i6] = iArr[i6] + 1;
        }
        int estimateBlackPoint = HybridBinarizer.estimateBlackPoint(iArr);
        if (i2 < 3) {
            for (int i7 = 0; i7 < i2; i7++) {
                if ((row[i7] & 255) < estimateBlackPoint) {
                    bitArray.set(i7);
                }
            }
        } else {
            int i8 = row[0] & 255;
            int i9 = row[1] & 255;
            int i10 = 1;
            while (i10 < i2 - 1) {
                int i11 = i10 + 1;
                int i12 = row[i11] & 255;
                if ((((i9 << 2) - i8) - i12) / 2 < estimateBlackPoint) {
                    bitArray.set(i10);
                }
                i8 = i9;
                i10 = i11;
                i9 = i12;
            }
        }
        return bitArray;
    }

    public final String toString() {
        try {
            return getBlackMatrix().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}
