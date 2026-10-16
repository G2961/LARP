package com.portal.wg.lite.databinding;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.ActionMode;
import androidx.core.view.MenuHostHelper;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.portal.wg.lite.activity.BaseActivity;
import com.portal.wg.lite.fragment.TunnelListFragment;
import com.portal.wg.lite.fragment.TunnelListFragment$onViewStateRestored$2;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.widget.MultiselectableRelativeLayout;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ObservableKeyedRecyclerViewAdapter extends ActionMode {
    public final ViewDataBinding.WeakListListener callback = new ViewDataBinding.WeakListListener(this);
    public final int layoutId;
    public final LayoutInflater layoutInflater;
    public ObservableKeyedArrayList list;
    public TunnelListFragment$onViewStateRestored$2 rowConfigurationHandler;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class ViewHolder extends RecyclerView.ViewHolder {
        public final ViewDataBinding binding;

        public ViewHolder(ViewDataBinding viewDataBinding) {
            super(viewDataBinding.mRoot);
            this.binding = viewDataBinding;
        }
    }

    public ObservableKeyedRecyclerViewAdapter(Context context, int i, ObservableKeyedArrayList observableKeyedArrayList) {
        this.layoutId = i;
        LayoutInflater from = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(from, "from(...)");
        this.layoutInflater = from;
        setList(observableKeyedArrayList);
    }

    public final Keyed getItem(int i) {
        ObservableKeyedArrayList observableKeyedArrayList;
        ObservableKeyedArrayList observableKeyedArrayList2 = this.list;
        if (observableKeyedArrayList2 != null && i >= 0) {
            Intrinsics.checkNotNull(observableKeyedArrayList2);
            if (i < observableKeyedArrayList2.size() && (observableKeyedArrayList = this.list) != null) {
                return (Keyed) observableKeyedArrayList.get(i);
            }
        }
        return null;
    }

    @Override // androidx.appcompat.view.ActionMode
    public final int getItemCount() {
        ObservableKeyedArrayList observableKeyedArrayList = this.list;
        if (observableKeyedArrayList != null) {
            return observableKeyedArrayList.size();
        }
        return 0;
    }

    @Override // androidx.appcompat.view.ActionMode
    public final long getItemId(int i) {
        String str;
        int i2;
        Keyed item = getItem(i);
        if (item != null) {
            str = item.getKey();
        } else {
            str = null;
        }
        if (str != null) {
            i2 = str.hashCode();
        } else {
            i2 = -1;
        }
        return i2;
    }

    @Override // androidx.appcompat.view.ActionMode
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        String str;
        Keyed item;
        TunnelListFragment$onViewStateRestored$2 tunnelListFragment$onViewStateRestored$2;
        ViewDataBinding viewDataBinding = ((ViewHolder) viewHolder).binding;
        viewDataBinding.setVariable(5, this.list);
        Keyed item2 = getItem(i);
        if (item2 != null) {
            str = item2.getKey();
        } else {
            str = null;
        }
        viewDataBinding.setVariable(26, str);
        viewDataBinding.setVariable(22, getItem(i));
        viewDataBinding.executePendingBindings();
        if (this.rowConfigurationHandler != null && (item = getItem(i)) != null && (tunnelListFragment$onViewStateRestored$2 = this.rowConfigurationHandler) != null) {
            TunnelListItemBinding tunnelListItemBinding = (TunnelListItemBinding) viewDataBinding;
            final ObservableTunnel observableTunnel = (ObservableTunnel) item;
            final TunnelListFragment tunnelListFragment = tunnelListFragment$onViewStateRestored$2.this$0;
            tunnelListItemBinding.setFragment(tunnelListFragment);
            View view = tunnelListItemBinding.mRoot;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.portal.wg.lite.fragment.TunnelListFragment$onViewStateRestored$2$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BaseActivity baseActivity;
                    TunnelListFragment tunnelListFragment2 = TunnelListFragment.this;
                    if (tunnelListFragment2.actionMode == null) {
                        AppCompatActivity activity = tunnelListFragment2.getActivity();
                        if (activity instanceof BaseActivity) {
                            baseActivity = (BaseActivity) activity;
                        } else {
                            baseActivity = null;
                        }
                        if (baseActivity != null) {
                            baseActivity.setSelectedTunnel(observableTunnel);
                            return;
                        }
                        return;
                    }
                    MenuHostHelper menuHostHelper = tunnelListFragment2.actionModeListener;
                    HashSet hashSet = (HashSet) menuHostHelper.mOnInvalidateMenuCallback;
                    menuHostHelper.setItemChecked(i, !hashSet.contains(Integer.valueOf(r1)));
                }
            });
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.portal.wg.lite.fragment.TunnelListFragment$onViewStateRestored$2$$ExternalSyntheticLambda1
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    MenuHostHelper menuHostHelper = TunnelListFragment.this.actionModeListener;
                    HashSet hashSet = (HashSet) menuHostHelper.mOnInvalidateMenuCallback;
                    menuHostHelper.setItemChecked(i, !hashSet.contains(Integer.valueOf(r1)));
                    return true;
                }
            });
            if (tunnelListFragment.actionMode != null) {
                MultiselectableRelativeLayout multiselectableRelativeLayout = (MultiselectableRelativeLayout) view;
                boolean contains = ((HashSet) tunnelListFragment.actionModeListener.mOnInvalidateMenuCallback).contains(Integer.valueOf(i));
                if (!multiselectableRelativeLayout.multiselected) {
                    multiselectableRelativeLayout.multiselected = true;
                    multiselectableRelativeLayout.refreshDrawableState();
                }
                multiselectableRelativeLayout.setActivated(contains);
                return;
            }
            MultiselectableRelativeLayout multiselectableRelativeLayout2 = (MultiselectableRelativeLayout) view;
            boolean areEqual = Intrinsics.areEqual(tunnelListFragment.getSelectedTunnel(), observableTunnel);
            if (multiselectableRelativeLayout2.multiselected) {
                multiselectableRelativeLayout2.multiselected = false;
                multiselectableRelativeLayout2.refreshDrawableState();
            }
            multiselectableRelativeLayout2.setActivated(areEqual);
        }
    }

    @Override // androidx.appcompat.view.ActionMode
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ViewDataBinding inflate = DataBindingUtil.inflate(this.layoutId, this.layoutInflater, viewGroup);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(inflate);
    }

    public final void setList(ObservableKeyedArrayList observableKeyedArrayList) {
        ObservableKeyedArrayList observableKeyedArrayList2 = this.list;
        ViewDataBinding.WeakListListener weakListListener = this.callback;
        if (observableKeyedArrayList2 != null) {
            observableKeyedArrayList2.removeOnListChangedCallback(weakListListener);
        }
        this.list = observableKeyedArrayList;
        if (observableKeyedArrayList != null) {
            observableKeyedArrayList.addOnListChangedCallback(weakListListener);
        }
        ((RecyclerView.AdapterDataObservable) this.mTag).notifyChanged();
    }
}
