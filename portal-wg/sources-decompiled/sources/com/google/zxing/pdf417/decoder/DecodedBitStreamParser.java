package com.google.zxing.pdf417.decoder;

import androidx.constraintlayout.core.SolverVariable$Type$EnumUnboxingSharedUtility;
import com.google.zxing.FormatException;
import java.math.BigInteger;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class DecodedBitStreamParser {
    public static final BigInteger[] EXP900;
    public static final char[] PUNCT_CHARS = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();
    public static final char[] MIXED_CHARS = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        EXP900 = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger valueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = valueOf;
        int i = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = EXP900;
            if (i < bigIntegerArr2.length) {
                bigIntegerArr2[i] = bigIntegerArr2[i - 1].multiply(valueOf);
                i++;
            } else {
                return;
            }
        }
    }

    public static String decodeBase900toBase10(int[] iArr, int i) {
        BigInteger bigInteger = BigInteger.ZERO;
        for (int i2 = 0; i2 < i; i2++) {
            bigInteger = bigInteger.add(EXP900[(i - i2) - 1].multiply(BigInteger.valueOf(iArr[i2])));
        }
        String bigInteger2 = bigInteger.toString();
        if (bigInteger2.charAt(0) == '1') {
            return bigInteger2.substring(1);
        }
        throw FormatException.getFormatInstance();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        r10.append(decodeBase900toBase10(r0, r3));
        r3 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0038 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int numericCompaction(int[] iArr, int i, StringBuilder sb) {
        int[] iArr2 = new int[15];
        boolean z = false;
        int i2 = 0;
        while (true) {
            int i3 = iArr[0];
            if (i < i3 && !z) {
                int i4 = i + 1;
                int i5 = iArr[i];
                if (i4 == i3) {
                    z = true;
                }
                if (i5 < 900) {
                    iArr2[i2] = i5;
                    i2++;
                } else {
                    if (i5 != 900 && i5 != 901 && i5 != 928) {
                        switch (i5) {
                        }
                        if (i2 % 15 == 0 || i5 == 902 || z) {
                        }
                    }
                    z = true;
                    if (i2 % 15 == 0) {
                    }
                }
                i = i4;
                if (i2 % 15 == 0) {
                }
            }
        }
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00a5, code lost:
    
        if (r12 != 900) goto L43;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0035. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0038. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:80:0x00ce. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:92:0x00f0. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int textCompaction(int[] iArr, int i, StringBuilder sb) {
        char c;
        char c2;
        int i2;
        int i3 = 1;
        int i4 = (iArr[0] - i) << 1;
        int[] iArr2 = new int[i4];
        int[] iArr3 = new int[i4];
        int i5 = i;
        boolean z = false;
        int i6 = 0;
        while (i5 < iArr[0] && !z) {
            int i7 = i5 + 1;
            int i8 = iArr[i5];
            if (i8 < 900) {
                iArr2[i6] = i8 / 30;
                iArr2[i6 + 1] = i8 % 30;
                i6 += 2;
            } else if (i8 != 913) {
                if (i8 != 928) {
                    switch (i8) {
                        case 900:
                            iArr2[i6] = 900;
                            i6++;
                            break;
                        case 901:
                        case 902:
                            break;
                        default:
                            switch (i8) {
                            }
                    }
                }
                z = true;
            } else {
                iArr2[i6] = 913;
                i5 += 2;
                iArr3[i6] = iArr[i7];
                i6++;
            }
            i5 = i7;
        }
        int i9 = 0;
        int i10 = 1;
        int i11 = 1;
        while (i9 < i6) {
            int i12 = iArr2[i9];
            int ordinal = SolverVariable$Type$EnumUnboxingSharedUtility.ordinal(i10);
            char c3 = ' ';
            if (ordinal != 0) {
                if (ordinal != i3) {
                    if (ordinal != 2) {
                        char[] cArr = PUNCT_CHARS;
                        if (ordinal != 3) {
                            if (ordinal != 4) {
                                if (ordinal == 5) {
                                    if (i12 < 29) {
                                        c3 = cArr[i12];
                                        i10 = i11;
                                        c2 = c3;
                                        c = 913;
                                    } else {
                                        if (i12 != 29 && i12 != 900) {
                                            if (i12 == 913) {
                                                sb.append((char) iArr3[i9]);
                                            }
                                            i10 = i11;
                                        }
                                        c = 913;
                                        c2 = 0;
                                        i10 = 1;
                                    }
                                }
                                c = 913;
                                c2 = 0;
                            } else if (i12 < 26) {
                                c2 = (char) (i12 + 65);
                                i10 = i11;
                                c = 913;
                            } else {
                                if (i12 != 26) {
                                }
                                i10 = i11;
                                c2 = c3;
                                c = 913;
                            }
                        } else if (i12 < 29) {
                            c3 = cArr[i12];
                            c2 = c3;
                            c = 913;
                        } else {
                            if (i12 != 29 && i12 != 900) {
                                if (i12 == 913) {
                                    sb.append((char) iArr3[i9]);
                                }
                                c = 913;
                                c2 = 0;
                            }
                            c = 913;
                            c2 = 0;
                            i10 = 1;
                        }
                    } else {
                        if (i12 < 25) {
                            c3 = MIXED_CHARS[i12];
                        } else {
                            if (i12 != 900) {
                                if (i12 != 913) {
                                    switch (i12) {
                                        case 25:
                                            i10 = 4;
                                            break;
                                        case 27:
                                            i10 = 2;
                                            break;
                                        case 29:
                                            i11 = i10;
                                            i10 = 6;
                                            break;
                                    }
                                } else {
                                    sb.append((char) iArr3[i9]);
                                }
                                c = 913;
                                c2 = 0;
                            }
                            c = 913;
                            c2 = 0;
                            i10 = 1;
                        }
                        c2 = c3;
                        c = 913;
                    }
                } else if (i12 < 26) {
                    i2 = i12 + 97;
                    c2 = (char) i2;
                    c = 913;
                } else {
                    if (i12 != 900) {
                        if (i12 != 913) {
                            switch (i12) {
                                case 26:
                                    c2 = c3;
                                    c = 913;
                                    break;
                                case 27:
                                    i11 = i10;
                                    c2 = 0;
                                    i10 = 5;
                                    c = 913;
                                    break;
                                case 28:
                                    i10 = 3;
                                    break;
                            }
                        } else {
                            sb.append((char) iArr3[i9]);
                        }
                        c = 913;
                        c2 = 0;
                    }
                    i10 = 1;
                    c = 913;
                    c2 = 0;
                }
                if (c2 != 0) {
                    sb.append(c2);
                }
                i9++;
                i3 = 1;
            } else if (i12 < 26) {
                i2 = i12 + 65;
                c2 = (char) i2;
                c = 913;
                if (c2 != 0) {
                }
                i9++;
                i3 = 1;
            } else {
                if (i12 != 900) {
                    c = 913;
                    if (i12 != 913) {
                        switch (i12) {
                            case 26:
                                c2 = ' ';
                                break;
                            case 27:
                                i10 = 2;
                                break;
                            case 28:
                                i10 = 3;
                                break;
                            case 29:
                                i11 = i10;
                                i10 = 6;
                                break;
                        }
                    } else {
                        sb.append((char) iArr3[i9]);
                    }
                } else {
                    c = 913;
                    i10 = 1;
                }
                c2 = 0;
                if (c2 != 0) {
                }
                i9++;
                i3 = 1;
            }
        }
        return i5;
    }
}
