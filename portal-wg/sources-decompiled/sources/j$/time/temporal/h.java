package j$.time.temporal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public abstract class h implements p {
    public static final h DAY_OF_QUARTER;
    public static final h QUARTER_OF_YEAR;
    public static final h WEEK_BASED_YEAR;
    public static final h WEEK_OF_WEEK_BASED_YEAR;
    public static final int[] a;
    public static final /* synthetic */ h[] b;

    @Override // j$.time.temporal.p
    public final boolean isDateBased() {
        return true;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) b.clone();
    }

    static {
        h hVar = new h() { // from class: j$.time.temporal.d
            @Override // j$.time.temporal.p
            public final t F() {
                return t.f(90L, 92L);
            }

            @Override // j$.time.temporal.p
            public final boolean s(m mVar) {
                if (!mVar.f(a.DAY_OF_YEAR) || !mVar.f(a.MONTH_OF_YEAR) || !mVar.f(a.YEAR)) {
                    return false;
                }
                h hVar2 = j.a;
                return j$.time.chrono.m.r(mVar).equals(j$.time.chrono.t.c);
            }

            @Override // j$.time.temporal.p
            public final t A(m mVar) {
                if (!s(mVar)) {
                    throw new RuntimeException("Unsupported field: DayOfQuarter");
                }
                long g = mVar.g(h.QUARTER_OF_YEAR);
                if (g == 1) {
                    long g2 = mVar.g(a.YEAR);
                    j$.time.chrono.t.c.getClass();
                    return j$.time.chrono.t.A(g2) ? t.e(1L, 91L) : t.e(1L, 90L);
                }
                if (g == 2) {
                    return t.e(1L, 91L);
                }
                if (g == 3 || g == 4) {
                    return t.e(1L, 92L);
                }
                return F();
            }

            @Override // j$.time.temporal.p
            public final long M(m mVar) {
                if (!s(mVar)) {
                    throw new RuntimeException("Unsupported field: DayOfQuarter");
                }
                int e = mVar.e(a.DAY_OF_YEAR);
                int e2 = mVar.e(a.MONTH_OF_YEAR);
                long g = mVar.g(a.YEAR);
                int i = (e2 - 1) / 3;
                j$.time.chrono.t.c.getClass();
                return e - h.a[i + (j$.time.chrono.t.A(g) ? 4 : 0)];
            }

            @Override // j$.time.temporal.p
            public final Temporal P(Temporal temporal, long j) {
                long M = M(temporal);
                F().b(j, this);
                a aVar = a.DAY_OF_YEAR;
                return temporal.i((j - M) + temporal.g(aVar), aVar);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }
        };
        DAY_OF_QUARTER = hVar;
        h hVar2 = new h() { // from class: j$.time.temporal.e
            @Override // j$.time.temporal.p
            public final t F() {
                return t.e(1L, 4L);
            }

            @Override // j$.time.temporal.p
            public final boolean s(m mVar) {
                if (!mVar.f(a.MONTH_OF_YEAR)) {
                    return false;
                }
                h hVar3 = j.a;
                return j$.time.chrono.m.r(mVar).equals(j$.time.chrono.t.c);
            }

            @Override // j$.time.temporal.p
            public final long M(m mVar) {
                if (!s(mVar)) {
                    throw new RuntimeException("Unsupported field: QuarterOfYear");
                }
                return (mVar.g(a.MONTH_OF_YEAR) + 2) / 3;
            }

            @Override // j$.time.temporal.p
            public final t A(m mVar) {
                if (!s(mVar)) {
                    throw new RuntimeException("Unsupported field: QuarterOfYear");
                }
                return F();
            }

            @Override // j$.time.temporal.p
            public final Temporal P(Temporal temporal, long j) {
                long M = M(temporal);
                F().b(j, this);
                a aVar = a.MONTH_OF_YEAR;
                return temporal.i(((j - M) * 3) + temporal.g(aVar), aVar);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }
        };
        QUARTER_OF_YEAR = hVar2;
        h hVar3 = new h() { // from class: j$.time.temporal.f
            @Override // j$.time.temporal.p
            public final t F() {
                return t.f(52L, 53L);
            }

            @Override // j$.time.temporal.p
            public final boolean s(m mVar) {
                if (!mVar.f(a.EPOCH_DAY)) {
                    return false;
                }
                h hVar4 = j.a;
                return j$.time.chrono.m.r(mVar).equals(j$.time.chrono.t.c);
            }

            @Override // j$.time.temporal.p
            public final t A(m mVar) {
                if (!s(mVar)) {
                    throw new RuntimeException("Unsupported field: WeekOfWeekBasedYear");
                }
                return t.e(1L, h.T(h.S(j$.time.h.F(mVar))));
            }

            @Override // j$.time.temporal.p
            public final long M(m mVar) {
                if (!s(mVar)) {
                    throw new RuntimeException("Unsupported field: WeekOfWeekBasedYear");
                }
                return h.R(j$.time.h.F(mVar));
            }

            @Override // j$.time.temporal.p
            public final Temporal P(Temporal temporal, long j) {
                F().b(j, this);
                return temporal.l(Math.subtractExact(j, M(temporal)), b.WEEKS);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = hVar3;
        h hVar4 = new h() { // from class: j$.time.temporal.g
            @Override // j$.time.temporal.p
            public final t F() {
                return a.YEAR.b;
            }

            @Override // j$.time.temporal.p
            public final boolean s(m mVar) {
                if (!mVar.f(a.EPOCH_DAY)) {
                    return false;
                }
                h hVar5 = j.a;
                return j$.time.chrono.m.r(mVar).equals(j$.time.chrono.t.c);
            }

            @Override // j$.time.temporal.p
            public final long M(m mVar) {
                if (!s(mVar)) {
                    throw new RuntimeException("Unsupported field: WeekBasedYear");
                }
                return h.S(j$.time.h.F(mVar));
            }

            @Override // j$.time.temporal.p
            public final t A(m mVar) {
                if (!s(mVar)) {
                    throw new RuntimeException("Unsupported field: WeekBasedYear");
                }
                return F();
            }

            @Override // j$.time.temporal.p
            public final Temporal P(Temporal temporal, long j) {
                if (!s(temporal)) {
                    throw new RuntimeException("Unsupported field: WeekBasedYear");
                }
                int a2 = a.YEAR.b.a(j, h.WEEK_BASED_YEAR);
                j$.time.h F = j$.time.h.F(temporal);
                int e = F.e(a.DAY_OF_WEEK);
                int R = h.R(F);
                if (R == 53 && h.T(a2) == 52) {
                    R = 52;
                }
                return temporal.j(j$.time.h.X(a2, 1, 4).a0(((R - 1) * 7) + (e - r6.e(r0))));
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }
        };
        WEEK_BASED_YEAR = hVar4;
        b = new h[]{hVar, hVar2, hVar3, hVar4};
        a = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    public static int T(int i) {
        j$.time.h X = j$.time.h.X(i, 1, 1);
        if (X.P() != j$.time.e.THURSDAY) {
            return (X.P() == j$.time.e.WEDNESDAY && X.U()) ? 53 : 52;
        }
        return 53;
    }

    public static int R(j$.time.h hVar) {
        int ordinal = hVar.P().ordinal();
        int R = hVar.R() - 1;
        int i = (3 - ordinal) + R;
        int i2 = i - ((i / 7) * 7);
        int i3 = i2 - 3;
        if (i3 < -3) {
            i3 = i2 + 4;
        }
        if (R < i3) {
            return (int) t.e(1L, T(S(hVar.g0(180).c0(-1L)))).d;
        }
        int i4 = ((R - i3) / 7) + 1;
        if (i4 != 53 || i3 == -3 || (i3 == -2 && hVar.U())) {
            return i4;
        }
        return 1;
    }

    public static int S(j$.time.h hVar) {
        int i = hVar.a;
        int R = hVar.R();
        if (R <= 3) {
            return R - hVar.P().ordinal() < -2 ? i - 1 : i;
        }
        if (R >= 363) {
            return ((R - 363) - (hVar.U() ? 1 : 0)) - hVar.P().ordinal() >= 0 ? i + 1 : i;
        }
        return i;
    }
}
