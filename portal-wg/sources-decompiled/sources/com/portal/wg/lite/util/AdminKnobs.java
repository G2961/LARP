package com.portal.wg.lite.util;

import android.content.RestrictionsManager;
import androidx.core.content.ContextCompat;
import com.portal.wg.lite.Application;
import kotlin.ResultKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class AdminKnobs {
    public static final RestrictionsManager restrictions;

    static {
        String str = Application.USER_AGENT;
        restrictions = (RestrictionsManager) ContextCompat.Api23Impl.getSystemService(ResultKt.get(), RestrictionsManager.class);
    }
}
