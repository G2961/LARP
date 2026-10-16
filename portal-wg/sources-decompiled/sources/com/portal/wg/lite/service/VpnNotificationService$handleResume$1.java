package com.portal.wg.lite.service;

import androidx.core.content.res.ComplexColorCompat;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.fragment.app.FragmentKt;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.Application$onCreate$4;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.databinding.ObservableSortedKeyedArrayList;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.model.TunnelManager;
import com.portal.wg.lite.util.QrCodeFromFileScanner;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class VpnNotificationService$handleResume$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public int I$0;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VpnNotificationService$handleResume$1(VpnNotificationService vpnNotificationService, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = 0;
        this.this$0 = vpnNotificationService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                VpnNotificationService$handleResume$1 vpnNotificationService$handleResume$1 = new VpnNotificationService$handleResume$1((VpnNotificationService) this.this$0, continuation);
                vpnNotificationService$handleResume$1.L$0 = obj;
                return vpnNotificationService$handleResume$1;
            case 1:
                return new VpnNotificationService$handleResume$1((QrCodeFromFileScanner) this.L$0, (Preferences$Key) this.this$0, this.label, continuation, 1);
            default:
                return new VpnNotificationService$handleResume$1((QrCodeFromFileScanner) this.L$0, (Preferences$Key) this.this$0, this.label, continuation, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.$r8$classId) {
            case 0:
                return ((VpnNotificationService$handleResume$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((VpnNotificationService$handleResume$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((VpnNotificationService$handleResume$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00cd, code lost:
    
        if (r10 == r5) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        StandaloneCoroutine standaloneCoroutine;
        int i;
        Object obj2;
        int i2 = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Continuation continuation = null;
        Object obj3 = this.this$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = 1;
        switch (i2) {
            case 0:
                int i4 = this.label;
                try {
                    try {
                    } catch (Throwable th) {
                        ResultKt.createFailure(th);
                    }
                } catch (Throwable th2) {
                    ResultKt.createFailure(th2);
                }
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            ResultKt.throwOnFailure(obj);
                            VpnNotificationService vpnNotificationService = (VpnNotificationService) obj3;
                            int i5 = VpnNotificationService.$r8$clinit;
                            standaloneCoroutine = vpnNotificationService.statsJob;
                            if (standaloneCoroutine != null) {
                                standaloneCoroutine.cancel(null);
                            }
                            vpnNotificationService.statsJob = null;
                            vpnNotificationService.statsJob = AwaitKt.launch$default(vpnNotificationService.scope, null, new VpnNotificationService$handleStop$1(vpnNotificationService, continuation, i3), 3);
                            return unit;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = this.I$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    String str = Application.USER_AGENT;
                    TunnelManager tunnelManager = ResultKt.getTunnelManager();
                    this.L$0 = null;
                    this.I$0 = 0;
                    this.label = 1;
                    obj = tunnelManager.tunnels.awaitInternal(this);
                    if (obj != coroutineSingletons) {
                        i = 0;
                    } else {
                        return coroutineSingletons;
                    }
                }
                ObservableSortedKeyedArrayList observableSortedKeyedArrayList = (ObservableSortedKeyedArrayList) obj;
                Intrinsics.checkNotNullParameter(observableSortedKeyedArrayList, "<this>");
                if (observableSortedKeyedArrayList.isEmpty()) {
                    obj2 = null;
                } else {
                    obj2 = observableSortedKeyedArrayList.get(0);
                }
                ObservableTunnel observableTunnel = (ObservableTunnel) obj2;
                if (observableTunnel != null) {
                    Tunnel.State state = Tunnel.State.UP;
                    this.L$0 = null;
                    this.I$0 = i;
                    this.label = 2;
                    obj = observableTunnel.setStateAsync(state, this);
                    break;
                }
                VpnNotificationService vpnNotificationService2 = (VpnNotificationService) obj3;
                int i52 = VpnNotificationService.$r8$clinit;
                standaloneCoroutine = vpnNotificationService2.statsJob;
                if (standaloneCoroutine != null) {
                }
                vpnNotificationService2.statsJob = null;
                vpnNotificationService2.statsJob = AwaitKt.launch$default(vpnNotificationService2.scope, null, new VpnNotificationService$handleStop$1(vpnNotificationService2, continuation, i3), 3);
                return unit;
            case 1:
                int i6 = this.I$0;
                if (i6 != 0) {
                    if (i6 == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ComplexColorCompat complexColorCompat = new ComplexColorCompat(((DataStore) ((QrCodeFromFileScanner) this.L$0).reader).getData(), this.label, (Preferences$Key) obj3);
                this.I$0 = 1;
                Object first = FlowKt.first(complexColorCompat, this);
                if (first == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return first;
            default:
                int i7 = this.I$0;
                if (i7 != 0) {
                    if (i7 == 1) {
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                DataStore dataStore = (DataStore) ((QrCodeFromFileScanner) this.L$0).reader;
                Application$onCreate$4 application$onCreate$4 = new Application$onCreate$4((Preferences$Key) obj3, this.label, (Continuation) null);
                this.I$0 = 1;
                if (FragmentKt.edit(dataStore, application$onCreate$4, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VpnNotificationService$handleResume$1(QrCodeFromFileScanner qrCodeFromFileScanner, Preferences$Key preferences$Key, int i, Continuation continuation, int i2) {
        super(2, continuation);
        this.$r8$classId = i2;
        this.L$0 = qrCodeFromFileScanner;
        this.this$0 = preferences$Key;
        this.label = i;
    }
}
