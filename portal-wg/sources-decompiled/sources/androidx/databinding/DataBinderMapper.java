package androidx.databinding;

import android.view.View;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class DataBinderMapper {
    public List collectDependencies() {
        return Collections.EMPTY_LIST;
    }

    public abstract ViewDataBinding getDataBinder(View view, int i);
}
