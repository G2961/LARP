package androidx.biometric;

import android.content.Context;
import android.hardware.biometrics.BiometricManager;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class BiometricManager$Api29Impl {
    public static int canAuthenticate(BiometricManager biometricManager) {
        return biometricManager.canAuthenticate();
    }

    public static BiometricManager create(Context context) {
        return (BiometricManager) context.getSystemService(BiometricManager.class);
    }
}
