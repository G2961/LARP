package com.google.zxing.oned.rss.expanded.decoders;

import androidx.appcompat.view.menu.BaseMenuWrapper;
import androidx.core.view.MenuHostHelper;
import com.google.zxing.common.BitArray;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class AI01decoder extends BaseMenuWrapper {
    public final void encodeCompressedGtin(StringBuilder sb, int i) {
        sb.append("(01)");
        int length = sb.length();
        sb.append('9');
        encodeCompressedGtinWithoutAI(sb, i, length);
    }

    public final void encodeCompressedGtinWithoutAI(StringBuilder sb, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < 4; i4++) {
            int extractNumericValueFromBitArray = MenuHostHelper.extractNumericValueFromBitArray((i4 * 10) + i, 10, (BitArray) ((MenuHostHelper) this.mMenuItems).mOnInvalidateMenuCallback);
            if (extractNumericValueFromBitArray / 100 == 0) {
                sb.append('0');
            }
            if (extractNumericValueFromBitArray / 10 == 0) {
                sb.append('0');
            }
            sb.append(extractNumericValueFromBitArray);
        }
        int i5 = 0;
        for (int i6 = 0; i6 < 13; i6++) {
            int charAt = sb.charAt(i6 + i2) - '0';
            if ((i6 & 1) == 0) {
                charAt *= 3;
            }
            i5 += charAt;
        }
        int i7 = 10 - (i5 % 10);
        if (i7 != 10) {
            i3 = i7;
        }
        sb.append(i3);
    }
}
