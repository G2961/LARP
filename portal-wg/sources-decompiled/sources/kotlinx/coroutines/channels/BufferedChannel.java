package kotlinx.coroutines.channels;

import androidx.datastore.core.SingleProcessDataStore;
import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.internal.AtomicKt;
import kotlinx.coroutines.internal.ConcurrentLinkedListNode;
import kotlinx.coroutines.internal.Segment;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class BufferedChannel {
    private volatile Object _closeCause;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;
    public final int capacity;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;
    public static final AtomicLongFieldUpdater sendersAndCloseStatus$FU = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "sendersAndCloseStatus");
    public static final AtomicLongFieldUpdater receivers$FU = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "receivers");
    public static final AtomicLongFieldUpdater bufferEnd$FU = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "bufferEnd");
    public static final AtomicLongFieldUpdater completedExpandBuffersAndPauseFlag$FU = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "completedExpandBuffersAndPauseFlag");
    public static final AtomicReferenceFieldUpdater sendSegment$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "sendSegment");
    public static final AtomicReferenceFieldUpdater receiveSegment$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "receiveSegment");
    public static final AtomicReferenceFieldUpdater bufferEndSegment$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "bufferEndSegment");
    public static final AtomicReferenceFieldUpdater _closeCause$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "_closeCause");
    public static final AtomicReferenceFieldUpdater closeHandler$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "closeHandler");

    public BufferedChannel(int i) {
        long j;
        this.capacity = i;
        if (i >= 0) {
            ChannelSegment channelSegment = BufferedChannelKt.NULL_SEGMENT;
            if (i != 0) {
                if (i != Integer.MAX_VALUE) {
                    j = i;
                } else {
                    j = Long.MAX_VALUE;
                }
            } else {
                j = 0;
            }
            this.bufferEnd = j;
            this.completedExpandBuffersAndPauseFlag = bufferEnd$FU.get(this);
            ChannelSegment channelSegment2 = new ChannelSegment(0L, null, this, 3);
            this.sendSegment = channelSegment2;
            this.receiveSegment = channelSegment2;
            if (isRendezvousOrUnlimited()) {
                channelSegment2 = BufferedChannelKt.NULL_SEGMENT;
                Intrinsics.checkNotNull(channelSegment2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
            }
            this.bufferEndSegment = channelSegment2;
            this._closeCause = BufferedChannelKt.NO_CLOSE_CAUSE;
            return;
        }
        throw new IllegalArgumentException(("Invalid channel capacity: " + i + ", should be >=0").toString());
    }

    public static void incCompletedExpandBufferAttempts$default(BufferedChannel bufferedChannel) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = completedExpandBuffersAndPauseFlag$FU;
        if ((atomicLongFieldUpdater.addAndGet(bufferedChannel, 1L) & 4611686018427387904L) == 0) {
            return;
        }
        do {
        } while ((atomicLongFieldUpdater.get(bufferedChannel) & 4611686018427387904L) != 0);
    }

    public static boolean tryResumeSender(Object obj) {
        if (obj instanceof CancellableContinuation) {
            CancellableContinuation cancellableContinuation = (CancellableContinuation) obj;
            ChannelSegment channelSegment = BufferedChannelKt.NULL_SEGMENT;
            SafeFlow tryResume = cancellableContinuation.tryResume(Unit.INSTANCE, null);
            if (tryResume != null) {
                cancellableContinuation.completeResume(tryResume);
                return true;
            }
            return false;
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    public final boolean bufferOrRendezvousSend(long j) {
        if (j >= bufferEnd$FU.get(this) && j >= receivers$FU.get(this) + this.capacity) {
            return false;
        }
        return true;
    }

    public final ChannelSegment completeClose(long j) {
        Object obj;
        Object obj2 = bufferEndSegment$FU.get(this);
        ChannelSegment channelSegment = (ChannelSegment) sendSegment$FU.get(this);
        if (channelSegment.id > ((ChannelSegment) obj2).id) {
            obj2 = channelSegment;
        }
        ChannelSegment channelSegment2 = (ChannelSegment) receiveSegment$FU.get(this);
        if (channelSegment2.id > ((ChannelSegment) obj2).id) {
            obj2 = channelSegment2;
        }
        ConcurrentLinkedListNode concurrentLinkedListNode = (ConcurrentLinkedListNode) obj2;
        loop0: while (true) {
            concurrentLinkedListNode.getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ConcurrentLinkedListNode._next$FU;
            Object obj3 = atomicReferenceFieldUpdater.get(concurrentLinkedListNode);
            SafeFlow safeFlow = AtomicKt.CLOSED;
            obj = null;
            if (obj3 == safeFlow) {
                break;
            }
            ConcurrentLinkedListNode concurrentLinkedListNode2 = (ConcurrentLinkedListNode) obj3;
            if (concurrentLinkedListNode2 == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(concurrentLinkedListNode, null, safeFlow)) {
                    if (atomicReferenceFieldUpdater.get(concurrentLinkedListNode) != null) {
                        break;
                    }
                }
                break loop0;
            }
            concurrentLinkedListNode = concurrentLinkedListNode2;
        }
        ChannelSegment channelSegment3 = (ChannelSegment) concurrentLinkedListNode;
        loop2: for (ChannelSegment channelSegment4 = channelSegment3; channelSegment4 != null; channelSegment4 = (ChannelSegment) ((ConcurrentLinkedListNode) ConcurrentLinkedListNode._prev$FU.get(channelSegment4))) {
            for (int i = BufferedChannelKt.SEGMENT_SIZE - 1; -1 < i; i--) {
                if ((channelSegment4.id * BufferedChannelKt.SEGMENT_SIZE) + i < j) {
                    break loop2;
                }
                while (true) {
                    Object state$kotlinx_coroutines_core = channelSegment4.getState$kotlinx_coroutines_core(i);
                    if (state$kotlinx_coroutines_core != null && state$kotlinx_coroutines_core != BufferedChannelKt.IN_BUFFER) {
                        if (state$kotlinx_coroutines_core instanceof WaiterEB) {
                            if (channelSegment4.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core, i, BufferedChannelKt.CHANNEL_CLOSED)) {
                                obj = AtomicKt.m5plusFjFbRPM(obj, ((WaiterEB) state$kotlinx_coroutines_core).waiter);
                                channelSegment4.onCancelledRequest(i, true);
                                break;
                            }
                        } else {
                            if (!(state$kotlinx_coroutines_core instanceof Waiter)) {
                                break;
                            }
                            if (channelSegment4.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core, i, BufferedChannelKt.CHANNEL_CLOSED)) {
                                obj = AtomicKt.m5plusFjFbRPM(obj, state$kotlinx_coroutines_core);
                                channelSegment4.onCancelledRequest(i, true);
                                break;
                            }
                        }
                    } else if (channelSegment4.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core, i, BufferedChannelKt.CHANNEL_CLOSED)) {
                        channelSegment4.onSlotCleaned();
                        break;
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                resumeWaiterOnClosedChannel((Waiter) obj, true);
                return channelSegment3;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                resumeWaiterOnClosedChannel((Waiter) arrayList.get(size), true);
            }
        }
        return channelSegment3;
    }

    public final void completeCloseOrCancel() {
        isClosed(sendersAndCloseStatus$FU.get(this), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x00bd, code lost:
    
        if ((r0.addAndGet(r15, r4 - r8) & 4611686018427387904L) != 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x00c6, code lost:
    
        if ((r0.get(r15) & 4611686018427387904L) == 0) goto L144;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void expandBuffer() {
        Object findSegmentInternal;
        if (isRendezvousOrUnlimited()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = bufferEndSegment$FU;
        ChannelSegment channelSegment = (ChannelSegment) atomicReferenceFieldUpdater.get(this);
        loop0: while (true) {
            long andIncrement = bufferEnd$FU.getAndIncrement(this);
            long j = andIncrement / BufferedChannelKt.SEGMENT_SIZE;
            if (getSendersCounter$kotlinx_coroutines_core() <= andIncrement) {
                if (channelSegment.id < j && channelSegment.getNext() != null) {
                    moveSegmentBufferEndToSpecifiedOrLast(j, channelSegment);
                }
                incCompletedExpandBufferAttempts$default(this);
                return;
            }
            if (channelSegment.id != j) {
                BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
                while (true) {
                    findSegmentInternal = AtomicKt.findSegmentInternal(channelSegment, j, bufferedChannelKt$createSegmentFunction$1);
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
                ChannelSegment channelSegment2 = null;
                if (AtomicKt.m4isClosedimpl(findSegmentInternal)) {
                    completeCloseOrCancel();
                    moveSegmentBufferEndToSpecifiedOrLast(j, channelSegment);
                    incCompletedExpandBufferAttempts$default(this);
                } else {
                    ChannelSegment channelSegment3 = (ChannelSegment) AtomicKt.m3getSegmentimpl(findSegmentInternal);
                    long j2 = channelSegment3.id;
                    if (j2 > j) {
                        long j3 = j2 * BufferedChannelKt.SEGMENT_SIZE;
                        if (bufferEnd$FU.compareAndSet(this, 1 + andIncrement, j3)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = completedExpandBuffersAndPauseFlag$FU;
                        } else {
                            incCompletedExpandBufferAttempts$default(this);
                        }
                    } else {
                        channelSegment2 = channelSegment3;
                    }
                }
                if (channelSegment2 == null) {
                    continue;
                } else {
                    channelSegment = channelSegment2;
                }
            }
            int i = (int) (andIncrement % BufferedChannelKt.SEGMENT_SIZE);
            Object state$kotlinx_coroutines_core = channelSegment.getState$kotlinx_coroutines_core(i);
            boolean z = state$kotlinx_coroutines_core instanceof Waiter;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = receivers$FU;
            if (!z || andIncrement < atomicLongFieldUpdater2.get(this) || !channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core, i, BufferedChannelKt.RESUMING_BY_EB)) {
                while (true) {
                    Object state$kotlinx_coroutines_core2 = channelSegment.getState$kotlinx_coroutines_core(i);
                    if (state$kotlinx_coroutines_core2 instanceof Waiter) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i, new WaiterEB((Waiter) state$kotlinx_coroutines_core2))) {
                                break loop0;
                            }
                        } else if (channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i, BufferedChannelKt.RESUMING_BY_EB)) {
                            if (tryResumeSender(state$kotlinx_coroutines_core2)) {
                                channelSegment.setState$kotlinx_coroutines_core(i, BufferedChannelKt.BUFFERED);
                                break;
                            } else {
                                channelSegment.setState$kotlinx_coroutines_core(i, BufferedChannelKt.INTERRUPTED_SEND);
                                channelSegment.onSlotCleaned();
                            }
                        }
                    } else if (state$kotlinx_coroutines_core2 != BufferedChannelKt.INTERRUPTED_SEND) {
                        if (state$kotlinx_coroutines_core2 == null) {
                            if (channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i, BufferedChannelKt.IN_BUFFER)) {
                                break loop0;
                            }
                        } else {
                            if (state$kotlinx_coroutines_core2 == BufferedChannelKt.BUFFERED || state$kotlinx_coroutines_core2 == BufferedChannelKt.POISONED || state$kotlinx_coroutines_core2 == BufferedChannelKt.DONE_RCV || state$kotlinx_coroutines_core2 == BufferedChannelKt.INTERRUPTED_RCV || state$kotlinx_coroutines_core2 == BufferedChannelKt.CHANNEL_CLOSED) {
                                break loop0;
                            }
                            if (state$kotlinx_coroutines_core2 != BufferedChannelKt.RESUMING_BY_RCV) {
                                throw new IllegalStateException(("Unexpected cell state: " + state$kotlinx_coroutines_core2).toString());
                            }
                        }
                    } else {
                        break;
                    }
                }
            } else if (tryResumeSender(state$kotlinx_coroutines_core)) {
                channelSegment.setState$kotlinx_coroutines_core(i, BufferedChannelKt.BUFFERED);
                break;
            } else {
                channelSegment.setState$kotlinx_coroutines_core(i, BufferedChannelKt.INTERRUPTED_SEND);
                channelSegment.onSlotCleaned();
                incCompletedExpandBufferAttempts$default(this);
            }
        }
        incCompletedExpandBufferAttempts$default(this);
    }

    public final ChannelSegment findSegmentReceive(long j, ChannelSegment channelSegment) {
        Object findSegmentInternal;
        long j2;
        ChannelSegment channelSegment2 = BufferedChannelKt.NULL_SEGMENT;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
        loop0: while (true) {
            findSegmentInternal = AtomicKt.findSegmentInternal(channelSegment, j, bufferedChannelKt$createSegmentFunction$1);
            if (!AtomicKt.m4isClosedimpl(findSegmentInternal)) {
                Segment m3getSegmentimpl = AtomicKt.m3getSegmentimpl(findSegmentInternal);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = receiveSegment$FU;
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.id >= m3getSegmentimpl.id) {
                        break loop0;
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
        if (AtomicKt.m4isClosedimpl(findSegmentInternal)) {
            completeCloseOrCancel();
            if (channelSegment.id * BufferedChannelKt.SEGMENT_SIZE < getSendersCounter$kotlinx_coroutines_core()) {
                channelSegment.cleanPrev();
                return null;
            }
        } else {
            ChannelSegment channelSegment3 = (ChannelSegment) AtomicKt.m3getSegmentimpl(findSegmentInternal);
            long j3 = channelSegment3.id;
            if (!isRendezvousOrUnlimited() && j <= bufferEnd$FU.get(this) / BufferedChannelKt.SEGMENT_SIZE) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = bufferEndSegment$FU;
                    Segment segment2 = (Segment) atomicReferenceFieldUpdater2.get(this);
                    if (segment2.id >= j3) {
                        break;
                    }
                    if (!channelSegment3.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, segment2, channelSegment3)) {
                        if (atomicReferenceFieldUpdater2.get(this) != segment2) {
                            if (channelSegment3.decPointers$kotlinx_coroutines_core()) {
                                channelSegment3.remove();
                            }
                        }
                    }
                    if (segment2.decPointers$kotlinx_coroutines_core()) {
                        segment2.remove();
                    }
                }
            }
            if (j3 > j) {
                long j4 = j3 * BufferedChannelKt.SEGMENT_SIZE;
                do {
                    j2 = receivers$FU.get(this);
                    if (j2 >= j4) {
                        break;
                    }
                } while (!receivers$FU.compareAndSet(this, j2, j4));
                if (j3 * BufferedChannelKt.SEGMENT_SIZE < getSendersCounter$kotlinx_coroutines_core()) {
                    channelSegment3.cleanPrev();
                }
            } else {
                return channelSegment3;
            }
        }
        return null;
    }

    public final Throwable getSendException() {
        Throwable th = (Throwable) _closeCause$FU.get(this);
        if (th == null) {
            return new IllegalStateException("Channel was closed");
        }
        return th;
    }

    public final long getSendersCounter$kotlinx_coroutines_core() {
        return sendersAndCloseStatus$FU.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x00a2, code lost:
    
        r0 = (kotlinx.coroutines.channels.ChannelSegment) ((kotlinx.coroutines.internal.ConcurrentLinkedListNode) kotlinx.coroutines.internal.ConcurrentLinkedListNode._prev$FU.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isClosed(long j, boolean z) {
        Waiter waiter;
        int i = (int) (j >> 60);
        if (i != 0 && i != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = receivers$FU;
            if (i != 2) {
                if (i == 3) {
                    ChannelSegment completeClose = completeClose(1152921504606846975L & j);
                    Object obj = null;
                    loop0: do {
                        int i2 = BufferedChannelKt.SEGMENT_SIZE - 1;
                        while (true) {
                            if (-1 >= i2) {
                                break;
                            }
                            long j2 = (completeClose.id * BufferedChannelKt.SEGMENT_SIZE) + i2;
                            while (true) {
                                Object state$kotlinx_coroutines_core = completeClose.getState$kotlinx_coroutines_core(i2);
                                if (state$kotlinx_coroutines_core == BufferedChannelKt.DONE_RCV) {
                                    break loop0;
                                }
                                if (state$kotlinx_coroutines_core == BufferedChannelKt.BUFFERED) {
                                    if (j2 < atomicLongFieldUpdater.get(this)) {
                                        break loop0;
                                    }
                                    if (completeClose.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core, i2, BufferedChannelKt.CHANNEL_CLOSED)) {
                                        completeClose.setElementLazy(i2, null);
                                        completeClose.onSlotCleaned();
                                        break;
                                    }
                                } else if (state$kotlinx_coroutines_core != BufferedChannelKt.IN_BUFFER && state$kotlinx_coroutines_core != null) {
                                    if (!(state$kotlinx_coroutines_core instanceof Waiter) && !(state$kotlinx_coroutines_core instanceof WaiterEB)) {
                                        SafeFlow safeFlow = BufferedChannelKt.RESUMING_BY_EB;
                                        if (state$kotlinx_coroutines_core == safeFlow || state$kotlinx_coroutines_core == BufferedChannelKt.RESUMING_BY_RCV) {
                                            break loop0;
                                        }
                                        if (state$kotlinx_coroutines_core != safeFlow) {
                                            break;
                                        }
                                    } else {
                                        if (j2 < atomicLongFieldUpdater.get(this)) {
                                            break loop0;
                                        }
                                        if (state$kotlinx_coroutines_core instanceof WaiterEB) {
                                            waiter = ((WaiterEB) state$kotlinx_coroutines_core).waiter;
                                        } else {
                                            waiter = (Waiter) state$kotlinx_coroutines_core;
                                        }
                                        if (completeClose.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core, i2, BufferedChannelKt.CHANNEL_CLOSED)) {
                                            obj = AtomicKt.m5plusFjFbRPM(obj, waiter);
                                            completeClose.setElementLazy(i2, null);
                                            completeClose.onSlotCleaned();
                                            break;
                                        }
                                    }
                                } else if (completeClose.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core, i2, BufferedChannelKt.CHANNEL_CLOSED)) {
                                    completeClose.onSlotCleaned();
                                    break;
                                }
                            }
                            i2--;
                        }
                    } while (completeClose != null);
                    if (obj != null) {
                        if (!(obj instanceof ArrayList)) {
                            resumeWaiterOnClosedChannel((Waiter) obj, false);
                        } else {
                            ArrayList arrayList = (ArrayList) obj;
                            for (int size = arrayList.size() - 1; -1 < size; size--) {
                                resumeWaiterOnClosedChannel((Waiter) arrayList.get(size), false);
                            }
                        }
                    }
                } else {
                    throw new IllegalStateException(Fragment$$ExternalSyntheticOutline0.m("unexpected close status: ", i).toString());
                }
            } else {
                completeClose(1152921504606846975L & j);
                if (z) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = receiveSegment$FU;
                        ChannelSegment channelSegment = (ChannelSegment) atomicReferenceFieldUpdater.get(this);
                        long j3 = atomicLongFieldUpdater.get(this);
                        if (getSendersCounter$kotlinx_coroutines_core() <= j3) {
                            break;
                        }
                        long j4 = BufferedChannelKt.SEGMENT_SIZE;
                        long j5 = j3 / j4;
                        if (channelSegment.id != j5 && (channelSegment = findSegmentReceive(j5, channelSegment)) == null) {
                            if (((ChannelSegment) atomicReferenceFieldUpdater.get(this)).id < j5) {
                                break;
                            }
                        } else {
                            channelSegment.cleanPrev();
                            int i3 = (int) (j3 % j4);
                            while (true) {
                                Object state$kotlinx_coroutines_core2 = channelSegment.getState$kotlinx_coroutines_core(i3);
                                if (state$kotlinx_coroutines_core2 != null && state$kotlinx_coroutines_core2 != BufferedChannelKt.IN_BUFFER) {
                                    if (state$kotlinx_coroutines_core2 == BufferedChannelKt.BUFFERED) {
                                        break;
                                    }
                                    if (state$kotlinx_coroutines_core2 != BufferedChannelKt.INTERRUPTED_SEND) {
                                        if (state$kotlinx_coroutines_core2 != BufferedChannelKt.CHANNEL_CLOSED) {
                                            if (state$kotlinx_coroutines_core2 != BufferedChannelKt.DONE_RCV) {
                                                if (state$kotlinx_coroutines_core2 != BufferedChannelKt.POISONED) {
                                                    if (state$kotlinx_coroutines_core2 == BufferedChannelKt.RESUMING_BY_EB) {
                                                        break;
                                                    }
                                                    if (state$kotlinx_coroutines_core2 != BufferedChannelKt.RESUMING_BY_RCV && j3 == atomicLongFieldUpdater.get(this)) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else if (channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i3, BufferedChannelKt.POISONED)) {
                                    expandBuffer();
                                    break;
                                }
                            }
                            receivers$FU.compareAndSet(this, j3, j3 + 1);
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean isRendezvousOrUnlimited() {
        long j = bufferEnd$FU.get(this);
        if (j != 0 && j != Long.MAX_VALUE) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void moveSegmentBufferEndToSpecifiedOrLast(long j, ChannelSegment channelSegment) {
        ChannelSegment channelSegment2;
        ChannelSegment channelSegment3;
        while (channelSegment.id < j && (channelSegment3 = (ChannelSegment) channelSegment.getNext()) != null) {
            channelSegment = channelSegment3;
        }
        while (true) {
            if (!channelSegment.isRemoved() || (channelSegment2 = (ChannelSegment) channelSegment.getNext()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = bufferEndSegment$FU;
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.id < channelSegment.id) {
                        if (!channelSegment.tryIncPointers$kotlinx_coroutines_core()) {
                            break;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, segment, channelSegment)) {
                            if (atomicReferenceFieldUpdater.get(this) != segment) {
                                if (channelSegment.decPointers$kotlinx_coroutines_core()) {
                                    channelSegment.remove();
                                }
                            }
                        }
                        if (segment.decPointers$kotlinx_coroutines_core()) {
                            segment.remove();
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            channelSegment = channelSegment2;
        }
    }

    public final void resumeWaiterOnClosedChannel(Waiter waiter, boolean z) {
        Throwable sendException;
        if (waiter instanceof CancellableContinuation) {
            Continuation continuation = (Continuation) waiter;
            if (z) {
                sendException = (Throwable) _closeCause$FU.get(this);
                if (sendException == null) {
                    sendException = new NoSuchElementException("Channel was closed");
                }
            } else {
                sendException = getSendException();
            }
            continuation.resumeWith(ResultKt.createFailure(sendException));
            return;
        }
        throw new IllegalStateException(("Unexpected waiter: " + waiter).toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x01aa, code lost:
    
        r16 = r7;
        r3 = (kotlinx.coroutines.channels.ChannelSegment) r3.getNext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01b3, code lost:
    
        if (r3 != null) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        boolean z;
        boolean areEqual;
        boolean equals;
        boolean areEqual2;
        boolean areEqual3;
        boolean areEqual4;
        boolean areEqual5;
        boolean areEqual6;
        String obj;
        StringBuilder sb = new StringBuilder();
        int i = (int) (sendersAndCloseStatus$FU.get(this) >> 60);
        if (i != 2) {
            if (i == 3) {
                sb.append("cancelled,");
            }
        } else {
            sb.append("closed,");
        }
        sb.append("capacity=" + this.capacity + ',');
        sb.append("data=[");
        int i2 = 0;
        boolean z2 = true;
        List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new ChannelSegment[]{receiveSegment$FU.get(this), sendSegment$FU.get(this), bufferEndSegment$FU.get(this)});
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listOf) {
            if (((ChannelSegment) obj2) != BufferedChannelKt.NULL_SEGMENT) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long j = ((ChannelSegment) next).id;
                do {
                    Object next2 = it.next();
                    long j2 = ((ChannelSegment) next2).id;
                    if (j > j2) {
                        next = next2;
                        j = j2;
                    }
                } while (it.hasNext());
            }
            ChannelSegment channelSegment = (ChannelSegment) next;
            long j3 = receivers$FU.get(this);
            long sendersCounter$kotlinx_coroutines_core = getSendersCounter$kotlinx_coroutines_core();
            loop2: while (true) {
                int i3 = BufferedChannelKt.SEGMENT_SIZE;
                int i4 = i2;
                while (true) {
                    if (i4 >= i3) {
                        break;
                    }
                    long j4 = (channelSegment.id * BufferedChannelKt.SEGMENT_SIZE) + i4;
                    if (j4 >= sendersCounter$kotlinx_coroutines_core && j4 >= j3) {
                        break loop2;
                    }
                    Object state$kotlinx_coroutines_core = channelSegment.getState$kotlinx_coroutines_core(i4);
                    boolean z3 = z2;
                    Object obj3 = channelSegment.data.get(i4 * 2);
                    if (state$kotlinx_coroutines_core instanceof CancellableContinuation) {
                        if (j4 < j3 && j4 >= sendersCounter$kotlinx_coroutines_core) {
                            obj = "receive";
                        } else if (j4 < sendersCounter$kotlinx_coroutines_core && j4 >= j3) {
                            obj = "send";
                        } else {
                            obj = "cont";
                        }
                    } else if (state$kotlinx_coroutines_core instanceof WaiterEB) {
                        obj = "EB(" + state$kotlinx_coroutines_core + ')';
                    } else {
                        if (Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.RESUMING_BY_RCV)) {
                            areEqual = z3;
                        } else {
                            areEqual = Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.RESUMING_BY_EB);
                        }
                        if (areEqual) {
                            obj = "resuming_sender";
                        } else {
                            if (state$kotlinx_coroutines_core == null) {
                                equals = z3;
                            } else {
                                equals = state$kotlinx_coroutines_core.equals(BufferedChannelKt.IN_BUFFER);
                            }
                            if (equals) {
                                areEqual2 = z3;
                            } else {
                                areEqual2 = Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.DONE_RCV);
                            }
                            if (areEqual2) {
                                areEqual3 = z3;
                            } else {
                                areEqual3 = Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.POISONED);
                            }
                            if (areEqual3) {
                                areEqual4 = z3;
                            } else {
                                areEqual4 = Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.INTERRUPTED_RCV);
                            }
                            if (areEqual4) {
                                areEqual5 = z3;
                            } else {
                                areEqual5 = Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.INTERRUPTED_SEND);
                            }
                            if (areEqual5) {
                                areEqual6 = z3;
                            } else {
                                areEqual6 = Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.CHANNEL_CLOSED);
                            }
                            if (!areEqual6) {
                                obj = state$kotlinx_coroutines_core.toString();
                            } else {
                                i4++;
                                z2 = z3;
                            }
                        }
                    }
                    if (obj3 != null) {
                        sb.append("(" + obj + ',' + obj3 + "),");
                    } else {
                        sb.append(obj + ',');
                    }
                    i4++;
                    z2 = z3;
                }
                z2 = z;
                i2 = 0;
            }
            if (sb.length() != 0) {
                if (sb.charAt(StringsKt__StringsKt.getLastIndex(sb)) == ',') {
                    Intrinsics.checkNotNullExpressionValue(sb.deleteCharAt(sb.length() - 1), "this.deleteCharAt(index)");
                }
                sb.append("]");
                return sb.toString();
            }
            throw new NoSuchElementException("Char sequence is empty.");
        }
        throw new NoSuchElementException();
    }

    public final boolean tryResumeReceiver(Object obj, SingleProcessDataStore.Message message) {
        if (obj instanceof CancellableContinuation) {
            CancellableContinuation cancellableContinuation = (CancellableContinuation) obj;
            ChannelSegment channelSegment = BufferedChannelKt.NULL_SEGMENT;
            SafeFlow tryResume = cancellableContinuation.tryResume(message, null);
            if (tryResume != null) {
                cancellableContinuation.completeResume(tryResume);
                return true;
            }
            return false;
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    public final Object updateCellReceive(ChannelSegment channelSegment, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = channelSegment.data;
        Object state$kotlinx_coroutines_core = channelSegment.getState$kotlinx_coroutines_core(i);
        AtomicLongFieldUpdater atomicLongFieldUpdater = sendersAndCloseStatus$FU;
        if (state$kotlinx_coroutines_core == null) {
            if (j >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return BufferedChannelKt.SUSPEND_NO_WAITER;
                }
                if (channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core, i, obj)) {
                    expandBuffer();
                    return BufferedChannelKt.SUSPEND;
                }
            }
        } else if (state$kotlinx_coroutines_core == BufferedChannelKt.BUFFERED && channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core, i, BufferedChannelKt.DONE_RCV)) {
            expandBuffer();
            Object obj2 = atomicReferenceArray.get(i * 2);
            channelSegment.setElementLazy(i, null);
            return obj2;
        }
        while (true) {
            Object state$kotlinx_coroutines_core2 = channelSegment.getState$kotlinx_coroutines_core(i);
            if (state$kotlinx_coroutines_core2 != null && state$kotlinx_coroutines_core2 != BufferedChannelKt.IN_BUFFER) {
                if (state$kotlinx_coroutines_core2 == BufferedChannelKt.BUFFERED) {
                    if (channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i, BufferedChannelKt.DONE_RCV)) {
                        expandBuffer();
                        Object obj3 = atomicReferenceArray.get(i * 2);
                        channelSegment.setElementLazy(i, null);
                        return obj3;
                    }
                } else {
                    SafeFlow safeFlow = BufferedChannelKt.INTERRUPTED_SEND;
                    if (state$kotlinx_coroutines_core2 == safeFlow) {
                        return BufferedChannelKt.FAILED;
                    }
                    if (state$kotlinx_coroutines_core2 == BufferedChannelKt.POISONED) {
                        return BufferedChannelKt.FAILED;
                    }
                    if (state$kotlinx_coroutines_core2 == BufferedChannelKt.CHANNEL_CLOSED) {
                        expandBuffer();
                        return BufferedChannelKt.FAILED;
                    }
                    if (state$kotlinx_coroutines_core2 != BufferedChannelKt.RESUMING_BY_EB && channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i, BufferedChannelKt.RESUMING_BY_RCV)) {
                        boolean z = state$kotlinx_coroutines_core2 instanceof WaiterEB;
                        if (z) {
                            state$kotlinx_coroutines_core2 = ((WaiterEB) state$kotlinx_coroutines_core2).waiter;
                        }
                        if (tryResumeSender(state$kotlinx_coroutines_core2)) {
                            channelSegment.setState$kotlinx_coroutines_core(i, BufferedChannelKt.DONE_RCV);
                            expandBuffer();
                            Object obj4 = atomicReferenceArray.get(i * 2);
                            channelSegment.setElementLazy(i, null);
                            return obj4;
                        }
                        channelSegment.setState$kotlinx_coroutines_core(i, safeFlow);
                        channelSegment.onSlotCleaned();
                        if (z) {
                            expandBuffer();
                        }
                        return BufferedChannelKt.FAILED;
                    }
                }
            } else if (j < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i, BufferedChannelKt.POISONED)) {
                    expandBuffer();
                    return BufferedChannelKt.FAILED;
                }
            } else {
                if (obj == null) {
                    return BufferedChannelKt.SUSPEND_NO_WAITER;
                }
                if (channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core2, i, obj)) {
                    expandBuffer();
                    return BufferedChannelKt.SUSPEND;
                }
            }
        }
    }

    public final int updateCellSendSlow(ChannelSegment channelSegment, int i, SingleProcessDataStore.Message message, long j, Object obj, boolean z) {
        while (true) {
            Object state$kotlinx_coroutines_core = channelSegment.getState$kotlinx_coroutines_core(i);
            if (state$kotlinx_coroutines_core == null) {
                if (bufferOrRendezvousSend(j) && !z) {
                    if (channelSegment.casState$kotlinx_coroutines_core(null, i, BufferedChannelKt.BUFFERED)) {
                        break;
                    }
                } else if (z) {
                    if (channelSegment.casState$kotlinx_coroutines_core(null, i, BufferedChannelKt.INTERRUPTED_SEND)) {
                        channelSegment.onSlotCleaned();
                        return 4;
                    }
                } else {
                    if (obj == null) {
                        return 3;
                    }
                    if (channelSegment.casState$kotlinx_coroutines_core(null, i, obj)) {
                        return 2;
                    }
                }
            } else if (state$kotlinx_coroutines_core == BufferedChannelKt.IN_BUFFER) {
                if (channelSegment.casState$kotlinx_coroutines_core(state$kotlinx_coroutines_core, i, BufferedChannelKt.BUFFERED)) {
                    break;
                }
            } else {
                SafeFlow safeFlow = BufferedChannelKt.INTERRUPTED_RCV;
                if (state$kotlinx_coroutines_core == safeFlow) {
                    channelSegment.setElementLazy(i, null);
                    return 5;
                }
                if (state$kotlinx_coroutines_core == BufferedChannelKt.POISONED) {
                    channelSegment.setElementLazy(i, null);
                    return 5;
                }
                if (state$kotlinx_coroutines_core == BufferedChannelKt.CHANNEL_CLOSED) {
                    channelSegment.setElementLazy(i, null);
                    completeCloseOrCancel();
                    return 4;
                }
                channelSegment.setElementLazy(i, null);
                if (state$kotlinx_coroutines_core instanceof WaiterEB) {
                    state$kotlinx_coroutines_core = ((WaiterEB) state$kotlinx_coroutines_core).waiter;
                }
                if (tryResumeReceiver(state$kotlinx_coroutines_core, message)) {
                    channelSegment.setState$kotlinx_coroutines_core(i, BufferedChannelKt.DONE_RCV);
                    return 0;
                }
                if (channelSegment.data.getAndSet((i * 2) + 1, safeFlow) != safeFlow) {
                    channelSegment.onCancelledRequest(i, true);
                }
                return 5;
            }
        }
        return 1;
    }

    public final void waitExpandBufferCompletion$kotlinx_coroutines_core(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        boolean z;
        BufferedChannel bufferedChannel = this;
        if (!bufferedChannel.isRendezvousOrUnlimited()) {
            while (true) {
                atomicLongFieldUpdater = bufferEnd$FU;
                if (atomicLongFieldUpdater.get(bufferedChannel) > j) {
                    break;
                } else {
                    bufferedChannel = this;
                }
            }
            int i = BufferedChannelKt.EXPAND_BUFFER_COMPLETION_WAIT_ITERATIONS;
            int i2 = 0;
            while (true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = completedExpandBuffersAndPauseFlag$FU;
                if (i2 < i) {
                    long j2 = atomicLongFieldUpdater.get(bufferedChannel);
                    if (j2 != (4611686018427387903L & atomicLongFieldUpdater2.get(bufferedChannel)) || j2 != atomicLongFieldUpdater.get(bufferedChannel)) {
                        i2++;
                    } else {
                        return;
                    }
                } else {
                    while (true) {
                        long j3 = atomicLongFieldUpdater2.get(bufferedChannel);
                        if (atomicLongFieldUpdater2.compareAndSet(bufferedChannel, j3, (j3 & 4611686018427387903L) + 4611686018427387904L)) {
                            break;
                        } else {
                            bufferedChannel = this;
                        }
                    }
                    while (true) {
                        long j4 = atomicLongFieldUpdater.get(bufferedChannel);
                        long j5 = atomicLongFieldUpdater2.get(bufferedChannel);
                        long j6 = j5 & 4611686018427387903L;
                        if ((j5 & 4611686018427387904L) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (j4 == j6 && j4 == atomicLongFieldUpdater.get(bufferedChannel)) {
                            break;
                        }
                        if (!z) {
                            bufferedChannel = this;
                            atomicLongFieldUpdater2.compareAndSet(bufferedChannel, j5, 4611686018427387904L + j6);
                        } else {
                            bufferedChannel = this;
                        }
                    }
                    while (true) {
                        long j7 = atomicLongFieldUpdater2.get(bufferedChannel);
                        if (atomicLongFieldUpdater2.compareAndSet(bufferedChannel, j7, j7 & 4611686018427387903L)) {
                            return;
                        } else {
                            bufferedChannel = this;
                        }
                    }
                }
            }
        }
    }
}
