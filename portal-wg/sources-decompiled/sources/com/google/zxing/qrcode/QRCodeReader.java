package com.google.zxing.qrcode;

import androidx.fragment.app.FragmentKt;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.PerspectiveTransform;
import com.google.zxing.qrcode.decoder.Decoder;
import com.google.zxing.qrcode.decoder.QRCodeDecoderMetaData;
import com.google.zxing.qrcode.decoder.Version;
import com.google.zxing.qrcode.detector.AlignmentPattern;
import com.google.zxing.qrcode.detector.FinderPattern;
import com.google.zxing.qrcode.detector.FinderPatternFinder;
import com.portal.wg.lite.crypto.KeyPair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class QRCodeReader implements Reader {
    public static final ResultPoint[] NO_POINTS = new ResultPoint[0];
    public final Decoder decoder = new Decoder(0);

    /* JADX WARN: Removed duplicated region for block: B:196:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0307 A[SYNTHETIC] */
    @Override // com.google.zxing.Reader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Result decode(BinaryBitmap binaryBitmap, Map map) {
        ResultPointCallback resultPointCallback;
        boolean z;
        int i;
        ArrayList arrayList;
        FinderPattern finderPattern;
        FinderPattern finderPattern2;
        FinderPattern finderPattern3;
        float f;
        float f2;
        AlignmentPattern alignmentPattern;
        float f3;
        float f4;
        float f5;
        int i2;
        ResultPoint[] resultPointArr;
        DecoderResult decode;
        ResultPoint[] resultPointArr2;
        double d;
        double abs;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = 3;
        Decoder decoder = this.decoder;
        int i8 = 1;
        int i9 = 0;
        if (map != null && map.containsKey(DecodeHintType.PURE_BARCODE)) {
            BitMatrix blackMatrix = binaryBitmap.getBlackMatrix();
            int[] topLeftOnBit = blackMatrix.getTopLeftOnBit();
            int i10 = blackMatrix.width;
            int[] bottomRightOnBit = blackMatrix.getBottomRightOnBit();
            if (topLeftOnBit != null && bottomRightOnBit != null) {
                int i11 = blackMatrix.height;
                int i12 = topLeftOnBit[0];
                int i13 = topLeftOnBit[1];
                boolean z2 = true;
                int i14 = 0;
                while (i12 < i10 && i13 < i11) {
                    if (z2 != blackMatrix.get(i12, i13)) {
                        int i15 = i14 + 1;
                        if (i15 == 5) {
                            break;
                        }
                        z2 = !z2;
                        i14 = i15;
                    }
                    i12++;
                    i13++;
                }
                if (i12 != i10 && i13 != i11) {
                    int i16 = topLeftOnBit[0];
                    float f6 = (i12 - i16) / 7.0f;
                    int i17 = topLeftOnBit[1];
                    int i18 = bottomRightOnBit[1];
                    int i19 = bottomRightOnBit[0];
                    if (i16 < i19 && i17 < i18) {
                        int i20 = i18 - i17;
                        if (i20 != i19 - i16 && (i19 = i16 + i20) >= i10) {
                            throw NotFoundException.INSTANCE;
                        }
                        int round = Math.round(((i19 - i16) + 1) / f6);
                        int round2 = Math.round((i20 + 1) / f6);
                        if (round > 0 && round2 > 0) {
                            if (round2 == round) {
                                int i21 = (int) (f6 / 2.0f);
                                int i22 = i17 + i21;
                                int i23 = i16 + i21;
                                int i24 = (((int) ((round - 1) * f6)) + i23) - i19;
                                if (i24 > 0) {
                                    if (i24 <= i21) {
                                        i23 -= i24;
                                    } else {
                                        throw NotFoundException.INSTANCE;
                                    }
                                }
                                int i25 = (((int) ((round2 - 1) * f6)) + i22) - i18;
                                if (i25 > 0) {
                                    if (i25 <= i21) {
                                        i22 -= i25;
                                    } else {
                                        throw NotFoundException.INSTANCE;
                                    }
                                }
                                BitMatrix bitMatrix = new BitMatrix(round, round2);
                                for (int i26 = 0; i26 < round2; i26++) {
                                    int i27 = ((int) (i26 * f6)) + i22;
                                    for (int i28 = 0; i28 < round; i28++) {
                                        if (blackMatrix.get(((int) (i28 * f6)) + i23, i27)) {
                                            bitMatrix.set(i28, i26);
                                        }
                                    }
                                }
                                decode = decoder.decode(bitMatrix, map);
                                resultPointArr2 = NO_POINTS;
                                i2 = 3;
                            } else {
                                throw NotFoundException.INSTANCE;
                            }
                        } else {
                            throw NotFoundException.INSTANCE;
                        }
                    } else {
                        throw NotFoundException.INSTANCE;
                    }
                } else {
                    throw NotFoundException.INSTANCE;
                }
            } else {
                throw NotFoundException.INSTANCE;
            }
        } else {
            BitMatrix blackMatrix2 = binaryBitmap.getBlackMatrix();
            KeyPair keyPair = new KeyPair(blackMatrix2, 25);
            if (map == null) {
                resultPointCallback = null;
            } else {
                resultPointCallback = (ResultPointCallback) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
            }
            keyPair.publicKey = resultPointCallback;
            FinderPatternFinder finderPatternFinder = new FinderPatternFinder(blackMatrix2, resultPointCallback);
            if (map != null && map.containsKey(DecodeHintType.TRY_HARDER)) {
                z = true;
            } else {
                z = false;
            }
            int i29 = blackMatrix2.height;
            int i30 = blackMatrix2.width;
            int i31 = (i29 * 3) / 388;
            if (i31 < 3 || z) {
                i31 = 3;
            }
            int[] iArr = new int[5];
            int i32 = i31 - 1;
            boolean z3 = false;
            while (true) {
                i = i7;
                arrayList = finderPatternFinder.possibleCenters;
                if (i32 >= i29 || z3) {
                    break;
                }
                Arrays.fill(iArr, i9);
                int i33 = i31;
                int i34 = i9;
                while (i9 < i30) {
                    if (blackMatrix2.get(i9, i32)) {
                        if ((i34 & 1) == i8) {
                            i34++;
                        }
                        iArr[i34] = iArr[i34] + i8;
                    } else if ((i34 & 1) == 0) {
                        if (i34 == 4) {
                            if (FinderPatternFinder.foundPatternCross(iArr)) {
                                if (finderPatternFinder.handlePossibleCenter(i32, i9, iArr)) {
                                    if (finderPatternFinder.hasSkipped) {
                                        z3 = finderPatternFinder.haveMultiplyConfirmedCenters();
                                        i4 = 2;
                                    } else {
                                        if (arrayList.size() <= i8) {
                                            i3 = i9;
                                            i5 = 0;
                                            i4 = 2;
                                        } else {
                                            Iterator it = arrayList.iterator();
                                            FinderPattern finderPattern4 = null;
                                            while (true) {
                                                if (it.hasNext()) {
                                                    FinderPattern finderPattern5 = (FinderPattern) it.next();
                                                    i3 = i9;
                                                    if (finderPattern5.count >= 2) {
                                                        if (finderPattern4 == null) {
                                                            finderPattern4 = finderPattern5;
                                                        } else {
                                                            finderPatternFinder.hasSkipped = true;
                                                            i4 = 2;
                                                            i5 = ((int) (Math.abs(finderPattern4.x - finderPattern5.x) - Math.abs(finderPattern4.y - finderPattern5.y))) / 2;
                                                            break;
                                                        }
                                                    }
                                                    i9 = i3;
                                                } else {
                                                    i3 = i9;
                                                    i4 = 2;
                                                    i5 = 0;
                                                    break;
                                                }
                                            }
                                        }
                                        if (i5 > iArr[i4]) {
                                            i32 += (i5 - r7) - 2;
                                            i9 = i30 - 1;
                                        } else {
                                            i9 = i3;
                                        }
                                    }
                                    Arrays.fill(iArr, 0);
                                    i34 = 0;
                                    i33 = i4;
                                } else {
                                    iArr[0] = iArr[2];
                                    iArr[1] = iArr[i];
                                    iArr[2] = iArr[4];
                                    iArr[i] = 1;
                                    iArr[4] = 0;
                                }
                            } else {
                                int i35 = i8;
                                iArr[0] = iArr[2];
                                iArr[i35] = iArr[i];
                                iArr[2] = iArr[4];
                                iArr[i] = i35;
                                iArr[4] = 0;
                            }
                            i34 = i;
                        } else {
                            int i36 = i34 + 1;
                            iArr[i36] = iArr[i36] + 1;
                            i34 = i36;
                        }
                    } else {
                        iArr[i34] = iArr[i34] + 1;
                    }
                    i9++;
                    i8 = 1;
                }
                if (FinderPatternFinder.foundPatternCross(iArr) && finderPatternFinder.handlePossibleCenter(i32, i30, iArr)) {
                    int i37 = iArr[0];
                    if (finderPatternFinder.hasSkipped) {
                        i31 = i37;
                        z3 = finderPatternFinder.haveMultiplyConfirmedCenters();
                    } else {
                        i31 = i37;
                    }
                } else {
                    i31 = i33;
                }
                i32 += i31;
                i7 = i;
                i8 = 1;
                i9 = 0;
            }
            if (arrayList.size() >= i) {
                arrayList.sort(FinderPatternFinder.moduleComparator);
                FinderPattern[] finderPatternArr = new FinderPattern[i];
                int i38 = 0;
                double d2 = Double.MAX_VALUE;
                while (i38 < arrayList.size() - 2) {
                    FinderPattern finderPattern6 = (FinderPattern) arrayList.get(i38);
                    float f7 = finderPattern6.estimatedModuleSize;
                    i38++;
                    int i39 = i38;
                    while (i39 < arrayList.size() - 1) {
                        FinderPattern finderPattern7 = (FinderPattern) arrayList.get(i39);
                        double squaredDistance = FinderPatternFinder.squaredDistance(finderPattern6, finderPattern7);
                        i39++;
                        for (int i40 = i39; i40 < arrayList.size(); i40++) {
                            FinderPattern finderPattern8 = (FinderPattern) arrayList.get(i40);
                            if (finderPattern8.estimatedModuleSize <= 1.4f * f7) {
                                double squaredDistance2 = FinderPatternFinder.squaredDistance(finderPattern7, finderPattern8);
                                double squaredDistance3 = FinderPatternFinder.squaredDistance(finderPattern6, finderPattern8);
                                if (squaredDistance < squaredDistance2) {
                                    if (squaredDistance2 > squaredDistance3) {
                                        if (squaredDistance >= squaredDistance3) {
                                            d = squaredDistance3;
                                            squaredDistance3 = squaredDistance;
                                            abs = Math.abs(squaredDistance2 - (d * 2.0d)) + Math.abs(squaredDistance2 - (squaredDistance3 * 2.0d));
                                            if (abs >= d2) {
                                                finderPatternArr[0] = finderPattern6;
                                                finderPatternArr[1] = finderPattern7;
                                                finderPatternArr[2] = finderPattern8;
                                                d2 = abs;
                                            }
                                        }
                                    } else {
                                        squaredDistance3 = squaredDistance2;
                                        squaredDistance2 = squaredDistance3;
                                    }
                                    d = squaredDistance;
                                    abs = Math.abs(squaredDistance2 - (d * 2.0d)) + Math.abs(squaredDistance2 - (squaredDistance3 * 2.0d));
                                    if (abs >= d2) {
                                    }
                                } else {
                                    if (squaredDistance2 < squaredDistance3) {
                                        if (squaredDistance < squaredDistance3) {
                                            d = squaredDistance2;
                                            squaredDistance2 = squaredDistance3;
                                            squaredDistance3 = squaredDistance;
                                            abs = Math.abs(squaredDistance2 - (d * 2.0d)) + Math.abs(squaredDistance2 - (squaredDistance3 * 2.0d));
                                            if (abs >= d2) {
                                            }
                                        } else {
                                            d = squaredDistance2;
                                        }
                                    } else {
                                        d = squaredDistance3;
                                        squaredDistance3 = squaredDistance2;
                                    }
                                    squaredDistance2 = squaredDistance;
                                    abs = Math.abs(squaredDistance2 - (d * 2.0d)) + Math.abs(squaredDistance2 - (squaredDistance3 * 2.0d));
                                    if (abs >= d2) {
                                    }
                                }
                            }
                        }
                    }
                }
                if (d2 != Double.MAX_VALUE) {
                    float distance = ResultPoint.distance(finderPatternArr[0], finderPatternArr[1]);
                    float distance2 = ResultPoint.distance(finderPatternArr[1], finderPatternArr[2]);
                    float distance3 = ResultPoint.distance(finderPatternArr[0], finderPatternArr[2]);
                    if (distance2 >= distance && distance2 >= distance3) {
                        finderPattern = finderPatternArr[0];
                        finderPattern2 = finderPatternArr[1];
                        finderPattern3 = finderPatternArr[2];
                    } else if (distance3 >= distance2 && distance3 >= distance) {
                        finderPattern = finderPatternArr[1];
                        finderPattern2 = finderPatternArr[0];
                        finderPattern3 = finderPatternArr[2];
                    } else {
                        finderPattern = finderPatternArr[2];
                        finderPattern2 = finderPatternArr[0];
                        finderPattern3 = finderPatternArr[1];
                    }
                    float f8 = finderPattern.x;
                    float f9 = finderPattern.y;
                    if (((finderPattern2.y - f9) * (finderPattern3.x - f8)) - ((finderPattern2.x - f8) * (finderPattern3.y - f9)) < 0.0f) {
                        FinderPattern finderPattern9 = finderPattern3;
                        finderPattern3 = finderPattern2;
                        finderPattern2 = finderPattern9;
                    }
                    finderPatternArr[0] = finderPattern2;
                    finderPatternArr[1] = finderPattern;
                    finderPatternArr[2] = finderPattern3;
                    float calculateModuleSizeOneWay = keyPair.calculateModuleSizeOneWay(finderPattern, finderPattern3);
                    float f10 = finderPattern.x;
                    float f11 = finderPattern3.y;
                    float f12 = finderPattern3.x;
                    float calculateModuleSizeOneWay2 = keyPair.calculateModuleSizeOneWay(finderPattern, finderPattern2);
                    float f13 = finderPattern2.y;
                    float f14 = finderPattern2.x;
                    float f15 = (calculateModuleSizeOneWay2 + calculateModuleSizeOneWay) / 2.0f;
                    if (f15 >= 1.0f) {
                        int round3 = (FragmentKt.round(ResultPoint.distance(finderPattern, finderPattern2) / f15) + FragmentKt.round(ResultPoint.distance(finderPattern, finderPattern3) / f15)) / 2;
                        int i41 = round3 + 7;
                        int i42 = i41 & 3;
                        if (i42 != 0) {
                            if (i42 != 2) {
                                if (i42 == 3) {
                                    throw NotFoundException.INSTANCE;
                                }
                            } else {
                                i41 = round3 + 6;
                            }
                        } else {
                            i41 = round3 + 8;
                        }
                        int i43 = i41;
                        int[] iArr2 = Version.VERSION_DECODE_INFO;
                        if (i43 % 4 == 1) {
                            try {
                                Version versionForNumber = Version.getVersionForNumber((i43 - 17) / 4);
                                int i44 = (versionForNumber.versionNumber * 4) + 10;
                                if (versionForNumber.alignmentPatternCenters.length > 0) {
                                    float f16 = 1.0f - (3.0f / i44);
                                    int i45 = (int) (((((f12 - f10) + f14) - f10) * f16) + f10);
                                    int i46 = (int) (((((f11 - f9) + f13) - f9) * f16) + f9);
                                    f = f9;
                                    f2 = f11;
                                    for (int i47 = 4; i47 <= 16; i47 <<= 1) {
                                        try {
                                            alignmentPattern = keyPair.findAlignmentInRegion(f15, i45, i46, i47);
                                            break;
                                        } catch (NotFoundException unused) {
                                        }
                                    }
                                } else {
                                    f = f9;
                                    f2 = f11;
                                }
                                alignmentPattern = null;
                                float f17 = i43 - 3.5f;
                                if (alignmentPattern != null) {
                                    f3 = alignmentPattern.x;
                                    f4 = alignmentPattern.y;
                                    f5 = f17 - 3.0f;
                                } else {
                                    f3 = (f12 - f10) + f14;
                                    f4 = (f2 - f) + f13;
                                    f5 = f17;
                                }
                                BitMatrix sampleGrid = FragmentKt.sampleGrid(blackMatrix2, i43, i43, PerspectiveTransform.quadrilateralToQuadrilateral(3.5f, 3.5f, f17, 3.5f, f5, f5, 3.5f, f17, finderPattern.x, finderPattern.y, finderPattern3.x, finderPattern3.y, f3, f4, finderPattern2.x, finderPattern2.y));
                                if (alignmentPattern == null) {
                                    i2 = 3;
                                    resultPointArr = new ResultPoint[]{finderPattern2, finderPattern, finderPattern3};
                                } else {
                                    i2 = 3;
                                    resultPointArr = new ResultPoint[]{finderPattern2, finderPattern, finderPattern3, alignmentPattern};
                                }
                                decode = decoder.decode(sampleGrid, map);
                                resultPointArr2 = resultPointArr;
                            } catch (IllegalArgumentException unused2) {
                                throw FormatException.getFormatInstance();
                            }
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    } else {
                        throw NotFoundException.INSTANCE;
                    }
                } else {
                    throw NotFoundException.INSTANCE;
                }
            } else {
                throw NotFoundException.INSTANCE;
            }
        }
        int i48 = decode.structuredAppendParity;
        if ((decode.other instanceof QRCodeDecoderMetaData) && resultPointArr2.length >= i2) {
            ResultPoint resultPoint = resultPointArr2[0];
            resultPointArr2[0] = resultPointArr2[2];
            resultPointArr2[2] = resultPoint;
        }
        Result result = new Result(decode.text, decode.rawBytes, resultPointArr2, BarcodeFormat.QR_CODE);
        List list = decode.byteSegments;
        if (list != null) {
            result.putMetadata(ResultMetadataType.BYTE_SEGMENTS, list);
        }
        String str = decode.ecLevel;
        if (str != null) {
            result.putMetadata(ResultMetadataType.ERROR_CORRECTION_LEVEL, str);
        }
        if (i48 >= 0 && (i6 = decode.structuredAppendSequenceNumber) >= 0) {
            result.putMetadata(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(i6));
            result.putMetadata(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(i48));
        }
        return result;
    }

    @Override // com.google.zxing.Reader
    public final void reset() {
    }
}
