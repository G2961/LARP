package com.portal.wg.lite;

import com.portal.wg.lite.backend.AwgQuickBackend;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Application$determineBackend$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ AwgQuickBackend $awgQuickBackend;
    public /* synthetic */ boolean Z$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Application$determineBackend$2(AwgQuickBackend awgQuickBackend, Continuation continuation) {
        super(2, continuation);
        this.$awgQuickBackend = awgQuickBackend;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Application$determineBackend$2 application$determineBackend$2 = new Application$determineBackend$2(this.$awgQuickBackend, continuation);
        application$determineBackend$2.Z$0 = ((Boolean) obj).booleanValue();
        return application$determineBackend$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        Application$determineBackend$2 application$determineBackend$2 = (Application$determineBackend$2) create(bool, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        application$determineBackend$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        ResultKt.throwOnFailure(obj);
        this.$awgQuickBackend.multipleTunnels = z;
        return Unit.INSTANCE;
    }
}
