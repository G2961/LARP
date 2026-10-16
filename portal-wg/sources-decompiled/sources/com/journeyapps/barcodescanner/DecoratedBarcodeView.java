package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentKt;
import com.google.zxing.client.android.AmbientLightManager$$ExternalSyntheticLambda0;
import com.google.zxing.client.android.R$styleable;
import com.journeyapps.barcodescanner.camera.CameraInstance;
import com.portal.wg.lite.R;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class DecoratedBarcodeView extends FrameLayout {
    public final BarcodeView barcodeView;
    public final TextView statusView;
    public final ViewfinderView viewFinder;

    public DecoratedBarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.zxing_view);
        int resourceId = obtainStyledAttributes.getResourceId(0, R.layout.zxing_barcode_scanner);
        obtainStyledAttributes.recycle();
        View.inflate(getContext(), resourceId, this);
        BarcodeView barcodeView = (BarcodeView) findViewById(R.id.zxing_barcode_surface);
        this.barcodeView = barcodeView;
        if (barcodeView != null) {
            barcodeView.initializeAttributes(attributeSet);
            ViewfinderView viewfinderView = (ViewfinderView) findViewById(R.id.zxing_viewfinder_view);
            this.viewFinder = viewfinderView;
            if (viewfinderView != null) {
                BarcodeView barcodeView2 = this.barcodeView;
                viewfinderView.cameraPreview = barcodeView2;
                barcodeView2.stateListeners.add(new CameraPreview$5(2, viewfinderView));
                this.statusView = (TextView) findViewById(R.id.zxing_status_view);
                return;
            }
            throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.ViewfinderView on provided layout with the id \"zxing_viewfinder_view\".");
        }
        throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.BarcodeView on provided layout with the id \"zxing_barcode_surface\".");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 24) {
            if (i != 25) {
                if (i != 27 && i != 80) {
                    return super.onKeyDown(i, keyEvent);
                }
            } else {
                BarcodeView barcodeView = this.barcodeView;
                barcodeView.torchOn = false;
                CameraInstance cameraInstance = barcodeView.cameraInstance;
                if (cameraInstance != null) {
                    FragmentKt.validateMainThread();
                    if (cameraInstance.open) {
                        cameraInstance.cameraThread.enqueue(new AmbientLightManager$$ExternalSyntheticLambda0(cameraInstance, false, 2));
                        return true;
                    }
                }
            }
        } else {
            BarcodeView barcodeView2 = this.barcodeView;
            barcodeView2.torchOn = true;
            CameraInstance cameraInstance2 = barcodeView2.cameraInstance;
            if (cameraInstance2 != null) {
                FragmentKt.validateMainThread();
                if (cameraInstance2.open) {
                    cameraInstance2.cameraThread.enqueue(new AmbientLightManager$$ExternalSyntheticLambda0(cameraInstance2, true, 2));
                }
            }
        }
        return true;
    }
}
