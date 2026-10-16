package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2 implements FlowCollector {
    public final /* synthetic */ SuspendLambda $action$inlined;
    public final /* synthetic */ FlowCollector $this_unsafeFlow;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public FlowCollector L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2(FlowCollector flowCollector, Function2 function2) {
        this.$this_unsafeFlow = flowCollector;
        this.$action$inlined = (SuspendLambda) function2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        if (r6.emit(r1, r0) != r4) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        int i;
        Object obj2;
        FlowCollector flowCollector;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
                Object obj3 = anonymousClass1.result;
                i = anonymousClass1.label;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            ResultKt.throwOnFailure(obj3);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    flowCollector = anonymousClass1.L$1;
                    obj2 = anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj3);
                } else {
                    ResultKt.throwOnFailure(obj3);
                    anonymousClass1.L$0 = obj;
                    FlowCollector flowCollector2 = this.$this_unsafeFlow;
                    anonymousClass1.L$1 = flowCollector2;
                    anonymousClass1.label = 1;
                    if (this.$action$inlined.invoke(obj, anonymousClass1) != coroutineSingletons) {
                        obj2 = obj;
                        flowCollector = flowCollector2;
                    }
                    return coroutineSingletons;
                }
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 2;
            }
        }
        anonymousClass1 = new AnonymousClass1(continuationImpl);
        Object obj32 = anonymousClass1.result;
        i = anonymousClass1.label;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i == 0) {
        }
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.label = 2;
    }
}
