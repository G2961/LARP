package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.Removed;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class JobNode extends LockFreeLinkedListNode implements DisposableHandle, Incomplete, Function1 {
    public JobSupport job;

    @Override // kotlinx.coroutines.DisposableHandle
    public final void dispose() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        JobSupport job = getJob();
        while (true) {
            Object state$kotlinx_coroutines_core = job.getState$kotlinx_coroutines_core();
            if (state$kotlinx_coroutines_core instanceof JobNode) {
                if (state$kotlinx_coroutines_core == this) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = JobSupport._state$FU;
                    Empty empty = AwaitKt.EMPTY_ACTIVE;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(job, state$kotlinx_coroutines_core, empty)) {
                        if (atomicReferenceFieldUpdater2.get(job) != state$kotlinx_coroutines_core) {
                            break;
                        }
                    }
                    return;
                }
                return;
            }
            if (!(state$kotlinx_coroutines_core instanceof Incomplete) || ((Incomplete) state$kotlinx_coroutines_core).getList() == null) {
                return;
            }
            while (true) {
                Object next = getNext();
                if (!(next instanceof Removed)) {
                    if (next == this) {
                        return;
                    }
                    Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) next;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = LockFreeLinkedListNode._removedRef$FU;
                    Removed removed = (Removed) atomicReferenceFieldUpdater3.get(lockFreeLinkedListNode);
                    if (removed == null) {
                        removed = new Removed(lockFreeLinkedListNode);
                        atomicReferenceFieldUpdater3.lazySet(lockFreeLinkedListNode, removed);
                    }
                    do {
                        atomicReferenceFieldUpdater = LockFreeLinkedListNode._next$FU;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, next, removed)) {
                            lockFreeLinkedListNode.correctPrev();
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == next);
                } else {
                    return;
                }
            }
        }
    }

    public final JobSupport getJob() {
        JobSupport jobSupport = this.job;
        if (jobSupport != null) {
            return jobSupport;
        }
        Intrinsics.throwUninitializedPropertyAccessException("job");
        throw null;
    }

    @Override // kotlinx.coroutines.Incomplete
    public final NodeList getList() {
        return null;
    }

    public Job getParent() {
        return getJob();
    }

    public abstract void invoke(Throwable th);

    @Override // kotlinx.coroutines.Incomplete
    public final boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public final String toString() {
        return getClass().getSimpleName() + '@' + AwaitKt.getHexAddress(this) + "[job@" + AwaitKt.getHexAddress(getJob()) + ']';
    }
}
