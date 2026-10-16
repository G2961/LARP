package j$.time.format;

/* loaded from: classes2.dex */
public class j implements g {
    public static final long[] f = {0, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000, 10000000000L};
    public final j$.time.temporal.p a;
    public final int b;
    public final int c;
    public final v d;
    public final int e;

    public j(j$.time.temporal.p pVar, int i, int i2, v vVar) {
        this.a = pVar;
        this.b = i;
        this.c = i2;
        this.d = vVar;
        this.e = 0;
    }

    public j(j$.time.temporal.p pVar, int i, int i2, v vVar, int i3) {
        this.a = pVar;
        this.b = i;
        this.c = i2;
        this.d = vVar;
        this.e = i3;
    }

    public j a() {
        if (this.e == -1) {
            return this;
        }
        return new j(this.a, this.b, this.c, this.d, -1);
    }

    public j b(int i) {
        return new j(this.a, this.b, this.c, this.d, this.e + i);
    }

    @Override // j$.time.format.g
    public boolean s(q qVar, StringBuilder sb) {
        j$.time.temporal.p pVar = this.a;
        Long a = qVar.a(pVar);
        if (a == null) {
            return false;
        }
        long longValue = a.longValue();
        t tVar = qVar.b.c;
        String l = longValue == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(longValue));
        int length = l.length();
        int i = this.c;
        if (length > i) {
            throw new RuntimeException("Field " + pVar + " cannot be printed as the value " + longValue + " exceeds the maximum print width of " + i);
        }
        tVar.getClass();
        int i2 = this.b;
        v vVar = this.d;
        if (longValue >= 0) {
            int i3 = d.a[vVar.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    sb.append('+');
                }
            } else if (i2 < 19 && longValue >= f[i2]) {
                sb.append('+');
            }
        } else {
            int i4 = d.a[vVar.ordinal()];
            if (i4 == 1 || i4 == 2 || i4 == 3) {
                sb.append('-');
            } else if (i4 == 4) {
                throw new RuntimeException("Field " + pVar + " cannot be printed as the value " + longValue + " cannot be negative according to the SignStyle");
            }
        }
        for (int i5 = 0; i5 < i2 - l.length(); i5++) {
            sb.append('0');
        }
        sb.append(l);
        return true;
    }

    public String toString() {
        int i = this.c;
        j$.time.temporal.p pVar = this.a;
        v vVar = this.d;
        int i2 = this.b;
        if (i2 == 1 && i == 19 && vVar == v.NORMAL) {
            return "Value(" + pVar + ")";
        }
        if (i2 == i && vVar == v.NOT_NEGATIVE) {
            return "Value(" + pVar + "," + i2 + ")";
        }
        return "Value(" + pVar + "," + i2 + "," + i + "," + vVar + ")";
    }
}
