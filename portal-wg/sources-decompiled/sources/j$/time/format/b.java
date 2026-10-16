package j$.time.format;

import androidx.datastore.preferences.PreferencesProto$Value;
import j$.time.a0;
import j$.time.b0;

/* loaded from: classes2.dex */
public final /* synthetic */ class b {
    public final /* synthetic */ int a;

    public /* synthetic */ b(int i) {
        this.a = i;
    }

    public final Object a(j$.time.temporal.m mVar) {
        switch (this.a) {
            case 0:
                a0 a0Var = (a0) mVar.b(j$.time.temporal.q.a);
                if (a0Var == null || (a0Var instanceof b0)) {
                    return null;
                }
                return a0Var;
            case 1:
                return (a0) mVar.b(j$.time.temporal.q.a);
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return (j$.time.chrono.m) mVar.b(j$.time.temporal.q.b);
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return (j$.time.temporal.r) mVar.b(j$.time.temporal.q.c);
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                j$.time.temporal.a aVar = j$.time.temporal.a.OFFSET_SECONDS;
                if (mVar.f(aVar)) {
                    return b0.U(mVar.e(aVar));
                }
                return null;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                a0 a0Var2 = (a0) mVar.b(j$.time.temporal.q.a);
                return a0Var2 != null ? a0Var2 : (a0) mVar.b(j$.time.temporal.q.d);
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                j$.time.temporal.a aVar2 = j$.time.temporal.a.EPOCH_DAY;
                if (mVar.f(aVar2)) {
                    return j$.time.h.Y(mVar.g(aVar2));
                }
                return null;
            default:
                j$.time.temporal.a aVar3 = j$.time.temporal.a.NANO_OF_DAY;
                if (mVar.f(aVar3)) {
                    return j$.time.l.P(mVar.g(aVar3));
                }
                return null;
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "ZoneId";
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return "Chronology";
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return "Precision";
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return "ZoneOffset";
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return "Zone";
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return "LocalDate";
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                return "LocalTime";
            default:
                return super.toString();
        }
    }
}
