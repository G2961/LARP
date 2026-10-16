package j$.time.chrono;

import androidx.datastore.preferences.PreferencesProto$Value;
import j$.time.temporal.Temporal;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public abstract class d implements b, Temporal, j$.time.temporal.n, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    public abstract b F(long j);

    public abstract b M(long j);

    public abstract b P(long j);

    @Override // j$.time.temporal.Temporal
    public /* bridge */ /* synthetic */ Temporal a(long j, j$.time.temporal.r rVar) {
        return a(j, rVar);
    }

    public static b s(m mVar, Temporal temporal) {
        b bVar = (b) temporal;
        if (mVar.equals(bVar.d())) {
            return bVar;
        }
        throw new ClassCastException("Chronology mismatch, expected: " + mVar.q() + ", actual: " + bVar.d().q());
    }

    @Override // j$.time.temporal.Temporal
    public b l(long j, j$.time.temporal.r rVar) {
        boolean z = rVar instanceof j$.time.temporal.b;
        if (!z) {
            if (!z) {
                return s(d(), rVar.A(this, j));
            }
            throw new RuntimeException("Unsupported unit: " + rVar);
        }
        switch (c.a[((j$.time.temporal.b) rVar).ordinal()]) {
            case 1:
                return F(j);
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return F(Math.multiplyExact(j, 7));
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return M(j);
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return P(j);
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return P(Math.multiplyExact(j, 10));
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return P(Math.multiplyExact(j, 100));
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                return P(Math.multiplyExact(j, 1000));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return i(Math.addExact(g(aVar), j), (j$.time.temporal.p) aVar);
            default:
                throw new RuntimeException("Unsupported unit: " + rVar);
        }
    }

    @Override // j$.time.chrono.b, j$.time.temporal.Temporal
    public final long n(Temporal temporal, j$.time.temporal.r rVar) {
        Objects.requireNonNull(temporal, "endExclusive");
        b E = d().E(temporal);
        if (!(rVar instanceof j$.time.temporal.b)) {
            Objects.requireNonNull(rVar, "unit");
            return rVar.s(this, E);
        }
        switch (c.a[((j$.time.temporal.b) rVar).ordinal()]) {
            case 1:
                return E.H() - H();
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return (E.H() - H()) / 7;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return A(E);
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return A(E) / 12;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return A(E) / 120;
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return A(E) / 1200;
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                return A(E) / 12000;
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return E.g(aVar) - g(aVar);
            default:
                throw new RuntimeException("Unsupported unit: " + rVar);
        }
    }

    public final long A(b bVar) {
        if (d().z(j$.time.temporal.a.MONTH_OF_YEAR).d != 12) {
            throw new IllegalStateException("ChronoLocalDateImpl only supports Chronologies with 12 months per year");
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        long g = g(aVar) * 32;
        j$.time.temporal.a aVar2 = j$.time.temporal.a.DAY_OF_MONTH;
        return (((bVar.g(aVar) * 32) + bVar.e(aVar2)) - (g + e(aVar2))) / 32;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && compareTo((b) obj) == 0;
    }

    @Override // j$.time.chrono.b
    public int hashCode() {
        long H = H();
        return ((int) (H ^ (H >>> 32))) ^ d().hashCode();
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public b j(j$.time.temporal.n nVar) {
        return s(d(), nVar.c(this));
    }

    @Override // j$.time.chrono.b
    public final String toString() {
        long g = g(j$.time.temporal.a.YEAR_OF_ERA);
        long g2 = g(j$.time.temporal.a.MONTH_OF_YEAR);
        long g3 = g(j$.time.temporal.a.DAY_OF_MONTH);
        StringBuilder sb = new StringBuilder(30);
        sb.append(d().toString());
        sb.append(" ");
        sb.append(K());
        sb.append(" ");
        sb.append(g);
        sb.append(g2 < 10 ? "-0" : "-");
        sb.append(g2);
        sb.append(g3 < 10 ? "-0" : "-");
        sb.append(g3);
        return sb.toString();
    }

    @Override // j$.time.temporal.Temporal
    public b i(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            throw new RuntimeException(j$.time.d.a("Unsupported field: ", pVar));
        }
        return s(d(), pVar.P(this, j));
    }
}
