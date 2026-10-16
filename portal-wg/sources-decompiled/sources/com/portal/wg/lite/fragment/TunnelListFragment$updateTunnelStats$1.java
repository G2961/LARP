package com.portal.wg.lite.fragment;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelListFragment$updateTunnelStats$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public RecyclerView L$0;
    public TextView L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ TunnelListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TunnelListFragment$updateTunnelStats$1(TunnelListFragment tunnelListFragment, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = tunnelListFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return TunnelListFragment.access$updateTunnelStats(this.this$0, this);
    }
}
