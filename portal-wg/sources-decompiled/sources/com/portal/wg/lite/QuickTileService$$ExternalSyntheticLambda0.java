package com.portal.wg.lite;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.YuvImage;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AppLocalesStorageHelper$SerialExecutor;
import androidx.core.content.res.CamUtils;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.fragment.app.DefaultSpecialEffectsController;
import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.common.BitSource;
import com.journeyapps.barcodescanner.BarcodeResult;
import com.journeyapps.barcodescanner.CaptureActivity;
import com.journeyapps.barcodescanner.CaptureManager;
import com.journeyapps.barcodescanner.SourceData;
import com.portal.wg.lite.model.ObservableTunnel;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.flow.SafeFlow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class QuickTileService$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ QuickTileService$$ExternalSyntheticLambda0(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        String str = null;
        Object obj = this.f$1;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                QuickTileService quickTileService = (QuickTileService) obj2;
                boolean z = QuickTileService.isAdded;
                AwaitKt.launch$default(ResultKt.getApplicationScope(quickTileService), null, new QuickTileService$onClick$1$1((ObservableTunnel) obj, quickTileService, null), 3);
                return;
            case 1:
                AppLocalesStorageHelper$SerialExecutor appLocalesStorageHelper$SerialExecutor = (AppLocalesStorageHelper$SerialExecutor) obj2;
                Runnable runnable = (Runnable) obj;
                appLocalesStorageHelper$SerialExecutor.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    appLocalesStorageHelper$SerialExecutor.scheduleNext();
                }
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                ((CamUtils) obj2).onFontRetrieved((Typeface) obj);
                return;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                ArrayList arrayList = (ArrayList) obj2;
                SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) obj;
                if (arrayList.contains(specialEffectsController$FragmentStateManagerOperation)) {
                    arrayList.remove(specialEffectsController$FragmentStateManagerOperation);
                    View view = specialEffectsController$FragmentStateManagerOperation.fragment.mView;
                    int i2 = specialEffectsController$FragmentStateManagerOperation.finalState;
                    Intrinsics.checkNotNullExpressionValue(view, "view");
                    Fragment$$ExternalSyntheticOutline0._applyState(view, i2);
                    return;
                }
                return;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                BarcodeResult barcodeResult = (BarcodeResult) obj;
                Result result = barcodeResult.mResult;
                CaptureManager captureManager = (CaptureManager) ((SafeFlow) obj2).block;
                CaptureActivity captureActivity = captureManager.activity;
                int i3 = 0;
                if (captureManager.returnBarcodeImagePath) {
                    SourceData sourceData = barcodeResult.sourceData;
                    BitSource bitSource = sourceData.data;
                    int i4 = sourceData.rotation;
                    Rect rect = new Rect(0, 0, bitSource.byteOffset, bitSource.bitOffset);
                    YuvImage yuvImage = new YuvImage(bitSource.bytes, sourceData.imageFormat, bitSource.byteOffset, bitSource.bitOffset, null);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    yuvImage.compressToJpeg(rect, 90, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = 2;
                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
                    if (i4 != 0) {
                        Matrix matrix = new Matrix();
                        matrix.postRotate(i4);
                        decodeByteArray = Bitmap.createBitmap(decodeByteArray, 0, 0, decodeByteArray.getWidth(), decodeByteArray.getHeight(), matrix, false);
                    }
                    try {
                        File createTempFile = File.createTempFile("barcodeimage", ".jpg", captureActivity.getCacheDir());
                        FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
                        decodeByteArray.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        fileOutputStream.close();
                        str = createTempFile.getAbsolutePath();
                    } catch (IOException e) {
                        Log.w("CaptureManager", "Unable to create temporary file and store bitmap! " + e);
                    }
                }
                Intent intent = new Intent("com.google.zxing.client.android.SCAN");
                intent.addFlags(524288);
                intent.putExtra("SCAN_RESULT", result.text);
                intent.putExtra("SCAN_RESULT_FORMAT", result.format.toString());
                byte[] bArr = result.rawBytes;
                if (bArr != null && bArr.length > 0) {
                    intent.putExtra("SCAN_RESULT_BYTES", bArr);
                }
                Map map = result.resultMetadata;
                if (map != null) {
                    ResultMetadataType resultMetadataType = ResultMetadataType.UPC_EAN_EXTENSION;
                    if (map.containsKey(resultMetadataType)) {
                        intent.putExtra("SCAN_RESULT_UPC_EAN_EXTENSION", map.get(resultMetadataType).toString());
                    }
                    Number number = (Number) map.get(ResultMetadataType.ORIENTATION);
                    if (number != null) {
                        intent.putExtra("SCAN_RESULT_ORIENTATION", number.intValue());
                    }
                    String str2 = (String) map.get(ResultMetadataType.ERROR_CORRECTION_LEVEL);
                    if (str2 != null) {
                        intent.putExtra("SCAN_RESULT_ERROR_CORRECTION_LEVEL", str2);
                    }
                    Iterable iterable = (Iterable) map.get(ResultMetadataType.BYTE_SEGMENTS);
                    if (iterable != null) {
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            intent.putExtra("SCAN_RESULT_BYTE_SEGMENTS_" + i3, (byte[]) it.next());
                            i3++;
                        }
                    }
                }
                if (str != null) {
                    intent.putExtra("SCAN_RESULT_IMAGE_PATH", str);
                }
                captureActivity.setResult(-1, intent);
                captureManager.closeAndFinish();
                return;
            default:
                ((Context) obj2).startActivity((Intent) obj);
                return;
        }
    }

    public /* synthetic */ QuickTileService$$ExternalSyntheticLambda0(ArrayList arrayList, SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation, DefaultSpecialEffectsController defaultSpecialEffectsController) {
        this.$r8$classId = 3;
        this.f$0 = arrayList;
        this.f$1 = specialEffectsController$FragmentStateManagerOperation;
    }
}
