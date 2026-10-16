package com.portal.wg.lite.util;

import com.portal.wg.lite.model.ObservableTunnel;
import java.util.Iterator;
import java.util.Set;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class GlobalSplitTunnel$applyToAllTunnels$1 extends ContinuationImpl {
    public Set L$1;
    public Iterator L$3;
    public ObservableTunnel L$4;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GlobalSplitTunnel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlobalSplitTunnel$applyToAllTunnels$1(GlobalSplitTunnel globalSplitTunnel, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = globalSplitTunnel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.applyToAllTunnels(null, this);
    }
}
