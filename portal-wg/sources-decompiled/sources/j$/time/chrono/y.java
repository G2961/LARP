package j$.time.chrono;

import androidx.datastore.preferences.PreferencesProto$Value;
import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* loaded from: classes2.dex */
public final class y extends d {
    public static final j$.time.h d = j$.time.h.X(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;
    public final transient j$.time.h a;
    public final transient z b;
    public final transient int c;

    @Override // j$.time.chrono.b
    public final e I(j$.time.l lVar) {
        return new g(this, lVar);
    }

    public y(j$.time.h hVar) {
        if (hVar.T(d)) {
            throw new RuntimeException("JapaneseDate before Meiji 6 is not supported");
        }
        z q = z.q(hVar);
        this.b = q;
        this.c = (hVar.a - q.b.a) + 1;
        this.a = hVar;
    }

    @Override // j$.time.chrono.b
    public final m d() {
        return w.c;
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final int hashCode() {
        w.c.getClass();
        return this.a.hashCode() ^ (-688086063);
    }

    @Override // j$.time.chrono.b
    public final n K() {
        return this.b;
    }

    @Override // j$.time.chrono.b, j$.time.temporal.m
    public final boolean f(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH || pVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR || pVar == j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH || pVar == j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).isDateBased();
        }
        return pVar != null && pVar.s(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    @Override // j$.time.temporal.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final j$.time.temporal.t k(j$.time.temporal.p pVar) {
        int i;
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.A(this);
        }
        if (!f(pVar)) {
            throw new RuntimeException(j$.time.d.a("Unsupported field: ", pVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        int i2 = x.a[aVar.ordinal()];
        if (i2 == 1) {
            return j$.time.temporal.t.e(1L, this.a.V());
        }
        if (i2 != 2) {
            if (i2 != 3) {
                return w.c.z(aVar);
            }
            z zVar = this.b;
            int i3 = zVar.b.a;
            return zVar.r() != null ? j$.time.temporal.t.e(1L, (r6.b.a - i3) + 1) : j$.time.temporal.t.e(1L, 999999999 - i3);
        }
        z r = this.b.r();
        if (r != null) {
            j$.time.h hVar = r.b;
            if (hVar.a == this.a.a) {
                i = hVar.R() - 1;
                if (this.c == 1) {
                    i -= this.b.b.R() - 1;
                }
                return j$.time.temporal.t.e(1L, i);
            }
        }
        i = this.a.U() ? 366 : 365;
        if (this.c == 1) {
        }
        return j$.time.temporal.t.e(1L, i);
    }

    @Override // j$.time.temporal.m
    public final long g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            switch (x.a[((j$.time.temporal.a) pVar).ordinal()]) {
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    if (this.c == 1) {
                        return (this.a.R() - this.b.b.R()) + 1;
                    }
                    return this.a.R();
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    return this.c;
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    throw new RuntimeException(j$.time.d.a("Unsupported field: ", pVar));
                case 8:
                    return this.b.a;
                default:
                    return this.a.g(pVar);
            }
        }
        return pVar.M(this);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public final y i(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            if (g(aVar) == j) {
                return this;
            }
            int[] iArr = x.a;
            int i = iArr[aVar.ordinal()];
            if (i == 3 || i == 8 || i == 9) {
                int a = w.c.z(aVar).a(j, aVar);
                int i2 = iArr[aVar.ordinal()];
                if (i2 == 3) {
                    return U(this.b, a);
                }
                if (i2 == 8) {
                    return U(z.s(a), this.c);
                }
                if (i2 == 9) {
                    return T(this.a.h0(a));
                }
            }
            return T(this.a.i(j, pVar));
        }
        return (y) super.i(j, pVar);
    }

    @Override // j$.time.chrono.d
    /* renamed from: R */
    public final b j(j$.time.temporal.n nVar) {
        return (y) super.j(nVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    public final Temporal j(j$.time.h hVar) {
        return (y) super.j(hVar);
    }

    public final y U(z zVar, int i) {
        w.c.getClass();
        if (zVar == null) {
            throw new ClassCastException("Era must be JapaneseEra");
        }
        int i2 = zVar.b.a;
        int i3 = (i2 + i) - 1;
        if (i != 1 && (i3 < -999999999 || i3 > 999999999 || i3 < i2 || zVar != z.q(j$.time.h.X(i3, 1, 1)))) {
            throw new RuntimeException("Invalid yearOfEra value");
        }
        return T(this.a.h0(i3));
    }

    @Override // j$.time.chrono.d
    public final b P(long j) {
        return T(this.a.c0(j));
    }

    @Override // j$.time.chrono.d
    public final b M(long j) {
        return T(this.a.b0(j));
    }

    @Override // j$.time.chrono.d
    public final b F(long j) {
        return T(this.a.a0(j));
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.Temporal
    public final b l(long j, j$.time.temporal.r rVar) {
        return (y) super.l(j, rVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    public final Temporal l(long j, j$.time.temporal.r rVar) {
        return (y) super.l(j, rVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    public final b a(long j, j$.time.temporal.r rVar) {
        return (y) super.a(j, rVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    public final Temporal a(long j, j$.time.temporal.r rVar) {
        return (y) super.a(j, rVar);
    }

    public final y T(j$.time.h hVar) {
        return hVar.equals(this.a) ? this : new y(hVar);
    }

    @Override // j$.time.chrono.b
    public final long H() {
        return this.a.H();
    }

    @Override // j$.time.chrono.d
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y) {
            return this.a.equals(((y) obj).a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new f0((byte) 4, this);
    }
}
