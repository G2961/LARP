package com.portal.wg.lite;

import androidx.datastore.preferences.PreferencesProto$Value;
import com.portal.wg.lite.backend.Backend;
import com.portal.wg.lite.model.TunnelManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Application$determineBackend$3$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Application$determineBackend$3$1(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.$r8$classId = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new Application$determineBackend$3$1(2, continuation, 0);
            case 1:
                return new Application$determineBackend$3$1(2, continuation, 1);
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return new Application$determineBackend$3$1(2, continuation, 2);
            default:
                return new Application$determineBackend$3$1(2, continuation, 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.$r8$classId) {
            case 0:
                return ((Application$determineBackend$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((Application$determineBackend$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return ((Application$determineBackend$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((Application$determineBackend$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                    String str = Application.USER_AGENT;
                    TunnelManager tunnelManager = ResultKt.get().tunnelManager;
                    if (tunnelManager != null) {
                        this.label = 1;
                        if (tunnelManager.restoreState(true, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("tunnelManager");
                        throw null;
                    }
                }
                return Unit.INSTANCE;
            case 1:
                int i3 = this.label;
                if (i3 != 0) {
                    if (i3 == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    String str2 = Application.USER_AGENT;
                    this.label = 1;
                    obj = ResultKt.getBackend(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return ((Backend) obj).getRunningTunnelNames();
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                int i4 = this.label;
                if (i4 != 0) {
                    if (i4 == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    String str3 = Application.USER_AGENT;
                    this.label = 1;
                    obj = ResultKt.getBackend(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return ((Backend) obj).getRunningTunnelNames();
            default:
                int i5 = this.label;
                if (i5 != 0) {
                    if (i5 == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String str4 = Application.USER_AGENT;
                TunnelManager tunnelManager2 = ResultKt.getTunnelManager();
                this.label = 1;
                Object awaitInternal = tunnelManager2.tunnels.awaitInternal(this);
                if (awaitInternal == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return awaitInternal;
        }
    }
}
