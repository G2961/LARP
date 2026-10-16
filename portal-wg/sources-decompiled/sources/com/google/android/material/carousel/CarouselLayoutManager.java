package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.graphics.ColorUtils;
import androidx.fragment.app.Fragment$$ExternalSyntheticLambda1;
import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider;
import androidx.transition.Transition;
import com.google.android.material.R$styleable;
import com.google.zxing.oned.rss.expanded.decoders.DecodedObject;
import com.portal.wg.lite.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class CarouselLayoutManager extends RecyclerView.LayoutManager implements RecyclerView$SmoothScroller$ScrollVectorProvider {
    public DecodedObject orientationHelper;
    public final View.OnLayoutChangeListener recyclerViewSizeChangeListener;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.google.android.material.carousel.CarouselLayoutManager$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 extends LinearSmoothScroller {
        public final /* synthetic */ int $r8$classId = 1;

        public /* synthetic */ AnonymousClass1(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public int calculateDxToMakeVisible(View view, int i) {
            switch (this.$r8$classId) {
                case 0:
                    return 0;
                default:
                    return super.calculateDxToMakeVisible(view, i);
            }
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public int calculateDyToMakeVisible(View view, int i) {
            switch (this.$r8$classId) {
                case 0:
                    return 0;
                default:
                    return super.calculateDyToMakeVisible(view, i);
            }
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            switch (this.$r8$classId) {
                case 1:
                    return 100.0f / displayMetrics.densityDpi;
                default:
                    return super.calculateSpeedPerPixel(displayMetrics);
            }
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public PointF computeScrollVectorForPosition(int i) {
            switch (this.$r8$classId) {
                case 0:
                    return null;
                default:
                    return super.computeScrollVectorForPosition(i);
            }
        }

        public AnonymousClass1(CarouselLayoutManager carouselLayoutManager, Context context) {
            super(context);
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class DebugItemDecoration extends RecyclerView.ItemDecoration {
        public final List keylines;
        public final Paint linePaint;

        public DebugItemDecoration() {
            Paint paint = new Paint();
            this.linePaint = paint;
            this.keylines = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void onDrawOver(Canvas canvas, RecyclerView recyclerView) {
            Canvas canvas2;
            float dimension = recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width);
            Paint paint = this.linePaint;
            paint.setStrokeWidth(dimension);
            Iterator it = this.keylines.iterator();
            while (it.hasNext()) {
                ((KeylineState$Keyline) it.next()).getClass();
                paint.setColor(ColorUtils.blendARGB(-65281, -16776961, 0.0f));
                if (((CarouselLayoutManager) recyclerView.mLayout).isHorizontal()) {
                    canvas2 = canvas;
                    canvas2.drawLine(0.0f, ((CarouselLayoutManager) recyclerView.mLayout).orientationHelper.getParentTop(), 0.0f, ((CarouselLayoutManager) recyclerView.mLayout).orientationHelper.getParentBottom(), paint);
                } else {
                    canvas2 = canvas;
                    canvas2.drawLine(((CarouselLayoutManager) recyclerView.mLayout).orientationHelper.getParentLeft(), 0.0f, ((CarouselLayoutManager) recyclerView.mLayout).orientationHelper.getParentRight(), 0.0f, paint);
                }
                canvas = canvas2;
            }
        }
    }

    public CarouselLayoutManager() {
        new Transition.AnonymousClass1();
        new DebugItemDecoration();
        this.recyclerViewSizeChangeListener = new View.OnLayoutChangeListener() { // from class: com.google.android.material.carousel.CarouselLayoutManager$$ExternalSyntheticLambda0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
                    return;
                }
                view.post(new Fragment$$ExternalSyntheticLambda1(8, CarouselLayoutManager.this));
            }
        };
        requestLayout();
        setOrientation(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return isHorizontal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return !isHorizontal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollExtent(RecyclerView.State state) {
        getChildCount();
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollOffset(RecyclerView.State state) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollRange(RecyclerView.State state) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider
    public final PointF computeScrollVectorForPosition(int i) {
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollExtent(RecyclerView.State state) {
        getChildCount();
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollRange(RecyclerView.State state) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void getDecoratedBoundsWithMargins(View view, Rect rect) {
        RecyclerView.getDecoratedBoundsWithMarginsInt(view, rect);
        rect.centerY();
        if (isHorizontal()) {
            rect.centerX();
        }
        throw null;
    }

    public final boolean isHorizontal() {
        if (this.orientationHelper.newPosition == 0) {
            return true;
        }
        return false;
    }

    public final boolean isLayoutRtl() {
        if (isHorizontal() && getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        requestLayout();
        recyclerView.addOnLayoutChangeListener(this.recyclerViewSizeChangeListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onDetachedFromWindow(RecyclerView recyclerView) {
        recyclerView.removeOnLayoutChangeListener(this.recyclerViewSizeChangeListener);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x003a, code lost:
    
        if (r6 == 1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0044, code lost:
    
        if (isLayoutRtl() != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0048, code lost:
    
        if (r6 == 1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0051, code lost:
    
        if (isLayoutRtl() != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onFocusSearchFailed(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        char c;
        if (getChildCount() != 0) {
            int i2 = this.orientationHelper.newPosition;
            if (i != 1) {
                if (i != 2) {
                    if (i != 17) {
                        if (i != 33) {
                            if (i != 66) {
                                if (i != 130) {
                                    Log.d("CarouselLayoutManager", "Unknown focus request:" + i);
                                }
                                c = 0;
                            } else {
                                if (i2 == 0) {
                                }
                                c = 0;
                            }
                        }
                    } else {
                        if (i2 == 0) {
                        }
                        c = 0;
                    }
                    if (c != 0) {
                        int i3 = 0;
                        if (c == 65535) {
                            if (RecyclerView.LayoutManager.getPosition(view) != 0) {
                                int position = RecyclerView.LayoutManager.getPosition(getChildAt(0)) - 1;
                                if (position >= 0 && position < getItemCount()) {
                                    this.orientationHelper.getParentStart();
                                    throw null;
                                }
                                if (isLayoutRtl()) {
                                    i3 = getChildCount() - 1;
                                }
                                return getChildAt(i3);
                            }
                            return null;
                        }
                        if (RecyclerView.LayoutManager.getPosition(view) == getItemCount() - 1) {
                            return null;
                        }
                        int position2 = RecyclerView.LayoutManager.getPosition(getChildAt(getChildCount() - 1)) + 1;
                        if (position2 >= 0 && position2 < getItemCount()) {
                            this.orientationHelper.getParentStart();
                            throw null;
                        }
                        if (!isLayoutRtl()) {
                            i3 = getChildCount() - 1;
                        }
                        return getChildAt(i3);
                    }
                    return null;
                }
                c = 1;
                if (c != 0) {
                }
            }
            c = 65535;
            if (c != 0) {
            }
        } else {
            return null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(RecyclerView.LayoutManager.getPosition(getChildAt(0)));
            accessibilityEvent.setToIndex(RecyclerView.LayoutManager.getPosition(getChildAt(getChildCount() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsAdded(int i, int i2) {
        getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsRemoved(int i, int i2) {
        getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        if (state.getItemCount() > 0) {
            if (isHorizontal()) {
                i = this.mWidth;
            } else {
                i = this.mHeight;
            }
            if (i > 0.0f) {
                isLayoutRtl();
                View view = recycler.tryGetViewHolderForPositionByDeadline(0, Long.MAX_VALUE).itemView;
                throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
            }
        }
        removeAndRecycleAllViews(recycler);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return;
        }
        RecyclerView.LayoutManager.getPosition(getChildAt(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (!isHorizontal() || getChildCount() == 0 || i == 0) {
            return 0;
        }
        View view = recycler.tryGetViewHolderForPositionByDeadline(0, Long.MAX_VALUE).itemView;
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (!canScrollVertically() || getChildCount() == 0 || i == 0) {
            return 0;
        }
        View view = recycler.tryGetViewHolderForPositionByDeadline(0, Long.MAX_VALUE).itemView;
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    public final void setOrientation(int i) {
        DecodedObject decodedObject;
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(Fragment$$ExternalSyntheticOutline0.m("invalid orientation:", i));
        }
        assertNotInLayoutOrScroll(null);
        DecodedObject decodedObject2 = this.orientationHelper;
        if (decodedObject2 != null && i == decodedObject2.newPosition) {
            return;
        }
        if (i != 0) {
            if (i == 1) {
                final int i2 = 0;
                decodedObject = new DecodedObject(this, i2) { // from class: com.google.android.material.carousel.CarouselOrientationHelper$1
                    public final /* synthetic */ int $r8$classId;
                    public final /* synthetic */ CarouselLayoutManager val$carouselLayoutManager;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                        this.$r8$classId = i2;
                        switch (i2) {
                            case 1:
                                this.val$carouselLayoutManager = this;
                                super(0);
                                return;
                            default:
                                this.val$carouselLayoutManager = this;
                                return;
                        }
                    }

                    @Override // com.google.zxing.oned.rss.expanded.decoders.DecodedObject
                    public final int getParentBottom() {
                        switch (this.$r8$classId) {
                            case 0:
                                return this.val$carouselLayoutManager.mHeight;
                            default:
                                CarouselLayoutManager carouselLayoutManager = this.val$carouselLayoutManager;
                                return carouselLayoutManager.mHeight - carouselLayoutManager.getPaddingBottom();
                        }
                    }

                    @Override // com.google.zxing.oned.rss.expanded.decoders.DecodedObject
                    public final int getParentLeft() {
                        switch (this.$r8$classId) {
                            case 0:
                                return this.val$carouselLayoutManager.getPaddingLeft();
                            default:
                                return 0;
                        }
                    }

                    @Override // com.google.zxing.oned.rss.expanded.decoders.DecodedObject
                    public final int getParentRight() {
                        switch (this.$r8$classId) {
                            case 0:
                                CarouselLayoutManager carouselLayoutManager = this.val$carouselLayoutManager;
                                return carouselLayoutManager.mWidth - carouselLayoutManager.getPaddingRight();
                            default:
                                return this.val$carouselLayoutManager.mWidth;
                        }
                    }

                    @Override // com.google.zxing.oned.rss.expanded.decoders.DecodedObject
                    public final int getParentStart() {
                        switch (this.$r8$classId) {
                            case 0:
                                return 0;
                            default:
                                CarouselLayoutManager carouselLayoutManager = this.val$carouselLayoutManager;
                                if (carouselLayoutManager.isLayoutRtl()) {
                                    return carouselLayoutManager.mWidth;
                                }
                                return 0;
                        }
                    }

                    @Override // com.google.zxing.oned.rss.expanded.decoders.DecodedObject
                    public final int getParentTop() {
                        switch (this.$r8$classId) {
                            case 0:
                                return 0;
                            default:
                                return this.val$carouselLayoutManager.getPaddingTop();
                        }
                    }
                };
            } else {
                throw new IllegalArgumentException("invalid orientation");
            }
        } else {
            final int i3 = 1;
            decodedObject = new DecodedObject(this, i3) { // from class: com.google.android.material.carousel.CarouselOrientationHelper$1
                public final /* synthetic */ int $r8$classId;
                public final /* synthetic */ CarouselLayoutManager val$carouselLayoutManager;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.$r8$classId = i3;
                    switch (i3) {
                        case 1:
                            this.val$carouselLayoutManager = this;
                            super(0);
                            return;
                        default:
                            this.val$carouselLayoutManager = this;
                            return;
                    }
                }

                @Override // com.google.zxing.oned.rss.expanded.decoders.DecodedObject
                public final int getParentBottom() {
                    switch (this.$r8$classId) {
                        case 0:
                            return this.val$carouselLayoutManager.mHeight;
                        default:
                            CarouselLayoutManager carouselLayoutManager = this.val$carouselLayoutManager;
                            return carouselLayoutManager.mHeight - carouselLayoutManager.getPaddingBottom();
                    }
                }

                @Override // com.google.zxing.oned.rss.expanded.decoders.DecodedObject
                public final int getParentLeft() {
                    switch (this.$r8$classId) {
                        case 0:
                            return this.val$carouselLayoutManager.getPaddingLeft();
                        default:
                            return 0;
                    }
                }

                @Override // com.google.zxing.oned.rss.expanded.decoders.DecodedObject
                public final int getParentRight() {
                    switch (this.$r8$classId) {
                        case 0:
                            CarouselLayoutManager carouselLayoutManager = this.val$carouselLayoutManager;
                            return carouselLayoutManager.mWidth - carouselLayoutManager.getPaddingRight();
                        default:
                            return this.val$carouselLayoutManager.mWidth;
                    }
                }

                @Override // com.google.zxing.oned.rss.expanded.decoders.DecodedObject
                public final int getParentStart() {
                    switch (this.$r8$classId) {
                        case 0:
                            return 0;
                        default:
                            CarouselLayoutManager carouselLayoutManager = this.val$carouselLayoutManager;
                            if (carouselLayoutManager.isLayoutRtl()) {
                                return carouselLayoutManager.mWidth;
                            }
                            return 0;
                    }
                }

                @Override // com.google.zxing.oned.rss.expanded.decoders.DecodedObject
                public final int getParentTop() {
                    switch (this.$r8$classId) {
                        case 0:
                            return 0;
                        default:
                            return this.val$carouselLayoutManager.getPaddingTop();
                    }
                }
            };
        }
        this.orientationHelper = decodedObject;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, int i) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this, recyclerView.getContext());
        anonymousClass1.mTargetPosition = i;
        startSmoothScroll(anonymousClass1);
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        new DebugItemDecoration();
        this.recyclerViewSizeChangeListener = new View.OnLayoutChangeListener() { // from class: com.google.android.material.carousel.CarouselLayoutManager$$ExternalSyntheticLambda0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i22, int i32, int i4, int i5, int i6, int i7, int i8) {
                if (i3 == i5 && i22 == i6 && i32 == i7 && i4 == i8) {
                    return;
                }
                view.post(new Fragment$$ExternalSyntheticLambda1(8, CarouselLayoutManager.this));
            }
        };
        new Transition.AnonymousClass1();
        requestLayout();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Carousel);
            obtainStyledAttributes.getInt(0, 0);
            requestLayout();
            setOrientation(obtainStyledAttributes.getInt(0, 0));
            obtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
    }
}
