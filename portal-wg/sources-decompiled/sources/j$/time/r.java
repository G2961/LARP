package j$.time;

import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class r implements Temporal, j$.time.temporal.n, Comparable, Serializable {
    public static final /* synthetic */ int c = 0;
    private static final long serialVersionUID = 2287754244819255394L;
    public final j a;
    public final b0 b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int compare;
        r rVar = (r) obj;
        if (this.b.equals(rVar.b)) {
            compare = this.a.compareTo(rVar.a);
        } else {
            compare = Long.compare(this.a.x(this.b), rVar.a.x(rVar.b));
            if (compare == 0) {
                compare = this.a.b.d - rVar.a.b.d;
            }
        }
        return compare == 0 ? this.a.compareTo(rVar.a) : compare;
    }

    static {
        j jVar = j.c;
        b0 b0Var = b0.g;
        jVar.getClass();
        new r(jVar, b0Var);
        j jVar2 = j.d;
        b0 b0Var2 = b0.f;
        jVar2.getClass();
        new r(jVar2, b0Var2);
    }

    public static r s(Instant instant, a0 a0Var) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(a0Var, "zone");
        b0 d = a0Var.A().d(instant);
        return new r(j.P(instant.a, instant.b, d), d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v15, types: [j$.time.r] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, j$.time.temporal.r rVar) {
        if (temporal instanceof r) {
            temporal = (r) temporal;
        } else {
            try {
                b0 R = b0.R(temporal);
                h hVar = (h) temporal.b(j$.time.temporal.q.f);
                l lVar = (l) temporal.b(j$.time.temporal.q.g);
                if (hVar != null && lVar != null) {
                    temporal = new r(j.M(hVar, lVar), R);
                } else {
                    temporal = s(Instant.A(temporal), R);
                }
            } catch (c e) {
                throw new RuntimeException("Unable to obtain OffsetDateTime from TemporalAccessor: " + temporal + " of type " + temporal.getClass().getName(), e);
            }
        }
        if (rVar instanceof j$.time.temporal.b) {
            b0 b0Var = this.b;
            boolean equals = b0Var.equals(temporal.b);
            r rVar2 = temporal;
            if (!equals) {
                rVar2 = new r(temporal.a.S(b0Var.a - temporal.b.a), b0Var);
            }
            return this.a.n(rVar2.a, rVar);
        }
        return rVar.s(this, temporal);
    }

    public r(j jVar, b0 b0Var) {
        Objects.requireNonNull(jVar, "dateTime");
        this.a = jVar;
        Objects.requireNonNull(b0Var, "offset");
        this.b = b0Var;
    }

    public final r F(j jVar, b0 b0Var) {
        return (this.a == jVar && this.b.equals(b0Var)) ? this : new r(jVar, b0Var);
    }

    @Override // j$.time.temporal.m
    public final boolean f(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return true;
        }
        return pVar != null && pVar.s(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.t k(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar != j$.time.temporal.a.INSTANT_SECONDS && pVar != j$.time.temporal.a.OFFSET_SECONDS) {
                return this.a.k(pVar);
            }
            return ((j$.time.temporal.a) pVar).b;
        }
        return pVar.A(this);
    }

    @Override // j$.time.temporal.m
    public final int e(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i = q.a[((j$.time.temporal.a) pVar).ordinal()];
            if (i == 1) {
                throw new RuntimeException("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i == 2) {
                return this.b.a;
            }
            return this.a.e(pVar);
        }
        return super.e(pVar);
    }

    @Override // j$.time.temporal.m
    public final long g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i = q.a[((j$.time.temporal.a) pVar).ordinal()];
            if (i == 1) {
                return this.a.x(this.b);
            }
            if (i == 2) {
                return this.b.a;
            }
            return this.a.g(pVar);
        }
        return pVar.M(this);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal j(h hVar) {
        j jVar = this.a;
        return F(jVar.V(hVar, jVar.b), this.b);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal i(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            int i = q.a[aVar.ordinal()];
            if (i == 1) {
                return s(Instant.F(j, this.a.b.d), this.b);
            }
            if (i == 2) {
                return F(this.a, b0.U(aVar.b.a(j, aVar)));
            }
            return F(this.a.i(j, pVar), this.b);
        }
        return (r) pVar.P(this, j);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public final r l(long j, j$.time.temporal.r rVar) {
        if (rVar instanceof j$.time.temporal.b) {
            return F(this.a.l(j, rVar), this.b);
        }
        return (r) rVar.A(this, j);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal a(long j, j$.time.temporal.r rVar) {
        return j == Long.MIN_VALUE ? l(Long.MAX_VALUE, rVar).l(1L, rVar) : l(-j, rVar);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.format.b bVar) {
        if (bVar == j$.time.temporal.q.d || bVar == j$.time.temporal.q.e) {
            return this.b;
        }
        if (bVar == j$.time.temporal.q.a) {
            return null;
        }
        if (bVar == j$.time.temporal.q.f) {
            return this.a.a;
        }
        if (bVar == j$.time.temporal.q.g) {
            return this.a.b;
        }
        if (bVar == j$.time.temporal.q.b) {
            return j$.time.chrono.t.c;
        }
        if (bVar == j$.time.temporal.q.c) {
            return j$.time.temporal.b.NANOS;
        }
        return bVar.a(this);
    }

    @Override // j$.time.temporal.n
    public final Temporal c(Temporal temporal) {
        return temporal.i(this.a.a.H(), j$.time.temporal.a.EPOCH_DAY).i(this.a.b.X(), j$.time.temporal.a.NANO_OF_DAY).i(this.b.a, j$.time.temporal.a.OFFSET_SECONDS);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.a.equals(rVar.a) && this.b.equals(rVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ this.b.a;
    }

    public final String toString() {
        return this.a.toString() + this.b.b;
    }

    private Object writeReplace() {
        return new v((byte) 10, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
