package com.google.zxing.qrcode.decoder;

import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.core.SolverVariable$Type$EnumUnboxingSharedUtility;
import androidx.core.view.MenuHostHelper;
import androidx.datastore.preferences.PreferencesProto$Value;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.BitSource;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.qrcode.decoder.Version;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlinx.coroutines.flow.SafeFlow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Decoder {
    public final SafeFlow rsDecoder;

    public Decoder(int i) {
        switch (i) {
            case 1:
                this.rsDecoder = new SafeFlow(3, GenericGF.DATA_MATRIX_FIELD_256);
                return;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                this.rsDecoder = new SafeFlow(3, GenericGF.MAXICODE_FIELD_64);
                return;
            default:
                this.rsDecoder = new SafeFlow(3, GenericGF.QR_CODE_FIELD_256);
                return;
        }
    }

    public void correctErrors(byte[] bArr, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i2 + i3;
        if (i4 == 0) {
            i5 = 1;
        } else {
            i5 = 2;
        }
        int[] iArr = new int[i6 / i5];
        for (int i7 = 0; i7 < i6; i7++) {
            if (i4 == 0 || i7 % 2 == i4 - 1) {
                iArr[i7 / i5] = bArr[i7 + i] & 255;
            }
        }
        try {
            this.rsDecoder.decode(iArr, i3 / i5);
            for (int i8 = 0; i8 < i2; i8++) {
                if (i4 == 0 || i8 % 2 == i4 - 1) {
                    bArr[i8 + i] = (byte) iArr[i8 / i5];
                }
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0688, code lost:
    
        if (r3.length() <= 0) goto L444;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x068a, code lost:
    
        r2.append((java.lang.CharSequence) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x068d, code lost:
    
        r2 = r2.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0698, code lost:
    
        if (r4.isEmpty() == false) goto L447;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x069a, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x069e, code lost:
    
        return new com.google.zxing.common.DecoderResult(r0, r2, r4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x039e, code lost:
    
        throw com.google.zxing.FormatException.getFormatInstance();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:148:0x038e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03c4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[LOOP:15: B:113:0x0359->B:146:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DecoderResult decode(BitMatrix bitMatrix) {
        byte[] bArr;
        int i;
        int readBits;
        int i2;
        int readBits2;
        int readBits3;
        MenuHostHelper menuHostHelper = new MenuHostHelper(bitMatrix);
        com.google.zxing.datamatrix.decoder.Version version = (com.google.zxing.datamatrix.decoder.Version) menuHostHelper.mProviderToLifecycleContainers;
        BitMatrix bitMatrix2 = (BitMatrix) menuHostHelper.mMenuProviders;
        int i3 = version.totalCodewords;
        byte[] bArr2 = new byte[i3];
        BitMatrix bitMatrix3 = (BitMatrix) menuHostHelper.mOnInvalidateMenuCallback;
        int i4 = bitMatrix3.height;
        int i5 = bitMatrix3.width;
        int i6 = 0;
        int i7 = 0;
        boolean z = false;
        int i8 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        int i9 = 4;
        while (true) {
            if (i9 == i4 && i7 == 0 && !z) {
                int i10 = i8 + 1;
                int i11 = i4 - 1;
                int i12 = (menuHostHelper.readModule(i11, i6, i4, i5) ? 1 : 0) << 1;
                if (menuHostHelper.readModule(i11, 1, i4, i5)) {
                    i12 |= 1;
                }
                int i13 = i12 << 1;
                if (menuHostHelper.readModule(i11, 2, i4, i5)) {
                    i13 |= 1;
                }
                int i14 = i13 << 1;
                bArr = bArr2;
                if (menuHostHelper.readModule(0, i5 - 2, i4, i5)) {
                    i14 |= 1;
                }
                int i15 = i14 << 1;
                int i16 = i5 - 1;
                if (menuHostHelper.readModule(0, i16, i4, i5)) {
                    i15 |= 1;
                }
                int i17 = i15 << 1;
                if (menuHostHelper.readModule(1, i16, i4, i5)) {
                    i17 |= 1;
                }
                int i18 = i17 << 1;
                if (menuHostHelper.readModule(2, i16, i4, i5)) {
                    i18 |= 1;
                }
                int i19 = i18 << 1;
                if (menuHostHelper.readModule(3, i16, i4, i5)) {
                    i19 |= 1;
                }
                bArr[i8] = (byte) i19;
                i9 -= 2;
                i7 += 2;
                i8 = i10;
                z = true;
            } else {
                bArr = bArr2;
                int i20 = i4 - 2;
                if (i9 == i20 && i7 == 0 && (i5 & 3) != 0 && !z2) {
                    int i21 = i8 + 1;
                    int i22 = (menuHostHelper.readModule(i4 + (-3), 0, i4, i5) ? 1 : 0) << 1;
                    if (menuHostHelper.readModule(i20, 0, i4, i5)) {
                        i22 |= 1;
                    }
                    int i23 = i22 << 1;
                    if (menuHostHelper.readModule(i4 - 1, 0, i4, i5)) {
                        i23 |= 1;
                    }
                    int i24 = i23 << 1;
                    if (menuHostHelper.readModule(0, i5 - 4, i4, i5)) {
                        i24 |= 1;
                    }
                    int i25 = i24 << 1;
                    if (menuHostHelper.readModule(0, i5 - 3, i4, i5)) {
                        i25 |= 1;
                    }
                    int i26 = i25 << 1;
                    if (menuHostHelper.readModule(0, i5 - 2, i4, i5)) {
                        i26 |= 1;
                    }
                    int i27 = i26 << 1;
                    int i28 = i5 - 1;
                    if (menuHostHelper.readModule(0, i28, i4, i5)) {
                        i27 |= 1;
                    }
                    int i29 = i27 << 1;
                    if (menuHostHelper.readModule(1, i28, i4, i5)) {
                        i29 |= 1;
                    }
                    bArr[i8] = (byte) i29;
                    i9 -= 2;
                    i7 += 2;
                    i8 = i21;
                    z2 = true;
                } else if (i9 == i4 + 4 && i7 == 2 && (i5 & 7) == 0 && !z3) {
                    int i30 = i8 + 1;
                    int i31 = i4 - 1;
                    int i32 = (menuHostHelper.readModule(i31, 0, i4, i5) ? 1 : 0) << 1;
                    int i33 = i5 - 1;
                    if (menuHostHelper.readModule(i31, i33, i4, i5)) {
                        i32 |= 1;
                    }
                    int i34 = i32 << 1;
                    int i35 = i5 - 3;
                    if (menuHostHelper.readModule(0, i35, i4, i5)) {
                        i34 |= 1;
                    }
                    int i36 = i34 << 1;
                    int i37 = i5 - 2;
                    if (menuHostHelper.readModule(0, i37, i4, i5)) {
                        i36 |= 1;
                    }
                    int i38 = i36 << 1;
                    if (menuHostHelper.readModule(0, i33, i4, i5)) {
                        i38 |= 1;
                    }
                    int i39 = i38 << 1;
                    int i40 = (menuHostHelper.readModule(1, i35, i4, i5) ? i39 | 1 : i39) << 1;
                    if (menuHostHelper.readModule(1, i37, i4, i5)) {
                        i40 |= 1;
                    }
                    int i41 = i40 << 1;
                    if (menuHostHelper.readModule(1, i33, i4, i5)) {
                        i41 |= 1;
                    }
                    bArr[i8] = (byte) i41;
                    i9 -= 2;
                    i7 += 2;
                    i8 = i30;
                    z3 = true;
                } else if (i9 == i20 && i7 == 0 && (i5 & 7) == 4 && !z4) {
                    int i42 = i8 + 1;
                    int i43 = (menuHostHelper.readModule(i4 + (-3), 0, i4, i5) ? 1 : 0) << 1;
                    if (menuHostHelper.readModule(i20, 0, i4, i5)) {
                        i43 |= 1;
                    }
                    int i44 = i43 << 1;
                    if (menuHostHelper.readModule(i4 - 1, 0, i4, i5)) {
                        i44 |= 1;
                    }
                    int i45 = i44 << 1;
                    if (menuHostHelper.readModule(0, i5 - 2, i4, i5)) {
                        i45 |= 1;
                    }
                    int i46 = i45 << 1;
                    int i47 = i5 - 1;
                    if (menuHostHelper.readModule(0, i47, i4, i5)) {
                        i46 |= 1;
                    }
                    int i48 = i46 << 1;
                    if (menuHostHelper.readModule(1, i47, i4, i5)) {
                        i48 |= 1;
                    }
                    int i49 = i48 << 1;
                    if (menuHostHelper.readModule(2, i47, i4, i5)) {
                        i49 |= 1;
                    }
                    int i50 = i49 << 1;
                    if (menuHostHelper.readModule(3, i47, i4, i5)) {
                        i50 |= 1;
                    }
                    bArr[i8] = (byte) i50;
                    i9 -= 2;
                    i7 += 2;
                    i8 = i42;
                    z4 = true;
                } else {
                    while (true) {
                        if (i9 < i4 && i7 >= 0 && !bitMatrix2.get(i7, i9)) {
                            bArr[i8] = (byte) menuHostHelper.readUtah(i9, i7, i4, i5);
                            i8++;
                        }
                        int i51 = i9 - 2;
                        int i52 = i7 + 2;
                        if (i51 < 0 || i52 >= i5) {
                            break;
                        }
                        i9 = i51;
                        i7 = i52;
                    }
                    int i53 = i9 - 1;
                    int i54 = i7 + 5;
                    while (true) {
                        if (i53 >= 0 && i54 < i5 && !bitMatrix2.get(i54, i53)) {
                            bArr[i8] = (byte) menuHostHelper.readUtah(i53, i54, i4, i5);
                            i8++;
                        }
                        int i55 = i53 + 2;
                        int i56 = i54 - 2;
                        if (i55 >= i4 || i56 < 0) {
                            break;
                        }
                        i53 = i55;
                        i54 = i56;
                    }
                    i9 = i53 + 5;
                    i7 = i54 - 1;
                }
            }
            if (i9 >= i4 && i7 >= i5) {
                break;
            }
            i6 = 0;
            bArr2 = bArr;
        }
        if (i8 == version.totalCodewords) {
            AlertDialog.Builder builder = version.ecBlocks;
            Version.ECB[] ecbArr = (Version.ECB[]) builder.P;
            int i57 = builder.mTheme;
            int i58 = 0;
            for (Version.ECB ecb : ecbArr) {
                i58 += ecb.count;
            }
            DataBlock[] dataBlockArr = new DataBlock[i58];
            int i59 = 0;
            for (Version.ECB ecb2 : ecbArr) {
                int i60 = 0;
                while (i60 < ecb2.count) {
                    int i61 = ecb2.dataCodewords;
                    dataBlockArr[i59] = new DataBlock(i61, new byte[i57 + i61]);
                    i60++;
                    i59++;
                }
            }
            int length = dataBlockArr[0].codewords.length - i57;
            int i62 = length - 1;
            int i63 = 0;
            for (int i64 = 0; i64 < i62; i64++) {
                int i65 = 0;
                while (i65 < i59) {
                    dataBlockArr[i65].codewords[i64] = bArr[i63];
                    i65++;
                    i63++;
                }
            }
            boolean z5 = version.versionNumber == 24;
            int i66 = 8;
            int i67 = z5 ? 8 : i59;
            int i68 = 0;
            while (i68 < i67) {
                dataBlockArr[i68].codewords[i62] = bArr[i63];
                i68++;
                i63++;
            }
            int length2 = dataBlockArr[0].codewords.length;
            while (true) {
                i = 7;
                if (length >= length2) {
                    break;
                }
                int i69 = 0;
                while (i69 < i59) {
                    int i70 = z5 ? (i69 + 8) % i59 : i69;
                    dataBlockArr[i70].codewords[(!z5 || i70 <= 7) ? length : length - 1] = bArr[i63];
                    i69++;
                    i63++;
                }
                length++;
            }
            if (i63 == i3) {
                int i71 = 0;
                for (int i72 = 0; i72 < i58; i72++) {
                    i71 += dataBlockArr[i72].numDataCodewords;
                }
                byte[] bArr3 = new byte[i71];
                for (int i73 = 0; i73 < i58; i73++) {
                    DataBlock dataBlock = dataBlockArr[i73];
                    byte[] bArr4 = dataBlock.codewords;
                    int i74 = dataBlock.numDataCodewords;
                    int length3 = bArr4.length;
                    int[] iArr = new int[length3];
                    for (int i75 = 0; i75 < length3; i75++) {
                        iArr[i75] = bArr4[i75] & 255;
                    }
                    try {
                        this.rsDecoder.decode(iArr, bArr4.length - i74);
                        for (int i76 = 0; i76 < i74; i76++) {
                            bArr4[i76] = (byte) iArr[i76];
                        }
                        for (int i77 = 0; i77 < i74; i77++) {
                            bArr3[(i77 * i58) + i73] = bArr4[i77];
                        }
                    } catch (ReedSolomonException unused) {
                        throw ChecksumException.getChecksumInstance();
                    }
                }
                BitSource bitSource = new BitSource(bArr3);
                StringBuilder sb = new StringBuilder(100);
                StringBuilder sb2 = new StringBuilder(0);
                ArrayList arrayList = new ArrayList(1);
                int i78 = 2;
                while (true) {
                    int i79 = 6;
                    if (i78 == 2) {
                        boolean z6 = false;
                        while (true) {
                            int readBits4 = bitSource.readBits(i66);
                            if (readBits4 == 0) {
                                throw FormatException.getFormatInstance();
                            }
                            if (readBits4 <= 128) {
                                if (z6) {
                                    readBits4 += 128;
                                }
                                sb.append((char) (readBits4 - 1));
                                i79 = 2;
                            } else if (readBits4 == 129) {
                                i79 = 1;
                            } else {
                                if (readBits4 <= 229) {
                                    int i80 = readBits4 - 130;
                                    if (i80 < 10) {
                                        sb.append('0');
                                    }
                                    sb.append(i80);
                                } else {
                                    switch (readBits4) {
                                        case 230:
                                            i79 = 3;
                                            break;
                                        case 231:
                                            i79 = i;
                                            break;
                                        case 232:
                                            sb.append((char) 29);
                                            if (bitSource.available() <= 0) {
                                                i79 = 2;
                                                break;
                                            }
                                        case 233:
                                        case 234:
                                        case 241:
                                            break;
                                        case 235:
                                            z6 = true;
                                            if (bitSource.available() <= 0) {
                                            }
                                            break;
                                        case 236:
                                            sb.append("[)>\u001e05\u001d");
                                            sb2.insert(0, "\u001e\u0004");
                                            if (bitSource.available() <= 0) {
                                            }
                                            break;
                                        case 237:
                                            sb.append("[)>\u001e06\u001d");
                                            sb2.insert(0, "\u001e\u0004");
                                            if (bitSource.available() <= 0) {
                                            }
                                            break;
                                        case 238:
                                            i79 = 5;
                                            break;
                                        case 239:
                                            i79 = 4;
                                            break;
                                        case 240:
                                            break;
                                        default:
                                            if (readBits4 != 254 || bitSource.available() != 0) {
                                            }
                                            break;
                                    }
                                }
                                if (bitSource.available() <= 0) {
                                }
                            }
                        }
                        i78 = i79;
                    } else {
                        int ordinal = SolverVariable$Type$EnumUnboxingSharedUtility.ordinal(i78);
                        if (ordinal == 2) {
                            int i81 = 3;
                            int[] iArr2 = new int[3];
                            boolean z7 = false;
                            int i82 = 0;
                            while (bitSource.available() != 8 && (readBits = bitSource.readBits(8)) != 254) {
                                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.parseTwoBytes(readBits, bitSource.readBits(8), iArr2);
                                int i83 = i82;
                                boolean z8 = z7;
                                int i84 = 0;
                                while (i84 < i81) {
                                    int i85 = iArr2[i84];
                                    if (i83 != 0) {
                                        if (i83 != 1) {
                                            if (i83 == 2) {
                                                if (i85 < 27) {
                                                    char c = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.C40_SHIFT2_SET_CHARS[i85];
                                                    if (z8) {
                                                        sb.append((char) (c + 128));
                                                        z8 = false;
                                                    } else {
                                                        sb.append(c);
                                                    }
                                                } else if (i85 == 27) {
                                                    sb.append((char) 29);
                                                } else {
                                                    if (i85 != 30) {
                                                        throw FormatException.getFormatInstance();
                                                    }
                                                    z8 = true;
                                                }
                                                i83 = 0;
                                            } else {
                                                if (i83 != i81) {
                                                    throw FormatException.getFormatInstance();
                                                }
                                                if (z8) {
                                                    sb.append((char) (i85 + 224));
                                                    z8 = false;
                                                    i83 = 0;
                                                } else {
                                                    sb.append((char) (i85 + 96));
                                                    i83 = 0;
                                                }
                                            }
                                        } else if (z8) {
                                            sb.append((char) (i85 + 128));
                                            z8 = false;
                                            i83 = 0;
                                        } else {
                                            sb.append((char) i85);
                                            i83 = 0;
                                        }
                                    } else if (i85 < i81) {
                                        i83 = i85 + 1;
                                    } else if (i85 < 40) {
                                        char c2 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.C40_BASIC_SET_CHARS[i85];
                                        if (z8) {
                                            sb.append((char) (c2 + 128));
                                            z8 = false;
                                        } else {
                                            sb.append(c2);
                                        }
                                    } else {
                                        throw FormatException.getFormatInstance();
                                    }
                                    i84++;
                                    i81 = 3;
                                }
                                i2 = 2;
                                if (bitSource.available() <= 0) {
                                    i78 = i2;
                                } else {
                                    z7 = z8;
                                    i82 = i83;
                                    i81 = 3;
                                }
                            }
                        } else if (ordinal == 3) {
                            int i86 = 3;
                            int[] iArr3 = new int[3];
                            boolean z9 = false;
                            int i87 = 0;
                            for (int i88 = 254; bitSource.available() != i66 && (readBits2 = bitSource.readBits(i66)) != i88; i88 = 254) {
                                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.parseTwoBytes(readBits2, bitSource.readBits(i66), iArr3);
                                int i89 = i87;
                                int i90 = 0;
                                while (i90 < i86) {
                                    int i91 = iArr3[i90];
                                    if (i89 != 0) {
                                        if (i89 != 1) {
                                            if (i89 == 2) {
                                                if (i91 < 27) {
                                                    char c3 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.TEXT_SHIFT2_SET_CHARS[i91];
                                                    if (z9) {
                                                        sb.append((char) (c3 + 128));
                                                        z9 = false;
                                                    } else {
                                                        sb.append(c3);
                                                    }
                                                } else if (i91 == 27) {
                                                    sb.append((char) 29);
                                                } else {
                                                    if (i91 != 30) {
                                                        throw FormatException.getFormatInstance();
                                                    }
                                                    z9 = true;
                                                }
                                                i89 = 0;
                                            } else {
                                                if (i89 != i86) {
                                                    throw FormatException.getFormatInstance();
                                                }
                                                if (i91 < 32) {
                                                    char c4 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.TEXT_SHIFT3_SET_CHARS[i91];
                                                    if (z9) {
                                                        sb.append((char) (c4 + 128));
                                                        z9 = false;
                                                        i89 = 0;
                                                    } else {
                                                        sb.append(c4);
                                                        i89 = 0;
                                                    }
                                                } else {
                                                    throw FormatException.getFormatInstance();
                                                }
                                            }
                                        } else if (z9) {
                                            sb.append((char) (i91 + 128));
                                            z9 = false;
                                            i89 = 0;
                                        } else {
                                            sb.append((char) i91);
                                            i89 = 0;
                                        }
                                    } else if (i91 < i86) {
                                        i89 = i91 + 1;
                                    } else if (i91 < 40) {
                                        char c5 = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.TEXT_BASIC_SET_CHARS[i91];
                                        if (z9) {
                                            sb.append((char) (c5 + 128));
                                            z9 = false;
                                        } else {
                                            sb.append(c5);
                                        }
                                    } else {
                                        throw FormatException.getFormatInstance();
                                    }
                                    i90++;
                                    i86 = 3;
                                }
                                if (bitSource.available() > 0) {
                                    i87 = i89;
                                    i66 = 8;
                                    i86 = 3;
                                }
                            }
                        } else if (ordinal != 4) {
                            if (ordinal != 5) {
                                if (ordinal == 6) {
                                    int i92 = bitSource.byteOffset;
                                    int i93 = i92 + 2;
                                    int unrandomize255State = com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.unrandomize255State(bitSource.readBits(i66), i92 + 1);
                                    if (unrandomize255State == 0) {
                                        unrandomize255State = bitSource.available() / 8;
                                    } else if (unrandomize255State >= 250) {
                                        unrandomize255State = ((unrandomize255State - 249) * 250) + com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.unrandomize255State(bitSource.readBits(i66), i93);
                                        i93 = i92 + 3;
                                    }
                                    if (unrandomize255State >= 0) {
                                        byte[] bArr5 = new byte[unrandomize255State];
                                        int i94 = 0;
                                        while (i94 < unrandomize255State) {
                                            if (bitSource.available() >= i66) {
                                                bArr5[i94] = (byte) com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.unrandomize255State(bitSource.readBits(i66), i93);
                                                i94++;
                                                i93++;
                                            } else {
                                                throw FormatException.getFormatInstance();
                                            }
                                        }
                                        arrayList.add(bArr5);
                                        try {
                                            sb.append(new String(bArr5, "ISO8859_1"));
                                        } catch (UnsupportedEncodingException e) {
                                            throw new IllegalStateException("Platform does not support required encoding: ".concat(String.valueOf(e)));
                                        }
                                    } else {
                                        throw FormatException.getFormatInstance();
                                    }
                                } else {
                                    throw FormatException.getFormatInstance();
                                }
                            }
                            while (true) {
                                if (bitSource.available() > 16) {
                                    int i95 = 0;
                                    while (true) {
                                        if (i95 < 4) {
                                            int readBits5 = bitSource.readBits(6);
                                            if (readBits5 == 31) {
                                                int i96 = 8 - bitSource.bitOffset;
                                                if (i96 != i66) {
                                                    bitSource.readBits(i96);
                                                }
                                            } else {
                                                if ((readBits5 & 32) == 0) {
                                                    readBits5 |= 64;
                                                }
                                                sb.append((char) readBits5);
                                                i95++;
                                            }
                                        } else if (bitSource.available() <= 0) {
                                        }
                                    }
                                }
                            }
                        } else {
                            int i97 = 3;
                            int[] iArr4 = new int[3];
                            while (bitSource.available() != i66 && (readBits3 = bitSource.readBits(i66)) != 254) {
                                com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.parseTwoBytes(readBits3, bitSource.readBits(i66), iArr4);
                                int i98 = 0;
                                while (i98 < i97) {
                                    int i99 = iArr4[i98];
                                    if (i99 == 0) {
                                        sb.append('\r');
                                    } else if (i99 == 1) {
                                        sb.append('*');
                                    } else if (i99 == 2) {
                                        sb.append('>');
                                    } else if (i99 == i97) {
                                        sb.append(' ');
                                    } else if (i99 < 14) {
                                        sb.append((char) (i99 + 44));
                                    } else if (i99 < 40) {
                                        sb.append((char) (i99 + 51));
                                    } else {
                                        throw FormatException.getFormatInstance();
                                    }
                                    i98++;
                                    i97 = 3;
                                }
                                if (bitSource.available() > 0) {
                                    i97 = 3;
                                }
                            }
                        }
                        i2 = 2;
                        i78 = i2;
                    }
                    if (i78 != 1 && bitSource.available() > 0) {
                        i66 = 8;
                        i = 7;
                    }
                }
            } else {
                throw new IllegalArgumentException();
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: ChecksumException | FormatException -> 0x0050, TryCatch #2 {ChecksumException | FormatException -> 0x0050, blocks: (B:10:0x0011, B:11:0x0024, B:13:0x0028, B:14:0x002b, B:16:0x002f, B:18:0x0039, B:20:0x003f, B:25:0x0044), top: B:9:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DecoderResult decode(BitMatrix bitMatrix, Map map) {
        ChecksumException checksumException;
        BitMatrix bitMatrix2;
        int i;
        BitMatrixParser bitMatrixParser = new BitMatrixParser(bitMatrix);
        try {
            return decode(bitMatrixParser, map);
        } catch (ChecksumException e) {
            checksumException = e;
            e = null;
            try {
                bitMatrixParser.remask();
                bitMatrixParser.parsedVersion = null;
                bitMatrixParser.parsedFormatInfo = null;
                bitMatrixParser.mirror = true;
                bitMatrixParser.readVersion();
                bitMatrixParser.readFormatInformation();
                bitMatrix2 = bitMatrixParser.bitMatrix;
                i = 0;
                while (i < bitMatrix2.width) {
                    int i2 = i + 1;
                    for (int i3 = i2; i3 < bitMatrix2.height; i3++) {
                        if (bitMatrix2.get(i, i3) != bitMatrix2.get(i3, i)) {
                            bitMatrix2.flip(i3, i);
                            bitMatrix2.flip(i, i3);
                        }
                    }
                    i = i2;
                }
                DecoderResult decode = decode(bitMatrixParser, map);
                decode.other = new Object();
                return decode;
            } catch (ChecksumException | FormatException unused) {
                if (e != null) {
                    throw e;
                }
                throw checksumException;
            }
        } catch (FormatException e2) {
            e = e2;
            checksumException = null;
            bitMatrixParser.remask();
            bitMatrixParser.parsedVersion = null;
            bitMatrixParser.parsedFormatInfo = null;
            bitMatrixParser.mirror = true;
            bitMatrixParser.readVersion();
            bitMatrixParser.readFormatInformation();
            bitMatrix2 = bitMatrixParser.bitMatrix;
            i = 0;
            while (i < bitMatrix2.width) {
            }
            DecoderResult decode2 = decode(bitMatrixParser, map);
            decode2.other = new Object();
            return decode2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:228:0x0351, code lost:
    
        throw com.google.zxing.FormatException.getFormatInstance();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DecoderResult decode(BitMatrixParser bitMatrixParser, Map map) {
        int readBits;
        Mode mode;
        ArrayList arrayList;
        ?? r18;
        String str;
        int readBits2;
        Version readVersion = bitMatrixParser.readVersion();
        int i = bitMatrixParser.readFormatInformation().errorCorrectionLevel;
        FormatInformation readFormatInformation = bitMatrixParser.readFormatInformation();
        Version readVersion2 = bitMatrixParser.readVersion();
        int i2 = SolverVariable$Type$EnumUnboxingSharedUtility.values(8)[readFormatInformation.dataMask];
        BitMatrix bitMatrix = bitMatrixParser.bitMatrix;
        int i3 = bitMatrix.height;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (DataMask$EnumUnboxingLocalUtility._dispatch_isMasked(i2, i5, i6)) {
                    bitMatrix.flip(i6, i5);
                }
            }
        }
        int i7 = readVersion2.versionNumber * 4;
        int i8 = i7 + 17;
        int i9 = readVersion2.totalCodewords;
        BitMatrix bitMatrix2 = new BitMatrix(i8, i8);
        bitMatrix2.setRegion(0, 0, 9, 9);
        int i10 = i7 + 9;
        bitMatrix2.setRegion(i10, 0, 8, 9);
        bitMatrix2.setRegion(0, i10, 9, 8);
        int[] iArr = readVersion2.alignmentPatternCenters;
        int length = iArr.length;
        int i11 = 0;
        while (i11 < length) {
            int i12 = iArr[i11] - 2;
            for (int i13 = i4; i13 < length; i13++) {
                if ((i11 != 0 || (i13 != 0 && i13 != length - 1)) && (i11 != length - 1 || i13 != 0)) {
                    bitMatrix2.setRegion(iArr[i13] - 2, i12, 5, 5);
                }
            }
            i11++;
            i4 = 0;
        }
        int i14 = 2;
        int i15 = 6;
        int i16 = 1;
        bitMatrix2.setRegion(6, 9, 1, i7);
        bitMatrix2.setRegion(9, 6, i7, 1);
        if (readVersion2.versionNumber > 6) {
            int i17 = i7 + 6;
            bitMatrix2.setRegion(i17, 0, 3, 6);
            bitMatrix2.setRegion(0, i17, 6, 3);
        }
        byte[] bArr = new byte[i9];
        int i18 = i3 - 1;
        int i19 = i18;
        boolean z = true;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        while (i19 > 0) {
            if (i19 == i15) {
                i19--;
            }
            int i23 = 0;
            while (i23 < i3) {
                int i24 = z ? i18 - i23 : i23;
                int i25 = i16;
                int i26 = 0;
                for (int i27 = i14; i26 < i27; i27 = 2) {
                    int i28 = i19 - i26;
                    if (!bitMatrix2.get(i28, i24)) {
                        i21++;
                        i22 <<= 1;
                        if (bitMatrix.get(i28, i24)) {
                            i22 |= 1;
                        }
                        if (i21 == 8) {
                            bArr[i20] = (byte) i22;
                            i20++;
                            i21 = 0;
                            i22 = 0;
                        }
                    }
                    i26++;
                }
                i23++;
                i16 = i25;
                i14 = 2;
            }
            i19 -= 2;
            i15 = 6;
            i14 = 2;
            z = !z;
        }
        int i29 = i16;
        if (i20 == i9) {
            int i30 = readVersion.totalCodewords;
            int i31 = readVersion.versionNumber;
            if (i9 == i30) {
                AlertDialog.Builder builder = readVersion.ecBlocks[SolverVariable$Type$EnumUnboxingSharedUtility.ordinal(i)];
                Version.ECB[] ecbArr = (Version.ECB[]) builder.P;
                int i32 = builder.mTheme;
                int i33 = 0;
                for (Version.ECB ecb : ecbArr) {
                    i33 += ecb.count;
                }
                DataBlock[] dataBlockArr = new DataBlock[i33];
                int i34 = 0;
                for (Version.ECB ecb2 : ecbArr) {
                    int i35 = 0;
                    while (i35 < ecb2.count) {
                        int i36 = ecb2.dataCodewords;
                        dataBlockArr[i34] = new DataBlock(i36, new byte[i32 + i36]);
                        i35++;
                        i34++;
                    }
                }
                int length2 = dataBlockArr[0].codewords.length;
                int i37 = i33 - 1;
                while (i37 >= 0 && dataBlockArr[i37].codewords.length != length2) {
                    i37--;
                }
                int i38 = i37 + 1;
                int i39 = length2 - i32;
                int i40 = 0;
                int i41 = 0;
                while (i40 < i39) {
                    int i42 = i41;
                    int i43 = 0;
                    while (i43 < i34) {
                        dataBlockArr[i43].codewords[i40] = bArr[i42];
                        i43++;
                        i42++;
                    }
                    i40++;
                    i41 = i42;
                }
                int i44 = i38;
                while (i44 < i34) {
                    dataBlockArr[i44].codewords[i39] = bArr[i41];
                    i44++;
                    i41++;
                }
                int length3 = dataBlockArr[0].codewords.length;
                while (i39 < length3) {
                    int i45 = i41;
                    int i46 = 0;
                    while (i46 < i34) {
                        dataBlockArr[i46].codewords[i46 < i38 ? i39 : i39 + 1] = bArr[i45];
                        i46++;
                        i45++;
                    }
                    i39++;
                    i41 = i45;
                }
                int i47 = 0;
                for (int i48 = 0; i48 < i33; i48++) {
                    i47 += dataBlockArr[i48].numDataCodewords;
                }
                byte[] bArr2 = new byte[i47];
                int i49 = 0;
                for (int i50 = 0; i50 < i33; i50++) {
                    DataBlock dataBlock = dataBlockArr[i50];
                    byte[] bArr3 = dataBlock.codewords;
                    int i51 = dataBlock.numDataCodewords;
                    int length4 = bArr3.length;
                    int[] iArr2 = new int[length4];
                    for (int i52 = 0; i52 < length4; i52++) {
                        iArr2[i52] = bArr3[i52] & 255;
                    }
                    try {
                        this.rsDecoder.decode(iArr2, bArr3.length - i51);
                        for (int i53 = 0; i53 < i51; i53++) {
                            bArr3[i53] = (byte) iArr2[i53];
                        }
                        int i54 = 0;
                        while (i54 < i51) {
                            bArr2[i49] = bArr3[i54];
                            i54++;
                            i49++;
                        }
                    } catch (ReedSolomonException unused) {
                        throw ChecksumException.getChecksumInstance();
                    }
                }
                char[] cArr = DecodedBitStreamParser.ALPHANUMERIC_CHARS;
                BitSource bitSource = new BitSource(bArr2);
                StringBuilder sb = new StringBuilder(50);
                ArrayList arrayList2 = new ArrayList(i29);
                int i55 = -1;
                int i56 = -1;
                boolean z2 = false;
                CharacterSetECI characterSetECI = null;
                while (true) {
                    try {
                        int available = bitSource.available();
                        Mode mode2 = Mode.TERMINATOR;
                        if (available < 4 || (readBits = bitSource.readBits(4)) == 0) {
                            mode = mode2;
                        } else if (readBits == 1) {
                            mode = Mode.NUMERIC;
                        } else if (readBits == 2) {
                            mode = Mode.ALPHANUMERIC;
                        } else if (readBits == 3) {
                            mode = Mode.STRUCTURED_APPEND;
                        } else if (readBits == 4) {
                            mode = Mode.BYTE;
                        } else if (readBits == 5) {
                            mode = Mode.FNC1_FIRST_POSITION;
                        } else if (readBits == 7) {
                            mode = Mode.ECI;
                        } else if (readBits == 8) {
                            mode = Mode.KANJI;
                        } else if (readBits == 9) {
                            mode = Mode.FNC1_SECOND_POSITION;
                        } else if (readBits == 13) {
                            mode = Mode.HANZI;
                        } else {
                            throw new IllegalArgumentException();
                        }
                        int[] iArr3 = mode.characterCountBitsForVersions;
                        int ordinal = mode.ordinal();
                        if (ordinal != 0) {
                            r18 = 0;
                            r18 = 0;
                            if (ordinal == 3) {
                                arrayList = arrayList2;
                                if (bitSource.available() >= 16) {
                                    i55 = bitSource.readBits(8);
                                    i56 = bitSource.readBits(8);
                                } else {
                                    throw FormatException.getFormatInstance();
                                }
                            } else if (ordinal == 5) {
                                arrayList = arrayList2;
                                int readBits3 = bitSource.readBits(8);
                                if ((readBits3 & 128) == 0) {
                                    readBits2 = readBits3 & 127;
                                } else if ((readBits3 & 192) == 128) {
                                    readBits2 = ((readBits3 & 63) << 8) | bitSource.readBits(8);
                                } else if ((readBits3 & 224) == 192) {
                                    readBits2 = ((readBits3 & 31) << 16) | bitSource.readBits(16);
                                } else {
                                    throw FormatException.getFormatInstance();
                                }
                                HashMap hashMap = CharacterSetECI.VALUE_TO_ECI;
                                if (readBits2 < 0 || readBits2 >= 900) {
                                    break;
                                }
                                characterSetECI = (CharacterSetECI) CharacterSetECI.VALUE_TO_ECI.get(Integer.valueOf(readBits2));
                                if (characterSetECI == null) {
                                    throw FormatException.getFormatInstance();
                                }
                            } else if (ordinal == 7 || ordinal == 8) {
                                arrayList = arrayList2;
                                z2 = true;
                            } else if (ordinal != 9) {
                                int readBits4 = bitSource.readBits(iArr3[i31 <= 9 ? (char) 0 : i31 <= 26 ? (char) 1 : (char) 2]);
                                int ordinal2 = mode.ordinal();
                                if (ordinal2 == 1) {
                                    arrayList = arrayList2;
                                    DecodedBitStreamParser.decodeNumericSegment(bitSource, sb, readBits4);
                                } else if (ordinal2 == 2) {
                                    arrayList = arrayList2;
                                    DecodedBitStreamParser.decodeAlphanumericSegment(bitSource, sb, readBits4, z2);
                                } else if (ordinal2 == 4) {
                                    arrayList = arrayList2;
                                    DecodedBitStreamParser.decodeByteSegment(bitSource, sb, readBits4, characterSetECI, arrayList, map);
                                } else if (ordinal2 == 6) {
                                    DecodedBitStreamParser.decodeKanjiSegment(bitSource, sb, readBits4);
                                    arrayList = arrayList2;
                                } else {
                                    throw FormatException.getFormatInstance();
                                }
                            } else {
                                arrayList = arrayList2;
                                int readBits5 = bitSource.readBits(4);
                                int readBits6 = bitSource.readBits(iArr3[i31 <= 9 ? (char) 0 : i31 <= 26 ? (char) 1 : (char) 2]);
                                if (readBits5 == 1) {
                                    DecodedBitStreamParser.decodeHanziSegment(bitSource, sb, readBits6);
                                }
                            }
                        } else {
                            arrayList = arrayList2;
                            r18 = 0;
                        }
                        if (mode == mode2) {
                            int i57 = i55;
                            int i58 = i56;
                            String sb2 = sb.toString();
                            ArrayList arrayList3 = arrayList.isEmpty() ? r18 : arrayList;
                            if (i == 1) {
                                str = "L";
                            } else if (i == 2) {
                                str = "M";
                            } else if (i == 3) {
                                str = "Q";
                            } else {
                                if (i != 4) {
                                    throw r18;
                                }
                                str = "H";
                            }
                            return new DecoderResult(bArr2, sb2, arrayList3, str, i57, i58);
                        }
                        arrayList2 = arrayList;
                    } catch (IllegalArgumentException unused2) {
                        throw FormatException.getFormatInstance();
                    }
                }
            } else {
                throw new IllegalArgumentException();
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }
}
