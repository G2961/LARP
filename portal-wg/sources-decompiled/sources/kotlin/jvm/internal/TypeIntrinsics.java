package kotlin.jvm.internal;

import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class TypeIntrinsics {
    public static void beforeCheckcastToFunctionOfArity(int i, Object obj) {
        int i2;
        if (obj != null) {
            if (obj instanceof Function) {
                if (obj instanceof FunctionBase) {
                    i2 = ((FunctionBase) obj).getArity();
                } else if (obj instanceof Function0) {
                    i2 = 0;
                } else if (obj instanceof Function1) {
                    i2 = 1;
                } else if (obj instanceof Function2) {
                    i2 = 2;
                } else if (obj instanceof Function3) {
                    i2 = 3;
                } else {
                    i2 = -1;
                }
                if (i2 == i) {
                    return;
                }
            }
            throwCce(obj, "kotlin.jvm.functions.Function" + i);
            throw null;
        }
    }

    public static void throwCce(Object obj, String str) {
        String name;
        if (obj == null) {
            name = "null";
        } else {
            name = obj.getClass().getName();
        }
        ClassCastException classCastException = new ClassCastException(name + " cannot be cast to " + str);
        Intrinsics.sanitizeStackTrace(classCastException, TypeIntrinsics.class.getName());
        throw classCastException;
    }
}
