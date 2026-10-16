package com.google.zxing.oned.rss;

import androidx.fragment.app.FragmentKt;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitArray;
import com.google.zxing.oned.OneDReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class RSS14Reader extends AbstractRSSReader {
    public final ArrayList possibleLeftPairs = new ArrayList();
    public final ArrayList possibleRightPairs = new ArrayList();
    public static final int[] OUTSIDE_EVEN_TOTAL_SUBSET = {1, 10, 34, 70, 126};
    public static final int[] INSIDE_ODD_TOTAL_SUBSET = {4, 20, 48, 81};
    public static final int[] OUTSIDE_GSUM = {0, 161, 961, 2015, 2715};
    public static final int[] INSIDE_GSUM = {0, 336, 1036, 1516};
    public static final int[] OUTSIDE_ODD_WIDEST = {8, 6, 4, 3, 1};
    public static final int[] INSIDE_ODD_WIDEST = {2, 4, 6, 8};
    public static final int[][] FINDER_PATTERNS = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    public static void addOrTally(ArrayList arrayList, Pair pair) {
        if (pair == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair2 = (Pair) it.next();
            if (pair2.value == pair.value) {
                pair2.count++;
                return;
            }
        }
        arrayList.add(pair);
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x0093, code lost:
    
        if (r4 < 4) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0095, code lost:
    
        r17 = false;
        r16 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x009a, code lost:
    
        r16 = false;
        r17 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x00b1, code lost:
    
        if (r4 < 4) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final DataCharacter decodeDataCharacter(BitArray bitArray, FinderPattern finderPattern, boolean z) {
        int i;
        float[] fArr;
        float[] fArr2;
        int[] iArr;
        int[] iArr2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int[] iArr3 = finderPattern.startEnd;
        int[] iArr4 = this.dataCharacterCounters;
        Arrays.fill(iArr4, 0);
        if (z) {
            OneDReader.recordPatternInReverse(iArr3[0], bitArray, iArr4);
        } else {
            OneDReader.recordPattern(iArr3[1], bitArray, iArr4);
            int i2 = 0;
            for (int length = iArr4.length - 1; i2 < length; length--) {
                int i3 = iArr4[i2];
                iArr4[i2] = iArr4[length];
                iArr4[length] = i3;
                i2++;
            }
        }
        if (z) {
            i = 16;
        } else {
            i = 15;
        }
        float sum = FragmentKt.sum(iArr4) / i;
        int i4 = 0;
        while (true) {
            int length2 = iArr4.length;
            fArr = this.evenRoundingErrors;
            fArr2 = this.oddRoundingErrors;
            iArr = this.evenCounts;
            iArr2 = this.oddCounts;
            if (i4 >= length2) {
                break;
            }
            float f = iArr4[i4] / sum;
            int i5 = (int) (0.5f + f);
            if (i5 <= 0) {
                i5 = 1;
            } else if (i5 > 8) {
                i5 = 8;
            }
            int i6 = i4 / 2;
            if ((i4 & 1) == 0) {
                iArr2[i6] = i5;
                fArr2[i6] = f - i5;
            } else {
                iArr[i6] = i5;
                fArr[i6] = f - i5;
            }
            i4++;
        }
        int sum2 = FragmentKt.sum(iArr2);
        int sum3 = FragmentKt.sum(iArr);
        if (z) {
            if (sum2 > 12) {
                z2 = false;
                z3 = true;
            } else if (sum2 < 4) {
                z3 = false;
                z2 = true;
            } else {
                z2 = false;
                z3 = false;
            }
            if (sum3 <= 12) {
            }
            z4 = false;
            z5 = true;
        } else {
            if (sum2 > 11) {
                z2 = false;
                z3 = true;
            } else if (sum2 < 5) {
                z3 = false;
                z2 = true;
            } else {
                z2 = false;
                z3 = false;
            }
            if (sum3 <= 10) {
            }
            z4 = false;
            z5 = true;
        }
        int i7 = (sum2 + sum3) - i;
        if ((sum2 & 1) == z) {
            z6 = true;
        } else {
            z6 = false;
        }
        if ((sum3 & 1) == 1) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (i7 != -1) {
            if (i7 != 0) {
                if (i7 == 1) {
                    if (z6) {
                        if (!z7) {
                            z3 = true;
                        } else {
                            throw NotFoundException.INSTANCE;
                        }
                    } else if (z7) {
                        z5 = true;
                    } else {
                        throw NotFoundException.INSTANCE;
                    }
                } else {
                    throw NotFoundException.INSTANCE;
                }
            } else if (z6) {
                if (z7) {
                    if (sum2 < sum3) {
                        z2 = true;
                        z5 = true;
                    } else {
                        z3 = true;
                        z4 = true;
                    }
                } else {
                    throw NotFoundException.INSTANCE;
                }
            } else if (z7) {
                throw NotFoundException.INSTANCE;
            }
        } else if (z6) {
            if (!z7) {
                z2 = true;
            } else {
                throw NotFoundException.INSTANCE;
            }
        } else if (z7) {
            z4 = true;
        } else {
            throw NotFoundException.INSTANCE;
        }
        if (z2) {
            if (!z3) {
                AbstractRSSReader.increment(iArr2, fArr2);
            } else {
                throw NotFoundException.INSTANCE;
            }
        }
        if (z3) {
            AbstractRSSReader.decrement(iArr2, fArr2);
        }
        if (z4) {
            if (!z5) {
                AbstractRSSReader.increment(iArr, fArr2);
            } else {
                throw NotFoundException.INSTANCE;
            }
        }
        if (z5) {
            AbstractRSSReader.decrement(iArr, fArr);
        }
        int i8 = 0;
        int i9 = 0;
        for (int length3 = iArr2.length - 1; length3 >= 0; length3--) {
            int i10 = iArr2[length3];
            i8 = (i8 * 9) + i10;
            i9 += i10;
        }
        int i11 = 0;
        int i12 = 0;
        for (int length4 = iArr.length - 1; length4 >= 0; length4--) {
            int i13 = iArr[length4];
            i11 = (i11 * 9) + i13;
            i12 += i13;
        }
        int i14 = (i11 * 3) + i8;
        if (z) {
            if ((i9 & 1) == 0 && i9 <= 12 && i9 >= 4) {
                int i15 = (12 - i9) / 2;
                int i16 = OUTSIDE_ODD_WIDEST[i15];
                int i17 = 9 - i16;
                return new DataCharacter((FragmentKt.getRSSvalue(iArr2, i16, false) * OUTSIDE_EVEN_TOTAL_SUBSET[i15]) + FragmentKt.getRSSvalue(iArr, i17, true) + OUTSIDE_GSUM[i15], i14);
            }
            throw NotFoundException.INSTANCE;
        }
        if ((i12 & 1) == 0 && i12 <= 10 && i12 >= 4) {
            int i18 = (10 - i12) / 2;
            int i19 = INSIDE_ODD_WIDEST[i18];
            return new DataCharacter((FragmentKt.getRSSvalue(iArr, 9 - i19, false) * INSIDE_ODD_TOTAL_SUBSET[i18]) + FragmentKt.getRSSvalue(iArr2, i19, true) + INSIDE_GSUM[i18], i14);
        }
        throw NotFoundException.INSTANCE;
    }

    public final Pair decodePair(BitArray bitArray, boolean z, int i, Map map) {
        ResultPointCallback resultPointCallback;
        try {
            FinderPattern parseFoundFinderPattern = parseFoundFinderPattern(bitArray, i, z, findFinderPattern(bitArray, z));
            if (map == null) {
                resultPointCallback = null;
            } else {
                resultPointCallback = (ResultPointCallback) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
            }
            if (resultPointCallback != null) {
                int[] iArr = parseFoundFinderPattern.startEnd;
                float f = ((iArr[0] + iArr[1]) - 1) / 2.0f;
                if (z) {
                    f = (bitArray.size - 1) - f;
                }
                resultPointCallback.foundPossibleResultPoint(new ResultPoint(f, i));
            }
            DataCharacter decodeDataCharacter = decodeDataCharacter(bitArray, parseFoundFinderPattern, true);
            DataCharacter decodeDataCharacter2 = decodeDataCharacter(bitArray, parseFoundFinderPattern, false);
            return new Pair((decodeDataCharacter.value * 1597) + decodeDataCharacter2.value, (decodeDataCharacter2.checksumPortion * 4) + decodeDataCharacter.checksumPortion, parseFoundFinderPattern);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    @Override // com.google.zxing.oned.OneDReader
    public final Result decodeRow(int i, BitArray bitArray, Map map) {
        Pair decodePair = decodePair(bitArray, false, i, map);
        ArrayList arrayList = this.possibleLeftPairs;
        addOrTally(arrayList, decodePair);
        bitArray.reverse();
        Pair decodePair2 = decodePair(bitArray, true, i, map);
        ArrayList arrayList2 = this.possibleRightPairs;
        addOrTally(arrayList2, decodePair2);
        bitArray.reverse();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            int i2 = pair.count;
            FinderPattern finderPattern = pair.finderPattern;
            if (i2 > 1) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Pair pair2 = (Pair) it2.next();
                    int i3 = pair2.count;
                    FinderPattern finderPattern2 = pair2.finderPattern;
                    if (i3 > 1) {
                        int i4 = ((pair2.checksumPortion * 16) + pair.checksumPortion) % 79;
                        int i5 = (finderPattern.value * 9) + finderPattern2.value;
                        if (i5 > 72) {
                            i5--;
                        }
                        if (i5 > 8) {
                            i5--;
                        }
                        if (i4 == i5) {
                            String valueOf = String.valueOf((pair.value * 4537077) + pair2.value);
                            StringBuilder sb = new StringBuilder(14);
                            for (int length = 13 - valueOf.length(); length > 0; length--) {
                                sb.append('0');
                            }
                            sb.append(valueOf);
                            int i6 = 0;
                            for (int i7 = 0; i7 < 13; i7++) {
                                int charAt = sb.charAt(i7) - '0';
                                if ((i7 & 1) == 0) {
                                    charAt *= 3;
                                }
                                i6 += charAt;
                            }
                            int i8 = 10 - (i6 % 10);
                            if (i8 == 10) {
                                i8 = 0;
                            }
                            sb.append(i8);
                            ResultPoint[] resultPointArr = finderPattern.resultPoints;
                            ResultPoint[] resultPointArr2 = finderPattern2.resultPoints;
                            return new Result(sb.toString(), null, new ResultPoint[]{resultPointArr[0], resultPointArr[1], resultPointArr2[0], resultPointArr2[1]}, BarcodeFormat.RSS_14);
                        }
                    }
                }
            }
        }
        throw NotFoundException.INSTANCE;
    }

    public final int[] findFinderPattern(BitArray bitArray, boolean z) {
        int[] iArr = this.decodeFinderCounters;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        int i = bitArray.size;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < i) {
            z2 = !bitArray.get(i2);
            if (z == z2) {
                break;
            }
            i2++;
        }
        int i3 = 0;
        int i4 = i2;
        while (i2 < i) {
            if (bitArray.get(i2) != z2) {
                iArr[i3] = iArr[i3] + 1;
            } else {
                if (i3 == 3) {
                    if (AbstractRSSReader.isFinderPattern(iArr)) {
                        return new int[]{i4, i2};
                    }
                    i4 += iArr[0] + iArr[1];
                    iArr[0] = iArr[2];
                    iArr[1] = iArr[3];
                    iArr[2] = 0;
                    iArr[3] = 0;
                    i3--;
                } else {
                    i3++;
                }
                iArr[i3] = 1;
                z2 = !z2;
            }
            i2++;
        }
        throw NotFoundException.INSTANCE;
    }

    public final FinderPattern parseFoundFinderPattern(BitArray bitArray, int i, boolean z, int[] iArr) {
        int i2;
        int i3;
        boolean z2 = bitArray.get(iArr[0]);
        int i4 = iArr[0] - 1;
        while (i4 >= 0 && z2 != bitArray.get(i4)) {
            i4--;
        }
        int i5 = i4 + 1;
        int i6 = iArr[0] - i5;
        int[] iArr2 = this.decodeFinderCounters;
        System.arraycopy(iArr2, 0, iArr2, 1, iArr2.length - 1);
        iArr2[0] = i6;
        for (int i7 = 0; i7 < 9; i7++) {
            if (OneDReader.patternMatchVariance(iArr2, FINDER_PATTERNS[i7], 0.45f) < 0.2f) {
                int i8 = iArr[1];
                if (z) {
                    int i9 = bitArray.size - 1;
                    i2 = i9 - i8;
                    i3 = i9 - i5;
                } else {
                    i2 = i8;
                    i3 = i5;
                }
                return new FinderPattern(i7, i3, i2, i, new int[]{i5, i8});
            }
        }
        throw NotFoundException.INSTANCE;
    }

    @Override // com.google.zxing.oned.OneDReader, com.google.zxing.Reader
    public final void reset() {
        this.possibleLeftPairs.clear();
        this.possibleRightPairs.clear();
    }
}
