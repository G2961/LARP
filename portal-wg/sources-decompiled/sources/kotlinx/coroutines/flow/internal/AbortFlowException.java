package kotlinx.coroutines.flow.internal;

import com.portal.wg.lite.fragment.TunnelListFragment$onViewStateRestored$3$1;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class AbortFlowException extends CancellationException {
    public final transient TunnelListFragment$onViewStateRestored$3$1 owner;

    public AbortFlowException(TunnelListFragment$onViewStateRestored$3$1 tunnelListFragment$onViewStateRestored$3$1) {
        super("Flow was aborted, no more elements needed");
        this.owner = tunnelListFragment$onViewStateRestored$3$1;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
