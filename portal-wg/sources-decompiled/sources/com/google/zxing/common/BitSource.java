package com.google.zxing.common;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class BitSource {
    public int bitOffset;
    public int byteOffset;
    public final byte[] bytes;

    public BitSource(byte[] bArr, int i, int i2) {
        this.bytes = bArr;
        this.byteOffset = i;
        this.bitOffset = i2;
    }

    public int available() {
        return ((this.bytes.length - this.byteOffset) * 8) - this.bitOffset;
    }

    public int readBits(int i) {
        if (i > 0 && i <= 32 && i <= available()) {
            int i2 = this.bitOffset;
            int i3 = 0;
            byte[] bArr = this.bytes;
            if (i2 > 0) {
                int i4 = 8 - i2;
                int min = Math.min(i, i4);
                int i5 = i4 - min;
                int i6 = this.byteOffset;
                int i7 = (((255 >> (8 - min)) << i5) & bArr[i6]) >> i5;
                i -= min;
                int i8 = this.bitOffset + min;
                this.bitOffset = i8;
                if (i8 == 8) {
                    this.bitOffset = 0;
                    this.byteOffset = i6 + 1;
                }
                i3 = i7;
            }
            if (i > 0) {
                while (i >= 8) {
                    int i9 = i3 << 8;
                    int i10 = this.byteOffset;
                    int i11 = i9 | (bArr[i10] & 255);
                    this.byteOffset = i10 + 1;
                    i -= 8;
                    i3 = i11;
                }
                if (i > 0) {
                    int i12 = 8 - i;
                    int i13 = ((bArr[this.byteOffset] & ((255 >> i12) << i12)) >> i12) | (i3 << i);
                    this.bitOffset += i;
                    return i13;
                }
            }
            return i3;
        }
        throw new IllegalArgumentException(String.valueOf(i));
    }

    public BitSource(byte[] bArr) {
        this.bytes = bArr;
    }
}
