package com.portal.wg.lite.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.widget.TextView;
import androidx.fragment.app.FragmentKt;
import com.portal.wg.lite.R;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.fragment.TunnelListFragment;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.widget.ToggleSwitch;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.SafeFlow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelListItemBindingImpl extends TunnelListItemBinding {
    public static final SparseIntArray sViewsWithIds;
    public long mDirtyFlags;
    public SafeFlow mFragmentSetTunnelStateComPortalWgLiteWidgetToggleSwitchOnBeforeCheckedChangeListener;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tunnel_info_layout, 4);
        sparseIntArray.put(R.id.tunnel_stats, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.ViewDataBinding
    public final void executeBindings() {
        long j;
        long j2;
        long j3;
        String str;
        boolean z;
        int i;
        int i2;
        Tunnel.State state;
        ObservableTunnel.ConnectionStatus connectionStatus;
        boolean z2;
        boolean z3;
        int i3;
        Resources resources;
        int i4;
        long j4;
        long j5;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ObservableTunnel observableTunnel = this.mItem;
        TunnelListFragment tunnelListFragment = this.mFragment;
        String str2 = this.mKey;
        SafeFlow safeFlow = null;
        int i5 = 0;
        if ((113 & j) != 0) {
            long j6 = j & 81;
            j2 = 0;
            if (j6 != 0) {
                if (observableTunnel != null) {
                    connectionStatus = observableTunnel.connectionStatus;
                } else {
                    connectionStatus = null;
                }
                if (connectionStatus == ObservableTunnel.ConnectionStatus.DISCONNECTED) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                j3 = 97;
                if (connectionStatus == ObservableTunnel.ConnectionStatus.CONNECTED) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (j6 != 0) {
                    if (z2) {
                        j5 = 256;
                    } else {
                        j5 = 128;
                    }
                    j |= j5;
                }
                if ((j & 81) != 0) {
                    if (z3) {
                        j4 = 5120;
                    } else {
                        j4 = 2560;
                    }
                    j |= j4;
                }
                if (z2) {
                    i2 = 8;
                } else {
                    i2 = 0;
                }
                TextView textView = this.tunnelStatus;
                if (z3) {
                    i3 = R.color.tunnel_status_connected;
                } else {
                    i3 = R.color.tunnel_status_connecting;
                }
                i = textView.getContext().getColor(i3);
                if (z3) {
                    resources = this.tunnelStatus.getResources();
                    i4 = R.string.tunnel_status_connected;
                } else {
                    resources = this.tunnelStatus.getResources();
                    i4 = R.string.tunnel_status_connecting;
                }
                str = resources.getString(i4);
            } else {
                j3 = 97;
                str = null;
                i2 = 0;
                i = 0;
            }
            if ((j & j3) != 0) {
                if (observableTunnel != null) {
                    state = observableTunnel.state;
                } else {
                    state = null;
                }
                if (state == Tunnel.State.UP) {
                    i5 = 1;
                }
            }
            z = i5;
            i5 = i2;
        } else {
            j2 = 0;
            j3 = 97;
            str = null;
            z = 0;
            i = 0;
        }
        long j7 = 68 & j;
        if (j7 != j2 && tunnelListFragment != null) {
            SafeFlow safeFlow2 = this.mFragmentSetTunnelStateComPortalWgLiteWidgetToggleSwitchOnBeforeCheckedChangeListener;
            if (safeFlow2 == null) {
                safeFlow2 = new SafeFlow(10);
                this.mFragmentSetTunnelStateComPortalWgLiteWidgetToggleSwitchOnBeforeCheckedChangeListener = safeFlow2;
            }
            safeFlow = safeFlow2;
            safeFlow.block = tunnelListFragment;
        }
        if ((72 & j) != j2) {
            FragmentKt.setText(this.tunnelName, str2);
        }
        if ((j & 81) != j2) {
            FragmentKt.setText(this.tunnelStatus, str);
            this.tunnelStatus.setTextColor(i);
            this.tunnelStatus.setVisibility(i5);
        }
        if ((j & j3) != j2) {
            ToggleSwitch view = this.tunnelSwitch;
            Intrinsics.checkNotNullParameter(view, "view");
            view.setCheckedInternal(z);
        }
        if (j7 != j2) {
            ToggleSwitch view2 = this.tunnelSwitch;
            Intrinsics.checkNotNullParameter(view2, "view");
            view2.listener = safeFlow;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean onFieldChange(int i, int i2, Object obj) {
        if (i != 0) {
            if (i == 1) {
                if (i2 == 0) {
                    synchronized (this) {
                        this.mDirtyFlags |= 2;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        if (i2 == 0) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i2 == 7) {
            synchronized (this) {
                this.mDirtyFlags |= 16;
            }
            return true;
        }
        if (i2 == 44) {
            synchronized (this) {
                this.mDirtyFlags |= 32;
            }
            return true;
        }
        return false;
    }

    @Override // com.portal.wg.lite.databinding.TunnelListItemBinding
    public final void setFragment(TunnelListFragment tunnelListFragment) {
        this.mFragment = tunnelListFragment;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(16);
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean setVariable(int i, Object obj) {
        if (22 == i) {
            ObservableTunnel observableTunnel = (ObservableTunnel) obj;
            updateRegistration(0, observableTunnel);
            this.mItem = observableTunnel;
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            notifyPropertyChanged(22);
            requestRebind();
            return true;
        }
        if (16 == i) {
            setFragment((TunnelListFragment) obj);
            return true;
        }
        if (26 == i) {
            this.mKey = (String) obj;
            synchronized (this) {
                this.mDirtyFlags |= 8;
            }
            notifyPropertyChanged(26);
            requestRebind();
            return true;
        }
        if (5 != i) {
            return false;
        }
        return true;
    }
}
