package androidx.core.app;

import android.app.Notification;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class NotificationCompatBuilder$Api16Impl {
    public static Notification build(Notification.Builder builder) {
        return builder.build();
    }

    public static Notification.Builder setPriority(Notification.Builder builder, int i) {
        return builder.setPriority(i);
    }

    public static Notification.Builder setSubText(Notification.Builder builder, CharSequence charSequence) {
        return builder.setSubText(charSequence);
    }

    public static Notification.Builder setUsesChronometer(Notification.Builder builder, boolean z) {
        return builder.setUsesChronometer(z);
    }
}
