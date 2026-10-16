package kotlin.jvm.internal;

import kotlin.Function;
import kotlin.jvm.internal.CallableReference;
import kotlin.reflect.KCallable;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class FunctionReferenceImpl extends CallableReference implements FunctionBase, KCallable, Function {
    public final int arity;
    public final int flags;

    public FunctionReferenceImpl(int i, Class cls, String str, String str2, int i2) {
        this(i, CallableReference.NoReceiver.INSTANCE, cls, str, str2, i2, 0);
    }

    public final KCallable computeReflected() {
        Reflection.factory.getClass();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof FunctionReferenceImpl) {
                FunctionReferenceImpl functionReferenceImpl = (FunctionReferenceImpl) obj;
                if (this.name.equals(functionReferenceImpl.name) && this.signature.equals(functionReferenceImpl.signature) && this.flags == functionReferenceImpl.flags && this.arity == functionReferenceImpl.arity && this.receiver.equals(functionReferenceImpl.receiver) && getOwner().equals(functionReferenceImpl.getOwner())) {
                    return true;
                }
                return false;
            }
            if (obj instanceof FunctionReferenceImpl) {
                KCallable kCallable = this.reflected;
                if (kCallable == null) {
                    computeReflected();
                    this.reflected = this;
                    kCallable = this;
                }
                return obj.equals(kCallable);
            }
            return false;
        }
        return true;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public final int getArity() {
        return this.arity;
    }

    public final int hashCode() {
        getOwner();
        return this.signature.hashCode() + ((this.name.hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        KCallable kCallable = this.reflected;
        if (kCallable == null) {
            computeReflected();
            this.reflected = this;
            kCallable = this;
        }
        if (kCallable != this) {
            return kCallable.toString();
        }
        String str = this.name;
        if ("<init>".equals(str)) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + str + " (Kotlin reflection is not available)";
    }

    public FunctionReferenceImpl(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }
}
