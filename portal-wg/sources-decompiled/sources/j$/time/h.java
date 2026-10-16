package j$.time;

import androidx.datastore.preferences.PreferencesProto$Value;
import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class h implements Temporal, j$.time.temporal.n, j$.time.chrono.b, Serializable {
    public static final h d = X(-999999999, 1, 1);
    public static final h e = X(999999999, 12, 31);
    private static final long serialVersionUID = 2942565459149668126L;
    public final int a;
    public final short b;
    public final short c;

    static {
        X(1970, 1, 1);
    }

    public static h X(int i, int i2, int i3) {
        j$.time.temporal.a.YEAR.R(i);
        j$.time.temporal.a.MONTH_OF_YEAR.R(i2);
        j$.time.temporal.a.DAY_OF_MONTH.R(i3);
        return A(i, i2, i3);
    }

    public static h Y(long j) {
        long j2;
        j$.time.temporal.a.EPOCH_DAY.R(j);
        long j3 = 719468 + j;
        if (j3 < 0) {
            long j4 = ((j + 719469) / 146097) - 1;
            j2 = j4 * 400;
            j3 += (-j4) * 146097;
        } else {
            j2 = 0;
        }
        long j5 = ((j3 * 400) + 591) / 146097;
        long j6 = j3 - ((j5 / 400) + (((j5 / 4) + (j5 * 365)) - (j5 / 100)));
        if (j6 < 0) {
            j5--;
            j6 = j3 - ((j5 / 400) + (((j5 / 4) + (365 * j5)) - (j5 / 100)));
        }
        int i = (int) j6;
        int i2 = ((i * 5) + 2) / 153;
        int i3 = ((i2 + 2) % 12) + 1;
        int i4 = (i - (((i2 * 306) + 5) / 10)) + 1;
        long j7 = j5 + j2 + (i2 / 10);
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return new h(aVar.b.a(j7, aVar), i3, i4);
    }

    public static h F(j$.time.temporal.m mVar) {
        Objects.requireNonNull(mVar, "temporal");
        h hVar = (h) mVar.b(j$.time.temporal.q.f);
        if (hVar != null) {
            return hVar;
        }
        throw new RuntimeException("Unable to obtain LocalDate from TemporalAccessor: " + mVar + " of type " + mVar.getClass().getName());
    }

    public static h A(int i, int i2, int i3) {
        int i4 = 28;
        if (i3 > 28) {
            if (i2 != 2) {
                i4 = (i2 == 4 || i2 == 6 || i2 == 9 || i2 == 11) ? 30 : 31;
            } else {
                j$.time.chrono.t.c.getClass();
                if (j$.time.chrono.t.A(i)) {
                    i4 = 29;
                }
            }
            if (i3 > i4) {
                if (i3 == 29) {
                    throw new RuntimeException("Invalid date 'February 29' as '" + i + "' is not a leap year");
                }
                throw new RuntimeException("Invalid date '" + n.M(i2).name() + " " + i3 + "'");
            }
        }
        return new h(i, i2, i3);
    }

    public static h d0(int i, int i2, int i3) {
        if (i2 == 2) {
            j$.time.chrono.t.c.getClass();
            i3 = Math.min(i3, j$.time.chrono.t.A((long) i) ? 29 : 28);
        } else if (i2 == 4 || i2 == 6 || i2 == 9 || i2 == 11) {
            i3 = Math.min(i3, 30);
        }
        return new h(i, i2, i3);
    }

    public h(int i, int i2, int i3) {
        this.a = i;
        this.b = (short) i2;
        this.c = (short) i3;
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.t k(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            if (aVar.isDateBased()) {
                int i = g.a[aVar.ordinal()];
                if (i == 1) {
                    return j$.time.temporal.t.e(1L, V());
                }
                if (i == 2) {
                    return j$.time.temporal.t.e(1L, U() ? 366 : 365);
                }
                if (i == 3) {
                    return j$.time.temporal.t.e(1L, (n.M(this.b) != n.FEBRUARY || U()) ? 5L : 4L);
                }
                if (i != 4) {
                    return aVar.b;
                }
                return this.a <= 0 ? j$.time.temporal.t.e(1L, 1000000000L) : j$.time.temporal.t.e(1L, 999999999L);
            }
            throw new RuntimeException(d.a("Unsupported field: ", pVar));
        }
        return pVar.A(this);
    }

    @Override // j$.time.temporal.m
    public final int e(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return M(pVar);
        }
        return super.e(pVar);
    }

    @Override // j$.time.temporal.m
    public final long g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar == j$.time.temporal.a.EPOCH_DAY) {
                return H();
            }
            if (pVar == j$.time.temporal.a.PROLEPTIC_MONTH) {
                return S();
            }
            return M(pVar);
        }
        return pVar.M(this);
    }

    public final int M(j$.time.temporal.p pVar) {
        switch (g.a[((j$.time.temporal.a) pVar).ordinal()]) {
            case 1:
                return this.c;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return R();
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return ((this.c - 1) / 7) + 1;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                int i = this.a;
                return i >= 1 ? i : 1 - i;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return P().getValue();
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((this.c - 1) % 7) + 1;
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((R() - 1) % 7) + 1;
            case 8:
                throw new RuntimeException("Invalid field 'EpochDay' for get() method, use getLong() instead");
            case 9:
                return ((R() - 1) / 7) + 1;
            case 10:
                return this.b;
            case 11:
                throw new RuntimeException("Invalid field 'ProlepticMonth' for get() method, use getLong() instead");
            case 12:
                return this.a;
            case 13:
                return this.a >= 1 ? 1 : 0;
            default:
                throw new RuntimeException(d.a("Unsupported field: ", pVar));
        }
    }

    public final long S() {
        return ((this.a * 12) + this.b) - 1;
    }

    @Override // j$.time.chrono.b
    public final j$.time.chrono.m d() {
        return j$.time.chrono.t.c;
    }

    public final int R() {
        return (n.M(this.b).s(U()) + this.c) - 1;
    }

    public final e P() {
        return e.s(((int) Math.floorMod(H() + 3, 7)) + 1);
    }

    public final boolean U() {
        j$.time.chrono.t tVar = j$.time.chrono.t.c;
        long j = this.a;
        tVar.getClass();
        return j$.time.chrono.t.A(j);
    }

    public final int V() {
        short s = this.b;
        return s != 2 ? (s == 4 || s == 6 || s == 9 || s == 11) ? 30 : 31 : U() ? 29 : 28;
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: f0, reason: merged with bridge method [inline-methods] */
    public final h j(j$.time.temporal.n nVar) {
        if (nVar instanceof h) {
            return (h) nVar;
        }
        return (h) nVar.c(this);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public final h i(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            aVar.R(j);
            switch (g.a[aVar.ordinal()]) {
                case 1:
                    int i = (int) j;
                    if (this.c != i) {
                        return X(this.a, this.b, i);
                    }
                    return this;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    return g0((int) j);
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    return a0(Math.multiplyExact(j - g(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH), 7));
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    if (this.a < 1) {
                        j = 1 - j;
                    }
                    return h0((int) j);
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    return a0(j - P().getValue());
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    return a0(j - g(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    return a0(j - g(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
                case 8:
                    return Y(j);
                case 9:
                    return a0(Math.multiplyExact(j - g(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR), 7));
                case 10:
                    int i2 = (int) j;
                    if (this.b != i2) {
                        j$.time.temporal.a.MONTH_OF_YEAR.R(i2);
                        return d0(this.a, i2, this.c);
                    }
                    return this;
                case 11:
                    return b0(j - S());
                case 12:
                    return h0((int) j);
                case 13:
                    if (g(j$.time.temporal.a.ERA) != j) {
                        return h0(1 - this.a);
                    }
                    return this;
                default:
                    throw new RuntimeException(d.a("Unsupported field: ", pVar));
            }
        }
        return (h) pVar.P(this, j);
    }

    public final h h0(int i) {
        if (this.a == i) {
            return this;
        }
        j$.time.temporal.a.YEAR.R(i);
        return d0(i, this.b, this.c);
    }

    public final h g0(int i) {
        if (R() == i) {
            return this;
        }
        int i2 = this.a;
        long j = i2;
        j$.time.temporal.a.YEAR.R(j);
        j$.time.temporal.a.DAY_OF_YEAR.R(i);
        j$.time.chrono.t.c.getClass();
        boolean A = j$.time.chrono.t.A(j);
        if (i == 366 && !A) {
            throw new RuntimeException("Invalid date 'DayOfYear 366' as '" + i2 + "' is not a leap year");
        }
        n M = n.M(((i - 1) / 31) + 1);
        if (i > (M.A(A) + M.s(A)) - 1) {
            M = n.a[((((int) 1) + 12) + M.ordinal()) % 12];
        }
        return new h(i2, M.getValue(), (i - M.s(A)) + 1);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public final h l(long j, j$.time.temporal.r rVar) {
        if (!(rVar instanceof j$.time.temporal.b)) {
            return (h) rVar.A(this, j);
        }
        switch (g.b[((j$.time.temporal.b) rVar).ordinal()]) {
            case 1:
                return a0(j);
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return a0(Math.multiplyExact(j, 7));
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return b0(j);
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return c0(j);
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return c0(Math.multiplyExact(j, 10));
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return c0(Math.multiplyExact(j, 100));
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                return c0(Math.multiplyExact(j, 1000));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return i(Math.addExact(g(aVar), j), aVar);
            default:
                throw new RuntimeException("Unsupported unit: " + rVar);
        }
    }

    public final h c0(long j) {
        if (j == 0) {
            return this;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return d0(aVar.b.a(this.a + j, aVar), this.b, this.c);
    }

    public final h b0(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (this.a * 12) + (this.b - 1) + j;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        long j3 = 12;
        return d0(aVar.b.a(Math.floorDiv(j2, j3), aVar), ((int) Math.floorMod(j2, j3)) + 1, this.c);
    }

    public final h a0(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = this.c + j;
        if (j2 > 0) {
            if (j2 <= 28) {
                return new h(this.a, this.b, (int) j2);
            }
            if (j2 <= 59) {
                long V = V();
                if (j2 <= V) {
                    return new h(this.a, this.b, (int) j2);
                }
                short s = this.b;
                if (s < 12) {
                    return new h(this.a, s + 1, (int) (j2 - V));
                }
                j$.time.temporal.a.YEAR.R(this.a + 1);
                return new h(this.a + 1, 1, (int) (j2 - V));
            }
        }
        return Y(Math.addExact(H(), j));
    }

    @Override // j$.time.temporal.Temporal
    public final j$.time.chrono.b a(long j, j$.time.temporal.r rVar) {
        return l(-1L, rVar);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal a(long j, j$.time.temporal.r rVar) {
        return j == Long.MIN_VALUE ? l(Long.MAX_VALUE, rVar).l(1L, rVar) : l(-j, rVar);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.format.b bVar) {
        return bVar == j$.time.temporal.q.f ? this : super.b(bVar);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, j$.time.temporal.r rVar) {
        h F = F(temporal);
        if (!(rVar instanceof j$.time.temporal.b)) {
            return rVar.s(this, F);
        }
        switch (g.b[((j$.time.temporal.b) rVar).ordinal()]) {
            case 1:
                return F.H() - H();
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return (F.H() - H()) / 7;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return W(F);
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return W(F) / 12;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return W(F) / 120;
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return W(F) / 1200;
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                return W(F) / 12000;
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return F.g(aVar) - g(aVar);
            default:
                throw new RuntimeException("Unsupported unit: " + rVar);
        }
    }

    public final long W(h hVar) {
        return (((hVar.S() * 32) + hVar.c) - ((S() * 32) + this.c)) / 32;
    }

    @Override // j$.time.chrono.b
    public final j$.time.chrono.e I(l lVar) {
        return j.M(this, lVar);
    }

    @Override // j$.time.chrono.b
    public final long H() {
        long j = this.a;
        long j2 = this.b;
        long j3 = 365 * j;
        long j4 = (((367 * j2) - 362) / 12) + (j >= 0 ? ((j + 399) / 400) + (((3 + j) / 4) - ((99 + j) / 100)) + j3 : j3 - ((j / (-400)) + ((j / (-4)) - (j / (-100))))) + (this.c - 1);
        if (j2 > 2) {
            j4 = !U() ? j4 - 2 : j4 - 1;
        }
        return j4 - 719528;
    }

    @Override // j$.time.chrono.b, java.lang.Comparable
    /* renamed from: O */
    public final int compareTo(j$.time.chrono.b bVar) {
        if (bVar instanceof h) {
            return s((h) bVar);
        }
        return super.compareTo(bVar);
    }

    public final int s(h hVar) {
        int i = this.a - hVar.a;
        if (i != 0) {
            return i;
        }
        int i2 = this.b - hVar.b;
        return i2 == 0 ? this.c - hVar.c : i2;
    }

    public final boolean T(j$.time.chrono.b bVar) {
        return bVar instanceof h ? s((h) bVar) < 0 : H() < bVar.H();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && s((h) obj) == 0;
    }

    @Override // j$.time.chrono.b
    public final int hashCode() {
        int i = this.a;
        return (((i << 11) + (this.b << 6)) + this.c) ^ (i & (-2048));
    }

    @Override // j$.time.chrono.b
    public final String toString() {
        int i = this.a;
        short s = this.b;
        short s2 = this.c;
        int abs = Math.abs(i);
        StringBuilder sb = new StringBuilder(10);
        if (abs >= 1000) {
            if (i > 9999) {
                sb.append('+');
            }
            sb.append(i);
        } else if (i < 0) {
            sb.append(i - 10000);
            sb.deleteCharAt(1);
        } else {
            sb.append(i + 10000);
            sb.deleteCharAt(0);
        }
        sb.append(s < 10 ? "-0" : "-");
        sb.append((int) s);
        sb.append(s2 < 10 ? "-0" : "-");
        sb.append((int) s2);
        return sb.toString();
    }

    private Object writeReplace() {
        return new v((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
