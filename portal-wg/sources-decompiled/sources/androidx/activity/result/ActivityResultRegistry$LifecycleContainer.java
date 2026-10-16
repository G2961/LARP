package androidx.activity.result;

import androidx.lifecycle.LifecycleRegistry;
import java.util.ArrayList;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ActivityResultRegistry$LifecycleContainer {
    public final LifecycleRegistry mLifecycle;
    public final ArrayList mObservers = new ArrayList();

    public ActivityResultRegistry$LifecycleContainer(LifecycleRegistry lifecycleRegistry) {
        this.mLifecycle = lifecycleRegistry;
    }
}
