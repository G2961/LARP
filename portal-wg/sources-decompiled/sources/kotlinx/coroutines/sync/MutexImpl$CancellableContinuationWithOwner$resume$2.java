package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.sync.MutexImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class MutexImpl$CancellableContinuationWithOwner$resume$2 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MutexImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MutexImpl$CancellableContinuationWithOwner$resume$2(MutexImpl mutexImpl, MutexImpl.CancellableContinuationWithOwner cancellableContinuationWithOwner, int i) {
        super(1);
        this.$r8$classId = i;
        this.this$0 = mutexImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.unlock();
                return Unit.INSTANCE;
            default:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = MutexImpl.owner$FU;
                MutexImpl mutexImpl = this.this$0;
                atomicReferenceFieldUpdater.set(mutexImpl, null);
                mutexImpl.unlock();
                return Unit.INSTANCE;
        }
    }
}
