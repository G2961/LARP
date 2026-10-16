package com.google.zxing.maxicode;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.maxicode.decoder.BitMatrixParser;
import com.google.zxing.qrcode.decoder.Decoder;
import java.text.DecimalFormat;
import java.util.Map;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class MaxiCodeReader implements Reader {
    public static final ResultPoint[] NO_POINTS = new ResultPoint[0];
    public final Decoder decoder = new Decoder(2);

    @Override // com.google.zxing.Reader
    public final Result decode(BinaryBitmap binaryBitmap, Map map) {
        int[] iArr;
        int i;
        byte[] bArr;
        String valueOf;
        boolean z;
        BitMatrix blackMatrix = binaryBitmap.getBlackMatrix();
        int i2 = blackMatrix.width;
        int i3 = blackMatrix.height;
        int i4 = -1;
        int i5 = i3;
        int i6 = -1;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            while (true) {
                int i9 = blackMatrix.rowSize;
                if (i8 < i9) {
                    int i10 = blackMatrix.bits[(i9 * i7) + i8];
                    if (i10 != 0) {
                        if (i7 < i5) {
                            i5 = i7;
                        }
                        if (i7 > i6) {
                            i6 = i7;
                        }
                        int i11 = i8 << 5;
                        if (i11 < i2) {
                            int i12 = 0;
                            while ((i10 << (31 - i12)) == 0) {
                                i12++;
                            }
                            int i13 = i12 + i11;
                            if (i13 < i2) {
                                i2 = i13;
                            }
                        }
                        if (i11 + 31 > i4) {
                            int i14 = 31;
                            while ((i10 >>> i14) == 0) {
                                i14--;
                            }
                            int i15 = i11 + i14;
                            if (i15 > i4) {
                                i4 = i15;
                            }
                        }
                    }
                    i8++;
                }
            }
        }
        if (i4 >= i2 && i6 >= i5) {
            iArr = new int[]{i2, i5, (i4 - i2) + 1, (i6 - i5) + 1};
        } else {
            iArr = null;
        }
        if (iArr != null) {
            int i16 = iArr[0];
            int i17 = iArr[1];
            int i18 = iArr[2];
            int i19 = iArr[3];
            int i20 = (30 + 31) / 32;
            int[] iArr2 = new int[i20 * 33];
            int i21 = 0;
            while (true) {
                if (i21 >= 33) {
                    break;
                }
                int i22 = (((i19 / 2) + (i21 * i19)) / 33) + i17;
                for (int i23 = 0; i23 < 30; i23++) {
                    if (blackMatrix.get((((((i21 & 1) * i18) / 2) + ((i18 / 2) + (i23 * i18))) / 30) + i16, i22)) {
                        int i24 = (i23 / 32) + (i21 * i20);
                        iArr2[i24] = iArr2[i24] | (1 << (i23 & 31));
                    }
                }
                i21++;
            }
            Decoder decoder = this.decoder;
            decoder.getClass();
            byte[] bArr2 = new byte[144];
            int i25 = 0;
            for (i = 33; i25 < i; i = 33) {
                int[] iArr3 = BitMatrixParser.BITNR[i25];
                for (int i26 = 0; i26 < 30; i26++) {
                    int i27 = iArr3[i26];
                    if (i27 >= 0) {
                        if (((iArr2[(i26 / 32) + (i25 * i20)] >>> (i26 & 31)) & 1) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            int i28 = i27 / 6;
                            bArr2[i28] = (byte) (bArr2[i28] | ((byte) (1 << (5 - (i27 % 6)))));
                        }
                    }
                }
                i25++;
            }
            decoder.correctErrors(bArr2, 0, 10, 10, 0);
            int i29 = bArr2[0] & 15;
            if (i29 != 2 && i29 != 3 && i29 != 4) {
                if (i29 == 5) {
                    decoder.correctErrors(bArr2, 20, 68, 56, 1);
                    decoder.correctErrors(bArr2, 20, 68, 56, 2);
                    bArr = new byte[78];
                } else {
                    throw FormatException.getFormatInstance();
                }
            } else {
                decoder.correctErrors(bArr2, 20, 84, 40, 1);
                decoder.correctErrors(bArr2, 20, 84, 40, 2);
                bArr = new byte[94];
            }
            System.arraycopy(bArr2, 0, bArr, 0, 10);
            System.arraycopy(bArr2, 20, bArr, 10, bArr.length - 10);
            StringBuilder sb = new StringBuilder(144);
            if (i29 != 2 && i29 != 3) {
                if (i29 != 4) {
                    if (i29 == 5) {
                        sb.append(BitMatrixParser.getMessage(bArr, 1, 77));
                    }
                } else {
                    sb.append(BitMatrixParser.getMessage(bArr, 1, 93));
                }
            } else {
                if (i29 == 2) {
                    valueOf = new DecimalFormat("0000000000".substring(0, BitMatrixParser.getInt(bArr, new byte[]{39, 40, 41, 42, 31, 32}))).format(BitMatrixParser.getInt(bArr, new byte[]{33, 34, 35, 36, 25, 26, 27, 28, 29, 30, 19, 20, 21, 22, 23, 24, 13, 14, 15, 16, 17, 18, 7, 8, 9, 10, 11, 12, 1, 2}));
                } else {
                    String[] strArr = BitMatrixParser.SETS;
                    valueOf = String.valueOf(new char[]{strArr[0].charAt(BitMatrixParser.getInt(bArr, new byte[]{39, 40, 41, 42, 31, 32})), strArr[0].charAt(BitMatrixParser.getInt(bArr, new byte[]{33, 34, 35, 36, 25, 26})), strArr[0].charAt(BitMatrixParser.getInt(bArr, new byte[]{27, 28, 29, 30, 19, 20})), strArr[0].charAt(BitMatrixParser.getInt(bArr, new byte[]{21, 22, 23, 24, 13, 14})), strArr[0].charAt(BitMatrixParser.getInt(bArr, new byte[]{15, 16, 17, 18, 7, 8})), strArr[0].charAt(BitMatrixParser.getInt(bArr, new byte[]{9, 10, 11, 12, 1, 2}))});
                }
                DecimalFormat decimalFormat = new DecimalFormat("000");
                String format = decimalFormat.format(BitMatrixParser.getInt(bArr, new byte[]{53, 54, 43, 44, 45, 46, 47, 48, 37, 38}));
                String format2 = decimalFormat.format(BitMatrixParser.getInt(bArr, new byte[]{55, 56, 57, 58, 59, 60, 49, 50, 51, 52}));
                sb.append(BitMatrixParser.getMessage(bArr, 10, 84));
                if (sb.toString().startsWith("[)>\u001e01\u001d")) {
                    sb.insert(9, valueOf + (char) 29 + format + (char) 29 + format2 + (char) 29);
                } else {
                    sb.insert(0, valueOf + (char) 29 + format + (char) 29 + format2 + (char) 29);
                }
            }
            String sb2 = sb.toString();
            String valueOf2 = String.valueOf(i29);
            Result result = new Result(sb2, bArr, NO_POINTS, BarcodeFormat.MAXICODE);
            if (valueOf2 != null) {
                result.putMetadata(ResultMetadataType.ERROR_CORRECTION_LEVEL, valueOf2);
            }
            return result;
        }
        throw NotFoundException.INSTANCE;
    }

    @Override // com.google.zxing.Reader
    public final void reset() {
    }
}
