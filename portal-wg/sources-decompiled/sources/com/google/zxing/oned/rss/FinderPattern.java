package com.google.zxing.oned.rss;

import com.google.zxing.ResultPoint;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class FinderPattern {
    public final ResultPoint[] resultPoints;
    public final int[] startEnd;
    public final int value;

    public FinderPattern(int i, int i2, int i3, int i4, int[] iArr) {
        this.value = i;
        this.startEnd = iArr;
        float f = i4;
        this.resultPoints = new ResultPoint[]{new ResultPoint(i2, f), new ResultPoint(i3, f)};
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof FinderPattern) || this.value != ((FinderPattern) obj).value) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.value;
    }
}
