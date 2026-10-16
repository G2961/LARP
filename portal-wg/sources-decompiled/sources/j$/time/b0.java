package j$.time;

import j$.time.temporal.Temporal;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes2.dex */
public final class b0 extends a0 implements j$.time.temporal.m, j$.time.temporal.n, Comparable {
    public static final ConcurrentMap c = new ConcurrentHashMap(16, 0.75f, 4);
    public static final ConcurrentMap d = new ConcurrentHashMap(16, 0.75f, 4);
    public static final b0 e = U(0);
    public static final b0 f = U(-64800);
    public static final b0 g = U(64800);
    private static final long serialVersionUID = 2357656521762053153L;
    public final int a;
    public final transient String b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return ((b0) obj).a - this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0091 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b0 S(String str) {
        int V;
        int i;
        int i2;
        char charAt;
        Objects.requireNonNull(str, "offsetId");
        b0 b0Var = (b0) ((ConcurrentHashMap) d).get(str);
        if (b0Var != null) {
            return b0Var;
        }
        int length = str.length();
        if (length == 2) {
            str = str.charAt(0) + "0" + str.charAt(1);
        } else if (length != 3) {
            if (length == 5) {
                V = V(str, 1, false);
                i = V(str, 3, false);
            } else if (length == 6) {
                V = V(str, 1, false);
                i = V(str, 4, true);
            } else {
                if (length == 7) {
                    V = V(str, 1, false);
                    i = V(str, 3, false);
                    i2 = V(str, 5, false);
                } else if (length == 9) {
                    V = V(str, 1, false);
                    i = V(str, 4, true);
                    i2 = V(str, 7, true);
                } else {
                    throw new RuntimeException("Invalid ID for ZoneOffset, invalid format: ".concat(str));
                }
                charAt = str.charAt(0);
                if (charAt == '+' && charAt != '-') {
                    throw new RuntimeException("Invalid ID for ZoneOffset, plus/minus not found when expected: ".concat(str));
                }
                if (charAt == '-') {
                    return T(-V, -i, -i2);
                }
                return T(V, i, i2);
            }
            i2 = 0;
            charAt = str.charAt(0);
            if (charAt == '+') {
            }
            if (charAt == '-') {
            }
        }
        V = V(str, 1, false);
        i = 0;
        i2 = 0;
        charAt = str.charAt(0);
        if (charAt == '+') {
        }
        if (charAt == '-') {
        }
    }

    @Override // j$.time.a0
    public final j$.time.zone.f A() {
        return new j$.time.zone.f(this);
    }

    public static int V(CharSequence charSequence, int i, boolean z) {
        if (z) {
            String str = (String) charSequence;
            if (str.charAt(i - 1) != ':') {
                throw new RuntimeException("Invalid ID for ZoneOffset, colon not found when expected: " + ((Object) str));
            }
        }
        String str2 = (String) charSequence;
        char charAt = str2.charAt(i);
        char charAt2 = str2.charAt(i + 1);
        if (charAt >= '0' && charAt <= '9' && charAt2 >= '0' && charAt2 <= '9') {
            return (charAt2 - '0') + ((charAt - '0') * 10);
        }
        throw new RuntimeException("Invalid ID for ZoneOffset, non numeric characters found: " + ((Object) str2));
    }

    public static b0 R(Temporal temporal) {
        Objects.requireNonNull(temporal, "temporal");
        b0 b0Var = (b0) temporal.b(j$.time.temporal.q.d);
        if (b0Var != null) {
            return b0Var;
        }
        throw new RuntimeException("Unable to obtain ZoneOffset from TemporalAccessor: " + temporal + " of type " + temporal.getClass().getName());
    }

