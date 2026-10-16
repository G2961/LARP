package androidx.recyclerview.widget;

import java.util.ArrayList;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class RecyclerView$RecycledViewPool$ScrapData {
    public final ArrayList mScrapHeap = new ArrayList();
    public final int mMaxScrap = 5;
    public long mCreateRunningAverageNs = 0;
    public long mBindRunningAverageNs = 0;
}
