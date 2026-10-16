package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.appcompat.R$styleable;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.ViewCompat;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class LinearLayoutCompat extends ViewGroup {
    public boolean mBaselineAligned;
    public final int mBaselineAlignedChildIndex;
    public int mBaselineChildTop;
    public final Drawable mDivider;
    public final int mDividerHeight;
    public final int mDividerPadding;
    public final int mDividerWidth;
    public final int mGravity;
    public int[] mMaxAscent;
    public int[] mMaxDescent;
    public int mOrientation;
    public final int mShowDividers;
    public int mTotalLength;
    public final boolean mUseLargestChild;
    public final float mWeightSum;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public class LayoutParams extends LinearLayout.LayoutParams {
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mBaselineAligned = true;
        this.mBaselineAlignedChildIndex = -1;
        this.mBaselineChildTop = 0;
        this.mGravity = 8388659;
        int[] iArr = R$styleable.LinearLayoutCompat;
        MenuHostHelper obtainStyledAttributes = MenuHostHelper.obtainStyledAttributes(context, attributeSet, iArr, i);
        ViewCompat.saveAttributeDataForStyleable(this, context, iArr, attributeSet, (TypedArray) obtainStyledAttributes.mMenuProviders, i, 0);
        TypedArray typedArray = (TypedArray) obtainStyledAttributes.mMenuProviders;
        int i2 = typedArray.getInt(1, -1);
        if (i2 >= 0 && this.mOrientation != i2) {
            this.mOrientation = i2;
            requestLayout();
        }
        int i3 = typedArray.getInt(0, -1);
        if (i3 >= 0 && this.mGravity != i3) {
            i3 = (8388615 & i3) == 0 ? i3 | 8388611 : i3;
            this.mGravity = (i3 & 112) == 0 ? i3 | 48 : i3;
            requestLayout();
        }
        boolean z = typedArray.getBoolean(2, true);
        if (!z) {
            this.mBaselineAligned = z;
        }
        this.mWeightSum = typedArray.getFloat(4, -1.0f);
        this.mBaselineAlignedChildIndex = typedArray.getInt(3, -1);
        this.mUseLargestChild = typedArray.getBoolean(7, false);
        Drawable drawable = obtainStyledAttributes.getDrawable(5);
        if (drawable != this.mDivider) {
            this.mDivider = drawable;
            if (drawable != null) {
                this.mDividerWidth = drawable.getIntrinsicWidth();
                this.mDividerHeight = drawable.getIntrinsicHeight();
            } else {
                this.mDividerWidth = 0;
                this.mDividerHeight = 0;
            }
            setWillNotDraw(drawable == null);
            requestLayout();
        }
        this.mShowDividers = typedArray.getInt(8, 0);
        this.mDividerPadding = typedArray.getDimensionPixelSize(6, 0);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public final void drawHorizontalDivider(Canvas canvas, int i) {
        int paddingLeft = getPaddingLeft();
        int i2 = this.mDividerPadding;
        this.mDivider.setBounds(paddingLeft + i2, i, (getWidth() - getPaddingRight()) - i2, this.mDividerHeight + i);
        this.mDivider.draw(canvas);
    }

    public final void drawVerticalDivider(Canvas canvas, int i) {
        int paddingTop = getPaddingTop();
        int i2 = this.mDividerPadding;
        this.mDivider.setBounds(i, paddingTop + i2, this.mDividerWidth + i, (getHeight() - getPaddingBottom()) - i2);
        this.mDivider.draw(canvas);
    }

    @Override // android.view.View
    public final int getBaseline() {
        int i;
        int i2 = this.mBaselineAlignedChildIndex;
        if (i2 < 0) {
            return super.getBaseline();
        }
        if (getChildCount() > i2) {
            View childAt = getChildAt(i2);
            int baseline = childAt.getBaseline();
            if (baseline == -1) {
                if (i2 == 0) {
                    return -1;
                }
                throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
            }
            int i3 = this.mBaselineChildTop;
            if (this.mOrientation == 1 && (i = this.mGravity & 112) != 48) {
                if (i != 16) {
                    if (i == 80) {
                        i3 = ((getBottom() - getTop()) - getPaddingBottom()) - this.mTotalLength;
                    }
                } else {
                    i3 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.mTotalLength) / 2;
                }
            }
            return i3 + ((LinearLayout.LayoutParams) ((LayoutParams) childAt.getLayoutParams())).topMargin + baseline;
        }
        throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
    }

    public final boolean hasDividerBeforeChildAt(int i) {
        int i2 = this.mShowDividers;
        if (i == 0) {
            if ((i2 & 1) == 0) {
                return false;
            }
            return true;
        }
        if (i == getChildCount()) {
            if ((i2 & 4) == 0) {
                return false;
            }
            return true;
        }
        if ((i2 & 2) != 0) {
            for (int i3 = i - 1; i3 >= 0; i3--) {
                if (getChildAt(i3).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i;
        int left2;
        int bottom;
        if (this.mDivider != null) {
            int i2 = 0;
            if (this.mOrientation == 1) {
                int childCount = getChildCount();
                while (i2 < childCount) {
                    View childAt = getChildAt(i2);
                    if (childAt != null && childAt.getVisibility() != 8 && hasDividerBeforeChildAt(i2)) {
                        drawHorizontalDivider(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((LayoutParams) childAt.getLayoutParams())).topMargin) - this.mDividerHeight);
                    }
                    i2++;
                }
                if (hasDividerBeforeChildAt(childCount)) {
                    View childAt2 = getChildAt(childCount - 1);
                    if (childAt2 == null) {
                        bottom = (getHeight() - getPaddingBottom()) - this.mDividerHeight;
                    } else {
                        bottom = childAt2.getBottom() + ((LinearLayout.LayoutParams) ((LayoutParams) childAt2.getLayoutParams())).bottomMargin;
                    }
                    drawHorizontalDivider(canvas, bottom);
                    return;
                }
                return;
            }
            int childCount2 = getChildCount();
            boolean isLayoutRtl = ViewUtils.isLayoutRtl(this);
            while (i2 < childCount2) {
                View childAt3 = getChildAt(i2);
                if (childAt3 != null && childAt3.getVisibility() != 8 && hasDividerBeforeChildAt(i2)) {
                    LayoutParams layoutParams = (LayoutParams) childAt3.getLayoutParams();
                    if (isLayoutRtl) {
                        left2 = childAt3.getRight() + ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                    } else {
                        left2 = (childAt3.getLeft() - ((LinearLayout.LayoutParams) layoutParams).leftMargin) - this.mDividerWidth;
                    }
                    drawVerticalDivider(canvas, left2);
                }
                i2++;
            }
            if (hasDividerBeforeChildAt(childCount2)) {
                View childAt4 = getChildAt(childCount2 - 1);
                if (childAt4 == null) {
                    if (isLayoutRtl) {
                        right = getPaddingLeft();
                    } else {
                        left = getWidth() - getPaddingRight();
                        i = this.mDividerWidth;
                        right = left - i;
                    }
                } else {
                    LayoutParams layoutParams2 = (LayoutParams) childAt4.getLayoutParams();
                    if (isLayoutRtl) {
                        left = childAt4.getLeft() - ((LinearLayout.LayoutParams) layoutParams2).leftMargin;
                        i = this.mDividerWidth;
                        right = left - i;
                    } else {
                        right = childAt4.getRight() + ((LinearLayout.LayoutParams) layoutParams2).rightMargin;
                    }
                }
                drawVerticalDivider(canvas, right);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int paddingTop;
        char c;
        int i17;
        int i18;
        int i19;
        int i20 = this.mOrientation;
        int i21 = this.mGravity;
        int i22 = 8;
        char c2 = 2;
        if (i20 == 1) {
            int paddingLeft2 = getPaddingLeft();
            int i23 = i3 - i;
            int paddingRight = i23 - getPaddingRight();
            int paddingRight2 = (i23 - paddingLeft2) - getPaddingRight();
            int childCount = getChildCount();
            int i24 = i21 & 112;
            int i25 = i21 & 8388615;
            if (i24 != 16) {
                if (i24 != 80) {
                    paddingTop = getPaddingTop();
                } else {
                    paddingTop = ((getPaddingTop() + i4) - i2) - this.mTotalLength;
                }
            } else {
                paddingTop = getPaddingTop() + (((i4 - i2) - this.mTotalLength) / 2);
            }
            int i26 = 0;
            while (i26 < childCount) {
                View childAt = getChildAt(i26);
                if (childAt == null || childAt.getVisibility() == i22) {
                    c = c2;
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                    c = c2;
                    int i27 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                    if (i27 < 0) {
                        i27 = i25;
                    }
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    int absoluteGravity = Gravity.getAbsoluteGravity(i27, ViewCompat.Api17Impl.getLayoutDirection(this)) & 7;
                    if (absoluteGravity != 1) {
                        if (absoluteGravity != 5) {
                            i19 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + paddingLeft2;
                            if (hasDividerBeforeChildAt(i26)) {
                                paddingTop += this.mDividerHeight;
                            }
                            int i28 = paddingTop + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                            childAt.layout(i19, i28, measuredWidth + i19, i28 + measuredHeight);
                            paddingTop = measuredHeight + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + i28;
                        } else {
                            i17 = paddingRight - measuredWidth;
                            i18 = ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                        }
                    } else {
                        i17 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft2 + ((LinearLayout.LayoutParams) layoutParams).leftMargin;
                        i18 = ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                    }
                    i19 = i17 - i18;
                    if (hasDividerBeforeChildAt(i26)) {
                    }
                    int i282 = paddingTop + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                    childAt.layout(i19, i282, measuredWidth + i19, i282 + measuredHeight);
                    paddingTop = measuredHeight + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + i282;
                }
                i26++;
                c2 = c;
                i22 = 8;
            }
            return;
        }
        boolean isLayoutRtl = ViewUtils.isLayoutRtl(this);
        int paddingTop2 = getPaddingTop();
        int i29 = i4 - i2;
        int paddingBottom = i29 - getPaddingBottom();
        int paddingBottom2 = (i29 - paddingTop2) - getPaddingBottom();
        int childCount2 = getChildCount();
        int i30 = 8388615 & i21;
        int i31 = i21 & 112;
        boolean z2 = this.mBaselineAligned;
        int[] iArr = this.mMaxAscent;
        int[] iArr2 = this.mMaxDescent;
        WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i30, ViewCompat.Api17Impl.getLayoutDirection(this));
        if (absoluteGravity2 != 1) {
            if (absoluteGravity2 != 5) {
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = ((getPaddingLeft() + i3) - i) - this.mTotalLength;
            }
        } else {
            paddingLeft = getPaddingLeft() + (((i3 - i) - this.mTotalLength) / 2);
        }
        if (isLayoutRtl) {
            i6 = childCount2 - 1;
            i5 = -1;
        } else {
            i5 = 1;
            i6 = 0;
        }
        int i32 = 0;
        while (i32 < childCount2) {
            int i33 = (i5 * i32) + i6;
            View childAt2 = getChildAt(i33);
            if (childAt2 == null) {
                i7 = i6;
                i8 = i31;
            } else {
                i7 = i6;
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight2 = childAt2.getMeasuredHeight();
                    LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                    i8 = i31;
                    if (z2) {
                        i9 = paddingLeft;
                        if (((LinearLayout.LayoutParams) layoutParams2).height != -1) {
                            i10 = childAt2.getBaseline();
                            i11 = ((LinearLayout.LayoutParams) layoutParams2).gravity;
                            if (i11 < 0) {
                                i11 = i8;
                            }
                            i12 = i11 & 112;
                            i13 = paddingTop2;
                            if (i12 == 16) {
                                if (i12 != 48) {
                                    if (i12 != 80) {
                                        i14 = i13;
                                    } else {
                                        i14 = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) layoutParams2).bottomMargin;
                                        if (i10 != -1) {
                                            i15 = iArr2[2] - (childAt2.getMeasuredHeight() - i10);
                                        }
                                    }
                                } else {
                                    i14 = i13 + ((LinearLayout.LayoutParams) layoutParams2).topMargin;
                                    if (i10 != -1) {
                                        i14 = (iArr[1] - i10) + i14;
                                    }
                                }
                                if (hasDividerBeforeChildAt(i33)) {
                                    i16 = i9 + this.mDividerWidth;
                                } else {
                                    i16 = i9;
                                }
                                int i34 = i16 + ((LinearLayout.LayoutParams) layoutParams2).leftMargin;
                                childAt2.layout(i34, i14, i34 + measuredWidth2, i14 + measuredHeight2);
                                paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) layoutParams2).rightMargin + i34;
                                i32++;
                                i6 = i7;
                                i31 = i8;
                                paddingTop2 = i13;
                            } else {
                                i14 = ((paddingBottom2 - measuredHeight2) / 2) + i13 + ((LinearLayout.LayoutParams) layoutParams2).topMargin;
                                i15 = ((LinearLayout.LayoutParams) layoutParams2).bottomMargin;
                            }
                            i14 -= i15;
                            if (hasDividerBeforeChildAt(i33)) {
                            }
                            int i342 = i16 + ((LinearLayout.LayoutParams) layoutParams2).leftMargin;
                            childAt2.layout(i342, i14, i342 + measuredWidth2, i14 + measuredHeight2);
                            paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) layoutParams2).rightMargin + i342;
                            i32++;
                            i6 = i7;
                            i31 = i8;
                            paddingTop2 = i13;
                        }
                    } else {
                        i9 = paddingLeft;
                    }
                    i10 = -1;
                    i11 = ((LinearLayout.LayoutParams) layoutParams2).gravity;
                    if (i11 < 0) {
                    }
                    i12 = i11 & 112;
                    i13 = paddingTop2;
                    if (i12 == 16) {
                    }
                    i14 -= i15;
                    if (hasDividerBeforeChildAt(i33)) {
                    }
                    int i3422 = i16 + ((LinearLayout.LayoutParams) layoutParams2).leftMargin;
                    childAt2.layout(i3422, i14, i3422 + measuredWidth2, i14 + measuredHeight2);
                    paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) layoutParams2).rightMargin + i3422;
                    i32++;
                    i6 = i7;
                    i31 = i8;
                    paddingTop2 = i13;
                } else {
                    i8 = i31;
                }
            }
            i13 = paddingTop2;
            i32++;
            i6 = i7;
            i31 = i8;
            paddingTop2 = i13;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:225:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x015a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        boolean z;
        int max;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z2;
        int i8;
        boolean z3;
        int baseline;
        int i9;
        int i10;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        boolean z4;
        boolean z5;
        LayoutParams layoutParams;
        int i14;
        int[] iArr2;
        int i15;
        View view;
        int i16;
        boolean z6;
        boolean z7;
        boolean z8;
        int max2;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z9;
        int i21;
        int i22;
        int i23;
        int i24;
        float f;
        boolean z10;
        int i25;
        int i26;
        boolean z11;
        int i27;
        int i28;
        boolean z12;
        boolean z13;
        LinearLayoutCompat linearLayoutCompat = this;
        int i29 = linearLayoutCompat.mOrientation;
        float f2 = linearLayoutCompat.mWeightSum;
        int i30 = -2;
        boolean z14 = linearLayoutCompat.mUseLargestChild;
        int i31 = 0;
        int i32 = 1073741824;
        int i33 = 8;
        int i34 = Integer.MIN_VALUE;
        boolean z15 = true;
        if (i29 == 1) {
            linearLayoutCompat.mTotalLength = 0;
            int childCount = linearLayoutCompat.getChildCount();
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            boolean z16 = true;
            int i35 = 0;
            int i36 = 0;
            int i37 = 0;
            boolean z17 = false;
            int i38 = 0;
            int i39 = 0;
            boolean z18 = false;
            float f3 = 0.0f;
            while (i35 < childCount) {
                int i40 = childCount;
                View childAt = linearLayoutCompat.getChildAt(i35);
                if (childAt == null) {
                    linearLayoutCompat.mTotalLength = linearLayoutCompat.mTotalLength;
                    z11 = z15;
                    i25 = mode;
                    f = f2;
                    z10 = z14;
                    i26 = i40;
                } else if (childAt.getVisibility() == i33) {
                    i25 = mode;
                    f = f2;
                    z10 = z14;
                    i26 = i40;
                    z11 = true;
                } else {
                    if (linearLayoutCompat.hasDividerBeforeChildAt(i35)) {
                        linearLayoutCompat.mTotalLength += linearLayoutCompat.mDividerHeight;
                    }
                    LayoutParams layoutParams2 = (LayoutParams) childAt.getLayoutParams();
                    float f4 = ((LinearLayout.LayoutParams) layoutParams2).weight;
                    f3 += f4;
                    if (mode2 == i32 && ((LinearLayout.LayoutParams) layoutParams2).height == 0 && f4 > 0.0f) {
                        int i41 = linearLayoutCompat.mTotalLength;
                        linearLayoutCompat.mTotalLength = Math.max(i41, ((LinearLayout.LayoutParams) layoutParams2).topMargin + i41 + ((LinearLayout.LayoutParams) layoutParams2).bottomMargin);
                        i25 = mode;
                        f = f2;
                        z10 = z14;
                        i26 = i40;
                        z17 = true;
                        z11 = true;
                        i28 = mode2;
                        i27 = i35;
                    } else {
                        if (((LinearLayout.LayoutParams) layoutParams2).height == 0 && f4 > 0.0f) {
                            ((LinearLayout.LayoutParams) layoutParams2).height = i30;
                            i22 = 0;
                        } else {
                            i22 = i34;
                        }
                        if (f3 == 0.0f) {
                            int i42 = i35;
                            i24 = linearLayoutCompat.mTotalLength;
                            i23 = i42;
                        } else {
                            i23 = i35;
                            i24 = 0;
                        }
                        f = f2;
                        z10 = z14;
                        i25 = mode;
                        i26 = i40;
                        z11 = true;
                        i27 = i23;
                        i28 = mode2;
                        linearLayoutCompat.measureChildWithMargins(childAt, i, 0, i2, i24);
                        if (i22 != i34) {
                            ((LinearLayout.LayoutParams) layoutParams2).height = i22;
                        }
                        int measuredHeight = childAt.getMeasuredHeight();
                        int i43 = linearLayoutCompat.mTotalLength;
                        linearLayoutCompat.mTotalLength = Math.max(i43, i43 + measuredHeight + ((LinearLayout.LayoutParams) layoutParams2).topMargin + ((LinearLayout.LayoutParams) layoutParams2).bottomMargin);
                        if (z10) {
                            i31 = Math.max(measuredHeight, i31);
                        }
                    }
                    int i44 = linearLayoutCompat.mBaselineAlignedChildIndex;
                    if (i44 >= 0 && i44 == i27 + 1) {
                        linearLayoutCompat.mBaselineChildTop = linearLayoutCompat.mTotalLength;
                    }
                    if (i27 < i44 && ((LinearLayout.LayoutParams) layoutParams2).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (i25 != 1073741824 && ((LinearLayout.LayoutParams) layoutParams2).width == -1) {
                        z12 = z11;
                        z18 = z12;
                    } else {
                        z12 = false;
                    }
                    int i45 = ((LinearLayout.LayoutParams) layoutParams2).leftMargin + ((LinearLayout.LayoutParams) layoutParams2).rightMargin;
                    int measuredWidth = childAt.getMeasuredWidth() + i45;
                    int max3 = Math.max(i38, measuredWidth);
                    boolean z19 = z12;
                    int combineMeasuredStates = View.combineMeasuredStates(i39, childAt.getMeasuredState());
                    if (z16) {
                        i39 = combineMeasuredStates;
                        if (((LinearLayout.LayoutParams) layoutParams2).width == -1) {
                            z13 = z11;
                            if (((LinearLayout.LayoutParams) layoutParams2).weight <= 0.0f) {
                                if (!z19) {
                                    i45 = measuredWidth;
                                }
                                i37 = Math.max(i37, i45);
                            } else {
                                if (!z19) {
                                    i45 = measuredWidth;
                                }
                                i36 = Math.max(i36, i45);
                            }
                            z16 = z13;
                            i38 = max3;
                            i35 = i27 + 1;
                            mode2 = i28;
                            mode = i25;
                            childCount = i26;
                            z15 = z11;
                            f2 = f;
                            z14 = z10;
                            i30 = -2;
                            i32 = 1073741824;
                            i33 = 8;
                            i34 = Integer.MIN_VALUE;
                        }
                    } else {
                        i39 = combineMeasuredStates;
                    }
                    z13 = false;
                    if (((LinearLayout.LayoutParams) layoutParams2).weight <= 0.0f) {
                    }
                    z16 = z13;
                    i38 = max3;
                    i35 = i27 + 1;
                    mode2 = i28;
                    mode = i25;
                    childCount = i26;
                    z15 = z11;
                    f2 = f;
                    z14 = z10;
                    i30 = -2;
                    i32 = 1073741824;
                    i33 = 8;
                    i34 = Integer.MIN_VALUE;
                }
                i28 = mode2;
                i27 = i35;
                i35 = i27 + 1;
                mode2 = i28;
                mode = i25;
                childCount = i26;
                z15 = z11;
                f2 = f;
                z14 = z10;
                i30 = -2;
                i32 = 1073741824;
                i33 = 8;
                i34 = Integer.MIN_VALUE;
            }
            int i46 = childCount;
            boolean z20 = z15;
            int i47 = mode;
            float f5 = f2;
            boolean z21 = z14;
            int i48 = i38;
            int i49 = i39;
            int i50 = mode2;
            int i51 = i2;
            if (linearLayoutCompat.mTotalLength > 0 && linearLayoutCompat.hasDividerBeforeChildAt(i46)) {
                linearLayoutCompat.mTotalLength += linearLayoutCompat.mDividerHeight;
            }
            if (z21 && (i50 == Integer.MIN_VALUE || i50 == 0)) {
                linearLayoutCompat.mTotalLength = 0;
                for (int i52 = 0; i52 < i46; i52++) {
                    View childAt2 = linearLayoutCompat.getChildAt(i52);
                    if (childAt2 == null) {
                        linearLayoutCompat.mTotalLength = linearLayoutCompat.mTotalLength;
                    } else if (childAt2.getVisibility() != 8) {
                        LayoutParams layoutParams3 = (LayoutParams) childAt2.getLayoutParams();
                        int i53 = linearLayoutCompat.mTotalLength;
                        linearLayoutCompat.mTotalLength = Math.max(i53, i53 + i31 + ((LinearLayout.LayoutParams) layoutParams3).topMargin + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin);
                    }
                }
            }
            int paddingBottom = linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + linearLayoutCompat.mTotalLength;
            linearLayoutCompat.mTotalLength = paddingBottom;
            int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, linearLayoutCompat.getSuggestedMinimumHeight()), i51, 0);
            int i54 = (resolveSizeAndState & 16777215) - linearLayoutCompat.mTotalLength;
            if (!z17 && (i54 == 0 || f3 <= 0.0f)) {
                i18 = Math.max(i36, i37);
                if (z21 && i50 != 1073741824) {
                    for (int i55 = 0; i55 < i46; i55++) {
                        View childAt3 = linearLayoutCompat.getChildAt(i55);
                        if (childAt3 != null && childAt3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((LayoutParams) childAt3.getLayoutParams())).weight > 0.0f) {
                            childAt3.measure(View.MeasureSpec.makeMeasureSpec(childAt3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i31, 1073741824));
                        }
                    }
                }
            } else {
                if (f5 <= 0.0f) {
                    f5 = f3;
                }
                linearLayoutCompat.mTotalLength = 0;
                int i56 = i49;
                int i57 = 0;
                while (i57 < i46) {
                    View childAt4 = linearLayoutCompat.getChildAt(i57);
                    if (childAt4.getVisibility() == 8) {
                        i19 = i57;
                    } else {
                        LayoutParams layoutParams4 = (LayoutParams) childAt4.getLayoutParams();
                        float f6 = ((LinearLayout.LayoutParams) layoutParams4).weight;
                        if (f6 > 0.0f) {
                            int i58 = (int) ((i54 * f6) / f5);
                            f5 -= f6;
                            i54 -= i58;
                            i19 = i57;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + ((LinearLayout.LayoutParams) layoutParams4).leftMargin + ((LinearLayout.LayoutParams) layoutParams4).rightMargin, ((LinearLayout.LayoutParams) layoutParams4).width);
                            if (((LinearLayout.LayoutParams) layoutParams4).height == 0) {
                                i21 = 1073741824;
                                if (i50 == 1073741824) {
                                    if (i58 <= 0) {
                                        i58 = 0;
                                    }
                                    childAt4.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i58, 1073741824));
                                    i56 = View.combineMeasuredStates(i56, childAt4.getMeasuredState() & (-256));
                                }
                            } else {
                                i21 = 1073741824;
                            }
                            int measuredHeight2 = childAt4.getMeasuredHeight() + i58;
                            if (measuredHeight2 < 0) {
                                measuredHeight2 = 0;
                            }
                            childAt4.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight2, i21));
                            i56 = View.combineMeasuredStates(i56, childAt4.getMeasuredState() & (-256));
                        } else {
                            i19 = i57;
                        }
                        int i59 = ((LinearLayout.LayoutParams) layoutParams4).leftMargin + ((LinearLayout.LayoutParams) layoutParams4).rightMargin;
                        int measuredWidth2 = childAt4.getMeasuredWidth() + i59;
                        int max4 = Math.max(i48, measuredWidth2);
                        if (i47 != 1073741824) {
                            i20 = -1;
                            if (((LinearLayout.LayoutParams) layoutParams4).width == -1) {
                                measuredWidth2 = i59;
                            }
                        } else {
                            i20 = -1;
                        }
                        i36 = Math.max(i36, measuredWidth2);
                        if (z16 && ((LinearLayout.LayoutParams) layoutParams4).width == i20) {
                            z9 = z20;
                        } else {
                            z9 = false;
                        }
                        int i60 = linearLayoutCompat.mTotalLength;
                        linearLayoutCompat.mTotalLength = Math.max(i60, childAt4.getMeasuredHeight() + i60 + ((LinearLayout.LayoutParams) layoutParams4).topMargin + ((LinearLayout.LayoutParams) layoutParams4).bottomMargin);
                        z16 = z9;
                        i48 = max4;
                    }
                    i57 = i19 + 1;
                }
                linearLayoutCompat.mTotalLength = linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + linearLayoutCompat.mTotalLength;
                i18 = i36;
                i49 = i56;
            }
            int i61 = i48;
            if (z16 || i47 == 1073741824) {
                i18 = i61;
            }
            linearLayoutCompat.setMeasuredDimension(View.resolveSizeAndState(Math.max(linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + i18, linearLayoutCompat.getSuggestedMinimumWidth()), i, i49), resolveSizeAndState);
            if (z18) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(linearLayoutCompat.getMeasuredWidth(), 1073741824);
                int i62 = 0;
                while (i62 < i46) {
                    View childAt5 = linearLayoutCompat.getChildAt(i62);
                    if (childAt5.getVisibility() != 8) {
                        LayoutParams layoutParams5 = (LayoutParams) childAt5.getLayoutParams();
                        if (((LinearLayout.LayoutParams) layoutParams5).width == -1) {
                            int i63 = ((LinearLayout.LayoutParams) layoutParams5).height;
                            ((LinearLayout.LayoutParams) layoutParams5).height = childAt5.getMeasuredHeight();
                            linearLayoutCompat.measureChildWithMargins(childAt5, makeMeasureSpec, 0, i51, 0);
                            ((LinearLayout.LayoutParams) layoutParams5).height = i63;
                        }
                    }
                    i62++;
                    i51 = i2;
                }
                return;
            }
            return;
        }
        float f7 = f2;
        int i64 = i;
        linearLayoutCompat.mTotalLength = 0;
        int childCount2 = linearLayoutCompat.getChildCount();
        int mode3 = View.MeasureSpec.getMode(i64);
        int mode4 = View.MeasureSpec.getMode(i2);
        if (linearLayoutCompat.mMaxAscent == null || linearLayoutCompat.mMaxDescent == null) {
            linearLayoutCompat.mMaxAscent = new int[4];
            linearLayoutCompat.mMaxDescent = new int[4];
        }
        int[] iArr3 = linearLayoutCompat.mMaxAscent;
        int[] iArr4 = linearLayoutCompat.mMaxDescent;
        iArr3[3] = -1;
        char c = 2;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        iArr4[3] = -1;
        iArr4[2] = -1;
        iArr4[1] = -1;
        iArr4[0] = -1;
        boolean z22 = linearLayoutCompat.mBaselineAligned;
        if (mode3 == 1073741824) {
            z = true;
        } else {
            z = false;
        }
        float f8 = 0.0f;
        boolean z23 = true;
        int i65 = 0;
        int i66 = 0;
        int i67 = 0;
        int i68 = 0;
        int i69 = 0;
        int i70 = 0;
        boolean z24 = false;
        boolean z25 = false;
        while (i65 < childCount2) {
            char c2 = c;
            View childAt6 = linearLayoutCompat.getChildAt(i65);
            if (childAt6 == null) {
                linearLayoutCompat.mTotalLength = linearLayoutCompat.mTotalLength;
                i13 = i65;
                i17 = i67;
                iArr2 = iArr3;
                iArr = iArr4;
                z4 = z22;
                z5 = z;
            } else {
                int i71 = i66;
                if (childAt6.getVisibility() == 8) {
                    i64 = i;
                    i13 = i65;
                    i17 = i67;
                    iArr = iArr4;
                    z4 = z22;
                    z5 = z;
                    i66 = i71;
                    iArr2 = iArr3;
                } else {
                    if (linearLayoutCompat.hasDividerBeforeChildAt(i65)) {
                        linearLayoutCompat.mTotalLength += linearLayoutCompat.mDividerWidth;
                    }
                    LayoutParams layoutParams6 = (LayoutParams) childAt6.getLayoutParams();
                    float f9 = ((LinearLayout.LayoutParams) layoutParams6).weight;
                    f8 += f9;
                    int i72 = i65;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) layoutParams6).width == 0 && f9 > 0.0f) {
                        if (z) {
                            linearLayoutCompat.mTotalLength = ((LinearLayout.LayoutParams) layoutParams6).leftMargin + ((LinearLayout.LayoutParams) layoutParams6).rightMargin + linearLayoutCompat.mTotalLength;
                        } else {
                            int i73 = linearLayoutCompat.mTotalLength;
                            linearLayoutCompat.mTotalLength = Math.max(i73, ((LinearLayout.LayoutParams) layoutParams6).leftMargin + i73 + ((LinearLayout.LayoutParams) layoutParams6).rightMargin);
                        }
                        if (z22) {
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt6.measure(makeMeasureSpec2, makeMeasureSpec2);
                            view = childAt6;
                            z4 = z22;
                            z5 = z;
                            i14 = i71;
                            i13 = i72;
                            layoutParams = layoutParams6;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i64 = i;
                            i15 = i67;
                            i12 = i68;
                        } else {
                            view = childAt6;
                            z4 = z22;
                            z5 = z;
                            z24 = true;
                            i14 = i71;
                            i13 = i72;
                            i16 = 1073741824;
                            layoutParams = layoutParams6;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i64 = i;
                            i15 = i67;
                            i12 = i68;
                            if (mode4 == i16 && ((LinearLayout.LayoutParams) layoutParams).height == -1) {
                                z6 = true;
                                z25 = true;
                            } else {
                                z6 = false;
                            }
                            int i74 = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                            int measuredHeight3 = view.getMeasuredHeight() + i74;
                            i70 = View.combineMeasuredStates(i70, view.getMeasuredState());
                            if (!z4) {
                                int baseline2 = view.getBaseline();
                                z7 = z6;
                                if (baseline2 != -1) {
                                    int i75 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                                    if (i75 < 0) {
                                        i75 = linearLayoutCompat.mGravity;
                                    }
                                    int i76 = (((i75 & 112) >> 4) & (-2)) >> 1;
                                    iArr2[i76] = Math.max(iArr2[i76], baseline2);
                                    iArr[i76] = Math.max(iArr[i76], measuredHeight3 - baseline2);
                                }
                            } else {
                                z7 = z6;
                            }
                            int max5 = Math.max(i14, measuredHeight3);
                            if (!z23 && ((LinearLayout.LayoutParams) layoutParams).height == -1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (((LinearLayout.LayoutParams) layoutParams).weight <= 0.0f) {
                                if (!z7) {
                                    i74 = measuredHeight3;
                                }
                                i68 = Math.max(i12, i74);
                                max2 = i15;
                            } else {
                                if (!z7) {
                                    i74 = measuredHeight3;
                                }
                                max2 = Math.max(i15, i74);
                                i68 = i12;
                            }
                            int i77 = max2;
                            i66 = max5;
                            i17 = i77;
                            z23 = z8;
                        }
                    } else {
                        if (((LinearLayout.LayoutParams) layoutParams6).width == 0 && f9 > 0.0f) {
                            ((LinearLayout.LayoutParams) layoutParams6).width = -2;
                            i10 = 0;
                        } else {
                            i10 = Integer.MIN_VALUE;
                        }
                        if (f8 == 0.0f) {
                            i11 = linearLayoutCompat.mTotalLength;
                        } else {
                            i11 = 0;
                        }
                        iArr = iArr4;
                        i12 = i68;
                        i13 = i72;
                        z4 = z22;
                        z5 = z;
                        int i78 = i10;
                        layoutParams = layoutParams6;
                        i14 = i71;
                        i64 = i;
                        iArr2 = iArr3;
                        i15 = i67;
                        linearLayoutCompat.measureChildWithMargins(childAt6, i64, i11, i2, 0);
                        if (i78 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) layoutParams).width = i78;
                        }
                        int measuredWidth3 = childAt6.getMeasuredWidth();
                        if (z5) {
                            view = childAt6;
                            linearLayoutCompat.mTotalLength = ((LinearLayout.LayoutParams) layoutParams).leftMargin + measuredWidth3 + ((LinearLayout.LayoutParams) layoutParams).rightMargin + linearLayoutCompat.mTotalLength;
                        } else {
                            view = childAt6;
                            int i79 = linearLayoutCompat.mTotalLength;
                            linearLayoutCompat.mTotalLength = Math.max(i79, i79 + measuredWidth3 + ((LinearLayout.LayoutParams) layoutParams).leftMargin + ((LinearLayout.LayoutParams) layoutParams).rightMargin);
                        }
                        if (z14) {
                            i69 = Math.max(measuredWidth3, i69);
                        }
                    }
                    i16 = 1073741824;
                    if (mode4 == i16) {
                    }
                    z6 = false;
                    int i742 = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    int measuredHeight32 = view.getMeasuredHeight() + i742;
                    i70 = View.combineMeasuredStates(i70, view.getMeasuredState());
                    if (!z4) {
                    }
                    int max52 = Math.max(i14, measuredHeight32);
                    if (!z23) {
                    }
                    z8 = false;
                    if (((LinearLayout.LayoutParams) layoutParams).weight <= 0.0f) {
                    }
                    int i772 = max2;
                    i66 = max52;
                    i17 = i772;
                    z23 = z8;
                }
            }
            i67 = i17;
            i65 = i13 + 1;
            c = c2;
            iArr3 = iArr2;
            iArr4 = iArr;
            z22 = z4;
            z = z5;
        }
        int[] iArr5 = iArr3;
        int[] iArr6 = iArr4;
        char c3 = c;
        boolean z26 = z22;
        boolean z27 = z;
        int i80 = i66;
        int i81 = i67;
        int i82 = i68;
        if (linearLayoutCompat.mTotalLength > 0 && linearLayoutCompat.hasDividerBeforeChildAt(childCount2)) {
            linearLayoutCompat.mTotalLength += linearLayoutCompat.mDividerWidth;
        }
        int i83 = iArr5[1];
        if (i83 == -1 && iArr5[0] == -1 && iArr5[c3] == -1 && iArr5[3] == -1) {
            max = i80;
        } else {
            max = Math.max(i80, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[c3]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i83, iArr5[c3]))));
        }
        if (z14 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
            linearLayoutCompat.mTotalLength = 0;
            for (int i84 = 0; i84 < childCount2; i84++) {
                View childAt7 = linearLayoutCompat.getChildAt(i84);
                if (childAt7 == null) {
                    linearLayoutCompat.mTotalLength = linearLayoutCompat.mTotalLength;
                } else if (childAt7.getVisibility() != 8) {
                    LayoutParams layoutParams7 = (LayoutParams) childAt7.getLayoutParams();
                    if (z27) {
                        linearLayoutCompat.mTotalLength = ((LinearLayout.LayoutParams) layoutParams7).leftMargin + i69 + ((LinearLayout.LayoutParams) layoutParams7).rightMargin + linearLayoutCompat.mTotalLength;
                    } else {
                        int i85 = linearLayoutCompat.mTotalLength;
                        linearLayoutCompat.mTotalLength = Math.max(i85, i85 + i69 + ((LinearLayout.LayoutParams) layoutParams7).leftMargin + ((LinearLayout.LayoutParams) layoutParams7).rightMargin);
                    }
                }
            }
        }
        int paddingRight = linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + linearLayoutCompat.mTotalLength;
        linearLayoutCompat.mTotalLength = paddingRight;
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, linearLayoutCompat.getSuggestedMinimumWidth()), i64, 0);
        int i86 = (resolveSizeAndState2 & 16777215) - linearLayoutCompat.mTotalLength;
        if (!z24 && (i86 == 0 || f8 <= 0.0f)) {
            i6 = Math.max(i81, i82);
            if (z14 && mode3 != 1073741824) {
                for (int i87 = 0; i87 < childCount2; i87++) {
                    View childAt8 = linearLayoutCompat.getChildAt(i87);
                    if (childAt8 != null && childAt8.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((LayoutParams) childAt8.getLayoutParams())).weight > 0.0f) {
                        childAt8.measure(View.MeasureSpec.makeMeasureSpec(i69, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt8.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i3 = resolveSizeAndState2;
            i4 = -16777216;
            i5 = 0;
        } else {
            if (f7 <= 0.0f) {
                f7 = f8;
            }
            iArr5[3] = -1;
            iArr5[c3] = -1;
            iArr5[1] = -1;
            iArr5[0] = -1;
            iArr6[3] = -1;
            iArr6[c3] = -1;
            iArr6[1] = -1;
            iArr6[0] = -1;
            linearLayoutCompat.mTotalLength = 0;
            max = -1;
            int i88 = 0;
            while (i88 < childCount2) {
                View childAt9 = linearLayoutCompat.getChildAt(i88);
                if (childAt9 == null || childAt9.getVisibility() == 8) {
                    i7 = resolveSizeAndState2;
                } else {
                    LayoutParams layoutParams8 = (LayoutParams) childAt9.getLayoutParams();
                    float f10 = ((LinearLayout.LayoutParams) layoutParams8).weight;
                    if (f10 > 0.0f) {
                        int i89 = (int) ((i86 * f10) / f7);
                        f7 -= f10;
                        i86 -= i89;
                        i7 = resolveSizeAndState2;
                        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + ((LinearLayout.LayoutParams) layoutParams8).topMargin + ((LinearLayout.LayoutParams) layoutParams8).bottomMargin, ((LinearLayout.LayoutParams) layoutParams8).height);
                        if (((LinearLayout.LayoutParams) layoutParams8).width == 0) {
                            i9 = 1073741824;
                            if (mode3 == 1073741824) {
                                if (i89 <= 0) {
                                    i89 = 0;
                                }
                                childAt9.measure(View.MeasureSpec.makeMeasureSpec(i89, 1073741824), childMeasureSpec2);
                                i70 = View.combineMeasuredStates(i70, childAt9.getMeasuredState() & (-16777216));
                            }
                        } else {
                            i9 = 1073741824;
                        }
                        int measuredWidth4 = childAt9.getMeasuredWidth() + i89;
                        if (measuredWidth4 < 0) {
                            measuredWidth4 = 0;
                        }
                        childAt9.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i9), childMeasureSpec2);
                        i70 = View.combineMeasuredStates(i70, childAt9.getMeasuredState() & (-16777216));
                    } else {
                        i7 = resolveSizeAndState2;
                    }
                    if (z27) {
                        linearLayoutCompat.mTotalLength = childAt9.getMeasuredWidth() + ((LinearLayout.LayoutParams) layoutParams8).leftMargin + ((LinearLayout.LayoutParams) layoutParams8).rightMargin + linearLayoutCompat.mTotalLength;
                    } else {
                        int i90 = linearLayoutCompat.mTotalLength;
                        linearLayoutCompat.mTotalLength = Math.max(i90, childAt9.getMeasuredWidth() + i90 + ((LinearLayout.LayoutParams) layoutParams8).leftMargin + ((LinearLayout.LayoutParams) layoutParams8).rightMargin);
                    }
                    if (mode4 != 1073741824 && ((LinearLayout.LayoutParams) layoutParams8).height == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    int i91 = ((LinearLayout.LayoutParams) layoutParams8).topMargin + ((LinearLayout.LayoutParams) layoutParams8).bottomMargin;
                    int measuredHeight4 = childAt9.getMeasuredHeight() + i91;
                    max = Math.max(max, measuredHeight4);
                    if (!z2) {
                        i91 = measuredHeight4;
                    }
                    int max6 = Math.max(i81, i91);
                    if (z23) {
                        i8 = -1;
                        if (((LinearLayout.LayoutParams) layoutParams8).height == -1) {
                            z3 = true;
                            if (!z26 && (baseline = childAt9.getBaseline()) != i8) {
                                int i92 = ((LinearLayout.LayoutParams) layoutParams8).gravity;
                                if (i92 < 0) {
                                    i92 = linearLayoutCompat.mGravity;
                                }
                                int i93 = (((i92 & 112) >> 4) & (-2)) >> 1;
                                iArr5[i93] = Math.max(iArr5[i93], baseline);
                                iArr6[i93] = Math.max(iArr6[i93], measuredHeight4 - baseline);
                            }
                            z23 = z3;
                            i81 = max6;
                        }
                    } else {
                        i8 = -1;
                    }
                    z3 = false;
                    if (!z26) {
                    }
                    z23 = z3;
                    i81 = max6;
                }
                i88++;
                resolveSizeAndState2 = i7;
            }
            i3 = resolveSizeAndState2;
            i4 = -16777216;
            linearLayoutCompat.mTotalLength = linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + linearLayoutCompat.mTotalLength;
            int i94 = iArr5[1];
            if (i94 == -1 && iArr5[0] == -1 && iArr5[c3] == -1 && iArr5[3] == -1) {
                i5 = 0;
            } else {
                i5 = 0;
                max = Math.max(max, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[c3]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i94, iArr5[c3]))));
            }
            i6 = i81;
        }
        if (!z23 && mode4 != 1073741824) {
            max = i6;
        }
        linearLayoutCompat.setMeasuredDimension(i3 | (i70 & i4), View.resolveSizeAndState(Math.max(linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + max, linearLayoutCompat.getSuggestedMinimumHeight()), i2, i70 << 16));
        if (z25) {
            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(linearLayoutCompat.getMeasuredHeight(), 1073741824);
            int i95 = i5;
            while (i95 < childCount2) {
                View childAt10 = linearLayoutCompat.getChildAt(i95);
                if (childAt10.getVisibility() != 8) {
                    LayoutParams layoutParams9 = (LayoutParams) childAt10.getLayoutParams();
                    if (((LinearLayout.LayoutParams) layoutParams9).height == -1) {
                        int i96 = ((LinearLayout.LayoutParams) layoutParams9).width;
                        ((LinearLayout.LayoutParams) layoutParams9).width = childAt10.getMeasuredWidth();
                        linearLayoutCompat.measureChildWithMargins(childAt10, i64, 0, makeMeasureSpec3, 0);
                        ((LinearLayout.LayoutParams) layoutParams9).width = i96;
                    }
                }
                i95++;
                linearLayoutCompat = this;
                i64 = i;
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.appcompat.widget.LinearLayoutCompat$LayoutParams, android.widget.LinearLayout$LayoutParams] */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.appcompat.widget.LinearLayoutCompat$LayoutParams, android.widget.LinearLayout$LayoutParams] */
    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        int i = this.mOrientation;
        if (i == 0) {
            return new LinearLayout.LayoutParams(-2, -2);
        }
        if (i == 1) {
            return new LinearLayout.LayoutParams(-1, -2);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.appcompat.widget.LinearLayoutCompat$LayoutParams, android.widget.LinearLayout$LayoutParams] */
    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.appcompat.widget.LinearLayoutCompat$LayoutParams, android.widget.LinearLayout$LayoutParams] */
    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LinearLayout.LayoutParams(layoutParams);
    }
}
