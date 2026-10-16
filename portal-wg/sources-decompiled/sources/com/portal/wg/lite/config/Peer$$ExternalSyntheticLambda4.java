package com.portal.wg.lite.config;

import androidx.datastore.preferences.PreferencesProto$Value;
import com.portal.wg.lite.crypto.Key;
import java.net.InetAddress;
import java.util.function.Function;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class Peer$$ExternalSyntheticLambda4 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Peer$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ((InetEndpoint) obj).getResolved();
            case 1:
                return ((InetAddress) obj).getHostAddress();
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return obj.toString();
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return ((Integer) obj).toString();
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return ((Integer) obj).toString();
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return ((Integer) obj).toString();
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((Integer) obj).toString();
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((Integer) obj).toString();
            case 8:
                return ((Integer) obj).toString();
            case 9:
                return ((Integer) obj).toString();
            case 10:
                return ((Integer) obj).toString();
            case 11:
                return ((Integer) obj).toString();
            case 12:
                return ((InetEndpoint) obj).toString();
            case 13:
                return ((Integer) obj).toString();
            default:
                return ((Key) obj).toBase64();
        }
    }
}
