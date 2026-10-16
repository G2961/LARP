package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.SolverVariable$Type$EnumUnboxingSharedUtility;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class WidgetRun implements Dependency {
    public int dimensionBehavior;
    public int matchConstraintsType;
    public RunGroup runGroup;
    public ConstraintWidget widget;
    public final DimensionDependency dimension = new DimensionDependency(this);
    public int orientation = 0;
    public boolean resolved = false;
    public final DependencyNode start = new DependencyNode(this);
    public final DependencyNode end = new DependencyNode(this);
    public int mRunType = 1;

    public WidgetRun(ConstraintWidget constraintWidget) {
        this.widget = constraintWidget;
    }

    public static void addTarget(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i) {
        dependencyNode.targets.add(dependencyNode2);
        dependencyNode.margin = i;
        dependencyNode2.dependencies.add(dependencyNode);
    }

    public static DependencyNode getTarget(ConstraintAnchor constraintAnchor) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.mOwner;
        int ordinal = SolverVariable$Type$EnumUnboxingSharedUtility.ordinal(constraintAnchor2.mType);
        if (ordinal == 1) {
            return constraintWidget.horizontalRun.start;
        }
        if (ordinal == 2) {
            return constraintWidget.verticalRun.start;
        }
        if (ordinal == 3) {
            return constraintWidget.horizontalRun.end;
        }
        if (ordinal == 4) {
            return constraintWidget.verticalRun.end;
        }
        if (ordinal != 5) {
            return null;
        }
        return constraintWidget.verticalRun.baseline;
    }

    public abstract void apply();

    public abstract void applyToWidget();

    public abstract void clear();

    public final int getLimitedDimension(int i, int i2) {
        if (i2 == 0) {
            ConstraintWidget constraintWidget = this.widget;
            int i3 = constraintWidget.mMatchConstraintMaxWidth;
            int max = Math.max(constraintWidget.mMatchConstraintMinWidth, i);
            if (i3 > 0) {
                max = Math.min(i3, i);
            }
            if (max != i) {
                return max;
            }
        } else {
            ConstraintWidget constraintWidget2 = this.widget;
            int i4 = constraintWidget2.mMatchConstraintMaxHeight;
            int max2 = Math.max(constraintWidget2.mMatchConstraintMinHeight, i);
            if (i4 > 0) {
                max2 = Math.min(i4, i);
            }
            if (max2 != i) {
                return max2;
            }
        }
        return i;
    }

    public long getWrapDimension() {
        if (this.dimension.resolved) {
            return r0.value;
        }
        return 0L;
    }

    public abstract boolean supportsWrapComputation();

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r9.matchConstraintsType == 3) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateRunCenter(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i) {
        float f;
        WidgetRun widgetRun;
        float f2;
        int i2;
        DependencyNode target = getTarget(constraintAnchor);
        DependencyNode target2 = getTarget(constraintAnchor2);
        if (target.resolved && target2.resolved) {
            int margin = constraintAnchor.getMargin() + target.value;
            int margin2 = target2.value - constraintAnchor2.getMargin();
            int i3 = margin2 - margin;
            DimensionDependency dimensionDependency = this.dimension;
            if (!dimensionDependency.resolved && this.dimensionBehavior == 3) {
                int i4 = this.matchConstraintsType;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 == 3) {
                                ConstraintWidget constraintWidget = this.widget;
                                WidgetRun widgetRun2 = constraintWidget.horizontalRun;
                                if (widgetRun2.dimensionBehavior == 3 && widgetRun2.matchConstraintsType == 3) {
                                    VerticalWidgetRun verticalWidgetRun = constraintWidget.verticalRun;
                                    if (verticalWidgetRun.dimensionBehavior == 3) {
                                    }
                                }
                                if (i == 0) {
                                    widgetRun2 = constraintWidget.verticalRun;
                                }
                                if (widgetRun2.dimension.resolved) {
                                    float f3 = constraintWidget.mDimensionRatio;
                                    if (i == 1) {
                                        i2 = (int) ((r6.value / f3) + 0.5f);
                                    } else {
                                        i2 = (int) ((f3 * r6.value) + 0.5f);
                                    }
                                    dimensionDependency.resolve(i2);
                                }
                            }
                        } else {
                            ConstraintWidget constraintWidget2 = this.widget;
                            ConstraintWidget constraintWidget3 = constraintWidget2.mParent;
                            if (constraintWidget3 != null) {
                                if (i == 0) {
                                    widgetRun = constraintWidget3.horizontalRun;
                                } else {
                                    widgetRun = constraintWidget3.verticalRun;
                                }
                                if (widgetRun.dimension.resolved) {
                                    if (i == 0) {
                                        f2 = constraintWidget2.mMatchConstraintPercentWidth;
                                    } else {
                                        f2 = constraintWidget2.mMatchConstraintPercentHeight;
                                    }
                                    dimensionDependency.resolve(getLimitedDimension((int) ((r6.value * f2) + 0.5f), i));
                                }
                            }
                        }
                    } else {
                        dimensionDependency.resolve(Math.min(getLimitedDimension(dimensionDependency.wrapValue, i), i3));
                    }
                } else {
                    dimensionDependency.resolve(getLimitedDimension(i3, i));
                }
            }
            if (dimensionDependency.resolved) {
                int i5 = dimensionDependency.value;
                DependencyNode dependencyNode = this.end;
                DependencyNode dependencyNode2 = this.start;
                if (i5 == i3) {
                    dependencyNode2.resolve(margin);
                    dependencyNode.resolve(margin2);
                    return;
                }
                ConstraintWidget constraintWidget4 = this.widget;
                if (i == 0) {
                    f = constraintWidget4.mHorizontalBiasPercent;
                } else {
                    f = constraintWidget4.mVerticalBiasPercent;
                }
                if (target == target2) {
                    margin = target.value;
                    margin2 = target2.value;
                    f = 0.5f;
                }
                dependencyNode2.resolve((int) ((((margin2 - margin) - i5) * f) + margin + 0.5f));
                dependencyNode.resolve(dependencyNode2.value + dimensionDependency.value);
            }
        }
    }

    public final void addTarget(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i, DimensionDependency dimensionDependency) {
        dependencyNode.targets.add(dependencyNode2);
        dependencyNode.targets.add(this.dimension);
        dependencyNode.marginFactor = i;
        dependencyNode.marginDependency = dimensionDependency;
        dependencyNode2.dependencies.add(dependencyNode);
        dimensionDependency.dependencies.add(dependencyNode);
    }

    public static DependencyNode getTarget(ConstraintAnchor constraintAnchor, int i) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.mOwner;
        WidgetRun widgetRun = i == 0 ? constraintWidget.horizontalRun : constraintWidget.verticalRun;
        int ordinal = SolverVariable$Type$EnumUnboxingSharedUtility.ordinal(constraintAnchor2.mType);
        if (ordinal == 1 || ordinal == 2) {
            return widgetRun.start;
        }
        if (ordinal == 3 || ordinal == 4) {
            return widgetRun.end;
        }
        return null;
    }
}
