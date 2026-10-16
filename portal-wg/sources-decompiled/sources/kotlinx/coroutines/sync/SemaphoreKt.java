package kotlinx.coroutines.sync;

import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.internal.AtomicKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class SemaphoreKt {
    public static final int MAX_SPIN_CYCLES = AtomicKt.systemProp$default(100, 12, "kotlinx.coroutines.semaphore.maxSpinCycles");
    public static final SafeFlow PERMIT = new SafeFlow(12, "PERMIT");
    public static final SafeFlow TAKEN = new SafeFlow(12, "TAKEN");
    public static final SafeFlow BROKEN = new SafeFlow(12, "BROKEN");
    public static final SafeFlow CANCELLED = new SafeFlow(12, "CANCELLED");
    public static final int SEGMENT_SIZE = AtomicKt.systemProp$default(16, 12, "kotlinx.coroutines.semaphore.segmentSize");
}
