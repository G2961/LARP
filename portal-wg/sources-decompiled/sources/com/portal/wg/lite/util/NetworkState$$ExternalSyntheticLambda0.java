package com.portal.wg.lite.util;

import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import com.portal.wg.lite.activity.LogViewerActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class NetworkState$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return new Handler(Looper.getMainLooper());
            case 1:
                Pattern pattern = LogViewerActivity.THREADTIME_LINE;
                return new SimpleDateFormat("yyyy", Locale.US).format(new Date());
            default:
                return new NetworkRequest.Builder().addCapability(12).addTransportType(1).addTransportType(0).build();
        }
    }
}
