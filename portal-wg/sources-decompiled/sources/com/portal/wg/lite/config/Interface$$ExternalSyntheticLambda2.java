package com.portal.wg.lite.config;

import androidx.datastore.preferences.PreferencesProto$Value;
import java.util.function.Consumer;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class Interface$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ StringBuilder f$0;

    public /* synthetic */ Interface$$ExternalSyntheticLambda2(StringBuilder sb, int i) {
        this.$r8$classId = i;
        this.f$0 = sb;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                StringBuilder sb = this.f$0;
                sb.append(" @");
                sb.append((Integer) obj);
                return;
            case 1:
                StringBuilder sb2 = this.f$0;
                sb2.append("i5=");
                sb2.append((String) obj);
                sb2.append('\n');
                return;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                StringBuilder sb3 = this.f$0;
                sb3.append("jc=");
                sb3.append((Integer) obj);
                sb3.append('\n');
                return;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                StringBuilder sb4 = this.f$0;
                sb4.append("jmin=");
                sb4.append((Integer) obj);
                sb4.append('\n');
                return;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                StringBuilder sb5 = this.f$0;
                sb5.append("jmax=");
                sb5.append((Integer) obj);
                sb5.append('\n');
                return;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                StringBuilder sb6 = this.f$0;
                sb6.append("s1=");
                sb6.append((Integer) obj);
                sb6.append('\n');
                return;
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                StringBuilder sb7 = this.f$0;
                sb7.append("s2=");
                sb7.append((Integer) obj);
                sb7.append('\n');
                return;
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                StringBuilder sb8 = this.f$0;
                sb8.append("s3=");
                sb8.append((Integer) obj);
                sb8.append('\n');
                return;
            case 8:
                StringBuilder sb9 = this.f$0;
                sb9.append("s4=");
                sb9.append((Integer) obj);
                sb9.append('\n');
                return;
            case 9:
                StringBuilder sb10 = this.f$0;
                sb10.append("h1=");
                sb10.append((String) obj);
                sb10.append('\n');
                return;
            case 10:
                StringBuilder sb11 = this.f$0;
                sb11.append("h2=");
                sb11.append((String) obj);
                sb11.append('\n');
                return;
            case 11:
                StringBuilder sb12 = this.f$0;
                sb12.append("H1 = ");
                sb12.append((String) obj);
                sb12.append('\n');
                return;
            case 12:
                StringBuilder sb13 = this.f$0;
                sb13.append("H2 = ");
                sb13.append((String) obj);
                sb13.append('\n');
                return;
            case 13:
                StringBuilder sb14 = this.f$0;
                sb14.append("H3 = ");
                sb14.append((String) obj);
                sb14.append('\n');
                return;
            case 14:
                StringBuilder sb15 = this.f$0;
                sb15.append("H4 = ");
                sb15.append((String) obj);
                sb15.append('\n');
                return;
            case 15:
                StringBuilder sb16 = this.f$0;
                sb16.append("I1 = ");
                sb16.append((String) obj);
                sb16.append('\n');
                return;
            case 16:
                StringBuilder sb17 = this.f$0;
                sb17.append("I2 = ");
                sb17.append((String) obj);
                sb17.append('\n');
                return;
            case 17:
                StringBuilder sb18 = this.f$0;
                sb18.append("I3 = ");
                sb18.append((String) obj);
                sb18.append('\n');
                return;
            case 18:
                StringBuilder sb19 = this.f$0;
                sb19.append("I4 = ");
                sb19.append((String) obj);
                sb19.append('\n');
                return;
            case 19:
                StringBuilder sb20 = this.f$0;
                sb20.append("I5 = ");
                sb20.append((String) obj);
                sb20.append('\n');
                return;
            case 20:
                StringBuilder sb21 = this.f$0;
                sb21.append("ListenPort = ");
                sb21.append((Integer) obj);
                sb21.append('\n');
                return;
            case 21:
                StringBuilder sb22 = this.f$0;
                sb22.append("MTU = ");
                sb22.append((Integer) obj);
                sb22.append('\n');
                return;
            case 22:
                StringBuilder sb23 = this.f$0;
                sb23.append("Jc = ");
                sb23.append((Integer) obj);
                sb23.append('\n');
                return;
            case 23:
                StringBuilder sb24 = this.f$0;
                sb24.append("Jmin = ");
                sb24.append((Integer) obj);
                sb24.append('\n');
                return;
            case 24:
                StringBuilder sb25 = this.f$0;
                sb25.append("Jmax = ");
                sb25.append((Integer) obj);
                sb25.append('\n');
                return;
            case 25:
                StringBuilder sb26 = this.f$0;
                sb26.append("S1 = ");
                sb26.append((Integer) obj);
                sb26.append('\n');
                return;
            case 26:
                StringBuilder sb27 = this.f$0;
                sb27.append("S2 = ");
                sb27.append((Integer) obj);
                sb27.append('\n');
                return;
            case 27:
                StringBuilder sb28 = this.f$0;
                sb28.append("S3 = ");
                sb28.append((Integer) obj);
                sb28.append('\n');
                return;
            case 28:
                StringBuilder sb29 = this.f$0;
                sb29.append("S4 = ");
                sb29.append((Integer) obj);
                sb29.append('\n');
                return;
            default:
                StringBuilder sb30 = this.f$0;
                sb30.append("listen_port=");
                sb30.append((Integer) obj);
                sb30.append('\n');
                return;
        }
    }
}
