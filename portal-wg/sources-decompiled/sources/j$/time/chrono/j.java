package j$.time.chrono;

import j$.time.temporal.Temporal;

/* loaded from: classes2.dex */
public interface j extends Temporal, Comparable {
    j C(j$.time.a0 a0Var);

    j$.time.a0 G();

    j$.time.b0 o();

    j p(j$.time.a0 a0Var);

    e y();

    @Override // j$.time.temporal.m
    default j$.time.temporal.t k(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar != j$.time.temporal.a.INSTANT_SECONDS && pVar != j$.time.temporal.a.OFFSET_SECONDS) {
                return y().k(pVar);
            }
            return ((j$.time.temporal.a) pVar).b;
        }
        return pVar.A(this);
    }

    @Override // j$.time.temporal.m
    default int e(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i = i.a[((j$.time.temporal.a) pVar).ordinal()];
            if (i == 1) {
                throw new RuntimeException("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i != 2) {
                return y().e(pVar);
            }
            return o().a;
        }
        return super.e(pVar);
    }

    @Override // j$.time.temporal.m
    default long g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i = i.a[((j$.time.temporal.a) pVar).ordinal()];
            if (i == 1) {
                return Q();
            }
            if (i != 2) {
                return y().g(pVar);
            }
            return o().a;
        }
        return pVar.M(this);
    }

    default b m() {
        return y().m();
    }

    default j$.time.l h() {
        return y().h();
    }

    default m d() {
        return m().d();
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: D */
    default j j(j$.time.temporal.n nVar) {
        return l.s(d(), nVar.c(this));
    }

    @Override // j$.time.temporal.Temporal
    default j a(long j, j$.time.temporal.r rVar) {
        return l.s(d(), super.a(j, rVar));
    }

    @Override // j$.time.temporal.m
    default Object b(j$.time.format.b bVar) {
        if (bVar == j$.time.temporal.q.e || bVar == j$.time.temporal.q.a) {
            return G();
        }
        if (bVar == j$.time.temporal.q.d) {
            return o();
        }
        if (bVar == j$.time.temporal.q.g) {
            return h();
        }
        if (bVar == j$.time.temporal.q.b) {
            return d();
        }
        if (bVar == j$.time.temporal.q.c) {
            return j$.time.temporal.b.NANOS;
        }
        return bVar.a(this);
    }

    default long Q() {
        return ((m().H() * 86400) + h().Y()) - o().a;
    }

    @Override // java.lang.Comparable
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    default int compareTo(j jVar) {
        int compare = Long.compare(Q(), jVar.Q());
        return (compare == 0 && (compare = h().d - jVar.h().d) == 0 && (compare = y().compareTo(jVar.y())) == 0 && (compare = G().q().compareTo(jVar.G().q())) == 0) ? ((a) d()).q().compareTo(jVar.d().q()) : compare;
    }
}
