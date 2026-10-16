package j$.time.temporal;

import j$.time.Duration;

/* loaded from: classes2.dex */
public enum b implements r {
    NANOS("Nanos"),
    MICROS("Micros"),
    MILLIS("Millis"),
    SECONDS("Seconds"),
    MINUTES("Minutes"),
    HOURS("Hours"),
    HALF_DAYS("HalfDays"),
    DAYS("Days"),
    WEEKS("Weeks"),
    MONTHS("Months"),
    YEARS("Years"),
    DECADES("Decades"),
    CENTURIES("Centuries"),
    MILLENNIA("Millennia"),
    ERAS("Eras"),
    FOREVER("Forever");

    public final String a;

    static {
        Duration.A(1L);
        Duration.A(1000L);
        Duration.A(1000000L);
        Duration.s(1L, 0);
        Duration.s(60L, 0);
        Duration.s(3600L, 0);
        Duration.s(43200L, 0);
        Duration.s(86400L, 0);
        Duration.s(604800L, 0);
        Duration.s(2629746L, 0);
        Duration.s(31556952L, 0);
        Duration.s(315569520L, 0);
        Duration.s(3155695200L, 0);
        Duration.s(31556952000L, 0);
        Duration.s(31556952000000000L, 0);
        Duration.F(Long.MAX_VALUE, 999999999L);
    }

    b(String str) {
        this.a = str;
    }

    @Override // j$.time.temporal.r
    public final Temporal A(Temporal temporal, long j) {
        return temporal.l(j, this);
    }

    @Override // j$.time.temporal.r
    public final long s(Temporal temporal, Temporal temporal2) {
        return temporal.n(temporal2, this);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }
}
