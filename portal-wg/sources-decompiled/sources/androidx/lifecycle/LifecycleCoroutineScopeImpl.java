package androidx.lifecycle;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class LifecycleCoroutineScopeImpl implements LifecycleEventObserver, CoroutineScope {
    public final CoroutineContext coroutineContext;
    public final LifecycleRegistry lifecycle;

    public LifecycleCoroutineScopeImpl(LifecycleRegistry lifecycleRegistry, CoroutineContext coroutineContext) {
        Job job;
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.lifecycle = lifecycleRegistry;
        this.coroutineContext = coroutineContext;
        if (lifecycleRegistry.state == Lifecycle$State.DESTROYED && (job = (Job) coroutineContext.get(Job.Key.$$INSTANCE)) != null) {
            job.cancel(null);
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle$Event lifecycle$Event) {
        LifecycleRegistry lifecycleRegistry = this.lifecycle;
        if (lifecycleRegistry.state.compareTo(Lifecycle$State.DESTROYED) <= 0) {
            lifecycleRegistry.removeObserver(this);
            Job job = (Job) this.coroutineContext.get(Job.Key.$$INSTANCE);
            if (job != null) {
                job.cancel(null);
            }
        }
    }
}
