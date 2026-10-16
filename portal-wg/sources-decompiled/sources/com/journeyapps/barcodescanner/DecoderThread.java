package com.journeyapps.barcodescanner;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import androidx.emoji2.text.MetadataRepo;
import androidx.fragment.app.FragmentKt;
import com.google.android.material.snackbar.SnackbarManager$SnackbarRecord;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.RGBLuminanceSource;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitSource;
import com.journeyapps.barcodescanner.camera.AutoFocusManager;
import com.journeyapps.barcodescanner.camera.CameraInstance;
import com.journeyapps.barcodescanner.camera.CameraInstance$$ExternalSyntheticLambda0;
import com.portal.wg.lite.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlinx.coroutines.flow.SafeFlow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class DecoderThread {
    public final CameraInstance cameraInstance;
    public Rect cropRect;
    public Decoder decoder;
    public Handler handler;
    public final Handler resultHandler;
    public HandlerThread thread;
    public boolean running = false;
    public final Object LOCK = new Object();
    public final AnonymousClass1 callback = new AnonymousClass1(0, this);
    public final SafeFlow previewCallback = new SafeFlow(7, this);

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.journeyapps.barcodescanner.DecoderThread$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements Handler.Callback {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i, Object obj) {
            this.$r8$classId = i;
            this.this$0 = obj;
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x014f  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0198  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x018a  */
        /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object, com.journeyapps.barcodescanner.BarcodeResult] */
        @Override // android.os.Handler.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean handleMessage(Message message) {
            RGBLuminanceSource rGBLuminanceSource;
            Result result;
            Result result2;
            switch (this.$r8$classId) {
                case 0:
                    DecoderThread decoderThread = (DecoderThread) this.this$0;
                    SafeFlow safeFlow = decoderThread.previewCallback;
                    CameraInstance cameraInstance = decoderThread.cameraInstance;
                    int i = message.what;
                    if (i == R.id.zxing_decode) {
                        SourceData sourceData = (SourceData) message.obj;
                        Handler handler = decoderThread.resultHandler;
                        long currentTimeMillis = System.currentTimeMillis();
                        Rect rect = decoderThread.cropRect;
                        sourceData.cropRect = rect;
                        BitSource bitSource = sourceData.data;
                        int i2 = bitSource.byteOffset;
                        if (rect == null) {
                            rGBLuminanceSource = null;
                        } else {
                            int i3 = sourceData.rotation;
                            byte[] bArr = bitSource.bytes;
                            int i4 = bitSource.bitOffset;
                            if (i3 != 90) {
                                if (i3 != 180) {
                                    if (i3 == 270) {
                                        int i5 = i2 * i4;
                                        byte[] bArr2 = new byte[i5];
                                        int i6 = i5 - 1;
                                        for (int i7 = 0; i7 < i2; i7++) {
                                            for (int i8 = i4 - 1; i8 >= 0; i8--) {
                                                bArr2[i6] = bArr[(i8 * i2) + i7];
                                                i6--;
                                            }
                                        }
                                        bitSource = new BitSource(bArr2, i4, i2);
                                    }
                                } else {
                                    int i9 = i2 * i4;
                                    byte[] bArr3 = new byte[i9];
                                    int i10 = i9 - 1;
                                    for (int i11 = 0; i11 < i9; i11++) {
                                        bArr3[i10] = bArr[i11];
                                        i10--;
                                    }
                                    bitSource = new BitSource(bArr3, i2, i4);
                                }
                            } else {
                                byte[] bArr4 = new byte[i2 * i4];
                                int i12 = 0;
                                for (int i13 = 0; i13 < i2; i13++) {
                                    for (int i14 = i4 - 1; i14 >= 0; i14--) {
                                        bArr4[i12] = bArr[(i14 * i2) + i13];
                                        i12++;
                                    }
                                }
                                bitSource = new BitSource(bArr4, i4, i2);
                            }
                            Rect rect2 = sourceData.cropRect;
                            byte[] bArr5 = bitSource.bytes;
                            int i15 = bitSource.byteOffset;
                            int width = rect2.width();
                            int height = rect2.height();
                            byte[] bArr6 = new byte[width * height];
                            int i16 = (rect2.top * i15) + rect2.left;
                            for (int i17 = 0; i17 < height; i17++) {
                                System.arraycopy(bArr5, i16, bArr6, i17 * width, width);
                                i16 += i15;
                            }
                            rGBLuminanceSource = new RGBLuminanceSource(bArr6, width, height, width, height);
                        }
                        if (rGBLuminanceSource != null) {
                            Decoder decoder = decoderThread.decoder;
                            BinaryBitmap bitmap = decoder.toBitmap(rGBLuminanceSource);
                            MultiFormatReader multiFormatReader = decoder.reader;
                            decoder.possibleResultPoints.clear();
                            try {
                                if (multiFormatReader != null) {
                                    try {
                                        if (multiFormatReader.readers == null) {
                                            multiFormatReader.setHints(null);
                                        }
                                        result2 = multiFormatReader.decodeInternal(bitmap);
                                    } catch (Exception unused) {
                                        result = null;
                                        multiFormatReader.reset();
                                        result2 = result;
                                        if (result2 == null) {
                                        }
                                        if (handler != null) {
                                        }
                                        cameraInstance.mainHandler.post(new CameraInstance$$ExternalSyntheticLambda0(cameraInstance, safeFlow, 0));
                                        return true;
                                    }
                                } else {
                                    result = null;
                                    try {
                                        multiFormatReader.setHints(null);
                                        result2 = multiFormatReader.decodeInternal(bitmap);
                                    } catch (Exception unused2) {
                                        multiFormatReader.reset();
                                        result2 = result;
                                        if (result2 == null) {
                                        }
                                        if (handler != null) {
                                        }
                                        cameraInstance.mainHandler.post(new CameraInstance$$ExternalSyntheticLambda0(cameraInstance, safeFlow, 0));
                                        return true;
                                    }
                                }
                                multiFormatReader.reset();
                                if (result2 == null) {
                                    Log.d("DecoderThread", "Found barcode in " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
                                    if (handler != null) {
                                        ?? obj = new Object();
                                        obj.mResult = result2;
                                        obj.sourceData = sourceData;
                                        Message obtain = Message.obtain(handler, R.id.zxing_decode_succeeded, obj);
                                        obtain.setData(new Bundle());
                                        obtain.sendToTarget();
                                    }
                                } else if (handler != null) {
                                    Message.obtain(handler, R.id.zxing_decode_failed).sendToTarget();
                                }
                                if (handler != null) {
                                    Decoder decoder2 = decoderThread.decoder;
                                    decoder2.getClass();
                                    ArrayList arrayList = new ArrayList(decoder2.possibleResultPoints);
                                    ArrayList arrayList2 = new ArrayList(arrayList.size());
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        ResultPoint resultPoint = (ResultPoint) it.next();
                                        float f = 1;
                                        float f2 = resultPoint.x * f;
                                        Rect rect3 = sourceData.cropRect;
                                        float f3 = f2 + rect3.left;
                                        float f4 = (resultPoint.y * f) + rect3.top;
                                        if (sourceData.previewMirrored) {
                                            f3 = i2 - f3;
                                        }
                                        arrayList2.add(new ResultPoint(f3, f4));
                                    }
                                    Message.obtain(handler, R.id.zxing_possible_result_points, arrayList2).sendToTarget();
                                }
                                cameraInstance.mainHandler.post(new CameraInstance$$ExternalSyntheticLambda0(cameraInstance, safeFlow, 0));
                                return true;
                            } catch (Throwable th) {
                                multiFormatReader.reset();
                                throw th;
                            }
                        }
                        result = null;
                        result2 = result;
                        if (result2 == null) {
                        }
                        if (handler != null) {
                        }
                        cameraInstance.mainHandler.post(new CameraInstance$$ExternalSyntheticLambda0(cameraInstance, safeFlow, 0));
                        return true;
                    }
                    if (i != R.id.zxing_preview_failed) {
                        return true;
                    }
                    cameraInstance.mainHandler.post(new CameraInstance$$ExternalSyntheticLambda0(cameraInstance, safeFlow, 0));
                    return true;
                case 1:
                    if (message.what != 0) {
                        return false;
                    }
                    MetadataRepo metadataRepo = (MetadataRepo) this.this$0;
                    SnackbarManager$SnackbarRecord snackbarManager$SnackbarRecord = (SnackbarManager$SnackbarRecord) message.obj;
                    synchronized (metadataRepo.mMetadataList) {
                        if (((SnackbarManager$SnackbarRecord) metadataRepo.mRootNode) == snackbarManager$SnackbarRecord || ((SnackbarManager$SnackbarRecord) metadataRepo.mTypeface) == snackbarManager$SnackbarRecord) {
                            metadataRepo.cancelSnackbarLocked(snackbarManager$SnackbarRecord, 2);
                        }
                    }
                    return true;
                default:
                    int i18 = message.what;
                    AutoFocusManager autoFocusManager = (AutoFocusManager) this.this$0;
                    autoFocusManager.getClass();
                    if (i18 == 1) {
                        autoFocusManager.focus();
                        return true;
                    }
                    return false;
            }
        }
    }

    public DecoderThread(CameraInstance cameraInstance, Decoder decoder, Handler handler) {
        FragmentKt.validateMainThread();
        this.cameraInstance = cameraInstance;
        this.decoder = decoder;
        this.resultHandler = handler;
    }
}
