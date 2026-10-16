package com.google.zxing.aztec.decoder;

import androidx.constraintlayout.core.SolverVariable$Type$EnumUnboxingSharedUtility;
import com.google.zxing.FormatException;
import com.google.zxing.ReaderException;
import com.google.zxing.aztec.AztecDetectorResult;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import java.util.Arrays;
import kotlinx.coroutines.flow.SafeFlow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Decoder {
    public AztecDetectorResult ddata;
    public static final String[] UPPER_TABLE = {"CTRL_PS", " ", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};
    public static final String[] LOWER_TABLE = {"CTRL_PS", " ", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};
    public static final String[] MIXED_TABLE = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};
    public static final String[] PUNCT_TABLE = {"", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", ",", "-", ".", "/", ":", ";", "<", "=", ">", "?", "[", "]", "{", "}", "CTRL_UL"};
    public static final String[] DIGIT_TABLE = {"CTRL_PS", " ", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ",", ".", "CTRL_UL", "CTRL_US"};

    public static int readCode(boolean[] zArr, int i, int i2) {
        int i3 = 0;
        for (int i4 = i; i4 < i + i2; i4++) {
            i3 <<= 1;
            if (zArr[i4]) {
                i3 |= 1;
            }
        }
        return i3;
    }

    public final DecoderResult decode(AztecDetectorResult aztecDetectorResult) {
        int i;
        int i2;
        int i3;
        GenericGF genericGF;
        int i4;
        String str;
        int readCode;
        boolean z;
        boolean z2;
        this.ddata = aztecDetectorResult;
        BitMatrix bitMatrix = aztecDetectorResult.bits;
        boolean z3 = aztecDetectorResult.compact;
        int i5 = aztecDetectorResult.nbLayers;
        if (z3) {
            i = 11;
        } else {
            i = 14;
        }
        int i6 = i + (i5 << 2);
        int[] iArr = new int[i6];
        if (z3) {
            i2 = 88;
        } else {
            i2 = 112;
        }
        int i7 = (i2 + (i5 << 4)) * i5;
        boolean[] zArr = new boolean[i7];
        int i8 = 2;
        int i9 = 1;
        if (z3) {
            for (int i10 = 0; i10 < i6; i10++) {
                iArr[i10] = i10;
            }
        } else {
            int i11 = i6 / 2;
            int i12 = ((((i11 - 1) / 15) * 2) + (i6 + 1)) / 2;
            for (int i13 = 0; i13 < i11; i13++) {
                iArr[(i11 - i13) - 1] = (i12 - r15) - 1;
                iArr[i11 + i13] = (i13 / 15) + i13 + i12 + 1;
            }
        }
        int i14 = 0;
        int i15 = 0;
        while (true) {
            i3 = 12;
            if (i14 >= i5) {
                break;
            }
            int i16 = (i5 - i14) << i8;
            if (z3) {
                i3 = 9;
            }
            int i17 = i16 + i3;
            int i18 = i14 << 1;
            int i19 = (i6 - 1) - i18;
            int i20 = 0;
            while (i20 < i17) {
                int i21 = i20 << 1;
                int i22 = 0;
                while (i22 < i8) {
                    int i23 = i18 + i22;
                    int i24 = i9;
                    int i25 = i18 + i20;
                    zArr[i15 + i21 + i22] = bitMatrix.get(iArr[i23], iArr[i25]);
                    int i26 = i19 - i22;
                    zArr[(i17 * 2) + i15 + i21 + i22] = bitMatrix.get(iArr[i25], iArr[i26]);
                    int i27 = i19 - i20;
                    zArr[(i17 * 4) + i15 + i21 + i22] = bitMatrix.get(iArr[i26], iArr[i27]);
                    zArr[(i17 * 6) + i15 + i21 + i22] = bitMatrix.get(iArr[i27], iArr[i23]);
                    i22++;
                    i9 = i24;
                    i5 = i5;
                    i8 = 2;
                }
                i20++;
                i8 = 2;
            }
            i15 += i17 << 3;
            i14++;
            i5 = i5;
            i8 = 2;
        }
        int i28 = i9;
        AztecDetectorResult aztecDetectorResult2 = this.ddata;
        int i29 = aztecDetectorResult2.nbLayers;
        int i30 = 8;
        if (i29 <= 2) {
            genericGF = GenericGF.AZTEC_DATA_6;
            i3 = 6;
        } else if (i29 <= 8) {
            genericGF = GenericGF.AZTEC_DATA_8;
            i3 = 8;
        } else if (i29 <= 22) {
            genericGF = GenericGF.AZTEC_DATA_10;
            i3 = 10;
        } else {
            genericGF = GenericGF.AZTEC_DATA_12;
        }
        int i31 = aztecDetectorResult2.nbDatablocks;
        int i32 = i7 / i3;
        if (i32 >= i31) {
            int i33 = i7 % i3;
            int[] iArr2 = new int[i32];
            int i34 = 0;
            while (i34 < i32) {
                iArr2[i34] = readCode(zArr, i33, i3);
                i34++;
                i33 += i3;
            }
            try {
                new SafeFlow(3, genericGF).decode(iArr2, i32 - i31);
                int i35 = i28 << i3;
                int i36 = i35 - 1;
                int i37 = 0;
                int i38 = 0;
                while (i37 < i31) {
                    int i39 = iArr2[i37];
                    if (i39 != 0 && i39 != i36) {
                        if (i39 == i28 || i39 == i35 - 2) {
                            i38++;
                        }
                        i37++;
                        i28 = 1;
                    } else {
                        throw FormatException.getFormatInstance();
                    }
                }
                int i40 = (i31 * i3) - i38;
                boolean[] zArr2 = new boolean[i40];
                int i41 = 0;
                for (int i42 = 0; i42 < i31; i42++) {
                    int i43 = iArr2[i42];
                    int i44 = 1;
                    if (i43 != 1 && i43 != i35 - 2) {
                        int i45 = i3 - 1;
                        while (i45 >= 0) {
                            int i46 = i41 + 1;
                            if ((i43 & (i44 << i45)) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            zArr2[i41] = z2;
                            i45--;
                            i41 = i46;
                            i44 = 1;
                        }
                    } else {
                        int i47 = (i41 + i3) - 1;
                        if (i43 > 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Arrays.fill(zArr2, i41, i47, z);
                        i41 = (i3 - 1) + i41;
                    }
                }
                int i48 = (i40 + 7) / 8;
                byte[] bArr = new byte[i48];
                for (int i49 = 0; i49 < i48; i49++) {
                    int i50 = i49 << 3;
                    int i51 = i40 - i50;
                    if (i51 >= 8) {
                        readCode = readCode(zArr2, i50, 8);
                    } else {
                        readCode = readCode(zArr2, i50, i51) << (8 - i51);
                    }
                    bArr[i49] = (byte) readCode;
                }
                StringBuilder sb = new StringBuilder(20);
                int i52 = 1;
                int i53 = 0;
                int i54 = 1;
                while (i53 < i40) {
                    if (i54 == 6) {
                        if (i40 - i53 < 5) {
                            break;
                        }
                        int readCode2 = readCode(zArr2, i53, 5);
                        int i55 = i53 + 5;
                        if (readCode2 == 0) {
                            if (i40 - i55 < 11) {
                                break;
                            }
                            readCode2 = readCode(zArr2, i55, 11) + 31;
                            i55 = i53 + 16;
                        }
                        int i56 = 0;
                        while (true) {
                            if (i56 < readCode2) {
                                if (i40 - i55 < i30) {
                                    i53 = i40;
                                    break;
                                }
                                sb.append((char) readCode(zArr2, i55, i30));
                                i55 += 8;
                                i56++;
                            } else {
                                i53 = i55;
                                break;
                            }
                        }
                        i54 = i52;
                    } else {
                        if (i54 == 4) {
                            i4 = 4;
                        } else {
                            i4 = 5;
                        }
                        if (i40 - i53 < i4) {
                            break;
                        }
                        int readCode3 = readCode(zArr2, i53, i4);
                        i53 += i4;
                        int ordinal = SolverVariable$Type$EnumUnboxingSharedUtility.ordinal(i54);
                        if (ordinal != 0) {
                            if (ordinal != 1) {
                                if (ordinal != 2) {
                                    if (ordinal != 3) {
                                        if (ordinal == 4) {
                                            str = PUNCT_TABLE[readCode3];
                                        } else {
                                            throw new IllegalStateException("Bad table");
                                        }
                                    } else {
                                        str = DIGIT_TABLE[readCode3];
                                    }
                                } else {
                                    str = MIXED_TABLE[readCode3];
                                }
                            } else {
                                str = LOWER_TABLE[readCode3];
                            }
                        } else {
                            str = UPPER_TABLE[readCode3];
                        }
                        if (str.startsWith("CTRL_")) {
                            char charAt = str.charAt(5);
                            if (charAt != 'B') {
                                if (charAt != 'D') {
                                    if (charAt != 'P') {
                                        if (charAt != 'L') {
                                            if (charAt != 'M') {
                                                i52 = 1;
                                            } else {
                                                i52 = 3;
                                            }
                                        } else {
                                            i52 = 2;
                                        }
                                    } else {
                                        i52 = 5;
                                    }
                                } else {
                                    i52 = 4;
                                }
                            } else {
                                i52 = 6;
                            }
                            if (str.charAt(6) != 'L') {
                                int i57 = i54;
                                i54 = i52;
                                i52 = i57;
                                i30 = 8;
                            }
                        } else {
                            sb.append(str);
                        }
                        i54 = i52;
                        i30 = 8;
                    }
                }
                return new DecoderResult(bArr, sb.toString(), null, null);
            } catch (ReedSolomonException e) {
                FormatException formatException = FormatException.INSTANCE;
                if (ReaderException.isStackTrace) {
                    throw new Exception(e);
                }
                throw FormatException.INSTANCE;
            }
        }
        throw FormatException.getFormatInstance();
    }
}
