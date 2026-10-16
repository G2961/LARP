package j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class w {
    public static final w FULL;
    public static final w FULL_STANDALONE;
    public static final w NARROW;
    public static final w NARROW_STANDALONE;
    public static final w SHORT;
    public static final w SHORT_STANDALONE;
    public static final /* synthetic */ w[] a;

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) a.clone();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.time.format.w, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [j$.time.format.w, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [j$.time.format.w, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [j$.time.format.w, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [j$.time.format.w, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v2, types: [j$.time.format.w, java.lang.Enum] */
    static {
        ?? r0 = new Enum("FULL", 0);
        FULL = r0;
        ?? r1 = new Enum("FULL_STANDALONE", 1);
        FULL_STANDALONE = r1;
        ?? r2 = new Enum("SHORT", 2);
        SHORT = r2;
        ?? r3 = new Enum("SHORT_STANDALONE", 3);
        SHORT_STANDALONE = r3;
        ?? r4 = new Enum("NARROW", 4);
        NARROW = r4;
        ?? r5 = new Enum("NARROW_STANDALONE", 5);
        NARROW_STANDALONE = r5;
        a = new w[]{r0, r1, r2, r3, r4, r5};
    }
}
