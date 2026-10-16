package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class z implements n, Serializable {
    public static final z d;
    public static final z[] e;
    private static final long serialVersionUID = 1466499369062886794L;
    public final transient int a;
    public final transient j$.time.h b;
    public final transient String c;

    static {
        z zVar = new z(-1, j$.time.h.X(1868, 1, 1), "Meiji");
        d = zVar;
        z zVar2 = new z(0, j$.time.h.X(1912, 7, 30), "Taisho");
        z zVar3 = new z(1, j$.time.h.X(1926, 12, 25), "Showa");
        z zVar4 = new z(2, j$.time.h.X(1989, 1, 8), "Heisei");
        z zVar5 = new z(3, j$.time.h.X(2019, 5, 1), "Reiwa");
        e = r7;
        z[] zVarArr = {zVar, zVar2, zVar3, zVar4, zVar5};
    }

    public final z r() {
        if (this == e[r0.length - 1]) {
            return null;
        }
        return s(this.a + 1);
    }

    public z(int i, j$.time.h hVar, String str) {
        this.a = i;
        this.b = hVar;
        this.c = str;
    }

    public static z s(int i) {
        int i2 = i + 1;
        if (i2 >= 0) {
            z[] zVarArr = e;
            if (i2 < zVarArr.length) {
                return zVarArr[i2];
            }
        }
        throw new RuntimeException("Invalid era: " + i);
    }

    public static z q(j$.time.h hVar) {
        if (hVar.T(y.d)) {
            throw new RuntimeException("JapaneseDate before Meiji 6 are not supported");
        }
        for (int length = e.length - 1; length >= 0; length--) {
            z zVar = e[length];
            if (hVar.compareTo(zVar.b) >= 0) {
                return zVar;
            }
        }
        return null;
    }

    @Override // j$.time.chrono.n
    public final int getValue() {
        return this.a;
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.t k(j$.time.temporal.p pVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        if (pVar == aVar) {
            return w.c.z(aVar);
        }
        return super.k(pVar);
    }

    public final String toString() {
        return this.c;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new f0((byte) 5, this);
    }
}
