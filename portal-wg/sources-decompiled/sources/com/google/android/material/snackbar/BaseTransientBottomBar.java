package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.emoji2.text.MetadataRepo;
import androidx.fragment.app.FragmentKt;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.internal.WindowUtils$Api30Impl;
import com.google.android.material.snackbar.Snackbar;
import com.portal.wg.lite.R;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.WeakHashMap;
import kotlinx.coroutines.flow.SafeFlow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class BaseTransientBottomBar {
    public final AccessibilityManager accessibilityManager;
    public Anchor anchor;
    public final int animationFadeInDuration;
    public final TimeInterpolator animationFadeInterpolator;
    public final int animationFadeOutDuration;
    public final TimeInterpolator animationScaleInterpolator;
    public final int animationSlideDuration;
    public final TimeInterpolator animationSlideInterpolator;
    public int appliedBottomMarginGestureInset;
    public final ContentViewCallback contentViewCallback;
    public final Context context;
    public int duration;
    public int extraBottomMarginAnchorView;
    public int extraBottomMarginGestureInset;
    public int extraBottomMarginWindowInset;
    public int extraLeftMarginWindowInset;
    public int extraRightMarginWindowInset;
    public boolean pendingShowingView;
    public final ViewGroup targetParent;
    public final Snackbar.SnackbarLayout view;
    public static final FastOutSlowInInterpolator DEFAULT_ANIMATION_SLIDE_INTERPOLATOR = AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
    public static final LinearInterpolator DEFAULT_ANIMATION_FADE_INTERPOLATOR = AnimationUtils.LINEAR_INTERPOLATOR;
    public static final FastOutSlowInInterpolator DEFAULT_ANIMATION_SCALE_INTERPOLATOR = AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR;
    public static final int[] SNACKBAR_STYLE_ATTR = {R.attr.snackbarStyle};
    public static final String TAG = "BaseTransientBottomBar";
    public static final Handler handler = new Handler(Looper.getMainLooper(), new Object());
    public final AnonymousClass2 bottomMarginGestureInsetRunnable = new AnonymousClass2(this, 0);
    public final AnonymousClass5 managerCallback = new AnonymousClass5();

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements Handler.Callback {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
            int i = message.what;
            int i2 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            int i3 = 1;
            if (i != 0) {
                if (i != 1) {
                    return false;
                }
                BaseTransientBottomBar baseTransientBottomBar = (BaseTransientBottomBar) message.obj;
                int i4 = message.arg1;
                Snackbar.SnackbarLayout snackbarLayout = baseTransientBottomBar.view;
                AccessibilityManager accessibilityManager = baseTransientBottomBar.accessibilityManager;
                if ((accessibilityManager == null || ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) != null && enabledAccessibilityServiceList.isEmpty())) && snackbarLayout.getVisibility() == 0) {
                    if (snackbarLayout.animationMode == 1) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        ofFloat.setInterpolator(baseTransientBottomBar.animationFadeInterpolator);
                        ofFloat.addUpdateListener(new AnonymousClass11(baseTransientBottomBar, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0));
                        ofFloat.setDuration(baseTransientBottomBar.animationFadeOutDuration);
                        ofFloat.addListener(new AnonymousClass9(baseTransientBottomBar, i4, i3));
                        ofFloat.start();
                        return true;
                    }
                    ValueAnimator valueAnimator = new ValueAnimator();
                    Snackbar.SnackbarLayout snackbarLayout2 = baseTransientBottomBar.view;
                    int height = snackbarLayout2.getHeight();
                    ViewGroup.LayoutParams layoutParams = snackbarLayout2.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        height += ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    }
                    valueAnimator.setIntValues(0, height);
                    valueAnimator.setInterpolator(baseTransientBottomBar.animationSlideInterpolator);
                    valueAnimator.setDuration(baseTransientBottomBar.animationSlideDuration);
                    int i5 = 3;
                    valueAnimator.addListener(new AnonymousClass9(baseTransientBottomBar, i4, i5));
                    valueAnimator.addUpdateListener(new AnonymousClass11(baseTransientBottomBar, i5, objArr == true ? 1 : 0));
                    valueAnimator.start();
                    return true;
                }
                baseTransientBottomBar.onViewHidden();
                return true;
            }
            BaseTransientBottomBar baseTransientBottomBar2 = (BaseTransientBottomBar) message.obj;
            Snackbar.SnackbarLayout snackbarLayout3 = baseTransientBottomBar2.view;
            ViewGroup viewGroup = baseTransientBottomBar2.targetParent;
            if (snackbarLayout3.getParent() == null) {
                ViewGroup.LayoutParams layoutParams2 = snackbarLayout3.getLayoutParams();
                if (layoutParams2 instanceof CoordinatorLayout.LayoutParams) {
                    CoordinatorLayout.LayoutParams layoutParams3 = (CoordinatorLayout.LayoutParams) layoutParams2;
                    Behavior behavior = new Behavior();
                    SafeFlow safeFlow = behavior.delegate;
                    safeFlow.getClass();
                    safeFlow.block = baseTransientBottomBar2.managerCallback;
                    behavior.listener = new AnonymousClass3();
                    layoutParams3.setBehavior(behavior);
                    if (baseTransientBottomBar2.getAnchorView() == null) {
                        layoutParams3.insetEdge = 80;
                    }
                }
                snackbarLayout3.addingToTargetParent = true;
                viewGroup.addView(snackbarLayout3);
                snackbarLayout3.addingToTargetParent = false;
                if (baseTransientBottomBar2.getAnchorView() != null) {
                    int[] iArr = new int[2];
                    baseTransientBottomBar2.getAnchorView().getLocationOnScreen(iArr);
                    int i6 = iArr[1];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr2);
                    i2 = (viewGroup.getHeight() + iArr2[1]) - i6;
                }
                baseTransientBottomBar2.extraBottomMarginAnchorView = i2;
                baseTransientBottomBar2.updateMargins();
                snackbarLayout3.setVisibility(4);
            }
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            if (ViewCompat.Api19Impl.isLaidOut(snackbarLayout3)) {
                baseTransientBottomBar2.showViewImpl();
                return true;
            }
            baseTransientBottomBar2.pendingShowingView = true;
            return true;
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$11, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass11 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ BaseTransientBottomBar this$0;

        public /* synthetic */ AnonymousClass11(BaseTransientBottomBar baseTransientBottomBar, int i, byte b) {
            this.$r8$classId = i;
            this.this$0 = baseTransientBottomBar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int i = this.$r8$classId;
            BaseTransientBottomBar baseTransientBottomBar = this.this$0;
            switch (i) {
                case 0:
                    baseTransientBottomBar.view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    return;
                case 1:
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    baseTransientBottomBar.view.setScaleX(floatValue);
                    baseTransientBottomBar.view.setScaleY(floatValue);
                    return;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    FastOutSlowInInterpolator fastOutSlowInInterpolator = BaseTransientBottomBar.DEFAULT_ANIMATION_SLIDE_INTERPOLATOR;
                    baseTransientBottomBar.view.setTranslationY(intValue);
                    return;
                default:
                    int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    FastOutSlowInInterpolator fastOutSlowInInterpolator2 = BaseTransientBottomBar.DEFAULT_ANIMATION_SLIDE_INTERPOLATOR;
                    baseTransientBottomBar.view.setTranslationY(intValue2);
                    return;
            }
        }

        public AnonymousClass11(BaseTransientBottomBar baseTransientBottomBar, int i) {
            this.$r8$classId = 2;
            this.this$0 = baseTransientBottomBar;
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ BaseTransientBottomBar this$0;

        public /* synthetic */ AnonymousClass2(BaseTransientBottomBar baseTransientBottomBar, int i) {
            this.$r8$classId = i;
            this.this$0 = baseTransientBottomBar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Rect rect;
            int i = this.$r8$classId;
            BaseTransientBottomBar baseTransientBottomBar = this.this$0;
            int i2 = 1;
            int i3 = 2;
            switch (i) {
                case 0:
                    Snackbar.SnackbarLayout snackbarLayout = baseTransientBottomBar.view;
                    if (snackbarLayout != null) {
                        WindowManager windowManager = (WindowManager) baseTransientBottomBar.context.getSystemService("window");
                        if (Build.VERSION.SDK_INT >= 30) {
                            rect = WindowUtils$Api30Impl.getCurrentWindowBounds(windowManager);
                        } else {
                            Display defaultDisplay = windowManager.getDefaultDisplay();
                            Point point = new Point();
                            defaultDisplay.getRealSize(point);
                            rect = new Rect();
                            rect.right = point.x;
                            rect.bottom = point.y;
                        }
                        int height = rect.height();
                        int[] iArr = new int[2];
                        snackbarLayout.getLocationInWindow(iArr);
                        int height2 = (height - (snackbarLayout.getHeight() + iArr[1])) + ((int) snackbarLayout.getTranslationY());
                        int i4 = baseTransientBottomBar.extraBottomMarginGestureInset;
                        if (height2 >= i4) {
                            baseTransientBottomBar.appliedBottomMarginGestureInset = i4;
                            return;
                        }
                        ViewGroup.LayoutParams layoutParams = snackbarLayout.getLayoutParams();
                        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                            Log.w(BaseTransientBottomBar.TAG, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                            return;
                        }
                        int i5 = baseTransientBottomBar.extraBottomMarginGestureInset;
                        baseTransientBottomBar.appliedBottomMarginGestureInset = i5;
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.bottomMargin = (i5 - height2) + marginLayoutParams.bottomMargin;
                        snackbarLayout.requestLayout();
                        return;
                    }
                    return;
                case 1:
                    baseTransientBottomBar.onViewHidden();
                    return;
                default:
                    Snackbar.SnackbarLayout snackbarLayout2 = baseTransientBottomBar.view;
                    if (snackbarLayout2 != null) {
                        byte b = 0;
                        if (snackbarLayout2.getParent() != null) {
                            snackbarLayout2.setVisibility(0);
                        }
                        if (snackbarLayout2.animationMode == 1) {
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.setInterpolator(baseTransientBottomBar.animationFadeInterpolator);
                            ofFloat.addUpdateListener(new AnonymousClass11(baseTransientBottomBar, b, b));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
                            ofFloat2.setInterpolator(baseTransientBottomBar.animationScaleInterpolator);
                            ofFloat2.addUpdateListener(new AnonymousClass11(baseTransientBottomBar, i2, b));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(ofFloat, ofFloat2);
                            animatorSet.setDuration(baseTransientBottomBar.animationFadeInDuration);
                            animatorSet.addListener(new AnonymousClass9(baseTransientBottomBar, b));
                            animatorSet.start();
                            return;
                        }
                        int height3 = snackbarLayout2.getHeight();
                        ViewGroup.LayoutParams layoutParams2 = snackbarLayout2.getLayoutParams();
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            height3 += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        }
                        snackbarLayout2.setTranslationY(height3);
                        ValueAnimator valueAnimator = new ValueAnimator();
                        valueAnimator.setIntValues(height3, 0);
                        valueAnimator.setInterpolator(baseTransientBottomBar.animationSlideInterpolator);
                        valueAnimator.setDuration(baseTransientBottomBar.animationSlideDuration);
                        valueAnimator.addListener(new AnonymousClass9(baseTransientBottomBar, i3));
                        valueAnimator.addUpdateListener(new AnonymousClass11(baseTransientBottomBar, height3));
                        valueAnimator.start();
                        return;
                    }
                    return;
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass3 implements OnApplyWindowInsetsListener {
        public /* synthetic */ AnonymousClass3() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            int systemWindowInsetBottom = windowInsetsCompat.getSystemWindowInsetBottom();
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            baseTransientBottomBar.extraBottomMarginWindowInset = systemWindowInsetBottom;
            baseTransientBottomBar.extraLeftMarginWindowInset = windowInsetsCompat.getSystemWindowInsetLeft();
            baseTransientBottomBar.extraRightMarginWindowInset = windowInsetsCompat.getSystemWindowInsetRight();
            baseTransientBottomBar.updateMargins();
            return windowInsetsCompat;
        }

        public void onDismiss(View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.dispatchDismiss(0);
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$5, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass5 {
        public AnonymousClass5() {
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$9, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass9 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ BaseTransientBottomBar this$0;

        public /* synthetic */ AnonymousClass9(BaseTransientBottomBar baseTransientBottomBar, int i) {
            this.$r8$classId = i;
            this.this$0 = baseTransientBottomBar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.onViewShown();
                    return;
                case 1:
                    this.this$0.onViewHidden();
                    return;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    this.this$0.onViewShown();
                    return;
                default:
                    this.this$0.onViewHidden();
                    return;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    BaseTransientBottomBar baseTransientBottomBar = this.this$0;
                    ContentViewCallback contentViewCallback = baseTransientBottomBar.contentViewCallback;
                    int i = baseTransientBottomBar.animationSlideDuration;
                    int i2 = baseTransientBottomBar.animationFadeInDuration;
                    int i3 = i - i2;
                    SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) contentViewCallback;
                    snackbarContentLayout.messageView.setAlpha(0.0f);
                    long j = i2;
                    ViewPropertyAnimator duration = snackbarContentLayout.messageView.animate().alpha(1.0f).setDuration(j);
                    TimeInterpolator timeInterpolator = snackbarContentLayout.contentInterpolator;
                    long j2 = i3;
                    duration.setInterpolator(timeInterpolator).setStartDelay(j2).start();
                    if (snackbarContentLayout.actionView.getVisibility() == 0) {
                        snackbarContentLayout.actionView.setAlpha(0.0f);
                        snackbarContentLayout.actionView.animate().alpha(1.0f).setDuration(j).setInterpolator(timeInterpolator).setStartDelay(j2).start();
                        return;
                    }
                    return;
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    BaseTransientBottomBar baseTransientBottomBar2 = this.this$0;
                    ContentViewCallback contentViewCallback2 = baseTransientBottomBar2.contentViewCallback;
                    int i4 = baseTransientBottomBar2.animationFadeOutDuration;
                    SnackbarContentLayout snackbarContentLayout2 = (SnackbarContentLayout) contentViewCallback2;
                    snackbarContentLayout2.messageView.setAlpha(1.0f);
                    long j3 = i4;
                    ViewPropertyAnimator duration2 = snackbarContentLayout2.messageView.animate().alpha(0.0f).setDuration(j3);
                    TimeInterpolator timeInterpolator2 = snackbarContentLayout2.contentInterpolator;
                    long j4 = 0;
                    duration2.setInterpolator(timeInterpolator2).setStartDelay(j4).start();
                    if (snackbarContentLayout2.actionView.getVisibility() == 0) {
                        snackbarContentLayout2.actionView.setAlpha(1.0f);
                        snackbarContentLayout2.actionView.animate().alpha(0.0f).setDuration(j3).setInterpolator(timeInterpolator2).setStartDelay(j4).start();
                        return;
                    }
                    return;
                default:
                    super.onAnimationStart(animator);
                    return;
            }
        }

        public /* synthetic */ AnonymousClass9(BaseTransientBottomBar baseTransientBottomBar, int i, int i2) {
            this.$r8$classId = i2;
            this.this$0 = baseTransientBottomBar;
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class Anchor implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {
        public final WeakReference anchorView;
        public final WeakReference transientBottomBar;

        public Anchor(BaseTransientBottomBar baseTransientBottomBar, View view) {
            this.transientBottomBar = new WeakReference(baseTransientBottomBar);
            this.anchorView = new WeakReference(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            WeakReference weakReference = this.transientBottomBar;
            if (weakReference.get() == null) {
                unanchor();
                return;
            }
            BaseTransientBottomBar baseTransientBottomBar = (BaseTransientBottomBar) weakReference.get();
            FastOutSlowInInterpolator fastOutSlowInInterpolator = BaseTransientBottomBar.DEFAULT_ANIMATION_SLIDE_INTERPOLATOR;
            baseTransientBottomBar.getClass();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            if (this.transientBottomBar.get() == null) {
                unanchor();
            } else if (view != null) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(this);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            if (this.transientBottomBar.get() == null) {
                unanchor();
            } else if (view != null) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }

        public final void unanchor() {
            WeakReference weakReference = this.anchorView;
            if (weakReference.get() != null) {
                ((View) weakReference.get()).removeOnAttachStateChangeListener(this);
                View view = (View) weakReference.get();
                if (view != null) {
                    view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            }
            weakReference.clear();
            this.transientBottomBar.clear();
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public class Behavior extends SwipeDismissBehavior {
        public final SafeFlow delegate;

        public Behavior() {
            SafeFlow safeFlow = new SafeFlow(2);
            this.alphaStartSwipeDistance = Math.min(Math.max(0.0f, 0.1f), 1.0f);
            this.alphaEndSwipeDistance = Math.min(Math.max(0.0f, 0.6f), 1.0f);
            this.swipeDirection = 0;
            this.delegate = safeFlow;
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public final boolean canSwipeDismissView(View view) {
            this.delegate.getClass();
            return view instanceof Snackbar.SnackbarLayout;
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            SafeFlow safeFlow = this.delegate;
            safeFlow.getClass();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    MetadataRepo.getInstance().restoreTimeoutIfPaused((AnonymousClass5) safeFlow.block);
                }
            } else if (coordinatorLayout.isPointInChildBounds(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                MetadataRepo.getInstance().pauseTimeout((AnonymousClass5) safeFlow.block);
            }
            return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
        }
    }

    public BaseTransientBottomBar(Context context, ViewGroup viewGroup, View view, ContentViewCallback contentViewCallback) {
        int i;
        if (view != null) {
            if (contentViewCallback != null) {
                this.targetParent = viewGroup;
                this.contentViewCallback = contentViewCallback;
                this.context = context;
                ViewUtils.checkTheme(context, ViewUtils.APPCOMPAT_CHECK_ATTRS, "Theme.AppCompat");
                LayoutInflater from = LayoutInflater.from(context);
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(SNACKBAR_STYLE_ATTR);
                int resourceId = obtainStyledAttributes.getResourceId(0, -1);
                obtainStyledAttributes.recycle();
                if (resourceId != -1) {
                    i = R.layout.mtrl_layout_snackbar;
                } else {
                    i = R.layout.design_layout_snackbar;
                }
                Snackbar.SnackbarLayout snackbarLayout = (Snackbar.SnackbarLayout) from.inflate(i, viewGroup, false);
                this.view = snackbarLayout;
                snackbarLayout.baseTransientBottomBar = this;
                if (view instanceof SnackbarContentLayout) {
                    SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
                    float f = snackbarLayout.actionTextColorAlpha;
                    if (f != 1.0f) {
                        snackbarContentLayout.actionView.setTextColor(FragmentKt.layer(FragmentKt.getColor(snackbarContentLayout, R.attr.colorSurface), snackbarContentLayout.actionView.getCurrentTextColor(), f));
                    }
                    snackbarContentLayout.maxInlineActionWidth = snackbarLayout.maxInlineActionWidth;
                }
                snackbarLayout.addView(view);
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                ViewCompat.Api19Impl.setAccessibilityLiveRegion(snackbarLayout, 1);
                ViewCompat.Api16Impl.setImportantForAccessibility(snackbarLayout, 1);
                snackbarLayout.setFitsSystemWindows(true);
                ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(snackbarLayout, new AnonymousClass3());
                ViewCompat.setAccessibilityDelegate(snackbarLayout, new MaterialCalendar.AnonymousClass6(6, this));
                this.accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
                this.animationSlideDuration = FragmentKt.resolveThemeDuration(context, R.attr.motionDurationLong2, 250);
                this.animationFadeInDuration = FragmentKt.resolveThemeDuration(context, R.attr.motionDurationLong2, 150);
                this.animationFadeOutDuration = FragmentKt.resolveThemeDuration(context, R.attr.motionDurationMedium1, 75);
                this.animationFadeInterpolator = FragmentKt.resolveThemeInterpolator(context, R.attr.motionEasingEmphasizedInterpolator, DEFAULT_ANIMATION_FADE_INTERPOLATOR);
                this.animationScaleInterpolator = FragmentKt.resolveThemeInterpolator(context, R.attr.motionEasingEmphasizedInterpolator, DEFAULT_ANIMATION_SCALE_INTERPOLATOR);
                this.animationSlideInterpolator = FragmentKt.resolveThemeInterpolator(context, R.attr.motionEasingEmphasizedInterpolator, DEFAULT_ANIMATION_SLIDE_INTERPOLATOR);
                return;
            }
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        throw new IllegalArgumentException("Transient bottom bar must have non-null content");
    }

    public final void dispatchDismiss(int i) {
        boolean z;
        MetadataRepo metadataRepo = MetadataRepo.getInstance();
        AnonymousClass5 anonymousClass5 = this.managerCallback;
        synchronized (metadataRepo.mMetadataList) {
            try {
                if (metadataRepo.isCurrentSnackbarLocked(anonymousClass5)) {
                    metadataRepo.cancelSnackbarLocked((SnackbarManager$SnackbarRecord) metadataRepo.mRootNode, i);
                } else {
                    SnackbarManager$SnackbarRecord snackbarManager$SnackbarRecord = (SnackbarManager$SnackbarRecord) metadataRepo.mTypeface;
                    if (snackbarManager$SnackbarRecord != null && snackbarManager$SnackbarRecord.callback.get() == anonymousClass5) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        metadataRepo.cancelSnackbarLocked((SnackbarManager$SnackbarRecord) metadataRepo.mTypeface, i);
                    }
                }
            } finally {
            }
        }
    }

    public final View getAnchorView() {
        Anchor anchor = this.anchor;
        if (anchor == null) {
            return null;
        }
        return (View) anchor.anchorView.get();
    }

    public final void onAttachedToWindow() {
        WindowInsets rootWindowInsets;
        int i;
        if (Build.VERSION.SDK_INT >= 29 && (rootWindowInsets = this.view.getRootWindowInsets()) != null) {
            i = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
            this.extraBottomMarginGestureInset = i;
            updateMargins();
        }
    }

    public final void onViewHidden() {
        MetadataRepo metadataRepo = MetadataRepo.getInstance();
        AnonymousClass5 anonymousClass5 = this.managerCallback;
        synchronized (metadataRepo.mMetadataList) {
            try {
                if (metadataRepo.isCurrentSnackbarLocked(anonymousClass5)) {
                    metadataRepo.mRootNode = null;
                    if (((SnackbarManager$SnackbarRecord) metadataRepo.mTypeface) != null) {
                        metadataRepo.showNextSnackbarLocked();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ViewParent parent = this.view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.view);
        }
    }

    public final void onViewShown() {
        MetadataRepo metadataRepo = MetadataRepo.getInstance();
        AnonymousClass5 anonymousClass5 = this.managerCallback;
        synchronized (metadataRepo.mMetadataList) {
            try {
                if (metadataRepo.isCurrentSnackbarLocked(anonymousClass5)) {
                    metadataRepo.scheduleTimeoutLocked((SnackbarManager$SnackbarRecord) metadataRepo.mRootNode);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setAnchorView(View view) {
        Anchor anchor;
        Anchor anchor2 = this.anchor;
        if (anchor2 != null) {
            anchor2.unanchor();
        }
        if (view == null) {
            anchor = null;
        } else {
            Anchor anchor3 = new Anchor(this, view);
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            if (ViewCompat.Api19Impl.isAttachedToWindow(view)) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(anchor3);
            }
            view.addOnAttachStateChangeListener(anchor3);
            anchor = anchor3;
        }
        this.anchor = anchor;
    }

    public final void showViewImpl() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        Snackbar.SnackbarLayout snackbarLayout = this.view;
        AccessibilityManager accessibilityManager = this.accessibilityManager;
        if (accessibilityManager == null || ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) != null && enabledAccessibilityServiceList.isEmpty())) {
            snackbarLayout.post(new AnonymousClass2(this, 2));
            return;
        }
        if (snackbarLayout.getParent() != null) {
            snackbarLayout.setVisibility(0);
        }
        onViewShown();
    }

    public final void updateMargins() {
        int i;
        boolean z;
        Snackbar.SnackbarLayout snackbarLayout = this.view;
        ViewGroup.LayoutParams layoutParams = snackbarLayout.getLayoutParams();
        boolean z2 = layoutParams instanceof ViewGroup.MarginLayoutParams;
        String str = TAG;
        if (!z2) {
            Log.w(str, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (snackbarLayout.originalMargins == null) {
            Log.w(str, "Unable to update margins because original view margins are not set");
            return;
        }
        if (snackbarLayout.getParent() != null) {
            if (getAnchorView() != null) {
                i = this.extraBottomMarginAnchorView;
            } else {
                i = this.extraBottomMarginWindowInset;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Rect rect = snackbarLayout.originalMargins;
            int i2 = rect.bottom + i;
            int i3 = rect.left + this.extraLeftMarginWindowInset;
            int i4 = rect.right + this.extraRightMarginWindowInset;
            int i5 = rect.top;
            if (marginLayoutParams.bottomMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4 && marginLayoutParams.topMargin == i5) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                marginLayoutParams.bottomMargin = i2;
                marginLayoutParams.leftMargin = i3;
                marginLayoutParams.rightMargin = i4;
                marginLayoutParams.topMargin = i5;
                snackbarLayout.requestLayout();
            }
            if ((z || this.appliedBottomMarginGestureInset != this.extraBottomMarginGestureInset) && Build.VERSION.SDK_INT >= 29 && this.extraBottomMarginGestureInset > 0) {
                ViewGroup.LayoutParams layoutParams2 = snackbarLayout.getLayoutParams();
                if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (((CoordinatorLayout.LayoutParams) layoutParams2).mBehavior instanceof SwipeDismissBehavior)) {
                    AnonymousClass2 anonymousClass2 = this.bottomMarginGestureInsetRunnable;
                    snackbarLayout.removeCallbacks(anonymousClass2);
                    snackbarLayout.post(anonymousClass2);
                }
            }
        }
    }
}
