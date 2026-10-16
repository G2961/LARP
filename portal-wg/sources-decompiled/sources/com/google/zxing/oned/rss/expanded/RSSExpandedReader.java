package com.google.zxing.oned.rss.expanded;

import androidx.appcompat.view.menu.BaseMenuWrapper;
import androidx.core.view.MenuHostHelper;
import androidx.fragment.app.FragmentKt;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import com.google.zxing.oned.OneDReader;
import com.google.zxing.oned.rss.AbstractRSSReader;
import com.google.zxing.oned.rss.DataCharacter;
import com.google.zxing.oned.rss.FinderPattern;
import com.google.zxing.oned.rss.expanded.decoders.AI013103decoder;
import com.google.zxing.oned.rss.expanded.decoders.AI01392xDecoder;
import com.google.zxing.oned.rss.expanded.decoders.AI013x0x1xDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class RSSExpandedReader extends AbstractRSSReader {
    public final ArrayList pairs = new ArrayList(11);
    public final ArrayList rows = new ArrayList();
    public final int[] startEnd = new int[2];
    public boolean startFromEven;
    public static final int[] SYMBOL_WIDEST = {7, 5, 4, 3, 1};
    public static final int[] EVEN_TOTAL_SUBSET = {4, 20, 52, 104, 204};
    public static final int[] GSUM = {0, 348, 1388, 2948, 3988};
    public static final int[][] FINDER_PATTERNS = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};
    public static final int[][] WEIGHTS = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, 138, 203, 187, 139, 206, 196, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, 200, 178, 112, 125, 164}, new int[]{70, 210, 208, 202, 184, 130, 179, 115}, new int[]{134, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{161, 61, 183, 127, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, 160, 58, 174, 100, 89}};
    public static final int[][] FINDER_PATTERN_SEQUENCES = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    public static Result constructResult(List list) {
        BaseMenuWrapper aI013103decoder;
        int size = list.size() << 1;
        int i = size - 1;
        if (((ExpandedPair) list.get(list.size() - 1)).rightChar == null) {
            i = size - 2;
        }
        BitArray bitArray = new BitArray(i * 12);
        int i2 = ((ExpandedPair) list.get(0)).rightChar.value;
        int i3 = 0;
        for (int i4 = 11; i4 >= 0; i4--) {
            if (((1 << i4) & i2) != 0) {
                bitArray.set(i3);
            }
            i3++;
        }
        for (int i5 = 1; i5 < list.size(); i5++) {
            ExpandedPair expandedPair = (ExpandedPair) list.get(i5);
            int i6 = expandedPair.leftChar.value;
            for (int i7 = 11; i7 >= 0; i7--) {
                if (((1 << i7) & i6) != 0) {
                    bitArray.set(i3);
                }
                i3++;
            }
            DataCharacter dataCharacter = expandedPair.rightChar;
            if (dataCharacter != null) {
                int i8 = dataCharacter.value;
                for (int i9 = 11; i9 >= 0; i9--) {
                    if (((1 << i9) & i8) != 0) {
                        bitArray.set(i3);
                    }
                    i3++;
                }
            }
        }
        if (bitArray.get(1)) {
            aI013103decoder = new AI01392xDecoder(bitArray, 2);
        } else if (!bitArray.get(2)) {
            aI013103decoder = new BaseMenuWrapper(bitArray);
        } else {
            int extractNumericValueFromBitArray = MenuHostHelper.extractNumericValueFromBitArray(1, 4, bitArray);
            if (extractNumericValueFromBitArray != 4) {
                if (extractNumericValueFromBitArray != 5) {
                    int extractNumericValueFromBitArray2 = MenuHostHelper.extractNumericValueFromBitArray(1, 5, bitArray);
                    if (extractNumericValueFromBitArray2 != 12) {
                        if (extractNumericValueFromBitArray2 != 13) {
                            switch (MenuHostHelper.extractNumericValueFromBitArray(1, 7, bitArray)) {
                                case 56:
                                    aI013103decoder = new AI013x0x1xDecoder(bitArray, "310", "11");
                                    break;
                                case 57:
                                    aI013103decoder = new AI013x0x1xDecoder(bitArray, "320", "11");
                                    break;
                                case 58:
                                    aI013103decoder = new AI013x0x1xDecoder(bitArray, "310", "13");
                                    break;
                                case 59:
                                    aI013103decoder = new AI013x0x1xDecoder(bitArray, "320", "13");
                                    break;
                                case 60:
                                    aI013103decoder = new AI013x0x1xDecoder(bitArray, "310", "15");
                                    break;
                                case 61:
                                    aI013103decoder = new AI013x0x1xDecoder(bitArray, "320", "15");
                                    break;
                                case 62:
                                    aI013103decoder = new AI013x0x1xDecoder(bitArray, "310", "17");
                                    break;
                                case 63:
                                    aI013103decoder = new AI013x0x1xDecoder(bitArray, "320", "17");
                                    break;
                                default:
                                    throw new IllegalStateException("unknown decoder: ".concat(String.valueOf(bitArray)));
                            }
                        } else {
                            aI013103decoder = new AI01392xDecoder(bitArray, 1);
                        }
                    } else {
                        aI013103decoder = new AI01392xDecoder(bitArray, 0);
                    }
                } else {
                    aI013103decoder = new AI013103decoder(bitArray, 1);
                }
            } else {
                aI013103decoder = new AI013103decoder(bitArray, 0);
            }
        }
        String parseInformation = aI013103decoder.parseInformation();
        ResultPoint[] resultPointArr = ((ExpandedPair) list.get(0)).finderPattern.resultPoints;
        ResultPoint[] resultPointArr2 = ((ExpandedPair) list.get(list.size() - 1)).finderPattern.resultPoints;
        return new Result(parseInformation, null, new ResultPoint[]{resultPointArr[0], resultPointArr[1], resultPointArr2[0], resultPointArr2[1]}, BarcodeFormat.RSS_EXPANDED);
    }

    public final boolean checkChecksum() {
        ArrayList arrayList = this.pairs;
        ExpandedPair expandedPair = (ExpandedPair) arrayList.get(0);
        DataCharacter dataCharacter = expandedPair.leftChar;
        DataCharacter dataCharacter2 = expandedPair.rightChar;
        if (dataCharacter2 != null) {
            int i = dataCharacter2.checksumPortion;
            int i2 = 2;
            for (int i3 = 1; i3 < arrayList.size(); i3++) {
                ExpandedPair expandedPair2 = (ExpandedPair) arrayList.get(i3);
                i += expandedPair2.leftChar.checksumPortion;
                int i4 = i2 + 1;
                DataCharacter dataCharacter3 = expandedPair2.rightChar;
                if (dataCharacter3 != null) {
                    i += dataCharacter3.checksumPortion;
                    i2 += 2;
                } else {
                    i2 = i4;
                }
            }
            if (((i2 - 4) * 211) + (i % 211) == dataCharacter.value) {
                return true;
            }
        }
        return false;
    }

    public final List checkRows(boolean z) {
        ArrayList arrayList = this.rows;
        List list = null;
        if (arrayList.size() > 25) {
            arrayList.clear();
            return null;
        }
        this.pairs.clear();
        if (z) {
            Collections.reverse(arrayList);
        }
        try {
            list = checkRows(new ArrayList(), 0);
        } catch (NotFoundException unused) {
        }
        if (z) {
            Collections.reverse(arrayList);
        }
        return list;
    }

    public final DataCharacter decodeDataCharacter(BitArray bitArray, FinderPattern finderPattern, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i;
        int[][] iArr;
        int[] iArr2 = this.dataCharacterCounters;
        Arrays.fill(iArr2, 0);
        if (z2) {
            OneDReader.recordPatternInReverse(finderPattern.startEnd[0], bitArray, iArr2);
        } else {
            OneDReader.recordPattern(finderPattern.startEnd[1], bitArray, iArr2);
            int i2 = 0;
            for (int length = iArr2.length - 1; i2 < length; length--) {
                int i3 = iArr2[i2];
                iArr2[i2] = iArr2[length];
                iArr2[length] = i3;
                i2++;
            }
        }
        float sum = FragmentKt.sum(iArr2) / 17.0f;
        int[] iArr3 = finderPattern.startEnd;
        int i4 = finderPattern.value;
        float f = (iArr3[1] - iArr3[0]) / 15.0f;
        if (Math.abs(sum - f) / f <= 0.3f) {
            int i5 = 0;
            while (true) {
                int length2 = iArr2.length;
                float[] fArr = this.evenRoundingErrors;
                float[] fArr2 = this.oddRoundingErrors;
                int[] iArr4 = this.evenCounts;
                int[] iArr5 = this.oddCounts;
                if (i5 < length2) {
                    float f2 = (iArr2[i5] * 1.0f) / sum;
                    int i6 = (int) (0.5f + f2);
                    if (i6 <= 0) {
                        if (f2 >= 0.3f) {
                            i6 = 1;
                        } else {
                            throw NotFoundException.INSTANCE;
                        }
                    } else if (i6 > 8) {
                        if (f2 <= 8.7f) {
                            i6 = 8;
                        } else {
                            throw NotFoundException.INSTANCE;
                        }
                    }
                    int i7 = i5 / 2;
                    if ((i5 & 1) == 0) {
                        iArr5[i7] = i6;
                        fArr2[i7] = f2 - i6;
                    } else {
                        iArr4[i7] = i6;
                        fArr[i7] = f2 - i6;
                    }
                    i5++;
                } else {
                    int sum2 = FragmentKt.sum(iArr5);
                    int sum3 = FragmentKt.sum(iArr4);
                    if (sum2 > 13) {
                        z3 = false;
                        z4 = true;
                    } else if (sum2 < 4) {
                        z4 = false;
                        z3 = true;
                    } else {
                        z3 = false;
                        z4 = false;
                    }
                    if (sum3 > 13) {
                        z5 = false;
                        z6 = true;
                    } else if (sum3 < 4) {
                        z6 = false;
                        z5 = true;
                    } else {
                        z5 = false;
                        z6 = false;
                    }
                    int i8 = (sum2 + sum3) - 17;
                    if ((sum2 & 1) == 1) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if ((sum3 & 1) == 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z9 = z3;
                    boolean z10 = z4;
                    boolean z11 = z5;
                    boolean z12 = z6;
                    if (i8 != -1) {
                        if (i8 != 0) {
                            if (i8 == 1) {
                                if (z7) {
                                    if (!z8) {
                                        z10 = true;
                                        z9 = z3;
                                        z11 = z5;
                                        z12 = z6;
                                    } else {
                                        throw NotFoundException.INSTANCE;
                                    }
                                } else if (z8) {
                                    z12 = true;
                                    z9 = z3;
                                    z10 = z4;
                                    z11 = z5;
                                } else {
                                    throw NotFoundException.INSTANCE;
                                }
                            } else {
                                throw NotFoundException.INSTANCE;
                            }
                        } else if (z7) {
                            if (z8) {
                                if (sum2 < sum3) {
                                    z9 = true;
                                    z12 = true;
                                    z10 = z4;
                                    z11 = z5;
                                } else {
                                    z10 = true;
                                    z11 = true;
                                    z9 = z3;
                                    z12 = z6;
                                }
                            } else {
                                throw NotFoundException.INSTANCE;
                            }
                        } else if (z8) {
                            throw NotFoundException.INSTANCE;
                        }
                    } else if (z7) {
                        if (!z8) {
                            z9 = true;
                            z10 = z4;
                            z11 = z5;
                            z12 = z6;
                        } else {
                            throw NotFoundException.INSTANCE;
                        }
                    } else if (z8) {
                        z11 = true;
                        z9 = z3;
                        z10 = z4;
                        z12 = z6;
                    } else {
                        throw NotFoundException.INSTANCE;
                    }
                    if (z9) {
                        if (!z10) {
                            AbstractRSSReader.increment(iArr5, fArr2);
                        } else {
                            throw NotFoundException.INSTANCE;
                        }
                    }
                    if (z10) {
                        AbstractRSSReader.decrement(iArr5, fArr2);
                    }
                    if (z11) {
                        if (!z12) {
                            AbstractRSSReader.increment(iArr4, fArr2);
                        } else {
                            throw NotFoundException.INSTANCE;
                        }
                    }
                    if (z12) {
                        AbstractRSSReader.decrement(iArr4, fArr);
                    }
                    int i9 = i4 * 4;
                    if (z) {
                        i = 0;
                    } else {
                        i = 2;
                    }
                    int i10 = ((i9 + i) + (!z2 ? 1 : 0)) - 1;
                    int length3 = iArr5.length - 1;
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        iArr = WEIGHTS;
                        if (length3 < 0) {
                            break;
                        }
                        if (i4 != 0 || !z || !z2) {
                            i11 += iArr5[length3] * iArr[i10][length3 * 2];
                        }
                        i12 += iArr5[length3];
                        length3--;
                    }
                    int i13 = 0;
                    for (int length4 = iArr4.length - 1; length4 >= 0; length4--) {
                        if (i4 != 0 || !z || !z2) {
                            i13 += iArr4[length4] * iArr[i10][(length4 * 2) + 1];
                        }
                    }
                    int i14 = i11 + i13;
                    if ((i12 & 1) == 0 && i12 <= 13 && i12 >= 4) {
                        int i15 = (13 - i12) / 2;
                        int i16 = SYMBOL_WIDEST[i15];
                        int i17 = 9 - i16;
                        return new DataCharacter((FragmentKt.getRSSvalue(iArr5, i16, true) * EVEN_TOTAL_SUBSET[i15]) + FragmentKt.getRSSvalue(iArr4, i17, false) + GSUM[i15], i14);
                    }
                    throw NotFoundException.INSTANCE;
                }
            }
        } else {
            throw NotFoundException.INSTANCE;
        }
    }

    @Override // com.google.zxing.oned.OneDReader
    public final Result decodeRow(int i, BitArray bitArray, Map map) {
        ArrayList arrayList = this.pairs;
        arrayList.clear();
        this.startFromEven = false;
        try {
            return constructResult(decodeRow2pairs(bitArray, i));
        } catch (NotFoundException unused) {
            arrayList.clear();
            this.startFromEven = true;
            return constructResult(decodeRow2pairs(bitArray, i));
        }
    }

    public final List decodeRow2pairs(BitArray bitArray, int i) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        while (true) {
            ArrayList arrayList = this.pairs;
            if (!z3) {
                try {
                    arrayList.add(retrieveNextPair(bitArray, arrayList, i));
                } catch (NotFoundException e) {
                    if (!arrayList.isEmpty()) {
                        z3 = true;
                    } else {
                        throw e;
                    }
                }
            } else {
                if (checkChecksum()) {
                    return arrayList;
                }
                ArrayList arrayList2 = this.rows;
                boolean isEmpty = arrayList2.isEmpty();
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        ExpandedRow expandedRow = (ExpandedRow) arrayList2.get(i2);
                        int i3 = expandedRow.rowNumber;
                        ArrayList arrayList3 = expandedRow.pairs;
                        if (i3 > i) {
                            z = arrayList3.equals(arrayList);
                            break;
                        }
                        z4 = arrayList3.equals(arrayList);
                        i2++;
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!z && !z4) {
                    Iterator it = arrayList2.iterator();
                    loop2: while (true) {
                        if (it.hasNext()) {
                            ExpandedRow expandedRow2 = (ExpandedRow) it.next();
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                ExpandedPair expandedPair = (ExpandedPair) it2.next();
                                Iterator it3 = expandedRow2.pairs.iterator();
                                while (it3.hasNext()) {
                                    if (expandedPair.equals((ExpandedPair) it3.next())) {
                                        break;
                                    }
                                }
                            }
                            z2 = true;
                            break loop2;
                        }
                        z2 = false;
                        break;
                    }
                    if (!z2) {
                        arrayList2.add(i2, new ExpandedRow(arrayList, i));
                        Iterator it4 = arrayList2.iterator();
                        while (it4.hasNext()) {
                            ExpandedRow expandedRow3 = (ExpandedRow) it4.next();
                            if (expandedRow3.pairs.size() != arrayList.size()) {
                                Iterator it5 = expandedRow3.pairs.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        if (!arrayList.contains((ExpandedPair) it5.next())) {
                                            break;
                                        }
                                    } else {
                                        it4.remove();
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                if (!isEmpty) {
                    List checkRows = checkRows(false);
                    if (checkRows != null) {
                        return checkRows;
                    }
                    List checkRows2 = checkRows(true);
                    if (checkRows2 != null) {
                        return checkRows2;
                    }
                }
                throw NotFoundException.INSTANCE;
            }
        }
    }

    @Override // com.google.zxing.oned.OneDReader, com.google.zxing.Reader
    public final void reset() {
        this.pairs.clear();
        this.rows.clear();
    }

    public final ExpandedPair retrieveNextPair(BitArray bitArray, ArrayList arrayList, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int nextUnset;
        int i7;
        FinderPattern finderPattern;
        int nextUnset2;
        int[][] iArr;
        int i8;
        int i9 = 2;
        int i10 = 0;
        int i11 = 1;
        if (arrayList.size() % 2 == 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.startFromEven) {
            z = !z;
        }
        int i12 = -1;
        boolean z2 = true;
        while (true) {
            int[] iArr2 = this.decodeFinderCounters;
            iArr2[i10] = i10;
            iArr2[i11] = i10;
            iArr2[i9] = i10;
            int i13 = 3;
            iArr2[3] = i10;
            int i14 = bitArray.size;
            if (i12 >= 0) {
                i2 = i12;
            } else if (arrayList.isEmpty()) {
                i2 = i10;
            } else {
                i2 = ((ExpandedPair) arrayList.get(arrayList.size() - i11)).finderPattern.startEnd[i11];
            }
            if (arrayList.size() % i9 != 0) {
                i3 = i11;
            } else {
                i3 = i10;
            }
            if (this.startFromEven) {
                i3 ^= 1;
            }
            boolean z3 = i10;
            while (true) {
                if (i2 >= i14) {
                    break;
                }
                boolean z4 = bitArray.get(i2);
                boolean z5 = !z4;
                if (!z4) {
                    i2++;
                    z3 = z5;
                } else {
                    z3 = z5;
                    break;
                }
            }
            int i15 = i9;
            int i16 = i10;
            boolean z6 = z3;
            int i17 = i2;
            while (i2 < i14) {
                int i18 = i10;
                if (bitArray.get(i2) != z6) {
                    iArr2[i16] = iArr2[i16] + i11;
                    i4 = i11;
                    i5 = i13;
                } else {
                    if (i16 == i13) {
                        if (i3 != 0) {
                            int length = iArr2.length;
                            i5 = i13;
                            int i19 = i18;
                            while (true) {
                                i6 = i11;
                                if (i19 >= length / 2) {
                                    break;
                                }
                                int i20 = iArr2[i19];
                                int i21 = (length - i19) - 1;
                                iArr2[i19] = iArr2[i21];
                                iArr2[i21] = i20;
                                i19++;
                                i11 = i6;
                            }
                        } else {
                            i6 = i11;
                            i5 = i13;
                        }
                        if (AbstractRSSReader.isFinderPattern(iArr2)) {
                            int[] iArr3 = this.startEnd;
                            iArr3[i18] = i17;
                            iArr3[i6] = i2;
                            if (z) {
                                int i22 = i17 - 1;
                                while (i22 >= 0 && !bitArray.get(i22)) {
                                    i22--;
                                }
                                i17 = i22 + 1;
                                i7 = iArr3[i18] - i17;
                                nextUnset = iArr3[i6];
                            } else {
                                nextUnset = bitArray.getNextUnset(i2 + 1);
                                i7 = nextUnset - iArr3[i6];
                            }
                            int i23 = nextUnset;
                            int i24 = i17;
                            System.arraycopy(iArr2, i18, iArr2, i6, iArr2.length - 1);
                            iArr2[i18] = i7;
                            DataCharacter dataCharacter = null;
                            try {
                                iArr = FINDER_PATTERNS;
                            } catch (NotFoundException unused) {
                                finderPattern = null;
                            }
                            for (i8 = 0; i8 < 6; i8++) {
                                if (OneDReader.patternMatchVariance(iArr2, iArr[i8], 0.45f) < 0.2f) {
                                    finderPattern = new FinderPattern(i8, i24, i23, i, new int[]{i24, i23});
                                    if (finderPattern == null) {
                                        int i25 = iArr3[0];
                                        if (bitArray.get(i25)) {
                                            nextUnset2 = bitArray.getNextSet(bitArray.getNextUnset(i25));
                                        } else {
                                            nextUnset2 = bitArray.getNextUnset(bitArray.getNextSet(i25));
                                        }
                                        i12 = nextUnset2;
                                    } else {
                                        z2 = false;
                                    }
                                    if (!z2) {
                                        DataCharacter decodeDataCharacter = decodeDataCharacter(bitArray, finderPattern, z, true);
                                        if (!arrayList.isEmpty() && ((ExpandedPair) arrayList.get(arrayList.size() - 1)).rightChar == null) {
                                            throw NotFoundException.INSTANCE;
                                        }
                                        try {
                                            dataCharacter = decodeDataCharacter(bitArray, finderPattern, z, false);
                                        } catch (NotFoundException unused2) {
                                        }
                                        return new ExpandedPair(decodeDataCharacter, dataCharacter, finderPattern);
                                    }
                                    i9 = i15;
                                    i10 = 0;
                                    i11 = 1;
                                }
                            }
                            throw NotFoundException.INSTANCE;
                            break;
                        }
                        if (i3 != 0) {
                            int length2 = iArr2.length;
                            for (int i26 = 0; i26 < length2 / 2; i26++) {
                                int i27 = iArr2[i26];
                                int i28 = (length2 - i26) - 1;
                                iArr2[i26] = iArr2[i28];
                                iArr2[i28] = i27;
                            }
                        }
                        i4 = 1;
                        i18 = 0;
                        i17 += iArr2[0] + iArr2[1];
                        iArr2[0] = iArr2[i15];
                        iArr2[1] = iArr2[i5];
                        iArr2[i15] = 0;
                        iArr2[i5] = 0;
                        i16--;
                    } else {
                        i4 = i11;
                        i5 = i13;
                        i16++;
                    }
                    iArr2[i16] = i4;
                    z6 = !z6;
                }
                i2++;
                i10 = i18;
                i13 = i5;
                i11 = i4;
            }
            throw NotFoundException.INSTANCE;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005c, code lost:
    
        if (checkChecksum() == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005f, code lost:
    
        r1 = new java.util.ArrayList(r9);
        r1.add(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006d, code lost:
    
        return checkRows(r1, r10 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0071, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005e, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List checkRows(ArrayList arrayList, int i) {
        while (true) {
            ArrayList arrayList2 = this.rows;
            if (i < arrayList2.size()) {
                ExpandedRow expandedRow = (ExpandedRow) arrayList2.get(i);
                ArrayList arrayList3 = this.pairs;
                arrayList3.clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList3.addAll(((ExpandedRow) it.next()).pairs);
                }
                arrayList3.addAll(expandedRow.pairs);
                int i2 = 0;
                while (true) {
                    if (i2 < 10) {
                        int[] iArr = FINDER_PATTERN_SEQUENCES[i2];
                        if (arrayList3.size() <= iArr.length) {
                            for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                                if (((ExpandedPair) arrayList3.get(i3)).finderPattern.value != iArr[i3]) {
                                    break;
                                }
                            }
                            break;
                        }
                        i2++;
                    }
                }
                i++;
            } else {
                throw NotFoundException.INSTANCE;
            }
        }
    }
}
