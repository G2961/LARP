package com.portal.wg.lite.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MenuProvider;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwnerKt;
import com.portal.wg.lite.R;
import com.portal.wg.lite.backend.Statistics;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.config.Peer;
import com.portal.wg.lite.databinding.TunnelDetailFragmentBinding;
import com.portal.wg.lite.databinding.TunnelDetailPeerBinding;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.model.TunnelManager$onCreate$1;
import com.portal.wg.lite.util.QuantityFormatter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelDetailFragment extends BaseFragment implements MenuProvider {
    public TunnelDetailFragmentBinding binding;
    public Tunnel.State lastState = Tunnel.State.TOGGLE;
    public boolean timerActive = true;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0075 A[Catch: all -> 0x00f4, TryCatch #1 {all -> 0x00f4, blocks: (B:11:0x002a, B:12:0x006a, B:14:0x0075, B:19:0x0086, B:21:0x009f, B:26:0x00cd, B:28:0x00d5, B:31:0x00dc, B:33:0x00ea, B:35:0x00ae), top: B:10:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d5 A[Catch: all -> 0x00f4, TryCatch #1 {all -> 0x00f4, blocks: (B:11:0x002a, B:12:0x006a, B:14:0x0075, B:19:0x0086, B:21:0x009f, B:26:0x00cd, B:28:0x00d5, B:31:0x00dc, B:33:0x00ea, B:35:0x00ae), top: B:10:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$updateStats(TunnelDetailFragment tunnelDetailFragment, ContinuationImpl continuationImpl) {
        TunnelDetailFragment$updateStats$1 tunnelDetailFragment$updateStats$1;
        int i;
        ObservableTunnel observableTunnel;
        Tunnel.State state;
        TunnelDetailFragmentBinding tunnelDetailFragmentBinding;
        int childCount;
        int childCount2;
        int i2;
        long j;
        if (continuationImpl instanceof TunnelDetailFragment$updateStats$1) {
            tunnelDetailFragment$updateStats$1 = (TunnelDetailFragment$updateStats$1) continuationImpl;
            int i3 = tunnelDetailFragment$updateStats$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tunnelDetailFragment$updateStats$1.label = i3 - Integer.MIN_VALUE;
                Object obj = tunnelDetailFragment$updateStats$1.result;
                i = tunnelDetailFragment$updateStats$1.label;
                if (i == 0) {
                    if (i == 1) {
                        tunnelDetailFragmentBinding = tunnelDetailFragment$updateStats$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                        } catch (Throwable unused) {
                            childCount = tunnelDetailFragmentBinding.peersLayout.getChildCount();
                            while (r5 < childCount) {
                            }
                            return Unit.INSTANCE;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    TunnelDetailFragmentBinding tunnelDetailFragmentBinding2 = tunnelDetailFragment.binding;
                    if (tunnelDetailFragmentBinding2 != null && (observableTunnel = tunnelDetailFragmentBinding2.mTunnel) != null && tunnelDetailFragment.mState >= 7 && ((state = observableTunnel.state) == Tunnel.State.UP || tunnelDetailFragment.lastState != state)) {
                        tunnelDetailFragment.lastState = state;
                        try {
                            tunnelDetailFragment$updateStats$1.L$0 = tunnelDetailFragmentBinding2;
                            tunnelDetailFragment$updateStats$1.label = 1;
                            Object statisticsAsync = observableTunnel.getStatisticsAsync(tunnelDetailFragment$updateStats$1);
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            if (statisticsAsync == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            tunnelDetailFragmentBinding = tunnelDetailFragmentBinding2;
                            obj = statisticsAsync;
                        } catch (Throwable unused2) {
                            tunnelDetailFragmentBinding = tunnelDetailFragmentBinding2;
                            childCount = tunnelDetailFragmentBinding.peersLayout.getChildCount();
                            for (int i4 = 0; i4 < childCount; i4++) {
                                View childAt = tunnelDetailFragmentBinding.peersLayout.getChildAt(i4);
                                DataBinderMapperImpl dataBinderMapperImpl = DataBindingUtil.sMapper;
                                TunnelDetailPeerBinding tunnelDetailPeerBinding = (TunnelDetailPeerBinding) ViewDataBinding.getBinding(childAt);
                                if (tunnelDetailPeerBinding != null) {
                                    tunnelDetailPeerBinding.transferLabel.setVisibility(8);
                                    tunnelDetailPeerBinding.transferText.setVisibility(8);
                                    tunnelDetailPeerBinding.latestHandshakeLabel.setVisibility(8);
                                    tunnelDetailPeerBinding.latestHandshakeText.setVisibility(8);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    return Unit.INSTANCE;
                }
                Statistics statistics = (Statistics) obj;
                childCount2 = tunnelDetailFragmentBinding.peersLayout.getChildCount();
                for (i2 = 0; i2 < childCount2; i2++) {
                    View childAt2 = tunnelDetailFragmentBinding.peersLayout.getChildAt(i2);
                    DataBinderMapperImpl dataBinderMapperImpl2 = DataBindingUtil.sMapper;
                    TunnelDetailPeerBinding tunnelDetailPeerBinding2 = (TunnelDetailPeerBinding) ViewDataBinding.getBinding(childAt2);
                    if (tunnelDetailPeerBinding2 != null) {
                        TextView textView = tunnelDetailPeerBinding2.latestHandshakeLabel;
                        TextView textView2 = tunnelDetailPeerBinding2.transferLabel;
                        TextView textView3 = tunnelDetailPeerBinding2.latestHandshakeText;
                        TextView textView4 = tunnelDetailPeerBinding2.transferText;
                        Peer peer = tunnelDetailPeerBinding2.mItem;
                        Intrinsics.checkNotNull(peer);
                        Statistics.PeerStats peerStats = (Statistics.PeerStats) statistics.stats.get(peer.publicKey);
                        if (peerStats != null) {
                            long j2 = peerStats.txBytes;
                            j = 0;
                            long j3 = peerStats.rxBytes;
                            if (j3 != 0 || j2 != 0) {
                                textView4.setText(tunnelDetailFragment.getString(R.string.transfer_rx_tx, QuantityFormatter.formatBytes(j3), QuantityFormatter.formatBytes(j2)));
                                textView2.setVisibility(0);
                                textView4.setVisibility(0);
                                if (peerStats != null) {
                                    long j4 = peerStats.latestHandshakeEpochMillis;
                                    if (j4 != j) {
                                        textView3.setText(QuantityFormatter.formatEpochAgo(j4));
                                        textView.setVisibility(0);
                                        textView3.setVisibility(0);
                                    }
                                }
                                textView.setVisibility(8);
                                textView3.setVisibility(8);
                            }
                        } else {
                            j = 0;
                        }
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        if (peerStats != null) {
                        }
                        textView.setVisibility(8);
                        textView3.setVisibility(8);
                    }
                }
                return Unit.INSTANCE;
            }
        }
        tunnelDetailFragment$updateStats$1 = new TunnelDetailFragment$updateStats$1(tunnelDetailFragment, continuationImpl);
        Object obj2 = tunnelDetailFragment$updateStats$1.result;
        i = tunnelDetailFragment$updateStats$1.label;
        if (i == 0) {
        }
        Statistics statistics2 = (Statistics) obj2;
        childCount2 = tunnelDetailFragmentBinding.peersLayout.getChildCount();
        while (i2 < childCount2) {
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.core.view.MenuProvider
    public final void onCreateMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(menuInflater, "menuInflater");
        menuInflater.inflate(R.menu.tunnel_detail, menu);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i = TunnelDetailFragmentBinding.$r8$clinit;
        TunnelDetailFragmentBinding tunnelDetailFragmentBinding = (TunnelDetailFragmentBinding) DataBindingUtil.inflate(R.layout.tunnel_detail_fragment, inflater, viewGroup);
        this.binding = tunnelDetailFragmentBinding;
        if (tunnelDetailFragmentBinding != null) {
            tunnelDetailFragmentBinding.executePendingBindings();
        }
        TunnelDetailFragmentBinding tunnelDetailFragmentBinding2 = this.binding;
        if (tunnelDetailFragmentBinding2 != null) {
            return tunnelDetailFragmentBinding2.mRoot;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.binding = null;
        this.mCalled = true;
    }

    @Override // androidx.core.view.MenuProvider
    public final boolean onMenuItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        this.mCalled = true;
        this.timerActive = true;
        AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, new TunnelDetailFragment$onResume$1(this, null, 0), 3);
    }

    @Override // com.portal.wg.lite.fragment.BaseFragment
    public final void onSelectedTunnelChanged(ObservableTunnel observableTunnel, ObservableTunnel observableTunnel2) {
        TunnelDetailFragmentBinding tunnelDetailFragmentBinding = this.binding;
        if (tunnelDetailFragmentBinding == null) {
            return;
        }
        tunnelDetailFragmentBinding.setTunnel(observableTunnel2);
        Continuation continuation = null;
        if (observableTunnel2 == null) {
            tunnelDetailFragmentBinding.setConfig(null);
        } else {
            AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, new TunnelManager$onCreate$1(tunnelDetailFragmentBinding, observableTunnel2, continuation, 3), 3);
        }
        this.lastState = Tunnel.State.TOGGLE;
        AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, new TunnelDetailFragment$onResume$1(this, continuation, 1), 3);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        this.timerActive = false;
        this.mCalled = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        requireActivity().addMenuProvider(this, getViewLifecycleOwner());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewStateRestored(Bundle bundle) {
        TunnelDetailFragmentBinding tunnelDetailFragmentBinding = this.binding;
        if (tunnelDetailFragmentBinding == null) {
            return;
        }
        tunnelDetailFragmentBinding.setFragment(this);
        onSelectedTunnelChanged(null, getSelectedTunnel());
        this.mCalled = true;
    }
}
