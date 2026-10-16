package com.google.zxing.oned.rss.expanded.decoders;

import androidx.core.view.MenuHostHelper;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class AI01392xDecoder extends AI01decoder {
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AI01392xDecoder(BitArray bitArray, int i) {
        super(bitArray);
        this.$r8$classId = i;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuWrapper
    public final String parseInformation() {
        switch (this.$r8$classId) {
            case 0:
                MenuHostHelper menuHostHelper = (MenuHostHelper) this.mMenuItems;
                if (((BitArray) this.mContext).size >= 48) {
                    StringBuilder sb = new StringBuilder();
                    encodeCompressedGtin(sb, 8);
                    int extractNumericValueFromBitArray = MenuHostHelper.extractNumericValueFromBitArray(48, 2, (BitArray) menuHostHelper.mOnInvalidateMenuCallback);
                    sb.append("(392");
                    sb.append(extractNumericValueFromBitArray);
                    sb.append(')');
                    sb.append(menuHostHelper.decodeGeneralPurposeField(null, 50).newString);
                    return sb.toString();
                }
                throw NotFoundException.INSTANCE;
            case 1:
                MenuHostHelper menuHostHelper2 = (MenuHostHelper) this.mMenuItems;
                if (((BitArray) this.mContext).size >= 48) {
                    StringBuilder sb2 = new StringBuilder();
                    encodeCompressedGtin(sb2, 8);
                    int extractNumericValueFromBitArray2 = MenuHostHelper.extractNumericValueFromBitArray(48, 2, (BitArray) menuHostHelper2.mOnInvalidateMenuCallback);
                    sb2.append("(393");
                    sb2.append(extractNumericValueFromBitArray2);
                    sb2.append(')');
                    int extractNumericValueFromBitArray3 = MenuHostHelper.extractNumericValueFromBitArray(50, 10, (BitArray) menuHostHelper2.mOnInvalidateMenuCallback);
                    if (extractNumericValueFromBitArray3 / 100 == 0) {
                        sb2.append('0');
                    }
                    if (extractNumericValueFromBitArray3 / 10 == 0) {
                        sb2.append('0');
                    }
                    sb2.append(extractNumericValueFromBitArray3);
                    sb2.append(menuHostHelper2.decodeGeneralPurposeField(null, 60).newString);
                    return sb2.toString();
                }
                throw NotFoundException.INSTANCE;
            default:
                StringBuilder sb3 = new StringBuilder();
                sb3.append("(01)");
                int length = sb3.length();
                MenuHostHelper menuHostHelper3 = (MenuHostHelper) this.mMenuItems;
                sb3.append(MenuHostHelper.extractNumericValueFromBitArray(4, 4, (BitArray) menuHostHelper3.mOnInvalidateMenuCallback));
                encodeCompressedGtinWithoutAI(sb3, 8, length);
                return menuHostHelper3.decodeAllCodes(sb3, 48);
        }
    }
}
