package androidx.customview.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.graphics.drawable.WrappedDrawable;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat$Api16Impl;
import androidx.fragment.app.Fragment;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipDrawable;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class ExploreByTouchHelper extends AccessibilityDelegateCompat {
    public static final Rect INVALID_PARENT_BOUNDS = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public final Chip mHost;
    public final AccessibilityManager mManager;
    public MyNodeProvider mNodeProvider;
    public final Rect mTempScreenRect = new Rect();
    public final Rect mTempParentRect = new Rect();
    public final Rect mTempVisibleRect = new Rect();
    public final int[] mTempGlobalRect = new int[2];
    public int mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
    public int mKeyboardFocusedVirtualViewId = Integer.MIN_VALUE;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class MyNodeProvider extends Fragment.AnonymousClass7 {
        public MyNodeProvider() {
            super(13);
        }

        @Override // androidx.fragment.app.Fragment.AnonymousClass7
        public final AccessibilityNodeInfoCompat createAccessibilityNodeInfo(int i) {
            return new AccessibilityNodeInfoCompat(AccessibilityNodeInfo.obtain(ExploreByTouchHelper.this.obtainAccessibilityNodeInfo(i).mInfo));
        }

        @Override // androidx.fragment.app.Fragment.AnonymousClass7
        public final AccessibilityNodeInfoCompat findFocus(int i) {
            int i2;
            ExploreByTouchHelper exploreByTouchHelper = ExploreByTouchHelper.this;
            if (i == 2) {
                i2 = exploreByTouchHelper.mAccessibilityFocusedVirtualViewId;
            } else {
                i2 = exploreByTouchHelper.mKeyboardFocusedVirtualViewId;
            }
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return createAccessibilityNodeInfo(i2);
        }

        @Override // androidx.fragment.app.Fragment.AnonymousClass7
        public final boolean performAction(int i, int i2, Bundle bundle) {
            int i3;
            int i4;
            ExploreByTouchHelper exploreByTouchHelper = ExploreByTouchHelper.this;
            Chip chip = exploreByTouchHelper.mHost;
            if (i != -1) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 64) {
                            if (i2 != 128) {
                                Chip chip2 = Chip.this;
                                if (i2 == 16) {
                                    if (i == 0) {
                                        return chip2.performClick();
                                    }
                                    if (i == 1) {
                                        chip2.playSoundEffect(0);
                                    }
                                }
                                return false;
                            }
                            if (exploreByTouchHelper.mAccessibilityFocusedVirtualViewId != i) {
                                return false;
                            }
                            exploreByTouchHelper.mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
                            chip.invalidate();
                            exploreByTouchHelper.sendEventForVirtualView(i, 65536);
                            return true;
                        }
                        AccessibilityManager accessibilityManager = exploreByTouchHelper.mManager;
                        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i4 = exploreByTouchHelper.mAccessibilityFocusedVirtualViewId) == i) {
                            return false;
                        }
                        if (i4 != Integer.MIN_VALUE) {
                            exploreByTouchHelper.mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
                            chip.invalidate();
                            exploreByTouchHelper.sendEventForVirtualView(i4, 65536);
                        }
                        exploreByTouchHelper.mAccessibilityFocusedVirtualViewId = i;
                        chip.invalidate();
                        exploreByTouchHelper.sendEventForVirtualView(i, 32768);
                        return true;
                    }
                    if (exploreByTouchHelper.mKeyboardFocusedVirtualViewId != i) {
                        return false;
                    }
                    exploreByTouchHelper.mKeyboardFocusedVirtualViewId = Integer.MIN_VALUE;
                    Chip.ChipTouchHelper chipTouchHelper = (Chip.ChipTouchHelper) exploreByTouchHelper;
                    if (i == 1) {
                        Chip chip3 = Chip.this;
                        chip3.closeIconFocused = false;
                        chip3.refreshDrawableState();
                    }
                    exploreByTouchHelper.sendEventForVirtualView(i, 8);
                    return true;
                }
                Chip chip4 = exploreByTouchHelper.mHost;
                if ((!chip4.isFocused() && !chip4.requestFocus()) || (i3 = exploreByTouchHelper.mKeyboardFocusedVirtualViewId) == i) {
                    return false;
                }
                if (i3 != Integer.MIN_VALUE) {
                    exploreByTouchHelper.mKeyboardFocusedVirtualViewId = Integer.MIN_VALUE;
                    Chip.ChipTouchHelper chipTouchHelper2 = (Chip.ChipTouchHelper) exploreByTouchHelper;
                    if (i3 == 1) {
                        Chip chip5 = Chip.this;
                        chip5.closeIconFocused = false;
                        chip5.refreshDrawableState();
                    }
                    exploreByTouchHelper.sendEventForVirtualView(i3, 8);
                }
                if (i == Integer.MIN_VALUE) {
                    return false;
                }
                exploreByTouchHelper.mKeyboardFocusedVirtualViewId = i;
                Chip.ChipTouchHelper chipTouchHelper3 = (Chip.ChipTouchHelper) exploreByTouchHelper;
                if (i == 1) {
                    Chip chip6 = Chip.this;
                    chip6.closeIconFocused = true;
                    chip6.refreshDrawableState();
                }
                exploreByTouchHelper.sendEventForVirtualView(i, 8);
                return true;
            }
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            return ViewCompat.Api16Impl.performAccessibilityAction(chip, i2, bundle);
        }
    }

    public ExploreByTouchHelper(Chip chip) {
        this.mHost = chip;
        this.mManager = (AccessibilityManager) chip.getContext().getSystemService("accessibility");
        chip.setFocusable(true);
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        if (ViewCompat.Api16Impl.getImportantForAccessibility(chip) == 0) {
            ViewCompat.Api16Impl.setImportantForAccessibility(chip, 1);
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final Fragment.AnonymousClass7 getAccessibilityNodeProvider(View view) {
        if (this.mNodeProvider == null) {
            this.mNodeProvider = new MyNodeProvider();
        }
        return this.mNodeProvider;
    }

    public final AccessibilityNodeInfoCompat obtainAccessibilityNodeInfo(int i) {
        boolean z;
        Object obj;
        Chip chip = this.mHost;
        if (i == -1) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(chip);
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = new AccessibilityNodeInfoCompat(obtain);
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            chip.onInitializeAccessibilityNodeInfo(obtain);
            ArrayList arrayList = new ArrayList();
            arrayList.add(0);
            Rect rect = Chip.EMPTY_BOUNDS;
            ChipDrawable chipDrawable = Chip.this.chipDrawable;
            if (chipDrawable != null && (obj = chipDrawable.closeIcon) != null && (obj instanceof WrappedDrawable)) {
            }
            if (obtain.getChildCount() > 0 && arrayList.size() > 0) {
                throw new RuntimeException("Views cannot have both real and virtual children");
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                accessibilityNodeInfoCompat.mInfo.addChild(chip, ((Integer) arrayList.get(i2)).intValue());
            }
            return accessibilityNodeInfoCompat;
        }
        AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat2 = new AccessibilityNodeInfoCompat(obtain2);
        obtain2.setEnabled(true);
        obtain2.setFocusable(true);
        obtain2.setClassName("android.view.View");
        Rect rect2 = INVALID_PARENT_BOUNDS;
        obtain2.setBoundsInParent(rect2);
        obtain2.setBoundsInScreen(rect2);
        obtain2.setParent(chip);
        onPopulateNodeForVirtualView(i, accessibilityNodeInfoCompat2);
        if (accessibilityNodeInfoCompat2.getText() == null && obtain2.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect3 = this.mTempParentRect;
        accessibilityNodeInfoCompat2.getBoundsInParent(rect3);
        if (!rect3.equals(rect2)) {
            int actions = obtain2.getActions();
            if ((actions & 64) == 0) {
                if ((actions & 128) == 0) {
                    obtain2.setPackageName(chip.getContext().getPackageName());
                    accessibilityNodeInfoCompat2.mVirtualDescendantId = i;
                    obtain2.setSource(chip, i);
                    if (this.mAccessibilityFocusedVirtualViewId == i) {
                        obtain2.setAccessibilityFocused(true);
                        accessibilityNodeInfoCompat2.addAction(128);
                    } else {
                        obtain2.setAccessibilityFocused(false);
                        accessibilityNodeInfoCompat2.addAction(64);
                    }
                    if (this.mKeyboardFocusedVirtualViewId == i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        accessibilityNodeInfoCompat2.addAction(2);
                    } else if (obtain2.isFocusable()) {
                        accessibilityNodeInfoCompat2.addAction(1);
                    }
                    obtain2.setFocused(z);
                    int[] iArr = this.mTempGlobalRect;
                    chip.getLocationOnScreen(iArr);
                    Rect rect4 = this.mTempScreenRect;
                    obtain2.getBoundsInScreen(rect4);
                    if (rect4.equals(rect2)) {
                        accessibilityNodeInfoCompat2.getBoundsInParent(rect4);
                        rect4.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
                    }
                    Rect rect5 = this.mTempVisibleRect;
                    if (chip.getLocalVisibleRect(rect5)) {
                        rect5.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
                        if (rect4.intersect(rect5)) {
                            obtain2.setBoundsInScreen(rect4);
                            if (!rect4.isEmpty() && chip.getWindowVisibility() == 0) {
                                Object parent = chip.getParent();
                                while (true) {
                                    if (parent instanceof View) {
                                        View view = (View) parent;
                                        if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                                            break;
                                        }
                                        parent = view.getParent();
                                    } else if (parent != null) {
                                        obtain2.setVisibleToUser(true);
                                    }
                                }
                            }
                        }
                    }
                    return accessibilityNodeInfoCompat2;
                }
                throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            }
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        boolean z;
        AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.mInfo;
        this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        Chip chip = Chip.this;
        ChipDrawable chipDrawable = chip.chipDrawable;
        if (chipDrawable != null && chipDrawable.checkable) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setCheckable(z);
        accessibilityNodeInfo.setClickable(chip.isClickable());
        accessibilityNodeInfo.setClassName(chip.getAccessibilityClassName());
        accessibilityNodeInfoCompat.setText(chip.getText());
    }

    public abstract void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat);

    public final void sendEventForVirtualView(int i, int i2) {
        View view;
        ViewParent parent;
        AccessibilityEvent obtain;
        if (i != Integer.MIN_VALUE && this.mManager.isEnabled() && (parent = (view = this.mHost).getParent()) != null) {
            if (i != -1) {
                obtain = AccessibilityEvent.obtain(i2);
                AccessibilityNodeInfoCompat obtainAccessibilityNodeInfo = obtainAccessibilityNodeInfo(i);
                obtain.getText().add(obtainAccessibilityNodeInfo.getText());
                AccessibilityNodeInfo accessibilityNodeInfo = obtainAccessibilityNodeInfo.mInfo;
                obtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
                obtain.setScrollable(accessibilityNodeInfo.isScrollable());
                obtain.setPassword(accessibilityNodeInfo.isPassword());
                obtain.setEnabled(accessibilityNodeInfo.isEnabled());
                obtain.setChecked(accessibilityNodeInfo.isChecked());
                if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
                    throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
                }
                obtain.setClassName(accessibilityNodeInfo.getClassName());
                AccessibilityRecordCompat$Api16Impl.setSource(obtain, view, i);
                obtain.setPackageName(view.getContext().getPackageName());
            } else {
                obtain = AccessibilityEvent.obtain(i2);
                view.onInitializeAccessibilityEvent(obtain);
            }
            parent.requestSendAccessibilityEvent(view, obtain);
        }
    }
}
