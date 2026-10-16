package com.journeyapps.barcodescanner.camera;

import android.hardware.Camera;
import android.util.Log;
import com.journeyapps.barcodescanner.camera.CameraManager;
import kotlinx.coroutines.flow.SafeFlow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class CameraInstance$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ CameraInstance f$0;
    public final /* synthetic */ SafeFlow f$1;

    public /* synthetic */ CameraInstance$$ExternalSyntheticLambda0(CameraInstance cameraInstance, SafeFlow safeFlow, int i) {
        this.$r8$classId = i;
        this.f$0 = cameraInstance;
        this.f$1 = safeFlow;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                CameraInstance cameraInstance = this.f$0;
                if (!cameraInstance.open) {
                    Log.d("CameraInstance", "Camera is closed, not requesting preview");
                    return;
                }
                cameraInstance.cameraThread.enqueue(new CameraInstance$$ExternalSyntheticLambda0(cameraInstance, this.f$1, 1));
                return;
            default:
                CameraManager cameraManager = this.f$0.cameraManager;
                Camera camera = cameraManager.camera;
                if (camera != null && cameraManager.previewing) {
                    CameraManager.CameraPreviewCallback cameraPreviewCallback = cameraManager.cameraPreviewCallback;
                    cameraPreviewCallback.callback = this.f$1;
                    camera.setOneShotPreviewCallback(cameraPreviewCallback);
                    return;
                }
                return;
        }
    }
}
