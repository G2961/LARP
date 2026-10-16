package com.portal.wg.lite.util;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class BiometricAuthenticator$$ExternalSyntheticLambda0 implements Executor {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.$r8$classId) {
            case 0:
                new Handler(Looper.getMainLooper()).post(runnable);
                return;
            default:
                runnable.run();
                return;
        }
    }
}
