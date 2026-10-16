package j$.time.chrono;

import androidx.datastore.preferences.PreferencesProto$Value;
import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class g implements e, Temporal, j$.time.temporal.n, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;
    public final transient b a;
    public final transient j$.time.l b;

    public static g s(m mVar, Temporal temporal) {
        g gVar = (g) temporal;
        if (mVar.equals(gVar.d())) {
            return gVar;
        }
        throw new ClassCastException("Chronology mismatch, required: " + mVar.q() + ", actual: " + gVar.d().q());
    }

    public g(b bVar, j$.time.l lVar) {
        Objects.requireNonNull(lVar, "time");
        this.a = bVar;
        this.b = lVar;
    }

    public final g P(Temporal temporal, j$.time.l lVar) {
        b bVar = this.a;
        return (bVar == temporal && this.b == lVar) ? this : new g(d.s(bVar.d(), temporal), lVar);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }

    @Override // j$.time.chrono.e
    public final b m() {
        return this.a;
    }

    public final String toString() {
        return this.a.toString() + "T" + this.b.toString();
    }

    @Override // j$.time.chrono.e
    public final j$.time.l h() {
        return this.b;
    }

    @Override // j$.time.temporal.m
    public final boolean f(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar != null && pVar.s(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        return aVar.isDateBased() || aVar.S();
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.t k(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return (((j$.time.temporal.a) pVar).S() ? this.b : this.a).k(pVar);
        }
        return pVar.A(this);
    }

    @Override // j$.time.temporal.m
    public final int e(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).S() ? this.b.e(pVar) : this.a.e(pVar);
        }
        return k(pVar).a(g(pVar), pVar);
    }

    @Override // j$.time.temporal.m
    public final long g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).S() ? this.b.g(pVar) : this.a.g(pVar);
        }
        return pVar.M(this);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal j(j$.time.h hVar) {
        return P(hVar, this.b);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public final g i(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (((j$.time.temporal.a) pVar).S()) {
                return P(this.a, this.b.i(j, pVar));
            }
            return P(this.a.i(j, pVar), this.b);
        }
        return s(this.a.d(), pVar.P(this, j));
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public final g l(long j, j$.time.temporal.r rVar) {
        if (!(rVar instanceof j$.time.temporal.b)) {
            return s(this.a.d(), rVar.A(this, j));
        }
        switch (f.a[((j$.time.temporal.b) rVar).ordinal()]) {
            case 1:
                return F(this.a, 0L, 0L, 0L, j);
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                g P = P(this.a.l(j / 86400000000L, (j$.time.temporal.r) j$.time.temporal.b.DAYS), this.b);
                return P.F(P.a, 0L, 0L, 0L, (j % 86400000000L) * 1000);
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                g P2 = P(this.a.l(j / 86400000, (j$.time.temporal.r) j$.time.temporal.b.DAYS), this.b);
                return P2.F(P2.a, 0L, 0L, 0L, (j % 86400000) * 1000000);
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return F(this.a, 0L, 0L, j, 0L);
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return F(this.a, 0L, j, 0L, 0L);
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return F(this.a, j, 0L, 0L, 0L);
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                g P3 = P(this.a.l(j / 256, (j$.time.temporal.r) j$.time.temporal.b.DAYS), this.b);
                return P3.F(P3.a, (j % 256) * 12, 0L, 0L, 0L);
            default:
                return P(this.a.l(j, rVar), this.b);
        }
    }

    public final g F(b bVar, long j, long j2, long j3, long j4) {
        if ((j | j2 | j3 | j4) == 0) {
            return P(bVar, this.b);
        }
        long j5 = j / 24;
        long j6 = ((j % 24) * 3600000000000L) + ((j2 % 1440) * 60000000000L) + ((j3 % 86400) * 1000000000) + (j4 % 86400000000000L);
        long X = this.b.X();
        long j7 = j6 + X;
        long floorDiv = Math.floorDiv(j7, 86400000000000L) + j5 + (j2 / 1440) + (j3 / 86400) + (j4 / 86400000000000L);
        long floorMod = Math.floorMod(j7, 86400000000000L);
        return P(bVar.l(floorDiv, (j$.time.temporal.r) j$.time.temporal.b.DAYS), floorMod == X ? this.b : j$.time.l.P(floorMod));
    }

    @Override // j$.time.chrono.e
    public final j u(j$.time.b0 b0Var) {
        return l.A(b0Var, null, this);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, j$.time.temporal.r rVar) {
        Objects.requireNonNull(temporal, "endExclusive");
        e J = d().J(temporal);
        if (!(rVar instanceof j$.time.temporal.b)) {
            Objects.requireNonNull(rVar, "unit");
            return rVar.s(this, J);
        }
        j$.time.temporal.b bVar = (j$.time.temporal.b) rVar;
        j$.time.temporal.b bVar2 = j$.time.temporal.b.DAYS;
        if (bVar.compareTo(bVar2) >= 0) {
            b m = J.m();
            if (J.h().compareTo(this.b) < 0) {
                m = m.a(1L, (j$.time.temporal.r) bVar2);
            }
            return this.a.n(m, rVar);
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
        long g = J.g(aVar) - this.a.g(aVar);
        switch (f.a[bVar.ordinal()]) {
            case 1:
                g = Math.multiplyExact(g, 86400000000000L);
                break;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                g = Math.multiplyExact(g, 86400000000L);
                break;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                g = Math.multiplyExact(g, 86400000L);
                break;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                g = Math.multiplyExact(g, 86400);
                break;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                g = Math.multiplyExact(g, 1440);
                break;
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                g = Math.multiplyExact(g, 24);
                break;
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                g = Math.multiplyExact(g, 2);
                break;
        }
        return Math.addExact(g, this.b.n(J.h(), rVar));
    }

    private Object writeReplace() {
        return new f0((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && compareTo((e) obj) == 0;
    }
}
