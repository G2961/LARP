package com.google.zxing.pdf417.decoder;

import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.fragment.app.FragmentKt;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.pdf417.PDF417Common;
import com.google.zxing.pdf417.decoder.ec.ModulusGF;
import com.portal.wg.lite.crypto.KeyPair;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import kotlinx.coroutines.flow.SafeFlow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class PDF417ScanningDecoder {
    public static final SafeFlow errorCorrection = new SafeFlow();

    public static BoundingBox adjustBoundingBox(DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumn) {
        ResultPoint resultPoint;
        ResultPoint resultPoint2;
        int[] iArr;
        int i;
        ResultPoint resultPoint3;
        ResultPoint resultPoint4;
        ResultPoint resultPoint5;
        ResultPoint resultPoint6;
        ResultPoint resultPoint7;
        ResultPoint resultPoint8;
        if (detectionResultRowIndicatorColumn == null) {
            return null;
        }
        boolean z = detectionResultRowIndicatorColumn.isLeft;
        BoundingBox boundingBox = (BoundingBox) detectionResultRowIndicatorColumn.privateKey;
        Codeword[] codewordArr = (Codeword[]) detectionResultRowIndicatorColumn.publicKey;
        Codeword barcodeMetadata = detectionResultRowIndicatorColumn.getBarcodeMetadata();
        int i2 = -1;
        int i3 = 0;
        if (barcodeMetadata == null) {
            iArr = null;
        } else {
            int i4 = barcodeMetadata.rowNumber;
            if (z) {
                resultPoint = boundingBox.topLeft;
            } else {
                resultPoint = boundingBox.topRight;
            }
            if (z) {
                resultPoint2 = boundingBox.bottomLeft;
            } else {
                resultPoint2 = boundingBox.bottomRight;
            }
            int imageRowToCodewordIndex = detectionResultRowIndicatorColumn.imageRowToCodewordIndex((int) resultPoint2.y);
            int i5 = -1;
            int i6 = 1;
            int i7 = 0;
            for (int imageRowToCodewordIndex2 = detectionResultRowIndicatorColumn.imageRowToCodewordIndex((int) resultPoint.y); imageRowToCodewordIndex2 < imageRowToCodewordIndex; imageRowToCodewordIndex2++) {
                Codeword codeword = codewordArr[imageRowToCodewordIndex2];
                if (codeword != null) {
                    codeword.setRowNumberAsRowIndicatorColumn();
                    int i8 = codeword.rowNumber;
                    int i9 = i8 - i5;
                    if (i9 == 0) {
                        i7++;
                    } else if (i9 == 1) {
                        i6 = Math.max(i6, i7);
                        i5 = codeword.rowNumber;
                        i7 = 1;
                    } else if (i8 >= i4) {
                        codewordArr[imageRowToCodewordIndex2] = null;
                    } else {
                        i7 = 1;
                        i5 = i8;
                    }
                }
            }
            iArr = new int[i4];
            for (Codeword codeword2 : codewordArr) {
                if (codeword2 != null && (i = codeword2.rowNumber) < i4) {
                    iArr[i] = iArr[i] + 1;
                }
            }
        }
        if (iArr == null) {
            return null;
        }
        for (int i10 : iArr) {
            i2 = Math.max(i2, i10);
        }
        int i11 = 0;
        for (int i12 : iArr) {
            i11 += i2 - i12;
            if (i12 > 0) {
                break;
            }
        }
        for (int i13 = 0; i11 > 0 && codewordArr[i13] == null; i13++) {
            i11--;
        }
        int i14 = 0;
        for (int length = iArr.length - 1; length >= 0; length--) {
            int i15 = iArr[length];
            i14 += i2 - i15;
            if (i15 > 0) {
                break;
            }
        }
        for (int length2 = codewordArr.length - 1; i14 > 0 && codewordArr[length2] == null; length2--) {
            i14--;
        }
        ResultPoint resultPoint9 = boundingBox.topLeft;
        ResultPoint resultPoint10 = boundingBox.bottomLeft;
        ResultPoint resultPoint11 = boundingBox.topRight;
        ResultPoint resultPoint12 = boundingBox.bottomRight;
        if (i11 > 0) {
            if (z) {
                resultPoint8 = resultPoint9;
            } else {
                resultPoint8 = resultPoint11;
            }
            int i16 = ((int) resultPoint8.y) - i11;
            if (i16 >= 0) {
                i3 = i16;
            }
            ResultPoint resultPoint13 = new ResultPoint(resultPoint8.x, i3);
            if (z) {
                resultPoint4 = resultPoint11;
                resultPoint3 = resultPoint13;
            } else {
                resultPoint3 = resultPoint9;
                resultPoint4 = resultPoint13;
            }
        } else {
            resultPoint3 = resultPoint9;
            resultPoint4 = resultPoint11;
        }
        if (i14 > 0) {
            if (z) {
                resultPoint7 = resultPoint10;
            } else {
                resultPoint7 = resultPoint12;
            }
            int i17 = ((int) resultPoint7.y) + i14;
            int i18 = boundingBox.image.height;
            if (i17 >= i18) {
                i17 = i18 - 1;
            }
            ResultPoint resultPoint14 = new ResultPoint(resultPoint7.x, i17);
            if (z) {
                resultPoint5 = resultPoint14;
            } else {
                resultPoint5 = resultPoint10;
                resultPoint6 = resultPoint14;
                return new BoundingBox(boundingBox.image, resultPoint3, resultPoint5, resultPoint4, resultPoint6);
            }
        } else {
            resultPoint5 = resultPoint10;
        }
        resultPoint6 = resultPoint12;
        return new BoundingBox(boundingBox.image, resultPoint3, resultPoint5, resultPoint4, resultPoint6);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x03fc, code lost:
    
        throw com.google.zxing.FormatException.getFormatInstance();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:194:0x02eb. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:195:0x02ee. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0407  */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.google.zxing.pdf417.PDF417ResultMetadata, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DecoderResult decodeCodewords(int i, int[] iArr, int[] iArr2) {
        int[] iArr3;
        char c;
        int i2;
        int i3;
        long j;
        int i4;
        int i5;
        int i6;
        KeyPair keyPair;
        KeyPair keyPair2;
        int i7;
        int i8;
        if (iArr.length != 0) {
            int i9 = 1;
            int i10 = 1 << (i + 1);
            if (iArr2.length <= (i10 / 2) + 3 && i10 >= 0 && i10 <= 512) {
                ModulusGF modulusGF = (ModulusGF) errorCorrection.block;
                if (iArr.length != 0) {
                    int length = iArr.length;
                    int i11 = 0;
                    if (length > 1 && iArr[0] == 0) {
                        int i12 = 1;
                        while (i12 < length && iArr[i12] == 0) {
                            i12++;
                        }
                        if (i12 == length) {
                            iArr3 = new int[]{0};
                        } else {
                            int i13 = length - i12;
                            int[] iArr4 = new int[i13];
                            System.arraycopy(iArr, i12, iArr4, 0, i13);
                            iArr3 = iArr4;
                        }
                    } else {
                        iArr3 = iArr;
                    }
                    int[] iArr5 = new int[i10];
                    boolean z = false;
                    for (int i14 = i10; i14 > 0; i14--) {
                        int i15 = modulusGF.expTable[i14];
                        if (i15 == 0) {
                            i8 = iArr3[iArr3.length - 1];
                        } else {
                            if (i15 == 1) {
                                i7 = 0;
                                for (int i16 : iArr3) {
                                    i7 = modulusGF.add(i7, i16);
                                }
                            } else {
                                i7 = iArr3[0];
                                int length2 = iArr3.length;
                                for (int i17 = 1; i17 < length2; i17++) {
                                    i7 = modulusGF.add(modulusGF.multiply(i15, i7), iArr3[i17]);
                                }
                            }
                            i8 = i7;
                        }
                        iArr5[i10 - i14] = i8;
                        if (i8 != 0) {
                            z = true;
                        }
                    }
                    if (z) {
                        KeyPair keyPair3 = modulusGF.one;
                        KeyPair keyPair4 = modulusGF.zero;
                        for (int i18 : iArr2) {
                            keyPair3 = keyPair3.multiply(new KeyPair(modulusGF, new int[]{(929 - modulusGF.expTable[(iArr.length - 1) - i18]) % 929, 1}));
                        }
                        KeyPair keyPair5 = new KeyPair(modulusGF, iArr5);
                        if (i10 >= 0) {
                            int[] iArr6 = new int[i10 + 1];
                            iArr6[0] = 1;
                            KeyPair keyPair6 = new KeyPair(modulusGF, iArr6);
                            if (keyPair6.getDegree() >= keyPair5.getDegree()) {
                                keyPair6 = keyPair5;
                                keyPair5 = keyPair6;
                            }
                            KeyPair keyPair7 = keyPair5;
                            KeyPair keyPair8 = keyPair6;
                            KeyPair keyPair9 = modulusGF.one;
                            KeyPair keyPair10 = keyPair4;
                            while (keyPair8.getDegree() >= i10 / 2) {
                                if (!keyPair8.isZero()) {
                                    int inverse = modulusGF.inverse(keyPair8.getCoefficient(keyPair8.getDegree()));
                                    KeyPair keyPair11 = keyPair4;
                                    while (keyPair7.getDegree() >= keyPair8.getDegree() && !keyPair7.isZero()) {
                                        int degree = keyPair7.getDegree() - keyPair8.getDegree();
                                        int multiply = modulusGF.multiply(keyPair7.getCoefficient(keyPair7.getDegree()), inverse);
                                        if (degree >= 0) {
                                            if (multiply == 0) {
                                                i6 = i9;
                                                keyPair = keyPair4;
                                            } else {
                                                int[] iArr7 = new int[degree + 1];
                                                iArr7[i11] = multiply;
                                                i6 = i9;
                                                keyPair = new KeyPair(modulusGF, iArr7);
                                            }
                                            keyPair11 = keyPair11.add(keyPair);
                                            int[] iArr8 = (int[]) keyPair8.publicKey;
                                            ModulusGF modulusGF2 = (ModulusGF) keyPair8.privateKey;
                                            if (degree >= 0) {
                                                if (multiply == 0) {
                                                    keyPair2 = modulusGF2.zero;
                                                } else {
                                                    int length3 = iArr8.length;
                                                    int[] iArr9 = new int[degree + length3];
                                                    int i19 = 0;
                                                    while (i19 < length3) {
                                                        int[] iArr10 = iArr8;
                                                        iArr9[i19] = modulusGF2.multiply(iArr10[i19], multiply);
                                                        i19++;
                                                        iArr8 = iArr10;
                                                    }
                                                    keyPair2 = new KeyPair(modulusGF2, iArr9);
                                                }
                                                keyPair7 = keyPair7.subtract(keyPair2);
                                                i9 = i6;
                                                i11 = 0;
                                            } else {
                                                throw new IllegalArgumentException();
                                            }
                                        } else {
                                            throw new IllegalArgumentException();
                                        }
                                    }
                                    int i20 = i9;
                                    KeyPair subtract = keyPair11.multiply(keyPair9).subtract(keyPair10);
                                    ModulusGF modulusGF3 = (ModulusGF) subtract.privateKey;
                                    int[] iArr11 = (int[]) subtract.publicKey;
                                    int length4 = iArr11.length;
                                    int[] iArr12 = new int[length4];
                                    for (int i21 = 0; i21 < length4; i21++) {
                                        int i22 = iArr11[i21];
                                        modulusGF3.getClass();
                                        iArr12[i21] = (929 - i22) % 929;
                                    }
                                    KeyPair keyPair12 = new KeyPair(modulusGF3, iArr12);
                                    KeyPair keyPair13 = keyPair7;
                                    keyPair7 = keyPair8;
                                    keyPair8 = keyPair13;
                                    keyPair10 = keyPair9;
                                    i11 = 0;
                                    keyPair9 = keyPair12;
                                    i9 = i20;
                                } else {
                                    throw ChecksumException.getChecksumInstance();
                                }
                            }
                            int i23 = i9;
                            int i24 = i11;
                            int coefficient = keyPair9.getCoefficient(i24);
                            if (coefficient != 0) {
                                int inverse2 = modulusGF.inverse(coefficient);
                                KeyPair[] keyPairArr = {keyPair9.multiply$1(inverse2), keyPair8.multiply$1(inverse2)};
                                KeyPair keyPair14 = keyPairArr[i24];
                                KeyPair keyPair15 = keyPairArr[i23];
                                int degree2 = keyPair14.getDegree();
                                int[] iArr13 = new int[degree2];
                                int i25 = 0;
                                for (int i26 = i23; i26 < 929 && i25 < degree2; i26++) {
                                    if (keyPair14.evaluateAt(i26) == 0) {
                                        iArr13[i25] = modulusGF.inverse(i26);
                                        i25++;
                                    }
                                }
                                if (i25 == degree2) {
                                    int degree3 = keyPair14.getDegree();
                                    int[] iArr14 = new int[degree3];
                                    for (int i27 = i23; i27 <= degree3; i27++) {
                                        iArr14[degree3 - i27] = modulusGF.multiply(i27, keyPair14.getCoefficient(i27));
                                    }
                                    if (degree3 != 0) {
                                        if (degree3 > i23 && iArr14[0] == 0) {
                                            int i28 = 1;
                                            while (i28 < degree3 && iArr14[i28] == 0) {
                                                i28++;
                                            }
                                            if (i28 == degree3) {
                                                iArr14 = new int[]{0};
                                            } else {
                                                int i29 = degree3 - i28;
                                                int[] iArr15 = new int[i29];
                                                System.arraycopy(iArr14, i28, iArr15, 0, i29);
                                                iArr14 = iArr15;
                                            }
                                        }
                                        int[] iArr16 = new int[degree2];
                                        for (int i30 = 0; i30 < degree2; i30++) {
                                            int inverse3 = modulusGF.inverse(iArr13[i30]);
                                            int evaluateAt = (929 - keyPair15.evaluateAt(inverse3)) % 929;
                                            if (inverse3 == 0) {
                                                i5 = iArr14[iArr14.length - 1];
                                            } else if (inverse3 == 1) {
                                                int i31 = 0;
                                                for (int i32 : iArr14) {
                                                    i31 = modulusGF.add(i31, i32);
                                                }
                                                i5 = i31;
                                            } else {
                                                int i33 = iArr14[0];
                                                int length5 = iArr14.length;
                                                for (int i34 = 1; i34 < length5; i34++) {
                                                    i33 = modulusGF.add(modulusGF.multiply(inverse3, i33), iArr14[i34]);
                                                }
                                                i5 = i33;
                                            }
                                            iArr16[i30] = modulusGF.multiply(evaluateAt, modulusGF.inverse(i5));
                                        }
                                        for (int i35 = 0; i35 < degree2; i35++) {
                                            int length6 = iArr.length - 1;
                                            int i36 = iArr13[i35];
                                            if (i36 != 0) {
                                                int i37 = length6 - modulusGF.logTable[i36];
                                                if (i37 >= 0) {
                                                    iArr[i37] = ((929 + iArr[i37]) - iArr16[i35]) % 929;
                                                } else {
                                                    throw ChecksumException.getChecksumInstance();
                                                }
                                            } else {
                                                throw new IllegalArgumentException();
                                            }
                                        }
                                    } else {
                                        throw new IllegalArgumentException();
                                    }
                                } else {
                                    throw ChecksumException.getChecksumInstance();
                                }
                            } else {
                                throw ChecksumException.getChecksumInstance();
                            }
                        } else {
                            throw new IllegalArgumentException();
                        }
                    }
                    if (iArr.length >= 4) {
                        int i38 = iArr[0];
                        if (i38 <= iArr.length) {
                            if (i38 == 0) {
                                if (i10 < iArr.length) {
                                    iArr[0] = iArr.length - i10;
                                } else {
                                    throw FormatException.getFormatInstance();
                                }
                            }
                            String valueOf = String.valueOf(i);
                            char[] cArr = DecodedBitStreamParser.PUNCT_CHARS;
                            StringBuilder sb = new StringBuilder(iArr.length << 1);
                            Charset charset = StandardCharsets.ISO_8859_1;
                            int i39 = iArr[1];
                            ?? obj = new Object();
                            int i40 = 2;
                            int i41 = 2;
                            char c2 = 0;
                            while (true) {
                                int i42 = iArr[c2];
                                if (i41 < i42) {
                                    if (i39 != 913) {
                                        switch (i39) {
                                            case 900:
                                                c = 0;
                                                i2 = DecodedBitStreamParser.textCompaction(iArr, i41, sb);
                                                break;
                                            case 901:
                                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                long j2 = 900;
                                                if (i39 != 901) {
                                                    if (i39 == 924) {
                                                        int i43 = i41;
                                                        long j3 = 0;
                                                        boolean z2 = false;
                                                        int i44 = 0;
                                                        while (i43 < iArr[0] && !z2) {
                                                            int i45 = i43 + 1;
                                                            int i46 = iArr[i43];
                                                            if (i46 < 900) {
                                                                i44++;
                                                                j3 = (j3 * j2) + i46;
                                                            } else {
                                                                if (i46 != 928) {
                                                                    switch (i46) {
                                                                        case 900:
                                                                        case 901:
                                                                        case 902:
                                                                            break;
                                                                        default:
                                                                            switch (i46) {
                                                                            }
                                                                    }
                                                                }
                                                                z2 = true;
                                                                if (i44 % 5 != 0 && i44 > 0) {
                                                                    int i47 = 0;
                                                                    while (i47 < 6) {
                                                                        byteArrayOutputStream.write((byte) (j3 >> ((5 - i47) * 8)));
                                                                        i47++;
                                                                        j2 = j2;
                                                                    }
                                                                    j = j2;
                                                                    j3 = 0;
                                                                    i44 = 0;
                                                                } else {
                                                                    j = j2;
                                                                }
                                                                j2 = j;
                                                            }
                                                            i43 = i45;
                                                            if (i44 % 5 != 0) {
                                                            }
                                                            j = j2;
                                                            j2 = j;
                                                        }
                                                        i41 = i43;
                                                    }
                                                    c = 0;
                                                } else {
                                                    int[] iArr17 = new int[6];
                                                    int i48 = iArr[i41];
                                                    long j4 = 0;
                                                    c = 0;
                                                    boolean z3 = false;
                                                    i41++;
                                                    int i49 = 0;
                                                    while (true) {
                                                        i3 = iArr[0];
                                                        if (i41 < i3 && !z3) {
                                                            int i50 = i49 + 1;
                                                            iArr17[i49] = i48;
                                                            j4 = (j4 * 900) + i48;
                                                            int i51 = i41 + 1;
                                                            i48 = iArr[i41];
                                                            if (i48 != 928) {
                                                                switch (i48) {
                                                                    case 900:
                                                                    case 901:
                                                                    case 902:
                                                                        break;
                                                                    default:
                                                                        switch (i48) {
                                                                            case 922:
                                                                            case 923:
                                                                            case 924:
                                                                                break;
                                                                            default:
                                                                                if (i50 % 5 == 0 && i50 > 0) {
                                                                                    for (int i52 = 0; i52 < 6; i52++) {
                                                                                        byteArrayOutputStream.write((byte) (j4 >> ((5 - i52) * 8)));
                                                                                    }
                                                                                    i41 = i51;
                                                                                    j4 = 0;
                                                                                    i49 = 0;
                                                                                    break;
                                                                                } else {
                                                                                    i41 = i51;
                                                                                    i49 = i50;
                                                                                    break;
                                                                                }
                                                                                break;
                                                                        }
                                                                }
                                                            }
                                                            i49 = i50;
                                                            z3 = true;
                                                        }
                                                    }
                                                    if (i41 == i3 && i48 < 900) {
                                                        iArr17[i49] = i48;
                                                        i49++;
                                                    }
                                                    for (int i53 = 0; i53 < i49; i53++) {
                                                        byteArrayOutputStream.write((byte) iArr17[i53]);
                                                    }
                                                }
                                                sb.append(new String(byteArrayOutputStream.toByteArray(), charset));
                                                i2 = i41;
                                                break;
                                            case 902:
                                                i2 = DecodedBitStreamParser.numericCompaction(iArr, i41, sb);
                                                c = 0;
                                                break;
                                            default:
                                                switch (i39) {
                                                    case 922:
                                                    case 923:
                                                        throw FormatException.getFormatInstance();
                                                    case 924:
                                                        break;
                                                    case 925:
                                                        i2 = i41 + 1;
                                                        c = 0;
                                                        break;
                                                    case 926:
                                                        i2 = i41 + 2;
                                                        c = 0;
                                                        break;
                                                    case 927:
                                                        i2 = i41 + 1;
                                                        int i54 = iArr[i41];
                                                        HashMap hashMap = CharacterSetECI.VALUE_TO_ECI;
                                                        if (i54 >= 0 && i54 < 900) {
                                                            charset = Charset.forName(((CharacterSetECI) CharacterSetECI.VALUE_TO_ECI.get(Integer.valueOf(i54))).name());
                                                            c = 0;
                                                            break;
                                                        }
                                                        break;
                                                    case 928:
                                                        if (i41 + 2 <= i42) {
                                                            int[] iArr18 = new int[i40];
                                                            int i55 = 0;
                                                            while (i55 < i40) {
                                                                iArr18[i55] = iArr[i41];
                                                                i55++;
                                                                i41++;
                                                            }
                                                            Integer.parseInt(DecodedBitStreamParser.decodeBase900toBase10(iArr18, i40));
                                                            i2 = DecodedBitStreamParser.textCompaction(iArr, i41, new StringBuilder());
                                                            if (iArr[i2] == 923) {
                                                                i4 = i2 + 1;
                                                            } else {
                                                                i4 = -1;
                                                            }
                                                            while (i2 < iArr[0]) {
                                                                int i56 = iArr[i2];
                                                                if (i56 != 922) {
                                                                    if (i56 == 923) {
                                                                        switch (iArr[i2 + 1]) {
                                                                            case 0:
                                                                                i2 = DecodedBitStreamParser.textCompaction(iArr, i2 + 2, new StringBuilder());
                                                                                break;
                                                                            case 1:
                                                                                StringBuilder sb2 = new StringBuilder();
                                                                                i2 = DecodedBitStreamParser.numericCompaction(iArr, i2 + 2, sb2);
                                                                                Integer.parseInt(sb2.toString());
                                                                                break;
                                                                            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                                                                                StringBuilder sb3 = new StringBuilder();
                                                                                i2 = DecodedBitStreamParser.numericCompaction(iArr, i2 + 2, sb3);
                                                                                Long.parseLong(sb3.toString());
                                                                                break;
                                                                            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                                                                                i2 = DecodedBitStreamParser.textCompaction(iArr, i2 + 2, new StringBuilder());
                                                                                break;
                                                                            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                                                                                i2 = DecodedBitStreamParser.textCompaction(iArr, i2 + 2, new StringBuilder());
                                                                                break;
                                                                            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                                                                                StringBuilder sb4 = new StringBuilder();
                                                                                i2 = DecodedBitStreamParser.numericCompaction(iArr, i2 + 2, sb4);
                                                                                Long.parseLong(sb4.toString());
                                                                                break;
                                                                            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                                                                                StringBuilder sb5 = new StringBuilder();
                                                                                i2 = DecodedBitStreamParser.numericCompaction(iArr, i2 + 2, sb5);
                                                                                Integer.parseInt(sb5.toString());
                                                                                break;
                                                                            default:
                                                                                throw FormatException.getFormatInstance();
                                                                        }
                                                                    } else {
                                                                        throw FormatException.getFormatInstance();
                                                                    }
                                                                } else {
                                                                    i2++;
                                                                    obj.lastSegment = true;
                                                                }
                                                            }
                                                            if (i4 != -1) {
                                                                int i57 = i2 - i4;
                                                                if (obj.lastSegment) {
                                                                    i57--;
                                                                }
                                                                Arrays.copyOfRange(iArr, i4, i57 + i4);
                                                            }
                                                            c = 0;
                                                            break;
                                                        } else {
                                                            throw FormatException.getFormatInstance();
                                                        }
                                                    default:
                                                        i2 = DecodedBitStreamParser.textCompaction(iArr, i41 - 1, sb);
                                                        c = 0;
                                                        break;
                                                }
                                        }
                                    } else {
                                        c = 0;
                                        i2 = i41 + 1;
                                        sb.append((char) iArr[i41]);
                                    }
                                    if (i2 < iArr.length) {
                                        i41 = i2 + 1;
                                        i39 = iArr[i2];
                                        c2 = c;
                                        i40 = 2;
                                    } else {
                                        throw FormatException.getFormatInstance();
                                    }
                                } else {
                                    if (sb.length() != 0) {
                                        DecoderResult decoderResult = new DecoderResult(null, sb.toString(), null, valueOf);
                                        decoderResult.other = obj;
                                        return decoderResult;
                                    }
                                    throw FormatException.getFormatInstance();
                                }
                            }
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    } else {
                        throw FormatException.getFormatInstance();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            } else {
                throw ChecksumException.getChecksumInstance();
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x0032, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0032, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0032, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060 A[EDGE_INSN: B:32:0x0060->B:33:0x0060 BREAK  A[LOOP:2: B:20:0x0045->B:28:0x0045], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Codeword detectCodeword(BitMatrix bitMatrix, int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        int i7;
        Codeword codeword;
        int i8;
        Codeword codeword2;
        int i9 = i;
        int i10 = z ? -1 : 1;
        boolean z2 = z;
        int i11 = i3;
        int i12 = 0;
        loop0: while (true) {
            if (i12 >= 2) {
                break;
            }
            while (true) {
                if (z2) {
                    if (i11 < i9) {
                        break;
                    }
                    if (z2 != bitMatrix.get(i11, i4)) {
                        if (Math.abs(i3 - i11) > 2) {
                            i11 = i3;
                            break loop0;
                        }
                        i11 += i10;
                    }
                } else {
                    if (i11 >= i2) {
                        break;
                    }
                    if (z2 != bitMatrix.get(i11, i4)) {
                        break;
                    }
                }
            }
            i10 = -i10;
            z2 = !z2;
            i12++;
        }
        int[] iArr = new int[8];
        int i13 = z ? 1 : -1;
        boolean z3 = z;
        int i14 = 0;
        int i15 = i11;
        while (true) {
            if (z) {
                if (i15 >= i2) {
                    break;
                }
                if (i14 < 8) {
                    break;
                }
                if (bitMatrix.get(i15, i4) == z3) {
                    iArr[i14] = iArr[i14] + 1;
                    i15 += i13;
                } else {
                    i14++;
                    z3 = !z3;
                }
            } else {
                if (i15 < i9) {
                    break;
                }
                if (i14 < 8) {
                }
            }
        }
        if (i14 != 8) {
            if (z) {
                i9 = i2;
            }
            if (i15 != i9 || i14 != 7) {
                iArr = null;
            }
        }
        if (iArr != null) {
            int sum = FragmentKt.sum(iArr);
            if (z) {
                i7 = i11 + sum;
            } else {
                for (int i16 = 0; i16 < iArr.length / 2; i16++) {
                    int i17 = iArr[i16];
                    iArr[i16] = iArr[(iArr.length - 1) - i16];
                    iArr[(iArr.length - 1) - i16] = i17;
                }
                int i18 = i11;
                i11 -= sum;
                i7 = i18;
            }
            if (i5 - 2 <= sum && sum <= i6 + 2) {
                float[][] fArr = PDF417CodewordDecoder.RATIOS_TABLE;
                float sum2 = FragmentKt.sum(iArr);
                int[] iArr2 = new int[8];
                int i19 = 0;
                int i20 = 0;
                for (int i21 = 0; i21 < 17; i21++) {
                    float f = ((i21 * sum2) / 17.0f) + (sum2 / 34.0f);
                    int i22 = iArr[i20] + i19;
                    if (i22 <= f) {
                        i20++;
                        i19 = i22;
                    }
                    iArr2[i20] = iArr2[i20] + 1;
                }
                long j = 0;
                for (int i23 = 0; i23 < 8; i23++) {
                    for (int i24 = 0; i24 < iArr2[i23]; i24++) {
                        j = (j << 1) | (i23 % 2 == 0 ? 1 : 0);
                    }
                }
                int i25 = (int) j;
                int i26 = 262143;
                int[] iArr3 = PDF417Common.SYMBOL_TABLE;
                int binarySearch = Arrays.binarySearch(iArr3, i25 & 262143);
                int[] iArr4 = PDF417Common.CODEWORD_TABLE;
                if ((binarySearch < 0 ? -1 : (iArr4[binarySearch] - 1) % 929) == -1) {
                    i25 = -1;
                }
                if (i25 == -1) {
                    int sum3 = FragmentKt.sum(iArr);
                    float[] fArr2 = new float[8];
                    if (sum3 > 1) {
                        for (int i27 = 0; i27 < 8; i27++) {
                            fArr2[i27] = iArr[i27] / sum3;
                        }
                    }
                    float f2 = Float.MAX_VALUE;
                    i25 = -1;
                    int i28 = 0;
                    while (true) {
                        float[][] fArr3 = PDF417CodewordDecoder.RATIOS_TABLE;
                        if (i28 >= fArr3.length) {
                            break;
                        }
                        float[] fArr4 = fArr3[i28];
                        float f3 = 0.0f;
                        int i29 = i26;
                        for (int i30 = 0; i30 < 8; i30++) {
                            float f4 = fArr4[i30] - fArr2[i30];
                            f3 = (f4 * f4) + f3;
                            if (f3 >= f2) {
                                break;
                            }
                        }
                        if (f3 < f2) {
                            i25 = iArr3[i28];
                            f2 = f3;
                        }
                        i28++;
                        i26 = i29;
                    }
                }
                int binarySearch2 = Arrays.binarySearch(iArr3, i25 & i26);
                int i31 = binarySearch2 < 0 ? -1 : (iArr4[binarySearch2] - 1) % 929;
                if (i31 == -1) {
                    return null;
                }
                int[] iArr5 = new int[8];
                int i32 = 0;
                int i33 = 7;
                while (true) {
                    int i34 = i25 & 1;
                    if (i34 != i32) {
                        i33--;
                        if (i33 < 0) {
                            return new Codeword(i11, i7, ((((iArr5[0] - iArr5[2]) + iArr5[4]) - iArr5[6]) + 9) % 9, i31, 0);
                        }
                        Codeword codeword3 = codeword;
                        i8 = i31;
                        codeword2 = codeword3;
                        i32 = i34;
                    } else {
                        Codeword codeword4 = codeword;
                        i8 = i31;
                        codeword2 = codeword4;
                    }
                    iArr5[i33] = iArr5[i33] + 1;
                    i25 >>= 1;
                    int i35 = i8;
                    codeword = codeword2;
                    i31 = i35;
                }
            }
        }
        return null;
    }

    public static DetectionResultRowIndicatorColumn getRowIndicatorColumn(BitMatrix bitMatrix, BoundingBox boundingBox, ResultPoint resultPoint, boolean z, int i, int i2) {
        int i3;
        int i4;
        boolean z2 = z;
        DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumn = new DetectionResultRowIndicatorColumn(boundingBox, z);
        int i5 = 0;
        while (i5 < 2) {
            if (i5 == 0) {
                i3 = 1;
            } else {
                i3 = -1;
            }
            int i6 = i3;
            int i7 = (int) resultPoint.x;
            int i8 = (int) resultPoint.y;
            while (i8 <= boundingBox.maxY && i8 >= boundingBox.minY) {
                Codeword detectCodeword = detectCodeword(bitMatrix, 0, bitMatrix.width, z2, i7, i8, i, i2);
                if (detectCodeword != null) {
                    ((Codeword[]) detectionResultRowIndicatorColumn.publicKey)[detectionResultRowIndicatorColumn.imageRowToCodewordIndex(i8)] = detectCodeword;
                    if (z) {
                        i4 = detectCodeword.startX;
                    } else {
                        i4 = detectCodeword.endX;
                    }
                    i7 = i4;
                }
                i8 += i6;
                z2 = z;
            }
            i5++;
            z2 = z;
        }
        return detectionResultRowIndicatorColumn;
    }
}
