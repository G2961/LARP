package com.google.zxing.oned.rss.expanded.decoders;

import androidx.core.view.MenuHostHelper;
import com.google.zxing.common.BitArray;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class AI01weightDecoder extends AI01decoder {
    public abstract void addWeightCode(StringBuilder sb, int i);

    public abstract int checkWeight(int i);

    public final void encodeCompressedWeight(StringBuilder sb, int i, int i2) {
        int extractNumericValueFromBitArray = MenuHostHelper.extractNumericValueFromBitArray(i, i2, (BitArray) ((MenuHostHelper) this.mMenuItems).mOnInvalidateMenuCallback);
        addWeightCode(sb, extractNumericValueFromBitArray);
        int checkWeight = checkWeight(extractNumericValueFromBitArray);
        int i3 = 100000;
        for (int i4 = 0; i4 < 5; i4++) {
            if (checkWeight / i3 == 0) {
                sb.append('0');
            }
            i3 /= 10;
        }
        sb.append(checkWeight);
    }
}
