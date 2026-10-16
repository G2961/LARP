package kotlinx.coroutines.sync;

import androidx.datastore.core.SingleProcessDataStore$actor$1;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.internal.AtomicKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.sync.MutexImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class SemaphoreImpl {
    private volatile int _availablePermits;
    private volatile long deqIdx;
    private volatile long enqIdx;
    private volatile Object head;
    public final SingleProcessDataStore$actor$1 onCancellationRelease;
    private volatile Object tail;
    public static final AtomicReferenceFieldUpdater head$FU = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "head");
    public static final AtomicLongFieldUpdater deqIdx$FU = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "deqIdx");
    public static final AtomicReferenceFieldUpdater tail$FU = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "tail");
    public static final AtomicLongFieldUpdater enqIdx$FU = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "enqIdx");
    public static final AtomicIntegerFieldUpdater _availablePermits$FU = AtomicIntegerFieldUpdater.newUpdater(SemaphoreImpl.class, "_availablePermits");

    public SemaphoreImpl() {
        SemaphoreSegment semaphoreSegment = new SemaphoreSegment(0L, null, 2);
        this.head = semaphoreSegment;
        this.tail = semaphoreSegment;
        this._availablePermits = 1;
        this.onCancellationRelease = new SingleProcessDataStore$actor$1(1, this);
    }

    public final void acquire(MutexImpl.CancellableContinuationWithOwner cancellableContinuationWithOwner) {
        Object findSegmentInternal;
        SemaphoreSegment semaphoreSegment;
        CancellableContinuationImpl cancellableContinuationImpl = cancellableContinuationWithOwner.cont;
        MutexImpl mutexImpl = MutexImpl.this;
        while (true) {
            int andDecrement = _availablePermits$FU.getAndDecrement(this);
            if (andDecrement <= 1) {
                Unit unit = Unit.INSTANCE;
                if (andDecrement > 0) {
                    MutexImpl.owner$FU.set(mutexImpl, null);
                    cancellableContinuationImpl.resume(unit, new MutexImpl$CancellableContinuationWithOwner$resume$2(mutexImpl, cancellableContinuationWithOwner, 0));
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = tail$FU;
                SemaphoreSegment semaphoreSegment2 = (SemaphoreSegment) atomicReferenceFieldUpdater.get(this);
                long andIncrement = enqIdx$FU.getAndIncrement(this);
                SemaphoreImpl$addAcquireToQueue$createNewSegment$1 semaphoreImpl$addAcquireToQueue$createNewSegment$1 = SemaphoreImpl$addAcquireToQueue$createNewSegment$1.INSTANCE;
                long j = andIncrement / SemaphoreKt.SEGMENT_SIZE;
                while (true) {
                    findSegmentInternal = AtomicKt.findSegmentInternal(semaphoreSegment2, j, semaphoreImpl$addAcquireToQueue$createNewSegment$1);
                    if (!AtomicKt.m4isClosedimpl(findSegmentInternal)) {
                        Segment m3getSegmentimpl = AtomicKt.m3getSegmentimpl(findSegmentInternal);
                        while (true) {
                            Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                            semaphoreSegment = semaphoreSegment2;
                            if (segment.id >= m3getSegmentimpl.id) {
                                break;
                            }
                            if (!m3getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                                break;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, segment, m3getSegmentimpl)) {
                                if (atomicReferenceFieldUpdater.get(this) != segment) {
                                    if (m3getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                                        m3getSegmentimpl.remove();
                                    }
                                    semaphoreSegment2 = semaphoreSegment;
                                }
                            }
                            if (segment.decPointers$kotlinx_coroutines_core()) {
                                segment.remove();
                            }
                        }
                    } else {
                        break;
                    }
                    semaphoreSegment2 = semaphoreSegment;
                }
                SemaphoreSegment semaphoreSegment3 = (SemaphoreSegment) AtomicKt.m3getSegmentimpl(findSegmentInternal);
                AtomicReferenceArray atomicReferenceArray = semaphoreSegment3.acquirers;
                int i = (int) (andIncrement % SemaphoreKt.SEGMENT_SIZE);
                while (!atomicReferenceArray.compareAndSet(i, null, cancellableContinuationWithOwner)) {
                    if (atomicReferenceArray.get(i) != null) {
                        SafeFlow safeFlow = SemaphoreKt.PERMIT;
                        SafeFlow safeFlow2 = SemaphoreKt.TAKEN;
                        while (!atomicReferenceArray.compareAndSet(i, safeFlow, safeFlow2)) {
                            if (atomicReferenceArray.get(i) != safeFlow) {
                                break;
                            }
                        }
                        MutexImpl.owner$FU.set(mutexImpl, null);
                        cancellableContinuationImpl.resume(unit, new MutexImpl$CancellableContinuationWithOwner$resume$2(mutexImpl, cancellableContinuationWithOwner, 0));
                        return;
                    }
                }
                cancellableContinuationWithOwner.invokeOnCancellation(semaphoreSegment3, i);
                return;
            }
        }
    }

    public final void release() {
        boolean z;
        int i;
        Object findSegmentInternal;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = _availablePermits$FU;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            z = true;
            if (andIncrement < 1) {
                if (andIncrement < 0) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = head$FU;
                    SemaphoreSegment semaphoreSegment = (SemaphoreSegment) atomicReferenceFieldUpdater.get(this);
                    long andIncrement2 = deqIdx$FU.getAndIncrement(this);
                    long j = andIncrement2 / SemaphoreKt.SEGMENT_SIZE;
                    SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 semaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 = SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1.INSTANCE;
                    while (true) {
                        findSegmentInternal = AtomicKt.findSegmentInternal(semaphoreSegment, j, semaphoreImpl$tryResumeNextFromQueue$createNewSegment$1);
                        if (!AtomicKt.m4isClosedimpl(findSegmentInternal)) {
                            Segment m3getSegmentimpl = AtomicKt.m3getSegmentimpl(findSegmentInternal);
                            while (true) {
                                Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                                if (segment.id >= m3getSegmentimpl.id) {
                                    break;
                                }
                                if (!m3getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                                    break;
                                }
                                while (!atomicReferenceFieldUpdater.compareAndSet(this, segment, m3getSegmentimpl)) {
                                    if (atomicReferenceFieldUpdater.get(this) != segment) {
                                        if (m3getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                                            m3getSegmentimpl.remove();
                                        }
                                    }
                                }
                                if (segment.decPointers$kotlinx_coroutines_core()) {
                                    segment.remove();
                                }
                            }
                        } else {
                            break;
                        }
                    }
                    SemaphoreSegment semaphoreSegment2 = (SemaphoreSegment) AtomicKt.m3getSegmentimpl(findSegmentInternal);
                    AtomicReferenceArray atomicReferenceArray = semaphoreSegment2.acquirers;
                    semaphoreSegment2.cleanPrev();
                    boolean z2 = false;
                    if (semaphoreSegment2.id <= j) {
                        int i2 = (int) (andIncrement2 % SemaphoreKt.SEGMENT_SIZE);
                        Object andSet = atomicReferenceArray.getAndSet(i2, SemaphoreKt.PERMIT);
                        if (andSet == null) {
                            int i3 = SemaphoreKt.MAX_SPIN_CYCLES;
                            int i4 = 0;
                            while (true) {
                                if (i4 < i3) {
                                    if (atomicReferenceArray.get(i2) == SemaphoreKt.TAKEN) {
                                        break;
                                    } else {
                                        i4++;
                                    }
                                } else {
                                    SafeFlow safeFlow = SemaphoreKt.PERMIT;
                                    SafeFlow safeFlow2 = SemaphoreKt.BROKEN;
                                    while (true) {
                                        if (atomicReferenceArray.compareAndSet(i2, safeFlow, safeFlow2)) {
                                            z2 = true;
                                            break;
                                        } else if (atomicReferenceArray.get(i2) != safeFlow) {
                                            break;
                                        }
                                    }
                                    z = true ^ z2;
                                }
                            }
                        } else if (andSet != SemaphoreKt.CANCELLED) {
                            if (andSet instanceof CancellableContinuation) {
                                CancellableContinuation cancellableContinuation = (CancellableContinuation) andSet;
                                SafeFlow tryResume = cancellableContinuation.tryResume(Unit.INSTANCE, this.onCancellationRelease);
                                if (tryResume != null) {
                                    cancellableContinuation.completeResume(tryResume);
                                }
                            } else {
                                throw new IllegalStateException(("unexpected: " + andSet).toString());
                            }
                        }
                    }
                    z = false;
                } else {
                    return;
                }
            } else {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 1));
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
        } while (!z);
    }
}
