package com.google.zxing.oned;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.LuminanceSource;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.HybridBinarizer;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class OneDReader implements Reader {
    public static float patternMatchVariance(int[] iArr, int[] iArr2, float f) {
        float f2;
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f3 = i;
        float f4 = f3 / i2;
        float f5 = f * f4;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            float f7 = iArr2[i4] * f4;
            float f8 = iArr[i4];
            if (f8 > f7) {
                f2 = f8 - f7;
            } else {
                f2 = f7 - f8;
            }
            if (f2 > f5) {
                return Float.POSITIVE_INFINITY;
            }
            f6 += f2;
        }
        return f6 / f3;
    }

    public static void recordPattern(int i, BitArray bitArray, int[] iArr) {
        int length = iArr.length;
        int i2 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int i3 = bitArray.size;
        if (i < i3) {
            boolean z = !bitArray.get(i);
            while (i < i3) {
                if (bitArray.get(i) != z) {
                    iArr[i2] = iArr[i2] + 1;
                } else {
                    i2++;
                    if (i2 == length) {
                        break;
                    }
                    iArr[i2] = 1;
                    z = !z;
                }
                i++;
            }
            if (i2 != length) {
                if (i2 != length - 1 || i != i3) {
                    throw NotFoundException.INSTANCE;
                }
                return;
            }
            return;
        }
        throw NotFoundException.INSTANCE;
    }

    public static void recordPatternInReverse(int i, BitArray bitArray, int[] iArr) {
        int length = iArr.length;
        boolean z = bitArray.get(i);
        while (i > 0 && length >= 0) {
            i--;
            if (bitArray.get(i) != z) {
                length--;
                z = !z;
            }
        }
        if (length < 0) {
            recordPattern(i + 1, bitArray, iArr);
            return;
        }
        throw NotFoundException.INSTANCE;
    }

    @Override // com.google.zxing.Reader
    public Result decode(BinaryBitmap binaryBitmap, Map map) {
        try {
            return doDecode(binaryBitmap, map);
        } catch (NotFoundException e) {
            if (map != null && map.containsKey(DecodeHintType.TRY_HARDER) && binaryBitmap.binarizer.source.isRotateSupported()) {
                LuminanceSource rotateCounterClockwise = binaryBitmap.binarizer.source.rotateCounterClockwise();
                Result doDecode = doDecode(new BinaryBitmap(new HybridBinarizer(rotateCounterClockwise)), map);
                Map map2 = doDecode.resultMetadata;
                ResultMetadataType resultMetadataType = ResultMetadataType.ORIENTATION;
                int i = 270;
                if (map2 != null && map2.containsKey(resultMetadataType)) {
                    i = (((Integer) map2.get(resultMetadataType)).intValue() + 270) % 360;
                }
                doDecode.putMetadata(resultMetadataType, Integer.valueOf(i));
                ResultPoint[] resultPointArr = doDecode.resultPoints;
                if (resultPointArr != null) {
                    int i2 = rotateCounterClockwise.height;
                    for (int i3 = 0; i3 < resultPointArr.length; i3++) {
                        ResultPoint resultPoint = resultPointArr[i3];
                        resultPointArr[i3] = new ResultPoint((i2 - resultPoint.y) - 1.0f, resultPoint.x);
                    }
                }
                return doDecode;
            }
            throw e;
        }
    }

    public abstract Result decodeRow(int i, BitArray bitArray, Map map);

    public final Result doDecode(BinaryBitmap binaryBitmap, Map map) {
        boolean z;
        int i;
        int i2;
        Map map2;
        int i3;
        BinaryBitmap binaryBitmap2 = binaryBitmap;
        Map map3 = map;
        LuminanceSource luminanceSource = binaryBitmap2.binarizer.source;
        int i4 = luminanceSource.width;
        int i5 = luminanceSource.height;
        BitArray bitArray = new BitArray(i4);
        int i6 = 1;
        if (map3 != null && map3.containsKey(DecodeHintType.TRY_HARDER)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 8;
        } else {
            i = 5;
        }
        int max = Math.max(1, i5 >> i);
        if (z) {
            i2 = i5;
        } else {
            i2 = 15;
        }
        int i7 = i5 / 2;
        int i8 = 0;
        while (i8 < i2) {
            int i9 = i8 + 1;
            int i10 = i9 / 2;
            if ((i8 & 1) != 0) {
                i10 = -i10;
            }
            int i11 = (i10 * max) + i7;
            if (i11 < 0 || i11 >= i5) {
                break;
            }
            try {
                bitArray = binaryBitmap2.getBlackRow(bitArray, i11);
                int i12 = 0;
                while (i12 < 2) {
                    if (i12 == i6) {
                        bitArray.reverse();
                        if (map3 != null) {
                            DecodeHintType decodeHintType = DecodeHintType.NEED_RESULT_POINT_CALLBACK;
                            if (map3.containsKey(decodeHintType)) {
                                EnumMap enumMap = new EnumMap(DecodeHintType.class);
                                enumMap.putAll(map3);
                                enumMap.remove(decodeHintType);
                                map3 = enumMap;
                            }
                        }
                    }
                    try {
                        Result decodeRow = decodeRow(i11, bitArray, map3);
                        if (i12 == i6) {
                            try {
                                decodeRow.putMetadata(ResultMetadataType.ORIENTATION, 180);
                                ResultPoint[] resultPointArr = decodeRow.resultPoints;
                                if (resultPointArr != null) {
                                    i3 = i6;
                                    float f = i4;
                                    try {
                                        ResultPoint resultPoint = resultPointArr[0];
                                        map2 = map3;
                                        try {
                                            resultPointArr[0] = new ResultPoint((f - resultPoint.x) - 1.0f, resultPoint.y);
                                            ResultPoint resultPoint2 = resultPointArr[i3];
                                            resultPointArr[i3] = new ResultPoint((f - resultPoint2.x) - 1.0f, resultPoint2.y);
                                        } catch (ReaderException unused) {
                                            continue;
                                            i12++;
                                            map3 = map2;
                                            i6 = i3;
                                        }
                                    } catch (ReaderException unused2) {
                                        map2 = map3;
                                    }
                                }
                            } catch (ReaderException unused3) {
                                map2 = map3;
                                i3 = i6;
                            }
                        }
                        return decodeRow;
                    } catch (ReaderException unused4) {
                        map2 = map3;
                        i3 = i6;
                    }
                }
            } catch (NotFoundException unused5) {
            }
            binaryBitmap2 = binaryBitmap;
            i8 = i9;
            i6 = i6;
        }
        throw NotFoundException.INSTANCE;
    }

    @Override // com.google.zxing.Reader
    public void reset() {
    }
}
