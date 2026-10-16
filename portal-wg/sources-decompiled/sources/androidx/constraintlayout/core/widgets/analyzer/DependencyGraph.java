package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Guideline;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class DependencyGraph {
    public ConstraintWidgetContainer container;
    public ConstraintWidgetContainer mContainer;
    public ArrayList mGroups;
    public BasicMeasure$Measure mMeasure;
    public ConstraintLayout.Measurer mMeasurer;
    public boolean mNeedBuildGraph;
    public boolean mNeedRedoMeasures;
    public ArrayList mRuns;

    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, androidx.constraintlayout.core.widgets.analyzer.RunGroup] */
    public final void applyGroup(DependencyNode dependencyNode, int i, ArrayList arrayList, RunGroup runGroup) {
        WidgetRun widgetRun = dependencyNode.run;
        RunGroup runGroup2 = widgetRun.runGroup;
        DependencyNode dependencyNode2 = widgetRun.end;
        DependencyNode dependencyNode3 = widgetRun.start;
        if (runGroup2 == null) {
            ConstraintWidgetContainer constraintWidgetContainer = this.container;
            if (widgetRun != constraintWidgetContainer.horizontalRun) {
                RunGroup runGroup3 = runGroup;
                if (widgetRun != constraintWidgetContainer.verticalRun) {
                    if (runGroup == null) {
                        ?? obj = new Object();
                        obj.firstRun = null;
                        obj.runs = new ArrayList();
                        obj.firstRun = widgetRun;
                        arrayList.add(obj);
                        runGroup3 = obj;
                    }
                    widgetRun.runGroup = runGroup3;
                    runGroup3.runs.add(widgetRun);
                    Iterator it = dependencyNode3.dependencies.iterator();
                    while (it.hasNext()) {
                        Dependency dependency = (Dependency) it.next();
                        if (dependency instanceof DependencyNode) {
                            applyGroup((DependencyNode) dependency, i, arrayList, runGroup3);
                        }
                    }
                    Iterator it2 = dependencyNode2.dependencies.iterator();
                    while (it2.hasNext()) {
                        Dependency dependency2 = (Dependency) it2.next();
                        if (dependency2 instanceof DependencyNode) {
                            applyGroup((DependencyNode) dependency2, i, arrayList, runGroup3);
                        }
                    }
                    if (i == 1 && (widgetRun instanceof VerticalWidgetRun)) {
                        Iterator it3 = ((VerticalWidgetRun) widgetRun).baseline.dependencies.iterator();
                        while (it3.hasNext()) {
                            Dependency dependency3 = (Dependency) it3.next();
                            if (dependency3 instanceof DependencyNode) {
                                applyGroup((DependencyNode) dependency3, i, arrayList, runGroup3);
                            }
                        }
                    }
                    Iterator it4 = dependencyNode3.targets.iterator();
                    while (it4.hasNext()) {
                        applyGroup((DependencyNode) it4.next(), i, arrayList, runGroup3);
                    }
                    Iterator it5 = dependencyNode2.targets.iterator();
                    while (it5.hasNext()) {
                        applyGroup((DependencyNode) it5.next(), i, arrayList, runGroup3);
                    }
                    if (i == 1 && (widgetRun instanceof VerticalWidgetRun)) {
                        Iterator it6 = ((VerticalWidgetRun) widgetRun).baseline.targets.iterator();
                        while (it6.hasNext()) {
                            applyGroup((DependencyNode) it6.next(), i, arrayList, runGroup3);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x028c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x019d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0293 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x000a A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void basicMeasureWidgets(ConstraintWidgetContainer constraintWidgetContainer) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        DependencyGraph dependencyGraph;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        ArrayList arrayList = constraintWidgetContainer.mChildren;
        int[] iArr = constraintWidgetContainer.mListDimensionBehaviors;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
            int[] iArr2 = constraintWidget.mListDimensionBehaviors;
            ConstraintAnchor[] constraintAnchorArr = constraintWidget.mListAnchors;
            ConstraintAnchor constraintAnchor = constraintWidget.mBottom;
            ConstraintAnchor constraintAnchor2 = constraintWidget.mTop;
            ConstraintAnchor constraintAnchor3 = constraintWidget.mRight;
            ConstraintAnchor constraintAnchor4 = constraintWidget.mLeft;
            int i18 = iArr2[0];
            int i19 = iArr2[1];
            if (constraintWidget.mVisibility == 8) {
                constraintWidget.measured = true;
            } else {
                float f = constraintWidget.mMatchConstraintPercentWidth;
                if (f < 1.0f && i18 == 3) {
                    constraintWidget.mMatchConstraintDefaultWidth = 2;
                }
                float f2 = constraintWidget.mMatchConstraintPercentHeight;
                if (f2 < 1.0f && i19 == 3) {
                    constraintWidget.mMatchConstraintDefaultHeight = 2;
                }
                if (constraintWidget.mDimensionRatio > 0.0f) {
                    if (i18 == 3 && (i19 == 2 || i19 == 1)) {
                        constraintWidget.mMatchConstraintDefaultWidth = 3;
                    } else if (i19 == 3 && (i18 == 2 || i18 == 1)) {
                        constraintWidget.mMatchConstraintDefaultHeight = 3;
                    } else if (i18 == 3 && i19 == 3) {
                        if (constraintWidget.mMatchConstraintDefaultWidth == 0) {
                            constraintWidget.mMatchConstraintDefaultWidth = 3;
                        }
                        if (constraintWidget.mMatchConstraintDefaultHeight == 0) {
                            constraintWidget.mMatchConstraintDefaultHeight = 3;
                        }
                    }
                }
                if (i18 == 3 && constraintWidget.mMatchConstraintDefaultWidth == 1 && (constraintAnchor4.mTarget == null || constraintAnchor3.mTarget == null)) {
                    i18 = 2;
                }
                if (i19 == 3 && constraintWidget.mMatchConstraintDefaultHeight == 1 && (constraintAnchor2.mTarget == null || constraintAnchor.mTarget == null)) {
                    i19 = 2;
                }
                HorizontalWidgetRun horizontalWidgetRun = constraintWidget.horizontalRun;
                horizontalWidgetRun.dimensionBehavior = i18;
                int i20 = constraintWidget.mMatchConstraintDefaultWidth;
                horizontalWidgetRun.matchConstraintsType = i20;
                VerticalWidgetRun verticalWidgetRun = constraintWidget.verticalRun;
                verticalWidgetRun.dimensionBehavior = i19;
                int i21 = constraintWidget.mMatchConstraintDefaultHeight;
                verticalWidgetRun.matchConstraintsType = i21;
                if (i18 != 4 && i18 != 1) {
                    i8 = 2;
                    if (i18 != 2) {
                        if (i18 != 3) {
                            if (i19 != i8 && i19 != 1) {
                                i9 = i19;
                                i11 = 3;
                                i10 = 1;
                                if (i9 != i11) {
                                }
                                i16 = 3;
                                if (i15 != i16) {
                                }
                            } else if (i20 == 3) {
                                if (i19 == i8) {
                                    measure(i8, 0, i8, 0, constraintWidget);
                                }
                                int height = constraintWidget.getHeight();
                                measure(1, (int) ((height * constraintWidget.mDimensionRatio) + 0.5f), 1, height, constraintWidget);
                                constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                                constraintWidget.verticalRun.dimension.resolve(constraintWidget.getHeight());
                                constraintWidget.measured = true;
                            } else {
                                int i22 = i8;
                                if (i20 == 1) {
                                    measure(i22, 0, i19, 0, constraintWidget);
                                    constraintWidget.horizontalRun.dimension.wrapValue = constraintWidget.getWidth();
                                } else {
                                    i8 = i22;
                                    if (i20 == 2) {
                                        int i23 = iArr[0];
                                        if (i23 != 1 && i23 != 4) {
                                            i10 = 1;
                                            i9 = i19;
                                        } else {
                                            measure(1, (int) ((f * constraintWidgetContainer.getWidth()) + 0.5f), i19, constraintWidget.getHeight(), constraintWidget);
                                            constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                                            constraintWidget.verticalRun.dimension.resolve(constraintWidget.getHeight());
                                            constraintWidget.measured = true;
                                        }
                                    } else {
                                        i10 = 1;
                                        i9 = i19;
                                        if (constraintAnchorArr[0].mTarget == null || constraintAnchorArr[1].mTarget == null) {
                                            measure(i8, 0, i9, 0, constraintWidget);
                                            constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                                            constraintWidget.verticalRun.dimension.resolve(constraintWidget.getHeight());
                                            constraintWidget.measured = true;
                                        }
                                    }
                                    if (i9 != i11) {
                                        if (i18 != i8 && i18 != i10) {
                                            i16 = i11;
                                            i12 = i9;
                                            i13 = i8;
                                            i14 = 1;
                                            i15 = i18;
                                            if (i15 != i16 && i12 == i16) {
                                                if (i20 == i14 && i21 != i14) {
                                                    if (i21 == 2 && i20 == 2 && iArr[0] == i10 && iArr[i14] == i10) {
                                                        measure(i10, (int) ((f * constraintWidgetContainer.getWidth()) + 0.5f), i10, (int) ((f2 * constraintWidgetContainer.getHeight()) + 0.5f), constraintWidget);
                                                        constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                                                        constraintWidget.verticalRun.dimension.resolve(constraintWidget.getHeight());
                                                        constraintWidget.measured = true;
                                                    }
                                                } else {
                                                    measure(i13, 0, i13, 0, constraintWidget);
                                                    constraintWidget.horizontalRun.dimension.wrapValue = constraintWidget.getWidth();
                                                    constraintWidget.verticalRun.dimension.wrapValue = constraintWidget.getHeight();
                                                }
                                            }
                                        } else if (i21 == i11) {
                                            if (i18 == i8) {
                                                i17 = i10;
                                                measure(i8, 0, i8, 0, constraintWidget);
                                            } else {
                                                i17 = i10;
                                            }
                                            int width = constraintWidget.getWidth();
                                            float f3 = constraintWidget.mDimensionRatio;
                                            if (constraintWidget.mDimensionRatioSide == -1) {
                                                f3 = 1.0f / f3;
                                            }
                                            measure(i17, width, i17, (int) ((width * f3) + 0.5f), constraintWidget);
                                            constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                                            constraintWidget.verticalRun.dimension.resolve(constraintWidget.getHeight());
                                            constraintWidget.measured = true;
                                        } else {
                                            int i24 = i9;
                                            int i25 = i10;
                                            int i26 = i8;
                                            if (i21 == 1) {
                                                measure(i18, 0, i26, 0, constraintWidget);
                                                constraintWidget.verticalRun.dimension.wrapValue = constraintWidget.getHeight();
                                            } else {
                                                int i27 = i18;
                                                if (i21 == 2) {
                                                    int i28 = iArr[1];
                                                    if (i28 != i25 && i28 != 4) {
                                                        i12 = i24;
                                                        i15 = i27;
                                                        i10 = i25;
                                                        i13 = i26;
                                                        i14 = 1;
                                                    } else {
                                                        measure(i27, constraintWidget.getWidth(), i25, (int) ((f2 * constraintWidgetContainer.getHeight()) + 0.5f), constraintWidget);
                                                        constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                                                        constraintWidget.verticalRun.dimension.resolve(constraintWidget.getHeight());
                                                        constraintWidget.measured = true;
                                                    }
                                                } else {
                                                    i15 = i27;
                                                    i10 = i25;
                                                    if (constraintAnchorArr[2].mTarget != null && constraintAnchorArr[3].mTarget != null) {
                                                        i12 = i24;
                                                        i13 = i26;
                                                        i14 = 1;
                                                    } else {
                                                        measure(i26, 0, i24, 0, constraintWidget);
                                                        constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                                                        constraintWidget.verticalRun.dimension.resolve(constraintWidget.getHeight());
                                                        constraintWidget.measured = true;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        i12 = i9;
                                        i13 = i8;
                                        i14 = 1;
                                        i15 = i18;
                                    }
                                    i16 = 3;
                                    if (i15 != i16) {
                                        if (i20 == i14) {
                                        }
                                        measure(i13, 0, i13, 0, constraintWidget);
                                        constraintWidget.horizontalRun.dimension.wrapValue = constraintWidget.getWidth();
                                        constraintWidget.verticalRun.dimension.wrapValue = constraintWidget.getHeight();
                                    }
                                }
                            }
                        } else {
                            i9 = i19;
                            i10 = 1;
                        }
                        i11 = 3;
                        if (i9 != i11) {
                        }
                        i16 = 3;
                        if (i15 != i16) {
                        }
                    }
                }
                if (i19 != 4) {
                    if (i19 != 1) {
                        i8 = 2;
                        if (i19 != 2) {
                            if (i18 != 3) {
                            }
                            i11 = 3;
                            if (i9 != i11) {
                            }
                            i16 = 3;
                            if (i15 != i16) {
                            }
                        }
                    } else {
                        i3 = i19;
                        i = 1;
                        i2 = i18;
                        int width2 = constraintWidget.getWidth();
                        if (i2 == 4) {
                            width2 = (constraintWidgetContainer.getWidth() - constraintAnchor4.mMargin) - constraintAnchor3.mMargin;
                            i2 = i;
                        }
                        int height2 = constraintWidget.getHeight();
                        if (i3 != 4) {
                            i4 = (constraintWidgetContainer.getHeight() - constraintAnchor2.mMargin) - constraintAnchor.mMargin;
                            i5 = i;
                            dependencyGraph = this;
                            i6 = width2;
                            i7 = i2;
                        } else {
                            i4 = height2;
                            i5 = i3;
                            i6 = width2;
                            i7 = i2;
                            dependencyGraph = this;
                        }
                        dependencyGraph.measure(i7, i6, i5, i4, constraintWidget);
                        constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                        constraintWidget.verticalRun.dimension.resolve(constraintWidget.getHeight());
                        constraintWidget.measured = true;
                    }
                }
                i3 = i19;
                i2 = i18;
                i = 1;
                int width22 = constraintWidget.getWidth();
                if (i2 == 4) {
                }
                int height22 = constraintWidget.getHeight();
                if (i3 != 4) {
                }
                dependencyGraph.measure(i7, i6, i5, i4, constraintWidget);
                constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                constraintWidget.verticalRun.dimension.resolve(constraintWidget.getHeight());
                constraintWidget.measured = true;
            }
        }
    }

    public final void buildGraph() {
        ConstraintWidgetContainer constraintWidgetContainer = this.container;
        ArrayList arrayList = this.mGroups;
        ArrayList arrayList2 = this.mRuns;
        arrayList2.clear();
        ConstraintWidgetContainer constraintWidgetContainer2 = this.mContainer;
        constraintWidgetContainer2.horizontalRun.clear();
        constraintWidgetContainer2.verticalRun.clear();
        arrayList2.add(constraintWidgetContainer2.horizontalRun);
        arrayList2.add(constraintWidgetContainer2.verticalRun);
        Iterator it = constraintWidgetContainer2.mChildren.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
            if (constraintWidget instanceof Guideline) {
                WidgetRun widgetRun = new WidgetRun(constraintWidget);
                constraintWidget.horizontalRun.clear();
                constraintWidget.verticalRun.clear();
                widgetRun.orientation = ((Guideline) constraintWidget).mOrientation;
                arrayList2.add(widgetRun);
            } else {
                if (constraintWidget.isInHorizontalChain()) {
                    if (constraintWidget.horizontalChainRun == null) {
                        constraintWidget.horizontalChainRun = new ChainRun(constraintWidget, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.horizontalChainRun);
                } else {
                    arrayList2.add(constraintWidget.horizontalRun);
                }
                if (constraintWidget.isInVerticalChain()) {
                    if (constraintWidget.verticalChainRun == null) {
                        constraintWidget.verticalChainRun = new ChainRun(constraintWidget, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.verticalChainRun);
                } else {
                    arrayList2.add(constraintWidget.verticalRun);
                }
                if (constraintWidget instanceof HelperWidget) {
                    arrayList2.add(new WidgetRun(constraintWidget));
                }
            }
        }
        if (hashSet != null) {
            arrayList2.addAll(hashSet);
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((WidgetRun) it2.next()).clear();
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            WidgetRun widgetRun2 = (WidgetRun) it3.next();
            if (widgetRun2.widget != constraintWidgetContainer2) {
                widgetRun2.apply();
            }
        }
        arrayList.clear();
        findGroup(constraintWidgetContainer.horizontalRun, 0, arrayList);
        findGroup(constraintWidgetContainer.verticalRun, 1, arrayList);
        this.mNeedBuildGraph = false;
    }

    public final int computeWrap(ConstraintWidgetContainer constraintWidgetContainer, int i) {
        WidgetRun widgetRun;
        WidgetRun widgetRun2;
        ArrayList arrayList;
        int i2;
        long wrapDimension;
        float f;
        long j;
        ConstraintWidgetContainer constraintWidgetContainer2 = constraintWidgetContainer;
        ArrayList arrayList2 = this.mGroups;
        int size = arrayList2.size();
        long j2 = 0;
        int i3 = 0;
        long j3 = 0;
        while (i3 < size) {
            WidgetRun widgetRun3 = ((RunGroup) arrayList2.get(i3)).firstRun;
            if (!(widgetRun3 instanceof ChainRun) ? !(i != 0 ? (widgetRun3 instanceof VerticalWidgetRun) : (widgetRun3 instanceof HorizontalWidgetRun)) : ((ChainRun) widgetRun3).orientation != i) {
                arrayList = arrayList2;
                i2 = size;
                wrapDimension = j2;
            } else {
                if (i == 0) {
                    widgetRun = constraintWidgetContainer2.horizontalRun;
                } else {
                    widgetRun = constraintWidgetContainer2.verticalRun;
                }
                DependencyNode dependencyNode = widgetRun.start;
                if (i == 0) {
                    widgetRun2 = constraintWidgetContainer2.horizontalRun;
                } else {
                    widgetRun2 = constraintWidgetContainer2.verticalRun;
                }
                DependencyNode dependencyNode2 = widgetRun2.end;
                DependencyNode dependencyNode3 = widgetRun3.start;
                DependencyNode dependencyNode4 = widgetRun3.end;
                boolean contains = dependencyNode3.targets.contains(dependencyNode);
                boolean contains2 = dependencyNode4.targets.contains(dependencyNode2);
                long wrapDimension2 = widgetRun3.getWrapDimension();
                if (contains && contains2) {
                    long traverseStart = RunGroup.traverseStart(dependencyNode3, j2);
                    long traverseEnd = RunGroup.traverseEnd(dependencyNode4, j2);
                    long j4 = traverseStart - wrapDimension2;
                    int i4 = dependencyNode4.margin;
                    arrayList = arrayList2;
                    i2 = size;
                    if (j4 >= (-i4)) {
                        j4 += i4;
                    }
                    long j5 = dependencyNode3.margin;
                    long j6 = ((-traverseEnd) - wrapDimension2) - j5;
                    if (j6 >= j5) {
                        j6 -= j5;
                    }
                    ConstraintWidget constraintWidget = widgetRun3.widget;
                    if (i == 0) {
                        f = constraintWidget.mHorizontalBiasPercent;
                    } else if (i == 1) {
                        f = constraintWidget.mVerticalBiasPercent;
                    } else {
                        constraintWidget.getClass();
                        f = -1.0f;
                    }
                    if (f > 0.0f) {
                        j = (((float) j4) / (1.0f - f)) + (((float) j6) / f);
                    } else {
                        j = 0;
                    }
                    float f2 = (float) j;
                    wrapDimension = (dependencyNode3.margin + ((((f2 * f) + 0.5f) + wrapDimension2) + (((1.0f - f) * f2) + 0.5f))) - dependencyNode4.margin;
                } else {
                    arrayList = arrayList2;
                    i2 = size;
                    if (contains) {
                        wrapDimension = Math.max(RunGroup.traverseStart(dependencyNode3, dependencyNode3.margin), dependencyNode3.margin + wrapDimension2);
                    } else if (contains2) {
                        wrapDimension = Math.max(-RunGroup.traverseEnd(dependencyNode4, dependencyNode4.margin), (-dependencyNode4.margin) + wrapDimension2);
                    } else {
                        wrapDimension = (widgetRun3.getWrapDimension() + dependencyNode3.margin) - dependencyNode4.margin;
                    }
                }
            }
            j3 = Math.max(j3, wrapDimension);
            i3++;
            constraintWidgetContainer2 = constraintWidgetContainer;
            arrayList2 = arrayList;
            size = i2;
            j2 = 0;
        }
        return (int) j3;
    }

    public final void findGroup(WidgetRun widgetRun, int i, ArrayList arrayList) {
        DependencyNode dependencyNode = widgetRun.start;
        DependencyNode dependencyNode2 = widgetRun.end;
        Iterator it = dependencyNode.dependencies.iterator();
        while (it.hasNext()) {
            Dependency dependency = (Dependency) it.next();
            if (dependency instanceof DependencyNode) {
                applyGroup((DependencyNode) dependency, i, arrayList, null);
            } else if (dependency instanceof WidgetRun) {
                applyGroup(((WidgetRun) dependency).start, i, arrayList, null);
            }
        }
        Iterator it2 = dependencyNode2.dependencies.iterator();
        while (it2.hasNext()) {
            Dependency dependency2 = (Dependency) it2.next();
            if (dependency2 instanceof DependencyNode) {
                applyGroup((DependencyNode) dependency2, i, arrayList, null);
            } else if (dependency2 instanceof WidgetRun) {
                applyGroup(((WidgetRun) dependency2).end, i, arrayList, null);
            }
        }
        if (i == 1) {
            Iterator it3 = ((VerticalWidgetRun) widgetRun).baseline.dependencies.iterator();
            while (it3.hasNext()) {
                Dependency dependency3 = (Dependency) it3.next();
                if (dependency3 instanceof DependencyNode) {
                    applyGroup((DependencyNode) dependency3, i, arrayList, null);
                }
            }
        }
    }

    public final void measure(int i, int i2, int i3, int i4, ConstraintWidget constraintWidget) {
        BasicMeasure$Measure basicMeasure$Measure = this.mMeasure;
        basicMeasure$Measure.horizontalBehavior = i;
        basicMeasure$Measure.verticalBehavior = i3;
        basicMeasure$Measure.horizontalDimension = i2;
        basicMeasure$Measure.verticalDimension = i4;
        this.mMeasurer.measure(constraintWidget, basicMeasure$Measure);
        constraintWidget.setWidth(basicMeasure$Measure.measuredWidth);
        constraintWidget.setHeight(basicMeasure$Measure.measuredHeight);
        constraintWidget.hasBaseline = basicMeasure$Measure.measuredHasBaseline;
        constraintWidget.setBaselineDistance(basicMeasure$Measure.measuredBaseline);
    }

    public final void measureWidgets() {
        boolean z;
        BaselineDimensionDependency baselineDimensionDependency;
        Iterator it = this.container.mChildren.iterator();
        while (it.hasNext()) {
            ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
            if (!constraintWidget.measured) {
                int[] iArr = constraintWidget.mListDimensionBehaviors;
                boolean z2 = false;
                int i = iArr[0];
                int i2 = iArr[1];
                int i3 = constraintWidget.mMatchConstraintDefaultWidth;
                int i4 = constraintWidget.mMatchConstraintDefaultHeight;
                if (i != 2 && (i != 3 || i3 != 1)) {
                    z = false;
                } else {
                    z = true;
                }
                if (i2 == 2 || (i2 == 3 && i4 == 1)) {
                    z2 = true;
                }
                DimensionDependency dimensionDependency = constraintWidget.horizontalRun.dimension;
                boolean z3 = dimensionDependency.resolved;
                DimensionDependency dimensionDependency2 = constraintWidget.verticalRun.dimension;
                boolean z4 = dimensionDependency2.resolved;
                boolean z5 = z;
                if (z3 && z4) {
                    measure(1, dimensionDependency.value, 1, dimensionDependency2.value, constraintWidget);
                    constraintWidget.measured = true;
                } else if (z3 && z2) {
                    measure(1, dimensionDependency.value, 2, dimensionDependency2.value, constraintWidget);
                    if (i2 == 3) {
                        constraintWidget.verticalRun.dimension.wrapValue = constraintWidget.getHeight();
                    } else {
                        constraintWidget.verticalRun.dimension.resolve(constraintWidget.getHeight());
                        constraintWidget.measured = true;
                    }
                } else if (z4 && z5) {
                    measure(2, dimensionDependency.value, 1, dimensionDependency2.value, constraintWidget);
                    if (i == 3) {
                        constraintWidget.horizontalRun.dimension.wrapValue = constraintWidget.getWidth();
                    } else {
                        constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                        constraintWidget.measured = true;
                    }
                }
                if (constraintWidget.measured && (baselineDimensionDependency = constraintWidget.verticalRun.baselineDimension) != null) {
                    baselineDimensionDependency.resolve(constraintWidget.mBaselineDistance);
                }
            }
        }
    }
}
