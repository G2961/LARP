package com.portal.wg.lite.fragment;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelDetailFragment$onResume$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public int label;
    public final /* synthetic */ TunnelDetailFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TunnelDetailFragment$onResume$1(TunnelDetailFragment tunnelDetailFragment, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.this$0 = tunnelDetailFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new TunnelDetailFragment$onResume$1(this.this$0, continuation, 0);
            default:
                return new TunnelDetailFragment$onResume$1(this.this$0, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.$r8$classId) {
            case 0:
                return ((TunnelDetailFragment$onResume$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((TunnelDetailFragment$onResume$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x005e -> B:23:0x0047). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TunnelDetailFragment tunnelDetailFragment;
        switch (this.$r8$classId) {
            case 0:
                int i = this.label;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        this.label = 2;
                        if (AwaitKt.delay(1000L, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        tunnelDetailFragment = this.this$0;
                        if (tunnelDetailFragment.timerActive) {
                            this.label = 1;
                            if (TunnelDetailFragment.access$updateStats(tunnelDetailFragment, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            this.label = 2;
                            if (AwaitKt.delay(1000L, this) == coroutineSingletons) {
                            }
                            tunnelDetailFragment = this.this$0;
                            if (tunnelDetailFragment.timerActive) {
                                return Unit.INSTANCE;
                            }
                        }
                    }
                }
                ResultKt.throwOnFailure(obj);
                tunnelDetailFragment = this.this$0;
                if (tunnelDetailFragment.timerActive) {
                }
            default:
                int i2 = this.label;
                if (i2 != 0) {
                    if (i2 == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object access$updateStats = TunnelDetailFragment.access$updateStats(this.this$0, this);
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (access$updateStats == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                }
                return Unit.INSTANCE;
        }
    }
}
