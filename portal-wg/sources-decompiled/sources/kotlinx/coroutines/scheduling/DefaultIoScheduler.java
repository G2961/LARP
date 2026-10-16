package kotlinx.coroutines.scheduling;

import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.internal.AtomicKt;
import kotlinx.coroutines.internal.LimitedDispatcher;
import kotlinx.coroutines.internal.SystemPropsKt__SystemPropsKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class DefaultIoScheduler extends ExecutorCoroutineDispatcher implements Executor {
    public static final DefaultIoScheduler INSTANCE = new CoroutineDispatcher();

    /* renamed from: default, reason: not valid java name */
    public static final CoroutineDispatcher f1default;

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlinx.coroutines.scheduling.DefaultIoScheduler, kotlinx.coroutines.CoroutineDispatcher] */
    static {
        CoroutineDispatcher coroutineDispatcher = UnlimitedIoScheduler.INSTANCE;
        int i = SystemPropsKt__SystemPropsKt.AVAILABLE_PROCESSORS;
        if (64 >= i) {
            i = 64;
        }
        int systemProp$default = AtomicKt.systemProp$default(i, 12, "kotlinx.coroutines.io.parallelism");
        coroutineDispatcher.getClass();
        if (systemProp$default >= 1) {
            if (systemProp$default < TasksKt.MAX_POOL_SIZE) {
                if (systemProp$default >= 1) {
                    coroutineDispatcher = new LimitedDispatcher(coroutineDispatcher, systemProp$default);
                } else {
                    throw new IllegalArgumentException(Fragment$$ExternalSyntheticOutline0.m("Expected positive parallelism level, but got ", systemProp$default).toString());
                }
            }
            f1default = coroutineDispatcher;
            return;
        }
        throw new IllegalArgumentException(Fragment$$ExternalSyntheticOutline0.m("Expected positive parallelism level, but got ", systemProp$default).toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        f1default.dispatch(coroutineContext, runnable);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        dispatch(EmptyCoroutineContext.INSTANCE, runnable);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final String toString() {
        return "Dispatchers.IO";
    }
}
