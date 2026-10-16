package j$.time.chrono;

import androidx.datastore.preferences.PreferencesProto$Value;
import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class r extends d {
    private static final long serialVersionUID = -5207853542612002020L;
    public final transient p a;
    public final transient int b;
    public final transient int c;
    public final transient int d;

    @Override // j$.time.chrono.b
    public final e I(j$.time.l lVar) {
        return new g(this, lVar);
    }

    public r(p pVar, int i, int i2, int i3) {
        pVar.M(i, i2, i3);
        this.a = pVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public r(p pVar, long j) {
        int i = (int) j;
        pVar.A();
        if (i < pVar.e || i >= pVar.f) {
            throw new RuntimeException("Hijrah date out of range");
        }
        int binarySearch = Arrays.binarySearch(pVar.d, i);
        binarySearch = binarySearch < 0 ? (-binarySearch) - 2 : binarySearch;
        int i2 = pVar.g;
        int[] iArr = {(binarySearch + i2) / 12, ((i2 + binarySearch) % 12) + 1, (i - pVar.d[binarySearch]) + 1};
        this.a = pVar;
        this.b = iArr[0];
        this.c = iArr[1];
        this.d = iArr[2];
    }

    @Override // j$.time.chrono.b
    public final m d() {
        return this.a;
    }

    @Override // j$.time.chrono.b
    public final n K() {
        return s.AH;
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.t k(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (f(pVar)) {
                j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
                int i = q.a[aVar.ordinal()];
                if (i == 1) {
                    return j$.time.temporal.t.e(1L, this.a.P(this.b, this.c));
                }
                if (i == 2) {
                    return j$.time.temporal.t.e(1L, this.a.S(this.b, 12));
                }
                if (i == 3) {
                    return j$.time.temporal.t.e(1L, 5L);
                }
                return this.a.z(aVar);
            }
            throw new RuntimeException(j$.time.d.a("Unsupported field: ", pVar));
        }
        return pVar.A(this);
    }

    @Override // j$.time.temporal.m
    public final long g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            switch (q.a[((j$.time.temporal.a) pVar).ordinal()]) {
                case 1:
                    return this.d;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    return S();
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    return ((this.d - 1) / 7) + 1;
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    return ((int) Math.floorMod(H() + 3, 7)) + 1;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    return ((this.d - 1) % 7) + 1;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    return ((S() - 1) % 7) + 1;
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    return H();
                case 8:
                    return ((S() - 1) / 7) + 1;
                case 9:
                    return this.c;
                case 10:
                    return ((this.b * 12) + this.c) - 1;
                case 11:
                    return this.b;
                case 12:
                    return this.b;
                case 13:
                    return this.b <= 1 ? 0 : 1;
                default:
                    throw new RuntimeException(j$.time.d.a("Unsupported field: ", pVar));
            }
        }
        return pVar.M(this);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public final r i(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            this.a.z(aVar).b(j, aVar);
            int i = (int) j;
            switch (q.a[aVar.ordinal()]) {
                case 1:
                    return V(this.b, this.c, i);
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    return F(Math.min(i, this.a.S(this.b, 12)) - S());
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    return F((j - g(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH)) * 7);
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    return F(j - (((int) Math.floorMod(H() + 3, 7)) + 1));
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    return F(j - g(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    return F(j - g(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    return new r(this.a, j);
                case 8:
                    return F((j - g(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR)) * 7);
                case 9:
                    return V(this.b, i, this.d);
                case 10:
                    return M(j - (((this.b * 12) + this.c) - 1));
                case 11:
                    if (this.b < 1) {
                        i = 1 - i;
                    }
                    return V(i, this.c, this.d);
                case 12:
                    return V(i, this.c, this.d);
                case 13:
                    return V(1 - this.b, this.c, this.d);
                default:
                    throw new RuntimeException(j$.time.d.a("Unsupported field: ", pVar));
            }
        }
        return (r) super.i(j, pVar);
    }

    public final r V(int i, int i2, int i3) {
        int P = this.a.P(i, i2);
        if (i3 > P) {
            i3 = P;
        }
        return new r(this.a, i, i2, i3);
    }

    @Override // j$.time.chrono.d
    /* renamed from: R */
    public final b j(j$.time.temporal.n nVar) {
        return (r) super.j(nVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    public final Temporal j(j$.time.h hVar) {
        return (r) super.j(hVar);
    }

    @Override // j$.time.chrono.b
    public final long H() {
        return this.a.M(this.b, this.c, this.d);
    }

    public final int S() {
        return this.a.S(this.b, this.c - 1) + this.d;
    }

    @Override // j$.time.chrono.d
    public final b P(long j) {
        return j == 0 ? this : V(Math.addExact(this.b, (int) j), this.c, this.d);
    }

    @Override // j$.time.chrono.d
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public final r M(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (this.b * 12) + (this.c - 1) + j;
        p pVar = this.a;
        long floorDiv = Math.floorDiv(j2, 12L);
        int i = pVar.g;
        if (floorDiv >= i / 12 && floorDiv <= (((pVar.d.length - 1) + i) / 12) - 1) {
            return V((int) floorDiv, ((int) Math.floorMod(j2, 12L)) + 1, this.d);
        }
        throw new RuntimeException("Invalid Hijrah year: " + floorDiv);
    }

    @Override // j$.time.chrono.d
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public final r F(long j) {
        return new r(this.a, H() + j);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.Temporal
    public final b l(long j, j$.time.temporal.r rVar) {
        return (r) super.l(j, rVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    public final Temporal l(long j, j$.time.temporal.r rVar) {
        return (r) super.l(j, rVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    public final b a(long j, j$.time.temporal.r rVar) {
        return (r) super.a(j, rVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    public final Temporal a(long j, j$.time.temporal.r rVar) {
        return (r) super.a(j, rVar);
    }

    @Override // j$.time.chrono.d
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.b == rVar.b && this.c == rVar.c && this.d == rVar.d && this.a.equals(rVar.a)) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final int hashCode() {
        int i = this.b;
        int i2 = this.c;
        int i3 = this.d;
        this.a.getClass();
        return (((i << 11) + (i2 << 6)) + i3) ^ ((i & (-2048)) ^ 2100100019);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new f0((byte) 6, this);
    }
}
