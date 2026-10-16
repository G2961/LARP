package j$.time.format;

import j$.time.a0;
import j$.time.b0;

/* loaded from: classes2.dex */
public final class i implements g {
    public final /* synthetic */ int a;

    public /* synthetic */ i(int i) {
        this.a = i;
    }

    @Override // j$.time.format.g
    public final boolean s(q qVar, StringBuilder sb) {
        switch (this.a) {
            case 0:
                Long a = qVar.a(j$.time.temporal.a.INSTANT_SECONDS);
                j$.time.temporal.m mVar = qVar.a;
                j$.time.temporal.a aVar = j$.time.temporal.a.NANO_OF_SECOND;
                Long valueOf = mVar.f(aVar) ? Long.valueOf(mVar.g(aVar)) : null;
                int i = 0;
                if (a == null) {
                    return false;
                }
                long longValue = a.longValue();
                int a2 = aVar.b.a(valueOf != null ? valueOf.longValue() : 0L, aVar);
                if (longValue >= -62167219200L) {
                    long j = longValue - 253402300800L;
                    long floorDiv = Math.floorDiv(j, 315569520000L) + 1;
                    j$.time.j P = j$.time.j.P(Math.floorMod(j, 315569520000L) - 62167219200L, 0, b0.e);
                    if (floorDiv > 0) {
                        sb.append('+');
                        sb.append(floorDiv);
                    }
                    sb.append(P);
                    if (P.b.c == 0) {
                        sb.append(":00");
                    }
                } else {
                    long j2 = longValue + 62167219200L;
                    long j3 = j2 / 315569520000L;
                    long j4 = j2 % 315569520000L;
                    j$.time.j P2 = j$.time.j.P(j4 - 62167219200L, 0, b0.e);
                    int length = sb.length();
                    sb.append(P2);
                    if (P2.b.c == 0) {
                        sb.append(":00");
                    }
                    if (j3 < 0) {
                        if (P2.a.a == -10000) {
                            sb.replace(length, length + 2, Long.toString(j3 - 1));
                        } else if (j4 == 0) {
                            sb.insert(length, j3);
                        } else {
                            sb.insert(length + 1, Math.abs(j3));
                        }
                    }
                }
                if (a2 > 0) {
                    sb.append('.');
                    int i2 = 100000000;
                    while (true) {
                        if (a2 > 0 || i % 3 != 0 || i < -2) {
                            int i3 = a2 / i2;
                            sb.append((char) (i3 + 48));
                            a2 -= i3 * i2;
                            i2 /= 10;
                            i++;
                        }
                    }
                }
                sb.append('Z');
                return true;
            default:
                b bVar = o.f;
                j$.time.temporal.m mVar2 = qVar.a;
                Object b = mVar2.b(bVar);
                if (b == null && qVar.c == 0) {
                    throw new RuntimeException("Unable to extract " + bVar + " from temporal " + mVar2);
                }
                a0 a0Var = (a0) b;
                if (a0Var == null) {
                    return false;
                }
                sb.append(a0Var.q());
                return true;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "Instant()";
            default:
                return "ZoneRegionId()";
        }
    }
}
