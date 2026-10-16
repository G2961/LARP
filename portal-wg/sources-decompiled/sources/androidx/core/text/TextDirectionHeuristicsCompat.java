package androidx.core.text;

import com.google.zxing.client.android.BeepManager;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class TextDirectionHeuristicsCompat {
    public static final BeepManager FIRSTSTRONG_LTR;
    public static final BeepManager FIRSTSTRONG_RTL;
    public static final BeepManager LTR = new BeepManager((FirstStrong) null, false);
    public static final BeepManager RTL = new BeepManager((FirstStrong) null, true);

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class FirstStrong {
        public static final FirstStrong INSTANCE = new Object();
    }

    static {
        FirstStrong firstStrong = FirstStrong.INSTANCE;
        FIRSTSTRONG_LTR = new BeepManager(firstStrong, false);
        FIRSTSTRONG_RTL = new BeepManager(firstStrong, true);
    }
}
