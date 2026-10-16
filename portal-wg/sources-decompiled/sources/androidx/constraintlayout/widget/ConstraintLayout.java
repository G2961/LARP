package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable$Type$EnumUnboxingSharedUtility;
import androidx.constraintlayout.core.widgets.Chain;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure;
import androidx.constraintlayout.core.widgets.analyzer.ChainRun;
import androidx.constraintlayout.core.widgets.analyzer.DependencyGraph;
import androidx.constraintlayout.core.widgets.analyzer.GuidelineReference;
import androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.core.view.MenuHostHelper;
import androidx.datastore.preferences.PreferencesProto$Value;
import com.google.android.material.appbar.ViewOffsetHelper;
import com.portal.wg.lite.crypto.KeyPair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    public final SparseArray mChildrenByIds;
    public final ArrayList mConstraintHelpers;
    public ConstraintSet mConstraintSet;
    public int mConstraintSetId;
    public HashMap mDesignIds;
    public boolean mDirtyHierarchy;
    public final ConstraintWidgetContainer mLayoutWidget;
    public int mMaxHeight;
    public int mMaxWidth;
    public final Measurer mMeasurer;
    public int mMinHeight;
    public int mMinWidth;
    public int mOnMeasureHeightMeasureSpec;
    public int mOnMeasureWidthMeasureSpec;
    public int mOptimizationLevel;
    public final SparseArray mTempMapIdToWidget;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int baselineMargin;
        public int baselineToBaseline;
        public int baselineToBottom;
        public int baselineToTop;
        public int bottomToBottom;
        public int bottomToTop;
        public float circleAngle;
        public int circleConstraint;
        public int circleRadius;
        public boolean constrainedHeight;
        public boolean constrainedWidth;
        public String constraintTag;
        public String dimensionRatio;
        public int editorAbsoluteX;
        public int editorAbsoluteY;
        public int endToEnd;
        public int endToStart;
        public int goneBaselineMargin;
        public int goneBottomMargin;
        public int goneEndMargin;
        public int goneLeftMargin;
        public int goneRightMargin;
        public int goneStartMargin;
        public int goneTopMargin;
        public int guideBegin;
        public int guideEnd;
        public float guidePercent;
        public boolean guidelineUseRtl;
        public float horizontalBias;
        public int horizontalChainStyle;
        public boolean horizontalDimensionFixed;
        public float horizontalWeight;
        public boolean isGuideline;
        public boolean isHelper;
        public int leftToLeft;
        public int leftToRight;
        public int matchConstraintDefaultHeight;
        public int matchConstraintDefaultWidth;
        public int matchConstraintMaxHeight;
        public int matchConstraintMaxWidth;
        public int matchConstraintMinHeight;
        public int matchConstraintMinWidth;
        public float matchConstraintPercentHeight;
        public float matchConstraintPercentWidth;
        public boolean needsBaseline;
        public int orientation;
        public int resolveGoneLeftMargin;
        public int resolveGoneRightMargin;
        public int resolvedGuideBegin;
        public int resolvedGuideEnd;
        public float resolvedGuidePercent;
        public float resolvedHorizontalBias;
        public int resolvedLeftToLeft;
        public int resolvedLeftToRight;
        public int resolvedRightToLeft;
        public int resolvedRightToRight;
        public int rightToLeft;
        public int rightToRight;
        public int startToEnd;
        public int startToStart;
        public int topToBottom;
        public int topToTop;
        public float verticalBias;
        public int verticalChainStyle;
        public boolean verticalDimensionFixed;
        public float verticalWeight;
        public ConstraintWidget widget;
        public int wrapBehaviorInParent;

        /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
        /* loaded from: classes.dex */
        public abstract class Table {
            public static final SparseIntArray map;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                map = sparseIntArray;
                sparseIntArray.append(98, 64);
                sparseIntArray.append(75, 65);
                sparseIntArray.append(84, 8);
                sparseIntArray.append(85, 9);
                sparseIntArray.append(87, 10);
                sparseIntArray.append(88, 11);
                sparseIntArray.append(94, 12);
                sparseIntArray.append(93, 13);
                sparseIntArray.append(65, 14);
                sparseIntArray.append(64, 15);
                sparseIntArray.append(60, 16);
                sparseIntArray.append(62, 52);
                sparseIntArray.append(61, 53);
                sparseIntArray.append(66, 2);
                sparseIntArray.append(68, 3);
                sparseIntArray.append(67, 4);
                sparseIntArray.append(103, 49);
                sparseIntArray.append(104, 50);
                sparseIntArray.append(72, 5);
                sparseIntArray.append(73, 6);
                sparseIntArray.append(74, 7);
                sparseIntArray.append(55, 67);
                sparseIntArray.append(0, 1);
                sparseIntArray.append(89, 17);
                sparseIntArray.append(90, 18);
                sparseIntArray.append(71, 19);
                sparseIntArray.append(70, 20);
                sparseIntArray.append(108, 21);
                sparseIntArray.append(111, 22);
                sparseIntArray.append(109, 23);
                sparseIntArray.append(106, 24);
                sparseIntArray.append(110, 25);
                sparseIntArray.append(107, 26);
                sparseIntArray.append(105, 55);
                sparseIntArray.append(112, 54);
                sparseIntArray.append(80, 29);
                sparseIntArray.append(95, 30);
                sparseIntArray.append(69, 44);
                sparseIntArray.append(82, 45);
                sparseIntArray.append(97, 46);
                sparseIntArray.append(81, 47);
                sparseIntArray.append(96, 48);
                sparseIntArray.append(58, 27);
                sparseIntArray.append(57, 28);
                sparseIntArray.append(99, 31);
                sparseIntArray.append(76, 32);
                sparseIntArray.append(101, 33);
                sparseIntArray.append(100, 34);
                sparseIntArray.append(102, 35);
                sparseIntArray.append(78, 36);
                sparseIntArray.append(77, 37);
                sparseIntArray.append(79, 38);
                sparseIntArray.append(83, 39);
                sparseIntArray.append(92, 40);
                sparseIntArray.append(86, 41);
                sparseIntArray.append(63, 42);
                sparseIntArray.append(59, 43);
                sparseIntArray.append(91, 51);
                sparseIntArray.append(114, 66);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0082  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void resolveLayoutDirection(int i) {
            boolean z;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i7 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i);
            boolean z2 = false;
            if (1 == getLayoutDirection()) {
                z = true;
            } else {
                z = false;
            }
            this.resolvedRightToLeft = -1;
            this.resolvedRightToRight = -1;
            this.resolvedLeftToLeft = -1;
            this.resolvedLeftToRight = -1;
            this.resolveGoneLeftMargin = this.goneLeftMargin;
            this.resolveGoneRightMargin = this.goneRightMargin;
            float f = this.horizontalBias;
            this.resolvedHorizontalBias = f;
            int i8 = this.guideBegin;
            this.resolvedGuideBegin = i8;
            int i9 = this.guideEnd;
            this.resolvedGuideEnd = i9;
            float f2 = this.guidePercent;
            this.resolvedGuidePercent = f2;
            if (z) {
                int i10 = this.startToEnd;
                if (i10 != -1) {
                    this.resolvedRightToLeft = i10;
                } else {
                    int i11 = this.startToStart;
                    if (i11 != -1) {
                        this.resolvedRightToRight = i11;
                    }
                    i2 = this.endToStart;
                    if (i2 != -1) {
                        this.resolvedLeftToRight = i2;
                        z2 = true;
                    }
                    i3 = this.endToEnd;
                    if (i3 != -1) {
                        this.resolvedLeftToLeft = i3;
                        z2 = true;
                    }
                    i4 = this.goneStartMargin;
                    if (i4 != Integer.MIN_VALUE) {
                        this.resolveGoneRightMargin = i4;
                    }
                    i5 = this.goneEndMargin;
                    if (i5 != Integer.MIN_VALUE) {
                        this.resolveGoneLeftMargin = i5;
                    }
                    if (z2) {
                        this.resolvedHorizontalBias = 1.0f - f;
                    }
                    if (this.isGuideline && this.orientation == 1 && this.guidelineUseRtl) {
                        if (f2 == -1.0f) {
                            this.resolvedGuidePercent = 1.0f - f2;
                            this.resolvedGuideBegin = -1;
                            this.resolvedGuideEnd = -1;
                        } else if (i8 != -1) {
                            this.resolvedGuideEnd = i8;
                            this.resolvedGuideBegin = -1;
                            this.resolvedGuidePercent = -1.0f;
                        } else if (i9 != -1) {
                            this.resolvedGuideBegin = i9;
                            this.resolvedGuideEnd = -1;
                            this.resolvedGuidePercent = -1.0f;
                        }
                    }
                }
                z2 = true;
                i2 = this.endToStart;
                if (i2 != -1) {
                }
                i3 = this.endToEnd;
                if (i3 != -1) {
                }
                i4 = this.goneStartMargin;
                if (i4 != Integer.MIN_VALUE) {
                }
                i5 = this.goneEndMargin;
                if (i5 != Integer.MIN_VALUE) {
                }
                if (z2) {
                }
                if (this.isGuideline) {
                    if (f2 == -1.0f) {
                    }
                }
            } else {
                int i12 = this.startToEnd;
                if (i12 != -1) {
                    this.resolvedLeftToRight = i12;
                }
                int i13 = this.startToStart;
                if (i13 != -1) {
                    this.resolvedLeftToLeft = i13;
                }
                int i14 = this.endToStart;
                if (i14 != -1) {
                    this.resolvedRightToLeft = i14;
                }
                int i15 = this.endToEnd;
                if (i15 != -1) {
                    this.resolvedRightToRight = i15;
                }
                int i16 = this.goneStartMargin;
                if (i16 != Integer.MIN_VALUE) {
                    this.resolveGoneLeftMargin = i16;
                }
                int i17 = this.goneEndMargin;
                if (i17 != Integer.MIN_VALUE) {
                    this.resolveGoneRightMargin = i17;
                }
            }
            if (this.endToStart == -1 && this.endToEnd == -1 && this.startToStart == -1 && this.startToEnd == -1) {
                int i18 = this.rightToLeft;
                if (i18 != -1) {
                    this.resolvedRightToLeft = i18;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i7 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i7;
                    }
                } else {
                    int i19 = this.rightToRight;
                    if (i19 != -1) {
                        this.resolvedRightToRight = i19;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i7 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i7;
                        }
                    }
                }
                int i20 = this.leftToLeft;
                if (i20 != -1) {
                    this.resolvedLeftToLeft = i20;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin <= 0 && i6 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).leftMargin = i6;
                        return;
                    }
                    return;
                }
                int i21 = this.leftToRight;
                if (i21 != -1) {
                    this.resolvedLeftToRight = i21;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin <= 0 && i6 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).leftMargin = i6;
                    }
                }
            }
        }

        public final void validate() {
            this.isGuideline = false;
            this.horizontalDimensionFixed = true;
            this.verticalDimensionFixed = true;
            int i = ((ViewGroup.MarginLayoutParams) this).width;
            if (i == -2 && this.constrainedWidth) {
                this.horizontalDimensionFixed = false;
                if (this.matchConstraintDefaultWidth == 0) {
                    this.matchConstraintDefaultWidth = 1;
                }
            }
            int i2 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i2 == -2 && this.constrainedHeight) {
                this.verticalDimensionFixed = false;
                if (this.matchConstraintDefaultHeight == 0) {
                    this.matchConstraintDefaultHeight = 1;
                }
            }
            if (i == 0 || i == -1) {
                this.horizontalDimensionFixed = false;
                if (i == 0 && this.matchConstraintDefaultWidth == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.constrainedWidth = true;
                }
            }
            if (i2 == 0 || i2 == -1) {
                this.verticalDimensionFixed = false;
                if (i2 == 0 && this.matchConstraintDefaultHeight == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.constrainedHeight = true;
                }
            }
            if (this.guidePercent == -1.0f && this.guideBegin == -1 && this.guideEnd == -1) {
                return;
            }
            this.isGuideline = true;
            this.horizontalDimensionFixed = true;
            this.verticalDimensionFixed = true;
            if (!(this.widget instanceof androidx.constraintlayout.core.widgets.Guideline)) {
                this.widget = new androidx.constraintlayout.core.widgets.Guideline();
            }
            ((androidx.constraintlayout.core.widgets.Guideline) this.widget).setOrientation(this.orientation);
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class Measurer {
        public final ConstraintLayout layout;
        public int layoutHeightSpec;
        public int layoutWidthSpec;
        public int paddingBottom;
        public int paddingHeight;
        public int paddingTop;
        public int paddingWidth;

        public Measurer(ConstraintLayout constraintLayout) {
            this.layout = constraintLayout;
        }

        public static boolean isSimilarSpec(int i, int i2, int i3) {
            if (i != i2) {
                int mode = View.MeasureSpec.getMode(i);
                View.MeasureSpec.getSize(i);
                int mode2 = View.MeasureSpec.getMode(i2);
                int size = View.MeasureSpec.getSize(i2);
                if (mode2 == 1073741824) {
                    if ((mode == Integer.MIN_VALUE || mode == 0) && i3 == size) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return true;
        }

        public final void measure(ConstraintWidget constraintWidget, BasicMeasure$Measure basicMeasure$Measure) {
            int makeMeasureSpec;
            int makeMeasureSpec2;
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            int i;
            int i2;
            int i3;
            boolean z7;
            int measuredWidth;
            int baseline;
            int i4;
            boolean z8;
            boolean z9;
            boolean z10;
            boolean z11;
            boolean z12;
            int i5;
            boolean z13;
            boolean z14;
            int i6;
            if (constraintWidget != null) {
                ConstraintAnchor constraintAnchor = constraintWidget.mRight;
                ConstraintAnchor constraintAnchor2 = constraintWidget.mLeft;
                if (constraintWidget.mVisibility == 8) {
                    basicMeasure$Measure.measuredWidth = 0;
                    basicMeasure$Measure.measuredHeight = 0;
                    basicMeasure$Measure.measuredBaseline = 0;
                    return;
                }
                if (constraintWidget.mParent != null) {
                    int i7 = basicMeasure$Measure.horizontalBehavior;
                    int i8 = basicMeasure$Measure.verticalBehavior;
                    int i9 = basicMeasure$Measure.horizontalDimension;
                    int i10 = basicMeasure$Measure.verticalDimension;
                    int i11 = this.paddingTop + this.paddingBottom;
                    int i12 = this.paddingWidth;
                    View view = constraintWidget.mCompanionWidget;
                    int ordinal = SolverVariable$Type$EnumUnboxingSharedUtility.ordinal(i7);
                    if (ordinal != 0) {
                        if (ordinal != 1) {
                            if (ordinal != 2) {
                                if (ordinal != 3) {
                                    makeMeasureSpec = 0;
                                } else {
                                    int i13 = this.layoutWidthSpec;
                                    if (constraintAnchor2 != null) {
                                        i6 = constraintAnchor2.mMargin;
                                    } else {
                                        i6 = 0;
                                    }
                                    if (constraintAnchor != null) {
                                        i6 += constraintAnchor.mMargin;
                                    }
                                    makeMeasureSpec = ViewGroup.getChildMeasureSpec(i13, i12 + i6, -1);
                                }
                            } else {
                                makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.layoutWidthSpec, i12, -2);
                                if (constraintWidget.mMatchConstraintDefaultWidth == 1) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                int i14 = basicMeasure$Measure.measureStrategy;
                                if (i14 == 1 || i14 == 2) {
                                    if (view.getMeasuredHeight() == constraintWidget.getHeight()) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    if (basicMeasure$Measure.measureStrategy == 2 || !z13 || ((z13 && z14) || constraintWidget.isResolvedHorizontally())) {
                                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(constraintWidget.getWidth(), 1073741824);
                                    }
                                }
                            }
                        } else {
                            makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.layoutWidthSpec, i12, -2);
                        }
                    } else {
                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
                    }
                    int ordinal2 = SolverVariable$Type$EnumUnboxingSharedUtility.ordinal(i8);
                    if (ordinal2 != 0) {
                        if (ordinal2 != 1) {
                            if (ordinal2 != 2) {
                                if (ordinal2 != 3) {
                                    makeMeasureSpec2 = 0;
                                } else {
                                    int i15 = this.layoutHeightSpec;
                                    if (constraintAnchor2 != null) {
                                        i5 = constraintWidget.mTop.mMargin;
                                    } else {
                                        i5 = 0;
                                    }
                                    if (constraintAnchor != null) {
                                        i5 += constraintWidget.mBottom.mMargin;
                                    }
                                    makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i15, i11 + i5, -1);
                                }
                            } else {
                                makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.layoutHeightSpec, i11, -2);
                                if (constraintWidget.mMatchConstraintDefaultHeight == 1) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                int i16 = basicMeasure$Measure.measureStrategy;
                                if (i16 == 1 || i16 == 2) {
                                    if (view.getMeasuredWidth() == constraintWidget.getWidth()) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (basicMeasure$Measure.measureStrategy == 2 || !z11 || ((z11 && z12) || constraintWidget.isResolvedVertically())) {
                                        makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(constraintWidget.getHeight(), 1073741824);
                                    }
                                }
                            }
                        } else {
                            makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.layoutHeightSpec, i11, -2);
                        }
                    } else {
                        makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
                    }
                    ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget.mParent;
                    ConstraintLayout constraintLayout = ConstraintLayout.this;
                    if (constraintWidgetContainer != null && Chain.enabled(constraintLayout.mOptimizationLevel, 256) && view.getMeasuredWidth() == constraintWidget.getWidth() && view.getMeasuredWidth() < constraintWidgetContainer.getWidth() && view.getMeasuredHeight() == constraintWidget.getHeight() && view.getMeasuredHeight() < constraintWidgetContainer.getHeight() && view.getBaseline() == constraintWidget.mBaselineDistance && !constraintWidget.isMeasureRequested() && isSimilarSpec(constraintWidget.mLastHorizontalMeasureSpec, makeMeasureSpec, constraintWidget.getWidth()) && isSimilarSpec(constraintWidget.mLastVerticalMeasureSpec, makeMeasureSpec2, constraintWidget.getHeight())) {
                        basicMeasure$Measure.measuredWidth = constraintWidget.getWidth();
                        basicMeasure$Measure.measuredHeight = constraintWidget.getHeight();
                        basicMeasure$Measure.measuredBaseline = constraintWidget.mBaselineDistance;
                        return;
                    }
                    if (i7 == 3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i8 == 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i8 != 4 && i8 != 1) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (i7 != 4 && i7 != 1) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    if (z && constraintWidget.mDimensionRatio > 0.0f) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z2 && constraintWidget.mDimensionRatio > 0.0f) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (view == null) {
                        return;
                    }
                    LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
                    int i17 = basicMeasure$Measure.measureStrategy;
                    if (i17 != 1 && i17 != 2 && z && constraintWidget.mMatchConstraintDefaultWidth == 0 && z2 && constraintWidget.mMatchConstraintDefaultHeight == 0) {
                        z7 = false;
                        measuredWidth = 0;
                        baseline = 0;
                        i4 = -1;
                        i2 = 0;
                    } else {
                        if ((view instanceof Flow) && (constraintWidget instanceof androidx.constraintlayout.core.widgets.Flow)) {
                            ((Flow) view).onMeasure((androidx.constraintlayout.core.widgets.Flow) constraintWidget, makeMeasureSpec, makeMeasureSpec2);
                        } else {
                            view.measure(makeMeasureSpec, makeMeasureSpec2);
                        }
                        constraintWidget.mLastHorizontalMeasureSpec = makeMeasureSpec;
                        constraintWidget.mLastVerticalMeasureSpec = makeMeasureSpec2;
                        constraintWidget.mMeasureRequested = false;
                        int measuredWidth2 = view.getMeasuredWidth();
                        int measuredHeight = view.getMeasuredHeight();
                        int baseline2 = view.getBaseline();
                        int i18 = constraintWidget.mMatchConstraintMinWidth;
                        if (i18 > 0) {
                            i = Math.max(i18, measuredWidth2);
                        } else {
                            i = measuredWidth2;
                        }
                        int i19 = constraintWidget.mMatchConstraintMaxWidth;
                        if (i19 > 0) {
                            i = Math.min(i19, i);
                        }
                        int i20 = constraintWidget.mMatchConstraintMinHeight;
                        if (i20 > 0) {
                            i2 = Math.max(i20, measuredHeight);
                        } else {
                            i2 = measuredHeight;
                        }
                        int i21 = makeMeasureSpec2;
                        int i22 = constraintWidget.mMatchConstraintMaxHeight;
                        if (i22 > 0) {
                            i2 = Math.min(i22, i2);
                        }
                        if (!Chain.enabled(constraintLayout.mOptimizationLevel, 1)) {
                            if (z5 && z3) {
                                i = (int) ((i2 * constraintWidget.mDimensionRatio) + 0.5f);
                            } else if (z6 && z4) {
                                i2 = (int) ((i / constraintWidget.mDimensionRatio) + 0.5f);
                            }
                        }
                        if (measuredWidth2 == i && measuredHeight == i2) {
                            baseline = baseline2;
                            measuredWidth = i;
                            z7 = false;
                        } else {
                            if (measuredWidth2 != i) {
                                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
                            }
                            if (measuredHeight != i2) {
                                i3 = View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
                            } else {
                                i3 = i21;
                            }
                            view.measure(makeMeasureSpec, i3);
                            constraintWidget.mLastHorizontalMeasureSpec = makeMeasureSpec;
                            constraintWidget.mLastVerticalMeasureSpec = i3;
                            z7 = false;
                            constraintWidget.mMeasureRequested = false;
                            measuredWidth = view.getMeasuredWidth();
                            int measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            i2 = measuredHeight2;
                        }
                        i4 = -1;
                    }
                    if (baseline != i4) {
                        z8 = true;
                    } else {
                        z8 = z7;
                    }
                    if (measuredWidth == basicMeasure$Measure.horizontalDimension && i2 == basicMeasure$Measure.verticalDimension) {
                        z9 = z7;
                    } else {
                        z9 = true;
                    }
                    basicMeasure$Measure.measuredNeedsSolverPass = z9;
                    if (layoutParams.needsBaseline) {
                        z10 = true;
                    } else {
                        z10 = z8;
                    }
                    if (z10 && baseline != -1 && constraintWidget.mBaselineDistance != baseline) {
                        basicMeasure$Measure.measuredNeedsSolverPass = true;
                    }
                    basicMeasure$Measure.measuredWidth = measuredWidth;
                    basicMeasure$Measure.measuredHeight = i2;
                    basicMeasure$Measure.measuredHasBaseline = z10;
                    basicMeasure$Measure.measuredBaseline = baseline;
                }
            }
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new Measurer(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((ConstraintHelper) arrayList.get(i)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i3 = (int) ((parseInt / 1080.0f) * width);
                        int i4 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i3;
                        float f2 = i4;
                        float f3 = i3 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float parseInt4 = i4 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f3, f2, f3, parseInt4, paint);
                        canvas.drawLine(f3, parseInt4, f, parseInt4, paint);
                        canvas.drawLine(f, parseInt4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, parseInt4, paint);
                        canvas.drawLine(f, parseInt4, f3, f2, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.mDirtyHierarchy = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return generateDefaultLayoutParams();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, java.lang.Object, androidx.constraintlayout.widget.ConstraintLayout$LayoutParams] */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ?? marginLayoutParams = new ViewGroup.MarginLayoutParams(context, attributeSet);
        marginLayoutParams.guideBegin = -1;
        marginLayoutParams.guideEnd = -1;
        marginLayoutParams.guidePercent = -1.0f;
        marginLayoutParams.guidelineUseRtl = true;
        marginLayoutParams.leftToLeft = -1;
        marginLayoutParams.leftToRight = -1;
        marginLayoutParams.rightToLeft = -1;
        marginLayoutParams.rightToRight = -1;
        marginLayoutParams.topToTop = -1;
        marginLayoutParams.topToBottom = -1;
        marginLayoutParams.bottomToTop = -1;
        marginLayoutParams.bottomToBottom = -1;
        marginLayoutParams.baselineToBaseline = -1;
        marginLayoutParams.baselineToTop = -1;
        marginLayoutParams.baselineToBottom = -1;
        marginLayoutParams.circleConstraint = -1;
        marginLayoutParams.circleRadius = 0;
        marginLayoutParams.circleAngle = 0.0f;
        marginLayoutParams.startToEnd = -1;
        marginLayoutParams.startToStart = -1;
        marginLayoutParams.endToStart = -1;
        marginLayoutParams.endToEnd = -1;
        marginLayoutParams.goneLeftMargin = Integer.MIN_VALUE;
        marginLayoutParams.goneTopMargin = Integer.MIN_VALUE;
        marginLayoutParams.goneRightMargin = Integer.MIN_VALUE;
        marginLayoutParams.goneBottomMargin = Integer.MIN_VALUE;
        marginLayoutParams.goneStartMargin = Integer.MIN_VALUE;
        marginLayoutParams.goneEndMargin = Integer.MIN_VALUE;
        marginLayoutParams.goneBaselineMargin = Integer.MIN_VALUE;
        marginLayoutParams.baselineMargin = 0;
        marginLayoutParams.horizontalBias = 0.5f;
        marginLayoutParams.verticalBias = 0.5f;
        marginLayoutParams.dimensionRatio = null;
        marginLayoutParams.horizontalWeight = -1.0f;
        marginLayoutParams.verticalWeight = -1.0f;
        marginLayoutParams.horizontalChainStyle = 0;
        marginLayoutParams.verticalChainStyle = 0;
        marginLayoutParams.matchConstraintDefaultWidth = 0;
        marginLayoutParams.matchConstraintDefaultHeight = 0;
        marginLayoutParams.matchConstraintMinWidth = 0;
        marginLayoutParams.matchConstraintMinHeight = 0;
        marginLayoutParams.matchConstraintMaxWidth = 0;
        marginLayoutParams.matchConstraintMaxHeight = 0;
        marginLayoutParams.matchConstraintPercentWidth = 1.0f;
        marginLayoutParams.matchConstraintPercentHeight = 1.0f;
        marginLayoutParams.editorAbsoluteX = -1;
        marginLayoutParams.editorAbsoluteY = -1;
        marginLayoutParams.orientation = -1;
        marginLayoutParams.constrainedWidth = false;
        marginLayoutParams.constrainedHeight = false;
        marginLayoutParams.constraintTag = null;
        marginLayoutParams.wrapBehaviorInParent = 0;
        marginLayoutParams.horizontalDimensionFixed = true;
        marginLayoutParams.verticalDimensionFixed = true;
        marginLayoutParams.needsBaseline = false;
        marginLayoutParams.isGuideline = false;
        marginLayoutParams.isHelper = false;
        marginLayoutParams.resolvedLeftToLeft = -1;
        marginLayoutParams.resolvedLeftToRight = -1;
        marginLayoutParams.resolvedRightToLeft = -1;
        marginLayoutParams.resolvedRightToRight = -1;
        marginLayoutParams.resolveGoneLeftMargin = Integer.MIN_VALUE;
        marginLayoutParams.resolveGoneRightMargin = Integer.MIN_VALUE;
        marginLayoutParams.resolvedHorizontalBias = 0.5f;
        marginLayoutParams.widget = new ConstraintWidget();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            int i2 = LayoutParams.Table.map.get(index);
            switch (i2) {
                case 1:
                    marginLayoutParams.orientation = obtainStyledAttributes.getInt(index, marginLayoutParams.orientation);
                    break;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    int resourceId = obtainStyledAttributes.getResourceId(index, marginLayoutParams.circleConstraint);
                    marginLayoutParams.circleConstraint = resourceId;
                    if (resourceId == -1) {
                        marginLayoutParams.circleConstraint = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    marginLayoutParams.circleRadius = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.circleRadius);
                    break;
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    float f = obtainStyledAttributes.getFloat(index, marginLayoutParams.circleAngle) % 360.0f;
                    marginLayoutParams.circleAngle = f;
                    if (f < 0.0f) {
                        marginLayoutParams.circleAngle = (360.0f - f) % 360.0f;
                        break;
                    } else {
                        break;
                    }
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    marginLayoutParams.guideBegin = obtainStyledAttributes.getDimensionPixelOffset(index, marginLayoutParams.guideBegin);
                    break;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    marginLayoutParams.guideEnd = obtainStyledAttributes.getDimensionPixelOffset(index, marginLayoutParams.guideEnd);
                    break;
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    marginLayoutParams.guidePercent = obtainStyledAttributes.getFloat(index, marginLayoutParams.guidePercent);
                    break;
                case 8:
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.leftToLeft);
                    marginLayoutParams.leftToLeft = resourceId2;
                    if (resourceId2 == -1) {
                        marginLayoutParams.leftToLeft = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    int resourceId3 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.leftToRight);
                    marginLayoutParams.leftToRight = resourceId3;
                    if (resourceId3 == -1) {
                        marginLayoutParams.leftToRight = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    int resourceId4 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.rightToLeft);
                    marginLayoutParams.rightToLeft = resourceId4;
                    if (resourceId4 == -1) {
                        marginLayoutParams.rightToLeft = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    int resourceId5 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.rightToRight);
                    marginLayoutParams.rightToRight = resourceId5;
                    if (resourceId5 == -1) {
                        marginLayoutParams.rightToRight = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    int resourceId6 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.topToTop);
                    marginLayoutParams.topToTop = resourceId6;
                    if (resourceId6 == -1) {
                        marginLayoutParams.topToTop = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    int resourceId7 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.topToBottom);
                    marginLayoutParams.topToBottom = resourceId7;
                    if (resourceId7 == -1) {
                        marginLayoutParams.topToBottom = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    int resourceId8 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.bottomToTop);
                    marginLayoutParams.bottomToTop = resourceId8;
                    if (resourceId8 == -1) {
                        marginLayoutParams.bottomToTop = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    int resourceId9 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.bottomToBottom);
                    marginLayoutParams.bottomToBottom = resourceId9;
                    if (resourceId9 == -1) {
                        marginLayoutParams.bottomToBottom = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    int resourceId10 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.baselineToBaseline);
                    marginLayoutParams.baselineToBaseline = resourceId10;
                    if (resourceId10 == -1) {
                        marginLayoutParams.baselineToBaseline = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    int resourceId11 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.startToEnd);
                    marginLayoutParams.startToEnd = resourceId11;
                    if (resourceId11 == -1) {
                        marginLayoutParams.startToEnd = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 18:
                    int resourceId12 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.startToStart);
                    marginLayoutParams.startToStart = resourceId12;
                    if (resourceId12 == -1) {
                        marginLayoutParams.startToStart = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 19:
                    int resourceId13 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.endToStart);
                    marginLayoutParams.endToStart = resourceId13;
                    if (resourceId13 == -1) {
                        marginLayoutParams.endToStart = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 20:
                    int resourceId14 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.endToEnd);
                    marginLayoutParams.endToEnd = resourceId14;
                    if (resourceId14 == -1) {
                        marginLayoutParams.endToEnd = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 21:
                    marginLayoutParams.goneLeftMargin = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.goneLeftMargin);
                    break;
                case 22:
                    marginLayoutParams.goneTopMargin = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.goneTopMargin);
                    break;
                case 23:
                    marginLayoutParams.goneRightMargin = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.goneRightMargin);
                    break;
                case 24:
                    marginLayoutParams.goneBottomMargin = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.goneBottomMargin);
                    break;
                case 25:
                    marginLayoutParams.goneStartMargin = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.goneStartMargin);
                    break;
                case 26:
                    marginLayoutParams.goneEndMargin = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.goneEndMargin);
                    break;
                case 27:
                    marginLayoutParams.constrainedWidth = obtainStyledAttributes.getBoolean(index, marginLayoutParams.constrainedWidth);
                    break;
                case 28:
                    marginLayoutParams.constrainedHeight = obtainStyledAttributes.getBoolean(index, marginLayoutParams.constrainedHeight);
                    break;
                case 29:
                    marginLayoutParams.horizontalBias = obtainStyledAttributes.getFloat(index, marginLayoutParams.horizontalBias);
                    break;
                case 30:
                    marginLayoutParams.verticalBias = obtainStyledAttributes.getFloat(index, marginLayoutParams.verticalBias);
                    break;
                case 31:
                    int i3 = obtainStyledAttributes.getInt(index, 0);
                    marginLayoutParams.matchConstraintDefaultWidth = i3;
                    if (i3 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        break;
                    } else {
                        break;
                    }
                case 32:
                    int i4 = obtainStyledAttributes.getInt(index, 0);
                    marginLayoutParams.matchConstraintDefaultHeight = i4;
                    if (i4 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        break;
                    } else {
                        break;
                    }
                case 33:
                    try {
                        marginLayoutParams.matchConstraintMinWidth = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.matchConstraintMinWidth);
                        break;
                    } catch (Exception unused) {
                        if (obtainStyledAttributes.getInt(index, marginLayoutParams.matchConstraintMinWidth) == -2) {
                            marginLayoutParams.matchConstraintMinWidth = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 34:
                    try {
                        marginLayoutParams.matchConstraintMaxWidth = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.matchConstraintMaxWidth);
                        break;
                    } catch (Exception unused2) {
                        if (obtainStyledAttributes.getInt(index, marginLayoutParams.matchConstraintMaxWidth) == -2) {
                            marginLayoutParams.matchConstraintMaxWidth = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 35:
                    marginLayoutParams.matchConstraintPercentWidth = Math.max(0.0f, obtainStyledAttributes.getFloat(index, marginLayoutParams.matchConstraintPercentWidth));
                    marginLayoutParams.matchConstraintDefaultWidth = 2;
                    break;
                case 36:
                    try {
                        marginLayoutParams.matchConstraintMinHeight = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.matchConstraintMinHeight);
                        break;
                    } catch (Exception unused3) {
                        if (obtainStyledAttributes.getInt(index, marginLayoutParams.matchConstraintMinHeight) == -2) {
                            marginLayoutParams.matchConstraintMinHeight = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 37:
                    try {
                        marginLayoutParams.matchConstraintMaxHeight = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.matchConstraintMaxHeight);
                        break;
                    } catch (Exception unused4) {
                        if (obtainStyledAttributes.getInt(index, marginLayoutParams.matchConstraintMaxHeight) == -2) {
                            marginLayoutParams.matchConstraintMaxHeight = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 38:
                    marginLayoutParams.matchConstraintPercentHeight = Math.max(0.0f, obtainStyledAttributes.getFloat(index, marginLayoutParams.matchConstraintPercentHeight));
                    marginLayoutParams.matchConstraintDefaultHeight = 2;
                    break;
                default:
                    switch (i2) {
                        case 44:
                            ConstraintSet.parseDimensionRatioString(marginLayoutParams, obtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            marginLayoutParams.horizontalWeight = obtainStyledAttributes.getFloat(index, marginLayoutParams.horizontalWeight);
                            break;
                        case 46:
                            marginLayoutParams.verticalWeight = obtainStyledAttributes.getFloat(index, marginLayoutParams.verticalWeight);
                            break;
                        case 47:
                            marginLayoutParams.horizontalChainStyle = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            marginLayoutParams.verticalChainStyle = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            marginLayoutParams.editorAbsoluteX = obtainStyledAttributes.getDimensionPixelOffset(index, marginLayoutParams.editorAbsoluteX);
                            break;
                        case 50:
                            marginLayoutParams.editorAbsoluteY = obtainStyledAttributes.getDimensionPixelOffset(index, marginLayoutParams.editorAbsoluteY);
                            break;
                        case 51:
                            marginLayoutParams.constraintTag = obtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.baselineToTop);
                            marginLayoutParams.baselineToTop = resourceId15;
                            if (resourceId15 == -1) {
                                marginLayoutParams.baselineToTop = obtainStyledAttributes.getInt(index, -1);
                                break;
                            } else {
                                break;
                            }
                        case 53:
                            int resourceId16 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.baselineToBottom);
                            marginLayoutParams.baselineToBottom = resourceId16;
                            if (resourceId16 == -1) {
                                marginLayoutParams.baselineToBottom = obtainStyledAttributes.getInt(index, -1);
                                break;
                            } else {
                                break;
                            }
                        case 54:
                            marginLayoutParams.baselineMargin = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.baselineMargin);
                            break;
                        case 55:
                            marginLayoutParams.goneBaselineMargin = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.goneBaselineMargin);
                            break;
                        default:
                            switch (i2) {
                                case 64:
                                    ConstraintSet.parseDimensionConstraints(marginLayoutParams, obtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    ConstraintSet.parseDimensionConstraints(marginLayoutParams, obtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    marginLayoutParams.wrapBehaviorInParent = obtainStyledAttributes.getInt(index, marginLayoutParams.wrapBehaviorInParent);
                                    break;
                                case 67:
                                    marginLayoutParams.guidelineUseRtl = obtainStyledAttributes.getBoolean(index, marginLayoutParams.guidelineUseRtl);
                                    break;
                            }
                    }
            }
        }
        obtainStyledAttributes.recycle();
        marginLayoutParams.validate();
        return marginLayoutParams;
    }

    public final ConstraintWidget getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view != null) {
            if (view.getLayoutParams() instanceof LayoutParams) {
                return ((LayoutParams) view.getLayoutParams()).widget;
            }
            view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
            if (view.getLayoutParams() instanceof LayoutParams) {
                return ((LayoutParams) view.getLayoutParams()).widget;
            }
            return null;
        }
        return null;
    }

    public final void init(AttributeSet attributeSet, int i) {
        ConstraintWidgetContainer constraintWidgetContainer = this.mLayoutWidget;
        constraintWidgetContainer.mCompanionWidget = this;
        Measurer measurer = this.mMeasurer;
        constraintWidgetContainer.mMeasurer = measurer;
        constraintWidgetContainer.mDependencyGraph.mMeasurer = measurer;
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout, i, 0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 16) {
                    this.mMinWidth = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == 17) {
                    this.mMinHeight = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == 14) {
                    this.mMaxWidth = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == 15) {
                    this.mMaxHeight = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == 113) {
                    this.mOptimizationLevel = obtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == 56) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        ConstraintSet constraintSet = new ConstraintSet();
                        this.mConstraintSet = constraintSet;
                        constraintSet.load(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        constraintWidgetContainer.mOptimizationLevel = this.mOptimizationLevel;
        LinearSystem.USE_DEPENDENCY_ORDERING = constraintWidgetContainer.optimizeFor(512);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            ConstraintWidget constraintWidget = layoutParams.widget;
            if (childAt.getVisibility() != 8 || layoutParams.isGuideline || layoutParams.isHelper || isInEditMode) {
                int x = constraintWidget.getX();
                int y = constraintWidget.getY();
                childAt.layout(x, y, constraintWidget.getWidth() + x, constraintWidget.getHeight() + y);
            }
        }
        ArrayList arrayList = this.mConstraintHelpers;
        int size = arrayList.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((ConstraintHelper) arrayList.get(i6)).getClass();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:284:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0354  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        int i3;
        boolean z3;
        ConstraintWidget constraintWidget;
        int i4;
        ConstraintWidget constraintWidget2;
        int i5;
        int i6;
        int i7;
        ConstraintWidget constraintWidget3;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        ConstraintWidget constraintWidget4;
        int i13;
        int i14;
        ConstraintWidget constraintWidget5;
        LayoutParams layoutParams;
        int i15;
        ConstraintWidget constraintWidget6;
        float f;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        float parseFloat;
        int i21;
        char c;
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        SparseArray sparseArray2;
        String str;
        int findId;
        int i22;
        String resourceName;
        int id;
        ConstraintWidget constraintWidget7;
        String str2;
        ConstraintLayout constraintLayout = this;
        if (constraintLayout.mOnMeasureWidthMeasureSpec == i) {
            int i23 = constraintLayout.mOnMeasureHeightMeasureSpec;
        }
        int i24 = 1;
        int i25 = 0;
        if (!constraintLayout.mDirtyHierarchy) {
            int childCount = constraintLayout.getChildCount();
            int i26 = 0;
            while (true) {
                if (i26 >= childCount) {
                    break;
                }
                if (constraintLayout.getChildAt(i26).isLayoutRequested()) {
                    constraintLayout.mDirtyHierarchy = true;
                    break;
                }
                i26++;
            }
        }
        constraintLayout.mOnMeasureWidthMeasureSpec = i;
        constraintLayout.mOnMeasureHeightMeasureSpec = i2;
        if ((constraintLayout.getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == constraintLayout.getLayoutDirection()) {
            z = true;
        } else {
            z = false;
        }
        ConstraintWidgetContainer constraintWidgetContainer = constraintLayout.mLayoutWidget;
        constraintWidgetContainer.mIsRtl = z;
        if (constraintLayout.mDirtyHierarchy) {
            constraintLayout.mDirtyHierarchy = false;
            int childCount2 = constraintLayout.getChildCount();
            int i27 = 0;
            while (true) {
                if (i27 < childCount2) {
                    if (constraintLayout.getChildAt(i27).isLayoutRequested()) {
                        z2 = true;
                        break;
                    }
                    i27++;
                } else {
                    z2 = false;
                    break;
                }
            }
            if (z2) {
                boolean isInEditMode = constraintLayout.isInEditMode();
                int childCount3 = constraintLayout.getChildCount();
                for (int i28 = 0; i28 < childCount3; i28++) {
                    ConstraintWidget viewWidget = constraintLayout.getViewWidget(constraintLayout.getChildAt(i28));
                    if (viewWidget != null) {
                        viewWidget.reset();
                    }
                }
                SparseArray sparseArray3 = constraintLayout.mChildrenByIds;
                if (isInEditMode) {
                    int i29 = 0;
                    while (i29 < childCount3) {
                        View childAt = constraintLayout.getChildAt(i29);
                        try {
                            resourceName = constraintLayout.getResources().getResourceName(childAt.getId());
                            Integer valueOf = Integer.valueOf(childAt.getId());
                            if (resourceName != null) {
                                i22 = i24;
                                try {
                                    if (constraintLayout.mDesignIds == null) {
                                        constraintLayout.mDesignIds = new HashMap();
                                    }
                                    int indexOf = resourceName.indexOf("/");
                                    if (indexOf != -1) {
                                        str2 = resourceName.substring(indexOf + 1);
                                    } else {
                                        str2 = resourceName;
                                    }
                                    constraintLayout.mDesignIds.put(str2, valueOf);
                                } catch (Resources.NotFoundException unused) {
                                }
                            } else {
                                i22 = i24;
                            }
                            int indexOf2 = resourceName.indexOf(47);
                            if (indexOf2 != -1) {
                                resourceName = resourceName.substring(indexOf2 + 1);
                            }
                            id = childAt.getId();
                        } catch (Resources.NotFoundException unused2) {
                            i22 = i24;
                        }
                        if (id != 0) {
                            View view = (View) sparseArray3.get(id);
                            if (view == null && (view = constraintLayout.findViewById(id)) != null && view != constraintLayout && view.getParent() == constraintLayout) {
                                constraintLayout.onViewAdded(view);
                            }
                            if (view != constraintLayout) {
                                if (view == null) {
                                    constraintWidget7 = null;
                                } else {
                                    constraintWidget7 = ((LayoutParams) view.getLayoutParams()).widget;
                                }
                                constraintWidget7.mDebugName = resourceName;
                                i29++;
                                i24 = i22;
                            }
                        }
                        constraintWidget7 = constraintWidgetContainer;
                        constraintWidget7.mDebugName = resourceName;
                        i29++;
                        i24 = i22;
                    }
                }
                int i30 = i24;
                if (constraintLayout.mConstraintSetId != -1) {
                    for (int i31 = 0; i31 < childCount3; i31++) {
                        constraintLayout.getChildAt(i31).getId();
                    }
                }
                ConstraintSet constraintSet = constraintLayout.mConstraintSet;
                if (constraintSet != null) {
                    constraintSet.applyToInternal(constraintLayout);
                }
                constraintWidgetContainer.mChildren.clear();
                ArrayList arrayList3 = constraintLayout.mConstraintHelpers;
                int size = arrayList3.size();
                if (size > 0) {
                    int i32 = 0;
                    while (i32 < size) {
                        ConstraintHelper constraintHelper = (ConstraintHelper) arrayList3.get(i32);
                        HashMap hashMap = constraintHelper.mMap;
                        if (constraintHelper.isInEditMode()) {
                            constraintHelper.setIds(constraintHelper.mReferenceIds);
                        }
                        HelperWidget helperWidget = constraintHelper.mHelperWidget;
                        if (helperWidget == null) {
                            sparseArray = sparseArray3;
                            arrayList = arrayList3;
                        } else {
                            helperWidget.mWidgetsCount = i25;
                            Arrays.fill(helperWidget.mWidgets, (Object) null);
                            int i33 = i25;
                            while (i33 < constraintHelper.mCount) {
                                int i34 = constraintHelper.mIds[i33];
                                View view2 = (View) sparseArray3.get(i34);
                                if (view2 == null && (findId = constraintHelper.findId(constraintLayout, (str = (String) hashMap.get(Integer.valueOf(i34))))) != 0) {
                                    arrayList2 = arrayList3;
                                    constraintHelper.mIds[i33] = findId;
                                    hashMap.put(Integer.valueOf(findId), str);
                                    view2 = (View) sparseArray3.get(findId);
                                } else {
                                    arrayList2 = arrayList3;
                                }
                                View view3 = view2;
                                if (view3 != null) {
                                    HelperWidget helperWidget2 = constraintHelper.mHelperWidget;
                                    ConstraintWidget viewWidget2 = constraintLayout.getViewWidget(view3);
                                    helperWidget2.getClass();
                                    if (viewWidget2 != helperWidget2 && viewWidget2 != null) {
                                        int i35 = helperWidget2.mWidgetsCount + 1;
                                        sparseArray2 = sparseArray3;
                                        ConstraintWidget[] constraintWidgetArr = helperWidget2.mWidgets;
                                        if (i35 > constraintWidgetArr.length) {
                                            helperWidget2.mWidgets = (ConstraintWidget[]) Arrays.copyOf(constraintWidgetArr, constraintWidgetArr.length * 2);
                                        }
                                        ConstraintWidget[] constraintWidgetArr2 = helperWidget2.mWidgets;
                                        int i36 = helperWidget2.mWidgetsCount;
                                        constraintWidgetArr2[i36] = viewWidget2;
                                        helperWidget2.mWidgetsCount = i36 + 1;
                                        i33++;
                                        sparseArray3 = sparseArray2;
                                        arrayList3 = arrayList2;
                                    }
                                }
                                sparseArray2 = sparseArray3;
                                i33++;
                                sparseArray3 = sparseArray2;
                                arrayList3 = arrayList2;
                            }
                            sparseArray = sparseArray3;
                            arrayList = arrayList3;
                            constraintHelper.mHelperWidget.updateConstraints();
                        }
                        i32++;
                        sparseArray3 = sparseArray;
                        arrayList3 = arrayList;
                        i25 = 0;
                    }
                }
                int i37 = 2;
                for (int i38 = 0; i38 < childCount3; i38++) {
                    constraintLayout.getChildAt(i38);
                }
                SparseArray sparseArray4 = constraintLayout.mTempMapIdToWidget;
                sparseArray4.clear();
                sparseArray4.put(0, constraintWidgetContainer);
                sparseArray4.put(constraintLayout.getId(), constraintWidgetContainer);
                for (int i39 = 0; i39 < childCount3; i39++) {
                    View childAt2 = constraintLayout.getChildAt(i39);
                    sparseArray4.put(childAt2.getId(), constraintLayout.getViewWidget(childAt2));
                }
                int i40 = 0;
                while (i40 < childCount3) {
                    View childAt3 = constraintLayout.getChildAt(i40);
                    ConstraintWidget viewWidget3 = constraintLayout.getViewWidget(childAt3);
                    if (viewWidget3 != null) {
                        LayoutParams layoutParams2 = (LayoutParams) childAt3.getLayoutParams();
                        constraintWidgetContainer.mChildren.add(viewWidget3);
                        ConstraintWidget constraintWidget8 = viewWidget3.mParent;
                        if (constraintWidget8 != null) {
                            ((ConstraintWidgetContainer) constraintWidget8).mChildren.remove(viewWidget3);
                            viewWidget3.reset();
                        }
                        viewWidget3.mParent = constraintWidgetContainer;
                        layoutParams2.validate();
                        viewWidget3.mVisibility = childAt3.getVisibility();
                        viewWidget3.mCompanionWidget = childAt3;
                        if (childAt3 instanceof ConstraintHelper) {
                            ((ConstraintHelper) childAt3).resolveRtl(viewWidget3, constraintWidgetContainer.mIsRtl);
                        }
                        if (layoutParams2.isGuideline) {
                            androidx.constraintlayout.core.widgets.Guideline guideline = (androidx.constraintlayout.core.widgets.Guideline) viewWidget3;
                            int i41 = layoutParams2.resolvedGuideBegin;
                            int i42 = layoutParams2.resolvedGuideEnd;
                            float f2 = layoutParams2.resolvedGuidePercent;
                            if (f2 != -1.0f) {
                                if (f2 > -1.0f) {
                                    guideline.mRelativePercent = f2;
                                    c = 65535;
                                    guideline.mRelativeBegin = -1;
                                    guideline.mRelativeEnd = -1;
                                    i3 = i40;
                                    z3 = z2;
                                    i18 = i37;
                                }
                            } else {
                                c = 65535;
                                if (i41 != -1) {
                                    if (i41 > -1) {
                                        guideline.mRelativePercent = -1.0f;
                                        guideline.mRelativeBegin = i41;
                                        guideline.mRelativeEnd = -1;
                                    }
                                } else if (i42 != -1 && i42 > -1) {
                                    guideline.mRelativePercent = -1.0f;
                                    guideline.mRelativeBegin = -1;
                                    guideline.mRelativeEnd = i42;
                                }
                                i3 = i40;
                                z3 = z2;
                                i18 = i37;
                            }
                        } else {
                            int i43 = layoutParams2.resolvedLeftToLeft;
                            int i44 = layoutParams2.resolvedLeftToRight;
                            int i45 = layoutParams2.resolvedRightToLeft;
                            int i46 = layoutParams2.resolvedRightToRight;
                            int i47 = layoutParams2.resolveGoneLeftMargin;
                            int i48 = layoutParams2.resolveGoneRightMargin;
                            i3 = i40;
                            float f3 = layoutParams2.resolvedHorizontalBias;
                            int i49 = layoutParams2.circleConstraint;
                            z3 = z2;
                            if (i49 != -1) {
                                ConstraintWidget constraintWidget9 = (ConstraintWidget) sparseArray4.get(i49);
                                if (constraintWidget9 != null) {
                                    float f4 = layoutParams2.circleAngle;
                                    viewWidget3.immediateConnect(7, 7, layoutParams2.circleRadius, 0, constraintWidget9);
                                    viewWidget3.mCircleConstraintAngle = f4;
                                }
                                constraintLayout = this;
                                constraintWidget6 = viewWidget3;
                                layoutParams = layoutParams2;
                                i8 = 4;
                                i7 = 2;
                            } else {
                                if (i43 != -1) {
                                    ConstraintWidget constraintWidget10 = (ConstraintWidget) sparseArray4.get(i43);
                                    if (constraintWidget10 != null) {
                                        constraintWidget = viewWidget3;
                                        i4 = 2;
                                        constraintWidget.immediateConnect(2, 2, ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin, i47, constraintWidget10);
                                    } else {
                                        constraintWidget = viewWidget3;
                                        i4 = 2;
                                    }
                                } else {
                                    constraintWidget = viewWidget3;
                                    i4 = 2;
                                    if (i44 != -1 && (constraintWidget2 = (ConstraintWidget) sparseArray4.get(i44)) != null) {
                                        constraintWidget.immediateConnect(2, 4, ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin, i47, constraintWidget2);
                                        i5 = 2;
                                        i6 = 4;
                                        if (i45 == -1) {
                                            ConstraintWidget constraintWidget11 = (ConstraintWidget) sparseArray4.get(i45);
                                            if (constraintWidget11 != null) {
                                                constraintWidget.immediateConnect(i6, i5, ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin, i48, constraintWidget11);
                                            }
                                            i7 = i5;
                                        } else {
                                            i7 = i5;
                                            if (i46 != -1 && (constraintWidget3 = (ConstraintWidget) sparseArray4.get(i46)) != null) {
                                                constraintWidget.immediateConnect(i6, i6, ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin, i48, constraintWidget3);
                                            }
                                        }
                                        i8 = i6;
                                        i9 = layoutParams2.topToTop;
                                        if (i9 == -1) {
                                            ConstraintWidget constraintWidget12 = (ConstraintWidget) sparseArray4.get(i9);
                                            if (constraintWidget12 != null) {
                                                i16 = 3;
                                                constraintWidget.immediateConnect(3, 3, ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin, layoutParams2.goneTopMargin, constraintWidget12);
                                            } else {
                                                i16 = 3;
                                            }
                                            i11 = i16;
                                            i12 = 5;
                                            i10 = -1;
                                        } else {
                                            int i50 = layoutParams2.topToBottom;
                                            i10 = -1;
                                            if (i50 != -1 && (constraintWidget4 = (ConstraintWidget) sparseArray4.get(i50)) != null) {
                                                constraintWidget.immediateConnect(3, 5, ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin, layoutParams2.goneTopMargin, constraintWidget4);
                                                i11 = 3;
                                                i12 = 5;
                                            } else {
                                                i11 = 3;
                                                i12 = 5;
                                            }
                                        }
                                        i13 = layoutParams2.bottomToTop;
                                        if (i13 == i10) {
                                            ConstraintWidget constraintWidget13 = (ConstraintWidget) sparseArray4.get(i13);
                                            if (constraintWidget13 != null) {
                                                int i51 = i11;
                                                constraintWidget.immediateConnect(i12, i51, ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin, layoutParams2.goneBottomMargin, constraintWidget13);
                                                i14 = i51;
                                            } else {
                                                i14 = i11;
                                            }
                                        } else {
                                            i14 = i11;
                                            int i52 = layoutParams2.bottomToBottom;
                                            if (i52 != i10 && (constraintWidget5 = (ConstraintWidget) sparseArray4.get(i52)) != null) {
                                                constraintWidget.immediateConnect(i12, i12, ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin, layoutParams2.goneBottomMargin, constraintWidget5);
                                            }
                                        }
                                        layoutParams = layoutParams2;
                                        i15 = layoutParams.baselineToBaseline;
                                        if (i15 == -1) {
                                            constraintLayout = this;
                                            constraintWidget6 = constraintWidget;
                                            constraintLayout.setWidgetBaseline(constraintWidget6, layoutParams, sparseArray4, i15, 6);
                                        } else {
                                            int i53 = layoutParams.baselineToTop;
                                            if (i53 != -1) {
                                                constraintLayout = this;
                                                constraintWidget6 = constraintWidget;
                                                constraintLayout.setWidgetBaseline(constraintWidget6, layoutParams, sparseArray4, i53, i14);
                                            } else {
                                                int i54 = layoutParams.baselineToBottom;
                                                constraintLayout = this;
                                                constraintWidget6 = constraintWidget;
                                                int i55 = i12;
                                                if (i54 != -1) {
                                                    constraintLayout.setWidgetBaseline(constraintWidget6, layoutParams, sparseArray4, i54, i55);
                                                }
                                                if (f3 >= 0.0f) {
                                                    constraintWidget6.mHorizontalBiasPercent = f3;
                                                }
                                                f = layoutParams.verticalBias;
                                                if (f >= 0.0f) {
                                                    constraintWidget6.mVerticalBiasPercent = f;
                                                }
                                            }
                                        }
                                        if (f3 >= 0.0f) {
                                        }
                                        f = layoutParams.verticalBias;
                                        if (f >= 0.0f) {
                                        }
                                    }
                                }
                                i5 = i4;
                                i6 = 4;
                                if (i45 == -1) {
                                }
                                i8 = i6;
                                i9 = layoutParams2.topToTop;
                                if (i9 == -1) {
                                }
                                i13 = layoutParams2.bottomToTop;
                                if (i13 == i10) {
                                }
                                layoutParams = layoutParams2;
                                i15 = layoutParams.baselineToBaseline;
                                if (i15 == -1) {
                                }
                                if (f3 >= 0.0f) {
                                }
                                f = layoutParams.verticalBias;
                                if (f >= 0.0f) {
                                }
                            }
                            if (isInEditMode && ((i21 = layoutParams.editorAbsoluteX) != -1 || layoutParams.editorAbsoluteY != -1)) {
                                int i56 = layoutParams.editorAbsoluteY;
                                constraintWidget6.mX = i21;
                                constraintWidget6.mY = i56;
                            }
                            if (!layoutParams.horizontalDimensionFixed) {
                                if (((ViewGroup.MarginLayoutParams) layoutParams).width == -1) {
                                    if (layoutParams.constrainedWidth) {
                                        constraintWidget6.setHorizontalDimensionBehaviour(3);
                                    } else {
                                        constraintWidget6.setHorizontalDimensionBehaviour(4);
                                    }
                                    constraintWidget6.getAnchor(i7).mMargin = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                                    constraintWidget6.getAnchor(i8).mMargin = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                                } else {
                                    constraintWidget6.setHorizontalDimensionBehaviour(3);
                                    constraintWidget6.setWidth(0);
                                }
                            } else {
                                constraintWidget6.setHorizontalDimensionBehaviour(i30);
                                constraintWidget6.setWidth(((ViewGroup.MarginLayoutParams) layoutParams).width);
                                if (((ViewGroup.MarginLayoutParams) layoutParams).width == -2) {
                                    constraintWidget6.setHorizontalDimensionBehaviour(i37);
                                }
                            }
                            if (!layoutParams.verticalDimensionFixed) {
                                i17 = -1;
                                if (((ViewGroup.MarginLayoutParams) layoutParams).height == -1) {
                                    if (layoutParams.constrainedHeight) {
                                        constraintWidget6.setVerticalDimensionBehaviour(3);
                                    } else {
                                        constraintWidget6.setVerticalDimensionBehaviour(4);
                                    }
                                    constraintWidget6.getAnchor(3).mMargin = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                                    constraintWidget6.getAnchor(5).mMargin = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                                } else {
                                    constraintWidget6.setVerticalDimensionBehaviour(3);
                                    constraintWidget6.setHeight(0);
                                }
                            } else {
                                i17 = -1;
                                constraintWidget6.setVerticalDimensionBehaviour(1);
                                constraintWidget6.setHeight(((ViewGroup.MarginLayoutParams) layoutParams).height);
                                if (((ViewGroup.MarginLayoutParams) layoutParams).height == -2) {
                                    constraintWidget6.setVerticalDimensionBehaviour(2);
                                }
                            }
                            String str3 = layoutParams.dimensionRatio;
                            if (str3 != null && str3.length() != 0) {
                                int length = str3.length();
                                int indexOf3 = str3.indexOf(44);
                                if (indexOf3 > 0 && indexOf3 < length - 1) {
                                    String substring = str3.substring(0, indexOf3);
                                    if (substring.equalsIgnoreCase("W")) {
                                        i19 = 0;
                                    } else if (substring.equalsIgnoreCase("H")) {
                                        i19 = 1;
                                    } else {
                                        i19 = i17;
                                    }
                                    i20 = indexOf3 + 1;
                                } else {
                                    i19 = i17;
                                    i20 = 0;
                                }
                                int indexOf4 = str3.indexOf(58);
                                if (indexOf4 >= 0 && indexOf4 < length - 1) {
                                    String substring2 = str3.substring(i20, indexOf4);
                                    String substring3 = str3.substring(indexOf4 + 1);
                                    if (substring2.length() > 0 && substring3.length() > 0) {
                                        try {
                                            float parseFloat2 = Float.parseFloat(substring2);
                                            float parseFloat3 = Float.parseFloat(substring3);
                                            if (parseFloat2 > 0.0f && parseFloat3 > 0.0f) {
                                                if (i19 == 1) {
                                                    parseFloat = Math.abs(parseFloat3 / parseFloat2);
                                                } else {
                                                    parseFloat = Math.abs(parseFloat2 / parseFloat3);
                                                }
                                            }
                                        } catch (NumberFormatException unused3) {
                                        }
                                    }
                                    parseFloat = 0.0f;
                                } else {
                                    String substring4 = str3.substring(i20);
                                    if (substring4.length() > 0) {
                                        parseFloat = Float.parseFloat(substring4);
                                    }
                                    parseFloat = 0.0f;
                                }
                                if (parseFloat > 0.0f) {
                                    constraintWidget6.mDimensionRatio = parseFloat;
                                    constraintWidget6.mDimensionRatioSide = i19;
                                }
                            } else {
                                constraintWidget6.mDimensionRatio = 0.0f;
                            }
                            float f5 = layoutParams.horizontalWeight;
                            float[] fArr = constraintWidget6.mWeight;
                            fArr[0] = f5;
                            i30 = 1;
                            fArr[1] = layoutParams.verticalWeight;
                            constraintWidget6.mHorizontalChainStyle = layoutParams.horizontalChainStyle;
                            constraintWidget6.mVerticalChainStyle = layoutParams.verticalChainStyle;
                            int i57 = layoutParams.wrapBehaviorInParent;
                            if (i57 >= 0 && i57 <= 3) {
                                constraintWidget6.mWrapBehaviorInParent = i57;
                            }
                            int i58 = layoutParams.matchConstraintDefaultWidth;
                            int i59 = layoutParams.matchConstraintMinWidth;
                            int i60 = layoutParams.matchConstraintMaxWidth;
                            float f6 = layoutParams.matchConstraintPercentWidth;
                            constraintWidget6.mMatchConstraintDefaultWidth = i58;
                            constraintWidget6.mMatchConstraintMinWidth = i59;
                            if (i60 == Integer.MAX_VALUE) {
                                i60 = 0;
                            }
                            constraintWidget6.mMatchConstraintMaxWidth = i60;
                            constraintWidget6.mMatchConstraintPercentWidth = f6;
                            if (f6 > 0.0f && f6 < 1.0f && i58 == 0) {
                                constraintWidget6.mMatchConstraintDefaultWidth = 2;
                            }
                            int i61 = layoutParams.matchConstraintDefaultHeight;
                            int i62 = layoutParams.matchConstraintMinHeight;
                            int i63 = layoutParams.matchConstraintMaxHeight;
                            float f7 = layoutParams.matchConstraintPercentHeight;
                            constraintWidget6.mMatchConstraintDefaultHeight = i61;
                            constraintWidget6.mMatchConstraintMinHeight = i62;
                            if (i63 == Integer.MAX_VALUE) {
                                i63 = 0;
                            }
                            constraintWidget6.mMatchConstraintMaxHeight = i63;
                            constraintWidget6.mMatchConstraintPercentHeight = f7;
                            if (f7 > 0.0f && f7 < 1.0f && i61 == 0) {
                                i18 = 2;
                                constraintWidget6.mMatchConstraintDefaultHeight = 2;
                            } else {
                                i18 = 2;
                            }
                        }
                        i40 = i3 + 1;
                        i37 = i18;
                        z2 = z3;
                    }
                    i3 = i40;
                    z3 = z2;
                    i18 = i37;
                    i40 = i3 + 1;
                    i37 = i18;
                    z2 = z3;
                }
            }
            if (z2) {
                constraintWidgetContainer.mBasicMeasureSolver.updateHierarchy(constraintWidgetContainer);
            }
        }
        constraintLayout.resolveSystem(constraintWidgetContainer, constraintLayout.mOptimizationLevel, i, i2);
        int width = constraintWidgetContainer.getWidth();
        int height = constraintWidgetContainer.getHeight();
        boolean z4 = constraintWidgetContainer.mWidthMeasuredTooSmall;
        boolean z5 = constraintWidgetContainer.mHeightMeasuredTooSmall;
        Measurer measurer = constraintLayout.mMeasurer;
        int i64 = measurer.paddingHeight;
        int resolveSizeAndState = View.resolveSizeAndState(width + measurer.paddingWidth, i, 0);
        int resolveSizeAndState2 = View.resolveSizeAndState(height + i64, i2, 0) & 16777215;
        int min = Math.min(constraintLayout.mMaxWidth, resolveSizeAndState & 16777215);
        int min2 = Math.min(constraintLayout.mMaxHeight, resolveSizeAndState2);
        if (z4) {
            min |= 16777216;
        }
        if (z5) {
            min2 |= 16777216;
        }
        constraintLayout.setMeasuredDimension(min, min2);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        ConstraintWidget viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof androidx.constraintlayout.core.widgets.Guideline)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            androidx.constraintlayout.core.widgets.Guideline guideline = new androidx.constraintlayout.core.widgets.Guideline();
            layoutParams.widget = guideline;
            layoutParams.isGuideline = true;
            guideline.setOrientation(layoutParams.orientation);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.validateParams();
            ((LayoutParams) view.getLayoutParams()).isHelper = true;
            ArrayList arrayList = this.mConstraintHelpers;
            if (!arrayList.contains(constraintHelper)) {
                arrayList.add(constraintHelper);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        ConstraintWidget viewWidget = getViewWidget(view);
        this.mLayoutWidget.mChildren.remove(viewWidget);
        viewWidget.reset();
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = true;
    }

    public final void parseLayoutDescription(int i) {
        String str;
        final Context context = getContext();
        KeyPair keyPair = new KeyPair(5, false);
        keyPair.privateKey = new SparseArray();
        keyPair.publicKey = new SparseArray();
        final XmlResourceParser xml = context.getResources().getXml(i);
        try {
            ViewOffsetHelper viewOffsetHelper = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType != 0) {
                    if (eventType == 2) {
                        String name = xml.getName();
                        switch (name.hashCode()) {
                            case -1349929691:
                                if (name.equals("ConstraintSet")) {
                                    keyPair.parseConstraintSet(context, xml);
                                    break;
                                } else {
                                    break;
                                }
                            case 80204913:
                                if (name.equals("State")) {
                                    viewOffsetHelper = new ViewOffsetHelper(context, xml);
                                    ((SparseArray) keyPair.privateKey).put(viewOffsetHelper.layoutTop, viewOffsetHelper);
                                    break;
                                } else {
                                    break;
                                }
                            case 1382829617:
                                str = "StateSet";
                                break;
                            case 1657696882:
                                str = "layoutDescription";
                                break;
                            case 1901439077:
                                if (name.equals("Variant")) {
                                    Object obj = new Object(context, xml) { // from class: androidx.constraintlayout.widget.ConstraintLayoutStates$Variant
                                        public final int mConstraintID;
                                        public final float mMaxHeight;
                                        public final float mMaxWidth;
                                        public final float mMinHeight;
                                        public final float mMinWidth;

                                        {
                                            this.mMinWidth = Float.NaN;
                                            this.mMinHeight = Float.NaN;
                                            this.mMaxWidth = Float.NaN;
                                            this.mMaxHeight = Float.NaN;
                                            this.mConstraintID = -1;
                                            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xml), R$styleable.Variant);
                                            int indexCount = obtainStyledAttributes.getIndexCount();
                                            for (int i2 = 0; i2 < indexCount; i2++) {
                                                int index = obtainStyledAttributes.getIndex(i2);
                                                if (index == 0) {
                                                    int resourceId = obtainStyledAttributes.getResourceId(index, this.mConstraintID);
                                                    this.mConstraintID = resourceId;
                                                    String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                                                    context.getResources().getResourceName(resourceId);
                                                    if ("layout".equals(resourceTypeName)) {
                                                        new ConstraintSet().clone((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                                                    }
                                                } else if (index == 1) {
                                                    this.mMaxHeight = obtainStyledAttributes.getDimension(index, this.mMaxHeight);
                                                } else if (index == 2) {
                                                    this.mMinHeight = obtainStyledAttributes.getDimension(index, this.mMinHeight);
                                                } else if (index == 3) {
                                                    this.mMaxWidth = obtainStyledAttributes.getDimension(index, this.mMaxWidth);
                                                } else if (index == 4) {
                                                    this.mMinWidth = obtainStyledAttributes.getDimension(index, this.mMinWidth);
                                                } else {
                                                    Log.v("ConstraintLayoutStates", "Unknown tag");
                                                }
                                            }
                                            obtainStyledAttributes.recycle();
                                        }
                                    };
                                    if (viewOffsetHelper != null) {
                                        ((ArrayList) viewOffsetHelper.view).add(obj);
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                        }
                        name.equals(str);
                    }
                } else {
                    xml.getName();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.mDirtyHierarchy = true;
        super.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x036c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void resolveSystem(ConstraintWidgetContainer constraintWidgetContainer, int i, int i2, int i3) {
        int i4;
        int max;
        int i5;
        int max2;
        int i6;
        char c;
        boolean z;
        int i7;
        int i8;
        boolean z2;
        Measurer measurer;
        int i9;
        boolean z3;
        int i10;
        int i11;
        Measurer measurer2;
        int i12;
        boolean z4;
        int i13;
        Measurer measurer3;
        int i14;
        HorizontalWidgetRun horizontalWidgetRun;
        VerticalWidgetRun verticalWidgetRun;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z5;
        Iterator it;
        Iterator it2;
        boolean z6;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int max3 = Math.max(0, getPaddingTop());
        int max4 = Math.max(0, getPaddingBottom());
        int i22 = max3 + max4;
        int max5 = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int max6 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        if (max6 > 0) {
            max5 = max6;
        }
        Measurer measurer4 = this.mMeasurer;
        measurer4.paddingTop = max3;
        measurer4.paddingBottom = max4;
        measurer4.paddingWidth = max5;
        measurer4.paddingHeight = i22;
        measurer4.layoutWidthSpec = i2;
        measurer4.layoutHeightSpec = i3;
        int max7 = Math.max(0, getPaddingStart());
        int max8 = Math.max(0, getPaddingEnd());
        int i23 = 1;
        if (max7 <= 0 && max8 <= 0) {
            max7 = Math.max(0, getPaddingLeft());
        } else if ((getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection()) {
            max7 = max8;
        }
        int i24 = size - max5;
        int i25 = size2 - i22;
        int i26 = measurer4.paddingHeight;
        int i27 = measurer4.paddingWidth;
        int childCount = getChildCount();
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    i4 = 0;
                } else {
                    i4 = Math.min(this.mMaxWidth - i27, i24);
                    i23 = 1;
                }
            } else if (childCount == 0) {
                max = Math.max(0, this.mMinWidth);
                i4 = max;
                i23 = 2;
            } else {
                i4 = 0;
                i23 = 2;
            }
        } else if (childCount == 0) {
            max = Math.max(0, this.mMinWidth);
            i4 = max;
            i23 = 2;
        } else {
            i4 = i24;
            i23 = 2;
        }
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 != 0) {
                i5 = mode2 != 1073741824 ? 0 : Math.min(this.mMaxHeight - i26, i25);
                i6 = 1;
            } else if (childCount == 0) {
                max2 = Math.max(0, this.mMinHeight);
                i5 = max2;
                i6 = 2;
            } else {
                i5 = 0;
                i6 = 2;
            }
        } else if (childCount == 0) {
            max2 = Math.max(0, this.mMinHeight);
            i5 = max2;
            i6 = 2;
        } else {
            i5 = i25;
            i6 = 2;
        }
        int width = constraintWidgetContainer.getWidth();
        DependencyGraph dependencyGraph = constraintWidgetContainer.mDependencyGraph;
        int[] iArr = constraintWidgetContainer.mMaxDimension;
        int i28 = i4;
        if (i28 == width && i5 == constraintWidgetContainer.getHeight()) {
            c = 1;
        } else {
            dependencyGraph.mNeedRedoMeasures = true;
            c = 1;
        }
        constraintWidgetContainer.mX = 0;
        constraintWidgetContainer.mY = 0;
        iArr[0] = this.mMaxWidth - i27;
        iArr[c] = this.mMaxHeight - i26;
        constraintWidgetContainer.mMinWidth = 0;
        constraintWidgetContainer.mMinHeight = 0;
        constraintWidgetContainer.setHorizontalDimensionBehaviour(i23);
        constraintWidgetContainer.setWidth(i28);
        constraintWidgetContainer.setVerticalDimensionBehaviour(i6);
        constraintWidgetContainer.setHeight(i5);
        int i29 = this.mMinWidth - i27;
        if (i29 < 0) {
            constraintWidgetContainer.mMinWidth = 0;
        } else {
            constraintWidgetContainer.mMinWidth = i29;
        }
        int i30 = this.mMinHeight - i26;
        if (i30 < 0) {
            constraintWidgetContainer.mMinHeight = 0;
        } else {
            constraintWidgetContainer.mMinHeight = i30;
        }
        constraintWidgetContainer.mPaddingLeft = max7;
        constraintWidgetContainer.mPaddingTop = max3;
        MenuHostHelper menuHostHelper = constraintWidgetContainer.mBasicMeasureSolver;
        ConstraintWidgetContainer constraintWidgetContainer2 = (ConstraintWidgetContainer) menuHostHelper.mProviderToLifecycleContainers;
        ArrayList arrayList = (ArrayList) menuHostHelper.mOnInvalidateMenuCallback;
        Measurer measurer5 = constraintWidgetContainer.mMeasurer;
        int size3 = constraintWidgetContainer.mChildren.size();
        int width2 = constraintWidgetContainer.getWidth();
        int height = constraintWidgetContainer.getHeight();
        boolean enabled = Chain.enabled(i, 128);
        boolean z7 = enabled || Chain.enabled(i, 64);
        if (z7) {
            int i31 = 0;
            while (i31 < size3) {
                boolean z8 = z7;
                ConstraintWidget constraintWidget = (ConstraintWidget) constraintWidgetContainer.mChildren.get(i31);
                int i32 = i31;
                int[] iArr2 = constraintWidget.mListDimensionBehaviors;
                i7 = size3;
                boolean z9 = (iArr2[0] == 3) && (iArr2[1] == 3) && constraintWidget.mDimensionRatio > 0.0f;
                if ((constraintWidget.isInHorizontalChain() && z9) || ((constraintWidget.isInVerticalChain() && z9) || (constraintWidget instanceof androidx.constraintlayout.core.widgets.Flow) || constraintWidget.isInHorizontalChain() || constraintWidget.isInVerticalChain())) {
                    i8 = 1073741824;
                    z = false;
                    break;
                } else {
                    i31 = i32 + 1;
                    z7 = z8;
                    size3 = i7;
                }
            }
        }
        z = z7;
        i7 = size3;
        i8 = 1073741824;
        boolean z10 = z & ((mode == i8 && mode2 == i8) || enabled);
        if (z10) {
            int min = Math.min(iArr[0], i24);
            int min2 = Math.min(iArr[1], i25);
            int i33 = 1073741824;
            if (mode == 1073741824) {
                if (constraintWidgetContainer.getWidth() != min) {
                    constraintWidgetContainer.setWidth(min);
                    dependencyGraph.mNeedBuildGraph = true;
                }
                i33 = 1073741824;
            }
            if (mode2 == i33 && constraintWidgetContainer.getHeight() != min2) {
                constraintWidgetContainer.setHeight(min2);
                dependencyGraph.mNeedBuildGraph = true;
            }
            if (mode == i33 && mode2 == i33) {
                ArrayList arrayList2 = dependencyGraph.mRuns;
                ConstraintWidgetContainer constraintWidgetContainer3 = dependencyGraph.container;
                if (dependencyGraph.mNeedBuildGraph || dependencyGraph.mNeedRedoMeasures) {
                    Iterator it3 = constraintWidgetContainer3.mChildren.iterator();
                    while (it3.hasNext()) {
                        ConstraintWidget constraintWidget2 = (ConstraintWidget) it3.next();
                        constraintWidget2.ensureWidgetRuns();
                        constraintWidget2.measured = false;
                        constraintWidget2.horizontalRun.reset();
                        constraintWidget2.verticalRun.reset();
                        z10 = z10;
                    }
                    z2 = z10;
                    constraintWidgetContainer3.ensureWidgetRuns();
                    i17 = 0;
                    constraintWidgetContainer3.measured = false;
                    constraintWidgetContainer3.horizontalRun.reset();
                    constraintWidgetContainer3.verticalRun.reset();
                    dependencyGraph.mNeedRedoMeasures = false;
                } else {
                    z2 = z10;
                    i17 = 0;
                }
                dependencyGraph.basicMeasureWidgets(dependencyGraph.mContainer);
                constraintWidgetContainer3.mX = i17;
                int[] iArr3 = constraintWidgetContainer3.mListDimensionBehaviors;
                constraintWidgetContainer3.mY = i17;
                int dimensionBehaviour = constraintWidgetContainer3.getDimensionBehaviour(i17);
                int dimensionBehaviour2 = constraintWidgetContainer3.getDimensionBehaviour(1);
                if (dependencyGraph.mNeedBuildGraph) {
                    dependencyGraph.buildGraph();
                }
                int x = constraintWidgetContainer3.getX();
                int y = constraintWidgetContainer3.getY();
                measurer = measurer5;
                constraintWidgetContainer3.horizontalRun.start.resolve(x);
                constraintWidgetContainer3.verticalRun.start.resolve(y);
                dependencyGraph.measureWidgets();
                if (dimensionBehaviour == 2 || dimensionBehaviour2 == 2) {
                    if (enabled) {
                        Iterator it4 = arrayList2.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                if (!((WidgetRun) it4.next()).supportsWrapComputation()) {
                                    enabled = false;
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    if (enabled && dimensionBehaviour == 2) {
                        constraintWidgetContainer3.setHorizontalDimensionBehaviour(1);
                        i18 = x;
                        constraintWidgetContainer3.setWidth(dependencyGraph.computeWrap(constraintWidgetContainer3, 0));
                        constraintWidgetContainer3.horizontalRun.dimension.resolve(constraintWidgetContainer3.getWidth());
                    } else {
                        i18 = x;
                    }
                    if (enabled && dimensionBehaviour2 == 2) {
                        i19 = 1;
                        constraintWidgetContainer3.setVerticalDimensionBehaviour(1);
                        constraintWidgetContainer3.setHeight(dependencyGraph.computeWrap(constraintWidgetContainer3, 1));
                        constraintWidgetContainer3.verticalRun.dimension.resolve(constraintWidgetContainer3.getHeight());
                        i20 = iArr3[0];
                        if (i20 != i19 || i20 == 4) {
                            int width3 = constraintWidgetContainer3.getWidth() + i18;
                            constraintWidgetContainer3.horizontalRun.end.resolve(width3);
                            constraintWidgetContainer3.horizontalRun.dimension.resolve(width3 - i18);
                            dependencyGraph.measureWidgets();
                            i21 = iArr3[1];
                            if (i21 != 1 || i21 == 4) {
                                int height2 = constraintWidgetContainer3.getHeight() + y;
                                constraintWidgetContainer3.verticalRun.end.resolve(height2);
                                constraintWidgetContainer3.verticalRun.dimension.resolve(height2 - y);
                            }
                            dependencyGraph.measureWidgets();
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        it = arrayList2.iterator();
                        while (it.hasNext()) {
                            WidgetRun widgetRun = (WidgetRun) it.next();
                            if (widgetRun.widget != constraintWidgetContainer3 || widgetRun.resolved) {
                                widgetRun.applyToWidget();
                            }
                        }
                        it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            WidgetRun widgetRun2 = (WidgetRun) it2.next();
                            if (z5 || widgetRun2.widget != constraintWidgetContainer3) {
                                if (!widgetRun2.start.resolved || ((!widgetRun2.end.resolved && !(widgetRun2 instanceof GuidelineReference)) || (!widgetRun2.dimension.resolved && !(widgetRun2 instanceof ChainRun) && !(widgetRun2 instanceof GuidelineReference)))) {
                                    z6 = false;
                                    break;
                                }
                            }
                        }
                        z6 = true;
                        constraintWidgetContainer3.setHorizontalDimensionBehaviour(dimensionBehaviour);
                        constraintWidgetContainer3.setVerticalDimensionBehaviour(dimensionBehaviour2);
                        z3 = z6;
                        i9 = 2;
                        i16 = 1073741824;
                    }
                } else {
                    i18 = x;
                }
                i19 = 1;
                i20 = iArr3[0];
                if (i20 != i19) {
                }
                int width32 = constraintWidgetContainer3.getWidth() + i18;
                constraintWidgetContainer3.horizontalRun.end.resolve(width32);
                constraintWidgetContainer3.horizontalRun.dimension.resolve(width32 - i18);
                dependencyGraph.measureWidgets();
                i21 = iArr3[1];
                if (i21 != 1) {
                }
                int height22 = constraintWidgetContainer3.getHeight() + y;
                constraintWidgetContainer3.verticalRun.end.resolve(height22);
                constraintWidgetContainer3.verticalRun.dimension.resolve(height22 - y);
                dependencyGraph.measureWidgets();
                z5 = true;
                it = arrayList2.iterator();
                while (it.hasNext()) {
                }
                it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                }
                z6 = true;
                constraintWidgetContainer3.setHorizontalDimensionBehaviour(dimensionBehaviour);
                constraintWidgetContainer3.setVerticalDimensionBehaviour(dimensionBehaviour2);
                z3 = z6;
                i9 = 2;
                i16 = 1073741824;
            } else {
                z2 = z10;
                measurer = measurer5;
                ConstraintWidgetContainer constraintWidgetContainer4 = dependencyGraph.container;
                if (dependencyGraph.mNeedBuildGraph) {
                    Iterator it5 = constraintWidgetContainer4.mChildren.iterator();
                    while (it5.hasNext()) {
                        ConstraintWidget constraintWidget3 = (ConstraintWidget) it5.next();
                        constraintWidget3.ensureWidgetRuns();
                        constraintWidget3.measured = false;
                        HorizontalWidgetRun horizontalWidgetRun2 = constraintWidget3.horizontalRun;
                        horizontalWidgetRun2.dimension.resolved = false;
                        horizontalWidgetRun2.resolved = false;
                        horizontalWidgetRun2.reset();
                        VerticalWidgetRun verticalWidgetRun2 = constraintWidget3.verticalRun;
                        verticalWidgetRun2.dimension.resolved = false;
                        verticalWidgetRun2.resolved = false;
                        verticalWidgetRun2.reset();
                    }
                    i15 = 0;
                    constraintWidgetContainer4.ensureWidgetRuns();
                    constraintWidgetContainer4.measured = false;
                    HorizontalWidgetRun horizontalWidgetRun3 = constraintWidgetContainer4.horizontalRun;
                    horizontalWidgetRun3.dimension.resolved = false;
                    horizontalWidgetRun3.resolved = false;
                    horizontalWidgetRun3.reset();
                    VerticalWidgetRun verticalWidgetRun3 = constraintWidgetContainer4.verticalRun;
                    verticalWidgetRun3.dimension.resolved = false;
                    verticalWidgetRun3.resolved = false;
                    verticalWidgetRun3.reset();
                    dependencyGraph.buildGraph();
                } else {
                    i15 = 0;
                }
                dependencyGraph.basicMeasureWidgets(dependencyGraph.mContainer);
                constraintWidgetContainer4.mX = i15;
                constraintWidgetContainer4.mY = i15;
                constraintWidgetContainer4.horizontalRun.start.resolve(i15);
                constraintWidgetContainer4.verticalRun.start.resolve(i15);
                i16 = 1073741824;
                if (mode == 1073741824) {
                    z3 = constraintWidgetContainer.directMeasureWithOrientation(i15, enabled);
                    i9 = 1;
                } else {
                    i9 = 0;
                    z3 = true;
                }
                if (mode2 == 1073741824) {
                    z3 &= constraintWidgetContainer.directMeasureWithOrientation(1, enabled);
                    i9++;
                }
            }
            if (z3) {
                constraintWidgetContainer.updateFromRuns(mode == i16, mode2 == i16);
            }
        } else {
            z2 = z10;
            measurer = measurer5;
            i9 = 0;
            z3 = false;
        }
        if (z3 && i9 == 2) {
            return;
        }
        int i34 = constraintWidgetContainer.mOptimizationLevel;
        if (i7 > 0) {
            int size4 = constraintWidgetContainer.mChildren.size();
            boolean optimizeFor = constraintWidgetContainer.optimizeFor(64);
            Measurer measurer6 = constraintWidgetContainer.mMeasurer;
            int i35 = 0;
            while (i35 < size4) {
                ConstraintWidget constraintWidget4 = (ConstraintWidget) constraintWidgetContainer.mChildren.get(i35);
                if ((constraintWidget4 instanceof androidx.constraintlayout.core.widgets.Guideline) || (constraintWidget4 instanceof androidx.constraintlayout.core.widgets.Barrier) || constraintWidget4.mInVirtualLayout || (optimizeFor && (horizontalWidgetRun = constraintWidget4.horizontalRun) != null && (verticalWidgetRun = constraintWidget4.verticalRun) != null && horizontalWidgetRun.dimension.resolved && verticalWidgetRun.dimension.resolved)) {
                    i14 = size4;
                } else {
                    int dimensionBehaviour3 = constraintWidget4.getDimensionBehaviour(0);
                    int dimensionBehaviour4 = constraintWidget4.getDimensionBehaviour(1);
                    i14 = size4;
                    boolean z11 = dimensionBehaviour3 == 3 && constraintWidget4.mMatchConstraintDefaultWidth != 1 && dimensionBehaviour4 == 3 && constraintWidget4.mMatchConstraintDefaultHeight != 1;
                    if (!z11 && constraintWidgetContainer.optimizeFor(1) && !(constraintWidget4 instanceof androidx.constraintlayout.core.widgets.Flow)) {
                        if (dimensionBehaviour3 == 3 && constraintWidget4.mMatchConstraintDefaultWidth == 0 && dimensionBehaviour4 != 3 && !constraintWidget4.isInHorizontalChain()) {
                            z11 = true;
                        }
                        if (dimensionBehaviour4 == 3 && constraintWidget4.mMatchConstraintDefaultHeight == 0 && dimensionBehaviour3 != 3 && !constraintWidget4.isInHorizontalChain()) {
                            z11 = true;
                        }
                        if ((dimensionBehaviour3 == 3 || dimensionBehaviour4 == 3) && constraintWidget4.mDimensionRatio > 0.0f) {
                            z11 = true;
                        }
                    }
                    if (!z11) {
                        menuHostHelper.measure(0, constraintWidget4, measurer6);
                    }
                }
                i35++;
                size4 = i14;
            }
            ConstraintLayout constraintLayout = measurer6.layout;
            int childCount2 = constraintLayout.getChildCount();
            ArrayList arrayList3 = constraintLayout.mConstraintHelpers;
            for (int i36 = 0; i36 < childCount2; i36++) {
                constraintLayout.getChildAt(i36);
            }
            int size5 = arrayList3.size();
            if (size5 > 0) {
                for (int i37 = 0; i37 < size5; i37++) {
                    ((ConstraintHelper) arrayList3.get(i37)).getClass();
                }
            }
        }
        menuHostHelper.updateHierarchy(constraintWidgetContainer);
        int size6 = arrayList.size();
        if (i7 > 0) {
            menuHostHelper.solveLinearSystem(constraintWidgetContainer, 0, width2, height);
        }
        if (size6 > 0) {
            int[] iArr4 = constraintWidgetContainer.mListDimensionBehaviors;
            boolean z12 = iArr4[0] == 2;
            boolean z13 = iArr4[1] == 2;
            int max9 = Math.max(constraintWidgetContainer.getWidth(), constraintWidgetContainer2.mMinWidth);
            int max10 = Math.max(constraintWidgetContainer.getHeight(), constraintWidgetContainer2.mMinHeight);
            int i38 = 0;
            boolean z14 = false;
            while (i38 < size6) {
                ConstraintWidget constraintWidget5 = (ConstraintWidget) arrayList.get(i38);
                if (constraintWidget5 instanceof androidx.constraintlayout.core.widgets.Flow) {
                    int width4 = constraintWidget5.getWidth();
                    int height3 = constraintWidget5.getHeight();
                    z4 = z13;
                    i13 = i38;
                    measurer3 = measurer;
                    boolean measure = z14 | menuHostHelper.measure(1, constraintWidget5, measurer3);
                    int width5 = constraintWidget5.getWidth();
                    boolean z15 = measure;
                    int height4 = constraintWidget5.getHeight();
                    if (width5 != width4) {
                        constraintWidget5.setWidth(width5);
                        if (z12 && constraintWidget5.getX() + constraintWidget5.mWidth > max9) {
                            max9 = Math.max(max9, constraintWidget5.getAnchor(4).getMargin() + constraintWidget5.getX() + constraintWidget5.mWidth);
                        }
                        z15 = true;
                    }
                    if (height4 != height3) {
                        constraintWidget5.setHeight(height4);
                        if (z4 && constraintWidget5.getY() + constraintWidget5.mHeight > max10) {
                            max10 = Math.max(max10, constraintWidget5.getAnchor(5).getMargin() + constraintWidget5.getY() + constraintWidget5.mHeight);
                        }
                        z15 = true;
                    }
                    z14 = z15 | ((androidx.constraintlayout.core.widgets.Flow) constraintWidget5).mNeedsCallFromSolver;
                } else {
                    z4 = z13;
                    i13 = i38;
                    measurer3 = measurer;
                }
                i38 = i13 + 1;
                measurer = measurer3;
                z13 = z4;
            }
            boolean z16 = z13;
            int i39 = 0;
            while (true) {
                Measurer measurer7 = measurer;
                if (i39 >= 2) {
                    break;
                }
                boolean z17 = z14;
                int i40 = 0;
                while (i40 < size6) {
                    ConstraintWidget constraintWidget6 = (ConstraintWidget) arrayList.get(i40);
                    if ((!(constraintWidget6 instanceof HelperWidget) || (constraintWidget6 instanceof androidx.constraintlayout.core.widgets.Flow)) && !(constraintWidget6 instanceof androidx.constraintlayout.core.widgets.Guideline)) {
                        i10 = size6;
                        if (constraintWidget6.mVisibility != 8 && ((!z2 || !constraintWidget6.horizontalRun.dimension.resolved || !constraintWidget6.verticalRun.dimension.resolved) && !(constraintWidget6 instanceof androidx.constraintlayout.core.widgets.Flow))) {
                            int width6 = constraintWidget6.getWidth();
                            int height5 = constraintWidget6.getHeight();
                            i11 = i40;
                            int i41 = constraintWidget6.mBaselineDistance;
                            z17 |= menuHostHelper.measure(i39 == 1 ? 2 : 1, constraintWidget6, measurer7);
                            measurer2 = measurer7;
                            int width7 = constraintWidget6.getWidth();
                            i12 = i39;
                            int height6 = constraintWidget6.getHeight();
                            if (width7 != width6) {
                                constraintWidget6.setWidth(width7);
                                if (z12 && constraintWidget6.getX() + constraintWidget6.mWidth > max9) {
                                    max9 = Math.max(max9, constraintWidget6.getAnchor(4).getMargin() + constraintWidget6.getX() + constraintWidget6.mWidth);
                                }
                                z17 = true;
                            }
                            if (height6 != height5) {
                                constraintWidget6.setHeight(height6);
                                if (z16 && constraintWidget6.getY() + constraintWidget6.mHeight > max10) {
                                    max10 = Math.max(max10, constraintWidget6.getAnchor(5).getMargin() + constraintWidget6.getY() + constraintWidget6.mHeight);
                                }
                                z17 = true;
                            }
                            if (constraintWidget6.hasBaseline && i41 != constraintWidget6.mBaselineDistance) {
                                z17 = true;
                            }
                            i40 = i11 + 1;
                            size6 = i10;
                            i39 = i12;
                            measurer7 = measurer2;
                        }
                    } else {
                        i10 = size6;
                    }
                    measurer2 = measurer7;
                    i12 = i39;
                    i11 = i40;
                    i40 = i11 + 1;
                    size6 = i10;
                    i39 = i12;
                    measurer7 = measurer2;
                }
                int i42 = size6;
                measurer = measurer7;
                int i43 = i39;
                if (!z17) {
                    break;
                }
                int i44 = i43 + 1;
                menuHostHelper.solveLinearSystem(constraintWidgetContainer, i44, width2, height);
                i39 = i44;
                size6 = i42;
                z14 = false;
            }
        }
        constraintWidgetContainer.mOptimizationLevel = i34;
        LinearSystem.USE_DEPENDENCY_ORDERING = constraintWidgetContainer.optimizeFor(512);
    }

    @Override // android.view.View
    public final void setId(int i) {
        int id = getId();
        SparseArray sparseArray = this.mChildrenByIds;
        sparseArray.remove(id);
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    public final void setWidgetBaseline(ConstraintWidget constraintWidget, LayoutParams layoutParams, SparseArray sparseArray, int i, int i2) {
        View view = (View) this.mChildrenByIds.get(i);
        ConstraintWidget constraintWidget2 = (ConstraintWidget) sparseArray.get(i);
        if (constraintWidget2 != null && view != null && (view.getLayoutParams() instanceof LayoutParams)) {
            layoutParams.needsBaseline = true;
            if (i2 == 6) {
                LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
                layoutParams2.needsBaseline = true;
                layoutParams2.widget.hasBaseline = true;
            }
            constraintWidget.getAnchor(6).connect(constraintWidget2.getAnchor(i2), layoutParams.baselineMargin, layoutParams.goneBaselineMargin, true);
            constraintWidget.hasBaseline = true;
            constraintWidget.getAnchor(3).reset();
            constraintWidget.getAnchor(5).reset();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.ViewGroup$MarginLayoutParams, androidx.constraintlayout.widget.ConstraintLayout$LayoutParams] */
    public static LayoutParams generateDefaultLayoutParams() {
        ?? marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.guideBegin = -1;
        marginLayoutParams.guideEnd = -1;
        marginLayoutParams.guidePercent = -1.0f;
        marginLayoutParams.guidelineUseRtl = true;
        marginLayoutParams.leftToLeft = -1;
        marginLayoutParams.leftToRight = -1;
        marginLayoutParams.rightToLeft = -1;
        marginLayoutParams.rightToRight = -1;
        marginLayoutParams.topToTop = -1;
        marginLayoutParams.topToBottom = -1;
        marginLayoutParams.bottomToTop = -1;
        marginLayoutParams.bottomToBottom = -1;
        marginLayoutParams.baselineToBaseline = -1;
        marginLayoutParams.baselineToTop = -1;
        marginLayoutParams.baselineToBottom = -1;
        marginLayoutParams.circleConstraint = -1;
        marginLayoutParams.circleRadius = 0;
        marginLayoutParams.circleAngle = 0.0f;
        marginLayoutParams.startToEnd = -1;
        marginLayoutParams.startToStart = -1;
        marginLayoutParams.endToStart = -1;
        marginLayoutParams.endToEnd = -1;
        marginLayoutParams.goneLeftMargin = Integer.MIN_VALUE;
        marginLayoutParams.goneTopMargin = Integer.MIN_VALUE;
        marginLayoutParams.goneRightMargin = Integer.MIN_VALUE;
        marginLayoutParams.goneBottomMargin = Integer.MIN_VALUE;
        marginLayoutParams.goneStartMargin = Integer.MIN_VALUE;
        marginLayoutParams.goneEndMargin = Integer.MIN_VALUE;
        marginLayoutParams.goneBaselineMargin = Integer.MIN_VALUE;
        marginLayoutParams.baselineMargin = 0;
        marginLayoutParams.horizontalBias = 0.5f;
        marginLayoutParams.verticalBias = 0.5f;
        marginLayoutParams.dimensionRatio = null;
        marginLayoutParams.horizontalWeight = -1.0f;
        marginLayoutParams.verticalWeight = -1.0f;
        marginLayoutParams.horizontalChainStyle = 0;
        marginLayoutParams.verticalChainStyle = 0;
        marginLayoutParams.matchConstraintDefaultWidth = 0;
        marginLayoutParams.matchConstraintDefaultHeight = 0;
        marginLayoutParams.matchConstraintMinWidth = 0;
        marginLayoutParams.matchConstraintMinHeight = 0;
        marginLayoutParams.matchConstraintMaxWidth = 0;
        marginLayoutParams.matchConstraintMaxHeight = 0;
        marginLayoutParams.matchConstraintPercentWidth = 1.0f;
        marginLayoutParams.matchConstraintPercentHeight = 1.0f;
        marginLayoutParams.editorAbsoluteX = -1;
        marginLayoutParams.editorAbsoluteY = -1;
        marginLayoutParams.orientation = -1;
        marginLayoutParams.constrainedWidth = false;
        marginLayoutParams.constrainedHeight = false;
        marginLayoutParams.constraintTag = null;
        marginLayoutParams.wrapBehaviorInParent = 0;
        marginLayoutParams.horizontalDimensionFixed = true;
        marginLayoutParams.verticalDimensionFixed = true;
        marginLayoutParams.needsBaseline = false;
        marginLayoutParams.isGuideline = false;
        marginLayoutParams.isHelper = false;
        marginLayoutParams.resolvedLeftToLeft = -1;
        marginLayoutParams.resolvedLeftToRight = -1;
        marginLayoutParams.resolvedRightToLeft = -1;
        marginLayoutParams.resolvedRightToRight = -1;
        marginLayoutParams.resolveGoneLeftMargin = Integer.MIN_VALUE;
        marginLayoutParams.resolveGoneRightMargin = Integer.MIN_VALUE;
        marginLayoutParams.resolvedHorizontalBias = 0.5f;
        marginLayoutParams.widget = new ConstraintWidget();
        return marginLayoutParams;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new Measurer(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, i);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, androidx.constraintlayout.widget.ConstraintLayout$LayoutParams] */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ?? marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams.guideBegin = -1;
        marginLayoutParams.guideEnd = -1;
        marginLayoutParams.guidePercent = -1.0f;
        marginLayoutParams.guidelineUseRtl = true;
        marginLayoutParams.leftToLeft = -1;
        marginLayoutParams.leftToRight = -1;
        marginLayoutParams.rightToLeft = -1;
        marginLayoutParams.rightToRight = -1;
        marginLayoutParams.topToTop = -1;
        marginLayoutParams.topToBottom = -1;
        marginLayoutParams.bottomToTop = -1;
        marginLayoutParams.bottomToBottom = -1;
        marginLayoutParams.baselineToBaseline = -1;
        marginLayoutParams.baselineToTop = -1;
        marginLayoutParams.baselineToBottom = -1;
        marginLayoutParams.circleConstraint = -1;
        marginLayoutParams.circleRadius = 0;
        marginLayoutParams.circleAngle = 0.0f;
        marginLayoutParams.startToEnd = -1;
        marginLayoutParams.startToStart = -1;
        marginLayoutParams.endToStart = -1;
        marginLayoutParams.endToEnd = -1;
        marginLayoutParams.goneLeftMargin = Integer.MIN_VALUE;
        marginLayoutParams.goneTopMargin = Integer.MIN_VALUE;
        marginLayoutParams.goneRightMargin = Integer.MIN_VALUE;
        marginLayoutParams.goneBottomMargin = Integer.MIN_VALUE;
        marginLayoutParams.goneStartMargin = Integer.MIN_VALUE;
        marginLayoutParams.goneEndMargin = Integer.MIN_VALUE;
        marginLayoutParams.goneBaselineMargin = Integer.MIN_VALUE;
        marginLayoutParams.baselineMargin = 0;
        marginLayoutParams.horizontalBias = 0.5f;
        marginLayoutParams.verticalBias = 0.5f;
        marginLayoutParams.dimensionRatio = null;
        marginLayoutParams.horizontalWeight = -1.0f;
        marginLayoutParams.verticalWeight = -1.0f;
        marginLayoutParams.horizontalChainStyle = 0;
        marginLayoutParams.verticalChainStyle = 0;
        marginLayoutParams.matchConstraintDefaultWidth = 0;
        marginLayoutParams.matchConstraintDefaultHeight = 0;
        marginLayoutParams.matchConstraintMinWidth = 0;
        marginLayoutParams.matchConstraintMinHeight = 0;
        marginLayoutParams.matchConstraintMaxWidth = 0;
        marginLayoutParams.matchConstraintMaxHeight = 0;
        marginLayoutParams.matchConstraintPercentWidth = 1.0f;
        marginLayoutParams.matchConstraintPercentHeight = 1.0f;
        marginLayoutParams.editorAbsoluteX = -1;
        marginLayoutParams.editorAbsoluteY = -1;
        marginLayoutParams.orientation = -1;
        marginLayoutParams.constrainedWidth = false;
        marginLayoutParams.constrainedHeight = false;
        marginLayoutParams.constraintTag = null;
        marginLayoutParams.wrapBehaviorInParent = 0;
        marginLayoutParams.horizontalDimensionFixed = true;
        marginLayoutParams.verticalDimensionFixed = true;
        marginLayoutParams.needsBaseline = false;
        marginLayoutParams.isGuideline = false;
        marginLayoutParams.isHelper = false;
        marginLayoutParams.resolvedLeftToLeft = -1;
        marginLayoutParams.resolvedLeftToRight = -1;
        marginLayoutParams.resolvedRightToLeft = -1;
        marginLayoutParams.resolvedRightToRight = -1;
        marginLayoutParams.resolveGoneLeftMargin = Integer.MIN_VALUE;
        marginLayoutParams.resolveGoneRightMargin = Integer.MIN_VALUE;
        marginLayoutParams.resolvedHorizontalBias = 0.5f;
        marginLayoutParams.widget = new ConstraintWidget();
        return marginLayoutParams;
    }
}
