package com.google.zxing.qrcode.decoder;

import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitSource;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.StringUtils;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class DecodedBitStreamParser {
    public static final char[] ALPHANUMERIC_CHARS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    public static void decodeAlphanumericSegment(BitSource bitSource, StringBuilder sb, int i, boolean z) {
        while (i > 1) {
            if (bitSource.available() >= 11) {
                int readBits = bitSource.readBits(11);
                sb.append(toAlphaNumericChar(readBits / 45));
                sb.append(toAlphaNumericChar(readBits % 45));
                i -= 2;
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        if (i == 1) {
            if (bitSource.available() >= 6) {
                sb.append(toAlphaNumericChar(bitSource.readBits(6)));
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        }
                    }
                    sb.setCharAt(length, (char) 29);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x015b, code lost:
    
        if (r5 == 2) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x015f, code lost:
    
        if ((r17 * 10) >= r24) goto L123;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void decodeByteSegment(BitSource bitSource, StringBuilder sb, int i, CharacterSetECI characterSetECI, ArrayList arrayList, Map map) {
        String name;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if ((i << 3) <= bitSource.available()) {
            byte[] bArr = new byte[i];
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) bitSource.readBits(8);
            }
            if (characterSetECI == null) {
                String str = StringUtils.PLATFORM_DEFAULT_ENCODING;
                if (map != null) {
                    DecodeHintType decodeHintType = DecodeHintType.CHARACTER_SET;
                    if (map.containsKey(decodeHintType)) {
                        name = map.get(decodeHintType).toString();
                    }
                }
                boolean z6 = true;
                if (i > 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z7 = true;
                boolean z8 = true;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                while (i5 < i && (z6 || z7 || z8)) {
                    byte b = bArr[i5];
                    boolean z9 = z6;
                    int i15 = b & 255;
                    if (z8) {
                        if (i6 > 0) {
                            if ((b & 128) != 0) {
                                i6--;
                            } else {
                                z3 = z;
                            }
                        } else {
                            z3 = z;
                            if ((b & 128) != 0) {
                                if ((b & 64) != 0) {
                                    int i16 = i6 + 1;
                                    if ((b & 32) == 0) {
                                        i8++;
                                    } else {
                                        i16 = i6 + 2;
                                        if ((b & 16) == 0) {
                                            i9++;
                                        } else {
                                            i6 += 3;
                                            if ((b & 8) == 0) {
                                                i10++;
                                            }
                                        }
                                    }
                                    i6 = i16;
                                }
                            }
                            if (z9) {
                                if (i15 > 127 && i15 < 160) {
                                    z4 = false;
                                    if (!z7) {
                                        if (i7 > 0) {
                                            z5 = z4;
                                            if (i15 >= 64 && i15 != 127 && i15 <= 252) {
                                                i7--;
                                            }
                                            z7 = false;
                                        } else {
                                            z5 = z4;
                                            if (i15 != 128 && i15 != 160 && i15 <= 239) {
                                                if (i15 > 160 && i15 < 224) {
                                                    i4++;
                                                    int i17 = i14 + 1;
                                                    if (i17 > i11) {
                                                        i11 = i17;
                                                        i14 = i11;
                                                    } else {
                                                        i14 = i17;
                                                    }
                                                    i13 = 0;
                                                } else {
                                                    if (i15 > 127) {
                                                        i7++;
                                                        int i18 = i13 + 1;
                                                        if (i18 > i2) {
                                                            i2 = i18;
                                                            i13 = i2;
                                                        } else {
                                                            i13 = i18;
                                                        }
                                                    } else {
                                                        i13 = 0;
                                                    }
                                                    i14 = 0;
                                                }
                                            }
                                            z7 = false;
                                        }
                                    } else {
                                        z5 = z4;
                                    }
                                    i5++;
                                    z6 = z5;
                                    z = z3;
                                } else if (i15 > 159 && (i15 < 192 || i15 == 215 || i15 == 247)) {
                                    i12++;
                                }
                            }
                            z4 = z9;
                            if (!z7) {
                            }
                            i5++;
                            z6 = z5;
                            z = z3;
                        }
                        z8 = false;
                        if (z9) {
                        }
                        z4 = z9;
                        if (!z7) {
                        }
                        i5++;
                        z6 = z5;
                        z = z3;
                    }
                    z3 = z;
                    if (z9) {
                    }
                    z4 = z9;
                    if (!z7) {
                    }
                    i5++;
                    z6 = z5;
                    z = z3;
                }
                boolean z10 = z6;
                boolean z11 = z;
                if (z8 && i6 > 0) {
                    z8 = false;
                }
                if (z7 && i7 > 0) {
                    z2 = false;
                } else {
                    z2 = z7;
                }
                if (!z8 || (!z11 && i8 + i9 + i10 <= 0)) {
                    if (!z2 || (!StringUtils.ASSUME_SHIFT_JIS && i11 < 3 && i2 < 3)) {
                        if (z10 && z2) {
                            if (i11 == 2) {
                            }
                        } else {
                            if (!z10) {
                                if (!z2) {
                                    if (!z8) {
                                        name = StringUtils.PLATFORM_DEFAULT_ENCODING;
                                    }
                                }
                            }
                            name = "ISO8859_1";
                        }
                    }
                    name = "SJIS";
                }
                name = "UTF8";
            } else {
                name = characterSetECI.name();
            }
            try {
                sb.append(new String(bArr, name));
                arrayList.add(bArr);
                return;
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.getFormatInstance();
            }
        }
        throw FormatException.getFormatInstance();
    }

    public static void decodeHanziSegment(BitSource bitSource, StringBuilder sb, int i) {
        int i2;
        if (i * 13 <= bitSource.available()) {
            byte[] bArr = new byte[i * 2];
            int i3 = 0;
            while (i > 0) {
                int readBits = bitSource.readBits(13);
                int i4 = (readBits % 96) | ((readBits / 96) << 8);
                if (i4 < 2560) {
                    i2 = 41377;
                } else {
                    i2 = 42657;
                }
                int i5 = i4 + i2;
                bArr[i3] = (byte) (i5 >> 8);
                bArr[i3 + 1] = (byte) i5;
                i3 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, "GB2312"));
                return;
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.getFormatInstance();
            }
        }
        throw FormatException.getFormatInstance();
    }

    public static void decodeKanjiSegment(BitSource bitSource, StringBuilder sb, int i) {
        int i2;
        if (i * 13 <= bitSource.available()) {
            byte[] bArr = new byte[i * 2];
            int i3 = 0;
            while (i > 0) {
                int readBits = bitSource.readBits(13);
                int i4 = (readBits % 192) | ((readBits / 192) << 8);
                if (i4 < 7936) {
                    i2 = 33088;
                } else {
                    i2 = 49472;
                }
                int i5 = i4 + i2;
                bArr[i3] = (byte) (i5 >> 8);
                bArr[i3 + 1] = (byte) i5;
                i3 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, "SJIS"));
                return;
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.getFormatInstance();
            }
        }
        throw FormatException.getFormatInstance();
    }

    public static void decodeNumericSegment(BitSource bitSource, StringBuilder sb, int i) {
        while (i >= 3) {
            if (bitSource.available() >= 10) {
                int readBits = bitSource.readBits(10);
                if (readBits < 1000) {
                    sb.append(toAlphaNumericChar(readBits / 100));
                    sb.append(toAlphaNumericChar((readBits / 10) % 10));
                    sb.append(toAlphaNumericChar(readBits % 10));
                    i -= 3;
                } else {
                    throw FormatException.getFormatInstance();
                }
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        if (i == 2) {
            if (bitSource.available() >= 7) {
                int readBits2 = bitSource.readBits(7);
                if (readBits2 < 100) {
                    sb.append(toAlphaNumericChar(readBits2 / 10));
                    sb.append(toAlphaNumericChar(readBits2 % 10));
                    return;
                }
                throw FormatException.getFormatInstance();
            }
            throw FormatException.getFormatInstance();
        }
        if (i == 1) {
            if (bitSource.available() >= 4) {
                int readBits3 = bitSource.readBits(4);
                if (readBits3 < 10) {
                    sb.append(toAlphaNumericChar(readBits3));
                    return;
                }
                throw FormatException.getFormatInstance();
            }
            throw FormatException.getFormatInstance();
        }
    }

    public static char toAlphaNumericChar(int i) {
        char[] cArr = ALPHANUMERIC_CHARS;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw FormatException.getFormatInstance();
    }
}
