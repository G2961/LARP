package com.portal.wg.lite;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class GoBackend {
    public static native String awgGetConfig(int i);

    public static native int awgGetSocketV4(int i);

    public static native int awgGetSocketV6(int i);

    public static native void awgTurnOff(int i);

    public static native int awgTurnOn(String str, int i, String str2);

    public static native String awgVersion();
}
