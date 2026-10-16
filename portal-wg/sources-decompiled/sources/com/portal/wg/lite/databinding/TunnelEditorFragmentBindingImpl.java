package com.portal.wg.lite.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SearchView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ListenerUtil;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.fragment.app.FragmentKt;
import androidx.preference.Preference;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.portal.wg.lite.R;
import com.portal.wg.lite.crypto.Key;
import com.portal.wg.lite.crypto.KeyFormatException;
import com.portal.wg.lite.crypto.KeyPair;
import com.portal.wg.lite.databinding.TunnelDetailPeerBindingImpl;
import com.portal.wg.lite.databinding.TunnelEditorPeerBindingImpl;
import com.portal.wg.lite.fragment.TunnelEditorFragment;
import com.portal.wg.lite.generated.callback.OnClickListener$Listener;
import com.portal.wg.lite.viewmodel.ConfigProxy;
import com.portal.wg.lite.viewmodel.InterfaceProxy;
import com.portal.wg.lite.viewmodel.PeerProxy;
import com.portal.wg.lite.widget.KeyInputFilter;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelEditorFragmentBindingImpl extends TunnelEditorFragmentBinding implements OnClickListener$Listener {
    public static final SparseIntArray sViewsWithIds;
    public final AnonymousClass1 addressesLabelTextandroidTextAttrChanged;
    public final AnonymousClass1 cookieReplyPacketJunkSizeTextandroidTextAttrChanged;
    public final AnonymousClass1 dnsServersTextandroidTextAttrChanged;
    public final AnonymousClass1 initPacketJunkSizeTextandroidTextAttrChanged;
    public final AnonymousClass1 initPacketMagicHeaderTextandroidTextAttrChanged;
    public final AnonymousClass1 interfaceNameTextandroidTextAttrChanged;
    public final AnonymousClass1 junkPacketCountTextandroidTextAttrChanged;
    public final AnonymousClass1 junkPacketMaxSizeTextandroidTextAttrChanged;
    public final AnonymousClass1 junkPacketMinSizeTextandroidTextAttrChanged;
    public final AnonymousClass1 listenPortTextandroidTextAttrChanged;
    public final Preference.AnonymousClass1 mCallback2;
    public TunnelDetailPeerBindingImpl.OnClickListenerImpl mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
    public long mDirtyFlags;
    public TunnelEditorPeerBindingImpl.OnClickListenerImpl mFragmentOnKeyClickAndroidViewViewOnClickListener;
    public SearchView.AnonymousClass3 mFragmentOnKeyFocusChangeAndroidViewViewOnFocusChangeListener;
    public TunnelEditorPeerBindingImpl.OnClickListenerImpl mFragmentOnRequestSetExcludedIncludedApplicationsAndroidViewViewOnClickListener;
    public int mOldAndroidLayoutTunnelEditorPeer;
    public ObservableList mOldConfigPeers;
    public final AnonymousClass1 mtuTextandroidTextAttrChanged;
    public final AnonymousClass1 privateKeyTextandroidTextAttrChanged;
    public final AnonymousClass1 responsePacketJunkSizeTextandroidTextAttrChanged;
    public final AnonymousClass1 responsePacketMagicHeaderTextandroidTextAttrChanged;
    public final AnonymousClass1 specialJunkI1TextandroidTextAttrChanged;
    public final AnonymousClass1 specialJunkI2TextandroidTextAttrChanged;
    public final AnonymousClass1 specialJunkI3TextandroidTextAttrChanged;
    public final AnonymousClass1 specialJunkI4TextandroidTextAttrChanged;
    public final AnonymousClass1 specialJunkI5TextandroidTextAttrChanged;
    public final AnonymousClass1 transportPacketJunkSizeTextandroidTextAttrChanged;
    public final AnonymousClass1 transportPacketMagicHeaderTextandroidTextAttrChanged;
    public final AnonymousClass1 underloadPacketMagicHeaderTextandroidTextAttrChanged;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.interface_title, 27);
        sparseIntArray.put(R.id.interface_name_layout, 28);
        sparseIntArray.put(R.id.private_key_text_layout, 29);
        sparseIntArray.put(R.id.public_key_label_layout, 30);
        sparseIntArray.put(R.id.addresses_label_layout, 31);
        sparseIntArray.put(R.id.listen_port_label_layout, 32);
        sparseIntArray.put(R.id.dns_servers_label_layout, 33);
        sparseIntArray.put(R.id.mtu_label_layout, 34);
        sparseIntArray.put(R.id.junk_packet_count_layout, 35);
        sparseIntArray.put(R.id.junk_packet_min_size_layout, 36);
        sparseIntArray.put(R.id.junk_packet_max_size_layout, 37);
        sparseIntArray.put(R.id.init_packet_junk_size_layout, 38);
        sparseIntArray.put(R.id.response_packet_junk_size_layout, 39);
        sparseIntArray.put(R.id.cookie_reply_packet_junk_size_layout, 40);
        sparseIntArray.put(R.id.transport_packet_junk_size_layout, 41);
        sparseIntArray.put(R.id.init_packet_magic_header_layout, 42);
        sparseIntArray.put(R.id.response_packet_magic_header_layout, 43);
        sparseIntArray.put(R.id.underload_packet_magic_header_layout, 44);
        sparseIntArray.put(R.id.transport_packet_magic_header_layout, 45);
        sparseIntArray.put(R.id.special_junk_i1_layout, 46);
        sparseIntArray.put(R.id.special_junk_i2_layout, 47);
        sparseIntArray.put(R.id.special_junk_i3_layout, 48);
        sparseIntArray.put(R.id.special_junk_i4_layout, 49);
        sparseIntArray.put(R.id.special_junk_i5_layout, 50);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v17, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v18, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v19, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v20, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v21, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v22, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v23, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v24, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TunnelEditorFragmentBindingImpl(View view) {
        super(view, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, (TextInputEditText) r0[17]);
        Object[] mapBindings = ViewDataBinding.mapBindings(view, 51, sViewsWithIds);
        MaterialButton materialButton = (MaterialButton) mapBindings[26];
        TextInputEditText textInputEditText = (TextInputEditText) mapBindings[4];
        TextInputEditText textInputEditText2 = (TextInputEditText) mapBindings[13];
        TextInputEditText textInputEditText3 = (TextInputEditText) mapBindings[6];
        TextInputEditText textInputEditText4 = (TextInputEditText) mapBindings[11];
        TextInputEditText textInputEditText5 = (TextInputEditText) mapBindings[15];
        TextInputEditText textInputEditText6 = (TextInputEditText) mapBindings[1];
        TextInputEditText textInputEditText7 = (TextInputEditText) mapBindings[8];
        TextInputEditText textInputEditText8 = (TextInputEditText) mapBindings[10];
        TextInputEditText textInputEditText9 = (TextInputEditText) mapBindings[9];
        TextInputEditText textInputEditText10 = (TextInputEditText) mapBindings[5];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) mapBindings[0];
        TextInputEditText textInputEditText11 = (TextInputEditText) mapBindings[7];
        LinearLayout linearLayout = (LinearLayout) mapBindings[25];
        TextInputEditText textInputEditText12 = (TextInputEditText) mapBindings[2];
        TextInputLayout textInputLayout = (TextInputLayout) mapBindings[29];
        TextInputEditText textInputEditText13 = (TextInputEditText) mapBindings[3];
        TextInputEditText textInputEditText14 = (TextInputEditText) mapBindings[12];
        TextInputEditText textInputEditText15 = (TextInputEditText) mapBindings[16];
        MaterialButton materialButton2 = (MaterialButton) mapBindings[24];
        TextInputEditText textInputEditText16 = (TextInputEditText) mapBindings[19];
        TextInputEditText textInputEditText17 = (TextInputEditText) mapBindings[20];
        TextInputEditText textInputEditText18 = (TextInputEditText) mapBindings[21];
        TextInputEditText textInputEditText19 = (TextInputEditText) mapBindings[22];
        TextInputEditText textInputEditText20 = (TextInputEditText) mapBindings[23];
        TextInputEditText textInputEditText21 = (TextInputEditText) mapBindings[14];
        TextInputEditText textInputEditText22 = (TextInputEditText) mapBindings[18];
        final int i = 0;
        this.addressesLabelTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i2 = 14;
        this.cookieReplyPacketJunkSizeTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i2) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i3 = 15;
        this.dnsServersTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i3) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i4 = 16;
        this.initPacketJunkSizeTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i4) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i5 = 17;
        this.initPacketMagicHeaderTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i5) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i6 = 18;
        this.interfaceNameTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i6) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i7 = 19;
        this.junkPacketCountTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i7) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i8 = 20;
        this.junkPacketMaxSizeTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i8) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i9 = 21;
        this.junkPacketMinSizeTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i9) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i10 = 1;
        this.listenPortTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i10) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i11 = 2;
        this.mtuTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i11) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i12 = 3;
        this.privateKeyTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i12) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i13 = 4;
        this.responsePacketJunkSizeTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i13) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i14 = 5;
        this.responsePacketMagicHeaderTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i14) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i15 = 6;
        this.specialJunkI1TextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i15) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i16 = 7;
        this.specialJunkI2TextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i16) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i17 = 8;
        this.specialJunkI3TextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i17) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i18 = 9;
        this.specialJunkI4TextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i18) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i19 = 10;
        this.specialJunkI5TextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i19) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i20 = 11;
        this.transportPacketJunkSizeTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i20) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i21 = 12;
        this.transportPacketMagicHeaderTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i21) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        final int i22 = 13;
        this.underloadPacketMagicHeaderTextandroidTextAttrChanged = new InverseBindingListener(this) { // from class: com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl.1
            public final /* synthetic */ TunnelEditorFragmentBindingImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.databinding.InverseBindingListener
            public final void onChange() {
                InterfaceProxy interfaceProxy;
                InterfaceProxy interfaceProxy2;
                InterfaceProxy interfaceProxy3;
                InterfaceProxy interfaceProxy4;
                InterfaceProxy interfaceProxy5;
                InterfaceProxy interfaceProxy6;
                InterfaceProxy interfaceProxy7;
                InterfaceProxy interfaceProxy8;
                InterfaceProxy interfaceProxy9;
                InterfaceProxy interfaceProxy10;
                InterfaceProxy interfaceProxy11;
                InterfaceProxy interfaceProxy12;
                InterfaceProxy interfaceProxy13;
                InterfaceProxy interfaceProxy14;
                InterfaceProxy interfaceProxy15;
                InterfaceProxy interfaceProxy16;
                InterfaceProxy interfaceProxy17;
                InterfaceProxy interfaceProxy18;
                InterfaceProxy interfaceProxy19;
                InterfaceProxy interfaceProxy20;
                InterfaceProxy interfaceProxy21;
                switch (i22) {
                    case 0:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl = this.this$0;
                        String value = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl.addressesLabelText);
                        ConfigProxy configProxy = tunnelEditorFragmentBindingImpl.mConfig;
                        if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            interfaceProxy.addresses = value;
                            interfaceProxy.notifyPropertyChanged(2);
                            return;
                        }
                        return;
                    case 1:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl2 = this.this$0;
                        String value2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl2.listenPortText);
                        ConfigProxy configProxy2 = tunnelEditorFragmentBindingImpl2.mConfig;
                        if (configProxy2 != null && (interfaceProxy2 = configProxy2.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value2, "value");
                            interfaceProxy2.listenPort = value2;
                            interfaceProxy2.notifyPropertyChanged(28);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl3 = this.this$0;
                        String value3 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl3.mtuText);
                        ConfigProxy configProxy3 = tunnelEditorFragmentBindingImpl3.mConfig;
                        if (configProxy3 != null && (interfaceProxy3 = configProxy3.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value3, "value");
                            interfaceProxy3.mtu = value3;
                            interfaceProxy3.notifyPropertyChanged(29);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl4 = this.this$0;
                        String textString = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl4.privateKeyText);
                        ConfigProxy configProxy4 = tunnelEditorFragmentBindingImpl4.mConfig;
                        if (configProxy4 != null && (interfaceProxy4 = configProxy4.f0interface) != null) {
                            interfaceProxy4.setPrivateKey(textString);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl5 = this.this$0;
                        String value4 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl5.responsePacketJunkSizeText);
                        ConfigProxy configProxy5 = tunnelEditorFragmentBindingImpl5.mConfig;
                        if (configProxy5 != null && (interfaceProxy5 = configProxy5.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value4, "value");
                            interfaceProxy5.responsePacketJunkSize = value4;
                            interfaceProxy5.notifyPropertyChanged(35);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl6 = this.this$0;
                        String value5 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl6.responsePacketMagicHeaderText);
                        ConfigProxy configProxy6 = tunnelEditorFragmentBindingImpl6.mConfig;
                        if (configProxy6 != null && (interfaceProxy6 = configProxy6.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value5, "value");
                            interfaceProxy6.responsePacketMagicHeader = value5;
                            interfaceProxy6.notifyPropertyChanged(36);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl7 = this.this$0;
                        String value6 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl7.specialJunkI1Text);
                        ConfigProxy configProxy7 = tunnelEditorFragmentBindingImpl7.mConfig;
                        if (configProxy7 != null && (interfaceProxy7 = configProxy7.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value6, "value");
                            interfaceProxy7.specialJunkI1 = value6;
                            interfaceProxy7.notifyPropertyChanged(39);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl8 = this.this$0;
                        String value7 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl8.specialJunkI2Text);
                        ConfigProxy configProxy8 = tunnelEditorFragmentBindingImpl8.mConfig;
                        if (configProxy8 != null && (interfaceProxy8 = configProxy8.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value7, "value");
                            interfaceProxy8.specialJunkI2 = value7;
                            interfaceProxy8.notifyPropertyChanged(40);
                            return;
                        }
                        return;
                    case 8:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl9 = this.this$0;
                        String value8 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl9.specialJunkI3Text);
                        ConfigProxy configProxy9 = tunnelEditorFragmentBindingImpl9.mConfig;
                        if (configProxy9 != null && (interfaceProxy9 = configProxy9.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value8, "value");
                            interfaceProxy9.specialJunkI3 = value8;
                            interfaceProxy9.notifyPropertyChanged(41);
                            return;
                        }
                        return;
                    case 9:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl10 = this.this$0;
                        String value9 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl10.specialJunkI4Text);
                        ConfigProxy configProxy10 = tunnelEditorFragmentBindingImpl10.mConfig;
                        if (configProxy10 != null && (interfaceProxy10 = configProxy10.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value9, "value");
                            interfaceProxy10.specialJunkI4 = value9;
                            interfaceProxy10.notifyPropertyChanged(42);
                            return;
                        }
                        return;
                    case 10:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl11 = this.this$0;
                        String value10 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl11.specialJunkI5Text);
                        ConfigProxy configProxy11 = tunnelEditorFragmentBindingImpl11.mConfig;
                        if (configProxy11 != null && (interfaceProxy11 = configProxy11.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value10, "value");
                            interfaceProxy11.specialJunkI5 = value10;
                            interfaceProxy11.notifyPropertyChanged(43);
                            return;
                        }
                        return;
                    case 11:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl12 = this.this$0;
                        String value11 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl12.transportPacketJunkSizeText);
                        ConfigProxy configProxy12 = tunnelEditorFragmentBindingImpl12.mConfig;
                        if (configProxy12 != null && (interfaceProxy12 = configProxy12.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value11, "value");
                            interfaceProxy12.transportPacketJunkSize = value11;
                            interfaceProxy12.notifyPropertyChanged(46);
                            return;
                        }
                        return;
                    case 12:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl13 = this.this$0;
                        String value12 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl13.transportPacketMagicHeaderText);
                        ConfigProxy configProxy13 = tunnelEditorFragmentBindingImpl13.mConfig;
                        if (configProxy13 != null && (interfaceProxy13 = configProxy13.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value12, "value");
                            interfaceProxy13.transportPacketMagicHeader = value12;
                            interfaceProxy13.notifyPropertyChanged(47);
                            return;
                        }
                        return;
                    case 13:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl14 = this.this$0;
                        String value13 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl14.underloadPacketMagicHeaderText);
                        ConfigProxy configProxy14 = tunnelEditorFragmentBindingImpl14.mConfig;
                        if (configProxy14 != null && (interfaceProxy14 = configProxy14.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value13, "value");
                            interfaceProxy14.underloadPacketMagicHeader = value13;
                            interfaceProxy14.notifyPropertyChanged(51);
                            return;
                        }
                        return;
                    case 14:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl15 = this.this$0;
                        String value14 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl15.cookieReplyPacketJunkSizeText);
                        ConfigProxy configProxy15 = tunnelEditorFragmentBindingImpl15.mConfig;
                        if (configProxy15 != null && (interfaceProxy15 = configProxy15.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value14, "value");
                            interfaceProxy15.cookieReplyPacketJunkSize = value14;
                            interfaceProxy15.notifyPropertyChanged(8);
                            return;
                        }
                        return;
                    case 15:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl16 = this.this$0;
                        String value15 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl16.dnsServersText);
                        ConfigProxy configProxy16 = tunnelEditorFragmentBindingImpl16.mConfig;
                        if (configProxy16 != null && (interfaceProxy16 = configProxy16.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value15, "value");
                            interfaceProxy16.dnsServers = value15;
                            interfaceProxy16.notifyPropertyChanged(9);
                            return;
                        }
                        return;
                    case 16:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl17 = this.this$0;
                        String value16 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl17.initPacketJunkSizeText);
                        ConfigProxy configProxy17 = tunnelEditorFragmentBindingImpl17.mConfig;
                        if (configProxy17 != null && (interfaceProxy17 = configProxy17.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value16, "value");
                            interfaceProxy17.initPacketJunkSize = value16;
                            interfaceProxy17.notifyPropertyChanged(18);
                            return;
                        }
                        return;
                    case 17:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl18 = this.this$0;
                        String value17 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl18.initPacketMagicHeaderText);
                        ConfigProxy configProxy18 = tunnelEditorFragmentBindingImpl18.mConfig;
                        if (configProxy18 != null && (interfaceProxy18 = configProxy18.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value17, "value");
                            interfaceProxy18.initPacketMagicHeader = value17;
                            interfaceProxy18.notifyPropertyChanged(19);
                            return;
                        }
                        return;
                    case 18:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl19 = this.this$0;
                        String textString2 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl19.interfaceNameText);
                        String str = tunnelEditorFragmentBindingImpl19.mName;
                        if (tunnelEditorFragmentBindingImpl19 != null) {
                            tunnelEditorFragmentBindingImpl19.setName(textString2);
                            return;
                        }
                        return;
                    case 19:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl20 = this.this$0;
                        String value18 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl20.junkPacketCountText);
                        ConfigProxy configProxy19 = tunnelEditorFragmentBindingImpl20.mConfig;
                        if (configProxy19 != null && (interfaceProxy19 = configProxy19.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value18, "value");
                            interfaceProxy19.junkPacketCount = value18;
                            interfaceProxy19.notifyPropertyChanged(23);
                            return;
                        }
                        return;
                    case 20:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl21 = this.this$0;
                        String value19 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl21.junkPacketMaxSizeText);
                        ConfigProxy configProxy20 = tunnelEditorFragmentBindingImpl21.mConfig;
                        if (configProxy20 != null && (interfaceProxy20 = configProxy20.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value19, "value");
                            interfaceProxy20.junkPacketMaxSize = value19;
                            interfaceProxy20.notifyPropertyChanged(24);
                            return;
                        }
                        return;
                    default:
                        TunnelEditorFragmentBindingImpl tunnelEditorFragmentBindingImpl22 = this.this$0;
                        String value20 = FragmentKt.getTextString(tunnelEditorFragmentBindingImpl22.junkPacketMinSizeText);
                        ConfigProxy configProxy21 = tunnelEditorFragmentBindingImpl22.mConfig;
                        if (configProxy21 != null && (interfaceProxy21 = configProxy21.f0interface) != null) {
                            Intrinsics.checkNotNullParameter(value20, "value");
                            interfaceProxy21.junkPacketMinSize = value20;
                            interfaceProxy21.notifyPropertyChanged(25);
                            return;
                        }
                        return;
                }
            }
        };
        this.mDirtyFlags = -1L;
        this.addPeerButton.setTag(null);
        this.addressesLabelText.setTag(null);
        this.cookieReplyPacketJunkSizeText.setTag(null);
        this.dnsServersText.setTag(null);
        this.initPacketJunkSizeText.setTag(null);
        this.initPacketMagicHeaderText.setTag(null);
        this.interfaceNameText.setTag(null);
        this.junkPacketCountText.setTag(null);
        this.junkPacketMaxSizeText.setTag(null);
        this.junkPacketMinSizeText.setTag(null);
        this.listenPortText.setTag(null);
        this.mainContainer.setTag(null);
        this.mtuText.setTag(null);
        this.peersLayout.setTag(null);
        this.privateKeyText.setTag(null);
        this.publicKeyText.setTag(null);
        this.responsePacketJunkSizeText.setTag(null);
        this.responsePacketMagicHeaderText.setTag(null);
        this.setExcludedApplications.setTag(null);
        this.specialJunkI1Text.setTag(null);
        this.specialJunkI2Text.setTag(null);
        this.specialJunkI3Text.setTag(null);
        this.specialJunkI4Text.setTag(null);
        this.specialJunkI5Text.setTag(null);
        this.transportPacketJunkSizeText.setTag(null);
        this.transportPacketMagicHeaderText.setTag(null);
        this.underloadPacketMagicHeaderText.setTag(null);
        setRootTag(view);
        this.mCallback2 = new Preference.AnonymousClass1(this);
        synchronized (this) {
            this.mDirtyFlags = 536870912L;
        }
        requestRebind();
    }

    @Override // com.portal.wg.lite.generated.callback.OnClickListener$Listener
    public final void _internalCallbackOnClick() {
        ConfigProxy configProxy = this.mConfig;
        if (configProxy != null) {
            PeerProxy peerProxy = new PeerProxy();
            configProxy.peers.add(peerProxy);
            peerProxy.bind(configProxy);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x062a  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:261:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x028d  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void executeBindings() {
        long j;
        long j2;
        long j3;
        long j4;
        String str;
        int i;
        ObservableList observableList;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        boolean z;
        InterfaceProxy interfaceProxy;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        ObservableList observableList2;
        String str23;
        TunnelEditorPeerBindingImpl.OnClickListenerImpl onClickListenerImpl;
        SearchView.AnonymousClass3 anonymousClass3;
        TunnelEditorPeerBindingImpl.OnClickListenerImpl onClickListenerImpl2;
        long j5;
        SearchView.AnonymousClass3 anonymousClass32;
        boolean z2;
        int i2;
        boolean z3;
        TunnelEditorPeerBindingImpl.OnClickListenerImpl onClickListenerImpl3;
        TunnelEditorFragment tunnelEditorFragment;
        String str24;
        String str25;
        long j6;
        long j7;
        ObservableList observableList3;
        InterfaceProxy interfaceProxy2;
        ObservableList observableList4;
        SearchView.AnonymousClass3 anonymousClass33;
        String str26;
        String str27;
        InterfaceProxy interfaceProxy3;
        String str28;
        String str29;
        String str30;
        String str31;
        String str32;
        String str33;
        String str34;
        int i3;
        boolean z4;
        String str35;
        String str36;
        String str37;
        String str38;
        String str39;
        String str40;
        String str41;
        String str42;
        String str43;
        String str44;
        String str45;
        String str46;
        String str47;
        ObservableList observableList5;
        int i4;
        boolean z5;
        long j8;
        String str48;
        String str49;
        String str50;
        String str51;
        String str52;
        String str53;
        String str54;
        String str55;
        String str56;
        String str57;
        String str58;
        String str59;
        String str60;
        String str61;
        ObservableList observableList6;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ConfigProxy configProxy = this.mConfig;
        TunnelEditorFragment tunnelEditorFragment2 = this.mFragment;
        String str62 = this.mName;
        if ((1073741759 & j) != 0) {
            if ((j & 1073741723) != 0) {
                if (configProxy != null) {
                    interfaceProxy3 = configProxy.f0interface;
                } else {
                    interfaceProxy3 = null;
                }
                updateRegistration(1, interfaceProxy3);
                if ((j & 536903698) != 0 && interfaceProxy3 != null) {
                    str30 = interfaceProxy3.junkPacketMaxSize;
                } else {
                    str30 = null;
                }
                if ((j & 541065234) != 0 && interfaceProxy3 != null) {
                    j2 = 536871442;
                    str31 = interfaceProxy3.underloadPacketMagicHeader;
                } else {
                    j2 = 536871442;
                    str31 = null;
                }
                if ((j & 671088658) != 0 && interfaceProxy3 != null) {
                    str32 = interfaceProxy3.specialJunkI4;
                } else {
                    str32 = null;
                }
                if ((j & 536871058) != 0 && interfaceProxy3 != null) {
                    j3 = 536871954;
                    str33 = interfaceProxy3.privateKey;
                } else {
                    j3 = 536871954;
                    str33 = null;
                }
                if ((j & 553648146) != 0 && interfaceProxy3 != null) {
                    str34 = interfaceProxy3.specialJunkI1;
                } else {
                    str34 = null;
                }
                if ((j & 805306386) != 0 && interfaceProxy3 != null) {
                    str29 = interfaceProxy3.specialJunkI5;
                } else {
                    str29 = null;
                }
                long j9 = j & 536870939;
                if (j9 != 0) {
                    if (interfaceProxy3 != null) {
                        observableList6 = interfaceProxy3.includedApplications;
                    } else {
                        observableList6 = null;
                    }
                    updateRegistration(3, observableList6);
                    if (observableList6 != null) {
                        i4 = observableList6.size();
                    } else {
                        i4 = 0;
                    }
                    if (i4 > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (j9 != 0) {
                        j = z5 ? j | 2147483648L : j | 1073741824;
                    }
                } else {
                    i4 = 0;
                    z5 = false;
                }
                if ((j & 536872978) != 0 && interfaceProxy3 != null) {
                    str28 = interfaceProxy3.dnsServers;
                } else {
                    str28 = null;
                }
                if ((j & 537133074) != 0 && interfaceProxy3 != null) {
                    j8 = j;
                    str48 = interfaceProxy3.cookieReplyPacketJunkSize;
                } else {
                    j8 = j;
                    str48 = null;
                }
                if ((j8 & 537919506) != 0 && interfaceProxy3 != null) {
                    str49 = interfaceProxy3.initPacketMagicHeader;
                } else {
                    str49 = null;
                }
                if ((j8 & 537395218) != 0 && interfaceProxy3 != null) {
                    str35 = str48;
                    str50 = interfaceProxy3.transportPacketJunkSize;
                } else {
                    str35 = str48;
                    str50 = null;
                }
                if ((j8 & 545259538) != 0 && interfaceProxy3 != null) {
                    str36 = str50;
                    str51 = interfaceProxy3.transportPacketMagicHeader;
                } else {
                    str36 = str50;
                    str51 = null;
                }
                if ((j8 & 536875026) != 0 && interfaceProxy3 != null) {
                    str37 = str51;
                    str52 = interfaceProxy3.mtu;
                } else {
                    str37 = str51;
                    str52 = null;
                }
                if ((j8 & 570425362) != 0 && interfaceProxy3 != null) {
                    str38 = str52;
                    str53 = interfaceProxy3.specialJunkI2;
                } else {
                    str38 = str52;
                    str53 = null;
                }
                if ((j8 & 537002002) != 0 && interfaceProxy3 != null) {
                    str39 = str53;
                    str54 = interfaceProxy3.responsePacketJunkSize;
                } else {
                    str39 = str53;
                    str54 = null;
                }
                if ((j8 & 538968082) != 0 && interfaceProxy3 != null) {
                    str40 = str54;
                    str55 = interfaceProxy3.responsePacketMagicHeader;
                } else {
                    str40 = str54;
                    str55 = null;
                }
                if ((j8 & 536879122) != 0 && interfaceProxy3 != null) {
                    str41 = str55;
                    str56 = interfaceProxy3.junkPacketCount;
                } else {
                    str41 = str55;
                    str56 = null;
                }
                if ((j8 & 536871186) != 0 && interfaceProxy3 != null) {
                    str42 = str56;
                    try {
                        str43 = str49;
                    } catch (KeyFormatException unused) {
                        str43 = str49;
                    }
                    try {
                        str57 = ((Key) new KeyPair(Key.fromBase64(interfaceProxy3.privateKey)).publicKey).toBase64();
                    } catch (KeyFormatException unused2) {
                        str57 = "";
                        if ((j8 & 536887314) == 0) {
                        }
                        str58 = null;
                        if ((j8 & 603979794) == 0) {
                        }
                        str44 = str57;
                        str59 = null;
                        if ((j8 & j3) == 0) {
                        }
                        str45 = str59;
                        str60 = null;
                        if ((j8 & j2) == 0) {
                        }
                        str46 = str60;
                        str61 = null;
                        if ((j8 & 536936466) == 0) {
                        }
                        str47 = str61;
                        boolean z6 = z5;
                        str27 = str58;
                        j = j8;
                        z4 = z6;
                        i3 = i4;
                        str26 = null;
                        if ((j & 536870964) == 0) {
                        }
                        if ((j4 & 536870964) == 0) {
                        }
                        observableList2 = observableList;
                        str23 = str8;
                        onClickListenerImpl = null;
                        anonymousClass3 = null;
                        onClickListenerImpl2 = null;
                        j5 = j4 & 1073741824;
                        if (j5 == 0) {
                        }
                        if ((j4 & 2147483648L) == 0) {
                        }
                        if ((j4 & 8589934592L) == 0) {
                        }
                        if ((j4 & 1073741824) == 0) {
                        }
                        j6 = j4 & 536870939;
                        if (j6 == 0) {
                        }
                        if ((j4 & 536870912) != 0) {
                        }
                        if ((j4 & j2) != 0) {
                        }
                        if ((j4 & 537133074) != 0) {
                        }
                        if ((j4 & 536872978) != 0) {
                        }
                        if ((j4 & 536936466) != 0) {
                        }
                        if ((j4 & 537919506) != 0) {
                        }
                        if ((j4 & 536870976) != 0) {
                        }
                        if ((j4 & 536879122) != 0) {
                        }
                        if ((j4 & 536903698) != 0) {
                        }
                        if ((j4 & 536887314) != 0) {
                        }
                        if ((j4 & j3) != 0) {
                        }
                        if ((j4 & 536875026) != 0) {
                        }
                        j7 = j4 & 536870964;
                        if (j7 == 0) {
                        }
                        if ((j4 & 536870944) != 0) {
                        }
                        if ((j4 & 536871058) != 0) {
                        }
                        if ((j4 & 536871186) != 0) {
                        }
                        if ((j4 & 537002002) != 0) {
                        }
                        if ((j4 & 538968082) != 0) {
                        }
                        if (j6 != 0) {
                        }
                        if ((j4 & 553648146) != 0) {
                        }
                        if ((j4 & 570425362) != 0) {
                        }
                        if ((j4 & 603979794) != 0) {
                        }
                        if ((j4 & 671088658) != 0) {
                        }
                        if ((j4 & 805306386) != 0) {
                        }
                        if ((j4 & 537395218) != 0) {
                        }
                        if ((j4 & 545259538) != 0) {
                        }
                        if ((j4 & 541065234) != 0) {
                        }
                        if (j7 == 0) {
                        }
                    }
                } else {
                    str42 = str56;
                    str43 = str49;
                    str57 = null;
                }
                if ((j8 & 536887314) == 0 && interfaceProxy3 != null) {
                    str58 = interfaceProxy3.junkPacketMinSize;
                } else {
                    str58 = null;
                }
                if ((j8 & 603979794) == 0 && interfaceProxy3 != null) {
                    str44 = str57;
                    str59 = interfaceProxy3.specialJunkI3;
                } else {
                    str44 = str57;
                    str59 = null;
                }
                if ((j8 & j3) == 0 && interfaceProxy3 != null) {
                    str45 = str59;
                    str60 = interfaceProxy3.listenPort;
                } else {
                    str45 = str59;
                    str60 = null;
                }
                if ((j8 & j2) == 0 && interfaceProxy3 != null) {
                    str46 = str60;
                    str61 = interfaceProxy3.addresses;
                } else {
                    str46 = str60;
                    str61 = null;
                }
                if ((j8 & 536936466) == 0 && interfaceProxy3 != null) {
                    str47 = str61;
                    int i5 = i4;
                    str26 = interfaceProxy3.initPacketJunkSize;
                    boolean z7 = z5;
                    str27 = str58;
                    j = j8;
                    i3 = i5;
                    z4 = z7;
                } else {
                    str47 = str61;
                    boolean z62 = z5;
                    str27 = str58;
                    j = j8;
                    z4 = z62;
                    i3 = i4;
                    str26 = null;
                }
            } else {
                j2 = 536871442;
                j3 = 536871954;
                str26 = null;
                str27 = null;
                interfaceProxy3 = null;
                str28 = null;
                str29 = null;
                str30 = null;
                str31 = null;
                str32 = null;
                str33 = null;
                str34 = null;
                i3 = 0;
                z4 = false;
                str35 = null;
                str36 = null;
                str37 = null;
                str38 = null;
                str39 = null;
                str40 = null;
                str41 = null;
                str42 = null;
                str43 = null;
                str44 = null;
                str45 = null;
                str46 = null;
                str47 = null;
            }
            if ((j & 536870964) == 0) {
                long j10 = j;
                if (configProxy != null) {
                    observableList5 = configProxy.peers;
                } else {
                    observableList5 = null;
                }
                updateRegistration(2, observableList5);
                String str63 = str46;
                str20 = str33;
                str9 = str63;
                i = i3;
                str21 = str37;
                str22 = str45;
                str11 = str31;
                str19 = str44;
                str7 = str30;
                str18 = str40;
                str6 = str43;
                str14 = str32;
                str8 = str38;
                str17 = str41;
                str12 = str36;
                str15 = str39;
                interfaceProxy = interfaceProxy3;
                str13 = str29;
                str3 = str27;
                str5 = str28;
                str4 = str35;
                str2 = str26;
                z = z4;
                j4 = j10;
                observableList = observableList5;
                str = str42;
                str16 = str34;
                str10 = str47;
            } else {
                long j11 = j;
                String str64 = str46;
                str20 = str33;
                str9 = str64;
                i = i3;
                str21 = str37;
                str = str42;
                str22 = str45;
                str11 = str31;
                str16 = str34;
                str19 = str44;
                str10 = str47;
                str7 = str30;
                str18 = str40;
                str6 = str43;
                str14 = str32;
                str8 = str38;
                str17 = str41;
                str12 = str36;
                str15 = str39;
                interfaceProxy = interfaceProxy3;
                str13 = str29;
                str3 = str27;
                str5 = str28;
                str4 = str35;
                str2 = str26;
                z = z4;
                j4 = j11;
                observableList = null;
            }
        } else {
            j2 = 536871442;
            j3 = 536871954;
            j4 = j;
            str = null;
            i = 0;
            observableList = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
            str9 = null;
            str10 = null;
            z = false;
            interfaceProxy = null;
            str11 = null;
            str12 = null;
            str13 = null;
            str14 = null;
            str15 = null;
            str16 = null;
            str17 = null;
            str18 = null;
            str19 = null;
            str20 = null;
            str21 = null;
            str22 = null;
        }
        if ((j4 & 536870964) == 0 && (j4 & 536870944) != 0 && tunnelEditorFragment2 != null) {
            observableList2 = observableList;
            TunnelEditorPeerBindingImpl.OnClickListenerImpl onClickListenerImpl4 = this.mFragmentOnRequestSetExcludedIncludedApplicationsAndroidViewViewOnClickListener;
            if (onClickListenerImpl4 == null) {
                str23 = str8;
                onClickListenerImpl4 = new TunnelEditorPeerBindingImpl.OnClickListenerImpl(1);
                this.mFragmentOnRequestSetExcludedIncludedApplicationsAndroidViewViewOnClickListener = onClickListenerImpl4;
            } else {
                str23 = str8;
            }
            onClickListenerImpl4.value = tunnelEditorFragment2;
            SearchView.AnonymousClass3 anonymousClass34 = this.mFragmentOnKeyFocusChangeAndroidViewViewOnFocusChangeListener;
            if (anonymousClass34 == null) {
                onClickListenerImpl2 = onClickListenerImpl4;
                anonymousClass34 = new SearchView.AnonymousClass3(1);
                this.mFragmentOnKeyFocusChangeAndroidViewViewOnFocusChangeListener = anonymousClass34;
            } else {
                onClickListenerImpl2 = onClickListenerImpl4;
            }
            anonymousClass34.this$0 = tunnelEditorFragment2;
            onClickListenerImpl = this.mFragmentOnKeyClickAndroidViewViewOnClickListener;
            if (onClickListenerImpl == null) {
                anonymousClass33 = anonymousClass34;
                onClickListenerImpl = new TunnelEditorPeerBindingImpl.OnClickListenerImpl(2);
                this.mFragmentOnKeyClickAndroidViewViewOnClickListener = onClickListenerImpl;
            } else {
                anonymousClass33 = anonymousClass34;
            }
            onClickListenerImpl.value = tunnelEditorFragment2;
            anonymousClass3 = anonymousClass33;
        } else {
            observableList2 = observableList;
            str23 = str8;
            onClickListenerImpl = null;
            anonymousClass3 = null;
            onClickListenerImpl2 = null;
        }
        j5 = j4 & 1073741824;
        if (j5 == 0) {
            if (configProxy != null) {
                interfaceProxy2 = configProxy.f0interface;
            } else {
                interfaceProxy2 = interfaceProxy;
            }
            anonymousClass32 = anonymousClass3;
            updateRegistration(1, interfaceProxy2);
            if (interfaceProxy2 != null) {
                observableList4 = interfaceProxy2.excludedApplications;
            } else {
                observableList4 = null;
            }
            updateRegistration(0, observableList4);
            if (observableList4 != null) {
                i2 = observableList4.size();
            } else {
                i2 = 0;
            }
            if (i2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (j5 != 0) {
                if (z2) {
                    j4 |= 8589934592L;
                } else {
                    j4 |= 4294967296L;
                }
            }
        } else {
            anonymousClass32 = anonymousClass3;
            z2 = false;
            i2 = 0;
        }
        if ((j4 & 2147483648L) == 0) {
            z3 = z2;
            onClickListenerImpl3 = onClickListenerImpl;
            tunnelEditorFragment = tunnelEditorFragment2;
            str24 = this.setExcludedApplications.getResources().getQuantityString(R.plurals.set_included_applications, i, Integer.valueOf(i));
        } else {
            z3 = z2;
            onClickListenerImpl3 = onClickListenerImpl;
            tunnelEditorFragment = tunnelEditorFragment2;
            str24 = null;
        }
        if ((j4 & 8589934592L) == 0) {
            str25 = this.setExcludedApplications.getResources().getQuantityString(R.plurals.set_excluded_applications, i2, Integer.valueOf(i2));
        } else {
            str25 = null;
        }
        if ((j4 & 1073741824) == 0) {
            if (!z3) {
                str25 = this.setExcludedApplications.getResources().getString(R.string.all_applications);
            }
        } else {
            str25 = null;
        }
        j6 = j4 & 536870939;
        if (j6 == 0) {
            if (!z) {
                str24 = str25;
            }
        } else {
            str24 = null;
        }
        if ((j4 & 536870912) != 0) {
            this.addPeerButton.setOnClickListener(this.mCallback2);
            FragmentKt.setTextWatcher(this.addressesLabelText, this.addressesLabelTextandroidTextAttrChanged);
            FragmentKt.setTextWatcher(this.cookieReplyPacketJunkSizeText, this.cookieReplyPacketJunkSizeTextandroidTextAttrChanged);
            FragmentKt.setTextWatcher(this.dnsServersText, this.dnsServersTextandroidTextAttrChanged);
            FragmentKt.setTextWatcher(this.initPacketJunkSizeText, this.initPacketJunkSizeTextandroidTextAttrChanged);
            FragmentKt.setTextWatcher(this.initPacketMagicHeaderText, this.initPacketMagicHeaderTextandroidTextAttrChanged);
            ResultKt.setFilter(this.interfaceNameText, new KeyInputFilter(1));
            FragmentKt.setTextWatcher(this.interfaceNameText, this.interfaceNameTextandroidTextAttrChanged);
            FragmentKt.setTextWatcher(this.junkPacketCountText, this.junkPacketCountTextandroidTextAttrChanged);
            FragmentKt.setTextWatcher(this.junkPacketMaxSizeText, this.junkPacketMaxSizeTextandroidTextAttrChanged);
            FragmentKt.setTextWatcher(this.junkPacketMinSizeText, this.junkPacketMinSizeTextandroidTextAttrChanged);
            FragmentKt.setTextWatcher(this.listenPortText, this.listenPortTextandroidTextAttrChanged);
            FragmentKt.setTextWatcher(this.mtuText, this.mtuTextandroidTextAttrChanged);
            ResultKt.setFilter(this.privateKeyText, new KeyInputFilter(0));
            FragmentKt.setTextWatcher(this.privateKeyText, this.privateKeyTextandroidTextAttrChanged);
            TextInputEditText textInputEditText = this.publicKeyText;
            TunnelDetailPeerBindingImpl.OnClickListenerImpl onClickListenerImpl5 = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
            if (onClickListenerImpl5 == null) {
                onClickListenerImpl5 = new TunnelDetailPeerBindingImpl.OnClickListenerImpl(2);
                this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl5;
            }
            textInputEditText.setOnClickListener(onClickListenerImpl5);
            FragmentKt.setTextWatcher(this.responsePacketJunkSizeText, this.responsePacketJunkSizeTextandroidTextAttrChanged);
            FragmentKt.setTextWatcher(this.responsePacketMagicHeaderText, this.responsePacketMagicHeaderTextandroidTextAttrChanged);
            FragmentKt.setTextWatcher(this.specialJunkI1Text, this.specialJunkI1TextandroidTextAttrChanged);
            FragmentKt.setTextWatcher(this.specialJunkI2Text, this.specialJunkI2TextandroidTextAttrChanged);
            FragmentKt.setTextWatcher(this.specialJunkI3Text, this.specialJunkI3TextandroidTextAttrChanged);
            FragmentKt.setTextWatcher(this.specialJunkI4Text, this.specialJunkI4TextandroidTextAttrChanged);
            FragmentKt.setTextWatcher(this.specialJunkI5Text, this.specialJunkI5TextandroidTextAttrChanged);
            FragmentKt.setTextWatcher(this.transportPacketJunkSizeText, this.transportPacketJunkSizeTextandroidTextAttrChanged);
            FragmentKt.setTextWatcher(this.transportPacketMagicHeaderText, this.transportPacketMagicHeaderTextandroidTextAttrChanged);
            FragmentKt.setTextWatcher(this.underloadPacketMagicHeaderText, this.underloadPacketMagicHeaderTextandroidTextAttrChanged);
        }
        if ((j4 & j2) != 0) {
            FragmentKt.setText(this.addressesLabelText, str10);
        }
        if ((j4 & 537133074) != 0) {
            FragmentKt.setText(this.cookieReplyPacketJunkSizeText, str4);
        }
        if ((j4 & 536872978) != 0) {
            FragmentKt.setText(this.dnsServersText, str5);
        }
        if ((j4 & 536936466) != 0) {
            FragmentKt.setText(this.initPacketJunkSizeText, str2);
        }
        if ((j4 & 537919506) != 0) {
            FragmentKt.setText(this.initPacketMagicHeaderText, str6);
        }
        if ((j4 & 536870976) != 0) {
            FragmentKt.setText(this.interfaceNameText, str62);
        }
        if ((j4 & 536879122) != 0) {
            FragmentKt.setText(this.junkPacketCountText, str);
        }
        if ((j4 & 536903698) != 0) {
            FragmentKt.setText(this.junkPacketMaxSizeText, str7);
        }
        if ((j4 & 536887314) != 0) {
            FragmentKt.setText(this.junkPacketMinSizeText, str3);
        }
        if ((j4 & j3) != 0) {
            FragmentKt.setText(this.listenPortText, str9);
        }
        if ((j4 & 536875026) != 0) {
            FragmentKt.setText(this.mtuText, str23);
        }
        j7 = j4 & 536870964;
        if (j7 == 0) {
            LinearLayout view = this.peersLayout;
            ObservableList observableList7 = this.mOldConfigPeers;
            int i6 = this.mOldAndroidLayoutTunnelEditorPeer;
            Intrinsics.checkNotNullParameter(view, "view");
            observableList3 = observableList2;
            if (observableList7 != observableList3 || i6 != R.layout.tunnel_editor_peer) {
                int i7 = ListenerUtil.$r8$clinit;
                ItemChangeListener itemChangeListener = (ItemChangeListener) view.getTag(R.id.item_change_listener);
                if (itemChangeListener != null && observableList7 != null && i6 != R.layout.tunnel_editor_peer) {
                    itemChangeListener.setList(null);
                    view.getTag(R.id.item_change_listener);
                    view.setTag(R.id.item_change_listener, null);
                    itemChangeListener = null;
                }
                if (observableList3 != null) {
                    if (itemChangeListener == null) {
                        itemChangeListener = new ItemChangeListener(view, tunnelEditorFragment);
                        view.getTag(R.id.item_change_listener);
                        view.setTag(R.id.item_change_listener, itemChangeListener);
                    }
                    itemChangeListener.setList(observableList3);
                }
            }
        } else {
            observableList3 = observableList2;
        }
        if ((j4 & 536870944) != 0) {
            this.privateKeyText.setOnClickListener(onClickListenerImpl3);
            TextInputEditText view2 = this.privateKeyText;
            Intrinsics.checkNotNullParameter(view2, "view");
            view2.setOnFocusChangeListener(anonymousClass32);
            this.setExcludedApplications.setOnClickListener(onClickListenerImpl2);
        }
        if ((j4 & 536871058) != 0) {
            FragmentKt.setText(this.privateKeyText, str20);
        }
        if ((j4 & 536871186) != 0) {
            FragmentKt.setText(this.publicKeyText, str19);
        }
        if ((j4 & 537002002) != 0) {
            FragmentKt.setText(this.responsePacketJunkSizeText, str18);
        }
        if ((j4 & 538968082) != 0) {
            FragmentKt.setText(this.responsePacketMagicHeaderText, str17);
        }
        if (j6 != 0) {
            FragmentKt.setText(this.setExcludedApplications, str24);
        }
        if ((j4 & 553648146) != 0) {
            FragmentKt.setText(this.specialJunkI1Text, str16);
        }
        if ((j4 & 570425362) != 0) {
            FragmentKt.setText(this.specialJunkI2Text, str15);
        }
        if ((j4 & 603979794) != 0) {
            FragmentKt.setText(this.specialJunkI3Text, str22);
        }
        if ((j4 & 671088658) != 0) {
            FragmentKt.setText(this.specialJunkI4Text, str14);
        }
        if ((j4 & 805306386) != 0) {
            FragmentKt.setText(this.specialJunkI5Text, str13);
        }
        if ((j4 & 537395218) != 0) {
            FragmentKt.setText(this.transportPacketJunkSizeText, str12);
        }
        if ((j4 & 545259538) != 0) {
            FragmentKt.setText(this.transportPacketMagicHeaderText, str21);
        }
        if ((j4 & 541065234) != 0) {
            FragmentKt.setText(this.underloadPacketMagicHeaderText, str11);
        }
        if (j7 == 0) {
            this.mOldConfigPeers = observableList3;
            this.mOldAndroidLayoutTunnelEditorPeer = R.layout.tunnel_editor_peer;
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
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (i2 == 0) {
                            synchronized (this) {
                                this.mDirtyFlags |= 8;
                            }
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                if (i2 == 0) {
                    synchronized (this) {
                        this.mDirtyFlags |= 4;
                    }
                    return true;
                }
                return false;
            }
            if (i2 == 0) {
                synchronized (this) {
                    this.mDirtyFlags |= 2;
                }
                return true;
            }
            if (i2 == 33) {
                synchronized (this) {
                    this.mDirtyFlags |= 128;
                }
                return true;
            }
            if (i2 == 34) {
                synchronized (this) {
                    this.mDirtyFlags |= 256;
                }
                return true;
            }
            if (i2 == 2) {
                synchronized (this) {
                    this.mDirtyFlags |= 512;
                }
                return true;
            }
            if (i2 == 28) {
                synchronized (this) {
                    this.mDirtyFlags |= 1024;
                }
                return true;
            }
            if (i2 == 9) {
                synchronized (this) {
                    this.mDirtyFlags |= 2048;
                }
                return true;
            }
            if (i2 == 29) {
                synchronized (this) {
                    this.mDirtyFlags |= 4096;
                }
                return true;
            }
            if (i2 == 23) {
                synchronized (this) {
                    this.mDirtyFlags |= 8192;
                }
                return true;
            }
            if (i2 == 25) {
                synchronized (this) {
                    this.mDirtyFlags |= 16384;
                }
                return true;
            }
            if (i2 == 24) {
                synchronized (this) {
                    this.mDirtyFlags |= 32768;
                }
                return true;
            }
            if (i2 == 18) {
                synchronized (this) {
                    this.mDirtyFlags |= 65536;
                }
                return true;
            }
            if (i2 == 35) {
                synchronized (this) {
                    this.mDirtyFlags |= 131072;
                }
                return true;
            }
            if (i2 == 8) {
                synchronized (this) {
                    this.mDirtyFlags |= 262144;
                }
                return true;
            }
            if (i2 == 46) {
                synchronized (this) {
                    this.mDirtyFlags |= 524288;
                }
                return true;
            }
            if (i2 == 19) {
                synchronized (this) {
                    this.mDirtyFlags |= 1048576;
                }
                return true;
            }
            if (i2 == 36) {
                synchronized (this) {
                    this.mDirtyFlags |= 2097152;
                }
                return true;
            }
            if (i2 == 51) {
                synchronized (this) {
                    this.mDirtyFlags |= 4194304;
                }
                return true;
            }
            if (i2 == 47) {
                synchronized (this) {
                    this.mDirtyFlags |= 8388608;
                }
                return true;
            }
            if (i2 == 39) {
                synchronized (this) {
                    this.mDirtyFlags |= 16777216;
                }
                return true;
            }
            if (i2 == 40) {
                synchronized (this) {
                    this.mDirtyFlags |= 33554432;
                }
                return true;
            }
            if (i2 == 41) {
                synchronized (this) {
                    this.mDirtyFlags |= 67108864;
                }
                return true;
            }
            if (i2 == 42) {
                synchronized (this) {
                    this.mDirtyFlags |= 134217728;
                }
                return true;
            }
            if (i2 == 43) {
                synchronized (this) {
                    this.mDirtyFlags |= 268435456;
                }
                return true;
            }
            if (i2 == 17) {
                synchronized (this) {
                    this.mDirtyFlags |= 8;
                }
                return true;
            }
            if (i2 == 11) {
                synchronized (this) {
                    this.mDirtyFlags |= 1;
                }
                return true;
            }
            return false;
        }
        if (i2 == 0) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        return false;
    }

    @Override // com.portal.wg.lite.databinding.TunnelEditorFragmentBinding
    public final void setConfig(ConfigProxy configProxy) {
        this.mConfig = configProxy;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(6);
        requestRebind();
    }

    @Override // com.portal.wg.lite.databinding.TunnelEditorFragmentBinding
    public final void setFragment(TunnelEditorFragment tunnelEditorFragment) {
        this.mFragment = tunnelEditorFragment;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(16);
        requestRebind();
    }

    @Override // com.portal.wg.lite.databinding.TunnelEditorFragmentBinding
    public final void setName(String str) {
        this.mName = str;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(30);
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean setVariable(int i, Object obj) {
        if (6 == i) {
            setConfig((ConfigProxy) obj);
            return true;
        }
        if (16 == i) {
            setFragment((TunnelEditorFragment) obj);
            return true;
        }
        if (30 == i) {
            setName((String) obj);
            return true;
        }
        return false;
    }
}
