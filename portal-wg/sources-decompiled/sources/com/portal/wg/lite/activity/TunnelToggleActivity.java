package com.portal.wg.lite.activity;

import android.os.Bundle;
import androidx.activity.result.ActivityResultRegistry$2;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.inputmethod.InputConnectionCompat$$ExternalSyntheticLambda0;
import androidx.lifecycle.LifecycleOwnerKt;
import com.journeyapps.barcodescanner.ScanContract;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.flow.FlowKt__CollectKt$launchIn$1;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelToggleActivity extends AppCompatActivity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final ActivityResultRegistry$2 permissionActivityResultLauncher = (ActivityResultRegistry$2) registerForActivityResult(new InputConnectionCompat$$ExternalSyntheticLambda0(5, this), new ScanContract(4));

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, new FlowKt__CollectKt$launchIn$1(this, null, 4), 3);
    }
}
