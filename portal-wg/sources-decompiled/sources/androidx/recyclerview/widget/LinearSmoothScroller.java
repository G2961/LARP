package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class LinearSmoothScroller {
    public final DecelerateInterpolator mDecelerateInterpolator;
    public final DisplayMetrics mDisplayMetrics;
    public boolean mHasCalculatedMillisPerPixel;
    public int mInterimTargetDx;
    public int mInterimTargetDy;
    public RecyclerView.LayoutManager mLayoutManager;
    public final LinearInterpolator mLinearInterpolator;
    public float mMillisPerPixel;
    public boolean mPendingInitialRun;
    public RecyclerView mRecyclerView;
    public final RecyclerView$SmoothScroller$Action mRecyclingAction;
    public boolean mRunning;
    public boolean mStarted;
    public int mTargetPosition = -1;
    public PointF mTargetVector;
    public View mTargetView;

    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action, java.lang.Object] */
    public LinearSmoothScroller(Context context) {
        ?? obj = new Object();
        obj.mJumpToPosition = -1;
        obj.mChanged = false;
        obj.mConsecutiveUpdates = 0;
        obj.mDx = 0;
        obj.mDy = 0;
        obj.mDuration = Integer.MIN_VALUE;
        obj.mInterpolator = null;
        this.mRecyclingAction = obj;
        this.mLinearInterpolator = new LinearInterpolator();
        this.mDecelerateInterpolator = new DecelerateInterpolator();
        this.mHasCalculatedMillisPerPixel = false;
        this.mInterimTargetDx = 0;
        this.mInterimTargetDy = 0;
        this.mDisplayMetrics = context.getResources().getDisplayMetrics();
    }

    public static int calculateDtToFit(int i, int i2, int i3, int i4, int i5) {
        if (i5 != -1) {
            if (i5 != 0) {
                if (i5 == 1) {
                    return i4 - i2;
                }
                throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
            }
            int i6 = i3 - i;
            if (i6 > 0) {
                return i6;
            }
            int i7 = i4 - i2;
            if (i7 < 0) {
                return i7;
            }
            return 0;
        }
        return i3 - i;
    }

    public int calculateDxToMakeVisible(View view, int i) {
        RecyclerView.LayoutManager layoutManager = this.mLayoutManager;
        if (layoutManager != null && layoutManager.canScrollHorizontally()) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return calculateDtToFit((view.getLeft() - ((RecyclerView.LayoutParams) view.getLayoutParams()).mDecorInsets.left) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, view.getRight() + ((RecyclerView.LayoutParams) view.getLayoutParams()).mDecorInsets.right + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, layoutManager.getPaddingLeft(), layoutManager.mWidth - layoutManager.getPaddingRight(), i);
        }
        return 0;
    }

    public int calculateDyToMakeVisible(View view, int i) {
        RecyclerView.LayoutManager layoutManager = this.mLayoutManager;
        if (layoutManager != null && layoutManager.canScrollVertically()) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return calculateDtToFit((view.getTop() - ((RecyclerView.LayoutParams) view.getLayoutParams()).mDecorInsets.top) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, view.getBottom() + ((RecyclerView.LayoutParams) view.getLayoutParams()).mDecorInsets.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutManager.getPaddingTop(), layoutManager.mHeight - layoutManager.getPaddingBottom(), i);
        }
        return 0;
    }

    public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int calculateTimeForScrolling(int i) {
        float abs = Math.abs(i);
        if (!this.mHasCalculatedMillisPerPixel) {
            this.mMillisPerPixel = calculateSpeedPerPixel(this.mDisplayMetrics);
            this.mHasCalculatedMillisPerPixel = true;
        }
        return (int) Math.ceil(abs * this.mMillisPerPixel);
    }

    public PointF computeScrollVectorForPosition(int i) {
        Object obj = this.mLayoutManager;
        if (obj instanceof RecyclerView$SmoothScroller$ScrollVectorProvider) {
            return ((RecyclerView$SmoothScroller$ScrollVectorProvider) obj).computeScrollVectorForPosition(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + RecyclerView$SmoothScroller$ScrollVectorProvider.class.getCanonicalName());
        return null;
    }

    public final void onAnimation(int i, int i2) {
        PointF computeScrollVectorForPosition;
        RecyclerView recyclerView = this.mRecyclerView;
        int i3 = -1;
        if (this.mTargetPosition == -1 || recyclerView == null) {
            stop();
        }
        if (this.mPendingInitialRun && this.mTargetView == null && this.mLayoutManager != null && (computeScrollVectorForPosition = computeScrollVectorForPosition(this.mTargetPosition)) != null) {
            float f = computeScrollVectorForPosition.x;
            if (f != 0.0f || computeScrollVectorForPosition.y != 0.0f) {
                recyclerView.scrollStep((int) Math.signum(f), (int) Math.signum(computeScrollVectorForPosition.y), null);
            }
        }
        boolean z = false;
        this.mPendingInitialRun = false;
        View view = this.mTargetView;
        RecyclerView$SmoothScroller$Action recyclerView$SmoothScroller$Action = this.mRecyclingAction;
        if (view != null) {
            this.mRecyclerView.getClass();
            RecyclerView.ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                i3 = childViewHolderInt.getLayoutPosition();
            }
            if (i3 == this.mTargetPosition) {
                View view2 = this.mTargetView;
                RecyclerView.State state = recyclerView.mState;
                onTargetFound(view2, recyclerView$SmoothScroller$Action);
                recyclerView$SmoothScroller$Action.runIfNecessary(recyclerView);
                stop();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.mTargetView = null;
            }
        }
        if (this.mRunning) {
            RecyclerView.State state2 = recyclerView.mState;
            if (this.mRecyclerView.mLayout.getChildCount() == 0) {
                stop();
            } else {
                int i4 = this.mInterimTargetDx;
                int i5 = i4 - i;
                if (i4 * i5 <= 0) {
                    i5 = 0;
                }
                this.mInterimTargetDx = i5;
                int i6 = this.mInterimTargetDy;
                int i7 = i6 - i2;
                if (i6 * i7 <= 0) {
                    i7 = 0;
                }
                this.mInterimTargetDy = i7;
                if (i5 == 0 && i7 == 0) {
                    PointF computeScrollVectorForPosition2 = computeScrollVectorForPosition(this.mTargetPosition);
                    if (computeScrollVectorForPosition2 != null) {
                        if (computeScrollVectorForPosition2.x != 0.0f || computeScrollVectorForPosition2.y != 0.0f) {
                            float f2 = computeScrollVectorForPosition2.y;
                            float sqrt = (float) Math.sqrt((f2 * f2) + (r10 * r10));
                            float f3 = computeScrollVectorForPosition2.x / sqrt;
                            computeScrollVectorForPosition2.x = f3;
                            float f4 = computeScrollVectorForPosition2.y / sqrt;
                            computeScrollVectorForPosition2.y = f4;
                            this.mTargetVector = computeScrollVectorForPosition2;
                            this.mInterimTargetDx = (int) (f3 * 10000.0f);
                            this.mInterimTargetDy = (int) (f4 * 10000.0f);
                            int calculateTimeForScrolling = calculateTimeForScrolling(10000);
                            recyclerView$SmoothScroller$Action.mDx = (int) (this.mInterimTargetDx * 1.2f);
                            recyclerView$SmoothScroller$Action.mDy = (int) (this.mInterimTargetDy * 1.2f);
                            recyclerView$SmoothScroller$Action.mDuration = (int) (calculateTimeForScrolling * 1.2f);
                            recyclerView$SmoothScroller$Action.mInterpolator = this.mLinearInterpolator;
                            recyclerView$SmoothScroller$Action.mChanged = true;
                        }
                    }
                    recyclerView$SmoothScroller$Action.mJumpToPosition = this.mTargetPosition;
                    stop();
                }
            }
            if (recyclerView$SmoothScroller$Action.mJumpToPosition >= 0) {
                z = true;
            }
            recyclerView$SmoothScroller$Action.runIfNecessary(recyclerView);
            if (z && this.mRunning) {
                this.mPendingInitialRun = true;
                recyclerView.mViewFlinger.postOnAnimation();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onTargetFound(View view, RecyclerView$SmoothScroller$Action recyclerView$SmoothScroller$Action) {
        int i;
        PointF pointF;
        int ceil;
        PointF pointF2 = this.mTargetVector;
        int i2 = 0;
        if (pointF2 != null) {
            float f = pointF2.x;
            if (f != 0.0f) {
                if (f > 0.0f) {
                    i = 1;
                } else {
                    i = -1;
                }
                int calculateDxToMakeVisible = calculateDxToMakeVisible(view, i);
                pointF = this.mTargetVector;
                if (pointF != null) {
                    float f2 = pointF.y;
                    if (f2 != 0.0f) {
                        i2 = f2 > 0.0f ? 1 : -1;
                    }
                }
                int calculateDyToMakeVisible = calculateDyToMakeVisible(view, i2);
                ceil = (int) Math.ceil(calculateTimeForScrolling((int) Math.sqrt((calculateDyToMakeVisible * calculateDyToMakeVisible) + (calculateDxToMakeVisible * calculateDxToMakeVisible))) / 0.3356d);
                if (ceil <= 0) {
                    recyclerView$SmoothScroller$Action.mDx = -calculateDxToMakeVisible;
                    recyclerView$SmoothScroller$Action.mDy = -calculateDyToMakeVisible;
                    recyclerView$SmoothScroller$Action.mDuration = ceil;
                    recyclerView$SmoothScroller$Action.mInterpolator = this.mDecelerateInterpolator;
                    recyclerView$SmoothScroller$Action.mChanged = true;
                    return;
                }
                return;
            }
        }
        i = 0;
        int calculateDxToMakeVisible2 = calculateDxToMakeVisible(view, i);
        pointF = this.mTargetVector;
        if (pointF != null) {
        }
        int calculateDyToMakeVisible2 = calculateDyToMakeVisible(view, i2);
        ceil = (int) Math.ceil(calculateTimeForScrolling((int) Math.sqrt((calculateDyToMakeVisible2 * calculateDyToMakeVisible2) + (calculateDxToMakeVisible2 * calculateDxToMakeVisible2))) / 0.3356d);
        if (ceil <= 0) {
        }
    }

    public final void stop() {
        if (!this.mRunning) {
            return;
        }
        this.mRunning = false;
        this.mInterimTargetDy = 0;
        this.mInterimTargetDx = 0;
        this.mTargetVector = null;
        this.mRecyclerView.mState.mTargetPosition = -1;
        this.mTargetView = null;
        this.mTargetPosition = -1;
        this.mPendingInitialRun = false;
        RecyclerView.LayoutManager layoutManager = this.mLayoutManager;
        if (layoutManager.mSmoothScroller == this) {
            layoutManager.mSmoothScroller = null;
        }
        this.mLayoutManager = null;
        this.mRecyclerView = null;
    }
}
