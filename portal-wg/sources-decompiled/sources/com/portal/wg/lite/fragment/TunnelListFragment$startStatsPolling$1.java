package com.portal.wg.lite.fragment;

import androidx.datastore.core.SingleProcessDataStore;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.fragment.app.Fragment;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.util.UserKnobs;
import com.portal.wg.lite.util.UserKnobs$special$$inlined$map$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SafeFlow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelListFragment$startStatsPolling$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public int label;
    public final /* synthetic */ TunnelListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TunnelListFragment$startStatsPolling$1(TunnelListFragment tunnelListFragment, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.this$0 = tunnelListFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new TunnelListFragment$startStatsPolling$1(this.this$0, continuation, 0);
            case 1:
                return new TunnelListFragment$startStatsPolling$1(this.this$0, continuation, 1);
            default:
                return new TunnelListFragment$startStatsPolling$1(this.this$0, continuation, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.$r8$classId) {
            case 0:
                ((TunnelListFragment$startStatsPolling$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            case 1:
                return ((TunnelListFragment$startStatsPolling$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((TunnelListFragment$startStatsPolling$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b0, code lost:
    
        if (kotlinx.coroutines.AwaitKt.delay(1500, r8) == r4) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a5, code lost:
    
        if (com.portal.wg.lite.fragment.TunnelListFragment.access$updateTunnelStats(r2, r8) == r4) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b2, code lost:
    
        return r4;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00b0 -> B:37:0x009f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        TunnelListFragment tunnelListFragment = this.this$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (i) {
            case 0:
                int i2 = this.label;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        this.label = 2;
                        break;
                    }
                }
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                break;
            case 1:
                int i3 = this.label;
                if (i3 != 0) {
                    if (i3 == 1) {
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Preferences$Key preferences$Key = UserKnobs.ENABLE_KERNEL_MODULE;
                String str = Application.USER_AGENT;
                SafeFlow safeFlow = ((SingleProcessDataStore) ((Fragment.AnonymousClass7) ResultKt.getPreferencesDataStore()).this$0).data;
                TunnelListFragment$onViewStateRestored$3$1 tunnelListFragment$onViewStateRestored$3$1 = new TunnelListFragment$onViewStateRestored$3$1(0, tunnelListFragment);
                this.label = 1;
                Object collect = safeFlow.collect(new UserKnobs$special$$inlined$map$1.AnonymousClass2(tunnelListFragment$onViewStateRestored$3$1, 7), this);
                if (collect != coroutineSingletons) {
                    collect = unit;
                }
                if (collect == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return unit;
            default:
                int i4 = this.label;
                if (i4 != 0) {
                    if (i4 == 1) {
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Preferences$Key preferences$Key2 = UserKnobs.ENABLE_KERNEL_MODULE;
                String str2 = Application.USER_AGENT;
                SafeFlow safeFlow2 = ((SingleProcessDataStore) ((Fragment.AnonymousClass7) ResultKt.getPreferencesDataStore()).this$0).data;
                TunnelListFragment$onViewStateRestored$3$1 tunnelListFragment$onViewStateRestored$3$12 = new TunnelListFragment$onViewStateRestored$3$1(1, tunnelListFragment);
                this.label = 1;
                Object collect2 = safeFlow2.collect(new UserKnobs$special$$inlined$map$1.AnonymousClass2(tunnelListFragment$onViewStateRestored$3$12, 8), this);
                if (collect2 != coroutineSingletons) {
                    collect2 = unit;
                }
                if (collect2 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return unit;
        }
    }
}
