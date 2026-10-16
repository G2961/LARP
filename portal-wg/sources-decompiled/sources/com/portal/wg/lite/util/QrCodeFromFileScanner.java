package com.portal.wg.lite.util;

import android.graphics.Bitmap;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.RGBLuminanceSource;
import com.google.zxing.Result;
import com.google.zxing.common.HybridBinarizer;
import com.google.zxing.qrcode.QRCodeReader;
import java.util.Collections;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class QrCodeFromFileScanner implements Flow {
    public final Object contentResolver;
    public final Object reader;

    public /* synthetic */ QrCodeFromFileScanner(Object obj, Object obj2) {
        this.contentResolver = obj;
        this.reader = obj2;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        Object collect = ((Flow) this.contentResolver).collect(new FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2(flowCollector, (SuspendLambda) this.reader), continuation);
        if (collect == CoroutineSingletons.COROUTINE_SUSPENDED) {
            return collect;
        }
        return Unit.INSTANCE;
    }

    public Result scanBitmapForResult(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        BinaryBitmap binaryBitmap = new BinaryBitmap(new HybridBinarizer(new RGBLuminanceSource(width, height, iArr)));
        QRCodeReader qRCodeReader = (QRCodeReader) this.reader;
        Map singletonMap = Collections.singletonMap(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(singletonMap, "singletonMap(...)");
        return qRCodeReader.decode(binaryBitmap, singletonMap);
    }

    public QrCodeFromFileScanner(CoordinatorLayout coordinatorLayout, RecyclerView recyclerView, FloatingActionButton floatingActionButton) {
        this.contentResolver = recyclerView;
        this.reader = floatingActionButton;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QrCodeFromFileScanner(Flow flow, Function2 function2) {
        this.contentResolver = flow;
        this.reader = (SuspendLambda) function2;
    }
}
