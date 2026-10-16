package androidx.constraintlayout.core.widgets;

import android.view.View;
import androidx.constraintlayout.core.ArrayRow;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.SolverVariable$Type$EnumUnboxingSharedUtility;
import androidx.constraintlayout.core.widgets.analyzer.ChainRun;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import androidx.core.view.MenuHostHelper;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class ConstraintWidget {
    public boolean hasBaseline;
    public ChainRun horizontalChainRun;
    public int horizontalGroup;
    public boolean horizontalSolvingPass;
    public final ArrayList mAnchors;
    public final ConstraintAnchor mBaseline;
    public int mBaselineDistance;
    public final ConstraintAnchor mBottom;
    public final ConstraintAnchor mCenter;
    public final ConstraintAnchor mCenterX;
    public final ConstraintAnchor mCenterY;
    public float mCircleConstraintAngle;
    public View mCompanionWidget;
    public String mDebugName;
    public float mDimensionRatio;
    public int mDimensionRatioSide;
    public int mHeight;
    public float mHorizontalBiasPercent;
    public int mHorizontalChainStyle;
    public int mHorizontalResolution;
    public boolean mInVirtualLayout;
    public final boolean[] mIsInBarrier;
    public int mLastHorizontalMeasureSpec;
    public int mLastVerticalMeasureSpec;
    public final ConstraintAnchor mLeft;
    public final ConstraintAnchor[] mListAnchors;
    public final int[] mListDimensionBehaviors;
    public final ConstraintWidget[] mListNextMatchConstraintsWidget;
    public int mMatchConstraintDefaultHeight;
    public int mMatchConstraintDefaultWidth;
    public int mMatchConstraintMaxHeight;
    public int mMatchConstraintMaxWidth;
    public int mMatchConstraintMinHeight;
    public int mMatchConstraintMinWidth;
    public float mMatchConstraintPercentHeight;
    public float mMatchConstraintPercentWidth;
    public final int[] mMaxDimension;
    public int mMinHeight;
    public int mMinWidth;
    public final ConstraintWidget[] mNextChainWidget;
    public ConstraintWidget mParent;
    public float mResolvedDimensionRatio;
    public int mResolvedDimensionRatioSide;
    public final int[] mResolvedMatchConstraintDefault;
    public final ConstraintAnchor mRight;
    public final ConstraintAnchor mTop;
    public float mVerticalBiasPercent;
    public int mVerticalChainStyle;
    public int mVerticalResolution;
    public int mVisibility;
    public final float[] mWeight;
    public int mWidth;
    public int mWrapBehaviorInParent;
    public int mX;
    public int mY;
    public boolean resolvedHorizontal;
    public boolean resolvedVertical;
    public ChainRun verticalChainRun;
    public int verticalGroup;
    public boolean verticalSolvingPass;
    public boolean measured = false;
    public HorizontalWidgetRun horizontalRun = null;
    public VerticalWidgetRun verticalRun = null;
    public final boolean[] isTerminalWidget = {true, true};
    public boolean mMeasureRequested = true;
    public int mWidthOverride = -1;
    public int mHeightOverride = -1;

    public ConstraintWidget() {
        new HashMap();
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
        this.horizontalSolvingPass = false;
        this.verticalSolvingPass = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mWrapBehaviorInParent = 0;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = 0.0f;
        this.hasBaseline = false;
        this.mInVirtualLayout = false;
        this.mLastHorizontalMeasureSpec = 0;
        this.mLastVerticalMeasureSpec = 0;
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, 2);
        this.mLeft = constraintAnchor;
        ConstraintAnchor constraintAnchor2 = new ConstraintAnchor(this, 3);
        this.mTop = constraintAnchor2;
        ConstraintAnchor constraintAnchor3 = new ConstraintAnchor(this, 4);
        this.mRight = constraintAnchor3;
        ConstraintAnchor constraintAnchor4 = new ConstraintAnchor(this, 5);
        this.mBottom = constraintAnchor4;
        ConstraintAnchor constraintAnchor5 = new ConstraintAnchor(this, 6);
        this.mBaseline = constraintAnchor5;
        ConstraintAnchor constraintAnchor6 = new ConstraintAnchor(this, 8);
        this.mCenterX = constraintAnchor6;
        ConstraintAnchor constraintAnchor7 = new ConstraintAnchor(this, 9);
        this.mCenterY = constraintAnchor7;
        ConstraintAnchor constraintAnchor8 = new ConstraintAnchor(this, 7);
        this.mCenter = constraintAnchor8;
        this.mListAnchors = new ConstraintAnchor[]{constraintAnchor, constraintAnchor3, constraintAnchor2, constraintAnchor4, constraintAnchor5, constraintAnchor8};
        ArrayList arrayList = new ArrayList();
        this.mAnchors = arrayList;
        this.mIsInBarrier = new boolean[2];
        this.mListDimensionBehaviors = new int[]{1, 1};
        this.mParent = null;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mX = 0;
        this.mY = 0;
        this.mBaselineDistance = 0;
        this.mHorizontalBiasPercent = 0.5f;
        this.mVerticalBiasPercent = 0.5f;
        this.mVisibility = 0;
        this.mDebugName = null;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        arrayList.add(constraintAnchor);
        arrayList.add(constraintAnchor2);
        arrayList.add(constraintAnchor3);
        arrayList.add(constraintAnchor4);
        arrayList.add(constraintAnchor6);
        arrayList.add(constraintAnchor7);
        arrayList.add(constraintAnchor8);
        arrayList.add(constraintAnchor5);
    }

    public final void addChildrenToSolverByDependency(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, HashSet hashSet, int i, boolean z) {
        if (z) {
            if (hashSet.contains(this)) {
                Chain.checkMatchParent(constraintWidgetContainer, linearSystem, this);
                hashSet.remove(this);
                addToSolver(linearSystem, constraintWidgetContainer.optimizeFor(64));
            } else {
                return;
            }
        }
        if (i == 0) {
            HashSet hashSet2 = this.mLeft.mDependents;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((ConstraintAnchor) it.next()).mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i, true);
                }
            }
            HashSet hashSet3 = this.mRight.mDependents;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((ConstraintAnchor) it2.next()).mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet hashSet4 = this.mTop.mDependents;
        if (hashSet4 != null) {
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ((ConstraintAnchor) it3.next()).mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i, true);
            }
        }
        HashSet hashSet5 = this.mBottom.mDependents;
        if (hashSet5 != null) {
            Iterator it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                ((ConstraintAnchor) it4.next()).mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i, true);
            }
        }
        HashSet hashSet6 = this.mBaseline.mDependents;
        if (hashSet6 != null) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                ((ConstraintAnchor) it5.next()).mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i, true);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        if (r12 != 3) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x05d3, code lost:
    
        if (r58.mVisibility == r14) goto L374;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02b5  */
    /* JADX WARN: Type inference failed for: r17v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r18v25 */
    /* JADX WARN: Type inference failed for: r18v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r58v0, types: [androidx.constraintlayout.core.widgets.ConstraintWidget] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void addToSolver(LinearSystem linearSystem, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        ?? r17;
        int i;
        boolean z5;
        boolean z6;
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        boolean[] zArr;
        ConstraintAnchor constraintAnchor;
        boolean[] zArr2;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        boolean z7;
        boolean z8;
        boolean z9;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        boolean z10;
        int i8;
        boolean z11;
        float f;
        ConstraintAnchor constraintAnchor4;
        SolverVariable solverVariable;
        ConstraintAnchor constraintAnchor5;
        int i9;
        int i10;
        int i11;
        boolean z12;
        int i12;
        boolean z13;
        boolean z14;
        boolean z15;
        ConstraintAnchor constraintAnchor6;
        boolean z16;
        char c;
        boolean z17;
        int i13;
        int[] iArr2;
        ConstraintAnchor constraintAnchor7;
        SolverVariable solverVariable2;
        SolverVariable solverVariable3;
        ConstraintAnchor constraintAnchor8;
        int[] iArr3;
        SolverVariable solverVariable4;
        boolean z18;
        boolean z19;
        boolean z20;
        SolverVariable solverVariable5;
        ConstraintAnchor constraintAnchor9;
        SolverVariable solverVariable6;
        int i14;
        boolean[] zArr3;
        SolverVariable solverVariable7;
        SolverVariable solverVariable8;
        SolverVariable solverVariable9;
        int i15;
        int i16;
        boolean z21;
        int i17;
        SolverVariable solverVariable10;
        SolverVariable solverVariable11;
        int i18;
        int i19;
        SolverVariable solverVariable12;
        ?? r27;
        VerticalWidgetRun verticalWidgetRun;
        DependencyNode dependencyNode;
        ConstraintWidget constraintWidget3;
        boolean z22;
        ConstraintWidget constraintWidget4;
        SolverVariable solverVariable13;
        ConstraintWidget constraintWidget5;
        SolverVariable solverVariable14;
        HorizontalWidgetRun horizontalWidgetRun;
        DependencyNode dependencyNode2;
        int i20;
        int i21;
        int i22;
        boolean isInHorizontalChain;
        int i23;
        boolean isInVerticalChain;
        HorizontalWidgetRun horizontalWidgetRun2;
        VerticalWidgetRun verticalWidgetRun2;
        boolean z23;
        boolean z24;
        LinearSystem linearSystem2 = linearSystem;
        ConstraintAnchor constraintAnchor10 = this.mLeft;
        SolverVariable createObjectVariable = linearSystem2.createObjectVariable(constraintAnchor10);
        ConstraintAnchor constraintAnchor11 = this.mRight;
        SolverVariable createObjectVariable2 = linearSystem2.createObjectVariable(constraintAnchor11);
        ConstraintAnchor constraintAnchor12 = this.mTop;
        SolverVariable createObjectVariable3 = linearSystem2.createObjectVariable(constraintAnchor12);
        ConstraintAnchor constraintAnchor13 = this.mBottom;
        SolverVariable createObjectVariable4 = linearSystem2.createObjectVariable(constraintAnchor13);
        ConstraintAnchor constraintAnchor14 = this.mBaseline;
        SolverVariable createObjectVariable5 = linearSystem2.createObjectVariable(constraintAnchor14);
        ConstraintWidget constraintWidget6 = this.mParent;
        if (constraintWidget6 != null) {
            int[] iArr4 = constraintWidget6.mListDimensionBehaviors;
            r17 = 0;
            z2 = false;
            r17 = 0;
            if (iArr4[0] == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (iArr4[1] == 2) {
                z24 = true;
            } else {
                z24 = false;
            }
            int i24 = this.mWrapBehaviorInParent;
            if (i24 != 1) {
                if (i24 == 2) {
                    z4 = false;
                }
                z3 = z24;
            } else {
                z3 = false;
            }
            i = this.mVisibility;
            boolean[] zArr4 = this.mIsInBarrier;
            boolean z25 = z3;
            if (i != 8) {
                ArrayList arrayList = this.mAnchors;
                int size = arrayList.size();
                z5 = z4;
                int i25 = r17;
                while (true) {
                    if (i25 < size) {
                        int i26 = size;
                        HashSet hashSet = ((ConstraintAnchor) arrayList.get(i25)).mDependents;
                        if (hashSet != null && hashSet.size() > 0) {
                            break;
                        }
                        i25++;
                        size = i26;
                    } else if (!zArr4[r17] && !zArr4[1]) {
                        return;
                    }
                }
            } else {
                z5 = z4;
            }
            z6 = this.resolvedHorizontal;
            if (!z6 || this.resolvedVertical) {
                if (z6) {
                    linearSystem2.addEquality(createObjectVariable, this.mX);
                    linearSystem2.addEquality(createObjectVariable2, this.mX + this.mWidth);
                    if (z5 && (constraintWidget2 = this.mParent) != null) {
                        ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget2;
                        WeakReference weakReference = constraintWidgetContainer.horizontalWrapMin;
                        if (weakReference == null || weakReference.get() == null || constraintAnchor10.getFinalValue() > ((ConstraintAnchor) constraintWidgetContainer.horizontalWrapMin.get()).getFinalValue()) {
                            constraintWidgetContainer.horizontalWrapMin = new WeakReference(constraintAnchor10);
                        }
                        WeakReference weakReference2 = constraintWidgetContainer.horizontalWrapMax;
                        if (weakReference2 == null || weakReference2.get() == null || constraintAnchor11.getFinalValue() > ((ConstraintAnchor) constraintWidgetContainer.horizontalWrapMax.get()).getFinalValue()) {
                            constraintWidgetContainer.horizontalWrapMax = new WeakReference(constraintAnchor11);
                        }
                    }
                }
                if (this.resolvedVertical) {
                    linearSystem2.addEquality(createObjectVariable3, this.mY);
                    linearSystem2.addEquality(createObjectVariable4, this.mY + this.mHeight);
                    HashSet hashSet2 = constraintAnchor14.mDependents;
                    if (hashSet2 != null && hashSet2.size() > 0) {
                        linearSystem2.addEquality(createObjectVariable5, this.mY + this.mBaselineDistance);
                    }
                    if (z25 && (constraintWidget = this.mParent) != null) {
                        ConstraintWidgetContainer constraintWidgetContainer2 = (ConstraintWidgetContainer) constraintWidget;
                        WeakReference weakReference3 = constraintWidgetContainer2.verticalWrapMin;
                        if (weakReference3 == null || weakReference3.get() == null || constraintAnchor12.getFinalValue() > ((ConstraintAnchor) constraintWidgetContainer2.verticalWrapMin.get()).getFinalValue()) {
                            constraintWidgetContainer2.verticalWrapMin = new WeakReference(constraintAnchor12);
                        }
                        WeakReference weakReference4 = constraintWidgetContainer2.verticalWrapMax;
                        if (weakReference4 == null || weakReference4.get() == null || constraintAnchor13.getFinalValue() > ((ConstraintAnchor) constraintWidgetContainer2.verticalWrapMax.get()).getFinalValue()) {
                            constraintWidgetContainer2.verticalWrapMax = new WeakReference(constraintAnchor13);
                        }
                    }
                }
                if (this.resolvedHorizontal && this.resolvedVertical) {
                    boolean z26 = r17;
                    this.resolvedHorizontal = z26;
                    this.resolvedVertical = z26;
                    return;
                }
            }
            zArr = this.isTerminalWidget;
            if (!z && (horizontalWidgetRun2 = this.horizontalRun) != null && (verticalWidgetRun2 = this.verticalRun) != null) {
                constraintAnchor = constraintAnchor14;
                DependencyNode dependencyNode3 = horizontalWidgetRun2.start;
                zArr2 = zArr;
                if (dependencyNode3.resolved && horizontalWidgetRun2.end.resolved && verticalWidgetRun2.start.resolved && verticalWidgetRun2.end.resolved) {
                    linearSystem2.addEquality(createObjectVariable, dependencyNode3.value);
                    linearSystem2.addEquality(createObjectVariable2, this.horizontalRun.end.value);
                    linearSystem2.addEquality(createObjectVariable3, this.verticalRun.start.value);
                    linearSystem2.addEquality(createObjectVariable4, this.verticalRun.end.value);
                    linearSystem2.addEquality(createObjectVariable5, this.verticalRun.baseline.value);
                    if (this.mParent != null) {
                        if (z5 && zArr2[0] && !isInHorizontalChain()) {
                            linearSystem2.addGreaterThan(linearSystem2.createObjectVariable(this.mParent.mRight), createObjectVariable2, 0, 8);
                        }
                        if (z25 && zArr2[1] && !isInVerticalChain()) {
                            z23 = false;
                            linearSystem2.addGreaterThan(linearSystem2.createObjectVariable(this.mParent.mBottom), createObjectVariable4, 0, 8);
                            this.resolvedHorizontal = z23;
                            this.resolvedVertical = z23;
                            return;
                        }
                    }
                    z23 = false;
                    this.resolvedHorizontal = z23;
                    this.resolvedVertical = z23;
                    return;
                }
            } else {
                constraintAnchor = constraintAnchor14;
                zArr2 = zArr;
            }
            if (this.mParent == null) {
                if (isChainHead(0)) {
                    ((ConstraintWidgetContainer) this.mParent).addChain(this, 0);
                    isInHorizontalChain = true;
                    i23 = 1;
                } else {
                    isInHorizontalChain = isInHorizontalChain();
                    i23 = 1;
                }
                if (isChainHead(i23)) {
                    ((ConstraintWidgetContainer) this.mParent).addChain(this, i23);
                    isInVerticalChain = true;
                } else {
                    isInVerticalChain = isInVerticalChain();
                }
                if (!isInHorizontalChain && z5 && this.mVisibility != 8 && constraintAnchor10.mTarget == null && constraintAnchor11.mTarget == null) {
                    constraintAnchor2 = constraintAnchor10;
                    linearSystem2.addGreaterThan(linearSystem2.createObjectVariable(this.mParent.mRight), createObjectVariable2, 0, 1);
                } else {
                    constraintAnchor2 = constraintAnchor10;
                }
                if (!isInVerticalChain && z25 && this.mVisibility != 8 && constraintAnchor12.mTarget == null && constraintAnchor13.mTarget == null && constraintAnchor == null) {
                    linearSystem2.addGreaterThan(linearSystem2.createObjectVariable(this.mParent.mBottom), createObjectVariable4, 0, 1);
                }
                constraintAnchor3 = constraintAnchor11;
                z7 = z25;
                z9 = isInVerticalChain;
                z8 = isInHorizontalChain;
            } else {
                constraintAnchor2 = constraintAnchor10;
                constraintAnchor3 = constraintAnchor11;
                z7 = z25;
                z8 = false;
                z9 = false;
            }
            i2 = this.mWidth;
            i3 = this.mMinWidth;
            if (i2 >= i3) {
                i3 = i2;
            }
            i4 = this.mHeight;
            ConstraintAnchor constraintAnchor15 = constraintAnchor3;
            i5 = this.mMinHeight;
            if (i4 >= i5) {
                i6 = i5;
            } else {
                i6 = i4;
            }
            iArr = this.mListDimensionBehaviors;
            i7 = iArr[0];
            boolean z27 = z7;
            if (i7 == 3) {
                z10 = true;
            } else {
                z10 = false;
            }
            i8 = iArr[1];
            if (i8 == 3) {
                z11 = true;
            } else {
                z11 = false;
            }
            int i27 = this.mDimensionRatioSide;
            this.mResolvedDimensionRatioSide = i27;
            f = this.mDimensionRatio;
            this.mResolvedDimensionRatio = f;
            int i28 = this.mMatchConstraintDefaultWidth;
            int i29 = this.mMatchConstraintDefaultHeight;
            if (f <= 0.0f) {
                constraintAnchor4 = constraintAnchor13;
                if (this.mVisibility != 8) {
                    if (i7 == 3 && i28 == 0) {
                        i21 = 3;
                    } else {
                        i21 = i28;
                    }
                    if (i8 == 3 && i29 == 0) {
                        solverVariable = createObjectVariable4;
                        i22 = 3;
                    } else {
                        solverVariable = createObjectVariable4;
                        i22 = i29;
                    }
                    if (i7 == 3 && i8 == 3 && i21 == 3 && i22 == 3) {
                        if (i27 == -1) {
                            if (z10 && !z11) {
                                this.mResolvedDimensionRatioSide = 0;
                            } else if (!z10 && z11) {
                                this.mResolvedDimensionRatioSide = 1;
                                if (i27 == -1) {
                                    this.mResolvedDimensionRatio = 1.0f / f;
                                }
                            }
                        }
                        if (this.mResolvedDimensionRatioSide == 0 && (!constraintAnchor12.isConnected() || !constraintAnchor4.isConnected())) {
                            this.mResolvedDimensionRatioSide = 1;
                        } else if (this.mResolvedDimensionRatioSide == 1 && (!constraintAnchor2.isConnected() || !constraintAnchor15.isConnected())) {
                            this.mResolvedDimensionRatioSide = 0;
                        }
                        if (this.mResolvedDimensionRatioSide == -1 && (!constraintAnchor12.isConnected() || !constraintAnchor4.isConnected() || !constraintAnchor2.isConnected() || !constraintAnchor15.isConnected())) {
                            if (constraintAnchor12.isConnected() && constraintAnchor4.isConnected()) {
                                this.mResolvedDimensionRatioSide = 0;
                            } else if (constraintAnchor2.isConnected() && constraintAnchor15.isConnected()) {
                                this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
                                this.mResolvedDimensionRatioSide = 1;
                            }
                        }
                        if (this.mResolvedDimensionRatioSide == -1) {
                            int i30 = this.mMatchConstraintMinWidth;
                            if (i30 > 0 && this.mMatchConstraintMinHeight == 0) {
                                this.mResolvedDimensionRatioSide = 0;
                            } else if (i30 == 0 && this.mMatchConstraintMinHeight > 0) {
                                this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
                                this.mResolvedDimensionRatioSide = 1;
                            }
                        }
                    } else if (i7 == 3 && i21 == 3) {
                        this.mResolvedDimensionRatioSide = 0;
                        i3 = (int) (f * i4);
                        if (i8 != 3) {
                            constraintAnchor5 = constraintAnchor;
                            i9 = i6;
                            i10 = 4;
                            z12 = false;
                            i11 = i22;
                            int[] iArr5 = this.mResolvedMatchConstraintDefault;
                            iArr5[0] = i10;
                            iArr5[1] = i11;
                            if (!z12) {
                            }
                            z13 = false;
                            if (!z12) {
                            }
                            z14 = false;
                            if (iArr[0] != 2) {
                            }
                            z15 = false;
                            if (z15) {
                            }
                            constraintAnchor6 = this.mCenter;
                            z16 = !constraintAnchor6.isConnected();
                            c = '\b';
                            z17 = zArr4[0];
                            boolean z28 = zArr4[1];
                            i13 = this.mHorizontalResolution;
                            iArr2 = this.mMaxDimension;
                            SolverVariable solverVariable15 = null;
                            if (i13 != 2) {
                            }
                            constraintAnchor7 = constraintAnchor5;
                            solverVariable2 = createObjectVariable;
                            solverVariable3 = createObjectVariable2;
                            constraintAnchor8 = constraintAnchor6;
                            iArr3 = iArr2;
                            solverVariable4 = createObjectVariable5;
                            z18 = z8;
                            z19 = z5;
                            z20 = z27;
                            solverVariable5 = createObjectVariable3;
                            constraintAnchor9 = constraintAnchor4;
                            solverVariable6 = solverVariable;
                            i14 = i10;
                            zArr3 = zArr2;
                            if (z) {
                            }
                            solverVariable7 = solverVariable5;
                            solverVariable8 = solverVariable6;
                            solverVariable9 = solverVariable4;
                            i15 = 0;
                            i16 = 8;
                            z21 = true;
                            i17 = 1;
                            if (this.mVerticalResolution == 2) {
                            }
                            if (i17 == 0) {
                            }
                            solverVariable10 = solverVariable7;
                            solverVariable11 = solverVariable8;
                            if (z12) {
                            }
                            if (constraintAnchor8.isConnected()) {
                            }
                            this.resolvedHorizontal = false;
                            this.resolvedVertical = false;
                        }
                    } else if (i8 == 3 && i22 == 3) {
                        this.mResolvedDimensionRatioSide = 1;
                        if (i27 == -1) {
                            this.mResolvedDimensionRatio = 1.0f / f;
                        }
                        i9 = (int) (this.mResolvedDimensionRatio * i2);
                        if (i7 != 3) {
                            i10 = i21;
                            constraintAnchor5 = constraintAnchor;
                            i11 = 4;
                            z12 = false;
                            int[] iArr52 = this.mResolvedMatchConstraintDefault;
                            iArr52[0] = i10;
                            iArr52[1] = i11;
                            if (!z12) {
                                int i31 = this.mResolvedDimensionRatioSide;
                                i12 = -1;
                                if (i31 == 0 || i31 == -1) {
                                    z13 = true;
                                    if (!z12 && ((i20 = this.mResolvedDimensionRatioSide) == 1 || i20 == i12)) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    if (iArr[0] != 2 && (this instanceof ConstraintWidgetContainer)) {
                                        z15 = true;
                                    } else {
                                        z15 = false;
                                    }
                                    if (z15) {
                                        i3 = 0;
                                    }
                                    constraintAnchor6 = this.mCenter;
                                    z16 = !constraintAnchor6.isConnected();
                                    c = '\b';
                                    z17 = zArr4[0];
                                    boolean z282 = zArr4[1];
                                    i13 = this.mHorizontalResolution;
                                    iArr2 = this.mMaxDimension;
                                    SolverVariable solverVariable152 = null;
                                    if (i13 != 2 && !this.resolvedHorizontal) {
                                        if (z && (horizontalWidgetRun = this.horizontalRun) != null) {
                                            dependencyNode2 = horizontalWidgetRun.start;
                                            if (dependencyNode2.resolved || !horizontalWidgetRun.end.resolved) {
                                                c = '\b';
                                            } else if (z) {
                                                linearSystem2.addEquality(createObjectVariable, dependencyNode2.value);
                                                linearSystem2.addEquality(createObjectVariable2, this.horizontalRun.end.value);
                                                if (this.mParent != null && z5 && zArr2[0] && !isInHorizontalChain()) {
                                                    linearSystem2.addGreaterThan(linearSystem2.createObjectVariable(this.mParent.mRight), createObjectVariable2, 0, 8);
                                                }
                                            }
                                        }
                                        constraintWidget4 = this.mParent;
                                        if (constraintWidget4 == null) {
                                            solverVariable13 = linearSystem2.createObjectVariable(constraintWidget4.mRight);
                                        } else {
                                            solverVariable13 = null;
                                        }
                                        constraintWidget5 = this.mParent;
                                        if (constraintWidget5 == null) {
                                            solverVariable14 = linearSystem2.createObjectVariable(constraintWidget5.mLeft);
                                        } else {
                                            solverVariable14 = null;
                                        }
                                        boolean z29 = zArr2[0];
                                        z19 = z5;
                                        i14 = i10;
                                        SolverVariable solverVariable16 = solverVariable13;
                                        int i32 = iArr[0];
                                        z18 = z8;
                                        int i33 = this.mX;
                                        int i34 = this.mMinWidth;
                                        constraintAnchor8 = constraintAnchor6;
                                        SolverVariable solverVariable17 = solverVariable14;
                                        int i35 = iArr2[0];
                                        float f2 = this.mHorizontalBiasPercent;
                                        boolean z30 = true;
                                        ConstraintAnchor constraintAnchor16 = constraintAnchor5;
                                        if (iArr[1] != 3) {
                                            z30 = false;
                                        }
                                        iArr3 = iArr2;
                                        boolean z31 = z13;
                                        solverVariable2 = createObjectVariable;
                                        z20 = z27;
                                        solverVariable5 = createObjectVariable3;
                                        solverVariable3 = createObjectVariable2;
                                        constraintAnchor9 = constraintAnchor4;
                                        solverVariable6 = solverVariable;
                                        constraintAnchor7 = constraintAnchor16;
                                        solverVariable4 = createObjectVariable5;
                                        zArr3 = zArr2;
                                        linearSystem2 = linearSystem;
                                        applyConstraints(linearSystem2, true, z19, z20, z29, solverVariable17, solverVariable16, i32, z15, this.mLeft, this.mRight, i33, i3, i34, i35, f2, z31, z30, z18, z9, z17, i14, i11, this.mMatchConstraintMinWidth, this.mMatchConstraintMaxWidth, this.mMatchConstraintPercentWidth, z16);
                                        if (z && (verticalWidgetRun = this.verticalRun) != null) {
                                            dependencyNode = verticalWidgetRun.start;
                                            if (dependencyNode.resolved && verticalWidgetRun.end.resolved) {
                                                int i36 = dependencyNode.value;
                                                solverVariable7 = solverVariable5;
                                                linearSystem2.addEquality(solverVariable7, i36);
                                                solverVariable8 = solverVariable6;
                                                linearSystem2.addEquality(solverVariable8, this.verticalRun.end.value);
                                                solverVariable9 = solverVariable4;
                                                linearSystem2.addEquality(solverVariable9, this.verticalRun.baseline.value);
                                                constraintWidget3 = this.mParent;
                                                if (constraintWidget3 == null && !z9 && z20) {
                                                    z22 = true;
                                                    z22 = true;
                                                    if (zArr3[1]) {
                                                        i15 = 0;
                                                        i16 = 8;
                                                        linearSystem2.addGreaterThan(linearSystem2.createObjectVariable(constraintWidget3.mBottom), solverVariable8, 0, 8);
                                                    } else {
                                                        i15 = 0;
                                                        i16 = 8;
                                                    }
                                                } else {
                                                    i15 = 0;
                                                    i16 = 8;
                                                    z22 = true;
                                                }
                                                i17 = i15;
                                                z21 = z22;
                                                if (this.mVerticalResolution == 2) {
                                                    i17 = i15;
                                                }
                                                if (i17 == 0 && !this.resolvedVertical) {
                                                    if (iArr[z21 ? 1 : 0] == 2 && (this instanceof ConstraintWidgetContainer)) {
                                                        i18 = z21 ? 1 : 0;
                                                    } else {
                                                        i18 = i15;
                                                    }
                                                    if (i18 != 0) {
                                                        i19 = i15;
                                                    } else {
                                                        i19 = i9;
                                                    }
                                                    ConstraintWidget constraintWidget7 = this.mParent;
                                                    if (constraintWidget7 != null) {
                                                        solverVariable12 = linearSystem2.createObjectVariable(constraintWidget7.mBottom);
                                                    } else {
                                                        solverVariable12 = null;
                                                    }
                                                    ConstraintWidget constraintWidget8 = this.mParent;
                                                    if (constraintWidget8 != null) {
                                                        solverVariable152 = linearSystem2.createObjectVariable(constraintWidget8.mTop);
                                                    }
                                                    int i37 = this.mBaselineDistance;
                                                    if (i37 <= 0) {
                                                        r27 = z16;
                                                    }
                                                    ConstraintAnchor constraintAnchor17 = constraintAnchor7;
                                                    if (constraintAnchor17.mTarget != null) {
                                                        linearSystem2.addEquality(solverVariable9, solverVariable7, i37, i16);
                                                        linearSystem2.addEquality(solverVariable9, linearSystem2.createObjectVariable(constraintAnchor17.mTarget), constraintAnchor17.getMargin(), i16);
                                                        if (z20) {
                                                            linearSystem2.addGreaterThan(solverVariable12, linearSystem2.createObjectVariable(constraintAnchor9), i15, 5);
                                                        }
                                                        r27 = i15;
                                                    } else if (this.mVisibility == i16) {
                                                        linearSystem2.addEquality(solverVariable9, solverVariable7, constraintAnchor17.getMargin(), i16);
                                                        r27 = z16;
                                                    } else {
                                                        linearSystem2.addEquality(solverVariable9, solverVariable7, i37, i16);
                                                        r27 = z16;
                                                    }
                                                    boolean z32 = zArr3[z21 ? 1 : 0];
                                                    int i38 = i15;
                                                    int i39 = iArr[z21 ? 1 : 0];
                                                    int i40 = this.mY;
                                                    int i41 = this.mMinHeight;
                                                    int i42 = iArr3[z21 ? 1 : 0];
                                                    float f3 = this.mVerticalBiasPercent;
                                                    int i43 = iArr[i38];
                                                    boolean z33 = z21 ? 1 : 0;
                                                    ?? r18 = z21;
                                                    if (i43 != 3) {
                                                        r18 = i38;
                                                    }
                                                    solverVariable11 = solverVariable8;
                                                    solverVariable10 = solverVariable7;
                                                    linearSystem2 = linearSystem;
                                                    applyConstraints(linearSystem2, false, z20, z19, z32, solverVariable152, solverVariable12, i39, i18, this.mTop, this.mBottom, i40, i19, i41, i42, f3, z14, r18, z9, z18, z282, i11, i14, this.mMatchConstraintMinHeight, this.mMatchConstraintMaxHeight, this.mMatchConstraintPercentHeight, r27);
                                                } else {
                                                    solverVariable10 = solverVariable7;
                                                    solverVariable11 = solverVariable8;
                                                }
                                                if (z12) {
                                                    if (this.mResolvedDimensionRatioSide == 1) {
                                                        float f4 = this.mResolvedDimensionRatio;
                                                        ArrayRow createRow = linearSystem2.createRow();
                                                        createRow.variables.put(solverVariable11, -1.0f);
                                                        createRow.variables.put(solverVariable10, 1.0f);
                                                        createRow.variables.put(solverVariable3, f4);
                                                        createRow.variables.put(solverVariable2, -f4);
                                                        linearSystem2.addConstraint(createRow);
                                                    } else {
                                                        float f5 = this.mResolvedDimensionRatio;
                                                        ArrayRow createRow2 = linearSystem2.createRow();
                                                        createRow2.variables.put(solverVariable3, -1.0f);
                                                        createRow2.variables.put(solverVariable2, 1.0f);
                                                        createRow2.variables.put(solverVariable11, f5);
                                                        createRow2.variables.put(solverVariable10, -f5);
                                                        linearSystem2.addConstraint(createRow2);
                                                    }
                                                }
                                                if (constraintAnchor8.isConnected()) {
                                                    ConstraintAnchor constraintAnchor18 = constraintAnchor8;
                                                    ConstraintWidget constraintWidget9 = constraintAnchor18.mTarget.mOwner;
                                                    float radians = (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f);
                                                    int margin = constraintAnchor18.getMargin();
                                                    SolverVariable createObjectVariable6 = linearSystem2.createObjectVariable(getAnchor(2));
                                                    SolverVariable createObjectVariable7 = linearSystem2.createObjectVariable(getAnchor(3));
                                                    SolverVariable createObjectVariable8 = linearSystem2.createObjectVariable(getAnchor(4));
                                                    SolverVariable createObjectVariable9 = linearSystem2.createObjectVariable(getAnchor(5));
                                                    SolverVariable createObjectVariable10 = linearSystem2.createObjectVariable(constraintWidget9.getAnchor(2));
                                                    SolverVariable createObjectVariable11 = linearSystem2.createObjectVariable(constraintWidget9.getAnchor(3));
                                                    SolverVariable createObjectVariable12 = linearSystem2.createObjectVariable(constraintWidget9.getAnchor(4));
                                                    SolverVariable createObjectVariable13 = linearSystem2.createObjectVariable(constraintWidget9.getAnchor(5));
                                                    ArrayRow createRow3 = linearSystem2.createRow();
                                                    double d = radians;
                                                    double sin = Math.sin(d);
                                                    double d2 = margin;
                                                    createRow3.variables.put(createObjectVariable11, 0.5f);
                                                    createRow3.variables.put(createObjectVariable13, 0.5f);
                                                    createRow3.variables.put(createObjectVariable7, -0.5f);
                                                    createRow3.variables.put(createObjectVariable9, -0.5f);
                                                    createRow3.constantValue = -((float) (sin * d2));
                                                    linearSystem2.addConstraint(createRow3);
                                                    ArrayRow createRow4 = linearSystem2.createRow();
                                                    float cos = (float) (Math.cos(d) * d2);
                                                    createRow4.variables.put(createObjectVariable10, 0.5f);
                                                    createRow4.variables.put(createObjectVariable12, 0.5f);
                                                    createRow4.variables.put(createObjectVariable6, -0.5f);
                                                    createRow4.variables.put(createObjectVariable8, -0.5f);
                                                    createRow4.constantValue = -cos;
                                                    linearSystem2.addConstraint(createRow4);
                                                }
                                                this.resolvedHorizontal = false;
                                                this.resolvedVertical = false;
                                            }
                                        }
                                        solverVariable7 = solverVariable5;
                                        solverVariable8 = solverVariable6;
                                        solverVariable9 = solverVariable4;
                                        i15 = 0;
                                        i16 = 8;
                                        z21 = true;
                                        i17 = 1;
                                        if (this.mVerticalResolution == 2) {
                                        }
                                        if (i17 == 0) {
                                        }
                                        solverVariable10 = solverVariable7;
                                        solverVariable11 = solverVariable8;
                                        if (z12) {
                                        }
                                        if (constraintAnchor8.isConnected()) {
                                        }
                                        this.resolvedHorizontal = false;
                                        this.resolvedVertical = false;
                                    }
                                    constraintAnchor7 = constraintAnchor5;
                                    solverVariable2 = createObjectVariable;
                                    solverVariable3 = createObjectVariable2;
                                    constraintAnchor8 = constraintAnchor6;
                                    iArr3 = iArr2;
                                    solverVariable4 = createObjectVariable5;
                                    z18 = z8;
                                    z19 = z5;
                                    z20 = z27;
                                    solverVariable5 = createObjectVariable3;
                                    constraintAnchor9 = constraintAnchor4;
                                    solverVariable6 = solverVariable;
                                    i14 = i10;
                                    zArr3 = zArr2;
                                    if (z) {
                                        dependencyNode = verticalWidgetRun.start;
                                        if (dependencyNode.resolved) {
                                            int i362 = dependencyNode.value;
                                            solverVariable7 = solverVariable5;
                                            linearSystem2.addEquality(solverVariable7, i362);
                                            solverVariable8 = solverVariable6;
                                            linearSystem2.addEquality(solverVariable8, this.verticalRun.end.value);
                                            solverVariable9 = solverVariable4;
                                            linearSystem2.addEquality(solverVariable9, this.verticalRun.baseline.value);
                                            constraintWidget3 = this.mParent;
                                            if (constraintWidget3 == null) {
                                            }
                                            i15 = 0;
                                            i16 = 8;
                                            z22 = true;
                                            i17 = i15;
                                            z21 = z22;
                                            if (this.mVerticalResolution == 2) {
                                            }
                                            if (i17 == 0) {
                                            }
                                            solverVariable10 = solverVariable7;
                                            solverVariable11 = solverVariable8;
                                            if (z12) {
                                            }
                                            if (constraintAnchor8.isConnected()) {
                                            }
                                            this.resolvedHorizontal = false;
                                            this.resolvedVertical = false;
                                        }
                                    }
                                    solverVariable7 = solverVariable5;
                                    solverVariable8 = solverVariable6;
                                    solverVariable9 = solverVariable4;
                                    i15 = 0;
                                    i16 = 8;
                                    z21 = true;
                                    i17 = 1;
                                    if (this.mVerticalResolution == 2) {
                                    }
                                    if (i17 == 0) {
                                    }
                                    solverVariable10 = solverVariable7;
                                    solverVariable11 = solverVariable8;
                                    if (z12) {
                                    }
                                    if (constraintAnchor8.isConnected()) {
                                    }
                                    this.resolvedHorizontal = false;
                                    this.resolvedVertical = false;
                                }
                            } else {
                                i12 = -1;
                            }
                            z13 = false;
                            if (!z12) {
                            }
                            z14 = false;
                            if (iArr[0] != 2) {
                            }
                            z15 = false;
                            if (z15) {
                            }
                            constraintAnchor6 = this.mCenter;
                            z16 = !constraintAnchor6.isConnected();
                            c = '\b';
                            z17 = zArr4[0];
                            boolean z2822 = zArr4[1];
                            i13 = this.mHorizontalResolution;
                            iArr2 = this.mMaxDimension;
                            SolverVariable solverVariable1522 = null;
                            if (i13 != 2) {
                                if (z) {
                                    dependencyNode2 = horizontalWidgetRun.start;
                                    if (dependencyNode2.resolved) {
                                    }
                                    c = '\b';
                                }
                                constraintWidget4 = this.mParent;
                                if (constraintWidget4 == null) {
                                }
                                constraintWidget5 = this.mParent;
                                if (constraintWidget5 == null) {
                                }
                                boolean z292 = zArr2[0];
                                z19 = z5;
                                i14 = i10;
                                SolverVariable solverVariable162 = solverVariable13;
                                int i322 = iArr[0];
                                z18 = z8;
                                int i332 = this.mX;
                                int i342 = this.mMinWidth;
                                constraintAnchor8 = constraintAnchor6;
                                SolverVariable solverVariable172 = solverVariable14;
                                int i352 = iArr2[0];
                                float f22 = this.mHorizontalBiasPercent;
                                boolean z302 = true;
                                ConstraintAnchor constraintAnchor162 = constraintAnchor5;
                                if (iArr[1] != 3) {
                                }
                                iArr3 = iArr2;
                                boolean z312 = z13;
                                solverVariable2 = createObjectVariable;
                                z20 = z27;
                                solverVariable5 = createObjectVariable3;
                                solverVariable3 = createObjectVariable2;
                                constraintAnchor9 = constraintAnchor4;
                                solverVariable6 = solverVariable;
                                constraintAnchor7 = constraintAnchor162;
                                solverVariable4 = createObjectVariable5;
                                zArr3 = zArr2;
                                linearSystem2 = linearSystem;
                                applyConstraints(linearSystem2, true, z19, z20, z292, solverVariable172, solverVariable162, i322, z15, this.mLeft, this.mRight, i332, i3, i342, i352, f22, z312, z302, z18, z9, z17, i14, i11, this.mMatchConstraintMinWidth, this.mMatchConstraintMaxWidth, this.mMatchConstraintPercentWidth, z16);
                                if (z) {
                                }
                                solverVariable7 = solverVariable5;
                                solverVariable8 = solverVariable6;
                                solverVariable9 = solverVariable4;
                                i15 = 0;
                                i16 = 8;
                                z21 = true;
                                i17 = 1;
                                if (this.mVerticalResolution == 2) {
                                }
                                if (i17 == 0) {
                                }
                                solverVariable10 = solverVariable7;
                                solverVariable11 = solverVariable8;
                                if (z12) {
                                }
                                if (constraintAnchor8.isConnected()) {
                                }
                                this.resolvedHorizontal = false;
                                this.resolvedVertical = false;
                            }
                            constraintAnchor7 = constraintAnchor5;
                            solverVariable2 = createObjectVariable;
                            solverVariable3 = createObjectVariable2;
                            constraintAnchor8 = constraintAnchor6;
                            iArr3 = iArr2;
                            solverVariable4 = createObjectVariable5;
                            z18 = z8;
                            z19 = z5;
                            z20 = z27;
                            solverVariable5 = createObjectVariable3;
                            constraintAnchor9 = constraintAnchor4;
                            solverVariable6 = solverVariable;
                            i14 = i10;
                            zArr3 = zArr2;
                            if (z) {
                            }
                            solverVariable7 = solverVariable5;
                            solverVariable8 = solverVariable6;
                            solverVariable9 = solverVariable4;
                            i15 = 0;
                            i16 = 8;
                            z21 = true;
                            i17 = 1;
                            if (this.mVerticalResolution == 2) {
                            }
                            if (i17 == 0) {
                            }
                            solverVariable10 = solverVariable7;
                            solverVariable11 = solverVariable8;
                            if (z12) {
                            }
                            if (constraintAnchor8.isConnected()) {
                            }
                            this.resolvedHorizontal = false;
                            this.resolvedVertical = false;
                        }
                        i10 = i21;
                        constraintAnchor5 = constraintAnchor;
                        z12 = true;
                        i11 = i22;
                        int[] iArr522 = this.mResolvedMatchConstraintDefault;
                        iArr522[0] = i10;
                        iArr522[1] = i11;
                        if (!z12) {
                        }
                        z13 = false;
                        if (!z12) {
                        }
                        z14 = false;
                        if (iArr[0] != 2) {
                        }
                        z15 = false;
                        if (z15) {
                        }
                        constraintAnchor6 = this.mCenter;
                        z16 = !constraintAnchor6.isConnected();
                        c = '\b';
                        z17 = zArr4[0];
                        boolean z28222 = zArr4[1];
                        i13 = this.mHorizontalResolution;
                        iArr2 = this.mMaxDimension;
                        SolverVariable solverVariable15222 = null;
                        if (i13 != 2) {
                        }
                        constraintAnchor7 = constraintAnchor5;
                        solverVariable2 = createObjectVariable;
                        solverVariable3 = createObjectVariable2;
                        constraintAnchor8 = constraintAnchor6;
                        iArr3 = iArr2;
                        solverVariable4 = createObjectVariable5;
                        z18 = z8;
                        z19 = z5;
                        z20 = z27;
                        solverVariable5 = createObjectVariable3;
                        constraintAnchor9 = constraintAnchor4;
                        solverVariable6 = solverVariable;
                        i14 = i10;
                        zArr3 = zArr2;
                        if (z) {
                        }
                        solverVariable7 = solverVariable5;
                        solverVariable8 = solverVariable6;
                        solverVariable9 = solverVariable4;
                        i15 = 0;
                        i16 = 8;
                        z21 = true;
                        i17 = 1;
                        if (this.mVerticalResolution == 2) {
                        }
                        if (i17 == 0) {
                        }
                        solverVariable10 = solverVariable7;
                        solverVariable11 = solverVariable8;
                        if (z12) {
                        }
                        if (constraintAnchor8.isConnected()) {
                        }
                        this.resolvedHorizontal = false;
                        this.resolvedVertical = false;
                    }
                    i10 = i21;
                    constraintAnchor5 = constraintAnchor;
                    i9 = i6;
                    z12 = true;
                    i11 = i22;
                    int[] iArr5222 = this.mResolvedMatchConstraintDefault;
                    iArr5222[0] = i10;
                    iArr5222[1] = i11;
                    if (!z12) {
                    }
                    z13 = false;
                    if (!z12) {
                    }
                    z14 = false;
                    if (iArr[0] != 2) {
                    }
                    z15 = false;
                    if (z15) {
                    }
                    constraintAnchor6 = this.mCenter;
                    z16 = !constraintAnchor6.isConnected();
                    c = '\b';
                    z17 = zArr4[0];
                    boolean z282222 = zArr4[1];
                    i13 = this.mHorizontalResolution;
                    iArr2 = this.mMaxDimension;
                    SolverVariable solverVariable152222 = null;
                    if (i13 != 2) {
                    }
                    constraintAnchor7 = constraintAnchor5;
                    solverVariable2 = createObjectVariable;
                    solverVariable3 = createObjectVariable2;
                    constraintAnchor8 = constraintAnchor6;
                    iArr3 = iArr2;
                    solverVariable4 = createObjectVariable5;
                    z18 = z8;
                    z19 = z5;
                    z20 = z27;
                    solverVariable5 = createObjectVariable3;
                    constraintAnchor9 = constraintAnchor4;
                    solverVariable6 = solverVariable;
                    i14 = i10;
                    zArr3 = zArr2;
                    if (z) {
                    }
                    solverVariable7 = solverVariable5;
                    solverVariable8 = solverVariable6;
                    solverVariable9 = solverVariable4;
                    i15 = 0;
                    i16 = 8;
                    z21 = true;
                    i17 = 1;
                    if (this.mVerticalResolution == 2) {
                    }
                    if (i17 == 0) {
                    }
                    solverVariable10 = solverVariable7;
                    solverVariable11 = solverVariable8;
                    if (z12) {
                    }
                    if (constraintAnchor8.isConnected()) {
                    }
                    this.resolvedHorizontal = false;
                    this.resolvedVertical = false;
                }
            } else {
                constraintAnchor4 = constraintAnchor13;
            }
            solverVariable = createObjectVariable4;
            constraintAnchor5 = constraintAnchor;
            i9 = i6;
            i10 = i28;
            i11 = i29;
            z12 = false;
            int[] iArr52222 = this.mResolvedMatchConstraintDefault;
            iArr52222[0] = i10;
            iArr52222[1] = i11;
            if (!z12) {
            }
            z13 = false;
            if (!z12) {
            }
            z14 = false;
            if (iArr[0] != 2) {
            }
            z15 = false;
            if (z15) {
            }
            constraintAnchor6 = this.mCenter;
            z16 = !constraintAnchor6.isConnected();
            c = '\b';
            z17 = zArr4[0];
            boolean z2822222 = zArr4[1];
            i13 = this.mHorizontalResolution;
            iArr2 = this.mMaxDimension;
            SolverVariable solverVariable1522222 = null;
            if (i13 != 2) {
            }
            constraintAnchor7 = constraintAnchor5;
            solverVariable2 = createObjectVariable;
            solverVariable3 = createObjectVariable2;
            constraintAnchor8 = constraintAnchor6;
            iArr3 = iArr2;
            solverVariable4 = createObjectVariable5;
            z18 = z8;
            z19 = z5;
            z20 = z27;
            solverVariable5 = createObjectVariable3;
            constraintAnchor9 = constraintAnchor4;
            solverVariable6 = solverVariable;
            i14 = i10;
            zArr3 = zArr2;
            if (z) {
            }
            solverVariable7 = solverVariable5;
            solverVariable8 = solverVariable6;
            solverVariable9 = solverVariable4;
            i15 = 0;
            i16 = 8;
            z21 = true;
            i17 = 1;
            if (this.mVerticalResolution == 2) {
            }
            if (i17 == 0) {
            }
            solverVariable10 = solverVariable7;
            solverVariable11 = solverVariable8;
            if (z12) {
            }
            if (constraintAnchor8.isConnected()) {
            }
            this.resolvedHorizontal = false;
            this.resolvedVertical = false;
        }
        z2 = false;
        z3 = z2 ? 1 : 0;
        z4 = z3;
        r17 = z2;
        i = this.mVisibility;
        boolean[] zArr42 = this.mIsInBarrier;
        boolean z252 = z3;
        if (i != 8) {
        }
        z6 = this.resolvedHorizontal;
        if (!z6) {
        }
        if (z6) {
        }
        if (this.resolvedVertical) {
        }
        if (this.resolvedHorizontal) {
            boolean z262 = r17;
            this.resolvedHorizontal = z262;
            this.resolvedVertical = z262;
            return;
        }
        zArr = this.isTerminalWidget;
        if (!z) {
        }
        constraintAnchor = constraintAnchor14;
        zArr2 = zArr;
        if (this.mParent == null) {
        }
        i2 = this.mWidth;
        i3 = this.mMinWidth;
        if (i2 >= i3) {
        }
        i4 = this.mHeight;
        ConstraintAnchor constraintAnchor152 = constraintAnchor3;
        i5 = this.mMinHeight;
        if (i4 >= i5) {
        }
        iArr = this.mListDimensionBehaviors;
        i7 = iArr[0];
        boolean z272 = z7;
        if (i7 == 3) {
        }
        i8 = iArr[1];
        if (i8 == 3) {
        }
        int i272 = this.mDimensionRatioSide;
        this.mResolvedDimensionRatioSide = i272;
        f = this.mDimensionRatio;
        this.mResolvedDimensionRatio = f;
        int i282 = this.mMatchConstraintDefaultWidth;
        int i292 = this.mMatchConstraintDefaultHeight;
        if (f <= 0.0f) {
        }
        solverVariable = createObjectVariable4;
        constraintAnchor5 = constraintAnchor;
        i9 = i6;
        i10 = i282;
        i11 = i292;
        z12 = false;
        int[] iArr522222 = this.mResolvedMatchConstraintDefault;
        iArr522222[0] = i10;
        iArr522222[1] = i11;
        if (!z12) {
        }
        z13 = false;
        if (!z12) {
        }
        z14 = false;
        if (iArr[0] != 2) {
        }
        z15 = false;
        if (z15) {
        }
        constraintAnchor6 = this.mCenter;
        z16 = !constraintAnchor6.isConnected();
        c = '\b';
        z17 = zArr42[0];
        boolean z28222222 = zArr42[1];
        i13 = this.mHorizontalResolution;
        iArr2 = this.mMaxDimension;
        SolverVariable solverVariable15222222 = null;
        if (i13 != 2) {
        }
        constraintAnchor7 = constraintAnchor5;
        solverVariable2 = createObjectVariable;
        solverVariable3 = createObjectVariable2;
        constraintAnchor8 = constraintAnchor6;
        iArr3 = iArr2;
        solverVariable4 = createObjectVariable5;
        z18 = z8;
        z19 = z5;
        z20 = z272;
        solverVariable5 = createObjectVariable3;
        constraintAnchor9 = constraintAnchor4;
        solverVariable6 = solverVariable;
        i14 = i10;
        zArr3 = zArr2;
        if (z) {
        }
        solverVariable7 = solverVariable5;
        solverVariable8 = solverVariable6;
        solverVariable9 = solverVariable4;
        i15 = 0;
        i16 = 8;
        z21 = true;
        i17 = 1;
        if (this.mVerticalResolution == 2) {
        }
        if (i17 == 0) {
        }
        solverVariable10 = solverVariable7;
        solverVariable11 = solverVariable8;
        if (z12) {
        }
        if (constraintAnchor8.isConnected()) {
        }
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
    }

    public boolean allowedInBarrier() {
        if (this.mVisibility != 8) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x03bc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0440 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x04b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void applyConstraints(LinearSystem linearSystem, boolean z, boolean z2, boolean z3, boolean z4, SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z5, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i2, int i3, int i4, int i5, float f, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i6, int i7, int i8, int i9, float f2, boolean z11) {
        boolean z12;
        boolean z13;
        int i10;
        boolean z14;
        boolean z15;
        int i11;
        int i12;
        boolean z16;
        SolverVariable createObjectVariable;
        SolverVariable createObjectVariable2;
        ConstraintAnchor constraintAnchor3;
        SolverVariable solverVariable3;
        boolean z17;
        int i13;
        SolverVariable solverVariable4;
        SolverVariable solverVariable5;
        SolverVariable solverVariable6;
        SolverVariable solverVariable7;
        int i14;
        int i15;
        int i16;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        ConstraintWidget constraintWidget;
        int i17;
        int i18;
        ConstraintAnchor constraintAnchor4;
        boolean z22;
        int i19;
        boolean z23;
        int i20;
        int i21;
        HashSet hashSet;
        boolean z24;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        boolean z25;
        boolean z26;
        int i27;
        LinearSystem linearSystem2 = linearSystem;
        int i28 = i8;
        int i29 = i9;
        SolverVariable createObjectVariable3 = linearSystem2.createObjectVariable(constraintAnchor);
        SolverVariable createObjectVariable4 = linearSystem2.createObjectVariable(constraintAnchor2);
        SolverVariable createObjectVariable5 = linearSystem2.createObjectVariable(constraintAnchor.mTarget);
        SolverVariable createObjectVariable6 = linearSystem2.createObjectVariable(constraintAnchor2.mTarget);
        boolean isConnected = constraintAnchor.isConnected();
        boolean isConnected2 = constraintAnchor2.isConnected();
        boolean isConnected3 = this.mCenter.isConnected();
        int i30 = isConnected2 ? (isConnected ? 1 : 0) + 1 : isConnected ? 1 : 0;
        if (isConnected3) {
            i30++;
        }
        int i31 = i30;
        int i32 = z6 ? 3 : i6;
        int ordinal = SolverVariable$Type$EnumUnboxingSharedUtility.ordinal(i);
        boolean z27 = (ordinal == 0 || ordinal == 1 || ordinal != 2 || i32 == 4) ? false : true;
        int i33 = this.mWidthOverride;
        if (i33 == -1 || !z) {
            i33 = i3;
            z12 = z27;
        } else {
            this.mWidthOverride = -1;
            z12 = false;
        }
        int i34 = this.mHeightOverride;
        if (i34 == -1 || z) {
            z13 = z12;
        } else {
            this.mHeightOverride = -1;
            i33 = i34;
            z13 = false;
        }
        boolean z28 = z13;
        if (this.mVisibility == 8) {
            z14 = false;
            i10 = 0;
        } else {
            i10 = i33;
            z14 = z28;
        }
        if (z11) {
            if (!isConnected && !isConnected2 && !isConnected3) {
                linearSystem2.addEquality(createObjectVariable3, i2);
            } else if (isConnected && !isConnected2) {
                z15 = z14;
                i11 = 8;
                linearSystem2.addEquality(createObjectVariable3, createObjectVariable5, constraintAnchor.getMargin(), 8);
            }
            z15 = z14;
            i11 = 8;
        } else {
            z15 = z14;
            i11 = 8;
        }
        if (z15) {
            if (i31 == 2 || z6 || !(i32 == 1 || i32 == 0)) {
                if (i28 == -2) {
                    i28 = i10;
                }
                if (i29 == -2) {
                    i29 = i10;
                }
                if (i10 > 0 && i32 != 1) {
                    i10 = 0;
                }
                if (i28 > 0) {
                    linearSystem2.addGreaterThan(createObjectVariable4, createObjectVariable3, i28, 8);
                    i10 = Math.max(i10, i28);
                }
                if (i29 > 0) {
                    if (!z2 || i32 != 1) {
                        linearSystem2.addLowerThan(createObjectVariable4, createObjectVariable3, i29, 8);
                    }
                    i10 = Math.min(i10, i29);
                }
                if (i32 == 1) {
                    if (z2) {
                        linearSystem2.addEquality(createObjectVariable4, createObjectVariable3, i10, 8);
                    } else if (z8) {
                        linearSystem2.addEquality(createObjectVariable4, createObjectVariable3, i10, 5);
                        linearSystem2.addLowerThan(createObjectVariable4, createObjectVariable3, i10, 8);
                    } else {
                        linearSystem2.addEquality(createObjectVariable4, createObjectVariable3, i10, 5);
                        linearSystem2.addLowerThan(createObjectVariable4, createObjectVariable3, i10, 8);
                    }
                } else if (i32 == 2) {
                    int i35 = constraintAnchor.mType;
                    if (i35 != 3 && i35 != 5) {
                        createObjectVariable = linearSystem2.createObjectVariable(this.mParent.getAnchor(2));
                        createObjectVariable2 = linearSystem2.createObjectVariable(this.mParent.getAnchor(4));
                    } else {
                        createObjectVariable = linearSystem2.createObjectVariable(this.mParent.getAnchor(3));
                        createObjectVariable2 = linearSystem2.createObjectVariable(this.mParent.getAnchor(5));
                    }
                    ArrayRow createRow = linearSystem2.createRow();
                    int i36 = i28;
                    createRow.variables.put(createObjectVariable4, -1.0f);
                    createRow.variables.put(createObjectVariable3, 1.0f);
                    createRow.variables.put(createObjectVariable2, f2);
                    createRow.variables.put(createObjectVariable, -f2);
                    linearSystem2.addConstraint(createRow);
                    if (z2) {
                        z15 = false;
                    }
                    z16 = z4;
                    i12 = i36;
                } else {
                    i12 = i28;
                    z16 = true;
                }
            } else {
                int max = Math.max(i28, i10);
                if (i29 > 0) {
                    max = Math.min(i29, max);
                }
                linearSystem2.addEquality(createObjectVariable4, createObjectVariable3, max, 8);
                z16 = z4;
                i12 = i28;
                z15 = false;
            }
            if (z11 || z8) {
                boolean z29 = z16;
                if (i31 >= 2 && z2 && z29) {
                    linearSystem2.addGreaterThan(createObjectVariable3, solverVariable, 0, 8);
                    ConstraintAnchor constraintAnchor5 = this.mBaseline;
                    boolean z30 = z || constraintAnchor5.mTarget == null;
                    if (!z && (constraintAnchor3 = constraintAnchor5.mTarget) != null) {
                        ConstraintWidget constraintWidget2 = constraintAnchor3.mOwner;
                        if (constraintWidget2.mDimensionRatio != 0.0f) {
                            int[] iArr = constraintWidget2.mListDimensionBehaviors;
                            if (iArr[0] == 3 && iArr[1] == 3) {
                                z30 = true;
                            }
                        }
                        z30 = false;
                    }
                    if (z30) {
                        linearSystem2.addGreaterThan(solverVariable2, createObjectVariable4, 0, 8);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!isConnected && !isConnected2 && !isConnected3) {
                constraintAnchor4 = constraintAnchor2;
                solverVariable6 = createObjectVariable4;
                z17 = z16;
                solverVariable3 = createObjectVariable6;
            } else if (!isConnected || isConnected2) {
                if (isConnected || !isConnected2) {
                    solverVariable3 = createObjectVariable6;
                    if (isConnected && isConnected2) {
                        ConstraintWidget constraintWidget3 = constraintAnchor.mTarget.mOwner;
                        ConstraintWidget constraintWidget4 = constraintAnchor2.mTarget.mOwner;
                        z17 = z16;
                        ConstraintWidget constraintWidget5 = this.mParent;
                        int i37 = 6;
                        if (z15) {
                            if (i32 == 0) {
                                if (i29 != 0 || i12 != 0) {
                                    i25 = 5;
                                    i26 = 5;
                                    z25 = true;
                                    z26 = false;
                                    z19 = true;
                                } else if (createObjectVariable5.isFinalValue && solverVariable3.isFinalValue) {
                                    linearSystem2.addEquality(createObjectVariable3, createObjectVariable5, constraintAnchor.getMargin(), 8);
                                    linearSystem2.addEquality(createObjectVariable4, solverVariable3, -constraintAnchor2.getMargin(), 8);
                                    return;
                                } else {
                                    i25 = 8;
                                    i26 = 8;
                                    z25 = false;
                                    z26 = true;
                                    z19 = false;
                                }
                                if ((constraintWidget3 instanceof Barrier) || (constraintWidget4 instanceof Barrier)) {
                                    linearSystem2 = linearSystem;
                                    i13 = i32;
                                    solverVariable5 = createObjectVariable3;
                                    solverVariable6 = createObjectVariable4;
                                    z20 = z26;
                                    solverVariable4 = solverVariable2;
                                    i15 = i25;
                                    solverVariable7 = createObjectVariable5;
                                    i14 = 6;
                                    z18 = z25;
                                    i16 = 4;
                                    if (z19 || solverVariable7 != solverVariable3 || constraintWidget3 == constraintWidget5) {
                                        z21 = true;
                                    } else {
                                        z19 = false;
                                        z21 = false;
                                    }
                                    if (z18) {
                                        constraintWidget = constraintWidget4;
                                        i17 = i12;
                                        i18 = i13;
                                        constraintAnchor4 = constraintAnchor2;
                                        z22 = z2;
                                    } else {
                                        if (z15 || z7 || z9 || solverVariable7 != solverVariable || solverVariable3 != solverVariable4) {
                                            z22 = z2;
                                            z24 = z21;
                                            i22 = i15;
                                        } else {
                                            i14 = 8;
                                            z22 = false;
                                            i22 = 8;
                                            z24 = false;
                                        }
                                        SolverVariable solverVariable8 = solverVariable7;
                                        i17 = i12;
                                        i18 = i13;
                                        constraintWidget = constraintWidget4;
                                        constraintAnchor4 = constraintAnchor2;
                                        linearSystem2.addCentering(solverVariable5, solverVariable8, constraintAnchor.getMargin(), f, solverVariable3, solverVariable6, constraintAnchor2.getMargin(), i14);
                                        solverVariable7 = solverVariable8;
                                        i15 = i22;
                                        z21 = z24;
                                    }
                                    if (this.mVisibility != 8 && ((hashSet = constraintAnchor4.mDependents) == null || hashSet.size() <= 0)) {
                                        return;
                                    }
                                    if (z19) {
                                        if (z22 && solverVariable7 != solverVariable3 && !z15 && ((constraintWidget3 instanceof Barrier) || (constraintWidget instanceof Barrier))) {
                                            i15 = 6;
                                        }
                                        linearSystem2.addGreaterThan(solverVariable5, solverVariable7, constraintAnchor.getMargin(), i15);
                                        linearSystem2.addLowerThan(solverVariable6, solverVariable3, -constraintAnchor4.getMargin(), i15);
                                    }
                                    if (z22 || !z10 || (constraintWidget3 instanceof Barrier) || (constraintWidget instanceof Barrier) || constraintWidget == constraintWidget5) {
                                        i19 = i16;
                                        z23 = z21;
                                    } else {
                                        i19 = 6;
                                        i15 = 6;
                                        z23 = true;
                                    }
                                    if (z23) {
                                        if (z20 && (!z9 || z3)) {
                                            if (constraintWidget3 != constraintWidget5 && constraintWidget != constraintWidget5) {
                                                i37 = i19;
                                            }
                                            if ((constraintWidget3 instanceof Guideline) || (constraintWidget instanceof Guideline)) {
                                                i37 = 5;
                                            }
                                            if ((constraintWidget3 instanceof Barrier) || (constraintWidget instanceof Barrier)) {
                                                i37 = 5;
                                            }
                                            i19 = Math.max(z9 ? 5 : i37, i19);
                                        }
                                        if (z22) {
                                            i19 = Math.min(i15, i19);
                                            if (z6 && !z9 && (constraintWidget3 == constraintWidget5 || constraintWidget == constraintWidget5)) {
                                                i21 = 4;
                                                linearSystem2.addEquality(solverVariable5, solverVariable7, constraintAnchor.getMargin(), i21);
                                                linearSystem2.addEquality(solverVariable6, solverVariable3, -constraintAnchor4.getMargin(), i21);
                                            }
                                        }
                                        i21 = i19;
                                        linearSystem2.addEquality(solverVariable5, solverVariable7, constraintAnchor.getMargin(), i21);
                                        linearSystem2.addEquality(solverVariable6, solverVariable3, -constraintAnchor4.getMargin(), i21);
                                    }
                                    if (z22) {
                                        int margin = solverVariable == solverVariable7 ? constraintAnchor.getMargin() : 0;
                                        if (solverVariable7 != solverVariable) {
                                            linearSystem2.addGreaterThan(solverVariable5, solverVariable, margin, 5);
                                        }
                                    }
                                    if (z22 && z15 && i4 == 0 && i17 == 0) {
                                        if (!z15 && i18 == 3) {
                                            linearSystem2.addGreaterThan(solverVariable6, solverVariable5, 0, 8);
                                        } else {
                                            i20 = 5;
                                            linearSystem2.addGreaterThan(solverVariable6, solverVariable5, 0, 5);
                                        }
                                    }
                                    i20 = 5;
                                } else {
                                    linearSystem2 = linearSystem;
                                    solverVariable5 = createObjectVariable3;
                                    solverVariable6 = createObjectVariable4;
                                    z20 = z26;
                                    i15 = i25;
                                    solverVariable7 = createObjectVariable5;
                                    i14 = 6;
                                    z18 = z25;
                                    i16 = i26;
                                    i13 = i32;
                                    solverVariable4 = solverVariable2;
                                    if (z19) {
                                    }
                                    z21 = true;
                                    if (z18) {
                                    }
                                    if (this.mVisibility != 8) {
                                    }
                                    if (z19) {
                                    }
                                    if (z22) {
                                    }
                                    i19 = i16;
                                    z23 = z21;
                                    if (z23) {
                                    }
                                    if (z22) {
                                    }
                                    if (z22) {
                                        if (!z15) {
                                        }
                                        i20 = 5;
                                        linearSystem2.addGreaterThan(solverVariable6, solverVariable5, 0, 5);
                                    }
                                    i20 = 5;
                                }
                            } else {
                                if (i32 == 2) {
                                    if ((constraintWidget3 instanceof Barrier) || (constraintWidget4 instanceof Barrier)) {
                                        linearSystem2 = linearSystem;
                                        i13 = i32;
                                        solverVariable5 = createObjectVariable3;
                                        solverVariable6 = createObjectVariable4;
                                        solverVariable7 = createObjectVariable5;
                                        i14 = 6;
                                        i15 = 5;
                                    } else {
                                        linearSystem2 = linearSystem;
                                        i13 = i32;
                                        solverVariable5 = createObjectVariable3;
                                        solverVariable6 = createObjectVariable4;
                                        solverVariable7 = createObjectVariable5;
                                        i14 = 6;
                                        i15 = 5;
                                        i16 = 5;
                                        z18 = true;
                                        z19 = true;
                                        z20 = false;
                                        solverVariable4 = solverVariable2;
                                        if (z19) {
                                        }
                                        z21 = true;
                                        if (z18) {
                                        }
                                        if (this.mVisibility != 8) {
                                        }
                                        if (z19) {
                                        }
                                        if (z22) {
                                        }
                                        i19 = i16;
                                        z23 = z21;
                                        if (z23) {
                                        }
                                        if (z22) {
                                        }
                                        if (z22) {
                                        }
                                        i20 = 5;
                                    }
                                } else if (i32 == 1) {
                                    linearSystem2 = linearSystem;
                                    i13 = i32;
                                    solverVariable5 = createObjectVariable3;
                                    solverVariable6 = createObjectVariable4;
                                    solverVariable7 = createObjectVariable5;
                                    i14 = 6;
                                    i15 = 8;
                                } else if (i32 == 3) {
                                    i13 = i32;
                                    if (this.mResolvedDimensionRatioSide != -1) {
                                        if (z6) {
                                            if (i7 == 2 || i7 == 1) {
                                                i23 = 5;
                                                i24 = 4;
                                            } else {
                                                i23 = 8;
                                                i24 = 5;
                                            }
                                            i16 = i24;
                                            solverVariable5 = createObjectVariable3;
                                            solverVariable6 = createObjectVariable4;
                                            solverVariable7 = createObjectVariable5;
                                            i14 = 6;
                                            z18 = true;
                                            z19 = true;
                                            z20 = true;
                                            solverVariable4 = solverVariable2;
                                        } else if (i29 > 0) {
                                            linearSystem2 = linearSystem;
                                            solverVariable4 = solverVariable2;
                                            solverVariable5 = createObjectVariable3;
                                            solverVariable6 = createObjectVariable4;
                                            solverVariable7 = createObjectVariable5;
                                            i14 = 6;
                                            i15 = 5;
                                        } else {
                                            if (i29 != 0 || i12 != 0) {
                                                linearSystem2 = linearSystem;
                                                solverVariable4 = solverVariable2;
                                                solverVariable5 = createObjectVariable3;
                                                solverVariable6 = createObjectVariable4;
                                                solverVariable7 = createObjectVariable5;
                                                i14 = 6;
                                                i15 = 5;
                                                i16 = 4;
                                            } else if (z9) {
                                                i23 = (constraintWidget3 == constraintWidget5 || constraintWidget4 == constraintWidget5) ? 5 : 4;
                                                solverVariable4 = solverVariable2;
                                                solverVariable5 = createObjectVariable3;
                                                solverVariable6 = createObjectVariable4;
                                                solverVariable7 = createObjectVariable5;
                                                i14 = 6;
                                                i16 = 4;
                                                z18 = true;
                                                z19 = true;
                                                z20 = true;
                                            } else {
                                                linearSystem2 = linearSystem;
                                                solverVariable4 = solverVariable2;
                                                solverVariable5 = createObjectVariable3;
                                                solverVariable6 = createObjectVariable4;
                                                solverVariable7 = createObjectVariable5;
                                                i14 = 6;
                                                i15 = 5;
                                                i16 = 8;
                                            }
                                            z18 = true;
                                            z19 = true;
                                            z20 = true;
                                            if (z19) {
                                            }
                                            z21 = true;
                                            if (z18) {
                                            }
                                            if (this.mVisibility != 8) {
                                            }
                                            if (z19) {
                                            }
                                            if (z22) {
                                            }
                                            i19 = i16;
                                            z23 = z21;
                                            if (z23) {
                                            }
                                            if (z22) {
                                            }
                                            if (z22) {
                                            }
                                            i20 = 5;
                                        }
                                        i15 = i23;
                                        linearSystem2 = linearSystem;
                                        if (z19) {
                                        }
                                        z21 = true;
                                        if (z18) {
                                        }
                                        if (this.mVisibility != 8) {
                                        }
                                        if (z19) {
                                        }
                                        if (z22) {
                                        }
                                        i19 = i16;
                                        z23 = z21;
                                        if (z23) {
                                        }
                                        if (z22) {
                                        }
                                        if (z22) {
                                        }
                                        i20 = 5;
                                    } else if (z9) {
                                        linearSystem2 = linearSystem;
                                        solverVariable4 = solverVariable2;
                                        solverVariable5 = createObjectVariable3;
                                        solverVariable6 = createObjectVariable4;
                                        solverVariable7 = createObjectVariable5;
                                        i15 = 8;
                                        i14 = z2 ? 5 : 4;
                                    } else {
                                        linearSystem2 = linearSystem;
                                        solverVariable4 = solverVariable2;
                                        solverVariable5 = createObjectVariable3;
                                        solverVariable6 = createObjectVariable4;
                                        solverVariable7 = createObjectVariable5;
                                        i15 = 8;
                                        i14 = 8;
                                    }
                                    i16 = 5;
                                    z18 = true;
                                    z19 = true;
                                    z20 = true;
                                    if (z19) {
                                    }
                                    z21 = true;
                                    if (z18) {
                                    }
                                    if (this.mVisibility != 8) {
                                    }
                                    if (z19) {
                                    }
                                    if (z22) {
                                    }
                                    i19 = i16;
                                    z23 = z21;
                                    if (z23) {
                                    }
                                    if (z22) {
                                    }
                                    if (z22) {
                                    }
                                    i20 = 5;
                                } else {
                                    i13 = i32;
                                    linearSystem2 = linearSystem;
                                    solverVariable4 = solverVariable2;
                                    solverVariable5 = createObjectVariable3;
                                    solverVariable6 = createObjectVariable4;
                                    solverVariable7 = createObjectVariable5;
                                    i14 = 6;
                                    i15 = 5;
                                    i16 = 4;
                                    z18 = false;
                                    z19 = false;
                                }
                                i16 = 4;
                                z18 = true;
                                z19 = true;
                                z20 = false;
                                solverVariable4 = solverVariable2;
                                if (z19) {
                                }
                                z21 = true;
                                if (z18) {
                                }
                                if (this.mVisibility != 8) {
                                }
                                if (z19) {
                                }
                                if (z22) {
                                }
                                i19 = i16;
                                z23 = z21;
                                if (z23) {
                                }
                                if (z22) {
                                }
                                if (z22) {
                                }
                                i20 = 5;
                            }
                            i27 = i20;
                            if (z22 && z17) {
                                int margin2 = constraintAnchor4.mTarget != null ? constraintAnchor4.getMargin() : 0;
                                if (solverVariable3 != solverVariable2) {
                                    linearSystem2.addGreaterThan(solverVariable2, solverVariable6, margin2, i27);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        i13 = i32;
                        if (createObjectVariable5.isFinalValue && solverVariable3.isFinalValue) {
                            linearSystem.addCentering(createObjectVariable3, createObjectVariable5, constraintAnchor.getMargin(), f, solverVariable3, createObjectVariable4, constraintAnchor2.getMargin(), 8);
                            if (z2 && z17) {
                                int margin3 = constraintAnchor2.mTarget != null ? constraintAnchor2.getMargin() : 0;
                                if (solverVariable3 != solverVariable2) {
                                    linearSystem.addGreaterThan(solverVariable2, createObjectVariable4, margin3, 5);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        linearSystem2 = linearSystem;
                        solverVariable4 = solverVariable2;
                        solverVariable5 = createObjectVariable3;
                        solverVariable6 = createObjectVariable4;
                        solverVariable7 = createObjectVariable5;
                        i14 = 6;
                        i15 = 5;
                        i16 = 4;
                        z18 = true;
                        z19 = true;
                        z20 = false;
                        if (z19) {
                        }
                        z21 = true;
                        if (z18) {
                        }
                        if (this.mVisibility != 8) {
                        }
                        if (z19) {
                        }
                        if (z22) {
                        }
                        i19 = i16;
                        z23 = z21;
                        if (z23) {
                        }
                        if (z22) {
                        }
                        if (z22) {
                        }
                        i20 = 5;
                        i27 = i20;
                        if (z22) {
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    solverVariable3 = createObjectVariable6;
                    linearSystem2.addEquality(createObjectVariable4, solverVariable3, -constraintAnchor2.getMargin(), 8);
                    if (z2) {
                        linearSystem2.addGreaterThan(createObjectVariable3, solverVariable, 0, 5);
                        constraintAnchor4 = constraintAnchor2;
                        i20 = 5;
                        solverVariable6 = createObjectVariable4;
                        z17 = z16;
                        z22 = z2;
                        i27 = i20;
                        if (z22) {
                        }
                    }
                }
                constraintAnchor4 = constraintAnchor2;
                solverVariable6 = createObjectVariable4;
                z17 = z16;
            } else {
                constraintAnchor4 = constraintAnchor2;
                solverVariable6 = createObjectVariable4;
                z17 = z16;
                solverVariable3 = createObjectVariable6;
                z22 = z2;
                i27 = (z2 && (constraintAnchor.mTarget.mOwner instanceof Barrier)) ? 8 : 5;
                if (z22) {
                }
            }
            i20 = 5;
            z22 = z2;
            i27 = i20;
            if (z22) {
            }
        } else if (z5) {
            linearSystem2.addEquality(createObjectVariable4, createObjectVariable3, 0, 3);
            if (i4 > 0) {
                linearSystem2.addGreaterThan(createObjectVariable4, createObjectVariable3, i4, i11);
            }
            if (i5 < Integer.MAX_VALUE) {
                linearSystem2.addLowerThan(createObjectVariable4, createObjectVariable3, i5, i11);
            }
        } else {
            linearSystem2.addEquality(createObjectVariable4, createObjectVariable3, i10, i11);
        }
        z16 = z4;
        i12 = i28;
        if (z11) {
        }
        boolean z292 = z16;
        if (i31 >= 2) {
        }
    }

    public final void connect(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i) {
        if (constraintAnchor.mOwner == this) {
            connect(constraintAnchor.mType, constraintAnchor2.mOwner, constraintAnchor2.mType, i);
        }
    }

    public final void createObjectVariables(LinearSystem linearSystem) {
        linearSystem.createObjectVariable(this.mLeft);
        linearSystem.createObjectVariable(this.mTop);
        linearSystem.createObjectVariable(this.mRight);
        linearSystem.createObjectVariable(this.mBottom);
        if (this.mBaselineDistance > 0) {
            linearSystem.createObjectVariable(this.mBaseline);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun, androidx.constraintlayout.core.widgets.analyzer.WidgetRun] */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun] */
    public final void ensureWidgetRuns() {
        if (this.horizontalRun == null) {
            ?? widgetRun = new WidgetRun(this);
            widgetRun.start.type = 4;
            widgetRun.end.type = 5;
            widgetRun.orientation = 0;
            this.horizontalRun = widgetRun;
        }
        if (this.verticalRun == null) {
            ?? widgetRun2 = new WidgetRun(this);
            DependencyNode dependencyNode = new DependencyNode(widgetRun2);
            widgetRun2.baseline = dependencyNode;
            widgetRun2.baselineDimension = null;
            widgetRun2.start.type = 6;
            widgetRun2.end.type = 7;
            dependencyNode.type = 8;
            widgetRun2.orientation = 1;
            this.verticalRun = widgetRun2;
        }
    }

    public ConstraintAnchor getAnchor(int i) {
        switch (SolverVariable$Type$EnumUnboxingSharedUtility.ordinal(i)) {
            case 0:
                return null;
            case 1:
                return this.mLeft;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return this.mTop;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return this.mRight;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return this.mBottom;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return this.mBaseline;
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return this.mCenter;
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                return this.mCenterX;
            case 8:
                return this.mCenterY;
            default:
                throw new AssertionError(Fragment$$ExternalSyntheticOutline0.name(i));
        }
    }

    public final int getDimensionBehaviour(int i) {
        int[] iArr = this.mListDimensionBehaviors;
        if (i == 0) {
            return iArr[0];
        }
        if (i != 1) {
            return 0;
        }
        return iArr[1];
    }

    public final int getHeight() {
        if (this.mVisibility == 8) {
            return 0;
        }
        return this.mHeight;
    }

    public final ConstraintWidget getNextChainMember(int i) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i == 0) {
            ConstraintAnchor constraintAnchor3 = this.mRight;
            ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
            if (constraintAnchor4 != null && constraintAnchor4.mTarget == constraintAnchor3) {
                return constraintAnchor4.mOwner;
            }
            return null;
        }
        if (i == 1 && (constraintAnchor2 = (constraintAnchor = this.mBottom).mTarget) != null && constraintAnchor2.mTarget == constraintAnchor) {
            return constraintAnchor2.mOwner;
        }
        return null;
    }

    public final ConstraintWidget getPreviousChainMember(int i) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i == 0) {
            ConstraintAnchor constraintAnchor3 = this.mLeft;
            ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
            if (constraintAnchor4 != null && constraintAnchor4.mTarget == constraintAnchor3) {
                return constraintAnchor4.mOwner;
            }
            return null;
        }
        if (i == 1 && (constraintAnchor2 = (constraintAnchor = this.mTop).mTarget) != null && constraintAnchor2.mTarget == constraintAnchor) {
            return constraintAnchor2.mOwner;
        }
        return null;
    }

    public final int getWidth() {
        if (this.mVisibility == 8) {
            return 0;
        }
        return this.mWidth;
    }

    public final int getX() {
        ConstraintWidget constraintWidget = this.mParent;
        if (constraintWidget != null && (constraintWidget instanceof ConstraintWidgetContainer)) {
            return ((ConstraintWidgetContainer) constraintWidget).mPaddingLeft + this.mX;
        }
        return this.mX;
    }

    public final int getY() {
        ConstraintWidget constraintWidget = this.mParent;
        if (constraintWidget != null && (constraintWidget instanceof ConstraintWidgetContainer)) {
            return ((ConstraintWidgetContainer) constraintWidget).mPaddingTop + this.mY;
        }
        return this.mY;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean hasDanglingDimension(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (i == 0) {
            if (this.mLeft.mTarget != null) {
                i5 = 1;
            } else {
                i5 = 0;
            }
            if (this.mRight.mTarget != null) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            if (i5 + i6 >= 2) {
                return false;
            }
            return true;
        }
        if (this.mTop.mTarget != null) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (this.mBottom.mTarget != null) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        int i7 = i2 + i3;
        if (this.mBaseline.mTarget != null) {
            i4 = 1;
        } else {
            i4 = 0;
        }
        if (i7 + i4 < 2) {
        }
    }

    public final boolean hasResolvedTargets(int i, int i2) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        if (i == 0) {
            ConstraintAnchor constraintAnchor5 = this.mLeft;
            ConstraintAnchor constraintAnchor6 = constraintAnchor5.mTarget;
            if (constraintAnchor6 != null && constraintAnchor6.mHasFinalValue && (constraintAnchor4 = (constraintAnchor3 = this.mRight).mTarget) != null && constraintAnchor4.mHasFinalValue) {
                if ((constraintAnchor4.getFinalValue() - constraintAnchor3.getMargin()) - (constraintAnchor5.getMargin() + constraintAnchor5.mTarget.getFinalValue()) >= i2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        ConstraintAnchor constraintAnchor7 = this.mTop;
        ConstraintAnchor constraintAnchor8 = constraintAnchor7.mTarget;
        if (constraintAnchor8 != null && constraintAnchor8.mHasFinalValue && (constraintAnchor2 = (constraintAnchor = this.mBottom).mTarget) != null && constraintAnchor2.mHasFinalValue) {
            if ((constraintAnchor2.getFinalValue() - constraintAnchor.getMargin()) - (constraintAnchor7.getMargin() + constraintAnchor7.mTarget.getFinalValue()) >= i2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void immediateConnect(int i, int i2, int i3, int i4, ConstraintWidget constraintWidget) {
        getAnchor(i).connect(constraintWidget.getAnchor(i2), i3, i4, true);
    }

    public final boolean isChainHead(int i) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        int i2 = i * 2;
        ConstraintAnchor[] constraintAnchorArr = this.mListAnchors;
        ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i2];
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        if (constraintAnchor4 != null && constraintAnchor4.mTarget != constraintAnchor3 && (constraintAnchor2 = (constraintAnchor = constraintAnchorArr[i2 + 1]).mTarget) != null && constraintAnchor2.mTarget == constraintAnchor) {
            return true;
        }
        return false;
    }

    public final boolean isInHorizontalChain() {
        ConstraintAnchor constraintAnchor = this.mLeft;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        if (constraintAnchor2 == null || constraintAnchor2.mTarget != constraintAnchor) {
            ConstraintAnchor constraintAnchor3 = this.mRight;
            ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
            if (constraintAnchor4 != null && constraintAnchor4.mTarget == constraintAnchor3) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean isInVerticalChain() {
        ConstraintAnchor constraintAnchor = this.mTop;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        if (constraintAnchor2 == null || constraintAnchor2.mTarget != constraintAnchor) {
            ConstraintAnchor constraintAnchor3 = this.mBottom;
            ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
            if (constraintAnchor4 != null && constraintAnchor4.mTarget == constraintAnchor3) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean isMeasureRequested() {
        if (this.mMeasureRequested && this.mVisibility != 8) {
            return true;
        }
        return false;
    }

    public boolean isResolvedHorizontally() {
        if (!this.resolvedHorizontal) {
            if (!this.mLeft.mHasFinalValue || !this.mRight.mHasFinalValue) {
                return false;
            }
            return true;
        }
        return true;
    }

    public boolean isResolvedVertically() {
        if (!this.resolvedVertical) {
            if (!this.mTop.mHasFinalValue || !this.mBottom.mHasFinalValue) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void reset() {
        this.mLeft.reset();
        this.mTop.reset();
        this.mRight.reset();
        this.mBottom.reset();
        this.mBaseline.reset();
        this.mCenterX.reset();
        this.mCenterY.reset();
        this.mCenter.reset();
        this.mParent = null;
        this.mCircleConstraintAngle = 0.0f;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mX = 0;
        this.mY = 0;
        this.mBaselineDistance = 0;
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mHorizontalBiasPercent = 0.5f;
        this.mVerticalBiasPercent = 0.5f;
        int[] iArr = this.mListDimensionBehaviors;
        iArr[0] = 1;
        iArr[1] = 1;
        this.mCompanionWidget = null;
        this.mVisibility = 0;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        float[] fArr = this.mWeight;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        int[] iArr2 = this.mMaxDimension;
        iArr2[0] = Integer.MAX_VALUE;
        iArr2[1] = Integer.MAX_VALUE;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mMatchConstraintMaxWidth = Integer.MAX_VALUE;
        this.mMatchConstraintMaxHeight = Integer.MAX_VALUE;
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMinHeight = 0;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        boolean[] zArr = this.isTerminalWidget;
        zArr[0] = true;
        zArr[1] = true;
        this.mInVirtualLayout = false;
        boolean[] zArr2 = this.mIsInBarrier;
        zArr2[0] = false;
        zArr2[1] = false;
        this.mMeasureRequested = true;
        int[] iArr3 = this.mResolvedMatchConstraintDefault;
        iArr3[0] = 0;
        iArr3[1] = 0;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
    }

    public final void resetAnchors() {
        ConstraintWidget constraintWidget = this.mParent;
        if (constraintWidget != null && (constraintWidget instanceof ConstraintWidgetContainer)) {
            ((ConstraintWidgetContainer) constraintWidget).getClass();
        }
        ArrayList arrayList = this.mAnchors;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ConstraintAnchor) arrayList.get(i)).reset();
        }
    }

    public final void resetFinalResolution() {
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
        this.horizontalSolvingPass = false;
        this.verticalSolvingPass = false;
        ArrayList arrayList = this.mAnchors;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) arrayList.get(i);
            constraintAnchor.mHasFinalValue = false;
            constraintAnchor.mFinalValue = 0;
        }
    }

    public void resetSolverVariables(MenuHostHelper menuHostHelper) {
        this.mLeft.resetSolverVariable();
        this.mTop.resetSolverVariable();
        this.mRight.resetSolverVariable();
        this.mBottom.resetSolverVariable();
        this.mBaseline.resetSolverVariable();
        this.mCenter.resetSolverVariable();
        this.mCenterX.resetSolverVariable();
        this.mCenterY.resetSolverVariable();
    }

    public final void setBaselineDistance(int i) {
        boolean z;
        this.mBaselineDistance = i;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasBaseline = z;
    }

    public final void setFinalHorizontal(int i, int i2) {
        if (this.resolvedHorizontal) {
            return;
        }
        this.mLeft.setFinalValue(i);
        this.mRight.setFinalValue(i2);
        this.mX = i;
        this.mWidth = i2 - i;
        this.resolvedHorizontal = true;
    }

    public final void setFinalVertical(int i, int i2) {
        if (this.resolvedVertical) {
            return;
        }
        this.mTop.setFinalValue(i);
        this.mBottom.setFinalValue(i2);
        this.mY = i;
        this.mHeight = i2 - i;
        if (this.hasBaseline) {
            this.mBaseline.setFinalValue(i + this.mBaselineDistance);
        }
        this.resolvedVertical = true;
    }

    public final void setHeight(int i) {
        this.mHeight = i;
        int i2 = this.mMinHeight;
        if (i < i2) {
            this.mHeight = i2;
        }
    }

    public final void setHorizontalDimensionBehaviour(int i) {
        this.mListDimensionBehaviors[0] = i;
    }

    public final void setVerticalDimensionBehaviour(int i) {
        this.mListDimensionBehaviors[1] = i;
    }

    public final void setWidth(int i) {
        this.mWidth = i;
        int i2 = this.mMinWidth;
        if (i < i2) {
            this.mWidth = i2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = "";
        sb.append("");
        if (this.mDebugName != null) {
            str = "id: " + this.mDebugName + " ";
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.mX);
        sb.append(", ");
        sb.append(this.mY);
        sb.append(") - (");
        sb.append(this.mWidth);
        sb.append(" x ");
        sb.append(this.mHeight);
        sb.append(")");
        return sb.toString();
    }

    public void updateFromRuns(boolean z, boolean z2) {
        int i;
        int i2;
        HorizontalWidgetRun horizontalWidgetRun = this.horizontalRun;
        boolean z3 = z & horizontalWidgetRun.resolved;
        VerticalWidgetRun verticalWidgetRun = this.verticalRun;
        boolean z4 = z2 & verticalWidgetRun.resolved;
        int i3 = horizontalWidgetRun.start.value;
        int i4 = verticalWidgetRun.start.value;
        int i5 = horizontalWidgetRun.end.value;
        int i6 = verticalWidgetRun.end.value;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i6 = 0;
            i3 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (z3) {
            this.mX = i3;
        }
        if (z4) {
            this.mY = i4;
        }
        if (this.mVisibility == 8) {
            this.mWidth = 0;
            this.mHeight = 0;
            return;
        }
        int[] iArr = this.mListDimensionBehaviors;
        if (z3) {
            if (iArr[0] == 1 && i8 < (i2 = this.mWidth)) {
                i8 = i2;
            }
            this.mWidth = i8;
            int i10 = this.mMinWidth;
            if (i8 < i10) {
                this.mWidth = i10;
            }
        }
        if (z4) {
            if (iArr[1] == 1 && i9 < (i = this.mHeight)) {
                i9 = i;
            }
            this.mHeight = i9;
            int i11 = this.mMinHeight;
            if (i9 < i11) {
                this.mHeight = i11;
            }
        }
    }

    public void updateFromSolver(LinearSystem linearSystem, boolean z) {
        int i;
        int i2;
        VerticalWidgetRun verticalWidgetRun;
        HorizontalWidgetRun horizontalWidgetRun;
        linearSystem.getClass();
        int objectVariableValue = LinearSystem.getObjectVariableValue(this.mLeft);
        int objectVariableValue2 = LinearSystem.getObjectVariableValue(this.mTop);
        int objectVariableValue3 = LinearSystem.getObjectVariableValue(this.mRight);
        int objectVariableValue4 = LinearSystem.getObjectVariableValue(this.mBottom);
        if (z && (horizontalWidgetRun = this.horizontalRun) != null) {
            DependencyNode dependencyNode = horizontalWidgetRun.start;
            if (dependencyNode.resolved) {
                DependencyNode dependencyNode2 = horizontalWidgetRun.end;
                if (dependencyNode2.resolved) {
                    objectVariableValue = dependencyNode.value;
                    objectVariableValue3 = dependencyNode2.value;
                }
            }
        }
        if (z && (verticalWidgetRun = this.verticalRun) != null) {
            DependencyNode dependencyNode3 = verticalWidgetRun.start;
            if (dependencyNode3.resolved) {
                DependencyNode dependencyNode4 = verticalWidgetRun.end;
                if (dependencyNode4.resolved) {
                    objectVariableValue2 = dependencyNode3.value;
                    objectVariableValue4 = dependencyNode4.value;
                }
            }
        }
        int i3 = objectVariableValue4 - objectVariableValue2;
        if (objectVariableValue3 - objectVariableValue < 0 || i3 < 0 || objectVariableValue == Integer.MIN_VALUE || objectVariableValue == Integer.MAX_VALUE || objectVariableValue2 == Integer.MIN_VALUE || objectVariableValue2 == Integer.MAX_VALUE || objectVariableValue3 == Integer.MIN_VALUE || objectVariableValue3 == Integer.MAX_VALUE || objectVariableValue4 == Integer.MIN_VALUE || objectVariableValue4 == Integer.MAX_VALUE) {
            objectVariableValue = 0;
            objectVariableValue2 = 0;
            objectVariableValue3 = 0;
            objectVariableValue4 = 0;
        }
        int i4 = objectVariableValue3 - objectVariableValue;
        int i5 = objectVariableValue4 - objectVariableValue2;
        this.mX = objectVariableValue;
        this.mY = objectVariableValue2;
        if (this.mVisibility == 8) {
            this.mWidth = 0;
            this.mHeight = 0;
            return;
        }
        int[] iArr = this.mListDimensionBehaviors;
        int i6 = iArr[0];
        if (i6 == 1 && i4 < (i2 = this.mWidth)) {
            i4 = i2;
        }
        if (iArr[1] == 1 && i5 < (i = this.mHeight)) {
            i5 = i;
        }
        this.mWidth = i4;
        this.mHeight = i5;
        int i7 = this.mMinHeight;
        if (i5 < i7) {
            this.mHeight = i7;
        }
        int i8 = this.mMinWidth;
        if (i4 < i8) {
            this.mWidth = i8;
        }
        int i9 = this.mMatchConstraintMaxWidth;
        if (i9 > 0 && i6 == 3) {
            this.mWidth = Math.min(this.mWidth, i9);
        }
        int i10 = this.mMatchConstraintMaxHeight;
        if (i10 > 0 && iArr[1] == 3) {
            this.mHeight = Math.min(this.mHeight, i10);
        }
        int i11 = this.mWidth;
        if (i4 != i11) {
            this.mWidthOverride = i11;
        }
        int i12 = this.mHeight;
        if (i5 != i12) {
            this.mHeightOverride = i12;
        }
    }

    public final void connect(int i, ConstraintWidget constraintWidget, int i2, int i3) {
        boolean z;
        if (i == 7) {
            if (i2 != 7) {
                if (i2 == 2 || i2 == 4) {
                    connect(2, constraintWidget, i2, 0);
                    connect(4, constraintWidget, i2, 0);
                    getAnchor(7).connect(constraintWidget.getAnchor(i2), 0);
                    return;
                } else {
                    if (i2 == 3 || i2 == 5) {
                        connect(3, constraintWidget, i2, 0);
                        connect(5, constraintWidget, i2, 0);
                        getAnchor(7).connect(constraintWidget.getAnchor(i2), 0);
                        return;
                    }
                    return;
                }
            }
            ConstraintAnchor anchor = getAnchor(2);
            ConstraintAnchor anchor2 = getAnchor(4);
            ConstraintAnchor anchor3 = getAnchor(3);
            ConstraintAnchor anchor4 = getAnchor(5);
            boolean z2 = true;
            if ((anchor == null || !anchor.isConnected()) && (anchor2 == null || !anchor2.isConnected())) {
                connect(2, constraintWidget, 2, 0);
                connect(4, constraintWidget, 4, 0);
                z = true;
            } else {
                z = false;
            }
            if ((anchor3 == null || !anchor3.isConnected()) && (anchor4 == null || !anchor4.isConnected())) {
                connect(3, constraintWidget, 3, 0);
                connect(5, constraintWidget, 5, 0);
            } else {
                z2 = false;
            }
            if (z && z2) {
                getAnchor(7).connect(constraintWidget.getAnchor(7), 0);
                return;
            } else if (z) {
                getAnchor(8).connect(constraintWidget.getAnchor(8), 0);
                return;
            } else {
                if (z2) {
                    getAnchor(9).connect(constraintWidget.getAnchor(9), 0);
                    return;
                }
                return;
            }
        }
        if (i == 8 && (i2 == 2 || i2 == 4)) {
            ConstraintAnchor anchor5 = getAnchor(2);
            ConstraintAnchor anchor6 = constraintWidget.getAnchor(i2);
            ConstraintAnchor anchor7 = getAnchor(4);
            anchor5.connect(anchor6, 0);
            anchor7.connect(anchor6, 0);
            getAnchor(8).connect(anchor6, 0);
            return;
        }
        if (i == 9 && (i2 == 3 || i2 == 5)) {
            ConstraintAnchor anchor8 = constraintWidget.getAnchor(i2);
            getAnchor(3).connect(anchor8, 0);
            getAnchor(5).connect(anchor8, 0);
            getAnchor(9).connect(anchor8, 0);
            return;
        }
        if (i == 8 && i2 == 8) {
            getAnchor(2).connect(constraintWidget.getAnchor(2), 0);
            getAnchor(4).connect(constraintWidget.getAnchor(4), 0);
            getAnchor(8).connect(constraintWidget.getAnchor(i2), 0);
            return;
        }
        if (i == 9 && i2 == 9) {
            getAnchor(3).connect(constraintWidget.getAnchor(3), 0);
            getAnchor(5).connect(constraintWidget.getAnchor(5), 0);
            getAnchor(9).connect(constraintWidget.getAnchor(i2), 0);
            return;
        }
        ConstraintAnchor anchor9 = getAnchor(i);
        ConstraintAnchor anchor10 = constraintWidget.getAnchor(i2);
        if (anchor9.isValidConnection(anchor10)) {
            if (i == 6) {
                ConstraintAnchor anchor11 = getAnchor(3);
                ConstraintAnchor anchor12 = getAnchor(5);
                if (anchor11 != null) {
                    anchor11.reset();
                }
                if (anchor12 != null) {
                    anchor12.reset();
                }
            } else if (i == 3 || i == 5) {
                ConstraintAnchor anchor13 = getAnchor(6);
                if (anchor13 != null) {
                    anchor13.reset();
                }
                ConstraintAnchor anchor14 = getAnchor(7);
                if (anchor14.mTarget != anchor10) {
                    anchor14.reset();
                }
                ConstraintAnchor opposite = getAnchor(i).getOpposite();
                ConstraintAnchor anchor15 = getAnchor(9);
                if (anchor15.isConnected()) {
                    opposite.reset();
                    anchor15.reset();
                }
            } else if (i == 2 || i == 4) {
                ConstraintAnchor anchor16 = getAnchor(7);
                if (anchor16.mTarget != anchor10) {
                    anchor16.reset();
                }
                ConstraintAnchor opposite2 = getAnchor(i).getOpposite();
                ConstraintAnchor anchor17 = getAnchor(8);
                if (anchor17.isConnected()) {
                    opposite2.reset();
                    anchor17.reset();
                }
            }
            anchor9.connect(anchor10, i3);
        }
    }
}
