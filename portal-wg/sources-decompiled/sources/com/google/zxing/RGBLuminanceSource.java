package com.google.zxing;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class RGBLuminanceSource extends LuminanceSource {
    public final /* synthetic */ int $r8$classId = 0;
    public final int dataHeight;
    public final int dataWidth;
    public final byte[] luminances;

    public RGBLuminanceSource(int i, int i2, int[] iArr) {
        super(i, i2);
        this.dataWidth = i;
        this.dataHeight = i2;
        int i3 = i * i2;
        this.luminances = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = iArr[i4];
            this.luminances[i4] = (byte) (((((i5 >> 16) & 255) + ((i5 >> 7) & 510)) + (i5 & 255)) / 4);
        }
    }

    @Override // com.google.zxing.LuminanceSource
    public final byte[] getMatrix() {
        switch (this.$r8$classId) {
            case 0:
                byte[] bArr = this.luminances;
                int i = this.width;
                int i2 = this.height;
                int i3 = this.dataWidth;
                if (i != i3 || i2 != this.dataHeight) {
                    int i4 = i * i2;
                    byte[] bArr2 = new byte[i4];
                    if (i == i3) {
                        System.arraycopy(bArr, 0, bArr2, 0, i4);
                    } else {
                        int i5 = 0;
                        for (int i6 = 0; i6 < i2; i6++) {
                            System.arraycopy(bArr, i5, bArr2, i6 * i, i);
                            i5 += i3;
                        }
                    }
                    return bArr2;
                }
                return bArr;
            default:
                byte[] bArr3 = this.luminances;
                int i7 = this.width;
                int i8 = this.height;
                int i9 = this.dataWidth;
                if (i7 != i9 || i8 != this.dataHeight) {
                    int i10 = i7 * i8;
                    byte[] bArr4 = new byte[i10];
                    if (i7 == i9) {
                        System.arraycopy(bArr3, 0, bArr4, 0, i10);
                    } else {
                        int i11 = 0;
                        for (int i12 = 0; i12 < i8; i12++) {
                            System.arraycopy(bArr3, i11, bArr4, i12 * i7, i7);
                            i11 += i9;
                        }
                    }
                    return bArr4;
                }
                return bArr3;
        }
    }

    @Override // com.google.zxing.LuminanceSource
    public final byte[] getRow(int i, byte[] bArr) {
        switch (this.$r8$classId) {
            case 0:
                if (i >= 0 && i < this.height) {
                    int i2 = this.width;
                    if (bArr == null || bArr.length < i2) {
                        bArr = new byte[i2];
                    }
                    System.arraycopy(this.luminances, i * this.dataWidth, bArr, 0, i2);
                    return bArr;
                }
                throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i)));
            default:
                if (i >= 0 && i < this.height) {
                    int i3 = this.width;
                    if (bArr == null || bArr.length < i3) {
                        bArr = new byte[i3];
                    }
                    System.arraycopy(this.luminances, i * this.dataWidth, bArr, 0, i3);
                    return bArr;
                }
                throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i)));
        }
    }

    public RGBLuminanceSource(byte[] bArr, int i, int i2, int i3, int i4) {
        super(i3, i4);
        if (i3 <= i && i4 <= i2) {
            this.luminances = bArr;
            this.dataWidth = i;
            this.dataHeight = i2;
            return;
        }
        throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
    }
}
