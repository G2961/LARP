package androidx.core.app;

import android.app.Notification;
import android.content.LocusId;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class NotificationCompatBuilder$Api29Impl {
    public static Notification.Builder setAllowSystemGeneratedContextualActions(Notification.Builder builder, boolean z) {
        return builder.setAllowSystemGeneratedContextualActions(z);
    }

    public static Notification.Builder setBubbleMetadata(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
        return builder.setBubbleMetadata(bubbleMetadata);
    }

    public static Notification.Action.Builder setContextual(Notification.Action.Builder builder, boolean z) {
        return builder.setContextual(z);
    }

    public static Notification.Builder setLocusId(Notification.Builder builder, Object obj) {
        return builder.setLocusId((LocusId) obj);
    }
}
