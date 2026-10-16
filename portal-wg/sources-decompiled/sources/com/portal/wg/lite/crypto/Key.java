package com.portal.wg.lite.crypto;

import com.portal.wg.lite.crypto.KeyFormatException;
import java.security.MessageDigest;
import java.util.Arrays;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Key {
    public final byte[] key;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class Format {
        public static final /* synthetic */ Format[] $VALUES;
        public static final Format BASE64;
        public static final Format BINARY;
        public static final Format HEX;

        /* JADX WARN: Type inference failed for: r0v0, types: [com.portal.wg.lite.crypto.Key$Format, java.lang.Enum] */
        /* JADX WARN: Type inference failed for: r1v1, types: [com.portal.wg.lite.crypto.Key$Format, java.lang.Enum] */
        /* JADX WARN: Type inference failed for: r2v2, types: [com.portal.wg.lite.crypto.Key$Format, java.lang.Enum] */
        static {
            ?? r0 = new Enum("BASE64", 0);
            BASE64 = r0;
            ?? r1 = new Enum("BINARY", 1);
            BINARY = r1;
            ?? r2 = new Enum("HEX", 2);
            HEX = r2;
            $VALUES = new Format[]{r0, r1, r2};
        }

        public static Format valueOf(String str) {
            return (Format) Enum.valueOf(Format.class, str);
        }

        public static Format[] values() {
            return (Format[]) $VALUES.clone();
        }
    }

    public Key(byte[] bArr) {
        this.key = Arrays.copyOf(bArr, bArr.length);
    }

    public static int decodeBase64(char[] cArr, int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            char c = cArr[i3 + i];
            i2 |= ((((((((('@' - c) & (c - '[')) >>> 8) & (c - '@')) - 1) + (((('`' - c) & (c - '{')) >>> 8) & (c - 'F'))) + (((('/' - c) & (c - ':')) >>> 8) & (c + 5))) + (((('*' - c) & (c - ',')) >>> 8) & 63)) + ((((c - '0') & ('.' - c)) >>> 8) & 64)) << (18 - (i3 * 6));
        }
        return i2;
    }

    public static void encodeBase64(byte[] bArr, int i, char[] cArr, int i2) {
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        byte b3 = bArr[i + 2];
        byte[] bArr2 = {(byte) ((b >>> 2) & 63), (byte) (((b << 4) | ((b2 & 255) >>> 4)) & 63), (byte) ((((b3 & 255) >>> 6) | (b2 << 2)) & 63), (byte) (b3 & 63)};
        for (int i3 = 0; i3 < 4; i3++) {
            byte b4 = bArr2[i3];
            cArr[i3 + i2] = (char) (((((b4 + 65) + (((25 - b4) >>> 8) & 6)) - (((51 - b4) >>> 8) & 75)) - (((61 - b4) >>> 8) & 15)) + (((62 - b4) >>> 8) & 3));
        }
    }

    public static Key fromBase64(String str) {
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        Format format = Format.BASE64;
        if (length == 44 && charArray[43] == '=') {
            byte[] bArr = new byte[32];
            int i = 0;
            int i2 = 0;
            while (i < 10) {
                int decodeBase64 = decodeBase64(charArray, i * 4);
                i2 |= decodeBase64 >>> 31;
                int i3 = i * 3;
                bArr[i3] = (byte) ((decodeBase64 >>> 16) & 255);
                bArr[i3 + 1] = (byte) ((decodeBase64 >>> 8) & 255);
                bArr[i3 + 2] = (byte) (decodeBase64 & 255);
                i++;
            }
            int i4 = i * 4;
            int decodeBase642 = decodeBase64(new char[]{charArray[i4], charArray[i4 + 1], charArray[i4 + 2], 'A'}, 0);
            int i5 = (decodeBase642 >>> 31) | (decodeBase642 & 255) | i2;
            int i6 = i * 3;
            bArr[i6] = (byte) ((decodeBase642 >>> 16) & 255);
            bArr[i6 + 1] = (byte) ((decodeBase642 >>> 8) & 255);
            if (i5 == 0) {
                return new Key(bArr);
            }
            throw new KeyFormatException(format, KeyFormatException.Type.CONTENTS);
        }
        throw new KeyFormatException(format, KeyFormatException.Type.LENGTH);
    }

    public static Key fromHex(String str) {
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        Format format = Format.HEX;
        if (length == 64) {
            byte[] bArr = new byte[32];
            int i = 0;
            for (int i2 = 0; i2 < 32; i2++) {
                int i3 = i2 * 2;
                char c = charArray[i3];
                int i4 = c ^ '0';
                int i5 = c & 65503;
                int i6 = i5 - 55;
                int i7 = (((i5 - 71) ^ (i5 - 65)) >>> 8) & 255;
                int i8 = i | (((r8 | i7) - 1) >>> 8);
                int i9 = ((i7 & i6) | (i4 & ((i4 - 10) >>> 8) & 255)) * 16;
                char c2 = charArray[i3 + 1];
                int i10 = c2 ^ '0';
                int i11 = c2 & 65503;
                int i12 = i11 - 55;
                int i13 = (((i11 - 71) ^ (i11 - 65)) >>> 8) & 255;
                i = i8 | (((r8 | i13) - 1) >>> 8);
                bArr[i2] = (byte) ((i13 & i12) | (i10 & ((i10 - 10) >>> 8) & 255) | i9);
            }
            if (i == 0) {
                return new Key(bArr);
            }
            throw new KeyFormatException(format, KeyFormatException.Type.CONTENTS);
        }
        throw new KeyFormatException(format, KeyFormatException.Type.LENGTH);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == Key.class) {
            return MessageDigest.isEqual(this.key, ((Key) obj).key);
        }
        return false;
    }

    public final int hashCode() {
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.key;
            if (i < bArr.length / 4) {
                int i3 = i * 4;
                i2 ^= ((bArr[i3] + (bArr[i3 + 1] >> 8)) + (bArr[i3 + 2] >> 16)) + (bArr[i3 + 3] >> 24);
                i++;
            } else {
                return i2;
            }
        }
    }

    public final String toBase64() {
        char[] cArr = new char[44];
        int i = 0;
        while (true) {
            byte[] bArr = this.key;
            if (i < bArr.length / 3) {
                encodeBase64(bArr, i * 3, cArr, i * 4);
                i++;
            } else {
                int i2 = i * 3;
                encodeBase64(new byte[]{bArr[i2], bArr[i2 + 1], 0}, 0, cArr, i * 4);
                cArr[43] = '=';
                return new String(cArr);
            }
        }
    }

    public final String toHex() {
        char[] cArr = new char[64];
        int i = 0;
        while (true) {
            byte[] bArr = this.key;
            if (i < bArr.length) {
                int i2 = i * 2;
                byte b = bArr[i];
                cArr[i2] = (char) (((b >> 4) & 15) + 87 + (((((b >> 4) & 15) - 10) >> 8) & (-39)));
                cArr[i2 + 1] = (char) ((b & 15) + 87 + ((((b & 15) - 10) >> 8) & (-39)));
                i++;
            } else {
                return new String(cArr);
            }
        }
    }
}
