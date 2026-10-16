package com.portal.wg.lite.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentKt;
import com.portal.wg.lite.R;
import com.portal.wg.lite.config.Attribute;
import com.portal.wg.lite.config.Peer;
import com.portal.wg.lite.crypto.Key;
import java.util.Optional;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelDetailPeerBindingImpl extends TunnelDetailPeerBinding {
    public static final SparseIntArray sViewsWithIds;
    public OnClickListenerImpl mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
    public long mDirtyFlags;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class OnClickListenerImpl implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ OnClickListenerImpl(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    ResultKt.copyTextView(view);
                    return;
                case 1:
                    ResultKt.copyTextView(view);
                    return;
                default:
                    ResultKt.copyTextView(view);
                    return;
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.peer_title, 12);
        sparseIntArray.put(R.id.public_key_label, 13);
        sparseIntArray.put(R.id.transfer_label, 14);
        sparseIntArray.put(R.id.latest_handshake_label, 15);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void executeBindings() {
        long j;
        long j2;
        long j3;
        String str;
        Optional optional;
        String str2;
        int i;
        int i2;
        int i3;
        String str3;
        Set set;
        Key key;
        Optional optional2;
        Optional optional3;
        boolean z;
        boolean z2;
        Integer num;
        boolean z3;
        boolean z4;
        int i4;
        long j4;
        long j5;
        long j6;
        long j7;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Peer peer = this.mItem;
        long j8 = j & 3;
        Set set2 = null;
        int i5 = 0;
        if (j8 != 0) {
            if (peer != null) {
                optional = peer.endpoint;
                key = peer.publicKey;
                optional2 = peer.preSharedKey;
                optional3 = peer.persistentKeepalive;
                set = peer.allowedIps;
            } else {
                set = null;
                optional = null;
                key = null;
                optional2 = null;
                optional3 = null;
            }
            if (optional != null) {
                z = optional.isPresent();
            } else {
                z = false;
            }
            if (key != null) {
                str2 = key.toBase64();
            } else {
                str2 = null;
            }
            if (optional2 != null) {
                z2 = optional2.isPresent();
            } else {
                z2 = false;
            }
            if (optional3 != null) {
                z3 = optional3.isPresent();
                j2 = 0;
                num = (Integer) optional3.orElse(0);
            } else {
                j2 = 0;
                num = null;
                z3 = false;
            }
            if (set != null) {
                z4 = set.isEmpty();
            } else {
                z4 = false;
            }
            if (j8 != 0) {
                if (z4) {
                    j7 = 32;
                } else {
                    j7 = 16;
                }
                j |= j7;
            }
            j3 = 3;
            this.persistentKeepaliveText.getResources().getQuantityString(R.plurals.persistent_keepalive_seconds_unit, num.intValue(), num);
            str = this.persistentKeepaliveText.getResources().getQuantityString(R.plurals.persistent_keepalive_seconds_unit, num.intValue(), num);
            if (z4) {
                i4 = 8;
            } else {
                i4 = 0;
            }
            if ((j & 3) != j2) {
                if (!z) {
                    j6 = 512;
                } else {
                    j6 = 256;
                }
                j |= j6;
            }
            if ((j & 3) != j2) {
                if (!z2) {
                    j5 = 8;
                } else {
                    j5 = 4;
                }
                j |= j5;
            }
            if ((j & 3) != j2) {
                if (!z3) {
                    j4 = 128;
                } else {
                    j4 = 64;
                }
                j |= j4;
            }
            if (!z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            if (!z2) {
                i3 = 8;
            } else {
                i3 = 0;
            }
            if (!z3) {
                i5 = 8;
            }
            set2 = set;
            i = i5;
            i5 = i4;
        } else {
            j2 = 0;
            j3 = 3;
            str = null;
            optional = null;
            str2 = null;
            i = 0;
            i2 = 0;
            i3 = 0;
        }
        if ((j & j3) != j2) {
            this.allowedIpsLabel.setVisibility(i5);
            TextView view = this.allowedIpsText;
            Intrinsics.checkNotNullParameter(view, "view");
            if (set2 != null) {
                str3 = Attribute.join(set2);
            } else {
                str3 = "";
            }
            view.setText(str3);
            this.allowedIpsText.setVisibility(i5);
            this.endpointLabel.setVisibility(i2);
            ResultKt.setOptionalText(this.endpointText, optional);
            this.endpointText.setVisibility(i2);
            this.persistentKeepaliveLabel.setVisibility(i);
            FragmentKt.setText(this.persistentKeepaliveText, str);
            this.persistentKeepaliveText.setVisibility(i);
            this.preSharedKeyLabel.setVisibility(i3);
            this.preSharedKeyText.setVisibility(i3);
            FragmentKt.setText(this.publicKeyText, str2);
        }
        if ((j & 2) != j2) {
            TextView textView = this.allowedIpsText;
            OnClickListenerImpl onClickListenerImpl = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
            if (onClickListenerImpl == null) {
                onClickListenerImpl = new OnClickListenerImpl(0);
                this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl;
            }
            textView.setOnClickListener(onClickListenerImpl);
            TextView textView2 = this.endpointText;
            OnClickListenerImpl onClickListenerImpl2 = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
            if (onClickListenerImpl2 == null) {
                onClickListenerImpl2 = new OnClickListenerImpl(0);
                this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl2;
            }
            textView2.setOnClickListener(onClickListenerImpl2);
            TextView textView3 = this.latestHandshakeText;
            OnClickListenerImpl onClickListenerImpl3 = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
            if (onClickListenerImpl3 == null) {
                onClickListenerImpl3 = new OnClickListenerImpl(0);
                this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl3;
            }
            textView3.setOnClickListener(onClickListenerImpl3);
            TextView textView4 = this.persistentKeepaliveText;
            OnClickListenerImpl onClickListenerImpl4 = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
            if (onClickListenerImpl4 == null) {
                onClickListenerImpl4 = new OnClickListenerImpl(0);
                this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl4;
            }
            textView4.setOnClickListener(onClickListenerImpl4);
            TextView textView5 = this.publicKeyText;
            OnClickListenerImpl onClickListenerImpl5 = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
            if (onClickListenerImpl5 == null) {
                onClickListenerImpl5 = new OnClickListenerImpl(0);
                this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl5;
            }
            textView5.setOnClickListener(onClickListenerImpl5);
            TextView textView6 = this.transferText;
            OnClickListenerImpl onClickListenerImpl6 = this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener;
            if (onClickListenerImpl6 == null) {
                onClickListenerImpl6 = new OnClickListenerImpl(0);
                this.mClipboardUtilsCopyTextViewAndroidViewViewOnClickListener = onClickListenerImpl6;
            }
            textView6.setOnClickListener(onClickListenerImpl6);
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
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean setVariable(int i, Object obj) {
        if (22 == i) {
            this.mItem = (Peer) obj;
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            notifyPropertyChanged(22);
            requestRebind();
            return true;
        }
        return false;
    }
}
