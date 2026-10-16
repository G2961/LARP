package com.journeyapps.barcodescanner;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Size implements Comparable {
    public final int height;
    public final int width;

    public Size(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Size size = (Size) obj;
        int i = this.height * this.width;
        int i2 = size.height * size.width;
        if (i2 < i) {
            return 1;
        }
        if (i2 > i) {
            return -1;
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Size.class == obj.getClass()) {
            Size size = (Size) obj;
            if (this.width == size.width && this.height == size.height) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.width * 31) + this.height;
    }

    public final Size scaleCrop(Size size) {
        int i = size.height;
        int i2 = this.width;
        int i3 = i2 * i;
        int i4 = size.width;
        int i5 = this.height;
        if (i3 <= i4 * i5) {
            return new Size(i4, (i5 * i4) / i2);
        }
        return new Size((i2 * i) / i5, i);
    }

    public final Size scaleFit(Size size) {
        int i = size.height;
        int i2 = this.width;
        int i3 = i2 * i;
        int i4 = size.width;
        int i5 = this.height;
        if (i3 >= i4 * i5) {
            return new Size(i4, (i5 * i4) / i2);
        }
        return new Size((i2 * i) / i5, i);
    }

    public final String toString() {
        return this.width + "x" + this.height;
    }
}
