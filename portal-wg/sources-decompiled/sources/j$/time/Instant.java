package j$.time;

import androidx.datastore.preferences.PreferencesProto$Value;
import j$.time.temporal.Temporal;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class Instant implements Temporal, j$.time.temporal.n, Comparable<Instant>, Serializable {
    public static final Instant EPOCH = new Instant(0, 0);
    private static final long serialVersionUID = -665713676816604388L;
    public final long a;
    public final int b;

    public static Instant now() {
        a.b.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        long j = 1000;
        return s(Math.floorDiv(currentTimeMillis, j), ((int) Math.floorMod(currentTimeMillis, j)) * 1000000);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Instant instant) {
        Instant instant2 = instant;
        int compare = Long.compare(this.a, instant2.a);
        return compare != 0 ? compare : this.b - instant2.b;
    }

    static {
        F(-31557014167219200L, 0L);
        F(31556889864403199L, 999999999L);
    }

    public static Instant F(long j, long j2) {
        return s(Math.addExact(j, Math.floorDiv(j2, 1000000000L)), (int) Math.floorMod(j2, 1000000000L));
    }

    public static Instant A(j$.time.temporal.m mVar) {
        if (mVar instanceof Instant) {
            return (Instant) mVar;
        }
        Objects.requireNonNull(mVar, "temporal");
        try {
            return F(mVar.g(j$.time.temporal.a.INSTANT_SECONDS), mVar.e(j$.time.temporal.a.NANO_OF_SECOND));
        } catch (c e) {
            throw new RuntimeException("Unable to obtain Instant from TemporalAccessor: " + mVar + " of type " + mVar.getClass().getName(), e);
        }
    }

    public static Instant s(long j, int i) {
        if ((i | j) == 0) {
            return EPOCH;
        }
        if (j < -31557014167219200L || j > 31556889864403199L) {
            throw new RuntimeException("Instant exceeds minimum or maximum instant");
        }
        return new Instant(j, i);
    }

    public Instant(long j, int i) {
        this.a = j;
        this.b = i;
    }

    @Override // j$.time.temporal.m
    public final boolean f(j$.time.temporal.p pVar) {
        return pVar instanceof j$.time.temporal.a ? pVar == j$.time.temporal.a.INSTANT_SECONDS || pVar == j$.time.temporal.a.NANO_OF_SECOND || pVar == j$.time.temporal.a.MICRO_OF_SECOND || pVar == j$.time.temporal.a.MILLI_OF_SECOND : pVar != null && pVar.s(this);
    }

    @Override // j$.time.temporal.m
    public final int e(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i = f.a[((j$.time.temporal.a) pVar).ordinal()];
            if (i == 1) {
                return this.b;
            }
            if (i == 2) {
                return this.b / 1000;
            }
            if (i == 3) {
                return this.b / 1000000;
            }
            if (i == 4) {
                j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
                aVar.b.a(this.a, aVar);
            }
            throw new RuntimeException(d.a("Unsupported field: ", pVar));
        }
        return super.k(pVar).a(pVar.M(this), pVar);
    }

    @Override // j$.time.temporal.m
    public final long g(j$.time.temporal.p pVar) {
        int i;
        if (pVar instanceof j$.time.temporal.a) {
            int i2 = f.a[((j$.time.temporal.a) pVar).ordinal()];
            if (i2 == 1) {
                i = this.b;
            } else if (i2 == 2) {
                i = this.b / 1000;
            } else {
                if (i2 != 3) {
                    if (i2 == 4) {
                        return this.a;
                    }
                    throw new RuntimeException(d.a("Unsupported field: ", pVar));
                }
                i = this.b / 1000000;
            }
            return i;
        }
        return pVar.M(this);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal j(h hVar) {
        return (Instant) hVar.c(this);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal i(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            aVar.R(j);
            int i = f.a[aVar.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    int i2 = ((int) j) * 1000;
                    if (i2 != this.b) {
                        return s(this.a, i2);
                    }
                } else if (i == 3) {
                    int i3 = ((int) j) * 1000000;
                    if (i3 != this.b) {
                        return s(this.a, i3);
                    }
                } else {
                    if (i != 4) {
                        throw new RuntimeException(d.a("Unsupported field: ", pVar));
                    }
                    if (j != this.a) {
                        return s(j, this.b);
                    }
                }
            } else if (j != this.b) {
                return s(this.a, (int) j);
            }
            return this;
        }
        return (Instant) pVar.P(this, j);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public final Instant l(long j, j$.time.temporal.r rVar) {
        if (!(rVar instanceof j$.time.temporal.b)) {
            return (Instant) rVar.A(this, j);
        }
        switch (f.b[((j$.time.temporal.b) rVar).ordinal()]) {
            case 1:
                return M(0L, j);
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return M(j / 1000000, (j % 1000000) * 1000);
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return M(j / 1000, (j % 1000) * 1000000);
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return M(j, 0L);
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return M(Math.multiplyExact(j, 60), 0L);
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return M(Math.multiplyExact(j, 3600), 0L);
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                return M(Math.multiplyExact(j, 43200), 0L);
            case 8:
                return M(Math.multiplyExact(j, 86400), 0L);
            default:
                throw new RuntimeException("Unsupported unit: " + rVar);
        }
    }

    public final Instant M(long j, long j2) {
        if ((j | j2) == 0) {
            return this;
        }
        return F(Math.addExact(Math.addExact(this.a, j), j2 / 1000000000), this.b + (j2 % 1000000000));
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal a(long j, j$.time.temporal.r rVar) {
        return j == Long.MIN_VALUE ? l(Long.MAX_VALUE, rVar).l(1L, rVar) : l(-j, rVar);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.format.b bVar) {
        if (bVar == j$.time.temporal.q.c) {
            return j$.time.temporal.b.NANOS;
        }
        if (bVar == j$.time.temporal.q.b || bVar == j$.time.temporal.q.a || bVar == j$.time.temporal.q.e || bVar == j$.time.temporal.q.d || bVar == j$.time.temporal.q.f || bVar == j$.time.temporal.q.g) {
            return null;
        }
        return bVar.a(this);
    }

    @Override // j$.time.temporal.n
    public final Temporal c(Temporal temporal) {
        return temporal.i(this.a, j$.time.temporal.a.INSTANT_SECONDS).i(this.b, j$.time.temporal.a.NANO_OF_SECOND);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, j$.time.temporal.r rVar) {
        Instant A = A(temporal);
        if (!(rVar instanceof j$.time.temporal.b)) {
            return rVar.s(this, A);
        }
        switch (f.b[((j$.time.temporal.b) rVar).ordinal()]) {
            case 1:
                return Math.addExact(Math.multiplyExact(Math.subtractExact(A.a, this.a), 1000000000L), A.b - this.b);
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return Math.addExact(Math.multiplyExact(Math.subtractExact(A.a, this.a), 1000000000L), A.b - this.b) / 1000;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return Math.subtractExact(A.S(), S());
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return R(A);
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return R(A) / 60;
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return R(A) / 3600;
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                return R(A) / 43200;
            case 8:
                return R(A) / 86400;
            default:
                throw new RuntimeException("Unsupported unit: " + rVar);
        }
    }

    public final long R(Instant instant) {
        long subtractExact = Math.subtractExact(instant.a, this.a);
        long j = instant.b - this.b;
        return (subtractExact <= 0 || j >= 0) ? (subtractExact >= 0 || j <= 0) ? subtractExact : subtractExact + 1 : subtractExact - 1;
    }

    public final long S() {
        long j = this.a;
        if (j < 0 && this.b > 0) {
            return Math.addExact(Math.multiplyExact(j + 1, 1000), (this.b / 1000000) - 1000);
        }
        return Math.addExact(Math.multiplyExact(j, 1000), this.b / 1000000);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Instant) {
            Instant instant = (Instant) obj;
            if (this.a == instant.a && this.b == instant.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return (this.b * 51) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        j$.time.format.a aVar = j$.time.format.a.e;
        StringBuilder sb = new StringBuilder(32);
        try {
            aVar.a.s(new j$.time.format.q(this, aVar), sb);
            return sb.toString();
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    private Object writeReplace() {
        return new v((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
