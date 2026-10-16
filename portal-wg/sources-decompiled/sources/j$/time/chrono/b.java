package j$.time.chrono;

import j$.time.temporal.Temporal;

/* loaded from: classes2.dex */
public interface b extends Temporal, j$.time.temporal.n, Comparable {
    m d();

    int hashCode();

    @Override // j$.time.temporal.Temporal
    b i(long j, j$.time.temporal.p pVar);

    @Override // j$.time.temporal.Temporal
    b l(long j, j$.time.temporal.r rVar);

    @Override // j$.time.temporal.Temporal
    long n(Temporal temporal, j$.time.temporal.r rVar);

    String toString();

    default e I(j$.time.l lVar) {
        return new g(this, lVar);
    }

    default n K() {
        return d().B(e(j$.time.temporal.a.ERA));
    }

    @Override // j$.time.temporal.m
    default boolean f(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).isDateBased();
        }
        return pVar != null && pVar.s(this);
    }

    @Override // j$.time.temporal.Temporal
    default b a(long j, j$.time.temporal.r rVar) {
        return d.s(d(), super.a(j, rVar));
    }

    @Override // j$.time.temporal.m
    default Object b(j$.time.format.b bVar) {
        if (bVar == j$.time.temporal.q.a || bVar == j$.time.temporal.q.e || bVar == j$.time.temporal.q.d || bVar == j$.time.temporal.q.g) {
            return null;
        }
        if (bVar == j$.time.temporal.q.b) {
            return d();
        }
        if (bVar == j$.time.temporal.q.c) {
            return j$.time.temporal.b.DAYS;
        }
        return bVar.a(this);
    }

    @Override // j$.time.temporal.n
    default Temporal c(Temporal temporal) {
        return temporal.i(H(), j$.time.temporal.a.EPOCH_DAY);
    }

    default long H() {
        return g(j$.time.temporal.a.EPOCH_DAY);
    }

    @Override // java.lang.Comparable
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    default int compareTo(b bVar) {
        int compare = Long.compare(H(), bVar.H());
        if (compare != 0) {
            return compare;
        }
        return ((a) d()).q().compareTo(bVar.d().q());
    }
}
