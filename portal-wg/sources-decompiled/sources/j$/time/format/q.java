package j$.time.format;

import j$.time.Instant;
import j$.time.a0;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class q {
    public final j$.time.temporal.m a;
    public final a b;
    public int c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [j$.time.format.p] */
    public q(Instant instant, a aVar) {
        j$.time.chrono.m mVar = aVar.d;
        if (mVar != null) {
            j$.time.chrono.m mVar2 = (j$.time.chrono.m) instant.b(j$.time.temporal.q.b);
            a0 a0Var = (a0) instant.b(j$.time.temporal.q.a);
            j$.time.chrono.b bVar = null;
            mVar = Objects.equals(mVar, mVar2) ? null : mVar;
            if (mVar != null) {
                j$.time.chrono.m mVar3 = mVar != null ? mVar : mVar2;
                if (mVar != null) {
                    if (instant.f(j$.time.temporal.a.EPOCH_DAY)) {
                        bVar = mVar3.E(instant);
                    } else if (mVar != j$.time.chrono.t.c || mVar2 != null) {
                        for (j$.time.temporal.a aVar2 : j$.time.temporal.a.values()) {
                            if (aVar2.isDateBased() && instant.f(aVar2)) {
                                throw new RuntimeException("Unable to apply override chronology '" + mVar + "' because the temporal object being formatted contains date fields but does not represent a whole date: " + instant);
                            }
                        }
                    }
                }
                instant = new p(bVar, instant, mVar3, a0Var);
            }
        }
        this.a = instant;
        this.b = aVar;
    }

    public final Long a(j$.time.temporal.p pVar) {
        int i = this.c;
        j$.time.temporal.m mVar = this.a;
        if (i <= 0 || mVar.f(pVar)) {
            return Long.valueOf(mVar.g(pVar));
        }
        return null;
    }

    public final String toString() {
        return this.a.toString();
    }
}
