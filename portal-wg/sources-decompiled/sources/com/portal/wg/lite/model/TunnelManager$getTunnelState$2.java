package com.portal.wg.lite.model;

import com.portal.wg.lite.backend.Statistics;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.model.TunnelManager$delete$2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelManager$getTunnelState$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ObservableTunnel $tunnel;
    public ObservableTunnel L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TunnelManager$getTunnelState$2(ObservableTunnel observableTunnel, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.$tunnel = observableTunnel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new TunnelManager$getTunnelState$2(this.$tunnel, continuation, 0);
            default:
                return new TunnelManager$getTunnelState$2(this.$tunnel, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.$r8$classId) {
            case 0:
                return ((TunnelManager$getTunnelState$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((TunnelManager$getTunnelState$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ObservableTunnel observableTunnel;
        ObservableTunnel observableTunnel2;
        switch (this.$r8$classId) {
            case 0:
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        observableTunnel = this.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    DefaultIoScheduler defaultIoScheduler = Dispatchers.IO;
                    ObservableTunnel observableTunnel3 = this.$tunnel;
                    TunnelManager$delete$2.AnonymousClass1 anonymousClass1 = new TunnelManager$delete$2.AnonymousClass1(observableTunnel3, null, 7);
                    this.L$0 = observableTunnel3;
                    this.label = 1;
                    obj = AwaitKt.withContext(defaultIoScheduler, anonymousClass1, this);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (obj != coroutineSingletons) {
                        observableTunnel = observableTunnel3;
                    } else {
                        return coroutineSingletons;
                    }
                }
                Intrinsics.checkNotNullExpressionValue(obj, "withContext(...)");
                Tunnel.State state = (Tunnel.State) obj;
                observableTunnel.onStateChanged(state);
                return state;
            default:
                int i2 = this.label;
                if (i2 != 0) {
                    if (i2 == 1) {
                        observableTunnel2 = this.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    DefaultIoScheduler defaultIoScheduler2 = Dispatchers.IO;
                    ObservableTunnel observableTunnel4 = this.$tunnel;
                    TunnelManager$delete$2.AnonymousClass1 anonymousClass12 = new TunnelManager$delete$2.AnonymousClass1(observableTunnel4, null, 8);
                    this.L$0 = observableTunnel4;
                    this.label = 1;
                    obj = AwaitKt.withContext(defaultIoScheduler2, anonymousClass12, this);
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (obj != coroutineSingletons2) {
                        observableTunnel2 = observableTunnel4;
                    } else {
                        return coroutineSingletons2;
                    }
                }
                Statistics statistics = (Statistics) obj;
                observableTunnel2.statistics = statistics;
                observableTunnel2.notifyPropertyChanged(45);
                Intrinsics.checkNotNull(statistics);
                return statistics;
        }
    }
}
