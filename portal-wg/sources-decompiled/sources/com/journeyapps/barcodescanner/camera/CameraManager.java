package com.journeyapps.barcodescanner.camera;

import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import androidx.core.content.res.ComplexColorCompat;
import androidx.fragment.app.FragmentKt;
import com.google.zxing.client.android.AmbientLightManager;
import com.journeyapps.barcodescanner.DecoderThread;
import com.journeyapps.barcodescanner.Size;
import com.journeyapps.barcodescanner.SourceData;
import com.portal.wg.lite.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.scheduling.TaskContextImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class CameraManager {
    public AmbientLightManager ambientLightManager;
    public AutoFocusManager autoFocusManager;
    public Camera camera;
    public Camera.CameraInfo cameraInfo;
    public String defaultParameters;
    public ComplexColorCompat displayConfiguration;
    public Size previewSize;
    public boolean previewing;
    public Size requestedPreviewSize;
    public TaskContextImpl settings = new TaskContextImpl();
    public int rotationDegrees = -1;
    public final CameraPreviewCallback cameraPreviewCallback = new CameraPreviewCallback();

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class CameraPreviewCallback implements Camera.PreviewCallback {
        public SafeFlow callback;
        public Size resolution;

        public CameraPreviewCallback() {
        }

        @Override // android.hardware.Camera.PreviewCallback
        public final void onPreviewFrame(byte[] bArr, Camera camera) {
            Size size = this.resolution;
            SafeFlow safeFlow = this.callback;
            if (size != null && safeFlow != null) {
                try {
                    if (bArr != null) {
                        SourceData sourceData = new SourceData(bArr, size.width, size.height, camera.getParameters().getPreviewFormat(), CameraManager.this.rotationDegrees);
                        if (CameraManager.this.cameraInfo.facing == 1) {
                            sourceData.previewMirrored = true;
                        }
                        synchronized (((DecoderThread) safeFlow.block).LOCK) {
                            try {
                                DecoderThread decoderThread = (DecoderThread) safeFlow.block;
                                if (decoderThread.running) {
                                    decoderThread.handler.obtainMessage(R.id.zxing_decode, sourceData).sendToTarget();
                                }
                            } finally {
                            }
                        }
                        return;
                    }
                    throw new NullPointerException("No preview data received");
                } catch (RuntimeException e) {
                    Log.e("CameraManager", "Camera preview failed", e);
                    safeFlow.onPreviewError();
                    return;
                }
            }
            Log.d("CameraManager", "Got preview callback, but no handler or resolution available");
            if (safeFlow != null) {
                new Exception("No resolution available");
                safeFlow.onPreviewError();
            }
        }
    }

    public CameraManager(Context context) {
    }

    public final int calculateDisplayRotation() {
        int i;
        int i2 = this.displayConfiguration.mColor;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        i3 = 270;
                    }
                } else {
                    i3 = 180;
                }
            } else {
                i3 = 90;
            }
        }
        Camera.CameraInfo cameraInfo = this.cameraInfo;
        if (cameraInfo.facing == 1) {
            i = (360 - ((cameraInfo.orientation + i3) % 360)) % 360;
        } else {
            i = ((cameraInfo.orientation - i3) + 360) % 360;
        }
        Log.i("CameraManager", "Camera Display Orientation: " + i);
        return i;
    }

    public final void configure() {
        if (this.camera != null) {
            try {
                int calculateDisplayRotation = calculateDisplayRotation();
                this.rotationDegrees = calculateDisplayRotation;
                this.camera.setDisplayOrientation(calculateDisplayRotation);
            } catch (Exception unused) {
                Log.w("CameraManager", "Failed to set rotation.");
            }
            try {
                setDesiredParameters(false);
            } catch (Exception unused2) {
                try {
                    setDesiredParameters(true);
                } catch (Exception unused3) {
                    Log.w("CameraManager", "Camera rejected even safe-mode parameters! No configuration");
                }
            }
            Camera.Size previewSize = this.camera.getParameters().getPreviewSize();
            if (previewSize == null) {
                this.previewSize = this.requestedPreviewSize;
            } else {
                this.previewSize = new Size(previewSize.width, previewSize.height);
            }
            this.cameraPreviewCallback.resolution = this.previewSize;
            return;
        }
        throw new RuntimeException("Camera not open");
    }

    public final void open() {
        Camera open;
        int cameraId = FragmentKt.getCameraId(this.settings.taskMode);
        if (cameraId == -1) {
            open = null;
        } else {
            open = Camera.open(cameraId);
        }
        this.camera = open;
        if (open != null) {
            int cameraId2 = FragmentKt.getCameraId(this.settings.taskMode);
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            this.cameraInfo = cameraInfo;
            Camera.getCameraInfo(cameraId2, cameraInfo);
            return;
        }
        throw new RuntimeException("Failed to open camera");
    }

    public final void setDesiredParameters(boolean z) {
        boolean z2;
        String str;
        Camera.Parameters parameters = this.camera.getParameters();
        String str2 = this.defaultParameters;
        if (str2 == null) {
            this.defaultParameters = parameters.flatten();
        } else {
            parameters.unflatten(str2);
        }
        if (parameters == null) {
            Log.w("CameraManager", "Device error: no camera parameters are available. Proceeding without configuration.");
            return;
        }
        Log.i("CameraManager", "Initial camera parameters: " + parameters.flatten());
        if (z) {
            Log.w("CameraManager", "In camera config safe mode -- most settings will not be honored");
        }
        this.settings.getClass();
        int i = CameraConfigurationUtils.$r8$clinit;
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        String findSettableValue = CameraConfigurationUtils.findSettableValue("focus mode", supportedFocusModes, "auto");
        if (!z && findSettableValue == null) {
            findSettableValue = CameraConfigurationUtils.findSettableValue("focus mode", supportedFocusModes, "macro", "edof");
        }
        if (findSettableValue != null) {
            if (findSettableValue.equals(parameters.getFocusMode())) {
                Log.i("CameraConfiguration", "Focus mode already set to ".concat(findSettableValue));
            } else {
                parameters.setFocusMode(findSettableValue);
            }
        }
        if (!z) {
            CameraConfigurationUtils.setTorch(parameters, false);
            this.settings.getClass();
            this.settings.getClass();
            this.settings.getClass();
        }
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        if (supportedPreviewSizes == null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                arrayList.add(new Size(previewSize.width, previewSize.height));
            }
        } else {
            for (Camera.Size size : supportedPreviewSizes) {
                arrayList.add(new Size(size.width, size.height));
            }
        }
        int[] iArr = null;
        if (arrayList.size() == 0) {
            this.requestedPreviewSize = null;
        } else {
            ComplexColorCompat complexColorCompat = this.displayConfiguration;
            int i2 = this.rotationDegrees;
            if (i2 != -1) {
                if (i2 % 180 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                final Size size2 = (Size) complexColorCompat.mShader;
                if (size2 == null) {
                    size2 = null;
                } else if (z2) {
                    size2 = new Size(size2.height, size2.width);
                }
                final FragmentKt fragmentKt = (FragmentKt) complexColorCompat.mColorStateList;
                fragmentKt.getClass();
                if (size2 != null) {
                    Collections.sort(arrayList, new Comparator() { // from class: com.journeyapps.barcodescanner.camera.PreviewScalingStrategy$1
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            FragmentKt fragmentKt2 = FragmentKt.this;
                            Size size3 = size2;
                            return Float.compare(fragmentKt2.getScore((Size) obj2, size3), fragmentKt2.getScore((Size) obj, size3));
                        }
                    });
                }
                Log.i("PreviewScalingStrategy", "Viewfinder size: " + size2);
                Log.i("PreviewScalingStrategy", "Preview in order of preference: " + arrayList);
                Size size3 = (Size) arrayList.get(0);
                this.requestedPreviewSize = size3;
                parameters.setPreviewSize(size3.width, size3.height);
            } else {
                throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
            }
        }
        if (Build.DEVICE.equals("glass-1")) {
            List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
            StringBuilder sb = new StringBuilder("Supported FPS ranges: ");
            if (supportedPreviewFpsRange != null && !supportedPreviewFpsRange.isEmpty()) {
                StringBuilder sb2 = new StringBuilder("[");
                Iterator<int[]> it = supportedPreviewFpsRange.iterator();
                while (it.hasNext()) {
                    sb2.append(Arrays.toString(it.next()));
                    if (it.hasNext()) {
                        sb2.append(", ");
                    }
                }
                sb2.append(']');
                str = sb2.toString();
            } else {
                str = "[]";
            }
            sb.append(str);
            Log.i("CameraConfiguration", sb.toString());
            if (supportedPreviewFpsRange != null && !supportedPreviewFpsRange.isEmpty()) {
                Iterator<int[]> it2 = supportedPreviewFpsRange.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    int[] next = it2.next();
                    int i3 = next[0];
                    int i4 = next[1];
                    if (i3 >= 10000 && i4 <= 20000) {
                        iArr = next;
                        break;
                    }
                }
                if (iArr == null) {
                    Log.i("CameraConfiguration", "No suitable FPS range?");
                } else {
                    int[] iArr2 = new int[2];
                    parameters.getPreviewFpsRange(iArr2);
                    if (Arrays.equals(iArr2, iArr)) {
                        Log.i("CameraConfiguration", "FPS range already set to " + Arrays.toString(iArr));
                    } else {
                        Log.i("CameraConfiguration", "Setting FPS range to " + Arrays.toString(iArr));
                        parameters.setPreviewFpsRange(iArr[0], iArr[1]);
                    }
                }
            }
        }
        Log.i("CameraManager", "Final camera parameters: " + parameters.flatten());
        this.camera.setParameters(parameters);
    }

    public final void setTorch(boolean z) {
        boolean z2;
        String flashMode;
        Camera camera = this.camera;
        if (camera != null) {
            try {
                Camera.Parameters parameters = camera.getParameters();
                if (parameters != null && (flashMode = parameters.getFlashMode()) != null && ("on".equals(flashMode) || "torch".equals(flashMode))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z != z2) {
                    AutoFocusManager autoFocusManager = this.autoFocusManager;
                    if (autoFocusManager != null) {
                        autoFocusManager.stop();
                    }
                    Camera.Parameters parameters2 = this.camera.getParameters();
                    CameraConfigurationUtils.setTorch(parameters2, z);
                    this.settings.getClass();
                    this.camera.setParameters(parameters2);
                    AutoFocusManager autoFocusManager2 = this.autoFocusManager;
                    if (autoFocusManager2 != null) {
                        autoFocusManager2.stopped = false;
                        autoFocusManager2.focus();
                    }
                }
            } catch (RuntimeException e) {
                Log.e("CameraManager", "Failed to set torch", e);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, com.google.zxing.client.android.AmbientLightManager] */
    public final void startPreview() {
        Camera camera = this.camera;
        if (camera != null && !this.previewing) {
            camera.startPreview();
            this.previewing = true;
            this.autoFocusManager = new AutoFocusManager(this.camera, this.settings);
            TaskContextImpl taskContextImpl = this.settings;
            ?? obj = new Object();
            obj.cameraManager = this;
            obj.handler = new Handler();
            this.ambientLightManager = obj;
            taskContextImpl.getClass();
        }
    }
}
