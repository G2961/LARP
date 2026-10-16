package androidx.core.view;

import android.view.View;
import android.view.Window;
import androidx.collection.internal.Lock;
import androidx.core.os.BundleKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class WindowInsetsControllerCompat$Impl23 extends BundleKt {
    public final Window mWindow;

    public WindowInsetsControllerCompat$Impl23(Window window, Lock lock) {
        this.mWindow = window;
    }

    @Override // androidx.core.os.BundleKt
    public final boolean isAppearanceLightStatusBars() {
        if ((this.mWindow.getDecorView().getSystemUiVisibility() & 8192) != 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.core.os.BundleKt
    public final void setAppearanceLightStatusBars(boolean z) {
        if (z) {
            Window window = this.mWindow;
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(8192 | decorView.getSystemUiVisibility());
            return;
        }
        unsetSystemUiFlag(8192);
    }

    public final void unsetSystemUiFlag(int i) {
        View decorView = this.mWindow.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }
}
