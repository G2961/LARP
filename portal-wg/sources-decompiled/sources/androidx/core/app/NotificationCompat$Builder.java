package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.collection.ArraySet;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class NotificationCompat$Builder {
    public final boolean mAllowSystemGeneratedContextualActions;
    public String mCategory;
    public final String mChannelId;
    public PendingIntent mContentIntent;
    public CharSequence mContentText;
    public CharSequence mContentTitle;
    public final Context mContext;
    public Bundle mExtras;
    public final Notification mNotification;
    public final ArrayList mPeople;
    public int mPriority;
    public int mProgress;
    public boolean mProgressIndeterminate;
    public int mProgressMax;
    public final ArrayList mActions = new ArrayList();
    public final ArrayList mPersonList = new ArrayList();
    public final ArrayList mInvisibleActions = new ArrayList();
    public final boolean mShowWhen = true;
    public int mVisibility = 0;

    public NotificationCompat$Builder(Context context, String str) {
        Notification notification = new Notification();
        this.mNotification = notification;
        this.mContext = context;
        this.mChannelId = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.mPriority = 0;
        this.mPeople = new ArrayList();
        this.mAllowSystemGeneratedContextualActions = true;
    }

    public static CharSequence limitCharSequenceLength(CharSequence charSequence) {
        if (charSequence == null) {
            return charSequence;
        }
        if (charSequence.length() > 5120) {
            return charSequence.subSequence(0, 5120);
        }
        return charSequence;
    }

    public final void addAction(String str, PendingIntent pendingIntent) {
        this.mActions.add(new NotificationCompat$Action(str, pendingIntent));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Notification build() {
        Notification.Builder builder;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        int i;
        Bundle bundle;
        ArrayList arrayList;
        Icon icon;
        Bundle bundle2;
        new ArrayList();
        Bundle bundle3 = new Bundle();
        int i2 = Build.VERSION.SDK_INT;
        Context context = this.mContext;
        String str2 = this.mChannelId;
        if (i2 >= 26) {
            builder = NotificationCompatBuilder$Api26Impl.createBuilder(context, str2);
        } else {
            builder = new Notification.Builder(context);
        }
        Notification notification = this.mNotification;
        Context context2 = null;
        Notification.Builder lights = builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS);
        boolean z4 = true;
        if ((notification.flags & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        Notification.Builder ongoing = lights.setOngoing(z);
        if ((notification.flags & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Notification.Builder onlyAlertOnce = ongoing.setOnlyAlertOnce(z2);
        if ((notification.flags & 16) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        Notification.Builder deleteIntent = onlyAlertOnce.setAutoCancel(z3).setDefaults(notification.defaults).setContentTitle(this.mContentTitle).setContentText(this.mContentText).setContentInfo(null).setContentIntent(this.mContentIntent).setDeleteIntent(notification.deleteIntent);
        if ((notification.flags & 128) == 0) {
            z4 = false;
        }
        deleteIntent.setFullScreenIntent(null, z4).setNumber(0).setProgress(this.mProgressMax, this.mProgress, this.mProgressIndeterminate);
        NotificationCompatBuilder$Api23Impl.setLargeIcon(builder, null);
        NotificationCompatBuilder$Api16Impl.setPriority(NotificationCompatBuilder$Api16Impl.setUsesChronometer(NotificationCompatBuilder$Api16Impl.setSubText(builder, null), false), this.mPriority);
        Iterator it = this.mActions.iterator();
        while (it.hasNext()) {
            NotificationCompat$Action notificationCompat$Action = (NotificationCompat$Action) it.next();
            IconCompat iconCompat = notificationCompat$Action.mIcon;
            IconCompat iconCompat2 = notificationCompat$Action.mIcon;
            boolean z5 = notificationCompat$Action.mAllowGeneratedReplies;
            Bundle bundle4 = notificationCompat$Action.mExtras;
            if (iconCompat2 != null) {
                icon = IconCompat.Api23Impl.toIcon(iconCompat2, context2);
            } else {
                icon = context2;
            }
            Notification.Action.Builder createBuilder = NotificationCompatBuilder$Api23Impl.createBuilder(icon, notificationCompat$Action.title, notificationCompat$Action.actionIntent);
            if (bundle4 != null) {
                bundle2 = new Bundle(bundle4);
            } else {
                bundle2 = new Bundle();
            }
            bundle2.putBoolean("android.support.allowGeneratedReplies", z5);
            int i3 = Build.VERSION.SDK_INT;
            NotificationCompatBuilder$Api24Impl.setAllowGeneratedReplies(createBuilder, z5);
            bundle2.putInt("android.support.action.semanticAction", 0);
            if (i3 >= 28) {
                NotificationCompatBuilder$Api28Impl.setSemanticAction(createBuilder, 0);
            }
            if (i3 >= 29) {
                NotificationCompatBuilder$Api29Impl.setContextual(createBuilder, false);
            }
            if (i3 >= 31) {
                NotificationCompatBuilder$Api31Impl.setAuthenticationRequired(createBuilder, false);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", notificationCompat$Action.mShowsUserInterface);
            NotificationCompatBuilder$Api20Impl.addExtras(createBuilder, bundle2);
            NotificationCompatBuilder$Api20Impl.addAction(builder, NotificationCompatBuilder$Api20Impl.build(createBuilder));
            context2 = null;
        }
        Bundle bundle5 = this.mExtras;
        if (bundle5 != null) {
            bundle3.putAll(bundle5);
        }
        int i4 = Build.VERSION.SDK_INT;
        NotificationCompatBuilder$Api17Impl.setShowWhen(builder, this.mShowWhen);
        NotificationCompatBuilder$Api20Impl.setLocalOnly(builder, false);
        NotificationCompatBuilder$Api20Impl.setGroup(builder, null);
        NotificationCompatBuilder$Api20Impl.setSortKey(builder, null);
        NotificationCompatBuilder$Api20Impl.setGroupSummary(builder, false);
        NotificationCompatBuilder$Api21Impl.setCategory(builder, this.mCategory);
        NotificationCompatBuilder$Api21Impl.setColor(builder, 0);
        NotificationCompatBuilder$Api21Impl.setVisibility(builder, this.mVisibility);
        NotificationCompatBuilder$Api21Impl.setPublicVersion(builder, null);
        NotificationCompatBuilder$Api21Impl.setSound(builder, notification.sound, notification.audioAttributes);
        ArrayList arrayList2 = this.mPeople;
        ArrayList arrayList3 = this.mPersonList;
        if (i4 < 28) {
            if (arrayList3 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList3.size());
                Iterator it2 = arrayList3.iterator();
                if (it2.hasNext()) {
                    it2.next().getClass();
                    throw new ClassCastException();
                }
            }
            if (arrayList != null) {
                if (arrayList2 == null) {
                    arrayList2 = arrayList;
                } else {
                    ArraySet arraySet = new ArraySet(arrayList2.size() + arrayList.size());
                    arraySet.addAll(arrayList);
                    arraySet.addAll(arrayList2);
                    arrayList2 = new ArrayList(arraySet);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                NotificationCompatBuilder$Api21Impl.addPerson(builder, (String) it3.next());
            }
        }
        ArrayList arrayList4 = this.mInvisibleActions;
        if (arrayList4.size() > 0) {
            if (this.mExtras == null) {
                this.mExtras = new Bundle();
            }
            Bundle bundle6 = this.mExtras.getBundle("android.car.EXTENSIONS");
            if (bundle6 == null) {
                bundle6 = new Bundle();
            }
            Bundle bundle7 = new Bundle(bundle6);
            Bundle bundle8 = new Bundle();
            int i5 = 0;
            while (i5 < arrayList4.size()) {
                String num = Integer.toString(i5);
                NotificationCompat$Action notificationCompat$Action2 = (NotificationCompat$Action) arrayList4.get(i5);
                Bundle bundle9 = new Bundle();
                IconCompat iconCompat3 = notificationCompat$Action2.mIcon;
                IconCompat iconCompat4 = notificationCompat$Action2.mIcon;
                ArrayList arrayList5 = arrayList4;
                Bundle bundle10 = notificationCompat$Action2.mExtras;
                if (iconCompat4 != null) {
                    i = iconCompat4.getResId();
                } else {
                    i = 0;
                }
                String str3 = str2;
                bundle9.putInt("icon", i);
                bundle9.putCharSequence("title", notificationCompat$Action2.title);
                bundle9.putParcelable("actionIntent", notificationCompat$Action2.actionIntent);
                if (bundle10 != null) {
                    bundle = new Bundle(bundle10);
                } else {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android.support.allowGeneratedReplies", notificationCompat$Action2.mAllowGeneratedReplies);
                bundle9.putBundle("extras", bundle);
                bundle9.putParcelableArray("remoteInputs", null);
                bundle9.putBoolean("showsUserInterface", notificationCompat$Action2.mShowsUserInterface);
                bundle9.putInt("semanticAction", 0);
                bundle8.putBundle(num, bundle9);
                i5++;
                arrayList4 = arrayList5;
                str2 = str3;
            }
            str = str2;
            bundle6.putBundle("invisible_actions", bundle8);
            bundle7.putBundle("invisible_actions", bundle8);
            if (this.mExtras == null) {
                this.mExtras = new Bundle();
            }
            this.mExtras.putBundle("android.car.EXTENSIONS", bundle6);
            bundle3.putBundle("android.car.EXTENSIONS", bundle7);
        } else {
            str = str2;
        }
        int i6 = Build.VERSION.SDK_INT;
        NotificationCompatBuilder$Api19Impl.setExtras(builder, this.mExtras);
        NotificationCompatBuilder$Api24Impl.setRemoteInputHistory(builder, null);
        if (i6 >= 26) {
            NotificationCompatBuilder$Api26Impl.setBadgeIconType(builder, 0);
            NotificationCompatBuilder$Api26Impl.setSettingsText(builder, null);
            NotificationCompatBuilder$Api26Impl.setShortcutId(builder, null);
            NotificationCompatBuilder$Api26Impl.setTimeoutAfter(builder, 0L);
            NotificationCompatBuilder$Api26Impl.setGroupAlertBehavior(builder, 0);
            if (!TextUtils.isEmpty(str)) {
                builder.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i6 >= 28) {
            Iterator it4 = arrayList3.iterator();
            if (it4.hasNext()) {
                it4.next().getClass();
                throw new ClassCastException();
            }
        }
        if (i6 >= 29) {
            NotificationCompatBuilder$Api29Impl.setAllowSystemGeneratedContextualActions(builder, this.mAllowSystemGeneratedContextualActions);
            NotificationCompatBuilder$Api29Impl.setBubbleMetadata(builder, null);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return NotificationCompatBuilder$Api16Impl.build(builder);
        }
        return NotificationCompatBuilder$Api16Impl.build(builder);
    }

    public final void setFlag(int i, boolean z) {
        Notification notification = this.mNotification;
        if (z) {
            notification.flags = i | notification.flags;
        } else {
            notification.flags = (~i) & notification.flags;
        }
    }
}
