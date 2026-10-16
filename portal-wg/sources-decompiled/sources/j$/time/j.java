package j$.time;

import androidx.datastore.preferences.PreferencesProto$Value;
import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class j implements Temporal, j$.time.temporal.n, j$.time.chrono.e, Serializable {
    public static final j c = M(h.d, l.e);
    public static final j d = M(h.e, l.f);
    private static final long serialVersionUID = 6207766400415563566L;
    public final h a;
    public final l b;

    @Override // j$.time.chrono.e
    public final j$.time.chrono.j u(b0 b0Var) {
        return e0.F(this, b0Var, null);
    }

    public static j M(h hVar, l lVar) {
        Objects.requireNonNull(hVar, "date");
        Objects.requireNonNull(lVar, "time");
        return new j(hVar, lVar);
    }

    public static j P(long j, int i, b0 b0Var) {
        Objects.requireNonNull(b0Var, "offset");
        long j2 = i;
        j$.time.temporal.a.NANO_OF_SECOND.R(j2);
        return new j(h.Y(Math.floorDiv(j + b0Var.a, 86400)), l.P((((int) Math.floorMod(r5, r7)) * 1000000000) + j2));
    }

    public static j A(j$.time.temporal.m mVar) {
        if (mVar instanceof j) {
            return (j) mVar;
        }
        if (!(mVar instanceof e0)) {
            if (!(mVar instanceof r)) {
                try {
                    return new j(h.F(mVar), l.F(mVar));
                } catch (c e) {
                    throw new RuntimeException("Unable to obtain LocalDateTime from TemporalAccessor: " + mVar + " of type " + mVar.getClass().getName(), e);
                }
            }
            return ((r) mVar).a;
        }
        return ((e0) mVar).a;
    }

    public j(h hVar, l lVar) {
        this.a = hVar;
        this.b = lVar;
    }

    public final j V(h hVar, l lVar) {
        return (this.a == hVar && this.b == lVar) ? this : new j(hVar, lVar);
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
            return ((j$.time.temporal.a) pVar).S() ? this.b.k(pVar) : this.a.k(pVar);
        }
        return pVar.A(this);
    }

    @Override // j$.time.temporal.m
    public final int e(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).S() ? this.b.e(pVar) : this.a.e(pVar);
        }
        return super.e(pVar);
    }

    @Override // j$.time.temporal.m
    public final long g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).S() ? this.b.g(pVar) : this.a.g(pVar);
        }
        return pVar.M(this);
    }

    @Override // j$.time.chrono.e
    public final j$.time.chrono.b m() {
        return this.a;
    }

    @Override // j$.time.chrono.e
    public final l h() {
        return this.b;
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal j(h hVar) {
        return V(hVar, this.b);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public final j i(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (((j$.time.temporal.a) pVar).S()) {
                return V(this.a, this.b.i(j, pVar));
            }
            return V(this.a.i(j, pVar), this.b);
        }
        return (j) pVar.P(this, j);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final j l(long j, j$.time.temporal.r rVar) {
        if (!(rVar instanceof j$.time.temporal.b)) {
            return (j) rVar.A(this, j);
        }
        switch (i.a[((j$.time.temporal.b) rVar).ordinal()]) {
            case 1:
                return T(this.a, 0L, 0L, 0L, j);
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                j V = V(this.a.a0(j / 86400000000L), this.b);
                return V.T(V.a, 0L, 0L, 0L, (j % 86400000000L) * 1000);
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                j V2 = V(this.a.a0(j / 86400000), this.b);
                return V2.T(V2.a, 0L, 0L, 0L, (j % 86400000) * 1000000);
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return S(j);
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return T(this.a, 0L, j, 0L, 0L);
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return T(this.a, j, 0L, 0L, 0L);
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                j V3 = V(this.a.a0(j / 256), this.b);
                return V3.T(V3.a, (j % 256) * 12, 0L, 0L, 0L);
            default:
                return V(this.a.l(j, rVar), this.b);
        }
    }

    public final j S(long j) {
        return T(this.a, 0L, 0L, j, 0L);
    }

    @Override // j$.time.temporal.Temporal
    public final j$.time.chrono.e a(long j, j$.time.temporal.r rVar) {
        return j == Long.MIN_VALUE ? l(Long.MAX_VALUE, rVar).l(1L, rVar) : l(-j, rVar);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal a(long j, j$.time.temporal.r rVar) {
        return j == Long.MIN_VALUE ? l(Long.MAX_VALUE, rVar).l(1L, rVar) : l(-j, rVar);
    }

    public final j T(h hVar, long j, long j2, long j3, long j4) {
        if ((j | j2 | j3 | j4) == 0) {
            return V(hVar, this.b);
        }
        long j5 = 1;
        long X = this.b.X();
        long j6 = ((((j % 24) * 3600000000000L) + ((j2 % 1440) * 60000000000L) + ((j3 % 86400) * 1000000000) + (j4 % 86400000000000L)) * j5) + X;
        long floorDiv = Math.floorDiv(j6, 86400000000000L) + (((j / 24) + (j2 / 1440) + (j3 / 86400) + (j4 / 86400000000000L)) * j5);
        long floorMod = Math.floorMod(j6, 86400000000000L);
        return V(hVar.a0(floorDiv), floorMod == X ? this.b : l.P(floorMod));
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.format.b bVar) {
        if (bVar == j$.time.temporal.q.f) {
            return this.a;
        }
        return super.b(bVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00be, code lost:
    
        if (r0.s(r1) > 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00e4, code lost:
    
        if (r0.T(r8.a) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ee, code lost:
    
        if (r9.b.compareTo(r8.b) <= 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f0, code lost:
    
        r0 = r0.a0(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00fa, code lost:
    
        return r8.a.n(r0, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d5, code lost:
    
        if (r9.b.compareTo(r8.b) >= 0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d7, code lost:
    
        r0 = r0.a0(-1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cb, code lost:
    
        if (r0.H() > r1.H()) goto L33;
     */
    @Override // j$.time.temporal.Temporal
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long n(Temporal temporal, j$.time.temporal.r rVar) {
        long j;
        long j2;
        j A = A(temporal);
        if (!(rVar instanceof j$.time.temporal.b)) {
            return rVar.s(this, A);
        }
        j$.time.temporal.b bVar = (j$.time.temporal.b) rVar;
        if (bVar.compareTo(j$.time.temporal.b.DAYS) < 0) {
            h hVar = this.a;
            h hVar2 = A.a;
            hVar.getClass();
            long H = hVar2.H() - hVar.H();
            if (H == 0) {
                return this.b.n(A.b, rVar);
            }
            long X = A.b.X() - this.b.X();
            if (H > 0) {
                j = H - 1;
                j2 = X + 86400000000000L;
            } else {
                j = H + 1;
                j2 = X - 86400000000000L;
            }
            switch (i.a[bVar.ordinal()]) {
                case 1:
                    j = Math.multiplyExact(j, 86400000000000L);
                    break;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    j = Math.multiplyExact(j, 86400000000L);
                    j2 /= 1000;
                    break;
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    j = Math.multiplyExact(j, 86400000L);
                    j2 /= 1000000;
                    break;
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    j = Math.multiplyExact(j, 86400);
                    j2 /= 1000000000;
                    break;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    j = Math.multiplyExact(j, 1440);
                    j2 /= 60000000000L;
                    break;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    j = Math.multiplyExact(j, 24);
                    j2 /= 3600000000000L;
                    break;
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    j = Math.multiplyExact(j, 2);
                    j2 /= 43200000000000L;
                    break;
            }
            return Math.addExact(j, j2);
        }
        h hVar3 = A.a;
        h hVar4 = this.a;
        if (hVar4 != null) {
            hVar3.getClass();
        }
    }

    @Override // j$.time.chrono.e, java.lang.Comparable
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public final int compareTo(j$.time.chrono.e eVar) {
        if (eVar instanceof j) {
            return s((j) eVar);
        }
        return super.compareTo(eVar);
    }

    public final int s(j jVar) {
        int s = this.a.s(jVar.a);
        return s == 0 ? this.b.compareTo(jVar.b) : s;
    }

    public final boolean F(j$.time.chrono.e eVar) {
        if (eVar instanceof j) {
            return s((j) eVar) < 0;
        }
        long H = this.a.H();
        long H2 = eVar.m().H();
        if (H >= H2) {
            return H == H2 && this.b.X() < eVar.h().X();
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.a.equals(jVar.a) && this.b.equals(jVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }

    public final String toString() {
        return this.a.toString() + "T" + this.b.toString();
    }

    private Object writeReplace() {
        return new v((byte) 5, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
