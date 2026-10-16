package com.portal.wg.lite.service;

import com.portal.wg.lite.Application;
import com.portal.wg.lite.R;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.model.TunnelManager;
import java.util.ArrayList;
import java.util.Iterator;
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
public final class VpnNotificationService$handlePause$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public int I$0;
    public int I$1;
    public /* synthetic */ Object L$0;
    public CoroutineScope L$1;
    public Iterator L$3;
    public int label;
    public final /* synthetic */ VpnNotificationService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VpnNotificationService$handlePause$1(VpnNotificationService vpnNotificationService, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.this$0 = vpnNotificationService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                VpnNotificationService$handlePause$1 vpnNotificationService$handlePause$1 = new VpnNotificationService$handlePause$1(this.this$0, continuation, 0);
                vpnNotificationService$handlePause$1.L$0 = obj;
                return vpnNotificationService$handlePause$1;
            default:
                VpnNotificationService$handlePause$1 vpnNotificationService$handlePause$12 = new VpnNotificationService$handlePause$1(this.this$0, continuation, 1);
                vpnNotificationService$handlePause$12.L$0 = obj;
                return vpnNotificationService$handlePause$12;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.$r8$classId) {
            case 0:
                return ((VpnNotificationService$handlePause$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((VpnNotificationService$handlePause$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008d A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #4 {all -> 0x003d, blocks: (B:13:0x0087, B:15:0x008d, B:26:0x00b2, B:35:0x0036, B:37:0x005d, B:38:0x0068, B:40:0x006e, B:43:0x007b, B:48:0x007f, B:50:0x0044), top: B:4:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0142 A[Catch: all -> 0x00f2, TRY_LEAVE, TryCatch #0 {all -> 0x00f2, blocks: (B:68:0x013c, B:70:0x0142, B:80:0x0167, B:92:0x00eb, B:94:0x0112, B:95:0x011d, B:97:0x0123, B:100:0x0130, B:105:0x0134, B:107:0x00f9), top: B:59:0x00ca }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0174  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a8 -> B:11:0x00aa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00b2 -> B:12:0x00ac). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x015d -> B:59:0x015f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0167 -> B:60:0x0161). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        Iterator it;
        CoroutineScope coroutineScope;
        int i2;
        int i3;
        int i4;
        Iterator it2;
        CoroutineScope coroutineScope2;
        int i5;
        int i6;
        switch (this.$r8$classId) {
            case 0:
                CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i7 = this.label;
                try {
                } catch (Throwable th) {
                    ResultKt.createFailure(th);
                }
                if (i7 != 0) {
                    if (i7 != 1) {
                        if (i7 == 2) {
                            int i8 = this.I$1;
                            i3 = this.I$0;
                            it = this.L$3;
                            coroutineScope = this.L$1;
                            try {
                                ResultKt.throwOnFailure(obj);
                            } catch (Throwable th2) {
                                th = th2;
                                ResultKt.createFailure(th);
                                i2 = i8;
                                if (it.hasNext()) {
                                }
                                if (this.this$0.isPaused) {
                                }
                                return Unit.INSTANCE;
                            }
                            i2 = i8;
                            if (it.hasNext()) {
                                ObservableTunnel observableTunnel = (ObservableTunnel) it.next();
                                try {
                                } catch (Throwable th3) {
                                    th = th3;
                                    i8 = i2;
                                    ResultKt.createFailure(th);
                                    i2 = i8;
                                    if (it.hasNext()) {
                                    }
                                    if (this.this$0.isPaused) {
                                    }
                                    return Unit.INSTANCE;
                                }
                                Tunnel.State state = Tunnel.State.DOWN;
                                this.L$0 = null;
                                this.L$1 = coroutineScope;
                                this.L$3 = it;
                                this.I$0 = i3;
                                this.I$1 = i2;
                                this.label = 2;
                                Object stateAsync = observableTunnel.setStateAsync(state, this);
                                if (stateAsync != coroutineSingletons) {
                                    i8 = i2;
                                    obj = stateAsync;
                                    i2 = i8;
                                    if (it.hasNext()) {
                                    }
                                } else {
                                    return coroutineSingletons;
                                }
                            }
                            if (this.this$0.isPaused) {
                                VpnNotificationService vpnNotificationService = this.this$0;
                                String string = vpnNotificationService.getString(R.string.notif_status_paused);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                vpnNotificationService.postNotification(string, 0L, 0L, true);
                            }
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i9 = this.I$0;
                    CoroutineScope coroutineScope4 = this.L$1;
                    ResultKt.throwOnFailure(obj);
                    i = i9;
                    coroutineScope3 = coroutineScope4;
                } else {
                    ResultKt.throwOnFailure(obj);
                    String str = Application.USER_AGENT;
                    TunnelManager tunnelManager = ResultKt.getTunnelManager();
                    this.L$0 = null;
                    this.L$1 = coroutineScope3;
                    this.I$0 = 0;
                    this.label = 1;
                    obj = tunnelManager.tunnels.awaitInternal(this);
                    if (obj != coroutineSingletons) {
                        i = 0;
                    } else {
                        return coroutineSingletons;
                    }
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (Iterable) obj) {
                    if (((ObservableTunnel) obj2).state == Tunnel.State.UP) {
                        arrayList.add(obj2);
                    }
                }
                it = arrayList.iterator();
                coroutineScope = coroutineScope3;
                i2 = 0;
                i3 = i;
                if (it.hasNext()) {
                }
                if (this.this$0.isPaused) {
                }
                return Unit.INSTANCE;
            default:
                VpnNotificationService vpnNotificationService2 = this.this$0;
                CoroutineScope coroutineScope5 = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.label;
                try {
                } catch (Throwable th4) {
                    ResultKt.createFailure(th4);
                }
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            int i11 = this.I$1;
                            i6 = this.I$0;
                            it2 = this.L$3;
                            coroutineScope2 = this.L$1;
                            try {
                                ResultKt.throwOnFailure(obj);
                            } catch (Throwable th5) {
                                th = th5;
                                ResultKt.createFailure(th);
                                i5 = i11;
                                if (it2.hasNext()) {
                                }
                                vpnNotificationService2.stopForeground(1);
                                vpnNotificationService2.stopSelf();
                                return Unit.INSTANCE;
                            }
                            i5 = i11;
                            if (it2.hasNext()) {
                                ObservableTunnel observableTunnel2 = (ObservableTunnel) it2.next();
                                try {
                                } catch (Throwable th6) {
                                    th = th6;
                                    i11 = i5;
                                    ResultKt.createFailure(th);
                                    i5 = i11;
                                    if (it2.hasNext()) {
                                    }
                                    vpnNotificationService2.stopForeground(1);
                                    vpnNotificationService2.stopSelf();
                                    return Unit.INSTANCE;
                                }
                                Tunnel.State state2 = Tunnel.State.DOWN;
                                this.L$0 = null;
                                this.L$1 = coroutineScope2;
                                this.L$3 = it2;
                                this.I$0 = i6;
                                this.I$1 = i5;
                                this.label = 2;
                                Object stateAsync2 = observableTunnel2.setStateAsync(state2, this);
                                if (stateAsync2 != coroutineSingletons2) {
                                    i11 = i5;
                                    obj = stateAsync2;
                                    i5 = i11;
                                    if (it2.hasNext()) {
                                    }
                                } else {
                                    return coroutineSingletons2;
                                }
                            }
                            vpnNotificationService2.stopForeground(1);
                            vpnNotificationService2.stopSelf();
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i12 = this.I$0;
                    CoroutineScope coroutineScope6 = this.L$1;
                    ResultKt.throwOnFailure(obj);
                    i4 = i12;
                    coroutineScope5 = coroutineScope6;
                } else {
                    ResultKt.throwOnFailure(obj);
                    String str2 = Application.USER_AGENT;
                    TunnelManager tunnelManager2 = ResultKt.getTunnelManager();
                    this.L$0 = null;
                    this.L$1 = coroutineScope5;
                    this.I$0 = 0;
                    this.label = 1;
                    obj = tunnelManager2.tunnels.awaitInternal(this);
                    if (obj != coroutineSingletons2) {
                        i4 = 0;
                    } else {
                        return coroutineSingletons2;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : (Iterable) obj) {
                    if (((ObservableTunnel) obj3).state == Tunnel.State.UP) {
                        arrayList2.add(obj3);
                    }
                }
                it2 = arrayList2.iterator();
                coroutineScope2 = coroutineScope5;
                i5 = 0;
                i6 = i4;
                if (it2.hasNext()) {
                }
                vpnNotificationService2.stopForeground(1);
                vpnNotificationService2.stopSelf();
                return Unit.INSTANCE;
        }
    }
}
