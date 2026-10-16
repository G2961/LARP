package com.portal.wg.lite.config;

import android.content.Context;
import android.widget.Toast;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.preference.PreferenceGroup;
import com.portal.wg.lite.R;
import com.portal.wg.lite.crypto.Key;
import com.portal.wg.lite.preference.QuickTilePreference;
import java.util.function.Consumer;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class Peer$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Comparable f$0;

    public /* synthetic */ Peer$$ExternalSyntheticLambda1(Comparable comparable, int i) {
        this.$r8$classId = i;
        this.f$0 = comparable;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                StringBuilder sb = (StringBuilder) this.f$0;
                sb.append("Endpoint = ");
                sb.append((InetEndpoint) obj);
                sb.append('\n');
                return;
            case 1:
                StringBuilder sb2 = (StringBuilder) this.f$0;
                sb2.append("h3=");
                sb2.append((String) obj);
                sb2.append('\n');
                return;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                StringBuilder sb3 = (StringBuilder) this.f$0;
                sb3.append("h4=");
                sb3.append((String) obj);
                sb3.append('\n');
                return;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                StringBuilder sb4 = (StringBuilder) this.f$0;
                sb4.append("i1=");
                sb4.append((String) obj);
                sb4.append('\n');
                return;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                StringBuilder sb5 = (StringBuilder) this.f$0;
                sb5.append("i2=");
                sb5.append((String) obj);
                sb5.append('\n');
                return;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                StringBuilder sb6 = (StringBuilder) this.f$0;
                sb6.append("i3=");
                sb6.append((String) obj);
                sb6.append('\n');
                return;
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                StringBuilder sb7 = (StringBuilder) this.f$0;
                sb7.append("i4=");
                sb7.append((String) obj);
                sb7.append('\n');
                return;
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                StringBuilder sb8 = (StringBuilder) this.f$0;
                sb8.append("PersistentKeepalive = ");
                sb8.append((Integer) obj);
                sb8.append('\n');
                return;
            case 8:
                StringBuilder sb9 = (StringBuilder) this.f$0;
                sb9.append("PreSharedKey = ");
                sb9.append(((Key) obj).toBase64());
                sb9.append('\n');
                return;
            case 9:
                StringBuilder sb10 = (StringBuilder) this.f$0;
                sb10.append("endpoint=");
                sb10.append((InetEndpoint) obj);
                sb10.append('\n');
                return;
            case 10:
                StringBuilder sb11 = (StringBuilder) this.f$0;
                sb11.append("persistent_keepalive_interval=");
                sb11.append((Integer) obj);
                sb11.append('\n');
                return;
            case 11:
                StringBuilder sb12 = (StringBuilder) this.f$0;
                sb12.append("preshared_key=");
                sb12.append(((Key) obj).toHex());
                sb12.append('\n');
                return;
            case 12:
                StringBuilder sb13 = (StringBuilder) this.f$0;
                sb13.append(" @");
                sb13.append((InetEndpoint) obj);
                return;
            default:
                QuickTilePreference quickTilePreference = (QuickTilePreference) this.f$0;
                Integer num = (Integer) obj;
                if ((num == null || num.intValue() != 1) && (num == null || num.intValue() != 2)) {
                    if ((num != null && num.intValue() == 1000) || ((num != null && num.intValue() == 1001) || ((num != null && num.intValue() == 1002) || ((num != null && num.intValue() == 1003) || ((num != null && num.intValue() == 1004) || (num != null && num.intValue() == 1005)))))) {
                        Context context = quickTilePreference.mContext;
                        Toast.makeText(context, context.getString(R.string.quick_settings_tile_add_failure, num), 0).show();
                        return;
                    }
                    return;
                }
                PreferenceGroup preferenceGroup = quickTilePreference.mParentGroup;
                if (preferenceGroup != null) {
                    preferenceGroup.removePreference(quickTilePreference);
                    return;
                }
                return;
        }
    }
}
