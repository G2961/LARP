package androidx.transition;

import android.view.ViewGroup;
import android.view.WindowId;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class WindowIdApi18 {
    public final WindowId mWindowId;

    public WindowIdApi18(ViewGroup viewGroup) {
        this.mWindowId = viewGroup.getWindowId();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof WindowIdApi18) && ((WindowIdApi18) obj).mWindowId.equals(this.mWindowId)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.mWindowId.hashCode();
    }
}
