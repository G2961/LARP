package com.google.zxing.pdf417;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.ChecksumException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.pdf417.decoder.BarcodeValue;
import com.google.zxing.pdf417.decoder.BoundingBox;
import com.google.zxing.pdf417.decoder.Codeword;
import com.google.zxing.pdf417.decoder.DetectionResult;
import com.google.zxing.pdf417.decoder.DetectionResultRowIndicatorColumn;
import com.google.zxing.pdf417.decoder.PDF417ScanningDecoder;
import com.google.zxing.pdf417.detector.Detector;
import com.portal.wg.lite.crypto.KeyPair;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlinx.coroutines.flow.SafeFlow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class PDF417Reader implements Reader {
    public static final Result[] EMPTY_RESULT_ARRAY = new Result[0];

    public static int getMaxWidth(ResultPoint resultPoint, ResultPoint resultPoint2) {
        if (resultPoint != null && resultPoint2 != null) {
            return (int) Math.abs(resultPoint.x - resultPoint2.x);
        }
        return 0;
    }

    public static int getMinWidth(ResultPoint resultPoint, ResultPoint resultPoint2) {
        if (resultPoint != null && resultPoint2 != null) {
            return (int) Math.abs(resultPoint.x - resultPoint2.x);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:241:0x0658, code lost:
    
        r1 = new com.google.zxing.Result(r0.text, r28, r2, com.google.zxing.BarcodeFormat.PDF_417);
        r1.putMetadata(com.google.zxing.ResultMetadataType.ERROR_CORRECTION_LEVEL, r0.ecLevel);
        r0 = (com.google.zxing.pdf417.PDF417ResultMetadata) r0.other;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x066e, code lost:
    
        if (r0 == null) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0670, code lost:
    
        r1.putMetadata(com.google.zxing.ResultMetadataType.PDF417_EXTRA_METADATA, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0675, code lost:
    
        r10 = r22;
        r10.add(r1);
        r4 = r37;
        r0 = r10;
        r1 = r19;
        r7 = r21;
        r5 = 2;
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x0162, code lost:
    
        if (r9.rowNumber != r10.rowNumber) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x06c0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:415:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x024c  */
    @Override // com.google.zxing.Reader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Result decode(BinaryBitmap binaryBitmap, Map map) {
        BitMatrix bitMatrix;
        Result result;
        int i;
        int i2;
        int i3;
        int i4;
        BoundingBox boundingBox;
        BitMatrix bitMatrix2;
        DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumn;
        char c;
        Codeword barcodeMetadata;
        int i5;
        DetectionResult detectionResult;
        Codeword barcodeMetadata2;
        int i6;
        KeyPair[] keyPairArr;
        boolean z;
        int i7;
        int i8;
        Codeword[] codewordArr;
        int i9;
        Codeword[] codewordArr2;
        Codeword[] codewordArr3;
        int i10;
        KeyPair keyPair;
        Codeword codeword;
        int i11;
        ArrayList arrayList;
        Iterator it;
        int i12;
        int i13;
        KeyPair detectionResultRowIndicatorColumn2;
        boolean z2;
        int i14;
        int i15;
        BitMatrix bitMatrix3;
        Codeword codeword2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        BoundingBox boundingBox2;
        int i21;
        int i22;
        int i23;
        ArrayList arrayList2 = new ArrayList();
        BitMatrix blackMatrix = binaryBitmap.getBlackMatrix();
        ArrayList detect = Detector.detect(blackMatrix);
        int i24 = 0;
        char c2 = 2;
        int i25 = 1;
        if (detect.isEmpty()) {
            int i26 = blackMatrix.width;
            int i27 = blackMatrix.height;
            BitMatrix bitMatrix4 = new BitMatrix(i26, i27, blackMatrix.rowSize, (int[]) blackMatrix.bits.clone());
            BitArray bitArray = new BitArray(i26);
            BitArray bitArray2 = new BitArray(i26);
            int i28 = (i27 + 1) / 2;
            for (int i29 = 0; i29 < i28; i29++) {
                bitArray = bitMatrix4.getRow(bitArray, i29);
                int i30 = (i27 - 1) - i29;
                bitArray2 = bitMatrix4.getRow(bitArray2, i30);
                bitArray.reverse();
                bitArray2.reverse();
                int[] iArr = bitArray2.bits;
                int i31 = bitMatrix4.rowSize;
                int[] iArr2 = bitMatrix4.bits;
                System.arraycopy(iArr, 0, iArr2, i29 * i31, i31);
                System.arraycopy(bitArray.bits, 0, iArr2, i30 * i31, i31);
            }
            bitMatrix = bitMatrix4;
            detect = Detector.detect(bitMatrix4);
        } else {
            bitMatrix = blackMatrix;
        }
        Iterator it2 = detect.iterator();
        while (it2.hasNext()) {
            ResultPoint[] resultPointArr = (ResultPoint[]) it2.next();
            ResultPoint resultPoint = resultPointArr[4];
            char c3 = 5;
            ResultPoint resultPoint2 = resultPointArr[5];
            ResultPoint resultPoint3 = resultPointArr[6];
            ResultPoint resultPoint4 = resultPointArr[7];
            int min = Math.min(Math.min(getMinWidth(resultPointArr[i24], resultPoint), (getMinWidth(resultPointArr[6], resultPointArr[c2]) * 17) / 18), Math.min(getMinWidth(resultPointArr[i25], resultPointArr[5]), (getMinWidth(resultPointArr[7], resultPointArr[3]) * 17) / 18));
            int i32 = i24;
            int max = Math.max(Math.max(getMaxWidth(resultPointArr[i24], resultPointArr[4]), (getMaxWidth(resultPointArr[6], resultPointArr[c2]) * 17) / 18), Math.max(getMaxWidth(resultPointArr[i25], resultPointArr[5]), (getMaxWidth(resultPointArr[7], resultPointArr[3]) * 17) / 18));
            SafeFlow safeFlow = PDF417ScanningDecoder.errorCorrection;
            BitMatrix bitMatrix5 = bitMatrix;
            BoundingBox boundingBox3 = new BoundingBox(bitMatrix5, resultPoint, resultPoint2, resultPoint3, resultPoint4);
            int i33 = i25;
            DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumn3 = null;
            DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumn4 = null;
            while (true) {
                int i34 = boundingBox3.maxY;
                int i35 = boundingBox3.minY;
                if (resultPoint != null) {
                    i = min;
                    i2 = i35;
                    i3 = max;
                    i4 = i34;
                    BitMatrix bitMatrix6 = bitMatrix5;
                    boundingBox = boundingBox3;
                    bitMatrix2 = bitMatrix6;
                    detectionResultRowIndicatorColumn3 = PDF417ScanningDecoder.getRowIndicatorColumn(bitMatrix2, boundingBox, resultPoint, true, i, i3);
                } else {
                    i = min;
                    i2 = i35;
                    i3 = max;
                    i4 = i34;
                    BitMatrix bitMatrix7 = bitMatrix5;
                    boundingBox = boundingBox3;
                    bitMatrix2 = bitMatrix7;
                }
                ResultPoint resultPoint5 = resultPoint;
                detectionResultRowIndicatorColumn = detectionResultRowIndicatorColumn3;
                if (resultPoint3 != null) {
                    detectionResultRowIndicatorColumn4 = PDF417ScanningDecoder.getRowIndicatorColumn(bitMatrix2, boundingBox, resultPoint3, false, i, i3);
                }
                if (detectionResultRowIndicatorColumn == null && detectionResultRowIndicatorColumn4 == null) {
                    i5 = i25;
                    c = c3;
                } else if (detectionResultRowIndicatorColumn == null || (barcodeMetadata = detectionResultRowIndicatorColumn.getBarcodeMetadata()) == null) {
                    c = c3;
                    if (detectionResultRowIndicatorColumn4 != null) {
                        barcodeMetadata = detectionResultRowIndicatorColumn4.getBarcodeMetadata();
                        if (barcodeMetadata == null) {
                            i5 = i25;
                        } else {
                            BoundingBox adjustBoundingBox = PDF417ScanningDecoder.adjustBoundingBox(detectionResultRowIndicatorColumn);
                            BoundingBox adjustBoundingBox2 = PDF417ScanningDecoder.adjustBoundingBox(detectionResultRowIndicatorColumn4);
                            if (adjustBoundingBox == null) {
                                i5 = i25;
                                adjustBoundingBox = adjustBoundingBox2;
                            } else if (adjustBoundingBox2 == null) {
                                i5 = i25;
                            } else {
                                i5 = i25;
                                adjustBoundingBox = new BoundingBox(adjustBoundingBox.image, adjustBoundingBox.topLeft, adjustBoundingBox.bottomLeft, adjustBoundingBox2.topRight, adjustBoundingBox2.bottomRight);
                            }
                            detectionResult = new DetectionResult(barcodeMetadata, adjustBoundingBox);
                            if (detectionResult == null) {
                                i6 = detectionResult.barcodeColumnCount;
                                keyPairArr = (KeyPair[]) detectionResult.detectionResultColumns;
                                BoundingBox boundingBox4 = (BoundingBox) detectionResult.boundingBox;
                                if (i33 == 0 || boundingBox4 == null || (boundingBox4.minY >= i2 && boundingBox4.maxY <= i4)) {
                                    break;
                                }
                                i33 = i32;
                                bitMatrix5 = bitMatrix2;
                                boundingBox3 = boundingBox4;
                                min = i;
                                max = i3;
                                resultPoint = resultPoint5;
                                detectionResultRowIndicatorColumn3 = detectionResultRowIndicatorColumn;
                                c3 = c;
                                i25 = i5;
                            } else {
                                throw NotFoundException.INSTANCE;
                            }
                        }
                    }
                    barcodeMetadata = null;
                    if (barcodeMetadata == null) {
                    }
                } else {
                    if (detectionResultRowIndicatorColumn4 == null || (barcodeMetadata2 = detectionResultRowIndicatorColumn4.getBarcodeMetadata()) == null) {
                        c = c3;
                    } else {
                        c = c3;
                        if (barcodeMetadata.startX != barcodeMetadata2.startX) {
                            if (barcodeMetadata.endX != barcodeMetadata2.endX) {
                            }
                        }
                    }
                    if (barcodeMetadata == null) {
                    }
                }
                detectionResult = null;
                if (detectionResult == null) {
                }
            }
            detectionResult.boundingBox = boundingBox;
            int i36 = i6 + 1;
            keyPairArr[i32] = detectionResultRowIndicatorColumn;
            keyPairArr[i36] = detectionResultRowIndicatorColumn4;
            if (detectionResultRowIndicatorColumn != null) {
                z = i5;
            } else {
                z = i32;
            }
            int i37 = i5;
            while (i37 <= i36) {
                if (z != 0) {
                    i11 = i37;
                } else {
                    i11 = i36 - i37;
                }
                if (keyPairArr[i11] == null) {
                    if (i11 == 0 || i11 == i36) {
                        it = it2;
                        i12 = i2;
                        if (i11 == 0) {
                            z2 = i5;
                        } else {
                            z2 = i32;
                        }
                        detectionResultRowIndicatorColumn2 = new DetectionResultRowIndicatorColumn(boundingBox, z2);
                    } else {
                        it = it2;
                        detectionResultRowIndicatorColumn2 = new KeyPair(boundingBox);
                        i12 = i2;
                    }
                    keyPairArr[i11] = detectionResultRowIndicatorColumn2;
                    arrayList = arrayList2;
                    int i38 = i11;
                    int i39 = -1;
                    int i40 = i3;
                    int i41 = i12;
                    while (i41 <= i4) {
                        if (z != 0) {
                            i14 = i5;
                        } else {
                            i14 = -1;
                        }
                        int i42 = i38 - i14;
                        if (i42 >= 0) {
                            i15 = i4;
                            if (i42 <= i6 + 1) {
                                KeyPair keyPair2 = keyPairArr[i42];
                                bitMatrix3 = bitMatrix2;
                                codeword2 = ((Codeword[]) keyPair2.publicKey)[keyPair2.imageRowToCodewordIndex(i41)];
                                if (codeword2 == null) {
                                    if (z != 0) {
                                        i16 = codeword2.endX;
                                    } else {
                                        i16 = codeword2.startX;
                                    }
                                } else {
                                    Codeword codewordNearby = keyPairArr[i38].getCodewordNearby(i41);
                                    if (codewordNearby != null) {
                                        if (z != 0) {
                                            i16 = codewordNearby.startX;
                                        } else {
                                            i16 = codewordNearby.endX;
                                        }
                                    } else {
                                        if (i42 >= 0 && i42 <= i6 + 1) {
                                            codewordNearby = keyPairArr[i42].getCodewordNearby(i41);
                                        }
                                        if (codewordNearby != null) {
                                            if (z != 0) {
                                                i16 = codewordNearby.endX;
                                            } else {
                                                i16 = codewordNearby.startX;
                                            }
                                        } else {
                                            int i43 = i32;
                                            int i44 = i38;
                                            while (true) {
                                                int i45 = i44 - i14;
                                                if (i45 < 0 || i45 > i6 + 1) {
                                                    break;
                                                }
                                                Codeword[] codewordArr4 = (Codeword[]) keyPairArr[i45].publicKey;
                                                int length = codewordArr4.length;
                                                int i46 = i43;
                                                int i47 = i32;
                                                while (i47 < length) {
                                                    int i48 = length;
                                                    Codeword codeword3 = codewordArr4[i47];
                                                    if (codeword3 != null) {
                                                        int i49 = codeword3.startX;
                                                        int i50 = codeword3.endX;
                                                        if (z != 0) {
                                                            i17 = i50;
                                                        } else {
                                                            i17 = i49;
                                                        }
                                                        i16 = ((i50 - i49) * i14 * i46) + i17;
                                                    } else {
                                                        i47++;
                                                        length = i48;
                                                    }
                                                }
                                                i43 = i46 + 1;
                                                i44 = i45;
                                            }
                                            if (z != 0) {
                                                i16 = ((BoundingBox) detectionResult.boundingBox).minX;
                                            } else {
                                                i16 = ((BoundingBox) detectionResult.boundingBox).maxX;
                                            }
                                        }
                                    }
                                }
                                if (i16 < 0 && i16 <= boundingBox.maxX) {
                                    i22 = i37;
                                    i21 = i;
                                    i23 = i16;
                                } else if (i39 == -1) {
                                    i22 = i37;
                                    i21 = i;
                                    i23 = i39;
                                } else {
                                    i18 = i36;
                                    i19 = i37;
                                    i20 = i38;
                                    bitMatrix2 = bitMatrix3;
                                    boundingBox2 = boundingBox;
                                    i21 = i;
                                    i = i21;
                                    i41++;
                                    i36 = i18;
                                    boundingBox = boundingBox2;
                                    i37 = i19;
                                    i38 = i20;
                                    i4 = i15;
                                }
                                i19 = i22;
                                i18 = i36;
                                i20 = i38;
                                boundingBox2 = boundingBox;
                                bitMatrix2 = bitMatrix3;
                                Codeword detectCodeword = PDF417ScanningDecoder.detectCodeword(bitMatrix2, boundingBox.minX, boundingBox.maxX, z, i23, i41, i21, i40);
                                if (detectCodeword != null) {
                                    int i51 = detectCodeword.startX;
                                    int i52 = detectCodeword.endX;
                                    ((Codeword[]) detectionResultRowIndicatorColumn2.publicKey)[detectionResultRowIndicatorColumn2.imageRowToCodewordIndex(i41)] = detectCodeword;
                                    int min2 = Math.min(i21, i52 - i51);
                                    i40 = Math.max(i40, i52 - i51);
                                    i39 = i23;
                                    i = min2;
                                    i41++;
                                    i36 = i18;
                                    boundingBox = boundingBox2;
                                    i37 = i19;
                                    i38 = i20;
                                    i4 = i15;
                                } else {
                                    i = i21;
                                    i41++;
                                    i36 = i18;
                                    boundingBox = boundingBox2;
                                    i37 = i19;
                                    i38 = i20;
                                    i4 = i15;
                                }
                            }
                        } else {
                            i15 = i4;
                        }
                        bitMatrix3 = bitMatrix2;
                        codeword2 = null;
                        if (codeword2 == null) {
                        }
                        if (i16 < 0) {
                        }
                        if (i39 == -1) {
                        }
                    }
                    i13 = i37;
                    i3 = i40;
                } else {
                    arrayList = arrayList2;
                    it = it2;
                    i12 = i2;
                    i13 = i37;
                }
                i37 = i13 + 1;
                i36 = i36;
                it2 = it;
                i2 = i12;
                boundingBox = boundingBox;
                arrayList2 = arrayList;
                i4 = i4;
            }
            ArrayList arrayList3 = arrayList2;
            Iterator it3 = it2;
            int i53 = i36;
            byte[] bArr = null;
            Codeword codeword4 = (Codeword) detectionResult.barcodeMetadata;
            int i54 = codeword4.rowNumber;
            int[] iArr3 = new int[2];
            iArr3[i5] = i6 + 2;
            iArr3[i32] = i54;
            BarcodeValue[][] barcodeValueArr = (BarcodeValue[][]) Array.newInstance((Class<?>) BarcodeValue.class, iArr3);
            for (int i55 = i32; i55 < barcodeValueArr.length; i55++) {
                int i56 = i32;
                while (true) {
                    BarcodeValue[] barcodeValueArr2 = barcodeValueArr[i55];
                    if (i56 < barcodeValueArr2.length) {
                        barcodeValueArr2[i56] = new BarcodeValue();
                        i56++;
                    }
                }
            }
            detectionResult.adjustIndicatorColumnRowNumbers(keyPairArr[i32]);
            detectionResult.adjustIndicatorColumnRowNumbers(keyPairArr[i53]);
            int i57 = 928;
            while (true) {
                KeyPair keyPair3 = keyPairArr[i32];
                if (keyPair3 != null && (keyPair = keyPairArr[i53]) != null) {
                    Codeword[] codewordArr5 = (Codeword[]) keyPair3.publicKey;
                    Codeword[] codewordArr6 = (Codeword[]) keyPair.publicKey;
                    for (int i58 = i32; i58 < codewordArr5.length; i58++) {
                        Codeword codeword5 = codewordArr5[i58];
                        if (codeword5 != null && (codeword = codewordArr6[i58]) != null && codeword5.rowNumber == codeword.rowNumber) {
                            for (int i59 = i5; i59 <= i6; i59++) {
                                Codeword codeword6 = ((Codeword[]) keyPairArr[i59].publicKey)[i58];
                                if (codeword6 != null) {
                                    int i60 = codewordArr5[i58].rowNumber;
                                    codeword6.rowNumber = i60;
                                    if (!codeword6.isValidRowNumber(i60)) {
                                        ((Codeword[]) keyPairArr[i59].publicKey)[i58] = null;
                                    }
                                }
                            }
                        }
                    }
                }
                KeyPair keyPair4 = keyPairArr[i32];
                if (keyPair4 == null) {
                    i7 = i32;
                } else {
                    Codeword[] codewordArr7 = (Codeword[]) keyPair4.publicKey;
                    int i61 = i32;
                    i7 = i61;
                    while (i61 < codewordArr7.length) {
                        Codeword codeword7 = codewordArr7[i61];
                        if (codeword7 != null) {
                            int i62 = codeword7.rowNumber;
                            int i63 = i32;
                            int i64 = i5;
                            while (i64 < i53 && i63 < 2) {
                                Codeword codeword8 = ((Codeword[]) keyPairArr[i64].publicKey)[i61];
                                BitMatrix bitMatrix8 = bitMatrix2;
                                if (codeword8 != null) {
                                    if (!codeword8.isValidRowNumber(codeword8.rowNumber)) {
                                        if (codeword8.isValidRowNumber(i62)) {
                                            codeword8.rowNumber = i62;
                                            i63 = i32;
                                        } else {
                                            i63++;
                                        }
                                    }
                                    if (!codeword8.isValidRowNumber(codeword8.rowNumber)) {
                                        i7++;
                                    }
                                }
                                i64++;
                                bitMatrix2 = bitMatrix8;
                            }
                        }
                        i61++;
                        bitMatrix2 = bitMatrix2;
                    }
                }
                BitMatrix bitMatrix9 = bitMatrix2;
                KeyPair keyPair5 = keyPairArr[i53];
                if (keyPair5 == null) {
                    i8 = i32;
                } else {
                    Codeword[] codewordArr8 = (Codeword[]) keyPair5.publicKey;
                    int i65 = i32;
                    i8 = i65;
                    while (i65 < codewordArr8.length) {
                        Codeword codeword9 = codewordArr8[i65];
                        if (codeword9 != null) {
                            int i66 = codeword9.rowNumber;
                            int i67 = i32;
                            int i68 = i8;
                            int i69 = i53;
                            while (i69 > 0 && i67 < 2) {
                                Codeword codeword10 = ((Codeword[]) keyPairArr[i69].publicKey)[i65];
                                Codeword[] codewordArr9 = codewordArr8;
                                if (codeword10 != null) {
                                    if (!codeword10.isValidRowNumber(codeword10.rowNumber)) {
                                        if (codeword10.isValidRowNumber(i66)) {
                                            codeword10.rowNumber = i66;
                                            i67 = i32;
                                        } else {
                                            i67++;
                                        }
                                    }
                                    if (!codeword10.isValidRowNumber(codeword10.rowNumber)) {
                                        i68++;
                                    }
                                }
                                i69--;
                                codewordArr8 = codewordArr9;
                            }
                            codewordArr = codewordArr8;
                            i8 = i68;
                        } else {
                            codewordArr = codewordArr8;
                        }
                        i65++;
                        codewordArr8 = codewordArr;
                    }
                }
                int i70 = i7 + i8;
                if (i70 == 0) {
                    i70 = i32;
                } else {
                    int i71 = i5;
                    while (i71 < i53) {
                        Codeword[] codewordArr10 = (Codeword[]) keyPairArr[i71].publicKey;
                        int i72 = i32;
                        while (i72 < codewordArr10.length) {
                            Codeword codeword11 = codewordArr10[i72];
                            if (codeword11 != null && !codeword11.isValidRowNumber(codeword11.rowNumber)) {
                                Codeword codeword12 = codewordArr10[i72];
                                Codeword[] codewordArr11 = (Codeword[]) keyPairArr[i71 - 1].publicKey;
                                KeyPair keyPair6 = keyPairArr[i71 + 1];
                                if (keyPair6 != null) {
                                    codewordArr2 = (Codeword[]) keyPair6.publicKey;
                                } else {
                                    codewordArr2 = codewordArr11;
                                }
                                i9 = i53;
                                Codeword[] codewordArr12 = new Codeword[14];
                                codewordArr12[2] = codewordArr11[i72];
                                codewordArr12[3] = codewordArr2[i72];
                                if (i72 > 0) {
                                    int i73 = i72 - 1;
                                    codewordArr12[i32] = codewordArr10[i73];
                                    codewordArr12[4] = codewordArr11[i73];
                                    codewordArr12[c] = codewordArr2[i73];
                                }
                                if (i72 > i5) {
                                    int i74 = i72 - 2;
                                    codewordArr12[8] = codewordArr10[i74];
                                    codewordArr12[10] = codewordArr11[i74];
                                    codewordArr12[11] = codewordArr2[i74];
                                }
                                if (i72 < codewordArr10.length - 1) {
                                    int i75 = i72 + 1;
                                    codewordArr12[1] = codewordArr10[i75];
                                    codewordArr12[6] = codewordArr11[i75];
                                    codewordArr12[7] = codewordArr2[i75];
                                }
                                if (i72 < codewordArr10.length - 2) {
                                    int i76 = i72 + 2;
                                    codewordArr12[9] = codewordArr10[i76];
                                    codewordArr12[12] = codewordArr11[i76];
                                    codewordArr12[13] = codewordArr2[i76];
                                }
                                int i77 = i32;
                                while (true) {
                                    if (i77 >= 14) {
                                        break;
                                    }
                                    Codeword codeword13 = codewordArr12[i77];
                                    if (codeword13 == null || !codeword13.isValidRowNumber(codeword13.rowNumber)) {
                                        codewordArr3 = codewordArr12;
                                    } else {
                                        codewordArr3 = codewordArr12;
                                        if (codeword13.bucket == codeword12.bucket) {
                                            codeword12.rowNumber = codeword13.rowNumber;
                                            break;
                                        }
                                    }
                                    i77++;
                                    codewordArr12 = codewordArr3;
                                }
                            } else {
                                i9 = i53;
                            }
                            i72++;
                            i53 = i9;
                            i5 = 1;
                        }
                        i71++;
                        i5 = 1;
                    }
                }
                int i78 = i53;
                if (i70 <= 0 || i70 >= i57) {
                    break;
                }
                i57 = i70;
                bitMatrix2 = bitMatrix9;
                i53 = i78;
                i5 = 1;
            }
            int length2 = keyPairArr.length;
            int i79 = i32;
            int i80 = i79;
            while (i79 < length2) {
                KeyPair keyPair7 = keyPairArr[i79];
                if (keyPair7 != null) {
                    Codeword[] codewordArr13 = (Codeword[]) keyPair7.publicKey;
                    int length3 = codewordArr13.length;
                    for (int i81 = i32; i81 < length3; i81++) {
                        Codeword codeword14 = codewordArr13[i81];
                        if (codeword14 != null && (i10 = codeword14.rowNumber) >= 0 && i10 < barcodeValueArr.length) {
                            barcodeValueArr[i10][i80].setValue(codeword14.value);
                        }
                    }
                }
                i80++;
                i79++;
            }
            BarcodeValue barcodeValue = barcodeValueArr[i32][1];
            int[] value = barcodeValue.getValue();
            int i82 = codeword4.endX;
            int i83 = i6 * i54;
            int i84 = i83 - (2 << i82);
            if (value.length == 0) {
                if (i84 > 0 && i84 <= 928) {
                    barcodeValue.setValue(i84);
                } else {
                    throw NotFoundException.INSTANCE;
                }
            } else if (value[i32] != i84 && i84 > 0 && i84 <= 928) {
                barcodeValue.setValue(i84);
            }
            ArrayList arrayList4 = new ArrayList();
            int[] iArr4 = new int[i83];
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            for (int i85 = i32; i85 < i54; i85++) {
                int i86 = i32;
                while (i86 < i6) {
                    int i87 = i86 + 1;
                    int[] value2 = barcodeValueArr[i85][i87].getValue();
                    int i88 = (i85 * i6) + i86;
                    if (value2.length == 0) {
                        arrayList4.add(Integer.valueOf(i88));
                    } else if (value2.length == 1) {
                        iArr4[i88] = value2[i32];
                    } else {
                        arrayList6.add(Integer.valueOf(i88));
                        arrayList5.add(value2);
                    }
                    i86 = i87;
                }
            }
            int size = arrayList5.size();
            int[][] iArr5 = new int[size];
            for (int i89 = i32; i89 < size; i89++) {
                iArr5[i89] = (int[]) arrayList5.get(i89);
            }
            int[] intArray = PDF417Common.toIntArray(arrayList4);
            int[] intArray2 = PDF417Common.toIntArray(arrayList6);
            int length4 = intArray2.length;
            int[] iArr6 = new int[length4];
            int i90 = 100;
            while (true) {
                int i91 = i90 - 1;
                if (i90 > 0) {
                    for (int i92 = i32; i92 < length4; i92++) {
                        iArr4[intArray2[i92]] = iArr5[i92][iArr6[i92]];
                    }
                    try {
                        DecoderResult decodeCodewords = PDF417ScanningDecoder.decodeCodewords(i82, iArr4, intArray);
                        break;
                    } catch (ChecksumException unused) {
                        ArrayList arrayList7 = arrayList3;
                        byte[] bArr2 = bArr;
                        if (length4 != 0) {
                            int i93 = i32;
                            while (true) {
                                if (i93 >= length4) {
                                    break;
                                }
                                int i94 = iArr6[i93];
                                if (i94 < iArr5[i93].length - 1) {
                                    iArr6[i93] = i94 + 1;
                                    break;
                                }
                                iArr6[i93] = i32;
                                if (i93 != length4 - 1) {
                                    i93++;
                                } else {
                                    throw ChecksumException.getChecksumInstance();
                                }
                            }
                            bArr = bArr2;
                            i90 = i91;
                            arrayList3 = arrayList7;
                        } else {
                            throw ChecksumException.getChecksumInstance();
                        }
                    }
                } else {
                    throw ChecksumException.getChecksumInstance();
                }
            }
        }
        int i95 = i24;
        Result[] resultArr = (Result[]) arrayList2.toArray(EMPTY_RESULT_ARRAY);
        if (resultArr.length != 0 && (result = resultArr[i95]) != null) {
            return result;
        }
        throw NotFoundException.INSTANCE;
    }

    @Override // com.google.zxing.Reader
    public final void reset() {
    }
}
