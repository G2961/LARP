package j$.time;

import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class e0 implements Temporal, j$.time.chrono.j, Serializable {
    private static final long serialVersionUID = -6260982410461394882L;
    public final j a;
    public final b0 b;
    public final a0 c;

    public static e0 F(j jVar, a0 a0Var, b0 b0Var) {
        Objects.requireNonNull(jVar, "localDateTime");
        Objects.requireNonNull(a0Var, "zone");
        if (a0Var instanceof b0) {
            return new e0(jVar, a0Var, (b0) a0Var);
        }
        j$.time.zone.f A = a0Var.A();
        List f = A.f(jVar);
        if (f.size() == 1) {
            b0Var = (b0) f.get(0);
        } else if (f.size() != 0) {
            if (b0Var == null || !f.contains(b0Var)) {
                b0Var = (b0) f.get(0);
                Objects.requireNonNull(b0Var, "offset");
            }
        } else {
            Object e = A.e(jVar);
            j$.time.zone.b bVar = e instanceof j$.time.zone.b ? (j$.time.zone.b) e : null;
            jVar = jVar.S(Duration.s(bVar.d.a - bVar.c.a, 0).a);
            b0Var = bVar.d;
        }
        return new e0(jVar, a0Var, b0Var);
    }

    public static e0 s(long j, int i, a0 a0Var) {
        b0 d = a0Var.A().d(Instant.F(j, i));
        return new e0(j.P(j, i, d), a0Var, d);
    }

    public static e0 A(j$.time.temporal.m mVar) {
        if (mVar instanceof e0) {
            return (e0) mVar;
        }
        try {
            a0 s = a0.s(mVar);
            j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
            if (!mVar.f(aVar)) {
                return F(j.M(h.F(mVar), l.F(mVar)), s, null);
            }
            return s(mVar.g(aVar), mVar.e(j$.time.temporal.a.NANO_OF_SECOND), s);
        } catch (c e) {
            throw new RuntimeException("Unable to obtain ZonedDateTime from TemporalAccessor: " + mVar + " of type " + mVar.getClass().getName(), e);
        }
    }

    public e0(j jVar, a0 a0Var, b0 b0Var) {
        this.a = jVar;
        this.b = b0Var;
        this.c = a0Var;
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
            if (pVar == j$.time.temporal.a.INSTANT_SECONDS || pVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return ((j$.time.temporal.a) pVar).b;
            }
            return this.a.k(pVar);
        }
        return pVar.A(this);
    }

    @Override // j$.time.temporal.m
    public final int e(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i = d0.a[((j$.time.temporal.a) pVar).ordinal()];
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
            int i = d0.a[((j$.time.temporal.a) pVar).ordinal()];
            if (i == 1) {
                return Q();
            }
            if (i == 2) {
                return this.b.a;
            }
            return this.a.g(pVar);
        }
        return pVar.M(this);
    }

    @Override // j$.time.chrono.j
    public final b0 o() {
        return this.b;
    }

    @Override // j$.time.chrono.j
    public final a0 G() {
        return this.c;
    }

    @Override // j$.time.chrono.j
    public final j$.time.chrono.j C(a0 a0Var) {
        Objects.requireNonNull(a0Var, "zone");
        return this.c.equals(a0Var) ? this : F(this.a, a0Var, this.b);
    }

    @Override // j$.time.chrono.j
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final e0 p(a0 a0Var) {
        Objects.requireNonNull(a0Var, "zone");
        return this.c.equals(a0Var) ? this : s(this.a.x(this.b), this.a.b.d, a0Var);
    }

    @Override // j$.time.chrono.j
    public final j$.time.chrono.e y() {
        return this.a;
    }

    @Override // j$.time.chrono.j
    public final j$.time.chrono.b m() {
        return this.a.a;
    }

    @Override // j$.time.chrono.j
    public final l h() {
        return this.a.b;
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: P, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final e0 j(h hVar) {
        return F(j.M(hVar, this.a.b), this.c, this.b);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal i(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            int i = d0.a[aVar.ordinal()];
            if (i == 1) {
                return s(j, this.a.b.d, this.c);
            }
            if (i != 2) {
                return F(this.a.i(j, pVar), this.c, this.b);
            }
            b0 U = b0.U(aVar.b.a(j, aVar));
            return (U.equals(this.b) || !this.c.A().f(this.a).contains(U)) ? this : new e0(this.a, this.c, U);
        }
        return (e0) pVar.P(this, j);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public final e0 l(long j, j$.time.temporal.r rVar) {
        if (rVar instanceof j$.time.temporal.b) {
            j$.time.temporal.b bVar = (j$.time.temporal.b) rVar;
            if (bVar.compareTo(j$.time.temporal.b.DAYS) >= 0 && bVar != j$.time.temporal.b.FOREVER) {
                return F(this.a.l(j, rVar), this.c, this.b);
            }
            j l = this.a.l(j, rVar);
            b0 b0Var = this.b;
            a0 a0Var = this.c;
            Objects.requireNonNull(l, "localDateTime");
            Objects.requireNonNull(b0Var, "offset");
            Objects.requireNonNull(a0Var, "zone");
            if (a0Var.A().f(l).contains(b0Var)) {
                return new e0(l, a0Var, b0Var);
            }
            return s(l.x(b0Var), l.b.d, a0Var);
        }
        return (e0) rVar.A(this, j);
    }

    @Override // j$.time.temporal.Temporal
    public final j$.time.chrono.j a(long j, j$.time.temporal.r rVar) {
        return j == Long.MIN_VALUE ? l(Long.MAX_VALUE, rVar).l(1L, rVar) : l(-j, rVar);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal a(long j, j$.time.temporal.r rVar) {
        return j == Long.MIN_VALUE ? l(Long.MAX_VALUE, rVar).l(1L, rVar) : l(-j, rVar);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.format.b bVar) {
        if (bVar == j$.time.temporal.q.f) {
            return this.a.a;
        }
        return super.b(bVar);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, j$.time.temporal.r rVar) {
        e0 A = A(temporal);
        if (rVar instanceof j$.time.temporal.b) {
            e0 p = A.p(this.c);
            j$.time.temporal.b bVar = (j$.time.temporal.b) rVar;
            if (bVar.compareTo(j$.time.temporal.b.DAYS) >= 0 && bVar != j$.time.temporal.b.FOREVER) {
                return this.a.n(p.a, rVar);
            }
            return new r(this.a, this.b).n(new r(p.a, p.b), rVar);
        }
        return rVar.s(this, A);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e0) {
            e0 e0Var = (e0) obj;
            if (this.a.equals(e0Var.a) && this.b.equals(e0Var.b) && this.c.equals(e0Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() ^ this.b.a) ^ Integer.rotateLeft(this.c.hashCode(), 3);
    }

    public final String toString() {
        String str = this.a.toString() + this.b.b;
        b0 b0Var = this.b;
        a0 a0Var = this.c;
        if (b0Var == a0Var) {
            return str;
        }
        return str + "[" + a0Var.toString() + "]";
    }

    private Object writeReplace() {
        return new v((byte) 6, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
