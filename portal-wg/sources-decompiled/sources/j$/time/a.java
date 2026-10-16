package j$.time;

import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class a extends b implements Serializable {
    public static final a b;
    private static final long serialVersionUID = 6740630888130243051L;
    public final a0 a;

    public a(a0 a0Var) {
        this.a = a0Var;
    }

    static {
        System.currentTimeMillis();
        b = new a(b0.e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.a.equals(((a) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1;
    }

    public final String toString() {
        return "SystemClock[" + this.a + "]";
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
    }
}
