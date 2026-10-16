package j$.time.chrono;

import j$.time.Instant;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class b0 extends a implements Serializable {
    public static final b0 c = new b0();
    private static final long serialVersionUID = 1039765215346859963L;

    @Override // j$.time.chrono.m
    public final String q() {
        return "Minguo";
    }

    @Override // j$.time.chrono.m
    public final n B(int i) {
        if (i == 0) {
            return e0.BEFORE_ROC;
        }
        if (i == 1) {
            return e0.ROC;
        }
        throw new RuntimeException("Invalid era: " + i);
    }

    @Override // j$.time.chrono.m
    public final String v() {
        return "roc";
    }

    @Override // j$.time.chrono.m
    public final b E(j$.time.temporal.m mVar) {
        if (mVar instanceof d0) {
            return (d0) mVar;
        }
        return new d0(j$.time.h.F(mVar));
    }

    @Override // j$.time.chrono.m
    public final j$.time.temporal.t z(j$.time.temporal.a aVar) {
        int i = a0.a[aVar.ordinal()];
        if (i == 1) {
            j$.time.temporal.t tVar = j$.time.temporal.a.PROLEPTIC_MONTH.b;
            return j$.time.temporal.t.e(tVar.a - 22932, tVar.d - 22932);
        }
        if (i == 2) {
            j$.time.temporal.t tVar2 = j$.time.temporal.a.YEAR.b;
            return j$.time.temporal.t.f(tVar2.d - 1911, (-tVar2.a) + 1912);
        }
        if (i != 3) {
            return aVar.b;
        }
        j$.time.temporal.t tVar3 = j$.time.temporal.a.YEAR.b;
        return j$.time.temporal.t.e(tVar3.a - 1911, tVar3.d - 1911);
    }

    private b0() {
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.m
    public final j N(Instant instant, j$.time.a0 a0Var) {
        return l.F(this, instant, a0Var);
    }

    public Object writeReplace() {
        return new f0((byte) 1, this);
    }
}
