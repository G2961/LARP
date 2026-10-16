package com.google.zxing.pdf417.decoder.ec;

import com.portal.wg.lite.crypto.KeyPair;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ModulusGF {
    public static final ModulusGF PDF417_GF = new ModulusGF();
    public final int[] expTable = new int[929];
    public final int[] logTable = new int[929];
    public final KeyPair one;
    public final KeyPair zero;

    public ModulusGF() {
        int i = 1;
        for (int i2 = 0; i2 < 929; i2++) {
            this.expTable[i2] = i;
            i = (i * 3) % 929;
        }
        for (int i3 = 0; i3 < 928; i3++) {
            this.logTable[this.expTable[i3]] = i3;
        }
        this.zero = new KeyPair(this, new int[]{0});
        this.one = new KeyPair(this, new int[]{1});
    }

    public final int add(int i, int i2) {
        return (i + i2) % 929;
    }

    public final int inverse(int i) {
        if (i != 0) {
            return this.expTable[928 - this.logTable[i]];
        }
        throw new ArithmeticException();
    }

    public final int multiply(int i, int i2) {
        if (i != 0 && i2 != 0) {
            int[] iArr = this.logTable;
            return this.expTable[(iArr[i] + iArr[i2]) % 928];
        }
        return 0;
    }
}
