package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class JobImpl extends JobSupport {
    public final boolean handlesException;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JobImpl() {
        super(true);
        ChildHandleNode childHandleNode;
        ChildHandleNode childHandleNode2;
        boolean z = true;
        initParentJob(null);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = JobSupport._parentHandle$FU;
        ChildHandle childHandle = (ChildHandle) atomicReferenceFieldUpdater.get(this);
        if (childHandle instanceof ChildHandleNode) {
            childHandleNode = (ChildHandleNode) childHandle;
        } else {
            childHandleNode = null;
        }
        if (childHandleNode != null) {
            JobSupport job = childHandleNode.getJob();
            while (!job.getHandlesException$kotlinx_coroutines_core()) {
                ChildHandle childHandle2 = (ChildHandle) atomicReferenceFieldUpdater.get(job);
                if (childHandle2 instanceof ChildHandleNode) {
                    childHandleNode2 = (ChildHandleNode) childHandle2;
                } else {
                    childHandleNode2 = null;
                }
                if (childHandleNode2 != null) {
                    job = childHandleNode2.getJob();
                }
            }
            this.handlesException = z;
        }
        z = false;
        this.handlesException = z;
    }

    @Override // kotlinx.coroutines.JobSupport
    public final boolean getHandlesException$kotlinx_coroutines_core() {
        return this.handlesException;
    }

    @Override // kotlinx.coroutines.JobSupport
    public final boolean getOnCancelComplete$kotlinx_coroutines_core() {
        return true;
    }
}
