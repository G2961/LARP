package j$.time.chrono;

import androidx.datastore.preferences.PreferencesProto$Value;
import j$.time.Instant;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class w extends a implements Serializable {
    public static final w c = new w();
    private static final long serialVersionUID = 459996390165777884L;

    @Override // j$.time.chrono.m
    public final String q() {
        return "Japanese";
    }

    @Override // j$.time.chrono.m
    public final String v() {
        return "japanese";
    }

    @Override // j$.time.chrono.m
    public final b E(j$.time.temporal.m mVar) {
        if (mVar instanceof y) {
            return (y) mVar;
        }
        return new y(j$.time.h.F(mVar));
    }

    private w() {
    }

    @Override // j$.time.chrono.m
    public final n B(int i) {
        return z.s(i);
    }

    @Override // j$.time.chrono.m
    public final j$.time.temporal.t z(j$.time.temporal.a aVar) {
        switch (v.a[aVar.ordinal()]) {
            case 1:
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                throw new RuntimeException("Unsupported field: " + aVar);
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                z[] zVarArr = z.e;
                int i = zVarArr[zVarArr.length - 1].b.a;
                int i2 = 1000000000 - zVarArr[zVarArr.length - 1].b.a;
                int i3 = zVarArr[0].b.a;
                int i4 = 1;
                while (true) {
                    z[] zVarArr2 = z.e;
                    if (i4 >= zVarArr2.length) {
                        return j$.time.temporal.t.f(i2, 999999999 - i);
                    }
                    z zVar = zVarArr2[i4];
                    i2 = Math.min(i2, (zVar.b.a - i3) + 1);
                    i3 = zVar.b.a;
                    i4++;
                }
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                z zVar2 = z.d;
                long j = j$.time.temporal.a.DAY_OF_YEAR.b.c;
                for (z zVar3 : z.e) {
                    j = Math.min(j, ((zVar3.b.U() ? 366 : 365) - zVar3.b.R()) + 1);
                    if (zVar3.r() != null) {
                        j = Math.min(j, zVar3.r().b.R() - 1);
                    }
                }
                return j$.time.temporal.t.f(j, j$.time.temporal.a.DAY_OF_YEAR.b.d);
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                return j$.time.temporal.t.e(y.d.a, 999999999L);
            case 8:
                long j2 = z.d.a;
                z[] zVarArr3 = z.e;
                return j$.time.temporal.t.e(j2, zVarArr3[zVarArr3.length - 1].a);
            default:
                return aVar.b;
        }
    }

    @Override // j$.time.chrono.m
    public final j N(Instant instant, j$.time.a0 a0Var) {
        return l.F(this, instant, a0Var);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public Object writeReplace() {
        return new f0((byte) 1, this);
    }
}
