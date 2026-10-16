package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.collection.CircularArray;
import androidx.emoji2.text.EmojiCompat;
import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentState;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.LayoutManager implements RecyclerView$SmoothScroller$ScrollVectorProvider {
    public final AnchorInfo mAnchorInfo;
    public final int mInitialPrefetchItemCount;
    public boolean mLastStackFromEnd;
    public final LayoutChunkResult mLayoutChunkResult;
    public LayoutState mLayoutState;
    public int mOrientation;
    public EmojiCompat.Config mOrientationHelper;
    public SavedState mPendingSavedState;
    public int mPendingScrollPosition;
    public int mPendingScrollPositionOffset;
    public final int[] mReusableIntPair;
    public final boolean mReverseLayout;
    public boolean mShouldReverseLayout;
    public final boolean mSmoothScrollbarEnabled;
    public boolean mStackFromEnd;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class AnchorInfo {
        public int mCoordinate;
        public boolean mLayoutFromEnd;
        public EmojiCompat.Config mOrientationHelper;
        public int mPosition;
        public boolean mValid;

        public AnchorInfo() {
            reset();
        }

        public final void assignCoordinateFromPadding() {
            int startAfterPadding;
            if (this.mLayoutFromEnd) {
                startAfterPadding = this.mOrientationHelper.getEndAfterPadding();
            } else {
                startAfterPadding = this.mOrientationHelper.getStartAfterPadding();
            }
            this.mCoordinate = startAfterPadding;
        }

        public final void assignFromView(View view, int i) {
            int totalSpace;
            if (this.mLayoutFromEnd) {
                int decoratedEnd = this.mOrientationHelper.getDecoratedEnd(view);
                EmojiCompat.Config config = this.mOrientationHelper;
                if (Integer.MIN_VALUE == config.mMetadataLoadStrategy) {
                    totalSpace = 0;
                } else {
                    totalSpace = config.getTotalSpace() - config.mMetadataLoadStrategy;
                }
                this.mCoordinate = totalSpace + decoratedEnd;
            } else {
                this.mCoordinate = this.mOrientationHelper.getDecoratedStart(view);
            }
            this.mPosition = i;
        }

        public final void assignFromViewAndKeepVisibleRect(View view, int i) {
            int totalSpace;
            EmojiCompat.Config config = this.mOrientationHelper;
            if (Integer.MIN_VALUE == config.mMetadataLoadStrategy) {
                totalSpace = 0;
            } else {
                totalSpace = config.getTotalSpace() - config.mMetadataLoadStrategy;
            }
            if (totalSpace >= 0) {
                assignFromView(view, i);
                return;
            }
            this.mPosition = i;
            if (this.mLayoutFromEnd) {
                int endAfterPadding = (this.mOrientationHelper.getEndAfterPadding() - totalSpace) - this.mOrientationHelper.getDecoratedEnd(view);
                this.mCoordinate = this.mOrientationHelper.getEndAfterPadding() - endAfterPadding;
                if (endAfterPadding > 0) {
                    int decoratedMeasurement = this.mCoordinate - this.mOrientationHelper.getDecoratedMeasurement(view);
                    int startAfterPadding = this.mOrientationHelper.getStartAfterPadding();
                    int min = decoratedMeasurement - (Math.min(this.mOrientationHelper.getDecoratedStart(view) - startAfterPadding, 0) + startAfterPadding);
                    if (min < 0) {
                        this.mCoordinate = Math.min(endAfterPadding, -min) + this.mCoordinate;
                        return;
                    }
                    return;
                }
                return;
            }
            int decoratedStart = this.mOrientationHelper.getDecoratedStart(view);
            int startAfterPadding2 = decoratedStart - this.mOrientationHelper.getStartAfterPadding();
            this.mCoordinate = decoratedStart;
            if (startAfterPadding2 > 0) {
                int endAfterPadding2 = (this.mOrientationHelper.getEndAfterPadding() - Math.min(0, (this.mOrientationHelper.getEndAfterPadding() - totalSpace) - this.mOrientationHelper.getDecoratedEnd(view))) - (this.mOrientationHelper.getDecoratedMeasurement(view) + decoratedStart);
                if (endAfterPadding2 < 0) {
                    this.mCoordinate -= Math.min(startAfterPadding2, -endAfterPadding2);
                }
            }
        }

        public final void reset() {
            this.mPosition = -1;
            this.mCoordinate = Integer.MIN_VALUE;
            this.mLayoutFromEnd = false;
            this.mValid = false;
        }

        public final String toString() {
            return "AnchorInfo{mPosition=" + this.mPosition + ", mCoordinate=" + this.mCoordinate + ", mLayoutFromEnd=" + this.mLayoutFromEnd + ", mValid=" + this.mValid + '}';
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class LayoutChunkResult {
        public int mConsumed;
        public boolean mFinished;
        public boolean mFocusable;
        public boolean mIgnoreConsumed;
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class LayoutState {
        public int mAvailable;
        public int mCurrentPosition;
        public int mExtraFillSpace;
        public boolean mInfinite;
        public int mItemDirection;
        public int mLastScrollDelta;
        public int mLayoutDirection;
        public int mNoRecycleSpace;
        public int mOffset;
        public boolean mRecycle;
        public List mScrapList;
        public int mScrollingOffset;

        public final void assignPositionFromScrapList(View view) {
            int layoutPosition;
            int size = this.mScrapList.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = ((RecyclerView.ViewHolder) this.mScrapList.get(i2)).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view3.getLayoutParams();
                if (view3 != view && !layoutParams.mViewHolder.isRemoved() && (layoutPosition = (layoutParams.mViewHolder.getLayoutPosition() - this.mCurrentPosition) * this.mItemDirection) >= 0 && layoutPosition < i) {
                    view2 = view3;
                    if (layoutPosition == 0) {
                        break;
                    } else {
                        i = layoutPosition;
                    }
                }
            }
            if (view2 == null) {
                this.mCurrentPosition = -1;
            } else {
                this.mCurrentPosition = ((RecyclerView.LayoutParams) view2.getLayoutParams()).mViewHolder.getLayoutPosition();
            }
        }

        public final View next(RecyclerView.Recycler recycler) {
            List list = this.mScrapList;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    View view = ((RecyclerView.ViewHolder) this.mScrapList.get(i)).itemView;
                    RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                    if (!layoutParams.mViewHolder.isRemoved() && this.mCurrentPosition == layoutParams.mViewHolder.getLayoutPosition()) {
                        assignPositionFromScrapList(view);
                        return view;
                    }
                }
                return null;
            }
            View view2 = recycler.tryGetViewHolderForPositionByDeadline(this.mCurrentPosition, Long.MAX_VALUE).itemView;
            this.mCurrentPosition += this.mItemDirection;
            return view2;
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class SavedState implements Parcelable {
        public static final Parcelable.Creator CREATOR = new FragmentState.AnonymousClass1(17);
        public boolean mAnchorLayoutFromEnd;
        public int mAnchorOffset;
        public int mAnchorPosition;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.mAnchorPosition);
            parcel.writeInt(this.mAnchorOffset);
            parcel.writeInt(this.mAnchorLayoutFromEnd ? 1 : 0);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult, java.lang.Object] */
    public LinearLayoutManager(int i) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new AnchorInfo();
        this.mLayoutChunkResult = new Object();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        setOrientation(i);
        assertNotInLayoutOrScroll(null);
        if (this.mReverseLayout) {
            this.mReverseLayout = false;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public void calculateExtraLayoutSpace(RecyclerView.State state, int[] iArr) {
        int i;
        int i2;
        if (state.mTargetPosition != -1) {
            i = this.mOrientationHelper.getTotalSpace();
        } else {
            i = 0;
        }
        if (this.mLayoutState.mLayoutDirection == -1) {
            i2 = 0;
        } else {
            i2 = i;
            i = 0;
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        if (this.mOrientation == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        if (this.mOrientation == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.State state, CircularArray circularArray) {
        int i3;
        if (this.mOrientation != 0) {
            i = i2;
        }
        if (getChildCount() != 0 && i != 0) {
            ensureLayoutState();
            if (i > 0) {
                i3 = 1;
            } else {
                i3 = -1;
            }
            updateLayoutState(i3, Math.abs(i), true, state);
            collectPrefetchPositionsForLayoutState(state, this.mLayoutState, circularArray);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void collectInitialPrefetchPositions(int i, CircularArray circularArray) {
        boolean z;
        int i2;
        SavedState savedState = this.mPendingSavedState;
        int i3 = -1;
        if (savedState != null && (i2 = savedState.mAnchorPosition) >= 0) {
            z = savedState.mAnchorLayoutFromEnd;
        } else {
            resolveShouldLayoutReverse();
            z = this.mShouldReverseLayout;
            i2 = this.mPendingScrollPosition;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        }
        if (!z) {
            i3 = 1;
        }
        for (int i4 = 0; i4 < this.mInitialPrefetchItemCount && i2 >= 0 && i2 < i; i4++) {
            circularArray.addPosition(i2, 0);
            i2 += i3;
        }
    }

    public void collectPrefetchPositionsForLayoutState(RecyclerView.State state, LayoutState layoutState, CircularArray circularArray) {
        int i = layoutState.mCurrentPosition;
        if (i >= 0 && i < state.getItemCount()) {
            circularArray.addPosition(i, Math.max(0, layoutState.mScrollingOffset));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    public final int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        EmojiCompat.Config config = this.mOrientationHelper;
        boolean z = !this.mSmoothScrollbarEnabled;
        return FragmentKt.computeScrollExtent(state, config, findFirstVisibleChildClosestToStart(z), findFirstVisibleChildClosestToEnd(z), this, this.mSmoothScrollbarEnabled);
    }

    public final int computeScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        EmojiCompat.Config config = this.mOrientationHelper;
        boolean z = !this.mSmoothScrollbarEnabled;
        return FragmentKt.computeScrollOffset(state, config, findFirstVisibleChildClosestToStart(z), findFirstVisibleChildClosestToEnd(z), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    public final int computeScrollRange(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        EmojiCompat.Config config = this.mOrientationHelper;
        boolean z = !this.mSmoothScrollbarEnabled;
        return FragmentKt.computeScrollRange(state, config, findFirstVisibleChildClosestToStart(z), findFirstVisibleChildClosestToEnd(z), this, this.mSmoothScrollbarEnabled);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider
    public final PointF computeScrollVectorForPosition(int i) {
        if (getChildCount() == 0) {
            return null;
        }
        boolean z = false;
        int i2 = 1;
        if (i < RecyclerView.LayoutManager.getPosition(getChildAt(0))) {
            z = true;
        }
        if (z != this.mShouldReverseLayout) {
            i2 = -1;
        }
        if (this.mOrientation == 0) {
            return new PointF(i2, 0.0f);
        }
        return new PointF(0.0f, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    public final int convertFocusDirectionToLayoutDirection$1(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 17) {
                    if (i != 33) {
                        if (i != 66) {
                            if (i == 130 && this.mOrientation == 1) {
                                return 1;
                            }
                            return Integer.MIN_VALUE;
                        }
                        if (this.mOrientation == 0) {
                            return 1;
                        }
                        return Integer.MIN_VALUE;
                    }
                    if (this.mOrientation == 1) {
                        return -1;
                    }
                    return Integer.MIN_VALUE;
                }
                if (this.mOrientation == 0) {
                    return -1;
                }
                return Integer.MIN_VALUE;
            }
            if (this.mOrientation != 1 && isLayoutRTL()) {
                return -1;
            }
            return 1;
        }
        if (this.mOrientation == 1 || !isLayoutRTL()) {
            return -1;
        }
        return 1;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, androidx.recyclerview.widget.LinearLayoutManager$LayoutState] */
    public final void ensureLayoutState() {
        if (this.mLayoutState == null) {
            ?? obj = new Object();
            obj.mRecycle = true;
            obj.mExtraFillSpace = 0;
            obj.mNoRecycleSpace = 0;
            obj.mScrapList = null;
            this.mLayoutState = obj;
        }
    }

    public final int fill(RecyclerView.Recycler recycler, LayoutState layoutState, RecyclerView.State state, boolean z) {
        int i;
        int i2 = layoutState.mAvailable;
        int i3 = layoutState.mScrollingOffset;
        if (i3 != Integer.MIN_VALUE) {
            if (i2 < 0) {
                layoutState.mScrollingOffset = i3 + i2;
            }
            recycleByLayoutState(recycler, layoutState);
        }
        int i4 = layoutState.mAvailable + layoutState.mExtraFillSpace;
        while (true) {
            if ((!layoutState.mInfinite && i4 <= 0) || (i = layoutState.mCurrentPosition) < 0 || i >= state.getItemCount()) {
                break;
            }
            LayoutChunkResult layoutChunkResult = this.mLayoutChunkResult;
            layoutChunkResult.mConsumed = 0;
            layoutChunkResult.mFinished = false;
            layoutChunkResult.mIgnoreConsumed = false;
            layoutChunkResult.mFocusable = false;
            layoutChunk(recycler, state, layoutState, layoutChunkResult);
            if (!layoutChunkResult.mFinished) {
                int i5 = layoutState.mOffset;
                int i6 = layoutChunkResult.mConsumed;
                layoutState.mOffset = (layoutState.mLayoutDirection * i6) + i5;
                if (!layoutChunkResult.mIgnoreConsumed || layoutState.mScrapList != null || !state.mInPreLayout) {
                    layoutState.mAvailable -= i6;
                    i4 -= i6;
                }
                int i7 = layoutState.mScrollingOffset;
                if (i7 != Integer.MIN_VALUE) {
                    int i8 = i7 + i6;
                    layoutState.mScrollingOffset = i8;
                    int i9 = layoutState.mAvailable;
                    if (i9 < 0) {
                        layoutState.mScrollingOffset = i8 + i9;
                    }
                    recycleByLayoutState(recycler, layoutState);
                }
                if (z && layoutChunkResult.mFocusable) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - layoutState.mAvailable;
    }

    public final View findFirstVisibleChildClosestToEnd(boolean z) {
        if (this.mShouldReverseLayout) {
            return findOneVisibleChild(0, getChildCount(), z);
        }
        return findOneVisibleChild(getChildCount() - 1, -1, z);
    }

    public final View findFirstVisibleChildClosestToStart(boolean z) {
        if (this.mShouldReverseLayout) {
            return findOneVisibleChild(getChildCount() - 1, -1, z);
        }
        return findOneVisibleChild(0, getChildCount(), z);
    }

    public final int findLastVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return RecyclerView.LayoutManager.getPosition(findOneVisibleChild);
    }

    public final View findOnePartiallyOrCompletelyInvisibleChild(int i, int i2) {
        int i3;
        int i4;
        ensureLayoutState();
        if (i2 > i || i2 < i) {
            if (this.mOrientationHelper.getDecoratedStart(getChildAt(i)) < this.mOrientationHelper.getStartAfterPadding()) {
                i3 = 16644;
                i4 = 16388;
            } else {
                i3 = 4161;
                i4 = 4097;
            }
            if (this.mOrientation == 0) {
                return this.mHorizontalBoundCheck.findOneViewWithinBoundFlags(i, i2, i3, i4);
            }
            return this.mVerticalBoundCheck.findOneViewWithinBoundFlags(i, i2, i3, i4);
        }
        return getChildAt(i);
    }

    public final View findOneVisibleChild(int i, int i2, boolean z) {
        int i3;
        ensureLayoutState();
        if (z) {
            i3 = 24579;
        } else {
            i3 = 320;
        }
        if (this.mOrientation == 0) {
            return this.mHorizontalBoundCheck.findOneViewWithinBoundFlags(i, i2, i3, 320);
        }
        return this.mVerticalBoundCheck.findOneViewWithinBoundFlags(i, i2, i3, 320);
    }

    public View findReferenceChild(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2, int i3) {
        int i4;
        ensureLayoutState();
        int startAfterPadding = this.mOrientationHelper.getStartAfterPadding();
        int endAfterPadding = this.mOrientationHelper.getEndAfterPadding();
        if (i2 > i) {
            i4 = 1;
        } else {
            i4 = -1;
        }
        View view = null;
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            int position = RecyclerView.LayoutManager.getPosition(childAt);
            if (position >= 0 && position < i3) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).mViewHolder.isRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.mOrientationHelper.getDecoratedStart(childAt) < endAfterPadding && this.mOrientationHelper.getDecoratedEnd(childAt) >= startAfterPadding) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i += i4;
        }
        if (view != null) {
            return view;
        }
        return view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final View findViewByPosition(int i) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i - RecyclerView.LayoutManager.getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (RecyclerView.LayoutManager.getPosition(childAt) == i) {
                return childAt;
            }
        }
        return super.findViewByPosition(i);
    }

    public final int fixLayoutEndGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int endAfterPadding;
        int endAfterPadding2 = this.mOrientationHelper.getEndAfterPadding() - i;
        if (endAfterPadding2 > 0) {
            int i2 = -scrollBy$1(-endAfterPadding2, recycler, state);
            int i3 = i + i2;
            if (z && (endAfterPadding = this.mOrientationHelper.getEndAfterPadding() - i3) > 0) {
                this.mOrientationHelper.offsetChildren(endAfterPadding);
                return endAfterPadding + i2;
            }
            return i2;
        }
        return 0;
    }

    public final int fixLayoutStartGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int startAfterPadding;
        int startAfterPadding2 = i - this.mOrientationHelper.getStartAfterPadding();
        if (startAfterPadding2 > 0) {
            int i2 = -scrollBy$1(startAfterPadding2, recycler, state);
            int i3 = i + i2;
            if (z && (startAfterPadding = i3 - this.mOrientationHelper.getStartAfterPadding()) > 0) {
                this.mOrientationHelper.offsetChildren(-startAfterPadding);
                return i2 - startAfterPadding;
            }
            return i2;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    public final View getChildClosestToEnd$1() {
        int childCount;
        if (this.mShouldReverseLayout) {
            childCount = 0;
        } else {
            childCount = getChildCount() - 1;
        }
        return getChildAt(childCount);
    }

    public final View getChildClosestToStart$1() {
        int i;
        if (this.mShouldReverseLayout) {
            i = getChildCount() - 1;
        } else {
            i = 0;
        }
        return getChildAt(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean isAutoMeasureEnabled() {
        return true;
    }

    public final boolean isLayoutRTL() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public void layoutChunk(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutState layoutState, LayoutChunkResult layoutChunkResult) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z2;
        View next = layoutState.next(recycler);
        if (next == null) {
            layoutChunkResult.mFinished = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) next.getLayoutParams();
        if (layoutState.mScrapList == null) {
            boolean z3 = this.mShouldReverseLayout;
            if (layoutState.mLayoutDirection == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z3 == z2) {
                addViewInt(next, -1, false);
            } else {
                addViewInt(next, 0, false);
            }
        } else {
            boolean z4 = this.mShouldReverseLayout;
            if (layoutState.mLayoutDirection == -1) {
                z = true;
            } else {
                z = false;
            }
            if (z4 == z) {
                addViewInt(next, -1, true);
            } else {
                addViewInt(next, 0, true);
            }
        }
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) next.getLayoutParams();
        Rect itemDecorInsetsForChild = this.mRecyclerView.getItemDecorInsetsForChild(next);
        int i5 = itemDecorInsetsForChild.left + itemDecorInsetsForChild.right;
        int i6 = itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom;
        int childMeasureSpec = RecyclerView.LayoutManager.getChildMeasureSpec(this.mWidth, this.mWidthMode, getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + i5, ((ViewGroup.MarginLayoutParams) layoutParams2).width, canScrollHorizontally());
        int childMeasureSpec2 = RecyclerView.LayoutManager.getChildMeasureSpec(this.mHeight, this.mHeightMode, getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + i6, ((ViewGroup.MarginLayoutParams) layoutParams2).height, canScrollVertically());
        if (shouldMeasureChild(next, childMeasureSpec, childMeasureSpec2, layoutParams2)) {
            next.measure(childMeasureSpec, childMeasureSpec2);
        }
        layoutChunkResult.mConsumed = this.mOrientationHelper.getDecoratedMeasurement(next);
        if (this.mOrientation == 1) {
            if (isLayoutRTL()) {
                i4 = this.mWidth - getPaddingRight();
                i = i4 - this.mOrientationHelper.getDecoratedMeasurementInOther(next);
            } else {
                i = getPaddingLeft();
                i4 = this.mOrientationHelper.getDecoratedMeasurementInOther(next) + i;
            }
            if (layoutState.mLayoutDirection == -1) {
                i2 = layoutState.mOffset;
                i3 = i2 - layoutChunkResult.mConsumed;
            } else {
                i3 = layoutState.mOffset;
                i2 = layoutChunkResult.mConsumed + i3;
            }
        } else {
            int paddingTop = getPaddingTop();
            int decoratedMeasurementInOther = this.mOrientationHelper.getDecoratedMeasurementInOther(next) + paddingTop;
            if (layoutState.mLayoutDirection == -1) {
                int i7 = layoutState.mOffset;
                int i8 = i7 - layoutChunkResult.mConsumed;
                i4 = i7;
                i2 = decoratedMeasurementInOther;
                i = i8;
                i3 = paddingTop;
            } else {
                int i9 = layoutState.mOffset;
                int i10 = layoutChunkResult.mConsumed + i9;
                i = i9;
                i2 = decoratedMeasurementInOther;
                i3 = paddingTop;
                i4 = i10;
            }
        }
        RecyclerView.LayoutManager.layoutDecoratedWithMargins(next, i, i3, i4, i2);
        if (layoutParams.mViewHolder.isRemoved() || layoutParams.mViewHolder.isUpdated()) {
            layoutChunkResult.mIgnoreConsumed = true;
        }
        layoutChunkResult.mFocusable = next.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int convertFocusDirectionToLayoutDirection$1;
        View findOnePartiallyOrCompletelyInvisibleChild;
        View childClosestToEnd$1;
        resolveShouldLayoutReverse();
        if (getChildCount() != 0 && (convertFocusDirectionToLayoutDirection$1 = convertFocusDirectionToLayoutDirection$1(i)) != Integer.MIN_VALUE) {
            ensureLayoutState();
            updateLayoutState(convertFocusDirectionToLayoutDirection$1, (int) (this.mOrientationHelper.getTotalSpace() * 0.33333334f), false, state);
            LayoutState layoutState = this.mLayoutState;
            layoutState.mScrollingOffset = Integer.MIN_VALUE;
            layoutState.mRecycle = false;
            fill(recycler, layoutState, state, true);
            if (convertFocusDirectionToLayoutDirection$1 == -1) {
                if (this.mShouldReverseLayout) {
                    findOnePartiallyOrCompletelyInvisibleChild = findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
                } else {
                    findOnePartiallyOrCompletelyInvisibleChild = findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
                }
            } else if (this.mShouldReverseLayout) {
                findOnePartiallyOrCompletelyInvisibleChild = findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
            } else {
                findOnePartiallyOrCompletelyInvisibleChild = findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
            }
            if (convertFocusDirectionToLayoutDirection$1 == -1) {
                childClosestToEnd$1 = getChildClosestToStart$1();
            } else {
                childClosestToEnd$1 = getChildClosestToEnd$1();
            }
            if (childClosestToEnd$1.hasFocusable()) {
                if (findOnePartiallyOrCompletelyInvisibleChild != null) {
                    return childClosestToEnd$1;
                }
            } else {
                return findOnePartiallyOrCompletelyInvisibleChild;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        int position;
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), false);
            if (findOneVisibleChild == null) {
                position = -1;
            } else {
                position = RecyclerView.LayoutManager.getPosition(findOneVisibleChild);
            }
            accessibilityEvent.setFromIndex(position);
            accessibilityEvent.setToIndex(findLastVisibleItemPosition());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0293  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        View view;
        View view2;
        RecyclerView.Recycler recycler2;
        View findReferenceChild;
        int startAfterPadding;
        int i;
        int i2;
        boolean z;
        boolean z2;
        int decoratedStart;
        int totalSpace;
        int i3;
        boolean z3;
        int i4;
        int i5;
        List list;
        boolean z4;
        int i6;
        int i7;
        int fixLayoutEndGap;
        int i8;
        View findViewByPosition;
        int decoratedStart2;
        int i9;
        int i10;
        LinearLayoutManager linearLayoutManager = this;
        RecyclerView.State state2 = state;
        int i11 = -1;
        if ((linearLayoutManager.mPendingSavedState != null || linearLayoutManager.mPendingScrollPosition != -1) && state2.getItemCount() == 0) {
            removeAndRecycleAllViews(recycler);
            return;
        }
        SavedState savedState = linearLayoutManager.mPendingSavedState;
        if (savedState != null && (i10 = savedState.mAnchorPosition) >= 0) {
            linearLayoutManager.mPendingScrollPosition = i10;
        }
        linearLayoutManager.ensureLayoutState();
        linearLayoutManager.mLayoutState.mRecycle = false;
        linearLayoutManager.resolveShouldLayoutReverse();
        RecyclerView recyclerView = linearLayoutManager.mRecyclerView;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) linearLayoutManager.mChildHelper.mProviderToLifecycleContainers).contains(view)) {
            view = null;
        }
        AnchorInfo anchorInfo = linearLayoutManager.mAnchorInfo;
        if (anchorInfo.mValid && linearLayoutManager.mPendingScrollPosition == -1 && linearLayoutManager.mPendingSavedState == null) {
            if (view != null && (linearLayoutManager.mOrientationHelper.getDecoratedStart(view) >= linearLayoutManager.mOrientationHelper.getEndAfterPadding() || linearLayoutManager.mOrientationHelper.getDecoratedEnd(view) <= linearLayoutManager.mOrientationHelper.getStartAfterPadding())) {
                anchorInfo.assignFromViewAndKeepVisibleRect(view, RecyclerView.LayoutManager.getPosition(view));
            }
            recycler2 = recycler;
        } else {
            anchorInfo.reset();
            anchorInfo.mLayoutFromEnd = linearLayoutManager.mShouldReverseLayout ^ linearLayoutManager.mStackFromEnd;
            if (!state2.mInPreLayout && (i2 = linearLayoutManager.mPendingScrollPosition) != -1) {
                if (i2 >= 0 && i2 < state2.getItemCount()) {
                    int i12 = linearLayoutManager.mPendingScrollPosition;
                    anchorInfo.mPosition = i12;
                    SavedState savedState2 = linearLayoutManager.mPendingSavedState;
                    if (savedState2 != null && savedState2.mAnchorPosition >= 0) {
                        boolean z5 = savedState2.mAnchorLayoutFromEnd;
                        anchorInfo.mLayoutFromEnd = z5;
                        if (z5) {
                            anchorInfo.mCoordinate = linearLayoutManager.mOrientationHelper.getEndAfterPadding() - linearLayoutManager.mPendingSavedState.mAnchorOffset;
                        } else {
                            anchorInfo.mCoordinate = linearLayoutManager.mOrientationHelper.getStartAfterPadding() + linearLayoutManager.mPendingSavedState.mAnchorOffset;
                        }
                    } else if (linearLayoutManager.mPendingScrollPositionOffset == Integer.MIN_VALUE) {
                        View findViewByPosition2 = linearLayoutManager.findViewByPosition(i12);
                        if (findViewByPosition2 != null) {
                            if (linearLayoutManager.mOrientationHelper.getDecoratedMeasurement(findViewByPosition2) > linearLayoutManager.mOrientationHelper.getTotalSpace()) {
                                anchorInfo.assignCoordinateFromPadding();
                            } else if (linearLayoutManager.mOrientationHelper.getDecoratedStart(findViewByPosition2) - linearLayoutManager.mOrientationHelper.getStartAfterPadding() < 0) {
                                anchorInfo.mCoordinate = linearLayoutManager.mOrientationHelper.getStartAfterPadding();
                                anchorInfo.mLayoutFromEnd = false;
                            } else if (linearLayoutManager.mOrientationHelper.getEndAfterPadding() - linearLayoutManager.mOrientationHelper.getDecoratedEnd(findViewByPosition2) < 0) {
                                anchorInfo.mCoordinate = linearLayoutManager.mOrientationHelper.getEndAfterPadding();
                                anchorInfo.mLayoutFromEnd = true;
                            } else {
                                if (anchorInfo.mLayoutFromEnd) {
                                    int decoratedEnd = linearLayoutManager.mOrientationHelper.getDecoratedEnd(findViewByPosition2);
                                    EmojiCompat.Config config = linearLayoutManager.mOrientationHelper;
                                    if (Integer.MIN_VALUE == config.mMetadataLoadStrategy) {
                                        totalSpace = 0;
                                    } else {
                                        totalSpace = config.getTotalSpace() - config.mMetadataLoadStrategy;
                                    }
                                    decoratedStart = totalSpace + decoratedEnd;
                                } else {
                                    decoratedStart = linearLayoutManager.mOrientationHelper.getDecoratedStart(findViewByPosition2);
                                }
                                anchorInfo.mCoordinate = decoratedStart;
                            }
                        } else {
                            if (linearLayoutManager.getChildCount() > 0) {
                                if (linearLayoutManager.mPendingScrollPosition < RecyclerView.LayoutManager.getPosition(linearLayoutManager.getChildAt(0))) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z == linearLayoutManager.mShouldReverseLayout) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                anchorInfo.mLayoutFromEnd = z2;
                            }
                            anchorInfo.assignCoordinateFromPadding();
                        }
                    } else {
                        boolean z6 = linearLayoutManager.mShouldReverseLayout;
                        anchorInfo.mLayoutFromEnd = z6;
                        if (z6) {
                            anchorInfo.mCoordinate = linearLayoutManager.mOrientationHelper.getEndAfterPadding() - linearLayoutManager.mPendingScrollPositionOffset;
                        } else {
                            anchorInfo.mCoordinate = linearLayoutManager.mOrientationHelper.getStartAfterPadding() + linearLayoutManager.mPendingScrollPositionOffset;
                        }
                    }
                    recycler2 = recycler;
                    anchorInfo.mValid = true;
                } else {
                    linearLayoutManager.mPendingScrollPosition = -1;
                    linearLayoutManager.mPendingScrollPositionOffset = Integer.MIN_VALUE;
                }
            }
            if (linearLayoutManager.getChildCount() != 0) {
                RecyclerView recyclerView2 = linearLayoutManager.mRecyclerView;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) linearLayoutManager.mChildHelper.mProviderToLifecycleContainers).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view2.getLayoutParams();
                    if (!layoutParams.mViewHolder.isRemoved() && layoutParams.mViewHolder.getLayoutPosition() >= 0 && layoutParams.mViewHolder.getLayoutPosition() < state2.getItemCount()) {
                        anchorInfo.assignFromViewAndKeepVisibleRect(view2, RecyclerView.LayoutManager.getPosition(view2));
                        recycler2 = recycler;
                        anchorInfo.mValid = true;
                    }
                }
                if (linearLayoutManager.mLastStackFromEnd == linearLayoutManager.mStackFromEnd) {
                    if (anchorInfo.mLayoutFromEnd) {
                        if (linearLayoutManager.mShouldReverseLayout) {
                            findReferenceChild = linearLayoutManager.findReferenceChild(recycler, state2, 0, linearLayoutManager.getChildCount(), state2.getItemCount());
                            linearLayoutManager = this;
                        } else {
                            linearLayoutManager = this;
                            findReferenceChild = linearLayoutManager.findReferenceChild(recycler, state, getChildCount() - 1, -1, state.getItemCount());
                        }
                        recycler2 = recycler;
                        state2 = state;
                    } else if (linearLayoutManager.mShouldReverseLayout) {
                        recycler2 = recycler;
                        state2 = state;
                        findReferenceChild = linearLayoutManager.findReferenceChild(recycler2, state2, linearLayoutManager.getChildCount() - 1, -1, state.getItemCount());
                        linearLayoutManager = this;
                    } else {
                        linearLayoutManager = this;
                        recycler2 = recycler;
                        state2 = state;
                        findReferenceChild = linearLayoutManager.findReferenceChild(recycler2, state2, 0, getChildCount(), state.getItemCount());
                    }
                    if (findReferenceChild != null) {
                        anchorInfo.assignFromView(findReferenceChild, RecyclerView.LayoutManager.getPosition(findReferenceChild));
                        if (!state2.mInPreLayout && linearLayoutManager.supportsPredictiveItemAnimations() && (linearLayoutManager.mOrientationHelper.getDecoratedStart(findReferenceChild) >= linearLayoutManager.mOrientationHelper.getEndAfterPadding() || linearLayoutManager.mOrientationHelper.getDecoratedEnd(findReferenceChild) < linearLayoutManager.mOrientationHelper.getStartAfterPadding())) {
                            if (anchorInfo.mLayoutFromEnd) {
                                startAfterPadding = linearLayoutManager.mOrientationHelper.getEndAfterPadding();
                            } else {
                                startAfterPadding = linearLayoutManager.mOrientationHelper.getStartAfterPadding();
                            }
                            anchorInfo.mCoordinate = startAfterPadding;
                        }
                        anchorInfo.mValid = true;
                    }
                    anchorInfo.assignCoordinateFromPadding();
                    if (!linearLayoutManager.mStackFromEnd) {
                        i = state2.getItemCount() - 1;
                    } else {
                        i = 0;
                    }
                    anchorInfo.mPosition = i;
                    anchorInfo.mValid = true;
                }
            }
            recycler2 = recycler;
            anchorInfo.assignCoordinateFromPadding();
            if (!linearLayoutManager.mStackFromEnd) {
            }
            anchorInfo.mPosition = i;
            anchorInfo.mValid = true;
        }
        LayoutState layoutState = linearLayoutManager.mLayoutState;
        if (layoutState.mLastScrollDelta >= 0) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        layoutState.mLayoutDirection = i3;
        int[] iArr = linearLayoutManager.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        linearLayoutManager.calculateExtraLayoutSpace(state2, iArr);
        int startAfterPadding2 = linearLayoutManager.mOrientationHelper.getStartAfterPadding() + Math.max(0, iArr[0]);
        int endPadding = linearLayoutManager.mOrientationHelper.getEndPadding() + Math.max(0, iArr[1]);
        if (state2.mInPreLayout && (i8 = linearLayoutManager.mPendingScrollPosition) != -1 && linearLayoutManager.mPendingScrollPositionOffset != Integer.MIN_VALUE && (findViewByPosition = linearLayoutManager.findViewByPosition(i8)) != null) {
            if (linearLayoutManager.mShouldReverseLayout) {
                i9 = linearLayoutManager.mOrientationHelper.getEndAfterPadding() - linearLayoutManager.mOrientationHelper.getDecoratedEnd(findViewByPosition);
                decoratedStart2 = linearLayoutManager.mPendingScrollPositionOffset;
            } else {
                decoratedStart2 = linearLayoutManager.mOrientationHelper.getDecoratedStart(findViewByPosition) - linearLayoutManager.mOrientationHelper.getStartAfterPadding();
                i9 = linearLayoutManager.mPendingScrollPositionOffset;
            }
            int i13 = i9 - decoratedStart2;
            if (i13 > 0) {
                startAfterPadding2 += i13;
            } else {
                endPadding -= i13;
            }
        }
        if (!anchorInfo.mLayoutFromEnd ? !linearLayoutManager.mShouldReverseLayout : linearLayoutManager.mShouldReverseLayout) {
            i11 = 1;
        }
        linearLayoutManager.onAnchorReady(recycler2, state2, anchorInfo, i11);
        detachAndScrapAttachedViews(recycler);
        LayoutState layoutState2 = linearLayoutManager.mLayoutState;
        if (linearLayoutManager.mOrientationHelper.getMode() == 0 && linearLayoutManager.mOrientationHelper.getEnd() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        layoutState2.mInfinite = z3;
        linearLayoutManager.mLayoutState.getClass();
        linearLayoutManager.mLayoutState.mNoRecycleSpace = 0;
        if (anchorInfo.mLayoutFromEnd) {
            linearLayoutManager.updateLayoutStateToFillStart(anchorInfo.mPosition, anchorInfo.mCoordinate);
            LayoutState layoutState3 = linearLayoutManager.mLayoutState;
            layoutState3.mExtraFillSpace = startAfterPadding2;
            linearLayoutManager.fill(recycler2, layoutState3, state2, false);
            LayoutState layoutState4 = linearLayoutManager.mLayoutState;
            i5 = layoutState4.mOffset;
            int i14 = layoutState4.mCurrentPosition;
            int i15 = layoutState4.mAvailable;
            if (i15 > 0) {
                endPadding += i15;
            }
            linearLayoutManager.updateLayoutStateToFillEnd(anchorInfo.mPosition, anchorInfo.mCoordinate);
            LayoutState layoutState5 = linearLayoutManager.mLayoutState;
            layoutState5.mExtraFillSpace = endPadding;
            layoutState5.mCurrentPosition += layoutState5.mItemDirection;
            linearLayoutManager.fill(recycler2, layoutState5, state2, false);
            LayoutState layoutState6 = linearLayoutManager.mLayoutState;
            i4 = layoutState6.mOffset;
            int i16 = layoutState6.mAvailable;
            if (i16 > 0) {
                linearLayoutManager.updateLayoutStateToFillStart(i14, i5);
                LayoutState layoutState7 = linearLayoutManager.mLayoutState;
                layoutState7.mExtraFillSpace = i16;
                linearLayoutManager.fill(recycler2, layoutState7, state2, false);
                i5 = linearLayoutManager.mLayoutState.mOffset;
            }
        } else {
            linearLayoutManager.updateLayoutStateToFillEnd(anchorInfo.mPosition, anchorInfo.mCoordinate);
            LayoutState layoutState8 = linearLayoutManager.mLayoutState;
            layoutState8.mExtraFillSpace = endPadding;
            linearLayoutManager.fill(recycler2, layoutState8, state2, false);
            LayoutState layoutState9 = linearLayoutManager.mLayoutState;
            i4 = layoutState9.mOffset;
            int i17 = layoutState9.mCurrentPosition;
            int i18 = layoutState9.mAvailable;
            if (i18 > 0) {
                startAfterPadding2 += i18;
            }
            linearLayoutManager.updateLayoutStateToFillStart(anchorInfo.mPosition, anchorInfo.mCoordinate);
            LayoutState layoutState10 = linearLayoutManager.mLayoutState;
            layoutState10.mExtraFillSpace = startAfterPadding2;
            layoutState10.mCurrentPosition += layoutState10.mItemDirection;
            linearLayoutManager.fill(recycler2, layoutState10, state2, false);
            LayoutState layoutState11 = linearLayoutManager.mLayoutState;
            i5 = layoutState11.mOffset;
            int i19 = layoutState11.mAvailable;
            if (i19 > 0) {
                linearLayoutManager.updateLayoutStateToFillEnd(i17, i4);
                LayoutState layoutState12 = linearLayoutManager.mLayoutState;
                layoutState12.mExtraFillSpace = i19;
                linearLayoutManager.fill(recycler2, layoutState12, state2, false);
                i4 = linearLayoutManager.mLayoutState.mOffset;
            }
        }
        if (linearLayoutManager.getChildCount() > 0) {
            if (linearLayoutManager.mShouldReverseLayout ^ linearLayoutManager.mStackFromEnd) {
                int fixLayoutEndGap2 = linearLayoutManager.fixLayoutEndGap(i4, recycler2, state2, true);
                i6 = i5 + fixLayoutEndGap2;
                i7 = i4 + fixLayoutEndGap2;
                fixLayoutEndGap = linearLayoutManager.fixLayoutStartGap(i6, recycler2, state2, false);
            } else {
                int fixLayoutStartGap = linearLayoutManager.fixLayoutStartGap(i5, recycler2, state2, true);
                i6 = i5 + fixLayoutStartGap;
                i7 = i4 + fixLayoutStartGap;
                fixLayoutEndGap = linearLayoutManager.fixLayoutEndGap(i7, recycler2, state2, false);
            }
            i5 = i6 + fixLayoutEndGap;
            i4 = i7 + fixLayoutEndGap;
        }
        if (state2.mRunPredictiveAnimations && linearLayoutManager.getChildCount() != 0 && !state2.mInPreLayout && linearLayoutManager.supportsPredictiveItemAnimations()) {
            List list2 = recycler2.mUnmodifiableAttachedScrap;
            int size = list2.size();
            int position = RecyclerView.LayoutManager.getPosition(linearLayoutManager.getChildAt(0));
            int i20 = 0;
            int i21 = 0;
            for (int i22 = 0; i22 < size; i22++) {
                RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) list2.get(i22);
                boolean isRemoved = viewHolder.isRemoved();
                View view3 = viewHolder.itemView;
                if (!isRemoved) {
                    if (viewHolder.getLayoutPosition() < position) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4 != linearLayoutManager.mShouldReverseLayout) {
                        i20 += linearLayoutManager.mOrientationHelper.getDecoratedMeasurement(view3);
                    } else {
                        i21 += linearLayoutManager.mOrientationHelper.getDecoratedMeasurement(view3);
                    }
                }
            }
            linearLayoutManager.mLayoutState.mScrapList = list2;
            if (i20 > 0) {
                linearLayoutManager.updateLayoutStateToFillStart(RecyclerView.LayoutManager.getPosition(linearLayoutManager.getChildClosestToStart$1()), i5);
                LayoutState layoutState13 = linearLayoutManager.mLayoutState;
                layoutState13.mExtraFillSpace = i20;
                layoutState13.mAvailable = 0;
                layoutState13.assignPositionFromScrapList(null);
                linearLayoutManager.fill(recycler2, linearLayoutManager.mLayoutState, state2, false);
            }
            if (i21 > 0) {
                linearLayoutManager.updateLayoutStateToFillEnd(RecyclerView.LayoutManager.getPosition(linearLayoutManager.getChildClosestToEnd$1()), i4);
                LayoutState layoutState14 = linearLayoutManager.mLayoutState;
                layoutState14.mExtraFillSpace = i21;
                layoutState14.mAvailable = 0;
                list = null;
                layoutState14.assignPositionFromScrapList(null);
                linearLayoutManager.fill(recycler2, linearLayoutManager.mLayoutState, state2, false);
            } else {
                list = null;
            }
            linearLayoutManager.mLayoutState.mScrapList = list;
        }
        if (!state2.mInPreLayout) {
            EmojiCompat.Config config2 = linearLayoutManager.mOrientationHelper;
            config2.mMetadataLoadStrategy = config2.getTotalSpace();
        } else {
            anchorInfo.reset();
        }
        linearLayoutManager.mLastStackFromEnd = linearLayoutManager.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo.reset();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.mPendingSavedState = (SavedState) parcelable;
            requestLayout();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.os.Parcelable, androidx.recyclerview.widget.LinearLayoutManager$SavedState, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.os.Parcelable, androidx.recyclerview.widget.LinearLayoutManager$SavedState, java.lang.Object] */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            ?? obj = new Object();
            obj.mAnchorPosition = savedState.mAnchorPosition;
            obj.mAnchorOffset = savedState.mAnchorOffset;
            obj.mAnchorLayoutFromEnd = savedState.mAnchorLayoutFromEnd;
            return obj;
        }
        ?? obj2 = new Object();
        if (getChildCount() > 0) {
            ensureLayoutState();
            boolean z = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
            obj2.mAnchorLayoutFromEnd = z;
            if (z) {
                View childClosestToEnd$1 = getChildClosestToEnd$1();
                obj2.mAnchorOffset = this.mOrientationHelper.getEndAfterPadding() - this.mOrientationHelper.getDecoratedEnd(childClosestToEnd$1);
                obj2.mAnchorPosition = RecyclerView.LayoutManager.getPosition(childClosestToEnd$1);
                return obj2;
            }
            View childClosestToStart$1 = getChildClosestToStart$1();
            obj2.mAnchorPosition = RecyclerView.LayoutManager.getPosition(childClosestToStart$1);
            obj2.mAnchorOffset = this.mOrientationHelper.getDecoratedStart(childClosestToStart$1) - this.mOrientationHelper.getStartAfterPadding();
            return obj2;
        }
        obj2.mAnchorPosition = -1;
        return obj2;
    }

    public final void recycleByLayoutState(RecyclerView.Recycler recycler, LayoutState layoutState) {
        if (layoutState.mRecycle && !layoutState.mInfinite) {
            int i = layoutState.mScrollingOffset;
            int i2 = layoutState.mNoRecycleSpace;
            if (layoutState.mLayoutDirection == -1) {
                int childCount = getChildCount();
                if (i >= 0) {
                    int end = (this.mOrientationHelper.getEnd() - i) + i2;
                    if (this.mShouldReverseLayout) {
                        for (int i3 = 0; i3 < childCount; i3++) {
                            View childAt = getChildAt(i3);
                            if (this.mOrientationHelper.getDecoratedStart(childAt) < end || this.mOrientationHelper.getTransformedStartWithDecoration(childAt) < end) {
                                recycleChildren(recycler, 0, i3);
                                return;
                            }
                        }
                        return;
                    }
                    int i4 = childCount - 1;
                    for (int i5 = i4; i5 >= 0; i5--) {
                        View childAt2 = getChildAt(i5);
                        if (this.mOrientationHelper.getDecoratedStart(childAt2) < end || this.mOrientationHelper.getTransformedStartWithDecoration(childAt2) < end) {
                            recycleChildren(recycler, i4, i5);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (i >= 0) {
                int i6 = i - i2;
                int childCount2 = getChildCount();
                if (this.mShouldReverseLayout) {
                    int i7 = childCount2 - 1;
                    for (int i8 = i7; i8 >= 0; i8--) {
                        View childAt3 = getChildAt(i8);
                        if (this.mOrientationHelper.getDecoratedEnd(childAt3) > i6 || this.mOrientationHelper.getTransformedEndWithDecoration(childAt3) > i6) {
                            recycleChildren(recycler, i7, i8);
                            return;
                        }
                    }
                    return;
                }
                for (int i9 = 0; i9 < childCount2; i9++) {
                    View childAt4 = getChildAt(i9);
                    if (this.mOrientationHelper.getDecoratedEnd(childAt4) > i6 || this.mOrientationHelper.getTransformedEndWithDecoration(childAt4) > i6) {
                        recycleChildren(recycler, 0, i9);
                        return;
                    }
                }
            }
        }
    }

    public final void recycleChildren(RecyclerView.Recycler recycler, int i, int i2) {
        if (i != i2) {
            if (i2 > i) {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    View childAt = getChildAt(i3);
                    removeViewAt(i3);
                    recycler.recycleView(childAt);
                }
                return;
            }
            while (i > i2) {
                View childAt2 = getChildAt(i);
                removeViewAt(i);
                recycler.recycleView(childAt2);
                i--;
            }
        }
    }

    public final void resolveShouldLayoutReverse() {
        if (this.mOrientation != 1 && isLayoutRTL()) {
            this.mShouldReverseLayout = !this.mReverseLayout;
        } else {
            this.mShouldReverseLayout = this.mReverseLayout;
        }
    }

    public final int scrollBy$1(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i2;
        if (getChildCount() != 0 && i != 0) {
            ensureLayoutState();
            this.mLayoutState.mRecycle = true;
            if (i > 0) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            int abs = Math.abs(i);
            updateLayoutState(i2, abs, true, state);
            LayoutState layoutState = this.mLayoutState;
            int fill = fill(recycler, layoutState, state, false) + layoutState.mScrollingOffset;
            if (fill >= 0) {
                if (abs > fill) {
                    i = i2 * fill;
                }
                this.mOrientationHelper.offsetChildren(-i);
                this.mLayoutState.mLastScrollDelta = i;
                return i;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.mOrientation == 1) {
            return 0;
        }
        return scrollBy$1(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        this.mPendingScrollPosition = i;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.mAnchorPosition = -1;
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.mOrientation == 0) {
            return 0;
        }
        return scrollBy$1(i, recycler, state);
    }

    public final void setOrientation(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(Fragment$$ExternalSyntheticOutline0.m("invalid orientation:", i));
        }
        assertNotInLayoutOrScroll(null);
        if (i == this.mOrientation && this.mOrientationHelper != null) {
            return;
        }
        EmojiCompat.Config createOrientationHelper = EmojiCompat.Config.createOrientationHelper(this, i);
        this.mOrientationHelper = createOrientationHelper;
        this.mAnchorInfo.mOrientationHelper = createOrientationHelper;
        this.mOrientation = i;
        requestLayout();
    }

    public void setStackFromEnd(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.mStackFromEnd == z) {
            return;
        }
        this.mStackFromEnd = z;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean shouldMeasureTwice() {
        if (this.mHeightMode != 1073741824 && this.mWidthMode != 1073741824) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                ViewGroup.LayoutParams layoutParams = getChildAt(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.mTargetPosition = i;
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        if (this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd) {
            return true;
        }
        return false;
    }

    public final void updateLayoutState(int i, int i2, boolean z, RecyclerView.State state) {
        boolean z2;
        int i3;
        int startAfterPadding;
        LayoutState layoutState = this.mLayoutState;
        boolean z3 = false;
        int i4 = 1;
        if (this.mOrientationHelper.getMode() == 0 && this.mOrientationHelper.getEnd() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        layoutState.mInfinite = z2;
        this.mLayoutState.mLayoutDirection = i;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(state, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        if (i == 1) {
            z3 = true;
        }
        LayoutState layoutState2 = this.mLayoutState;
        if (z3) {
            i3 = max2;
        } else {
            i3 = max;
        }
        layoutState2.mExtraFillSpace = i3;
        if (!z3) {
            max = max2;
        }
        layoutState2.mNoRecycleSpace = max;
        if (z3) {
            layoutState2.mExtraFillSpace = this.mOrientationHelper.getEndPadding() + i3;
            View childClosestToEnd$1 = getChildClosestToEnd$1();
            LayoutState layoutState3 = this.mLayoutState;
            if (this.mShouldReverseLayout) {
                i4 = -1;
            }
            layoutState3.mItemDirection = i4;
            int position = RecyclerView.LayoutManager.getPosition(childClosestToEnd$1);
            LayoutState layoutState4 = this.mLayoutState;
            layoutState3.mCurrentPosition = position + layoutState4.mItemDirection;
            layoutState4.mOffset = this.mOrientationHelper.getDecoratedEnd(childClosestToEnd$1);
            startAfterPadding = this.mOrientationHelper.getDecoratedEnd(childClosestToEnd$1) - this.mOrientationHelper.getEndAfterPadding();
        } else {
            View childClosestToStart$1 = getChildClosestToStart$1();
            LayoutState layoutState5 = this.mLayoutState;
            layoutState5.mExtraFillSpace = this.mOrientationHelper.getStartAfterPadding() + layoutState5.mExtraFillSpace;
            LayoutState layoutState6 = this.mLayoutState;
            if (!this.mShouldReverseLayout) {
                i4 = -1;
            }
            layoutState6.mItemDirection = i4;
            int position2 = RecyclerView.LayoutManager.getPosition(childClosestToStart$1);
            LayoutState layoutState7 = this.mLayoutState;
            layoutState6.mCurrentPosition = position2 + layoutState7.mItemDirection;
            layoutState7.mOffset = this.mOrientationHelper.getDecoratedStart(childClosestToStart$1);
            startAfterPadding = (-this.mOrientationHelper.getDecoratedStart(childClosestToStart$1)) + this.mOrientationHelper.getStartAfterPadding();
        }
        LayoutState layoutState8 = this.mLayoutState;
        layoutState8.mAvailable = i2;
        if (z) {
            layoutState8.mAvailable = i2 - startAfterPadding;
        }
        layoutState8.mScrollingOffset = startAfterPadding;
    }

    public final void updateLayoutStateToFillEnd(int i, int i2) {
        int i3;
        this.mLayoutState.mAvailable = this.mOrientationHelper.getEndAfterPadding() - i2;
        LayoutState layoutState = this.mLayoutState;
        if (this.mShouldReverseLayout) {
            i3 = -1;
        } else {
            i3 = 1;
        }
        layoutState.mItemDirection = i3;
        layoutState.mCurrentPosition = i;
        layoutState.mLayoutDirection = 1;
        layoutState.mOffset = i2;
        layoutState.mScrollingOffset = Integer.MIN_VALUE;
    }

    public final void updateLayoutStateToFillStart(int i, int i2) {
        int i3;
        this.mLayoutState.mAvailable = i2 - this.mOrientationHelper.getStartAfterPadding();
        LayoutState layoutState = this.mLayoutState;
        layoutState.mCurrentPosition = i;
        if (this.mShouldReverseLayout) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        layoutState.mItemDirection = i3;
        layoutState.mLayoutDirection = -1;
        layoutState.mOffset = i2;
        layoutState.mScrollingOffset = Integer.MIN_VALUE;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult, java.lang.Object] */
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new AnchorInfo();
        this.mLayoutChunkResult = new Object();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i, i2);
        setOrientation(properties.orientation);
        boolean z = properties.reverseLayout;
        assertNotInLayoutOrScroll(null);
        if (z != this.mReverseLayout) {
            this.mReverseLayout = z;
            requestLayout();
        }
        setStackFromEnd(properties.stackFromEnd);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onDetachedFromWindow(RecyclerView recyclerView) {
    }

    public void onAnchorReady(RecyclerView.Recycler recycler, RecyclerView.State state, AnchorInfo anchorInfo, int i) {
    }
}
