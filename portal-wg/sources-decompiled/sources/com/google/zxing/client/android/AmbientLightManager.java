package com.google.zxing.client.android;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Handler;
import com.journeyapps.barcodescanner.camera.CameraManager;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class AmbientLightManager implements SensorEventListener {
    public CameraManager cameraManager;
    public Handler handler;

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        Handler handler = this.handler;
        float f = sensorEvent.values[0];
        if (f <= 45.0f) {
            handler.post(new AmbientLightManager$$ExternalSyntheticLambda0(this, true, 0));
        } else if (f >= 450.0f) {
            handler.post(new AmbientLightManager$$ExternalSyntheticLambda0(this, false, 0));
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
