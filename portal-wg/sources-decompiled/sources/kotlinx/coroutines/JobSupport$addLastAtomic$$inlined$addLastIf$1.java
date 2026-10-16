package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.internal.AtomicKt;
import kotlinx.coroutines.internal.AtomicOp;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class JobSupport$addLastAtomic$$inlined$addLastIf$1 extends AtomicOp {
    public final /* synthetic */ Incomplete $expect$inlined;
    public final JobNode newNode;
    public NodeList oldNext;
    public final /* synthetic */ JobSupport this$0;

    public JobSupport$addLastAtomic$$inlined$addLastIf$1(JobNode jobNode, JobSupport jobSupport, Incomplete incomplete) {
        this.this$0 = jobSupport;
        this.$expect$inlined = incomplete;
        this.newNode = jobNode;
    }

    @Override // kotlinx.coroutines.internal.AtomicOp
    public final void complete(Object obj, Object obj2) {
        boolean z;
        Incomplete incomplete;
        LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) obj;
        if (obj2 == null) {
            z = true;
        } else {
            z = false;
        }
        JobNode jobNode = this.newNode;
        if (z) {
            incomplete = jobNode;
        } else {
            incomplete = this.oldNext;
        }
        if (incomplete != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = LockFreeLinkedListNode._next$FU;
            while (!atomicReferenceFieldUpdater.compareAndSet(lockFreeLinkedListNode, this, incomplete)) {
                if (atomicReferenceFieldUpdater.get(lockFreeLinkedListNode) != this) {
                    return;
                }
            }
            if (z) {
                NodeList nodeList = this.oldNext;
                Intrinsics.checkNotNull(nodeList);
                jobNode.finishAdd(nodeList);
            }
        }
    }

    @Override // kotlinx.coroutines.internal.AtomicOp
    public final SafeFlow prepare(Object obj) {
        if (this.this$0.getState$kotlinx_coroutines_core() == this.$expect$inlined) {
            return null;
        }
        return AtomicKt.CONDITION_FALSE;
    }
}
