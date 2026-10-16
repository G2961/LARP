package kotlinx.coroutines.internal;

import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.EventLoopImplPlatform;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.ThreadContextElement;
import kotlinx.coroutines.ThreadLocalEventLoop;
import kotlinx.coroutines.UndispatchedCoroutine;
import kotlinx.coroutines.android.AndroidExceptionPreHandler;
import kotlinx.coroutines.flow.SafeFlow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class AtomicKt {
    public static final SafeFlow CLOSED;
    public static final SafeFlow CONDITION_FALSE;
    public static final SafeFlow NO_DECISION;
    public static final SafeFlow NO_THREAD_ELEMENTS;
    public static final SafeFlow REUSABLE_CLAIMED;
    public static final SafeFlow UNDEFINED;

    static {
        int i = 12;
        NO_DECISION = new SafeFlow(i, "NO_DECISION");
        CLOSED = new SafeFlow(i, "CLOSED");
        UNDEFINED = new SafeFlow(i, "UNDEFINED");
        REUSABLE_CLAIMED = new SafeFlow(i, "REUSABLE_CLAIMED");
        CONDITION_FALSE = new SafeFlow(i, "CONDITION_FALSE");
        NO_THREAD_ELEMENTS = new SafeFlow(i, "NO_THREAD_ELEMENTS");
    }

    public static final Object findSegmentInternal(Segment segment, long j, Function2 function2) {
        while (true) {
            if (segment.id >= j && !segment.isRemoved()) {
                return segment;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ConcurrentLinkedListNode._next$FU;
            Object obj = atomicReferenceFieldUpdater.get(segment);
            SafeFlow safeFlow = CLOSED;
            if (obj == safeFlow) {
                return safeFlow;
            }
            Segment segment2 = (Segment) ((ConcurrentLinkedListNode) obj);
            if (segment2 == null) {
                segment2 = (Segment) function2.invoke(Long.valueOf(segment.id + 1), segment);
                while (!atomicReferenceFieldUpdater.compareAndSet(segment, null, segment2)) {
                    if (atomicReferenceFieldUpdater.get(segment) != null) {
                        break;
                    }
                }
                if (segment.isRemoved()) {
                    segment.remove();
                }
            }
            segment = segment2;
        }
    }

    /* renamed from: getSegment-impl, reason: not valid java name */
    public static final Segment m3getSegmentimpl(Object obj) {
        if (obj != CLOSED) {
            return (Segment) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final void handleUncaughtCoroutineException(Throwable th, CoroutineContext coroutineContext) {
        Throwable runtimeException;
        Iterator it = CoroutineExceptionHandlerImplKt.platformExceptionHandlers.iterator();
        while (it.hasNext()) {
            try {
                ((AndroidExceptionPreHandler) it.next()).handleException(th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    ResultKt.addSuppressed(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            ResultKt.addSuppressed(th, new DiagnosticCoroutineContextException(coroutineContext));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    /* renamed from: isClosed-impl, reason: not valid java name */
    public static final boolean m4isClosedimpl(Object obj) {
        if (obj == CLOSED) {
            return true;
        }
        return false;
    }

    /* renamed from: plus-FjFbRPM, reason: not valid java name */
    public static final Object m5plusFjFbRPM(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void restoreThreadContext(CoroutineContext coroutineContext, Object obj) {
        if (obj != NO_THREAD_ELEMENTS) {
            if (obj instanceof ThreadState) {
                ThreadState threadState = (ThreadState) obj;
                ThreadContextElement[] threadContextElementArr = threadState.elements;
                int length = threadContextElementArr.length - 1;
                if (length < 0) {
                    return;
                }
                ThreadContextElement threadContextElement = threadContextElementArr[length];
                Intrinsics.checkNotNull(null);
                Object obj2 = threadState.values[length];
                throw null;
            }
            Object fold = coroutineContext.fold(null, ThreadContextKt$findOne$1.INSTANCE);
            Intrinsics.checkNotNull(fold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            Fragment$$ExternalSyntheticOutline0.m(fold);
            throw null;
        }
    }

    public static final void resumeCancellableWith(Object obj, Continuation continuation) {
        Object completedExceptionally;
        UndispatchedCoroutine undispatchedCoroutine;
        if (continuation instanceof DispatchedContinuation) {
            DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
            CoroutineDispatcher coroutineDispatcher = dispatchedContinuation.dispatcher;
            ContinuationImpl continuationImpl = dispatchedContinuation.continuation;
            Throwable m2exceptionOrNullimpl = Result.m2exceptionOrNullimpl(obj);
            if (m2exceptionOrNullimpl == null) {
                completedExceptionally = obj;
            } else {
                completedExceptionally = new CompletedExceptionally(m2exceptionOrNullimpl, false);
            }
            continuationImpl.getContext();
            if (coroutineDispatcher.isDispatchNeeded()) {
                dispatchedContinuation._state = completedExceptionally;
                dispatchedContinuation.resumeMode = 1;
                coroutineDispatcher.dispatch(continuationImpl.getContext(), dispatchedContinuation);
                return;
            }
            EventLoopImplPlatform eventLoop$kotlinx_coroutines_core = ThreadLocalEventLoop.getEventLoop$kotlinx_coroutines_core();
            if (eventLoop$kotlinx_coroutines_core.useCount >= 4294967296L) {
                dispatchedContinuation._state = completedExceptionally;
                dispatchedContinuation.resumeMode = 1;
                ArrayDeque arrayDeque = eventLoop$kotlinx_coroutines_core.unconfinedQueue;
                if (arrayDeque == null) {
                    arrayDeque = new ArrayDeque();
                    eventLoop$kotlinx_coroutines_core.unconfinedQueue = arrayDeque;
                }
                arrayDeque.addLast(dispatchedContinuation);
                return;
            }
            eventLoop$kotlinx_coroutines_core.incrementUseCount(true);
            try {
                Job job = (Job) continuationImpl.getContext().get(Job.Key.$$INSTANCE);
                if (job != null && !job.isActive()) {
                    CancellationException cancellationException = job.getCancellationException();
                    dispatchedContinuation.cancelCompletedResult$kotlinx_coroutines_core(completedExceptionally, cancellationException);
                    dispatchedContinuation.resumeWith(ResultKt.createFailure(cancellationException));
                } else {
                    Object obj2 = dispatchedContinuation.countOrElement;
                    CoroutineContext context = continuationImpl.getContext();
                    Object updateThreadContext = updateThreadContext(context, obj2);
                    if (updateThreadContext != NO_THREAD_ELEMENTS) {
                        undispatchedCoroutine = AwaitKt.updateUndispatchedCompletion(continuationImpl, context, updateThreadContext);
                    } else {
                        undispatchedCoroutine = null;
                    }
                    try {
                        continuationImpl.resumeWith(obj);
                    } finally {
                        if (undispatchedCoroutine == null || undispatchedCoroutine.clearThreadContext()) {
                            restoreThreadContext(context, updateThreadContext);
                        }
                    }
                }
                do {
                } while (eventLoop$kotlinx_coroutines_core.processUnconfinedEvent());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        continuation.resumeWith(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long systemProp(String str, long j, long j2, long j3) {
        String str2;
        Long l;
        boolean z;
        int i;
        int i2;
        int i3 = SystemPropsKt__SystemPropsKt.AVAILABLE_PROCESSORS;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j;
        }
        int length = str2.length();
        if (length != 0) {
            int i4 = 0;
            char charAt = str2.charAt(0);
            long j4 = -9223372036854775807L;
            if (charAt < '0') {
                z = true;
                if (length != 1) {
                    if (charAt != '+') {
                        if (charAt == '-') {
                            j4 = Long.MIN_VALUE;
                            i4 = 1;
                        }
                    } else {
                        z = false;
                        i4 = 1;
                    }
                }
            } else {
                z = false;
            }
            long j5 = 0;
            long j6 = -256204778801521550L;
            while (i4 < length) {
                int digit = Character.digit((int) str2.charAt(i4), 10);
                if (digit >= 0) {
                    if (j5 < j6) {
                        if (j6 == -256204778801521550L) {
                            i = length;
                            i2 = i4;
                            j6 = j4 / 10;
                            if (j5 < j6) {
                            }
                        }
                    } else {
                        i = length;
                        i2 = i4;
                    }
                    long j7 = j5 * 10;
                    long j8 = digit;
                    if (j7 >= j4 + j8) {
                        j5 = j7 - j8;
                        i4 = i2 + 1;
                        length = i;
                    }
                }
            }
            if (z) {
                l = Long.valueOf(j5);
            } else {
                l = Long.valueOf(-j5);
            }
            if (l == null) {
                long longValue = l.longValue();
                if (j2 <= longValue && longValue <= j3) {
                    return longValue;
                }
                throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + longValue + '\'').toString());
            }
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        l = null;
        if (l == null) {
        }
    }

    public static int systemProp$default(int i, int i2, String str) {
        int i3;
        if ((i2 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        } else {
            i3 = 2097150;
        }
        return (int) systemProp(str, i, 1, i3);
    }

    public static final Object updateThreadContext(CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = coroutineContext.fold(0, ThreadContextKt$findOne$1.INSTANCE$1);
            Intrinsics.checkNotNull(obj);
        }
        if (obj == 0) {
            return NO_THREAD_ELEMENTS;
        }
        if (obj instanceof Integer) {
            return coroutineContext.fold(new ThreadState(((Number) obj).intValue(), coroutineContext), ThreadContextKt$findOne$1.INSTANCE$2);
        }
        Fragment$$ExternalSyntheticOutline0.m(obj);
        throw null;
    }
}
