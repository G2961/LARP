package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import androidx.core.app.ActivityRecreator;
import androidx.datastore.core.SimpleActor$1;
import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class HandlerContext extends CoroutineDispatcher implements Delay {
    private volatile HandlerContext _immediate;
    public final Handler handler;
    public final HandlerContext immediate;
    public final boolean invokeImmediately;

    public HandlerContext(Handler handler, boolean z) {
        HandlerContext handlerContext;
        this.handler = handler;
        this.invokeImmediately = z;
        if (z) {
            handlerContext = this;
        } else {
            handlerContext = null;
        }
        this._immediate = handlerContext;
        HandlerContext handlerContext2 = this._immediate;
        if (handlerContext2 == null) {
            handlerContext2 = new HandlerContext(handler, true);
            this._immediate = handlerContext2;
        }
        this.immediate = handlerContext2;
    }

    public final void cancelOnRejection(CoroutineContext coroutineContext, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        Job job = (Job) coroutineContext.get(Job.Key.$$INSTANCE);
        if (job != null) {
            job.cancel(cancellationException);
        }
        Dispatchers.IO.dispatch(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        if (!this.handler.post(runnable)) {
            cancelOnRejection(coroutineContext, runnable);
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof HandlerContext) && ((HandlerContext) obj).handler == this.handler) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.handler);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final boolean isDispatchNeeded() {
        if (this.invokeImmediately && Intrinsics.areEqual(Looper.myLooper(), this.handler.getLooper())) {
            return false;
        }
        return true;
    }

    @Override // kotlinx.coroutines.Delay
    public final void scheduleResumeAfterDelay(long j, CancellableContinuationImpl cancellableContinuationImpl) {
        ActivityRecreator.AnonymousClass1 anonymousClass1 = new ActivityRecreator.AnonymousClass1(cancellableContinuationImpl, this, 6, false);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.handler.postDelayed(anonymousClass1, j)) {
            cancellableContinuationImpl.invokeOnCancellation(new SimpleActor$1(this, 1, anonymousClass1));
        } else {
            cancelOnRejection(cancellableContinuationImpl.context, anonymousClass1);
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final String toString() {
        HandlerContext handlerContext;
        String str;
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        HandlerContext handlerContext2 = MainDispatcherLoader.dispatcher;
        if (this == handlerContext2) {
            str = "Dispatchers.Main";
        } else {
            try {
                handlerContext = handlerContext2.immediate;
            } catch (UnsupportedOperationException unused) {
                handlerContext = null;
            }
            if (this == handlerContext) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.handler.toString();
            if (this.invokeImmediately) {
                return Fragment$$ExternalSyntheticOutline0.m(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
