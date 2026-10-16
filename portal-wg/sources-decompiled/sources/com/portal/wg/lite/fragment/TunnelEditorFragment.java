package com.portal.wg.lite.fragment;

import android.content.Context;
import android.content.RestrictionsManager;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.os.BundleCompat$Api33Impl;
import androidx.core.view.MenuProvider;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentKt;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputLayout;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.Application$onCreate$4;
import com.portal.wg.lite.R;
import com.portal.wg.lite.activity.BaseActivity;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.config.Config;
import com.portal.wg.lite.databinding.TunnelEditorFragmentBinding;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.model.TunnelManager$onCreate$1;
import com.portal.wg.lite.util.AdminKnobs;
import com.portal.wg.lite.util.BiometricAuthenticator$Result;
import com.portal.wg.lite.util.ErrorMessages;
import com.portal.wg.lite.viewmodel.ConfigProxy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelEditorFragment extends BaseFragment implements MenuProvider {
    public TunnelEditorFragmentBinding binding;
    public boolean haveShownKeys;
    public boolean showingAuthenticator;
    public ObservableTunnel tunnel;

    public static final void access$onTunnelCreated(TunnelEditorFragment tunnelEditorFragment, ObservableTunnel observableTunnel, Throwable th) {
        Context activity = tunnelEditorFragment.getActivity();
        if (activity == null) {
            String str = Application.USER_AGENT;
            activity = ResultKt.get();
        }
        if (th == null) {
            tunnelEditorFragment.tunnel = observableTunnel;
            Intrinsics.checkNotNull(observableTunnel);
            String string = activity.getString(R.string.tunnel_create_success, observableTunnel.name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Log.d("AmneziaWG/TunnelEditorFragment", string);
            Toast.makeText(activity, string, 0).show();
            tunnelEditorFragment.onFinished();
            return;
        }
        String string2 = activity.getString(R.string.tunnel_create_error, ErrorMessages.get(th));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Log.e("AmneziaWG/TunnelEditorFragment", string2, th);
        TunnelEditorFragmentBinding tunnelEditorFragmentBinding = tunnelEditorFragment.binding;
        if (tunnelEditorFragmentBinding != null) {
            Snackbar.make(tunnelEditorFragmentBinding.mainContainer, string2, 0).show();
        } else {
            Toast.makeText(activity, string2, 0).show();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(8:5|6|7|(1:(2:10|11)(2:18|19))(4:20|(1:22)|23|(4:25|26|27|(1:29))(4:30|(1:32)(1:33)|14|15))|12|13|14|15))|36|6|7|(0)(0)|12|13|14|15) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0027, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0083, code lost:
    
        r5.onConfigSaved(r6, r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$onTunnelRenamed(TunnelEditorFragment tunnelEditorFragment, ObservableTunnel observableTunnel, Config config, Throwable th, ContinuationImpl continuationImpl) {
        TunnelEditorFragment$onTunnelRenamed$1 tunnelEditorFragment$onTunnelRenamed$1;
        int i;
        if (continuationImpl instanceof TunnelEditorFragment$onTunnelRenamed$1) {
            tunnelEditorFragment$onTunnelRenamed$1 = (TunnelEditorFragment$onTunnelRenamed$1) continuationImpl;
            int i2 = tunnelEditorFragment$onTunnelRenamed$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tunnelEditorFragment$onTunnelRenamed$1.label = i2 - Integer.MIN_VALUE;
                Object obj = tunnelEditorFragment$onTunnelRenamed$1.result;
                i = tunnelEditorFragment$onTunnelRenamed$1.label;
                if (i == 0) {
                    if (i == 1) {
                        observableTunnel = tunnelEditorFragment$onTunnelRenamed$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    Context activity = tunnelEditorFragment.getActivity();
                    if (activity == null) {
                        String str = Application.USER_AGENT;
                        activity = ResultKt.get();
                    }
                    if (th == null) {
                        String string = activity.getString(R.string.tunnel_rename_success, observableTunnel.name);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        Log.d("AmneziaWG/TunnelEditorFragment", string);
                        ObservableTunnel observableTunnel2 = tunnelEditorFragment.tunnel;
                        Intrinsics.checkNotNull(observableTunnel2);
                        Log.d("AmneziaWG/TunnelEditorFragment", "Attempting to save config of renamed tunnel " + observableTunnel2.name);
                        tunnelEditorFragment$onTunnelRenamed$1.L$0 = observableTunnel;
                        tunnelEditorFragment$onTunnelRenamed$1.label = 1;
                        Object configAsync = observableTunnel.setConfigAsync(config, tunnelEditorFragment$onTunnelRenamed$1);
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (configAsync == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        String string2 = activity.getString(R.string.tunnel_rename_error, ErrorMessages.get(th));
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        Log.e("AmneziaWG/TunnelEditorFragment", string2, th);
                        TunnelEditorFragmentBinding tunnelEditorFragmentBinding = tunnelEditorFragment.binding;
                        if (tunnelEditorFragmentBinding != null) {
                            Snackbar.make(tunnelEditorFragmentBinding.mainContainer, string2, 0).show();
                        } else {
                            Toast.makeText(activity, string2, 0).show();
                        }
                        return Unit.INSTANCE;
                    }
                }
                tunnelEditorFragment.onConfigSaved(observableTunnel, null);
                return Unit.INSTANCE;
            }
        }
        tunnelEditorFragment$onTunnelRenamed$1 = new TunnelEditorFragment$onTunnelRenamed$1(tunnelEditorFragment, continuationImpl);
        Object obj2 = tunnelEditorFragment$onTunnelRenamed$1.result;
        i = tunnelEditorFragment$onTunnelRenamed$1.label;
        if (i == 0) {
        }
        tunnelEditorFragment.onConfigSaved(observableTunnel, null);
        return Unit.INSTANCE;
    }

    public final void onConfigSaved(Tunnel tunnel, Throwable th) {
        Context activity = getActivity();
        if (activity == null) {
            String str = Application.USER_AGENT;
            activity = ResultKt.get();
        }
        if (th == null) {
            String string = activity.getString(R.string.config_save_success, ((ObservableTunnel) tunnel).name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Log.d("AmneziaWG/TunnelEditorFragment", string);
            Toast.makeText(activity, string, 0).show();
            onFinished();
            return;
        }
        String string2 = activity.getString(R.string.config_save_error, ((ObservableTunnel) tunnel).name, ErrorMessages.get(th));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Log.e("AmneziaWG/TunnelEditorFragment", string2, th);
        TunnelEditorFragmentBinding tunnelEditorFragmentBinding = this.binding;
        if (tunnelEditorFragmentBinding != null) {
            Snackbar.make(tunnelEditorFragmentBinding.mainContainer, string2, 0).show();
        } else {
            Toast.makeText(activity, string2, 0).show();
        }
    }

    @Override // androidx.core.view.MenuProvider
    public final void onCreateMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(menuInflater, "menuInflater");
        menuInflater.inflate(R.menu.config_editor, menu);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i = TunnelEditorFragmentBinding.$r8$clinit;
        TunnelEditorFragmentBinding tunnelEditorFragmentBinding = (TunnelEditorFragmentBinding) DataBindingUtil.inflate(R.layout.tunnel_editor_fragment, inflater, viewGroup);
        this.binding = tunnelEditorFragmentBinding;
        if (tunnelEditorFragmentBinding != null) {
            tunnelEditorFragmentBinding.executePendingBindings();
            TextInputLayout textInputLayout = tunnelEditorFragmentBinding.privateKeyTextLayout;
            TunnelListFragment$$ExternalSyntheticLambda2 tunnelListFragment$$ExternalSyntheticLambda2 = new TunnelListFragment$$ExternalSyntheticLambda2(5, tunnelEditorFragmentBinding);
            CheckableImageButton checkableImageButton = textInputLayout.endLayout.endIconView;
            checkableImageButton.setOnClickListener(tunnelListFragment$$ExternalSyntheticLambda2);
            FragmentKt.setIconClickable(checkableImageButton);
        }
        TunnelEditorFragmentBinding tunnelEditorFragmentBinding2 = this.binding;
        if (tunnelEditorFragmentBinding2 != null) {
            return tunnelEditorFragmentBinding2.mRoot;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        Window window;
        AppCompatActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.clearFlags(8192);
        }
        this.binding = null;
        this.mCalled = true;
    }

    public final void onFinished() {
        InputMethodManager inputMethodManager;
        AppCompatActivity activity = getActivity();
        if (activity != null) {
            View currentFocus = activity.getCurrentFocus();
            BaseActivity baseActivity = null;
            if (currentFocus != null) {
                Object systemService = activity.getSystemService("input_method");
                if (systemService instanceof InputMethodManager) {
                    inputMethodManager = (InputMethodManager) systemService;
                } else {
                    inputMethodManager = null;
                }
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
                }
            }
            getParentFragmentManager().popBackStackImmediate();
            if (!Intrinsics.areEqual(getSelectedTunnel(), this.tunnel)) {
                ObservableTunnel observableTunnel = this.tunnel;
                AppCompatActivity activity2 = getActivity();
                if (activity2 instanceof BaseActivity) {
                    baseActivity = (BaseActivity) activity2;
                }
                if (baseActivity != null) {
                    baseActivity.setSelectedTunnel(observableTunnel);
                }
            }
        }
    }

    public final void onKeyFocusChange(View view, boolean z) {
        final EditText editText;
        Window window;
        Bundle applicationRestrictions;
        Intrinsics.checkNotNullParameter(view, "view");
        if (z && !this.showingAuthenticator) {
            if (view instanceof EditText) {
                editText = (EditText) view;
            } else {
                editText = null;
            }
            if (editText != null && editText.getInputType() != 524432) {
                if (!this.haveShownKeys) {
                    Editable text = editText.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    if (text.length() > 0) {
                        RestrictionsManager restrictionsManager = AdminKnobs.restrictions;
                        boolean z2 = false;
                        if (restrictionsManager != null && (applicationRestrictions = restrictionsManager.getApplicationRestrictions()) != null) {
                            z2 = applicationRestrictions.getBoolean("disable_config_export", false);
                        }
                        if (!z2) {
                            this.showingAuthenticator = true;
                            ResultKt.authenticate(R.string.biometric_prompt_private_key_title, this, new Function1() { // from class: com.portal.wg.lite.fragment.TunnelEditorFragment$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    Window window2;
                                    BiometricAuthenticator$Result it = (BiometricAuthenticator$Result) obj;
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    TunnelEditorFragment tunnelEditorFragment = TunnelEditorFragment.this;
                                    tunnelEditorFragment.showingAuthenticator = false;
                                    if (!(it instanceof BiometricAuthenticator$Result.Success) && !(it instanceof BiometricAuthenticator$Result.HardwareUnavailableOrDisabled)) {
                                        if (it instanceof BiometricAuthenticator$Result.Failure) {
                                            TunnelEditorFragmentBinding tunnelEditorFragmentBinding = tunnelEditorFragment.binding;
                                            Intrinsics.checkNotNull(tunnelEditorFragmentBinding);
                                            Snackbar.make(tunnelEditorFragmentBinding.mainContainer, ((BiometricAuthenticator$Result.Failure) it).message, -1).show();
                                        } else if (!(it instanceof BiometricAuthenticator$Result.Cancelled)) {
                                            throw new RuntimeException();
                                        }
                                    } else {
                                        tunnelEditorFragment.haveShownKeys = true;
                                        AppCompatActivity activity = tunnelEditorFragment.getActivity();
                                        if (activity != null && (window2 = activity.getWindow()) != null) {
                                            window2.addFlags(8192);
                                        }
                                        editText.setInputType(524432);
                                    }
                                    return Unit.INSTANCE;
                                }
                            });
                            return;
                        }
                        return;
                    }
                }
                AppCompatActivity activity = getActivity();
                if (activity != null && (window = activity.getWindow()) != null) {
                    window.addFlags(8192);
                }
                editText.setInputType(524432);
            }
        }
    }

    @Override // androidx.core.view.MenuProvider
    public final boolean onMenuItemSelected(MenuItem menuItem) {
        TunnelEditorFragmentBinding tunnelEditorFragmentBinding;
        String str;
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        if (menuItem.getItemId() == R.id.menu_action_save && (tunnelEditorFragmentBinding = this.binding) != null) {
            try {
                ConfigProxy configProxy = tunnelEditorFragmentBinding.mConfig;
                Intrinsics.checkNotNull(configProxy);
                AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(requireActivity()), null, new TunnelManager$onCreate$1(this, configProxy.resolve(), (Continuation) null, 4), 3);
                return true;
            } catch (Throwable th) {
                String str2 = ErrorMessages.get(th);
                ObservableTunnel observableTunnel = this.tunnel;
                if (observableTunnel == null) {
                    TunnelEditorFragmentBinding tunnelEditorFragmentBinding2 = this.binding;
                    Intrinsics.checkNotNull(tunnelEditorFragmentBinding2);
                    str = tunnelEditorFragmentBinding2.mName;
                } else {
                    str = observableTunnel.name;
                }
                String string = getString(R.string.config_save_error, str, str2);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Log.e("AmneziaWG/TunnelEditorFragment", string, th);
                TunnelEditorFragmentBinding tunnelEditorFragmentBinding3 = this.binding;
                Intrinsics.checkNotNull(tunnelEditorFragmentBinding3);
                Snackbar.make(tunnelEditorFragmentBinding3.mainContainer, str2, 0).show();
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        String str;
        TunnelEditorFragmentBinding tunnelEditorFragmentBinding = this.binding;
        if (tunnelEditorFragmentBinding != null) {
            bundle.putParcelable("local_config", tunnelEditorFragmentBinding.mConfig);
        }
        ObservableTunnel observableTunnel = this.tunnel;
        if (observableTunnel == null) {
            str = null;
        } else {
            str = observableTunnel.name;
        }
        bundle.putString("original_name", str);
    }

    @Override // com.portal.wg.lite.fragment.BaseFragment
    public final void onSelectedTunnelChanged(ObservableTunnel observableTunnel, ObservableTunnel observableTunnel2) {
        this.tunnel = observableTunnel2;
        TunnelEditorFragmentBinding tunnelEditorFragmentBinding = this.binding;
        if (tunnelEditorFragmentBinding == null) {
            return;
        }
        tunnelEditorFragmentBinding.setConfig(new ConfigProxy());
        if (this.tunnel != null) {
            TunnelEditorFragmentBinding tunnelEditorFragmentBinding2 = this.binding;
            Intrinsics.checkNotNull(tunnelEditorFragmentBinding2);
            ObservableTunnel observableTunnel3 = this.tunnel;
            Intrinsics.checkNotNull(observableTunnel3);
            tunnelEditorFragmentBinding2.setName(observableTunnel3.name);
            AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, new Application$onCreate$4(this, (Continuation) null, 6), 3);
            return;
        }
        TunnelEditorFragmentBinding tunnelEditorFragmentBinding3 = this.binding;
        Intrinsics.checkNotNull(tunnelEditorFragmentBinding3);
        tunnelEditorFragmentBinding3.setName("");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        requireActivity().addMenuProvider(this, getViewLifecycleOwner());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewStateRestored(Bundle bundle) {
        Object parcelable;
        TunnelEditorFragmentBinding tunnelEditorFragmentBinding = this.binding;
        if (tunnelEditorFragmentBinding == null) {
            return;
        }
        tunnelEditorFragmentBinding.setFragment(this);
        if (bundle == null) {
            onSelectedTunnelChanged(null, getSelectedTunnel());
        } else {
            this.tunnel = getSelectedTunnel();
            if (Build.VERSION.SDK_INT >= 34) {
                parcelable = BundleCompat$Api33Impl.getParcelable(bundle, "local_config", ConfigProxy.class);
            } else {
                parcelable = bundle.getParcelable("local_config");
                if (!ConfigProxy.class.isInstance(parcelable)) {
                    parcelable = null;
                }
            }
            Intrinsics.checkNotNull(parcelable);
            ConfigProxy configProxy = (ConfigProxy) parcelable;
            String string = bundle.getString("original_name");
            ObservableTunnel observableTunnel = this.tunnel;
            if (observableTunnel != null && !Intrinsics.areEqual(observableTunnel.name, string)) {
                onSelectedTunnelChanged(null, this.tunnel);
            } else {
                TunnelEditorFragmentBinding tunnelEditorFragmentBinding2 = this.binding;
                Intrinsics.checkNotNull(tunnelEditorFragmentBinding2);
                tunnelEditorFragmentBinding2.setConfig(configProxy);
            }
        }
        this.mCalled = true;
    }
}
