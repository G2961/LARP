package androidx.core.view.inputmethod;

import android.content.ClipData;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.activity.result.ActivityResultCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.os.CancellationSignal;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener;
import androidx.databinding.ObservableArrayList;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentResultListener;
import androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation;
import androidx.lifecycle.LifecycleOwnerKt;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.Application$onCreate$4;
import com.portal.wg.lite.activity.LogViewerActivity;
import com.portal.wg.lite.activity.MainActivity;
import com.portal.wg.lite.activity.TunnelToggleActivity;
import com.portal.wg.lite.databinding.TunnelEditorFragmentBinding;
import com.portal.wg.lite.fragment.BaseFragment;
import com.portal.wg.lite.fragment.BaseFragment$setTunnelStateWithPermissionsResult$1;
import com.portal.wg.lite.fragment.TunnelEditorFragment;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.viewmodel.ConfigProxy;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt__CollectKt$launchIn$1;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class InputConnectionCompat$$ExternalSyntheticLambda0 implements CancellationSignal.OnCancelListener, AccessibilityManagerCompat$TouchExplorationStateChangeListener, ActivityResultCallback, FragmentResultListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ InputConnectionCompat$$ExternalSyntheticLambda0(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        int i = this.$r8$classId;
        Continuation continuation = null;
        Object obj2 = this.f$0;
        switch (i) {
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                Pattern pattern = LogViewerActivity.THREADTIME_LINE;
                ((LogViewerActivity) obj2).revokeLastUri();
                return;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
            default:
                Boolean bool = (Boolean) obj;
                CompletableDeferredImpl completableDeferredImpl = (CompletableDeferredImpl) ((MenuHostHelper) obj2).mProviderToLifecycleContainers;
                if (completableDeferredImpl != null) {
                    Intrinsics.checkNotNull(bool);
                    completableDeferredImpl.makeCompleting$kotlinx_coroutines_core(bool);
                    return;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("futureGrant");
                    throw null;
                }
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                TunnelToggleActivity tunnelToggleActivity = (TunnelToggleActivity) obj2;
                int i2 = TunnelToggleActivity.$r8$clinit;
                String str = Application.USER_AGENT;
                ObservableTunnel observableTunnel = ResultKt.getTunnelManager().lastUsedTunnel;
                if (observableTunnel != null) {
                    AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(tunnelToggleActivity), null, new Application$onCreate$4(observableTunnel, tunnelToggleActivity, continuation, 5), 3);
                    return;
                }
                return;
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                BaseFragment baseFragment = (BaseFragment) obj2;
                ObservableTunnel observableTunnel2 = baseFragment.pendingTunnel;
                Boolean bool2 = baseFragment.pendingTunnelUp;
                if (observableTunnel2 != null && bool2 != null) {
                    boolean booleanValue = bool2.booleanValue();
                    AppCompatActivity activity = baseFragment.getActivity();
                    if (activity != null) {
                        AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity), null, new BaseFragment$setTunnelStateWithPermissionsResult$1(observableTunnel2, booleanValue, activity, baseFragment, null), 3);
                    }
                }
                baseFragment.pendingTunnel = null;
                baseFragment.pendingTunnelUp = null;
                return;
        }
    }

    @Override // androidx.core.os.CancellationSignal.OnCancelListener
    public void onCancel() {
        SpecialEffectsController$FragmentStateManagerOperation this$0 = (SpecialEffectsController$FragmentStateManagerOperation) this.f$0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.cancel();
    }

    public boolean onCommitContent(Fragment.AnonymousClass7 anonymousClass7, int i, Bundle bundle) {
        ContentInfoCompat.BuilderCompat builderCompat;
        AppCompatEditText appCompatEditText = (AppCompatEditText) this.f$0;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((InputContentInfoCompat$InputContentInfoCompatImpl) anonymousClass7.this$0).requestPermission();
                Parcelable parcelable = (Parcelable) ((InputContentInfoCompat$InputContentInfoCompatImpl) anonymousClass7.this$0).getInputContentInfo();
                if (bundle == null) {
                    bundle = new Bundle();
                } else {
                    bundle = new Bundle(bundle);
                }
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        InputContentInfoCompat$InputContentInfoCompatImpl inputContentInfoCompat$InputContentInfoCompatImpl = (InputContentInfoCompat$InputContentInfoCompatImpl) anonymousClass7.this$0;
        ClipData clipData = new ClipData(inputContentInfoCompat$InputContentInfoCompatImpl.getDescription(), new ClipData.Item(inputContentInfoCompat$InputContentInfoCompatImpl.getContentUri()));
        if (i2 >= 31) {
            builderCompat = new ContentInfoCompat.Compat31Impl(clipData, 2);
        } else {
            ContentInfoCompat.CompatImpl compatImpl = new ContentInfoCompat.CompatImpl();
            compatImpl.mClip = clipData;
            compatImpl.mSource = 2;
            builderCompat = compatImpl;
        }
        builderCompat.setLinkUri(inputContentInfoCompat$InputContentInfoCompatImpl.getLinkUri());
        builderCompat.setExtras(bundle);
        if (ViewCompat.performReceiveContent(appCompatEditText, builderCompat.build()) != null) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.FragmentResultListener
    public void onFragmentResult(String str, Bundle bundle) {
        Set<String> set;
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                MainActivity mainActivity = (MainActivity) obj;
                int i2 = MainActivity.$r8$clinit;
                String[] stringArray = bundle.getStringArray("selected_apps");
                if (stringArray != null) {
                    set = ArraysKt.toSet(stringArray);
                } else {
                    set = EmptySet.INSTANCE;
                }
                mainActivity.getSharedPreferences("global_split_tunnel", 0).edit().putStringSet("selected_apps", set).putBoolean("is_excluded", bundle.getBoolean("is_excluded", true)).apply();
                AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(mainActivity), Dispatchers.IO, new FlowKt__CollectKt$launchIn$1(mainActivity, null, 1), 2);
                return;
            default:
                TunnelEditorFragment tunnelEditorFragment = (TunnelEditorFragment) obj;
                if (tunnelEditorFragment.binding != null) {
                    String[] stringArray2 = bundle.getStringArray("selected_apps");
                    if (stringArray2 != null) {
                        if (bundle.getBoolean("is_excluded")) {
                            TunnelEditorFragmentBinding tunnelEditorFragmentBinding = tunnelEditorFragment.binding;
                            Intrinsics.checkNotNull(tunnelEditorFragmentBinding);
                            ConfigProxy configProxy = tunnelEditorFragmentBinding.mConfig;
                            Intrinsics.checkNotNull(configProxy);
                            configProxy.f0interface.includedApplications.clear();
                            TunnelEditorFragmentBinding tunnelEditorFragmentBinding2 = tunnelEditorFragment.binding;
                            Intrinsics.checkNotNull(tunnelEditorFragmentBinding2);
                            ConfigProxy configProxy2 = tunnelEditorFragmentBinding2.mConfig;
                            Intrinsics.checkNotNull(configProxy2);
                            ObservableArrayList observableArrayList = configProxy2.f0interface.excludedApplications;
                            observableArrayList.clear();
                            List asList = Arrays.asList(stringArray2);
                            Intrinsics.checkNotNullExpressionValue(asList, "asList(...)");
                            observableArrayList.addAll(asList);
                            return;
                        }
                        TunnelEditorFragmentBinding tunnelEditorFragmentBinding3 = tunnelEditorFragment.binding;
                        Intrinsics.checkNotNull(tunnelEditorFragmentBinding3);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBinding3.mConfig;
                        Intrinsics.checkNotNull(configProxy3);
                        configProxy3.f0interface.excludedApplications.clear();
                        TunnelEditorFragmentBinding tunnelEditorFragmentBinding4 = tunnelEditorFragment.binding;
                        Intrinsics.checkNotNull(tunnelEditorFragmentBinding4);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBinding4.mConfig;
                        Intrinsics.checkNotNull(configProxy4);
                        ObservableArrayList observableArrayList2 = configProxy4.f0interface.includedApplications;
                        observableArrayList2.clear();
                        List asList2 = Arrays.asList(stringArray2);
                        Intrinsics.checkNotNullExpressionValue(asList2, "asList(...)");
                        observableArrayList2.addAll(asList2);
                        return;
                    }
                    throw new IllegalArgumentException("Required value was null.");
                }
                throw new IllegalArgumentException("Tried to set excluded/included apps while no view was loaded");
        }
    }
}
