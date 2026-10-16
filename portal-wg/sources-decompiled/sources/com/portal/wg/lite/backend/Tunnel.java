package com.portal.wg.lite.backend;

import java.util.regex.Pattern;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public interface Tunnel {
    public static final Pattern NAME_PATTERN = Pattern.compile("[a-zA-Z0-9_=+.-]{1,15}");

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class State {
        public static final /* synthetic */ State[] $VALUES;
        public static final State DOWN;
        public static final State TOGGLE;
        public static final State UP;

        /* JADX WARN: Type inference failed for: r0v0, types: [com.portal.wg.lite.backend.Tunnel$State, java.lang.Enum] */
        /* JADX WARN: Type inference failed for: r1v1, types: [com.portal.wg.lite.backend.Tunnel$State, java.lang.Enum] */
        /* JADX WARN: Type inference failed for: r2v2, types: [com.portal.wg.lite.backend.Tunnel$State, java.lang.Enum] */
        static {
            ?? r0 = new Enum("DOWN", 0);
            DOWN = r0;
            ?? r1 = new Enum("TOGGLE", 1);
            TOGGLE = r1;
            ?? r2 = new Enum("UP", 2);
            UP = r2;
            $VALUES = new State[]{r0, r1, r2};
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }
}
