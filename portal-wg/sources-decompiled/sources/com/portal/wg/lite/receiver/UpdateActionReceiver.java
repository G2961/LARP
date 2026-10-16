package com.portal.wg.lite.receiver;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatDelegateImpl;
import com.portal.wg.lite.service.UpdateDownloadService;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class UpdateActionReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String stringExtra;
        String stringExtra2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String action = intent.getAction();
        if (action != null) {
            int hashCode = action.hashCode();
            if (hashCode != -768857804) {
                if (hashCode == -172044890 && action.equals("com.portal.wg.lite.action.UPDATE_INSTALL") && (stringExtra2 = intent.getStringExtra("download_url")) != null) {
                    NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                    if (notificationManager != null) {
                        notificationManager.cancel(9002);
                    }
                    int i = UpdateDownloadService.$r8$clinit;
                    AppCompatDelegateImpl.Api26Impl.start(context, stringExtra2);
                    return;
                }
                return;
            }
            if (action.equals("com.portal.wg.lite.action.UPDATE_SKIP") && (stringExtra = intent.getStringExtra("published_at")) != null) {
                context.getSharedPreferences("update_prefs", 0).edit().putString("skipped_published_at", stringExtra).apply();
                Object systemService = context.getSystemService("notification");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                ((NotificationManager) systemService).cancel(9002);
            }
        }
    }
}
