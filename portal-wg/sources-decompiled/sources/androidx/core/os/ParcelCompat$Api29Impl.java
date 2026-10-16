package androidx.core.os;

import android.os.Parcel;
import java.util.List;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class ParcelCompat$Api29Impl {
    public static List readParcelableList(Parcel parcel, List list, ClassLoader classLoader) {
        return parcel.readParcelableList(list, classLoader);
    }
}
