package kotlinx.coroutines.channels;

import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.internal.AtomicKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class BufferedChannelKt {
    public static final ChannelSegment NULL_SEGMENT = new ChannelSegment(-1, null, null, 0);
    public static final int SEGMENT_SIZE = AtomicKt.systemProp$default(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");
    public static final int EXPAND_BUFFER_COMPLETION_WAIT_ITERATIONS = AtomicKt.systemProp$default(10000, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");
    public static final SafeFlow BUFFERED = new SafeFlow(12, "BUFFERED");
    public static final SafeFlow IN_BUFFER = new SafeFlow(12, "SHOULD_BUFFER");
    public static final SafeFlow RESUMING_BY_RCV = new SafeFlow(12, "S_RESUMING_BY_RCV");
    public static final SafeFlow RESUMING_BY_EB = new SafeFlow(12, "RESUMING_BY_EB");
    public static final SafeFlow POISONED = new SafeFlow(12, "POISONED");
    public static final SafeFlow DONE_RCV = new SafeFlow(12, "DONE_RCV");
    public static final SafeFlow INTERRUPTED_SEND = new SafeFlow(12, "INTERRUPTED_SEND");
    public static final SafeFlow INTERRUPTED_RCV = new SafeFlow(12, "INTERRUPTED_RCV");
    public static final SafeFlow CHANNEL_CLOSED = new SafeFlow(12, "CHANNEL_CLOSED");
    public static final SafeFlow SUSPEND = new SafeFlow(12, "SUSPEND");
    public static final SafeFlow SUSPEND_NO_WAITER = new SafeFlow(12, "SUSPEND_NO_WAITER");
    public static final SafeFlow FAILED = new SafeFlow(12, "FAILED");
    public static final SafeFlow CLOSE_HANDLER_CLOSED = new SafeFlow(12, "CLOSE_HANDLER_CLOSED");
    public static final SafeFlow CLOSE_HANDLER_INVOKED = new SafeFlow(12, "CLOSE_HANDLER_INVOKED");
    public static final SafeFlow NO_CLOSE_CAUSE = new SafeFlow(12, "NO_CLOSE_CAUSE");
}
