package com.portal.wg.lite.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import com.portal.wg.lite.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ItemChangeListener {
    public final ViewDataBinding.WeakListListener callback;
    public final ViewGroup container;
    public final Fragment fragment;
    public final LayoutInflater layoutInflater;
    public ObservableList list;

    public ItemChangeListener(ViewGroup container, Fragment fragment) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.container = container;
        this.fragment = fragment;
        this.callback = new ViewDataBinding.WeakListListener(this);
        LayoutInflater from = LayoutInflater.from(container.getContext());
        Intrinsics.checkNotNullExpressionValue(from, "from(...)");
        this.layoutInflater = from;
    }

    public static final View access$getView(ItemChangeListener itemChangeListener, int i, View view) {
        ViewDataBinding viewDataBinding;
        if (view != null) {
            DataBinderMapperImpl dataBinderMapperImpl = DataBindingUtil.sMapper;
            viewDataBinding = ViewDataBinding.getBinding(view);
        } else {
            viewDataBinding = null;
        }
        if (viewDataBinding == null) {
            viewDataBinding = DataBindingUtil.inflate(R.layout.tunnel_editor_peer, itemChangeListener.layoutInflater, itemChangeListener.container);
        }
        if (itemChangeListener.list != null) {
            Intrinsics.checkNotNull(viewDataBinding);
            viewDataBinding.setVariable(5, itemChangeListener.list);
            ObservableList observableList = itemChangeListener.list;
            Intrinsics.checkNotNull(observableList);
            viewDataBinding.setVariable(22, observableList.get(i));
            viewDataBinding.setVariable(16, itemChangeListener.fragment);
            viewDataBinding.executePendingBindings();
            View view2 = viewDataBinding.mRoot;
            Intrinsics.checkNotNullExpressionValue(view2, "getRoot(...)");
            return view2;
        }
        throw new IllegalArgumentException("Trying to get a view while list is still null");
    }

    public final void setList(ObservableList observableList) {
        ObservableList observableList2 = this.list;
        ViewDataBinding.WeakListListener weakListListener = this.callback;
        if (observableList2 != null) {
            ((ObservableArrayList) observableList2).removeOnListChangedCallback(weakListListener);
        }
        this.list = observableList;
        if (observableList != null) {
            Intrinsics.checkNotNull(observableList);
            ((ObservableArrayList) observableList).addOnListChangedCallback(weakListListener);
            ObservableList observableList3 = this.list;
            Intrinsics.checkNotNull(observableList3);
            weakListListener.onChanged(observableList3);
            return;
        }
        this.container.removeAllViews();
    }
}
