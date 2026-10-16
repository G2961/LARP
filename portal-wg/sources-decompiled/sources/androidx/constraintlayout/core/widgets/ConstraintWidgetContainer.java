package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure;
import androidx.constraintlayout.core.widgets.analyzer.ChainRun;
import androidx.constraintlayout.core.widgets.analyzer.DependencyGraph;
import androidx.constraintlayout.core.widgets.analyzer.Direct;
import androidx.constraintlayout.core.widgets.analyzer.WidgetGroup;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MenuHostHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ConstraintWidgetContainer extends ConstraintWidget {
    public WeakReference horizontalWrapMax;
    public WeakReference horizontalWrapMin;
    public final DependencyGraph mDependencyGraph;
    public boolean mHeightMeasuredTooSmall;
    public ChainHead[] mHorizontalChainsArray;
    public int mHorizontalChainsSize;
    public boolean mIsRtl;
    public final BasicMeasure$Measure mMeasure;
    public ConstraintLayout.Measurer mMeasurer;
    public int mOptimizationLevel;
    public int mPaddingLeft;
    public int mPaddingTop;
    public final LinearSystem mSystem;
    public ChainHead[] mVerticalChainsArray;
    public int mVerticalChainsSize;
    public boolean mWidthMeasuredTooSmall;
    public int pass;
    public WeakReference verticalWrapMax;
    public WeakReference verticalWrapMin;
    public final HashSet widgetsToAdd;
    public ArrayList mChildren = new ArrayList();
    public final MenuHostHelper mBasicMeasureSolver = new MenuHostHelper(this);

    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.constraintlayout.core.widgets.analyzer.DependencyGraph, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure, java.lang.Object] */
    public ConstraintWidgetContainer() {
        ?? obj = new Object();
        obj.mNeedBuildGraph = true;
        obj.mNeedRedoMeasures = true;
        obj.mRuns = new ArrayList();
        new ArrayList();
        obj.mMeasurer = null;
        obj.mMeasure = new Object();
        obj.mGroups = new ArrayList();
        obj.container = this;
        obj.mContainer = this;
        this.mDependencyGraph = obj;
        this.mMeasurer = null;
        this.mIsRtl = false;
        this.mSystem = new LinearSystem();
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
        this.mVerticalChainsArray = new ChainHead[4];
        this.mHorizontalChainsArray = new ChainHead[4];
        this.mOptimizationLevel = 257;
        this.mWidthMeasuredTooSmall = false;
        this.mHeightMeasuredTooSmall = false;
        this.verticalWrapMin = null;
        this.horizontalWrapMin = null;
        this.verticalWrapMax = null;
        this.horizontalWrapMax = null;
        this.widgetsToAdd = new HashSet();
        this.mMeasure = new Object();
    }

    public static void measure(ConstraintWidget constraintWidget, ConstraintLayout.Measurer measurer, BasicMeasure$Measure basicMeasure$Measure) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int i2;
        if (measurer == null) {
            return;
        }
        int i3 = constraintWidget.mVisibility;
        int[] iArr = constraintWidget.mResolvedMatchConstraintDefault;
        if (i3 != 8 && !(constraintWidget instanceof Guideline) && !(constraintWidget instanceof Barrier)) {
            int[] iArr2 = constraintWidget.mListDimensionBehaviors;
            basicMeasure$Measure.horizontalBehavior = iArr2[0];
            basicMeasure$Measure.verticalBehavior = iArr2[1];
            basicMeasure$Measure.horizontalDimension = constraintWidget.getWidth();
            basicMeasure$Measure.verticalDimension = constraintWidget.getHeight();
            basicMeasure$Measure.measuredNeedsSolverPass = false;
            basicMeasure$Measure.measureStrategy = 0;
            if (basicMeasure$Measure.horizontalBehavior == 3) {
                z = true;
            } else {
                z = false;
            }
            if (basicMeasure$Measure.verticalBehavior == 3) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && constraintWidget.mDimensionRatio > 0.0f) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z2 && constraintWidget.mDimensionRatio > 0.0f) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z && constraintWidget.hasDanglingDimension(0) && constraintWidget.mMatchConstraintDefaultWidth == 0 && !z3) {
                basicMeasure$Measure.horizontalBehavior = 2;
                if (z2 && constraintWidget.mMatchConstraintDefaultHeight == 0) {
                    basicMeasure$Measure.horizontalBehavior = 1;
                }
                z = false;
            }
            if (z2 && constraintWidget.hasDanglingDimension(1) && constraintWidget.mMatchConstraintDefaultHeight == 0 && !z4) {
                basicMeasure$Measure.verticalBehavior = 2;
                if (z && constraintWidget.mMatchConstraintDefaultWidth == 0) {
                    basicMeasure$Measure.verticalBehavior = 1;
                }
                z2 = false;
            }
            if (constraintWidget.isResolvedHorizontally()) {
                basicMeasure$Measure.horizontalBehavior = 1;
                z = false;
            }
            if (constraintWidget.isResolvedVertically()) {
                basicMeasure$Measure.verticalBehavior = 1;
                z2 = false;
            }
            if (z3) {
                if (iArr[0] == 4) {
                    basicMeasure$Measure.horizontalBehavior = 1;
                } else if (!z2) {
                    if (basicMeasure$Measure.verticalBehavior == 1) {
                        i2 = basicMeasure$Measure.verticalDimension;
                    } else {
                        basicMeasure$Measure.horizontalBehavior = 2;
                        measurer.measure(constraintWidget, basicMeasure$Measure);
                        i2 = basicMeasure$Measure.measuredHeight;
                    }
                    basicMeasure$Measure.horizontalBehavior = 1;
                    basicMeasure$Measure.horizontalDimension = (int) (constraintWidget.mDimensionRatio * i2);
                }
            }
            if (z4) {
                if (iArr[1] == 4) {
                    basicMeasure$Measure.verticalBehavior = 1;
                } else if (!z) {
                    if (basicMeasure$Measure.horizontalBehavior == 1) {
                        i = basicMeasure$Measure.horizontalDimension;
                    } else {
                        basicMeasure$Measure.verticalBehavior = 2;
                        measurer.measure(constraintWidget, basicMeasure$Measure);
                        i = basicMeasure$Measure.measuredWidth;
                    }
                    basicMeasure$Measure.verticalBehavior = 1;
                    if (constraintWidget.mDimensionRatioSide == -1) {
                        basicMeasure$Measure.verticalDimension = (int) (i / constraintWidget.mDimensionRatio);
                    } else {
                        basicMeasure$Measure.verticalDimension = (int) (constraintWidget.mDimensionRatio * i);
                    }
                }
            }
            measurer.measure(constraintWidget, basicMeasure$Measure);
            constraintWidget.setWidth(basicMeasure$Measure.measuredWidth);
            constraintWidget.setHeight(basicMeasure$Measure.measuredHeight);
            constraintWidget.hasBaseline = basicMeasure$Measure.measuredHasBaseline;
            constraintWidget.setBaselineDistance(basicMeasure$Measure.measuredBaseline);
            basicMeasure$Measure.measureStrategy = 0;
            return;
        }
        basicMeasure$Measure.measuredWidth = 0;
        basicMeasure$Measure.measuredHeight = 0;
    }

    public final void addChain(ConstraintWidget constraintWidget, int i) {
        if (i == 0) {
            int i2 = this.mHorizontalChainsSize + 1;
            ChainHead[] chainHeadArr = this.mHorizontalChainsArray;
            if (i2 >= chainHeadArr.length) {
                this.mHorizontalChainsArray = (ChainHead[]) Arrays.copyOf(chainHeadArr, chainHeadArr.length * 2);
            }
            ChainHead[] chainHeadArr2 = this.mHorizontalChainsArray;
            int i3 = this.mHorizontalChainsSize;
            chainHeadArr2[i3] = new ChainHead(constraintWidget, 0, this.mIsRtl);
            this.mHorizontalChainsSize = i3 + 1;
            return;
        }
        if (i == 1) {
            int i4 = this.mVerticalChainsSize + 1;
            ChainHead[] chainHeadArr3 = this.mVerticalChainsArray;
            if (i4 >= chainHeadArr3.length) {
                this.mVerticalChainsArray = (ChainHead[]) Arrays.copyOf(chainHeadArr3, chainHeadArr3.length * 2);
            }
            ChainHead[] chainHeadArr4 = this.mVerticalChainsArray;
            int i5 = this.mVerticalChainsSize;
            chainHeadArr4[i5] = new ChainHead(constraintWidget, 1, this.mIsRtl);
            this.mVerticalChainsSize = i5 + 1;
        }
    }

    public final void addChildrenToSolver(LinearSystem linearSystem) {
        ConstraintWidgetContainer constraintWidgetContainer;
        LinearSystem linearSystem2;
        int i;
        boolean optimizeFor = optimizeFor(64);
        addToSolver(linearSystem, optimizeFor);
        int size = this.mChildren.size();
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) this.mChildren.get(i2);
            boolean[] zArr = constraintWidget.mIsInBarrier;
            zArr[0] = false;
            zArr[1] = false;
            if (constraintWidget instanceof Barrier) {
                z = true;
            }
        }
        if (z) {
            for (int i3 = 0; i3 < size; i3++) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) this.mChildren.get(i3);
                if (constraintWidget2 instanceof Barrier) {
                    Barrier barrier = (Barrier) constraintWidget2;
                    for (int i4 = 0; i4 < barrier.mWidgetsCount; i4++) {
                        ConstraintWidget constraintWidget3 = barrier.mWidgets[i4];
                        if (barrier.mAllowsGoneWidget || constraintWidget3.allowedInBarrier()) {
                            int i5 = barrier.mBarrierType;
                            if (i5 != 0 && i5 != 1) {
                                if (i5 == 2 || i5 == 3) {
                                    constraintWidget3.mIsInBarrier[1] = true;
                                }
                            } else {
                                constraintWidget3.mIsInBarrier[0] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.widgetsToAdd;
        hashSet.clear();
        for (int i6 = 0; i6 < size; i6++) {
            ConstraintWidget constraintWidget4 = (ConstraintWidget) this.mChildren.get(i6);
            constraintWidget4.getClass();
            boolean z2 = constraintWidget4 instanceof Flow;
            if (z2 || (constraintWidget4 instanceof Guideline)) {
                if (z2) {
                    hashSet.add(constraintWidget4);
                } else {
                    constraintWidget4.addToSolver(linearSystem, optimizeFor);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Flow flow = (Flow) ((ConstraintWidget) it.next());
                for (int i7 = 0; i7 < flow.mWidgetsCount; i7++) {
                    if (hashSet.contains(flow.mWidgets[i7])) {
                        flow.addToSolver(linearSystem, optimizeFor);
                        hashSet.remove(flow);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((ConstraintWidget) it2.next()).addToSolver(linearSystem, optimizeFor);
                }
                hashSet.clear();
            }
        }
        if (LinearSystem.USE_DEPENDENCY_ORDERING) {
            HashSet hashSet2 = new HashSet();
            for (int i8 = 0; i8 < size; i8++) {
                ConstraintWidget constraintWidget5 = (ConstraintWidget) this.mChildren.get(i8);
                constraintWidget5.getClass();
                if (!(constraintWidget5 instanceof Flow) && !(constraintWidget5 instanceof Guideline)) {
                    hashSet2.add(constraintWidget5);
                }
            }
            if (this.mListDimensionBehaviors[0] == 2) {
                i = 0;
            } else {
                i = 1;
            }
            constraintWidgetContainer = this;
            linearSystem2 = linearSystem;
            constraintWidgetContainer.addChildrenToSolverByDependency(this, linearSystem2, hashSet2, i, false);
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                ConstraintWidget constraintWidget6 = (ConstraintWidget) it3.next();
                Chain.checkMatchParent(this, linearSystem2, constraintWidget6);
                constraintWidget6.addToSolver(linearSystem2, optimizeFor);
            }
        } else {
            constraintWidgetContainer = this;
            linearSystem2 = linearSystem;
            for (int i9 = 0; i9 < size; i9++) {
                ConstraintWidget constraintWidget7 = (ConstraintWidget) constraintWidgetContainer.mChildren.get(i9);
                if (constraintWidget7 instanceof ConstraintWidgetContainer) {
                    int[] iArr = constraintWidget7.mListDimensionBehaviors;
                    int i10 = iArr[0];
                    int i11 = iArr[1];
                    if (i10 == 2) {
                        constraintWidget7.setHorizontalDimensionBehaviour(1);
                    }
                    if (i11 == 2) {
                        constraintWidget7.setVerticalDimensionBehaviour(1);
                    }
                    constraintWidget7.addToSolver(linearSystem2, optimizeFor);
                    if (i10 == 2) {
                        constraintWidget7.setHorizontalDimensionBehaviour(i10);
                    }
                    if (i11 == 2) {
                        constraintWidget7.setVerticalDimensionBehaviour(i11);
                    }
                } else {
                    Chain.checkMatchParent(this, linearSystem2, constraintWidget7);
                    if (!(constraintWidget7 instanceof Flow) && !(constraintWidget7 instanceof Guideline)) {
                        constraintWidget7.addToSolver(linearSystem2, optimizeFor);
                    }
                }
            }
        }
        if (constraintWidgetContainer.mHorizontalChainsSize > 0) {
            Chain.applyChainConstraints(this, linearSystem2, null, 0);
        }
        if (constraintWidgetContainer.mVerticalChainsSize > 0) {
            Chain.applyChainConstraints(this, linearSystem2, null, 1);
        }
    }

    public final boolean directMeasureWithOrientation(int i, boolean z) {
        boolean z2;
        boolean z3;
        DependencyGraph dependencyGraph = this.mDependencyGraph;
        ArrayList arrayList = dependencyGraph.mRuns;
        ConstraintWidgetContainer constraintWidgetContainer = dependencyGraph.container;
        boolean z4 = false;
        int dimensionBehaviour = constraintWidgetContainer.getDimensionBehaviour(0);
        int[] iArr = constraintWidgetContainer.mListDimensionBehaviors;
        int dimensionBehaviour2 = constraintWidgetContainer.getDimensionBehaviour(1);
        int x = constraintWidgetContainer.getX();
        int y = constraintWidgetContainer.getY();
        if (z && (dimensionBehaviour == 2 || dimensionBehaviour2 == 2)) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    WidgetRun widgetRun = (WidgetRun) it.next();
                    if (widgetRun.orientation == i && !widgetRun.supportsWrapComputation()) {
                        z3 = false;
                        break;
                    }
                } else {
                    z3 = z;
                    break;
                }
            }
            if (i == 0) {
                if (z3 && dimensionBehaviour == 2) {
                    constraintWidgetContainer.setHorizontalDimensionBehaviour(1);
                    constraintWidgetContainer.setWidth(dependencyGraph.computeWrap(constraintWidgetContainer, 0));
                    constraintWidgetContainer.horizontalRun.dimension.resolve(constraintWidgetContainer.getWidth());
                }
            } else if (z3 && dimensionBehaviour2 == 2) {
                constraintWidgetContainer.setVerticalDimensionBehaviour(1);
                constraintWidgetContainer.setHeight(dependencyGraph.computeWrap(constraintWidgetContainer, 1));
                constraintWidgetContainer.verticalRun.dimension.resolve(constraintWidgetContainer.getHeight());
            }
        }
        if (i == 0) {
            int i2 = iArr[0];
            if (i2 == 1 || i2 == 4) {
                int width = constraintWidgetContainer.getWidth() + x;
                constraintWidgetContainer.horizontalRun.end.resolve(width);
                constraintWidgetContainer.horizontalRun.dimension.resolve(width - x);
                z2 = true;
            }
            z2 = false;
        } else {
            int i3 = iArr[1];
            if (i3 == 1 || i3 == 4) {
                int height = constraintWidgetContainer.getHeight() + y;
                constraintWidgetContainer.verticalRun.end.resolve(height);
                constraintWidgetContainer.verticalRun.dimension.resolve(height - y);
                z2 = true;
            }
            z2 = false;
        }
        dependencyGraph.measureWidgets();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            WidgetRun widgetRun2 = (WidgetRun) it2.next();
            if (widgetRun2.orientation == i && (widgetRun2.widget != constraintWidgetContainer || widgetRun2.resolved)) {
                widgetRun2.applyToWidget();
            }
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (it3.hasNext()) {
                WidgetRun widgetRun3 = (WidgetRun) it3.next();
                if (widgetRun3.orientation == i && (z2 || widgetRun3.widget != constraintWidgetContainer)) {
                    if (!widgetRun3.start.resolved) {
                        break;
                    }
                    if (!widgetRun3.end.resolved) {
                        break;
                    }
                    if (!(widgetRun3 instanceof ChainRun) && !widgetRun3.dimension.resolved) {
                        break;
                    }
                }
            } else {
                z4 = true;
                break;
            }
        }
        constraintWidgetContainer.setHorizontalDimensionBehaviour(dimensionBehaviour);
        constraintWidgetContainer.setVerticalDimensionBehaviour(dimensionBehaviour2);
        return z4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:215:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x07d0  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x082e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x083b A[LOOP:14: B:281:0x0839->B:282:0x083b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x08a1  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x08c1  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x08ce  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0909  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x090b  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0905  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x08ca  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x08ae  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0811  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x091a  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x0648 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:620:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x0663  */
    /* JADX WARN: Type inference failed for: r5v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v98, types: [androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void layout() {
        Object[] objArr;
        ConstraintAnchor constraintAnchor;
        int i;
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        int i2;
        boolean z4;
        boolean z5;
        boolean z6;
        ConstraintAnchor constraintAnchor2;
        boolean[] zArr;
        boolean z7;
        int max;
        ?? r5;
        boolean z8;
        int max2;
        boolean z9;
        int i3;
        int i4;
        int max3;
        int max4;
        WidgetGroup widgetGroup;
        WidgetGroup widgetGroup2;
        int measureWrap;
        int i5;
        WidgetGroup widgetGroup3;
        WidgetGroup widgetGroup4;
        boolean z10;
        ArrayList arrayList;
        ArrayList arrayList2;
        ConstraintLayout.Measurer measurer;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i6;
        boolean z11;
        this.mX = 0;
        this.mY = 0;
        this.mWidthMeasuredTooSmall = false;
        this.mHeightMeasuredTooSmall = false;
        int size = this.mChildren.size();
        int max5 = Math.max(0, getWidth());
        int max6 = Math.max(0, getHeight());
        int[] iArr = this.mListDimensionBehaviors;
        int i7 = iArr[1];
        int i8 = iArr[0];
        int i9 = this.pass;
        ConstraintAnchor constraintAnchor3 = this.mTop;
        ConstraintAnchor constraintAnchor4 = this.mLeft;
        if (i9 == 0 && Chain.enabled(this.mOptimizationLevel, 1)) {
            ConstraintLayout.Measurer measurer2 = this.mMeasurer;
            int i10 = iArr[0];
            int i11 = iArr[1];
            resetFinalResolution();
            ArrayList arrayList5 = this.mChildren;
            int size2 = arrayList5.size();
            for (int i12 = 0; i12 < size2; i12++) {
                ((ConstraintWidget) arrayList5.get(i12)).resetFinalResolution();
            }
            boolean z12 = this.mIsRtl;
            if (i10 == 1) {
                setFinalHorizontal(0, getWidth());
            } else {
                constraintAnchor4.setFinalValue(0);
                this.mX = 0;
            }
            int i13 = 0;
            boolean z13 = false;
            boolean z14 = false;
            while (i13 < size2) {
                int[] iArr2 = iArr;
                ConstraintWidget constraintWidget = (ConstraintWidget) arrayList5.get(i13);
                int i14 = i13;
                if (constraintWidget instanceof Guideline) {
                    Guideline guideline = (Guideline) constraintWidget;
                    z11 = z13;
                    if (guideline.mOrientation == 1) {
                        int i15 = guideline.mRelativeBegin;
                        if (i15 != -1) {
                            guideline.setFinalValue(i15);
                        } else if (guideline.mRelativeEnd != -1 && isResolvedHorizontally()) {
                            guideline.setFinalValue(getWidth() - guideline.mRelativeEnd);
                        } else if (isResolvedHorizontally()) {
                            guideline.setFinalValue((int) ((guideline.mRelativePercent * getWidth()) + 0.5f));
                        }
                        z11 = true;
                    }
                } else {
                    z11 = z13;
                    if ((constraintWidget instanceof Barrier) && ((Barrier) constraintWidget).getOrientation() == 0) {
                        z13 = z11;
                        z14 = true;
                        i13 = i14 + 1;
                        iArr = iArr2;
                    }
                }
                z13 = z11;
                i13 = i14 + 1;
                iArr = iArr2;
            }
            objArr = iArr;
            if (z13) {
                for (int i16 = 0; i16 < size2; i16 = i6 + 1) {
                    ConstraintWidget constraintWidget2 = (ConstraintWidget) arrayList5.get(i16);
                    if (constraintWidget2 instanceof Guideline) {
                        Guideline guideline2 = (Guideline) constraintWidget2;
                        i6 = i16;
                        if (guideline2.mOrientation == 1) {
                            Direct.horizontalSolvingPass(0, guideline2, measurer2, z12);
                        }
                    } else {
                        i6 = i16;
                    }
                }
            }
            Direct.horizontalSolvingPass(0, this, measurer2, z12);
            if (z14) {
                for (int i17 = 0; i17 < size2; i17++) {
                    ConstraintWidget constraintWidget3 = (ConstraintWidget) arrayList5.get(i17);
                    if (constraintWidget3 instanceof Barrier) {
                        Barrier barrier = (Barrier) constraintWidget3;
                        if (barrier.getOrientation() == 0 && barrier.allSolved()) {
                            Direct.horizontalSolvingPass(1, barrier, measurer2, z12);
                        }
                    }
                }
            }
            if (i11 == 1) {
                setFinalVertical(0, getHeight());
            } else {
                constraintAnchor3.setFinalValue(0);
                this.mY = 0;
            }
            int i18 = 0;
            boolean z15 = false;
            boolean z16 = false;
            while (i18 < size2) {
                ConstraintWidget constraintWidget4 = (ConstraintWidget) arrayList5.get(i18);
                int i19 = i18;
                if (constraintWidget4 instanceof Guideline) {
                    Guideline guideline3 = (Guideline) constraintWidget4;
                    if (guideline3.mOrientation == 0) {
                        int i20 = guideline3.mRelativeBegin;
                        if (i20 != -1) {
                            guideline3.setFinalValue(i20);
                        } else if (guideline3.mRelativeEnd != -1 && isResolvedVertically()) {
                            guideline3.setFinalValue(getHeight() - guideline3.mRelativeEnd);
                        } else if (isResolvedVertically()) {
                            guideline3.setFinalValue((int) ((guideline3.mRelativePercent * getHeight()) + 0.5f));
                        }
                        z15 = true;
                    }
                } else if ((constraintWidget4 instanceof Barrier) && ((Barrier) constraintWidget4).getOrientation() == 1) {
                    z16 = true;
                }
                i18 = i19 + 1;
            }
            if (z15) {
                for (int i21 = 0; i21 < size2; i21++) {
                    ConstraintWidget constraintWidget5 = (ConstraintWidget) arrayList5.get(i21);
                    if (constraintWidget5 instanceof Guideline) {
                        Guideline guideline4 = (Guideline) constraintWidget5;
                        if (guideline4.mOrientation == 0) {
                            Direct.verticalSolvingPass(1, guideline4, measurer2);
                        }
                    }
                }
            }
            Direct.verticalSolvingPass(0, this, measurer2);
            if (z16) {
                for (int i22 = 0; i22 < size2; i22++) {
                    ConstraintWidget constraintWidget6 = (ConstraintWidget) arrayList5.get(i22);
                    if (constraintWidget6 instanceof Barrier) {
                        Barrier barrier2 = (Barrier) constraintWidget6;
                        if (barrier2.getOrientation() == 1 && barrier2.allSolved()) {
                            Direct.verticalSolvingPass(1, barrier2, measurer2);
                        }
                    }
                }
            }
            for (int i23 = 0; i23 < size2; i23++) {
                ConstraintWidget constraintWidget7 = (ConstraintWidget) arrayList5.get(i23);
                if (constraintWidget7.isMeasureRequested() && Direct.canMeasure(constraintWidget7)) {
                    measure(constraintWidget7, measurer2, Direct.measure);
                    if (constraintWidget7 instanceof Guideline) {
                        if (((Guideline) constraintWidget7).mOrientation == 0) {
                            Direct.verticalSolvingPass(0, constraintWidget7, measurer2);
                        } else {
                            Direct.horizontalSolvingPass(0, constraintWidget7, measurer2, z12);
                        }
                    } else {
                        Direct.horizontalSolvingPass(0, constraintWidget7, measurer2, z12);
                        Direct.verticalSolvingPass(0, constraintWidget7, measurer2);
                    }
                }
            }
            for (int i24 = 0; i24 < size; i24++) {
                ConstraintWidget constraintWidget8 = (ConstraintWidget) this.mChildren.get(i24);
                if (constraintWidget8.isMeasureRequested() && !(constraintWidget8 instanceof Guideline) && !(constraintWidget8 instanceof Barrier) && !(constraintWidget8 instanceof Flow) && !constraintWidget8.mInVirtualLayout) {
                    int dimensionBehaviour = constraintWidget8.getDimensionBehaviour(0);
                    int dimensionBehaviour2 = constraintWidget8.getDimensionBehaviour(1);
                    if (dimensionBehaviour != 3 || constraintWidget8.mMatchConstraintDefaultWidth == 1 || dimensionBehaviour2 != 3 || constraintWidget8.mMatchConstraintDefaultHeight == 1) {
                        measure(constraintWidget8, this.mMeasurer, new Object());
                    }
                }
            }
        } else {
            objArr = iArr;
        }
        LinearSystem linearSystem = this.mSystem;
        if (size <= 2 || ((i8 != 2 && i7 != 2) || !Chain.enabled(this.mOptimizationLevel, 1024))) {
            constraintAnchor = constraintAnchor4;
        } else {
            ConstraintLayout.Measurer measurer3 = this.mMeasurer;
            ArrayList arrayList6 = this.mChildren;
            int size3 = arrayList6.size();
            int i25 = 0;
            while (true) {
                if (i25 < size3) {
                    ConstraintWidget constraintWidget9 = (ConstraintWidget) arrayList6.get(i25);
                    char c2 = objArr[0];
                    char c3 = objArr[1];
                    int i26 = i25;
                    int[] iArr3 = constraintWidget9.mListDimensionBehaviors;
                    constraintAnchor = constraintAnchor4;
                    if (!Direct.validInGroup(c2, c3, iArr3[0], iArr3[1]) || (constraintWidget9 instanceof Flow)) {
                        break;
                    }
                    i25 = i26 + 1;
                    constraintAnchor4 = constraintAnchor;
                } else {
                    constraintAnchor = constraintAnchor4;
                    int i27 = 0;
                    ArrayList arrayList7 = null;
                    ArrayList arrayList8 = null;
                    ArrayList arrayList9 = null;
                    ArrayList arrayList10 = null;
                    ArrayList arrayList11 = null;
                    ArrayList arrayList12 = null;
                    while (i27 < size3) {
                        int i28 = i27;
                        ConstraintWidget constraintWidget10 = (ConstraintWidget) arrayList6.get(i27);
                        ArrayList arrayList13 = arrayList7;
                        char c4 = objArr[0];
                        ArrayList arrayList14 = arrayList8;
                        char c5 = objArr[1];
                        ArrayList arrayList15 = arrayList9;
                        int[] iArr4 = constraintWidget10.mListDimensionBehaviors;
                        ArrayList arrayList16 = arrayList10;
                        if (!Direct.validInGroup(c4, c5, iArr4[0], iArr4[1])) {
                            measure(constraintWidget10, measurer3, this.mMeasure);
                        }
                        boolean z17 = constraintWidget10 instanceof Guideline;
                        if (z17) {
                            Guideline guideline5 = (Guideline) constraintWidget10;
                            if (guideline5.mOrientation == 0) {
                                if (arrayList15 == null) {
                                    arrayList9 = new ArrayList();
                                } else {
                                    arrayList9 = arrayList15;
                                }
                                arrayList9.add(guideline5);
                            } else {
                                arrayList9 = arrayList15;
                            }
                            z10 = z17;
                            if (guideline5.mOrientation == 1) {
                                if (arrayList13 == null) {
                                    arrayList = new ArrayList();
                                } else {
                                    arrayList = arrayList13;
                                }
                                arrayList.add(guideline5);
                            } else {
                                arrayList = arrayList13;
                            }
                        } else {
                            z10 = z17;
                            arrayList = arrayList13;
                            arrayList9 = arrayList15;
                        }
                        if (constraintWidget10 instanceof HelperWidget) {
                            if (constraintWidget10 instanceof Barrier) {
                                Barrier barrier3 = (Barrier) constraintWidget10;
                                if (barrier3.getOrientation() == 0) {
                                    if (arrayList14 == null) {
                                        arrayList3 = new ArrayList();
                                    } else {
                                        arrayList3 = arrayList14;
                                    }
                                    arrayList3.add(barrier3);
                                } else {
                                    arrayList3 = arrayList14;
                                }
                                arrayList2 = arrayList;
                                measurer = measurer3;
                                if (barrier3.getOrientation() == 1) {
                                    if (arrayList16 == null) {
                                        arrayList4 = new ArrayList();
                                    } else {
                                        arrayList4 = arrayList16;
                                    }
                                    arrayList4.add(barrier3);
                                    arrayList16 = arrayList4;
                                }
                                arrayList8 = arrayList3;
                            } else {
                                arrayList2 = arrayList;
                                measurer = measurer3;
                                HelperWidget helperWidget = (HelperWidget) constraintWidget10;
                                if (arrayList14 == null) {
                                    arrayList8 = new ArrayList();
                                } else {
                                    arrayList8 = arrayList14;
                                }
                                arrayList8.add(helperWidget);
                                if (arrayList16 == null) {
                                    arrayList10 = new ArrayList();
                                } else {
                                    arrayList10 = arrayList16;
                                }
                                arrayList10.add(helperWidget);
                                if (constraintWidget10.mLeft.mTarget == null && constraintWidget10.mRight.mTarget == null && !z10 && !(constraintWidget10 instanceof Barrier)) {
                                    if (arrayList11 == null) {
                                        arrayList11 = new ArrayList();
                                    }
                                    ArrayList arrayList17 = arrayList11;
                                    arrayList17.add(constraintWidget10);
                                    arrayList11 = arrayList17;
                                }
                                if (constraintWidget10.mTop.mTarget == null && constraintWidget10.mBottom.mTarget == null && constraintWidget10.mBaseline.mTarget == null && !z10 && !(constraintWidget10 instanceof Barrier)) {
                                    if (arrayList12 == null) {
                                        arrayList12 = new ArrayList();
                                    }
                                    ArrayList arrayList18 = arrayList12;
                                    arrayList18.add(constraintWidget10);
                                    arrayList12 = arrayList18;
                                }
                                i27 = i28 + 1;
                                arrayList7 = arrayList2;
                                measurer3 = measurer;
                            }
                        } else {
                            arrayList2 = arrayList;
                            measurer = measurer3;
                            arrayList8 = arrayList14;
                        }
                        arrayList10 = arrayList16;
                        if (constraintWidget10.mLeft.mTarget == null) {
                            if (arrayList11 == null) {
                            }
                            ArrayList arrayList172 = arrayList11;
                            arrayList172.add(constraintWidget10);
                            arrayList11 = arrayList172;
                        }
                        if (constraintWidget10.mTop.mTarget == null) {
                            if (arrayList12 == null) {
                            }
                            ArrayList arrayList182 = arrayList12;
                            arrayList182.add(constraintWidget10);
                            arrayList12 = arrayList182;
                        }
                        i27 = i28 + 1;
                        arrayList7 = arrayList2;
                        measurer3 = measurer;
                    }
                    ArrayList arrayList19 = arrayList7;
                    ArrayList arrayList20 = arrayList8;
                    ArrayList arrayList21 = arrayList9;
                    ArrayList arrayList22 = arrayList10;
                    ArrayList arrayList23 = new ArrayList();
                    if (arrayList19 != null) {
                        Iterator it = arrayList19.iterator();
                        while (it.hasNext()) {
                            Direct.findDependents((Guideline) it.next(), 0, arrayList23, null);
                        }
                    }
                    WidgetGroup widgetGroup5 = null;
                    int i29 = 0;
                    if (arrayList20 != null) {
                        Iterator it2 = arrayList20.iterator();
                        while (it2.hasNext()) {
                            HelperWidget helperWidget2 = (HelperWidget) it2.next();
                            WidgetGroup findDependents = Direct.findDependents(helperWidget2, i29, arrayList23, widgetGroup5);
                            helperWidget2.addDependents(i29, findDependents, arrayList23);
                            findDependents.cleanup(arrayList23);
                            widgetGroup5 = null;
                            i29 = 0;
                        }
                    }
                    HashSet hashSet = getAnchor(2).mDependents;
                    if (hashSet != null) {
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            Direct.findDependents(((ConstraintAnchor) it3.next()).mOwner, 0, arrayList23, null);
                        }
                    }
                    HashSet hashSet2 = getAnchor(4).mDependents;
                    if (hashSet2 != null) {
                        Iterator it4 = hashSet2.iterator();
                        while (it4.hasNext()) {
                            Direct.findDependents(((ConstraintAnchor) it4.next()).mOwner, 0, arrayList23, null);
                        }
                    }
                    HashSet hashSet3 = getAnchor(7).mDependents;
                    if (hashSet3 != null) {
                        Iterator it5 = hashSet3.iterator();
                        while (it5.hasNext()) {
                            Direct.findDependents(((ConstraintAnchor) it5.next()).mOwner, 0, arrayList23, null);
                        }
                    }
                    WidgetGroup widgetGroup6 = null;
                    if (arrayList11 != null) {
                        Iterator it6 = arrayList11.iterator();
                        while (it6.hasNext()) {
                            Direct.findDependents((ConstraintWidget) it6.next(), 0, arrayList23, null);
                        }
                    }
                    if (arrayList21 != null) {
                        Iterator it7 = arrayList21.iterator();
                        while (it7.hasNext()) {
                            Direct.findDependents((Guideline) it7.next(), 1, arrayList23, null);
                        }
                    }
                    int i30 = 1;
                    if (arrayList22 != null) {
                        Iterator it8 = arrayList22.iterator();
                        while (it8.hasNext()) {
                            HelperWidget helperWidget3 = (HelperWidget) it8.next();
                            WidgetGroup findDependents2 = Direct.findDependents(helperWidget3, i30, arrayList23, widgetGroup6);
                            helperWidget3.addDependents(i30, findDependents2, arrayList23);
                            findDependents2.cleanup(arrayList23);
                            widgetGroup6 = null;
                            i30 = 1;
                        }
                    }
                    HashSet hashSet4 = getAnchor(3).mDependents;
                    if (hashSet4 != null) {
                        Iterator it9 = hashSet4.iterator();
                        while (it9.hasNext()) {
                            Direct.findDependents(((ConstraintAnchor) it9.next()).mOwner, 1, arrayList23, null);
                        }
                    }
                    HashSet hashSet5 = getAnchor(6).mDependents;
                    if (hashSet5 != null) {
                        Iterator it10 = hashSet5.iterator();
                        while (it10.hasNext()) {
                            Direct.findDependents(((ConstraintAnchor) it10.next()).mOwner, 1, arrayList23, null);
                        }
                    }
                    HashSet hashSet6 = getAnchor(5).mDependents;
                    if (hashSet6 != null) {
                        Iterator it11 = hashSet6.iterator();
                        while (it11.hasNext()) {
                            Direct.findDependents(((ConstraintAnchor) it11.next()).mOwner, 1, arrayList23, null);
                        }
                    }
                    HashSet hashSet7 = getAnchor(7).mDependents;
                    if (hashSet7 != null) {
                        Iterator it12 = hashSet7.iterator();
                        while (it12.hasNext()) {
                            Direct.findDependents(((ConstraintAnchor) it12.next()).mOwner, 1, arrayList23, null);
                        }
                    }
                    boolean z18 = true;
                    if (arrayList12 != null) {
                        Iterator it13 = arrayList12.iterator();
                        while (it13.hasNext()) {
                            Direct.findDependents((ConstraintWidget) it13.next(), 1, arrayList23, null);
                        }
                    }
                    int i31 = 0;
                    while (i31 < size3) {
                        ConstraintWidget constraintWidget11 = (ConstraintWidget) arrayList6.get(i31);
                        int[] iArr5 = constraintWidget11.mListDimensionBehaviors;
                        boolean z19 = z18;
                        if (iArr5[0] == 3 && iArr5[z19 ? 1 : 0] == 3) {
                            int i32 = constraintWidget11.horizontalGroup;
                            int size4 = arrayList23.size();
                            int i33 = 0;
                            while (true) {
                                if (i33 < size4) {
                                    i5 = i31;
                                    widgetGroup3 = (WidgetGroup) arrayList23.get(i33);
                                    int i34 = size4;
                                    if (i32 == widgetGroup3.id) {
                                        break;
                                    }
                                    i33++;
                                    size4 = i34;
                                    i31 = i5;
                                } else {
                                    i5 = i31;
                                    widgetGroup3 = null;
                                    break;
                                }
                            }
                            int i35 = constraintWidget11.verticalGroup;
                            int size5 = arrayList23.size();
                            int i36 = 0;
                            while (true) {
                                if (i36 < size5) {
                                    widgetGroup4 = (WidgetGroup) arrayList23.get(i36);
                                    int i37 = size5;
                                    if (i35 == widgetGroup4.id) {
                                        break;
                                    }
                                    i36++;
                                    size5 = i37;
                                } else {
                                    widgetGroup4 = null;
                                    break;
                                }
                            }
                            if (widgetGroup3 != null && widgetGroup4 != null) {
                                widgetGroup3.moveTo(0, widgetGroup4);
                                widgetGroup4.orientation = 2;
                                arrayList23.remove(widgetGroup3);
                            }
                        } else {
                            i5 = i31;
                        }
                        i31 = i5 + 1;
                        z18 = true;
                    }
                    if (arrayList23.size() > 1) {
                        int i38 = 0;
                        if (objArr[0] == 2) {
                            Iterator it14 = arrayList23.iterator();
                            int i39 = 0;
                            widgetGroup = null;
                            while (it14.hasNext()) {
                                WidgetGroup widgetGroup7 = (WidgetGroup) it14.next();
                                if (widgetGroup7.orientation != 1) {
                                    int measureWrap2 = widgetGroup7.measureWrap(linearSystem, i38);
                                    if (measureWrap2 > i39) {
                                        widgetGroup = widgetGroup7;
                                        i39 = measureWrap2;
                                    }
                                    i38 = 0;
                                }
                            }
                            if (widgetGroup != null) {
                                setHorizontalDimensionBehaviour(1);
                                setWidth(i39);
                                if (objArr[1] == 2) {
                                    Iterator it15 = arrayList23.iterator();
                                    int i40 = 0;
                                    widgetGroup2 = null;
                                    while (it15.hasNext()) {
                                        WidgetGroup widgetGroup8 = (WidgetGroup) it15.next();
                                        if (widgetGroup8.orientation != 0 && (measureWrap = widgetGroup8.measureWrap(linearSystem, 1)) > i40) {
                                            widgetGroup2 = widgetGroup8;
                                            i40 = measureWrap;
                                        }
                                    }
                                    if (widgetGroup2 != null) {
                                        setVerticalDimensionBehaviour(1);
                                        setHeight(i40);
                                        if (widgetGroup == null || widgetGroup2 != null) {
                                            if (i8 == 2) {
                                                if (max5 < getWidth() && max5 > 0) {
                                                    setWidth(max5);
                                                    this.mWidthMeasuredTooSmall = true;
                                                } else {
                                                    max5 = getWidth();
                                                }
                                            }
                                            if (i7 == 2) {
                                                if (max6 < getHeight() && max6 > 0) {
                                                    setHeight(max6);
                                                    this.mHeightMeasuredTooSmall = true;
                                                } else {
                                                    max6 = getHeight();
                                                }
                                            }
                                            i = max5;
                                            z = true;
                                        }
                                    }
                                }
                                widgetGroup2 = null;
                                if (widgetGroup == null) {
                                }
                                if (i8 == 2) {
                                }
                                if (i7 == 2) {
                                }
                                i = max5;
                                z = true;
                            }
                        }
                        widgetGroup = null;
                        if (objArr[1] == 2) {
                        }
                        widgetGroup2 = null;
                        if (widgetGroup == null) {
                        }
                        if (i8 == 2) {
                        }
                        if (i7 == 2) {
                        }
                        i = max5;
                        z = true;
                    }
                }
            }
            if (optimizeFor(64) && !optimizeFor(128)) {
                z2 = false;
            } else {
                z2 = true;
            }
            linearSystem.getClass();
            linearSystem.newgraphOptimizer = false;
            if (this.mOptimizationLevel == 0 && z2) {
                c = 1;
                linearSystem.newgraphOptimizer = true;
            } else {
                c = 1;
            }
            ArrayList arrayList24 = this.mChildren;
            if (objArr[0] == 2 && objArr[c] != 2) {
                z3 = false;
            } else {
                z3 = true;
            }
            this.mHorizontalChainsSize = 0;
            this.mVerticalChainsSize = 0;
            for (i2 = 0; i2 < size; i2++) {
                ConstraintWidget constraintWidget12 = (ConstraintWidget) this.mChildren.get(i2);
                if (constraintWidget12 instanceof ConstraintWidgetContainer) {
                    ((ConstraintWidgetContainer) constraintWidget12).layout();
                }
            }
            boolean optimizeFor = optimizeFor(64);
            z4 = z;
            int i41 = 0;
            z5 = true;
            while (z5) {
                int i42 = i41 + 1;
                try {
                    linearSystem.reset();
                    this.mHorizontalChainsSize = 0;
                    this.mVerticalChainsSize = 0;
                    createObjectVariables(linearSystem);
                    for (int i43 = 0; i43 < size; i43++) {
                        ((ConstraintWidget) this.mChildren.get(i43)).createObjectVariables(linearSystem);
                    }
                    addChildrenToSolver(linearSystem);
                    try {
                        WeakReference weakReference = this.verticalWrapMin;
                        if (weakReference != null && weakReference.get() != null) {
                            z6 = z3;
                            try {
                                linearSystem.addGreaterThan(linearSystem.createObjectVariable((ConstraintAnchor) this.verticalWrapMin.get()), linearSystem.createObjectVariable(constraintAnchor3), 0, 5);
                                this.verticalWrapMin = null;
                            } catch (Exception e) {
                                e = e;
                                z5 = true;
                                e.printStackTrace();
                                constraintAnchor2 = constraintAnchor3;
                                System.out.println("EXCEPTION : " + e);
                                boolean[] zArr2 = Chain.flags;
                                if (z5) {
                                }
                                if (z6) {
                                }
                                max = Math.max(this.mMinWidth, getWidth());
                                if (max > getWidth()) {
                                }
                                max2 = Math.max(this.mMinHeight, getHeight());
                                if (max2 > getHeight()) {
                                }
                                if (!z9) {
                                }
                                z4 = z9;
                                i3 = 8;
                                if (i42 <= i3) {
                                }
                                i41 = i42;
                                z3 = z6;
                                constraintAnchor3 = constraintAnchor2;
                            }
                        } else {
                            z6 = z3;
                        }
                        WeakReference weakReference2 = this.verticalWrapMax;
                        if (weakReference2 != null && weakReference2.get() != null) {
                            linearSystem.addGreaterThan(linearSystem.createObjectVariable(this.mBottom), linearSystem.createObjectVariable((ConstraintAnchor) this.verticalWrapMax.get()), 0, 5);
                            this.verticalWrapMax = null;
                        }
                        WeakReference weakReference3 = this.horizontalWrapMin;
                        if (weakReference3 != null && weakReference3.get() != null) {
                            ConstraintAnchor constraintAnchor5 = constraintAnchor;
                            try {
                                constraintAnchor = constraintAnchor5;
                                linearSystem.addGreaterThan(linearSystem.createObjectVariable((ConstraintAnchor) this.horizontalWrapMin.get()), linearSystem.createObjectVariable(constraintAnchor5), 0, 5);
                                this.horizontalWrapMin = null;
                            } catch (Exception e2) {
                                e = e2;
                                constraintAnchor = constraintAnchor5;
                                z5 = true;
                                e.printStackTrace();
                                constraintAnchor2 = constraintAnchor3;
                                System.out.println("EXCEPTION : " + e);
                                boolean[] zArr22 = Chain.flags;
                                if (z5) {
                                }
                                if (z6) {
                                    int i44 = 0;
                                    int i45 = 0;
                                    while (i4 < size) {
                                    }
                                    max3 = Math.max(this.mMinWidth, i44);
                                    max4 = Math.max(this.mMinHeight, i45);
                                    if (i8 == 2) {
                                        setWidth(max3);
                                        objArr[0] = 2;
                                        z4 = true;
                                        z7 = true;
                                    }
                                    if (i7 == 2) {
                                        setHeight(max4);
                                        objArr[1] = 2;
                                        z4 = true;
                                        z7 = true;
                                    }
                                }
                                max = Math.max(this.mMinWidth, getWidth());
                                if (max > getWidth()) {
                                }
                                max2 = Math.max(this.mMinHeight, getHeight());
                                if (max2 > getHeight()) {
                                }
                                if (!z9) {
                                }
                                z4 = z9;
                                i3 = 8;
                                if (i42 <= i3) {
                                }
                                i41 = i42;
                                z3 = z6;
                                constraintAnchor3 = constraintAnchor2;
                            }
                        }
                        WeakReference weakReference4 = this.horizontalWrapMax;
                        if (weakReference4 != null && weakReference4.get() != null) {
                            try {
                            } catch (Exception e3) {
                                e = e3;
                            }
                            try {
                                linearSystem.addGreaterThan(linearSystem.createObjectVariable(this.mRight), linearSystem.createObjectVariable((ConstraintAnchor) this.horizontalWrapMax.get()), 0, 5);
                            } catch (Exception e4) {
                                e = e4;
                                z5 = true;
                                e.printStackTrace();
                                constraintAnchor2 = constraintAnchor3;
                                System.out.println("EXCEPTION : " + e);
                                boolean[] zArr222 = Chain.flags;
                                if (z5) {
                                }
                                if (z6) {
                                }
                                max = Math.max(this.mMinWidth, getWidth());
                                if (max > getWidth()) {
                                }
                                max2 = Math.max(this.mMinHeight, getHeight());
                                if (max2 > getHeight()) {
                                }
                                if (!z9) {
                                }
                                z4 = z9;
                                i3 = 8;
                                if (i42 <= i3) {
                                }
                                i41 = i42;
                                z3 = z6;
                                constraintAnchor3 = constraintAnchor2;
                            }
                            try {
                                this.horizontalWrapMax = null;
                            } catch (Exception e5) {
                                e = e5;
                                z5 = true;
                                e.printStackTrace();
                                constraintAnchor2 = constraintAnchor3;
                                System.out.println("EXCEPTION : " + e);
                                boolean[] zArr2222 = Chain.flags;
                                if (z5) {
                                }
                                if (z6) {
                                }
                                max = Math.max(this.mMinWidth, getWidth());
                                if (max > getWidth()) {
                                }
                                max2 = Math.max(this.mMinHeight, getHeight());
                                if (max2 > getHeight()) {
                                }
                                if (!z9) {
                                }
                                z4 = z9;
                                i3 = 8;
                                if (i42 <= i3) {
                                }
                                i41 = i42;
                                z3 = z6;
                                constraintAnchor3 = constraintAnchor2;
                            }
                        }
                        linearSystem.minimize();
                        constraintAnchor2 = constraintAnchor3;
                        z5 = true;
                    } catch (Exception e6) {
                        e = e6;
                        z6 = z3;
                    }
                } catch (Exception e7) {
                    e = e7;
                    z6 = z3;
                }
                boolean[] zArr22222 = Chain.flags;
                if (z5) {
                    zArr22222[2] = false;
                    boolean optimizeFor2 = optimizeFor(64);
                    updateFromSolver(linearSystem, optimizeFor2);
                    int size6 = this.mChildren.size();
                    int i46 = 0;
                    z7 = false;
                    while (i46 < size6) {
                        ConstraintWidget constraintWidget13 = (ConstraintWidget) this.mChildren.get(i46);
                        constraintWidget13.updateFromSolver(linearSystem, optimizeFor2);
                        boolean[] zArr3 = zArr22222;
                        boolean z20 = optimizeFor2;
                        if (constraintWidget13.mWidthOverride != -1 || constraintWidget13.mHeightOverride != -1) {
                            z7 = true;
                        }
                        i46++;
                        zArr22222 = zArr3;
                        optimizeFor2 = z20;
                    }
                    zArr = zArr22222;
                } else {
                    zArr = zArr22222;
                    updateFromSolver(linearSystem, optimizeFor);
                    for (int i47 = 0; i47 < size; i47++) {
                        ((ConstraintWidget) this.mChildren.get(i47)).updateFromSolver(linearSystem, optimizeFor);
                    }
                    z7 = false;
                }
                if (z6 && i42 < 8 && zArr[2]) {
                    int i442 = 0;
                    int i452 = 0;
                    for (i4 = 0; i4 < size; i4++) {
                        ConstraintWidget constraintWidget14 = (ConstraintWidget) this.mChildren.get(i4);
                        i442 = Math.max(i442, constraintWidget14.getWidth() + constraintWidget14.mX);
                        i452 = Math.max(i452, constraintWidget14.getHeight() + constraintWidget14.mY);
                    }
                    max3 = Math.max(this.mMinWidth, i442);
                    max4 = Math.max(this.mMinHeight, i452);
                    if (i8 == 2 && getWidth() < max3) {
                        setWidth(max3);
                        objArr[0] = 2;
                        z4 = true;
                        z7 = true;
                    }
                    if (i7 == 2 && getHeight() < max4) {
                        setHeight(max4);
                        objArr[1] = 2;
                        z4 = true;
                        z7 = true;
                    }
                }
                max = Math.max(this.mMinWidth, getWidth());
                if (max > getWidth()) {
                    setWidth(max);
                    r5 = 1;
                    objArr[0] = 1;
                    z7 = true;
                    z8 = true;
                } else {
                    r5 = 1;
                    z8 = z4;
                }
                max2 = Math.max(this.mMinHeight, getHeight());
                if (max2 > getHeight()) {
                    setHeight(max2);
                    objArr[r5] = r5;
                    z9 = r5;
                    z7 = z9;
                } else {
                    z9 = z8;
                }
                if (!z9) {
                    if (objArr[0] == 2 && i > 0 && getWidth() > i) {
                        this.mWidthMeasuredTooSmall = r5;
                        objArr[0] = r5;
                        setWidth(i);
                        z9 = r5;
                        z7 = z9;
                    }
                    if (objArr[r5] == 2 && max6 > 0 && getHeight() > max6) {
                        this.mHeightMeasuredTooSmall = r5;
                        objArr[r5] = r5;
                        setHeight(max6);
                        i3 = 8;
                        z4 = true;
                        z7 = true;
                        if (i42 <= i3) {
                            z5 = false;
                        } else {
                            z5 = z7;
                        }
                        i41 = i42;
                        z3 = z6;
                        constraintAnchor3 = constraintAnchor2;
                    }
                }
                z4 = z9;
                i3 = 8;
                if (i42 <= i3) {
                }
                i41 = i42;
                z3 = z6;
                constraintAnchor3 = constraintAnchor2;
            }
            this.mChildren = arrayList24;
            if (z4) {
                objArr[0] = i8;
                objArr[1] = i7;
            }
            resetSolverVariables(linearSystem.mCache);
        }
        i = max5;
        z = false;
        if (optimizeFor(64)) {
        }
        z2 = true;
        linearSystem.getClass();
        linearSystem.newgraphOptimizer = false;
        if (this.mOptimizationLevel == 0) {
        }
        c = 1;
        ArrayList arrayList242 = this.mChildren;
        if (objArr[0] == 2) {
        }
        z3 = true;
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
        while (i2 < size) {
        }
        boolean optimizeFor3 = optimizeFor(64);
        z4 = z;
        int i412 = 0;
        z5 = true;
        while (z5) {
        }
        this.mChildren = arrayList242;
        if (z4) {
        }
        resetSolverVariables(linearSystem.mCache);
    }

    public final boolean optimizeFor(int i) {
        if ((this.mOptimizationLevel & i) == i) {
            return true;
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public final void reset() {
        this.mSystem.reset();
        this.mPaddingLeft = 0;
        this.mPaddingTop = 0;
        this.mChildren.clear();
        super.reset();
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public final void resetSolverVariables(MenuHostHelper menuHostHelper) {
        super.resetSolverVariables(menuHostHelper);
        int size = this.mChildren.size();
        for (int i = 0; i < size; i++) {
            ((ConstraintWidget) this.mChildren.get(i)).resetSolverVariables(menuHostHelper);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public final void updateFromRuns(boolean z, boolean z2) {
        super.updateFromRuns(z, z2);
        int size = this.mChildren.size();
        for (int i = 0; i < size; i++) {
            ((ConstraintWidget) this.mChildren.get(i)).updateFromRuns(z, z2);
        }
    }
}
