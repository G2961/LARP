package com.portal.wg.lite.model;

import android.graphics.drawable.Drawable;
import androidx.databinding.BaseObservable;
import com.portal.wg.lite.databinding.Keyed;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ApplicationData extends BaseObservable implements Keyed {
    public final Drawable icon;
    public boolean isSelected;
    public final String key;
    public final String name;
    public final String packageName;

    public ApplicationData(Drawable drawable, String str, String str2, boolean z) {
        this.icon = drawable;
        this.name = str;
        this.packageName = str2;
        this.key = str;
        this.isSelected = z;
    }

    @Override // com.portal.wg.lite.databinding.Keyed
    public final String getKey() {
        return this.key;
    }
}
