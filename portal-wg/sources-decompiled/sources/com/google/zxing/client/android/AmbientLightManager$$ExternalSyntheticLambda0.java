package com.google.zxing.client.android;

import android.os.Handler;
import androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager$1;
import com.journeyapps.barcodescanner.camera.CameraInstance;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class AmbientLightManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ boolean f$1;

    public /* synthetic */ AmbientLightManager$$ExternalSyntheticLambda0(Object obj, boolean z, int i) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                AmbientLightManager ambientLightManager = (AmbientLightManager) this.f$0;
                ambientLightManager.cameraManager.setTorch(this.f$1);
                return;
            case 1:
                InactivityTimer inactivityTimer = (InactivityTimer) ((AppCompatDelegateImpl$AutoNightModeManager$1) this.f$0).this$1;
                inactivityTimer.onBattery = this.f$1;
                if (inactivityTimer.registered) {
                    Handler handler = inactivityTimer.handler;
                    handler.removeCallbacksAndMessages(null);
                    if (inactivityTimer.onBattery) {
                        handler.postDelayed(inactivityTimer.callback, 300000L);
                        return;
                    }
                    return;
                }
                return;
            default:
                CameraInstance cameraInstance = (CameraInstance) this.f$0;
                cameraInstance.cameraManager.setTorch(this.f$1);
                return;
        }
    }
}
