package kotlinx.coroutines;

import kotlinx.coroutines.internal.Segment;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public interface Waiter {
    void invokeOnCancellation(Segment segment, int i);
}
