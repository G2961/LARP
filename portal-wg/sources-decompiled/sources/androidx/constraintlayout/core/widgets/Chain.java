package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.ArrayRow;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import java.util.ArrayList;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class Chain {
    public static final boolean[] flags = new boolean[3];

    /* JADX WARN: Code restructure failed: missing block: B:163:0x0290, code lost:
    
        if (r7.mOwner == r6) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0112, code lost:
    
        if (r4.mOwner == r12) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:265:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, ArrayList arrayList, int i) {
        int i2;
        ChainHead[] chainHeadArr;
        int i3;
        int i4;
        ConstraintAnchor[] constraintAnchorArr;
        boolean z;
        ConstraintWidget constraintWidget;
        float f;
        boolean z2;
        boolean z3;
        int i5;
        ConstraintWidget constraintWidget2;
        LinearSystem linearSystem2;
        ConstraintWidget constraintWidget3;
        SolverVariable solverVariable;
        ConstraintAnchor constraintAnchor;
        SolverVariable solverVariable2;
        ConstraintWidget constraintWidget4;
        int i6;
        ConstraintAnchor constraintAnchor2;
        SolverVariable solverVariable3;
        ConstraintWidget constraintWidget5;
        ConstraintAnchor[] constraintAnchorArr2;
        ConstraintWidget constraintWidget6;
        int i7;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor[] constraintAnchorArr3;
        int i8;
        ConstraintAnchor constraintAnchor4;
        SolverVariable solverVariable4;
        SolverVariable solverVariable5;
        float f2;
        int size;
        ArrayList arrayList2;
        int i9;
        ConstraintWidget constraintWidget7;
        int i10;
        float f3;
        int i11;
        float f4;
        ConstraintWidget constraintWidget8;
        int i12;
        boolean z4;
        int i13;
        int i14;
        ConstraintWidget constraintWidget9;
        ConstraintAnchor constraintAnchor5;
        ConstraintWidget constraintWidget10;
        ConstraintWidgetContainer constraintWidgetContainer2 = constraintWidgetContainer;
        LinearSystem linearSystem3 = linearSystem;
        ArrayList arrayList3 = arrayList;
        if (i == 0) {
            i2 = constraintWidgetContainer2.mHorizontalChainsSize;
            chainHeadArr = constraintWidgetContainer2.mHorizontalChainsArray;
            i3 = 0;
        } else {
            i2 = constraintWidgetContainer2.mVerticalChainsSize;
            chainHeadArr = constraintWidgetContainer2.mVerticalChainsArray;
            i3 = 2;
        }
        int i15 = i2;
        ChainHead[] chainHeadArr2 = chainHeadArr;
        int i16 = 0;
        while (i16 < i15) {
            ChainHead chainHead = chainHeadArr2[i16];
            boolean z5 = chainHead.mDefined;
            ConstraintWidget constraintWidget11 = chainHead.mFirst;
            ConstraintAnchor[] constraintAnchorArr4 = constraintWidget11.mListAnchors;
            int i17 = 3;
            int i18 = 8;
            float f5 = 0.0f;
            if (z5) {
                i4 = i16;
            } else {
                int i19 = chainHead.mOrientation;
                int i20 = i19 * 2;
                ConstraintWidget constraintWidget12 = constraintWidget11;
                ConstraintWidget constraintWidget13 = constraintWidget12;
                boolean z6 = false;
                while (!z6) {
                    chainHead.mWidgetsCount++;
                    ConstraintWidget[] constraintWidgetArr = constraintWidget12.mNextChainWidget;
                    ConstraintAnchor[] constraintAnchorArr5 = constraintWidget12.mListAnchors;
                    constraintWidgetArr[i19] = null;
                    constraintWidget12.mListNextMatchConstraintsWidget[i19] = null;
                    if (constraintWidget12.mVisibility != i18) {
                        constraintWidget12.getDimensionBehaviour(i19);
                        constraintAnchorArr5[i20].getMargin();
                        int i21 = i20 + 1;
                        constraintAnchorArr5[i21].getMargin();
                        constraintAnchorArr5[i20].getMargin();
                        constraintAnchorArr5[i21].getMargin();
                        if (chainHead.mFirstVisibleWidget == null) {
                            chainHead.mFirstVisibleWidget = constraintWidget12;
                        }
                        chainHead.mLastVisibleWidget = constraintWidget12;
                        int i22 = constraintWidget12.mListDimensionBehaviors[i19];
                        if (i22 == i17) {
                            int i23 = constraintWidget12.mResolvedMatchConstraintDefault[i19];
                            if (i23 == 0 || i23 == i17 || i23 == 2) {
                                chainHead.mWidgetsMatchCount++;
                                float f6 = constraintWidget12.mWeight[i19];
                                if (f6 > 0.0f) {
                                    i13 = i16;
                                    chainHead.mTotalWeight += f6;
                                } else {
                                    i13 = i16;
                                }
                                i14 = i19;
                                if (constraintWidget12.mVisibility != 8 && i22 == 3 && (i23 == 0 || i23 == 3)) {
                                    if (f6 < 0.0f) {
                                        chainHead.mHasUndefinedWeights = true;
                                    } else {
                                        chainHead.mHasDefinedWeights = true;
                                    }
                                    if (chainHead.mWeightedMatchConstraintsWidgets == null) {
                                        chainHead.mWeightedMatchConstraintsWidgets = new ArrayList();
                                    }
                                    chainHead.mWeightedMatchConstraintsWidgets.add(constraintWidget12);
                                }
                                if (chainHead.mFirstMatchConstraintWidget == null) {
                                    chainHead.mFirstMatchConstraintWidget = constraintWidget12;
                                }
                                ConstraintWidget constraintWidget14 = chainHead.mLastMatchConstraintWidget;
                                if (constraintWidget14 != null) {
                                    constraintWidget14.mListNextMatchConstraintsWidget[i14] = constraintWidget12;
                                }
                                chainHead.mLastMatchConstraintWidget = constraintWidget12;
                            } else {
                                i13 = i16;
                                i14 = i19;
                            }
                            if (i14 == 0) {
                                if (constraintWidget12.mMatchConstraintDefaultWidth == 0 && constraintWidget12.mMatchConstraintMinWidth == 0) {
                                    int i24 = constraintWidget12.mMatchConstraintMaxWidth;
                                }
                            } else if (constraintWidget12.mMatchConstraintDefaultHeight == 0 && constraintWidget12.mMatchConstraintMinHeight == 0) {
                                int i25 = constraintWidget12.mMatchConstraintMaxHeight;
                            }
                            constraintWidget9 = constraintWidget13;
                            if (constraintWidget9 != constraintWidget12) {
                                constraintWidget9.mNextChainWidget[i14] = constraintWidget12;
                            }
                            constraintAnchor5 = constraintAnchorArr5[i20 + 1].mTarget;
                            if (constraintAnchor5 != null) {
                                constraintWidget10 = constraintAnchor5.mOwner;
                                ConstraintAnchor constraintAnchor6 = constraintWidget10.mListAnchors[i20].mTarget;
                                if (constraintAnchor6 != null) {
                                }
                            }
                            constraintWidget10 = null;
                            if (constraintWidget10 != null) {
                                constraintWidget10 = constraintWidget12;
                                z6 = true;
                            }
                            constraintWidget13 = constraintWidget12;
                            i19 = i14;
                            i17 = 3;
                            i18 = 8;
                            constraintWidget12 = constraintWidget10;
                            i16 = i13;
                        }
                    }
                    i13 = i16;
                    i14 = i19;
                    constraintWidget9 = constraintWidget13;
                    if (constraintWidget9 != constraintWidget12) {
                    }
                    constraintAnchor5 = constraintAnchorArr5[i20 + 1].mTarget;
                    if (constraintAnchor5 != null) {
                    }
                    constraintWidget10 = null;
                    if (constraintWidget10 != null) {
                    }
                    constraintWidget13 = constraintWidget12;
                    i19 = i14;
                    i17 = 3;
                    i18 = 8;
                    constraintWidget12 = constraintWidget10;
                    i16 = i13;
                }
                i4 = i16;
                int i26 = i19;
                ConstraintWidget constraintWidget15 = chainHead.mFirstVisibleWidget;
                if (constraintWidget15 != null) {
                    constraintWidget15.mListAnchors[i20].getMargin();
                }
                ConstraintWidget constraintWidget16 = chainHead.mLastVisibleWidget;
                if (constraintWidget16 != null) {
                    constraintWidget16.mListAnchors[i20 + 1].getMargin();
                }
                chainHead.mLast = constraintWidget12;
                if (i26 == 0 && chainHead.mIsRtl) {
                    chainHead.mHead = constraintWidget12;
                } else {
                    chainHead.mHead = constraintWidget11;
                }
                chainHead.mHasComplexMatchWeights = chainHead.mHasDefinedWeights && chainHead.mHasUndefinedWeights;
            }
            chainHead.mDefined = true;
            if (arrayList3 == null || arrayList3.contains(constraintWidget11)) {
                ConstraintWidget constraintWidget17 = chainHead.mLast;
                ConstraintWidget constraintWidget18 = chainHead.mFirstVisibleWidget;
                ConstraintWidget constraintWidget19 = chainHead.mLastVisibleWidget;
                ConstraintWidget constraintWidget20 = chainHead.mHead;
                float f7 = chainHead.mTotalWeight;
                int[] iArr = constraintWidgetContainer2.mListDimensionBehaviors;
                ConstraintAnchor[] constraintAnchorArr6 = constraintWidgetContainer2.mListAnchors;
                boolean z7 = iArr[i] == 2;
                if (i == 0) {
                    int i27 = constraintWidget20.mHorizontalChainStyle;
                    boolean z8 = i27 == 0;
                    constraintAnchorArr = constraintAnchorArr4;
                    boolean z9 = i27 == 1;
                    z = i27 == 2;
                    constraintWidget = constraintWidget11;
                    f = f7;
                    z3 = z9;
                    z2 = z8;
                } else {
                    constraintAnchorArr = constraintAnchorArr4;
                    int i28 = constraintWidget20.mVerticalChainStyle;
                    boolean z10 = i28 == 0;
                    boolean z11 = i28 == 1;
                    z = i28 == 2;
                    constraintWidget = constraintWidget11;
                    f = f7;
                    z2 = z10;
                    z3 = z11;
                }
                boolean z12 = false;
                while (!z12) {
                    ConstraintAnchor[] constraintAnchorArr7 = constraintWidget.mListAnchors;
                    int[] iArr2 = constraintWidget.mListDimensionBehaviors;
                    ConstraintAnchor constraintAnchor7 = constraintAnchorArr7[i3];
                    int i29 = z ? 1 : 4;
                    int margin = constraintAnchor7.getMargin();
                    boolean z13 = z7;
                    boolean z14 = z;
                    boolean z15 = iArr2[i] == 3 && constraintWidget.mResolvedMatchConstraintDefault[i] == 0;
                    ConstraintAnchor constraintAnchor8 = constraintAnchor7.mTarget;
                    if (constraintAnchor8 != null && constraintWidget != constraintWidget11) {
                        margin = constraintAnchor8.getMargin() + margin;
                    }
                    int i30 = margin;
                    if (z14 && constraintWidget != constraintWidget11 && constraintWidget != constraintWidget18) {
                        i29 = 8;
                    }
                    ConstraintWidget constraintWidget21 = constraintWidget11;
                    ConstraintAnchor constraintAnchor9 = constraintAnchor7.mTarget;
                    if (constraintAnchor9 != null) {
                        if (constraintWidget == constraintWidget18) {
                            z4 = z15;
                            linearSystem3.addGreaterThan(constraintAnchor7.mSolverVariable, constraintAnchor9.mSolverVariable, i30, 6);
                        } else {
                            z4 = z15;
                            linearSystem3.addGreaterThan(constraintAnchor7.mSolverVariable, constraintAnchor9.mSolverVariable, i30, 8);
                        }
                        if (z4 && !z14) {
                            i29 = 5;
                        }
                        linearSystem3.addEquality(constraintAnchor7.mSolverVariable, constraintAnchor7.mTarget.mSolverVariable, i30, (constraintWidget == constraintWidget18 && z14 && constraintWidget.mIsInBarrier[i]) ? 5 : i29);
                    }
                    if (z13) {
                        if (constraintWidget.mVisibility == 8 || iArr2[i] != 3) {
                            i12 = 0;
                        } else {
                            i12 = 0;
                            linearSystem3.addGreaterThan(constraintAnchorArr7[i3 + 1].mSolverVariable, constraintAnchorArr7[i3].mSolverVariable, 0, 5);
                        }
                        linearSystem3.addGreaterThan(constraintAnchorArr7[i3].mSolverVariable, constraintAnchorArr6[i3].mSolverVariable, i12, 8);
                    }
                    ConstraintAnchor constraintAnchor10 = constraintAnchorArr7[i3 + 1].mTarget;
                    if (constraintAnchor10 != null) {
                        constraintWidget8 = constraintAnchor10.mOwner;
                        ConstraintAnchor constraintAnchor11 = constraintWidget8.mListAnchors[i3].mTarget;
                        if (constraintAnchor11 != null) {
                        }
                    }
                    constraintWidget8 = null;
                    if (constraintWidget8 != null) {
                        constraintWidget = constraintWidget8;
                    } else {
                        z12 = true;
                    }
                    constraintWidget11 = constraintWidget21;
                    z7 = z13;
                    z = z14;
                }
                boolean z16 = z7;
                boolean z17 = z;
                if (constraintWidget19 != null) {
                    int i31 = i3 + 1;
                    if (constraintWidget17.mListAnchors[i31].mTarget != null) {
                        ConstraintAnchor constraintAnchor12 = constraintWidget19.mListAnchors[i31];
                        if (constraintWidget19.mListDimensionBehaviors[i] == 3 && constraintWidget19.mResolvedMatchConstraintDefault[i] == 0 && !z17) {
                            ConstraintAnchor constraintAnchor13 = constraintAnchor12.mTarget;
                            if (constraintAnchor13.mOwner == constraintWidgetContainer2) {
                                linearSystem3.addEquality(constraintAnchor12.mSolverVariable, constraintAnchor13.mSolverVariable, -constraintAnchor12.getMargin(), 5);
                                linearSystem3.addLowerThan(constraintAnchor12.mSolverVariable, constraintWidget17.mListAnchors[i31].mTarget.mSolverVariable, -constraintAnchor12.getMargin(), 6);
                            }
                        }
                        if (z17) {
                            ConstraintAnchor constraintAnchor14 = constraintAnchor12.mTarget;
                            if (constraintAnchor14.mOwner == constraintWidgetContainer2) {
                                linearSystem3.addEquality(constraintAnchor12.mSolverVariable, constraintAnchor14.mSolverVariable, -constraintAnchor12.getMargin(), 4);
                            }
                        }
                        linearSystem3.addLowerThan(constraintAnchor12.mSolverVariable, constraintWidget17.mListAnchors[i31].mTarget.mSolverVariable, -constraintAnchor12.getMargin(), 6);
                    }
                }
                if (z16) {
                    int i32 = i3 + 1;
                    SolverVariable solverVariable6 = constraintAnchorArr6[i32].mSolverVariable;
                    ConstraintAnchor constraintAnchor15 = constraintWidget17.mListAnchors[i32];
                    linearSystem3.addGreaterThan(solverVariable6, constraintAnchor15.mSolverVariable, constraintAnchor15.getMargin(), 8);
                }
                ArrayList arrayList4 = chainHead.mWeightedMatchConstraintsWidgets;
                if (arrayList4 != null && (size = arrayList4.size()) > 1) {
                    if (chainHead.mHasUndefinedWeights && !chainHead.mHasComplexMatchWeights) {
                        f = chainHead.mWidgetsMatchCount;
                    }
                    ConstraintWidget constraintWidget22 = null;
                    float f8 = 0.0f;
                    int i33 = 0;
                    while (i33 < size) {
                        ConstraintWidget constraintWidget23 = (ConstraintWidget) arrayList4.get(i33);
                        float[] fArr = constraintWidget23.mWeight;
                        ConstraintAnchor[] constraintAnchorArr8 = constraintWidget23.mListAnchors;
                        float f9 = fArr[i];
                        if (f9 < f5) {
                            if (chainHead.mHasComplexMatchWeights) {
                                arrayList2 = arrayList4;
                                i9 = size;
                                linearSystem3.addEquality(constraintAnchorArr8[i3 + 1].mSolverVariable, constraintAnchorArr8[i3].mSolverVariable, 0, 4);
                                f4 = f8;
                                i10 = i33;
                                f3 = f5;
                                f8 = f4;
                                i11 = i15;
                                i33 = i10 + 1;
                                i15 = i11;
                                arrayList4 = arrayList2;
                                size = i9;
                                f5 = f3;
                            } else {
                                f9 = 1.0f;
                            }
                        }
                        arrayList2 = arrayList4;
                        i9 = size;
                        if (f9 == f5) {
                            f4 = f8;
                            linearSystem3.addEquality(constraintAnchorArr8[i3 + 1].mSolverVariable, constraintAnchorArr8[i3].mSolverVariable, 0, 8);
                            i10 = i33;
                            f3 = f5;
                            f8 = f4;
                            i11 = i15;
                            i33 = i10 + 1;
                            i15 = i11;
                            arrayList4 = arrayList2;
                            size = i9;
                            f5 = f3;
                        } else {
                            float f10 = f8;
                            if (constraintWidget22 != null) {
                                ConstraintAnchor[] constraintAnchorArr9 = constraintWidget22.mListAnchors;
                                SolverVariable solverVariable7 = constraintAnchorArr9[i3].mSolverVariable;
                                int i34 = i3 + 1;
                                SolverVariable solverVariable8 = constraintAnchorArr9[i34].mSolverVariable;
                                SolverVariable solverVariable9 = constraintAnchorArr8[i3].mSolverVariable;
                                SolverVariable solverVariable10 = constraintAnchorArr8[i34].mSolverVariable;
                                ArrayRow createRow = linearSystem3.createRow();
                                constraintWidget7 = constraintWidget23;
                                float f11 = f5;
                                createRow.constantValue = f11;
                                f3 = f11;
                                if (f == f11 || f10 == f9) {
                                    i10 = i33;
                                    i11 = i15;
                                    createRow.variables.put(solverVariable7, 1.0f);
                                    createRow.variables.put(solverVariable8, -1.0f);
                                    createRow.variables.put(solverVariable10, 1.0f);
                                    createRow.variables.put(solverVariable9, -1.0f);
                                } else {
                                    if (f10 == f3) {
                                        createRow.variables.put(solverVariable7, 1.0f);
                                        createRow.variables.put(solverVariable8, -1.0f);
                                    } else if (f9 == f5) {
                                        createRow.variables.put(solverVariable9, 1.0f);
                                        createRow.variables.put(solverVariable10, -1.0f);
                                    } else {
                                        i10 = i33;
                                        float f12 = (f10 / f) / (f9 / f);
                                        i11 = i15;
                                        createRow.variables.put(solverVariable7, 1.0f);
                                        createRow.variables.put(solverVariable8, -1.0f);
                                        createRow.variables.put(solverVariable10, f12);
                                        createRow.variables.put(solverVariable9, -f12);
                                    }
                                    i10 = i33;
                                    i11 = i15;
                                }
                                linearSystem3.addConstraint(createRow);
                            } else {
                                constraintWidget7 = constraintWidget23;
                                i10 = i33;
                                f3 = f5;
                                i11 = i15;
                            }
                            f8 = f9;
                            constraintWidget22 = constraintWidget7;
                            i33 = i10 + 1;
                            i15 = i11;
                            arrayList4 = arrayList2;
                            size = i9;
                            f5 = f3;
                        }
                    }
                }
                i5 = i15;
                if (constraintWidget18 == null || !(constraintWidget18 == constraintWidget19 || z17)) {
                    constraintWidget2 = constraintWidget19;
                    if (!z2 || constraintWidget18 == null) {
                        ConstraintAnchor[] constraintAnchorArr10 = constraintAnchorArr;
                        int i35 = 8;
                        if (z3 && constraintWidget18 != null) {
                            int i36 = chainHead.mWidgetsMatchCount;
                            boolean z18 = i36 > 0 && chainHead.mWidgetsCount == i36;
                            ConstraintWidget constraintWidget24 = constraintWidget18;
                            ConstraintWidget constraintWidget25 = constraintWidget24;
                            while (constraintWidget25 != null) {
                                ConstraintAnchor[] constraintAnchorArr11 = constraintWidget25.mListAnchors;
                                ConstraintWidget constraintWidget26 = constraintWidget25.mNextChainWidget[i];
                                while (constraintWidget26 != null && constraintWidget26.mVisibility == i35) {
                                    constraintWidget26 = constraintWidget26.mNextChainWidget[i];
                                }
                                if (constraintWidget25 == constraintWidget18 || constraintWidget25 == constraintWidget2 || constraintWidget26 == null) {
                                    constraintWidget3 = constraintWidget24;
                                } else {
                                    if (constraintWidget26 == constraintWidget2) {
                                        constraintWidget26 = null;
                                    }
                                    ConstraintAnchor constraintAnchor16 = constraintAnchorArr11[i3];
                                    SolverVariable solverVariable11 = constraintAnchor16.mSolverVariable;
                                    int i37 = i3 + 1;
                                    SolverVariable solverVariable12 = constraintWidget24.mListAnchors[i37].mSolverVariable;
                                    int margin2 = constraintAnchor16.getMargin();
                                    int margin3 = constraintAnchorArr11[i37].getMargin();
                                    if (constraintWidget26 != null) {
                                        constraintAnchor = constraintWidget26.mListAnchors[i3];
                                        solverVariable2 = constraintAnchor.mSolverVariable;
                                        ConstraintAnchor constraintAnchor17 = constraintAnchor.mTarget;
                                        solverVariable = constraintAnchor17 != null ? constraintAnchor17.mSolverVariable : null;
                                    } else {
                                        ConstraintAnchor constraintAnchor18 = constraintWidget2.mListAnchors[i3];
                                        SolverVariable solverVariable13 = constraintAnchor18 != null ? constraintAnchor18.mSolverVariable : null;
                                        solverVariable = constraintAnchorArr11[i37].mSolverVariable;
                                        constraintAnchor = constraintAnchor18;
                                        solverVariable2 = solverVariable13;
                                    }
                                    if (constraintAnchor != null) {
                                        margin3 += constraintAnchor.getMargin();
                                    }
                                    int margin4 = margin2 + constraintWidget24.mListAnchors[i37].getMargin();
                                    ConstraintWidget constraintWidget27 = constraintWidget26;
                                    SolverVariable solverVariable14 = solverVariable2;
                                    int i38 = z18 ? 8 : 4;
                                    if (solverVariable11 == null || solverVariable12 == null || solverVariable14 == null || solverVariable == null) {
                                        constraintWidget3 = constraintWidget24;
                                        constraintWidget4 = constraintWidget27;
                                    } else {
                                        constraintWidget4 = constraintWidget27;
                                        SolverVariable solverVariable15 = solverVariable;
                                        constraintWidget3 = constraintWidget24;
                                        linearSystem.addCentering(solverVariable11, solverVariable12, margin4, 0.5f, solverVariable14, solverVariable15, margin3, i38);
                                    }
                                    constraintWidget26 = constraintWidget4;
                                }
                                if (constraintWidget25.mVisibility != 8) {
                                    constraintWidget3 = constraintWidget25;
                                }
                                constraintWidget25 = constraintWidget26;
                                constraintWidget24 = constraintWidget3;
                                i35 = 8;
                            }
                            linearSystem2 = linearSystem;
                            ConstraintAnchor constraintAnchor19 = constraintWidget18.mListAnchors[i3];
                            ConstraintAnchor constraintAnchor20 = constraintAnchorArr10[i3].mTarget;
                            int i39 = i3 + 1;
                            ConstraintAnchor constraintAnchor21 = constraintWidget2.mListAnchors[i39];
                            ConstraintAnchor constraintAnchor22 = constraintWidget17.mListAnchors[i39].mTarget;
                            if (constraintAnchor20 != null) {
                                if (constraintWidget18 != constraintWidget2) {
                                    linearSystem2.addEquality(constraintAnchor19.mSolverVariable, constraintAnchor20.mSolverVariable, constraintAnchor19.getMargin(), 5);
                                } else if (constraintAnchor22 != null) {
                                    linearSystem2.addCentering(constraintAnchor19.mSolverVariable, constraintAnchor20.mSolverVariable, constraintAnchor19.getMargin(), 0.5f, constraintAnchor21.mSolverVariable, constraintAnchor22.mSolverVariable, constraintAnchor21.getMargin(), 5);
                                }
                            }
                            if (constraintAnchor22 != null && constraintWidget18 != constraintWidget2) {
                                linearSystem2.addEquality(constraintAnchor21.mSolverVariable, constraintAnchor22.mSolverVariable, -constraintAnchor21.getMargin(), 5);
                            }
                            if ((!z2 || z3) && constraintWidget18 != null && constraintWidget18 != constraintWidget2) {
                                ConstraintAnchor[] constraintAnchorArr12 = constraintWidget18.mListAnchors;
                                constraintAnchor3 = constraintAnchorArr12[i3];
                                if (constraintWidget2 == null) {
                                    constraintWidget2 = constraintWidget18;
                                }
                                constraintAnchorArr3 = constraintWidget2.mListAnchors;
                                i8 = i3 + 1;
                                constraintAnchor4 = constraintAnchorArr3[i8];
                                ConstraintAnchor constraintAnchor23 = constraintAnchor3.mTarget;
                                solverVariable4 = constraintAnchor23 == null ? constraintAnchor23.mSolverVariable : null;
                                ConstraintAnchor constraintAnchor24 = constraintAnchor4.mTarget;
                                solverVariable5 = constraintAnchor24 == null ? constraintAnchor24.mSolverVariable : null;
                                if (constraintWidget17 != constraintWidget2) {
                                    ConstraintAnchor constraintAnchor25 = constraintWidget17.mListAnchors[i8].mTarget;
                                    solverVariable5 = constraintAnchor25 != null ? constraintAnchor25.mSolverVariable : null;
                                }
                                if (constraintWidget18 == constraintWidget2) {
                                    constraintAnchor4 = constraintAnchorArr12[i8];
                                }
                                if (solverVariable4 != null && solverVariable5 != null) {
                                    linearSystem2.addCentering(constraintAnchor3.mSolverVariable, solverVariable4, constraintAnchor3.getMargin(), 0.5f, solverVariable5, constraintAnchor4.mSolverVariable, constraintAnchorArr3[i8].getMargin(), 5);
                                }
                            }
                        }
                    } else {
                        int i40 = chainHead.mWidgetsMatchCount;
                        boolean z19 = i40 > 0 && chainHead.mWidgetsCount == i40;
                        ConstraintWidget constraintWidget28 = constraintWidget18;
                        ConstraintWidget constraintWidget29 = constraintWidget28;
                        while (constraintWidget28 != null) {
                            ConstraintAnchor[] constraintAnchorArr13 = constraintWidget28.mListAnchors;
                            ConstraintWidget constraintWidget30 = constraintWidget28.mNextChainWidget[i];
                            while (true) {
                                if (constraintWidget30 == null) {
                                    i6 = 8;
                                    break;
                                }
                                i6 = 8;
                                if (constraintWidget30.mVisibility != 8) {
                                    break;
                                } else {
                                    constraintWidget30 = constraintWidget30.mNextChainWidget[i];
                                }
                            }
                            if (constraintWidget30 != null || constraintWidget28 == constraintWidget2) {
                                ConstraintAnchor constraintAnchor26 = constraintAnchorArr13[i3];
                                SolverVariable solverVariable16 = constraintAnchor26.mSolverVariable;
                                ConstraintAnchor constraintAnchor27 = constraintAnchor26.mTarget;
                                SolverVariable solverVariable17 = constraintAnchor27 != null ? constraintAnchor27.mSolverVariable : null;
                                if (constraintWidget29 != constraintWidget28) {
                                    solverVariable17 = constraintWidget29.mListAnchors[i3 + 1].mSolverVariable;
                                } else if (constraintWidget28 == constraintWidget18) {
                                    ConstraintAnchor constraintAnchor28 = constraintAnchorArr[i3].mTarget;
                                    solverVariable17 = constraintAnchor28 != null ? constraintAnchor28.mSolverVariable : null;
                                }
                                int margin5 = constraintAnchor26.getMargin();
                                int i41 = i3 + 1;
                                int margin6 = constraintAnchorArr13[i41].getMargin();
                                if (constraintWidget30 != null) {
                                    constraintAnchor2 = constraintWidget30.mListAnchors[i3];
                                    solverVariable3 = constraintAnchor2.mSolverVariable;
                                } else {
                                    constraintAnchor2 = constraintWidget17.mListAnchors[i41].mTarget;
                                    solverVariable3 = constraintAnchor2 != null ? constraintAnchor2.mSolverVariable : null;
                                }
                                SolverVariable solverVariable18 = constraintAnchorArr13[i41].mSolverVariable;
                                if (constraintAnchor2 != null) {
                                    margin6 += constraintAnchor2.getMargin();
                                }
                                int margin7 = constraintWidget29.mListAnchors[i41].getMargin() + margin5;
                                if (solverVariable16 == null || solverVariable17 == null || solverVariable3 == null || solverVariable18 == null) {
                                    constraintWidget5 = constraintWidget30;
                                    constraintAnchorArr2 = constraintAnchorArr;
                                    constraintWidget6 = constraintWidget29;
                                    i7 = 8;
                                } else {
                                    if (constraintWidget28 == constraintWidget18) {
                                        margin7 = constraintWidget18.mListAnchors[i3].getMargin();
                                    }
                                    if (constraintWidget28 == constraintWidget2) {
                                        margin6 = constraintWidget2.mListAnchors[i41].getMargin();
                                    }
                                    constraintWidget5 = constraintWidget30;
                                    constraintAnchorArr2 = constraintAnchorArr;
                                    constraintWidget6 = constraintWidget29;
                                    i7 = 8;
                                    linearSystem.addCentering(solverVariable16, solverVariable17, margin7, 0.5f, solverVariable3, solverVariable18, margin6, z19 ? 8 : 5);
                                }
                            } else {
                                constraintWidget5 = constraintWidget30;
                                constraintAnchorArr2 = constraintAnchorArr;
                                constraintWidget6 = constraintWidget29;
                                i7 = i6;
                            }
                            if (constraintWidget28.mVisibility != i7) {
                                constraintWidget6 = constraintWidget28;
                            }
                            constraintWidget28 = constraintWidget5;
                            constraintWidget29 = constraintWidget6;
                            constraintAnchorArr = constraintAnchorArr2;
                        }
                    }
                } else {
                    ConstraintAnchor constraintAnchor29 = constraintAnchorArr[i3];
                    int i42 = i3 + 1;
                    ConstraintAnchor constraintAnchor30 = constraintWidget17.mListAnchors[i42];
                    ConstraintAnchor constraintAnchor31 = constraintAnchor29.mTarget;
                    SolverVariable solverVariable19 = constraintAnchor31 != null ? constraintAnchor31.mSolverVariable : null;
                    ConstraintAnchor constraintAnchor32 = constraintAnchor30.mTarget;
                    SolverVariable solverVariable20 = constraintAnchor32 != null ? constraintAnchor32.mSolverVariable : null;
                    ConstraintAnchor constraintAnchor33 = constraintWidget18.mListAnchors[i3];
                    if (constraintWidget19 != null) {
                        constraintAnchor30 = constraintWidget19.mListAnchors[i42];
                    }
                    if (solverVariable19 == null || solverVariable20 == null) {
                        constraintWidget2 = constraintWidget19;
                    } else {
                        if (i == 0) {
                            f2 = constraintWidget20.mHorizontalBiasPercent;
                        } else {
                            f2 = constraintWidget20.mVerticalBiasPercent;
                        }
                        float f13 = f2;
                        int margin8 = constraintAnchor33.getMargin();
                        int margin9 = constraintAnchor30.getMargin();
                        SolverVariable solverVariable21 = constraintAnchor33.mSolverVariable;
                        SolverVariable solverVariable22 = constraintAnchor30.mSolverVariable;
                        SolverVariable solverVariable23 = solverVariable19;
                        constraintWidget2 = constraintWidget19;
                        linearSystem3.addCentering(solverVariable21, solverVariable23, margin8, f13, solverVariable20, solverVariable22, margin9, 7);
                    }
                }
                linearSystem2 = linearSystem;
                if (!z2) {
                }
                ConstraintAnchor[] constraintAnchorArr122 = constraintWidget18.mListAnchors;
                constraintAnchor3 = constraintAnchorArr122[i3];
                if (constraintWidget2 == null) {
                }
                constraintAnchorArr3 = constraintWidget2.mListAnchors;
                i8 = i3 + 1;
                constraintAnchor4 = constraintAnchorArr3[i8];
                ConstraintAnchor constraintAnchor232 = constraintAnchor3.mTarget;
                if (constraintAnchor232 == null) {
                }
                ConstraintAnchor constraintAnchor242 = constraintAnchor4.mTarget;
                if (constraintAnchor242 == null) {
                }
                if (constraintWidget17 != constraintWidget2) {
                }
                if (constraintWidget18 == constraintWidget2) {
                }
                if (solverVariable4 != null) {
                    linearSystem2.addCentering(constraintAnchor3.mSolverVariable, solverVariable4, constraintAnchor3.getMargin(), 0.5f, solverVariable5, constraintAnchor4.mSolverVariable, constraintAnchorArr3[i8].getMargin(), 5);
                }
            } else {
                i5 = i15;
            }
            i16 = i4 + 1;
            constraintWidgetContainer2 = constraintWidgetContainer;
            linearSystem3 = linearSystem;
            arrayList3 = arrayList;
            i15 = i5;
        }
    }

    public static void checkMatchParent(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, ConstraintWidget constraintWidget) {
        constraintWidget.mHorizontalResolution = -1;
        ConstraintAnchor constraintAnchor = constraintWidget.mBaseline;
        int[] iArr = constraintWidget.mListDimensionBehaviors;
        ConstraintAnchor constraintAnchor2 = constraintWidget.mBottom;
        ConstraintAnchor constraintAnchor3 = constraintWidget.mTop;
        ConstraintAnchor constraintAnchor4 = constraintWidget.mRight;
        ConstraintAnchor constraintAnchor5 = constraintWidget.mLeft;
        constraintWidget.mVerticalResolution = -1;
        int[] iArr2 = constraintWidgetContainer.mListDimensionBehaviors;
        if (iArr2[0] != 2 && iArr[0] == 4) {
            int i = constraintAnchor5.mMargin;
            int width = constraintWidgetContainer.getWidth() - constraintAnchor4.mMargin;
            constraintAnchor5.mSolverVariable = linearSystem.createObjectVariable(constraintAnchor5);
            constraintAnchor4.mSolverVariable = linearSystem.createObjectVariable(constraintAnchor4);
            linearSystem.addEquality(constraintAnchor5.mSolverVariable, i);
            linearSystem.addEquality(constraintAnchor4.mSolverVariable, width);
            constraintWidget.mHorizontalResolution = 2;
            constraintWidget.mX = i;
            int i2 = width - i;
            constraintWidget.mWidth = i2;
            int i3 = constraintWidget.mMinWidth;
            if (i2 < i3) {
                constraintWidget.mWidth = i3;
            }
        }
        if (iArr2[1] != 2 && iArr[1] == 4) {
            int i4 = constraintAnchor3.mMargin;
            int height = constraintWidgetContainer.getHeight() - constraintAnchor2.mMargin;
            constraintAnchor3.mSolverVariable = linearSystem.createObjectVariable(constraintAnchor3);
            constraintAnchor2.mSolverVariable = linearSystem.createObjectVariable(constraintAnchor2);
            linearSystem.addEquality(constraintAnchor3.mSolverVariable, i4);
            linearSystem.addEquality(constraintAnchor2.mSolverVariable, height);
            if (constraintWidget.mBaselineDistance > 0 || constraintWidget.mVisibility == 8) {
                SolverVariable createObjectVariable = linearSystem.createObjectVariable(constraintAnchor);
                constraintAnchor.mSolverVariable = createObjectVariable;
                linearSystem.addEquality(createObjectVariable, constraintWidget.mBaselineDistance + i4);
            }
            constraintWidget.mVerticalResolution = 2;
            constraintWidget.mY = i4;
            int i5 = height - i4;
            constraintWidget.mHeight = i5;
            int i6 = constraintWidget.mMinHeight;
            if (i5 < i6) {
                constraintWidget.mHeight = i6;
            }
        }
    }

    public static final boolean enabled(int i, int i2) {
        if ((i & i2) == i2) {
            return true;
        }
        return false;
    }
}
