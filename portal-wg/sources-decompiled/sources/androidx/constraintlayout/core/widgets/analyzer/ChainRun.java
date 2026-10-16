package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ChainRun extends WidgetRun {
    public int chainStyle;
    public final ArrayList widgets;

    public ChainRun(ConstraintWidget constraintWidget, int i) {
        super(constraintWidget);
        ConstraintWidget constraintWidget2;
        WidgetRun widgetRun;
        int i2;
        WidgetRun widgetRun2;
        ArrayList arrayList = new ArrayList();
        this.widgets = arrayList;
        this.orientation = i;
        ConstraintWidget constraintWidget3 = this.widget;
        ConstraintWidget previousChainMember = constraintWidget3.getPreviousChainMember(i);
        while (true) {
            constraintWidget2 = constraintWidget3;
            constraintWidget3 = previousChainMember;
            if (constraintWidget3 == null) {
                break;
            } else {
                previousChainMember = constraintWidget3.getPreviousChainMember(this.orientation);
            }
        }
        this.widget = constraintWidget2;
        int i3 = this.orientation;
        if (i3 == 0) {
            widgetRun = constraintWidget2.horizontalRun;
        } else if (i3 == 1) {
            widgetRun = constraintWidget2.verticalRun;
        } else {
            widgetRun = null;
        }
        arrayList.add(widgetRun);
        ConstraintWidget nextChainMember = constraintWidget2.getNextChainMember(this.orientation);
        while (nextChainMember != null) {
            int i4 = this.orientation;
            if (i4 == 0) {
                widgetRun2 = nextChainMember.horizontalRun;
            } else if (i4 == 1) {
                widgetRun2 = nextChainMember.verticalRun;
            } else {
                widgetRun2 = null;
            }
            arrayList.add(widgetRun2);
            nextChainMember = nextChainMember.getNextChainMember(this.orientation);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            WidgetRun widgetRun3 = (WidgetRun) it.next();
            int i5 = this.orientation;
            if (i5 == 0) {
                widgetRun3.widget.horizontalChainRun = this;
            } else if (i5 == 1) {
                widgetRun3.widget.verticalChainRun = this;
            }
        }
        if (this.orientation == 0 && ((ConstraintWidgetContainer) this.widget.mParent).mIsRtl && arrayList.size() > 1) {
            this.widget = ((WidgetRun) arrayList.get(arrayList.size() - 1)).widget;
        }
        if (this.orientation == 0) {
            i2 = this.widget.mHorizontalChainStyle;
        } else {
            i2 = this.widget.mVerticalChainStyle;
        }
        this.chainStyle = i2;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void apply() {
        ArrayList arrayList = this.widgets;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((WidgetRun) it.next()).apply();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        ConstraintWidget constraintWidget = ((WidgetRun) arrayList.get(0)).widget;
        ConstraintWidget constraintWidget2 = ((WidgetRun) arrayList.get(size - 1)).widget;
        int i = this.orientation;
        DependencyNode dependencyNode = this.end;
        DependencyNode dependencyNode2 = this.start;
        if (i == 0) {
            ConstraintAnchor constraintAnchor = constraintWidget.mLeft;
            ConstraintAnchor constraintAnchor2 = constraintWidget2.mRight;
            DependencyNode target = WidgetRun.getTarget(constraintAnchor, 0);
            int margin = constraintAnchor.getMargin();
            ConstraintWidget firstVisibleWidget = getFirstVisibleWidget();
            if (firstVisibleWidget != null) {
                margin = firstVisibleWidget.mLeft.getMargin();
            }
            if (target != null) {
                WidgetRun.addTarget(dependencyNode2, target, margin);
            }
            DependencyNode target2 = WidgetRun.getTarget(constraintAnchor2, 0);
            int margin2 = constraintAnchor2.getMargin();
            ConstraintWidget lastVisibleWidget = getLastVisibleWidget();
            if (lastVisibleWidget != null) {
                margin2 = lastVisibleWidget.mRight.getMargin();
            }
            if (target2 != null) {
                WidgetRun.addTarget(dependencyNode, target2, -margin2);
            }
        } else {
            ConstraintAnchor constraintAnchor3 = constraintWidget.mTop;
            ConstraintAnchor constraintAnchor4 = constraintWidget2.mBottom;
            DependencyNode target3 = WidgetRun.getTarget(constraintAnchor3, 1);
            int margin3 = constraintAnchor3.getMargin();
            ConstraintWidget firstVisibleWidget2 = getFirstVisibleWidget();
            if (firstVisibleWidget2 != null) {
                margin3 = firstVisibleWidget2.mTop.getMargin();
            }
            if (target3 != null) {
                WidgetRun.addTarget(dependencyNode2, target3, margin3);
            }
            DependencyNode target4 = WidgetRun.getTarget(constraintAnchor4, 1);
            int margin4 = constraintAnchor4.getMargin();
            ConstraintWidget lastVisibleWidget2 = getLastVisibleWidget();
            if (lastVisibleWidget2 != null) {
                margin4 = lastVisibleWidget2.mBottom.getMargin();
            }
            if (target4 != null) {
                WidgetRun.addTarget(dependencyNode, target4, -margin4);
            }
        }
        dependencyNode2.updateDelegate = this;
        dependencyNode.updateDelegate = this;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void applyToWidget() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.widgets;
            if (i < arrayList.size()) {
                ((WidgetRun) arrayList.get(i)).applyToWidget();
                i++;
            } else {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void clear() {
        this.runGroup = null;
        Iterator it = this.widgets.iterator();
        while (it.hasNext()) {
            ((WidgetRun) it.next()).clear();
        }
    }

    public final ConstraintWidget getFirstVisibleWidget() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.widgets;
            if (i < arrayList.size()) {
                ConstraintWidget constraintWidget = ((WidgetRun) arrayList.get(i)).widget;
                if (constraintWidget.mVisibility != 8) {
                    return constraintWidget;
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final ConstraintWidget getLastVisibleWidget() {
        ArrayList arrayList = this.widgets;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ConstraintWidget constraintWidget = ((WidgetRun) arrayList.get(size)).widget;
            if (constraintWidget.mVisibility != 8) {
                return constraintWidget;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final long getWrapDimension() {
        ArrayList arrayList = this.widgets;
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            j = r5.end.margin + ((WidgetRun) arrayList.get(i)).getWrapDimension() + j + r5.start.margin;
        }
        return j;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final boolean supportsWrapComputation() {
        ArrayList arrayList = this.widgets;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((WidgetRun) arrayList.get(i)).supportsWrapComputation()) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ChainRun ");
        if (this.orientation == 0) {
            str = "horizontal : ";
        } else {
            str = "vertical : ";
        }
        sb.append(str);
        Iterator it = this.widgets.iterator();
        while (it.hasNext()) {
            WidgetRun widgetRun = (WidgetRun) it.next();
            sb.append("<");
            sb.append(widgetRun);
            sb.append("> ");
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:288:0x0392, code lost:
    
        r2 = r2 - r13;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dd  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.Dependency
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void update(Dependency dependency) {
        boolean z;
        int i;
        int i2;
        boolean z2;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        float f2;
        int i7;
        int i8;
        float f3;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z3;
        boolean z4;
        int i21;
        DependencyNode dependencyNode = this.start;
        if (dependencyNode.resolved) {
            DependencyNode dependencyNode2 = this.end;
            if (dependencyNode2.resolved) {
                ConstraintWidget constraintWidget = this.widget.mParent;
                if (constraintWidget instanceof ConstraintWidgetContainer) {
                    z = ((ConstraintWidgetContainer) constraintWidget).mIsRtl;
                } else {
                    z = false;
                }
                int i22 = dependencyNode2.value - dependencyNode.value;
                ArrayList arrayList = this.widgets;
                int size = arrayList.size();
                int i23 = 0;
                while (true) {
                    i = -1;
                    i2 = 8;
                    if (i23 < size) {
                        if (((WidgetRun) arrayList.get(i23)).widget.mVisibility != 8) {
                            break;
                        } else {
                            i23++;
                        }
                    } else {
                        i23 = -1;
                        break;
                    }
                }
                int i24 = size - 1;
                int i25 = i24;
                while (true) {
                    if (i25 < 0) {
                        break;
                    }
                    if (((WidgetRun) arrayList.get(i25)).widget.mVisibility != 8) {
                        i = i25;
                        break;
                    }
                    i25--;
                }
                int i26 = 0;
                while (i26 < 2) {
                    f = 0.0f;
                    int i27 = 0;
                    i5 = 0;
                    int i28 = 0;
                    int i29 = 0;
                    while (i27 < size) {
                        WidgetRun widgetRun = (WidgetRun) arrayList.get(i27);
                        ConstraintWidget constraintWidget2 = widgetRun.widget;
                        boolean z5 = z;
                        if (constraintWidget2.mVisibility == i2) {
                            i20 = i26;
                        } else {
                            i29++;
                            if (i27 > 0 && i27 >= i23) {
                                i5 += widgetRun.start.margin;
                            }
                            DimensionDependency dimensionDependency = widgetRun.dimension;
                            int i30 = dimensionDependency.value;
                            i20 = i26;
                            if (widgetRun.dimensionBehavior != 3) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                int i31 = this.orientation;
                                if (i31 != 0 || constraintWidget2.horizontalRun.dimension.resolved) {
                                    if (i31 != 1 || constraintWidget2.verticalRun.dimension.resolved) {
                                        z4 = z3;
                                    } else {
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                z4 = z3;
                                if (widgetRun.matchConstraintsType == 1 && i20 == 0) {
                                    i21 = dimensionDependency.wrapValue;
                                    i28++;
                                } else if (dimensionDependency.resolved) {
                                    i21 = i30;
                                }
                                z4 = true;
                                if (z4) {
                                    i28++;
                                    float f4 = constraintWidget2.mWeight[this.orientation];
                                    if (f4 >= 0.0f) {
                                        f += f4;
                                    }
                                } else {
                                    i5 += i21;
                                }
                                if (i27 < i24 && i27 < i) {
                                    i5 += -widgetRun.end.margin;
                                }
                            }
                            i21 = i30;
                            if (z4) {
                            }
                            if (i27 < i24) {
                                i5 += -widgetRun.end.margin;
                            }
                        }
                        i27++;
                        z = z5;
                        i26 = i20;
                        i2 = 8;
                    }
                    z2 = z;
                    int i32 = i26;
                    if (i5 >= i22 && i28 != 0) {
                        i26 = i32 + 1;
                        z = z2;
                        i2 = 8;
                    } else {
                        i3 = i28;
                        i4 = i29;
                        break;
                    }
                }
                z2 = z;
                f = 0.0f;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                int i33 = dependencyNode.value;
                if (z2) {
                    i33 = dependencyNode2.value;
                }
                float f5 = 0.5f;
                if (i5 > i22) {
                    if (z2) {
                        i33 += (int) (((i5 - i22) / 2.0f) + 0.5f);
                    } else {
                        i33 -= (int) (((i5 - i22) / 2.0f) + 0.5f);
                    }
                }
                if (i3 > 0) {
                    float f6 = i22 - i5;
                    int i34 = (int) ((f6 / i3) + 0.5f);
                    int i35 = 0;
                    int i36 = 0;
                    while (i35 < size) {
                        float f7 = f5;
                        WidgetRun widgetRun2 = (WidgetRun) arrayList.get(i35);
                        int i37 = i33;
                        ConstraintWidget constraintWidget3 = widgetRun2.widget;
                        int i38 = i3;
                        DimensionDependency dimensionDependency2 = widgetRun2.dimension;
                        float f8 = f6;
                        int i39 = i34;
                        if (constraintWidget3.mVisibility == 8 || widgetRun2.dimensionBehavior != 3 || dimensionDependency2.resolved) {
                            i18 = i35;
                        } else {
                            if (f > 0.0f) {
                                i15 = (int) (((constraintWidget3.mWeight[this.orientation] * f8) / f) + f7);
                            } else {
                                i15 = i39;
                            }
                            if (this.orientation == 0) {
                                i16 = constraintWidget3.mMatchConstraintMaxWidth;
                                i17 = constraintWidget3.mMatchConstraintMinWidth;
                            } else {
                                i16 = constraintWidget3.mMatchConstraintMaxHeight;
                                i17 = constraintWidget3.mMatchConstraintMinHeight;
                            }
                            i18 = i35;
                            if (widgetRun2.matchConstraintsType == 1) {
                                i19 = Math.min(i15, dimensionDependency2.wrapValue);
                            } else {
                                i19 = i15;
                            }
                            int max = Math.max(i17, i19);
                            if (i16 > 0) {
                                max = Math.min(i16, max);
                            }
                            if (max != i15) {
                                i36++;
                                i15 = max;
                            }
                            dimensionDependency2.resolve(i15);
                        }
                        i35 = i18 + 1;
                        i33 = i37;
                        f5 = f7;
                        i3 = i38;
                        f6 = f8;
                        i34 = i39;
                    }
                    i6 = i33;
                    f2 = f5;
                    int i40 = i3;
                    if (i36 > 0) {
                        i3 = i40 - i36;
                        i5 = 0;
                        for (int i41 = 0; i41 < size; i41++) {
                            WidgetRun widgetRun3 = (WidgetRun) arrayList.get(i41);
                            if (widgetRun3.widget.mVisibility != 8) {
                                if (i41 > 0 && i41 >= i23) {
                                    i5 += widgetRun3.start.margin;
                                }
                                i5 += widgetRun3.dimension.value;
                                if (i41 < i24 && i41 < i) {
                                    i5 += -widgetRun3.end.margin;
                                }
                            }
                        }
                    } else {
                        i3 = i40;
                    }
                    i8 = 2;
                    if (this.chainStyle == 2 && i36 == 0) {
                        i7 = 0;
                        this.chainStyle = 0;
                    } else {
                        i7 = 0;
                    }
                } else {
                    i6 = i33;
                    f2 = 0.5f;
                    i7 = 0;
                    i8 = 2;
                }
                if (i5 > i22) {
                    this.chainStyle = i8;
                }
                if (i4 > 0 && i3 == 0 && i23 == i) {
                    this.chainStyle = i8;
                }
                int i42 = this.chainStyle;
                if (i42 == 1) {
                    if (i4 > 1) {
                        i13 = (i22 - i5) / (i4 - 1);
                    } else if (i4 == 1) {
                        i13 = (i22 - i5) / 2;
                    } else {
                        i13 = i7;
                    }
                    if (i3 > 0) {
                        i13 = i7;
                    }
                    int i43 = i6;
                    for (int i44 = i7; i44 < size; i44++) {
                        if (z2) {
                            i14 = size - (i44 + 1);
                        } else {
                            i14 = i44;
                        }
                        WidgetRun widgetRun4 = (WidgetRun) arrayList.get(i14);
                        ConstraintWidget constraintWidget4 = widgetRun4.widget;
                        DependencyNode dependencyNode3 = widgetRun4.end;
                        DependencyNode dependencyNode4 = widgetRun4.start;
                        if (constraintWidget4.mVisibility == 8) {
                            dependencyNode4.resolve(i43);
                            dependencyNode3.resolve(i43);
                        } else {
                            if (i44 > 0) {
                                if (z2) {
                                    i43 -= i13;
                                } else {
                                    i43 += i13;
                                }
                            }
                            if (i44 > 0 && i44 >= i23) {
                                if (z2) {
                                    i43 -= dependencyNode4.margin;
                                } else {
                                    i43 += dependencyNode4.margin;
                                }
                            }
                            if (z2) {
                                dependencyNode3.resolve(i43);
                            } else {
                                dependencyNode4.resolve(i43);
                            }
                            DimensionDependency dimensionDependency3 = widgetRun4.dimension;
                            int i45 = dimensionDependency3.value;
                            if (widgetRun4.dimensionBehavior == 3 && widgetRun4.matchConstraintsType == 1) {
                                i45 = dimensionDependency3.wrapValue;
                            }
                            if (z2) {
                                i43 -= i45;
                            } else {
                                i43 += i45;
                            }
                            if (z2) {
                                dependencyNode4.resolve(i43);
                            } else {
                                dependencyNode3.resolve(i43);
                            }
                            widgetRun4.resolved = true;
                            if (i44 < i24 && i44 < i) {
                                if (z2) {
                                    i43 -= -dependencyNode3.margin;
                                } else {
                                    i43 += -dependencyNode3.margin;
                                }
                            }
                        }
                    }
                    return;
                }
                if (i42 == 0) {
                    int i46 = (i22 - i5) / (i4 + 1);
                    if (i3 > 0) {
                        i46 = i7;
                    }
                    int i47 = i6;
                    for (int i48 = i7; i48 < size; i48++) {
                        if (z2) {
                            i11 = size - (i48 + 1);
                        } else {
                            i11 = i48;
                        }
                        WidgetRun widgetRun5 = (WidgetRun) arrayList.get(i11);
                        ConstraintWidget constraintWidget5 = widgetRun5.widget;
                        DependencyNode dependencyNode5 = widgetRun5.end;
                        DependencyNode dependencyNode6 = widgetRun5.start;
                        if (constraintWidget5.mVisibility == 8) {
                            dependencyNode6.resolve(i47);
                            dependencyNode5.resolve(i47);
                        } else {
                            if (z2) {
                                i12 = i47 - i46;
                            } else {
                                i12 = i47 + i46;
                            }
                            if (i48 > 0 && i48 >= i23) {
                                if (z2) {
                                    i12 -= dependencyNode6.margin;
                                } else {
                                    i12 += dependencyNode6.margin;
                                }
                            }
                            if (z2) {
                                dependencyNode5.resolve(i12);
                            } else {
                                dependencyNode6.resolve(i12);
                            }
                            DimensionDependency dimensionDependency4 = widgetRun5.dimension;
                            int i49 = dimensionDependency4.value;
                            if (widgetRun5.dimensionBehavior == 3 && widgetRun5.matchConstraintsType == 1) {
                                i49 = Math.min(i49, dimensionDependency4.wrapValue);
                            }
                            if (z2) {
                                i47 = i12 - i49;
                            } else {
                                i47 = i12 + i49;
                            }
                            if (z2) {
                                dependencyNode6.resolve(i47);
                            } else {
                                dependencyNode5.resolve(i47);
                            }
                            if (i48 < i24 && i48 < i) {
                                if (z2) {
                                    i47 -= -dependencyNode5.margin;
                                } else {
                                    i47 += -dependencyNode5.margin;
                                }
                            }
                        }
                    }
                    return;
                }
                if (i42 == 2) {
                    if (this.orientation == 0) {
                        f3 = this.widget.mHorizontalBiasPercent;
                    } else {
                        f3 = this.widget.mVerticalBiasPercent;
                    }
                    if (z2) {
                        f3 = 1.0f - f3;
                    }
                    int i50 = (int) (((i22 - i5) * f3) + f2);
                    if (i50 < 0 || i3 > 0) {
                        i50 = i7;
                    }
                    if (z2) {
                        i9 = i6 - i50;
                    } else {
                        i9 = i6 + i50;
                    }
                    for (int i51 = i7; i51 < size; i51++) {
                        if (z2) {
                            i10 = size - (i51 + 1);
                        } else {
                            i10 = i51;
                        }
                        WidgetRun widgetRun6 = (WidgetRun) arrayList.get(i10);
                        ConstraintWidget constraintWidget6 = widgetRun6.widget;
                        DependencyNode dependencyNode7 = widgetRun6.end;
                        DependencyNode dependencyNode8 = widgetRun6.start;
                        if (constraintWidget6.mVisibility == 8) {
                            dependencyNode8.resolve(i9);
                            dependencyNode7.resolve(i9);
                        } else {
                            if (i51 > 0 && i51 >= i23) {
                                if (z2) {
                                    i9 -= dependencyNode8.margin;
                                } else {
                                    i9 += dependencyNode8.margin;
                                }
                            }
                            if (z2) {
                                dependencyNode7.resolve(i9);
                            } else {
                                dependencyNode8.resolve(i9);
                            }
                            DimensionDependency dimensionDependency5 = widgetRun6.dimension;
                            int i52 = dimensionDependency5.value;
                            if (widgetRun6.dimensionBehavior == 3 && widgetRun6.matchConstraintsType == 1) {
                                i52 = dimensionDependency5.wrapValue;
                            }
                            i9 += i52;
                            if (z2) {
                                dependencyNode8.resolve(i9);
                            } else {
                                dependencyNode7.resolve(i9);
                            }
                            if (i51 < i24 && i51 < i) {
                                if (z2) {
                                    i9 -= -dependencyNode7.margin;
                                } else {
                                    i9 += -dependencyNode7.margin;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
