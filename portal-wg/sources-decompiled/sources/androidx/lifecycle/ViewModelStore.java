package androidx.lifecycle;

import java.io.Closeable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ViewModelStore {
    public final LinkedHashMap map = new LinkedHashMap();

    public final void clear() {
        for (ViewModel viewModel : this.map.values()) {
            viewModel.mCleared = true;
            HashMap hashMap = viewModel.mBagOfTags;
            if (hashMap != null) {
                synchronized (hashMap) {
                    try {
                        Iterator it = viewModel.mBagOfTags.values().iterator();
                        while (it.hasNext()) {
                            ViewModel.closeWithRuntimeException(it.next());
                        }
                    } finally {
                    }
                }
            }
            LinkedHashSet linkedHashSet = viewModel.mCloseables;
            if (linkedHashSet != null) {
                synchronized (linkedHashSet) {
                    try {
                        Iterator it2 = viewModel.mCloseables.iterator();
                        while (it2.hasNext()) {
                            ViewModel.closeWithRuntimeException((Closeable) it2.next());
                        }
                    } finally {
                    }
                }
                viewModel.mCloseables.clear();
            }
            viewModel.onCleared();
        }
        this.map.clear();
    }
}
