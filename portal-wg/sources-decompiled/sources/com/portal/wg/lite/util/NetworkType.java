package com.portal.wg.lite.util;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class NetworkType {
    public static final /* synthetic */ NetworkType[] $VALUES;
    public static final NetworkType CELLULAR;
    public static final NetworkType NONE;
    public static final NetworkType OTHER;
    public static final NetworkType WIFI;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, com.portal.wg.lite.util.NetworkType] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, com.portal.wg.lite.util.NetworkType] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, com.portal.wg.lite.util.NetworkType] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, com.portal.wg.lite.util.NetworkType] */
    static {
        ?? r0 = new Enum("NONE", 0);
        NONE = r0;
        ?? r1 = new Enum("WIFI", 1);
        WIFI = r1;
        ?? r2 = new Enum("CELLULAR", 2);
        CELLULAR = r2;
        ?? r3 = new Enum("OTHER", 3);
        OTHER = r3;
        $VALUES = new NetworkType[]{r0, r1, r2, r3};
    }

    public static NetworkType valueOf(String str) {
        return (NetworkType) Enum.valueOf(NetworkType.class, str);
    }

    public static NetworkType[] values() {
        return (NetworkType[]) $VALUES.clone();
    }
}
