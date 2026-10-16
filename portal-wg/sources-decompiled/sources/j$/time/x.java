package j$.time;

import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Locale;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class x implements Temporal, j$.time.temporal.n, Comparable, Serializable {
    public static final /* synthetic */ int b = 0;
    private static final long serialVersionUID = -23038383694477807L;
    public final int a;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a - ((x) obj).a;
    }

    static {
        j$.time.format.o oVar = new j$.time.format.o();
        oVar.h(j$.time.temporal.a.YEAR, 4, 10, j$.time.format.v.EXCEEDS_PAD);
        oVar.l(Locale.getDefault(), j$.time.format.u.SMART, null);
    }

    public static x s(int i) {
        j$.time.temporal.a.YEAR.R(i);
        return new x(i);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, j$.time.temporal.r rVar) {
        x s;
        if (temporal instanceof x) {
            s = (x) temporal;
        } else {
            Objects.requireNonNull(temporal, "temporal");
            try {
                if (!j$.time.chrono.t.c.equals(j$.time.chrono.m.r(temporal))) {
                    temporal = h.F(temporal);
                }
                s = s(temporal.e(j$.time.temporal.a.YEAR));
            } catch (c e) {
                throw new RuntimeException("Unable to obtain Year from TemporalAccessor: " + temporal + " of type " + temporal.getClass().getName(), e);
            }
        }
        if (rVar instanceof j$.time.temporal.b) {
            long j = s.a - this.a;
            int i = w.b[((j$.time.temporal.b) rVar).ordinal()];
            if (i == 1) {
                return j;
            }
            if (i == 2) {
                return j / 10;
            }
            if (i == 3) {
                return j / 100;
            }
            if (i == 4) {
                return j / 1000;
            }
            if (i == 5) {
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return s.g(aVar) - g(aVar);
            }
            throw new RuntimeException("Unsupported unit: " + rVar);
        }
        return rVar.s(this, s);
    }

    public x(int i) {
        this.a = i;
    }

    @Override // j$.time.temporal.m
    public final boolean f(j$.time.temporal.p pVar) {
        return pVar instanceof j$.time.temporal.a ? pVar == j$.time.temporal.a.YEAR || pVar == j$.time.temporal.a.YEAR_OF_ERA || pVar == j$.time.temporal.a.ERA : pVar != null && pVar.s(this);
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
        if (pVar instanceof j$.time.temporal.a) {
            int i = w.a[((j$.time.temporal.a) pVar).ordinal()];
            if (i == 1) {
                int i2 = this.a;
                if (i2 < 1) {
                    i2 = 1 - i2;
                }
                return i2;
            }
            if (i == 2) {
                return this.a;
            }
            if (i == 3) {
                return this.a < 1 ? 0 : 1;
            }
            throw new RuntimeException(d.a("Unsupported field: ", pVar));
        }
        return pVar.M(this);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal j(h hVar) {
        return (x) hVar.c(this);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public final x i(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            aVar.R(j);
            int i = w.a[aVar.ordinal()];
            if (i == 1) {
                if (this.a < 1) {
                    j = 1 - j;
                }
                return s((int) j);
            }
            if (i == 2) {
                return s((int) j);
            }
            if (i == 3) {
                return g(j$.time.temporal.a.ERA) == j ? this : s(1 - this.a);
            }
            throw new RuntimeException(d.a("Unsupported field: ", pVar));
        }
        return (x) pVar.P(this, j);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public final x l(long j, j$.time.temporal.r rVar) {
        if (rVar instanceof j$.time.temporal.b) {
            int i = w.b[((j$.time.temporal.b) rVar).ordinal()];
            if (i == 1) {
                return F(j);
            }
            if (i == 2) {
                return F(Math.multiplyExact(j, 10));
            }
            if (i == 3) {
                return F(Math.multiplyExact(j, 100));
            }
            if (i == 4) {
                return F(Math.multiplyExact(j, 1000));
            }
            if (i == 5) {
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return i(Math.addExact(g(aVar), j), aVar);
            }
            throw new RuntimeException("Unsupported unit: " + rVar);
        }
        return (x) rVar.A(this, j);
    }

    public final x F(long j) {
        if (j == 0) {
            return this;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return s(aVar.b.a(this.a + j, aVar));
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
            return j$.time.temporal.b.YEARS;
        }
        return super.b(bVar);
    }

    @Override // j$.time.temporal.n
    public final Temporal c(Temporal temporal) {
        if (!j$.time.chrono.m.r(temporal).equals(j$.time.chrono.t.c)) {
            throw new RuntimeException("Adjustment only supported on ISO date-time");
        }
        return temporal.i(this.a, j$.time.temporal.a.YEAR);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && this.a == ((x) obj).a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return Integer.toString(this.a);
    }

    private Object writeReplace() {
        return new v((byte) 11, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
