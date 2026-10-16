package kotlinx.coroutines.flow;

import com.portal.wg.lite.fragment.TunnelListFragment$onViewStateRestored$3$1;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class FlowKt__ReduceKt$first$1 extends ContinuationImpl {
    public Ref$ObjectRef L$0;
    public TunnelListFragment$onViewStateRestored$3$1 L$1;
    public int label;
    public /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return FlowKt.first(null, this);
    }
}
