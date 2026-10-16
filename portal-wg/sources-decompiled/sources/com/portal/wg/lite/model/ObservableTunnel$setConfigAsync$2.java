package com.portal.wg.lite.model;

import com.portal.wg.lite.activity.LogViewerActivity$saveLog$2;
import com.portal.wg.lite.config.Config;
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
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ObservableTunnel$setConfigAsync$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Config $config;
    public final /* synthetic */ int $r8$classId;
    public int label;
    public final /* synthetic */ ObservableTunnel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ObservableTunnel$setConfigAsync$2(ObservableTunnel observableTunnel, Config config, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.this$0 = observableTunnel;
        this.$config = config;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new ObservableTunnel$setConfigAsync$2(this.this$0, this.$config, continuation, 0);
            default:
                return new ObservableTunnel$setConfigAsync$2(this.this$0, this.$config, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.$r8$classId) {
            case 0:
                return ((ObservableTunnel$setConfigAsync$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((ObservableTunnel$setConfigAsync$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.$r8$classId;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (i) {
            case 0:
                int i2 = this.label;
                if (i2 != 0) {
                    if (i2 == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    ObservableTunnel observableTunnel = this.this$0;
                    Config config = observableTunnel.getConfig();
                    Config config2 = this.$config;
                    if (!Intrinsics.areEqual(config2, config)) {
                        TunnelManager tunnelManager = observableTunnel.manager;
                        this.label = 1;
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        obj = AwaitKt.withContext(MainDispatcherLoader.dispatcher.immediate, new LogViewerActivity$saveLog$2(observableTunnel, config2, tunnelManager, null, 4), this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        return config;
                    }
                }
                return (Config) obj;
            default:
                int i3 = this.label;
                if (i3 != 0) {
                    if (i3 == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                Object configAsync = this.this$0.setConfigAsync(this.$config, this);
                if (configAsync == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return configAsync;
        }
    }
}
