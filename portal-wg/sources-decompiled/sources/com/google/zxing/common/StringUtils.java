package com.google.zxing.common;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class StringUtils {
    public static final boolean ASSUME_SHIFT_JIS;
    public static final String PLATFORM_DEFAULT_ENCODING;

    static {
        boolean z;
        String name = Charset.defaultCharset().name();
        PLATFORM_DEFAULT_ENCODING = name;
        if (!"SJIS".equalsIgnoreCase(name) && !"EUC_JP".equalsIgnoreCase(name)) {
            z = false;
        } else {
            z = true;
        }
        ASSUME_SHIFT_JIS = z;
    }
}
