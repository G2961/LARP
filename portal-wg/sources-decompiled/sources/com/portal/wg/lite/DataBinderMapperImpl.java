package com.portal.wg.lite;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.ViewDataBinding;
import androidx.datastore.preferences.PreferencesProto$Value;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.portal.wg.lite.databinding.AppListDialogFragmentBindingImpl;
import com.portal.wg.lite.databinding.AppListItemBindingImpl;
import com.portal.wg.lite.databinding.ConfigNamingDialogFragmentBinding;
import com.portal.wg.lite.databinding.ConfigNamingDialogFragmentBindingImpl;
import com.portal.wg.lite.databinding.TunnelDetailFragmentBinding;
import com.portal.wg.lite.databinding.TunnelDetailFragmentBindingImpl;
import com.portal.wg.lite.databinding.TunnelDetailPeerBinding;
import com.portal.wg.lite.databinding.TunnelDetailPeerBindingImpl;
import com.portal.wg.lite.databinding.TunnelEditorFragmentBindingImpl;
import com.portal.wg.lite.databinding.TunnelEditorPeerBindingImpl;
import com.portal.wg.lite.databinding.TunnelListFragmentBindingImpl;
import com.portal.wg.lite.databinding.TunnelListItemBinding;
import com.portal.wg.lite.databinding.TunnelListItemBindingImpl;
import com.portal.wg.lite.databinding.TvActivityBindingImpl;
import com.portal.wg.lite.databinding.TvFileListItemBindingImpl;
import com.portal.wg.lite.databinding.TvTunnelListItemBindingImpl;
import com.portal.wg.lite.widget.MultiselectableRelativeLayout;
import com.portal.wg.lite.widget.ToggleSwitch;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    public static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(12);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(R.layout.app_list_dialog_fragment, 1);
        sparseIntArray.put(R.layout.app_list_item, 2);
        sparseIntArray.put(R.layout.config_naming_dialog_fragment, 3);
        sparseIntArray.put(R.layout.tunnel_detail_fragment, 4);
        sparseIntArray.put(R.layout.tunnel_detail_peer, 5);
        sparseIntArray.put(R.layout.tunnel_editor_fragment, 6);
        sparseIntArray.put(R.layout.tunnel_editor_peer, 7);
        sparseIntArray.put(R.layout.tunnel_list_fragment, 8);
        sparseIntArray.put(R.layout.tunnel_list_item, 9);
        sparseIntArray.put(R.layout.tv_activity, 10);
        sparseIntArray.put(R.layout.tv_file_list_item, 11);
        sparseIntArray.put(R.layout.tv_tunnel_list_item, 12);
    }

    @Override // androidx.databinding.DataBinderMapper
    public final List collectDependencies() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [com.portal.wg.lite.databinding.TunnelDetailFragmentBindingImpl, com.portal.wg.lite.databinding.TunnelDetailFragmentBinding, androidx.databinding.ViewDataBinding] */
    /* JADX WARN: Type inference failed for: r1v63, types: [com.portal.wg.lite.databinding.TunnelDetailPeerBindingImpl, com.portal.wg.lite.databinding.TunnelDetailPeerBinding, androidx.databinding.ViewDataBinding] */
    /* JADX WARN: Type inference failed for: r1v81, types: [com.portal.wg.lite.databinding.TunnelListItemBinding, com.portal.wg.lite.databinding.TunnelListItemBindingImpl, java.lang.Object, androidx.databinding.ViewDataBinding] */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.portal.wg.lite.databinding.ConfigNamingDialogFragmentBinding, com.portal.wg.lite.databinding.ConfigNamingDialogFragmentBindingImpl, androidx.databinding.ViewDataBinding] */
    @Override // androidx.databinding.DataBinderMapper
    public final ViewDataBinding getDataBinder(View view, int i) {
        int i2 = INTERNAL_LAYOUT_ID_LOOKUP.get(i);
        if (i2 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i2) {
                    case 1:
                        if ("layout/app_list_dialog_fragment_0".equals(tag)) {
                            return new AppListDialogFragmentBindingImpl(view);
                        }
                        throw new IllegalArgumentException("The tag for app_list_dialog_fragment is invalid. Received: " + tag);
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        if ("layout/app_list_item_0".equals(tag)) {
                            return new AppListItemBindingImpl(view);
                        }
                        throw new IllegalArgumentException("The tag for app_list_item is invalid. Received: " + tag);
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        if ("layout/config_naming_dialog_fragment_0".equals(tag)) {
                            Object[] mapBindings = ViewDataBinding.mapBindings(view, 3, ConfigNamingDialogFragmentBindingImpl.sViewsWithIds);
                            ?? configNamingDialogFragmentBinding = new ConfigNamingDialogFragmentBinding(view, (TextInputEditText) mapBindings[1], (TextInputLayout) mapBindings[2]);
                            configNamingDialogFragmentBinding.mDirtyFlags = -1L;
                            ((FrameLayout) mapBindings[0]).setTag(null);
                            configNamingDialogFragmentBinding.tunnelNameText.setTag(null);
                            configNamingDialogFragmentBinding.setRootTag(view);
                            synchronized (configNamingDialogFragmentBinding) {
                                configNamingDialogFragmentBinding.mDirtyFlags = 1L;
                            }
                            configNamingDialogFragmentBinding.requestRebind();
                            return configNamingDialogFragmentBinding;
                        }
                        throw new IllegalArgumentException("The tag for config_naming_dialog_fragment is invalid. Received: " + tag);
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        if ("layout/tunnel_detail_fragment_0".equals(tag)) {
                            Object[] mapBindings2 = ViewDataBinding.mapBindings(view, 55, TunnelDetailFragmentBindingImpl.sViewsWithIds);
                            TextView textView = (TextView) mapBindings2[4];
                            TextView textView2 = (TextView) mapBindings2[5];
                            TextView textView3 = (TextView) mapBindings2[46];
                            TextView textView4 = (TextView) mapBindings2[24];
                            TextView textView5 = (TextView) mapBindings2[25];
                            TextView textView6 = (TextView) mapBindings2[8];
                            TextView textView7 = (TextView) mapBindings2[9];
                            TextView textView8 = (TextView) mapBindings2[6];
                            TextView textView9 = (TextView) mapBindings2[7];
                            TextView textView10 = (TextView) mapBindings2[20];
                            TextView textView11 = (TextView) mapBindings2[21];
                            TextView textView12 = (TextView) mapBindings2[28];
                            TextView textView13 = (TextView) mapBindings2[29];
                            TextView textView14 = (TextView) mapBindings2[2];
                            TextView textView15 = (TextView) mapBindings2[14];
                            TextView textView16 = (TextView) mapBindings2[15];
                            TextView textView17 = (TextView) mapBindings2[18];
                            TextView textView18 = (TextView) mapBindings2[19];
                            TextView textView19 = (TextView) mapBindings2[16];
                            TextView textView20 = (TextView) mapBindings2[17];
                            TextView textView21 = (TextView) mapBindings2[10];
                            TextView textView22 = (TextView) mapBindings2[11];
                            TextView textView23 = (TextView) mapBindings2[12];
                            TextView textView24 = (TextView) mapBindings2[13];
                            LinearLayout linearLayout = (LinearLayout) mapBindings2[47];
                            TextView textView25 = (TextView) mapBindings2[3];
                            TextView textView26 = (TextView) mapBindings2[22];
                            TextView textView27 = (TextView) mapBindings2[23];
                            TextView textView28 = (TextView) mapBindings2[30];
                            TextView textView29 = (TextView) mapBindings2[31];
                            TextView textView30 = (TextView) mapBindings2[36];
                            TextView textView31 = (TextView) mapBindings2[37];
                            TextView textView32 = (TextView) mapBindings2[38];
                            TextView textView33 = (TextView) mapBindings2[39];
                            TextView textView34 = (TextView) mapBindings2[40];
                            TextView textView35 = (TextView) mapBindings2[41];
                            TextView textView36 = (TextView) mapBindings2[42];
                            TextView textView37 = (TextView) mapBindings2[43];
                            TextView textView38 = (TextView) mapBindings2[44];
                            TextView textView39 = (TextView) mapBindings2[45];
                            TextView textView40 = (TextView) mapBindings2[26];
                            TextView textView41 = (TextView) mapBindings2[27];
                            TextView textView42 = (TextView) mapBindings2[34];
                            TextView textView43 = (TextView) mapBindings2[35];
                            ?? tunnelDetailFragmentBinding = new TunnelDetailFragmentBinding(view, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18, textView19, textView20, textView21, textView22, textView23, textView24, linearLayout, textView25, textView26, textView27, textView28, textView29, textView30, textView31, textView32, textView33, textView34, textView35, textView36, textView37, textView38, textView39, textView40, textView41, textView42, textView43, (ToggleSwitch) mapBindings2[1], (TextView) mapBindings2[32], (TextView) mapBindings2[33]);
                            tunnelDetailFragmentBinding.mDirtyFlags = -1L;
                            tunnelDetailFragmentBinding.addressesLabel.setTag(null);
                            tunnelDetailFragmentBinding.addressesText.setTag(null);
                            tunnelDetailFragmentBinding.applicationsText.setTag(null);
                            tunnelDetailFragmentBinding.cookieReplyPacketJunkSizeLabel.setTag(null);
                            tunnelDetailFragmentBinding.cookieReplyPacketJunkSizeText.setTag(null);
                            tunnelDetailFragmentBinding.dnsSearchDomainsLabel.setTag(null);
                            tunnelDetailFragmentBinding.dnsSearchDomainsText.setTag(null);
                            tunnelDetailFragmentBinding.dnsServersLabel.setTag(null);
                            tunnelDetailFragmentBinding.dnsServersText.setTag(null);
                            tunnelDetailFragmentBinding.initPacketJunkSizeLabel.setTag(null);
                            tunnelDetailFragmentBinding.initPacketJunkSizeText.setTag(null);
                            tunnelDetailFragmentBinding.initPacketMagicHeaderLabel.setTag(null);
                            tunnelDetailFragmentBinding.initPacketMagicHeaderText.setTag(null);
                            tunnelDetailFragmentBinding.interfaceNameText.setTag(null);
                            tunnelDetailFragmentBinding.junkPacketCountLabel.setTag(null);
                            tunnelDetailFragmentBinding.junkPacketCountText.setTag(null);
                            tunnelDetailFragmentBinding.junkPacketMaxSizeLabel.setTag(null);
                            tunnelDetailFragmentBinding.junkPacketMaxSizeText.setTag(null);
                            tunnelDetailFragmentBinding.junkPacketMinSizeLabel.setTag(null);
                            tunnelDetailFragmentBinding.junkPacketMinSizeText.setTag(null);
                            tunnelDetailFragmentBinding.listenPortLabel.setTag(null);
                            tunnelDetailFragmentBinding.listenPortText.setTag(null);
                            ((ScrollView) mapBindings2[0]).setTag(null);
                            tunnelDetailFragmentBinding.mtuLabel.setTag(null);
                            tunnelDetailFragmentBinding.mtuText.setTag(null);
                            tunnelDetailFragmentBinding.peersLayout.setTag(null);
                            tunnelDetailFragmentBinding.publicKeyText.setTag(null);
                            tunnelDetailFragmentBinding.responsePacketJunkSizeLabel.setTag(null);
                            tunnelDetailFragmentBinding.responsePacketJunkSizeText.setTag(null);
                            tunnelDetailFragmentBinding.responsePacketMagicHeaderLabel.setTag(null);
                            tunnelDetailFragmentBinding.responsePacketMagicHeaderText.setTag(null);
                            tunnelDetailFragmentBinding.specialJunkI1Label.setTag(null);
                            tunnelDetailFragmentBinding.specialJunkI1Text.setTag(null);
                            tunnelDetailFragmentBinding.specialJunkI2Label.setTag(null);
                            tunnelDetailFragmentBinding.specialJunkI2Text.setTag(null);
                            tunnelDetailFragmentBinding.specialJunkI3Label.setTag(null);
                            tunnelDetailFragmentBinding.specialJunkI3Text.setTag(null);
                            tunnelDetailFragmentBinding.specialJunkI4Label.setTag(null);
                            tunnelDetailFragmentBinding.specialJunkI4Text.setTag(null);
                            tunnelDetailFragmentBinding.specialJunkI5Label.setTag(null);
                            tunnelDetailFragmentBinding.specialJunkI5Text.setTag(null);
                            tunnelDetailFragmentBinding.transportPacketJunkSizeLabel.setTag(null);
                            tunnelDetailFragmentBinding.transportPacketJunkSizeText.setTag(null);
                            tunnelDetailFragmentBinding.transportPacketMagicHeaderLabel.setTag(null);
                            tunnelDetailFragmentBinding.transportPacketMagicHeaderText.setTag(null);
                            tunnelDetailFragmentBinding.tunnelSwitch.setTag(null);
                            tunnelDetailFragmentBinding.underloadPacketMagicHeaderLabel.setTag(null);
                            tunnelDetailFragmentBinding.underloadPacketMagicHeaderText.setTag(null);
                            tunnelDetailFragmentBinding.setRootTag(view);
                            synchronized (tunnelDetailFragmentBinding) {
                                tunnelDetailFragmentBinding.mDirtyFlags = 32L;
                            }
                            tunnelDetailFragmentBinding.requestRebind();
                            return tunnelDetailFragmentBinding;
                        }
                        throw new IllegalArgumentException("The tag for tunnel_detail_fragment is invalid. Received: " + tag);
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        if ("layout/tunnel_detail_peer_0".equals(tag)) {
                            Object[] mapBindings3 = ViewDataBinding.mapBindings(view, 16, TunnelDetailPeerBindingImpl.sViewsWithIds);
                            TextView textView44 = (TextView) mapBindings3[4];
                            TextView textView45 = (TextView) mapBindings3[5];
                            TextView textView46 = (TextView) mapBindings3[6];
                            TextView textView47 = (TextView) mapBindings3[7];
                            TextView textView48 = (TextView) mapBindings3[15];
                            TextView textView49 = (TextView) mapBindings3[11];
                            TextView textView50 = (TextView) mapBindings3[8];
                            TextView textView51 = (TextView) mapBindings3[9];
                            TextView textView52 = (TextView) mapBindings3[2];
                            TextView textView53 = (TextView) mapBindings3[3];
                            ?? tunnelDetailPeerBinding = new TunnelDetailPeerBinding(view, textView44, textView45, textView46, textView47, textView48, textView49, textView50, textView51, textView52, textView53, (TextView) mapBindings3[1], (TextView) mapBindings3[14], (TextView) mapBindings3[10]);
                            tunnelDetailPeerBinding.mDirtyFlags = -1L;
                            tunnelDetailPeerBinding.allowedIpsLabel.setTag(null);
                            tunnelDetailPeerBinding.allowedIpsText.setTag(null);
                            tunnelDetailPeerBinding.endpointLabel.setTag(null);
                            tunnelDetailPeerBinding.endpointText.setTag(null);
                            tunnelDetailPeerBinding.latestHandshakeText.setTag(null);
                            ((MaterialCardView) mapBindings3[0]).setTag(null);
                            tunnelDetailPeerBinding.persistentKeepaliveLabel.setTag(null);
                            tunnelDetailPeerBinding.persistentKeepaliveText.setTag(null);
                            tunnelDetailPeerBinding.preSharedKeyLabel.setTag(null);
                            tunnelDetailPeerBinding.preSharedKeyText.setTag(null);
                            tunnelDetailPeerBinding.publicKeyText.setTag(null);
                            tunnelDetailPeerBinding.transferText.setTag(null);
                            tunnelDetailPeerBinding.setRootTag(view);
                            synchronized (tunnelDetailPeerBinding) {
                                tunnelDetailPeerBinding.mDirtyFlags = 2L;
                            }
                            tunnelDetailPeerBinding.requestRebind();
                            return tunnelDetailPeerBinding;
                        }
                        throw new IllegalArgumentException("The tag for tunnel_detail_peer is invalid. Received: " + tag);
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        if ("layout/tunnel_editor_fragment_0".equals(tag)) {
                            return new TunnelEditorFragmentBindingImpl(view);
                        }
                        throw new IllegalArgumentException("The tag for tunnel_editor_fragment is invalid. Received: " + tag);
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        if ("layout/tunnel_editor_peer_0".equals(tag)) {
                            return new TunnelEditorPeerBindingImpl(view);
                        }
                        throw new IllegalArgumentException("The tag for tunnel_editor_peer is invalid. Received: " + tag);
                    case 8:
                        if ("layout/tunnel_list_fragment_0".equals(tag)) {
                            return new TunnelListFragmentBindingImpl(view);
                        }
                        throw new IllegalArgumentException("The tag for tunnel_list_fragment is invalid. Received: " + tag);
                    case 9:
                        if ("layout/tunnel_list_item_0".equals(tag)) {
                            Object[] mapBindings4 = ViewDataBinding.mapBindings(view, 6, TunnelListItemBindingImpl.sViewsWithIds);
                            MultiselectableRelativeLayout multiselectableRelativeLayout = (MultiselectableRelativeLayout) mapBindings4[0];
                            TextView textView54 = (TextView) mapBindings4[1];
                            ?? tunnelListItemBinding = new TunnelListItemBinding(view, multiselectableRelativeLayout, textView54, (TextView) mapBindings4[2], (ToggleSwitch) mapBindings4[3]);
                            tunnelListItemBinding.mDirtyFlags = -1L;
                            tunnelListItemBinding.tunnelListItem.setTag(null);
                            tunnelListItemBinding.tunnelName.setTag(null);
                            tunnelListItemBinding.tunnelStatus.setTag(null);
                            tunnelListItemBinding.tunnelSwitch.setTag(null);
                            view.setTag(R.id.dataBinding, tunnelListItemBinding);
                            synchronized (tunnelListItemBinding) {
                                tunnelListItemBinding.mDirtyFlags = 64L;
                            }
                            tunnelListItemBinding.requestRebind();
                            return tunnelListItemBinding;
                        }
                        throw new IllegalArgumentException("The tag for tunnel_list_item is invalid. Received: " + tag);
                    case 10:
                        if ("layout/tv_activity_0".equals(tag)) {
                            return new TvActivityBindingImpl(view);
                        }
                        throw new IllegalArgumentException("The tag for tv_activity is invalid. Received: " + tag);
                    case 11:
                        if ("layout/tv_file_list_item_0".equals(tag)) {
                            return new TvFileListItemBindingImpl(view);
                        }
                        throw new IllegalArgumentException("The tag for tv_file_list_item is invalid. Received: " + tag);
                    case 12:
                        if ("layout/tv_tunnel_list_item_0".equals(tag)) {
                            return new TvTunnelListItemBindingImpl(view);
                        }
                        throw new IllegalArgumentException("The tag for tv_tunnel_list_item is invalid. Received: " + tag);
                }
            }
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }
}
