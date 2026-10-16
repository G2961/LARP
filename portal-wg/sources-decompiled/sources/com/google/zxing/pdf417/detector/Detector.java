package com.google.zxing.pdf417.detector;

import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class Detector {
    public static final int[] INDEXES_START_PATTERN = {0, 4, 1, 5};
    public static final int[] INDEXES_STOP_PATTERN = {6, 2, 7, 3};
    public static final int[] START_PATTERN = {8, 1, 1, 1, 1, 1, 1, 3};
    public static final int[] STOP_PATTERN = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    public static ArrayList detect(BitMatrix bitMatrix) {
        ArrayList arrayList = new ArrayList();
        int i = bitMatrix.height;
        if (i > 0) {
            int i2 = bitMatrix.width;
            ResultPoint[] resultPointArr = new ResultPoint[8];
            int i3 = 0;
            int i4 = 0;
            ResultPoint[] findRowsWithPattern = findRowsWithPattern(bitMatrix, i, i2, 0, 0, START_PATTERN);
            for (int i5 = 0; i5 < 4; i5++) {
                resultPointArr[INDEXES_START_PATTERN[i5]] = findRowsWithPattern[i5];
            }
            ResultPoint resultPoint = resultPointArr[4];
            if (resultPoint != null) {
                i4 = (int) resultPoint.x;
                i3 = (int) resultPoint.y;
            }
            ResultPoint[] findRowsWithPattern2 = findRowsWithPattern(bitMatrix, i, i2, i3, i4, STOP_PATTERN);
            for (int i6 = 0; i6 < 4; i6++) {
                resultPointArr[INDEXES_STOP_PATTERN[i6]] = findRowsWithPattern2[i6];
            }
            if (resultPointArr[0] != null || resultPointArr[3] != null) {
                arrayList.add(resultPointArr);
            }
        }
        return arrayList;
    }

    public static int[] findGuardPattern(BitMatrix bitMatrix, int i, int i2, int i3, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i4 = 0;
        while (bitMatrix.get(i, i2) && i > 0) {
            int i5 = i4 + 1;
            if (i4 >= 3) {
                break;
            }
            i--;
            i4 = i5;
        }
        int length = iArr.length;
        int i6 = i;
        int i7 = 0;
        boolean z = false;
        while (i < i3) {
            if (bitMatrix.get(i, i2) != z) {
                iArr2[i7] = iArr2[i7] + 1;
            } else {
                if (i7 == length - 1) {
                    if (patternMatchVariance(iArr2, iArr) < 0.42f) {
                        return new int[]{i6, i};
                    }
                    i6 += iArr2[0] + iArr2[1];
                    int i8 = i7 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i8);
                    iArr2[i8] = 0;
                    iArr2[i7] = 0;
                    i7--;
                } else {
                    i7++;
                }
                iArr2[i7] = 1;
                z = !z;
            }
            i++;
        }
        if (i7 == length - 1 && patternMatchVariance(iArr2, iArr) < 0.42f) {
            return new int[]{i6, i - 1};
        }
        return null;
    }

    public static ResultPoint[] findRowsWithPattern(BitMatrix bitMatrix, int i, int i2, int i3, int i4, int[] iArr) {
        int i5;
        boolean z;
        int[] findGuardPattern;
        ResultPoint[] resultPointArr = new ResultPoint[4];
        int[] iArr2 = iArr;
        int[] iArr3 = new int[iArr2.length];
        int i6 = i3;
        while (true) {
            if (i6 < i) {
                int[] findGuardPattern2 = findGuardPattern(bitMatrix, i4, i6, i2, iArr2, iArr3);
                if (findGuardPattern2 != null) {
                    int[] iArr4 = findGuardPattern2;
                    while (true) {
                        i5 = i6;
                        if (i5 <= 0 || (findGuardPattern = findGuardPattern(bitMatrix, i4, i5 - 1, i2, iArr, iArr3)) == null) {
                            break;
                        }
                        iArr4 = findGuardPattern;
                    }
                    float f = i5;
                    resultPointArr[0] = new ResultPoint(iArr4[0], f);
                    resultPointArr[1] = new ResultPoint(iArr4[1], f);
                    z = true;
                } else {
                    i6 += 5;
                    iArr2 = iArr;
                }
            } else {
                i5 = i6;
                z = false;
                break;
            }
        }
        int i7 = i5 + 1;
        if (z) {
            int[] iArr5 = {(int) resultPointArr[0].x, (int) resultPointArr[1].x};
            int i8 = i7;
            int i9 = 0;
            while (i8 < i) {
                int[] findGuardPattern3 = findGuardPattern(bitMatrix, iArr5[0], i8, i2, iArr, iArr3);
                if (findGuardPattern3 != null && Math.abs(iArr5[0] - findGuardPattern3[0]) < 5 && Math.abs(iArr5[1] - findGuardPattern3[1]) < 5) {
                    iArr5 = findGuardPattern3;
                    i9 = 0;
                } else {
                    if (i9 > 25) {
                        break;
                    }
                    i9++;
                }
                i8++;
            }
            i7 = i8 - (i9 + 1);
            float f2 = i7;
            resultPointArr[2] = new ResultPoint(iArr5[0], f2);
            resultPointArr[3] = new ResultPoint(iArr5[1], f2);
        }
        if (i7 - i5 < 10) {
            Arrays.fill(resultPointArr, (Object) null);
        }
        return resultPointArr;
    }

    public static float patternMatchVariance(int[] iArr, int[] iArr2) {
        float f;
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i >= i2) {
            float f2 = i;
            float f3 = f2 / i2;
            float f4 = 0.8f * f3;
            float f5 = 0.0f;
            for (int i4 = 0; i4 < length; i4++) {
                float f6 = iArr2[i4] * f3;
                float f7 = iArr[i4];
                if (f7 > f6) {
                    f = f7 - f6;
                } else {
                    f = f6 - f7;
                }
                if (f > f4) {
                    return Float.POSITIVE_INFINITY;
                }
                f5 += f;
            }
            return f5 / f2;
        }
        return Float.POSITIVE_INFINITY;
    }
}
