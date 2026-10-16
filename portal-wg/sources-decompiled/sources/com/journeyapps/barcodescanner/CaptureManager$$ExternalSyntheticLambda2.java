package com.journeyapps.barcodescanner;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.portal.wg.lite.databinding.ConfigNamingDialogFragmentBinding;
import com.portal.wg.lite.fragment.ConfigNamingDialogFragment;
import com.portal.wg.lite.model.TunnelManager$onCreate$1;
import kotlinx.coroutines.AwaitKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class CaptureManager$$ExternalSyntheticLambda2 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ CaptureManager$$ExternalSyntheticLambda2(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        AppCompatActivity activity;
        switch (this.$r8$classId) {
            case 0:
                ((CaptureManager) this.f$0).activity.finish();
                return;
            case 1:
                ConfigNamingDialogFragment configNamingDialogFragment = (ConfigNamingDialogFragment) this.f$0;
                ConfigNamingDialogFragmentBinding configNamingDialogFragmentBinding = configNamingDialogFragment.binding;
                if (configNamingDialogFragmentBinding != null && (activity = configNamingDialogFragment.getActivity()) != null) {
                    AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity), null, new TunnelManager$onCreate$1(String.valueOf(configNamingDialogFragmentBinding.tunnelNameText.getText()), configNamingDialogFragment, configNamingDialogFragmentBinding, null, 2), 3);
                    return;
                }
                return;
            default:
                ((ConfigNamingDialogFragment) this.f$0).dismissInternal(false, false);
                return;
        }
    }
}
