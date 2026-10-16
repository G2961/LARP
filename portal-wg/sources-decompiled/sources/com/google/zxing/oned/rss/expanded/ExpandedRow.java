package com.google.zxing.oned.rss.expanded;

import java.util.ArrayList;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ExpandedRow {
    public final ArrayList pairs;
    public final int rowNumber;

    public ExpandedRow(ArrayList arrayList, int i) {
        this.pairs = new ArrayList(arrayList);
        this.rowNumber = i;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ExpandedRow) && this.pairs.equals(((ExpandedRow) obj).pairs)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.pairs.hashCode() ^ Boolean.FALSE.hashCode();
    }

    public final String toString() {
        return "{ " + this.pairs + " }";
    }
}
