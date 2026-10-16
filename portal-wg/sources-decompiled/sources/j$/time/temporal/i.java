package j$.time.temporal;

import j$.time.Duration;

/* loaded from: classes2.dex */
public enum i implements r {
    WEEK_BASED_YEARS("WeekBasedYears"),
    QUARTER_YEARS("QuarterYears");

    public final String a;

    static {
        Duration.s(31556952L, 0);
        Duration.s(7889238L, 0);
    }

    i(String str) {
        this.a = str;
    }

    @Override // j$.time.temporal.r
    public final Temporal A(Temporal temporal, long j) {
        int i = c.a[ordinal()];
        if (i == 1) {
            return temporal.i(Math.addExact(temporal.e(r0), j), j.c);
        }
        if (i == 2) {
            return temporal.l(j / 4, b.YEARS).l((j % 4) * 3, b.MONTHS);
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // j$.time.temporal.r
    public final long s(Temporal temporal, Temporal temporal2) {
        if (temporal.getClass() != temporal2.getClass()) {
            return temporal.n(temporal2, this);
        }
        int i = c.a[ordinal()];
        if (i == 1) {
            h hVar = j.c;
            return Math.subtractExact(temporal2.g(hVar), temporal.g(hVar));
        }
        if (i == 2) {
            return temporal.n(temporal2, b.MONTHS) / 3;
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }
}
