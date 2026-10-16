package kotlinx.coroutines.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KCallable;
import kotlinx.coroutines.AwaitKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class LockFreeLinkedListNode$toString$1 extends CallableReference implements Function0, KCallable {
    public final boolean syntheticJavaProperty;

    public LockFreeLinkedListNode$toString$1(LockFreeLinkedListNode lockFreeLinkedListNode) {
        super(lockFreeLinkedListNode, AwaitKt.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", true);
        this.syntheticJavaProperty = false;
    }

    public final KCallable compute() {
        if (this.syntheticJavaProperty) {
            return this;
        }
        KCallable kCallable = this.reflected;
        if (kCallable == null) {
            Reflection.factory.getClass();
            this.reflected = this;
            return this;
        }
        return kCallable;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof LockFreeLinkedListNode$toString$1) {
                LockFreeLinkedListNode$toString$1 lockFreeLinkedListNode$toString$1 = (LockFreeLinkedListNode$toString$1) obj;
                if (getOwner().equals(lockFreeLinkedListNode$toString$1.getOwner()) && this.name.equals(lockFreeLinkedListNode$toString$1.name) && this.signature.equals(lockFreeLinkedListNode$toString$1.signature) && this.receiver.equals(lockFreeLinkedListNode$toString$1.receiver)) {
                    return true;
                }
                return false;
            }
            if (obj instanceof LockFreeLinkedListNode$toString$1) {
                return obj.equals(compute());
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.signature.hashCode() + ((this.name.hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.receiver.getClass().getSimpleName();
    }

    public final String toString() {
        KCallable compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + this.name + " (Kotlin reflection is not available)";
    }
}
