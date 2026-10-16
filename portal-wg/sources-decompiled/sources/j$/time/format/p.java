package j$.time.format;

import j$.time.Instant;
import j$.time.a0;

/* loaded from: classes2.dex */
public final class p implements j$.time.temporal.m {
    public final /* synthetic */ j$.time.chrono.b a;
    public final /* synthetic */ Instant b;
    public final /* synthetic */ j$.time.chrono.m c;
    public final /* synthetic */ a0 d;

    public p(j$.time.chrono.b bVar, Instant instant, j$.time.chrono.m mVar, a0 a0Var) {
        this.a = bVar;
        this.b = instant;
        this.c = mVar;
        this.d = a0Var;
    }

    @Override // j$.time.temporal.m
    public final boolean f(j$.time.temporal.p pVar) {
        j$.time.chrono.b bVar = this.a;
        if (bVar != null && pVar.isDateBased()) {
            return bVar.f(pVar);
        }
        return this.b.f(pVar);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.t k(j$.time.temporal.p pVar) {
        j$.time.chrono.b bVar = this.a;
        if (bVar != null && pVar.isDateBased()) {
            return bVar.k(pVar);
        }
        return this.b.k(pVar);
    }

    @Override // j$.time.temporal.m
    public final long g(j$.time.temporal.p pVar) {
        j$.time.chrono.b bVar = this.a;
        if (bVar != null && pVar.isDateBased()) {
            return bVar.g(pVar);
        }
        return this.b.g(pVar);
    }

    @Override // j$.time.temporal.m
    public final Object b(b bVar) {
        if (bVar == j$.time.temporal.q.b) {
            return this.c;
        }
        if (bVar == j$.time.temporal.q.a) {
            return this.d;
        }
        if (bVar == j$.time.temporal.q.c) {
            return this.b.b(bVar);
        }
        return bVar.a(this);
    }

    public final String toString() {
        String str;
        String str2 = "";
        j$.time.chrono.m mVar = this.c;
        if (mVar != null) {
            str = " with chronology " + mVar;
        } else {
            str = "";
        }
        a0 a0Var = this.d;
        if (a0Var != null) {
            str2 = " with zone " + a0Var;
        }
        return this.b + str + str2;
    }
}
