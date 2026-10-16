package com.portal.wg.lite.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import com.portal.wg.lite.config.Config;
import com.portal.wg.lite.fragment.TunnelDetailFragment;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.widget.ToggleSwitch;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class TunnelDetailFragmentBinding extends ViewDataBinding {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final TextView addressesLabel;
    public final TextView addressesText;
    public final TextView applicationsText;
    public final TextView cookieReplyPacketJunkSizeLabel;
    public final TextView cookieReplyPacketJunkSizeText;
    public final TextView dnsSearchDomainsLabel;
    public final TextView dnsSearchDomainsText;
    public final TextView dnsServersLabel;
    public final TextView dnsServersText;
    public final TextView initPacketJunkSizeLabel;
    public final TextView initPacketJunkSizeText;
    public final TextView initPacketMagicHeaderLabel;
    public final TextView initPacketMagicHeaderText;
    public final TextView interfaceNameText;
    public final TextView junkPacketCountLabel;
    public final TextView junkPacketCountText;
    public final TextView junkPacketMaxSizeLabel;
    public final TextView junkPacketMaxSizeText;
    public final TextView junkPacketMinSizeLabel;
    public final TextView junkPacketMinSizeText;
    public final TextView listenPortLabel;
    public final TextView listenPortText;
    public Config mConfig;
    public TunnelDetailFragment mFragment;
    public ObservableTunnel mTunnel;
    public final TextView mtuLabel;
    public final TextView mtuText;
    public final LinearLayout peersLayout;
    public final TextView publicKeyText;
    public final TextView responsePacketJunkSizeLabel;
    public final TextView responsePacketJunkSizeText;
    public final TextView responsePacketMagicHeaderLabel;
    public final TextView responsePacketMagicHeaderText;
    public final TextView specialJunkI1Label;
    public final TextView specialJunkI1Text;
    public final TextView specialJunkI2Label;
    public final TextView specialJunkI2Text;
    public final TextView specialJunkI3Label;
    public final TextView specialJunkI3Text;
    public final TextView specialJunkI4Label;
    public final TextView specialJunkI4Text;
    public final TextView specialJunkI5Label;
    public final TextView specialJunkI5Text;
    public final TextView transportPacketJunkSizeLabel;
    public final TextView transportPacketJunkSizeText;
    public final TextView transportPacketMagicHeaderLabel;
    public final TextView transportPacketMagicHeaderText;
    public final ToggleSwitch tunnelSwitch;
    public final TextView underloadPacketMagicHeaderLabel;
    public final TextView underloadPacketMagicHeaderText;

    public TunnelDetailFragmentBinding(View view, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, TextView textView20, TextView textView21, TextView textView22, TextView textView23, TextView textView24, LinearLayout linearLayout, TextView textView25, TextView textView26, TextView textView27, TextView textView28, TextView textView29, TextView textView30, TextView textView31, TextView textView32, TextView textView33, TextView textView34, TextView textView35, TextView textView36, TextView textView37, TextView textView38, TextView textView39, TextView textView40, TextView textView41, TextView textView42, TextView textView43, ToggleSwitch toggleSwitch, TextView textView44, TextView textView45) {
        super(null, view, 1);
        this.addressesLabel = textView;
        this.addressesText = textView2;
        this.applicationsText = textView3;
        this.cookieReplyPacketJunkSizeLabel = textView4;
        this.cookieReplyPacketJunkSizeText = textView5;
        this.dnsSearchDomainsLabel = textView6;
        this.dnsSearchDomainsText = textView7;
        this.dnsServersLabel = textView8;
        this.dnsServersText = textView9;
        this.initPacketJunkSizeLabel = textView10;
        this.initPacketJunkSizeText = textView11;
        this.initPacketMagicHeaderLabel = textView12;
        this.initPacketMagicHeaderText = textView13;
        this.interfaceNameText = textView14;
        this.junkPacketCountLabel = textView15;
        this.junkPacketCountText = textView16;
        this.junkPacketMaxSizeLabel = textView17;
        this.junkPacketMaxSizeText = textView18;
        this.junkPacketMinSizeLabel = textView19;
        this.junkPacketMinSizeText = textView20;
        this.listenPortLabel = textView21;
        this.listenPortText = textView22;
        this.mtuLabel = textView23;
        this.mtuText = textView24;
        this.peersLayout = linearLayout;
        this.publicKeyText = textView25;
        this.responsePacketJunkSizeLabel = textView26;
        this.responsePacketJunkSizeText = textView27;
        this.responsePacketMagicHeaderLabel = textView28;
        this.responsePacketMagicHeaderText = textView29;
        this.specialJunkI1Label = textView30;
        this.specialJunkI1Text = textView31;
        this.specialJunkI2Label = textView32;
        this.specialJunkI2Text = textView33;
        this.specialJunkI3Label = textView34;
        this.specialJunkI3Text = textView35;
        this.specialJunkI4Label = textView36;
        this.specialJunkI4Text = textView37;
        this.specialJunkI5Label = textView38;
        this.specialJunkI5Text = textView39;
        this.transportPacketJunkSizeLabel = textView40;
        this.transportPacketJunkSizeText = textView41;
        this.transportPacketMagicHeaderLabel = textView42;
        this.transportPacketMagicHeaderText = textView43;
        this.tunnelSwitch = toggleSwitch;
        this.underloadPacketMagicHeaderLabel = textView44;
        this.underloadPacketMagicHeaderText = textView45;
    }

    public abstract void setConfig(Config config);

    public abstract void setFragment(TunnelDetailFragment tunnelDetailFragment);

    public abstract void setTunnel(ObservableTunnel observableTunnel);
}
