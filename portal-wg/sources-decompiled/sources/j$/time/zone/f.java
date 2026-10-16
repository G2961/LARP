package j$.time.zone;

import j$.time.Instant;
import j$.time.b0;
import j$.time.chrono.t;
import j$.time.j;
import j$.time.l;
import j$.time.n;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes2.dex */
public final class f implements Serializable {
    public static final long[] i = new long[0];
    public static final e[] j = new e[0];
    public static final j[] k = new j[0];
    public static final b[] l = new b[0];
    private static final long serialVersionUID = 3044319355680032515L;
    public final long[] a;
    public final b0[] b;
    public final long[] c;
    public final j[] d;
    public final b0[] e;
    public final e[] f;
    public final TimeZone g;
    public final transient ConcurrentMap h = new ConcurrentHashMap();

    public static Object a(j jVar, b bVar) {
        j jVar2 = bVar.b;
        if (bVar.s()) {
            if (jVar.F(jVar2)) {
                return bVar.c;
            }
            if (!jVar.F(bVar.b.S(bVar.d.a - bVar.c.a))) {
                return bVar.d;
            }
        } else {
            if (!jVar.F(jVar2)) {
                return bVar.d;
            }
            if (jVar.F(bVar.b.S(bVar.d.a - bVar.c.a))) {
                return bVar.c;
            }
        }
        return bVar;
    }

    public f(long[] jArr, b0[] b0VarArr, long[] jArr2, b0[] b0VarArr2, e[] eVarArr) {
        this.a = jArr;
        this.b = b0VarArr;
        this.c = jArr2;
        this.e = b0VarArr2;
        this.f = eVarArr;
        if (jArr2.length == 0) {
            this.d = k;
        } else {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            while (i2 < jArr2.length) {
                int i3 = i2 + 1;
                b bVar = new b(jArr2[i2], b0VarArr2[i2], b0VarArr2[i3]);
                if (bVar.s()) {
                    arrayList.add(bVar.b);
                    arrayList.add(bVar.b.S(bVar.d.a - bVar.c.a));
                } else {
                    arrayList.add(bVar.b.S(bVar.d.a - bVar.c.a));
                    arrayList.add(bVar.b);
                }
                i2 = i3;
            }
            this.d = (j[]) arrayList.toArray(new j[arrayList.size()]);
        }
        this.g = null;
    }

    public f(b0 b0Var) {
        this.b = r0;
        b0[] b0VarArr = {b0Var};
        long[] jArr = i;
        this.a = jArr;
        this.c = jArr;
        this.d = k;
        this.e = b0VarArr;
        this.f = j;
        this.g = null;
    }

    public f(TimeZone timeZone) {
        this.b = r0;
        b0[] b0VarArr = {g(timeZone.getRawOffset())};
        long[] jArr = i;
        this.a = jArr;
        this.c = jArr;
        this.d = k;
        this.e = b0VarArr;
        this.f = j;
        this.g = timeZone;
    }

    public static b0 g(int i2) {
        return b0.U(i2 / 1000);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a(this.g != null ? (byte) 100 : (byte) 1, this);
    }

    public static int c(long j2, b0 b0Var) {
        return j$.time.h.Y(Math.floorDiv(j2 + b0Var.a, 86400)).a;
    }

