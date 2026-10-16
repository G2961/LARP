package com.portal.wg.lite.databinding;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.SearchView;
import androidx.core.view.inputmethod.InputConnectionCompat$$ExternalSyntheticLambda0;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ViewDataBinding;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.fragment.app.FragmentKt;
import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.EndCompoundLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.portal.wg.lite.R;
import com.portal.wg.lite.config.Attribute;
import com.portal.wg.lite.fragment.AppListDialogFragment;
import com.portal.wg.lite.fragment.TunnelEditorFragment;
import com.portal.wg.lite.generated.callback.OnClickListener$Listener;
import com.portal.wg.lite.viewmodel.ConfigProxy;
import com.portal.wg.lite.viewmodel.InterfaceProxy;
import com.portal.wg.lite.viewmodel.PeerProxy;
import com.portal.wg.lite.widget.KeyInputFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelEditorPeerBindingImpl extends TvActivityBinding implements OnClickListener$Listener {
    public static final SparseIntArray sViewsWithIds;
    public final AnonymousClass1 allowedIpsTextandroidTextAttrChanged;
    public final AnonymousClass1 endpointTextandroidTextAttrChanged;
    public final Preference.AnonymousClass1 mCallback3;
    public long mDirtyFlags;
    public OnClickListenerImpl mFragmentOnKeyClickAndroidViewViewOnClickListener;
    public SearchView.AnonymousClass3 mFragmentOnKeyFocusChangeAndroidViewViewOnFocusChangeListener;
    public final AnonymousClass1 persistentKeepaliveTextandroidTextAttrChanged;
    public final AnonymousClass1 preSharedKeyTextandroidTextAttrChanged;
    public final AnonymousClass1 publicKeyTextandroidTextAttrChanged;
    public final AnonymousClass1 selectedCheckboxandroidCheckedAttrChanged;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class OnClickListenerImpl implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public TunnelEditorFragment value;

        public /* synthetic */ OnClickListenerImpl(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    TunnelEditorFragment tunnelEditorFragment = this.value;
                    tunnelEditorFragment.getClass();
                    Intrinsics.checkNotNullParameter(view, "view");
                    tunnelEditorFragment.onKeyFocusChange(view, true);
                    return;
                case 1:
                    TunnelEditorFragment tunnelEditorFragment2 = this.value;
                    if (tunnelEditorFragment2.binding != null) {
                        TunnelEditorFragmentBinding tunnelEditorFragmentBinding = tunnelEditorFragment2.binding;
                        Intrinsics.checkNotNull(tunnelEditorFragmentBinding);
                        ConfigProxy configProxy = tunnelEditorFragmentBinding.mConfig;
                        Intrinsics.checkNotNull(configProxy);
                        ArrayList<String> arrayList = new ArrayList<>(configProxy.f0interface.excludedApplications);
                        boolean z = true;
                        if (arrayList.isEmpty()) {
                            TunnelEditorFragmentBinding tunnelEditorFragmentBinding2 = tunnelEditorFragment2.binding;
                            Intrinsics.checkNotNull(tunnelEditorFragmentBinding2);
                            ConfigProxy configProxy2 = tunnelEditorFragmentBinding2.mConfig;
                            Intrinsics.checkNotNull(configProxy2);
                            arrayList = new ArrayList<>(configProxy2.f0interface.includedApplications);
                            if (!arrayList.isEmpty()) {
                                z = false;
                            }
                        }
                        Bundle bundle = new Bundle();
                        bundle.putStringArrayList("selected_apps", arrayList);
                        bundle.putBoolean("is_excluded", z);
                        AppListDialogFragment appListDialogFragment = new AppListDialogFragment();
                        appListDialogFragment.setArguments(bundle);
                        tunnelEditorFragment2.getChildFragmentManager().setFragmentResultListener("request_selection", tunnelEditorFragment2.getViewLifecycleOwner(), new InputConnectionCompat$$ExternalSyntheticLambda0(7, tunnelEditorFragment2));
                        appListDialogFragment.show(tunnelEditorFragment2.getChildFragmentManager(), null);
                        return;
                    }
                    return;
                default:
                    TunnelEditorFragment tunnelEditorFragment3 = this.value;
                    tunnelEditorFragment3.getClass();
                    Intrinsics.checkNotNullParameter(view, "view");
                    tunnelEditorFragment3.onKeyFocusChange(view, true);
                    return;
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.peer_title, 9);
        sparseIntArray.put(R.id.public_key_label_layout, 10);
        sparseIntArray.put(R.id.pre_shared_key_label_layout, 11);
        sparseIntArray.put(R.id.endpoint_label_layout, 12);
        sparseIntArray.put(R.id.allowed_ips_label_layout, 13);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.portal.wg.lite.databinding.TunnelEditorPeerBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r13v2, types: [com.portal.wg.lite.databinding.TunnelEditorPeerBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r13v3, types: [com.portal.wg.lite.databinding.TunnelEditorPeerBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r13v4, types: [com.portal.wg.lite.databinding.TunnelEditorPeerBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r13v5, types: [com.portal.wg.lite.databinding.TunnelEditorPeerBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r13v6, types: [com.portal.wg.lite.databinding.TunnelEditorPeerBindingImpl$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TunnelEditorPeerBindingImpl(View view) {
        super(view, r4, r5, r6, r7, r8, r9, (TextInputEditText) r0[2], (CheckBox) r0[8]);
        Object[] mapBindings = ViewDataBinding.mapBindings(view, 14, sViewsWithIds);
        TextInputEditText textInputEditText = (TextInputEditText) mapBindings[7];
        AppCompatImageButton appCompatImageButton = (AppCompatImageButton) mapBindings[1];
        TextInputEditText textInputEditText2 = (TextInputEditText) mapBindings[6];
        TextInputLayout textInputLayout = (TextInputLayout) mapBindings[4];
        TextInputEditText textInputEditText3 = (TextInputEditText) mapBindings[5];
        TextInputEditText textInputEditText4 = (TextInputEditText) mapBindings[3];
        final int i = 0;
        this.allowedIpsTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorPeerBindingImpl.1
            public final /* synthetic */ TunnelEditorPeerBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                boolean z;
                Set set;
                switch (i) {
                    case 0:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl = this.this$0;
                        String textString = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl.deleteButton);
                        PeerProxy peerProxy = (PeerProxy) tunnelEditorPeerBindingImpl.mTunnelRowConfigurationHandler;
                        if (peerProxy != null) {
                            peerProxy.setAllowedIps(textString);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl2 = this.this$0;
                        String value = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl2.filesList);
                        PeerProxy peerProxy2 = (PeerProxy) tunnelEditorPeerBindingImpl2.mTunnelRowConfigurationHandler;
                        if (peerProxy2 != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            peerProxy2.endpoint = value;
                            peerProxy2.notifyPropertyChanged(10);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl3 = this.this$0;
                        String value2 = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl3.filesRootLabel);
                        PeerProxy peerProxy3 = (PeerProxy) tunnelEditorPeerBindingImpl3.mTunnelRowConfigurationHandler;
                        if (peerProxy3 != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            peerProxy3.persistentKeepalive = value2;
                            peerProxy3.notifyPropertyChanged(31);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl4 = this.this$0;
                        String value3 = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl4.mIsDeleting);
                        PeerProxy peerProxy4 = (PeerProxy) tunnelEditorPeerBindingImpl4.mTunnelRowConfigurationHandler;
                        if (peerProxy4 != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            peerProxy4.preSharedKey = value3;
                            peerProxy4.notifyPropertyChanged(32);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl5.mFiles);
                        PeerProxy peerProxy5 = (PeerProxy) tunnelEditorPeerBindingImpl5.mTunnelRowConfigurationHandler;
                        if (peerProxy5 != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            peerProxy5.publicKey = value4;
                            peerProxy5.notifyPropertyChanged(34);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl6 = this.this$0;
                        boolean isChecked = ((CheckBox) tunnelEditorPeerBindingImpl6.mTunnels).isChecked();
                        PeerProxy peerProxy6 = (PeerProxy) tunnelEditorPeerBindingImpl6.mTunnelRowConfigurationHandler;
                        if (peerProxy6 != null) {
                            ArrayList arrayList = peerProxy6.dnsRoutes;
                            Set<String> set2 = PeerProxy.IPV4_PUBLIC_NETWORKS;
                            Set set3 = PeerProxy.IPV4_WILDCARD;
                            PeerProxy.AllowedIpsState allowedIpsState = peerProxy6.allowedIpsState;
                            PeerProxy.AllowedIpsState allowedIpsState2 = PeerProxy.AllowedIpsState.CONTAINS_IPV4_WILDCARD;
                            PeerProxy.AllowedIpsState allowedIpsState3 = PeerProxy.AllowedIpsState.CONTAINS_IPV4_PUBLIC_NETWORKS;
                            if (allowedIpsState == allowedIpsState3 || allowedIpsState == allowedIpsState2) {
                                boolean z2 = false;
                                if (allowedIpsState == allowedIpsState3) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z != isChecked) {
                                    if (isChecked) {
                                        set = set3;
                                    } else {
                                        set = set2;
                                    }
                                    if (!isChecked) {
                                        set2 = set3;
                                    }
                                    String[] split = Attribute.LIST_SEPARATOR.split(peerProxy6.allowedIps);
                                    Object[] elements = Arrays.copyOf(split, split.length);
                                    Intrinsics.checkNotNullParameter(elements, "elements");
                                    Set<String> set4 = ArraysKt.toSet(elements);
                                    LinkedHashSet linkedHashSet = new LinkedHashSet(set2.size() + (set4.size() - set.size()));
                                    for (String str : set4) {
                                        if (set.contains(str)) {
                                            if (!z2) {
                                                for (String str2 : set2) {
                                                    if (!linkedHashSet.contains(str2)) {
                                                        linkedHashSet.add(str2);
                                                    }
                                                }
                                                z2 = true;
                                            }
                                        } else if (!linkedHashSet.contains(str)) {
                                            linkedHashSet.add(str);
                                        }
                                    }
                                    if (isChecked) {
                                        linkedHashSet.addAll(arrayList);
                                    } else {
                                        linkedHashSet.removeAll(arrayList);
                                    }
                                    String join = Attribute.join(linkedHashSet);
                                    Intrinsics.checkNotNullExpressionValue(join, "join(...)");
                                    peerProxy6.setAllowedIps(join);
                                    if (isChecked) {
                                        allowedIpsState2 = allowedIpsState3;
                                    }
                                    peerProxy6.allowedIpsState = allowedIpsState2;
                                    peerProxy6.notifyPropertyChanged(3);
                                    peerProxy6.notifyPropertyChanged(12);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        final int i2 = 1;
        this.endpointTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorPeerBindingImpl.1
            public final /* synthetic */ TunnelEditorPeerBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                boolean z;
                Set set;
                switch (i2) {
                    case 0:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl = this.this$0;
                        String textString = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl.deleteButton);
                        PeerProxy peerProxy = (PeerProxy) tunnelEditorPeerBindingImpl.mTunnelRowConfigurationHandler;
                        if (peerProxy != null) {
                            peerProxy.setAllowedIps(textString);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl2 = this.this$0;
                        String value = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl2.filesList);
                        PeerProxy peerProxy2 = (PeerProxy) tunnelEditorPeerBindingImpl2.mTunnelRowConfigurationHandler;
                        if (peerProxy2 != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            peerProxy2.endpoint = value;
                            peerProxy2.notifyPropertyChanged(10);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl3 = this.this$0;
                        String value2 = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl3.filesRootLabel);
                        PeerProxy peerProxy3 = (PeerProxy) tunnelEditorPeerBindingImpl3.mTunnelRowConfigurationHandler;
                        if (peerProxy3 != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            peerProxy3.persistentKeepalive = value2;
                            peerProxy3.notifyPropertyChanged(31);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl4 = this.this$0;
                        String value3 = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl4.mIsDeleting);
                        PeerProxy peerProxy4 = (PeerProxy) tunnelEditorPeerBindingImpl4.mTunnelRowConfigurationHandler;
                        if (peerProxy4 != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            peerProxy4.preSharedKey = value3;
                            peerProxy4.notifyPropertyChanged(32);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl5.mFiles);
                        PeerProxy peerProxy5 = (PeerProxy) tunnelEditorPeerBindingImpl5.mTunnelRowConfigurationHandler;
                        if (peerProxy5 != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            peerProxy5.publicKey = value4;
                            peerProxy5.notifyPropertyChanged(34);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl6 = this.this$0;
                        boolean isChecked = ((CheckBox) tunnelEditorPeerBindingImpl6.mTunnels).isChecked();
                        PeerProxy peerProxy6 = (PeerProxy) tunnelEditorPeerBindingImpl6.mTunnelRowConfigurationHandler;
                        if (peerProxy6 != null) {
                            ArrayList arrayList = peerProxy6.dnsRoutes;
                            Set<String> set2 = PeerProxy.IPV4_PUBLIC_NETWORKS;
                            Set set3 = PeerProxy.IPV4_WILDCARD;
                            PeerProxy.AllowedIpsState allowedIpsState = peerProxy6.allowedIpsState;
                            PeerProxy.AllowedIpsState allowedIpsState2 = PeerProxy.AllowedIpsState.CONTAINS_IPV4_WILDCARD;
                            PeerProxy.AllowedIpsState allowedIpsState3 = PeerProxy.AllowedIpsState.CONTAINS_IPV4_PUBLIC_NETWORKS;
                            if (allowedIpsState == allowedIpsState3 || allowedIpsState == allowedIpsState2) {
                                boolean z2 = false;
                                if (allowedIpsState == allowedIpsState3) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z != isChecked) {
                                    if (isChecked) {
                                        set = set3;
                                    } else {
                                        set = set2;
                                    }
                                    if (!isChecked) {
                                        set2 = set3;
                                    }
                                    String[] split = Attribute.LIST_SEPARATOR.split(peerProxy6.allowedIps);
                                    Object[] elements = Arrays.copyOf(split, split.length);
                                    Intrinsics.checkNotNullParameter(elements, "elements");
                                    Set<String> set4 = ArraysKt.toSet(elements);
                                    LinkedHashSet linkedHashSet = new LinkedHashSet(set2.size() + (set4.size() - set.size()));
                                    for (String str : set4) {
                                        if (set.contains(str)) {
                                            if (!z2) {
                                                for (String str2 : set2) {
                                                    if (!linkedHashSet.contains(str2)) {
                                                        linkedHashSet.add(str2);
                                                    }
                                                }
                                                z2 = true;
                                            }
                                        } else if (!linkedHashSet.contains(str)) {
                                            linkedHashSet.add(str);
                                        }
                                    }
                                    if (isChecked) {
                                        linkedHashSet.addAll(arrayList);
                                    } else {
                                        linkedHashSet.removeAll(arrayList);
                                    }
                                    String join = Attribute.join(linkedHashSet);
                                    Intrinsics.checkNotNullExpressionValue(join, "join(...)");
                                    peerProxy6.setAllowedIps(join);
                                    if (isChecked) {
                                        allowedIpsState2 = allowedIpsState3;
                                    }
                                    peerProxy6.allowedIpsState = allowedIpsState2;
                                    peerProxy6.notifyPropertyChanged(3);
                                    peerProxy6.notifyPropertyChanged(12);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        final int i3 = 2;
        this.persistentKeepaliveTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorPeerBindingImpl.1
            public final /* synthetic */ TunnelEditorPeerBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                boolean z;
                Set set;
                switch (i3) {
                    case 0:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl = this.this$0;
                        String textString = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl.deleteButton);
                        PeerProxy peerProxy = (PeerProxy) tunnelEditorPeerBindingImpl.mTunnelRowConfigurationHandler;
                        if (peerProxy != null) {
                            peerProxy.setAllowedIps(textString);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl2 = this.this$0;
                        String value = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl2.filesList);
                        PeerProxy peerProxy2 = (PeerProxy) tunnelEditorPeerBindingImpl2.mTunnelRowConfigurationHandler;
                        if (peerProxy2 != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            peerProxy2.endpoint = value;
                            peerProxy2.notifyPropertyChanged(10);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl3 = this.this$0;
                        String value2 = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl3.filesRootLabel);
                        PeerProxy peerProxy3 = (PeerProxy) tunnelEditorPeerBindingImpl3.mTunnelRowConfigurationHandler;
                        if (peerProxy3 != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            peerProxy3.persistentKeepalive = value2;
                            peerProxy3.notifyPropertyChanged(31);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl4 = this.this$0;
                        String value3 = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl4.mIsDeleting);
                        PeerProxy peerProxy4 = (PeerProxy) tunnelEditorPeerBindingImpl4.mTunnelRowConfigurationHandler;
                        if (peerProxy4 != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            peerProxy4.preSharedKey = value3;
                            peerProxy4.notifyPropertyChanged(32);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl5.mFiles);
                        PeerProxy peerProxy5 = (PeerProxy) tunnelEditorPeerBindingImpl5.mTunnelRowConfigurationHandler;
                        if (peerProxy5 != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            peerProxy5.publicKey = value4;
                            peerProxy5.notifyPropertyChanged(34);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl6 = this.this$0;
                        boolean isChecked = ((CheckBox) tunnelEditorPeerBindingImpl6.mTunnels).isChecked();
                        PeerProxy peerProxy6 = (PeerProxy) tunnelEditorPeerBindingImpl6.mTunnelRowConfigurationHandler;
                        if (peerProxy6 != null) {
                            ArrayList arrayList = peerProxy6.dnsRoutes;
                            Set<String> set2 = PeerProxy.IPV4_PUBLIC_NETWORKS;
                            Set set3 = PeerProxy.IPV4_WILDCARD;
                            PeerProxy.AllowedIpsState allowedIpsState = peerProxy6.allowedIpsState;
                            PeerProxy.AllowedIpsState allowedIpsState2 = PeerProxy.AllowedIpsState.CONTAINS_IPV4_WILDCARD;
                            PeerProxy.AllowedIpsState allowedIpsState3 = PeerProxy.AllowedIpsState.CONTAINS_IPV4_PUBLIC_NETWORKS;
                            if (allowedIpsState == allowedIpsState3 || allowedIpsState == allowedIpsState2) {
                                boolean z2 = false;
                                if (allowedIpsState == allowedIpsState3) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z != isChecked) {
                                    if (isChecked) {
                                        set = set3;
                                    } else {
                                        set = set2;
                                    }
                                    if (!isChecked) {
                                        set2 = set3;
                                    }
                                    String[] split = Attribute.LIST_SEPARATOR.split(peerProxy6.allowedIps);
                                    Object[] elements = Arrays.copyOf(split, split.length);
                                    Intrinsics.checkNotNullParameter(elements, "elements");
                                    Set<String> set4 = ArraysKt.toSet(elements);
                                    LinkedHashSet linkedHashSet = new LinkedHashSet(set2.size() + (set4.size() - set.size()));
                                    for (String str : set4) {
                                        if (set.contains(str)) {
                                            if (!z2) {
                                                for (String str2 : set2) {
                                                    if (!linkedHashSet.contains(str2)) {
                                                        linkedHashSet.add(str2);
                                                    }
                                                }
                                                z2 = true;
                                            }
                                        } else if (!linkedHashSet.contains(str)) {
                                            linkedHashSet.add(str);
                                        }
                                    }
                                    if (isChecked) {
                                        linkedHashSet.addAll(arrayList);
                                    } else {
                                        linkedHashSet.removeAll(arrayList);
                                    }
                                    String join = Attribute.join(linkedHashSet);
                                    Intrinsics.checkNotNullExpressionValue(join, "join(...)");
                                    peerProxy6.setAllowedIps(join);
                                    if (isChecked) {
                                        allowedIpsState2 = allowedIpsState3;
                                    }
                                    peerProxy6.allowedIpsState = allowedIpsState2;
                                    peerProxy6.notifyPropertyChanged(3);
                                    peerProxy6.notifyPropertyChanged(12);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        final int i4 = 3;
        this.preSharedKeyTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorPeerBindingImpl.1
            public final /* synthetic */ TunnelEditorPeerBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                boolean z;
                Set set;
                switch (i4) {
                    case 0:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl = this.this$0;
                        String textString = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl.deleteButton);
                        PeerProxy peerProxy = (PeerProxy) tunnelEditorPeerBindingImpl.mTunnelRowConfigurationHandler;
                        if (peerProxy != null) {
                            peerProxy.setAllowedIps(textString);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl2 = this.this$0;
                        String value = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl2.filesList);
                        PeerProxy peerProxy2 = (PeerProxy) tunnelEditorPeerBindingImpl2.mTunnelRowConfigurationHandler;
                        if (peerProxy2 != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            peerProxy2.endpoint = value;
                            peerProxy2.notifyPropertyChanged(10);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl3 = this.this$0;
                        String value2 = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl3.filesRootLabel);
                        PeerProxy peerProxy3 = (PeerProxy) tunnelEditorPeerBindingImpl3.mTunnelRowConfigurationHandler;
                        if (peerProxy3 != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            peerProxy3.persistentKeepalive = value2;
                            peerProxy3.notifyPropertyChanged(31);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl4 = this.this$0;
                        String value3 = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl4.mIsDeleting);
                        PeerProxy peerProxy4 = (PeerProxy) tunnelEditorPeerBindingImpl4.mTunnelRowConfigurationHandler;
                        if (peerProxy4 != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            peerProxy4.preSharedKey = value3;
                            peerProxy4.notifyPropertyChanged(32);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl5.mFiles);
                        PeerProxy peerProxy5 = (PeerProxy) tunnelEditorPeerBindingImpl5.mTunnelRowConfigurationHandler;
                        if (peerProxy5 != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            peerProxy5.publicKey = value4;
                            peerProxy5.notifyPropertyChanged(34);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl6 = this.this$0;
                        boolean isChecked = ((CheckBox) tunnelEditorPeerBindingImpl6.mTunnels).isChecked();
                        PeerProxy peerProxy6 = (PeerProxy) tunnelEditorPeerBindingImpl6.mTunnelRowConfigurationHandler;
                        if (peerProxy6 != null) {
                            ArrayList arrayList = peerProxy6.dnsRoutes;
                            Set<String> set2 = PeerProxy.IPV4_PUBLIC_NETWORKS;
                            Set set3 = PeerProxy.IPV4_WILDCARD;
                            PeerProxy.AllowedIpsState allowedIpsState = peerProxy6.allowedIpsState;
                            PeerProxy.AllowedIpsState allowedIpsState2 = PeerProxy.AllowedIpsState.CONTAINS_IPV4_WILDCARD;
                            PeerProxy.AllowedIpsState allowedIpsState3 = PeerProxy.AllowedIpsState.CONTAINS_IPV4_PUBLIC_NETWORKS;
                            if (allowedIpsState == allowedIpsState3 || allowedIpsState == allowedIpsState2) {
                                boolean z2 = false;
                                if (allowedIpsState == allowedIpsState3) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z != isChecked) {
                                    if (isChecked) {
                                        set = set3;
                                    } else {
                                        set = set2;
                                    }
                                    if (!isChecked) {
                                        set2 = set3;
                                    }
                                    String[] split = Attribute.LIST_SEPARATOR.split(peerProxy6.allowedIps);
                                    Object[] elements = Arrays.copyOf(split, split.length);
                                    Intrinsics.checkNotNullParameter(elements, "elements");
                                    Set<String> set4 = ArraysKt.toSet(elements);
                                    LinkedHashSet linkedHashSet = new LinkedHashSet(set2.size() + (set4.size() - set.size()));
                                    for (String str : set4) {
                                        if (set.contains(str)) {
                                            if (!z2) {
                                                for (String str2 : set2) {
                                                    if (!linkedHashSet.contains(str2)) {
                                                        linkedHashSet.add(str2);
                                                    }
                                                }
                                                z2 = true;
                                            }
                                        } else if (!linkedHashSet.contains(str)) {
                                            linkedHashSet.add(str);
                                        }
                                    }
                                    if (isChecked) {
                                        linkedHashSet.addAll(arrayList);
                                    } else {
                                        linkedHashSet.removeAll(arrayList);
                                    }
                                    String join = Attribute.join(linkedHashSet);
                                    Intrinsics.checkNotNullExpressionValue(join, "join(...)");
                                    peerProxy6.setAllowedIps(join);
                                    if (isChecked) {
                                        allowedIpsState2 = allowedIpsState3;
                                    }
                                    peerProxy6.allowedIpsState = allowedIpsState2;
                                    peerProxy6.notifyPropertyChanged(3);
                                    peerProxy6.notifyPropertyChanged(12);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        final int i5 = 4;
        this.publicKeyTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorPeerBindingImpl.1
            public final /* synthetic */ TunnelEditorPeerBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                boolean z;
                Set set;
                switch (i5) {
                    case 0:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl = this.this$0;
                        String textString = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl.deleteButton);
                        PeerProxy peerProxy = (PeerProxy) tunnelEditorPeerBindingImpl.mTunnelRowConfigurationHandler;
                        if (peerProxy != null) {
                            peerProxy.setAllowedIps(textString);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl2 = this.this$0;
                        String value = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl2.filesList);
                        PeerProxy peerProxy2 = (PeerProxy) tunnelEditorPeerBindingImpl2.mTunnelRowConfigurationHandler;
                        if (peerProxy2 != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            peerProxy2.endpoint = value;
                            peerProxy2.notifyPropertyChanged(10);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl3 = this.this$0;
                        String value2 = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl3.filesRootLabel);
                        PeerProxy peerProxy3 = (PeerProxy) tunnelEditorPeerBindingImpl3.mTunnelRowConfigurationHandler;
                        if (peerProxy3 != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            peerProxy3.persistentKeepalive = value2;
                            peerProxy3.notifyPropertyChanged(31);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl4 = this.this$0;
                        String value3 = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl4.mIsDeleting);
                        PeerProxy peerProxy4 = (PeerProxy) tunnelEditorPeerBindingImpl4.mTunnelRowConfigurationHandler;
                        if (peerProxy4 != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            peerProxy4.preSharedKey = value3;
                            peerProxy4.notifyPropertyChanged(32);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl5.mFiles);
                        PeerProxy peerProxy5 = (PeerProxy) tunnelEditorPeerBindingImpl5.mTunnelRowConfigurationHandler;
                        if (peerProxy5 != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            peerProxy5.publicKey = value4;
                            peerProxy5.notifyPropertyChanged(34);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl6 = this.this$0;
                        boolean isChecked = ((CheckBox) tunnelEditorPeerBindingImpl6.mTunnels).isChecked();
                        PeerProxy peerProxy6 = (PeerProxy) tunnelEditorPeerBindingImpl6.mTunnelRowConfigurationHandler;
                        if (peerProxy6 != null) {
                            ArrayList arrayList = peerProxy6.dnsRoutes;
                            Set<String> set2 = PeerProxy.IPV4_PUBLIC_NETWORKS;
                            Set set3 = PeerProxy.IPV4_WILDCARD;
                            PeerProxy.AllowedIpsState allowedIpsState = peerProxy6.allowedIpsState;
                            PeerProxy.AllowedIpsState allowedIpsState2 = PeerProxy.AllowedIpsState.CONTAINS_IPV4_WILDCARD;
                            PeerProxy.AllowedIpsState allowedIpsState3 = PeerProxy.AllowedIpsState.CONTAINS_IPV4_PUBLIC_NETWORKS;
                            if (allowedIpsState == allowedIpsState3 || allowedIpsState == allowedIpsState2) {
                                boolean z2 = false;
                                if (allowedIpsState == allowedIpsState3) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z != isChecked) {
                                    if (isChecked) {
                                        set = set3;
                                    } else {
                                        set = set2;
                                    }
                                    if (!isChecked) {
                                        set2 = set3;
                                    }
                                    String[] split = Attribute.LIST_SEPARATOR.split(peerProxy6.allowedIps);
                                    Object[] elements = Arrays.copyOf(split, split.length);
                                    Intrinsics.checkNotNullParameter(elements, "elements");
                                    Set<String> set4 = ArraysKt.toSet(elements);
                                    LinkedHashSet linkedHashSet = new LinkedHashSet(set2.size() + (set4.size() - set.size()));
                                    for (String str : set4) {
                                        if (set.contains(str)) {
                                            if (!z2) {
                                                for (String str2 : set2) {
                                                    if (!linkedHashSet.contains(str2)) {
                                                        linkedHashSet.add(str2);
                                                    }
                                                }
                                                z2 = true;
                                            }
                                        } else if (!linkedHashSet.contains(str)) {
                                            linkedHashSet.add(str);
                                        }
                                    }
                                    if (isChecked) {
                                        linkedHashSet.addAll(arrayList);
                                    } else {
                                        linkedHashSet.removeAll(arrayList);
                                    }
                                    String join = Attribute.join(linkedHashSet);
                                    Intrinsics.checkNotNullExpressionValue(join, "join(...)");
                                    peerProxy6.setAllowedIps(join);
                                    if (isChecked) {
                                        allowedIpsState2 = allowedIpsState3;
                                    }
                                    peerProxy6.allowedIpsState = allowedIpsState2;
                                    peerProxy6.notifyPropertyChanged(3);
                                    peerProxy6.notifyPropertyChanged(12);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        final int i6 = 5;
        this.selectedCheckboxandroidCheckedAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorPeerBindingImpl.1
            public final /* synthetic */ TunnelEditorPeerBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                boolean z;
                Set set;
                switch (i6) {
                    case 0:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl = this.this$0;
                        String textString = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl.deleteButton);
                        PeerProxy peerProxy = (PeerProxy) tunnelEditorPeerBindingImpl.mTunnelRowConfigurationHandler;
                        if (peerProxy != null) {
                            peerProxy.setAllowedIps(textString);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl2 = this.this$0;
                        String value = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl2.filesList);
                        PeerProxy peerProxy2 = (PeerProxy) tunnelEditorPeerBindingImpl2.mTunnelRowConfigurationHandler;
                        if (peerProxy2 != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            peerProxy2.endpoint = value;
                            peerProxy2.notifyPropertyChanged(10);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl3 = this.this$0;
                        String value2 = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl3.filesRootLabel);
                        PeerProxy peerProxy3 = (PeerProxy) tunnelEditorPeerBindingImpl3.mTunnelRowConfigurationHandler;
                        if (peerProxy3 != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            peerProxy3.persistentKeepalive = value2;
                            peerProxy3.notifyPropertyChanged(31);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl4 = this.this$0;
                        String value3 = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl4.mIsDeleting);
                        PeerProxy peerProxy4 = (PeerProxy) tunnelEditorPeerBindingImpl4.mTunnelRowConfigurationHandler;
                        if (peerProxy4 != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            peerProxy4.preSharedKey = value3;
                            peerProxy4.notifyPropertyChanged(32);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString((TextInputEditText) tunnelEditorPeerBindingImpl5.mFiles);
                        PeerProxy peerProxy5 = (PeerProxy) tunnelEditorPeerBindingImpl5.mTunnelRowConfigurationHandler;
                        if (peerProxy5 != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            peerProxy5.publicKey = value4;
                            peerProxy5.notifyPropertyChanged(34);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorPeerBindingImpl tunnelEditorPeerBindingImpl6 = this.this$0;
                        boolean isChecked = ((CheckBox) tunnelEditorPeerBindingImpl6.mTunnels).isChecked();
                        PeerProxy peerProxy6 = (PeerProxy) tunnelEditorPeerBindingImpl6.mTunnelRowConfigurationHandler;
                        if (peerProxy6 != null) {
                            ArrayList arrayList = peerProxy6.dnsRoutes;
                            Set<String> set2 = PeerProxy.IPV4_PUBLIC_NETWORKS;
                            Set set3 = PeerProxy.IPV4_WILDCARD;
                            PeerProxy.AllowedIpsState allowedIpsState = peerProxy6.allowedIpsState;
                            PeerProxy.AllowedIpsState allowedIpsState2 = PeerProxy.AllowedIpsState.CONTAINS_IPV4_WILDCARD;
                            PeerProxy.AllowedIpsState allowedIpsState3 = PeerProxy.AllowedIpsState.CONTAINS_IPV4_PUBLIC_NETWORKS;
                            if (allowedIpsState == allowedIpsState3 || allowedIpsState == allowedIpsState2) {
                                boolean z2 = false;
                                if (allowedIpsState == allowedIpsState3) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z != isChecked) {
                                    if (isChecked) {
                                        set = set3;
                                    } else {
                                        set = set2;
                                    }
                                    if (!isChecked) {
                                        set2 = set3;
                                    }
                                    String[] split = Attribute.LIST_SEPARATOR.split(peerProxy6.allowedIps);
                                    Object[] elements = Arrays.copyOf(split, split.length);
                                    Intrinsics.checkNotNullParameter(elements, "elements");
                                    Set<String> set4 = ArraysKt.toSet(elements);
                                    LinkedHashSet linkedHashSet = new LinkedHashSet(set2.size() + (set4.size() - set.size()));
                                    for (String str : set4) {
                                        if (set.contains(str)) {
                                            if (!z2) {
                                                for (String str2 : set2) {
                                                    if (!linkedHashSet.contains(str2)) {
                                                        linkedHashSet.add(str2);
                                                    }
                                                }
                                                z2 = true;
                                            }
                                        } else if (!linkedHashSet.contains(str)) {
                                            linkedHashSet.add(str);
                                        }
                                    }
                                    if (isChecked) {
                                        linkedHashSet.addAll(arrayList);
                                    } else {
                                        linkedHashSet.removeAll(arrayList);
                                    }
                                    String join = Attribute.join(linkedHashSet);
                                    Intrinsics.checkNotNullExpressionValue(join, "join(...)");
                                    peerProxy6.setAllowedIps(join);
                                    if (isChecked) {
                                        allowedIpsState2 = allowedIpsState3;
                                    }
                                    peerProxy6.allowedIpsState = allowedIpsState2;
                                    peerProxy6.notifyPropertyChanged(3);
                                    peerProxy6.notifyPropertyChanged(12);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        this.mDirtyFlags = -1L;
        ((TextInputEditText) this.deleteButton).setTag(null);
        ((AppCompatImageButton) this.importButton).setTag(null);
        ((TextInputEditText) this.filesList).setTag(null);
        ((MaterialCardView) mapBindings[0]).setTag(null);
        ((TextInputLayout) this.tunnelList).setTag(null);
        ((TextInputEditText) this.filesRootLabel).setTag(null);
        ((TextInputEditText) this.mIsDeleting).setTag(null);
        ((TextInputEditText) this.mFiles).setTag(null);
        ((CheckBox) this.mTunnels).setTag(null);
        setRootTag(view);
        this.mCallback3 = new Preference.AnonymousClass1(this);
        synchronized (this) {
            this.mDirtyFlags = 1024L;
        }
        requestRebind();
    }

    @Override // com.portal.wg.lite.generated.callback.OnClickListener$Listener
    public final void _internalCallbackOnClick() {
        ConfigProxy configProxy;
        PeerProxy peerProxy = (PeerProxy) this.mTunnelRowConfigurationHandler;
        if (peerProxy != null && (configProxy = peerProxy.owner) != null) {
            InterfaceProxy interfaceProxy = configProxy.f0interface;
            Intrinsics.checkNotNull(configProxy);
            ObservableArrayList observableArrayList = configProxy.peers;
            ViewDataBinding.WeakPropertyListener weakPropertyListener = peerProxy.interfaceDnsListener;
            if (weakPropertyListener != null) {
                interfaceProxy.removeOnPropertyChangedCallback(weakPropertyListener);
            }
            ViewDataBinding.WeakListListener weakListListener = peerProxy.peerListListener;
            if (weakListListener != null) {
                observableArrayList.removeOnListChangedCallback(weakListListener);
            }
            observableArrayList.remove(peerProxy);
            peerProxy.setInterfaceDns("");
            if (peerProxy.totalPeers != 0) {
                peerProxy.totalPeers = 0;
                peerProxy.calculateAllowedIpsState();
            }
            peerProxy.owner = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0201  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void executeBindings() {
        long j;
        long j2;
        long j3;
        long j4;
        boolean z;
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        long j5;
        OnClickListenerImpl onClickListenerImpl;
        SearchView.AnonymousClass3 anonymousClass3;
        long j6;
        String str7;
        boolean z2;
        long j7;
        PeerProxy.AllowedIpsState allowedIpsState;
        int parseInt;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        PeerProxy peerProxy = (PeerProxy) this.mTunnelRowConfigurationHandler;
        TunnelEditorFragment tunnelEditorFragment = (TunnelEditorFragment) this.mFilesRowConfigurationHandler;
        boolean z3 = false;
        if ((2041 & j) != 0) {
            if ((j & 1089) != 0 && peerProxy != null) {
                str = peerProxy.endpoint;
            } else {
                str = null;
            }
            if ((j & 1033) != 0 && peerProxy != null) {
                str2 = peerProxy.publicKey;
            } else {
                str2 = null;
            }
            if ((j & 1041) != 0 && peerProxy != null) {
                j2 = 1281;
                str3 = peerProxy.preSharedKey;
            } else {
                j2 = 1281;
                str3 = null;
            }
            if ((j & 1057) != 0) {
                if (peerProxy != null) {
                    str4 = peerProxy.persistentKeepalive;
                } else {
                    str4 = null;
                }
                if (str4 != null) {
                    try {
                        parseInt = Integer.parseInt(str4);
                    } catch (Throwable unused) {
                    }
                    j3 = 1153;
                    j4 = 1537;
                    str5 = ((TextInputLayout) this.tunnelList).getResources().getQuantityString(R.plurals.persistent_keepalive_seconds_suffix, parseInt);
                }
                parseInt = 0;
                j3 = 1153;
                j4 = 1537;
                str5 = ((TextInputLayout) this.tunnelList).getResources().getQuantityString(R.plurals.persistent_keepalive_seconds_suffix, parseInt);
            } else {
                j3 = 1153;
                j4 = 1537;
                str4 = null;
                str5 = null;
            }
            long j8 = j & j4;
            if (j8 != 0) {
                if (peerProxy != null && ((allowedIpsState = peerProxy.allowedIpsState) == PeerProxy.AllowedIpsState.CONTAINS_IPV4_PUBLIC_NETWORKS || allowedIpsState == PeerProxy.AllowedIpsState.CONTAINS_IPV4_WILDCARD)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (j8 != 0) {
                    if (z2) {
                        j7 = 4096;
                    } else {
                        j7 = 2048;
                    }
                    j |= j7;
                }
                if (!z2) {
                    i = 8;
                    if ((j & j3) == 0 && peerProxy != null) {
                        str6 = peerProxy.allowedIps;
                    } else {
                        str6 = null;
                    }
                    if ((j & j2) != 0 && peerProxy != null && peerProxy.allowedIpsState == PeerProxy.AllowedIpsState.CONTAINS_IPV4_PUBLIC_NETWORKS) {
                        z3 = true;
                    }
                    z = z3;
                }
            }
            i = 0;
            if ((j & j3) == 0) {
            }
            str6 = null;
            if ((j & j2) != 0) {
                z3 = true;
            }
            z = z3;
        } else {
            j2 = 1281;
            j3 = 1153;
            j4 = 1537;
            z = false;
            i = 0;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
        }
        long j9 = j & 1028;
        if (j9 != 0 && tunnelEditorFragment != null) {
            j5 = 1057;
            onClickListenerImpl = this.mFragmentOnKeyClickAndroidViewViewOnClickListener;
            if (onClickListenerImpl == null) {
                onClickListenerImpl = new OnClickListenerImpl(0);
                this.mFragmentOnKeyClickAndroidViewViewOnClickListener = onClickListenerImpl;
            }
            onClickListenerImpl.value = tunnelEditorFragment;
            anonymousClass3 = this.mFragmentOnKeyFocusChangeAndroidViewViewOnFocusChangeListener;
            if (anonymousClass3 == null) {
                anonymousClass3 = new SearchView.AnonymousClass3(2);
                this.mFragmentOnKeyFocusChangeAndroidViewViewOnFocusChangeListener = anonymousClass3;
            }
            anonymousClass3.this$0 = tunnelEditorFragment;
        } else {
            j5 = 1057;
            onClickListenerImpl = null;
            anonymousClass3 = null;
        }
        if ((j & j3) != 0) {
            FragmentKt.setText((TextInputEditText) this.deleteButton, str6);
        }
        if ((j & 1024) != 0) {
            FragmentKt.setTextWatcher((TextInputEditText) this.deleteButton, this.allowedIpsTextandroidTextAttrChanged);
            ((AppCompatImageButton) this.importButton).setOnClickListener(this.mCallback3);
            FragmentKt.setTextWatcher((TextInputEditText) this.filesList, this.endpointTextandroidTextAttrChanged);
            FragmentKt.setTextWatcher((TextInputEditText) this.filesRootLabel, this.persistentKeepaliveTextandroidTextAttrChanged);
            ResultKt.setFilter((TextInputEditText) this.mIsDeleting, new KeyInputFilter(0));
            FragmentKt.setTextWatcher((TextInputEditText) this.mIsDeleting, this.preSharedKeyTextandroidTextAttrChanged);
            ResultKt.setFilter((TextInputEditText) this.mFiles, new KeyInputFilter(0));
            FragmentKt.setTextWatcher((TextInputEditText) this.mFiles, this.publicKeyTextandroidTextAttrChanged);
            CheckBox checkBox = (CheckBox) this.mTunnels;
            AnonymousClass1 anonymousClass1 = this.selectedCheckboxandroidCheckedAttrChanged;
            if (anonymousClass1 == null) {
                checkBox.setOnCheckedChangeListener(null);
            } else {
                j6 = j;
                checkBox.setOnCheckedChangeListener(new SwitchPreference.Listener(1, anonymousClass1));
                if ((j6 & 1089) != 0) {
                    FragmentKt.setText((TextInputEditText) this.filesList, str);
                }
                if ((j6 & j5) != 0) {
                    EndCompoundLayout endCompoundLayout = ((TextInputLayout) this.tunnelList).endLayout;
                    endCompoundLayout.getClass();
                    if (TextUtils.isEmpty(str5)) {
                        str7 = null;
                    } else {
                        str7 = str5;
                    }
                    endCompoundLayout.suffixText = str7;
                    endCompoundLayout.suffixTextView.setText(str5);
                    endCompoundLayout.updateSuffixTextVisibility();
                    FragmentKt.setText((TextInputEditText) this.filesRootLabel, str4);
                }
                if (j9 != 0) {
                    ((TextInputEditText) this.mIsDeleting).setOnClickListener(onClickListenerImpl);
                    TextInputEditText view = (TextInputEditText) this.mIsDeleting;
                    Intrinsics.checkNotNullParameter(view, "view");
                    view.setOnFocusChangeListener(anonymousClass3);
                }
                if ((j6 & 1041) != 0) {
                    FragmentKt.setText((TextInputEditText) this.mIsDeleting, str3);
                }
                if ((j6 & 1033) != 0) {
                    FragmentKt.setText((TextInputEditText) this.mFiles, str2);
                }
                if ((j6 & j2) != 0) {
                    CheckBox checkBox2 = (CheckBox) this.mTunnels;
                    if (checkBox2.isChecked() != z) {
                        checkBox2.setChecked(z);
                    }
                }
                if ((j6 & j4) == 0) {
                    ((CheckBox) this.mTunnels).setVisibility(i);
                    return;
                }
                return;
            }
        }
        j6 = j;
        if ((j6 & 1089) != 0) {
        }
        if ((j6 & j5) != 0) {
        }
        if (j9 != 0) {
        }
        if ((j6 & 1041) != 0) {
        }
        if ((j6 & 1033) != 0) {
        }
        if ((j6 & j2) != 0) {
        }
        if ((j6 & j4) == 0) {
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
        if (i != 0) {
            if (i == 1) {
                if (i2 == 0) {
                    synchronized (this) {
                        this.mDirtyFlags |= 2;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        if (i2 == 0) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i2 == 34) {
            synchronized (this) {
                this.mDirtyFlags |= 8;
            }
            return true;
        }
        if (i2 == 32) {
            synchronized (this) {
                this.mDirtyFlags |= 16;
            }
            return true;
        }
        if (i2 == 31) {
            synchronized (this) {
                this.mDirtyFlags |= 32;
            }
            return true;
        }
        if (i2 == 10) {
            synchronized (this) {
                this.mDirtyFlags |= 64;
            }
            return true;
        }
        if (i2 == 3) {
            synchronized (this) {
                this.mDirtyFlags |= 128;
            }
            return true;
        }
        if (i2 == 12) {
            synchronized (this) {
                this.mDirtyFlags |= 256;
            }
            return true;
        }
        if (i2 == 1) {
            synchronized (this) {
                this.mDirtyFlags |= 512;
            }
            return true;
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean setVariable(int i, Object obj) {
        if (22 == i) {
            PeerProxy peerProxy = (PeerProxy) obj;
            updateRegistration(0, peerProxy);
            this.mTunnelRowConfigurationHandler = peerProxy;
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            notifyPropertyChanged(22);
            requestRebind();
            return true;
        }
        if (16 == i) {
            this.mFilesRowConfigurationHandler = (TunnelEditorFragment) obj;
            synchronized (this) {
                this.mDirtyFlags |= 4;
            }
            notifyPropertyChanged(16);
            requestRebind();
            return true;
        }
        if (5 != i) {
            return false;
        }
        return true;
    }
}
