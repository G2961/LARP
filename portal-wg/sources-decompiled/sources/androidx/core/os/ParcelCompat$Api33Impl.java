package androidx.core.os;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class ParcelCompat$Api33Impl {
    public static Object[] readArray(Parcel parcel, ClassLoader classLoader, Class cls) {
        return parcel.readArray(classLoader, cls);
    }

    public static ArrayList readArrayList(Parcel parcel, ClassLoader classLoader, Class cls) {
        return parcel.readArrayList(classLoader, cls);
    }

    public static HashMap readHashMap(Parcel parcel, ClassLoader classLoader, Class cls, Class cls2) {
        return parcel.readHashMap(classLoader, cls, cls2);
    }

    public static void readList(Parcel parcel, List list, ClassLoader classLoader, Class cls) {
        parcel.readList(list, classLoader, cls);
    }

    public static void readMap(Parcel parcel, Map map, ClassLoader classLoader, Class cls, Class cls2) {
        parcel.readMap(map, classLoader, cls, cls2);
    }

    public static Parcelable readParcelable(Parcel parcel, ClassLoader classLoader, Class cls) {
        return (Parcelable) parcel.readParcelable(classLoader, cls);
    }

    public static Object[] readParcelableArray(Parcel parcel, ClassLoader classLoader, Class cls) {
        return parcel.readParcelableArray(classLoader, cls);
    }

    public static Parcelable.Creator readParcelableCreator(Parcel parcel, ClassLoader classLoader, Class cls) {
        return parcel.readParcelableCreator(classLoader, cls);
    }

    public static List readParcelableList(Parcel parcel, List list, ClassLoader classLoader, Class cls) {
        return parcel.readParcelableList(list, classLoader, cls);
    }

    public static Serializable readSerializable(Parcel parcel, ClassLoader classLoader, Class cls) {
        return (Serializable) parcel.readSerializable(classLoader, cls);
    }

    public static SparseArray readSparseArray(Parcel parcel, ClassLoader classLoader, Class cls) {
        return parcel.readSparseArray(classLoader, cls);
    }
}