    public static b0 T(int i, int i2, int i3) {
        if (i < -18 || i > 18) {
            throw new RuntimeException("Zone offset hours not in valid range: value " + i + " is not in the range -18 to 18");
        }
        if (i > 0) {
            if (i2 < 0 || i3 < 0) {
                throw new RuntimeException("Zone offset minutes and seconds must be positive because hours is positive");
            }
        } else if (i < 0) {
            if (i2 > 0 || i3 > 0) {
                throw new RuntimeException("Zone offset minutes and seconds must be negative because hours is negative");
            }
        } else if ((i2 > 0 && i3 < 0) || (i2 < 0 && i3 > 0)) {
            throw new RuntimeException("Zone offset minutes and seconds must have the same sign");
        }
        if (i2 < -59 || i2 > 59) {
            throw new RuntimeException("Zone offset minutes not in valid range: value " + i2 + " is not in the range -59 to 59");
        }
        if (i3 < -59 || i3 > 59) {
            throw new RuntimeException("Zone offset seconds not in valid range: value " + i3 + " is not in the range -59 to 59");
        }
        if (Math.abs(i) == 18 && (i2 | i3) != 0) {
            throw new RuntimeException("Zone offset not in valid range: -18:00 to +18:00");
        }
        return U((i2 * 60) + (i * 3600) + i3);
    }

    public static b0 U(int i) {
        if (i < -64800 || i > 64800) {
            throw new RuntimeException("Zone offset not in valid range: -18:00 to +18:00");
        }
        if (i % 900 == 0) {
            Integer valueOf = Integer.valueOf(i);
            ConcurrentMap concurrentMap = c;
            b0 b0Var = (b0) concurrentMap.get(valueOf);
            if (b0Var != null) {
                return b0Var;
            }
            concurrentMap.putIfAbsent(valueOf, new b0(i));
            b0 b0Var2 = (b0) concurrentMap.get(valueOf);
            d.putIfAbsent(b0Var2.b, b0Var2);
            return b0Var2;
        }
        return new b0(i);
    }

    public b0(int i) {
        String sb;
        this.a = i;
        if (i == 0) {
            sb = "Z";
        } else {
            int abs = Math.abs(i);
            StringBuilder sb2 = new StringBuilder();
            int i2 = abs / 3600;
            int i3 = (abs / 60) % 60;
            sb2.append(i < 0 ? "-" : "+");
            sb2.append(i2 < 10 ? "0" : "");
            sb2.append(i2);
            sb2.append(i3 < 10 ? ":0" : ":");
            sb2.append(i3);
            int i4 = abs % 60;
            if (i4 != 0) {
                sb2.append(i4 < 10 ? ":0" : ":");
                sb2.append(i4);
            }
            sb = sb2.toString();
        }
        this.b = sb;
    }

    @Override // j$.time.a0
    public final String q() {
        return this.b;
    }

    @Override // j$.time.temporal.m
    public final boolean f(j$.time.temporal.p pVar) {
        return pVar instanceof j$.time.temporal.a ? pVar == j$.time.temporal.a.OFFSET_SECONDS : pVar != null && pVar.s(this);
    }

    @Override // j$.time.temporal.m
    public final int e(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.OFFSET_SECONDS) {
            return this.a;
        }
        if (pVar != null) {
            throw new RuntimeException(d.a("Unsupported field: ", pVar));
        }
        return super.k(pVar).a(g(pVar), pVar);
    }

    @Override // j$.time.temporal.m
    public final long g(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.OFFSET_SECONDS) {
            return this.a;
        }
        if (pVar instanceof j$.time.temporal.a) {
            throw new RuntimeException(d.a("Unsupported field: ", pVar));
        }
        return pVar.M(this);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.format.b bVar) {
        return (bVar == j$.time.temporal.q.d || bVar == j$.time.temporal.q.e) ? this : super.b(bVar);
    }

    @Override // j$.time.temporal.n
    public final Temporal c(Temporal temporal) {
        return temporal.i(this.a, j$.time.temporal.a.OFFSET_SECONDS);
    }

    @Override // j$.time.a0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b0) && this.a == ((b0) obj).a;
    }

    @Override // j$.time.a0
    public final int hashCode() {
        return this.a;
    }

    @Override // j$.time.a0
    public final String toString() {
        return this.b;
    }

    private Object writeReplace() {
        return new v((byte) 8, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.a0
    public final void P(DataOutput dataOutput) {
        dataOutput.writeByte(8);
        X(dataOutput);
    }

    public final void X(DataOutput dataOutput) {
        int i = this.a;
        int i2 = i % 900 == 0 ? i / 900 : 127;
        dataOutput.writeByte(i2);
        if (i2 == 127) {
            dataOutput.writeInt(i);
        }
    }

    public static b0 W(DataInput dataInput) {
        byte readByte = dataInput.readByte();
        return readByte == Byte.MAX_VALUE ? U(dataInput.readInt()) : U(readByte * 900);
    }
}
