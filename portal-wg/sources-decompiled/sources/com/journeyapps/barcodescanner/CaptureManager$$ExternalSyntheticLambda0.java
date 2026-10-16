package com.journeyapps.barcodescanner;

import android.content.Intent;
import android.util.Log;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class CaptureManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ CaptureManager f$0;

    public /* synthetic */ CaptureManager$$ExternalSyntheticLambda0(CaptureManager captureManager, int i) {
        this.$r8$classId = i;
        this.f$0 = captureManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Log.d("CaptureManager", "Finishing due to inactivity");
                this.f$0.activity.finish();
                return;
            default:
                Intent intent = new Intent("com.google.zxing.client.android.SCAN");
                intent.putExtra("TIMEOUT", true);
                CaptureManager captureManager = this.f$0;
                captureManager.activity.setResult(0, intent);
                captureManager.closeAndFinish();
                return;
        }
    }
}
