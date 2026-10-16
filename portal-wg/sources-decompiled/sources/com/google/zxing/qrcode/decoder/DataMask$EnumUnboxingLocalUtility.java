package com.google.zxing.qrcode.decoder;

import androidx.datastore.preferences.PreferencesProto$Value;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract /* synthetic */ class DataMask$EnumUnboxingLocalUtility {
    public static final int[] FOR_BITS = {2, 1, 4, 3};

    public static boolean _dispatch_isMasked(int i, int i2, int i3) {
        switch (i) {
            case 1:
                if (((i2 + i3) & 1) == 0) {
                    return true;
                }
                return false;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                if ((i2 & 1) == 0) {
                    return true;
                }
                return false;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                if (i3 % 3 == 0) {
                    return true;
                }
                return false;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                if ((i2 + i3) % 3 == 0) {
                    return true;
                }
                return false;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                if ((((i3 / 3) + (i2 / 2)) & 1) == 0) {
                    return true;
                }
                return false;
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                if ((i2 * i3) % 6 == 0) {
                    return true;
                }
                return false;
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                if ((i2 * i3) % 6 < 3) {
                    return true;
                }
                return false;
            default:
                if (((((i2 * i3) % 3) + i2 + i3) & 1) == 0) {
                    return true;
                }
                return false;
        }
    }
}
