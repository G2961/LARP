package androidx.appcompat.view;

import android.view.Menu;
import android.view.Window;
import java.util.List;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class WindowCallbackWrapper$Api24Impl {
    public static void onProvideKeyboardShortcuts(Window.Callback callback, List list, Menu menu, int i) {
        callback.onProvideKeyboardShortcuts(list, menu, i);
    }
}
