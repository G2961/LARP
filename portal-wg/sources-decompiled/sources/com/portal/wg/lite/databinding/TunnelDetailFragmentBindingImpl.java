package com.portal.wg.lite.databinding;

import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentKt;
import com.portal.wg.lite.R;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.config.Attribute;
import com.portal.wg.lite.config.Config;
import com.portal.wg.lite.config.Interface;
import com.portal.wg.lite.crypto.Key;
import com.portal.wg.lite.crypto.KeyPair;
import com.portal.wg.lite.databinding.TunnelDetailPeerBindingImpl;
import com.portal.wg.lite.fragment.TunnelDetailFragment;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.widget.ToggleSwitch;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.SafeFlow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelDetailFragmentBindingImpl extends TunnelDetailFragmentBinding {
    public static final SparseIntArray sViewsWithIds;
    public TunnelDetailPeerBindingImpl.OnClickListenerImpl mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
    public long mDirtyFlags;
    public SafeFlow mFragmentSetTunnelStateComPortalWgLiteWidgetToggleSwitchOnBeforeCheckedChangeListener;
    public int mOldAndroidLayoutTunnelDetailPeer;
    public List mOldConfigPeers;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tunnel_detail_card, 48);
        sparseIntArray.put(R.id.interface_title, 49);
        sparseIntArray.put(R.id.interface_name_label, 50);
        sparseIntArray.put(R.id.public_key_label, 51);
        sparseIntArray.put(R.id.listen_port_mtu_barrier, 52);
        sparseIntArray.put(R.id.amnezia_barrier, 53);
        sparseIntArray.put(R.id.applications_label, 54);
    }

    /* JADX WARN: Removed duplicated region for block: B:255:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x07bf  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x08a2  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x08ad  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x08bf  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x08cc  */
    /* JADX WARN: Removed duplicated region for block: B:367:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0516  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void executeBindings() {
        long j;
        long j2;
        long j3;
        long j4;
        int i;
        Optional optional;
        Optional optional2;
        Optional optional3;
        Interface r5;
        Optional optional4;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Set set;
        Set<InetAddress> set2;
        Optional optional5;
        Optional optional6;
        Optional optional7;
        Optional optional8;
        Optional optional9;
        Set set3;
        Optional optional10;
        Optional optional11;
        Optional optional12;
        Optional optional13;
        Set set4;
        String str;
        List list;
        Optional optional14;
        int i9;
        Optional optional15;
        boolean z;
        Optional optional16;
        int i10;
        Optional optional17;
        Optional optional18;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        Optional optional19;
        int i22;
        SafeFlow safeFlow;
        String str2;
        boolean z2;
        boolean z3;
        SafeFlow safeFlow2;
        String str3;
        boolean z4;
        String str4;
        boolean z5;
        String str5;
        long j5;
        long j6;
        int i23;
        long j7;
        long j8;
        List list2;
        String str6;
        String str7;
        String str8;
        String str9;
        int i24;
        long j9;
        int i25;
        Set set5;
        Set set6;
        int i26;
        Tunnel.State state;
        List list3;
        Interface r4;
        List list4;
        Optional optional20;
        Optional optional21;
        Optional optional22;
        Optional optional23;
        KeyPair keyPair;
        Optional optional24;
        Optional optional25;
        Optional optional26;
        Set set7;
        Optional optional27;
        Optional optional28;
        Optional optional29;
        Optional optional30;
        Optional optional31;
        Optional optional32;
        Optional optional33;
        Optional optional34;
        Optional optional35;
        Optional optional36;
        Optional optional37;
        boolean z6;
        boolean z7;
        Key key;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        int i27;
        int i28;
        int i29;
        String str10;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        int i47;
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        long j20;
        long j21;
        long j22;
        long j23;
        long j24;
        long j25;
        long j26;
        long j27;
        long j28;
        long j29;
        long j30;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Config config = this.mConfig;
        TunnelDetailFragment tunnelDetailFragment = this.mFragment;
        ObservableTunnel observableTunnel = this.mTunnel;
        long j31 = j & 34;
        if (j31 != 0) {
            if (config != null) {
                r4 = config.interfaze;
                list3 = config.peers;
            } else {
                list3 = null;
                r4 = null;
            }
            if (r4 != null) {
                Optional optional38 = r4.junkPacketMaxSize;
                j2 = 34;
                Optional optional39 = r4.underloadPacketMagicHeader;
                KeyPair keyPair2 = r4.keyPair;
                j3 = 134218240;
                Optional optional40 = r4.specialJunkI4;
                Optional optional41 = r4.specialJunkI1;
                Optional optional42 = r4.specialJunkI5;
                Set set8 = r4.includedApplications;
                Set set9 = r4.dnsServers;
                list4 = list3;
                Optional optional43 = r4.cookieReplyPacketJunkSize;
                optional27 = r4.initPacketMagicHeader;
                optional28 = r4.transportPacketJunkSize;
                optional29 = r4.transportPacketMagicHeader;
                optional30 = r4.mtu;
                optional31 = r4.specialJunkI2;
                optional32 = r4.responsePacketJunkSize;
                optional33 = r4.responsePacketMagicHeader;
                set3 = r4.dnsSearchDomains;
                optional34 = r4.junkPacketCount;
                optional35 = r4.junkPacketMinSize;
                optional36 = r4.specialJunkI3;
                optional37 = r4.listenPort;
                set4 = r4.addresses;
                optional21 = r4.initPacketJunkSize;
                optional20 = optional43;
                set2 = set9;
                set7 = set8;
                optional26 = optional42;
                optional25 = optional41;
                optional24 = optional40;
                keyPair = keyPair2;
                optional23 = optional39;
                optional22 = optional38;
            } else {
                list4 = list3;
                j2 = 34;
                j3 = 134218240;
                optional20 = null;
                optional21 = null;
                optional22 = null;
                optional23 = null;
                keyPair = null;
                optional24 = null;
                optional25 = null;
                optional26 = null;
                set7 = null;
                set2 = null;
                optional27 = null;
                optional28 = null;
                optional29 = null;
                optional30 = null;
                optional31 = null;
                optional32 = null;
                optional33 = null;
                set3 = null;
                optional34 = null;
                optional35 = null;
                optional36 = null;
                optional37 = null;
                set4 = null;
            }
            if (optional22 != null) {
                z6 = optional22.isPresent();
            } else {
                z6 = false;
            }
            if (optional23 != null) {
                z7 = optional23.isPresent();
            } else {
                z7 = false;
            }
            if (keyPair != null) {
                key = (Key) keyPair.publicKey;
            } else {
                key = null;
            }
            if (optional24 != null) {
                z8 = optional24.isPresent();
            } else {
                z8 = false;
            }
            if (optional25 != null) {
                z9 = optional25.isPresent();
            } else {
                z9 = false;
            }
            if (optional26 != null) {
                z10 = optional26.isPresent();
            } else {
                z10 = false;
            }
            if (set7 != null) {
                z = set7.isEmpty();
            } else {
                z = false;
            }
            if (j31 != 0) {
                if (z) {
                    j |= j3;
                } else {
                    j |= 67109120;
                }
            }
            if (set2 != null) {
                z11 = set2.isEmpty();
            } else {
                z11 = false;
            }
            if ((j & j2) != 0) {
                if (z11) {
                    j30 = 8192;
                } else {
                    j30 = 4096;
                }
                j |= j30;
            }
            if (optional20 != null) {
                z12 = optional20.isPresent();
            } else {
                z12 = false;
            }
            if (optional27 != null) {
                z13 = optional27.isPresent();
            } else {
                z13 = false;
            }
            if (optional28 != null) {
                z14 = optional28.isPresent();
            } else {
                z14 = false;
            }
            if (optional29 != null) {
                z15 = optional29.isPresent();
            } else {
                z15 = false;
            }
            if (optional30 != null) {
                z16 = optional30.isPresent();
            } else {
                z16 = false;
            }
            if (optional31 != null) {
                z17 = optional31.isPresent();
            } else {
                z17 = false;
            }
            if (optional32 != null) {
                z18 = optional32.isPresent();
            } else {
                z18 = false;
            }
            if (optional33 != null) {
                z19 = optional33.isPresent();
            } else {
                z19 = false;
            }
            if (set3 != null) {
                z20 = set3.isEmpty();
            } else {
                z20 = false;
            }
            if ((j & j2) != 0) {
                if (z20) {
                    j29 = 2097152;
                } else {
                    j29 = 1048576;
                }
                j |= j29;
            }
            if (optional34 != null) {
                z21 = optional34.isPresent();
            } else {
                z21 = false;
            }
            if (optional35 != null) {
                z22 = optional35.isPresent();
            } else {
                z22 = false;
            }
            if (optional36 != null) {
                z23 = optional36.isPresent();
            } else {
                z23 = false;
            }
            if (optional37 != null) {
                z24 = optional37.isPresent();
            } else {
                z24 = false;
            }
            if (set4 != null) {
                z25 = set4.isEmpty();
            } else {
                z25 = false;
            }
            if ((j & j2) != 0) {
                if (z25) {
                    j28 = 33554432;
                } else {
                    j28 = 16777216;
                }
                j |= j28;
            }
            if (optional21 != null) {
                z26 = optional21.isPresent();
            } else {
                z26 = false;
            }
            if (z11) {
                i27 = 8;
            } else {
                i27 = 0;
            }
            if (z20) {
                i28 = 8;
            } else {
                i28 = 0;
            }
            if (z25) {
                i29 = 8;
            } else {
                i29 = 0;
            }
            if ((j & j2) != 0) {
                if (!z6) {
                    j27 = 131072;
                } else {
                    j27 = 65536;
                }
                j |= j27;
            }
            if ((j & j2) != 0) {
                if (!z7) {
                    j26 = 536870912;
                } else {
                    j26 = 268435456;
                }
                j |= j26;
            }
            if ((j & j2) != 0) {
                if (!z8) {
                    j25 = 8796093022208L;
                } else {
                    j25 = 4398046511104L;
                }
                j |= j25;
            }
            if ((j & j2) != 0) {
                if (!z9) {
                    j24 = 562949953421312L;
                } else {
                    j24 = 281474976710656L;
                }
                j |= j24;
            }
            if ((j & j2) != 0) {
                if (!z10) {
                    j23 = 2147483648L;
                } else {
                    j23 = 1073741824;
                }
                j |= j23;
            }
            if ((j & j2) != 0) {
                if (!z12) {
                    j22 = 9007199254740992L;
                } else {
                    j22 = 4503599627370496L;
                }
                j |= j22;
            }
            if ((j & j2) != 0) {
                if (!z13) {
                    j21 = 2048;
                } else {
                    j21 = 1024;
                }
                j |= j21;
            }
            if ((j & j2) != 0) {
                if (!z14) {
                    j20 = 8589934592L;
                } else {
                    j20 = 4294967296L;
                }
                j |= j20;
            }
            if ((j & j2) != 0) {
                if (!z15) {
                    j19 = 35184372088832L;
                } else {
                    j19 = 17592186044416L;
                }
                j |= j19;
            }
            if ((j & j2) != 0) {
                if (!z16) {
                    j18 = 32768;
                } else {
                    j18 = 16384;
                }
                j |= j18;
            }
            if ((j & j2) != 0) {
                if (!z17) {
                    j17 = 2199023255552L;
                } else {
                    j17 = 1099511627776L;
                }
                j |= j17;
            }
            if ((j & j2) != 0) {
                if (!z18) {
                    j16 = 549755813888L;
                } else {
                    j16 = 274877906944L;
                }
                j |= j16;
            }
            if ((j & j2) != 0) {
                if (!z19) {
                    j15 = 2251799813685248L;
                } else {
                    j15 = 1125899906842624L;
                }
                j |= j15;
            }
            if ((j & j2) != 0) {
                if (!z21) {
                    j14 = 137438953472L;
                } else {
                    j14 = 68719476736L;
                }
                j |= j14;
            }
            if ((j & j2) != 0) {
                if (!z22) {
                    j13 = 34359738368L;
                } else {
                    j13 = 17179869184L;
                }
                j |= j13;
            }
            if ((j & j2) != 0) {
                if (!z23) {
                    j12 = 128;
                } else {
                    j12 = 64;
                }
                j |= j12;
            }
            if ((j & j2) != 0) {
                if (!z24) {
                    j11 = 524288;
                } else {
                    j11 = 262144;
                }
                j |= j11;
            }
            if ((j & j2) != 0) {
                if (!z26) {
                    j10 = 8388608;
                } else {
                    j10 = 4194304;
                }
                j |= j10;
            }
            if (key != null) {
                str10 = key.toBase64();
            } else {
                str10 = null;
            }
            if (!z6) {
                i30 = 8;
            } else {
                i30 = 0;
            }
            if (!z7) {
                i31 = 8;
            } else {
                i31 = 0;
            }
            if (!z8) {
                i32 = 8;
            } else {
                i32 = 0;
            }
            if (!z9) {
                i33 = 8;
            } else {
                i33 = 0;
            }
            if (!z10) {
                i34 = 8;
            } else {
                i34 = 0;
            }
            if (!z12) {
                i35 = 8;
            } else {
                i35 = 0;
            }
            if (!z13) {
                i36 = 8;
            } else {
                i36 = 0;
            }
            if (!z14) {
                i37 = 8;
            } else {
                i37 = 0;
            }
            if (!z15) {
                i38 = 8;
            } else {
                i38 = 0;
            }
            if (!z16) {
                i39 = 8;
            } else {
                i39 = 0;
            }
            if (!z17) {
                i40 = 8;
            } else {
                i40 = 0;
            }
            if (!z18) {
                i41 = 8;
            } else {
                i41 = 0;
            }
            if (!z19) {
                i42 = 8;
            } else {
                i42 = 0;
            }
            if (!z21) {
                i43 = 8;
            } else {
                i43 = 0;
            }
            if (!z22) {
                i44 = 8;
            } else {
                i44 = 0;
            }
            if (!z23) {
                i45 = 8;
            } else {
                i45 = 0;
            }
            if (!z24) {
                i46 = 8;
            } else {
                i46 = 0;
            }
            if (!z26) {
                i47 = 8;
            } else {
                i47 = 0;
            }
            optional18 = optional36;
            i11 = i31;
            i12 = i32;
            i13 = i33;
            i14 = i34;
            i15 = i37;
            i16 = i38;
            i9 = i39;
            i17 = i40;
            i18 = i41;
            i19 = i42;
            i20 = i45;
            i21 = i46;
            optional17 = optional22;
            list = list4;
            optional14 = optional30;
            optional12 = optional33;
            optional15 = optional37;
            optional4 = optional21;
            optional9 = optional24;
            set = set7;
            optional6 = optional29;
            optional13 = optional32;
            i8 = i30;
            i5 = i35;
            r5 = r4;
            optional5 = optional23;
            str = str10;
            optional8 = optional26;
            optional3 = optional34;
            optional16 = optional35;
            i7 = i29;
            i2 = i47;
            i4 = i27;
            optional11 = optional25;
            optional10 = optional31;
            i3 = i28;
            i6 = i43;
            optional7 = optional28;
            long j32 = j;
            optional = optional20;
            optional2 = optional27;
            i = i36;
            i10 = i44;
            j4 = j32;
        } else {
            j2 = 34;
            j3 = 134218240;
            j4 = j;
            i = 0;
            optional = null;
            optional2 = null;
            optional3 = null;
            r5 = null;
            optional4 = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            set = null;
            set2 = null;
            optional5 = null;
            optional6 = null;
            optional7 = null;
            optional8 = null;
            optional9 = null;
            set3 = null;
            optional10 = null;
            optional11 = null;
            optional12 = null;
            optional13 = null;
            set4 = null;
            str = null;
            list = null;
            optional14 = null;
            i9 = 0;
            optional15 = null;
            z = false;
            optional16 = null;
            i10 = 0;
            optional17 = null;
            optional18 = null;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
            i17 = 0;
            i18 = 0;
            i19 = 0;
            i20 = 0;
            i21 = 0;
        }
        if ((j4 & 36) != 0 && tunnelDetailFragment != null) {
            i22 = i8;
            safeFlow = this.mFragmentSetTunnelStateComPortalWgLiteWidgetToggleSwitchOnBeforeCheckedChangeListener;
            if (safeFlow == null) {
                optional19 = optional3;
                safeFlow = new SafeFlow(9);
                this.mFragmentSetTunnelStateComPortalWgLiteWidgetToggleSwitchOnBeforeCheckedChangeListener = safeFlow;
            } else {
                optional19 = optional3;
            }
            safeFlow.block = tunnelDetailFragment;
        } else {
            optional19 = optional3;
            i22 = i8;
            safeFlow = null;
        }
        if ((j4 & 57) != 0) {
            if ((j4 & 49) != 0 && observableTunnel != null) {
                str2 = observableTunnel.name;
            } else {
                str2 = null;
            }
            if ((j4 & 41) != 0) {
                if (observableTunnel != null) {
                    state = observableTunnel.state;
                } else {
                    state = null;
                }
                if (state == Tunnel.State.UP) {
                    z2 = true;
                    if ((j4 & j3) == 0) {
                        if (r5 != null) {
                            set5 = r5.excludedApplications;
                        } else {
                            set5 = null;
                        }
                        if ((j4 & 512) != 0) {
                            if (set5 != null) {
                                i26 = set5.size();
                            } else {
                                i26 = 0;
                            }
                            set6 = set5;
                            safeFlow2 = safeFlow;
                            z3 = z2;
                            this.applicationsText.getResources().getQuantityString(R.plurals.n_excluded_applications, i26, Integer.valueOf(i26));
                            str3 = this.applicationsText.getResources().getQuantityString(R.plurals.n_excluded_applications, i26, Integer.valueOf(i26));
                        } else {
                            set6 = set5;
                            z3 = z2;
                            safeFlow2 = safeFlow;
                            str3 = null;
                        }
                        if ((j4 & 134217728) != 0 && set6 != null) {
                            z4 = set6.isEmpty();
                            if ((j4 & 256) != 0) {
                                if (set != null) {
                                    i25 = set.size();
                                } else {
                                    i25 = 0;
                                }
                                str4 = str3;
                                z5 = z4;
                                this.applicationsText.getResources().getQuantityString(R.plurals.n_included_applications, i25, Integer.valueOf(i25));
                                str5 = this.applicationsText.getResources().getQuantityString(R.plurals.n_included_applications, i25, Integer.valueOf(i25));
                            } else {
                                str4 = str3;
                                z5 = z4;
                                str5 = null;
                            }
                            j5 = j4 & j2;
                            if (j5 != 0) {
                                if (z) {
                                    str5 = str4;
                                }
                                if (!z) {
                                    z5 = false;
                                }
                                if (j5 != 0) {
                                    if (z5) {
                                        j9 = 140737488355328L;
                                    } else {
                                        j9 = 70368744177664L;
                                    }
                                    j6 = j4 | j9;
                                } else {
                                    j6 = j4;
                                }
                                if (z5) {
                                    i24 = 8;
                                } else {
                                    i24 = 0;
                                }
                                i23 = i24;
                            } else {
                                j6 = j4;
                                str5 = null;
                                i23 = 0;
                            }
                            j7 = j6 & j2;
                            j8 = j6;
                            if (j7 != 0) {
                                this.addressesLabel.setVisibility(i7);
                                TextView view = this.addressesText;
                                Intrinsics.checkNotNullParameter(view, "view");
                                if (set4 != null) {
                                    str6 = Attribute.join(set4);
                                } else {
                                    str6 = "";
                                }
                                view.setText(str6);
                                this.addressesText.setVisibility(i7);
                                FragmentKt.setText(this.applicationsText, str5);
                                this.applicationsText.setVisibility(i23);
                                this.cookieReplyPacketJunkSizeLabel.setVisibility(i5);
                                ResultKt.setOptionalText(this.cookieReplyPacketJunkSizeText, optional);
                                this.cookieReplyPacketJunkSizeText.setVisibility(i5);
                                this.dnsSearchDomainsLabel.setVisibility(i3);
                                TextView view2 = this.dnsSearchDomainsText;
                                Intrinsics.checkNotNullParameter(view2, "view");
                                if (set3 != null) {
                                    str7 = Attribute.join(set3);
                                } else {
                                    str7 = "";
                                }
                                view2.setText(str7);
                                this.dnsSearchDomainsText.setVisibility(i3);
                                this.dnsServersLabel.setVisibility(i4);
                                TextView view3 = this.dnsServersText;
                                Intrinsics.checkNotNullParameter(view3, "view");
                                if (set2 != null) {
                                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2));
                                    for (InetAddress inetAddress : set2) {
                                        if (inetAddress != null) {
                                            str9 = inetAddress.getHostAddress();
                                        } else {
                                            str9 = null;
                                        }
                                        arrayList.add(str9);
                                    }
                                    str8 = Attribute.join(arrayList);
                                } else {
                                    str8 = "";
                                }
                                view3.setText(str8);
                                this.dnsServersText.setVisibility(i4);
                                this.initPacketJunkSizeLabel.setVisibility(i2);
                                ResultKt.setOptionalText(this.initPacketJunkSizeText, optional4);
                                this.initPacketJunkSizeText.setVisibility(i2);
                                this.initPacketMagicHeaderLabel.setVisibility(i);
                                ResultKt.setOptionalText(this.initPacketMagicHeaderText, optional2);
                                this.initPacketMagicHeaderText.setVisibility(i);
                                this.junkPacketCountLabel.setVisibility(i6);
                                ResultKt.setOptionalText(this.junkPacketCountText, optional19);
                                this.junkPacketCountText.setVisibility(i6);
                                int i48 = i22;
                                this.junkPacketMaxSizeLabel.setVisibility(i48);
                                ResultKt.setOptionalText(this.junkPacketMaxSizeText, optional17);
                                this.junkPacketMaxSizeText.setVisibility(i48);
                                int i49 = i10;
                                this.junkPacketMinSizeLabel.setVisibility(i49);
                                ResultKt.setOptionalText(this.junkPacketMinSizeText, optional16);
                                this.junkPacketMinSizeText.setVisibility(i49);
                                int i50 = i21;
                                this.listenPortLabel.setVisibility(i50);
                                ResultKt.setOptionalText(this.listenPortText, optional15);
                                this.listenPortText.setVisibility(i50);
                                int i51 = i9;
                                this.mtuLabel.setVisibility(i51);
                                ResultKt.setOptionalText(this.mtuText, optional14);
                                this.mtuText.setVisibility(i51);
                                LinearLayout view4 = this.peersLayout;
                                List list5 = this.mOldConfigPeers;
                                int i52 = this.mOldAndroidLayoutTunnelDetailPeer;
                                Intrinsics.checkNotNullParameter(view4, "view");
                                list2 = list;
                                if (list5 != list2 || i52 != R.layout.tunnel_detail_peer) {
                                    view4.removeAllViews();
                                    if (list2 != null) {
                                        LayoutInflater from = LayoutInflater.from(view4.getContext());
                                        for (Object obj : list2) {
                                            ViewDataBinding inflate = DataBindingUtil.inflate(R.layout.tunnel_detail_peer, from, view4);
                                            inflate.setVariable(5, list2);
                                            inflate.setVariable(22, obj);
                                            inflate.executePendingBindings();
                                            view4.addView(inflate.mRoot);
                                        }
                                    }
                                }
                                FragmentKt.setText(this.publicKeyText, str);
                                int i53 = i18;
                                this.responsePacketJunkSizeLabel.setVisibility(i53);
                                ResultKt.setOptionalText(this.responsePacketJunkSizeText, optional13);
                                this.responsePacketJunkSizeText.setVisibility(i53);
                                int i54 = i19;
                                this.responsePacketMagicHeaderLabel.setVisibility(i54);
                                ResultKt.setOptionalText(this.responsePacketMagicHeaderText, optional12);
                                this.responsePacketMagicHeaderText.setVisibility(i54);
                                int i55 = i13;
                                this.specialJunkI1Label.setVisibility(i55);
                                ResultKt.setOptionalText(this.specialJunkI1Text, optional11);
                                this.specialJunkI1Text.setVisibility(i55);
                                int i56 = i17;
                                this.specialJunkI2Label.setVisibility(i56);
                                ResultKt.setOptionalText(this.specialJunkI2Text, optional10);
                                this.specialJunkI2Text.setVisibility(i56);
                                int i57 = i20;
                                this.specialJunkI3Label.setVisibility(i57);
                                ResultKt.setOptionalText(this.specialJunkI3Text, optional18);
                                this.specialJunkI3Text.setVisibility(i57);
                                int i58 = i12;
                                this.specialJunkI4Label.setVisibility(i58);
                                ResultKt.setOptionalText(this.specialJunkI4Text, optional9);
                                this.specialJunkI4Text.setVisibility(i58);
                                int i59 = i14;
                                this.specialJunkI5Label.setVisibility(i59);
                                ResultKt.setOptionalText(this.specialJunkI5Text, optional8);
                                this.specialJunkI5Text.setVisibility(i59);
                                int i60 = i15;
                                this.transportPacketJunkSizeLabel.setVisibility(i60);
                                ResultKt.setOptionalText(this.transportPacketJunkSizeText, optional7);
                                this.transportPacketJunkSizeText.setVisibility(i60);
                                int i61 = i16;
                                this.transportPacketMagicHeaderLabel.setVisibility(i61);
                                ResultKt.setOptionalText(this.transportPacketMagicHeaderText, optional6);
                                this.transportPacketMagicHeaderText.setVisibility(i61);
                                int i62 = i11;
                                this.underloadPacketMagicHeaderLabel.setVisibility(i62);
                                ResultKt.setOptionalText(this.underloadPacketMagicHeaderText, optional5);
                                this.underloadPacketMagicHeaderText.setVisibility(i62);
                            } else {
                                list2 = list;
                            }
                            if ((j8 & 32) != 0) {
                                TextView textView = this.addressesText;
                                TunnelDetailPeerBindingImpl.OnClickListenerImpl onClickListenerImpl = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
                                if (onClickListenerImpl == null) {
                                    onClickListenerImpl = new TunnelDetailPeerBindingImpl.OnClickListenerImpl(1);
                                    this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl;
                                }
                                textView.setOnClickListener(onClickListenerImpl);
                                TextView textView2 = this.applicationsText;
                                TunnelDetailPeerBindingImpl.OnClickListenerImpl onClickListenerImpl2 = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
                                if (onClickListenerImpl2 == null) {
                                    onClickListenerImpl2 = new TunnelDetailPeerBindingImpl.OnClickListenerImpl(1);
                                    this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl2;
                                }
                                textView2.setOnClickListener(onClickListenerImpl2);
                                TextView textView3 = this.dnsSearchDomainsText;
                                TunnelDetailPeerBindingImpl.OnClickListenerImpl onClickListenerImpl3 = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
                                if (onClickListenerImpl3 == null) {
                                    onClickListenerImpl3 = new TunnelDetailPeerBindingImpl.OnClickListenerImpl(1);
                                    this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl3;
                                }
                                textView3.setOnClickListener(onClickListenerImpl3);
                                TextView textView4 = this.dnsServersText;
                                TunnelDetailPeerBindingImpl.OnClickListenerImpl onClickListenerImpl4 = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
                                if (onClickListenerImpl4 == null) {
                                    onClickListenerImpl4 = new TunnelDetailPeerBindingImpl.OnClickListenerImpl(1);
                                    this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl4;
                                }
                                textView4.setOnClickListener(onClickListenerImpl4);
                                TextView textView5 = this.interfaceNameText;
                                TunnelDetailPeerBindingImpl.OnClickListenerImpl onClickListenerImpl5 = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
                                if (onClickListenerImpl5 == null) {
                                    onClickListenerImpl5 = new TunnelDetailPeerBindingImpl.OnClickListenerImpl(1);
                                    this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl5;
                                }
                                textView5.setOnClickListener(onClickListenerImpl5);
                                TextView textView6 = this.listenPortText;
                                TunnelDetailPeerBindingImpl.OnClickListenerImpl onClickListenerImpl6 = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
                                if (onClickListenerImpl6 == null) {
                                    onClickListenerImpl6 = new TunnelDetailPeerBindingImpl.OnClickListenerImpl(1);
                                    this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl6;
                                }
                                textView6.setOnClickListener(onClickListenerImpl6);
                                TextView textView7 = this.mtuText;
                                TunnelDetailPeerBindingImpl.OnClickListenerImpl onClickListenerImpl7 = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
                                if (onClickListenerImpl7 == null) {
                                    onClickListenerImpl7 = new TunnelDetailPeerBindingImpl.OnClickListenerImpl(1);
                                    this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl7;
                                }
                                textView7.setOnClickListener(onClickListenerImpl7);
                                TextView textView8 = this.publicKeyText;
                                TunnelDetailPeerBindingImpl.OnClickListenerImpl onClickListenerImpl8 = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
                                if (onClickListenerImpl8 == null) {
                                    onClickListenerImpl8 = new TunnelDetailPeerBindingImpl.OnClickListenerImpl(1);
                                    this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl8;
                                }
                                textView8.setOnClickListener(onClickListenerImpl8);
                                TextView textView9 = this.specialJunkI1Text;
                                TunnelDetailPeerBindingImpl.OnClickListenerImpl onClickListenerImpl9 = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
                                if (onClickListenerImpl9 == null) {
                                    onClickListenerImpl9 = new TunnelDetailPeerBindingImpl.OnClickListenerImpl(1);
                                    this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl9;
                                }
                                textView9.setOnClickListener(onClickListenerImpl9);
                                TextView textView10 = this.specialJunkI2Text;
                                TunnelDetailPeerBindingImpl.OnClickListenerImpl onClickListenerImpl10 = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
                                if (onClickListenerImpl10 == null) {
                                    onClickListenerImpl10 = new TunnelDetailPeerBindingImpl.OnClickListenerImpl(1);
                                    this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl10;
                                }
                                textView10.setOnClickListener(onClickListenerImpl10);
                                TextView textView11 = this.specialJunkI3Text;
                                TunnelDetailPeerBindingImpl.OnClickListenerImpl onClickListenerImpl11 = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
                                if (onClickListenerImpl11 == null) {
                                    onClickListenerImpl11 = new TunnelDetailPeerBindingImpl.OnClickListenerImpl(1);
                                    this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl11;
                                }
                                textView11.setOnClickListener(onClickListenerImpl11);
                                TextView textView12 = this.specialJunkI4Text;
                                TunnelDetailPeerBindingImpl.OnClickListenerImpl onClickListenerImpl12 = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
                                if (onClickListenerImpl12 == null) {
                                    onClickListenerImpl12 = new TunnelDetailPeerBindingImpl.OnClickListenerImpl(1);
                                    this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl12;
                                }
                                textView12.setOnClickListener(onClickListenerImpl12);
                                TextView textView13 = this.specialJunkI5Text;
                                TunnelDetailPeerBindingImpl.OnClickListenerImpl onClickListenerImpl13 = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
                                if (onClickListenerImpl13 == null) {
                                    onClickListenerImpl13 = new TunnelDetailPeerBindingImpl.OnClickListenerImpl(1);
                                    this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl13;
                                }
                                textView13.setOnClickListener(onClickListenerImpl13);
                            }
                            if ((j8 & 49) != 0) {
                                FragmentKt.setText(this.interfaceNameText, str2);
                            }
                            if ((j8 & 41) != 0) {
                                ToggleSwitch view5 = this.tunnelSwitch;
                                Intrinsics.checkNotNullParameter(view5, "view");
                                view5.setCheckedInternal(z3);
                            }
                            if ((j8 & 36) != 0) {
                                ToggleSwitch view6 = this.tunnelSwitch;
                                Intrinsics.checkNotNullParameter(view6, "view");
                                view6.listener = safeFlow2;
                            }
                            if (j7 != 0) {
                                this.mOldConfigPeers = list2;
                                this.mOldAndroidLayoutTunnelDetailPeer = R.layout.tunnel_detail_peer;
                                return;
                            }
                            return;
                        }
                    } else {
                        z3 = z2;
                        safeFlow2 = safeFlow;
                        str3 = null;
                    }
                    z4 = false;
                    if ((j4 & 256) != 0) {
                    }
                    j5 = j4 & j2;
                    if (j5 != 0) {
                    }
                    j7 = j6 & j2;
                    j8 = j6;
                    if (j7 != 0) {
                    }
                    if ((j8 & 32) != 0) {
                    }
                    if ((j8 & 49) != 0) {
                    }
                    if ((j8 & 41) != 0) {
                    }
                    if ((j8 & 36) != 0) {
                    }
                    if (j7 != 0) {
                    }
                }
            }
        } else {
            str2 = null;
        }
        z2 = false;
        if ((j4 & j3) == 0) {
        }
        z4 = false;
        if ((j4 & 256) != 0) {
        }
        j5 = j4 & j2;
        if (j5 != 0) {
        }
        j7 = j6 & j2;
        j8 = j6;
        if (j7 != 0) {
        }
        if ((j8 & 32) != 0) {
        }
        if ((j8 & 49) != 0) {
        }
        if ((j8 & 41) != 0) {
        }
        if ((j8 & 36) != 0) {
        }
        if (j7 != 0) {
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
        if (i == 0) {
            if (i2 == 0) {
                synchronized (this) {
                    this.mDirtyFlags |= 1;
                }
                return true;
            }
            if (i2 == 44) {
                synchronized (this) {
                    this.mDirtyFlags |= 8;
                }
                return true;
            }
            if (i2 == 30) {
                synchronized (this) {
                    this.mDirtyFlags |= 16;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.portal.wg.lite.databinding.TunnelDetailFragmentBinding
    public final void setConfig(Config config) {
        this.mConfig = config;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(6);
        requestRebind();
    }

    @Override // com.portal.wg.lite.databinding.TunnelDetailFragmentBinding
    public final void setFragment(TunnelDetailFragment tunnelDetailFragment) {
        this.mFragment = tunnelDetailFragment;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(16);
        requestRebind();
    }

    @Override // com.portal.wg.lite.databinding.TunnelDetailFragmentBinding
    public final void setTunnel(ObservableTunnel observableTunnel) {
        updateRegistration(0, observableTunnel);
        this.mTunnel = observableTunnel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(48);
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean setVariable(int i, Object obj) {
        if (6 == i) {
            setConfig((Config) obj);
            return true;
        }
        if (16 == i) {
            setFragment((TunnelDetailFragment) obj);
            return true;
        }
        if (48 == i) {
            setTunnel((ObservableTunnel) obj);
            return true;
        }
        return false;
    }
}
