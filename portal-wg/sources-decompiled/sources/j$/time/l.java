package j$.time;

import androidx.datastore.preferences.PreferencesProto$Value;
import j$.time.temporal.Temporal;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class l implements Temporal, j$.time.temporal.n, Comparable, Serializable {
    public static final l e;
    public static final l f;
    public static final l g;
    public static final l[] h = new l[24];
    private static final long serialVersionUID = 6414437269572265201L;
    public final byte a;
    public final byte b;
    public final byte c;
    public final int d;

    static {
        int i = 0;
        while (true) {
            l[] lVarArr = h;
            if (i < lVarArr.length) {
                lVarArr[i] = new l(i, 0, 0, 0);
                i++;
            } else {
                l lVar = lVarArr[0];
                g = lVar;
                l lVar2 = lVarArr[12];
                e = lVar;
                f = new l(23, 59, 59, 999999999);
                return;
            }
        }
    }

    public static l P(long j) {
        j$.time.temporal.a.NANO_OF_DAY.R(j);
        int i = (int) (j / 3600000000000L);
        long j2 = j - (i * 3600000000000L);
        int i2 = (int) (j2 / 60000000000L);
        long j3 = j2 - (i2 * 60000000000L);
        int i3 = (int) (j3 / 1000000000);
        return A(i, i2, i3, (int) (j3 - (i3 * 1000000000)));
    }

    public static l F(j$.time.temporal.m mVar) {
        Objects.requireNonNull(mVar, "temporal");
        l lVar = (l) mVar.b(j$.time.temporal.q.g);
        if (lVar != null) {
            return lVar;
        }
        throw new RuntimeException("Unable to obtain LocalTime from TemporalAccessor: " + mVar + " of type " + mVar.getClass().getName());
    }

    public static l A(int i, int i2, int i3, int i4) {
        if ((i2 | i3 | i4) == 0) {
            return h[i];
        }
        return new l(i, i2, i3, i4);
    }

    public l(int i, int i2, int i3, int i4) {
        this.a = (byte) i;
        this.b = (byte) i2;
        this.c = (byte) i3;
        this.d = i4;
    }

    @Override // j$.time.temporal.m
    public final boolean f(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).S();
        }
        return pVar != null && pVar.s(this);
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
            if (pVar == j$.time.temporal.a.NANO_OF_DAY) {
                return X();
            }
            if (pVar == j$.time.temporal.a.MICRO_OF_DAY) {
                return X() / 1000;
            }
            return M(pVar);
        }
        return pVar.M(this);
    }

    public final int M(j$.time.temporal.p pVar) {
        switch (k.a[((j$.time.temporal.a) pVar).ordinal()]) {
            case 1:
                return this.d;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                throw new RuntimeException("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return this.d / 1000;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                throw new RuntimeException("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return this.d / 1000000;
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return (int) (X() / 1000000);
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                return this.c;
            case 8:
                return Y();
            case 9:
                return this.b;
            case 10:
                return (this.a * 60) + this.b;
            case 11:
                return this.a % 12;
            case 12:
                int i = this.a % 12;
                if (i % 12 == 0) {
                    return 12;
                }
                return i;
            case 13:
                return this.a;
            case 14:
                byte b = this.a;
                if (b == 0) {
                    return 24;
                }
                return b;
            case 15:
                return this.a / 12;
            default:
                throw new RuntimeException(d.a("Unsupported field: ", pVar));
        }
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal j(h hVar) {
        return (l) hVar.c(this);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public final l i(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            aVar.R(j);
            switch (k.a[aVar.ordinal()]) {
                case 1:
                    return a0((int) j);
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    return P(j);
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    return a0(((int) j) * 1000);
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    return P(j * 1000);
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    return a0(((int) j) * 1000000);
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    return P(j * 1000000);
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    int i = (int) j;
                    if (this.c != i) {
                        j$.time.temporal.a.SECOND_OF_MINUTE.R(i);
                        return A(this.a, this.b, i, this.d);
                    }
                    return this;
                case 8:
                    return V(j - Y());
                case 9:
                    int i2 = (int) j;
                    if (this.b != i2) {
                        j$.time.temporal.a.MINUTE_OF_HOUR.R(i2);
                        return A(this.a, i2, this.c, this.d);
                    }
                    return this;
                case 10:
                    return T(j - ((this.a * 60) + this.b));
                case 11:
                    return S(j - (this.a % 12));
                case 12:
                    if (j == 12) {
                        j = 0;
                    }
                    return S(j - (this.a % 12));
                case 13:
                    int i3 = (int) j;
                    if (this.a != i3) {
                        j$.time.temporal.a.HOUR_OF_DAY.R(i3);
                        return A(i3, this.b, this.c, this.d);
                    }
                    return this;
                case 14:
                    if (j == 24) {
                        j = 0;
                    }
                    int i4 = (int) j;
                    if (this.a != i4) {
                        j$.time.temporal.a.HOUR_OF_DAY.R(i4);
                        return A(i4, this.b, this.c, this.d);
                    }
                    return this;
                case 15:
                    return S((j - (this.a / 12)) * 12);
                default:
                    throw new RuntimeException(d.a("Unsupported field: ", pVar));
            }
        }
        return (l) pVar.P(this, j);
    }

    public final l a0(int i) {
        if (this.d == i) {
            return this;
        }
        j$.time.temporal.a.NANO_OF_SECOND.R(i);
        return A(this.a, this.b, this.c, i);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final l l(long j, j$.time.temporal.r rVar) {
        if (rVar instanceof j$.time.temporal.b) {
            switch (k.b[((j$.time.temporal.b) rVar).ordinal()]) {
                case 1:
                    return U(j);
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    return U((j % 86400000000L) * 1000);
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    return U((j % 86400000) * 1000000);
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    return V(j);
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    return T(j);
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    return S(j);
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    return S((j % 2) * 12);
                default:
                    throw new RuntimeException("Unsupported unit: " + rVar);
            }
        }
        return (l) rVar.A(this, j);
    }

    public final l S(long j) {
        return j == 0 ? this : A(((((int) (j % 24)) + this.a) + 24) % 24, this.b, this.c, this.d);
    }

    public final l T(long j) {
        if (j != 0) {
            int i = (this.a * 60) + this.b;
            int i2 = ((((int) (j % 1440)) + i) + 1440) % 1440;
            if (i != i2) {
                return A(i2 / 60, i2 % 60, this.c, this.d);
            }
        }
        return this;
    }

    public final l V(long j) {
        if (j != 0) {
            int i = (this.b * 60) + (this.a * 3600) + this.c;
            int i2 = ((((int) (j % 86400)) + i) + 86400) % 86400;
            if (i != i2) {
                return A(i2 / 3600, (i2 / 60) % 60, i2 % 60, this.d);
            }
        }
        return this;
    }

    public final l U(long j) {
        if (j != 0) {
            long X = X();
            long j2 = (((j % 86400000000000L) + X) + 86400000000000L) % 86400000000000L;
            if (X != j2) {
                return A((int) (j2 / 3600000000000L), (int) ((j2 / 60000000000L) % 60), (int) ((j2 / 1000000000) % 60), (int) (j2 % 1000000000));
            }
        }
        return this;
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal a(long j, j$.time.temporal.r rVar) {
        return j == Long.MIN_VALUE ? l(Long.MAX_VALUE, rVar).l(1L, rVar) : l(-j, rVar);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.format.b bVar) {
        if (bVar == j$.time.temporal.q.b || bVar == j$.time.temporal.q.a || bVar == j$.time.temporal.q.e || bVar == j$.time.temporal.q.d) {
            return null;
        }
        if (bVar == j$.time.temporal.q.g) {
            return this;
        }
        if (bVar == j$.time.temporal.q.f) {
            return null;
        }
        if (bVar == j$.time.temporal.q.c) {
            return j$.time.temporal.b.NANOS;
        }
        return bVar.a(this);
    }

    @Override // j$.time.temporal.n
    public final Temporal c(Temporal temporal) {
        return temporal.i(X(), j$.time.temporal.a.NANO_OF_DAY);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, j$.time.temporal.r rVar) {
        l F = F(temporal);
        if (rVar instanceof j$.time.temporal.b) {
            long X = F.X() - X();
            switch (k.b[((j$.time.temporal.b) rVar).ordinal()]) {
                case 1:
                    return X;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    return X / 1000;
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    return X / 1000000;
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    return X / 1000000000;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    return X / 60000000000L;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    return X / 3600000000000L;
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    return X / 43200000000000L;
                default:
                    throw new RuntimeException("Unsupported unit: " + rVar);
            }
        }
        return rVar.s(this, F);
    }

    public final int Y() {
        return (this.b * 60) + (this.a * 3600) + this.c;
    }

    public final long X() {
        return (this.c * 1000000000) + (this.b * 60000000000L) + (this.a * 3600000000000L) + this.d;
    }

    @Override // java.lang.Comparable
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final int compareTo(l lVar) {
        int compare = Integer.compare(this.a, lVar.a);
        return (compare == 0 && (compare = Integer.compare(this.b, lVar.b)) == 0 && (compare = Integer.compare(this.c, lVar.c)) == 0) ? Integer.compare(this.d, lVar.d) : compare;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.a == lVar.a && this.b == lVar.b && this.c == lVar.c && this.d == lVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long X = X();
        return (int) (X ^ (X >>> 32));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(18);
        byte b = this.a;
        byte b2 = this.b;
        byte b3 = this.c;
        int i = this.d;
        sb.append(b < 10 ? "0" : "");
        sb.append((int) b);
        sb.append(b2 < 10 ? ":0" : ":");
        sb.append((int) b2);
        if (b3 > 0 || i > 0) {
            sb.append(b3 < 10 ? ":0" : ":");
            sb.append((int) b3);
            if (i > 0) {
                sb.append('.');
                if (i % 1000000 == 0) {
                    sb.append(Integer.toString((i / 1000000) + 1000).substring(1));
                } else if (i % 1000 == 0) {
                    sb.append(Integer.toString((i / 1000) + 1000000).substring(1));
                } else {
                    sb.append(Integer.toString(i + 1000000000).substring(1));
                }
            }
        }
        return sb.toString();
    }

    private Object writeReplace() {
        return new v((byte) 4, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final void b0(DataOutput dataOutput) {
        if (this.d == 0) {
            if (this.c == 0) {
                if (this.b == 0) {
                    dataOutput.writeByte(~this.a);
                    return;
                } else {
                    dataOutput.writeByte(this.a);
                    dataOutput.writeByte(~this.b);
                    return;
                }
            }
            dataOutput.writeByte(this.a);
            dataOutput.writeByte(this.b);
            dataOutput.writeByte(~this.c);
            return;
        }
        dataOutput.writeByte(this.a);
        dataOutput.writeByte(this.b);
        dataOutput.writeByte(this.c);
        dataOutput.writeInt(this.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [int] */
    public static l W(DataInput dataInput) {
        int readInt;
        int i;
        int readByte = dataInput.readByte();
        byte b = 0;
        if (readByte < 0) {
            readByte = ~readByte;
            i = 0;
            readInt = 0;
        } else {
            byte readByte2 = dataInput.readByte();
            if (readByte2 < 0) {
                ?? r7 = ~readByte2;
                readInt = 0;
                b = r7;
                i = 0;
            } else {
                byte readByte3 = dataInput.readByte();
                if (readByte3 < 0) {
                    i = ~readByte3;
                    readInt = 0;
                    b = readByte2;
                } else {
                    readInt = dataInput.readInt();
                    b = readByte2;
                    i = readByte3;
                }
            }
        }
        j$.time.temporal.a.HOUR_OF_DAY.R(readByte);
        j$.time.temporal.a.MINUTE_OF_HOUR.R(b);
        j$.time.temporal.a.SECOND_OF_MINUTE.R(i);
        j$.time.temporal.a.NANO_OF_SECOND.R(readInt);
        return A(readByte, b, i, readInt);
    }
}
