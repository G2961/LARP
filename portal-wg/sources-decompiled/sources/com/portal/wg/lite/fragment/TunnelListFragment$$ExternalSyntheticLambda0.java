package com.portal.wg.lite.fragment;

import android.content.ContentResolver;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.result.ActivityResultCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.LifecycleOwnerKt;
import com.journeyapps.barcodescanner.ScanIntentResult;
import com.journeyapps.barcodescanner.ScanOptions;
import com.portal.wg.lite.Application$onCreate$2;
import com.portal.wg.lite.R;
import com.portal.wg.lite.activity.TunnelCreatorActivity;
import com.portal.wg.lite.model.TunnelManager$onCreate$1;
import java.util.HashMap;
import kotlinx.coroutines.AwaitKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class TunnelListFragment$$ExternalSyntheticLambda0 implements ActivityResultCallback, FragmentResultListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ TunnelListFragment f$0;

    public /* synthetic */ TunnelListFragment$$ExternalSyntheticLambda0(TunnelListFragment tunnelListFragment, int i) {
        this.$r8$classId = i;
        this.f$0 = tunnelListFragment;
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        TunnelListFragment tunnelListFragment;
        AppCompatActivity activity;
        ContentResolver contentResolver;
        switch (this.$r8$classId) {
            case 0:
                Uri uri = (Uri) obj;
                if (uri != null && (activity = (tunnelListFragment = this.f$0).getActivity()) != null && (contentResolver = activity.getContentResolver()) != null) {
                    AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity), null, new TunnelManager$onCreate$1(contentResolver, uri, tunnelListFragment, null, 8), 3);
                    return;
                }
                return;
            default:
                String str = ((ScanIntentResult) obj).contents;
                TunnelListFragment tunnelListFragment2 = this.f$0;
                AppCompatActivity activity2 = tunnelListFragment2.getActivity();
                if (str != null && activity2 != null) {
                    AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity2), null, new Application$onCreate$2(tunnelListFragment2, str, null, 5), 3);
                    return;
                }
                return;
        }
    }

    @Override // androidx.fragment.app.FragmentResultListener
    public void onFragmentResult(String str, Bundle bundle) {
        String string = bundle.getString("request_method");
        if (string != null) {
            int hashCode = string.hashCode();
            TunnelListFragment tunnelListFragment = this.f$0;
            switch (hashCode) {
                case -1997123755:
                    if (string.equals("request_import")) {
                        tunnelListFragment.tunnelFileImportResultLauncher.launch("*/*");
                        return;
                    }
                    return;
                case 1303236141:
                    if (string.equals("request_scan")) {
                        Fragment.AnonymousClass10 anonymousClass10 = tunnelListFragment.qrImportResultLauncher;
                        ScanOptions scanOptions = new ScanOptions();
                        Boolean bool = Boolean.FALSE;
                        HashMap hashMap = scanOptions.moreExtras;
                        hashMap.put("SCAN_ORIENTATION_LOCKED", bool);
                        hashMap.put("BEEP_ENABLED", bool);
                        String string2 = tunnelListFragment.getString(R.string.qr_code_hint);
                        if (string2 != null) {
                            hashMap.put("PROMPT_MESSAGE", string2);
                        }
                        anonymousClass10.launch(scanOptions);
                        return;
                    }
                    return;
                case 1303353912:
                    if (string.equals("request_warp")) {
                        tunnelListFragment.handleWarpGeneration();
                        return;
                    }
                    return;
                case 2130345132:
                    if (string.equals("request_create")) {
                        tunnelListFragment.startActivity(new Intent(tunnelListFragment.requireActivity(), (Class<?>) TunnelCreatorActivity.class));
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }
}
