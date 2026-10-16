package com.google.zxing.datamatrix;

import androidx.fragment.app.FragmentKt;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.PerspectiveTransform;
import com.google.zxing.common.detector.WhiteRectangleDetector;
import com.google.zxing.qrcode.decoder.Decoder;
import com.portal.wg.lite.crypto.KeyPair;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class DataMatrixReader implements Reader {
    public static final ResultPoint[] NO_POINTS = new ResultPoint[0];
    public final Decoder decoder = new Decoder(1);

    /* JADX WARN: Code restructure failed: missing block: B:92:0x018c, code lost:
    
        if ((r1.transitionsBetween(r12, r9) + r1.transitionsBetween(r13, r9)) > (r1.transitionsBetween(r12, r3) + r1.transitionsBetween(r13, r3))) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02b2  */
    @Override // com.google.zxing.Reader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Result decode(BinaryBitmap binaryBitmap, Map map) {
        DecoderResult decode;
        ResultPoint[] resultPointArr;
        Decoder decoder = this.decoder;
        if (map != null && map.containsKey(DecodeHintType.PURE_BARCODE)) {
            BitMatrix blackMatrix = binaryBitmap.getBlackMatrix();
            int[] topLeftOnBit = blackMatrix.getTopLeftOnBit();
            int[] bottomRightOnBit = blackMatrix.getBottomRightOnBit();
            if (topLeftOnBit != null && bottomRightOnBit != null) {
                int i = blackMatrix.width;
                int i2 = topLeftOnBit[0];
                int i3 = topLeftOnBit[1];
                while (i2 < i && blackMatrix.get(i2, i3)) {
                    i2++;
                }
                if (i2 != i) {
                    int i4 = topLeftOnBit[0];
                    int i5 = i2 - i4;
                    if (i5 != 0) {
                        int i6 = topLeftOnBit[1];
                        int i7 = bottomRightOnBit[1];
                        int i8 = ((bottomRightOnBit[0] - i4) + 1) / i5;
                        int i9 = ((i7 - i6) + 1) / i5;
                        if (i8 > 0 && i9 > 0) {
                            int i10 = i5 / 2;
                            int i11 = i6 + i10;
                            int i12 = i4 + i10;
                            BitMatrix bitMatrix = new BitMatrix(i8, i9);
                            for (int i13 = 0; i13 < i9; i13++) {
                                int i14 = (i13 * i5) + i11;
                                for (int i15 = 0; i15 < i8; i15++) {
                                    if (blackMatrix.get((i15 * i5) + i12, i14)) {
                                        bitMatrix.set(i15, i13);
                                    }
                                }
                            }
                            decode = decoder.decode(bitMatrix);
                            resultPointArr = NO_POINTS;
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
            KeyPair keyPair = new KeyPair(blackMatrix2, 22);
            ResultPoint[] detect = ((WhiteRectangleDetector) keyPair.publicKey).detect();
            ResultPoint resultPoint = detect[0];
            ResultPoint resultPoint2 = detect[1];
            ResultPoint resultPoint3 = detect[3];
            ResultPoint resultPoint4 = detect[2];
            int transitionsBetween = keyPair.transitionsBetween(resultPoint, resultPoint2);
            int transitionsBetween2 = keyPair.transitionsBetween(resultPoint2, resultPoint3);
            int transitionsBetween3 = keyPair.transitionsBetween(resultPoint3, resultPoint4);
            int transitionsBetween4 = keyPair.transitionsBetween(resultPoint4, resultPoint);
            ResultPoint[] resultPointArr2 = {resultPoint4, resultPoint, resultPoint2, resultPoint3};
            if (transitionsBetween > transitionsBetween2) {
                resultPointArr2[0] = resultPoint;
                resultPointArr2[1] = resultPoint2;
                resultPointArr2[2] = resultPoint3;
                resultPointArr2[3] = resultPoint4;
                transitionsBetween = transitionsBetween2;
            }
            if (transitionsBetween > transitionsBetween3) {
                resultPointArr2[0] = resultPoint2;
                resultPointArr2[1] = resultPoint3;
                resultPointArr2[2] = resultPoint4;
                resultPointArr2[3] = resultPoint;
            } else {
                transitionsBetween3 = transitionsBetween;
            }
            if (transitionsBetween3 > transitionsBetween4) {
                resultPointArr2[0] = resultPoint3;
                resultPointArr2[1] = resultPoint4;
                resultPointArr2[2] = resultPoint;
                resultPointArr2[3] = resultPoint2;
            }
            ResultPoint resultPoint5 = resultPointArr2[0];
            ResultPoint resultPoint6 = resultPointArr2[1];
            ResultPoint resultPoint7 = resultPointArr2[2];
            ResultPoint resultPoint8 = resultPointArr2[3];
            int transitionsBetween5 = (keyPair.transitionsBetween(resultPoint5, resultPoint8) + 1) << 2;
            if (keyPair.transitionsBetween(KeyPair.shiftPoint(resultPoint6, resultPoint7, transitionsBetween5), resultPoint5) < keyPair.transitionsBetween(KeyPair.shiftPoint(resultPoint7, resultPoint6, transitionsBetween5), resultPoint8)) {
                resultPointArr2[0] = resultPoint5;
                resultPointArr2[1] = resultPoint6;
                resultPointArr2[2] = resultPoint7;
                resultPointArr2[3] = resultPoint8;
            } else {
                resultPointArr2[0] = resultPoint6;
                resultPointArr2[1] = resultPoint7;
                resultPointArr2[2] = resultPoint8;
                resultPointArr2[3] = resultPoint5;
            }
            ResultPoint resultPoint9 = resultPointArr2[0];
            ResultPoint resultPoint10 = resultPointArr2[1];
            ResultPoint resultPoint11 = resultPointArr2[2];
            ResultPoint resultPoint12 = resultPointArr2[3];
            int transitionsBetween6 = keyPair.transitionsBetween(resultPoint9, resultPoint12);
            ResultPoint shiftPoint = KeyPair.shiftPoint(resultPoint9, resultPoint10, (keyPair.transitionsBetween(resultPoint10, resultPoint12) + 1) << 2);
            ResultPoint shiftPoint2 = KeyPair.shiftPoint(resultPoint11, resultPoint10, (transitionsBetween6 + 1) << 2);
            int transitionsBetween7 = keyPair.transitionsBetween(shiftPoint, resultPoint12);
            int transitionsBetween8 = keyPair.transitionsBetween(shiftPoint2, resultPoint12);
            float f = resultPoint12.x;
            float f2 = resultPoint11.x;
            float f3 = resultPoint10.x;
            float f4 = transitionsBetween7 + 1;
            float f5 = resultPoint12.y;
            float f6 = resultPoint11.y;
            float f7 = resultPoint10.y;
            ResultPoint resultPoint13 = new ResultPoint(((f2 - f3) / f4) + f, ((f6 - f7) / f4) + f5);
            float f8 = resultPoint9.x - f3;
            float f9 = transitionsBetween8 + 1;
            ResultPoint resultPoint14 = new ResultPoint((f8 / f9) + f, ((resultPoint9.y - f7) / f9) + f5);
            if (!keyPair.isValid(resultPoint13)) {
                if (!keyPair.isValid(resultPoint14)) {
                    resultPoint13 = null;
                    resultPointArr2[3] = resultPoint13;
                    if (resultPoint13 != null) {
                        ResultPoint resultPoint15 = resultPointArr2[0];
                        ResultPoint resultPoint16 = resultPointArr2[1];
                        ResultPoint resultPoint17 = resultPointArr2[2];
                        int transitionsBetween9 = keyPair.transitionsBetween(resultPoint15, resultPoint13) + 1;
                        ResultPoint shiftPoint3 = KeyPair.shiftPoint(resultPoint15, resultPoint16, (keyPair.transitionsBetween(resultPoint17, resultPoint13) + 1) << 2);
                        ResultPoint shiftPoint4 = KeyPair.shiftPoint(resultPoint17, resultPoint16, transitionsBetween9 << 2);
                        int transitionsBetween10 = keyPair.transitionsBetween(shiftPoint3, resultPoint13);
                        int i16 = transitionsBetween10 + 1;
                        int transitionsBetween11 = keyPair.transitionsBetween(shiftPoint4, resultPoint13);
                        int i17 = transitionsBetween11 + 1;
                        if ((i16 & 1) == 1) {
                            i16 = transitionsBetween10 + 2;
                        }
                        if ((i17 & 1) == 1) {
                            i17 = transitionsBetween11 + 2;
                        }
                        float f10 = (((resultPoint15.x + resultPoint16.x) + resultPoint17.x) + resultPoint13.x) / 4.0f;
                        float f11 = (((resultPoint15.y + resultPoint16.y) + resultPoint17.y) + resultPoint13.y) / 4.0f;
                        ResultPoint moveAway = KeyPair.moveAway(resultPoint15, f10, f11);
                        ResultPoint moveAway2 = KeyPair.moveAway(resultPoint16, f10, f11);
                        ResultPoint moveAway3 = KeyPair.moveAway(resultPoint17, f10, f11);
                        ResultPoint moveAway4 = KeyPair.moveAway(resultPoint13, f10, f11);
                        int i18 = i17 << 2;
                        int i19 = i16 << 2;
                        ResultPoint[] resultPointArr3 = {KeyPair.shiftPoint(KeyPair.shiftPoint(moveAway, moveAway2, i18), moveAway4, i19), KeyPair.shiftPoint(KeyPair.shiftPoint(moveAway2, moveAway, i18), moveAway3, i19), KeyPair.shiftPoint(KeyPair.shiftPoint(moveAway3, moveAway4, i18), moveAway2, i19), KeyPair.shiftPoint(KeyPair.shiftPoint(moveAway4, moveAway3, i18), moveAway, i19)};
                        ResultPoint resultPoint18 = resultPointArr3[0];
                        ResultPoint resultPoint19 = resultPointArr3[1];
                        ResultPoint resultPoint20 = resultPointArr3[2];
                        ResultPoint resultPoint21 = resultPointArr3[3];
                        int transitionsBetween12 = keyPair.transitionsBetween(resultPoint18, resultPoint21);
                        int i20 = transitionsBetween12 + 1;
                        int transitionsBetween13 = keyPair.transitionsBetween(resultPoint20, resultPoint21);
                        int i21 = transitionsBetween13 + 1;
                        if ((i20 & 1) == 1) {
                            i20 = transitionsBetween12 + 2;
                        }
                        if ((i21 & 1) == 1) {
                            i21 = transitionsBetween13 + 2;
                        }
                        if (i20 * 4 < i21 * 7 && i21 * 4 < i20 * 7) {
                            i20 = Math.max(i20, i21);
                            i21 = i20;
                        }
                        float f12 = i20 - 0.5f;
                        float f13 = i21 - 0.5f;
                        decode = decoder.decode(FragmentKt.sampleGrid(blackMatrix2, i20, i21, PerspectiveTransform.quadrilateralToQuadrilateral(0.5f, 0.5f, f12, 0.5f, f12, f13, 0.5f, f13, resultPoint18.x, resultPoint18.y, resultPoint21.x, resultPoint21.y, resultPoint20.x, resultPoint20.y, resultPoint19.x, resultPoint19.y)));
                        resultPointArr = new ResultPoint[]{resultPoint18, resultPoint19, resultPoint20, resultPoint21};
                    } else {
                        throw NotFoundException.INSTANCE;
                    }
                }
                resultPoint13 = resultPoint14;
                resultPointArr2[3] = resultPoint13;
                if (resultPoint13 != null) {
                }
            } else {
                if (keyPair.isValid(resultPoint14)) {
                }
                resultPointArr2[3] = resultPoint13;
                if (resultPoint13 != null) {
                }
            }
        }
        Result result = new Result(decode.text, decode.rawBytes, resultPointArr, BarcodeFormat.DATA_MATRIX);
        List list = decode.byteSegments;
        if (list != null) {
            result.putMetadata(ResultMetadataType.BYTE_SEGMENTS, list);
        }
        String str = decode.ecLevel;
        if (str != null) {
            result.putMetadata(ResultMetadataType.ERROR_CORRECTION_LEVEL, str);
        }
        return result;
    }

    @Override // com.google.zxing.Reader
    public final void reset() {
    }
}
