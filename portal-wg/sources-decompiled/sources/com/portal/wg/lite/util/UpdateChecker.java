package com.portal.wg.lite.util;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat$Builder;
import com.portal.wg.lite.R;
import com.portal.wg.lite.receiver.UpdateActionReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class UpdateChecker {

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class ReleaseInfo {
        public final String downloadUrl;
        public final String publishedAt;
        public final String versionName;

        public ReleaseInfo(String str, String str2, String str3) {
            this.publishedAt = str;
            this.downloadUrl = str2;
            this.versionName = str3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ReleaseInfo)) {
                return false;
            }
            ReleaseInfo releaseInfo = (ReleaseInfo) obj;
            if (Intrinsics.areEqual(this.publishedAt, releaseInfo.publishedAt) && Intrinsics.areEqual(this.downloadUrl, releaseInfo.downloadUrl) && Intrinsics.areEqual(this.versionName, releaseInfo.versionName)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.versionName.hashCode() + ((this.downloadUrl.hashCode() + (this.publishedAt.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "ReleaseInfo(publishedAt=" + this.publishedAt + ", downloadUrl=" + this.downloadUrl + ", versionName=" + this.versionName + ")";
        }
    }

    public static final int access$compareVersions(String str, String str2) {
        Object obj;
        Object obj2;
        int i;
        int i2;
        List split$default = StringsKt__StringsKt.split$default(str, new String[]{"."});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(split$default));
        Iterator it = split$default.iterator();
        while (it.hasNext()) {
            Integer intOrNull = StringsKt__StringsKt.toIntOrNull((String) it.next());
            if (intOrNull != null) {
                i2 = intOrNull.intValue();
            } else {
                i2 = 0;
            }
            arrayList.add(Integer.valueOf(i2));
        }
        List split$default2 = StringsKt__StringsKt.split$default(str2, new String[]{"."});
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(split$default2));
        Iterator it2 = split$default2.iterator();
        while (it2.hasNext()) {
            Integer intOrNull2 = StringsKt__StringsKt.toIntOrNull((String) it2.next());
            if (intOrNull2 != null) {
                i = intOrNull2.intValue();
            } else {
                i = 0;
            }
            arrayList2.add(Integer.valueOf(i));
        }
        int max = Math.max(arrayList.size(), arrayList2.size());
        for (int i3 = 0; i3 < max; i3++) {
            if (i3 >= 0 && i3 < arrayList.size()) {
                obj = arrayList.get(i3);
            } else {
                obj = 0;
            }
            int intValue = ((Number) obj).intValue();
            if (i3 >= 0 && i3 < arrayList2.size()) {
                obj2 = arrayList2.get(i3);
            } else {
                obj2 = 0;
            }
            int intValue2 = intValue - ((Number) obj2).intValue();
            if (intValue2 != 0) {
                return intValue2;
            }
        }
        return 0;
    }

    public static void showUpdateNotification(Context context, ReleaseInfo releaseInfo) {
        NotificationChannel notificationChannel = new NotificationChannel("portal_wg_updates", context.getString(R.string.update_channel_name), 4);
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
        Intent intent = new Intent(context, (Class<?>) UpdateActionReceiver.class);
        intent.setAction("com.portal.wg.lite.action.UPDATE_INSTALL");
        intent.putExtra("download_url", releaseInfo.downloadUrl);
        String str = releaseInfo.publishedAt;
        intent.putExtra("published_at", str);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 20, intent, 201326592);
        Intent intent2 = new Intent(context, (Class<?>) UpdateActionReceiver.class);
        intent2.setAction("com.portal.wg.lite.action.UPDATE_SKIP");
        intent2.putExtra("published_at", str);
        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 21, intent2, 201326592);
        NotificationCompat$Builder notificationCompat$Builder = new NotificationCompat$Builder(context, "portal_wg_updates");
        notificationCompat$Builder.mNotification.icon = R.drawable.ic_notification;
        notificationCompat$Builder.mContentTitle = NotificationCompat$Builder.limitCharSequenceLength(context.getString(R.string.update_available_title));
        notificationCompat$Builder.mContentText = NotificationCompat$Builder.limitCharSequenceLength(context.getString(R.string.update_available_text, releaseInfo.versionName));
        notificationCompat$Builder.addAction(context.getString(R.string.update_install_now), broadcast);
        notificationCompat$Builder.addAction(context.getString(R.string.update_skip), broadcast2);
        notificationCompat$Builder.mPriority = 1;
        notificationCompat$Builder.setFlag(16, false);
        notificationCompat$Builder.setFlag(2, false);
        Notification build = notificationCompat$Builder.build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        Object systemService2 = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService2).notify(9002, build);
    }
}
