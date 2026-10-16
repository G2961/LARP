package androidx.datastore.core;

import androidx.core.app.ActivityRecreator;
import androidx.datastore.core.SingleProcessDataStore;
import androidx.emoji2.text.MetadataRepo;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.BufferedChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelSegment;
import kotlinx.coroutines.flow.SafeFlow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class SimpleActor$1 extends Lambda implements Function1 {
    public final /* synthetic */ Object $onComplete;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SimpleActor$1(Object obj, int i, Object obj2) {
        super(1);
        this.$r8$classId = i;
        this.$onComplete = obj;
        this.this$0 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        boolean z2;
        long j;
        long j2;
        int i;
        Object closed;
        Waiter waiter;
        Unit unit;
        Throwable th;
        SafeFlow safeFlow;
        switch (this.$r8$classId) {
            case 0:
                Throwable th2 = (Throwable) obj;
                ((SingleProcessDataStore$actor$1) this.$onComplete).invoke(th2);
                BufferedChannel bufferedChannel = (BufferedChannel) ((MetadataRepo) this.this$0).mRootNode;
                bufferedChannel.getClass();
                AtomicLongFieldUpdater atomicLongFieldUpdater = BufferedChannel.sendersAndCloseStatus$FU;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = BufferedChannel._closeCause$FU;
                SafeFlow safeFlow2 = BufferedChannelKt.NO_CLOSE_CAUSE;
                while (true) {
                    z = true;
                    if (atomicReferenceFieldUpdater.compareAndSet(bufferedChannel, safeFlow2, th2)) {
                        z2 = true;
                    } else if (atomicReferenceFieldUpdater.get(bufferedChannel) != safeFlow2) {
                        z2 = false;
                    }
                }
                while (true) {
                    long j3 = atomicLongFieldUpdater.get(bufferedChannel);
                    int i2 = (int) (j3 >> 60);
                    j = 1152921504606846975L;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            j2 = j3 & 1152921504606846975L;
                            i = 3;
                        }
                    } else {
                        j2 = j3 & 1152921504606846975L;
                        i = 2;
                    }
                    BufferedChannel bufferedChannel2 = bufferedChannel;
                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                    boolean compareAndSet = atomicLongFieldUpdater2.compareAndSet(bufferedChannel2, j3, (i << 60) + j2);
                    bufferedChannel = bufferedChannel2;
                    if (!compareAndSet) {
                        atomicLongFieldUpdater = atomicLongFieldUpdater2;
                    }
                }
                bufferedChannel.completeCloseOrCancel();
                if (z2) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = BufferedChannel.closeHandler$FU;
                    while (true) {
                        Object obj2 = atomicReferenceFieldUpdater2.get(bufferedChannel);
                        if (obj2 == null) {
                            safeFlow = BufferedChannelKt.CLOSE_HANDLER_CLOSED;
                        } else {
                            safeFlow = BufferedChannelKt.CLOSE_HANDLER_INVOKED;
                        }
                        while (!atomicReferenceFieldUpdater2.compareAndSet(bufferedChannel, obj2, safeFlow)) {
                            if (atomicReferenceFieldUpdater2.get(bufferedChannel) != obj2) {
                                break;
                            }
                        }
                        if (obj2 != null) {
                            TypeIntrinsics.beforeCheckcastToFunctionOfArity(1, obj2);
                            ((Function1) obj2).invoke((Throwable) BufferedChannel._closeCause$FU.get(bufferedChannel));
                        }
                    }
                }
                while (true) {
                    bufferedChannel.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = BufferedChannel.receivers$FU;
                    long j4 = atomicLongFieldUpdater3.get(bufferedChannel);
                    long j5 = BufferedChannel.sendersAndCloseStatus$FU.get(bufferedChannel);
                    if (bufferedChannel.isClosed(j5, z)) {
                        closed = new ChannelResult.Closed((Throwable) BufferedChannel._closeCause$FU.get(bufferedChannel));
                    } else {
                        long j6 = j5 & j;
                        ChannelResult.Failed failed = ChannelResult.failed;
                        if (j4 < j6) {
                            Object obj3 = BufferedChannelKt.INTERRUPTED_RCV;
                            ChannelSegment channelSegment = (ChannelSegment) BufferedChannel.receiveSegment$FU.get(bufferedChannel);
                            while (true) {
                                if (bufferedChannel.isClosed(BufferedChannel.sendersAndCloseStatus$FU.get(bufferedChannel), z)) {
                                    closed = new ChannelResult.Closed((Throwable) BufferedChannel._closeCause$FU.get(bufferedChannel));
                                } else {
                                    long andIncrement = atomicLongFieldUpdater3.getAndIncrement(bufferedChannel);
                                    long j7 = BufferedChannelKt.SEGMENT_SIZE;
                                    long j8 = andIncrement / j7;
                                    int i3 = (int) (andIncrement % j7);
                                    if (channelSegment.id != j8) {
                                        ChannelSegment findSegmentReceive = bufferedChannel.findSegmentReceive(j8, channelSegment);
                                        if (findSegmentReceive == null) {
                                            continue;
                                            z = true;
                                        } else {
                                            channelSegment = findSegmentReceive;
                                        }
                                    }
                                    Object updateCellReceive = bufferedChannel.updateCellReceive(channelSegment, i3, andIncrement, obj3);
                                    if (updateCellReceive == BufferedChannelKt.SUSPEND) {
                                        if (obj3 instanceof Waiter) {
                                            waiter = (Waiter) obj3;
                                        } else {
                                            waiter = null;
                                        }
                                        if (waiter != null) {
                                            waiter.invokeOnCancellation(channelSegment, i3);
                                        }
                                        bufferedChannel.waitExpandBufferCompletion$kotlinx_coroutines_core(andIncrement);
                                        channelSegment.onSlotCleaned();
                                    } else if (updateCellReceive == BufferedChannelKt.FAILED) {
                                        if (andIncrement < bufferedChannel.getSendersCounter$kotlinx_coroutines_core()) {
                                            channelSegment.cleanPrev();
                                        }
                                        z = true;
                                    } else if (updateCellReceive != BufferedChannelKt.SUSPEND_NO_WAITER) {
                                        channelSegment.cleanPrev();
                                        closed = updateCellReceive;
                                    } else {
                                        throw new IllegalStateException("unexpected");
                                    }
                                }
                            }
                        }
                        closed = failed;
                    }
                    if (closed instanceof ChannelResult.Failed) {
                        closed = null;
                    }
                    Unit unit2 = Unit.INSTANCE;
                    if (closed == null) {
                        unit = null;
                    } else {
                        SingleProcessDataStore.Message message = (SingleProcessDataStore.Message) closed;
                        if (message instanceof SingleProcessDataStore.Message.Update) {
                            CompletableDeferredImpl completableDeferredImpl = ((SingleProcessDataStore.Message.Update) message).ack;
                            if (th2 == null) {
                                th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                            } else {
                                th = th2;
                            }
                            completableDeferredImpl.makeCompleting$kotlinx_coroutines_core(new CompletedExceptionally(th, false));
                        }
                        unit = unit2;
                    }
                    if (unit == null) {
                        return unit2;
                    }
                    z = true;
                    j = 1152921504606846975L;
                }
            default:
                ((HandlerContext) this.$onComplete).handler.removeCallbacks((ActivityRecreator.AnonymousClass1) this.this$0);
                return Unit.INSTANCE;
        }
    }
}
