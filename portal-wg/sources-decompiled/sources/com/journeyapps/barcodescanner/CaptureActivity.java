package com.journeyapps.barcodescanner;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.KeyEvent;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentKt;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.client.android.AmbientLightManager$$ExternalSyntheticLambda0;
import com.google.zxing.client.android.DecodeFormatManager;
import com.google.zxing.client.android.DecodeHintManager;
import com.google.zxing.client.android.InactivityTimer;
import com.google.zxing.pdf417.decoder.DetectionResult;
import com.journeyapps.barcodescanner.camera.CameraInstance;
import com.portal.wg.lite.R;
import com.portal.wg.lite.crypto.KeyPair;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.scheduling.TaskContextImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class CaptureActivity extends Activity {
    public DecoratedBarcodeView barcodeScannerView;
    public CaptureManager capture;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d7  */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.google.zxing.MultiFormatReader, java.lang.Object] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        boolean z;
        List list;
        EnumSet enumSet;
        Bundle extras;
        TaskContextImpl taskContextImpl;
        String stringExtra;
        DecoderThread decoderThread;
        TextView textView;
        CameraInstance cameraInstance;
        int intExtra;
        int i;
        super.onCreate(bundle);
        setContentView(R.layout.zxing_capture);
        DecoratedBarcodeView decoratedBarcodeView = (DecoratedBarcodeView) findViewById(R.id.zxing_barcode_scanner);
        this.barcodeScannerView = decoratedBarcodeView;
        CaptureManager captureManager = new CaptureManager(this, decoratedBarcodeView);
        this.capture = captureManager;
        Intent intent = getIntent();
        getWindow().addFlags(128);
        if (bundle != null) {
            captureManager.orientationLock = bundle.getInt("SAVED_ORIENTATION_LOCK", -1);
        }
        if (intent != null) {
            if (intent.getBooleanExtra("SCAN_ORIENTATION_LOCKED", true)) {
                if (captureManager.orientationLock == -1) {
                    int rotation = getWindowManager().getDefaultDisplay().getRotation();
                    int i2 = getResources().getConfiguration().orientation;
                    if (i2 == 2) {
                        if (rotation != 0 && rotation != 1) {
                            i = 8;
                            captureManager.orientationLock = i;
                        }
                        i = 0;
                        captureManager.orientationLock = i;
                    } else {
                        if (i2 == 1) {
                            if (rotation != 0 && rotation != 3) {
                                i = 9;
                            } else {
                                i = 1;
                            }
                            captureManager.orientationLock = i;
                        }
                        i = 0;
                        captureManager.orientationLock = i;
                    }
                }
                setRequestedOrientation(captureManager.orientationLock);
            }
            if ("com.google.zxing.client.android.SCAN".equals(intent.getAction())) {
                Pattern pattern = DecodeFormatManager.COMMA_PATTERN;
                String stringExtra2 = intent.getStringExtra("SCAN_FORMATS");
                EnumMap enumMap = null;
                if (stringExtra2 != null) {
                    list = Arrays.asList(DecodeFormatManager.COMMA_PATTERN.split(stringExtra2));
                } else {
                    list = null;
                }
                String stringExtra3 = intent.getStringExtra("SCAN_MODE");
                if (list != null) {
                    enumSet = EnumSet.noneOf(BarcodeFormat.class);
                    try {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            enumSet.add(BarcodeFormat.valueOf((String) it.next()));
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                    int i3 = DecodeHintManager.$r8$clinit;
                    extras = intent.getExtras();
                    if (extras != null && !extras.isEmpty()) {
                        enumMap = new EnumMap(DecodeHintType.class);
                        for (DecodeHintType decodeHintType : DecodeHintType.values()) {
                            if (decodeHintType != DecodeHintType.CHARACTER_SET && decodeHintType != DecodeHintType.NEED_RESULT_POINT_CALLBACK && decodeHintType != DecodeHintType.POSSIBLE_FORMATS) {
                                String name = decodeHintType.name();
                                Class cls = decodeHintType.valueType;
                                if (extras.containsKey(name)) {
                                    if (cls.equals(Void.class)) {
                                        enumMap.put((EnumMap) decodeHintType, (DecodeHintType) Boolean.TRUE);
                                    } else {
                                        Object obj = extras.get(name);
                                        if (cls.isInstance(obj)) {
                                            enumMap.put((EnumMap) decodeHintType, (DecodeHintType) obj);
                                        } else {
                                            Log.w("DecodeHintManager", "Ignoring hint " + decodeHintType + " because it is not assignable from " + obj);
                                        }
                                    }
                                }
                            }
                        }
                        Log.i("DecodeHintManager", "Hints from the Intent: " + enumMap);
                    }
                    taskContextImpl = new TaskContextImpl();
                    if (intent.hasExtra("SCAN_CAMERA_ID") && (intExtra = intent.getIntExtra("SCAN_CAMERA_ID", -1)) >= 0) {
                        taskContextImpl.taskMode = intExtra;
                    }
                    if (intent.hasExtra("TORCH_ENABLED") && intent.getBooleanExtra("TORCH_ENABLED", false)) {
                        BarcodeView barcodeView = decoratedBarcodeView.barcodeView;
                        boolean z2 = true;
                        barcodeView.torchOn = true;
                        cameraInstance = barcodeView.cameraInstance;
                        if (cameraInstance != null) {
                            FragmentKt.validateMainThread();
                            if (cameraInstance.open) {
                                cameraInstance.cameraThread.enqueue(new AmbientLightManager$$ExternalSyntheticLambda0(cameraInstance, z2, 2));
                            }
                        }
                    }
                    stringExtra = intent.getStringExtra("PROMPT_MESSAGE");
                    if (stringExtra != null && (textView = decoratedBarcodeView.statusView) != null) {
                        textView.setText(stringExtra);
                    }
                    int intExtra2 = intent.getIntExtra("SCAN_TYPE", 0);
                    String stringExtra4 = intent.getStringExtra("CHARACTER_SET");
                    new Object().setHints(enumMap);
                    BarcodeView barcodeView2 = decoratedBarcodeView.barcodeView;
                    barcodeView2.cameraSettings = taskContextImpl;
                    DetectionResult detectionResult = new DetectionResult(1);
                    detectionResult.barcodeMetadata = enumSet;
                    detectionResult.detectionResultColumns = enumMap;
                    detectionResult.boundingBox = stringExtra4;
                    detectionResult.barcodeColumnCount = intExtra2;
                    FragmentKt.validateMainThread();
                    barcodeView2.decoderFactory = detectionResult;
                    decoderThread = barcodeView2.decoderThread;
                    if (decoderThread != null) {
                        decoderThread.decoder = barcodeView2.createDecoder();
                    }
                }
                if (stringExtra3 != null) {
                    enumSet = (Set) DecodeFormatManager.FORMATS_FOR_MODE.get(stringExtra3);
                } else {
                    enumSet = null;
                }
                int i32 = DecodeHintManager.$r8$clinit;
                extras = intent.getExtras();
                if (extras != null) {
                    enumMap = new EnumMap(DecodeHintType.class);
                    while (r13 < r12) {
                    }
                    Log.i("DecodeHintManager", "Hints from the Intent: " + enumMap);
                }
                taskContextImpl = new TaskContextImpl();
                if (intent.hasExtra("SCAN_CAMERA_ID")) {
                    taskContextImpl.taskMode = intExtra;
                }
                if (intent.hasExtra("TORCH_ENABLED")) {
                    BarcodeView barcodeView3 = decoratedBarcodeView.barcodeView;
                    boolean z22 = true;
                    barcodeView3.torchOn = true;
                    cameraInstance = barcodeView3.cameraInstance;
                    if (cameraInstance != null) {
                    }
                }
                stringExtra = intent.getStringExtra("PROMPT_MESSAGE");
                if (stringExtra != null) {
                    textView.setText(stringExtra);
                }
                int intExtra22 = intent.getIntExtra("SCAN_TYPE", 0);
                String stringExtra42 = intent.getStringExtra("CHARACTER_SET");
                new Object().setHints(enumMap);
                BarcodeView barcodeView22 = decoratedBarcodeView.barcodeView;
                barcodeView22.cameraSettings = taskContextImpl;
                DetectionResult detectionResult2 = new DetectionResult(1);
                detectionResult2.barcodeMetadata = enumSet;
                detectionResult2.detectionResultColumns = enumMap;
                detectionResult2.boundingBox = stringExtra42;
                detectionResult2.barcodeColumnCount = intExtra22;
                FragmentKt.validateMainThread();
                barcodeView22.decoderFactory = detectionResult2;
                decoderThread = barcodeView22.decoderThread;
                if (decoderThread != null) {
                }
            }
            if (!intent.getBooleanExtra("BEEP_ENABLED", true)) {
                captureManager.beepManager.beepEnabled = false;
            }
            if (intent.hasExtra("SHOW_MISSING_CAMERA_PERMISSION_DIALOG")) {
                boolean booleanExtra = intent.getBooleanExtra("SHOW_MISSING_CAMERA_PERMISSION_DIALOG", true);
                String stringExtra5 = intent.getStringExtra("MISSING_CAMERA_PERMISSION_DIALOG_MESSAGE");
                captureManager.showDialogIfMissingCameraPermission = booleanExtra;
                if (stringExtra5 == null) {
                    stringExtra5 = "";
                }
                captureManager.missingCameraPermissionDialogMessage = stringExtra5;
            }
            if (intent.hasExtra("TIMEOUT")) {
                z = true;
                captureManager.handler.postDelayed(new CaptureManager$$ExternalSyntheticLambda0(captureManager, 1), intent.getLongExtra("TIMEOUT", 0L));
            } else {
                z = true;
            }
            if (intent.getBooleanExtra("BARCODE_IMAGE_ENABLED", false)) {
                captureManager.returnBarcodeImagePath = z;
            }
        }
        CaptureManager captureManager2 = this.capture;
        DecoratedBarcodeView decoratedBarcodeView2 = captureManager2.barcodeView;
        SafeFlow safeFlow = captureManager2.callback;
        BarcodeView barcodeView4 = decoratedBarcodeView2.barcodeView;
        KeyPair keyPair = new KeyPair(decoratedBarcodeView2, 26, safeFlow);
        barcodeView4.decodeMode = 2;
        barcodeView4.callback = keyPair;
        barcodeView4.startDecoderThread();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        CaptureManager captureManager = this.capture;
        captureManager.destroyed = true;
        captureManager.inactivityTimer.cancel();
        captureManager.handler.removeCallbacksAndMessages(null);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!this.barcodeScannerView.onKeyDown(i, keyEvent) && !super.onKeyDown(i, keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        CaptureManager captureManager = this.capture;
        captureManager.inactivityTimer.cancel();
        BarcodeView barcodeView = captureManager.barcodeView.barcodeView;
        CameraInstance cameraInstance = barcodeView.cameraInstance;
        barcodeView.pause();
        long nanoTime = System.nanoTime();
        while (cameraInstance != null && !cameraInstance.cameraClosed && System.nanoTime() - nanoTime <= 2000000000) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        CaptureManager captureManager = this.capture;
        captureManager.getClass();
        if (i == 250) {
            if (iArr.length > 0 && iArr[0] == 0) {
                captureManager.barcodeView.barcodeView.resume();
                return;
            }
            Intent intent = new Intent("com.google.zxing.client.android.SCAN");
            intent.putExtra("MISSING_CAMERA_PERMISSION", true);
            captureManager.activity.setResult(0, intent);
            if (captureManager.showDialogIfMissingCameraPermission) {
                captureManager.displayFrameworkBugMessageAndExit(captureManager.missingCameraPermissionDialogMessage);
            } else {
                captureManager.closeAndFinish();
            }
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        CaptureManager captureManager = this.capture;
        CaptureActivity captureActivity = captureManager.activity;
        if (ContextCompat.checkSelfPermission(captureActivity, "android.permission.CAMERA") == 0) {
            captureManager.barcodeView.barcodeView.resume();
        } else if (!captureManager.askedPermission) {
            ActivityCompat.requestPermissions(captureActivity, new String[]{"android.permission.CAMERA"}, 250);
            captureManager.askedPermission = true;
        }
        InactivityTimer inactivityTimer = captureManager.inactivityTimer;
        if (!inactivityTimer.registered) {
            inactivityTimer.context.registerReceiver(inactivityTimer.powerStatusReceiver, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            inactivityTimer.registered = true;
        }
        Handler handler = inactivityTimer.handler;
        handler.removeCallbacksAndMessages(null);
        if (inactivityTimer.onBattery) {
            handler.postDelayed(inactivityTimer.callback, 300000L);
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("SAVED_ORIENTATION_LOCK", this.capture.orientationLock);
    }
}
