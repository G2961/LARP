package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Flow;
import androidx.constraintlayout.core.widgets.Guideline;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class Flow extends ConstraintHelper {
    public boolean mApplyElevationOnAttach;
    public boolean mApplyVisibilityOnAttach;
    public androidx.constraintlayout.core.widgets.Flow mFlow;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void applyLayoutFeaturesInConstraintSet(ConstraintLayout constraintLayout) {
        applyLayoutFeatures(constraintLayout);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [androidx.constraintlayout.core.widgets.HelperWidget, androidx.constraintlayout.core.widgets.Flow] */
    /* JADX WARN: Type inference failed for: r4v0, types: [androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure, java.lang.Object] */
    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void init(AttributeSet attributeSet) {
        super.init(attributeSet);
        int[] iArr = R$styleable.ConstraintLayout_Layout;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, iArr);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 6) {
                    this.mApplyVisibilityOnAttach = true;
                } else if (index == 22) {
                    this.mApplyElevationOnAttach = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
        ?? helperWidget = new HelperWidget();
        helperWidget.mPaddingTop = 0;
        helperWidget.mPaddingBottom = 0;
        helperWidget.mPaddingStart = 0;
        helperWidget.mPaddingEnd = 0;
        helperWidget.mResolvedPaddingLeft = 0;
        helperWidget.mResolvedPaddingRight = 0;
        helperWidget.mNeedsCallFromSolver = false;
        helperWidget.mMeasuredWidth = 0;
        helperWidget.mMeasuredHeight = 0;
        helperWidget.mMeasure = new Object();
        helperWidget.mMeasurer = null;
        helperWidget.mHorizontalStyle = -1;
        helperWidget.mVerticalStyle = -1;
        helperWidget.mFirstHorizontalStyle = -1;
        helperWidget.mFirstVerticalStyle = -1;
        helperWidget.mLastHorizontalStyle = -1;
        helperWidget.mLastVerticalStyle = -1;
        helperWidget.mHorizontalBias = 0.5f;
        helperWidget.mVerticalBias = 0.5f;
        helperWidget.mFirstHorizontalBias = 0.5f;
        helperWidget.mFirstVerticalBias = 0.5f;
        helperWidget.mLastHorizontalBias = 0.5f;
        helperWidget.mLastVerticalBias = 0.5f;
        helperWidget.mHorizontalGap = 0;
        helperWidget.mVerticalGap = 0;
        helperWidget.mHorizontalAlign = 2;
        helperWidget.mVerticalAlign = 2;
        helperWidget.mWrapMode = 0;
        helperWidget.mMaxElementsWrap = -1;
        helperWidget.mOrientation = 0;
        helperWidget.mChainList = new ArrayList();
        helperWidget.mAlignedBiggestElementsInRows = null;
        helperWidget.mAlignedBiggestElementsInCols = null;
        helperWidget.mAlignedDimensions = null;
        helperWidget.mDisplayedWidgetsCount = 0;
        this.mFlow = helperWidget;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(attributeSet, iArr);
            int indexCount2 = obtainStyledAttributes2.getIndexCount();
            for (int i2 = 0; i2 < indexCount2; i2++) {
                int index2 = obtainStyledAttributes2.getIndex(i2);
                if (index2 == 0) {
                    this.mFlow.mOrientation = obtainStyledAttributes2.getInt(index2, 0);
                } else if (index2 == 1) {
                    androidx.constraintlayout.core.widgets.Flow flow = this.mFlow;
                    int dimensionPixelSize = obtainStyledAttributes2.getDimensionPixelSize(index2, 0);
                    flow.mPaddingTop = dimensionPixelSize;
                    flow.mPaddingBottom = dimensionPixelSize;
                    flow.mPaddingStart = dimensionPixelSize;
                    flow.mPaddingEnd = dimensionPixelSize;
                } else if (index2 == 18) {
                    androidx.constraintlayout.core.widgets.Flow flow2 = this.mFlow;
                    int dimensionPixelSize2 = obtainStyledAttributes2.getDimensionPixelSize(index2, 0);
                    flow2.mPaddingStart = dimensionPixelSize2;
                    flow2.mResolvedPaddingLeft = dimensionPixelSize2;
                    flow2.mResolvedPaddingRight = dimensionPixelSize2;
                } else if (index2 == 19) {
                    this.mFlow.mPaddingEnd = obtainStyledAttributes2.getDimensionPixelSize(index2, 0);
                } else if (index2 == 2) {
                    this.mFlow.mResolvedPaddingLeft = obtainStyledAttributes2.getDimensionPixelSize(index2, 0);
                } else if (index2 == 3) {
                    this.mFlow.mPaddingTop = obtainStyledAttributes2.getDimensionPixelSize(index2, 0);
                } else if (index2 == 4) {
                    this.mFlow.mResolvedPaddingRight = obtainStyledAttributes2.getDimensionPixelSize(index2, 0);
                } else if (index2 == 5) {
                    this.mFlow.mPaddingBottom = obtainStyledAttributes2.getDimensionPixelSize(index2, 0);
                } else if (index2 == 54) {
                    this.mFlow.mWrapMode = obtainStyledAttributes2.getInt(index2, 0);
                } else if (index2 == 44) {
                    this.mFlow.mHorizontalStyle = obtainStyledAttributes2.getInt(index2, 0);
                } else if (index2 == 53) {
                    this.mFlow.mVerticalStyle = obtainStyledAttributes2.getInt(index2, 0);
                } else if (index2 == 38) {
                    this.mFlow.mFirstHorizontalStyle = obtainStyledAttributes2.getInt(index2, 0);
                } else if (index2 == 46) {
                    this.mFlow.mLastHorizontalStyle = obtainStyledAttributes2.getInt(index2, 0);
                } else if (index2 == 40) {
                    this.mFlow.mFirstVerticalStyle = obtainStyledAttributes2.getInt(index2, 0);
                } else if (index2 == 48) {
                    this.mFlow.mLastVerticalStyle = obtainStyledAttributes2.getInt(index2, 0);
                } else if (index2 == 42) {
                    this.mFlow.mHorizontalBias = obtainStyledAttributes2.getFloat(index2, 0.5f);
                } else if (index2 == 37) {
                    this.mFlow.mFirstHorizontalBias = obtainStyledAttributes2.getFloat(index2, 0.5f);
                } else if (index2 == 45) {
                    this.mFlow.mLastHorizontalBias = obtainStyledAttributes2.getFloat(index2, 0.5f);
                } else if (index2 == 39) {
                    this.mFlow.mFirstVerticalBias = obtainStyledAttributes2.getFloat(index2, 0.5f);
                } else if (index2 == 47) {
                    this.mFlow.mLastVerticalBias = obtainStyledAttributes2.getFloat(index2, 0.5f);
                } else if (index2 == 51) {
                    this.mFlow.mVerticalBias = obtainStyledAttributes2.getFloat(index2, 0.5f);
                } else if (index2 == 41) {
                    this.mFlow.mHorizontalAlign = obtainStyledAttributes2.getInt(index2, 2);
                } else if (index2 == 50) {
                    this.mFlow.mVerticalAlign = obtainStyledAttributes2.getInt(index2, 2);
                } else if (index2 == 43) {
                    this.mFlow.mHorizontalGap = obtainStyledAttributes2.getDimensionPixelSize(index2, 0);
                } else if (index2 == 52) {
                    this.mFlow.mVerticalGap = obtainStyledAttributes2.getDimensionPixelSize(index2, 0);
                } else if (index2 == 49) {
                    this.mFlow.mMaxElementsWrap = obtainStyledAttributes2.getInt(index2, -1);
                }
            }
            obtainStyledAttributes2.recycle();
        }
        this.mHelperWidget = this.mFlow;
        validateParams();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mApplyVisibilityOnAttach || this.mApplyElevationOnAttach) {
            ViewParent parent = getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                int visibility = getVisibility();
                float elevation = getElevation();
                for (int i = 0; i < this.mCount; i++) {
                    View view = (View) constraintLayout.mChildrenByIds.get(this.mIds[i]);
                    if (view != null) {
                        if (this.mApplyVisibilityOnAttach) {
                            view.setVisibility(visibility);
                        }
                        if (this.mApplyElevationOnAttach && elevation > 0.0f) {
                            view.setTranslationZ(view.getTranslationZ() + elevation);
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onMeasure(int i, int i2) {
        onMeasure(this.mFlow, i, i2);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void resolveRtl(ConstraintWidget constraintWidget, boolean z) {
        androidx.constraintlayout.core.widgets.Flow flow = this.mFlow;
        int i = flow.mPaddingStart;
        if (i <= 0 && flow.mPaddingEnd <= 0) {
            return;
        }
        if (z) {
            flow.mResolvedPaddingLeft = flow.mPaddingEnd;
            flow.mResolvedPaddingRight = i;
        } else {
            flow.mResolvedPaddingLeft = i;
            flow.mResolvedPaddingRight = flow.mPaddingEnd;
        }
    }

    @Override // android.view.View
    public final void setElevation(float f) {
        super.setElevation(f);
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ConstraintLayout)) {
            applyLayoutFeatures((ConstraintLayout) parent);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ConstraintLayout)) {
            applyLayoutFeatures((ConstraintLayout) parent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0728  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0757  */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v45 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(androidx.constraintlayout.core.widgets.Flow flow, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        ConstraintWidget[] constraintWidgetArr;
        int i7;
        int[] iArr;
        int i8;
        int i9;
        int i10;
        int i11;
        Flow.WidgetsList widgetsList;
        char c;
        ?? r12;
        int i12;
        boolean z;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Object obj;
        ConstraintWidget constraintWidget;
        boolean z2;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ArrayList arrayList;
        int i24;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (flow != null) {
            int[] iArr2 = flow.mListDimensionBehaviors;
            ConstraintAnchor constraintAnchor4 = flow.mTop;
            ConstraintAnchor constraintAnchor5 = flow.mLeft;
            ConstraintAnchor constraintAnchor6 = flow.mRight;
            ConstraintAnchor constraintAnchor7 = flow.mBottom;
            ArrayList arrayList2 = flow.mChainList;
            if (flow.mWidgetsCount > 0) {
                BasicMeasure$Measure basicMeasure$Measure = flow.mMeasure;
                ConstraintWidget constraintWidget2 = flow.mParent;
                ConstraintLayout.Measurer measurer = constraintWidget2 != null ? ((ConstraintWidgetContainer) constraintWidget2).mMeasurer : null;
                if (measurer == null) {
                    flow.mMeasuredWidth = 0;
                    flow.mMeasuredHeight = 0;
                    flow.mNeedsCallFromSolver = false;
                    setMeasuredDimension(flow.mMeasuredWidth, flow.mMeasuredHeight);
                    return;
                }
                int i25 = 0;
                while (i25 < flow.mWidgetsCount) {
                    ConstraintWidget constraintWidget3 = flow.mWidgets[i25];
                    if (constraintWidget3 == null) {
                        constraintAnchor = constraintAnchor5;
                    } else {
                        constraintAnchor = constraintAnchor5;
                        if (!(constraintWidget3 instanceof Guideline)) {
                            constraintAnchor2 = constraintAnchor6;
                            int dimensionBehaviour = constraintWidget3.getDimensionBehaviour(0);
                            constraintAnchor3 = constraintAnchor7;
                            int dimensionBehaviour2 = constraintWidget3.getDimensionBehaviour(1);
                            arrayList = arrayList2;
                            if (dimensionBehaviour == 3) {
                                i24 = i25;
                                if (constraintWidget3.mMatchConstraintDefaultWidth != 1 && dimensionBehaviour2 == 3 && constraintWidget3.mMatchConstraintDefaultHeight != 1) {
                                    i25 = i24 + 1;
                                    constraintAnchor5 = constraintAnchor;
                                    constraintAnchor6 = constraintAnchor2;
                                    constraintAnchor7 = constraintAnchor3;
                                    arrayList2 = arrayList;
                                }
                            } else {
                                i24 = i25;
                            }
                            if (dimensionBehaviour == 3) {
                                dimensionBehaviour = 2;
                            }
                            if (dimensionBehaviour2 == 3) {
                                dimensionBehaviour2 = 2;
                            }
                            basicMeasure$Measure.horizontalBehavior = dimensionBehaviour;
                            basicMeasure$Measure.verticalBehavior = dimensionBehaviour2;
                            basicMeasure$Measure.horizontalDimension = constraintWidget3.getWidth();
                            basicMeasure$Measure.verticalDimension = constraintWidget3.getHeight();
                            measurer.measure(constraintWidget3, basicMeasure$Measure);
                            constraintWidget3.setWidth(basicMeasure$Measure.measuredWidth);
                            constraintWidget3.setHeight(basicMeasure$Measure.measuredHeight);
                            constraintWidget3.setBaselineDistance(basicMeasure$Measure.measuredBaseline);
                            i25 = i24 + 1;
                            constraintAnchor5 = constraintAnchor;
                            constraintAnchor6 = constraintAnchor2;
                            constraintAnchor7 = constraintAnchor3;
                            arrayList2 = arrayList;
                        }
                    }
                    constraintAnchor2 = constraintAnchor6;
                    constraintAnchor3 = constraintAnchor7;
                    arrayList = arrayList2;
                    i24 = i25;
                    i25 = i24 + 1;
                    constraintAnchor5 = constraintAnchor;
                    constraintAnchor6 = constraintAnchor2;
                    constraintAnchor7 = constraintAnchor3;
                    arrayList2 = arrayList;
                }
            }
            ConstraintAnchor constraintAnchor8 = constraintAnchor5;
            ConstraintAnchor constraintAnchor9 = constraintAnchor6;
            ConstraintAnchor constraintAnchor10 = constraintAnchor7;
            ArrayList arrayList3 = arrayList2;
            int i26 = flow.mResolvedPaddingLeft;
            int i27 = flow.mResolvedPaddingRight;
            int i28 = flow.mPaddingTop;
            int i29 = flow.mPaddingBottom;
            int[] iArr3 = new int[2];
            int i30 = (size - i26) - i27;
            int i31 = flow.mOrientation;
            if (i31 == 1) {
                i30 = (size2 - i28) - i29;
            }
            int i32 = i30;
            if (i31 == 0) {
                if (flow.mHorizontalStyle == -1) {
                    i23 = 0;
                    flow.mHorizontalStyle = 0;
                } else {
                    i23 = 0;
                }
                i3 = i27;
                if (flow.mVerticalStyle == -1) {
                    flow.mVerticalStyle = i23;
                }
            } else {
                i3 = i27;
                if (flow.mHorizontalStyle == -1) {
                    flow.mHorizontalStyle = 0;
                }
                if (flow.mVerticalStyle == -1) {
                    flow.mVerticalStyle = 0;
                }
            }
            ConstraintWidget[] constraintWidgetArr2 = flow.mWidgets;
            int i33 = 0;
            int i34 = 0;
            while (true) {
                i4 = flow.mWidgetsCount;
                i5 = i28;
                if (i33 >= i4) {
                    break;
                }
                if (flow.mWidgets[i33].mVisibility == 8) {
                    i34++;
                }
                i33++;
                i28 = i5;
            }
            if (i34 > 0) {
                constraintWidgetArr = new ConstraintWidget[i4 - i34];
                int i35 = 0;
                int i36 = 0;
                while (i35 < flow.mWidgetsCount) {
                    ConstraintWidget constraintWidget4 = flow.mWidgets[i35];
                    ConstraintWidget[] constraintWidgetArr3 = constraintWidgetArr;
                    if (constraintWidget4.mVisibility != 8) {
                        constraintWidgetArr3[i36] = constraintWidget4;
                        i36++;
                    }
                    i35++;
                    constraintWidgetArr = constraintWidgetArr3;
                }
                i6 = i36;
            } else {
                i6 = i4;
                constraintWidgetArr = constraintWidgetArr2;
            }
            flow.mDisplayedWidgets = constraintWidgetArr;
            flow.mDisplayedWidgetsCount = i6;
            int i37 = flow.mWrapMode;
            if (i37 == 0) {
                ConstraintWidget[] constraintWidgetArr4 = constraintWidgetArr;
                int i38 = i6;
                i7 = i29;
                iArr = iArr3;
                i8 = size2;
                i9 = i26;
                i10 = i3;
                i11 = i5;
                int i39 = flow.mOrientation;
                if (i38 != 0) {
                    if (arrayList3.size() == 0) {
                        widgetsList = new Flow.WidgetsList(i39, flow.mLeft, flow.mTop, flow.mRight, flow.mBottom, i32);
                        arrayList3.add(widgetsList);
                    } else {
                        Flow.WidgetsList widgetsList2 = (Flow.WidgetsList) arrayList3.get(0);
                        widgetsList2.biggestDimension = 0;
                        widgetsList2.biggest = null;
                        widgetsList2.mWidth = 0;
                        widgetsList2.mHeight = 0;
                        widgetsList2.mStartIndex = 0;
                        widgetsList2.mCount = 0;
                        widgetsList2.mNbMatchConstraintsWidgets = 0;
                        widgetsList2.setup(i39, flow.mLeft, flow.mTop, flow.mRight, flow.mBottom, flow.mResolvedPaddingLeft, flow.mPaddingTop, flow.mResolvedPaddingRight, flow.mPaddingBottom, i32);
                        widgetsList = widgetsList2;
                    }
                    for (int i40 = 0; i40 < i38; i40++) {
                        widgetsList.add(constraintWidgetArr4[i40]);
                    }
                    c = 0;
                    iArr[0] = widgetsList.getWidth();
                    r12 = 1;
                    iArr[1] = widgetsList.getHeight();
                    int i41 = iArr[c] + i9 + i10;
                    int i42 = iArr[r12] + i11 + i7;
                    if (mode != 1073741824) {
                    }
                    if (mode2 == 1073741824) {
                    }
                    flow.mMeasuredWidth = size;
                    flow.mMeasuredHeight = i12;
                    flow.setWidth(size);
                    flow.setHeight(i12);
                    flow.mNeedsCallFromSolver = flow.mWidgetsCount > 0 ? r12 : false;
                    setMeasuredDimension(flow.mMeasuredWidth, flow.mMeasuredHeight);
                    return;
                }
            } else if (i37 == 1) {
                i7 = i29;
                iArr = iArr3;
                i8 = size2;
                i9 = i26;
                i10 = i3;
                i11 = i5;
                int i43 = i6;
                ConstraintWidget[] constraintWidgetArr5 = constraintWidgetArr;
                int i44 = flow.mOrientation;
                if (i43 != 0) {
                    arrayList3.clear();
                    Flow.WidgetsList widgetsList3 = new Flow.WidgetsList(i44, flow.mLeft, flow.mTop, flow.mRight, flow.mBottom, i32);
                    arrayList3.add(widgetsList3);
                    if (i44 == 0) {
                        int i45 = 0;
                        i13 = 0;
                        int i46 = 0;
                        while (i45 < i43) {
                            ConstraintWidget constraintWidget5 = constraintWidgetArr5[i45];
                            int widgetWidth = flow.getWidgetWidth(constraintWidget5, i32);
                            if (constraintWidget5.mListDimensionBehaviors[0] == 3) {
                                i13++;
                            }
                            int i47 = i13;
                            boolean z3 = (i46 == i32 || (flow.mHorizontalGap + i46) + widgetWidth > i32) && widgetsList3.biggest != null;
                            if (!z3 && i45 > 0 && (i15 = flow.mMaxElementsWrap) > 0 && i45 % i15 == 0) {
                                z3 = true;
                            }
                            if (z3) {
                                widgetsList3 = new Flow.WidgetsList(i44, flow.mLeft, flow.mTop, flow.mRight, flow.mBottom, i32);
                                widgetsList3.mStartIndex = i45;
                                arrayList3.add(widgetsList3);
                            } else if (i45 > 0) {
                                i46 = flow.mHorizontalGap + widgetWidth + i46;
                                widgetsList3.add(constraintWidget5);
                                i45++;
                                i13 = i47;
                            }
                            i46 = widgetWidth;
                            widgetsList3.add(constraintWidget5);
                            i45++;
                            i13 = i47;
                        }
                    } else {
                        int i48 = 0;
                        i13 = 0;
                        int i49 = 0;
                        while (i48 < i43) {
                            ConstraintWidget constraintWidget6 = constraintWidgetArr5[i48];
                            int widgetHeight = flow.getWidgetHeight(constraintWidget6, i32);
                            if (constraintWidget6.mListDimensionBehaviors[1] == 3) {
                                i13++;
                            }
                            int i50 = i13;
                            boolean z4 = (i49 == i32 || (flow.mVerticalGap + i49) + widgetHeight > i32) && widgetsList3.biggest != null;
                            if (!z4 && i48 > 0 && (i14 = flow.mMaxElementsWrap) > 0 && i48 % i14 == 0) {
                                z4 = true;
                            }
                            if (z4) {
                                widgetsList3 = new Flow.WidgetsList(i44, flow.mLeft, flow.mTop, flow.mRight, flow.mBottom, i32);
                                widgetsList3.mStartIndex = i48;
                                arrayList3.add(widgetsList3);
                            } else if (i48 > 0) {
                                i49 = flow.mVerticalGap + widgetHeight + i49;
                                widgetsList3.add(constraintWidget6);
                                i48++;
                                i13 = i50;
                            }
                            i49 = widgetHeight;
                            widgetsList3.add(constraintWidget6);
                            i48++;
                            i13 = i50;
                        }
                    }
                    int size3 = arrayList3.size();
                    int i51 = flow.mResolvedPaddingLeft;
                    int i52 = flow.mPaddingTop;
                    int i53 = flow.mResolvedPaddingRight;
                    int i54 = flow.mPaddingBottom;
                    boolean z5 = iArr2[0] == 2 || iArr2[1] == 2;
                    if (i13 > 0 && z5) {
                        for (int i55 = 0; i55 < size3; i55++) {
                            Flow.WidgetsList widgetsList4 = (Flow.WidgetsList) arrayList3.get(i55);
                            if (i44 == 0) {
                                widgetsList4.measureMatchConstraints(i32 - widgetsList4.getWidth());
                            } else {
                                widgetsList4.measureMatchConstraints(i32 - widgetsList4.getHeight());
                            }
                        }
                    }
                    int i56 = i51;
                    int i57 = i52;
                    int i58 = i53;
                    int i59 = i54;
                    ConstraintAnchor constraintAnchor11 = constraintAnchor8;
                    ConstraintAnchor constraintAnchor12 = constraintAnchor9;
                    ConstraintAnchor constraintAnchor13 = constraintAnchor10;
                    ConstraintAnchor constraintAnchor14 = constraintAnchor4;
                    int i60 = 0;
                    int i61 = 0;
                    for (int i62 = 0; i62 < size3; i62++) {
                        Flow.WidgetsList widgetsList5 = (Flow.WidgetsList) arrayList3.get(i62);
                        if (i44 == 0) {
                            if (i62 < size3 - 1) {
                                constraintAnchor13 = ((Flow.WidgetsList) arrayList3.get(i62 + 1)).biggest.mTop;
                                i59 = 0;
                            } else {
                                i59 = flow.mPaddingBottom;
                                constraintAnchor13 = constraintAnchor10;
                            }
                            ConstraintAnchor constraintAnchor15 = widgetsList5.biggest.mBottom;
                            widgetsList5.setup(i44, constraintAnchor11, constraintAnchor14, constraintAnchor12, constraintAnchor13, i56, i57, i58, i59, i32);
                            i60 = Math.max(i60, widgetsList5.getWidth());
                            int height = widgetsList5.getHeight() + i61;
                            if (i62 > 0) {
                                height += flow.mVerticalGap;
                            }
                            i61 = height;
                            constraintAnchor14 = constraintAnchor15;
                            i57 = 0;
                        } else {
                            if (i62 < size3 - 1) {
                                constraintAnchor12 = ((Flow.WidgetsList) arrayList3.get(i62 + 1)).biggest.mLeft;
                                i58 = 0;
                            } else {
                                i58 = flow.mResolvedPaddingRight;
                                constraintAnchor12 = constraintAnchor9;
                            }
                            ConstraintAnchor constraintAnchor16 = widgetsList5.biggest.mRight;
                            widgetsList5.setup(i44, constraintAnchor11, constraintAnchor14, constraintAnchor12, constraintAnchor13, i56, i57, i58, i59, i32);
                            int width = widgetsList5.getWidth() + i60;
                            int max = Math.max(i61, widgetsList5.getHeight());
                            if (i62 > 0) {
                                width += flow.mHorizontalGap;
                            }
                            i61 = max;
                            i60 = width;
                            constraintAnchor11 = constraintAnchor16;
                            i56 = 0;
                        }
                    }
                    iArr[0] = i60;
                    iArr[1] = i61;
                }
            } else {
                if (i37 == 2) {
                    ConstraintWidget[] constraintWidgetArr6 = constraintWidgetArr;
                    int i63 = i6;
                    i7 = i29;
                    iArr = iArr3;
                    i8 = size2;
                    i9 = i26;
                    i10 = i3;
                    i11 = i5;
                    int i64 = flow.mOrientation;
                    if (i64 == 0) {
                        int i65 = flow.mMaxElementsWrap;
                        if (i65 <= 0) {
                            int i66 = 0;
                            i17 = 0;
                            for (int i67 = 0; i67 < i63; i67++) {
                                if (i67 > 0) {
                                    i66 += flow.mHorizontalGap;
                                }
                                ConstraintWidget constraintWidget7 = constraintWidgetArr6[i67];
                                if (constraintWidget7 != null) {
                                    int widgetWidth2 = flow.getWidgetWidth(constraintWidget7, i32) + i66;
                                    if (widgetWidth2 > i32) {
                                        break;
                                    }
                                    i17++;
                                    i66 = widgetWidth2;
                                }
                            }
                        } else {
                            i17 = i65;
                        }
                        i16 = 0;
                    } else {
                        i16 = flow.mMaxElementsWrap;
                        if (i16 <= 0) {
                            int i68 = 0;
                            int i69 = 0;
                            for (int i70 = 0; i70 < i63; i70++) {
                                if (i70 > 0) {
                                    i68 += flow.mVerticalGap;
                                }
                                ConstraintWidget constraintWidget8 = constraintWidgetArr6[i70];
                                if (constraintWidget8 != null) {
                                    int widgetHeight2 = flow.getWidgetHeight(constraintWidget8, i32) + i68;
                                    if (widgetHeight2 > i32) {
                                        break;
                                    }
                                    i69++;
                                    i68 = widgetHeight2;
                                }
                            }
                            i16 = i69;
                        }
                        i17 = 0;
                    }
                    if (flow.mAlignedDimensions == null) {
                        flow.mAlignedDimensions = new int[2];
                    }
                    boolean z6 = (i16 == 0 && i64 == 1) || (i17 == 0 && i64 == 0);
                    while (!z6) {
                        if (i64 == 0) {
                            i16 = (int) Math.ceil(i63 / i17);
                        } else {
                            i17 = (int) Math.ceil(i63 / i16);
                        }
                        ConstraintWidget[] constraintWidgetArr7 = flow.mAlignedBiggestElementsInCols;
                        if (constraintWidgetArr7 != null && constraintWidgetArr7.length >= i17) {
                            obj = null;
                            Arrays.fill(constraintWidgetArr7, (Object) null);
                        } else {
                            obj = null;
                            flow.mAlignedBiggestElementsInCols = new ConstraintWidget[i17];
                        }
                        ConstraintWidget[] constraintWidgetArr8 = flow.mAlignedBiggestElementsInRows;
                        if (constraintWidgetArr8 != null && constraintWidgetArr8.length >= i16) {
                            Arrays.fill(constraintWidgetArr8, obj);
                        } else {
                            flow.mAlignedBiggestElementsInRows = new ConstraintWidget[i16];
                        }
                        for (int i71 = 0; i71 < i17; i71++) {
                            for (int i72 = 0; i72 < i16; i72++) {
                                int i73 = (i72 * i17) + i71;
                                if (i64 == 1) {
                                    i73 = (i71 * i16) + i72;
                                }
                                if (i73 < constraintWidgetArr6.length && (constraintWidget = constraintWidgetArr6[i73]) != null) {
                                    int widgetWidth3 = flow.getWidgetWidth(constraintWidget, i32);
                                    ConstraintWidget constraintWidget9 = flow.mAlignedBiggestElementsInCols[i71];
                                    if (constraintWidget9 == null || constraintWidget9.getWidth() < widgetWidth3) {
                                        flow.mAlignedBiggestElementsInCols[i71] = constraintWidget;
                                    }
                                    int widgetHeight3 = flow.getWidgetHeight(constraintWidget, i32);
                                    ConstraintWidget constraintWidget10 = flow.mAlignedBiggestElementsInRows[i72];
                                    if (constraintWidget10 == null || constraintWidget10.getHeight() < widgetHeight3) {
                                        flow.mAlignedBiggestElementsInRows[i72] = constraintWidget;
                                    }
                                }
                            }
                        }
                        int i74 = 0;
                        for (int i75 = 0; i75 < i17; i75++) {
                            ConstraintWidget constraintWidget11 = flow.mAlignedBiggestElementsInCols[i75];
                            if (constraintWidget11 != null) {
                                if (i75 > 0) {
                                    i74 += flow.mHorizontalGap;
                                }
                                i74 = flow.getWidgetWidth(constraintWidget11, i32) + i74;
                            }
                        }
                        int i76 = 0;
                        for (int i77 = 0; i77 < i16; i77++) {
                            ConstraintWidget constraintWidget12 = flow.mAlignedBiggestElementsInRows[i77];
                            if (constraintWidget12 != null) {
                                if (i77 > 0) {
                                    i76 += flow.mVerticalGap;
                                }
                                i76 = flow.getWidgetHeight(constraintWidget12, i32) + i76;
                            }
                        }
                        iArr[0] = i74;
                        iArr[1] = i76;
                        if (i64 == 0) {
                            if (i74 > i32 && i17 > 1) {
                                i17--;
                            }
                            z6 = true;
                        } else {
                            if (i76 > i32 && i16 > 1) {
                                i16--;
                            }
                            z6 = true;
                        }
                    }
                    z = true;
                    int[] iArr4 = flow.mAlignedDimensions;
                    iArr4[0] = i17;
                    iArr4[1] = i16;
                } else if (i37 != 3) {
                    i7 = i29;
                    iArr = iArr3;
                    i8 = size2;
                    i9 = i26;
                    i10 = i3;
                    i11 = i5;
                } else {
                    int i78 = i6;
                    int i79 = flow.mOrientation;
                    if (i78 == 0) {
                        i7 = i29;
                        iArr = iArr3;
                        i8 = size2;
                        i9 = i26;
                        i10 = i3;
                        i11 = i5;
                        z2 = true;
                    } else {
                        arrayList3.clear();
                        ConstraintWidget[] constraintWidgetArr9 = constraintWidgetArr;
                        i9 = i26;
                        i7 = i29;
                        i10 = i3;
                        i11 = i5;
                        iArr = iArr3;
                        z2 = true;
                        Flow.WidgetsList widgetsList6 = new Flow.WidgetsList(i79, flow.mLeft, flow.mTop, flow.mRight, flow.mBottom, i32);
                        arrayList3.add(widgetsList6);
                        if (i79 == 0) {
                            int i80 = 0;
                            int i81 = 0;
                            i18 = 0;
                            int i82 = 0;
                            while (i80 < i78) {
                                int i83 = i81 + 1;
                                ConstraintWidget constraintWidget13 = constraintWidgetArr9[i80];
                                int widgetWidth4 = flow.getWidgetWidth(constraintWidget13, i32);
                                int i84 = i79;
                                int i85 = i80;
                                if (constraintWidget13.mListDimensionBehaviors[0] == 3) {
                                    i18++;
                                }
                                int i86 = i18;
                                boolean z7 = (i82 == i32 || (flow.mHorizontalGap + i82) + widgetWidth4 > i32) && widgetsList6.biggest != null;
                                if (!z7 && i85 > 0 && (i22 = flow.mMaxElementsWrap) > 0 && i83 > i22) {
                                    z7 = true;
                                }
                                if (z7) {
                                    i79 = i84;
                                    i20 = size2;
                                    i21 = i85;
                                    widgetsList6 = new Flow.WidgetsList(i79, flow.mLeft, flow.mTop, flow.mRight, flow.mBottom, i32);
                                    widgetsList6.mStartIndex = i21;
                                    arrayList3.add(widgetsList6);
                                    i82 = widgetWidth4;
                                    i81 = i83;
                                } else {
                                    i20 = size2;
                                    i79 = i84;
                                    i21 = i85;
                                    i82 = i21 > 0 ? flow.mHorizontalGap + widgetWidth4 + i82 : widgetWidth4;
                                    i81 = 0;
                                }
                                widgetsList6.add(constraintWidget13);
                                i80 = i21 + 1;
                                i18 = i86;
                                size2 = i20;
                            }
                            i8 = size2;
                        } else {
                            i8 = size2;
                            int i87 = 0;
                            int i88 = 0;
                            int i89 = 0;
                            while (i87 < i78) {
                                ConstraintWidget constraintWidget14 = constraintWidgetArr9[i87];
                                int widgetHeight4 = flow.getWidgetHeight(constraintWidget14, i32);
                                if (constraintWidget14.mListDimensionBehaviors[1] == 3) {
                                    i88++;
                                }
                                int i90 = i88;
                                boolean z8 = (i89 == i32 || (flow.mVerticalGap + i89) + widgetHeight4 > i32) && widgetsList6.biggest != null;
                                if (!z8 && i87 > 0 && (i19 = flow.mMaxElementsWrap) > 0 && i19 < 0) {
                                    z8 = true;
                                }
                                if (z8) {
                                    widgetsList6 = new Flow.WidgetsList(i79, flow.mLeft, flow.mTop, flow.mRight, flow.mBottom, i32);
                                    widgetsList6.mStartIndex = i87;
                                    arrayList3.add(widgetsList6);
                                } else if (i87 > 0) {
                                    i89 = flow.mVerticalGap + widgetHeight4 + i89;
                                    widgetsList6.add(constraintWidget14);
                                    i87++;
                                    i88 = i90;
                                }
                                i89 = widgetHeight4;
                                widgetsList6.add(constraintWidget14);
                                i87++;
                                i88 = i90;
                            }
                            i18 = i88;
                        }
                        int size4 = arrayList3.size();
                        int i91 = flow.mResolvedPaddingLeft;
                        int i92 = flow.mPaddingTop;
                        int i93 = flow.mResolvedPaddingRight;
                        int i94 = flow.mPaddingBottom;
                        boolean z9 = iArr2[0] == 2 || iArr2[1] == 2;
                        if (i18 > 0 && z9) {
                            for (int i95 = 0; i95 < size4; i95++) {
                                Flow.WidgetsList widgetsList7 = (Flow.WidgetsList) arrayList3.get(i95);
                                if (i79 == 0) {
                                    widgetsList7.measureMatchConstraints(i32 - widgetsList7.getWidth());
                                } else {
                                    widgetsList7.measureMatchConstraints(i32 - widgetsList7.getHeight());
                                }
                            }
                        }
                        int i96 = i91;
                        int i97 = i92;
                        int i98 = i93;
                        int i99 = i94;
                        ConstraintAnchor constraintAnchor17 = constraintAnchor8;
                        ConstraintAnchor constraintAnchor18 = constraintAnchor9;
                        ConstraintAnchor constraintAnchor19 = constraintAnchor10;
                        ConstraintAnchor constraintAnchor20 = constraintAnchor4;
                        int i100 = 0;
                        int i101 = 0;
                        for (int i102 = 0; i102 < size4; i102++) {
                            Flow.WidgetsList widgetsList8 = (Flow.WidgetsList) arrayList3.get(i102);
                            if (i79 == 0) {
                                if (i102 < size4 - 1) {
                                    constraintAnchor19 = ((Flow.WidgetsList) arrayList3.get(i102 + 1)).biggest.mTop;
                                    i99 = 0;
                                } else {
                                    i99 = flow.mPaddingBottom;
                                    constraintAnchor19 = constraintAnchor10;
                                }
                                ConstraintAnchor constraintAnchor21 = widgetsList8.biggest.mBottom;
                                widgetsList8.setup(i79, constraintAnchor17, constraintAnchor20, constraintAnchor18, constraintAnchor19, i96, i97, i98, i99, i32);
                                i100 = Math.max(i100, widgetsList8.getWidth());
                                int height2 = widgetsList8.getHeight() + i101;
                                if (i102 > 0) {
                                    height2 += flow.mVerticalGap;
                                }
                                i101 = height2;
                                constraintAnchor20 = constraintAnchor21;
                                i97 = 0;
                            } else {
                                if (i102 < size4 - 1) {
                                    constraintAnchor18 = ((Flow.WidgetsList) arrayList3.get(i102 + 1)).biggest.mLeft;
                                    i98 = 0;
                                } else {
                                    i98 = flow.mResolvedPaddingRight;
                                    constraintAnchor18 = constraintAnchor9;
                                }
                                ConstraintAnchor constraintAnchor22 = widgetsList8.biggest.mRight;
                                widgetsList8.setup(i79, constraintAnchor17, constraintAnchor20, constraintAnchor18, constraintAnchor19, i96, i97, i98, i99, i32);
                                int width2 = widgetsList8.getWidth() + i100;
                                int max2 = Math.max(i101, widgetsList8.getHeight());
                                if (i102 > 0) {
                                    width2 += flow.mHorizontalGap;
                                }
                                i101 = max2;
                                i100 = width2;
                                constraintAnchor17 = constraintAnchor22;
                                i96 = 0;
                            }
                        }
                        iArr[0] = i100;
                        iArr[1] = i101;
                    }
                    z = z2;
                }
                c = 0;
                r12 = z;
                int i412 = iArr[c] + i9 + i10;
                int i422 = iArr[r12] + i11 + i7;
                if (mode != 1073741824) {
                    if (mode == Integer.MIN_VALUE) {
                        size = Math.min(i412, size);
                    } else {
                        size = mode == 0 ? i412 : 0;
                    }
                }
                if (mode2 == 1073741824) {
                    i12 = i8;
                } else if (mode2 == Integer.MIN_VALUE) {
                    i12 = Math.min(i422, i8);
                } else {
                    i12 = mode2 == 0 ? i422 : 0;
                }
                flow.mMeasuredWidth = size;
                flow.mMeasuredHeight = i12;
                flow.setWidth(size);
                flow.setHeight(i12);
                flow.mNeedsCallFromSolver = flow.mWidgetsCount > 0 ? r12 : false;
                setMeasuredDimension(flow.mMeasuredWidth, flow.mMeasuredHeight);
                return;
            }
            z = true;
            c = 0;
            r12 = z;
            int i4122 = iArr[c] + i9 + i10;
            int i4222 = iArr[r12] + i11 + i7;
            if (mode != 1073741824) {
            }
            if (mode2 == 1073741824) {
            }
            flow.mMeasuredWidth = size;
            flow.mMeasuredHeight = i12;
            flow.setWidth(size);
            flow.setHeight(i12);
            flow.mNeedsCallFromSolver = flow.mWidgetsCount > 0 ? r12 : false;
            setMeasuredDimension(flow.mMeasuredWidth, flow.mMeasuredHeight);
            return;
        }
        setMeasuredDimension(0, 0);
    }
}
