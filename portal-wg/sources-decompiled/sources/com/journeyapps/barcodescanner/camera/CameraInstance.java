package com.journeyapps.barcodescanner.camera;

import android.os.Handler;
import androidx.core.content.res.ComplexColorCompat;
import com.google.zxing.pdf417.decoder.DetectionResult;
import com.portal.wg.lite.crypto.KeyPair;
import kotlinx.coroutines.scheduling.TaskContextImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class CameraInstance {
    public boolean cameraClosed;
    public CameraManager cameraManager;
    public TaskContextImpl cameraSettings;
    public DetectionResult cameraThread;
    public AnonymousClass1 closer;
    public AnonymousClass1 configure;
    public ComplexColorCompat displayConfiguration;
    public Handler mainHandler;
    public boolean open;
    public AnonymousClass1 previewStarter;
    public Handler readyHandler;
    public KeyPair surface;
}
