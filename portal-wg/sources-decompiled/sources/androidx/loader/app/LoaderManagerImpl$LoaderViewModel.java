package androidx.loader.app;

import androidx.collection.SparseArrayCompat;
import androidx.collection.internal.Lock;
import androidx.lifecycle.ViewModel;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class LoaderManagerImpl$LoaderViewModel extends ViewModel {
    public static final Lock FACTORY = new Lock(23);
    public final SparseArrayCompat mLoaders = new SparseArrayCompat();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        SparseArrayCompat sparseArrayCompat = this.mLoaders;
        int i = sparseArrayCompat.size;
        if (i <= 0) {
            Object[] objArr = sparseArrayCompat.values;
            for (int i2 = 0; i2 < i; i2++) {
                objArr[i2] = null;
            }
            sparseArrayCompat.size = 0;
            return;
        }
        sparseArrayCompat.values[0].getClass();
        throw new ClassCastException();
    }
}
