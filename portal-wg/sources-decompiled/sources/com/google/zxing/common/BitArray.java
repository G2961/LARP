package com.google.zxing.common;

import java.util.Arrays;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class BitArray implements Cloneable {
    public int[] bits;
    public int size;

    public BitArray(int i) {
        this.size = i;
        this.bits = new int[(i + 31) / 32];
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, com.google.zxing.common.BitArray] */
    public final Object clone() {
        int[] iArr = (int[]) this.bits.clone();
        int i = this.size;
        ?? obj = new Object();
        obj.bits = iArr;
        obj.size = i;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof BitArray)) {
            return false;
        }
        BitArray bitArray = (BitArray) obj;
        if (this.size != bitArray.size || !Arrays.equals(this.bits, bitArray.bits)) {
            return false;
        }
        return true;
    }

    public final boolean get(int i) {
        if (((1 << (i & 31)) & this.bits[i / 32]) != 0) {
            return true;
        }
        return false;
    }

    public final int getNextSet(int i) {
        int i2 = this.size;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (-(1 << (i & 31))) & this.bits[i3];
        while (i4 == 0) {
            i3++;
            int[] iArr = this.bits;
            if (i3 == iArr.length) {
                return i2;
            }
            i4 = iArr[i3];
        }
        return Math.min(Integer.numberOfTrailingZeros(i4) + (i3 << 5), i2);
    }

    public final int getNextUnset(int i) {
        int i2 = this.size;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (-(1 << (i & 31))) & (~this.bits[i3]);
        while (i4 == 0) {
            i3++;
            int[] iArr = this.bits;
            if (i3 == iArr.length) {
                return i2;
            }
            i4 = ~iArr[i3];
        }
        return Math.min(Integer.numberOfTrailingZeros(i4) + (i3 << 5), i2);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.bits) + (this.size * 31);
    }

    public final boolean isRange(int i, int i2) {
        int i3;
        if (i2 >= i && i >= 0 && i2 <= this.size) {
            if (i2 != i) {
                int i4 = i2 - 1;
                int i5 = i / 32;
                int i6 = i4 / 32;
                for (int i7 = i5; i7 <= i6; i7++) {
                    int i8 = 31;
                    if (i7 > i5) {
                        i3 = 0;
                    } else {
                        i3 = i & 31;
                    }
                    if (i7 >= i6) {
                        i8 = 31 & i4;
                    }
                    if ((((2 << i8) - (1 << i3)) & this.bits[i7]) != 0) {
                        return false;
                    }
                }
            }
            return true;
        }
        throw new IllegalArgumentException();
    }

    public final void reverse() {
        int i;
        int[] iArr = new int[this.bits.length];
        int i2 = this.size;
        int i3 = (i2 - 1) / 32;
        int i4 = i3 + 1;
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                break;
            }
            long j = this.bits[i5];
            long j2 = ((j & 1431655765) << 1) | ((j >> 1) & 1431655765);
            long j3 = ((j2 & 858993459) << 2) | ((j2 >> 2) & 858993459);
            long j4 = ((j3 & 252645135) << 4) | ((j3 >> 4) & 252645135);
            long j5 = ((j4 & 16711935) << 8) | ((j4 >> 8) & 16711935);
            iArr[i3 - i5] = (int) (((j5 & 65535) << 16) | ((j5 >> 16) & 65535));
            i5++;
        }
        int i6 = i4 << 5;
        if (i2 != i6) {
            int i7 = i6 - i2;
            int i8 = iArr[0] >>> i7;
            for (i = 1; i < i4; i++) {
                int i9 = iArr[i];
                iArr[i - 1] = i8 | (i9 << (32 - i7));
                i8 = i9 >>> i7;
            }
            iArr[i3] = i8;
        }
        this.bits = iArr;
    }

    public final void set(int i) {
        int[] iArr = this.bits;
        int i2 = i / 32;
        iArr[i2] = (1 << (i & 31)) | iArr[i2];
    }

    public final String toString() {
        char c;
        int i = this.size;
        StringBuilder sb = new StringBuilder((i / 8) + i + 1);
        for (int i2 = 0; i2 < i; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            if (get(i2)) {
                c = 'X';
            } else {
                c = '.';
            }
            sb.append(c);
        }
        return sb.toString();
    }
}
