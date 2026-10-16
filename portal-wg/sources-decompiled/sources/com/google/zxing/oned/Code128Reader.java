package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Code128Reader extends OneDReader {
    public static final int[][] CODE_PATTERNS = {new int[]{2, 1, 2, 2, 2, 2}, new int[]{2, 2, 2, 1, 2, 2}, new int[]{2, 2, 2, 2, 2, 1}, new int[]{1, 2, 1, 2, 2, 3}, new int[]{1, 2, 1, 3, 2, 2}, new int[]{1, 3, 1, 2, 2, 2}, new int[]{1, 2, 2, 2, 1, 3}, new int[]{1, 2, 2, 3, 1, 2}, new int[]{1, 3, 2, 2, 1, 2}, new int[]{2, 2, 1, 2, 1, 3}, new int[]{2, 2, 1, 3, 1, 2}, new int[]{2, 3, 1, 2, 1, 2}, new int[]{1, 1, 2, 2, 3, 2}, new int[]{1, 2, 2, 1, 3, 2}, new int[]{1, 2, 2, 2, 3, 1}, new int[]{1, 1, 3, 2, 2, 2}, new int[]{1, 2, 3, 1, 2, 2}, new int[]{1, 2, 3, 2, 2, 1}, new int[]{2, 2, 3, 2, 1, 1}, new int[]{2, 2, 1, 1, 3, 2}, new int[]{2, 2, 1, 2, 3, 1}, new int[]{2, 1, 3, 2, 1, 2}, new int[]{2, 2, 3, 1, 1, 2}, new int[]{3, 1, 2, 1, 3, 1}, new int[]{3, 1, 1, 2, 2, 2}, new int[]{3, 2, 1, 1, 2, 2}, new int[]{3, 2, 1, 2, 2, 1}, new int[]{3, 1, 2, 2, 1, 2}, new int[]{3, 2, 2, 1, 1, 2}, new int[]{3, 2, 2, 2, 1, 1}, new int[]{2, 1, 2, 1, 2, 3}, new int[]{2, 1, 2, 3, 2, 1}, new int[]{2, 3, 2, 1, 2, 1}, new int[]{1, 1, 1, 3, 2, 3}, new int[]{1, 3, 1, 1, 2, 3}, new int[]{1, 3, 1, 3, 2, 1}, new int[]{1, 1, 2, 3, 1, 3}, new int[]{1, 3, 2, 1, 1, 3}, new int[]{1, 3, 2, 3, 1, 1}, new int[]{2, 1, 1, 3, 1, 3}, new int[]{2, 3, 1, 1, 1, 3}, new int[]{2, 3, 1, 3, 1, 1}, new int[]{1, 1, 2, 1, 3, 3}, new int[]{1, 1, 2, 3, 3, 1}, new int[]{1, 3, 2, 1, 3, 1}, new int[]{1, 1, 3, 1, 2, 3}, new int[]{1, 1, 3, 3, 2, 1}, new int[]{1, 3, 3, 1, 2, 1}, new int[]{3, 1, 3, 1, 2, 1}, new int[]{2, 1, 1, 3, 3, 1}, new int[]{2, 3, 1, 1, 3, 1}, new int[]{2, 1, 3, 1, 1, 3}, new int[]{2, 1, 3, 3, 1, 1}, new int[]{2, 1, 3, 1, 3, 1}, new int[]{3, 1, 1, 1, 2, 3}, new int[]{3, 1, 1, 3, 2, 1}, new int[]{3, 3, 1, 1, 2, 1}, new int[]{3, 1, 2, 1, 1, 3}, new int[]{3, 1, 2, 3, 1, 1}, new int[]{3, 3, 2, 1, 1, 1}, new int[]{3, 1, 4, 1, 1, 1}, new int[]{2, 2, 1, 4, 1, 1}, new int[]{4, 3, 1, 1, 1, 1}, new int[]{1, 1, 1, 2, 2, 4}, new int[]{1, 1, 1, 4, 2, 2}, new int[]{1, 2, 1, 1, 2, 4}, new int[]{1, 2, 1, 4, 2, 1}, new int[]{1, 4, 1, 1, 2, 2}, new int[]{1, 4, 1, 2, 2, 1}, new int[]{1, 1, 2, 2, 1, 4}, new int[]{1, 1, 2, 4, 1, 2}, new int[]{1, 2, 2, 1, 1, 4}, new int[]{1, 2, 2, 4, 1, 1}, new int[]{1, 4, 2, 1, 1, 2}, new int[]{1, 4, 2, 2, 1, 1}, new int[]{2, 4, 1, 2, 1, 1}, new int[]{2, 2, 1, 1, 1, 4}, new int[]{4, 1, 3, 1, 1, 1}, new int[]{2, 4, 1, 1, 1, 2}, new int[]{1, 3, 4, 1, 1, 1}, new int[]{1, 1, 1, 2, 4, 2}, new int[]{1, 2, 1, 1, 4, 2}, new int[]{1, 2, 1, 2, 4, 1}, new int[]{1, 1, 4, 2, 1, 2}, new int[]{1, 2, 4, 1, 1, 2}, new int[]{1, 2, 4, 2, 1, 1}, new int[]{4, 1, 1, 2, 1, 2}, new int[]{4, 2, 1, 1, 1, 2}, new int[]{4, 2, 1, 2, 1, 1}, new int[]{2, 1, 2, 1, 4, 1}, new int[]{2, 1, 4, 1, 2, 1}, new int[]{4, 1, 2, 1, 2, 1}, new int[]{1, 1, 1, 1, 4, 3}, new int[]{1, 1, 1, 3, 4, 1}, new int[]{1, 3, 1, 1, 4, 1}, new int[]{1, 1, 4, 1, 1, 3}, new int[]{1, 1, 4, 3, 1, 1}, new int[]{4, 1, 1, 1, 1, 3}, new int[]{4, 1, 1, 3, 1, 1}, new int[]{1, 1, 3, 1, 4, 1}, new int[]{1, 1, 4, 1, 3, 1}, new int[]{3, 1, 1, 1, 4, 1}, new int[]{4, 1, 1, 1, 3, 1}, new int[]{2, 1, 1, 4, 1, 2}, new int[]{2, 1, 1, 2, 1, 4}, new int[]{2, 1, 1, 2, 3, 2}, new int[]{2, 3, 3, 1, 1, 1, 2}};

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x01b5, code lost:
    
        if (r14 != 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0155, code lost:
    
        if (r14 != 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0157, code lost:
    
        r6 = r23;
        r14 = r6;
        r15 = r14;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:114:0x0191. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:138:0x01d6. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:60:0x00fb. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:87:0x0136. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:100:0x015e A[PHI: r14 r20 r24
  0x015e: PHI (r14v9 int) = 
  (r14v8 int)
  (r14v8 int)
  (r14v8 int)
  (r14v8 int)
  (r14v8 int)
  (r14v10 int)
  (r14v8 int)
  (r14v8 int)
  (r14v8 int)
  (r14v8 int)
 binds: [B:114:0x0191, B:115:0x0195, B:119:0x01a1, B:118:0x019d, B:105:0x0174, B:99:0x015c, B:87:0x0136, B:88:0x013a, B:92:0x0146, B:91:0x0142] A[DONT_GENERATE, DONT_INLINE]
  0x015e: PHI (r20v4 int) = 
  (r20v1 int)
  (r20v1 int)
  (r20v1 int)
  (r20v1 int)
  (r20v3 int)
  (r20v1 int)
  (r20v1 int)
  (r20v1 int)
  (r20v1 int)
  (r20v1 int)
 binds: [B:114:0x0191, B:115:0x0195, B:119:0x01a1, B:118:0x019d, B:105:0x0174, B:99:0x015c, B:87:0x0136, B:88:0x013a, B:92:0x0146, B:91:0x0142] A[DONT_GENERATE, DONT_INLINE]
  0x015e: PHI (r24v10 int) = 
  (r24v6 int)
  (r24v6 int)
  (r24v6 int)
  (r24v6 int)
  (r24v8 int)
  (r24v11 int)
  (r24v16 int)
  (r24v16 int)
  (r24v16 int)
  (r24v16 int)
 binds: [B:114:0x0191, B:115:0x0195, B:119:0x01a1, B:118:0x019d, B:105:0x0174, B:99:0x015c, B:87:0x0136, B:88:0x013a, B:92:0x0146, B:91:0x0142] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0169 A[PHI: r24
  0x0169: PHI (r24v9 int) = (r24v6 int), (r24v16 int) binds: [B:114:0x0191, B:87:0x0136] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.zxing.oned.OneDReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Result decodeRow(int i, BitArray bitArray, Map map) {
        boolean z;
        int i2;
        int i3;
        float f;
        int[][] iArr;
        char c;
        char c2;
        int i4;
        int i5 = bitArray.size;
        int i6 = 1;
        int i7 = 0;
        if (map != null && map.containsKey(DecodeHintType.ASSUME_GS1)) {
            z = true;
        } else {
            z = false;
        }
        int nextSet = bitArray.getNextSet(0);
        int i8 = 6;
        int[] iArr2 = new int[6];
        boolean z2 = false;
        int i9 = 0;
        int i10 = nextSet;
        while (nextSet < i5) {
            if (bitArray.get(nextSet) != z2) {
                iArr2[i9] = iArr2[i9] + i6;
                i2 = i6;
                i3 = i7;
            } else {
                if (i9 == 5) {
                    i2 = i6;
                    int i11 = 103;
                    int i12 = -1;
                    float f2 = 0.25f;
                    while (true) {
                        f = 0.7f;
                        iArr = CODE_PATTERNS;
                        if (i11 > 105) {
                            break;
                        }
                        float patternMatchVariance = OneDReader.patternMatchVariance(iArr2, iArr[i11], 0.7f);
                        if (patternMatchVariance < f2) {
                            f2 = patternMatchVariance;
                            i12 = i11;
                        }
                        i11++;
                    }
                    if (i12 >= 0 && bitArray.isRange(Math.max(i7, i10 - ((nextSet - i10) / 2)), i10)) {
                        int[] iArr3 = {i10, nextSet, i12};
                        int i13 = iArr3[2];
                        ArrayList arrayList = new ArrayList(20);
                        arrayList.add(Byte.valueOf((byte) i13));
                        switch (i13) {
                            case 103:
                                c = 'e';
                                break;
                            case 104:
                                c = 'd';
                                break;
                            case 105:
                                c = 'c';
                                break;
                            default:
                                throw FormatException.getFormatInstance();
                        }
                        StringBuilder sb = new StringBuilder(20);
                        int i14 = iArr3[i7];
                        int[] iArr4 = new int[i8];
                        int i15 = i7;
                        int i16 = i15;
                        int i17 = i16;
                        int i18 = i17;
                        int i19 = i18;
                        int i20 = i19;
                        int i21 = i20;
                        int i22 = i2;
                        char c3 = c;
                        int i23 = i14;
                        int i24 = iArr3[i2];
                        while (i18 == 0) {
                            OneDReader.recordPattern(i24, bitArray, iArr4);
                            int i25 = -1;
                            float f3 = 0.25f;
                            for (int i26 = i21; i26 < 107; i26++) {
                                float patternMatchVariance2 = OneDReader.patternMatchVariance(iArr4, iArr[i26], f);
                                if (patternMatchVariance2 < f3) {
                                    i25 = i26;
                                    f3 = patternMatchVariance2;
                                }
                            }
                            if (i25 >= 0) {
                                arrayList.add(Byte.valueOf((byte) i25));
                                if (i25 != 106) {
                                    i22 = i2;
                                }
                                if (i25 != 106) {
                                    i21++;
                                    i13 = (i21 * i25) + i13;
                                }
                                int i27 = i24;
                                for (int i28 = i21; i28 < 6; i28++) {
                                    i27 += iArr4[i28];
                                }
                                switch (i25) {
                                    case 103:
                                    case 104:
                                    case 105:
                                        throw FormatException.getFormatInstance();
                                    default:
                                        switch (c3) {
                                            case 'c':
                                                c2 = 'd';
                                                if (i25 < 100) {
                                                    if (i25 < 10) {
                                                        sb.append('0');
                                                    }
                                                    sb.append(i25);
                                                } else {
                                                    if (i25 != 106) {
                                                        i22 = i21;
                                                    }
                                                    if (i25 != 106) {
                                                        switch (i25) {
                                                            case 100:
                                                                c3 = 'd';
                                                                break;
                                                            case 101:
                                                                i4 = i21;
                                                                c3 = 'e';
                                                                break;
                                                            case 102:
                                                                if (z) {
                                                                    if (sb.length() == 0) {
                                                                        sb.append("]C1");
                                                                        break;
                                                                    } else {
                                                                        sb.append((char) 29);
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        i18 = i2;
                                                    }
                                                }
                                                i4 = i21;
                                                break;
                                            case 'd':
                                                if (i25 < 96) {
                                                    if (i16 == i17) {
                                                        sb.append((char) (i25 + 32));
                                                    } else {
                                                        sb.append((char) (i25 + 160));
                                                    }
                                                    i4 = i21;
                                                    i16 = i4;
                                                    c2 = 'd';
                                                    break;
                                                } else {
                                                    if (i25 != 106) {
                                                        i22 = i21;
                                                    }
                                                    if (i25 != 106) {
                                                        switch (i25) {
                                                            case 96:
                                                            case 97:
                                                            default:
                                                                i4 = i21;
                                                                c2 = 'd';
                                                                break;
                                                            case 98:
                                                                i4 = i2;
                                                                c2 = 'd';
                                                                c3 = 'e';
                                                                break;
                                                            case 99:
                                                                i4 = i21;
                                                                c2 = 'd';
                                                                c3 = 'c';
                                                                break;
                                                            case 100:
                                                                if (i17 != 0 || i16 == 0) {
                                                                    if (i17 != 0) {
                                                                    }
                                                                    i16 = i2;
                                                                    i4 = i21;
                                                                    c2 = 'd';
                                                                    break;
                                                                }
                                                                i17 = i2;
                                                                i4 = i21;
                                                                i16 = i4;
                                                                c2 = 'd';
                                                                break;
                                                            case 101:
                                                                i4 = i21;
                                                                c2 = 'd';
                                                                c3 = 'e';
                                                                break;
                                                            case 102:
                                                                if (z) {
                                                                    if (sb.length() == 0) {
                                                                        sb.append("]C1");
                                                                    } else {
                                                                        sb.append((char) 29);
                                                                    }
                                                                }
                                                                i4 = i21;
                                                                c2 = 'd';
                                                                break;
                                                        }
                                                    }
                                                    i18 = i2;
                                                    i4 = i21;
                                                    c2 = 'd';
                                                }
                                                break;
                                            case 'e':
                                                if (i25 < 64) {
                                                    if (i16 == i17) {
                                                        sb.append((char) (i25 + 32));
                                                    } else {
                                                        sb.append((char) (i25 + 160));
                                                    }
                                                } else if (i25 < 96) {
                                                    if (i16 == i17) {
                                                        sb.append((char) (i25 - 64));
                                                    } else {
                                                        sb.append((char) (i25 + 64));
                                                    }
                                                } else {
                                                    if (i25 != 106) {
                                                        i22 = i21;
                                                    }
                                                    if (i25 != 106) {
                                                        switch (i25) {
                                                            case 98:
                                                                i4 = i2;
                                                                c2 = 'd';
                                                                c3 = 'd';
                                                                break;
                                                            case 100:
                                                                i4 = i21;
                                                                c2 = 'd';
                                                                c3 = 'd';
                                                                break;
                                                            case 101:
                                                                if (i17 != 0 || i16 == 0) {
                                                                    if (i17 != 0) {
                                                                    }
                                                                    i16 = i2;
                                                                    i4 = i21;
                                                                    c2 = 'd';
                                                                    break;
                                                                }
                                                                i17 = i2;
                                                                break;
                                                            case 102:
                                                                if (z) {
                                                                    if (sb.length() == 0) {
                                                                        sb.append("]C1");
                                                                    } else {
                                                                        sb.append((char) 29);
                                                                    }
                                                                }
                                                                i4 = i21;
                                                                c2 = 'd';
                                                                break;
                                                        }
                                                    }
                                                    i18 = i2;
                                                    i4 = i21;
                                                    c2 = 'd';
                                                }
                                                i4 = i21;
                                                i16 = i4;
                                                c2 = 'd';
                                                break;
                                            default:
                                                c2 = 'd';
                                                i4 = i21;
                                                break;
                                        }
                                        if (i19 != 0) {
                                            if (c3 == 'e') {
                                                c3 = c2;
                                            } else {
                                                c3 = 'e';
                                            }
                                        }
                                        int i29 = i20;
                                        i20 = i25;
                                        i15 = i29;
                                        i19 = i4;
                                        i23 = i24;
                                        i24 = i27;
                                        f = 0.7f;
                                        break;
                                }
                            } else {
                                throw NotFoundException.INSTANCE;
                            }
                        }
                        int i30 = i24 - i23;
                        int nextUnset = bitArray.getNextUnset(i24);
                        if (bitArray.isRange(nextUnset, Math.min(i5, ((nextUnset - i23) / 2) + nextUnset))) {
                            if ((i13 - (i21 * i15)) % 103 == i15) {
                                int length = sb.length();
                                if (length != 0) {
                                    if (length > 0 && i22 != 0) {
                                        if (c3 == 'c') {
                                            sb.delete(length - 2, length);
                                        } else {
                                            sb.delete(length - 1, length);
                                        }
                                    }
                                    float f4 = (iArr3[i2] + iArr3[i21]) / 2.0f;
                                    float f5 = (i30 / 2.0f) + i23;
                                    int size = arrayList.size();
                                    byte[] bArr = new byte[size];
                                    for (int i31 = i21; i31 < size; i31++) {
                                        bArr[i31] = ((Byte) arrayList.get(i31)).byteValue();
                                    }
                                    float f6 = i;
                                    return new Result(sb.toString(), bArr, new ResultPoint[]{new ResultPoint(f4, f6), new ResultPoint(f5, f6)}, BarcodeFormat.CODE_128);
                                }
                                throw NotFoundException.INSTANCE;
                            }
                            throw ChecksumException.getChecksumInstance();
                        }
                        throw NotFoundException.INSTANCE;
                    }
                    int i32 = i7;
                    i10 += iArr2[i32] + iArr2[i2];
                    int i33 = i9 - 1;
                    i3 = i32;
                    System.arraycopy(iArr2, 2, iArr2, i3, i33);
                    iArr2[i33] = i3;
                    iArr2[i9] = i3;
                    i9--;
                } else {
                    i2 = i6;
                    i3 = i7;
                    i9++;
                }
                iArr2[i9] = i2;
                z2 = !z2;
            }
            nextSet++;
            i7 = i3;
            i6 = i2;
            i8 = 6;
        }
        throw NotFoundException.INSTANCE;
    }
}
