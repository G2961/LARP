package androidx.recyclerview.widget;

import android.view.View;
import androidx.appcompat.view.ActionMode;
import androidx.collection.CircularArray;
import androidx.constraintlayout.core.SolverVariable;
import androidx.core.os.TraceCompat;
import androidx.core.view.ViewCompat;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.recyclerview.widget.RecyclerView;
import com.portal.wg.lite.model.ApplicationData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class GapWorker implements Runnable {
    public static final ThreadLocal sGapWorker = new ThreadLocal();
    public static final AnonymousClass1 sTaskComparator = new AnonymousClass1(0);
    public long mFrameIntervalNs;
    public long mPostTimeNs;
    public ArrayList mRecyclerViews;
    public ArrayList mTasks;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.recyclerview.widget.GapWorker$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements Comparator {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            boolean z;
            boolean z2;
            int i;
            int i2;
            switch (this.$r8$classId) {
                case 0:
                    Task task = (Task) obj;
                    Task task2 = (Task) obj2;
                    RecyclerView recyclerView = task.view;
                    if (recyclerView == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (task2.view == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z != z2) {
                        if (recyclerView == null) {
                            return 1;
                        }
                    } else {
                        boolean z3 = task.immediate;
                        if (z3 != task2.immediate) {
                            if (!z3) {
                                return 1;
                            }
                        } else {
                            int i3 = task2.viewVelocity - task.viewVelocity;
                            if (i3 == 0) {
                                int i4 = task.distanceToItem - task2.distanceToItem;
                                if (i4 == 0) {
                                    return 0;
                                }
                                return i4;
                            }
                            return i3;
                        }
                    }
                    return -1;
                case 1:
                    i = ((SolverVariable) obj).id;
                    i2 = ((SolverVariable) obj2).id;
                    break;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    float z4 = ViewCompat.Api21Impl.getZ((View) obj);
                    float z5 = ViewCompat.Api21Impl.getZ((View) obj2);
                    if (z4 > z5) {
                        return -1;
                    }
                    if (z4 < z5) {
                        return 1;
                    }
                    return 0;
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    i = ((View) obj).getTop();
                    i2 = ((View) obj2).getTop();
                    break;
                default:
                    Boolean valueOf = Boolean.valueOf(((ApplicationData) obj2).isSelected);
                    Boolean valueOf2 = Boolean.valueOf(((ApplicationData) obj).isSelected);
                    if (valueOf == valueOf2) {
                        return 0;
                    }
                    return valueOf.compareTo(valueOf2);
            }
            return i - i2;
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class Task {
        public int distanceToItem;
        public boolean immediate;
        public int position;
        public RecyclerView view;
        public int viewVelocity;
    }

    public static RecyclerView.ViewHolder prefetchPositionWithDeadline(RecyclerView recyclerView, int i, long j) {
        int unfilteredChildCount = recyclerView.mChildHelper.getUnfilteredChildCount();
        for (int i2 = 0; i2 < unfilteredChildCount; i2++) {
            RecyclerView.ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.getUnfilteredChildAt(i2));
            if (childViewHolderInt.mPosition == i && !childViewHolderInt.isInvalid()) {
                return null;
            }
        }
        RecyclerView.Recycler recycler = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.ViewHolder tryGetViewHolderForPositionByDeadline = recycler.tryGetViewHolderForPositionByDeadline(i, j);
            if (tryGetViewHolderForPositionByDeadline != null) {
                if (tryGetViewHolderForPositionByDeadline.isBound() && !tryGetViewHolderForPositionByDeadline.isInvalid()) {
                    recycler.recycleView(tryGetViewHolderForPositionByDeadline.itemView);
                } else {
                    recycler.addViewHolderToRecycledViewPool(tryGetViewHolderForPositionByDeadline, false);
                }
            }
            recyclerView.onExitLayoutOrScroll(false);
            return tryGetViewHolderForPositionByDeadline;
        } catch (Throwable th) {
            recyclerView.onExitLayoutOrScroll(false);
            throw th;
        }
    }

    public final void postFromTraversal(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.mIsAttached && this.mPostTimeNs == 0) {
            this.mPostTimeNs = System.nanoTime();
            recyclerView.post(this);
        }
        CircularArray circularArray = recyclerView.mPrefetchRegistry;
        circularArray.head = i;
        circularArray.tail = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void prefetch(long j) {
        Task task;
        RecyclerView recyclerView;
        long j2;
        RecyclerView recyclerView2;
        Task task2;
        boolean z;
        ArrayList arrayList = this.mTasks;
        ArrayList arrayList2 = this.mRecyclerViews;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            CircularArray circularArray = recyclerView3.mPrefetchRegistry;
            if (windowVisibility == 0) {
                circularArray.collectPrefetchPositionsFromView(recyclerView3, false);
                i += circularArray.capacityBitmask;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                CircularArray circularArray2 = recyclerView4.mPrefetchRegistry;
                int abs = Math.abs(circularArray2.tail) + Math.abs(circularArray2.head);
                for (int i5 = 0; i5 < circularArray2.capacityBitmask * 2; i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        Object obj = new Object();
                        arrayList.add(obj);
                        task2 = obj;
                    } else {
                        task2 = (Task) arrayList.get(i3);
                    }
                    int[] iArr = (int[]) circularArray2.elements;
                    int i6 = iArr[i5 + 1];
                    if (i6 <= abs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    task2.immediate = z;
                    task2.viewVelocity = abs;
                    task2.distanceToItem = i6;
                    task2.view = recyclerView4;
                    task2.position = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, sTaskComparator);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (task = (Task) arrayList.get(i7)).view) != null; i7++) {
            if (task.immediate) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = j;
            }
            RecyclerView.ViewHolder prefetchPositionWithDeadline = prefetchPositionWithDeadline(recyclerView, task.position, j2);
            if (prefetchPositionWithDeadline != null && prefetchPositionWithDeadline.mNestedRecyclerView != null && prefetchPositionWithDeadline.isBound() && !prefetchPositionWithDeadline.isInvalid() && (recyclerView2 = (RecyclerView) prefetchPositionWithDeadline.mNestedRecyclerView.get()) != null) {
                if (recyclerView2.mDataSetHasChangedAfterLayout && recyclerView2.mChildHelper.getUnfilteredChildCount() != 0) {
                    RecyclerView.Recycler recycler = recyclerView2.mRecycler;
                    DefaultItemAnimator defaultItemAnimator = recyclerView2.mItemAnimator;
                    if (defaultItemAnimator != null) {
                        defaultItemAnimator.endAnimations();
                    }
                    RecyclerView.LayoutManager layoutManager = recyclerView2.mLayout;
                    if (layoutManager != null) {
                        layoutManager.removeAndRecycleAllViews(recycler);
                        recyclerView2.mLayout.removeAndRecycleScrapInt(recycler);
                    }
                    recycler.mAttachedScrap.clear();
                    recycler.recycleAndClearCachedViews();
                }
                CircularArray circularArray3 = recyclerView2.mPrefetchRegistry;
                circularArray3.collectPrefetchPositionsFromView(recyclerView2, true);
                if (circularArray3.capacityBitmask != 0) {
                    try {
                        int i8 = TraceCompat.$r8$clinit;
                        TraceCompat.Api18Impl.beginSection("RV Nested Prefetch");
                        RecyclerView.State state = recyclerView2.mState;
                        ActionMode actionMode = recyclerView2.mAdapter;
                        state.mLayoutStep = 1;
                        state.mItemCount = actionMode.getItemCount();
                        state.mInPreLayout = false;
                        state.mTrackOldChangeHolders = false;
                        state.mIsMeasuring = false;
                        for (int i9 = 0; i9 < circularArray3.capacityBitmask * 2; i9 += 2) {
                            prefetchPositionWithDeadline(recyclerView2, ((int[]) circularArray3.elements)[i9], j);
                        }
                        TraceCompat.Api18Impl.endSection();
                        task.immediate = false;
                        task.viewVelocity = 0;
                        task.distanceToItem = 0;
                        task.view = null;
                        task.position = 0;
                    } catch (Throwable th) {
                        int i10 = TraceCompat.$r8$clinit;
                        TraceCompat.Api18Impl.endSection();
                        throw th;
                    }
                }
            }
            task.immediate = false;
            task.viewVelocity = 0;
            task.distanceToItem = 0;
            task.view = null;
            task.position = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.mRecyclerViews;
        try {
            int i = TraceCompat.$r8$clinit;
            TraceCompat.Api18Impl.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long j = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i2);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j = Math.max(recyclerView.getDrawingTime(), j);
                    }
                }
                if (j != 0) {
                    prefetch(TimeUnit.MILLISECONDS.toNanos(j) + this.mFrameIntervalNs);
                }
            }
            this.mPostTimeNs = 0L;
            TraceCompat.Api18Impl.endSection();
        } catch (Throwable th) {
            this.mPostTimeNs = 0L;
            int i3 = TraceCompat.$r8$clinit;
            TraceCompat.Api18Impl.endSection();
            throw th;
        }
    }
}
