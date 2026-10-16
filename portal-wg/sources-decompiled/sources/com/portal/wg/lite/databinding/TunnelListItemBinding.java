package com.portal.wg.lite.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import com.portal.wg.lite.fragment.TunnelListFragment;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.widget.MultiselectableRelativeLayout;
import com.portal.wg.lite.widget.ToggleSwitch;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class TunnelListItemBinding extends ViewDataBinding {
    public TunnelListFragment mFragment;
    public ObservableTunnel mItem;
    public String mKey;
    public final MultiselectableRelativeLayout tunnelListItem;
    public final TextView tunnelName;
    public final TextView tunnelStatus;
    public final ToggleSwitch tunnelSwitch;

    public TunnelListItemBinding(View view, MultiselectableRelativeLayout multiselectableRelativeLayout, TextView textView, TextView textView2, ToggleSwitch toggleSwitch) {
        super(null, view, 2);
        this.tunnelListItem = multiselectableRelativeLayout;
        this.tunnelName = textView;
        this.tunnelStatus = textView2;
        this.tunnelSwitch = toggleSwitch;
    }

    public abstract void setFragment(TunnelListFragment tunnelListFragment);
}
