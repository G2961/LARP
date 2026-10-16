package j$.time.chrono;

import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class d0 extends d {
    private static final long serialVersionUID = 1300372329181994526L;
    public final transient j$.time.h a;

    @Override // j$.time.chrono.b
    public final e I(j$.time.l lVar) {
        return new g(this, lVar);
    }

    public d0(j$.time.h hVar) {
        Objects.requireNonNull(hVar, "isoDate");
        this.a = hVar;
    }

    @Override // j$.time.chrono.b
    public final m d() {
        return b0.c;
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final int hashCode() {
        b0.c.getClass();
        return this.a.hashCode() ^ (-1990173233);
    }

    @Override // j$.time.chrono.b
    public final n K() {
        return S() >= 1 ? e0.ROC : e0.BEFORE_ROC;
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.t k(j$.time.temporal.p pVar) {
        long j;
        if (pVar instanceof j$.time.temporal.a) {
            if (f(pVar)) {
                j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
                int i = c0.a[aVar.ordinal()];
                if (i == 1 || i == 2 || i == 3) {
                    return this.a.k(pVar);
                }
                if (i != 4) {
                    return b0.c.z(aVar);
                }
                j$.time.temporal.t tVar = j$.time.temporal.a.YEAR.b;
                if (S() <= 0) {
                    j = (-tVar.a) + 1912;
                } else {
                    j = tVar.d - 1911;
                }
                return j$.time.temporal.t.e(1L, j);
            }
            throw new RuntimeException(j$.time.d.a("Unsupported field: ", pVar));
        }
        return pVar.A(this);
    }

    @Override // j$.time.temporal.m
    public final long g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i = c0.a[((j$.time.temporal.a) pVar).ordinal()];
            if (i == 4) {
                int S = S();
                if (S < 1) {
                    S = 1 - S;
                }
                return S;
            }
            if (i == 5) {
                return ((S() * 12) + this.a.b) - 1;
            }
            if (i == 6) {
                return S();
            }
            if (i != 7) {
                return this.a.g(pVar);
            }
            return S() < 1 ? 0 : 1;
        }
        return pVar.M(this);
    }

    public final int S() {
        return this.a.a - 1911;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
    
        if (r2 != 7) goto L20;
     */
    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final d0 i(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            if (g(aVar) == j) {
                return this;
            }
            int[] iArr = c0.a;
            int i = iArr[aVar.ordinal()];
            if (i != 4) {
                if (i == 5) {
                    b0.c.z(aVar).b(j, aVar);
                    long S = S() * 12;
                    return U(this.a.b0(j - ((S + r10.b) - 1)));
                }
                if (i != 6) {
                }
            }
            int a = b0.c.z(aVar).a(j, aVar);
            int i2 = iArr[aVar.ordinal()];
            if (i2 == 4) {
                return U(this.a.h0(S() >= 1 ? a + 1911 : 1912 - a));
            }
            if (i2 == 6) {
                return U(this.a.h0(a + 1911));
            }
            if (i2 == 7) {
                return U(this.a.h0(1912 - S()));
            }
            return U(this.a.i(j, pVar));
        }
        return (d0) super.i(j, pVar);
    }

    @Override // j$.time.chrono.d
    /* renamed from: R */
    public final b j(j$.time.temporal.n nVar) {
        return (d0) super.j(nVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    public final Temporal j(j$.time.h hVar) {
        return (d0) super.j(hVar);
    }

    @Override // j$.time.chrono.d
    public final b P(long j) {
        return U(this.a.c0(j));
    }

    @Override // j$.time.chrono.d
    public final b M(long j) {
        return U(this.a.b0(j));
    }

    @Override // j$.time.chrono.d
    public final b F(long j) {
        return U(this.a.a0(j));
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.Temporal
    public final b l(long j, j$.time.temporal.r rVar) {
        return (d0) super.l(j, rVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    public final Temporal l(long j, j$.time.temporal.r rVar) {
        return (d0) super.l(j, rVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    public final b a(long j, j$.time.temporal.r rVar) {
        return (d0) super.a(j, rVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    public final Temporal a(long j, j$.time.temporal.r rVar) {
        return (d0) super.a(j, rVar);
    }

    public final d0 U(j$.time.h hVar) {
        return hVar.equals(this.a) ? this : new d0(hVar);
    }

    @Override // j$.time.chrono.b
    public final long H() {
        return this.a.H();
    }

    @Override // j$.time.chrono.d
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d0) {
            return this.a.equals(((d0) obj).a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new f0((byte) 7, this);
    }
}
