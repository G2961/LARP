package androidx.core.provider;

import android.util.Base64;
import com.portal.wg.lite.config.Attribute;
import com.portal.wg.lite.config.BadConfigException;
import com.portal.wg.lite.config.InetEndpoint;
import com.portal.wg.lite.config.InetNetwork;
import com.portal.wg.lite.config.ParseException;
import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class FontRequest {
    public final /* synthetic */ int $r8$classId;
    public Object mCertificates;
    public Object mIdentifier;
    public final Serializable mProviderAuthority;
    public Object mProviderPackage;
    public Object mQuery;

    public FontRequest(String str, String str2, String str3, List list) {
        this.$r8$classId = 0;
        str.getClass();
        this.mProviderAuthority = str;
        str2.getClass();
        this.mProviderPackage = str2;
        this.mQuery = str3;
        list.getClass();
        this.mCertificates = list;
        this.mIdentifier = str + "-" + str2 + "-" + str3;
    }

    public void parseAllowedIPs(String str) {
        try {
            for (String str2 : Attribute.LIST_SEPARATOR.split(str)) {
                ((LinkedHashSet) this.mProviderAuthority).add(InetNetwork.parse(str2));
            }
        } catch (ParseException e) {
            throw new BadConfigException(3, 3, BadConfigException.Reason.INVALID_VALUE, e.text, e);
        }
    }

    public void parseEndpoint(String str) {
        try {
            this.mProviderPackage = Optional.of(InetEndpoint.parse(str));
        } catch (ParseException e) {
            throw new BadConfigException(3, 5, BadConfigException.Reason.INVALID_VALUE, e.text, e);
        }
    }

    public void parsePersistentKeepalive(String str) {
        Optional of;
        try {
            int parseInt = Integer.parseInt(str);
            if (parseInt >= 0 && parseInt <= 65535) {
                if (parseInt == 0) {
                    of = Optional.empty();
                } else {
                    of = Optional.of(Integer.valueOf(parseInt));
                }
                this.mQuery = of;
                return;
            }
            throw new BadConfigException(3, 10, BadConfigException.Reason.INVALID_VALUE, String.valueOf(parseInt), null);
        } catch (NumberFormatException e) {
            throw new BadConfigException(3, 10, str, e);
        }
    }

    public String toString() {
        switch (this.$r8$classId) {
            case 0:
                List list = (List) this.mCertificates;
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.mProviderAuthority) + ", mProviderPackage: " + ((String) this.mProviderPackage) + ", mQuery: " + ((String) this.mQuery) + ", mCertificates:");
                for (int i = 0; i < list.size(); i++) {
                    sb.append(" [");
                    List list2 = (List) list.get(i);
                    for (int i2 = 0; i2 < list2.size(); i2++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list2.get(i2), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                }
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public FontRequest() {
        this.$r8$classId = 1;
        this.mProviderAuthority = new LinkedHashSet();
        this.mProviderPackage = Optional.empty();
        this.mQuery = Optional.empty();
        this.mIdentifier = Optional.empty();
    }
}
