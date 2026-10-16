package androidx.biometric;

import android.content.pm.PackageManager;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class PackageUtils$Api23Impl {
    public static boolean hasSystemFeatureFingerprint(PackageManager packageManager) {
        return packageManager.hasSystemFeature("android.hardware.fingerprint");
    }
}
