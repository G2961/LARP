package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.DrawableUtils;
import androidx.appcompat.widget.TintInfo;
import androidx.core.util.Pools$SimplePool;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class AdapterHelper {
    public Object mCallback;
    public int mExistingUpdateTypes;
    public Object mOpReorderer;
    public final Object mPendingUpdates;
    public Object mPostponedList;
    public final Object mUpdateOpPool;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class UpdateOp {
        public int cmd;
        public int itemCount;
        public Object payload;
        public int positionStart;

        public final boolean equals(Object obj) {
            if (this != obj) {
                if (obj != null && UpdateOp.class == obj.getClass()) {
                    UpdateOp updateOp = (UpdateOp) obj;
                    int i = this.cmd;
                    if (i == updateOp.cmd) {
                        if (i != 8 || Math.abs(this.itemCount - this.positionStart) != 1 || this.itemCount != updateOp.positionStart || this.positionStart != updateOp.itemCount) {
                            if (this.itemCount == updateOp.itemCount && this.positionStart == updateOp.positionStart) {
                                Object obj2 = this.payload;
                                if (obj2 != null) {
                                    if (!obj2.equals(updateOp.payload)) {
                                        return false;
                                    }
                                } else if (updateOp.payload != null) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        }
                    } else {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            return true;
        }

        public final int hashCode() {
            return (((this.cmd * 31) + this.positionStart) * 31) + this.itemCount;
        }

        public final String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append("[");
            int i = this.cmd;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 8) {
                            str = "??";
                        } else {
                            str = "mv";
                        }
                    } else {
                        str = "up";
                    }
                } else {
                    str = "rm";
                }
            } else {
                str = "add";
            }
            sb.append(str);
            sb.append(",s:");
            sb.append(this.positionStart);
            sb.append("c:");
            sb.append(this.itemCount);
            sb.append(",p:");
            sb.append(this.payload);
            sb.append("]");
            return sb.toString();
        }
    }

    public AdapterHelper(View view) {
        this.mExistingUpdateTypes = -1;
        this.mUpdateOpPool = view;
        this.mPendingUpdates = AppCompatDrawableManager.get();
    }

    public void applySupportBackgroundTint() {
        View view = (View) this.mUpdateOpPool;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((TintInfo) this.mPostponedList) != null) {
                if (((TintInfo) this.mOpReorderer) == null) {
                    this.mOpReorderer = new Object();
                }
                TintInfo tintInfo = (TintInfo) this.mOpReorderer;
                tintInfo.mTintList = null;
                tintInfo.mHasTintList = false;
                tintInfo.mTintMode = null;
                tintInfo.mHasTintMode = false;
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                ColorStateList backgroundTintList = ViewCompat.Api21Impl.getBackgroundTintList(view);
                if (backgroundTintList != null) {
                    tintInfo.mHasTintList = true;
                    tintInfo.mTintList = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = ViewCompat.Api21Impl.getBackgroundTintMode(view);
                if (backgroundTintMode != null) {
                    tintInfo.mHasTintMode = true;
                    tintInfo.mTintMode = backgroundTintMode;
                }
                if (tintInfo.mHasTintList || tintInfo.mHasTintMode) {
                    AppCompatDrawableManager.tintDrawable(background, tintInfo, view.getDrawableState());
                    return;
                }
            }
            TintInfo tintInfo2 = (TintInfo) this.mCallback;
            if (tintInfo2 != null) {
                AppCompatDrawableManager.tintDrawable(background, tintInfo2, view.getDrawableState());
                return;
            }
            TintInfo tintInfo3 = (TintInfo) this.mPostponedList;
            if (tintInfo3 != null) {
                AppCompatDrawableManager.tintDrawable(background, tintInfo3, view.getDrawableState());
            }
        }
    }

    public boolean canFindInPreLayout(int i) {
        ArrayList arrayList = (ArrayList) this.mPostponedList;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            UpdateOp updateOp = (UpdateOp) arrayList.get(i2);
            int i3 = updateOp.cmd;
            if (i3 == 8) {
                if (findPositionOffset(updateOp.itemCount, i2 + 1) == i) {
                    return true;
                }
            } else {
                if (i3 == 1) {
                    int i4 = updateOp.positionStart;
                    int i5 = updateOp.itemCount + i4;
                    while (i4 < i5) {
                        if (findPositionOffset(i4, i2 + 1) == i) {
                            return true;
                        }
                        i4++;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public void consumePostponedUpdates() {
        ArrayList arrayList = (ArrayList) this.mPostponedList;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((RecyclerView.AnonymousClass4) this.mCallback).dispatchUpdate((UpdateOp) arrayList.get(i));
        }
        recycleUpdateOpsAndClearList(arrayList);
        this.mExistingUpdateTypes = 0;
    }

    public void consumeUpdatesInOnePass() {
        RecyclerView.AnonymousClass4 anonymousClass4 = (RecyclerView.AnonymousClass4) this.mCallback;
        consumePostponedUpdates();
        ArrayList arrayList = (ArrayList) this.mPendingUpdates;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            UpdateOp updateOp = (UpdateOp) arrayList.get(i);
            int i2 = updateOp.cmd;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 == 8) {
                            anonymousClass4.dispatchUpdate(updateOp);
                            anonymousClass4.offsetPositionsForMove(updateOp.positionStart, updateOp.itemCount);
                        }
                    } else {
                        anonymousClass4.dispatchUpdate(updateOp);
                        anonymousClass4.markViewHoldersUpdated(updateOp.positionStart, updateOp.itemCount, updateOp.payload);
                    }
                } else {
                    anonymousClass4.dispatchUpdate(updateOp);
                    int i3 = updateOp.positionStart;
                    int i4 = updateOp.itemCount;
                    RecyclerView recyclerView = RecyclerView.this;
                    recyclerView.offsetPositionRecordsForRemove(i3, i4, true);
                    recyclerView.mItemsAddedOrRemoved = true;
                    recyclerView.mState.mDeletedInvisibleItemCountSincePreviousLayout += i4;
                }
            } else {
                anonymousClass4.dispatchUpdate(updateOp);
                anonymousClass4.offsetPositionsForAdd(updateOp.positionStart, updateOp.itemCount);
            }
        }
        recycleUpdateOpsAndClearList(arrayList);
        this.mExistingUpdateTypes = 0;
    }

    public void dispatchAndUpdateViewHolders(UpdateOp updateOp) {
        int i;
        Pools$SimplePool pools$SimplePool = (Pools$SimplePool) this.mUpdateOpPool;
        int i2 = updateOp.cmd;
        if (i2 != 1 && i2 != 8) {
            int updatePositionWithPostponed = updatePositionWithPostponed(updateOp.positionStart, i2);
            int i3 = updateOp.positionStart;
            int i4 = updateOp.cmd;
            if (i4 != 2) {
                if (i4 == 4) {
                    i = 1;
                } else {
                    throw new IllegalArgumentException("op should be remove or update." + updateOp);
                }
            } else {
                i = 0;
            }
            int i5 = 1;
            for (int i6 = 1; i6 < updateOp.itemCount; i6++) {
                int updatePositionWithPostponed2 = updatePositionWithPostponed((i * i6) + updateOp.positionStart, updateOp.cmd);
                int i7 = updateOp.cmd;
                if (i7 == 2 ? updatePositionWithPostponed2 == updatePositionWithPostponed : !(i7 != 4 || updatePositionWithPostponed2 != updatePositionWithPostponed + 1)) {
                    i5++;
                } else {
                    UpdateOp obtainUpdateOp = obtainUpdateOp(updateOp.payload, i7, updatePositionWithPostponed, i5);
                    dispatchFirstPassAndUpdateViewHolders(obtainUpdateOp, i3);
                    obtainUpdateOp.payload = null;
                    pools$SimplePool.release(obtainUpdateOp);
                    if (updateOp.cmd == 4) {
                        i3 += i5;
                    }
                    i5 = 1;
                    updatePositionWithPostponed = updatePositionWithPostponed2;
                }
            }
            Object obj = updateOp.payload;
            updateOp.payload = null;
            pools$SimplePool.release(updateOp);
            if (i5 > 0) {
                UpdateOp obtainUpdateOp2 = obtainUpdateOp(obj, updateOp.cmd, updatePositionWithPostponed, i5);
                dispatchFirstPassAndUpdateViewHolders(obtainUpdateOp2, i3);
                obtainUpdateOp2.payload = null;
                pools$SimplePool.release(obtainUpdateOp2);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("should not dispatch add or move for pre layout");
    }

    public void dispatchFirstPassAndUpdateViewHolders(UpdateOp updateOp, int i) {
        RecyclerView.AnonymousClass4 anonymousClass4 = (RecyclerView.AnonymousClass4) this.mCallback;
        anonymousClass4.dispatchUpdate(updateOp);
        int i2 = updateOp.cmd;
        if (i2 != 2) {
            if (i2 == 4) {
                anonymousClass4.markViewHoldersUpdated(i, updateOp.itemCount, updateOp.payload);
                return;
            }
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
        int i3 = updateOp.itemCount;
        RecyclerView recyclerView = RecyclerView.this;
        recyclerView.offsetPositionRecordsForRemove(i, i3, true);
        recyclerView.mItemsAddedOrRemoved = true;
        recyclerView.mState.mDeletedInvisibleItemCountSincePreviousLayout += i3;
    }

    public int findPositionOffset(int i, int i2) {
        ArrayList arrayList = (ArrayList) this.mPostponedList;
        int size = arrayList.size();
        while (i2 < size) {
            UpdateOp updateOp = (UpdateOp) arrayList.get(i2);
            int i3 = updateOp.cmd;
            if (i3 == 8) {
                int i4 = updateOp.positionStart;
                if (i4 == i) {
                    i = updateOp.itemCount;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (updateOp.itemCount <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = updateOp.positionStart;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = updateOp.itemCount;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += updateOp.itemCount;
                }
            }
            i2++;
        }
        return i;
    }

    public boolean hasPendingUpdates() {
        if (((ArrayList) this.mPendingUpdates).size() > 0) {
            return true;
        }
        return false;
    }

    public void loadFromAttributes(AttributeSet attributeSet, int i) {
        ColorStateList tintList;
        View view = (View) this.mUpdateOpPool;
        Context context = view.getContext();
        int[] iArr = R$styleable.ViewBackgroundHelper;
        MenuHostHelper obtainStyledAttributes = MenuHostHelper.obtainStyledAttributes(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) obtainStyledAttributes.mMenuProviders;
        View view2 = (View) this.mUpdateOpPool;
        ViewCompat.saveAttributeDataForStyleable(view2, view2.getContext(), iArr, attributeSet, (TypedArray) obtainStyledAttributes.mMenuProviders, i, 0);
        try {
            if (typedArray.hasValue(0)) {
                this.mExistingUpdateTypes = typedArray.getResourceId(0, -1);
                AppCompatDrawableManager appCompatDrawableManager = (AppCompatDrawableManager) this.mPendingUpdates;
                Context context2 = view.getContext();
                int i2 = this.mExistingUpdateTypes;
                synchronized (appCompatDrawableManager) {
                    tintList = appCompatDrawableManager.mResourceManager.getTintList(context2, i2);
                }
                if (tintList != null) {
                    setInternalBackgroundTint(tintList);
                }
            }
            if (typedArray.hasValue(1)) {
                ViewCompat.Api21Impl.setBackgroundTintList(view, obtainStyledAttributes.getColorStateList(1));
            }
            if (typedArray.hasValue(2)) {
                ViewCompat.Api21Impl.setBackgroundTintMode(view, DrawableUtils.parseTintMode(typedArray.getInt(2, -1), null));
            }
            obtainStyledAttributes.recycle();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.recyclerview.widget.AdapterHelper$UpdateOp, java.lang.Object] */
    public UpdateOp obtainUpdateOp(Object obj, int i, int i2, int i3) {
        UpdateOp updateOp = (UpdateOp) ((Pools$SimplePool) this.mUpdateOpPool).acquire();
        if (updateOp == null) {
            ?? obj2 = new Object();
            obj2.cmd = i;
            obj2.positionStart = i2;
            obj2.itemCount = i3;
            obj2.payload = obj;
            return obj2;
        }
        updateOp.cmd = i;
        updateOp.positionStart = i2;
        updateOp.itemCount = i3;
        updateOp.payload = obj;
        return updateOp;
    }

    public void onSetBackgroundDrawable() {
        this.mExistingUpdateTypes = -1;
        setInternalBackgroundTint(null);
        applySupportBackgroundTint();
    }

    public void onSetBackgroundResource(int i) {
        ColorStateList colorStateList;
        this.mExistingUpdateTypes = i;
        AppCompatDrawableManager appCompatDrawableManager = (AppCompatDrawableManager) this.mPendingUpdates;
        if (appCompatDrawableManager != null) {
            Context context = ((View) this.mUpdateOpPool).getContext();
            synchronized (appCompatDrawableManager) {
                colorStateList = appCompatDrawableManager.mResourceManager.getTintList(context, i);
            }
        } else {
            colorStateList = null;
        }
        setInternalBackgroundTint(colorStateList);
        applySupportBackgroundTint();
    }

    public void postponeAndUpdateViewHolders(UpdateOp updateOp) {
        RecyclerView.AnonymousClass4 anonymousClass4 = (RecyclerView.AnonymousClass4) this.mCallback;
        ((ArrayList) this.mPostponedList).add(updateOp);
        int i = updateOp.cmd;
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i == 8) {
                        anonymousClass4.offsetPositionsForMove(updateOp.positionStart, updateOp.itemCount);
                        return;
                    } else {
                        throw new IllegalArgumentException("Unknown update op type for " + updateOp);
                    }
                }
                anonymousClass4.markViewHoldersUpdated(updateOp.positionStart, updateOp.itemCount, updateOp.payload);
                return;
            }
            int i2 = updateOp.positionStart;
            int i3 = updateOp.itemCount;
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.offsetPositionRecordsForRemove(i2, i3, false);
            recyclerView.mItemsAddedOrRemoved = true;
            return;
        }
        anonymousClass4.offsetPositionsForAdd(updateOp.positionStart, updateOp.itemCount);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x012b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void preProcess() {
        boolean z;
        char c;
        UpdateOp obtainUpdateOp;
        int i;
        int i2;
        UpdateOp obtainUpdateOp2;
        boolean z2;
        boolean z3;
        int i3;
        int i4;
        int i5;
        Object obj;
        UpdateOp updateOp;
        int i6;
        Pools$SimplePool pools$SimplePool = (Pools$SimplePool) this.mUpdateOpPool;
        RecyclerView.AnonymousClass4 anonymousClass4 = (RecyclerView.AnonymousClass4) this.mCallback;
        Fragment.AnonymousClass7 anonymousClass7 = (Fragment.AnonymousClass7) this.mOpReorderer;
        ArrayList arrayList = (ArrayList) this.mPendingUpdates;
        anonymousClass7.getClass();
        while (true) {
            int size = arrayList.size() - 1;
            boolean z4 = false;
            while (true) {
                if (size >= 0) {
                    if (((UpdateOp) arrayList.get(size)).cmd == 8) {
                        if (z4) {
                            break;
                        }
                    } else {
                        z4 = true;
                    }
                    size--;
                } else {
                    size = -1;
                    break;
                }
            }
            if (size == -1) {
                break;
            }
            int i7 = size + 1;
            AdapterHelper adapterHelper = (AdapterHelper) anonymousClass7.this$0;
            Pools$SimplePool pools$SimplePool2 = (Pools$SimplePool) adapterHelper.mUpdateOpPool;
            UpdateOp updateOp2 = (UpdateOp) arrayList.get(size);
            UpdateOp updateOp3 = (UpdateOp) arrayList.get(i7);
            int i8 = updateOp3.cmd;
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 == 4) {
                        int i9 = updateOp2.itemCount;
                        int i10 = updateOp3.positionStart;
                        if (i9 < i10) {
                            updateOp3.positionStart = i10 - 1;
                        } else {
                            int i11 = updateOp3.itemCount;
                            if (i9 < i10 + i11) {
                                updateOp3.itemCount = i11 - 1;
                                obtainUpdateOp = adapterHelper.obtainUpdateOp(updateOp3.payload, 4, updateOp2.positionStart, 1);
                                i = updateOp2.positionStart;
                                i2 = updateOp3.positionStart;
                                if (i > i2) {
                                    updateOp3.positionStart = i2 + 1;
                                } else {
                                    int i12 = i2 + updateOp3.itemCount;
                                    if (i < i12) {
                                        int i13 = i12 - i;
                                        obtainUpdateOp2 = adapterHelper.obtainUpdateOp(updateOp3.payload, 4, i + 1, i13);
                                        updateOp3.itemCount -= i13;
                                        arrayList.set(i7, updateOp2);
                                        if (updateOp3.itemCount > 0) {
                                            arrayList.set(size, updateOp3);
                                        } else {
                                            arrayList.remove(size);
                                            updateOp3.payload = null;
                                            pools$SimplePool2.release(updateOp3);
                                        }
                                        if (obtainUpdateOp != null) {
                                            arrayList.add(size, obtainUpdateOp);
                                        }
                                        if (obtainUpdateOp2 != null) {
                                            arrayList.add(size, obtainUpdateOp2);
                                        }
                                    }
                                }
                                obtainUpdateOp2 = null;
                                arrayList.set(i7, updateOp2);
                                if (updateOp3.itemCount > 0) {
                                }
                                if (obtainUpdateOp != null) {
                                }
                                if (obtainUpdateOp2 != null) {
                                }
                            }
                        }
                        obtainUpdateOp = null;
                        i = updateOp2.positionStart;
                        i2 = updateOp3.positionStart;
                        if (i > i2) {
                        }
                        obtainUpdateOp2 = null;
                        arrayList.set(i7, updateOp2);
                        if (updateOp3.itemCount > 0) {
                        }
                        if (obtainUpdateOp != null) {
                        }
                        if (obtainUpdateOp2 != null) {
                        }
                    }
                } else {
                    int i14 = updateOp2.positionStart;
                    int i15 = updateOp2.itemCount;
                    if (i14 < i15) {
                        if (updateOp3.positionStart == i14 && updateOp3.itemCount == i15 - i14) {
                            z3 = true;
                            z2 = false;
                            i3 = updateOp3.positionStart;
                            if (i15 >= i3) {
                            }
                            i4 = updateOp2.positionStart;
                            i5 = updateOp3.positionStart;
                            if (i4 > i5) {
                            }
                            obj = null;
                            updateOp = null;
                            if (z3) {
                            }
                        } else {
                            z2 = false;
                            z3 = false;
                            i3 = updateOp3.positionStart;
                            if (i15 >= i3) {
                                updateOp3.positionStart = i3 - 1;
                            } else {
                                int i16 = updateOp3.itemCount;
                                if (i15 < i3 + i16) {
                                    updateOp3.itemCount = i16 - 1;
                                    updateOp2.cmd = 2;
                                    updateOp2.itemCount = 1;
                                    if (updateOp3.itemCount == 0) {
                                        arrayList.remove(i7);
                                        updateOp3.payload = null;
                                        pools$SimplePool2.release(updateOp3);
                                    }
                                }
                            }
                            i4 = updateOp2.positionStart;
                            i5 = updateOp3.positionStart;
                            if (i4 > i5) {
                                updateOp3.positionStart = i5 + 1;
                            } else {
                                int i17 = i5 + updateOp3.itemCount;
                                if (i4 < i17) {
                                    obj = null;
                                    UpdateOp obtainUpdateOp3 = adapterHelper.obtainUpdateOp(null, 2, i4 + 1, i17 - i4);
                                    updateOp3.itemCount = updateOp2.positionStart - updateOp3.positionStart;
                                    updateOp = obtainUpdateOp3;
                                    if (z3) {
                                        arrayList.set(size, updateOp3);
                                        arrayList.remove(i7);
                                        updateOp2.payload = obj;
                                        pools$SimplePool2.release(updateOp2);
                                    } else {
                                        if (z2) {
                                            if (updateOp != null) {
                                                int i18 = updateOp2.positionStart;
                                                if (i18 > updateOp.positionStart) {
                                                    updateOp2.positionStart = i18 - updateOp.itemCount;
                                                }
                                                int i19 = updateOp2.itemCount;
                                                if (i19 > updateOp.positionStart) {
                                                    updateOp2.itemCount = i19 - updateOp.itemCount;
                                                }
                                            }
                                            int i20 = updateOp2.positionStart;
                                            if (i20 > updateOp3.positionStart) {
                                                updateOp2.positionStart = i20 - updateOp3.itemCount;
                                            }
                                            int i21 = updateOp2.itemCount;
                                            if (i21 > updateOp3.positionStart) {
                                                updateOp2.itemCount = i21 - updateOp3.itemCount;
                                            }
                                        } else {
                                            if (updateOp != null) {
                                                int i22 = updateOp2.positionStart;
                                                if (i22 >= updateOp.positionStart) {
                                                    updateOp2.positionStart = i22 - updateOp.itemCount;
                                                }
                                                int i23 = updateOp2.itemCount;
                                                if (i23 >= updateOp.positionStart) {
                                                    updateOp2.itemCount = i23 - updateOp.itemCount;
                                                }
                                            }
                                            int i24 = updateOp2.positionStart;
                                            if (i24 >= updateOp3.positionStart) {
                                                updateOp2.positionStart = i24 - updateOp3.itemCount;
                                            }
                                            int i25 = updateOp2.itemCount;
                                            if (i25 >= updateOp3.positionStart) {
                                                updateOp2.itemCount = i25 - updateOp3.itemCount;
                                            }
                                        }
                                        arrayList.set(size, updateOp3);
                                        if (updateOp2.positionStart != updateOp2.itemCount) {
                                            arrayList.set(i7, updateOp2);
                                        } else {
                                            arrayList.remove(i7);
                                        }
                                        if (updateOp != null) {
                                            arrayList.add(size, updateOp);
                                        }
                                    }
                                }
                            }
                            obj = null;
                            updateOp = null;
                            if (z3) {
                            }
                        }
                    } else if (updateOp3.positionStart == i15 + 1 && updateOp3.itemCount == i14 - i15) {
                        z2 = true;
                        z3 = true;
                        i3 = updateOp3.positionStart;
                        if (i15 >= i3) {
                        }
                        i4 = updateOp2.positionStart;
                        i5 = updateOp3.positionStart;
                        if (i4 > i5) {
                        }
                        obj = null;
                        updateOp = null;
                        if (z3) {
                        }
                    } else {
                        z2 = true;
                        z3 = false;
                        i3 = updateOp3.positionStart;
                        if (i15 >= i3) {
                        }
                        i4 = updateOp2.positionStart;
                        i5 = updateOp3.positionStart;
                        if (i4 > i5) {
                        }
                        obj = null;
                        updateOp = null;
                        if (z3) {
                        }
                    }
                }
            } else {
                int i26 = updateOp2.itemCount;
                int i27 = updateOp3.positionStart;
                if (i26 < i27) {
                    i6 = -1;
                } else {
                    i6 = 0;
                }
                int i28 = updateOp2.positionStart;
                if (i28 < i27) {
                    i6++;
                }
                if (i27 <= i28) {
                    updateOp2.positionStart = i28 + updateOp3.itemCount;
                }
                int i29 = updateOp3.positionStart;
                if (i29 <= i26) {
                    updateOp2.itemCount = i26 + updateOp3.itemCount;
                }
                updateOp3.positionStart = i29 + i6;
                arrayList.set(size, updateOp3);
                arrayList.set(i7, updateOp2);
            }
        }
        int size2 = arrayList.size();
        for (int i30 = 0; i30 < size2; i30++) {
            UpdateOp updateOp4 = (UpdateOp) arrayList.get(i30);
            int i31 = updateOp4.cmd;
            if (i31 != 1) {
                if (i31 != 2) {
                    if (i31 != 4) {
                        if (i31 == 8) {
                            postponeAndUpdateViewHolders(updateOp4);
                        }
                    } else {
                        int i32 = updateOp4.positionStart;
                        int i33 = updateOp4.itemCount + i32;
                        int i34 = i32;
                        int i35 = 0;
                        char c2 = 65535;
                        while (i32 < i33) {
                            if (anonymousClass4.findViewHolder(i32) == null && !canFindInPreLayout(i32)) {
                                if (c2 == 1) {
                                    postponeAndUpdateViewHolders(obtainUpdateOp(updateOp4.payload, 4, i34, i35));
                                    i34 = i32;
                                    i35 = 0;
                                }
                                c2 = 0;
                            } else {
                                if (c2 == 0) {
                                    dispatchAndUpdateViewHolders(obtainUpdateOp(updateOp4.payload, 4, i34, i35));
                                    i34 = i32;
                                    i35 = 0;
                                }
                                c2 = 1;
                            }
                            i35++;
                            i32++;
                        }
                        if (i35 != updateOp4.itemCount) {
                            Object obj2 = updateOp4.payload;
                            updateOp4.payload = null;
                            pools$SimplePool.release(updateOp4);
                            updateOp4 = obtainUpdateOp(obj2, 4, i34, i35);
                        }
                        if (c2 == 0) {
                            dispatchAndUpdateViewHolders(updateOp4);
                        } else {
                            postponeAndUpdateViewHolders(updateOp4);
                        }
                    }
                } else {
                    int i36 = updateOp4.positionStart;
                    int i37 = updateOp4.itemCount + i36;
                    int i38 = i36;
                    int i39 = 0;
                    char c3 = 65535;
                    while (i38 < i37) {
                        if (anonymousClass4.findViewHolder(i38) == null && !canFindInPreLayout(i38)) {
                            if (c3 == 1) {
                                postponeAndUpdateViewHolders(obtainUpdateOp(null, 2, i36, i39));
                                z = true;
                            } else {
                                z = false;
                            }
                            c = 0;
                        } else {
                            if (c3 == 0) {
                                dispatchAndUpdateViewHolders(obtainUpdateOp(null, 2, i36, i39));
                                z = true;
                            } else {
                                z = false;
                            }
                            c = 1;
                        }
                        if (z) {
                            i38 -= i39;
                            i37 -= i39;
                            i39 = 1;
                        } else {
                            i39++;
                        }
                        i38++;
                        c3 = c;
                    }
                    if (i39 != updateOp4.itemCount) {
                        updateOp4.payload = null;
                        pools$SimplePool.release(updateOp4);
                        updateOp4 = obtainUpdateOp(null, 2, i36, i39);
                    }
                    if (c3 == 0) {
                        dispatchAndUpdateViewHolders(updateOp4);
                    } else {
                        postponeAndUpdateViewHolders(updateOp4);
                    }
                }
            } else {
                postponeAndUpdateViewHolders(updateOp4);
            }
        }
        arrayList.clear();
    }

    public void recycleUpdateOpsAndClearList(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            UpdateOp updateOp = (UpdateOp) arrayList.get(i);
            updateOp.payload = null;
            ((Pools$SimplePool) this.mUpdateOpPool).release(updateOp);
        }
        arrayList.clear();
    }

    public void setInternalBackgroundTint(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((TintInfo) this.mPostponedList) == null) {
                this.mPostponedList = new Object();
            }
            TintInfo tintInfo = (TintInfo) this.mPostponedList;
            tintInfo.mTintList = colorStateList;
            tintInfo.mHasTintList = true;
        } else {
            this.mPostponedList = null;
        }
        applySupportBackgroundTint();
    }

    public int updatePositionWithPostponed(int i, int i2) {
        int i3;
        int i4;
        Pools$SimplePool pools$SimplePool = (Pools$SimplePool) this.mUpdateOpPool;
        ArrayList arrayList = (ArrayList) this.mPostponedList;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            UpdateOp updateOp = (UpdateOp) arrayList.get(size);
            int i5 = updateOp.cmd;
            if (i5 == 8) {
                int i6 = updateOp.positionStart;
                int i7 = updateOp.itemCount;
                if (i6 < i7) {
                    i4 = i6;
                    i3 = i7;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i >= i4 && i <= i3) {
                    if (i4 == i6) {
                        if (i2 == 1) {
                            updateOp.itemCount = i7 + 1;
                        } else if (i2 == 2) {
                            updateOp.itemCount = i7 - 1;
                        }
                        i++;
                    } else {
                        if (i2 == 1) {
                            updateOp.positionStart = i6 + 1;
                        } else if (i2 == 2) {
                            updateOp.positionStart = i6 - 1;
                        }
                        i--;
                    }
                } else if (i < i6) {
                    if (i2 == 1) {
                        updateOp.positionStart = i6 + 1;
                        updateOp.itemCount = i7 + 1;
                    } else if (i2 == 2) {
                        updateOp.positionStart = i6 - 1;
                        updateOp.itemCount = i7 - 1;
                    }
                }
            } else {
                int i8 = updateOp.positionStart;
                if (i8 <= i) {
                    if (i5 == 1) {
                        i -= updateOp.itemCount;
                    } else if (i5 == 2) {
                        i += updateOp.itemCount;
                    }
                } else if (i2 == 1) {
                    updateOp.positionStart = i8 + 1;
                } else if (i2 == 2) {
                    updateOp.positionStart = i8 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            UpdateOp updateOp2 = (UpdateOp) arrayList.get(size2);
            if (updateOp2.cmd == 8) {
                int i9 = updateOp2.itemCount;
                if (i9 == updateOp2.positionStart || i9 < 0) {
                    arrayList.remove(size2);
                    updateOp2.payload = null;
                    pools$SimplePool.release(updateOp2);
                }
            } else if (updateOp2.itemCount <= 0) {
                arrayList.remove(size2);
                updateOp2.payload = null;
                pools$SimplePool.release(updateOp2);
            }
        }
        return i;
    }

    public AdapterHelper(RecyclerView.AnonymousClass4 anonymousClass4) {
        this.mUpdateOpPool = new Pools$SimplePool(30);
        this.mPendingUpdates = new ArrayList();
        this.mPostponedList = new ArrayList();
        this.mExistingUpdateTypes = 0;
        this.mCallback = anonymousClass4;
        this.mOpReorderer = new Fragment.AnonymousClass7(22, this);
    }
}
