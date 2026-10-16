package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class CancelHandler implements NotCompleted, Function1 {
    public abstract void invoke(Throwable th);
}
