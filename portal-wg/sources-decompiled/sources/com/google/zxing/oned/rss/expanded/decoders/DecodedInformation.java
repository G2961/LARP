package com.google.zxing.oned.rss.expanded.decoders;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class DecodedInformation extends DecodedObject {
    public final String newString;
    public final boolean remaining;
    public final int remainingValue;

    public DecodedInformation(String str, int i) {
        super(i);
        this.newString = str;
        this.remaining = false;
        this.remainingValue = 0;
    }

    public DecodedInformation(int i, int i2, String str) {
        super(i);
        this.remaining = true;
        this.remainingValue = i2;
        this.newString = str;
    }
}
