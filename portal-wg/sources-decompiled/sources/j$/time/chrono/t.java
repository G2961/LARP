package j$.time.chrono;

import j$.time.Instant;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class t extends a implements Serializable {
    public static final t c = new t();
    private static final long serialVersionUID = -1440403870442975015L;

    @Override // j$.time.chrono.m
    public final n B(int i) {
        if (i == 0) {
            return u.BCE;
        }
        if (i == 1) {
            return u.CE;
        }
        throw new RuntimeException("Invalid era: " + i);
    }

    @Override // j$.time.chrono.m
    public final String q() {
        return "ISO";
    }

    @Override // j$.time.chrono.m
    public final String v() {
        return "iso8601";
    }

    @Override // j$.time.chrono.m
    public final b E(j$.time.temporal.m mVar) {
        return j$.time.h.F(mVar);
    }

    private t() {
    }

    @Override // j$.time.chrono.m
    public final e J(j$.time.temporal.m mVar) {
        return j$.time.j.A(mVar);
    }

    @Override // j$.time.chrono.m
    public final j w(j$.time.temporal.m mVar) {
        return j$.time.e0.A(mVar);
    }

    @Override // j$.time.chrono.m
    public final j N(Instant instant, j$.time.a0 a0Var) {
        Objects.requireNonNull(instant, "instant");
        return j$.time.e0.s(instant.a, instant.b, a0Var);
    }

    public static boolean A(long j) {
        if ((3 & j) == 0) {
            return j % 100 != 0 || j % 400 == 0;
        }
        return false;
    }

    @Override // j$.time.chrono.m
    public final j$.time.temporal.t z(j$.time.temporal.a aVar) {
        return aVar.b;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public Object writeReplace() {
        return new f0((byte) 1, this);
    }
}
