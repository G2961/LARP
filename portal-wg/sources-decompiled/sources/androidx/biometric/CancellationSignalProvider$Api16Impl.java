package androidx.biometric;

import android.os.CancellationSignal;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class CancellationSignalProvider$Api16Impl {
    public static void cancel(CancellationSignal cancellationSignal) {
        cancellationSignal.cancel();
    }

    public static CancellationSignal create() {
        return new CancellationSignal();
    }
}
