package androidx.fragment.app;

import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class FragmentManager$1 {
    public final /* synthetic */ int $r8$classId;
    public final CopyOnWriteArrayList cancellables;
    public FunctionReferenceImpl enabledChangedCallback;
    public boolean isEnabled;
    public final /* synthetic */ Object this$0;

    public FragmentManager$1(boolean z) {
        this.isEnabled = z;
        this.cancellables = new CopyOnWriteArrayList();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.internal.FunctionReferenceImpl, kotlin.jvm.functions.Function0] */
    public final void setEnabled(boolean z) {
        this.isEnabled = z;
        ?? r1 = this.enabledChangedCallback;
        if (r1 != 0) {
            r1.invoke();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FragmentManager$1(Function1 function1) {
        this(true);
        this.$r8$classId = 1;
        this.this$0 = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FragmentManager$1(FragmentManagerImpl fragmentManagerImpl) {
        this(false);
        this.$r8$classId = 0;
        this.this$0 = fragmentManagerImpl;
    }
}
