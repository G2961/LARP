package androidx.datastore.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.sync.SemaphoreImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class SingleProcessDataStore$actor$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SingleProcessDataStore$actor$1(int i, Object obj) {
        super(1);
        this.$r8$classId = i;
        this.this$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Throwable th = (Throwable) obj;
                if (th != null) {
                    ((SingleProcessDataStore) this.this$0).downstreamFlow.setValue(new Final(th));
                }
                Object obj2 = SingleProcessDataStore.activeFilesLock;
                SingleProcessDataStore singleProcessDataStore = (SingleProcessDataStore) this.this$0;
                synchronized (obj2) {
                    SingleProcessDataStore.activeFiles.remove(singleProcessDataStore.getFile().getAbsolutePath());
                }
                return Unit.INSTANCE;
            default:
                ((SemaphoreImpl) this.this$0).release();
                return Unit.INSTANCE;
        }
    }
}