    public final b0 d(Instant instant) {
        TimeZone timeZone = this.g;
        if (timeZone != null) {
            return g(timeZone.getOffset(instant.S()));
        }
        long[] jArr = this.c;
        if (jArr.length == 0) {
            return this.b[0];
        }
        long j2 = instant.a;
        if (this.f.length > 0 && j2 > jArr[jArr.length - 1]) {
            b[] b = b(c(j2, this.e[r8.length - 1]));
            b bVar = null;
            for (int i2 = 0; i2 < b.length; i2++) {
                bVar = b[i2];
                if (j2 < bVar.a) {
                    return bVar.c;
                }
            }
            return bVar.d;
        }
        int binarySearch = Arrays.binarySearch(jArr, j2);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 2;
        }
        return this.e[binarySearch + 1];
    }

    public final List f(j jVar) {
        Object e = e(jVar);
        if (e instanceof b) {
            b bVar = (b) e;
            if (!bVar.s()) {
                Object[] objArr = {bVar.c, bVar.d};
                ArrayList arrayList = new ArrayList(2);
                for (int i2 = 0; i2 < 2; i2++) {
                    Object obj = objArr[i2];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                return Collections.unmodifiableList(arrayList);
            }
            return Collections.EMPTY_LIST;
        }
        return Collections.singletonList((b0) e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        if (r8.s(r0) > 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0085, code lost:
    
        if (r8.b.X() <= r0.b.X()) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(j jVar) {
        Object obj = null;
        int i2 = 0;
        if (this.g != null) {
            b[] b = b(jVar.a.a);
            if (b.length == 0) {
                return g(this.g.getOffset(jVar.x(this.b[0]) * 1000));
            }
            int length = b.length;
            while (i2 < length) {
                b bVar = b[i2];
                Object a = a(jVar, bVar);
                if ((a instanceof b) || a.equals(bVar.c)) {
                    return a;
                }
                i2++;
                obj = a;
            }
            return obj;
        }
        if (this.c.length == 0) {
            return this.b[0];
        }
        if (this.f.length > 0) {
            j jVar2 = this.d[r0.length - 1];
            if (jVar2 == null) {
                long H = jVar.a.H();
                long H2 = jVar2.a.H();
                if (H <= H2) {
                    if (H == H2) {
                    }
                }
                b[] b2 = b(jVar.a.a);
                int length2 = b2.length;
                while (i2 < length2) {
                    b bVar2 = b2[i2];
                    Object a2 = a(jVar, bVar2);
                    if ((a2 instanceof b) || a2.equals(bVar2.c)) {
                        return a2;
                    }
                    i2++;
                    obj = a2;
                }
                return obj;
            }
            jVar.getClass();
        }
        int binarySearch = Arrays.binarySearch(this.d, jVar);
        if (binarySearch == -1) {
            return this.e[0];
        }
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 2;
        } else {
            Object[] objArr = this.d;
            if (binarySearch < objArr.length - 1) {
                int i3 = binarySearch + 1;
                if (objArr[binarySearch].equals(objArr[i3])) {
                    binarySearch = i3;
                }
            }
        }
        if ((binarySearch & 1) == 0) {
            j[] jVarArr = this.d;
            j jVar3 = jVarArr[binarySearch];
            j jVar4 = jVarArr[binarySearch + 1];
            b0[] b0VarArr = this.e;
            int i4 = binarySearch / 2;
            b0 b0Var = b0VarArr[i4];
            b0 b0Var2 = b0VarArr[i4 + 1];
            if (b0Var2.a > b0Var.a) {
                return new b(jVar3, b0Var, b0Var2);
            }
            return new b(jVar4, b0Var, b0Var2);
        }
        return this.e[(binarySearch / 2) + 1];
    }

    public final b[] b(int i2) {
        j$.time.h A;
        b[] bVarArr = l;
        Integer valueOf = Integer.valueOf(i2);
        b[] bVarArr2 = (b[]) ((ConcurrentHashMap) this.h).get(valueOf);
        if (bVarArr2 != null) {
            return bVarArr2;
        }
        long j2 = 1;
        final int i3 = 0;
        final int i4 = 1;
        if (this.g != null) {
            if (i2 < 1800) {
                return bVarArr;
            }
            j jVar = j.c;
            j$.time.h X = j$.time.h.X(i2 - 1, 12, 31);
            j$.time.temporal.a.HOUR_OF_DAY.R(0);
            long x = new j(X, l.h[0]).x(this.b[0]);
            long j3 = 1000;
            int offset = this.g.getOffset(x * 1000);
            long j4 = 31968000 + x;
            while (x < j4) {
                long j5 = x + 7776000;
                long j6 = j3;
                if (offset != this.g.getOffset(j5 * j6)) {
                    while (j5 - x > j2) {
                        long floorDiv = Math.floorDiv(j5 + x, 2L);
                        if (this.g.getOffset(floorDiv * j6) == offset) {
                            x = floorDiv;
                        } else {
                            j5 = floorDiv;
                        }
                        j2 = 1;
                    }
                    if (this.g.getOffset(x * j6) == offset) {
                        x = j5;
                    }
                    b0 g = g(offset);
                    int offset2 = this.g.getOffset(x * j6);
                    b0 g2 = g(offset2);
                    if (c(x, g2) == i2) {
                        bVarArr = (b[]) Arrays.copyOf(bVarArr, bVarArr.length + 1);
                        bVarArr[bVarArr.length - 1] = new b(x, g, g2);
                    }
                    offset = offset2;
                } else {
                    x = j5;
                }
                j3 = j6;
                j2 = 1;
            }
            if (1916 <= i2 && i2 < 2100) {
                ((ConcurrentHashMap) this.h).putIfAbsent(valueOf, bVarArr);
            }
            return bVarArr;
        }
        e[] eVarArr = this.f;
        b[] bVarArr3 = new b[eVarArr.length];
        int i5 = 0;
        while (i5 < eVarArr.length) {
            e eVar = eVarArr[i5];
            byte b = eVar.b;
            if (b < 0) {
                n nVar = eVar.a;
                long j7 = i2;
                t.c.getClass();
                int A2 = nVar.A(t.A(j7)) + 1 + eVar.b;
                j$.time.h hVar = j$.time.h.d;
                j$.time.temporal.a.YEAR.R(j7);
                j$.time.temporal.a.DAY_OF_MONTH.R(A2);
                A = j$.time.h.A(i2, nVar.getValue(), A2);
                j$.time.e eVar2 = eVar.c;
                if (eVar2 != null) {
                    final int value = eVar2.getValue();
                    A = A.j(new j$.time.temporal.n() { // from class: j$.time.temporal.o
                        @Override // j$.time.temporal.n
                        public final Temporal c(Temporal temporal) {
                            switch (i4) {
                                case 0:
                                    int e = temporal.e(a.DAY_OF_WEEK);
                                    int i6 = value;
                                    if (e == i6) {
                                        return temporal;
                                    }
                                    return temporal.l(e - i6 >= 0 ? 7 - r0 : -r0, b.DAYS);
                                default:
                                    int e2 = temporal.e(a.DAY_OF_WEEK);
                                    int i7 = value;
                                    if (e2 == i7) {
                                        return temporal;
                                    }
                                    return temporal.a(i7 - e2 >= 0 ? 7 - r1 : -r1, b.DAYS);
                            }
                        }
                    });
                }
            } else {
                n nVar2 = eVar.a;
                j$.time.h hVar2 = j$.time.h.d;
                j$.time.temporal.a.YEAR.R(i2);
                j$.time.temporal.a.DAY_OF_MONTH.R(b);
                A = j$.time.h.A(i2, nVar2.getValue(), b);
                j$.time.e eVar3 = eVar.c;
                if (eVar3 != null) {
                    final int value2 = eVar3.getValue();
                    A = A.j(new j$.time.temporal.n() { // from class: j$.time.temporal.o
                        @Override // j$.time.temporal.n
                        public final Temporal c(Temporal temporal) {
                            switch (i3) {
                                case 0:
                                    int e = temporal.e(a.DAY_OF_WEEK);
                                    int i6 = value2;
                                    if (e == i6) {
                                        return temporal;
                                    }
                                    return temporal.l(e - i6 >= 0 ? 7 - r0 : -r0, b.DAYS);
                                default:
                                    int e2 = temporal.e(a.DAY_OF_WEEK);
                                    int i7 = value2;
                                    if (e2 == i7) {
                                        return temporal;
                                    }
                                    return temporal.a(i7 - e2 >= 0 ? 7 - r1 : -r1, b.DAYS);
                            }
                        }
                    });
                }
            }
            if (eVar.e) {
                A = A.a0(1L);
            }
            j M = j.M(A, eVar.d);
            d dVar = eVar.f;
            b0 b0Var = eVar.g;
            b0 b0Var2 = eVar.h;
            int i6 = c.a[dVar.ordinal()];
            if (i6 == 1) {
                M = M.S(b0Var2.a - b0.e.a);
            } else if (i6 == 2) {
                M = M.S(b0Var2.a - b0Var.a);
            }
            bVarArr3[i5] = new b(M, eVar.h, eVar.i);
            i5++;
            i3 = 0;
        }
        if (i2 < 2100) {
            ((ConcurrentHashMap) this.h).putIfAbsent(valueOf, bVarArr3);
        }
        return bVarArr3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (Objects.equals(this.g, fVar.g) && Arrays.equals(this.a, fVar.a) && Arrays.equals(this.b, fVar.b) && Arrays.equals(this.c, fVar.c) && Arrays.equals(this.e, fVar.e) && Arrays.equals(this.f, fVar.f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Objects.hashCode(this.g) ^ Arrays.hashCode(this.a)) ^ Arrays.hashCode(this.b)) ^ Arrays.hashCode(this.c)) ^ Arrays.hashCode(this.e)) ^ Arrays.hashCode(this.f);
    }

    public final String toString() {
        TimeZone timeZone = this.g;
        if (timeZone != null) {
            return "ZoneRules[timeZone=" + timeZone.getID() + "]";
        }
        return "ZoneRules[currentStandardOffset=" + this.b[r0.length - 1] + "]";
    }
}
