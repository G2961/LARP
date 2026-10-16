package com.portal.wg.lite.fragment;

import com.portal.wg.lite.model.ObservableTunnel;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelEditorFragment$onTunnelRenamed$1 extends ContinuationImpl {
    public ObservableTunnel L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ TunnelEditorFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TunnelEditorFragment$onTunnelRenamed$1(TunnelEditorFragment tunnelEditorFragment, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = tunnelEditorFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return TunnelEditorFragment.access$onTunnelRenamed(this.this$0, null, null, null, this);
    }
}
