package com.google.zxing.client.android;

import android.os.Handler;
import androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager$1;
import com.journeyapps.barcodescanner.CaptureActivity;
import com.journeyapps.barcodescanner.CaptureManager$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class InactivityTimer {
    public final CaptureManager$$ExternalSyntheticLambda0 callback;
    public final CaptureActivity context;
    public boolean onBattery;
    public boolean registered = false;
    public final AppCompatDelegateImpl$AutoNightModeManager$1 powerStatusReceiver = new AppCompatDelegateImpl$AutoNightModeManager$1(1, this);
    public final Handler handler = new Handler();

    public InactivityTimer(CaptureActivity captureActivity, CaptureManager$$ExternalSyntheticLambda0 captureManager$$ExternalSyntheticLambda0) {
        this.context = captureActivity;
        this.callback = captureManager$$ExternalSyntheticLambda0;
    }

    public final void cancel() {
        this.handler.removeCallbacksAndMessages(null);
        if (this.registered) {
            this.context.unregisterReceiver(this.powerStatusReceiver);
            this.registered = false;
        }
    }
}
