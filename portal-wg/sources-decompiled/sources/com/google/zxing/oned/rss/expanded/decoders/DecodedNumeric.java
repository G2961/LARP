package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class DecodedNumeric extends DecodedObject {
    public final int firstDigit;
    public final int secondDigit;

    public DecodedNumeric(int i, int i2, int i3) {
        super(i);
        if (i2 >= 0 && i2 <= 10 && i3 >= 0 && i3 <= 10) {
            this.firstDigit = i2;
            this.secondDigit = i3;
            return;
        }
        throw FormatException.getFormatInstance();
    }
}
