package com.portal.wg.lite.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.portal.wg.lite.R;
import com.portal.wg.lite.fragment.TunnelListFragment$onViewStateRestored$2;
import kotlin.ResultKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelListFragmentBindingImpl extends TunnelListFragmentBinding {
    public static final SparseIntArray sViewsWithIds;
    public long mDirtyFlags;
    public int mOldAndroidLayoutTunnelListItem;
    public ObservableKeyedArrayList mOldTunnels;
    public final LinearLayout mboundView2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.matrix_rain, 3);
        sparseIntArray.put(R.id.logo_placeholder, 4);
        sparseIntArray.put(R.id.warp_fab, 5);
        sparseIntArray.put(R.id.create_fab, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TunnelListFragmentBindingImpl(View view) {
        super(view, r4, r5, (RecyclerView) r0[1], (ExtendedFloatingActionButton) r0[5]);
        Object[] mapBindings = ViewDataBinding.mapBindings(view, 7, sViewsWithIds);
        FloatingActionButton floatingActionButton = (FloatingActionButton) mapBindings[6];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) mapBindings[0];
        this.mDirtyFlags = -1L;
        this.mainContainer.setTag(null);
        LinearLayout linearLayout = (LinearLayout) mapBindings[2];
        this.mboundView2 = linearLayout;
        linearLayout.setTag(null);
        this.tunnelList.setTag(null);
        setRootTag(view);
        synchronized (this) {
            this.mDirtyFlags = 8L;
        }
        requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void executeBindings() {
        long j;
        int i;
        int i2;
        long j2;
        int i3;
        boolean z;
        boolean z2;
        long j3;
        long j4;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ObservableKeyedArrayList observableKeyedArrayList = this.mTunnels;
        TunnelListFragment$onViewStateRestored$2 tunnelListFragment$onViewStateRestored$2 = this.mRowConfigurationHandler;
        int i4 = 1;
        if ((j & 13) != 0) {
            long j5 = j & 9;
            if (j5 != 0) {
                if (observableKeyedArrayList != null) {
                    i3 = observableKeyedArrayList.size();
                } else {
                    i3 = 0;
                }
                if (i3 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i3 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (j5 != 0) {
                    if (z) {
                        j4 = 128;
                    } else {
                        j4 = 64;
                    }
                    j |= j4;
                }
                if ((j & 9) != 0) {
                    if (z2) {
                        j3 = 32;
                    } else {
                        j3 = 16;
                    }
                    j |= j3;
                }
                i = 8;
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                if (z2) {
                    i = 0;
                }
                if ((9 & j) != 0) {
                    this.mboundView2.setVisibility(i);
                    this.tunnelList.setVisibility(i2);
                }
                if ((8 & j) != 0) {
                    RecyclerView recyclerView = this.tunnelList;
                    float dimension = recyclerView.getResources().getDimension(R.dimen.design_fab_size_normal) * 1.1f;
                    int i5 = (int) (0.5f + dimension);
                    if (i5 != 0) {
                        i4 = i5;
                    } else if (dimension == 0.0f) {
                        i4 = 0;
                    } else if (dimension <= 0.0f) {
                        i4 = -1;
                    }
                    recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), i4);
                }
                j2 = j & 13;
                if (j2 != 0) {
                    ResultKt.setItems(this.tunnelList, this.mOldTunnels, this.mOldAndroidLayoutTunnelListItem, observableKeyedArrayList, R.layout.tunnel_list_item, tunnelListFragment$onViewStateRestored$2);
                }
                if (j2 == 0) {
                    this.mOldTunnels = observableKeyedArrayList;
                    this.mOldAndroidLayoutTunnelListItem = R.layout.tunnel_list_item;
                    return;
                }
                return;
            }
        }
        i = 0;
        i2 = 0;
        if ((9 & j) != 0) {
        }
        if ((8 & j) != 0) {
        }
        j2 = j & 13;
        if (j2 != 0) {
        }
        if (j2 == 0) {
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
        if (i == 0) {
            if (i2 == 0) {
                synchronized (this) {
                    this.mDirtyFlags |= 1;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.portal.wg.lite.databinding.TunnelListFragmentBinding
    public final void setRowConfigurationHandler(TunnelListFragment$onViewStateRestored$2 tunnelListFragment$onViewStateRestored$2) {
        this.mRowConfigurationHandler = tunnelListFragment$onViewStateRestored$2;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(37);
        requestRebind();
    }

    @Override // com.portal.wg.lite.databinding.TunnelListFragmentBinding
    public final void setTunnels(ObservableKeyedArrayList observableKeyedArrayList) {
        updateRegistration(0, observableKeyedArrayList);
        this.mTunnels = observableKeyedArrayList;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(50);
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean setVariable(int i, Object obj) {
        if (16 == i) {
            return true;
        }
        if (50 == i) {
            setTunnels((ObservableKeyedArrayList) obj);
            return true;
        }
        if (37 == i) {
            setRowConfigurationHandler((TunnelListFragment$onViewStateRestored$2) obj);
            return true;
        }
        return false;
    }
}
