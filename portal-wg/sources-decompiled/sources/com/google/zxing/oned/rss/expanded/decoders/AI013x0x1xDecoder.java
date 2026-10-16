package com.google.zxing.oned.rss.expanded.decoders;

import androidx.core.view.MenuHostHelper;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class AI013x0x1xDecoder extends AI01weightDecoder {
    public final String dateCode;
    public final String firstAIdigits;

    public AI013x0x1xDecoder(BitArray bitArray, String str, String str2) {
        super(bitArray);
        this.dateCode = str2;
        this.firstAIdigits = str;
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.AI01weightDecoder
    public final void addWeightCode(StringBuilder sb, int i) {
        sb.append('(');
        sb.append(this.firstAIdigits);
        sb.append(i / 100000);
        sb.append(')');
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.AI01weightDecoder
    public final int checkWeight(int i) {
        return i % 100000;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuWrapper
    public final String parseInformation() {
        if (((BitArray) this.mContext).size == 84) {
            StringBuilder sb = new StringBuilder();
            encodeCompressedGtin(sb, 8);
            encodeCompressedWeight(sb, 48, 20);
            int extractNumericValueFromBitArray = MenuHostHelper.extractNumericValueFromBitArray(68, 16, (BitArray) ((MenuHostHelper) this.mMenuItems).mOnInvalidateMenuCallback);
            if (extractNumericValueFromBitArray != 38400) {
                sb.append('(');
                sb.append(this.dateCode);
                sb.append(')');
                int i = extractNumericValueFromBitArray % 32;
                int i2 = extractNumericValueFromBitArray / 32;
                int i3 = (i2 % 12) + 1;
                int i4 = i2 / 12;
                if (i4 / 10 == 0) {
                    sb.append('0');
                }
                sb.append(i4);
                if (i3 / 10 == 0) {
                    sb.append('0');
                }
                sb.append(i3);
                if (i / 10 == 0) {
                    sb.append('0');
                }
                sb.append(i);
            }
            return sb.toString();
        }
        throw NotFoundException.INSTANCE;
    }
}
