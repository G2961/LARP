package kotlinx.coroutines;

import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.AtomicKt;
import kotlinx.coroutines.internal.ScopeCoroutine;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class UndispatchedCoroutine extends ScopeCoroutine {
    private volatile boolean threadLocalIsSet;
    public final ThreadLocal threadStateToRecover;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public UndispatchedCoroutine(Continuation continuation, CoroutineContext coroutineContext) {
        super(continuation, r0);
        CoroutineContext coroutineContext2;
        UndispatchedMarker undispatchedMarker = UndispatchedMarker.INSTANCE;
        if (coroutineContext.get(undispatchedMarker) == null) {
            coroutineContext2 = coroutineContext.plus(undispatchedMarker);
        } else {
            coroutineContext2 = coroutineContext;
        }
        this.threadStateToRecover = new ThreadLocal();
        if (!(continuation.getContext().get(ContinuationInterceptor.Key.$$INSTANCE) instanceof CoroutineDispatcher)) {
            Object updateThreadContext = AtomicKt.updateThreadContext(coroutineContext, null);
            AtomicKt.restoreThreadContext(coroutineContext, updateThreadContext);
            saveThreadContext(coroutineContext, updateThreadContext);
        }
    }

    @Override // kotlinx.coroutines.internal.ScopeCoroutine, kotlinx.coroutines.JobSupport
    public final void afterResume(Object obj) {
        if (this.threadLocalIsSet) {
            Pair pair = (Pair) this.threadStateToRecover.get();
            if (pair != null) {
                AtomicKt.restoreThreadContext((CoroutineContext) pair.first, pair.second);
            }
            this.threadStateToRecover.remove();
        }
        Object recoverResult = AwaitKt.recoverResult(obj);
        Continuation continuation = this.uCont;
        CoroutineContext context = continuation.getContext();
        UndispatchedCoroutine undispatchedCoroutine = null;
        Object updateThreadContext = AtomicKt.updateThreadContext(context, null);
        if (updateThreadContext != AtomicKt.NO_THREAD_ELEMENTS) {
            undispatchedCoroutine = AwaitKt.updateUndispatchedCompletion(continuation, context, updateThreadContext);
        }
        try {
            this.uCont.resumeWith(recoverResult);
            if (undispatchedCoroutine != null && !undispatchedCoroutine.clearThreadContext()) {
                return;
            }
            AtomicKt.restoreThreadContext(context, updateThreadContext);
        } catch (Throwable th) {
            if (undispatchedCoroutine == null || undispatchedCoroutine.clearThreadContext()) {
                AtomicKt.restoreThreadContext(context, updateThreadContext);
            }
            throw th;
        }
    }

    public final boolean clearThreadContext() {
        boolean z;
        if (this.threadLocalIsSet && this.threadStateToRecover.get() == null) {
            z = true;
        } else {
            z = false;
        }
        this.threadStateToRecover.remove();
        return !z;
    }

    public final void saveThreadContext(CoroutineContext coroutineContext, Object obj) {
        this.threadLocalIsSet = true;
        this.threadStateToRecover.set(new Pair(coroutineContext, obj));
    }
}
