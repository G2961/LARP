package com.portal.wg.lite.fragment;

import android.widget.TextView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelListFragment$updateTunnelStats$4 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ TextView $statsView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TunnelListFragment$updateTunnelStats$4(TextView textView, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.$statsView = textView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new TunnelListFragment$updateTunnelStats$4(this.$statsView, continuation, 0);
            default:
                return new TunnelListFragment$updateTunnelStats$4(this.$statsView, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.$r8$classId) {
            case 0:
                TunnelListFragment$updateTunnelStats$4 tunnelListFragment$updateTunnelStats$4 = (TunnelListFragment$updateTunnelStats$4) create(coroutineScope, continuation);
                Unit unit = Unit.INSTANCE;
                tunnelListFragment$updateTunnelStats$4.invokeSuspend(unit);
                return unit;
            default:
                TunnelListFragment$updateTunnelStats$4 tunnelListFragment$updateTunnelStats$42 = (TunnelListFragment$updateTunnelStats$4) create(coroutineScope, continuation);
                Unit unit2 = Unit.INSTANCE;
                tunnelListFragment$updateTunnelStats$42.invokeSuspend(unit2);
                return unit2;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        TextView textView = this.$statsView;
        switch (i) {
            case 0:
                ResultKt.throwOnFailure(obj);
                textView.setVisibility(8);
                return unit;
            default:
                ResultKt.throwOnFailure(obj);
                textView.setVisibility(8);
                return unit;
        }
    }
}
