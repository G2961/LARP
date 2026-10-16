package com.portal.wg.lite.config;

import com.portal.wg.lite.crypto.KeyFormatException;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class BadConfigException extends Exception {
    public final int location;
    public final Reason reason;
    public final int section;
    public final CharSequence text;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class Reason {
        public static final /* synthetic */ Reason[] $VALUES;
        public static final Reason INVALID_KEY;
        public static final Reason INVALID_NUMBER;
        public static final Reason INVALID_VALUE;
        public static final Reason MISSING_ATTRIBUTE;
        public static final Reason MISSING_SECTION;
        public static final Reason SYNTAX_ERROR;
        public static final Reason UNKNOWN_ATTRIBUTE;
        public static final Reason UNKNOWN_SECTION;

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, com.portal.wg.lite.config.BadConfigException$Reason] */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, com.portal.wg.lite.config.BadConfigException$Reason] */
        /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, com.portal.wg.lite.config.BadConfigException$Reason] */
        /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, com.portal.wg.lite.config.BadConfigException$Reason] */
        /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, com.portal.wg.lite.config.BadConfigException$Reason] */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, com.portal.wg.lite.config.BadConfigException$Reason] */
        /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, com.portal.wg.lite.config.BadConfigException$Reason] */
        /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, com.portal.wg.lite.config.BadConfigException$Reason] */
        static {
            ?? r0 = new Enum("INVALID_KEY", 0);
            INVALID_KEY = r0;
            ?? r1 = new Enum("INVALID_NUMBER", 1);
            INVALID_NUMBER = r1;
            ?? r2 = new Enum("INVALID_VALUE", 2);
            INVALID_VALUE = r2;
            ?? r3 = new Enum("MISSING_ATTRIBUTE", 3);
            MISSING_ATTRIBUTE = r3;
            ?? r4 = new Enum("MISSING_SECTION", 4);
            MISSING_SECTION = r4;
            ?? r5 = new Enum("SYNTAX_ERROR", 5);
            SYNTAX_ERROR = r5;
            ?? r6 = new Enum("UNKNOWN_ATTRIBUTE", 6);
            UNKNOWN_ATTRIBUTE = r6;
            ?? r7 = new Enum("UNKNOWN_SECTION", 7);
            UNKNOWN_SECTION = r7;
            $VALUES = new Reason[]{r0, r1, r2, r3, r4, r5, r6, r7};
        }

        public static Reason valueOf(String str) {
            return (Reason) Enum.valueOf(Reason.class, str);
        }

        public static Reason[] values() {
            return (Reason[]) $VALUES.clone();
        }
    }

    public BadConfigException(int i, int i2, Reason reason, CharSequence charSequence, Exception exc) {
        super(exc);
        this.section = i;
        this.location = i2;
        this.reason = reason;
        this.text = charSequence;
    }

    public BadConfigException(int i, int i2, KeyFormatException keyFormatException) {
        this(i, i2, Reason.INVALID_KEY, null, keyFormatException);
    }

    public BadConfigException(int i, int i2, String str, NumberFormatException numberFormatException) {
        this(i, i2, Reason.INVALID_NUMBER, str, numberFormatException);
    }
}
