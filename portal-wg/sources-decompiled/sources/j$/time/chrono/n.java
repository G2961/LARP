package j$.time.chrono;

import j$.time.temporal.Temporal;

/* loaded from: classes2.dex */
public interface n extends j$.time.temporal.m, j$.time.temporal.n {
    int getValue();

    @Override // j$.time.temporal.m
    default boolean f(j$.time.temporal.p pVar) {
        return pVar instanceof j$.time.temporal.a ? pVar == j$.time.temporal.a.ERA : pVar != null && pVar.s(this);
    }

    @Override // j$.time.temporal.m
    default int e(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.ERA) {
            return getValue();
        }
        return super.e(pVar);
    }

    @Override // j$.time.temporal.m
    default long g(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.ERA) {
            return getValue();
        }
        if (pVar instanceof j$.time.temporal.a) {
            throw new RuntimeException(j$.time.d.a("Unsupported field: ", pVar));
        }
        return pVar.M(this);
    }

    @Override // j$.time.temporal.m
    default Object b(j$.time.format.b bVar) {
        if (bVar == j$.time.temporal.q.c) {
            return j$.time.temporal.b.ERAS;
        }
        return super.b(bVar);
    }

    @Override // j$.time.temporal.n
    default Temporal c(Temporal temporal) {
        return temporal.i(getValue(), j$.time.temporal.a.ERA);
    }
}
