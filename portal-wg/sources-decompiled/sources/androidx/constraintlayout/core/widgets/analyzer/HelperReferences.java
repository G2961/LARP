package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class HelperReferences extends WidgetRun {
    public final void addDependency$1(DependencyNode dependencyNode) {
        DependencyNode dependencyNode2 = this.start;
        dependencyNode2.dependencies.add(dependencyNode);
        dependencyNode.targets.add(dependencyNode2);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void apply() {
        ConstraintWidget constraintWidget = this.widget;
        if (constraintWidget instanceof Barrier) {
            DependencyNode dependencyNode = this.start;
            dependencyNode.delegateToWidgetRun = true;
            ArrayList arrayList = dependencyNode.targets;
            Barrier barrier = (Barrier) constraintWidget;
            int i = barrier.mBarrierType;
            boolean z = barrier.mAllowsGoneWidget;
            int i2 = 0;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            dependencyNode.type = 7;
                            while (i2 < barrier.mWidgetsCount) {
                                ConstraintWidget constraintWidget2 = barrier.mWidgets[i2];
                                if (z || constraintWidget2.mVisibility != 8) {
                                    DependencyNode dependencyNode2 = constraintWidget2.verticalRun.end;
                                    dependencyNode2.dependencies.add(dependencyNode);
                                    arrayList.add(dependencyNode2);
                                }
                                i2++;
                            }
                            addDependency$1(this.widget.verticalRun.start);
                            addDependency$1(this.widget.verticalRun.end);
                            return;
                        }
                        return;
                    }
                    dependencyNode.type = 6;
                    while (i2 < barrier.mWidgetsCount) {
                        ConstraintWidget constraintWidget3 = barrier.mWidgets[i2];
                        if (z || constraintWidget3.mVisibility != 8) {
                            DependencyNode dependencyNode3 = constraintWidget3.verticalRun.start;
                            dependencyNode3.dependencies.add(dependencyNode);
                            arrayList.add(dependencyNode3);
                        }
                        i2++;
                    }
                    addDependency$1(this.widget.verticalRun.start);
                    addDependency$1(this.widget.verticalRun.end);
                    return;
                }
                dependencyNode.type = 5;
                while (i2 < barrier.mWidgetsCount) {
                    ConstraintWidget constraintWidget4 = barrier.mWidgets[i2];
                    if (z || constraintWidget4.mVisibility != 8) {
                        DependencyNode dependencyNode4 = constraintWidget4.horizontalRun.end;
                        dependencyNode4.dependencies.add(dependencyNode);
                        arrayList.add(dependencyNode4);
                    }
                    i2++;
                }
                addDependency$1(this.widget.horizontalRun.start);
                addDependency$1(this.widget.horizontalRun.end);
                return;
            }
            dependencyNode.type = 4;
            while (i2 < barrier.mWidgetsCount) {
                ConstraintWidget constraintWidget5 = barrier.mWidgets[i2];
                if (z || constraintWidget5.mVisibility != 8) {
                    DependencyNode dependencyNode5 = constraintWidget5.horizontalRun.start;
                    dependencyNode5.dependencies.add(dependencyNode);
                    arrayList.add(dependencyNode5);
                }
                i2++;
            }
            addDependency$1(this.widget.horizontalRun.start);
            addDependency$1(this.widget.horizontalRun.end);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void applyToWidget() {
        ConstraintWidget constraintWidget = this.widget;
        if (constraintWidget instanceof Barrier) {
            int i = ((Barrier) constraintWidget).mBarrierType;
            DependencyNode dependencyNode = this.start;
            if (i != 0 && i != 1) {
                constraintWidget.mY = dependencyNode.value;
            } else {
                constraintWidget.mX = dependencyNode.value;
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void clear() {
        this.runGroup = null;
        this.start.clear();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final boolean supportsWrapComputation() {
        return false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.Dependency
    public final void update(Dependency dependency) {
        Barrier barrier = (Barrier) this.widget;
        int i = barrier.mBarrierType;
        DependencyNode dependencyNode = this.start;
        Iterator it = dependencyNode.targets.iterator();
        int i2 = 0;
        int i3 = -1;
        while (it.hasNext()) {
            int i4 = ((DependencyNode) it.next()).value;
            if (i3 == -1 || i4 < i3) {
                i3 = i4;
            }
            if (i2 < i4) {
                i2 = i4;
            }
        }
        if (i != 0 && i != 2) {
            dependencyNode.resolve(i2 + barrier.mMargin);
        } else {
            dependencyNode.resolve(i3 + barrier.mMargin);
        }
    }
}
