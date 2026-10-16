package kotlinx.coroutines;

import androidx.constraintlayout.core.SolverVariable$Type$EnumUnboxingSharedUtility;
import androidx.startup.StartupException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.AtomicKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class AbstractCoroutine extends JobSupport implements Continuation, CoroutineScope {
    public final CoroutineContext context;

    public AbstractCoroutine(CoroutineContext coroutineContext, boolean z) {
        super(z);
        initParentJob((Job) coroutineContext.get(Job.Key.$$INSTANCE));
        this.context = coroutineContext.plus(this);
    }

    @Override // kotlinx.coroutines.JobSupport
    public final String cancellationExceptionMessage() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.context;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.context;
    }

    @Override // kotlinx.coroutines.JobSupport
    public final void handleOnCompletionException$kotlinx_coroutines_core(StartupException startupException) {
        AwaitKt.handleCoroutineException(startupException, this.context);
    }

    @Override // kotlinx.coroutines.JobSupport
    public final void onCompletionInternal(Object obj) {
        if (obj instanceof CompletedExceptionally) {
            CompletedExceptionally._handled$FU.get((CompletedExceptionally) obj);
        }
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable m2exceptionOrNullimpl = Result.m2exceptionOrNullimpl(obj);
        if (m2exceptionOrNullimpl != null) {
            obj = new CompletedExceptionally(m2exceptionOrNullimpl, false);
        }
        Object makeCompletingOnce$kotlinx_coroutines_core = makeCompletingOnce$kotlinx_coroutines_core(obj);
        if (makeCompletingOnce$kotlinx_coroutines_core == AwaitKt.COMPLETING_WAITING_CHILDREN) {
            return;
        }
        afterResume(makeCompletingOnce$kotlinx_coroutines_core);
    }

    public final void start(int i, AbstractCoroutine abstractCoroutine, Function2 function2) {
        int ordinal = SolverVariable$Type$EnumUnboxingSharedUtility.ordinal(i);
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            CoroutineContext coroutineContext = this.context;
                            Object updateThreadContext = AtomicKt.updateThreadContext(coroutineContext, null);
                            try {
                                TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function2);
                                Object invoke = function2.invoke(abstractCoroutine, this);
                                if (invoke != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                    resumeWith(invoke);
                                    return;
                                }
                                return;
                            } finally {
                                AtomicKt.restoreThreadContext(coroutineContext, updateThreadContext);
                            }
                        } catch (Throwable th) {
                            resumeWith(ResultKt.createFailure(th));
                            return;
                        }
                    }
                    throw new RuntimeException();
                }
                Intrinsics.checkNotNullParameter(function2, "<this>");
                ResultKt.intercepted(ResultKt.createCoroutineUnintercepted(function2, abstractCoroutine, this)).resumeWith(Unit.INSTANCE);
                return;
            }
            return;
        }
        ResultKt.startCoroutineCancellable$default(function2, abstractCoroutine, this);
    }
}
