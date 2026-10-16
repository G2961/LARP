package com.portal.wg.lite;

import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import com.portal.wg.lite.activity.TunnelToggleActivity;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.model.ObservableTunnel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class QuickTileService$onClick$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ObservableTunnel $tunnel;
    public int label;
    public final /* synthetic */ QuickTileService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickTileService$onClick$1$1(ObservableTunnel observableTunnel, QuickTileService quickTileService, Continuation continuation) {
        super(2, continuation);
        this.$tunnel = observableTunnel;
        this.this$0 = quickTileService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new QuickTileService$onClick$1$1(this.$tunnel, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QuickTileService$onClick$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        QuickTileService quickTileService = this.this$0;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ObservableTunnel observableTunnel = this.$tunnel;
                Tunnel.State state = Tunnel.State.TOGGLE;
                this.label = 1;
                Object stateAsync = observableTunnel.setStateAsync(state, this);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (stateAsync == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            boolean z = QuickTileService.isAdded;
            quickTileService.updateTile();
            return unit;
        } catch (Throwable unused) {
            if (Build.VERSION.SDK_INT >= 34 && !Settings.canDrawOverlays(quickTileService)) {
                Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + quickTileService.getPackageName()));
                intent.addFlags(268435456);
                quickTileService.startActivityAndCollapse(PendingIntent.getActivity(quickTileService, 0, intent, 67108864));
                return unit;
            }
            Intent intent2 = new Intent(quickTileService, (Class<?>) TunnelToggleActivity.class);
            intent2.addFlags(268435456);
            quickTileService.startActivity(intent2);
            return unit;
        }
    }
}
