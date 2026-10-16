package j$.time.chrono;

import j$.time.temporal.Temporal;
import java.util.Objects;

/* loaded from: classes2.dex */
public interface e extends Temporal, j$.time.temporal.n, Comparable {
    j$.time.l h();

    b m();

    j u(j$.time.b0 b0Var);

    default m d() {
        return m().d();
    }

    @Override // j$.time.temporal.Temporal
    default e a(long j, j$.time.temporal.r rVar) {
        return g.s(d(), super.a(j, rVar));
    }

    @Override // j$.time.temporal.m
    default Object b(j$.time.format.b bVar) {
        if (bVar == j$.time.temporal.q.a || bVar == j$.time.temporal.q.e || bVar == j$.time.temporal.q.d) {
            return null;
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

    @Override // j$.time.temporal.n
    default Temporal c(Temporal temporal) {
        return temporal.i(m().H(), j$.time.temporal.a.EPOCH_DAY).i(h().X(), j$.time.temporal.a.NANO_OF_DAY);
    }

    default long x(j$.time.b0 b0Var) {
        Objects.requireNonNull(b0Var, "offset");
        return ((m().H() * 86400) + h().Y()) - b0Var.a;
    }

    @Override // java.lang.Comparable
    /* renamed from: L */
    default int compareTo(e eVar) {
        int compareTo = m().compareTo(eVar.m());
        return (compareTo == 0 && (compareTo = h().compareTo(eVar.h())) == 0) ? ((a) d()).q().compareTo(eVar.d().q()) : compareTo;
    }
}
