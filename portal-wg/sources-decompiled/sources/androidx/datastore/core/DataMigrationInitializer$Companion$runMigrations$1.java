package androidx.datastore.core;

import androidx.fragment.app.FragmentKt;
import java.io.Serializable;
import java.util.Iterator;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class DataMigrationInitializer$Companion$runMigrations$1 extends ContinuationImpl {
    public Serializable L$0;
    public Iterator L$1;
    public int label;
    public /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return FragmentKt.access$runMigrations(null, null, this);
    }
}
