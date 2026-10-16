package androidx.recyclerview.widget;

import androidx.core.util.Pools$SimplePool;
import com.google.zxing.qrcode.decoder.Version;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ViewInfoStore$InfoRecord {
    public static final Pools$SimplePool sPool = new Pools$SimplePool(20);
    public int flags;
    public Version.ECB postInfo;
    public Version.ECB preInfo;

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, androidx.recyclerview.widget.ViewInfoStore$InfoRecord] */
    public static ViewInfoStore$InfoRecord obtain() {
        ViewInfoStore$InfoRecord viewInfoStore$InfoRecord = (ViewInfoStore$InfoRecord) sPool.acquire();
        if (viewInfoStore$InfoRecord == null) {
            return new Object();
        }
        return viewInfoStore$InfoRecord;
    }
}
