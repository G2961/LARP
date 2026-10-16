package com.portal.wg.lite.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import com.portal.wg.lite.R;
import kotlin.ResultKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class AppListDialogFragmentBindingImpl extends AppListDialogFragmentBinding {
    public static final SparseIntArray sViewsWithIds;
    public long mDirtyFlags;
    public int mOldAndroidLayoutAppListItem;
    public ObservableKeyedArrayList mOldAppData;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tabs, 3);
        sparseIntArray.put(R.id.btn_cancel, 4);
        sparseIntArray.put(R.id.btn_toggle_all, 5);
        sparseIntArray.put(R.id.btn_confirm, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AppListDialogFragmentBindingImpl(View view) {
        super(view, r1, (ProgressBar) r0[1], (TabLayout) r0[3]);
        Object[] mapBindings = ViewDataBinding.mapBindings(view, 7, sViewsWithIds);
        RecyclerView recyclerView = (RecyclerView) mapBindings[2];
        this.mDirtyFlags = -1L;
        this.appList.setTag(null);
        ((LinearLayout) mapBindings[0]).setTag(null);
        this.progressBar.setTag(null);
        setRootTag(view);
        synchronized (this) {
            this.mDirtyFlags = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void executeBindings() {
        long j;
        boolean z;
        long j2;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ObservableKeyedArrayList observableKeyedArrayList = this.mAppData;
        long j3 = j & 5;
        int i = 0;
        if (j3 != 0) {
            if (observableKeyedArrayList != null) {
                z = observableKeyedArrayList.isEmpty();
            } else {
                z = false;
            }
            if (j3 != 0) {
                if (z) {
                    j2 = 16;
                } else {
                    j2 = 8;
                }
                j |= j2;
            }
            if (!z) {
                i = 8;
            }
        }
        int i2 = i;
        long j4 = j & 5;
        if (j4 != 0) {
            ResultKt.setItems(this.appList, this.mOldAppData, this.mOldAndroidLayoutAppListItem, observableKeyedArrayList, R.layout.app_list_item, null);
            this.progressBar.setVisibility(i2);
        }
        if (j4 != 0) {
            this.mOldAppData = observableKeyedArrayList;
            this.mOldAndroidLayoutAppListItem = R.layout.app_list_item;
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

    @Override // com.portal.wg.lite.databinding.AppListDialogFragmentBinding
    public final void setAppData(ObservableKeyedArrayList observableKeyedArrayList) {
        updateRegistration(0, observableKeyedArrayList);
        this.mAppData = observableKeyedArrayList;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(4);
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean setVariable(int i, Object obj) {
        if (16 == i) {
            return true;
        }
        if (4 == i) {
            setAppData((ObservableKeyedArrayList) obj);
            return true;
        }
        return false;
    }
}
