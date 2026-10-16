package androidx.core.view.animation;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class PathInterpolatorCompat$Api21Impl {
    public static Interpolator createPathInterpolator(Path path) {
        return new PathInterpolator(path);
    }

    public static Interpolator createPathInterpolator(float f, float f2) {
        return new PathInterpolator(f, f2);
    }

    public static Interpolator createPathInterpolator(float f, float f2, float f3, float f4) {
        return new PathInterpolator(f, f2, f3, f4);
    }
}
