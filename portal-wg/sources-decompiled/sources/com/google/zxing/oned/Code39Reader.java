package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Code39Reader extends OneDReader {
    public static final int[] CHARACTER_ENCODINGS = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, 133, 388, 196, 168, 162, 138, 42};
    public final boolean usingCheckDigit;
    public final StringBuilder decodeRowResult = new StringBuilder(20);
    public final int[] counters = new int[9];

    public Code39Reader(boolean z) {
        this.usingCheckDigit = z;
    }

    public static int toNarrowWidePattern(int[] iArr) {
        int length = iArr.length;
        int i = 0;
        while (true) {
            int i2 = Integer.MAX_VALUE;
            for (int i3 : iArr) {
                if (i3 < i2 && i3 > i) {
                    i2 = i3;
                }
            }
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < length; i7++) {
                int i8 = iArr[i7];
                if (i8 > i2) {
                    i5 |= 1 << ((length - 1) - i7);
                    i4++;
                    i6 += i8;
                }
            }
            if (i4 == 3) {
                for (int i9 = 0; i9 < length && i4 > 0; i9++) {
                    int i10 = iArr[i9];
                    if (i10 > i2) {
                        i4--;
                        if ((i10 << 1) >= i6) {
                            return -1;
                        }
                    }
                }
                return i5;
            }
            if (i4 <= 3) {
                return -1;
            }
            i = i2;
        }
    }

    @Override // com.google.zxing.oned.OneDReader
    public final Result decodeRow(int i, BitArray bitArray, Map map) {
        int i2;
        char c;
        int[] iArr = this.counters;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.decodeRowResult;
        sb.setLength(0);
        int i3 = bitArray.size;
        int nextSet = bitArray.getNextSet(0);
        int length = iArr.length;
        boolean z = false;
        int i4 = 0;
        int i5 = nextSet;
        while (nextSet < i3) {
            boolean z2 = true;
            if (bitArray.get(nextSet) != z) {
                iArr[i4] = iArr[i4] + 1;
            } else {
                if (i4 == length - 1) {
                    if (toNarrowWidePattern(iArr) == 148 && bitArray.isRange(Math.max(0, i5 - ((nextSet - i5) / 2)), i5)) {
                        int nextSet2 = bitArray.getNextSet(new int[]{i5, nextSet}[1]);
                        while (true) {
                            OneDReader.recordPattern(nextSet2, bitArray, iArr);
                            int narrowWidePattern = toNarrowWidePattern(iArr);
                            if (narrowWidePattern >= 0) {
                                int i6 = 0;
                                while (true) {
                                    if (i6 < 43) {
                                        if (CHARACTER_ENCODINGS[i6] == narrowWidePattern) {
                                            c = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i6);
                                            break;
                                        }
                                        i6++;
                                    } else if (narrowWidePattern == 148) {
                                        c = '*';
                                    } else {
                                        throw NotFoundException.INSTANCE;
                                    }
                                }
                                sb.append(c);
                                boolean z3 = z2;
                                int i7 = nextSet2;
                                for (int i8 : iArr) {
                                    i7 += i8;
                                }
                                int nextSet3 = bitArray.getNextSet(i7);
                                if (c == '*') {
                                    sb.setLength(sb.length() - 1);
                                    int i9 = 0;
                                    for (int i10 : iArr) {
                                        i9 += i10;
                                    }
                                    int i11 = (nextSet3 - nextSet2) - i9;
                                    if (nextSet3 != i3 && (i11 << 1) < i9) {
                                        throw NotFoundException.INSTANCE;
                                    }
                                    if (this.usingCheckDigit) {
                                        int length2 = sb.length() - 1;
                                        int i12 = 0;
                                        for (int i13 = 0; i13 < length2; i13++) {
                                            i12 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(sb.charAt(i13));
                                        }
                                        if (sb.charAt(length2) == "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i12 % 43)) {
                                            sb.setLength(length2);
                                        } else {
                                            throw ChecksumException.getChecksumInstance();
                                        }
                                    }
                                    if (sb.length() != 0) {
                                        float f = (r6[z3 ? 1 : 0] + r6[0]) / 2.0f;
                                        float f2 = i;
                                        return new Result(sb.toString(), null, new ResultPoint[]{new ResultPoint(f, f2), new ResultPoint((i9 / 2.0f) + nextSet2, f2)}, BarcodeFormat.CODE_39);
                                    }
                                    throw NotFoundException.INSTANCE;
                                }
                                z2 = z3 ? 1 : 0;
                                nextSet2 = nextSet3;
                            } else {
                                throw NotFoundException.INSTANCE;
                            }
                        }
                    } else {
                        i2 = 1;
                        i5 += iArr[0] + iArr[1];
                        int i14 = i4 - 1;
                        System.arraycopy(iArr, 2, iArr, 0, i14);
                        iArr[i14] = 0;
                        iArr[i4] = 0;
                        i4--;
                    }
                } else {
                    i2 = 1;
                    i4++;
                }
                iArr[i4] = i2;
                z = !z;
            }
            nextSet++;
        }
        throw NotFoundException.INSTANCE;
    }
}
