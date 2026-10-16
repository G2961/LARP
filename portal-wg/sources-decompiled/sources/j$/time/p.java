package j$.time;

import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Locale;

/* loaded from: classes2.dex */
public final class p implements j$.time.temporal.m, j$.time.temporal.n, Comparable, Serializable {
    public static final /* synthetic */ int c = 0;
    private static final long serialVersionUID = -939150713474957432L;
    public final int a;
    public final int b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        p pVar = (p) obj;
        int i = this.a - pVar.a;
        return i == 0 ? this.b - pVar.b : i;
    }

    static {
        j$.time.format.o oVar = new j$.time.format.o();
        oVar.d("--");
        oVar.g(j$.time.temporal.a.MONTH_OF_YEAR, 2);
        oVar.c('-');
        oVar.g(j$.time.temporal.a.DAY_OF_MONTH, 2);
        oVar.l(Locale.getDefault(), j$.time.format.u.SMART, null);
    }

    public p(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // j$.time.temporal.m
    public final boolean f(j$.time.temporal.p pVar) {
        return pVar instanceof j$.time.temporal.a ? pVar == j$.time.temporal.a.MONTH_OF_YEAR || pVar == j$.time.temporal.a.DAY_OF_MONTH : pVar != null && pVar.s(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.t k(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.MONTH_OF_YEAR) {
            return pVar.F();
        }
        if (pVar != j$.time.temporal.a.DAY_OF_MONTH) {
            return super.k(pVar);
        }
        n M = n.M(this.a);
        M.getClass();
        int i = m.a[M.ordinal()];
        return j$.time.temporal.t.f(i != 1 ? (i == 2 || i == 3 || i == 4 || i == 5) ? 30 : 31 : 28, n.M(this.a).F());
    }

    @Override // j$.time.temporal.m
    public final int e(j$.time.temporal.p pVar) {
        return k(pVar).a(g(pVar), pVar);
    }

    @Override // j$.time.temporal.m
    public final long g(j$.time.temporal.p pVar) {
        int i;
        if (pVar instanceof j$.time.temporal.a) {
            int i2 = o.a[((j$.time.temporal.a) pVar).ordinal()];
            if (i2 == 1) {
                i = this.b;
            } else if (i2 == 2) {
                i = this.a;
            } else {
                throw new RuntimeException(d.a("Unsupported field: ", pVar));
            }
            return i;
        }
        return pVar.M(this);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.format.b bVar) {
        if (bVar == j$.time.temporal.q.b) {
            return j$.time.chrono.t.c;
        }
        return super.b(bVar);
    }

    @Override // j$.time.temporal.n
    public final Temporal c(Temporal temporal) {
        if (!j$.time.chrono.m.r(temporal).equals(j$.time.chrono.t.c)) {
            throw new RuntimeException("Adjustment only supported on ISO date-time");
        }
        Temporal i = temporal.i(this.a, j$.time.temporal.a.MONTH_OF_YEAR);
        j$.time.temporal.a aVar = j$.time.temporal.a.DAY_OF_MONTH;
        return i.i(Math.min(i.k(aVar).d, this.b), aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.a == pVar.a && this.b == pVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.a << 6) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(10);
        sb.append("--");
        sb.append(this.a < 10 ? "0" : "");
        sb.append(this.a);
        sb.append(this.b < 10 ? "-0" : "-");
        sb.append(this.b);
        return sb.toString();
    }

    private Object writeReplace() {
        return new v((byte) 13, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
