package com.portal.wg.lite.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.portal.wg.lite.fragment.TunnelEditorFragment;
import com.portal.wg.lite.viewmodel.ConfigProxy;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class TunnelEditorFragmentBinding extends ViewDataBinding {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final MaterialButton addPeerButton;
    public final TextInputEditText addressesLabelText;
    public final TextInputEditText cookieReplyPacketJunkSizeText;
    public final TextInputEditText dnsServersText;
    public final TextInputEditText initPacketJunkSizeText;
    public final TextInputEditText initPacketMagicHeaderText;
    public final TextInputEditText interfaceNameText;
    public final TextInputEditText junkPacketCountText;
    public final TextInputEditText junkPacketMaxSizeText;
    public final TextInputEditText junkPacketMinSizeText;
    public final TextInputEditText listenPortText;
    public ConfigProxy mConfig;
    public TunnelEditorFragment mFragment;
    public String mName;
    public final CoordinatorLayout mainContainer;
    public final TextInputEditText mtuText;
    public final LinearLayout peersLayout;
    public final TextInputEditText privateKeyText;
    public final TextInputLayout privateKeyTextLayout;
    public final TextInputEditText publicKeyText;
    public final TextInputEditText responsePacketJunkSizeText;
    public final TextInputEditText responsePacketMagicHeaderText;
    public final MaterialButton setExcludedApplications;
    public final TextInputEditText specialJunkI1Text;
    public final TextInputEditText specialJunkI2Text;
    public final TextInputEditText specialJunkI3Text;
    public final TextInputEditText specialJunkI4Text;
    public final TextInputEditText specialJunkI5Text;
    public final TextInputEditText transportPacketJunkSizeText;
    public final TextInputEditText transportPacketMagicHeaderText;
    public final TextInputEditText underloadPacketMagicHeaderText;

    public TunnelEditorFragmentBinding(View view, MaterialButton materialButton, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputEditText textInputEditText3, TextInputEditText textInputEditText4, TextInputEditText textInputEditText5, TextInputEditText textInputEditText6, TextInputEditText textInputEditText7, TextInputEditText textInputEditText8, TextInputEditText textInputEditText9, TextInputEditText textInputEditText10, CoordinatorLayout coordinatorLayout, TextInputEditText textInputEditText11, LinearLayout linearLayout, TextInputEditText textInputEditText12, TextInputLayout textInputLayout, TextInputEditText textInputEditText13, TextInputEditText textInputEditText14, TextInputEditText textInputEditText15, MaterialButton materialButton2, TextInputEditText textInputEditText16, TextInputEditText textInputEditText17, TextInputEditText textInputEditText18, TextInputEditText textInputEditText19, TextInputEditText textInputEditText20, TextInputEditText textInputEditText21, TextInputEditText textInputEditText22, TextInputEditText textInputEditText23) {
        super(null, view, 4);
        this.addPeerButton = materialButton;
        this.addressesLabelText = textInputEditText;
        this.cookieReplyPacketJunkSizeText = textInputEditText2;
        this.dnsServersText = textInputEditText3;
        this.initPacketJunkSizeText = textInputEditText4;
        this.initPacketMagicHeaderText = textInputEditText5;
        this.interfaceNameText = textInputEditText6;
        this.junkPacketCountText = textInputEditText7;
        this.junkPacketMaxSizeText = textInputEditText8;
        this.junkPacketMinSizeText = textInputEditText9;
        this.listenPortText = textInputEditText10;
        this.mainContainer = coordinatorLayout;
        this.mtuText = textInputEditText11;
        this.peersLayout = linearLayout;
        this.privateKeyText = textInputEditText12;
        this.privateKeyTextLayout = textInputLayout;
        this.publicKeyText = textInputEditText13;
        this.responsePacketJunkSizeText = textInputEditText14;
        this.responsePacketMagicHeaderText = textInputEditText15;
        this.setExcludedApplications = materialButton2;
        this.specialJunkI1Text = textInputEditText16;
        this.specialJunkI2Text = textInputEditText17;
        this.specialJunkI3Text = textInputEditText18;
        this.specialJunkI4Text = textInputEditText19;
        this.specialJunkI5Text = textInputEditText20;
        this.transportPacketJunkSizeText = textInputEditText21;
        this.transportPacketMagicHeaderText = textInputEditText22;
        this.underloadPacketMagicHeaderText = textInputEditText23;
    }

    public abstract void setConfig(ConfigProxy configProxy);

    public abstract void setFragment(TunnelEditorFragment tunnelEditorFragment);

    public abstract void setName(String str);
}
