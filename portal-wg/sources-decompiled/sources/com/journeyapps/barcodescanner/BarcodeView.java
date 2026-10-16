package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.OrientationEventListener;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.core.content.res.ComplexColorCompat;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.fragment.app.Fragment$$ExternalSyntheticLambda1;
import androidx.fragment.app.FragmentKt;
import com.google.zxing.DecodeHintType;
import com.google.zxing.ResultPoint;
import com.google.zxing.client.android.AmbientLightManager$$ExternalSyntheticLambda0;
import com.google.zxing.client.android.BeepManager;
import com.google.zxing.client.android.R$styleable;
import com.google.zxing.pdf417.decoder.DetectionResult;
import com.journeyapps.barcodescanner.Size;
import com.journeyapps.barcodescanner.camera.CameraInstance;
import com.journeyapps.barcodescanner.camera.CameraInstance$$ExternalSyntheticLambda0;
import com.journeyapps.barcodescanner.camera.CameraManager;
import com.journeyapps.barcodescanner.camera.FitXYStrategy;
import com.portal.wg.lite.QuickTileService$$ExternalSyntheticLambda0;
import com.portal.wg.lite.R;
import com.portal.wg.lite.crypto.KeyPair;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.scheduling.TaskContextImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class BarcodeView extends ViewGroup {
    public static final /* synthetic */ int $r8$clinit = 0;
    public KeyPair callback;
    public CameraInstance cameraInstance;
    public TaskContextImpl cameraSettings;
    public Size containerSize;
    public Size currentSurfaceSize;
    public int decodeMode;
    public DetectionResult decoderFactory;
    public DecoderThread decoderThread;
    public ComplexColorCompat displayConfiguration;
    public final CameraPreview$5 fireState;
    public Rect framingRect;
    public Size framingRectSize;
    public final double marginFraction;
    public int openedOrientation;
    public boolean previewActive;
    public Rect previewFramingRect;
    public FragmentKt previewScalingStrategy;
    public Size previewSize;
    public final Handler resultHandler;
    public final SafeFlow rotationCallback;
    public final DetectionResult rotationListener;
    public final Handler stateHandler;
    public final ArrayList stateListeners;
    public final CameraPreview$2 surfaceCallback;
    public Rect surfaceRect;
    public SurfaceView surfaceView;
    public TextureView textureView;
    public boolean torchOn;
    public boolean useTextureView;
    public final WindowManager windowManager;

    /* JADX WARN: Type inference failed for: r0v1, types: [com.journeyapps.barcodescanner.CameraPreview$2] */
    public BarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.useTextureView = false;
        this.previewActive = false;
        this.openedOrientation = -1;
        this.stateListeners = new ArrayList();
        this.cameraSettings = new TaskContextImpl();
        this.framingRect = null;
        this.previewFramingRect = null;
        this.framingRectSize = null;
        this.marginFraction = 0.1d;
        this.previewScalingStrategy = null;
        this.torchOn = false;
        this.surfaceCallback = new SurfaceHolder.Callback() { // from class: com.journeyapps.barcodescanner.CameraPreview$2
            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                if (surfaceHolder == null) {
                    int i4 = BarcodeView.$r8$clinit;
                    Log.e("BarcodeView", "*** WARNING *** surfaceChanged() gave us a null surface!");
                } else {
                    Size size = new Size(i2, i3);
                    BarcodeView barcodeView = BarcodeView.this;
                    barcodeView.currentSurfaceSize = size;
                    barcodeView.startPreviewIfReady();
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                BarcodeView.this.currentSurfaceSize = null;
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            }
        };
        final int i = 1;
        Handler.Callback callback = new Handler.Callback(this) { // from class: com.journeyapps.barcodescanner.BarcodeView.1
            public final /* synthetic */ BarcodeView this$0;

            {
                this.this$0 = this;
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                KeyPair keyPair;
                ComplexColorCompat complexColorCompat;
                switch (i) {
                    case 0:
                        BarcodeView barcodeView = this.this$0;
                        int i2 = message.what;
                        if (i2 == R.id.zxing_decode_succeeded) {
                            BarcodeResult barcodeResult = (BarcodeResult) message.obj;
                            if (barcodeResult == null || (keyPair = barcodeView.callback) == null || barcodeView.decodeMode == 1) {
                                return true;
                            }
                            SafeFlow safeFlow = (SafeFlow) keyPair.privateKey;
                            ((CaptureManager) safeFlow.block).barcodeView.barcodeView.pause();
                            BeepManager beepManager = ((CaptureManager) safeFlow.block).beepManager;
                            synchronized (beepManager) {
                                if (beepManager.beepEnabled) {
                                    beepManager.playBeepSound();
                                }
                            }
                            ((CaptureManager) safeFlow.block).handler.post(new QuickTileService$$ExternalSyntheticLambda0(safeFlow, 4, barcodeResult));
                            if (barcodeView.decodeMode != 2) {
                                return true;
                            }
                            barcodeView.decodeMode = 1;
                            barcodeView.callback = null;
                            barcodeView.stopDecoderThread();
                            return true;
                        }
                        if (i2 == R.id.zxing_decode_failed) {
                            return true;
                        }
                        if (i2 == R.id.zxing_possible_result_points) {
                            List<ResultPoint> list = (List) message.obj;
                            KeyPair keyPair2 = barcodeView.callback;
                            if (keyPair2 == null || barcodeView.decodeMode == 1) {
                                return true;
                            }
                            keyPair2.getClass();
                            for (ResultPoint resultPoint : list) {
                                ViewfinderView viewfinderView = ((DecoratedBarcodeView) keyPair2.publicKey).viewFinder;
                                if (viewfinderView.possibleResultPoints.size() < 20) {
                                    viewfinderView.possibleResultPoints.add(resultPoint);
                                }
                            }
                            return true;
                        }
                        return false;
                    default:
                        BarcodeView barcodeView2 = this.this$0;
                        CameraPreview$5 cameraPreview$5 = barcodeView2.fireState;
                        int i3 = message.what;
                        if (i3 == R.id.zxing_prewiew_size_ready) {
                            Size size = (Size) message.obj;
                            barcodeView2.previewSize = size;
                            Size size2 = barcodeView2.containerSize;
                            if (size2 != null) {
                                if (size != null && (complexColorCompat = barcodeView2.displayConfiguration) != null) {
                                    int i4 = size.width;
                                    int i5 = size.height;
                                    int i6 = size2.width;
                                    int i7 = size2.height;
                                    Rect scalePreview = ((FragmentKt) complexColorCompat.mColorStateList).scalePreview(size, (Size) complexColorCompat.mShader);
                                    if (scalePreview.width() > 0 && scalePreview.height() > 0) {
                                        barcodeView2.surfaceRect = scalePreview;
                                        Rect rect = new Rect(0, 0, i6, i7);
                                        Rect rect2 = barcodeView2.surfaceRect;
                                        double d = barcodeView2.marginFraction;
                                        Rect rect3 = new Rect(rect);
                                        rect3.intersect(rect2);
                                        if (barcodeView2.framingRectSize != null) {
                                            rect3.inset(Math.max(0, (rect3.width() - barcodeView2.framingRectSize.width) / 2), Math.max(0, (rect3.height() - barcodeView2.framingRectSize.height) / 2));
                                        } else {
                                            int min = (int) Math.min(rect3.width() * d, rect3.height() * d);
                                            rect3.inset(min, min);
                                            if (rect3.height() > rect3.width()) {
                                                rect3.inset(0, (rect3.height() - rect3.width()) / 2);
                                            }
                                        }
                                        barcodeView2.framingRect = rect3;
                                        Rect rect4 = new Rect(barcodeView2.framingRect);
                                        Rect rect5 = barcodeView2.surfaceRect;
                                        rect4.offset(-rect5.left, -rect5.top);
                                        Rect rect6 = new Rect((rect4.left * i4) / barcodeView2.surfaceRect.width(), (rect4.top * i5) / barcodeView2.surfaceRect.height(), (rect4.right * i4) / barcodeView2.surfaceRect.width(), (rect4.bottom * i5) / barcodeView2.surfaceRect.height());
                                        barcodeView2.previewFramingRect = rect6;
                                        if (rect6.width() > 0 && barcodeView2.previewFramingRect.height() > 0) {
                                            cameraPreview$5.previewSized();
                                        } else {
                                            barcodeView2.previewFramingRect = null;
                                            barcodeView2.framingRect = null;
                                            Log.w("BarcodeView", "Preview frame is too small");
                                        }
                                    }
                                    barcodeView2.requestLayout();
                                    barcodeView2.startPreviewIfReady();
                                } else {
                                    barcodeView2.previewFramingRect = null;
                                    barcodeView2.framingRect = null;
                                    barcodeView2.surfaceRect = null;
                                    throw new IllegalStateException("containerSize or previewSize is not set yet");
                                }
                            }
                            return true;
                        }
                        if (i3 == R.id.zxing_camera_error) {
                            Exception exc = (Exception) message.obj;
                            if (barcodeView2.cameraInstance == null) {
                                return false;
                            }
                            barcodeView2.pause();
                            cameraPreview$5.cameraError(exc);
                            return false;
                        }
                        if (i3 != R.id.zxing_camera_closed) {
                            return false;
                        }
                        cameraPreview$5.cameraClosed();
                        return false;
                }
            }
        };
        this.rotationCallback = new SafeFlow(5, this);
        this.fireState = new CameraPreview$5(0, this);
        if (getBackground() == null) {
            setBackgroundColor(-16777216);
        }
        initializeAttributes(attributeSet);
        this.windowManager = (WindowManager) context.getSystemService("window");
        this.stateHandler = new Handler(callback);
        this.rotationListener = new DetectionResult(2);
        this.decodeMode = 1;
        this.callback = null;
        final int i2 = 0;
        Handler.Callback callback2 = new Handler.Callback(this) { // from class: com.journeyapps.barcodescanner.BarcodeView.1
            public final /* synthetic */ BarcodeView this$0;

            {
                this.this$0 = this;
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                KeyPair keyPair;
                ComplexColorCompat complexColorCompat;
                switch (i2) {
                    case 0:
                        BarcodeView barcodeView = this.this$0;
                        int i22 = message.what;
                        if (i22 == R.id.zxing_decode_succeeded) {
                            BarcodeResult barcodeResult = (BarcodeResult) message.obj;
                            if (barcodeResult == null || (keyPair = barcodeView.callback) == null || barcodeView.decodeMode == 1) {
                                return true;
                            }
                            SafeFlow safeFlow = (SafeFlow) keyPair.privateKey;
                            ((CaptureManager) safeFlow.block).barcodeView.barcodeView.pause();
                            BeepManager beepManager = ((CaptureManager) safeFlow.block).beepManager;
                            synchronized (beepManager) {
                                if (beepManager.beepEnabled) {
                                    beepManager.playBeepSound();
                                }
                            }
                            ((CaptureManager) safeFlow.block).handler.post(new QuickTileService$$ExternalSyntheticLambda0(safeFlow, 4, barcodeResult));
                            if (barcodeView.decodeMode != 2) {
                                return true;
                            }
                            barcodeView.decodeMode = 1;
                            barcodeView.callback = null;
                            barcodeView.stopDecoderThread();
                            return true;
                        }
                        if (i22 == R.id.zxing_decode_failed) {
                            return true;
                        }
                        if (i22 == R.id.zxing_possible_result_points) {
                            List<ResultPoint> list = (List) message.obj;
                            KeyPair keyPair2 = barcodeView.callback;
                            if (keyPair2 == null || barcodeView.decodeMode == 1) {
                                return true;
                            }
                            keyPair2.getClass();
                            for (ResultPoint resultPoint : list) {
                                ViewfinderView viewfinderView = ((DecoratedBarcodeView) keyPair2.publicKey).viewFinder;
                                if (viewfinderView.possibleResultPoints.size() < 20) {
                                    viewfinderView.possibleResultPoints.add(resultPoint);
                                }
                            }
                            return true;
                        }
                        return false;
                    default:
                        BarcodeView barcodeView2 = this.this$0;
                        CameraPreview$5 cameraPreview$5 = barcodeView2.fireState;
                        int i3 = message.what;
                        if (i3 == R.id.zxing_prewiew_size_ready) {
                            Size size = (Size) message.obj;
                            barcodeView2.previewSize = size;
                            Size size2 = barcodeView2.containerSize;
                            if (size2 != null) {
                                if (size != null && (complexColorCompat = barcodeView2.displayConfiguration) != null) {
                                    int i4 = size.width;
                                    int i5 = size.height;
                                    int i6 = size2.width;
                                    int i7 = size2.height;
                                    Rect scalePreview = ((FragmentKt) complexColorCompat.mColorStateList).scalePreview(size, (Size) complexColorCompat.mShader);
                                    if (scalePreview.width() > 0 && scalePreview.height() > 0) {
                                        barcodeView2.surfaceRect = scalePreview;
                                        Rect rect = new Rect(0, 0, i6, i7);
                                        Rect rect2 = barcodeView2.surfaceRect;
                                        double d = barcodeView2.marginFraction;
                                        Rect rect3 = new Rect(rect);
                                        rect3.intersect(rect2);
                                        if (barcodeView2.framingRectSize != null) {
                                            rect3.inset(Math.max(0, (rect3.width() - barcodeView2.framingRectSize.width) / 2), Math.max(0, (rect3.height() - barcodeView2.framingRectSize.height) / 2));
                                        } else {
                                            int min = (int) Math.min(rect3.width() * d, rect3.height() * d);
                                            rect3.inset(min, min);
                                            if (rect3.height() > rect3.width()) {
                                                rect3.inset(0, (rect3.height() - rect3.width()) / 2);
                                            }
                                        }
                                        barcodeView2.framingRect = rect3;
                                        Rect rect4 = new Rect(barcodeView2.framingRect);
                                        Rect rect5 = barcodeView2.surfaceRect;
                                        rect4.offset(-rect5.left, -rect5.top);
                                        Rect rect6 = new Rect((rect4.left * i4) / barcodeView2.surfaceRect.width(), (rect4.top * i5) / barcodeView2.surfaceRect.height(), (rect4.right * i4) / barcodeView2.surfaceRect.width(), (rect4.bottom * i5) / barcodeView2.surfaceRect.height());
                                        barcodeView2.previewFramingRect = rect6;
                                        if (rect6.width() > 0 && barcodeView2.previewFramingRect.height() > 0) {
                                            cameraPreview$5.previewSized();
                                        } else {
                                            barcodeView2.previewFramingRect = null;
                                            barcodeView2.framingRect = null;
                                            Log.w("BarcodeView", "Preview frame is too small");
                                        }
                                    }
                                    barcodeView2.requestLayout();
                                    barcodeView2.startPreviewIfReady();
                                } else {
                                    barcodeView2.previewFramingRect = null;
                                    barcodeView2.framingRect = null;
                                    barcodeView2.surfaceRect = null;
                                    throw new IllegalStateException("containerSize or previewSize is not set yet");
                                }
                            }
                            return true;
                        }
                        if (i3 == R.id.zxing_camera_error) {
                            Exception exc = (Exception) message.obj;
                            if (barcodeView2.cameraInstance == null) {
                                return false;
                            }
                            barcodeView2.pause();
                            cameraPreview$5.cameraError(exc);
                            return false;
                        }
                        if (i3 != R.id.zxing_camera_closed) {
                            return false;
                        }
                        cameraPreview$5.cameraClosed();
                        return false;
                }
            }
        };
        this.decoderFactory = new DetectionResult(1);
        this.resultHandler = new Handler(callback2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, com.journeyapps.barcodescanner.DecoderResultPointCallback] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.google.zxing.MultiFormatReader, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.journeyapps.barcodescanner.Decoder, com.journeyapps.barcodescanner.MixedDecoder] */
    public final Decoder createDecoder() {
        Decoder decoder;
        if (this.decoderFactory == null) {
            this.decoderFactory = new DetectionResult(1);
        }
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        hashMap.put(DecodeHintType.NEED_RESULT_POINT_CALLBACK, obj);
        DetectionResult detectionResult = this.decoderFactory;
        detectionResult.getClass();
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        enumMap.putAll(hashMap);
        EnumMap enumMap2 = (EnumMap) detectionResult.detectionResultColumns;
        if (enumMap2 != null) {
            enumMap.putAll(enumMap2);
        }
        Set set = (Set) detectionResult.barcodeMetadata;
        if (set != null) {
            enumMap.put((EnumMap) DecodeHintType.POSSIBLE_FORMATS, (DecodeHintType) set);
        }
        String str = (String) detectionResult.boundingBox;
        if (str != null) {
            enumMap.put((EnumMap) DecodeHintType.CHARACTER_SET, (DecodeHintType) str);
        }
        ?? obj2 = new Object();
        obj2.setHints(enumMap);
        int i = detectionResult.barcodeColumnCount;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    decoder = new Decoder(obj2);
                } else {
                    ?? decoder2 = new Decoder(obj2);
                    decoder2.isInverted = true;
                    decoder = decoder2;
                }
            } else {
                decoder = new Decoder(obj2);
            }
        } else {
            decoder = new Decoder(obj2);
        }
        obj.decoder = decoder;
        return decoder;
    }

    public final void initializeAttributes(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.zxing_camera_preview);
        int dimension = (int) obtainStyledAttributes.getDimension(1, -1.0f);
        int dimension2 = (int) obtainStyledAttributes.getDimension(0, -1.0f);
        if (dimension > 0 && dimension2 > 0) {
            this.framingRectSize = new Size(dimension, dimension2);
        }
        this.useTextureView = obtainStyledAttributes.getBoolean(3, true);
        int integer = obtainStyledAttributes.getInteger(2, -1);
        if (integer == 1) {
            this.previewScalingStrategy = new FitXYStrategy(1);
        } else if (integer == 2) {
            this.previewScalingStrategy = new FitXYStrategy(2);
        } else if (integer == 3) {
            this.previewScalingStrategy = new FitXYStrategy(0);
        }
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.useTextureView) {
            TextureView textureView = new TextureView(getContext());
            this.textureView = textureView;
            textureView.setSurfaceTextureListener(new CameraPreview$1(this));
            addView(this.textureView);
            return;
        }
        SurfaceView surfaceView = new SurfaceView(getContext());
        this.surfaceView = surfaceView;
        surfaceView.getHolder().addCallback(this.surfaceCallback);
        addView(this.surfaceView);
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [androidx.core.content.res.ComplexColorCompat, java.lang.Object] */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Size size = new Size(i3 - i, i4 - i2);
        this.containerSize = size;
        CameraInstance cameraInstance = this.cameraInstance;
        if (cameraInstance != null && cameraInstance.displayConfiguration == null) {
            int rotation = this.windowManager.getDefaultDisplay().getRotation();
            ?? obj = new Object();
            obj.mColorStateList = new FitXYStrategy(2);
            obj.mColor = rotation;
            obj.mShader = size;
            this.displayConfiguration = obj;
            Object obj2 = this.previewScalingStrategy;
            if (obj2 == null) {
                if (this.textureView != null) {
                    obj2 = new FitXYStrategy(1);
                } else {
                    obj2 = new FitXYStrategy(2);
                }
            }
            obj.mColorStateList = obj2;
            CameraInstance cameraInstance2 = this.cameraInstance;
            cameraInstance2.displayConfiguration = obj;
            cameraInstance2.cameraManager.displayConfiguration = obj;
            FragmentKt.validateMainThread();
            if (cameraInstance2.open) {
                cameraInstance2.cameraThread.enqueue(cameraInstance2.configure);
                boolean z2 = this.torchOn;
                if (z2) {
                    CameraInstance cameraInstance3 = this.cameraInstance;
                    cameraInstance3.getClass();
                    FragmentKt.validateMainThread();
                    if (cameraInstance3.open) {
                        cameraInstance3.cameraThread.enqueue(new AmbientLightManager$$ExternalSyntheticLambda0(cameraInstance3, z2, 2));
                    }
                }
            } else {
                throw new IllegalStateException("CameraInstance is not open");
            }
        }
        SurfaceView surfaceView = this.surfaceView;
        if (surfaceView != null) {
            Rect rect = this.surfaceRect;
            if (rect == null) {
                surfaceView.layout(0, 0, getWidth(), getHeight());
                return;
            } else {
                surfaceView.layout(rect.left, rect.top, rect.right, rect.bottom);
                return;
            }
        }
        TextureView textureView = this.textureView;
        if (textureView != null) {
            textureView.layout(0, 0, getWidth(), getHeight());
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("super"));
        boolean z = bundle.getBoolean("torch");
        this.torchOn = z;
        CameraInstance cameraInstance = this.cameraInstance;
        if (cameraInstance != null) {
            FragmentKt.validateMainThread();
            if (cameraInstance.open) {
                cameraInstance.cameraThread.enqueue(new AmbientLightManager$$ExternalSyntheticLambda0(cameraInstance, z, 2));
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", onSaveInstanceState);
        bundle.putBoolean("torch", this.torchOn);
        return bundle;
    }

    public final void pause() {
        TextureView textureView;
        SurfaceView surfaceView;
        stopDecoderThread();
        FragmentKt.validateMainThread();
        Log.d("BarcodeView", "pause()");
        this.openedOrientation = -1;
        CameraInstance cameraInstance = this.cameraInstance;
        if (cameraInstance != null) {
            FragmentKt.validateMainThread();
            if (cameraInstance.open) {
                cameraInstance.cameraThread.enqueue(cameraInstance.closer);
            } else {
                cameraInstance.cameraClosed = true;
            }
            cameraInstance.open = false;
            this.cameraInstance = null;
            this.previewActive = false;
        } else {
            this.stateHandler.sendEmptyMessage(R.id.zxing_camera_closed);
        }
        if (this.currentSurfaceSize == null && (surfaceView = this.surfaceView) != null) {
            surfaceView.getHolder().removeCallback(this.surfaceCallback);
        }
        if (this.currentSurfaceSize == null && (textureView = this.textureView) != null) {
            textureView.setSurfaceTextureListener(null);
        }
        this.containerSize = null;
        this.previewSize = null;
        this.previewFramingRect = null;
        DetectionResult detectionResult = this.rotationListener;
        RotationListener$1 rotationListener$1 = (RotationListener$1) detectionResult.detectionResultColumns;
        if (rotationListener$1 != null) {
            rotationListener$1.disable();
        }
        detectionResult.detectionResultColumns = null;
        detectionResult.barcodeMetadata = null;
        detectionResult.boundingBox = null;
        this.fireState.previewStopped();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.journeyapps.barcodescanner.camera.CameraInstance, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.journeyapps.barcodescanner.camera.CameraInstance$1] */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.journeyapps.barcodescanner.camera.CameraInstance$1] */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.journeyapps.barcodescanner.camera.CameraInstance$1] */
    public final void resume() {
        FragmentKt.validateMainThread();
        Log.d("BarcodeView", "resume()");
        if (this.cameraInstance != null) {
            Log.w("BarcodeView", "initCamera called twice");
        } else {
            Context context = getContext();
            final ?? obj = new Object();
            obj.open = false;
            obj.cameraClosed = true;
            obj.cameraSettings = new TaskContextImpl();
            final int i = 0;
            Runnable runnable = new Runnable() { // from class: com.journeyapps.barcodescanner.camera.CameraInstance.1
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    switch (i) {
                        case 0:
                            CameraInstance cameraInstance = obj;
                            try {
                                Log.d("CameraInstance", "Opening camera");
                                cameraInstance.cameraManager.open();
                                return;
                            } catch (Exception e) {
                                Handler handler = cameraInstance.readyHandler;
                                if (handler != null) {
                                    handler.obtainMessage(R.id.zxing_camera_error, e).sendToTarget();
                                }
                                Log.e("CameraInstance", "Failed to open camera", e);
                                return;
                            }
                        case 1:
                            CameraInstance cameraInstance2 = obj;
                            CameraManager cameraManager = cameraInstance2.cameraManager;
                            try {
                                Log.d("CameraInstance", "Configuring camera");
                                cameraManager.configure();
                                Handler handler2 = cameraInstance2.readyHandler;
                                if (handler2 != null) {
                                    Size size = cameraManager.previewSize;
                                    if (size == null) {
                                        size = null;
                                    } else {
                                        int i2 = cameraManager.rotationDegrees;
                                        if (i2 != -1) {
                                            if (i2 % 180 != 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                size = new Size(size.height, size.width);
                                            }
                                        } else {
                                            throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
                                        }
                                    }
                                    handler2.obtainMessage(R.id.zxing_prewiew_size_ready, size).sendToTarget();
                                    return;
                                }
                                return;
                            } catch (Exception e2) {
                                Handler handler3 = cameraInstance2.readyHandler;
                                if (handler3 != null) {
                                    handler3.obtainMessage(R.id.zxing_camera_error, e2).sendToTarget();
                                }
                                Log.e("CameraInstance", "Failed to configure camera", e2);
                                return;
                            }
                        case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                            CameraInstance cameraInstance3 = obj;
                            CameraManager cameraManager2 = cameraInstance3.cameraManager;
                            try {
                                Log.d("CameraInstance", "Starting preview");
                                KeyPair keyPair = cameraInstance3.surface;
                                Camera camera = cameraManager2.camera;
                                SurfaceHolder surfaceHolder = (SurfaceHolder) keyPair.privateKey;
                                if (surfaceHolder != null) {
                                    camera.setPreviewDisplay(surfaceHolder);
                                } else {
                                    camera.setPreviewTexture((SurfaceTexture) keyPair.publicKey);
                                }
                                cameraManager2.startPreview();
                                return;
                            } catch (Exception e3) {
                                Handler handler4 = cameraInstance3.readyHandler;
                                if (handler4 != null) {
                                    handler4.obtainMessage(R.id.zxing_camera_error, e3).sendToTarget();
                                }
                                Log.e("CameraInstance", "Failed to start preview", e3);
                                return;
                            }
                        default:
                            try {
                                Log.d("CameraInstance", "Closing camera");
                                CameraManager cameraManager3 = obj.cameraManager;
                                AutoFocusManager autoFocusManager = cameraManager3.autoFocusManager;
                                if (autoFocusManager != null) {
                                    autoFocusManager.stop();
                                    cameraManager3.autoFocusManager = null;
                                }
                                if (cameraManager3.ambientLightManager != null) {
                                    cameraManager3.ambientLightManager = null;
                                }
                                Camera camera2 = cameraManager3.camera;
                                if (camera2 != null && cameraManager3.previewing) {
                                    camera2.stopPreview();
                                    cameraManager3.cameraPreviewCallback.callback = null;
                                    cameraManager3.previewing = false;
                                }
                                CameraManager cameraManager4 = obj.cameraManager;
                                Camera camera3 = cameraManager4.camera;
                                if (camera3 != null) {
                                    camera3.release();
                                    cameraManager4.camera = null;
                                }
                            } catch (Exception e4) {
                                Log.e("CameraInstance", "Failed to close camera", e4);
                            }
                            CameraInstance cameraInstance4 = obj;
                            cameraInstance4.cameraClosed = true;
                            cameraInstance4.readyHandler.sendEmptyMessage(R.id.zxing_camera_closed);
                            DetectionResult detectionResult = obj.cameraThread;
                            synchronized (detectionResult.boundingBox) {
                                int i3 = detectionResult.barcodeColumnCount - 1;
                                detectionResult.barcodeColumnCount = i3;
                                if (i3 == 0) {
                                    synchronized (detectionResult.boundingBox) {
                                        ((HandlerThread) detectionResult.detectionResultColumns).quit();
                                        detectionResult.detectionResultColumns = null;
                                        detectionResult.barcodeMetadata = null;
                                    }
                                }
                            }
                            return;
                    }
                }
            };
            final int i2 = 1;
            obj.configure = new Runnable() { // from class: com.journeyapps.barcodescanner.camera.CameraInstance.1
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    switch (i2) {
                        case 0:
                            CameraInstance cameraInstance = obj;
                            try {
                                Log.d("CameraInstance", "Opening camera");
                                cameraInstance.cameraManager.open();
                                return;
                            } catch (Exception e) {
                                Handler handler = cameraInstance.readyHandler;
                                if (handler != null) {
                                    handler.obtainMessage(R.id.zxing_camera_error, e).sendToTarget();
                                }
                                Log.e("CameraInstance", "Failed to open camera", e);
                                return;
                            }
                        case 1:
                            CameraInstance cameraInstance2 = obj;
                            CameraManager cameraManager = cameraInstance2.cameraManager;
                            try {
                                Log.d("CameraInstance", "Configuring camera");
                                cameraManager.configure();
                                Handler handler2 = cameraInstance2.readyHandler;
                                if (handler2 != null) {
                                    Size size = cameraManager.previewSize;
                                    if (size == null) {
                                        size = null;
                                    } else {
                                        int i22 = cameraManager.rotationDegrees;
                                        if (i22 != -1) {
                                            if (i22 % 180 != 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                size = new Size(size.height, size.width);
                                            }
                                        } else {
                                            throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
                                        }
                                    }
                                    handler2.obtainMessage(R.id.zxing_prewiew_size_ready, size).sendToTarget();
                                    return;
                                }
                                return;
                            } catch (Exception e2) {
                                Handler handler3 = cameraInstance2.readyHandler;
                                if (handler3 != null) {
                                    handler3.obtainMessage(R.id.zxing_camera_error, e2).sendToTarget();
                                }
                                Log.e("CameraInstance", "Failed to configure camera", e2);
                                return;
                            }
                        case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                            CameraInstance cameraInstance3 = obj;
                            CameraManager cameraManager2 = cameraInstance3.cameraManager;
                            try {
                                Log.d("CameraInstance", "Starting preview");
                                KeyPair keyPair = cameraInstance3.surface;
                                Camera camera = cameraManager2.camera;
                                SurfaceHolder surfaceHolder = (SurfaceHolder) keyPair.privateKey;
                                if (surfaceHolder != null) {
                                    camera.setPreviewDisplay(surfaceHolder);
                                } else {
                                    camera.setPreviewTexture((SurfaceTexture) keyPair.publicKey);
                                }
                                cameraManager2.startPreview();
                                return;
                            } catch (Exception e3) {
                                Handler handler4 = cameraInstance3.readyHandler;
                                if (handler4 != null) {
                                    handler4.obtainMessage(R.id.zxing_camera_error, e3).sendToTarget();
                                }
                                Log.e("CameraInstance", "Failed to start preview", e3);
                                return;
                            }
                        default:
                            try {
                                Log.d("CameraInstance", "Closing camera");
                                CameraManager cameraManager3 = obj.cameraManager;
                                AutoFocusManager autoFocusManager = cameraManager3.autoFocusManager;
                                if (autoFocusManager != null) {
                                    autoFocusManager.stop();
                                    cameraManager3.autoFocusManager = null;
                                }
                                if (cameraManager3.ambientLightManager != null) {
                                    cameraManager3.ambientLightManager = null;
                                }
                                Camera camera2 = cameraManager3.camera;
                                if (camera2 != null && cameraManager3.previewing) {
                                    camera2.stopPreview();
                                    cameraManager3.cameraPreviewCallback.callback = null;
                                    cameraManager3.previewing = false;
                                }
                                CameraManager cameraManager4 = obj.cameraManager;
                                Camera camera3 = cameraManager4.camera;
                                if (camera3 != null) {
                                    camera3.release();
                                    cameraManager4.camera = null;
                                }
                            } catch (Exception e4) {
                                Log.e("CameraInstance", "Failed to close camera", e4);
                            }
                            CameraInstance cameraInstance4 = obj;
                            cameraInstance4.cameraClosed = true;
                            cameraInstance4.readyHandler.sendEmptyMessage(R.id.zxing_camera_closed);
                            DetectionResult detectionResult = obj.cameraThread;
                            synchronized (detectionResult.boundingBox) {
                                int i3 = detectionResult.barcodeColumnCount - 1;
                                detectionResult.barcodeColumnCount = i3;
                                if (i3 == 0) {
                                    synchronized (detectionResult.boundingBox) {
                                        ((HandlerThread) detectionResult.detectionResultColumns).quit();
                                        detectionResult.detectionResultColumns = null;
                                        detectionResult.barcodeMetadata = null;
                                    }
                                }
                            }
                            return;
                    }
                }
            };
            final int i3 = 2;
            obj.previewStarter = new Runnable() { // from class: com.journeyapps.barcodescanner.camera.CameraInstance.1
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    switch (i3) {
                        case 0:
                            CameraInstance cameraInstance = obj;
                            try {
                                Log.d("CameraInstance", "Opening camera");
                                cameraInstance.cameraManager.open();
                                return;
                            } catch (Exception e) {
                                Handler handler = cameraInstance.readyHandler;
                                if (handler != null) {
                                    handler.obtainMessage(R.id.zxing_camera_error, e).sendToTarget();
                                }
                                Log.e("CameraInstance", "Failed to open camera", e);
                                return;
                            }
                        case 1:
                            CameraInstance cameraInstance2 = obj;
                            CameraManager cameraManager = cameraInstance2.cameraManager;
                            try {
                                Log.d("CameraInstance", "Configuring camera");
                                cameraManager.configure();
                                Handler handler2 = cameraInstance2.readyHandler;
                                if (handler2 != null) {
                                    Size size = cameraManager.previewSize;
                                    if (size == null) {
                                        size = null;
                                    } else {
                                        int i22 = cameraManager.rotationDegrees;
                                        if (i22 != -1) {
                                            if (i22 % 180 != 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                size = new Size(size.height, size.width);
                                            }
                                        } else {
                                            throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
                                        }
                                    }
                                    handler2.obtainMessage(R.id.zxing_prewiew_size_ready, size).sendToTarget();
                                    return;
                                }
                                return;
                            } catch (Exception e2) {
                                Handler handler3 = cameraInstance2.readyHandler;
                                if (handler3 != null) {
                                    handler3.obtainMessage(R.id.zxing_camera_error, e2).sendToTarget();
                                }
                                Log.e("CameraInstance", "Failed to configure camera", e2);
                                return;
                            }
                        case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                            CameraInstance cameraInstance3 = obj;
                            CameraManager cameraManager2 = cameraInstance3.cameraManager;
                            try {
                                Log.d("CameraInstance", "Starting preview");
                                KeyPair keyPair = cameraInstance3.surface;
                                Camera camera = cameraManager2.camera;
                                SurfaceHolder surfaceHolder = (SurfaceHolder) keyPair.privateKey;
                                if (surfaceHolder != null) {
                                    camera.setPreviewDisplay(surfaceHolder);
                                } else {
                                    camera.setPreviewTexture((SurfaceTexture) keyPair.publicKey);
                                }
                                cameraManager2.startPreview();
                                return;
                            } catch (Exception e3) {
                                Handler handler4 = cameraInstance3.readyHandler;
                                if (handler4 != null) {
                                    handler4.obtainMessage(R.id.zxing_camera_error, e3).sendToTarget();
                                }
                                Log.e("CameraInstance", "Failed to start preview", e3);
                                return;
                            }
                        default:
                            try {
                                Log.d("CameraInstance", "Closing camera");
                                CameraManager cameraManager3 = obj.cameraManager;
                                AutoFocusManager autoFocusManager = cameraManager3.autoFocusManager;
                                if (autoFocusManager != null) {
                                    autoFocusManager.stop();
                                    cameraManager3.autoFocusManager = null;
                                }
                                if (cameraManager3.ambientLightManager != null) {
                                    cameraManager3.ambientLightManager = null;
                                }
                                Camera camera2 = cameraManager3.camera;
                                if (camera2 != null && cameraManager3.previewing) {
                                    camera2.stopPreview();
                                    cameraManager3.cameraPreviewCallback.callback = null;
                                    cameraManager3.previewing = false;
                                }
                                CameraManager cameraManager4 = obj.cameraManager;
                                Camera camera3 = cameraManager4.camera;
                                if (camera3 != null) {
                                    camera3.release();
                                    cameraManager4.camera = null;
                                }
                            } catch (Exception e4) {
                                Log.e("CameraInstance", "Failed to close camera", e4);
                            }
                            CameraInstance cameraInstance4 = obj;
                            cameraInstance4.cameraClosed = true;
                            cameraInstance4.readyHandler.sendEmptyMessage(R.id.zxing_camera_closed);
                            DetectionResult detectionResult = obj.cameraThread;
                            synchronized (detectionResult.boundingBox) {
                                int i32 = detectionResult.barcodeColumnCount - 1;
                                detectionResult.barcodeColumnCount = i32;
                                if (i32 == 0) {
                                    synchronized (detectionResult.boundingBox) {
                                        ((HandlerThread) detectionResult.detectionResultColumns).quit();
                                        detectionResult.detectionResultColumns = null;
                                        detectionResult.barcodeMetadata = null;
                                    }
                                }
                            }
                            return;
                    }
                }
            };
            final int i4 = 3;
            obj.closer = new Runnable() { // from class: com.journeyapps.barcodescanner.camera.CameraInstance.1
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    switch (i4) {
                        case 0:
                            CameraInstance cameraInstance = obj;
                            try {
                                Log.d("CameraInstance", "Opening camera");
                                cameraInstance.cameraManager.open();
                                return;
                            } catch (Exception e) {
                                Handler handler = cameraInstance.readyHandler;
                                if (handler != null) {
                                    handler.obtainMessage(R.id.zxing_camera_error, e).sendToTarget();
                                }
                                Log.e("CameraInstance", "Failed to open camera", e);
                                return;
                            }
                        case 1:
                            CameraInstance cameraInstance2 = obj;
                            CameraManager cameraManager = cameraInstance2.cameraManager;
                            try {
                                Log.d("CameraInstance", "Configuring camera");
                                cameraManager.configure();
                                Handler handler2 = cameraInstance2.readyHandler;
                                if (handler2 != null) {
                                    Size size = cameraManager.previewSize;
                                    if (size == null) {
                                        size = null;
                                    } else {
                                        int i22 = cameraManager.rotationDegrees;
                                        if (i22 != -1) {
                                            if (i22 % 180 != 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                size = new Size(size.height, size.width);
                                            }
                                        } else {
                                            throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
                                        }
                                    }
                                    handler2.obtainMessage(R.id.zxing_prewiew_size_ready, size).sendToTarget();
                                    return;
                                }
                                return;
                            } catch (Exception e2) {
                                Handler handler3 = cameraInstance2.readyHandler;
                                if (handler3 != null) {
                                    handler3.obtainMessage(R.id.zxing_camera_error, e2).sendToTarget();
                                }
                                Log.e("CameraInstance", "Failed to configure camera", e2);
                                return;
                            }
                        case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                            CameraInstance cameraInstance3 = obj;
                            CameraManager cameraManager2 = cameraInstance3.cameraManager;
                            try {
                                Log.d("CameraInstance", "Starting preview");
                                KeyPair keyPair = cameraInstance3.surface;
                                Camera camera = cameraManager2.camera;
                                SurfaceHolder surfaceHolder = (SurfaceHolder) keyPair.privateKey;
                                if (surfaceHolder != null) {
                                    camera.setPreviewDisplay(surfaceHolder);
                                } else {
                                    camera.setPreviewTexture((SurfaceTexture) keyPair.publicKey);
                                }
                                cameraManager2.startPreview();
                                return;
                            } catch (Exception e3) {
                                Handler handler4 = cameraInstance3.readyHandler;
                                if (handler4 != null) {
                                    handler4.obtainMessage(R.id.zxing_camera_error, e3).sendToTarget();
                                }
                                Log.e("CameraInstance", "Failed to start preview", e3);
                                return;
                            }
                        default:
                            try {
                                Log.d("CameraInstance", "Closing camera");
                                CameraManager cameraManager3 = obj.cameraManager;
                                AutoFocusManager autoFocusManager = cameraManager3.autoFocusManager;
                                if (autoFocusManager != null) {
                                    autoFocusManager.stop();
                                    cameraManager3.autoFocusManager = null;
                                }
                                if (cameraManager3.ambientLightManager != null) {
                                    cameraManager3.ambientLightManager = null;
                                }
                                Camera camera2 = cameraManager3.camera;
                                if (camera2 != null && cameraManager3.previewing) {
                                    camera2.stopPreview();
                                    cameraManager3.cameraPreviewCallback.callback = null;
                                    cameraManager3.previewing = false;
                                }
                                CameraManager cameraManager4 = obj.cameraManager;
                                Camera camera3 = cameraManager4.camera;
                                if (camera3 != null) {
                                    camera3.release();
                                    cameraManager4.camera = null;
                                }
                            } catch (Exception e4) {
                                Log.e("CameraInstance", "Failed to close camera", e4);
                            }
                            CameraInstance cameraInstance4 = obj;
                            cameraInstance4.cameraClosed = true;
                            cameraInstance4.readyHandler.sendEmptyMessage(R.id.zxing_camera_closed);
                            DetectionResult detectionResult = obj.cameraThread;
                            synchronized (detectionResult.boundingBox) {
                                int i32 = detectionResult.barcodeColumnCount - 1;
                                detectionResult.barcodeColumnCount = i32;
                                if (i32 == 0) {
                                    synchronized (detectionResult.boundingBox) {
                                        ((HandlerThread) detectionResult.detectionResultColumns).quit();
                                        detectionResult.detectionResultColumns = null;
                                        detectionResult.barcodeMetadata = null;
                                    }
                                }
                            }
                            return;
                    }
                }
            };
            FragmentKt.validateMainThread();
            if (DetectionResult.instance == null) {
                DetectionResult.instance = new DetectionResult();
            }
            DetectionResult detectionResult = DetectionResult.instance;
            obj.cameraThread = detectionResult;
            CameraManager cameraManager = new CameraManager(context);
            obj.cameraManager = cameraManager;
            cameraManager.settings = obj.cameraSettings;
            obj.mainHandler = new Handler();
            TaskContextImpl taskContextImpl = this.cameraSettings;
            if (!obj.open) {
                obj.cameraSettings = taskContextImpl;
                cameraManager.settings = taskContextImpl;
            }
            this.cameraInstance = obj;
            obj.readyHandler = this.stateHandler;
            FragmentKt.validateMainThread();
            obj.open = true;
            obj.cameraClosed = false;
            synchronized (detectionResult.boundingBox) {
                detectionResult.barcodeColumnCount++;
                detectionResult.enqueue(runnable);
            }
            this.openedOrientation = this.windowManager.getDefaultDisplay().getRotation();
        }
        if (this.currentSurfaceSize != null) {
            startPreviewIfReady();
        } else {
            SurfaceView surfaceView = this.surfaceView;
            if (surfaceView != null) {
                surfaceView.getHolder().addCallback(this.surfaceCallback);
            } else {
                TextureView textureView = this.textureView;
                if (textureView != null) {
                    if (textureView.isAvailable()) {
                        this.textureView.getSurfaceTexture();
                        this.currentSurfaceSize = new Size(this.textureView.getWidth(), this.textureView.getHeight());
                        startPreviewIfReady();
                    } else {
                        this.textureView.setSurfaceTextureListener(new CameraPreview$1(this));
                    }
                }
            }
        }
        requestLayout();
        final DetectionResult detectionResult2 = this.rotationListener;
        Context context2 = getContext();
        SafeFlow safeFlow = this.rotationCallback;
        RotationListener$1 rotationListener$1 = (RotationListener$1) detectionResult2.detectionResultColumns;
        if (rotationListener$1 != null) {
            rotationListener$1.disable();
        }
        detectionResult2.detectionResultColumns = null;
        detectionResult2.barcodeMetadata = null;
        detectionResult2.boundingBox = null;
        final Context applicationContext = context2.getApplicationContext();
        detectionResult2.boundingBox = safeFlow;
        detectionResult2.barcodeMetadata = (WindowManager) applicationContext.getSystemService("window");
        OrientationEventListener orientationEventListener = new OrientationEventListener(applicationContext) { // from class: com.journeyapps.barcodescanner.RotationListener$1
            @Override // android.view.OrientationEventListener
            public final void onOrientationChanged(int i5) {
                int rotation;
                DetectionResult detectionResult3 = DetectionResult.this;
                WindowManager windowManager = (WindowManager) detectionResult3.barcodeMetadata;
                SafeFlow safeFlow2 = (SafeFlow) detectionResult3.boundingBox;
                if (windowManager != null && safeFlow2 != null && (rotation = windowManager.getDefaultDisplay().getRotation()) != detectionResult3.barcodeColumnCount) {
                    detectionResult3.barcodeColumnCount = rotation;
                    ((BarcodeView) safeFlow2.block).stateHandler.postDelayed(new Fragment$$ExternalSyntheticLambda1(15, safeFlow2), 250L);
                }
            }
        };
        detectionResult2.detectionResultColumns = orientationEventListener;
        orientationEventListener.enable();
        detectionResult2.barcodeColumnCount = ((WindowManager) detectionResult2.barcodeMetadata).getDefaultDisplay().getRotation();
    }

    public final void startCameraPreview(KeyPair keyPair) {
        if (!this.previewActive && this.cameraInstance != null) {
            Log.i("BarcodeView", "Starting preview");
            CameraInstance cameraInstance = this.cameraInstance;
            cameraInstance.surface = keyPair;
            FragmentKt.validateMainThread();
            if (cameraInstance.open) {
                cameraInstance.cameraThread.enqueue(cameraInstance.previewStarter);
                this.previewActive = true;
                startDecoderThread();
                this.fireState.previewStarted();
                return;
            }
            throw new IllegalStateException("CameraInstance is not open");
        }
    }

    public final void startDecoderThread() {
        stopDecoderThread();
        if (this.decodeMode != 1 && this.previewActive) {
            DecoderThread decoderThread = new DecoderThread(this.cameraInstance, createDecoder(), this.resultHandler);
            this.decoderThread = decoderThread;
            decoderThread.cropRect = this.previewFramingRect;
            FragmentKt.validateMainThread();
            HandlerThread handlerThread = new HandlerThread("DecoderThread");
            decoderThread.thread = handlerThread;
            handlerThread.start();
            decoderThread.handler = new Handler(decoderThread.thread.getLooper(), decoderThread.callback);
            decoderThread.running = true;
            CameraInstance cameraInstance = decoderThread.cameraInstance;
            cameraInstance.mainHandler.post(new CameraInstance$$ExternalSyntheticLambda0(cameraInstance, decoderThread.previewCallback, 0));
        }
    }

    public final void startPreviewIfReady() {
        Rect rect;
        float f;
        Size size = this.currentSurfaceSize;
        if (size != null && this.previewSize != null && (rect = this.surfaceRect) != null) {
            if (this.surfaceView != null && size.equals(new Size(rect.width(), this.surfaceRect.height()))) {
                SurfaceHolder holder = this.surfaceView.getHolder();
                KeyPair keyPair = new KeyPair(27, false);
                if (holder != null) {
                    keyPair.privateKey = holder;
                    startCameraPreview(keyPair);
                    return;
                }
                throw new IllegalArgumentException("surfaceHolder may not be null");
            }
            TextureView textureView = this.textureView;
            if (textureView != null && textureView.getSurfaceTexture() != null) {
                if (this.previewSize != null) {
                    int width = this.textureView.getWidth();
                    int height = this.textureView.getHeight();
                    Size size2 = this.previewSize;
                    float f2 = height;
                    float f3 = width / f2;
                    float f4 = size2.width / size2.height;
                    float f5 = 1.0f;
                    if (f3 < f4) {
                        float f6 = f4 / f3;
                        f = 1.0f;
                        f5 = f6;
                    } else {
                        f = f3 / f4;
                    }
                    Matrix matrix = new Matrix();
                    matrix.setScale(f5, f);
                    float f7 = width;
                    matrix.postTranslate((f7 - (f5 * f7)) / 2.0f, (f2 - (f * f2)) / 2.0f);
                    this.textureView.setTransform(matrix);
                }
                SurfaceTexture surfaceTexture = this.textureView.getSurfaceTexture();
                KeyPair keyPair2 = new KeyPair(27, false);
                if (surfaceTexture != null) {
                    keyPair2.publicKey = surfaceTexture;
                    startCameraPreview(keyPair2);
                    return;
                }
                throw new IllegalArgumentException("surfaceTexture may not be null");
            }
        }
    }

    public final void stopDecoderThread() {
        DecoderThread decoderThread = this.decoderThread;
        if (decoderThread != null) {
            decoderThread.getClass();
            FragmentKt.validateMainThread();
            synchronized (decoderThread.LOCK) {
                decoderThread.running = false;
                decoderThread.handler.removeCallbacksAndMessages(null);
                decoderThread.thread.quit();
            }
            this.decoderThread = null;
        }
    }
}
