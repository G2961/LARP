package com.portal.wg.lite.service;

import com.portal.wg.lite.model.ObservableTunnel;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class VpnNotificationService$updateStats$1 extends ContinuationImpl {
    public ObservableTunnel L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ VpnNotificationService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VpnNotificationService$updateStats$1(VpnNotificationService vpnNotificationService, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = vpnNotificationService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return VpnNotificationService.access$updateStats(this.this$0, this);
    }
}
