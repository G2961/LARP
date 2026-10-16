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
import androidx.collection.LruCache;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.emoji2.text.EmojiCompat;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentState;
import androidx.lifecycle.LiveData$1;
import androidx.recyclerview.widget.RecyclerView;
import com.portal.wg.lite.crypto.KeyPair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.LayoutManager implements RecyclerView$SmoothScroller$ScrollVectorProvider {
    public final AnchorInfo mAnchorInfo;
    public final LiveData$1 mCheckForGapsRunnable;
    public final int mGapStrategy;
    public boolean mLastLayoutFromEnd;
    public boolean mLastLayoutRTL;
    public final LayoutState mLayoutState;
    public final KeyPair mLazySpanLookup;
    public final int mOrientation;
    public SavedState mPendingSavedState;
    public int[] mPrefetchDistances;
    public final EmojiCompat.Config mPrimaryOrientation;
    public final BitSet mRemainingSpans;
    public boolean mReverseLayout;
    public final EmojiCompat.Config mSecondaryOrientation;
    public int mSizePerSpan;
    public final boolean mSmoothScrollbarEnabled;
    public final int mSpanCount;
    public final LruCache[] mSpans;
    public final Rect mTmpRect;
    public boolean mShouldReverseLayout = false;
    public int mPendingScrollPosition = -1;
    public int mPendingScrollPositionOffset = Integer.MIN_VALUE;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class AnchorInfo {
        public boolean mInvalidateOffsets;
        public boolean mLayoutFromEnd;
        public int mOffset;
        public int mPosition;
        public int[] mSpanReferenceLines;
        public boolean mValid;

        public AnchorInfo() {
            reset();
        }

        public final void reset() {
            this.mPosition = -1;
            this.mOffset = Integer.MIN_VALUE;
            this.mLayoutFromEnd = false;
            this.mInvalidateOffsets = false;
            this.mValid = false;
            int[] iArr = this.mSpanReferenceLines;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class LayoutParams extends RecyclerView.LayoutParams {
        public LruCache mSpan;
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class SavedState implements Parcelable {
        public static final Parcelable.Creator CREATOR = new FragmentState.AnonymousClass1(19);
        public boolean mAnchorLayoutFromEnd;
        public int mAnchorPosition;
        public ArrayList mFullSpanItems;
        public boolean mLastLayoutRTL;
        public boolean mReverseLayout;
        public int[] mSpanLookup;
        public int mSpanLookupSize;
        public int[] mSpanOffsets;
        public int mSpanOffsetsSize;
        public int mVisibleAnchorPosition;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.mAnchorPosition);
            parcel.writeInt(this.mVisibleAnchorPosition);
            parcel.writeInt(this.mSpanOffsetsSize);
            if (this.mSpanOffsetsSize > 0) {
                parcel.writeIntArray(this.mSpanOffsets);
            }
            parcel.writeInt(this.mSpanLookupSize);
            if (this.mSpanLookupSize > 0) {
                parcel.writeIntArray(this.mSpanLookup);
            }
            parcel.writeInt(this.mReverseLayout ? 1 : 0);
            parcel.writeInt(this.mAnchorLayoutFromEnd ? 1 : 0);
            parcel.writeInt(this.mLastLayoutRTL ? 1 : 0);
            parcel.writeList(this.mFullSpanItems);
        }
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [androidx.recyclerview.widget.LayoutState, java.lang.Object] */
    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.mSpanCount = -1;
        this.mReverseLayout = false;
        KeyPair keyPair = new KeyPair(15, false);
        this.mLazySpanLookup = keyPair;
        this.mGapStrategy = 2;
        this.mTmpRect = new Rect();
        this.mAnchorInfo = new AnchorInfo();
        this.mSmoothScrollbarEnabled = true;
        this.mCheckForGapsRunnable = new LiveData$1(17, this);
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i, i2);
        int i3 = properties.orientation;
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        assertNotInLayoutOrScroll(null);
        if (i3 != this.mOrientation) {
            this.mOrientation = i3;
            EmojiCompat.Config config = this.mPrimaryOrientation;
            this.mPrimaryOrientation = this.mSecondaryOrientation;
            this.mSecondaryOrientation = config;
            requestLayout();
        }
        int i4 = properties.spanCount;
        assertNotInLayoutOrScroll(null);
        if (i4 != this.mSpanCount) {
            int[] iArr = (int[]) keyPair.privateKey;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            keyPair.publicKey = null;
            requestLayout();
            this.mSpanCount = i4;
            this.mRemainingSpans = new BitSet(this.mSpanCount);
            this.mSpans = new LruCache[this.mSpanCount];
            for (int i5 = 0; i5 < this.mSpanCount; i5++) {
                this.mSpans[i5] = new LruCache(this, i5);
            }
            requestLayout();
        }
        boolean z = properties.reverseLayout;
        assertNotInLayoutOrScroll(null);
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && savedState.mReverseLayout != z) {
            savedState.mReverseLayout = z;
        }
        this.mReverseLayout = z;
        requestLayout();
        ?? obj = new Object();
        obj.mRecycle = true;
        obj.mStartLine = 0;
        obj.mEndLine = 0;
        this.mLayoutState = obj;
        this.mPrimaryOrientation = EmojiCompat.Config.createOrientationHelper(this, this.mOrientation);
        this.mSecondaryOrientation = EmojiCompat.Config.createOrientationHelper(this, 1 - this.mOrientation);
    }

    public static int updateSpecWithExtra(int i, int i2, int i3) {
        int mode;
        if ((i2 == 0 && i3 == 0) || ((mode = View.MeasureSpec.getMode(i)) != Integer.MIN_VALUE && mode != 1073741824)) {
            return i;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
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

    public final boolean checkForGaps() {
        int firstChildPosition;
        if (getChildCount() != 0 && this.mGapStrategy != 0 && this.mIsAttachedToWindow) {
            if (this.mShouldReverseLayout) {
                firstChildPosition = getLastChildPosition();
                getFirstChildPosition();
            } else {
                firstChildPosition = getFirstChildPosition();
                getLastChildPosition();
            }
            if (firstChildPosition == 0 && hasGapsToFix() != null) {
                KeyPair keyPair = this.mLazySpanLookup;
                int[] iArr = (int[]) keyPair.privateKey;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                keyPair.publicKey = null;
                this.mRequestedSimpleAnimations = true;
                requestLayout();
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.State state, CircularArray circularArray) {
        LayoutState layoutState;
        int endLine;
        int i3;
        if (this.mOrientation != 0) {
            i = i2;
        }
        if (getChildCount() != 0 && i != 0) {
            prepareLayoutStateForDelta(i, state);
            int[] iArr = this.mPrefetchDistances;
            if (iArr == null || iArr.length < this.mSpanCount) {
                this.mPrefetchDistances = new int[this.mSpanCount];
            }
            int i4 = 0;
            int i5 = 0;
            while (true) {
                int i6 = this.mSpanCount;
                layoutState = this.mLayoutState;
                if (i4 >= i6) {
                    break;
                }
                if (layoutState.mItemDirection == -1) {
                    endLine = layoutState.mStartLine;
                    i3 = this.mSpans[i4].getStartLine(endLine);
                } else {
                    endLine = this.mSpans[i4].getEndLine(layoutState.mEndLine);
                    i3 = layoutState.mEndLine;
                }
                int i7 = endLine - i3;
                if (i7 >= 0) {
                    this.mPrefetchDistances[i5] = i7;
                    i5++;
                }
                i4++;
            }
            Arrays.sort(this.mPrefetchDistances, 0, i5);
            for (int i8 = 0; i8 < i5; i8++) {
                int i9 = layoutState.mCurrentPosition;
                if (i9 >= 0 && i9 < state.getItemCount()) {
                    circularArray.addPosition(layoutState.mCurrentPosition, this.mPrefetchDistances[i8]);
                    layoutState.mCurrentPosition += layoutState.mItemDirection;
                } else {
                    return;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z = !this.mSmoothScrollbarEnabled;
        return FragmentKt.computeScrollExtent(state, this.mPrimaryOrientation, findFirstVisibleItemClosestToStart(z), findFirstVisibleItemClosestToEnd(z), this, this.mSmoothScrollbarEnabled);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset$1(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollRange(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z = !this.mSmoothScrollbarEnabled;
        return FragmentKt.computeScrollRange(state, this.mPrimaryOrientation, findFirstVisibleItemClosestToStart(z), findFirstVisibleItemClosestToEnd(z), this, this.mSmoothScrollbarEnabled);
    }

    public final int computeScrollOffset$1(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z = !this.mSmoothScrollbarEnabled;
        return FragmentKt.computeScrollOffset(state, this.mPrimaryOrientation, findFirstVisibleItemClosestToStart(z), findFirstVisibleItemClosestToEnd(z), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0019, code lost:
    
        if (r4 != r3.mShouldReverseLayout) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r3.mShouldReverseLayout != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000c, code lost:
    
        r1 = 1;
     */
    @Override // androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PointF computeScrollVectorForPosition(int i) {
        boolean z;
        int i2 = -1;
        if (getChildCount() != 0) {
            if (i < getFirstChildPosition()) {
                z = true;
            } else {
                z = false;
            }
        }
        PointF pointF = new PointF();
        if (i2 == 0) {
            return null;
        }
        if (this.mOrientation == 0) {
            pointF.x = i2;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = i2;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z = !this.mSmoothScrollbarEnabled;
        return FragmentKt.computeScrollExtent(state, this.mPrimaryOrientation, findFirstVisibleItemClosestToStart(z), findFirstVisibleItemClosestToEnd(z), this, this.mSmoothScrollbarEnabled);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset$1(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollRange(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z = !this.mSmoothScrollbarEnabled;
        return FragmentKt.computeScrollRange(state, this.mPrimaryOrientation, findFirstVisibleItemClosestToStart(z), findFirstVisibleItemClosestToEnd(z), this, this.mSmoothScrollbarEnabled);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x026e, code lost:
    
        recycle(r20, r3);
     */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v3, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int fill(RecyclerView.Recycler recycler, LayoutState layoutState, RecyclerView.State state) {
        int i;
        int startAfterPadding;
        int maxEnd;
        int i2;
        LruCache lruCache;
        ?? r8;
        int startLine;
        int decoratedMeasurement;
        int startAfterPadding2;
        int decoratedMeasurement2;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        int i7 = 1;
        this.mRemainingSpans.set(0, this.mSpanCount, true);
        LayoutState layoutState2 = this.mLayoutState;
        if (layoutState2.mInfinite) {
            if (layoutState.mLayoutDirection == 1) {
                i = Integer.MAX_VALUE;
            } else {
                i = Integer.MIN_VALUE;
            }
        } else if (layoutState.mLayoutDirection == 1) {
            i = layoutState.mEndLine + layoutState.mAvailable;
        } else {
            i = layoutState.mStartLine - layoutState.mAvailable;
        }
        int i8 = layoutState.mLayoutDirection;
        for (int i9 = 0; i9 < this.mSpanCount; i9++) {
            if (!((ArrayList) this.mSpans[i9].map).isEmpty()) {
                updateRemainingSpans(this.mSpans[i9], i8, i);
            }
        }
        if (this.mShouldReverseLayout) {
            startAfterPadding = this.mPrimaryOrientation.getEndAfterPadding();
        } else {
            startAfterPadding = this.mPrimaryOrientation.getStartAfterPadding();
        }
        boolean z = false;
        while (true) {
            int i10 = layoutState.mCurrentPosition;
            if (i10 < 0 || i10 >= state.getItemCount() || (!layoutState2.mInfinite && this.mRemainingSpans.isEmpty())) {
                break;
            }
            View view = recycler.tryGetViewHolderForPositionByDeadline(layoutState.mCurrentPosition, Long.MAX_VALUE).itemView;
            layoutState.mCurrentPosition += layoutState.mItemDirection;
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int layoutPosition = layoutParams.mViewHolder.getLayoutPosition();
            KeyPair keyPair = this.mLazySpanLookup;
            int[] iArr = (int[]) keyPair.privateKey;
            if (iArr != null && layoutPosition < iArr.length) {
                i2 = iArr[layoutPosition];
            } else {
                i2 = -1;
            }
            if (i2 == -1) {
                if (preferLastSpan(layoutState.mLayoutDirection)) {
                    i5 = this.mSpanCount - i7;
                    i4 = -1;
                    i3 = -1;
                } else {
                    i3 = i7;
                    i4 = this.mSpanCount;
                    i5 = i6;
                }
                LruCache lruCache2 = null;
                if (layoutState.mLayoutDirection == i7) {
                    int startAfterPadding3 = this.mPrimaryOrientation.getStartAfterPadding();
                    int i11 = Integer.MAX_VALUE;
                    while (i5 != i4) {
                        LruCache lruCache3 = this.mSpans[i5];
                        int endLine = lruCache3.getEndLine(startAfterPadding3);
                        if (endLine < i11) {
                            i11 = endLine;
                            lruCache2 = lruCache3;
                        }
                        i5 += i3;
                    }
                } else {
                    int endAfterPadding = this.mPrimaryOrientation.getEndAfterPadding();
                    int i12 = Integer.MIN_VALUE;
                    while (i5 != i4) {
                        LruCache lruCache4 = this.mSpans[i5];
                        int startLine2 = lruCache4.getStartLine(endAfterPadding);
                        if (startLine2 > i12) {
                            lruCache2 = lruCache4;
                            i12 = startLine2;
                        }
                        i5 += i3;
                    }
                }
                lruCache = lruCache2;
                keyPair.ensureSize(layoutPosition);
                ((int[]) keyPair.privateKey)[layoutPosition] = lruCache.missCount;
            } else {
                lruCache = this.mSpans[i2];
            }
            layoutParams.mSpan = lruCache;
            if (layoutState.mLayoutDirection == 1) {
                r8 = 0;
                addViewInt(view, -1, false);
            } else {
                r8 = 0;
                addViewInt(view, 0, false);
            }
            if (this.mOrientation == 1) {
                measureChildWithDecorationsAndMargin$1(view, RecyclerView.LayoutManager.getChildMeasureSpec(this.mSizePerSpan, this.mWidthMode, r8, ((ViewGroup.MarginLayoutParams) layoutParams).width, r8), RecyclerView.LayoutManager.getChildMeasureSpec(this.mHeight, this.mHeightMode, getPaddingBottom() + getPaddingTop(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true));
            } else {
                measureChildWithDecorationsAndMargin$1(view, RecyclerView.LayoutManager.getChildMeasureSpec(this.mWidth, this.mWidthMode, getPaddingRight() + getPaddingLeft(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), RecyclerView.LayoutManager.getChildMeasureSpec(this.mSizePerSpan, this.mHeightMode, 0, ((ViewGroup.MarginLayoutParams) layoutParams).height, false));
            }
            if (layoutState.mLayoutDirection == 1) {
                decoratedMeasurement = lruCache.getEndLine(startAfterPadding);
                startLine = this.mPrimaryOrientation.getDecoratedMeasurement(view) + decoratedMeasurement;
            } else {
                startLine = lruCache.getStartLine(startAfterPadding);
                decoratedMeasurement = startLine - this.mPrimaryOrientation.getDecoratedMeasurement(view);
            }
            if (layoutState.mLayoutDirection == 1) {
                LruCache lruCache5 = layoutParams.mSpan;
                lruCache5.getClass();
                LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
                layoutParams2.mSpan = lruCache5;
                ArrayList arrayList = (ArrayList) lruCache5.map;
                arrayList.add(view);
                lruCache5.size = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    lruCache5.maxSize = Integer.MIN_VALUE;
                }
                if (layoutParams2.mViewHolder.isRemoved() || layoutParams2.mViewHolder.isUpdated()) {
                    lruCache5.hitCount = ((StaggeredGridLayoutManager) lruCache5.lock).mPrimaryOrientation.getDecoratedMeasurement(view) + lruCache5.hitCount;
                }
            } else {
                LruCache lruCache6 = layoutParams.mSpan;
                lruCache6.getClass();
                LayoutParams layoutParams3 = (LayoutParams) view.getLayoutParams();
                layoutParams3.mSpan = lruCache6;
                ArrayList arrayList2 = (ArrayList) lruCache6.map;
                arrayList2.add(0, view);
                lruCache6.maxSize = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    lruCache6.size = Integer.MIN_VALUE;
                }
                if (layoutParams3.mViewHolder.isRemoved() || layoutParams3.mViewHolder.isUpdated()) {
                    lruCache6.hitCount = ((StaggeredGridLayoutManager) lruCache6.lock).mPrimaryOrientation.getDecoratedMeasurement(view) + lruCache6.hitCount;
                }
            }
            if (isLayoutRTL() && this.mOrientation == 1) {
                decoratedMeasurement2 = this.mSecondaryOrientation.getEndAfterPadding() - (((this.mSpanCount - 1) - lruCache.missCount) * this.mSizePerSpan);
                startAfterPadding2 = decoratedMeasurement2 - this.mSecondaryOrientation.getDecoratedMeasurement(view);
            } else {
                startAfterPadding2 = this.mSecondaryOrientation.getStartAfterPadding() + (lruCache.missCount * this.mSizePerSpan);
                decoratedMeasurement2 = this.mSecondaryOrientation.getDecoratedMeasurement(view) + startAfterPadding2;
            }
            if (this.mOrientation == 1) {
                RecyclerView.LayoutManager.layoutDecoratedWithMargins(view, startAfterPadding2, decoratedMeasurement, decoratedMeasurement2, startLine);
            } else {
                RecyclerView.LayoutManager.layoutDecoratedWithMargins(view, decoratedMeasurement, startAfterPadding2, startLine, decoratedMeasurement2);
            }
            updateRemainingSpans(lruCache, layoutState2.mLayoutDirection, i);
            recycle(recycler, layoutState2);
            if (layoutState2.mStopInFocusable && view.hasFocusable()) {
                this.mRemainingSpans.set(lruCache.missCount, false);
            }
            i7 = 1;
            z = true;
            i6 = 0;
        }
        if (layoutState2.mLayoutDirection == -1) {
            maxEnd = this.mPrimaryOrientation.getStartAfterPadding() - getMinStart(this.mPrimaryOrientation.getStartAfterPadding());
        } else {
            maxEnd = getMaxEnd(this.mPrimaryOrientation.getEndAfterPadding()) - this.mPrimaryOrientation.getEndAfterPadding();
        }
        if (maxEnd > 0) {
            return Math.min(layoutState.mAvailable, maxEnd);
        }
        return 0;
    }

    public final View findFirstVisibleItemClosestToEnd(boolean z) {
        int startAfterPadding = this.mPrimaryOrientation.getStartAfterPadding();
        int endAfterPadding = this.mPrimaryOrientation.getEndAfterPadding();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int decoratedStart = this.mPrimaryOrientation.getDecoratedStart(childAt);
            int decoratedEnd = this.mPrimaryOrientation.getDecoratedEnd(childAt);
            if (decoratedEnd > startAfterPadding && decoratedStart < endAfterPadding) {
                if (decoratedEnd > endAfterPadding && z) {
                    if (view == null) {
                        view = childAt;
                    }
                } else {
                    return childAt;
                }
            }
        }
        return view;
    }

    public final View findFirstVisibleItemClosestToStart(boolean z) {
        int startAfterPadding = this.mPrimaryOrientation.getStartAfterPadding();
        int endAfterPadding = this.mPrimaryOrientation.getEndAfterPadding();
        int childCount = getChildCount();
        View view = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int decoratedStart = this.mPrimaryOrientation.getDecoratedStart(childAt);
            if (this.mPrimaryOrientation.getDecoratedEnd(childAt) > startAfterPadding && decoratedStart < endAfterPadding) {
                if (decoratedStart < startAfterPadding && z) {
                    if (view == null) {
                        view = childAt;
                    }
                } else {
                    return childAt;
                }
            }
        }
        return view;
    }

    public final void fixEndGap(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int endAfterPadding;
        int maxEnd = getMaxEnd(Integer.MIN_VALUE);
        if (maxEnd != Integer.MIN_VALUE && (endAfterPadding = this.mPrimaryOrientation.getEndAfterPadding() - maxEnd) > 0) {
            int i = endAfterPadding - (-scrollBy$1(-endAfterPadding, recycler, state));
            if (z && i > 0) {
                this.mPrimaryOrientation.offsetChildren(i);
            }
        }
    }

    public final void fixStartGap(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int startAfterPadding;
        int minStart = getMinStart(Integer.MAX_VALUE);
        if (minStart != Integer.MAX_VALUE && (startAfterPadding = minStart - this.mPrimaryOrientation.getStartAfterPadding()) > 0) {
            int scrollBy$1 = startAfterPadding - scrollBy$1(startAfterPadding, recycler, state);
            if (z && scrollBy$1 > 0) {
                this.mPrimaryOrientation.offsetChildren(-scrollBy$1);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        if (this.mOrientation == 0) {
            return new RecyclerView.LayoutParams(-2, -1);
        }
        return new RecyclerView.LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new RecyclerView.LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int getColumnCountForAccessibility(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.mOrientation == 1) {
            return this.mSpanCount;
        }
        return super.getColumnCountForAccessibility(recycler, state);
    }

    public final int getFirstChildPosition() {
        if (getChildCount() == 0) {
            return 0;
        }
        return RecyclerView.LayoutManager.getPosition(getChildAt(0));
    }

    public final int getLastChildPosition() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return RecyclerView.LayoutManager.getPosition(getChildAt(childCount - 1));
    }

    public final int getMaxEnd(int i) {
        int endLine = this.mSpans[0].getEndLine(i);
        for (int i2 = 1; i2 < this.mSpanCount; i2++) {
            int endLine2 = this.mSpans[i2].getEndLine(i);
            if (endLine2 > endLine) {
                endLine = endLine2;
            }
        }
        return endLine;
    }

    public final int getMinStart(int i) {
        int startLine = this.mSpans[0].getStartLine(i);
        for (int i2 = 1; i2 < this.mSpanCount; i2++) {
            int startLine2 = this.mSpans[i2].getStartLine(i);
            if (startLine2 < startLine) {
                startLine = startLine2;
            }
        }
        return startLine;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int getRowCountForAccessibility(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.mOrientation == 0) {
            return this.mSpanCount;
        }
        return super.getRowCountForAccessibility(recycler, state);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleUpdate(int i, int i2, int i3) {
        int firstChildPosition;
        int i4;
        int i5;
        KeyPair keyPair;
        int[] iArr;
        int lastChildPosition;
        ArrayList arrayList;
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
        int i6;
        if (this.mShouldReverseLayout) {
            firstChildPosition = getLastChildPosition();
        } else {
            firstChildPosition = getFirstChildPosition();
        }
        if (i3 == 8) {
            if (i < i2) {
                i4 = i2 + 1;
            } else {
                i4 = i + 1;
                i5 = i2;
                keyPair = this.mLazySpanLookup;
                iArr = (int[]) keyPair.privateKey;
                if (iArr != null && i5 < iArr.length) {
                    arrayList = (ArrayList) keyPair.publicKey;
                    if (arrayList != null) {
                        if (arrayList != null) {
                            for (int size = arrayList.size() - 1; size >= 0; size--) {
                                staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) keyPair.publicKey).get(size);
                                if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.mPosition == i5) {
                                    break;
                                }
                            }
                        }
                        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = null;
                        if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem != null) {
                            ((ArrayList) keyPair.publicKey).remove(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
                        }
                        int size2 = ((ArrayList) keyPair.publicKey).size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) keyPair.publicKey).get(i7)).mPosition >= i5) {
                                    break;
                                } else {
                                    i7++;
                                }
                            } else {
                                i7 = -1;
                                break;
                            }
                        }
                        if (i7 != -1) {
                            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2 = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) keyPair.publicKey).get(i7);
                            ((ArrayList) keyPair.publicKey).remove(i7);
                            i6 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.mPosition;
                            if (i6 == -1) {
                                int[] iArr2 = (int[]) keyPair.privateKey;
                                Arrays.fill(iArr2, i5, iArr2.length, -1);
                                int length = ((int[]) keyPair.privateKey).length;
                            } else {
                                Arrays.fill((int[]) keyPair.privateKey, i5, i6 + 1, -1);
                            }
                        }
                    }
                    i6 = -1;
                    if (i6 == -1) {
                    }
                }
                if (i3 == 1) {
                    if (i3 != 2) {
                        if (i3 == 8) {
                            keyPair.offsetForRemoval(i, 1);
                            keyPair.offsetForAddition(i2, 1);
                        }
                    } else {
                        keyPair.offsetForRemoval(i, i2);
                    }
                } else {
                    keyPair.offsetForAddition(i, i2);
                }
                if (i4 <= firstChildPosition) {
                    if (this.mShouldReverseLayout) {
                        lastChildPosition = getFirstChildPosition();
                    } else {
                        lastChildPosition = getLastChildPosition();
                    }
                    if (i5 <= lastChildPosition) {
                        requestLayout();
                        return;
                    }
                    return;
                }
                return;
            }
        } else {
            i4 = i + i2;
        }
        i5 = i;
        keyPair = this.mLazySpanLookup;
        iArr = (int[]) keyPair.privateKey;
        if (iArr != null) {
            arrayList = (ArrayList) keyPair.publicKey;
            if (arrayList != null) {
            }
            i6 = -1;
            if (i6 == -1) {
            }
        }
        if (i3 == 1) {
        }
        if (i4 <= firstChildPosition) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x002c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View hasGapsToFix() {
        char c;
        boolean z;
        boolean z2;
        int childCount = getChildCount();
        int i = childCount - 1;
        BitSet bitSet = new BitSet(this.mSpanCount);
        bitSet.set(0, this.mSpanCount, true);
        int i2 = -1;
        if (this.mOrientation == 1 && isLayoutRTL()) {
            c = 1;
        } else {
            c = 65535;
        }
        if (this.mShouldReverseLayout) {
            childCount = -1;
        } else {
            i = 0;
        }
        if (i < childCount) {
            i2 = 1;
        }
        while (i != childCount) {
            View childAt = getChildAt(i);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (bitSet.get(layoutParams.mSpan.missCount)) {
                LruCache lruCache = layoutParams.mSpan;
                if (this.mShouldReverseLayout) {
                    int i3 = lruCache.size;
                    if (i3 == Integer.MIN_VALUE) {
                        lruCache.calculateCachedEnd();
                        i3 = lruCache.size;
                    }
                    if (i3 < this.mPrimaryOrientation.getEndAfterPadding()) {
                        ArrayList arrayList = (ArrayList) lruCache.map;
                        ((LayoutParams) ((View) arrayList.get(arrayList.size() - 1)).getLayoutParams()).getClass();
                        return childAt;
                    }
                } else {
                    int i4 = lruCache.maxSize;
                    ArrayList arrayList2 = (ArrayList) lruCache.map;
                    if (i4 == Integer.MIN_VALUE) {
                        View view = (View) arrayList2.get(0);
                        LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
                        lruCache.maxSize = ((StaggeredGridLayoutManager) lruCache.lock).mPrimaryOrientation.getDecoratedStart(view);
                        layoutParams2.getClass();
                        i4 = lruCache.maxSize;
                    }
                    if (i4 > this.mPrimaryOrientation.getStartAfterPadding()) {
                        ((LayoutParams) ((View) arrayList2.get(0)).getLayoutParams()).getClass();
                        return childAt;
                    }
                }
                bitSet.clear(layoutParams.mSpan.missCount);
            }
            i += i2;
            if (i != childCount) {
                View childAt2 = getChildAt(i);
                if (this.mShouldReverseLayout) {
                    int decoratedEnd = this.mPrimaryOrientation.getDecoratedEnd(childAt);
                    int decoratedEnd2 = this.mPrimaryOrientation.getDecoratedEnd(childAt2);
                    if (decoratedEnd >= decoratedEnd2) {
                        if (decoratedEnd == decoratedEnd2) {
                            if (layoutParams.mSpan.missCount - ((LayoutParams) childAt2.getLayoutParams()).mSpan.missCount >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (c >= 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z == z2) {
                                return childAt;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        return childAt;
                    }
                } else {
                    int decoratedStart = this.mPrimaryOrientation.getDecoratedStart(childAt);
                    int decoratedStart2 = this.mPrimaryOrientation.getDecoratedStart(childAt2);
                    if (decoratedStart <= decoratedStart2) {
                        if (decoratedStart == decoratedStart2) {
                            if (layoutParams.mSpan.missCount - ((LayoutParams) childAt2.getLayoutParams()).mSpan.missCount >= 0) {
                            }
                            if (c >= 0) {
                            }
                            if (z == z2) {
                            }
                        } else {
                            continue;
                        }
                    } else {
                        return childAt;
                    }
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean isAutoMeasureEnabled() {
        if (this.mGapStrategy != 0) {
            return true;
        }
        return false;
    }

    public final boolean isLayoutRTL() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public final void measureChildWithDecorationsAndMargin$1(View view, int i, int i2) {
        RecyclerView recyclerView = this.mRecyclerView;
        Rect rect = this.mTmpRect;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.getItemDecorInsetsForChild(view));
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int updateSpecWithExtra = updateSpecWithExtra(i, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + rect.right);
        int updateSpecWithExtra2 = updateSpecWithExtra(i2, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + rect.bottom);
        if (shouldMeasureChild(view, updateSpecWithExtra, updateSpecWithExtra2, layoutParams)) {
            view.measure(updateSpecWithExtra, updateSpecWithExtra2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void offsetChildrenHorizontal(int i) {
        super.offsetChildrenHorizontal(i);
        for (int i2 = 0; i2 < this.mSpanCount; i2++) {
            LruCache lruCache = this.mSpans[i2];
            int i3 = lruCache.maxSize;
            if (i3 != Integer.MIN_VALUE) {
                lruCache.maxSize = i3 + i;
            }
            int i4 = lruCache.size;
            if (i4 != Integer.MIN_VALUE) {
                lruCache.size = i4 + i;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void offsetChildrenVertical(int i) {
        super.offsetChildrenVertical(i);
        for (int i2 = 0; i2 < this.mSpanCount; i2++) {
            LruCache lruCache = this.mSpans[i2];
            int i3 = lruCache.maxSize;
            if (i3 != Integer.MIN_VALUE) {
                lruCache.maxSize = i3 + i;
            }
            int i4 = lruCache.size;
            if (i4 != Integer.MIN_VALUE) {
                lruCache.size = i4 + i;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onDetachedFromWindow(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.mCheckForGapsRunnable);
        }
        for (int i = 0; i < this.mSpanCount; i++) {
            this.mSpans[i].clear();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x0051, code lost:
    
        if (r8.mOrientation == 1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0057, code lost:
    
        if (r8.mOrientation == 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0063, code lost:
    
        if (isLayoutRTL() == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x006f, code lost:
    
        if (isLayoutRTL() == false) goto L37;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onFocusSearchFailed(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        View view2;
        int i2;
        int firstChildPosition;
        boolean z;
        boolean z2;
        int findLastPartiallyVisibleItemPosition;
        int findLastPartiallyVisibleItemPosition2;
        int findLastPartiallyVisibleItemPosition3;
        if (getChildCount() != 0) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || (view2 = recyclerView.findContainingItemView(view)) == null || ((ArrayList) this.mChildHelper.mProviderToLifecycleContainers).contains(view2)) {
                view2 = null;
            }
            if (view2 != null) {
                resolveShouldLayoutReverse$1();
                if (i != 1) {
                    if (i != 2) {
                        if (i != 17) {
                            if (i != 33) {
                                if (i == 66) {
                                }
                            }
                            i2 = Integer.MIN_VALUE;
                        }
                    } else {
                        if (this.mOrientation != 1) {
                        }
                        i2 = 1;
                    }
                } else {
                    if (this.mOrientation != 1) {
                    }
                    i2 = -1;
                }
                if (i2 != Integer.MIN_VALUE) {
                    LayoutParams layoutParams = (LayoutParams) view2.getLayoutParams();
                    layoutParams.getClass();
                    LruCache lruCache = layoutParams.mSpan;
                    if (i2 == 1) {
                        firstChildPosition = getLastChildPosition();
                    } else {
                        firstChildPosition = getFirstChildPosition();
                    }
                    updateLayoutState(firstChildPosition, state);
                    setLayoutStateDirection(i2);
                    LayoutState layoutState = this.mLayoutState;
                    layoutState.mCurrentPosition = layoutState.mItemDirection + firstChildPosition;
                    layoutState.mAvailable = (int) (this.mPrimaryOrientation.getTotalSpace() * 0.33333334f);
                    layoutState.mStopInFocusable = true;
                    layoutState.mRecycle = false;
                    fill(recycler, layoutState, state);
                    this.mLastLayoutFromEnd = this.mShouldReverseLayout;
                    View focusableViewAfter = lruCache.getFocusableViewAfter(firstChildPosition, i2);
                    if (focusableViewAfter != null && focusableViewAfter != view2) {
                        return focusableViewAfter;
                    }
                    if (preferLastSpan(i2)) {
                        for (int i3 = this.mSpanCount - 1; i3 >= 0; i3--) {
                            View focusableViewAfter2 = this.mSpans[i3].getFocusableViewAfter(firstChildPosition, i2);
                            if (focusableViewAfter2 != null && focusableViewAfter2 != view2) {
                                return focusableViewAfter2;
                            }
                        }
                    } else {
                        for (int i4 = 0; i4 < this.mSpanCount; i4++) {
                            View focusableViewAfter3 = this.mSpans[i4].getFocusableViewAfter(firstChildPosition, i2);
                            if (focusableViewAfter3 != null && focusableViewAfter3 != view2) {
                                return focusableViewAfter3;
                            }
                        }
                    }
                    boolean z3 = !this.mReverseLayout;
                    if (i2 == -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z3 == z) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        findLastPartiallyVisibleItemPosition = lruCache.findFirstPartiallyVisibleItemPosition();
                    } else {
                        findLastPartiallyVisibleItemPosition = lruCache.findLastPartiallyVisibleItemPosition();
                    }
                    View findViewByPosition = findViewByPosition(findLastPartiallyVisibleItemPosition);
                    if (findViewByPosition != null && findViewByPosition != view2) {
                        return findViewByPosition;
                    }
                    if (preferLastSpan(i2)) {
                        for (int i5 = this.mSpanCount - 1; i5 >= 0; i5--) {
                            if (i5 != lruCache.missCount) {
                                if (z2) {
                                    findLastPartiallyVisibleItemPosition3 = this.mSpans[i5].findFirstPartiallyVisibleItemPosition();
                                } else {
                                    findLastPartiallyVisibleItemPosition3 = this.mSpans[i5].findLastPartiallyVisibleItemPosition();
                                }
                                View findViewByPosition2 = findViewByPosition(findLastPartiallyVisibleItemPosition3);
                                if (findViewByPosition2 != null && findViewByPosition2 != view2) {
                                    return findViewByPosition2;
                                }
                            }
                        }
                    } else {
                        for (int i6 = 0; i6 < this.mSpanCount; i6++) {
                            if (z2) {
                                findLastPartiallyVisibleItemPosition2 = this.mSpans[i6].findFirstPartiallyVisibleItemPosition();
                            } else {
                                findLastPartiallyVisibleItemPosition2 = this.mSpans[i6].findLastPartiallyVisibleItemPosition();
                            }
                            View findViewByPosition3 = findViewByPosition(findLastPartiallyVisibleItemPosition2);
                            if (findViewByPosition3 != null && findViewByPosition3 != view2) {
                                return findViewByPosition3;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View findFirstVisibleItemClosestToStart = findFirstVisibleItemClosestToStart(false);
            View findFirstVisibleItemClosestToEnd = findFirstVisibleItemClosestToEnd(false);
            if (findFirstVisibleItemClosestToStart != null && findFirstVisibleItemClosestToEnd != null) {
                int position = RecyclerView.LayoutManager.getPosition(findFirstVisibleItemClosestToStart);
                int position2 = RecyclerView.LayoutManager.getPosition(findFirstVisibleItemClosestToEnd);
                if (position < position2) {
                    accessibilityEvent.setFromIndex(position);
                    accessibilityEvent.setToIndex(position2);
                } else {
                    accessibilityEvent.setFromIndex(position2);
                    accessibilityEvent.setToIndex(position);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onInitializeAccessibilityNodeInfoForItem(RecyclerView.Recycler recycler, RecyclerView.State state, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        int i;
        int i2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            onInitializeAccessibilityNodeInfoForItem(view, accessibilityNodeInfoCompat);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        if (this.mOrientation == 0) {
            LruCache lruCache = layoutParams2.mSpan;
            if (lruCache == null) {
                i2 = -1;
            } else {
                i2 = lruCache.missCount;
            }
            accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(i2, 1, -1, -1, false));
            return;
        }
        LruCache lruCache2 = layoutParams2.mSpan;
        if (lruCache2 == null) {
            i = -1;
        } else {
            i = lruCache2.missCount;
        }
        accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(-1, -1, i, 1, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsAdded(int i, int i2) {
        handleUpdate(i, i2, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsChanged() {
        KeyPair keyPair = this.mLazySpanLookup;
        int[] iArr = (int[]) keyPair.privateKey;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        keyPair.publicKey = null;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsMoved(int i, int i2) {
        handleUpdate(i, i2, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsRemoved(int i, int i2) {
        handleUpdate(i, i2, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsUpdated(int i, int i2) {
        handleUpdate(i, i2, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        onLayoutChildren(recycler, state, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo.reset();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.mPendingSavedState = (SavedState) parcelable;
            requestLayout();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState, android.os.Parcelable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState, android.os.Parcelable, java.lang.Object] */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final Parcelable onSaveInstanceState() {
        int firstChildPosition;
        View findFirstVisibleItemClosestToStart;
        int startLine;
        int startAfterPadding;
        int[] iArr;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            ?? obj = new Object();
            obj.mSpanOffsetsSize = savedState.mSpanOffsetsSize;
            obj.mAnchorPosition = savedState.mAnchorPosition;
            obj.mVisibleAnchorPosition = savedState.mVisibleAnchorPosition;
            obj.mSpanOffsets = savedState.mSpanOffsets;
            obj.mSpanLookupSize = savedState.mSpanLookupSize;
            obj.mSpanLookup = savedState.mSpanLookup;
            obj.mReverseLayout = savedState.mReverseLayout;
            obj.mAnchorLayoutFromEnd = savedState.mAnchorLayoutFromEnd;
            obj.mLastLayoutRTL = savedState.mLastLayoutRTL;
            obj.mFullSpanItems = savedState.mFullSpanItems;
            return obj;
        }
        ?? obj2 = new Object();
        obj2.mReverseLayout = this.mReverseLayout;
        obj2.mAnchorLayoutFromEnd = this.mLastLayoutFromEnd;
        obj2.mLastLayoutRTL = this.mLastLayoutRTL;
        KeyPair keyPair = this.mLazySpanLookup;
        if (keyPair != null && (iArr = (int[]) keyPair.privateKey) != null) {
            obj2.mSpanLookup = iArr;
            obj2.mSpanLookupSize = iArr.length;
            obj2.mFullSpanItems = (ArrayList) keyPair.publicKey;
        } else {
            obj2.mSpanLookupSize = 0;
        }
        int i = -1;
        if (getChildCount() > 0) {
            if (this.mLastLayoutFromEnd) {
                firstChildPosition = getLastChildPosition();
            } else {
                firstChildPosition = getFirstChildPosition();
            }
            obj2.mAnchorPosition = firstChildPosition;
            if (this.mShouldReverseLayout) {
                findFirstVisibleItemClosestToStart = findFirstVisibleItemClosestToEnd(true);
            } else {
                findFirstVisibleItemClosestToStart = findFirstVisibleItemClosestToStart(true);
            }
            if (findFirstVisibleItemClosestToStart != null) {
                i = RecyclerView.LayoutManager.getPosition(findFirstVisibleItemClosestToStart);
            }
            obj2.mVisibleAnchorPosition = i;
            int i2 = this.mSpanCount;
            obj2.mSpanOffsetsSize = i2;
            obj2.mSpanOffsets = new int[i2];
            for (int i3 = 0; i3 < this.mSpanCount; i3++) {
                if (this.mLastLayoutFromEnd) {
                    startLine = this.mSpans[i3].getEndLine(Integer.MIN_VALUE);
                    if (startLine != Integer.MIN_VALUE) {
                        startAfterPadding = this.mPrimaryOrientation.getEndAfterPadding();
                        startLine -= startAfterPadding;
                        obj2.mSpanOffsets[i3] = startLine;
                    } else {
                        obj2.mSpanOffsets[i3] = startLine;
                    }
                } else {
                    startLine = this.mSpans[i3].getStartLine(Integer.MIN_VALUE);
                    if (startLine != Integer.MIN_VALUE) {
                        startAfterPadding = this.mPrimaryOrientation.getStartAfterPadding();
                        startLine -= startAfterPadding;
                        obj2.mSpanOffsets[i3] = startLine;
                    } else {
                        obj2.mSpanOffsets[i3] = startLine;
                    }
                }
            }
            return obj2;
        }
        obj2.mAnchorPosition = -1;
        obj2.mVisibleAnchorPosition = -1;
        obj2.mSpanOffsetsSize = 0;
        return obj2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onScrollStateChanged(int i) {
        if (i == 0) {
            checkForGaps();
        }
    }

    public final boolean preferLastSpan(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.mOrientation == 0) {
            if (i == -1) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 == this.mShouldReverseLayout) {
                return false;
            }
            return true;
        }
        if (i == -1) {
            z = true;
        } else {
            z = false;
        }
        if (z == this.mShouldReverseLayout) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 != isLayoutRTL()) {
            return false;
        }
        return true;
    }

    public final void prepareLayoutStateForDelta(int i, RecyclerView.State state) {
        int firstChildPosition;
        int i2;
        if (i > 0) {
            firstChildPosition = getLastChildPosition();
            i2 = 1;
        } else {
            firstChildPosition = getFirstChildPosition();
            i2 = -1;
        }
        LayoutState layoutState = this.mLayoutState;
        layoutState.mRecycle = true;
        updateLayoutState(firstChildPosition, state);
        setLayoutStateDirection(i2);
        layoutState.mCurrentPosition = firstChildPosition + layoutState.mItemDirection;
        layoutState.mAvailable = Math.abs(i);
    }

    public final void recycle(RecyclerView.Recycler recycler, LayoutState layoutState) {
        int min;
        int min2;
        if (layoutState.mRecycle && !layoutState.mInfinite) {
            if (layoutState.mAvailable == 0) {
                if (layoutState.mLayoutDirection == -1) {
                    recycleFromEnd(recycler, layoutState.mEndLine);
                    return;
                } else {
                    recycleFromStart(recycler, layoutState.mStartLine);
                    return;
                }
            }
            int i = 1;
            if (layoutState.mLayoutDirection == -1) {
                int i2 = layoutState.mStartLine;
                int startLine = this.mSpans[0].getStartLine(i2);
                while (i < this.mSpanCount) {
                    int startLine2 = this.mSpans[i].getStartLine(i2);
                    if (startLine2 > startLine) {
                        startLine = startLine2;
                    }
                    i++;
                }
                int i3 = i2 - startLine;
                if (i3 < 0) {
                    min2 = layoutState.mEndLine;
                } else {
                    min2 = layoutState.mEndLine - Math.min(i3, layoutState.mAvailable);
                }
                recycleFromEnd(recycler, min2);
                return;
            }
            int i4 = layoutState.mEndLine;
            int endLine = this.mSpans[0].getEndLine(i4);
            while (i < this.mSpanCount) {
                int endLine2 = this.mSpans[i].getEndLine(i4);
                if (endLine2 < endLine) {
                    endLine = endLine2;
                }
                i++;
            }
            int i5 = endLine - layoutState.mEndLine;
            if (i5 < 0) {
                min = layoutState.mStartLine;
            } else {
                min = Math.min(i5, layoutState.mAvailable) + layoutState.mStartLine;
            }
            recycleFromStart(recycler, min);
        }
    }

    public final void recycleFromEnd(RecyclerView.Recycler recycler, int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.mPrimaryOrientation.getDecoratedStart(childAt) >= i && this.mPrimaryOrientation.getTransformedStartWithDecoration(childAt) >= i) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                layoutParams.getClass();
                if (((ArrayList) layoutParams.mSpan.map).size() != 1) {
                    LruCache lruCache = layoutParams.mSpan;
                    ArrayList arrayList = (ArrayList) lruCache.map;
                    int size = arrayList.size();
                    View view = (View) arrayList.remove(size - 1);
                    LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
                    layoutParams2.mSpan = null;
                    if (layoutParams2.mViewHolder.isRemoved() || layoutParams2.mViewHolder.isUpdated()) {
                        lruCache.hitCount -= ((StaggeredGridLayoutManager) lruCache.lock).mPrimaryOrientation.getDecoratedMeasurement(view);
                    }
                    if (size == 1) {
                        lruCache.maxSize = Integer.MIN_VALUE;
                    }
                    lruCache.size = Integer.MIN_VALUE;
                    removeAndRecycleView(childAt, recycler);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void recycleFromStart(RecyclerView.Recycler recycler, int i) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.mPrimaryOrientation.getDecoratedEnd(childAt) <= i && this.mPrimaryOrientation.getTransformedEndWithDecoration(childAt) <= i) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                layoutParams.getClass();
                if (((ArrayList) layoutParams.mSpan.map).size() != 1) {
                    LruCache lruCache = layoutParams.mSpan;
                    ArrayList arrayList = (ArrayList) lruCache.map;
                    View view = (View) arrayList.remove(0);
                    LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
                    layoutParams2.mSpan = null;
                    if (arrayList.size() == 0) {
                        lruCache.size = Integer.MIN_VALUE;
                    }
                    if (layoutParams2.mViewHolder.isRemoved() || layoutParams2.mViewHolder.isUpdated()) {
                        lruCache.hitCount -= ((StaggeredGridLayoutManager) lruCache.lock).mPrimaryOrientation.getDecoratedMeasurement(view);
                    }
                    lruCache.maxSize = Integer.MIN_VALUE;
                    removeAndRecycleView(childAt, recycler);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void resolveShouldLayoutReverse$1() {
        if (this.mOrientation != 1 && isLayoutRTL()) {
            this.mShouldReverseLayout = !this.mReverseLayout;
        } else {
            this.mShouldReverseLayout = this.mReverseLayout;
        }
    }

    public final int scrollBy$1(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        prepareLayoutStateForDelta(i, state);
        LayoutState layoutState = this.mLayoutState;
        int fill = fill(recycler, layoutState, state);
        if (layoutState.mAvailable >= fill) {
            if (i < 0) {
                i = -fill;
            } else {
                i = fill;
            }
        }
        this.mPrimaryOrientation.offsetChildren(-i);
        this.mLastLayoutFromEnd = this.mShouldReverseLayout;
        layoutState.mAvailable = 0;
        recycle(recycler, layoutState);
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return scrollBy$1(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && savedState.mAnchorPosition != i) {
            savedState.mSpanOffsets = null;
            savedState.mSpanOffsetsSize = 0;
            savedState.mAnchorPosition = -1;
            savedState.mVisibleAnchorPosition = -1;
        }
        this.mPendingScrollPosition = i;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return scrollBy$1(i, recycler, state);
    }

    public final void setLayoutStateDirection(int i) {
        boolean z;
        LayoutState layoutState = this.mLayoutState;
        layoutState.mLayoutDirection = i;
        boolean z2 = this.mShouldReverseLayout;
        int i2 = 1;
        if (i == -1) {
            z = true;
        } else {
            z = false;
        }
        if (z2 != z) {
            i2 = -1;
        }
        layoutState.mItemDirection = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void setMeasuredDimension(Rect rect, int i, int i2) {
        int chooseSize;
        int chooseSize2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i3 = this.mOrientation;
        int i4 = this.mSpanCount;
        if (i3 == 1) {
            int height = rect.height() + paddingBottom;
            RecyclerView recyclerView = this.mRecyclerView;
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            chooseSize2 = RecyclerView.LayoutManager.chooseSize(i2, height, ViewCompat.Api16Impl.getMinimumHeight(recyclerView));
            chooseSize = RecyclerView.LayoutManager.chooseSize(i, (this.mSizePerSpan * i4) + paddingRight, ViewCompat.Api16Impl.getMinimumWidth(this.mRecyclerView));
        } else {
            int width = rect.width() + paddingRight;
            RecyclerView recyclerView2 = this.mRecyclerView;
            WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
            chooseSize = RecyclerView.LayoutManager.chooseSize(i, width, ViewCompat.Api16Impl.getMinimumWidth(recyclerView2));
            chooseSize2 = RecyclerView.LayoutManager.chooseSize(i2, (this.mSizePerSpan * i4) + paddingBottom, ViewCompat.Api16Impl.getMinimumHeight(this.mRecyclerView));
        }
        this.mRecyclerView.setMeasuredDimension(chooseSize, chooseSize2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.mTargetPosition = i;
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean supportsPredictiveItemAnimations() {
        if (this.mPendingSavedState == null) {
            return true;
        }
        return false;
    }

    public final void updateLayoutState(int i, RecyclerView.State state) {
        int i2;
        int i3;
        int i4;
        boolean z;
        LayoutState layoutState = this.mLayoutState;
        boolean z2 = false;
        layoutState.mAvailable = 0;
        layoutState.mCurrentPosition = i;
        LinearSmoothScroller linearSmoothScroller = this.mSmoothScroller;
        if (linearSmoothScroller != null && linearSmoothScroller.mRunning && (i4 = state.mTargetPosition) != -1) {
            boolean z3 = this.mShouldReverseLayout;
            if (i4 < i) {
                z = true;
            } else {
                z = false;
            }
            if (z3 == z) {
                i2 = this.mPrimaryOrientation.getTotalSpace();
                i3 = 0;
            } else {
                i3 = this.mPrimaryOrientation.getTotalSpace();
                i2 = 0;
            }
        } else {
            i2 = 0;
            i3 = 0;
        }
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null && recyclerView.mClipToPadding) {
            layoutState.mStartLine = this.mPrimaryOrientation.getStartAfterPadding() - i3;
            layoutState.mEndLine = this.mPrimaryOrientation.getEndAfterPadding() + i2;
        } else {
            layoutState.mEndLine = this.mPrimaryOrientation.getEnd() + i2;
            layoutState.mStartLine = -i3;
        }
        layoutState.mStopInFocusable = false;
        layoutState.mRecycle = true;
        if (this.mPrimaryOrientation.getMode() == 0 && this.mPrimaryOrientation.getEnd() == 0) {
            z2 = true;
        }
        layoutState.mInfinite = z2;
    }

    public final void updateRemainingSpans(LruCache lruCache, int i, int i2) {
        int i3 = lruCache.hitCount;
        int i4 = lruCache.missCount;
        if (i == -1) {
            int i5 = lruCache.maxSize;
            if (i5 == Integer.MIN_VALUE) {
                View view = (View) ((ArrayList) lruCache.map).get(0);
                LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
                lruCache.maxSize = ((StaggeredGridLayoutManager) lruCache.lock).mPrimaryOrientation.getDecoratedStart(view);
                layoutParams.getClass();
                i5 = lruCache.maxSize;
            }
            if (i5 + i3 <= i2) {
                this.mRemainingSpans.set(i4, false);
                return;
            }
            return;
        }
        int i6 = lruCache.size;
        if (i6 == Integer.MIN_VALUE) {
            lruCache.calculateCachedEnd();
            i6 = lruCache.size;
        }
        if (i6 - i3 >= i2) {
            this.mRemainingSpans.set(i4, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01aa, code lost:
    
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01a6, code lost:
    
        if ((r12 < getFirstChildPosition()) != r16.mShouldReverseLayout) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x041e, code lost:
    
        if (checkForGaps() != false) goto L258;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0198, code lost:
    
        if (r16.mShouldReverseLayout != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01a8, code lost:
    
        r12 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        SavedState savedState;
        int startLine;
        int i;
        int i2;
        boolean z2;
        int startAfterPadding;
        int startAfterPadding2;
        int startAfterPadding3;
        SavedState savedState2 = this.mPendingSavedState;
        AnchorInfo anchorInfo = this.mAnchorInfo;
        if ((savedState2 != null || this.mPendingScrollPosition != -1) && state.getItemCount() == 0) {
            removeAndRecycleAllViews(recycler);
            anchorInfo.reset();
            return;
        }
        boolean z3 = anchorInfo.mValid;
        StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
        boolean z4 = true;
        boolean z5 = (z3 && this.mPendingScrollPosition == -1 && this.mPendingSavedState == null) ? false : true;
        KeyPair keyPair = this.mLazySpanLookup;
        if (z5) {
            anchorInfo.reset();
            SavedState savedState3 = this.mPendingSavedState;
            if (savedState3 != null) {
                int i3 = savedState3.mSpanOffsetsSize;
                if (i3 > 0) {
                    if (i3 == this.mSpanCount) {
                        for (int i4 = 0; i4 < this.mSpanCount; i4++) {
                            this.mSpans[i4].clear();
                            SavedState savedState4 = this.mPendingSavedState;
                            int i5 = savedState4.mSpanOffsets[i4];
                            if (i5 != Integer.MIN_VALUE) {
                                if (savedState4.mAnchorLayoutFromEnd) {
                                    startAfterPadding3 = this.mPrimaryOrientation.getEndAfterPadding();
                                } else {
                                    startAfterPadding3 = this.mPrimaryOrientation.getStartAfterPadding();
                                }
                                i5 += startAfterPadding3;
                            }
                            LruCache lruCache = this.mSpans[i4];
                            lruCache.maxSize = i5;
                            lruCache.size = i5;
                        }
                    } else {
                        savedState3.mSpanOffsets = null;
                        savedState3.mSpanOffsetsSize = 0;
                        savedState3.mSpanLookupSize = 0;
                        savedState3.mSpanLookup = null;
                        savedState3.mFullSpanItems = null;
                        savedState3.mAnchorPosition = savedState3.mVisibleAnchorPosition;
                    }
                }
                SavedState savedState5 = this.mPendingSavedState;
                this.mLastLayoutRTL = savedState5.mLastLayoutRTL;
                boolean z6 = savedState5.mReverseLayout;
                assertNotInLayoutOrScroll(null);
                SavedState savedState6 = this.mPendingSavedState;
                if (savedState6 != null && savedState6.mReverseLayout != z6) {
                    savedState6.mReverseLayout = z6;
                }
                this.mReverseLayout = z6;
                requestLayout();
                resolveShouldLayoutReverse$1();
                SavedState savedState7 = this.mPendingSavedState;
                int i6 = savedState7.mAnchorPosition;
                if (i6 != -1) {
                    this.mPendingScrollPosition = i6;
                    anchorInfo.mLayoutFromEnd = savedState7.mAnchorLayoutFromEnd;
                } else {
                    anchorInfo.mLayoutFromEnd = this.mShouldReverseLayout;
                }
                if (savedState7.mSpanLookupSize > 1) {
                    keyPair.privateKey = savedState7.mSpanLookup;
                    keyPair.publicKey = savedState7.mFullSpanItems;
                }
            } else {
                resolveShouldLayoutReverse$1();
                anchorInfo.mLayoutFromEnd = this.mShouldReverseLayout;
            }
            if (!state.mInPreLayout && (i2 = this.mPendingScrollPosition) != -1) {
                if (i2 >= 0 && i2 < state.getItemCount()) {
                    SavedState savedState8 = this.mPendingSavedState;
                    if (savedState8 != null && savedState8.mAnchorPosition != -1 && savedState8.mSpanOffsetsSize >= 1) {
                        anchorInfo.mOffset = Integer.MIN_VALUE;
                        anchorInfo.mPosition = this.mPendingScrollPosition;
                    } else {
                        View findViewByPosition = findViewByPosition(this.mPendingScrollPosition);
                        if (findViewByPosition != null) {
                            anchorInfo.mPosition = this.mShouldReverseLayout ? getLastChildPosition() : getFirstChildPosition();
                            if (this.mPendingScrollPositionOffset != Integer.MIN_VALUE) {
                                if (anchorInfo.mLayoutFromEnd) {
                                    anchorInfo.mOffset = (this.mPrimaryOrientation.getEndAfterPadding() - this.mPendingScrollPositionOffset) - this.mPrimaryOrientation.getDecoratedEnd(findViewByPosition);
                                } else {
                                    anchorInfo.mOffset = (this.mPrimaryOrientation.getStartAfterPadding() + this.mPendingScrollPositionOffset) - this.mPrimaryOrientation.getDecoratedStart(findViewByPosition);
                                }
                            } else if (this.mPrimaryOrientation.getDecoratedMeasurement(findViewByPosition) > this.mPrimaryOrientation.getTotalSpace()) {
                                if (anchorInfo.mLayoutFromEnd) {
                                    startAfterPadding2 = this.mPrimaryOrientation.getEndAfterPadding();
                                } else {
                                    startAfterPadding2 = this.mPrimaryOrientation.getStartAfterPadding();
                                }
                                anchorInfo.mOffset = startAfterPadding2;
                            } else {
                                int decoratedStart = this.mPrimaryOrientation.getDecoratedStart(findViewByPosition) - this.mPrimaryOrientation.getStartAfterPadding();
                                if (decoratedStart < 0) {
                                    anchorInfo.mOffset = -decoratedStart;
                                } else {
                                    int endAfterPadding = this.mPrimaryOrientation.getEndAfterPadding() - this.mPrimaryOrientation.getDecoratedEnd(findViewByPosition);
                                    if (endAfterPadding < 0) {
                                        anchorInfo.mOffset = endAfterPadding;
                                    } else {
                                        anchorInfo.mOffset = Integer.MIN_VALUE;
                                    }
                                }
                            }
                        } else {
                            int i7 = this.mPendingScrollPosition;
                            anchorInfo.mPosition = i7;
                            int i8 = this.mPendingScrollPositionOffset;
                            if (i8 == Integer.MIN_VALUE) {
                                if (getChildCount() == 0) {
                                }
                                anchorInfo.mLayoutFromEnd = z2;
                                if (z2) {
                                    startAfterPadding = staggeredGridLayoutManager.mPrimaryOrientation.getEndAfterPadding();
                                } else {
                                    startAfterPadding = staggeredGridLayoutManager.mPrimaryOrientation.getStartAfterPadding();
                                }
                                anchorInfo.mOffset = startAfterPadding;
                            } else if (anchorInfo.mLayoutFromEnd) {
                                anchorInfo.mOffset = staggeredGridLayoutManager.mPrimaryOrientation.getEndAfterPadding() - i8;
                            } else {
                                anchorInfo.mOffset = staggeredGridLayoutManager.mPrimaryOrientation.getStartAfterPadding() + i8;
                            }
                            anchorInfo.mInvalidateOffsets = true;
                        }
                    }
                    anchorInfo.mValid = true;
                } else {
                    this.mPendingScrollPosition = -1;
                    this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
                }
            }
            if (this.mLastLayoutFromEnd) {
                int itemCount = state.getItemCount();
                for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                    i = RecyclerView.LayoutManager.getPosition(getChildAt(childCount));
                    if (i >= 0 && i < itemCount) {
                        break;
                    }
                }
                i = 0;
                anchorInfo.mPosition = i;
                anchorInfo.mOffset = Integer.MIN_VALUE;
                anchorInfo.mValid = true;
            } else {
                int itemCount2 = state.getItemCount();
                int childCount2 = getChildCount();
                for (int i9 = 0; i9 < childCount2; i9++) {
                    int position = RecyclerView.LayoutManager.getPosition(getChildAt(i9));
                    if (position >= 0 && position < itemCount2) {
                        i = position;
                        break;
                    }
                }
                i = 0;
                anchorInfo.mPosition = i;
                anchorInfo.mOffset = Integer.MIN_VALUE;
                anchorInfo.mValid = true;
            }
        }
        if (this.mPendingSavedState == null && this.mPendingScrollPosition == -1 && (anchorInfo.mLayoutFromEnd != this.mLastLayoutFromEnd || isLayoutRTL() != this.mLastLayoutRTL)) {
            int[] iArr = (int[]) keyPair.privateKey;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            keyPair.publicKey = null;
            anchorInfo.mInvalidateOffsets = true;
        }
        if (getChildCount() > 0 && ((savedState = this.mPendingSavedState) == null || savedState.mSpanOffsetsSize < 1)) {
            if (anchorInfo.mInvalidateOffsets) {
                for (int i10 = 0; i10 < this.mSpanCount; i10++) {
                    this.mSpans[i10].clear();
                    int i11 = anchorInfo.mOffset;
                    if (i11 != Integer.MIN_VALUE) {
                        LruCache lruCache2 = this.mSpans[i10];
                        lruCache2.maxSize = i11;
                        lruCache2.size = i11;
                    }
                }
            } else if (!z5 && anchorInfo.mSpanReferenceLines != null) {
                for (int i12 = 0; i12 < this.mSpanCount; i12++) {
                    LruCache lruCache3 = this.mSpans[i12];
                    lruCache3.clear();
                    int i13 = anchorInfo.mSpanReferenceLines[i12];
                    lruCache3.maxSize = i13;
                    lruCache3.size = i13;
                }
            } else {
                for (int i14 = 0; i14 < this.mSpanCount; i14++) {
                    LruCache lruCache4 = this.mSpans[i14];
                    boolean z7 = this.mShouldReverseLayout;
                    int i15 = anchorInfo.mOffset;
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = (StaggeredGridLayoutManager) lruCache4.lock;
                    if (z7) {
                        startLine = lruCache4.getEndLine(Integer.MIN_VALUE);
                    } else {
                        startLine = lruCache4.getStartLine(Integer.MIN_VALUE);
                    }
                    lruCache4.clear();
                    if (startLine != Integer.MIN_VALUE && ((!z7 || startLine >= staggeredGridLayoutManager2.mPrimaryOrientation.getEndAfterPadding()) && (z7 || startLine <= staggeredGridLayoutManager2.mPrimaryOrientation.getStartAfterPadding()))) {
                        if (i15 != Integer.MIN_VALUE) {
                            startLine += i15;
                        }
                        lruCache4.size = startLine;
                        lruCache4.maxSize = startLine;
                    }
                }
                LruCache[] lruCacheArr = this.mSpans;
                int length = lruCacheArr.length;
                int[] iArr2 = anchorInfo.mSpanReferenceLines;
                if (iArr2 == null || iArr2.length < length) {
                    anchorInfo.mSpanReferenceLines = new int[staggeredGridLayoutManager.mSpans.length];
                }
                for (int i16 = 0; i16 < length; i16++) {
                    anchorInfo.mSpanReferenceLines[i16] = lruCacheArr[i16].getStartLine(Integer.MIN_VALUE);
                }
            }
        }
        detachAndScrapAttachedViews(recycler);
        LayoutState layoutState = this.mLayoutState;
        layoutState.mRecycle = false;
        int totalSpace = this.mSecondaryOrientation.getTotalSpace();
        this.mSizePerSpan = totalSpace / this.mSpanCount;
        View.MeasureSpec.makeMeasureSpec(totalSpace, this.mSecondaryOrientation.getMode());
        updateLayoutState(anchorInfo.mPosition, state);
        if (anchorInfo.mLayoutFromEnd) {
            setLayoutStateDirection(-1);
            fill(recycler, layoutState, state);
            setLayoutStateDirection(1);
            layoutState.mCurrentPosition = anchorInfo.mPosition + layoutState.mItemDirection;
            fill(recycler, layoutState, state);
        } else {
            setLayoutStateDirection(1);
            fill(recycler, layoutState, state);
            setLayoutStateDirection(-1);
            layoutState.mCurrentPosition = anchorInfo.mPosition + layoutState.mItemDirection;
            fill(recycler, layoutState, state);
        }
        if (this.mSecondaryOrientation.getMode() != 1073741824) {
            int childCount3 = getChildCount();
            float f = 0.0f;
            for (int i17 = 0; i17 < childCount3; i17++) {
                View childAt = getChildAt(i17);
                float decoratedMeasurement = this.mSecondaryOrientation.getDecoratedMeasurement(childAt);
                if (decoratedMeasurement >= f) {
                    ((LayoutParams) childAt.getLayoutParams()).getClass();
                    f = Math.max(f, decoratedMeasurement);
                }
            }
            int i18 = this.mSizePerSpan;
            int round = Math.round(f * this.mSpanCount);
            if (this.mSecondaryOrientation.getMode() == Integer.MIN_VALUE) {
                round = Math.min(round, this.mSecondaryOrientation.getTotalSpace());
            }
            this.mSizePerSpan = round / this.mSpanCount;
            View.MeasureSpec.makeMeasureSpec(round, this.mSecondaryOrientation.getMode());
            if (this.mSizePerSpan != i18) {
                for (int i19 = 0; i19 < childCount3; i19++) {
                    View childAt2 = getChildAt(i19);
                    LayoutParams layoutParams = (LayoutParams) childAt2.getLayoutParams();
                    layoutParams.getClass();
                    if (isLayoutRTL() && this.mOrientation == 1) {
                        int i20 = -((this.mSpanCount - 1) - layoutParams.mSpan.missCount);
                        childAt2.offsetLeftAndRight((this.mSizePerSpan * i20) - (i20 * i18));
                    } else {
                        int i21 = layoutParams.mSpan.missCount;
                        int i22 = this.mSizePerSpan * i21;
                        int i23 = i21 * i18;
                        if (this.mOrientation == 1) {
                            childAt2.offsetLeftAndRight(i22 - i23);
                        } else {
                            childAt2.offsetTopAndBottom(i22 - i23);
                        }
                    }
                }
            }
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayout) {
                fixEndGap(recycler, state, true);
                fixStartGap(recycler, state, false);
            } else {
                fixStartGap(recycler, state, true);
                fixEndGap(recycler, state, false);
            }
        }
        if (z && !state.mInPreLayout && this.mGapStrategy != 0 && getChildCount() > 0 && hasGapsToFix() != null) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.mCheckForGapsRunnable);
            }
        }
        z4 = false;
        if (state.mInPreLayout) {
            anchorInfo.reset();
        }
        this.mLastLayoutFromEnd = anchorInfo.mLayoutFromEnd;
        this.mLastLayoutRTL = isLayoutRTL();
        if (z4) {
            anchorInfo.reset();
            onLayoutChildren(recycler, state, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new RecyclerView.LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new RecyclerView.LayoutParams(layoutParams);
    }
}
