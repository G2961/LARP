package com.portal.wg.lite.databinding;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.portal.wg.lite.fragment.TunnelListFragment$onViewStateRestored$2;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class TunnelListFragmentBinding extends ViewDataBinding {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final FloatingActionButton createFab;
    public TunnelListFragment$onViewStateRestored$2 mRowConfigurationHandler;
    public ObservableKeyedArrayList mTunnels;
    public final CoordinatorLayout mainContainer;
    public final RecyclerView tunnelList;
    public final ExtendedFloatingActionButton warpFab;

    public TunnelListFragmentBinding(View view, FloatingActionButton floatingActionButton, CoordinatorLayout coordinatorLayout, RecyclerView recyclerView, ExtendedFloatingActionButton extendedFloatingActionButton) {
        super(null, view, 1);
        this.createFab = floatingActionButton;
        this.mainContainer = coordinatorLayout;
        this.tunnelList = recyclerView;
        this.warpFab = extendedFloatingActionButton;
    }

    public abstract void setRowConfigurationHandler(TunnelListFragment$onViewStateRestored$2 tunnelListFragment$onViewStateRestored$2);

    public abstract void setTunnels(ObservableKeyedArrayList observableKeyedArrayList);
}
