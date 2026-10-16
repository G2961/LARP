package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.SolverVariable$Type$EnumUnboxingSharedUtility;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.HelperWidget;
import java.util.ArrayList;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class HorizontalWidgetRun extends WidgetRun {
    public static final int[] tempDimensions = new int[2];

    public static void computeInsetRatio(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 != 0) {
                if (i5 == 1) {
                    iArr[0] = i6;
                    iArr[1] = (int) ((i6 * f) + 0.5f);
                    return;
                }
                return;
            }
            iArr[0] = (int) ((i7 * f) + 0.5f);
            iArr[1] = i7;
            return;
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void apply() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        int i;
        ConstraintWidget constraintWidget3;
        ConstraintWidget constraintWidget4;
        int i2;
        ConstraintWidget constraintWidget5 = this.widget;
        boolean z = constraintWidget5.measured;
        DimensionDependency dimensionDependency = this.dimension;
        if (z) {
            dimensionDependency.resolve(constraintWidget5.getWidth());
        }
        boolean z2 = dimensionDependency.resolved;
        ArrayList arrayList = dimensionDependency.dependencies;
        ArrayList arrayList2 = dimensionDependency.targets;
        DependencyNode dependencyNode = this.end;
        DependencyNode dependencyNode2 = this.start;
        if (!z2) {
            ConstraintWidget constraintWidget6 = this.widget;
            int i3 = constraintWidget6.mListDimensionBehaviors[0];
            this.dimensionBehavior = i3;
            if (i3 != 3) {
                if (i3 == 4 && (constraintWidget4 = constraintWidget6.mParent) != null && ((i2 = constraintWidget4.mListDimensionBehaviors[0]) == 1 || i2 == 4)) {
                    int width = (constraintWidget4.getWidth() - this.widget.mLeft.getMargin()) - this.widget.mRight.getMargin();
                    WidgetRun.addTarget(dependencyNode2, constraintWidget4.horizontalRun.start, this.widget.mLeft.getMargin());
                    WidgetRun.addTarget(dependencyNode, constraintWidget4.horizontalRun.end, -this.widget.mRight.getMargin());
                    dimensionDependency.resolve(width);
                    return;
                }
                if (i3 == 1) {
                    dimensionDependency.resolve(constraintWidget6.getWidth());
                }
            }
        } else if (this.dimensionBehavior == 4 && (constraintWidget2 = (constraintWidget = this.widget).mParent) != null && ((i = constraintWidget2.mListDimensionBehaviors[0]) == 1 || i == 4)) {
            WidgetRun.addTarget(dependencyNode2, constraintWidget2.horizontalRun.start, constraintWidget.mLeft.getMargin());
            WidgetRun.addTarget(dependencyNode, constraintWidget2.horizontalRun.end, -this.widget.mRight.getMargin());
            return;
        }
        if (dimensionDependency.resolved) {
            ConstraintWidget constraintWidget7 = this.widget;
            if (constraintWidget7.measured) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget7.mListAnchors;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[0];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
                if (constraintAnchor2 != null && constraintAnchorArr[1].mTarget != null) {
                    if (constraintWidget7.isInHorizontalChain()) {
                        dependencyNode2.margin = this.widget.mListAnchors[0].getMargin();
                        dependencyNode.margin = -this.widget.mListAnchors[1].getMargin();
                        return;
                    }
                    DependencyNode target = WidgetRun.getTarget(this.widget.mListAnchors[0]);
                    if (target != null) {
                        WidgetRun.addTarget(dependencyNode2, target, this.widget.mListAnchors[0].getMargin());
                    }
                    DependencyNode target2 = WidgetRun.getTarget(this.widget.mListAnchors[1]);
                    if (target2 != null) {
                        WidgetRun.addTarget(dependencyNode, target2, -this.widget.mListAnchors[1].getMargin());
                    }
                    dependencyNode2.delegateToWidgetRun = true;
                    dependencyNode.delegateToWidgetRun = true;
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode target3 = WidgetRun.getTarget(constraintAnchor);
                    if (target3 != null) {
                        WidgetRun.addTarget(dependencyNode2, target3, this.widget.mListAnchors[0].getMargin());
                        WidgetRun.addTarget(dependencyNode, dependencyNode2, dimensionDependency.value);
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[1];
                if (constraintAnchor3.mTarget != null) {
                    DependencyNode target4 = WidgetRun.getTarget(constraintAnchor3);
                    if (target4 != null) {
                        WidgetRun.addTarget(dependencyNode, target4, -this.widget.mListAnchors[1].getMargin());
                        WidgetRun.addTarget(dependencyNode2, dependencyNode, -dimensionDependency.value);
                        return;
                    }
                    return;
                }
                if (!(constraintWidget7 instanceof HelperWidget) && constraintWidget7.mParent != null && constraintWidget7.getAnchor(7).mTarget == null) {
                    ConstraintWidget constraintWidget8 = this.widget;
                    WidgetRun.addTarget(dependencyNode2, constraintWidget8.mParent.horizontalRun.start, constraintWidget8.getX());
                    WidgetRun.addTarget(dependencyNode, dependencyNode2, dimensionDependency.value);
                    return;
                }
                return;
            }
        }
        if (this.dimensionBehavior == 3) {
            ConstraintWidget constraintWidget9 = this.widget;
            int i4 = constraintWidget9.mMatchConstraintDefaultWidth;
            if (i4 != 2) {
                if (i4 == 3) {
                    if (constraintWidget9.mMatchConstraintDefaultHeight == 3) {
                        dependencyNode2.updateDelegate = this;
                        dependencyNode.updateDelegate = this;
                        VerticalWidgetRun verticalWidgetRun = constraintWidget9.verticalRun;
                        verticalWidgetRun.start.updateDelegate = this;
                        verticalWidgetRun.end.updateDelegate = this;
                        dimensionDependency.updateDelegate = this;
                        if (constraintWidget9.isInVerticalChain()) {
                            arrayList2.add(this.widget.verticalRun.dimension);
                            this.widget.verticalRun.dimension.dependencies.add(dimensionDependency);
                            VerticalWidgetRun verticalWidgetRun2 = this.widget.verticalRun;
                            verticalWidgetRun2.dimension.updateDelegate = this;
                            arrayList2.add(verticalWidgetRun2.start);
                            arrayList2.add(this.widget.verticalRun.end);
                            this.widget.verticalRun.start.dependencies.add(dimensionDependency);
                            this.widget.verticalRun.end.dependencies.add(dimensionDependency);
                        } else if (this.widget.isInHorizontalChain()) {
                            this.widget.verticalRun.dimension.targets.add(dimensionDependency);
                            arrayList.add(this.widget.verticalRun.dimension);
                        } else {
                            this.widget.verticalRun.dimension.targets.add(dimensionDependency);
                        }
                    } else {
                        DimensionDependency dimensionDependency2 = constraintWidget9.verticalRun.dimension;
                        arrayList2.add(dimensionDependency2);
                        dimensionDependency2.dependencies.add(dimensionDependency);
                        this.widget.verticalRun.start.dependencies.add(dimensionDependency);
                        this.widget.verticalRun.end.dependencies.add(dimensionDependency);
                        dimensionDependency.delegateToWidgetRun = true;
                        arrayList.add(dependencyNode2);
                        arrayList.add(dependencyNode);
                        dependencyNode2.targets.add(dimensionDependency);
                        dependencyNode.targets.add(dimensionDependency);
                    }
                }
            } else {
                ConstraintWidget constraintWidget10 = constraintWidget9.mParent;
                if (constraintWidget10 != null) {
                    DimensionDependency dimensionDependency3 = constraintWidget10.verticalRun.dimension;
                    arrayList2.add(dimensionDependency3);
                    dimensionDependency3.dependencies.add(dimensionDependency);
                    dimensionDependency.delegateToWidgetRun = true;
                    arrayList.add(dependencyNode2);
                    arrayList.add(dependencyNode);
                }
            }
        }
        ConstraintWidget constraintWidget11 = this.widget;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget11.mListAnchors;
        ConstraintAnchor constraintAnchor4 = constraintAnchorArr2[0];
        ConstraintAnchor constraintAnchor5 = constraintAnchor4.mTarget;
        if (constraintAnchor5 != null && constraintAnchorArr2[1].mTarget != null) {
            if (constraintWidget11.isInHorizontalChain()) {
                dependencyNode2.margin = this.widget.mListAnchors[0].getMargin();
                dependencyNode.margin = -this.widget.mListAnchors[1].getMargin();
                return;
            }
            DependencyNode target5 = WidgetRun.getTarget(this.widget.mListAnchors[0]);
            DependencyNode target6 = WidgetRun.getTarget(this.widget.mListAnchors[1]);
            if (target5 != null) {
                target5.addDependency(this);
            }
            if (target6 != null) {
                target6.addDependency(this);
            }
            this.mRunType = 4;
            return;
        }
        if (constraintAnchor5 != null) {
            DependencyNode target7 = WidgetRun.getTarget(constraintAnchor4);
            if (target7 != null) {
                WidgetRun.addTarget(dependencyNode2, target7, this.widget.mListAnchors[0].getMargin());
                addTarget(dependencyNode, dependencyNode2, 1, dimensionDependency);
                return;
            }
            return;
        }
        ConstraintAnchor constraintAnchor6 = constraintAnchorArr2[1];
        if (constraintAnchor6.mTarget != null) {
            DependencyNode target8 = WidgetRun.getTarget(constraintAnchor6);
            if (target8 != null) {
                WidgetRun.addTarget(dependencyNode, target8, -this.widget.mListAnchors[1].getMargin());
                addTarget(dependencyNode2, dependencyNode, -1, dimensionDependency);
                return;
            }
            return;
        }
        if (!(constraintWidget11 instanceof HelperWidget) && (constraintWidget3 = constraintWidget11.mParent) != null) {
            WidgetRun.addTarget(dependencyNode2, constraintWidget3.horizontalRun.start, constraintWidget11.getX());
            addTarget(dependencyNode, dependencyNode2, 1, dimensionDependency);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void applyToWidget() {
        DependencyNode dependencyNode = this.start;
        if (dependencyNode.resolved) {
            this.widget.mX = dependencyNode.value;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void clear() {
        this.runGroup = null;
        this.start.clear();
        this.end.clear();
        this.dimension.clear();
        this.resolved = false;
    }

    public final void reset() {
        this.resolved = false;
        DependencyNode dependencyNode = this.start;
        dependencyNode.clear();
        dependencyNode.resolved = false;
        DependencyNode dependencyNode2 = this.end;
        dependencyNode2.clear();
        dependencyNode2.resolved = false;
        this.dimension.resolved = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final boolean supportsWrapComputation() {
        if (this.dimensionBehavior == 3 && this.widget.mMatchConstraintDefaultWidth != 0) {
            return false;
        }
        return true;
    }

    public final String toString() {
        return "HorizontalRun " + this.widget.mDebugName;
    }

    /* JADX WARN: Code restructure failed: missing block: B:154:0x0243, code lost:
    
        if (r5 != 1) goto L125;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02aa  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.Dependency
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void update(Dependency dependency) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        float f2;
        float f3;
        float f4;
        int i;
        if (SolverVariable$Type$EnumUnboxingSharedUtility.ordinal(this.mRunType) != 3) {
            DimensionDependency dimensionDependency = this.dimension;
            boolean z6 = dimensionDependency.resolved;
            DependencyNode dependencyNode = this.start;
            DependencyNode dependencyNode2 = this.end;
            if (!z6 && this.dimensionBehavior == 3) {
                ConstraintWidget constraintWidget = this.widget;
                int i2 = constraintWidget.mMatchConstraintDefaultWidth;
                if (i2 != 2) {
                    if (i2 == 3) {
                        int i3 = constraintWidget.mMatchConstraintDefaultHeight;
                        if (i3 != 0 && i3 != 3) {
                            int i4 = constraintWidget.mDimensionRatioSide;
                            if (i4 != -1) {
                                if (i4 != 0) {
                                    if (i4 != 1) {
                                        i = 0;
                                        dimensionDependency.resolve(i);
                                    } else {
                                        f2 = constraintWidget.verticalRun.dimension.value;
                                        f3 = constraintWidget.mDimensionRatio;
                                    }
                                } else {
                                    f4 = constraintWidget.verticalRun.dimension.value / constraintWidget.mDimensionRatio;
                                    i = (int) (f4 + 0.5f);
                                    dimensionDependency.resolve(i);
                                }
                            } else {
                                f2 = constraintWidget.verticalRun.dimension.value;
                                f3 = constraintWidget.mDimensionRatio;
                            }
                            f4 = f2 * f3;
                            i = (int) (f4 + 0.5f);
                            dimensionDependency.resolve(i);
                        } else {
                            VerticalWidgetRun verticalWidgetRun = constraintWidget.verticalRun;
                            DependencyNode dependencyNode3 = verticalWidgetRun.start;
                            DependencyNode dependencyNode4 = verticalWidgetRun.end;
                            if (constraintWidget.mLeft.mTarget != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (constraintWidget.mTop.mTarget != null) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (constraintWidget.mRight.mTarget != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (constraintWidget.mBottom.mTarget != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            f = 0.5f;
                            int i5 = constraintWidget.mDimensionRatioSide;
                            if (z2 && z3 && z4 && z5) {
                                float f5 = constraintWidget.mDimensionRatio;
                                boolean z7 = dependencyNode3.resolved;
                                ArrayList arrayList = dependencyNode3.targets;
                                int[] iArr = tempDimensions;
                                if (z7 && dependencyNode4.resolved) {
                                    if (dependencyNode.readyToSolve && dependencyNode2.readyToSolve) {
                                        computeInsetRatio(iArr, ((DependencyNode) dependencyNode.targets.get(0)).value + dependencyNode.margin, ((DependencyNode) dependencyNode2.targets.get(0)).value - dependencyNode2.margin, dependencyNode3.value + dependencyNode3.margin, dependencyNode4.value - dependencyNode4.margin, f5, i5);
                                        dimensionDependency.resolve(iArr[0]);
                                        this.widget.verticalRun.dimension.resolve(iArr[1]);
                                        return;
                                    }
                                    return;
                                }
                                if (dependencyNode.resolved && dependencyNode2.resolved) {
                                    if (dependencyNode3.readyToSolve && dependencyNode4.readyToSolve) {
                                        computeInsetRatio(iArr, dependencyNode.value + dependencyNode.margin, dependencyNode2.value - dependencyNode2.margin, ((DependencyNode) arrayList.get(0)).value + dependencyNode3.margin, ((DependencyNode) dependencyNode4.targets.get(0)).value - dependencyNode4.margin, f5, i5);
                                        dimensionDependency.resolve(iArr[0]);
                                        this.widget.verticalRun.dimension.resolve(iArr[1]);
                                    } else {
                                        return;
                                    }
                                }
                                if (dependencyNode.readyToSolve && dependencyNode2.readyToSolve && dependencyNode3.readyToSolve && dependencyNode4.readyToSolve) {
                                    computeInsetRatio(iArr, ((DependencyNode) dependencyNode.targets.get(0)).value + dependencyNode.margin, ((DependencyNode) dependencyNode2.targets.get(0)).value - dependencyNode2.margin, ((DependencyNode) arrayList.get(0)).value + dependencyNode3.margin, ((DependencyNode) dependencyNode4.targets.get(0)).value - dependencyNode4.margin, f5, i5);
                                    dimensionDependency.resolve(iArr[0]);
                                    this.widget.verticalRun.dimension.resolve(iArr[1]);
                                } else {
                                    return;
                                }
                            } else if (z2 && z4) {
                                if (dependencyNode.readyToSolve && dependencyNode2.readyToSolve) {
                                    float f6 = constraintWidget.mDimensionRatio;
                                    int i6 = ((DependencyNode) dependencyNode.targets.get(0)).value + dependencyNode.margin;
                                    int i7 = ((DependencyNode) dependencyNode2.targets.get(0)).value - dependencyNode2.margin;
                                    if (i5 != -1 && i5 != 0) {
                                        if (i5 == 1) {
                                            int limitedDimension = getLimitedDimension(i7 - i6, 0);
                                            int i8 = (int) ((limitedDimension / f6) + 0.5f);
                                            int limitedDimension2 = getLimitedDimension(i8, 1);
                                            if (i8 != limitedDimension2) {
                                                limitedDimension = (int) ((limitedDimension2 * f6) + 0.5f);
                                            }
                                            dimensionDependency.resolve(limitedDimension);
                                            this.widget.verticalRun.dimension.resolve(limitedDimension2);
                                        }
                                    } else {
                                        int limitedDimension3 = getLimitedDimension(i7 - i6, 0);
                                        int i9 = (int) ((limitedDimension3 * f6) + 0.5f);
                                        int limitedDimension4 = getLimitedDimension(i9, 1);
                                        if (i9 != limitedDimension4) {
                                            limitedDimension3 = (int) ((limitedDimension4 / f6) + 0.5f);
                                        }
                                        dimensionDependency.resolve(limitedDimension3);
                                        this.widget.verticalRun.dimension.resolve(limitedDimension4);
                                    }
                                } else {
                                    return;
                                }
                            } else if (z3 && z5) {
                                if (dependencyNode3.readyToSolve && dependencyNode4.readyToSolve) {
                                    float f7 = constraintWidget.mDimensionRatio;
                                    int i10 = ((DependencyNode) dependencyNode3.targets.get(0)).value + dependencyNode3.margin;
                                    int i11 = ((DependencyNode) dependencyNode4.targets.get(0)).value - dependencyNode4.margin;
                                    if (i5 != -1) {
                                        if (i5 == 0) {
                                            int limitedDimension5 = getLimitedDimension(i11 - i10, 1);
                                            int i12 = (int) ((limitedDimension5 * f7) + 0.5f);
                                            int limitedDimension6 = getLimitedDimension(i12, 0);
                                            if (i12 != limitedDimension6) {
                                                limitedDimension5 = (int) ((limitedDimension6 / f7) + 0.5f);
                                            }
                                            dimensionDependency.resolve(limitedDimension6);
                                            this.widget.verticalRun.dimension.resolve(limitedDimension5);
                                        }
                                    }
                                    int limitedDimension7 = getLimitedDimension(i11 - i10, 1);
                                    int i13 = (int) ((limitedDimension7 / f7) + 0.5f);
                                    int limitedDimension8 = getLimitedDimension(i13, 0);
                                    if (i13 != limitedDimension8) {
                                        limitedDimension7 = (int) ((limitedDimension8 * f7) + 0.5f);
                                    }
                                    dimensionDependency.resolve(limitedDimension8);
                                    this.widget.verticalRun.dimension.resolve(limitedDimension7);
                                } else {
                                    return;
                                }
                            }
                        }
                    }
                } else {
                    f = 0.5f;
                    ConstraintWidget constraintWidget2 = constraintWidget.mParent;
                    if (constraintWidget2 != null) {
                        if (constraintWidget2.horizontalRun.dimension.resolved) {
                            dimensionDependency.resolve((int) ((r5.value * constraintWidget.mMatchConstraintPercentWidth) + 0.5f));
                        }
                    }
                }
                z = dependencyNode.readyToSolve;
                ArrayList arrayList2 = dependencyNode.targets;
                if (!z) {
                    boolean z8 = dependencyNode2.readyToSolve;
                    ArrayList arrayList3 = dependencyNode2.targets;
                    if (z8) {
                        if (!dependencyNode.resolved || !dependencyNode2.resolved || !dimensionDependency.resolved) {
                            if (!dimensionDependency.resolved && this.dimensionBehavior == 3) {
                                ConstraintWidget constraintWidget3 = this.widget;
                                if (constraintWidget3.mMatchConstraintDefaultWidth == 0 && !constraintWidget3.isInHorizontalChain()) {
                                    DependencyNode dependencyNode5 = (DependencyNode) arrayList2.get(0);
                                    DependencyNode dependencyNode6 = (DependencyNode) arrayList3.get(0);
                                    int i14 = dependencyNode5.value + dependencyNode.margin;
                                    int i15 = dependencyNode6.value + dependencyNode2.margin;
                                    dependencyNode.resolve(i14);
                                    dependencyNode2.resolve(i15);
                                    dimensionDependency.resolve(i15 - i14);
                                    return;
                                }
                            }
                            if (!dimensionDependency.resolved && this.dimensionBehavior == 3 && this.matchConstraintsType == 1 && arrayList2.size() > 0 && arrayList3.size() > 0) {
                                DependencyNode dependencyNode7 = (DependencyNode) arrayList2.get(0);
                                int min = Math.min((((DependencyNode) arrayList3.get(0)).value + dependencyNode2.margin) - (dependencyNode7.value + dependencyNode.margin), dimensionDependency.wrapValue);
                                ConstraintWidget constraintWidget4 = this.widget;
                                int i16 = constraintWidget4.mMatchConstraintMaxWidth;
                                int max = Math.max(constraintWidget4.mMatchConstraintMinWidth, min);
                                if (i16 > 0) {
                                    max = Math.min(i16, max);
                                }
                                dimensionDependency.resolve(max);
                            }
                            if (dimensionDependency.resolved) {
                                DependencyNode dependencyNode8 = (DependencyNode) arrayList2.get(0);
                                DependencyNode dependencyNode9 = (DependencyNode) arrayList3.get(0);
                                int i17 = dependencyNode8.value;
                                int i18 = dependencyNode.margin + i17;
                                int i19 = dependencyNode9.value;
                                int i20 = dependencyNode2.margin + i19;
                                float f8 = this.widget.mHorizontalBiasPercent;
                                if (dependencyNode8 == dependencyNode9) {
                                    f8 = f;
                                } else {
                                    i17 = i18;
                                    i19 = i20;
                                }
                                dependencyNode.resolve((int) ((((i19 - i17) - dimensionDependency.value) * f8) + i17 + f));
                                dependencyNode2.resolve(dependencyNode.value + dimensionDependency.value);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            f = 0.5f;
            z = dependencyNode.readyToSolve;
            ArrayList arrayList22 = dependencyNode.targets;
            if (!z) {
            }
        } else {
            ConstraintWidget constraintWidget5 = this.widget;
            updateRunCenter(constraintWidget5.mLeft, constraintWidget5.mRight, 0);
        }
    }
}
