package j$.time;

import androidx.datastore.preferences.PreferencesProto$Value;
import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Locale;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class z implements Temporal, j$.time.temporal.n, Comparable, Serializable {
    public static final /* synthetic */ int c = 0;
    private static final long serialVersionUID = 4183400860270640070L;
    public final int a;
    public final int b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        z zVar = (z) obj;
        int i = this.a - zVar.a;
        return i == 0 ? this.b - zVar.b : i;
    }

    static {
        j$.time.format.o oVar = new j$.time.format.o();
        oVar.h(j$.time.temporal.a.YEAR, 4, 10, j$.time.format.v.EXCEEDS_PAD);
        oVar.c('-');
        oVar.g(j$.time.temporal.a.MONTH_OF_YEAR, 2);
        oVar.l(Locale.getDefault(), j$.time.format.u.SMART, null);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, j$.time.temporal.r rVar) {
        z zVar;
        if (temporal instanceof z) {
            zVar = (z) temporal;
        } else {
            Objects.requireNonNull(temporal, "temporal");
            try {
                if (!j$.time.chrono.t.c.equals(j$.time.chrono.m.r(temporal))) {
                    temporal = h.F(temporal);
                }
                j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
                int e = temporal.e(aVar);
                j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
                int e2 = temporal.e(aVar2);
                aVar.R(e);
                aVar2.R(e2);
                zVar = new z(e, e2);
            } catch (c e3) {
                throw new RuntimeException("Unable to obtain YearMonth from TemporalAccessor: " + temporal + " of type " + temporal.getClass().getName(), e3);
            }
        }
        if (rVar instanceof j$.time.temporal.b) {
            long s = zVar.s() - s();
            switch (y.b[((j$.time.temporal.b) rVar).ordinal()]) {
                case 1:
                    return s;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    return s / 12;
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    return s / 120;
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    return s / 1200;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    return s / 12000;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    j$.time.temporal.a aVar3 = j$.time.temporal.a.ERA;
                    return zVar.g(aVar3) - g(aVar3);
                default:
                    throw new RuntimeException("Unsupported unit: " + rVar);
            }
        }
        return rVar.s(this, zVar);
    }

    public z(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final z P(int i, int i2) {
        return (this.a == i && this.b == i2) ? this : new z(i, i2);
    }

    @Override // j$.time.temporal.m
    public final boolean f(j$.time.temporal.p pVar) {
        return pVar instanceof j$.time.temporal.a ? pVar == j$.time.temporal.a.YEAR || pVar == j$.time.temporal.a.MONTH_OF_YEAR || pVar == j$.time.temporal.a.PROLEPTIC_MONTH || pVar == j$.time.temporal.a.YEAR_OF_ERA || pVar == j$.time.temporal.a.ERA : pVar != null && pVar.s(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.t k(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.YEAR_OF_ERA) {
            return j$.time.temporal.t.e(1L, this.a <= 0 ? 1000000000L : 999999999L);
        }
        return super.k(pVar);
    }

    @Override // j$.time.temporal.m
    public final int e(j$.time.temporal.p pVar) {
        return k(pVar).a(g(pVar), pVar);
    }

    @Override // j$.time.temporal.m
    public final long g(j$.time.temporal.p pVar) {
        int i;
        if (pVar instanceof j$.time.temporal.a) {
            int i2 = y.a[((j$.time.temporal.a) pVar).ordinal()];
            if (i2 == 1) {
                i = this.b;
            } else {
                if (i2 == 2) {
                    return s();
                }
                if (i2 == 3) {
                    int i3 = this.a;
                    if (i3 < 1) {
                        i3 = 1 - i3;
                    }
                    return i3;
                }
                if (i2 != 4) {
                    if (i2 == 5) {
                        return this.a < 1 ? 0 : 1;
                    }
                    throw new RuntimeException(d.a("Unsupported field: ", pVar));
                }
                i = this.a;
            }
            return i;
        }
        return pVar.M(this);
    }

    public final long s() {
        return ((this.a * 12) + this.b) - 1;
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal j(h hVar) {
        return (z) hVar.c(this);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final z i(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            aVar.R(j);
            int i = y.a[aVar.ordinal()];
            if (i == 1) {
                int i2 = (int) j;
                j$.time.temporal.a.MONTH_OF_YEAR.R(i2);
                return P(this.a, i2);
            }
            if (i == 2) {
                return F(j - s());
            }
            if (i == 3) {
                if (this.a < 1) {
                    j = 1 - j;
                }
                int i3 = (int) j;
                j$.time.temporal.a.YEAR.R(i3);
                return P(i3, this.b);
            }
            if (i == 4) {
                int i4 = (int) j;
                j$.time.temporal.a.YEAR.R(i4);
                return P(i4, this.b);
            }
            if (i != 5) {
                throw new RuntimeException(d.a("Unsupported field: ", pVar));
            }
            if (g(j$.time.temporal.a.ERA) == j) {
                return this;
            }
            int i5 = 1 - this.a;
            j$.time.temporal.a.YEAR.R(i5);
            return P(i5, this.b);
        }
        return (z) pVar.P(this, j);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public final z l(long j, j$.time.temporal.r rVar) {
        if (rVar instanceof j$.time.temporal.b) {
            switch (y.b[((j$.time.temporal.b) rVar).ordinal()]) {
                case 1:
                    return F(j);
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    return M(j);
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    return M(Math.multiplyExact(j, 10));
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    return M(Math.multiplyExact(j, 100));
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    return M(Math.multiplyExact(j, 1000));
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                    return i(Math.addExact(g(aVar), j), aVar);
                default:
                    throw new RuntimeException("Unsupported unit: " + rVar);
            }
        }
        return (z) rVar.A(this, j);
    }

    public final z M(long j) {
        if (j == 0) {
            return this;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return P(aVar.b.a(this.a + j, aVar), this.b);
    }

    public final z F(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (this.a * 12) + (this.b - 1) + j;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        long j3 = 12;
        return P(aVar.b.a(Math.floorDiv(j2, j3), aVar), ((int) Math.floorMod(j2, j3)) + 1);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal a(long j, j$.time.temporal.r rVar) {
        return j == Long.MIN_VALUE ? l(Long.MAX_VALUE, rVar).l(1L, rVar) : l(-j, rVar);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.format.b bVar) {
        if (bVar == j$.time.temporal.q.b) {
            return j$.time.chrono.t.c;
        }
        if (bVar == j$.time.temporal.q.c) {
            return j$.time.temporal.b.MONTHS;
        }
        return super.b(bVar);
    }

    @Override // j$.time.temporal.n
    public final Temporal c(Temporal temporal) {
        if (!j$.time.chrono.m.r(temporal).equals(j$.time.chrono.t.c)) {
            throw new RuntimeException("Adjustment only supported on ISO date-time");
        }
        return temporal.i(s(), j$.time.temporal.a.PROLEPTIC_MONTH);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof z) {
            z zVar = (z) obj;
            if (this.a == zVar.a && this.b == zVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a ^ (this.b << 27);
    }

    public final String toString() {
        int abs = Math.abs(this.a);
        StringBuilder sb = new StringBuilder(9);
        if (abs < 1000) {
            int i = this.a;
            if (i < 0) {
                sb.append(i - 10000);
                sb.deleteCharAt(1);
            } else {
                sb.append(i + 10000);
                sb.deleteCharAt(0);
            }
        } else {
            sb.append(this.a);
        }
        sb.append(this.b < 10 ? "-0" : "-");
        sb.append(this.b);
        return sb.toString();
    }

    private Object writeReplace() {
        return new v((byte) 12, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
