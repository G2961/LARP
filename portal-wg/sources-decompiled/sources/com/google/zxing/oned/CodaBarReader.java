package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class CodaBarReader extends OneDReader {
    public static final char[] ALPHABET = "0123456789-$:/.+ABCD".toCharArray();
    public static final int[] CHARACTER_ENCODINGS = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};
    public static final char[] STARTEND_ENCODING = {'A', 'B', 'C', 'D'};
    public final StringBuilder decodeRowResult = new StringBuilder(20);
    public int[] counters = new int[80];
    public int counterLength = 0;

    public static boolean arrayContains(char[] cArr, char c) {
        if (cArr != null) {
            for (char c2 : cArr) {
                if (c2 == c) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.zxing.oned.OneDReader
    public final Result decodeRow(int i, BitArray bitArray, Map map) {
        int i2;
        int[] iArr;
        int i3;
        Arrays.fill(this.counters, 0);
        this.counterLength = 0;
        int nextUnset = bitArray.getNextUnset(0);
        int i4 = bitArray.size;
        if (nextUnset < i4) {
            int i5 = 1;
            int i6 = 0;
            boolean z = true;
            while (nextUnset < i4) {
                if (bitArray.get(nextUnset) != z) {
                    i6++;
                } else {
                    int[] iArr2 = this.counters;
                    int i7 = this.counterLength;
                    iArr2[i7] = i6;
                    int i8 = i7 + 1;
                    this.counterLength = i8;
                    if (i8 >= iArr2.length) {
                        int[] iArr3 = new int[i8 << 1];
                        System.arraycopy(iArr2, 0, iArr3, 0, i8);
                        this.counters = iArr3;
                    }
                    z = !z;
                    i6 = 1;
                }
                nextUnset++;
            }
            int[] iArr4 = this.counters;
            int i9 = this.counterLength;
            iArr4[i9] = i6;
            int i10 = i9 + 1;
            this.counterLength = i10;
            if (i10 >= iArr4.length) {
                int[] iArr5 = new int[i10 << 1];
                System.arraycopy(iArr4, 0, iArr5, 0, i10);
                this.counters = iArr5;
            }
            int i11 = 1;
            while (i11 < this.counterLength) {
                int narrowWidePattern = toNarrowWidePattern(i11);
                if (narrowWidePattern != -1) {
                    char[] cArr = ALPHABET;
                    char c = cArr[narrowWidePattern];
                    char[] cArr2 = STARTEND_ENCODING;
                    if (arrayContains(cArr2, c)) {
                        int i12 = 0;
                        for (int i13 = i11; i13 < i11 + 7; i13++) {
                            i12 += this.counters[i13];
                        }
                        if (i11 == i5 || this.counters[i11 - 1] >= i12 / 2) {
                            StringBuilder sb = this.decodeRowResult;
                            sb.setLength(0);
                            int i14 = i11;
                            while (true) {
                                int narrowWidePattern2 = toNarrowWidePattern(i14);
                                if (narrowWidePattern2 != -1) {
                                    sb.append((char) narrowWidePattern2);
                                    i2 = i14 + 8;
                                    if ((sb.length() <= i5 || !arrayContains(cArr2, cArr[narrowWidePattern2])) && i2 < this.counterLength) {
                                        i14 = i2;
                                        i5 = i5;
                                    }
                                } else {
                                    throw NotFoundException.INSTANCE;
                                }
                            }
                            int i15 = i14 + 7;
                            int i16 = this.counters[i15];
                            int i17 = 0;
                            for (int i18 = -8; i18 < -1; i18++) {
                                i17 += this.counters[i2 + i18];
                            }
                            if (i2 < this.counterLength && i16 < i17 / 2) {
                                throw NotFoundException.INSTANCE;
                            }
                            int[] iArr6 = new int[4];
                            iArr6[0] = 0;
                            iArr6[i5] = 0;
                            iArr6[2] = 0;
                            iArr6[3] = 0;
                            int[] iArr7 = new int[4];
                            iArr7[0] = 0;
                            iArr7[i5] = 0;
                            iArr7[2] = 0;
                            iArr7[3] = 0;
                            int length = sb.length() - i5;
                            int i19 = i11;
                            int i20 = 0;
                            while (true) {
                                char charAt = sb.charAt(i20);
                                iArr = CHARACTER_ENCODINGS;
                                int i21 = iArr[charAt];
                                int i22 = 6;
                                while (i22 >= 0) {
                                    int i23 = (i22 & 1) + ((i21 & 1) << 1);
                                    iArr6[i23] = iArr6[i23] + this.counters[i19 + i22];
                                    iArr7[i23] = iArr7[i23] + 1;
                                    i21 >>= 1;
                                    i22--;
                                    i5 = i5;
                                }
                                int i24 = i5;
                                if (i20 >= length) {
                                    break;
                                }
                                i19 += 8;
                                i20++;
                                i5 = i24;
                            }
                            float[] fArr = new float[4];
                            float[] fArr2 = new float[4];
                            int i25 = 0;
                            for (int i26 = 2; i25 < i26; i26 = 2) {
                                fArr2[i25] = 0.0f;
                                int i27 = i25 + 2;
                                float f = iArr6[i27];
                                float f2 = iArr7[i27];
                                float f3 = ((f / f2) + (iArr6[i25] / iArr7[i25])) / 2.0f;
                                fArr2[i27] = f3;
                                fArr[i25] = f3;
                                fArr[i27] = ((f * 2.0f) + 1.5f) / f2;
                                i25++;
                            }
                            int i28 = i11;
                            int i29 = 0;
                            loop8: while (true) {
                                int i30 = iArr[sb.charAt(i29)];
                                for (int i31 = 6; i31 >= 0; i31--) {
                                    int i32 = (i31 & 1) + ((i30 & 1) << 1);
                                    float f4 = this.counters[i28 + i31];
                                    if (f4 < fArr2[i32] || f4 > fArr[i32]) {
                                        break loop8;
                                    }
                                    i30 >>= 1;
                                }
                                if (i29 < length) {
                                    i28 += 8;
                                    i29++;
                                } else {
                                    for (int i33 = 0; i33 < sb.length(); i33++) {
                                        sb.setCharAt(i33, cArr[sb.charAt(i33)]);
                                    }
                                    if (arrayContains(cArr2, sb.charAt(0))) {
                                        if (arrayContains(cArr2, sb.charAt(sb.length() - 1))) {
                                            if (sb.length() > 3) {
                                                if (map != null && map.containsKey(DecodeHintType.RETURN_CODABAR_START_END)) {
                                                    i3 = 0;
                                                } else {
                                                    sb.deleteCharAt(sb.length() - 1);
                                                    i3 = 0;
                                                    sb.deleteCharAt(0);
                                                }
                                                int i34 = i3;
                                                while (i3 < i11) {
                                                    i34 += this.counters[i3];
                                                    i3++;
                                                }
                                                float f5 = i34;
                                                while (i11 < i15) {
                                                    i34 += this.counters[i11];
                                                    i11++;
                                                }
                                                float f6 = i;
                                                return new Result(sb.toString(), null, new ResultPoint[]{new ResultPoint(f5, f6), new ResultPoint(i34, f6)}, BarcodeFormat.CODABAR);
                                            }
                                            throw NotFoundException.INSTANCE;
                                        }
                                        throw NotFoundException.INSTANCE;
                                    }
                                    throw NotFoundException.INSTANCE;
                                }
                            }
                            throw NotFoundException.INSTANCE;
                        }
                    }
                }
                i11 += 2;
                i5 = i5;
            }
            throw NotFoundException.INSTANCE;
        }
        throw NotFoundException.INSTANCE;
    }

    public final int toNarrowWidePattern(int i) {
        int i2;
        int i3 = i + 7;
        if (i3 >= this.counterLength) {
            return -1;
        }
        int[] iArr = this.counters;
        int i4 = Integer.MAX_VALUE;
        int i5 = 0;
        int i6 = Integer.MAX_VALUE;
        int i7 = 0;
        for (int i8 = i; i8 < i3; i8 += 2) {
            int i9 = iArr[i8];
            if (i9 < i6) {
                i6 = i9;
            }
            if (i9 > i7) {
                i7 = i9;
            }
        }
        int i10 = (i6 + i7) / 2;
        int i11 = 0;
        for (int i12 = i + 1; i12 < i3; i12 += 2) {
            int i13 = iArr[i12];
            if (i13 < i4) {
                i4 = i13;
            }
            if (i13 > i11) {
                i11 = i13;
            }
        }
        int i14 = (i4 + i11) / 2;
        int i15 = 128;
        int i16 = 0;
        for (int i17 = 0; i17 < 7; i17++) {
            if ((i17 & 1) == 0) {
                i2 = i10;
            } else {
                i2 = i14;
            }
            i15 >>= 1;
            if (iArr[i + i17] > i2) {
                i16 |= i15;
            }
        }
        while (true) {
            int[] iArr2 = CHARACTER_ENCODINGS;
            if (i5 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i5] == i16) {
                return i5;
            }
            i5++;
        }
    }
}
