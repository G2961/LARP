package com.portal.wg.lite.widget;

import android.util.FloatProperty;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class SlashDrawable$Companion$mSlashLengthProp$1 extends FloatProperty {
    @Override // android.util.Property
    public final Float get(Object obj) {
        SlashDrawable obj2 = (SlashDrawable) obj;
        Intrinsics.checkNotNullParameter(obj2, "obj");
        return Float.valueOf(obj2.mCurrentSlashLength);
    }

    @Override // android.util.FloatProperty
    public final void setValue(Object obj, float f) {
        SlashDrawable obj2 = (SlashDrawable) obj;
        Intrinsics.checkNotNullParameter(obj2, "obj");
        obj2.mCurrentSlashLength = f;
    }
}
