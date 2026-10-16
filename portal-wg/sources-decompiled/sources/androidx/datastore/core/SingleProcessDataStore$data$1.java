package androidx.datastore.core;

import androidx.datastore.core.SingleProcessDataStore;
import com.portal.wg.lite.Application$onCreate$2;
import com.portal.wg.lite.util.UserKnobs$special$$inlined$map$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1;
import kotlinx.coroutines.flow.StateFlowImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class SingleProcessDataStore$data$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SingleProcessDataStore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SingleProcessDataStore$data$1(SingleProcessDataStore singleProcessDataStore, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.this$0 = singleProcessDataStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                SingleProcessDataStore$data$1 singleProcessDataStore$data$1 = new SingleProcessDataStore$data$1(this.this$0, continuation, 0);
                singleProcessDataStore$data$1.L$0 = obj;
                return singleProcessDataStore$data$1;
            default:
                SingleProcessDataStore$data$1 singleProcessDataStore$data$12 = new SingleProcessDataStore$data$1(this.this$0, continuation, 1);
                singleProcessDataStore$data$12.L$0 = obj;
                return singleProcessDataStore$data$12;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return ((SingleProcessDataStore$data$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((SingleProcessDataStore$data$1) create((SingleProcessDataStore.Message) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        if (r7 == r5) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0058, code lost:
    
        if (r7 == r5) goto L31;
     */
    /* JADX WARN: Type inference failed for: r7v3, types: [kotlin.jvm.internal.Ref$BooleanRef, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        switch (this.$r8$classId) {
            case 0:
                SingleProcessDataStore singleProcessDataStore = this.this$0;
                StateFlowImpl stateFlowImpl = singleProcessDataStore.downstreamFlow;
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                State state = (State) stateFlowImpl.getValue();
                if (!(state instanceof Data)) {
                    singleProcessDataStore.actor.offer(new SingleProcessDataStore.Message.Read(state));
                }
                Application$onCreate$2 application$onCreate$2 = new Application$onCreate$2(state, null, 1);
                this.label = 1;
                stateFlowImpl.collect(new FlowKt__LimitKt$dropWhile$1$1(new Object(), new UserKnobs$special$$inlined$map$1.AnonymousClass2(flowCollector, 1), application$onCreate$2), this);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            default:
                int i2 = this.label;
                Unit unit = Unit.INSTANCE;
                if (i2 != 0) {
                    if (i2 == 1 || i2 == 2) {
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SingleProcessDataStore.Message message = (SingleProcessDataStore.Message) this.L$0;
                boolean z = message instanceof SingleProcessDataStore.Message.Read;
                SingleProcessDataStore singleProcessDataStore2 = this.this$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (z) {
                    SingleProcessDataStore.Message.Read read = (SingleProcessDataStore.Message.Read) message;
                    this.label = 1;
                    State state2 = (State) singleProcessDataStore2.downstreamFlow.getValue();
                    if (!(state2 instanceof Data)) {
                        if (state2 instanceof ReadException) {
                            if (state2 == read.lastState) {
                                obj2 = singleProcessDataStore2.readAndInitOrPropagateFailure(this);
                                break;
                            }
                        } else if (Intrinsics.areEqual(state2, UnInitialized.INSTANCE)) {
                            obj2 = singleProcessDataStore2.readAndInitOrPropagateFailure(this);
                            break;
                        } else if (state2 instanceof Final) {
                            throw new IllegalStateException("Can't read in final state.");
                        }
                    }
                    obj2 = unit;
                    if (obj2 != coroutineSingletons) {
                        return unit;
                    }
                } else if (message instanceof SingleProcessDataStore.Message.Update) {
                    this.label = 2;
                    if (SingleProcessDataStore.access$handleUpdate(singleProcessDataStore2, (SingleProcessDataStore.Message.Update) message, this) != coroutineSingletons) {
                        return unit;
                    }
                } else {
                    return unit;
                }
                return coroutineSingletons;
        }
    }
}
