package com.portal.wg.lite.databinding;

import android.view.View;
import android.widget.ProgressBar;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class AppListDialogFragmentBinding extends ViewDataBinding {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final RecyclerView appList;
    public ObservableKeyedArrayList mAppData;
    public final ProgressBar progressBar;
    public final TabLayout tabs;

    public AppListDialogFragmentBinding(View view, RecyclerView recyclerView, ProgressBar progressBar, TabLayout tabLayout) {
        super(null, view, 1);
        this.appList = recyclerView;
        this.progressBar = progressBar;
        this.tabs = tabLayout;
    }

    public abstract void setAppData(ObservableKeyedArrayList observableKeyedArrayList);
}
