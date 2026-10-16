package com.portal.wg.lite.fragment;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.inputmethod.InputConnectionCompat$$ExternalSyntheticLambda0;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.journeyapps.barcodescanner.ScanContract;
import com.portal.wg.lite.activity.BaseActivity;
import com.portal.wg.lite.databinding.TunnelDetailFragmentBinding;
import com.portal.wg.lite.databinding.TunnelListItemBinding;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.model.TunnelManager$delete$2;
import com.portal.wg.lite.widget.ToggleSwitch;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class BaseFragment extends Fragment {
    public ObservableTunnel pendingTunnel;
    public Boolean pendingTunnelUp;
    public final Fragment.AnonymousClass10 permissionActivityResultLauncher = (Fragment.AnonymousClass10) registerForActivityResult(new InputConnectionCompat$$ExternalSyntheticLambda0(6, this), new ScanContract(4));

    public final ObservableTunnel getSelectedTunnel() {
        BaseActivity baseActivity;
        AppCompatActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity;
        } else {
            baseActivity = null;
        }
        if (baseActivity == null) {
            return null;
        }
        return baseActivity.selectedTunnel;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        BaseActivity baseActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        AppCompatActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null) {
            baseActivity.selectionChangeRegistry.add(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        BaseActivity baseActivity;
        AppCompatActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null) {
            baseActivity.selectionChangeRegistry.remove(this);
        }
        this.mCalled = true;
    }

    public abstract void onSelectedTunnelChanged(ObservableTunnel observableTunnel, ObservableTunnel observableTunnel2);

    public final void setTunnelState(ToggleSwitch toggleSwitch, boolean z) {
        ViewDataBinding viewDataBinding;
        ObservableTunnel observableTunnel;
        AppCompatActivity activity;
        DataBinderMapperImpl dataBinderMapperImpl = DataBindingUtil.sMapper;
        View view = toggleSwitch;
        while (view != null) {
            viewDataBinding = ViewDataBinding.getBinding(view);
            if (viewDataBinding != null) {
                break;
            }
            Object tag = view.getTag();
            if (tag instanceof String) {
                String str = (String) tag;
                if (str.startsWith("layout") && str.endsWith("_0")) {
                    char charAt = str.charAt(6);
                    int indexOf = str.indexOf(47, 7);
                    if (charAt == '/') {
                        if (indexOf == -1) {
                            break;
                        }
                    } else if (charAt == '-' && indexOf != -1 && str.indexOf(47, indexOf + 1) == -1) {
                        break;
                    }
                }
            }
            Object parent = view.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
        }
        viewDataBinding = null;
        if (viewDataBinding instanceof TunnelDetailFragmentBinding) {
            observableTunnel = ((TunnelDetailFragmentBinding) viewDataBinding).mTunnel;
        } else if (viewDataBinding instanceof TunnelListItemBinding) {
            observableTunnel = ((TunnelListItemBinding) viewDataBinding).mItem;
        } else {
            return;
        }
        ObservableTunnel observableTunnel2 = observableTunnel;
        if (observableTunnel2 != null && (activity = getActivity()) != null) {
            AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity), null, new TunnelManager$delete$2(activity, this, observableTunnel2, z, toggleSwitch, null), 3);
        }
    }
}
