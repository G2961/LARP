package j$.time.chrono;

import j$.time.Duration;
import j$.time.Instant;
import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class l implements j, Serializable {
    private static final long serialVersionUID = -5261813987200935591L;
    public final transient g a;
    public final transient j$.time.b0 b;
    public final transient j$.time.a0 c;

    public static l A(j$.time.a0 a0Var, j$.time.b0 b0Var, g gVar) {
        Objects.requireNonNull(gVar, "localDateTime");
        Objects.requireNonNull(a0Var, "zone");
        if (a0Var instanceof j$.time.b0) {
            return new l(a0Var, (j$.time.b0) a0Var, gVar);
        }
        j$.time.zone.f A = a0Var.A();
        j$.time.j A2 = j$.time.j.A(gVar);
        List f = A.f(A2);
        if (f.size() == 1) {
            b0Var = (j$.time.b0) f.get(0);
        } else if (f.size() != 0) {
            if (b0Var == null || !f.contains(b0Var)) {
                b0Var = (j$.time.b0) f.get(0);
            }
            gVar = gVar;
        } else {
            Object e = A.e(A2);
            j$.time.zone.b bVar = e instanceof j$.time.zone.b ? (j$.time.zone.b) e : null;
            gVar = gVar.F(gVar.a, 0L, 0L, Duration.s(bVar.d.a - bVar.c.a, 0).a, 0L);
            b0Var = bVar.d;
        }
        Objects.requireNonNull(b0Var, "offset");
        return new l(a0Var, b0Var, gVar);
    }

    public static l F(m mVar, Instant instant, j$.time.a0 a0Var) {
        j$.time.b0 d = a0Var.A().d(instant);
        Objects.requireNonNull(d, "offset");
        return new l(a0Var, d, (g) mVar.J(j$.time.j.P(instant.a, instant.b, d)));
    }

    public static l s(m mVar, Temporal temporal) {
        l lVar = (l) temporal;
        if (mVar.equals(lVar.d())) {
            return lVar;
        }
        throw new ClassCastException("Chronology mismatch, required: " + mVar.q() + ", actual: " + lVar.d().q());
    }

    public l(j$.time.a0 a0Var, j$.time.b0 b0Var, g gVar) {
        Objects.requireNonNull(gVar, "dateTime");
        this.a = gVar;
        Objects.requireNonNull(b0Var, "offset");
        this.b = b0Var;
        Objects.requireNonNull(a0Var, "zone");
        this.c = a0Var;
    }

    @Override // j$.time.chrono.j
    public final j$.time.b0 o() {
        return this.b;
    }

    public final int hashCode() {
        return (this.a.hashCode() ^ this.b.a) ^ Integer.rotateLeft(this.c.hashCode(), 3);
    }

    public final String toString() {
        String str = this.a.toString() + this.b.b;
        j$.time.b0 b0Var = this.b;
        j$.time.a0 a0Var = this.c;
        if (b0Var == a0Var) {
            return str;
        }
        return str + "[" + a0Var.toString() + "]";
    }

    @Override // j$.time.chrono.j
    public final e y() {
        return this.a;
    }

    @Override // j$.time.chrono.j
    public final j$.time.a0 G() {
        return this.c;
    }

    @Override // j$.time.chrono.j
    public final j C(j$.time.a0 a0Var) {
        return A(a0Var, this.b, this.a);
    }

    @Override // j$.time.chrono.j
    public final j p(j$.time.a0 a0Var) {
        Objects.requireNonNull(a0Var, "zone");
        if (this.c.equals(a0Var)) {
            return this;
        }
        return F(d(), Instant.F(this.a.x(this.b), r0.h().d), a0Var);
    }

    @Override // j$.time.temporal.m
    public final boolean f(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return true;
        }
        return pVar != null && pVar.s(this);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal i(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            int i = k.a[aVar.ordinal()];
            if (i == 1) {
                return l(j - Q(), j$.time.temporal.b.SECONDS);
            }
            if (i == 2) {
                j$.time.b0 U = j$.time.b0.U(aVar.b.a(j, aVar));
                return F(d(), Instant.F(this.a.x(U), r5.h().d), this.c);
            }
            return A(this.c, this.b, this.a.i(j, pVar));
        }
        return s(d(), pVar.P(this, j));
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public final l l(long j, j$.time.temporal.r rVar) {
        if (rVar instanceof j$.time.temporal.b) {
            return (l) j(this.a.l(j, rVar));
        }
        return s(d(), rVar.A(this, j));
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, j$.time.temporal.r rVar) {
        Objects.requireNonNull(temporal, "endExclusive");
        j w = d().w(temporal);
        if (rVar instanceof j$.time.temporal.b) {
            return this.a.n(w.p(this.b).y(), rVar);
        }
        Objects.requireNonNull(rVar, "unit");
        return rVar.s(this, w);
    }

    private Object writeReplace() {
        return new f0((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && compareTo((j) obj) == 0;
    }
}
