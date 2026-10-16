package androidx.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class DataBindingUtil {
    public static final DataBinderMapperImpl sMapper = new DataBinderMapperImpl();

    public static ViewDataBinding inflate(int i, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return sMapper.getDataBinder(layoutInflater.inflate(i, viewGroup, false), i);
    }
}
