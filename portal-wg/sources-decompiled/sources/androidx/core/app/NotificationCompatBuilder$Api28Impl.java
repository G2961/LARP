package androidx.core.app;

import android.app.Notification;
import android.app.Person;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class NotificationCompatBuilder$Api28Impl {
    public static Notification.Builder addPerson(Notification.Builder builder, Person person) {
        return builder.addPerson(person);
    }

    public static Notification.Action.Builder setSemanticAction(Notification.Action.Builder builder, int i) {
        return builder.setSemanticAction(i);
    }
}
