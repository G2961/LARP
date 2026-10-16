package j$.time.temporal;

import java.util.Objects;

/* loaded from: classes2.dex */
public interface m {
    boolean f(p pVar);

    long g(p pVar);

    default t k(p pVar) {
        if (pVar instanceof a) {
            if (!f(pVar)) {
                throw new RuntimeException(j$.time.d.a("Unsupported field: ", pVar));
            }
            return ((a) pVar).b;
        }
        Objects.requireNonNull(pVar, "field");
        return pVar.A(this);
    }

    default int e(p pVar) {
        t k = k(pVar);
        if (k.a < -2147483648L || k.d > 2147483647L) {
            throw new RuntimeException("Invalid field " + pVar + " for get() method, use getLong() instead");
        }
        long g = g(pVar);
        if (k.d(g)) {
            return (int) g;
        }
        throw new RuntimeException("Invalid value for " + pVar + " (valid values " + k + "): " + g);
    }

    default Object b(j$.time.format.b bVar) {
        if (bVar == q.a || bVar == q.b || bVar == q.c) {
            return null;
        }
        return bVar.a(this);
    }
}
