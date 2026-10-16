package kotlinx.coroutines.flow;

import com.portal.wg.lite.fragment.TunnelListFragment$onViewStateRestored$3$1;
import java.util.NoSuchElementException;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;

/* loaded from: classes.dex */
public abstract class FlowKt {
    public static final SafeFlow NONE = new SafeFlow(12, "NONE");
    public static final SafeFlow PENDING = new SafeFlow(12, "PENDING");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object first(Flow flow, ContinuationImpl continuationImpl) {
        FlowKt__ReduceKt$first$1 flowKt__ReduceKt$first$1;
        int i;
        SafeFlow safeFlow;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e;
        TunnelListFragment$onViewStateRestored$3$1 tunnelListFragment$onViewStateRestored$3$1;
        Object obj;
        if (continuationImpl instanceof FlowKt__ReduceKt$first$1) {
            FlowKt__ReduceKt$first$1 flowKt__ReduceKt$first$12 = (FlowKt__ReduceKt$first$1) continuationImpl;
            int i2 = flowKt__ReduceKt$first$12.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$12.label = i2 - Integer.MIN_VALUE;
                flowKt__ReduceKt$first$1 = flowKt__ReduceKt$first$12;
                Object obj2 = flowKt__ReduceKt$first$1.result;
                i = flowKt__ReduceKt$first$1.label;
                safeFlow = NullSurrogateKt.NULL;
                if (i == 0) {
                    if (i == 1) {
                        tunnelListFragment$onViewStateRestored$3$1 = flowKt__ReduceKt$first$1.L$1;
                        ref$ObjectRef = flowKt__ReduceKt$first$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                        } catch (AbortFlowException e2) {
                            e = e2;
                            if (e.owner != tunnelListFragment$onViewStateRestored$3$1) {
                            }
                            obj = ref$ObjectRef.element;
                            if (obj == safeFlow) {
                            }
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj2);
                    ?? obj3 = new Object();
                    obj3.element = safeFlow;
                    TunnelListFragment$onViewStateRestored$3$1 tunnelListFragment$onViewStateRestored$3$12 = new TunnelListFragment$onViewStateRestored$3$1(2, obj3);
                    try {
                        flowKt__ReduceKt$first$1.L$0 = obj3;
                        flowKt__ReduceKt$first$1.L$1 = tunnelListFragment$onViewStateRestored$3$12;
                        flowKt__ReduceKt$first$1.label = 1;
                        Object collect = flow.collect(tunnelListFragment$onViewStateRestored$3$12, flowKt__ReduceKt$first$1);
                        Object obj4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (collect == obj4) {
                            return obj4;
                        }
                        ref$ObjectRef = obj3;
                    } catch (AbortFlowException e3) {
                        ref$ObjectRef = obj3;
                        e = e3;
                        tunnelListFragment$onViewStateRestored$3$1 = tunnelListFragment$onViewStateRestored$3$12;
                        if (e.owner != tunnelListFragment$onViewStateRestored$3$1) {
                            throw e;
                        }
                        obj = ref$ObjectRef.element;
                        if (obj == safeFlow) {
                        }
                    }
                }
                obj = ref$ObjectRef.element;
                if (obj == safeFlow) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        flowKt__ReduceKt$first$1 = new ContinuationImpl(continuationImpl);
        Object obj22 = flowKt__ReduceKt$first$1.result;
        i = flowKt__ReduceKt$first$1.label;
        safeFlow = NullSurrogateKt.NULL;
        if (i == 0) {
        }
        obj = ref$ObjectRef.element;
        if (obj == safeFlow) {
        }
    }
}
