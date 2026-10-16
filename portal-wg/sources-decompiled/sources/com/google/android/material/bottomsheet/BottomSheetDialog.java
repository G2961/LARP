package com.google.android.material.bottomsheet;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.collection.internal.Lock;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.os.BundleKt;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat$Api16Impl;
import androidx.core.view.WindowCompat$Api30Impl;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat$Impl23;
import androidx.core.view.WindowInsetsControllerCompat$Impl30;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentKt;
import androidx.preference.Preference;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.motion.MaterialBackHandler;
import com.google.android.material.motion.MaterialBackOrchestrator$Api33BackCallbackDelegate;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.portal.wg.lite.R;
import com.portal.wg.lite.fragment.AddTunnelsSheet;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class BottomSheetDialog extends AppCompatDialog {
    public MenuHostHelper backOrchestrator;
    public BottomSheetBehavior behavior;
    public FrameLayout bottomSheet;
    public AnonymousClass5 bottomSheetCallback;
    public boolean cancelable;
    public boolean canceledOnTouchOutside;
    public boolean canceledOnTouchOutsideSet;
    public FrameLayout container;
    public CoordinatorLayout coordinator;
    public EdgeToEdgeCallback edgeToEdgeCallback;
    public boolean edgeToEdgeEnabled;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.google.android.material.bottomsheet.BottomSheetDialog$4, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass4 implements View.OnTouchListener {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass4(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            switch (this.$r8$classId) {
                case 0:
                    return true;
                default:
                    return true;
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class EdgeToEdgeCallback extends BottomSheetBehavior.BottomSheetCallback {
        public final WindowInsetsCompat insetsCompat;
        public final Boolean lightBottomSheet;
        public boolean lightStatusBar;
        public Window window;

        public EdgeToEdgeCallback(View view, WindowInsetsCompat windowInsetsCompat) {
            ColorStateList backgroundTintList;
            Integer num;
            this.insetsCompat = windowInsetsCompat;
            MaterialShapeDrawable materialShapeDrawable = BottomSheetBehavior.from(view).materialShapeDrawable;
            if (materialShapeDrawable != null) {
                backgroundTintList = materialShapeDrawable.drawableState.fillColor;
            } else {
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                backgroundTintList = ViewCompat.Api21Impl.getBackgroundTintList(view);
            }
            if (backgroundTintList != null) {
                this.lightBottomSheet = Boolean.valueOf(FragmentKt.isColorLight(backgroundTintList.getDefaultColor()));
                return;
            }
            ColorStateList colorStateListOrNull = DrawableUtils.getColorStateListOrNull(view.getBackground());
            if (colorStateListOrNull != null) {
                num = Integer.valueOf(colorStateListOrNull.getDefaultColor());
            } else {
                num = null;
            }
            if (num != null) {
                this.lightBottomSheet = Boolean.valueOf(FragmentKt.isColorLight(num.intValue()));
            } else {
                this.lightBottomSheet = null;
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public final void onLayout(View view) {
            setPaddingForPosition(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public final void onSlide(View view) {
            setPaddingForPosition(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public final void onStateChanged(View view, int i) {
            setPaddingForPosition(view);
        }

        public final void setPaddingForPosition(View view) {
            BundleKt windowInsetsControllerCompat$Impl23;
            boolean booleanValue;
            BundleKt windowInsetsControllerCompat$Impl232;
            int top = view.getTop();
            WindowInsetsCompat windowInsetsCompat = this.insetsCompat;
            if (top < windowInsetsCompat.getSystemWindowInsetTop()) {
                Window window = this.window;
                if (window != null) {
                    Boolean bool = this.lightBottomSheet;
                    if (bool == null) {
                        booleanValue = this.lightStatusBar;
                    } else {
                        booleanValue = bool.booleanValue();
                    }
                    Lock lock = new Lock(window.getDecorView(), 8);
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 30) {
                        windowInsetsControllerCompat$Impl232 = new WindowInsetsControllerCompat$Impl30(window, lock);
                    } else if (i >= 26) {
                        windowInsetsControllerCompat$Impl232 = new WindowInsetsControllerCompat$Impl23(window, lock);
                    } else {
                        windowInsetsControllerCompat$Impl232 = new WindowInsetsControllerCompat$Impl23(window, lock);
                    }
                    windowInsetsControllerCompat$Impl232.setAppearanceLightStatusBars(booleanValue);
                }
                view.setPadding(view.getPaddingLeft(), windowInsetsCompat.getSystemWindowInsetTop() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
                return;
            }
            if (view.getTop() != 0) {
                Window window2 = this.window;
                if (window2 != null) {
                    boolean z = this.lightStatusBar;
                    Lock lock2 = new Lock(window2.getDecorView(), 8);
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 30) {
                        windowInsetsControllerCompat$Impl23 = new WindowInsetsControllerCompat$Impl30(window2, lock2);
                    } else if (i2 >= 26) {
                        windowInsetsControllerCompat$Impl23 = new WindowInsetsControllerCompat$Impl23(window2, lock2);
                    } else {
                        windowInsetsControllerCompat$Impl23 = new WindowInsetsControllerCompat$Impl23(window2, lock2);
                    }
                    windowInsetsControllerCompat$Impl23.setAppearanceLightStatusBars(z);
                }
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        public final void setWindow(Window window) {
            BundleKt windowInsetsControllerCompat$Impl23;
            if (this.window != window) {
                this.window = window;
                if (window != null) {
                    Lock lock = new Lock(window.getDecorView(), 8);
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 30) {
                        windowInsetsControllerCompat$Impl23 = new WindowInsetsControllerCompat$Impl30(window, lock);
                    } else if (i >= 26) {
                        windowInsetsControllerCompat$Impl23 = new WindowInsetsControllerCompat$Impl23(window, lock);
                    } else {
                        windowInsetsControllerCompat$Impl23 = new WindowInsetsControllerCompat$Impl23(window, lock);
                    }
                    this.lightStatusBar = windowInsetsControllerCompat$Impl23.isAppearanceLightStatusBars();
                }
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        if (this.behavior == null) {
            ensureContainerAndBehavior();
        }
        super.cancel();
    }

    public final void ensureContainerAndBehavior() {
        if (this.container == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.container = frameLayout;
            this.coordinator = (CoordinatorLayout) frameLayout.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.container.findViewById(R.id.design_bottom_sheet);
            this.bottomSheet = frameLayout2;
            BottomSheetBehavior from = BottomSheetBehavior.from(frameLayout2);
            this.behavior = from;
            AnonymousClass5 anonymousClass5 = this.bottomSheetCallback;
            ArrayList arrayList = from.callbacks;
            if (!arrayList.contains(anonymousClass5)) {
                arrayList.add(anonymousClass5);
            }
            this.behavior.setHideable(this.cancelable);
            this.backOrchestrator = new MenuHostHelper(this.behavior, this.bottomSheet);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            if (this.edgeToEdgeEnabled && Color.alpha(window.getNavigationBarColor()) < 255) {
                z = true;
            } else {
                z = false;
            }
            FrameLayout frameLayout = this.container;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z);
            }
            CoordinatorLayout coordinatorLayout = this.coordinator;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z);
            }
            boolean z2 = !z;
            if (Build.VERSION.SDK_INT >= 30) {
                WindowCompat$Api30Impl.setDecorFitsSystemWindows(window, z2);
            } else {
                WindowCompat$Api16Impl.setDecorFitsSystemWindows(window, z2);
            }
            EdgeToEdgeCallback edgeToEdgeCallback = this.edgeToEdgeCallback;
            if (edgeToEdgeCallback != null) {
                edgeToEdgeCallback.setWindow(window);
            }
        }
        MenuHostHelper menuHostHelper = this.backOrchestrator;
        if (menuHostHelper != null) {
            View view = (View) menuHostHelper.mProviderToLifecycleContainers;
            MaterialBackOrchestrator$Api33BackCallbackDelegate materialBackOrchestrator$Api33BackCallbackDelegate = (MaterialBackOrchestrator$Api33BackCallbackDelegate) menuHostHelper.mOnInvalidateMenuCallback;
            if (this.cancelable) {
                if (materialBackOrchestrator$Api33BackCallbackDelegate != null) {
                    materialBackOrchestrator$Api33BackCallbackDelegate.startListeningForBackCallbacks((MaterialBackHandler) menuHostHelper.mMenuProviders, view, false);
                }
            } else if (materialBackOrchestrator$Api33BackCallbackDelegate != null) {
                materialBackOrchestrator$Api33BackCallbackDelegate.stopListeningForBackCallbacks(view);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        MaterialBackOrchestrator$Api33BackCallbackDelegate materialBackOrchestrator$Api33BackCallbackDelegate;
        EdgeToEdgeCallback edgeToEdgeCallback = this.edgeToEdgeCallback;
        if (edgeToEdgeCallback != null) {
            edgeToEdgeCallback.setWindow(null);
        }
        MenuHostHelper menuHostHelper = this.backOrchestrator;
        if (menuHostHelper != null && (materialBackOrchestrator$Api33BackCallbackDelegate = (MaterialBackOrchestrator$Api33BackCallbackDelegate) menuHostHelper.mOnInvalidateMenuCallback) != null) {
            materialBackOrchestrator$Api33BackCallbackDelegate.stopListeningForBackCallbacks((View) menuHostHelper.mProviderToLifecycleContainers);
        }
    }

    @Override // androidx.activity.ComponentDialog, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.behavior;
        if (bottomSheetBehavior != null && bottomSheetBehavior.state == 5) {
            bottomSheetBehavior.setState(4);
        }
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z) {
        MenuHostHelper menuHostHelper;
        super.setCancelable(z);
        if (this.cancelable != z) {
            this.cancelable = z;
            BottomSheetBehavior bottomSheetBehavior = this.behavior;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setHideable(z);
            }
            if (getWindow() != null && (menuHostHelper = this.backOrchestrator) != null) {
                View view = (View) menuHostHelper.mProviderToLifecycleContainers;
                MaterialBackOrchestrator$Api33BackCallbackDelegate materialBackOrchestrator$Api33BackCallbackDelegate = (MaterialBackOrchestrator$Api33BackCallbackDelegate) menuHostHelper.mOnInvalidateMenuCallback;
                if (this.cancelable) {
                    if (materialBackOrchestrator$Api33BackCallbackDelegate != null) {
                        materialBackOrchestrator$Api33BackCallbackDelegate.startListeningForBackCallbacks((MaterialBackHandler) menuHostHelper.mMenuProviders, view, false);
                    }
                } else if (materialBackOrchestrator$Api33BackCallbackDelegate != null) {
                    materialBackOrchestrator$Api33BackCallbackDelegate.stopListeningForBackCallbacks(view);
                }
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.cancelable) {
            this.cancelable = true;
        }
        this.canceledOnTouchOutside = z;
        this.canceledOnTouchOutsideSet = true;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void setContentView(int i) {
        super.setContentView(wrapInBottomSheet(null, i, null));
    }

    public final FrameLayout wrapInBottomSheet(View view, int i, ViewGroup.LayoutParams layoutParams) {
        ensureContainerAndBehavior();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.container.findViewById(R.id.coordinator);
        int i2 = 0;
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        if (this.edgeToEdgeEnabled) {
            FrameLayout frameLayout = this.bottomSheet;
            Fragment.AnonymousClass7 anonymousClass7 = new Fragment.AnonymousClass7(24, this);
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(frameLayout, anonymousClass7);
        }
        this.bottomSheet.removeAllViews();
        if (layoutParams == null) {
            this.bottomSheet.addView(view);
        } else {
            this.bottomSheet.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new Preference.AnonymousClass1(5, this));
        ViewCompat.setAccessibilityDelegate(this.bottomSheet, new MaterialCalendar.AnonymousClass6(2, this));
        this.bottomSheet.setOnTouchListener(new AnonymousClass4(i2));
        return this.container;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(wrapInBottomSheet(view, 0, null));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(wrapInBottomSheet(view, 0, layoutParams));
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.google.android.material.bottomsheet.BottomSheetDialog$5, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass5 extends BottomSheetBehavior.BottomSheetCallback {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass5(int i, Object obj) {
            this.$r8$classId = i;
            this.this$0 = obj;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public final void onSlide(View view) {
            int i = this.$r8$classId;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public final void onStateChanged(View view, int i) {
            switch (this.$r8$classId) {
                case 0:
                    if (i == 5) {
                        ((BottomSheetDialog) this.this$0).cancel();
                        return;
                    }
                    return;
                default:
                    if (i == 4) {
                        ((AddTunnelsSheet) this.this$0).dismiss();
                        return;
                    }
                    return;
            }
        }

        private final void onSlide$com$google$android$material$bottomsheet$BottomSheetDialog$5(View view) {
        }

        private final void onSlide$com$portal$wg$lite$fragment$AddTunnelsSheet$bottomSheetCallback$1(View view) {
        }
    }
}
