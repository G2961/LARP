package androidx.constraintlayout.core;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.core.util.Pools$SimplePool;
import androidx.core.view.MenuHostHelper;
import com.portal.wg.lite.crypto.KeyPair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class LinearSystem {
    public static int POOL_SIZE = 1000;
    public static boolean USE_DEPENDENCY_ORDERING = false;
    public final MenuHostHelper mCache;
    public final PriorityGoalRow mGoal;
    public ArrayRow[] mRows;
    public ArrayRow mTempGoal;
    public boolean hasSimpleDefinition = false;
    public int mVariablesID = 0;
    public int TABLE_SIZE = 32;
    public int mMaxColumns = 32;
    public boolean newgraphOptimizer = false;
    public boolean[] mAlreadyTestedCandidates = new boolean[32];
    public int mNumColumns = 1;
    public int mNumRows = 0;
    public int mMaxRows = 32;
    public SolverVariable[] mPoolVariables = new SolverVariable[POOL_SIZE];
    public int mPoolVariablesCount = 0;

    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.constraintlayout.core.ArrayRow, java.lang.Object, androidx.constraintlayout.core.PriorityGoalRow] */
    public LinearSystem() {
        this.mRows = null;
        this.mRows = new ArrayRow[32];
        releaseRows();
        MenuHostHelper menuHostHelper = new MenuHostHelper(5);
        menuHostHelper.mOnInvalidateMenuCallback = new Pools$SimplePool();
        menuHostHelper.mMenuProviders = new Pools$SimplePool();
        menuHostHelper.mProviderToLifecycleContainers = new SolverVariable[32];
        this.mCache = menuHostHelper;
        ?? arrayRow = new ArrayRow(menuHostHelper);
        arrayRow.arrayGoals = new SolverVariable[128];
        arrayRow.sortArray = new SolverVariable[128];
        arrayRow.numGoals = 0;
        arrayRow.accessor = new KeyPair(4, (Object) arrayRow);
        this.mGoal = arrayRow;
        this.mTempGoal = new ArrayRow(menuHostHelper);
    }

    public static int getObjectVariableValue(Object obj) {
        SolverVariable solverVariable = ((ConstraintAnchor) obj).mSolverVariable;
        if (solverVariable != null) {
            return (int) (solverVariable.computedValue + 0.5f);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v0 */
    public final SolverVariable acquireSolverVariable(int i) {
        Pools$SimplePool pools$SimplePool = (Pools$SimplePool) this.mCache.mMenuProviders;
        int i2 = pools$SimplePool.mPoolSize;
        SolverVariable solverVariable = null;
        if (i2 > 0) {
            int i3 = i2 - 1;
            ?? r3 = pools$SimplePool.mPool;
            ?? r4 = r3[i3];
            r3[i3] = 0;
            pools$SimplePool.mPoolSize = i3;
            solverVariable = r4;
        }
        SolverVariable solverVariable2 = solverVariable;
        if (solverVariable2 == null) {
            solverVariable2 = new SolverVariable(i);
            solverVariable2.mType = i;
        } else {
            solverVariable2.reset();
            solverVariable2.mType = i;
        }
        int i4 = this.mPoolVariablesCount;
        int i5 = POOL_SIZE;
        if (i4 >= i5) {
            int i6 = i5 * 2;
            POOL_SIZE = i6;
            this.mPoolVariables = (SolverVariable[]) Arrays.copyOf(this.mPoolVariables, i6);
        }
        SolverVariable[] solverVariableArr = this.mPoolVariables;
        int i7 = this.mPoolVariablesCount;
        this.mPoolVariablesCount = i7 + 1;
        solverVariableArr[i7] = solverVariable2;
        return solverVariable2;
    }

    public final void addCentering(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2, int i3) {
        ArrayRow createRow = createRow();
        if (solverVariable2 == solverVariable3) {
            createRow.variables.put(solverVariable, 1.0f);
            createRow.variables.put(solverVariable4, 1.0f);
            createRow.variables.put(solverVariable2, -2.0f);
        } else if (f == 0.5f) {
            createRow.variables.put(solverVariable, 1.0f);
            createRow.variables.put(solverVariable2, -1.0f);
            createRow.variables.put(solverVariable3, -1.0f);
            createRow.variables.put(solverVariable4, 1.0f);
            if (i > 0 || i2 > 0) {
                createRow.constantValue = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            createRow.variables.put(solverVariable, -1.0f);
            createRow.variables.put(solverVariable2, 1.0f);
            createRow.constantValue = i;
        } else if (f >= 1.0f) {
            createRow.variables.put(solverVariable4, -1.0f);
            createRow.variables.put(solverVariable3, 1.0f);
            createRow.constantValue = -i2;
        } else {
            float f2 = 1.0f - f;
            createRow.variables.put(solverVariable, f2 * 1.0f);
            createRow.variables.put(solverVariable2, f2 * (-1.0f));
            createRow.variables.put(solverVariable3, (-1.0f) * f);
            createRow.variables.put(solverVariable4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                createRow.constantValue = (i2 * f) + ((-i) * f2);
            }
        }
        if (i3 != 8) {
            createRow.addError(this, i3);
        }
        addConstraint(createRow);
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d3, code lost:
    
        if (r4.usageInRowCount <= 1) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d6, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00e0, code lost:
    
        if (r4.usageInRowCount <= 1) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00f5, code lost:
    
        if (r4.usageInRowCount <= 1) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00f8, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0102, code lost:
    
        if (r4.usageInRowCount <= 1) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void addConstraint(ArrayRow arrayRow) {
        boolean z;
        boolean z2;
        SolverVariable solverVariable;
        SolverVariable pickPivotInVariables;
        if (this.mNumRows + 1 >= this.mMaxRows || this.mNumColumns + 1 >= this.mMaxColumns) {
            increaseTableSize();
        }
        if (!arrayRow.isSimpleDefinition) {
            ArrayList arrayList = arrayRow.variablesToUpdate;
            if (this.mRows.length != 0) {
                boolean z3 = false;
                while (!z3) {
                    int currentSize = arrayRow.variables.getCurrentSize();
                    for (int i = 0; i < currentSize; i++) {
                        SolverVariable variable = arrayRow.variables.getVariable(i);
                        if (variable.definitionId != -1 || variable.isFinalValue) {
                            arrayList.add(variable);
                        }
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i2 = 0; i2 < size; i2++) {
                            SolverVariable solverVariable2 = (SolverVariable) arrayList.get(i2);
                            if (solverVariable2.isFinalValue) {
                                arrayRow.updateFromFinalVariable(this, solverVariable2, true);
                            } else {
                                arrayRow.updateFromRow(this, this.mRows[solverVariable2.definitionId], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z3 = true;
                    }
                }
                if (arrayRow.variable != null && arrayRow.variables.getCurrentSize() == 0) {
                    arrayRow.isSimpleDefinition = true;
                    this.hasSimpleDefinition = true;
                }
            }
            if (!arrayRow.isEmpty()) {
                float f = arrayRow.constantValue;
                float f2 = 0.0f;
                if (f < 0.0f) {
                    arrayRow.constantValue = f * (-1.0f);
                    ArrayLinkedVariables arrayLinkedVariables = arrayRow.variables;
                    int i3 = arrayLinkedVariables.mHead;
                    for (int i4 = 0; i3 != -1 && i4 < arrayLinkedVariables.currentSize; i4++) {
                        float[] fArr = arrayLinkedVariables.mArrayValues;
                        fArr[i3] = fArr[i3] * (-1.0f);
                        i3 = arrayLinkedVariables.mArrayNextIndices[i3];
                    }
                }
                int currentSize2 = arrayRow.variables.getCurrentSize();
                float f3 = 0.0f;
                float f4 = 0.0f;
                SolverVariable solverVariable3 = null;
                SolverVariable solverVariable4 = null;
                int i5 = 0;
                boolean z4 = false;
                boolean z5 = false;
                while (i5 < currentSize2) {
                    float variableValue = arrayRow.variables.getVariableValue(i5);
                    SolverVariable variable2 = arrayRow.variables.getVariable(i5);
                    float f5 = f2;
                    if (variable2.mType == 1) {
                        if (solverVariable3 != null) {
                            if (f3 <= variableValue) {
                                if (!z4) {
                                    if (variable2.usageInRowCount > 1) {
                                    }
                                }
                            }
                            z4 = true;
                        }
                        solverVariable3 = variable2;
                        f3 = variableValue;
                    } else if (solverVariable3 == null && variableValue < f5) {
                        if (solverVariable4 != null) {
                            if (f4 <= variableValue) {
                                if (!z5) {
                                    if (variable2.usageInRowCount > 1) {
                                    }
                                }
                            }
                            z5 = true;
                        }
                        solverVariable4 = variable2;
                        f4 = variableValue;
                    }
                    i5++;
                    f2 = f5;
                }
                float f6 = f2;
                if (solverVariable3 == null) {
                    solverVariable3 = solverVariable4;
                }
                if (solverVariable3 == null) {
                    z2 = true;
                } else {
                    arrayRow.pivot(solverVariable3);
                    z2 = false;
                }
                if (arrayRow.variables.getCurrentSize() == 0) {
                    arrayRow.isSimpleDefinition = true;
                }
                if (z2) {
                    if (this.mNumColumns + 1 >= this.mMaxColumns) {
                        increaseTableSize();
                    }
                    SolverVariable acquireSolverVariable = acquireSolverVariable(3);
                    int i6 = this.mVariablesID + 1;
                    this.mVariablesID = i6;
                    this.mNumColumns++;
                    acquireSolverVariable.id = i6;
                    MenuHostHelper menuHostHelper = this.mCache;
                    ((SolverVariable[]) menuHostHelper.mProviderToLifecycleContainers)[i6] = acquireSolverVariable;
                    arrayRow.variable = acquireSolverVariable;
                    int i7 = this.mNumRows;
                    addRow(arrayRow);
                    if (this.mNumRows == i7 + 1) {
                        ArrayRow arrayRow2 = this.mTempGoal;
                        arrayRow2.variable = null;
                        arrayRow2.variables.clear();
                        for (int i8 = 0; i8 < arrayRow.variables.getCurrentSize(); i8++) {
                            arrayRow2.variables.add(arrayRow.variables.getVariable(i8), arrayRow.variables.getVariableValue(i8), true);
                        }
                        optimize(this.mTempGoal);
                        if (acquireSolverVariable.definitionId == -1) {
                            if (arrayRow.variable == acquireSolverVariable && (pickPivotInVariables = arrayRow.pickPivotInVariables(null, acquireSolverVariable)) != null) {
                                arrayRow.pivot(pickPivotInVariables);
                            }
                            if (!arrayRow.isSimpleDefinition) {
                                arrayRow.variable.updateReferencesWithNewDefinition(this, arrayRow);
                            }
                            ((Pools$SimplePool) menuHostHelper.mOnInvalidateMenuCallback).release(arrayRow);
                            this.mNumRows--;
                        }
                        z = true;
                        solverVariable = arrayRow.variable;
                        if (solverVariable == null) {
                            if (solverVariable.mType != 1 && arrayRow.constantValue < f6) {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
                z = false;
                solverVariable = arrayRow.variable;
                if (solverVariable == null) {
                }
            } else {
                return;
            }
        } else {
            z = false;
        }
        if (!z) {
            addRow(arrayRow);
        }
    }

    public final void addEquality(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        if (i2 == 8 && solverVariable2.isFinalValue && solverVariable.definitionId == -1) {
            solverVariable.setFinalValue(this, solverVariable2.computedValue + i);
            return;
        }
        ArrayRow createRow = createRow();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            createRow.constantValue = i;
        }
        if (!z) {
            createRow.variables.put(solverVariable, -1.0f);
            createRow.variables.put(solverVariable2, 1.0f);
        } else {
            createRow.variables.put(solverVariable, 1.0f);
            createRow.variables.put(solverVariable2, -1.0f);
        }
        if (i2 != 8) {
            createRow.addError(this, i2);
        }
        addConstraint(createRow);
    }

    public final void addGreaterThan(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        ArrayRow createRow = createRow();
        SolverVariable createSlackVariable = createSlackVariable();
        createSlackVariable.strength = 0;
        createRow.createRowGreaterThan(solverVariable, solverVariable2, createSlackVariable, i);
        if (i2 != 8) {
            createRow.variables.put(createErrorVariable(i2), (int) (createRow.variables.get(createSlackVariable) * (-1.0f)));
        }
        addConstraint(createRow);
    }

    public final void addLowerThan(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        ArrayRow createRow = createRow();
        SolverVariable createSlackVariable = createSlackVariable();
        createSlackVariable.strength = 0;
        createRow.createRowLowerThan(solverVariable, solverVariable2, createSlackVariable, i);
        if (i2 != 8) {
            createRow.variables.put(createErrorVariable(i2), (int) (createRow.variables.get(createSlackVariable) * (-1.0f)));
        }
        addConstraint(createRow);
    }

    public final void addRow(ArrayRow arrayRow) {
        int i;
        if (arrayRow.isSimpleDefinition) {
            arrayRow.variable.setFinalValue(this, arrayRow.constantValue);
        } else {
            ArrayRow[] arrayRowArr = this.mRows;
            int i2 = this.mNumRows;
            arrayRowArr[i2] = arrayRow;
            SolverVariable solverVariable = arrayRow.variable;
            solverVariable.definitionId = i2;
            this.mNumRows = i2 + 1;
            solverVariable.updateReferencesWithNewDefinition(this, arrayRow);
        }
        if (this.hasSimpleDefinition) {
            int i3 = 0;
            while (i3 < this.mNumRows) {
                if (this.mRows[i3] == null) {
                    System.out.println("WTF");
                }
                ArrayRow arrayRow2 = this.mRows[i3];
                if (arrayRow2 != null && arrayRow2.isSimpleDefinition) {
                    arrayRow2.variable.setFinalValue(this, arrayRow2.constantValue);
                    ((Pools$SimplePool) this.mCache.mOnInvalidateMenuCallback).release(arrayRow2);
                    this.mRows[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.mNumRows;
                        if (i4 >= i) {
                            break;
                        }
                        ArrayRow[] arrayRowArr2 = this.mRows;
                        int i6 = i4 - 1;
                        ArrayRow arrayRow3 = arrayRowArr2[i4];
                        arrayRowArr2[i6] = arrayRow3;
                        SolverVariable solverVariable2 = arrayRow3.variable;
                        if (solverVariable2.definitionId == i4) {
                            solverVariable2.definitionId = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.mRows[i5] = null;
                    }
                    this.mNumRows = i - 1;
                    i3--;
                }
                i3++;
            }
            this.hasSimpleDefinition = false;
        }
    }

    public final void computeValues() {
        for (int i = 0; i < this.mNumRows; i++) {
            ArrayRow arrayRow = this.mRows[i];
            arrayRow.variable.computedValue = arrayRow.constantValue;
        }
    }

    public final SolverVariable createErrorVariable(int i) {
        if (this.mNumColumns + 1 >= this.mMaxColumns) {
            increaseTableSize();
        }
        SolverVariable acquireSolverVariable = acquireSolverVariable(4);
        float[] fArr = acquireSolverVariable.goalStrengthVector;
        int i2 = this.mVariablesID + 1;
        this.mVariablesID = i2;
        this.mNumColumns++;
        acquireSolverVariable.id = i2;
        acquireSolverVariable.strength = i;
        ((SolverVariable[]) this.mCache.mProviderToLifecycleContainers)[i2] = acquireSolverVariable;
        PriorityGoalRow priorityGoalRow = this.mGoal;
        priorityGoalRow.accessor.privateKey = acquireSolverVariable;
        Arrays.fill(fArr, 0.0f);
        fArr[acquireSolverVariable.strength] = 1.0f;
        priorityGoalRow.addToGoal(acquireSolverVariable);
        return acquireSolverVariable;
    }

    public final SolverVariable createObjectVariable(Object obj) {
        if (obj != null) {
            if (this.mNumColumns + 1 >= this.mMaxColumns) {
                increaseTableSize();
            }
            if (obj instanceof ConstraintAnchor) {
                ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
                SolverVariable solverVariable = constraintAnchor.mSolverVariable;
                if (solverVariable == null) {
                    constraintAnchor.resetSolverVariable();
                    solverVariable = constraintAnchor.mSolverVariable;
                }
                int i = solverVariable.id;
                MenuHostHelper menuHostHelper = this.mCache;
                if (i != -1 && i <= this.mVariablesID && ((SolverVariable[]) menuHostHelper.mProviderToLifecycleContainers)[i] != null) {
                    return solverVariable;
                }
                if (i != -1) {
                    solverVariable.reset();
                }
                int i2 = this.mVariablesID + 1;
                this.mVariablesID = i2;
                this.mNumColumns++;
                solverVariable.id = i2;
                solverVariable.mType = 1;
                ((SolverVariable[]) menuHostHelper.mProviderToLifecycleContainers)[i2] = solverVariable;
                return solverVariable;
            }
            return null;
        }
        return null;
    }

    public final ArrayRow createRow() {
        Object obj;
        MenuHostHelper menuHostHelper = this.mCache;
        Pools$SimplePool pools$SimplePool = (Pools$SimplePool) menuHostHelper.mOnInvalidateMenuCallback;
        int i = pools$SimplePool.mPoolSize;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = pools$SimplePool.mPool;
            obj = objArr[i2];
            objArr[i2] = null;
            pools$SimplePool.mPoolSize = i2;
        } else {
            obj = null;
        }
        ArrayRow arrayRow = (ArrayRow) obj;
        if (arrayRow == null) {
            return new ArrayRow(menuHostHelper);
        }
        arrayRow.variable = null;
        arrayRow.variables.clear();
        arrayRow.constantValue = 0.0f;
        arrayRow.isSimpleDefinition = false;
        return arrayRow;
    }

    public final SolverVariable createSlackVariable() {
        if (this.mNumColumns + 1 >= this.mMaxColumns) {
            increaseTableSize();
        }
        SolverVariable acquireSolverVariable = acquireSolverVariable(3);
        int i = this.mVariablesID + 1;
        this.mVariablesID = i;
        this.mNumColumns++;
        acquireSolverVariable.id = i;
        ((SolverVariable[]) this.mCache.mProviderToLifecycleContainers)[i] = acquireSolverVariable;
        return acquireSolverVariable;
    }

    public final void increaseTableSize() {
        int i = this.TABLE_SIZE * 2;
        this.TABLE_SIZE = i;
        this.mRows = (ArrayRow[]) Arrays.copyOf(this.mRows, i);
        MenuHostHelper menuHostHelper = this.mCache;
        menuHostHelper.mProviderToLifecycleContainers = (SolverVariable[]) Arrays.copyOf((SolverVariable[]) menuHostHelper.mProviderToLifecycleContainers, this.TABLE_SIZE);
        int i2 = this.TABLE_SIZE;
        this.mAlreadyTestedCandidates = new boolean[i2];
        this.mMaxColumns = i2;
        this.mMaxRows = i2;
    }

    public final void minimize() {
        PriorityGoalRow priorityGoalRow = this.mGoal;
        if (priorityGoalRow.isEmpty()) {
            computeValues();
            return;
        }
        if (this.newgraphOptimizer) {
            for (int i = 0; i < this.mNumRows; i++) {
                if (!this.mRows[i].isSimpleDefinition) {
                    minimizeGoal(priorityGoalRow);
                    return;
                }
            }
            computeValues();
            return;
        }
        minimizeGoal(priorityGoalRow);
    }

    public final void minimizeGoal(PriorityGoalRow priorityGoalRow) {
        int i = 0;
        while (true) {
            if (i >= this.mNumRows) {
                break;
            }
            ArrayRow arrayRow = this.mRows[i];
            int i2 = 1;
            if (arrayRow.variable.mType != 1) {
                float f = 0.0f;
                if (arrayRow.constantValue < 0.0f) {
                    boolean z = false;
                    int i3 = 0;
                    while (!z) {
                        i3 += i2;
                        float f2 = Float.MAX_VALUE;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < this.mNumRows) {
                            ArrayRow arrayRow2 = this.mRows[i6];
                            if (arrayRow2.variable.mType != i2 && !arrayRow2.isSimpleDefinition && arrayRow2.constantValue < f) {
                                int currentSize = arrayRow2.variables.getCurrentSize();
                                int i8 = 0;
                                while (i8 < currentSize) {
                                    SolverVariable variable = arrayRow2.variables.getVariable(i8);
                                    float f3 = arrayRow2.variables.get(variable);
                                    if (f3 > f) {
                                        for (int i9 = 0; i9 < 9; i9++) {
                                            float f4 = variable.strengthVector[i9] / f3;
                                            if ((f4 < f2 && i9 == i7) || i9 > i7) {
                                                i7 = i9;
                                                i5 = variable.id;
                                                i4 = i6;
                                                f2 = f4;
                                            }
                                        }
                                    }
                                    i8++;
                                    f = 0.0f;
                                }
                            }
                            i6++;
                            f = 0.0f;
                            i2 = 1;
                        }
                        if (i4 != -1) {
                            ArrayRow arrayRow3 = this.mRows[i4];
                            arrayRow3.variable.definitionId = -1;
                            arrayRow3.pivot(((SolverVariable[]) this.mCache.mProviderToLifecycleContainers)[i5]);
                            SolverVariable solverVariable = arrayRow3.variable;
                            solverVariable.definitionId = i4;
                            solverVariable.updateReferencesWithNewDefinition(this, arrayRow3);
                        } else {
                            z = true;
                        }
                        if (i3 > this.mNumColumns / 2) {
                            z = true;
                        }
                        f = 0.0f;
                        i2 = 1;
                    }
                }
            }
            i++;
        }
        optimize(priorityGoalRow);
        computeValues();
    }

    public final void optimize(ArrayRow arrayRow) {
        boolean z;
        int i = 0;
        for (int i2 = 0; i2 < this.mNumColumns; i2++) {
            this.mAlreadyTestedCandidates[i2] = false;
        }
        boolean z2 = false;
        int i3 = 0;
        while (!z2) {
            int i4 = 1;
            i3++;
            if (i3 < this.mNumColumns * 2) {
                SolverVariable solverVariable = arrayRow.variable;
                if (solverVariable != null) {
                    this.mAlreadyTestedCandidates[solverVariable.id] = true;
                }
                SolverVariable pivotCandidate = arrayRow.getPivotCandidate(this.mAlreadyTestedCandidates);
                if (pivotCandidate != null) {
                    boolean[] zArr = this.mAlreadyTestedCandidates;
                    int i5 = pivotCandidate.id;
                    if (!zArr[i5]) {
                        zArr[i5] = true;
                    } else {
                        return;
                    }
                }
                if (pivotCandidate != null) {
                    float f = Float.MAX_VALUE;
                    int i6 = i;
                    int i7 = -1;
                    while (i6 < this.mNumRows) {
                        ArrayRow arrayRow2 = this.mRows[i6];
                        if (arrayRow2.variable.mType != i4 && !arrayRow2.isSimpleDefinition) {
                            ArrayLinkedVariables arrayLinkedVariables = arrayRow2.variables;
                            int i8 = arrayLinkedVariables.mHead;
                            if (i8 != -1) {
                                for (int i9 = 0; i8 != -1 && i9 < arrayLinkedVariables.currentSize; i9++) {
                                    if (arrayLinkedVariables.mArrayIndices[i8] == pivotCandidate.id) {
                                        z = true;
                                        break;
                                    }
                                    i8 = arrayLinkedVariables.mArrayNextIndices[i8];
                                }
                            }
                            z = false;
                            if (z) {
                                float f2 = arrayRow2.variables.get(pivotCandidate);
                                if (f2 < 0.0f) {
                                    float f3 = (-arrayRow2.constantValue) / f2;
                                    if (f3 < f) {
                                        f = f3;
                                        i7 = i6;
                                    }
                                }
                            }
                        }
                        i6++;
                        i4 = 1;
                    }
                    if (i7 > -1) {
                        ArrayRow arrayRow3 = this.mRows[i7];
                        arrayRow3.variable.definitionId = -1;
                        arrayRow3.pivot(pivotCandidate);
                        SolverVariable solverVariable2 = arrayRow3.variable;
                        solverVariable2.definitionId = i7;
                        solverVariable2.updateReferencesWithNewDefinition(this, arrayRow3);
                    }
                } else {
                    z2 = true;
                }
                i = 0;
            } else {
                return;
            }
        }
    }

    public final void releaseRows() {
        for (int i = 0; i < this.mNumRows; i++) {
            ArrayRow arrayRow = this.mRows[i];
            if (arrayRow != null) {
                ((Pools$SimplePool) this.mCache.mOnInvalidateMenuCallback).release(arrayRow);
            }
            this.mRows[i] = null;
        }
    }

    public final void reset() {
        MenuHostHelper menuHostHelper;
        int i = 0;
        while (true) {
            menuHostHelper = this.mCache;
            SolverVariable[] solverVariableArr = (SolverVariable[]) menuHostHelper.mProviderToLifecycleContainers;
            if (i >= solverVariableArr.length) {
                break;
            }
            SolverVariable solverVariable = solverVariableArr[i];
            if (solverVariable != null) {
                solverVariable.reset();
            }
            i++;
        }
        Pools$SimplePool pools$SimplePool = (Pools$SimplePool) menuHostHelper.mMenuProviders;
        SolverVariable[] solverVariableArr2 = this.mPoolVariables;
        int i2 = this.mPoolVariablesCount;
        pools$SimplePool.getClass();
        if (i2 > solverVariableArr2.length) {
            i2 = solverVariableArr2.length;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            SolverVariable solverVariable2 = solverVariableArr2[i3];
            int i4 = pools$SimplePool.mPoolSize;
            Object[] objArr = pools$SimplePool.mPool;
            if (i4 < objArr.length) {
                objArr[i4] = solverVariable2;
                pools$SimplePool.mPoolSize = i4 + 1;
            }
        }
        this.mPoolVariablesCount = 0;
        Arrays.fill((SolverVariable[]) menuHostHelper.mProviderToLifecycleContainers, (Object) null);
        this.mVariablesID = 0;
        PriorityGoalRow priorityGoalRow = this.mGoal;
        priorityGoalRow.numGoals = 0;
        priorityGoalRow.constantValue = 0.0f;
        this.mNumColumns = 1;
        for (int i5 = 0; i5 < this.mNumRows; i5++) {
            ArrayRow arrayRow = this.mRows[i5];
        }
        releaseRows();
        this.mNumRows = 0;
        this.mTempGoal = new ArrayRow(menuHostHelper);
    }

    public final void addEquality(SolverVariable solverVariable, int i) {
        int i2 = solverVariable.definitionId;
        if (i2 == -1) {
            solverVariable.setFinalValue(this, i);
            for (int i3 = 0; i3 < this.mVariablesID + 1; i3++) {
                SolverVariable solverVariable2 = ((SolverVariable[]) this.mCache.mProviderToLifecycleContainers)[i3];
            }
            return;
        }
        if (i2 != -1) {
            ArrayRow arrayRow = this.mRows[i2];
            if (arrayRow.isSimpleDefinition) {
                arrayRow.constantValue = i;
                return;
            }
            if (arrayRow.variables.getCurrentSize() == 0) {
                arrayRow.isSimpleDefinition = true;
                arrayRow.constantValue = i;
                return;
            }
            ArrayRow createRow = createRow();
            if (i < 0) {
                createRow.constantValue = i * (-1);
                createRow.variables.put(solverVariable, 1.0f);
            } else {
                createRow.constantValue = i;
                createRow.variables.put(solverVariable, -1.0f);
            }
            addConstraint(createRow);
            return;
        }
        ArrayRow createRow2 = createRow();
        createRow2.variable = solverVariable;
        float f = i;
        solverVariable.computedValue = f;
        createRow2.constantValue = f;
        createRow2.isSimpleDefinition = true;
        addConstraint(createRow2);
    }
}
