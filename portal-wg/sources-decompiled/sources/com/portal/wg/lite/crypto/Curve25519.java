package com.portal.wg.lite.crypto;

import java.util.Arrays;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Curve25519 {
    public final int[] x_1 = new int[10];
    public final int[] x_2 = new int[10];
    public final int[] x_3 = new int[10];
    public final int[] z_2 = new int[10];
    public final int[] z_3 = new int[10];
    public final int[] A = new int[10];
    public final int[] B = new int[10];
    public final int[] C = new int[10];
    public final int[] D = new int[10];
    public final int[] E = new int[10];
    public final int[] AA = new int[10];
    public final int[] BB = new int[10];
    public final int[] DA = new int[10];
    public final int[] CB = new int[10];
    public final long[] t1 = new long[20];
    public final int[] t2 = new int[20];

    public static void cswap(int i, int[] iArr, int[] iArr2) {
        int i2 = -i;
        for (int i3 = 0; i3 < 10; i3++) {
            int i4 = iArr[i3];
            int i5 = (iArr2[i3] ^ i4) & i2;
            iArr[i3] = i4 ^ i5;
            iArr2[i3] = iArr2[i3] ^ i5;
        }
    }

    public static void sub(int[] iArr, int[] iArr2, int[] iArr3) {
        int i = 0;
        for (int i2 = 0; i2 < 10; i2++) {
            i = (iArr2[i2] - iArr3[i2]) - ((i >> 26) & 1);
            iArr[i2] = i & 67108863;
        }
        int i3 = iArr[0] - ((-((i >> 26) & 1)) & 19);
        iArr[0] = i3 & 67108863;
        for (int i4 = 1; i4 < 10; i4++) {
            i3 = iArr[i4] - ((i3 >> 26) & 1);
            iArr[i4] = i3 & 67108863;
        }
        iArr[9] = iArr[9] & 2097151;
    }

    public final void add(int[] iArr, int[] iArr2, int[] iArr3) {
        int i = iArr2[0] + iArr3[0];
        iArr[0] = i & 67108863;
        for (int i2 = 1; i2 < 10; i2++) {
            i = (i >> 26) + iArr2[i2] + iArr3[i2];
            iArr[i2] = i & 67108863;
        }
        reduceQuick(iArr);
    }

    public final void destroy() {
        Arrays.fill(this.x_1, 0);
        Arrays.fill(this.x_2, 0);
        Arrays.fill(this.x_3, 0);
        Arrays.fill(this.z_2, 0);
        Arrays.fill(this.z_3, 0);
        Arrays.fill(this.A, 0);
        Arrays.fill(this.B, 0);
        Arrays.fill(this.C, 0);
        Arrays.fill(this.D, 0);
        Arrays.fill(this.E, 0);
        Arrays.fill(this.AA, 0);
        Arrays.fill(this.BB, 0);
        Arrays.fill(this.DA, 0);
        Arrays.fill(this.CB, 0);
        Arrays.fill(this.t1, 0L);
        Arrays.fill(this.t2, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v7 */
    public final void evalCurve(byte[] bArr) {
        int[] iArr;
        byte b;
        int i = 31;
        int i2 = bArr[31] | 64;
        int i3 = 6;
        int i4 = 0;
        while (true) {
            int i5 = (i2 >> i3) & 1;
            int i6 = i4 ^ i5;
            int[] iArr2 = this.x_2;
            int[] iArr3 = this.x_3;
            cswap(i6, iArr2, iArr3);
            int[] iArr4 = this.z_2;
            int[] iArr5 = this.z_3;
            cswap(i6, iArr4, iArr5);
            int[] iArr6 = this.A;
            add(iArr6, iArr2, iArr4);
            int[] iArr7 = this.AA;
            mul(iArr7, iArr6, iArr6);
            int[] iArr8 = this.B;
            sub(iArr8, iArr2, iArr4);
            int[] iArr9 = this.BB;
            mul(iArr9, iArr8, iArr8);
            int[] iArr10 = this.E;
            sub(iArr10, iArr7, iArr9);
            int[] iArr11 = this.C;
            add(iArr11, iArr3, iArr5);
            int[] iArr12 = this.D;
            sub(iArr12, iArr3, iArr5);
            int i7 = i2;
            int[] iArr13 = this.DA;
            mul(iArr13, iArr12, iArr6);
            int[] iArr14 = this.CB;
            mul(iArr14, iArr11, iArr8);
            add(iArr3, iArr13, iArr14);
            mul(iArr3, iArr3, iArr3);
            sub(iArr5, iArr13, iArr14);
            mul(iArr5, iArr5, iArr5);
            mul(iArr5, iArr5, this.x_1);
            mul(iArr2, iArr7, iArr9);
            long j = 0;
            int i8 = 0;
            while (true) {
                iArr = this.t2;
                if (i8 >= 10) {
                    break;
                }
                long j2 = (iArr10[i8] * 121665) + j;
                iArr[i8] = ((int) j2) & 67108863;
                j = j2 >> 26;
                i8++;
                iArr2 = iArr2;
            }
            int[] iArr15 = iArr2;
            iArr[10] = ((int) j) & 67108863;
            reduce(1, iArr4, iArr);
            add(iArr4, iArr4, iArr7);
            mul(iArr4, iArr4, iArr10);
            if (i3 > 0) {
                i3--;
                i2 = i7;
            } else {
                if (i == 0) {
                    cswap(i5, iArr15, iArr3);
                    cswap(i5, iArr4, iArr5);
                    return;
                }
                if (i == 1) {
                    i--;
                    b = bArr[i] & 248;
                } else {
                    i--;
                    b = bArr[i];
                }
                byte b2 = b;
                i3 = 7;
                i2 = b2;
            }
            i4 = i5;
        }
    }

    public final void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        long[] jArr;
        long j = iArr2[0];
        int i = 0;
        while (true) {
            jArr = this.t1;
            if (i >= 10) {
                break;
            }
            jArr[i] = iArr3[i] * j;
            i++;
        }
        for (int i2 = 1; i2 < 10; i2++) {
            long j2 = iArr2[i2];
            for (int i3 = 0; i3 < 9; i3++) {
                int i4 = i2 + i3;
                jArr[i4] = (iArr3[i3] * j2) + jArr[i4];
            }
            jArr[i2 + 9] = j2 * iArr3[9];
        }
        long j3 = jArr[0];
        int[] iArr4 = this.t2;
        iArr4[0] = ((int) j3) & 67108863;
        for (int i5 = 1; i5 < 20; i5++) {
            j3 = (j3 >> 26) + jArr[i5];
            iArr4[i5] = ((int) j3) & 67108863;
        }
        reduce(10, iArr, iArr4);
    }

    public final void recip(int[] iArr, int[] iArr2) {
        int[] iArr3 = this.A;
        mul(iArr3, iArr2, iArr2);
        for (int i = 0; i < 9; i++) {
            mul(iArr3, iArr3, iArr3);
        }
        mul(iArr, iArr3, iArr2);
        for (int i2 = 0; i2 < 23; i2++) {
            for (int i3 = 0; i3 < 10; i3++) {
                mul(iArr3, iArr3, iArr3);
            }
            mul(iArr, iArr, iArr3);
        }
        mul(iArr3, iArr, iArr);
        mul(iArr, iArr, iArr3);
        for (int i4 = 0; i4 < 8; i4++) {
            mul(iArr3, iArr3, iArr3);
            mul(iArr, iArr, iArr3);
        }
        mul(iArr, iArr, iArr);
        mul(iArr, iArr, iArr);
        mul(iArr, iArr, iArr2);
        mul(iArr, iArr, iArr);
        mul(iArr, iArr, iArr);
        mul(iArr, iArr, iArr2);
        mul(iArr, iArr, iArr);
        mul(iArr, iArr, iArr2);
    }

    public final void reduce(int i, int[] iArr, int[] iArr2) {
        int i2 = iArr2[9];
        int i3 = i2 >> 21;
        iArr2[9] = i2 & 2097151;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            int i6 = i3 + (iArr2[i5 + 10] << 5);
            int i7 = ((i6 & 67108863) * 19) + iArr2[i5] + i4;
            iArr2[i5] = i7 & 67108863;
            i3 = i6 >> 26;
            i4 = i7 >> 26;
        }
        if (i < 10) {
            while (i < 10) {
                int i8 = i4 + iArr2[i];
                iArr2[i] = i8 & 67108863;
                i4 = i8 >> 26;
                i++;
            }
        }
        int i9 = iArr2[9];
        int i10 = (i9 >> 21) * 19;
        iArr2[9] = i9 & 2097151;
        for (int i11 = 0; i11 < 10; i11++) {
            int i12 = i10 + iArr2[i11];
            iArr[i11] = i12 & 67108863;
            i10 = i12 >> 26;
        }
        reduceQuick(iArr);
    }

    public final void reduceQuick(int[] iArr) {
        int[] iArr2;
        int i = 19;
        int i2 = 0;
        while (true) {
            iArr2 = this.t2;
            if (i2 >= 10) {
                break;
            }
            int i3 = i + iArr[i2];
            iArr2[i2] = 67108863 & i3;
            i = i3 >> 26;
            i2++;
        }
        int i4 = iArr2[9];
        int i5 = -((i4 >> 21) & 1);
        int i6 = ~i5;
        iArr2[9] = i4 & 2097151;
        for (int i7 = 0; i7 < 10; i7++) {
            iArr[i7] = (iArr[i7] & i6) | (iArr2[i7] & i5);
        }
    }
}
