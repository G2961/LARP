package com.portal.wg.lite.crypto;

import com.portal.wg.lite.crypto.Key;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class KeyFormatException extends Exception {
    public final Key.Format format;
    public final Type type;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class Type {
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type CONTENTS;
        public static final Type LENGTH;

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, com.portal.wg.lite.crypto.KeyFormatException$Type] */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, com.portal.wg.lite.crypto.KeyFormatException$Type] */
        static {
            ?? r0 = new Enum("CONTENTS", 0);
            CONTENTS = r0;
            ?? r1 = new Enum("LENGTH", 1);
            LENGTH = r1;
            $VALUES = new Type[]{r0, r1};
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public KeyFormatException(Key.Format format, Type type) {
        this.format = format;
        this.type = type;
    }
}
