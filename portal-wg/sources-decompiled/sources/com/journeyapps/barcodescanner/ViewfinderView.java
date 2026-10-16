package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.google.zxing.ResultPoint;
import com.google.zxing.client.android.R$styleable;
import com.portal.wg.lite.R;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class ViewfinderView extends View {
    public static final int[] SCANNER_ALPHA = {0, 64, 128, 192, 255, 192, 128, 64};
    public BarcodeView cameraPreview;
    public Rect framingRect;
    public final int laserColor;
    public final boolean laserVisibility;
    public ArrayList lastPossibleResultPoints;
    public final int maskColor;
    public final Paint paint;
    public ArrayList possibleResultPoints;
    public Size previewSize;
    public final int resultPointColor;
    public int scannerAlpha;

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.paint = new Paint(1);
        Resources resources = getResources();
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.zxing_finder);
        this.maskColor = obtainStyledAttributes.getColor(4, resources.getColor(R.color.zxing_viewfinder_mask));
        obtainStyledAttributes.getColor(1, resources.getColor(R.color.zxing_result_view));
        this.laserColor = obtainStyledAttributes.getColor(2, resources.getColor(R.color.zxing_viewfinder_laser));
        this.resultPointColor = obtainStyledAttributes.getColor(0, resources.getColor(R.color.zxing_possible_result_points));
        this.laserVisibility = obtainStyledAttributes.getBoolean(3, true);
        obtainStyledAttributes.recycle();
        this.scannerAlpha = 0;
        this.possibleResultPoints = new ArrayList(20);
        this.lastPossibleResultPoints = new ArrayList(20);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Size size;
        BarcodeView barcodeView = this.cameraPreview;
        if (barcodeView != null) {
            Rect rect = barcodeView.framingRect;
            Size size2 = barcodeView.previewSize;
            if (rect != null && size2 != null) {
                this.framingRect = rect;
                this.previewSize = size2;
            }
        }
        Rect rect2 = this.framingRect;
        if (rect2 != null && (size = this.previewSize) != null) {
            int width = getWidth();
            int height = getHeight();
            int i = this.maskColor;
            Paint paint = this.paint;
            paint.setColor(i);
            float f = width;
            canvas.drawRect(0.0f, 0.0f, f, rect2.top, paint);
            canvas.drawRect(0.0f, rect2.top, rect2.left, rect2.bottom + 1, paint);
            canvas.drawRect(rect2.right + 1, rect2.top, f, rect2.bottom + 1, paint);
            canvas.drawRect(0.0f, rect2.bottom + 1, f, height, paint);
            if (this.laserVisibility) {
                paint.setColor(this.laserColor);
                paint.setAlpha(SCANNER_ALPHA[this.scannerAlpha]);
                this.scannerAlpha = (this.scannerAlpha + 1) % 8;
                int height2 = (rect2.height() / 2) + rect2.top;
                canvas.drawRect(rect2.left + 2, height2 - 1, rect2.right - 1, height2 + 2, paint);
            }
            float width2 = getWidth() / size.width;
            float height3 = getHeight() / size.height;
            boolean isEmpty = this.lastPossibleResultPoints.isEmpty();
            int i2 = this.resultPointColor;
            if (!isEmpty) {
                paint.setAlpha(80);
                paint.setColor(i2);
                Iterator it = this.lastPossibleResultPoints.iterator();
                while (it.hasNext()) {
                    ResultPoint resultPoint = (ResultPoint) it.next();
                    canvas.drawCircle((int) (resultPoint.x * width2), (int) (resultPoint.y * height3), 3.0f, paint);
                }
                this.lastPossibleResultPoints.clear();
            }
            if (!this.possibleResultPoints.isEmpty()) {
                paint.setAlpha(160);
                paint.setColor(i2);
                Iterator it2 = this.possibleResultPoints.iterator();
                while (it2.hasNext()) {
                    ResultPoint resultPoint2 = (ResultPoint) it2.next();
                    canvas.drawCircle((int) (resultPoint2.x * width2), (int) (resultPoint2.y * height3), 6.0f, paint);
                }
                ArrayList arrayList = this.possibleResultPoints;
                ArrayList arrayList2 = this.lastPossibleResultPoints;
                this.possibleResultPoints = arrayList2;
                this.lastPossibleResultPoints = arrayList;
                arrayList2.clear();
            }
            postInvalidateDelayed(80L, rect2.left - 6, rect2.top - 6, rect2.right + 6, rect2.bottom + 6);
        }
    }
}
