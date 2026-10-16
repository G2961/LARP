package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class CoroutineContextKt$foldCopies$1 extends Lambda implements Function2 {
    public static final CoroutineContextKt$foldCopies$1 INSTANCE;
    public static final CoroutineContextKt$foldCopies$1 INSTANCE$1;
    public final /* synthetic */ int $r8$classId;

    static {
        int i = 2;
        INSTANCE = new CoroutineContextKt$foldCopies$1(i, 0);
        INSTANCE$1 = new CoroutineContextKt$foldCopies$1(i, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CoroutineContextKt$foldCopies$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return ((CoroutineContext) obj).plus((CoroutineContext.Element) obj2);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            default:
                return ((CoroutineContext) obj).plus((CoroutineContext.Element) obj2);
        }
    }
}
