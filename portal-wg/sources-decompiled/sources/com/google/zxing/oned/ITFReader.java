package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.Map;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ITFReader extends OneDReader {
    public int narrowLineWidth = -1;
    public static final int[] DEFAULT_ALLOWED_LENGTHS = {6, 8, 10, 12, 14};
    public static final int[] START_PATTERN = {1, 1, 1, 1};
    public static final int[][] END_PATTERN_REVERSED = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};
    public static final int[][] PATTERNS = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    public static int decodeDigit(int[] iArr) {
        float f = 0.38f;
        int i = -1;
        for (int i2 = 0; i2 < 20; i2++) {
            float patternMatchVariance = OneDReader.patternMatchVariance(iArr, PATTERNS[i2], 0.5f);
            if (patternMatchVariance < f) {
                i = i2;
                f = patternMatchVariance;
            } else if (patternMatchVariance == f) {
                i = -1;
            }
        }
        if (i >= 0) {
            return i % 10;
        }
        throw NotFoundException.INSTANCE;
    }

    public static int[] findGuardPattern(int i, BitArray bitArray, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int i2 = bitArray.size;
        int i3 = i;
        boolean z = false;
        int i4 = 0;
        while (i < i2) {
            if (bitArray.get(i) != z) {
                iArr2[i4] = iArr2[i4] + 1;
            } else {
                if (i4 == length - 1) {
                    if (OneDReader.patternMatchVariance(iArr2, iArr, 0.5f) < 0.38f) {
                        return new int[]{i3, i};
                    }
                    i3 += iArr2[0] + iArr2[1];
                    int i5 = i4 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i5);
                    iArr2[i5] = 0;
                    iArr2[i4] = 0;
                    i4--;
                } else {
                    i4++;
                }
                iArr2[i4] = 1;
                z = !z;
            }
            i++;
        }
        throw NotFoundException.INSTANCE;
    }

    @Override // com.google.zxing.oned.OneDReader
    public final Result decodeRow(int i, BitArray bitArray, Map map) {
        int[] findGuardPattern;
        int[] iArr;
        boolean z;
        int i2 = bitArray.size;
        int nextSet = bitArray.getNextSet(0);
        if (nextSet != i2) {
            int[] findGuardPattern2 = findGuardPattern(nextSet, bitArray, START_PATTERN);
            int i3 = findGuardPattern2[1];
            int i4 = findGuardPattern2[0];
            this.narrowLineWidth = (i3 - i4) / 4;
            validateQuietZone(bitArray, i4);
            int[][] iArr2 = END_PATTERN_REVERSED;
            bitArray.reverse();
            try {
                int nextSet2 = bitArray.getNextSet(0);
                if (nextSet2 != i2) {
                    try {
                        findGuardPattern = findGuardPattern(nextSet2, bitArray, iArr2[0]);
                    } catch (NotFoundException unused) {
                        findGuardPattern = findGuardPattern(nextSet2, bitArray, iArr2[1]);
                    }
                    validateQuietZone(bitArray, findGuardPattern[0]);
                    int i5 = findGuardPattern[0];
                    findGuardPattern[0] = i2 - findGuardPattern[1];
                    findGuardPattern[1] = i2 - i5;
                    bitArray.reverse();
                    StringBuilder sb = new StringBuilder(20);
                    int i6 = findGuardPattern2[1];
                    int i7 = findGuardPattern[0];
                    int[] iArr3 = new int[10];
                    int[] iArr4 = new int[5];
                    int[] iArr5 = new int[5];
                    while (i6 < i7) {
                        OneDReader.recordPattern(i6, bitArray, iArr3);
                        for (int i8 = 0; i8 < 5; i8++) {
                            int i9 = i8 * 2;
                            iArr4[i8] = iArr3[i9];
                            iArr5[i8] = iArr3[i9 + 1];
                        }
                        sb.append((char) (decodeDigit(iArr4) + 48));
                        sb.append((char) (decodeDigit(iArr5) + 48));
                        for (int i10 = 0; i10 < 10; i10++) {
                            i6 += iArr3[i10];
                        }
                    }
                    String sb2 = sb.toString();
                    if (map != null) {
                        iArr = (int[]) map.get(DecodeHintType.ALLOWED_LENGTHS);
                    } else {
                        iArr = null;
                    }
                    if (iArr == null) {
                        iArr = DEFAULT_ALLOWED_LENGTHS;
                    }
                    int length = sb2.length();
                    int length2 = iArr.length;
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        if (i11 < length2) {
                            int i13 = iArr[i11];
                            if (length == i13) {
                                z = true;
                                break;
                            }
                            if (i13 > i12) {
                                i12 = i13;
                            }
                            i11++;
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (!z && length > i12) {
                        z = true;
                    }
                    if (z) {
                        float f = i;
                        return new Result(sb2, null, new ResultPoint[]{new ResultPoint(findGuardPattern2[1], f), new ResultPoint(findGuardPattern[0], f)}, BarcodeFormat.ITF);
                    }
                    throw FormatException.getFormatInstance();
                }
                throw NotFoundException.INSTANCE;
            } catch (Throwable th) {
                bitArray.reverse();
                throw th;
            }
        }
        throw NotFoundException.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void validateQuietZone(BitArray bitArray, int i) {
        int min = Math.min(this.narrowLineWidth * 10, i);
        for (int i2 = i - 1; min > 0 && i2 >= 0 && !bitArray.get(i2); i2--) {
            min--;
        }
        throw NotFoundException.INSTANCE;
    }
}
