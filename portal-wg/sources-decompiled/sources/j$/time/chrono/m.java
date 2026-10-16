package j$.time.chrono;

import j$.time.Instant;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public interface m extends Comparable {
    n B(int i);

    b E(j$.time.temporal.m mVar);

    j N(Instant instant, j$.time.a0 a0Var);

    boolean equals(Object obj);

    int hashCode();

    String q();

    String toString();

    String v();

    j$.time.temporal.t z(j$.time.temporal.a aVar);

    static m r(j$.time.temporal.m mVar) {
        Objects.requireNonNull(mVar, "temporal");
        m mVar2 = (m) mVar.b(j$.time.temporal.q.b);
        t tVar = t.c;
        if (mVar2 != null) {
            return mVar2;
        }
        Objects.requireNonNull(tVar, "defaultObj");
        return tVar;
    }

    static m of(String str) {
        ConcurrentHashMap concurrentHashMap = a.a;
        Objects.requireNonNull(str, "id");
        while (true) {
            ConcurrentHashMap concurrentHashMap2 = a.a;
            m mVar = (m) concurrentHashMap2.get(str);
            if (mVar == null) {
                mVar = (m) a.b.get(str);
            }
            if (mVar != null) {
                return mVar;
            }
            if (concurrentHashMap2.get("ISO") != null) {
                Iterator it = ServiceLoader.load(m.class).iterator();
                while (it.hasNext()) {
                    m mVar2 = (m) it.next();
                    if (str.equals(mVar2.q()) || str.equals(mVar2.v())) {
                        return mVar2;
                    }
                }
                throw new RuntimeException("Unknown chronology: ".concat(str));
            }
            p pVar = p.l;
            pVar.getClass();
            a.s(pVar, "Hijrah-umalqura");
            w wVar = w.c;
            wVar.getClass();
            a.s(wVar, "Japanese");
            b0 b0Var = b0.c;
            b0Var.getClass();
            a.s(b0Var, "Minguo");
            h0 h0Var = h0.c;
            h0Var.getClass();
            a.s(h0Var, "ThaiBuddhist");
            try {
                for (a aVar : Arrays.asList(new a[0])) {
                    if (!aVar.q().equals("ISO")) {
                        a.s(aVar, aVar.q());
                    }
                }
                t tVar = t.c;
                tVar.getClass();
                a.s(tVar, "ISO");
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }

    default e J(j$.time.temporal.m mVar) {
        try {
            return E(mVar).I(j$.time.l.F(mVar));
        } catch (j$.time.c e) {
            throw new RuntimeException("Unable to obtain ChronoLocalDateTime from TemporalAccessor: " + mVar.getClass(), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [j$.time.chrono.j] */
    default j w(j$.time.temporal.m mVar) {
        try {
            j$.time.a0 s = j$.time.a0.s(mVar);
            try {
                mVar = N(Instant.A(mVar), s);
                return mVar;
            } catch (j$.time.c unused) {
                return l.A(s, null, g.s(this, J(mVar)));
            }
        } catch (j$.time.c e) {
            throw new RuntimeException("Unable to obtain ChronoZonedDateTime from TemporalAccessor: " + mVar.getClass(), e);
        }
    }
}
