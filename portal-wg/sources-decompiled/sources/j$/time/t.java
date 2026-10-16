package j$.time;

import androidx.datastore.preferences.PreferencesProto$Value;
import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class t implements Temporal, j$.time.temporal.n, Comparable, Serializable {
    public static final /* synthetic */ int c = 0;
    private static final long serialVersionUID = 7264499704384272492L;
    public final l a;
    public final b0 b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        t tVar = (t) obj;
        if (this.b.equals(tVar.b)) {
            return this.a.compareTo(tVar.a);
        }
        int compare = Long.compare(A(), tVar.A());
        return compare == 0 ? this.a.compareTo(tVar.a) : compare;
    }

    static {
        l lVar = l.e;
        b0 b0Var = b0.g;
        lVar.getClass();
        new t(lVar, b0Var);
        l lVar2 = l.f;
        b0 b0Var2 = b0.f;
        lVar2.getClass();
        new t(lVar2, b0Var2);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, j$.time.temporal.r rVar) {
        t tVar;
        if (temporal instanceof t) {
            tVar = (t) temporal;
        } else {
            try {
                tVar = new t(l.F(temporal), b0.R(temporal));
            } catch (c e) {
                throw new RuntimeException("Unable to obtain OffsetTime from TemporalAccessor: " + temporal + " of type " + temporal.getClass().getName(), e);
            }
        }
        if (rVar instanceof j$.time.temporal.b) {
            long A = tVar.A() - A();
            switch (s.a[((j$.time.temporal.b) rVar).ordinal()]) {
                case 1:
                    return A;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    return A / 1000;
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    return A / 1000000;
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    return A / 1000000000;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    return A / 60000000000L;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    return A / 3600000000000L;
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    return A / 43200000000000L;
                default:
                    throw new RuntimeException("Unsupported unit: " + rVar);
            }
        }
        return rVar.s(this, tVar);
    }

    public t(l lVar, b0 b0Var) {
        Objects.requireNonNull(lVar, "time");
        this.a = lVar;
        Objects.requireNonNull(b0Var, "offset");
        this.b = b0Var;
    }

    public final t F(l lVar, b0 b0Var) {
        return (this.a == lVar && this.b.equals(b0Var)) ? this : new t(lVar, b0Var);
    }

    @Override // j$.time.temporal.m
    public final boolean f(j$.time.temporal.p pVar) {
        return pVar instanceof j$.time.temporal.a ? ((j$.time.temporal.a) pVar).S() || pVar == j$.time.temporal.a.OFFSET_SECONDS : pVar != null && pVar.s(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.t k(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar != j$.time.temporal.a.OFFSET_SECONDS) {
                return this.a.k(pVar);
            }
            return ((j$.time.temporal.a) pVar).b;
        }
        return pVar.A(this);
    }

    @Override // j$.time.temporal.m
    public final long g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return this.b.a;
            }
            return this.a.g(pVar);
        }
        return pVar.M(this);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal j(h hVar) {
        return (t) hVar.c(this);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal i(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar == j$.time.temporal.a.OFFSET_SECONDS) {
                j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
                return F(this.a, b0.U(aVar.b.a(j, aVar)));
            }
            return F(this.a.i(j, pVar), this.b);
        }
        return (t) pVar.P(this, j);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final t l(long j, j$.time.temporal.r rVar) {
        if (rVar instanceof j$.time.temporal.b) {
            return F(this.a.l(j, rVar), this.b);
        }
        return (t) rVar.A(this, j);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal a(long j, j$.time.temporal.r rVar) {
        return j == Long.MIN_VALUE ? l(Long.MAX_VALUE, rVar).l(1L, rVar) : l(-j, rVar);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.format.b bVar) {
        if (bVar == j$.time.temporal.q.d || bVar == j$.time.temporal.q.e) {
            return this.b;
        }
        if (((bVar == j$.time.temporal.q.a) || (bVar == j$.time.temporal.q.b)) || bVar == j$.time.temporal.q.f) {
            return null;
        }
        if (bVar == j$.time.temporal.q.g) {
            return this.a;
        }
        if (bVar == j$.time.temporal.q.c) {
            return j$.time.temporal.b.NANOS;
        }
        return bVar.a(this);
    }

    @Override // j$.time.temporal.n
    public final Temporal c(Temporal temporal) {
        return temporal.i(this.a.X(), j$.time.temporal.a.NANO_OF_DAY).i(this.b.a, j$.time.temporal.a.OFFSET_SECONDS);
    }

    public final long A() {
        return this.a.X() - (this.b.a * 1000000000);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.a.equals(tVar.a) && this.b.equals(tVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ this.b.a;
    }

    public final String toString() {
        return this.a.toString() + this.b.b;
    }

    private Object writeReplace() {
        return new v((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
