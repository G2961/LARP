package j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class v {
    public static final v ALWAYS;
    public static final v EXCEEDS_PAD;
    public static final v NEVER;
    public static final v NORMAL;
    public static final v NOT_NEGATIVE;
    public static final /* synthetic */ v[] a;

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) a.clone();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.time.format.v, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [j$.time.format.v, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [j$.time.format.v, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [j$.time.format.v, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [j$.time.format.v, java.lang.Enum] */
    static {
        ?? r0 = new Enum("NORMAL", 0);
        NORMAL = r0;
        ?? r1 = new Enum("ALWAYS", 1);
        ALWAYS = r1;
        ?? r2 = new Enum("NEVER", 2);
        NEVER = r2;
        ?? r3 = new Enum("NOT_NEGATIVE", 3);
        NOT_NEGATIVE = r3;
        ?? r4 = new Enum("EXCEEDS_PAD", 4);
        EXCEEDS_PAD = r4;
        a = new v[]{r0, r1, r2, r3, r4};
    }
}
