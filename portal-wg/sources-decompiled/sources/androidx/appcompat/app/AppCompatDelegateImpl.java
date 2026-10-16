package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.R$styleable;
import androidx.appcompat.app.WindowDecorActionBar;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.WindowCallbackWrapper$Api23Impl;
import androidx.appcompat.view.WindowCallbackWrapper$Api24Impl;
import androidx.appcompat.view.WindowCallbackWrapper$Api26Impl;
import androidx.appcompat.view.menu.BaseMenuWrapper;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.view.menu.ListMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuPresenter;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.DecorContentParent;
import androidx.appcompat.widget.DrawableUtils$$ExternalSyntheticApiModelOutline0;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.Toolbar$Api33Impl$$ExternalSyntheticLambda0;
import androidx.appcompat.widget.ToolbarWidgetWrapper;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.ViewUtils;
import androidx.collection.SimpleArrayMap;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.os.BundleKt;
import androidx.core.os.LocaleListCompat;
import androidx.core.os.LocaleListPlatformWrapper;
import androidx.core.view.KeyEventDispatcher$Component;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.PopupWindowCompat$Api23Impl;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.emoji2.text.MetadataRepo;
import androidx.fragment.app.Fragment$$ExternalSyntheticLambda1;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleOwner;
import com.portal.wg.lite.crypto.KeyPair;
import com.portal.wg.lite.service.UpdateDownloadService;
import com.portal.wg.lite.service.VpnNotificationService;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class AppCompatDelegateImpl extends AppCompatDelegate implements MenuBuilder.Callback, LayoutInflater.Factory2 {
    public WindowDecorActionBar mActionBar;
    public AnonymousClass3 mActionMenuPresenterCallback;
    public ActionMode mActionMode;
    public PopupWindow mActionModePopup;
    public ActionBarContextView mActionModeView;
    public int mActivityHandlesConfigFlags;
    public boolean mActivityHandlesConfigFlagsChecked;
    public final Object mAppCompatCallback;
    public AppCompatViewInflater mAppCompatViewInflater;
    public AppCompatWindowCallback mAppCompatWindowCallback;
    public AutoTimeNightModeManager mAutoBatteryNightModeManager;
    public AutoTimeNightModeManager mAutoTimeNightModeManager;
    public OnBackInvokedCallback mBackCallback;
    public boolean mBaseContextAttached;
    public boolean mClosingActionMenu;
    public final Context mContext;
    public boolean mCreated;
    public DecorContentParent mDecorContentParent;
    public boolean mDestroyed;
    public OnBackInvokedDispatcher mDispatcher;
    public Configuration mEffectiveConfiguration;
    public boolean mEnableDefaultActionBarUp;
    public boolean mFeatureIndeterminateProgress;
    public boolean mFeatureProgress;
    public boolean mHasActionBar;
    public final Object mHost;
    public int mInvalidatePanelMenuFeatures;
    public boolean mInvalidatePanelMenuPosted;
    public boolean mIsFloating;
    public final int mLocalNightMode;
    public boolean mLongPressBackDown;
    public SupportMenuInflater mMenuInflater;
    public boolean mOverlayActionBar;
    public boolean mOverlayActionMode;
    public AnonymousClass3 mPanelMenuPresenterCallback;
    public PanelFeatureState[] mPanels;
    public PanelFeatureState mPreparedPanel;
    public AnonymousClass2 mShowActionModePopup;
    public View mStatusGuard;
    public ViewGroup mSubDecor;
    public boolean mSubDecorInstalled;
    public Rect mTempRect1;
    public Rect mTempRect2;
    public int mThemeResId;
    public CharSequence mTitle;
    public TextView mTitleView;
    public Window mWindow;
    public boolean mWindowNoTitle;
    public static final SimpleArrayMap sLocalNightModes = new SimpleArrayMap(0);
    public static final int[] sWindowBackgroundStyleable = {R.attr.windowBackground};
    public static final boolean sCanReturnDifferentContext = !"robolectric".equals(Build.FINGERPRINT);
    public static final boolean sCanApplyOverrideConfiguration = true;
    public ViewPropertyAnimatorCompat mFadeAnim = null;
    public final AnonymousClass2 mInvalidatePanelMenuRunnable = new AnonymousClass2(this, 0);

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ AppCompatDelegateImpl this$0;

        public /* synthetic */ AnonymousClass2(AppCompatDelegateImpl appCompatDelegateImpl, int i) {
            this.$r8$classId = i;
            this.this$0 = appCompatDelegateImpl;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewGroup viewGroup;
            int i = this.$r8$classId;
            int i2 = 1;
            AppCompatDelegateImpl appCompatDelegateImpl = this.this$0;
            switch (i) {
                case 0:
                    if ((appCompatDelegateImpl.mInvalidatePanelMenuFeatures & 1) != 0) {
                        appCompatDelegateImpl.doInvalidatePanelMenu(0);
                    }
                    if ((appCompatDelegateImpl.mInvalidatePanelMenuFeatures & 4096) != 0) {
                        appCompatDelegateImpl.doInvalidatePanelMenu(108);
                    }
                    appCompatDelegateImpl.mInvalidatePanelMenuPosted = false;
                    appCompatDelegateImpl.mInvalidatePanelMenuFeatures = 0;
                    return;
                default:
                    appCompatDelegateImpl.mActionModePopup.showAtLocation(appCompatDelegateImpl.mActionModeView, 55, 0, 0);
                    ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = appCompatDelegateImpl.mFadeAnim;
                    if (viewPropertyAnimatorCompat != null) {
                        viewPropertyAnimatorCompat.cancel();
                    }
                    if (appCompatDelegateImpl.mSubDecorInstalled && (viewGroup = appCompatDelegateImpl.mSubDecor) != null) {
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        if (ViewCompat.Api19Impl.isLaidOut(viewGroup)) {
                            appCompatDelegateImpl.mActionModeView.setAlpha(0.0f);
                            ViewPropertyAnimatorCompat animate = ViewCompat.animate(appCompatDelegateImpl.mActionModeView);
                            animate.alpha(1.0f);
                            appCompatDelegateImpl.mFadeAnim = animate;
                            animate.setListener(new AnonymousClass7(i2, this));
                            return;
                        }
                    }
                    appCompatDelegateImpl.mActionModeView.setAlpha(1.0f);
                    appCompatDelegateImpl.mActionModeView.setVisibility(0);
                    return;
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass3 implements OnApplyWindowInsetsListener, MenuPresenter.Callback {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ AppCompatDelegateImpl this$0;

        public /* synthetic */ AnonymousClass3(AppCompatDelegateImpl appCompatDelegateImpl, int i) {
            this.$r8$classId = i;
            this.this$0 = appCompatDelegateImpl;
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            boolean z;
            WindowInsetsCompat windowInsetsCompat2;
            WindowInsetsCompat.BuilderImpl builderImpl20;
            int i;
            boolean z2;
            int systemWindowInsetLeft;
            int systemWindowInsetRight;
            int color;
            int systemWindowInsetTop = windowInsetsCompat.getSystemWindowInsetTop();
            AppCompatDelegateImpl appCompatDelegateImpl = this.this$0;
            Context context = appCompatDelegateImpl.mContext;
            int systemWindowInsetTop2 = windowInsetsCompat.getSystemWindowInsetTop();
            ActionBarContextView actionBarContextView = appCompatDelegateImpl.mActionModeView;
            if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) appCompatDelegateImpl.mActionModeView.getLayoutParams();
                if (appCompatDelegateImpl.mActionModeView.isShown()) {
                    if (appCompatDelegateImpl.mTempRect1 == null) {
                        appCompatDelegateImpl.mTempRect1 = new Rect();
                        appCompatDelegateImpl.mTempRect2 = new Rect();
                    }
                    Rect rect = appCompatDelegateImpl.mTempRect1;
                    Rect rect2 = appCompatDelegateImpl.mTempRect2;
                    rect.set(windowInsetsCompat.getSystemWindowInsetLeft(), windowInsetsCompat.getSystemWindowInsetTop(), windowInsetsCompat.getSystemWindowInsetRight(), windowInsetsCompat.getSystemWindowInsetBottom());
                    ViewGroup viewGroup = appCompatDelegateImpl.mSubDecor;
                    Method method = ViewUtils.sComputeFitSystemWindowsMethod;
                    if (method != null) {
                        try {
                            method.invoke(viewGroup, rect, rect2);
                        } catch (Exception e) {
                            Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                        }
                    }
                    int i2 = rect.top;
                    int i3 = rect.left;
                    int i4 = rect.right;
                    ViewGroup viewGroup2 = appCompatDelegateImpl.mSubDecor;
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    WindowInsetsCompat rootWindowInsets = ViewCompat.Api23Impl.getRootWindowInsets(viewGroup2);
                    if (rootWindowInsets == null) {
                        systemWindowInsetLeft = 0;
                    } else {
                        systemWindowInsetLeft = rootWindowInsets.getSystemWindowInsetLeft();
                    }
                    if (rootWindowInsets == null) {
                        systemWindowInsetRight = 0;
                    } else {
                        systemWindowInsetRight = rootWindowInsets.getSystemWindowInsetRight();
                    }
                    if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                        z2 = false;
                    } else {
                        marginLayoutParams.topMargin = i2;
                        marginLayoutParams.leftMargin = i3;
                        marginLayoutParams.rightMargin = i4;
                        z2 = true;
                    }
                    if (i2 > 0 && appCompatDelegateImpl.mStatusGuard == null) {
                        View view2 = new View(context);
                        appCompatDelegateImpl.mStatusGuard = view2;
                        view2.setVisibility(8);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                        layoutParams.leftMargin = systemWindowInsetLeft;
                        layoutParams.rightMargin = systemWindowInsetRight;
                        appCompatDelegateImpl.mSubDecor.addView(appCompatDelegateImpl.mStatusGuard, -1, layoutParams);
                    } else {
                        View view3 = appCompatDelegateImpl.mStatusGuard;
                        if (view3 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                            int i5 = marginLayoutParams2.height;
                            int i6 = marginLayoutParams.topMargin;
                            if (i5 != i6 || marginLayoutParams2.leftMargin != systemWindowInsetLeft || marginLayoutParams2.rightMargin != systemWindowInsetRight) {
                                marginLayoutParams2.height = i6;
                                marginLayoutParams2.leftMargin = systemWindowInsetLeft;
                                marginLayoutParams2.rightMargin = systemWindowInsetRight;
                                appCompatDelegateImpl.mStatusGuard.setLayoutParams(marginLayoutParams2);
                            }
                        }
                    }
                    View view4 = appCompatDelegateImpl.mStatusGuard;
                    if (view4 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z && view4.getVisibility() != 0) {
                        View view5 = appCompatDelegateImpl.mStatusGuard;
                        if ((ViewCompat.Api16Impl.getWindowSystemUiVisibility(view5) & 8192) != 0) {
                            color = ContextCompat.Api23Impl.getColor(context, com.portal.wg.lite.R.color.abc_decor_view_status_guard_light);
                        } else {
                            color = ContextCompat.Api23Impl.getColor(context, com.portal.wg.lite.R.color.abc_decor_view_status_guard);
                        }
                        view5.setBackgroundColor(color);
                    }
                    if (!appCompatDelegateImpl.mOverlayActionMode && z) {
                        systemWindowInsetTop2 = 0;
                    }
                } else if (marginLayoutParams.topMargin != 0) {
                    marginLayoutParams.topMargin = 0;
                    z = false;
                    z2 = true;
                } else {
                    z2 = false;
                    z = false;
                }
                if (z2) {
                    appCompatDelegateImpl.mActionModeView.setLayoutParams(marginLayoutParams);
                }
            } else {
                z = false;
            }
            View view6 = appCompatDelegateImpl.mStatusGuard;
            if (view6 != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                view6.setVisibility(i);
            }
            if (systemWindowInsetTop != systemWindowInsetTop2) {
                int systemWindowInsetLeft2 = windowInsetsCompat.getSystemWindowInsetLeft();
                int systemWindowInsetRight2 = windowInsetsCompat.getSystemWindowInsetRight();
                int systemWindowInsetBottom = windowInsetsCompat.getSystemWindowInsetBottom();
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 30) {
                    builderImpl20 = new WindowInsetsCompat.BuilderImpl30(windowInsetsCompat);
                } else if (i7 >= 29) {
                    builderImpl20 = new WindowInsetsCompat.BuilderImpl29(windowInsetsCompat);
                } else {
                    builderImpl20 = new WindowInsetsCompat.BuilderImpl20(windowInsetsCompat);
                }
                builderImpl20.setSystemWindowInsets(Insets.of(systemWindowInsetLeft2, systemWindowInsetTop2, systemWindowInsetRight2, systemWindowInsetBottom));
                windowInsetsCompat2 = builderImpl20.build();
            } else {
                windowInsetsCompat2 = windowInsetsCompat;
            }
            WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
            WindowInsets windowInsets = windowInsetsCompat2.toWindowInsets();
            if (windowInsets != null) {
                WindowInsets onApplyWindowInsets = ViewCompat.Api20Impl.onApplyWindowInsets(view, windowInsets);
                if (!onApplyWindowInsets.equals(windowInsets)) {
                    return WindowInsetsCompat.toWindowInsetsCompat(view, onApplyWindowInsets);
                }
                return windowInsetsCompat2;
            }
            return windowInsetsCompat2;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public void onCloseMenu(MenuBuilder menuBuilder, boolean z) {
            boolean z2;
            int i;
            PanelFeatureState panelFeatureState;
            switch (this.$r8$classId) {
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    this.this$0.checkCloseActionMenu(menuBuilder);
                    return;
                default:
                    MenuBuilder rootMenu = menuBuilder.getRootMenu();
                    int i2 = 0;
                    if (rootMenu != menuBuilder) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        menuBuilder = rootMenu;
                    }
                    AppCompatDelegateImpl appCompatDelegateImpl = this.this$0;
                    PanelFeatureState[] panelFeatureStateArr = appCompatDelegateImpl.mPanels;
                    if (panelFeatureStateArr != null) {
                        i = panelFeatureStateArr.length;
                    } else {
                        i = 0;
                    }
                    while (true) {
                        if (i2 < i) {
                            panelFeatureState = panelFeatureStateArr[i2];
                            if (panelFeatureState == null || panelFeatureState.menu != menuBuilder) {
                                i2++;
                            }
                        } else {
                            panelFeatureState = null;
                        }
                    }
                    if (panelFeatureState != null) {
                        if (z2) {
                            appCompatDelegateImpl.callOnPanelClosed(panelFeatureState.featureId, panelFeatureState, rootMenu);
                            appCompatDelegateImpl.closePanel(panelFeatureState, true);
                            return;
                        } else {
                            appCompatDelegateImpl.closePanel(panelFeatureState, z);
                            return;
                        }
                    }
                    return;
            }
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public boolean onOpenSubMenu(MenuBuilder menuBuilder) {
            Window.Callback callback;
            switch (this.$r8$classId) {
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    Window.Callback callback2 = this.this$0.mWindow.getCallback();
                    if (callback2 != null) {
                        callback2.onMenuOpened(108, menuBuilder);
                        return true;
                    }
                    return true;
                default:
                    if (menuBuilder == menuBuilder.getRootMenu()) {
                        AppCompatDelegateImpl appCompatDelegateImpl = this.this$0;
                        if (appCompatDelegateImpl.mHasActionBar && (callback = appCompatDelegateImpl.mWindow.getCallback()) != null && !appCompatDelegateImpl.mDestroyed) {
                            callback.onMenuOpened(108, menuBuilder);
                            return true;
                        }
                        return true;
                    }
                    return true;
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$7, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass7 extends BundleKt {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass7(int i, Object obj) {
            this.$r8$classId = i;
            this.this$0 = obj;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public final void onAnimationEnd() {
            int i = this.$r8$classId;
            Object obj = this.this$0;
            switch (i) {
                case 0:
                    AppCompatDelegateImpl appCompatDelegateImpl = (AppCompatDelegateImpl) obj;
                    appCompatDelegateImpl.mActionModeView.setAlpha(1.0f);
                    appCompatDelegateImpl.mFadeAnim.setListener(null);
                    appCompatDelegateImpl.mFadeAnim = null;
                    return;
                case 1:
                    AppCompatDelegateImpl appCompatDelegateImpl2 = ((AnonymousClass2) obj).this$0;
                    appCompatDelegateImpl2.mActionModeView.setAlpha(1.0f);
                    appCompatDelegateImpl2.mFadeAnim.setListener(null);
                    appCompatDelegateImpl2.mFadeAnim = null;
                    return;
                default:
                    AppCompatDelegateImpl appCompatDelegateImpl3 = (AppCompatDelegateImpl) ((KeyPair) obj).publicKey;
                    appCompatDelegateImpl3.mActionModeView.setVisibility(8);
                    PopupWindow popupWindow = appCompatDelegateImpl3.mActionModePopup;
                    if (popupWindow != null) {
                        popupWindow.dismiss();
                    } else if (appCompatDelegateImpl3.mActionModeView.getParent() instanceof View) {
                        View view = (View) appCompatDelegateImpl3.mActionModeView.getParent();
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        ViewCompat.Api20Impl.requestApplyInsets(view);
                    }
                    appCompatDelegateImpl3.mActionModeView.killMode();
                    appCompatDelegateImpl3.mFadeAnim.setListener(null);
                    appCompatDelegateImpl3.mFadeAnim = null;
                    ViewGroup viewGroup = appCompatDelegateImpl3.mSubDecor;
                    WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                    ViewCompat.Api20Impl.requestApplyInsets(viewGroup);
                    return;
            }
        }

        @Override // androidx.core.os.BundleKt, androidx.core.view.ViewPropertyAnimatorListener
        public void onAnimationStart() {
            int i = this.$r8$classId;
            Object obj = this.this$0;
            switch (i) {
                case 0:
                    AppCompatDelegateImpl appCompatDelegateImpl = (AppCompatDelegateImpl) obj;
                    appCompatDelegateImpl.mActionModeView.setVisibility(0);
                    if (appCompatDelegateImpl.mActionModeView.getParent() instanceof View) {
                        View view = (View) appCompatDelegateImpl.mActionModeView.getParent();
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        ViewCompat.Api20Impl.requestApplyInsets(view);
                        return;
                    }
                    return;
                case 1:
                    ((AnonymousClass2) obj).this$0.mActionModeView.setVisibility(0);
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class Api24Impl {
        public static void generateConfigDelta_locale(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (!locales.equals(locales2)) {
                configuration3.setLocales(locales2);
                configuration3.locale = configuration2.locale;
            }
        }

        public static LocaleListCompat getLocales(Configuration configuration) {
            return LocaleListCompat.forLanguageTags(configuration.getLocales().toLanguageTags());
        }

        public static void setDefaultLocales(LocaleListCompat localeListCompat) {
            LocaleList.setDefault(LocaleList.forLanguageTags(localeListCompat.mImpl.mLocaleList.toLanguageTags()));
        }

        public static void setLocales(Configuration configuration, LocaleListCompat localeListCompat) {
            configuration.setLocales(LocaleList.forLanguageTags(localeListCompat.mImpl.mLocaleList.toLanguageTags()));
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class Api33Impl {
        public static OnBackInvokedDispatcher getOnBackInvokedDispatcher(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        public static OnBackInvokedCallback registerOnBackPressedCallback(Object obj, AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            Toolbar$Api33Impl$$ExternalSyntheticLambda0 toolbar$Api33Impl$$ExternalSyntheticLambda0 = new Toolbar$Api33Impl$$ExternalSyntheticLambda0(2, appCompatDelegateImpl);
            DrawableUtils$$ExternalSyntheticApiModelOutline0.m(obj).registerOnBackInvokedCallback(1000000, toolbar$Api33Impl$$ExternalSyntheticLambda0);
            return toolbar$Api33Impl$$ExternalSyntheticLambda0;
        }

        public static void unregisterOnBackInvokedCallback(Object obj, Object obj2) {
            DrawableUtils$$ExternalSyntheticApiModelOutline0.m(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class AppCompatWindowCallback implements Window.Callback {
        public boolean mDispatchKeyEventBypassEnabled;
        public boolean mOnContentChangedBypassEnabled;
        public boolean mOnPanelClosedBypassEnabled;
        public final Window.Callback mWrapped;

        public AppCompatWindowCallback(Window.Callback callback) {
            if (callback != null) {
                this.mWrapped = callback;
                return;
            }
            throw new IllegalArgumentException("Window callback may not be null");
        }

        public final void bypassOnContentChanged(Window.Callback callback) {
            try {
                this.mOnContentChangedBypassEnabled = true;
                callback.onContentChanged();
            } finally {
                this.mOnContentChangedBypassEnabled = false;
            }
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
            return this.mWrapped.dispatchGenericMotionEvent(motionEvent);
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            boolean z = this.mDispatchKeyEventBypassEnabled;
            Window.Callback callback = this.mWrapped;
            if (z) {
                return callback.dispatchKeyEvent(keyEvent);
            }
            if (!AppCompatDelegateImpl.this.dispatchKeyEvent(keyEvent) && !callback.dispatchKeyEvent(keyEvent)) {
                return false;
            }
            return true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0067, code lost:
        
            if (r7 != false) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0039, code lost:
        
            if (r0 != false) goto L17;
         */
        /* JADX WARN: Removed duplicated region for block: B:11:0x006e A[RETURN] */
        @Override // android.view.Window.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            boolean z;
            MenuBuilder menuBuilder;
            boolean z2;
            boolean performShortcut;
            if (!this.mWrapped.dispatchKeyShortcutEvent(keyEvent)) {
                int keyCode = keyEvent.getKeyCode();
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                appCompatDelegateImpl.initWindowDecorActionBar();
                WindowDecorActionBar windowDecorActionBar = appCompatDelegateImpl.mActionBar;
                if (windowDecorActionBar != null) {
                    WindowDecorActionBar.ActionModeImpl actionModeImpl = windowDecorActionBar.mActionMode;
                    if (actionModeImpl == null || (menuBuilder = actionModeImpl.mMenu) == null) {
                        performShortcut = false;
                    } else {
                        if (KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        menuBuilder.setQwertyMode(z2);
                        performShortcut = menuBuilder.performShortcut(keyCode, keyEvent, 0);
                    }
                }
                PanelFeatureState panelFeatureState = appCompatDelegateImpl.mPreparedPanel;
                if (panelFeatureState != null && appCompatDelegateImpl.performPanelShortcut(panelFeatureState, keyEvent.getKeyCode(), keyEvent)) {
                    PanelFeatureState panelFeatureState2 = appCompatDelegateImpl.mPreparedPanel;
                    if (panelFeatureState2 != null) {
                        panelFeatureState2.isHandled = true;
                    }
                } else {
                    if (appCompatDelegateImpl.mPreparedPanel == null) {
                        PanelFeatureState panelState = appCompatDelegateImpl.getPanelState(0);
                        appCompatDelegateImpl.preparePanel(panelState, keyEvent);
                        boolean performPanelShortcut = appCompatDelegateImpl.performPanelShortcut(panelState, keyEvent.getKeyCode(), keyEvent);
                        panelState.isPrepared = false;
                    }
                    z = false;
                    if (z) {
                        return false;
                    }
                }
                z = true;
                if (z) {
                }
            }
            return true;
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            return this.mWrapped.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return this.mWrapped.dispatchTouchEvent(motionEvent);
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
            return this.mWrapped.dispatchTrackballEvent(motionEvent);
        }

        @Override // android.view.Window.Callback
        public final void onActionModeFinished(android.view.ActionMode actionMode) {
            this.mWrapped.onActionModeFinished(actionMode);
        }

        @Override // android.view.Window.Callback
        public final void onActionModeStarted(android.view.ActionMode actionMode) {
            this.mWrapped.onActionModeStarted(actionMode);
        }

        @Override // android.view.Window.Callback
        public final void onAttachedToWindow() {
            this.mWrapped.onAttachedToWindow();
        }

        @Override // android.view.Window.Callback
        public final void onContentChanged() {
            if (this.mOnContentChangedBypassEnabled) {
                this.mWrapped.onContentChanged();
            }
        }

        @Override // android.view.Window.Callback
        public final boolean onCreatePanelMenu(int i, Menu menu) {
            if (i == 0 && !(menu instanceof MenuBuilder)) {
                return false;
            }
            return this.mWrapped.onCreatePanelMenu(i, menu);
        }

        @Override // android.view.Window.Callback
        public final View onCreatePanelView(int i) {
            return this.mWrapped.onCreatePanelView(i);
        }

        @Override // android.view.Window.Callback
        public final void onDetachedFromWindow() {
            this.mWrapped.onDetachedFromWindow();
        }

        @Override // android.view.Window.Callback
        public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
            return this.mWrapped.onMenuItemSelected(i, menuItem);
        }

        @Override // android.view.Window.Callback
        public final boolean onMenuOpened(int i, Menu menu) {
            onMenuOpened$androidx$appcompat$view$WindowCallbackWrapper(i, menu);
            if (i == 108) {
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                appCompatDelegateImpl.initWindowDecorActionBar();
                WindowDecorActionBar windowDecorActionBar = appCompatDelegateImpl.mActionBar;
                if (windowDecorActionBar != null) {
                    ArrayList arrayList = windowDecorActionBar.mMenuVisibilityListeners;
                    if (true != windowDecorActionBar.mLastMenuVisibility) {
                        windowDecorActionBar.mLastMenuVisibility = true;
                        if (arrayList.size() > 0) {
                            arrayList.get(0).getClass();
                            throw new ClassCastException();
                        }
                    }
                }
            }
            return true;
        }

        public final boolean onMenuOpened$androidx$appcompat$view$WindowCallbackWrapper(int i, Menu menu) {
            return this.mWrapped.onMenuOpened(i, menu);
        }

        @Override // android.view.Window.Callback
        public final void onPanelClosed(int i, Menu menu) {
            if (this.mOnPanelClosedBypassEnabled) {
                this.mWrapped.onPanelClosed(i, menu);
                return;
            }
            onPanelClosed$androidx$appcompat$view$WindowCallbackWrapper(i, menu);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (i == 108) {
                appCompatDelegateImpl.initWindowDecorActionBar();
                WindowDecorActionBar windowDecorActionBar = appCompatDelegateImpl.mActionBar;
                if (windowDecorActionBar != null) {
                    ArrayList arrayList = windowDecorActionBar.mMenuVisibilityListeners;
                    if (windowDecorActionBar.mLastMenuVisibility) {
                        windowDecorActionBar.mLastMenuVisibility = false;
                        if (arrayList.size() > 0) {
                            arrayList.get(0).getClass();
                            throw new ClassCastException();
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 0) {
                PanelFeatureState panelState = appCompatDelegateImpl.getPanelState(i);
                if (panelState.isOpen) {
                    appCompatDelegateImpl.closePanel(panelState, false);
                }
            }
        }

        public final void onPanelClosed$androidx$appcompat$view$WindowCallbackWrapper(int i, Menu menu) {
            this.mWrapped.onPanelClosed(i, menu);
        }

        @Override // android.view.Window.Callback
        public final void onPointerCaptureChanged(boolean z) {
            WindowCallbackWrapper$Api26Impl.onPointerCaptureChanged(this.mWrapped, z);
        }

        @Override // android.view.Window.Callback
        public final boolean onPreparePanel(int i, View view, Menu menu) {
            MenuBuilder menuBuilder;
            if (menu instanceof MenuBuilder) {
                menuBuilder = (MenuBuilder) menu;
            } else {
                menuBuilder = null;
            }
            if (i == 0 && menuBuilder == null) {
                return false;
            }
            if (menuBuilder != null) {
                menuBuilder.mOverrideVisibleItems = true;
            }
            boolean onPreparePanel = this.mWrapped.onPreparePanel(i, view, menu);
            if (menuBuilder != null) {
                menuBuilder.mOverrideVisibleItems = false;
            }
            return onPreparePanel;
        }

        @Override // android.view.Window.Callback
        public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
            MenuBuilder menuBuilder = AppCompatDelegateImpl.this.getPanelState(0).menu;
            if (menuBuilder != null) {
                onProvideKeyboardShortcuts$androidx$appcompat$view$WindowCallbackWrapper(list, menuBuilder, i);
            } else {
                onProvideKeyboardShortcuts$androidx$appcompat$view$WindowCallbackWrapper(list, menu, i);
            }
        }

        public final void onProvideKeyboardShortcuts$androidx$appcompat$view$WindowCallbackWrapper(List list, Menu menu, int i) {
            WindowCallbackWrapper$Api24Impl.onProvideKeyboardShortcuts(this.mWrapped, list, menu, i);
        }

        @Override // android.view.Window.Callback
        public final boolean onSearchRequested(SearchEvent searchEvent) {
            return WindowCallbackWrapper$Api23Impl.onSearchRequested(this.mWrapped, searchEvent);
        }

        @Override // android.view.Window.Callback
        public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
            this.mWrapped.onWindowAttributesChanged(layoutParams);
        }

        @Override // android.view.Window.Callback
        public final void onWindowFocusChanged(boolean z) {
            this.mWrapped.onWindowFocusChanged(z);
        }

        @Override // android.view.Window.Callback
        public final android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // android.view.Window.Callback
        public final boolean onSearchRequested() {
            return this.mWrapped.onSearchRequested();
        }

        @Override // android.view.Window.Callback
        public final android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            if (i != 0) {
                return WindowCallbackWrapper$Api23Impl.onWindowStartingActionMode(this.mWrapped, callback, i);
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            MetadataRepo metadataRepo = new MetadataRepo(appCompatDelegateImpl.mContext, callback);
            androidx.appcompat.view.ActionMode startSupportActionMode = appCompatDelegateImpl.startSupportActionMode(metadataRepo);
            if (startSupportActionMode != null) {
                return metadataRepo.getActionModeWrapper(startSupportActionMode);
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class ListMenuDecorView extends ContentFrameLayout {
        public ListMenuDecorView(ContextThemeWrapper contextThemeWrapper) {
            super(contextThemeWrapper, null);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (!AppCompatDelegateImpl.this.dispatchKeyEvent(keyEvent) && !super.dispatchKeyEvent(keyEvent)) {
                return false;
            }
            return true;
        }

        @Override // android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (x < -5 || y < -5 || x > getWidth() + 5 || y > getHeight() + 5) {
                    AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                    appCompatDelegateImpl.closePanel(appCompatDelegateImpl.getPanelState(0), true);
                    return true;
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public final void setBackgroundResource(int i) {
            setBackgroundDrawable(BundleKt.getDrawable(getContext(), i));
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class PanelFeatureState {
        public int background;
        public View createdPanelView;
        public ListMenuDecorView decorView;
        public int featureId;
        public Bundle frozenActionViewState;
        public int gravity;
        public boolean isHandled;
        public boolean isOpen;
        public boolean isPrepared;
        public ListMenuPresenter listMenuPresenter;
        public ContextThemeWrapper listPresenterContext;
        public MenuBuilder menu;
        public boolean refreshDecorView;
        public boolean refreshMenuContent;
        public View shownPanelView;
        public int windowAnimations;
    }

    public AppCompatDelegateImpl(Context context, Window window, AppCompatCallback appCompatCallback, Object obj) {
        AppCompatActivity appCompatActivity = null;
        this.mLocalNightMode = -100;
        this.mContext = context;
        this.mAppCompatCallback = appCompatCallback;
        this.mHost = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (context instanceof AppCompatActivity) {
                        appCompatActivity = (AppCompatActivity) context;
                        break;
                    } else if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    break;
                }
            }
            if (appCompatActivity != null) {
                this.mLocalNightMode = ((AppCompatDelegateImpl) appCompatActivity.getDelegate()).mLocalNightMode;
            }
        }
        if (this.mLocalNightMode == -100) {
            String name = this.mHost.getClass().getName();
            SimpleArrayMap simpleArrayMap = sLocalNightModes;
            Integer num = (Integer) simpleArrayMap.get(name);
            if (num != null) {
                this.mLocalNightMode = num.intValue();
                simpleArrayMap.remove(this.mHost.getClass().getName());
            }
        }
        if (window != null) {
            attachToWindow(window);
        }
        AppCompatDrawableManager.preload();
    }

    public static LocaleListCompat calculateApplicationLocales(Context context) {
        LocaleListCompat localeListCompat;
        LocaleListCompat localeListCompat2;
        Locale locale;
        if (Build.VERSION.SDK_INT >= 33 || (localeListCompat = AppCompatDelegate.sRequestedAppLocales) == null) {
            return null;
        }
        LocaleListPlatformWrapper localeListPlatformWrapper = localeListCompat.mImpl;
        LocaleListCompat locales = Api24Impl.getLocales(context.getApplicationContext().getResources().getConfiguration());
        if (localeListPlatformWrapper.mLocaleList.isEmpty()) {
            localeListCompat2 = LocaleListCompat.sEmptyLocaleList;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int i = 0; i < locales.mImpl.mLocaleList.size() + localeListPlatformWrapper.mLocaleList.size(); i++) {
                if (i < localeListPlatformWrapper.mLocaleList.size()) {
                    locale = localeListPlatformWrapper.mLocaleList.get(i);
                } else {
                    locale = locales.mImpl.mLocaleList.get(i - localeListPlatformWrapper.mLocaleList.size());
                }
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
            }
            localeListCompat2 = new LocaleListCompat(new LocaleListPlatformWrapper(LocaleListCompat.Api24Impl.createLocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        if (localeListCompat2.mImpl.mLocaleList.isEmpty()) {
            return locales;
        }
        return localeListCompat2;
    }

    public static Configuration createOverrideAppConfiguration(Context context, int i, LocaleListCompat localeListCompat, Configuration configuration, boolean z) {
        int i2;
        if (i != 1) {
            if (i != 2) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
                }
            } else {
                i2 = 32;
            }
        } else {
            i2 = 16;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (localeListCompat != null) {
            Api24Impl.setLocales(configuration2, localeListCompat);
        }
        return configuration2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ff A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean applyApplicationSpecificConfig(boolean z, boolean z2) {
        LocaleListCompat localeListCompat;
        int i;
        Configuration configuration;
        int i2;
        int i3;
        LocaleListCompat locales;
        int i4;
        boolean z3;
        Object obj;
        Object obj2;
        Activity activity;
        int i5;
        boolean z4 = false;
        if (this.mDestroyed) {
            return false;
        }
        int i6 = this.mLocalNightMode;
        if (i6 == -100) {
            i6 = AppCompatDelegate.sDefaultNightMode;
        }
        Context context = this.mContext;
        int mapNightMode = mapNightMode(context, i6);
        int i7 = Build.VERSION.SDK_INT;
        LongSparseArray longSparseArray = null;
        if (i7 < 33) {
            localeListCompat = calculateApplicationLocales(context);
        } else {
            localeListCompat = null;
        }
        if (!z2 && localeListCompat != null) {
            localeListCompat = Api24Impl.getLocales(context.getResources().getConfiguration());
        }
        Configuration createOverrideAppConfiguration = createOverrideAppConfiguration(context, mapNightMode, localeListCompat, null, false);
        boolean z5 = this.mActivityHandlesConfigFlagsChecked;
        boolean z6 = true;
        Object obj3 = this.mHost;
        if (!z5 && (obj3 instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i = 0;
                configuration = this.mEffectiveConfiguration;
                if (configuration == null) {
                    configuration = context.getResources().getConfiguration();
                }
                i2 = configuration.uiMode & 48;
                i3 = createOverrideAppConfiguration.uiMode & 48;
                LocaleListCompat locales2 = Api24Impl.getLocales(configuration);
                if (localeListCompat != null) {
                    locales = null;
                } else {
                    locales = Api24Impl.getLocales(createOverrideAppConfiguration);
                }
                if (i2 == i3) {
                    i4 = 512;
                } else {
                    i4 = 0;
                }
                if (locales != null && !locales2.equals(locales)) {
                    i4 |= 8196;
                }
                if (((~i) & i4) != 0 && z && this.mBaseContextAttached && ((sCanReturnDifferentContext || this.mCreated) && (obj3 instanceof Activity))) {
                    activity = (Activity) obj3;
                    if (!activity.isChild()) {
                        if (Build.VERSION.SDK_INT >= 28) {
                            activity.recreate();
                        } else {
                            new Handler(activity.getMainLooper()).post(new Fragment$$ExternalSyntheticLambda1(5, activity));
                        }
                        z3 = true;
                        if (z3 && i4 != 0) {
                            if ((i4 & i) == i4) {
                                z4 = true;
                            }
                            Resources resources = context.getResources();
                            Configuration configuration2 = new Configuration(resources.getConfiguration());
                            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i3;
                            if (locales != null) {
                                Api24Impl.setLocales(configuration2, locales);
                            }
                            resources.updateConfiguration(configuration2, null);
                            int i8 = Build.VERSION.SDK_INT;
                            if (i8 < 26 && i8 < 28) {
                                if (!BundleKt.sResourcesImplFieldFetched) {
                                    try {
                                        Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                                        BundleKt.sResourcesImplField = declaredField;
                                        declaredField.setAccessible(true);
                                    } catch (NoSuchFieldException e) {
                                        Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
                                    }
                                    BundleKt.sResourcesImplFieldFetched = true;
                                }
                                Field field = BundleKt.sResourcesImplField;
                                if (field != null) {
                                    try {
                                        obj = field.get(resources);
                                    } catch (IllegalAccessException e2) {
                                        Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                                        obj = null;
                                    }
                                    if (obj != null) {
                                        if (!BundleKt.sDrawableCacheFieldFetched) {
                                            try {
                                                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                                BundleKt.sDrawableCacheField = declaredField2;
                                                declaredField2.setAccessible(true);
                                            } catch (NoSuchFieldException e3) {
                                                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                                            }
                                            BundleKt.sDrawableCacheFieldFetched = true;
                                        }
                                        Field field2 = BundleKt.sDrawableCacheField;
                                        if (field2 != null) {
                                            try {
                                                obj2 = field2.get(obj);
                                            } catch (IllegalAccessException e4) {
                                                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                                            }
                                            if (obj2 != null) {
                                                if (!BundleKt.sThemedResourceCacheClazzFetched) {
                                                    try {
                                                        BundleKt.sThemedResourceCacheClazz = Class.forName("android.content.res.ThemedResourceCache");
                                                    } catch (ClassNotFoundException e5) {
                                                        Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e5);
                                                    }
                                                    BundleKt.sThemedResourceCacheClazzFetched = true;
                                                }
                                                Class cls = BundleKt.sThemedResourceCacheClazz;
                                                if (cls != null) {
                                                    if (!BundleKt.sThemedResourceCache_mUnthemedEntriesFieldFetched) {
                                                        try {
                                                            Field declaredField3 = cls.getDeclaredField("mUnthemedEntries");
                                                            BundleKt.sThemedResourceCache_mUnthemedEntriesField = declaredField3;
                                                            declaredField3.setAccessible(true);
                                                        } catch (NoSuchFieldException e6) {
                                                            Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e6);
                                                        }
                                                        BundleKt.sThemedResourceCache_mUnthemedEntriesFieldFetched = true;
                                                    }
                                                    Field field3 = BundleKt.sThemedResourceCache_mUnthemedEntriesField;
                                                    if (field3 != null) {
                                                        try {
                                                            longSparseArray = (LongSparseArray) field3.get(obj2);
                                                        } catch (IllegalAccessException e7) {
                                                            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e7);
                                                        }
                                                        if (longSparseArray != null) {
                                                            ResourcesFlusher$Api16Impl.clear(longSparseArray);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        obj2 = null;
                                        if (obj2 != null) {
                                        }
                                    }
                                }
                            }
                            int i9 = this.mThemeResId;
                            if (i9 != 0) {
                                context.setTheme(i9);
                                context.getTheme().applyStyle(this.mThemeResId, true);
                            }
                            if (z4 && (obj3 instanceof Activity)) {
                                Activity activity2 = (Activity) obj3;
                                if (activity2 instanceof LifecycleOwner) {
                                    if (((LifecycleOwner) activity2).getLifecycle().state.compareTo(Lifecycle$State.CREATED) >= 0) {
                                        activity2.onConfigurationChanged(configuration2);
                                    }
                                } else if (this.mCreated && !this.mDestroyed) {
                                    activity2.onConfigurationChanged(configuration2);
                                }
                            }
                        } else {
                            z6 = z3;
                        }
                        if (z6 && locales != null) {
                            Api24Impl.setDefaultLocales(Api24Impl.getLocales(context.getResources().getConfiguration()));
                        }
                        if (i6 == 0) {
                            getAutoTimeNightModeManager(context).setup();
                        } else {
                            AutoTimeNightModeManager autoTimeNightModeManager = this.mAutoTimeNightModeManager;
                            if (autoTimeNightModeManager != null) {
                                autoTimeNightModeManager.cleanup();
                            }
                        }
                        if (i6 == 3) {
                            if (this.mAutoBatteryNightModeManager == null) {
                                this.mAutoBatteryNightModeManager = new AutoTimeNightModeManager(context);
                            }
                            this.mAutoBatteryNightModeManager.setup();
                        } else {
                            AutoTimeNightModeManager autoTimeNightModeManager2 = this.mAutoBatteryNightModeManager;
                            if (autoTimeNightModeManager2 != null) {
                                autoTimeNightModeManager2.cleanup();
                            }
                        }
                        return z6;
                    }
                }
                z3 = false;
                if (z3) {
                }
                z6 = z3;
                if (z6) {
                    Api24Impl.setDefaultLocales(Api24Impl.getLocales(context.getResources().getConfiguration()));
                }
                if (i6 == 0) {
                }
                if (i6 == 3) {
                }
                return z6;
            }
            if (i7 >= 29) {
                i5 = 269221888;
            } else {
                i5 = 786432;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj3.getClass()), i5);
                if (activityInfo != null) {
                    this.mActivityHandlesConfigFlags = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e8) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e8);
                this.mActivityHandlesConfigFlags = 0;
            }
        }
        this.mActivityHandlesConfigFlagsChecked = true;
        i = this.mActivityHandlesConfigFlags;
        configuration = this.mEffectiveConfiguration;
        if (configuration == null) {
        }
        i2 = configuration.uiMode & 48;
        i3 = createOverrideAppConfiguration.uiMode & 48;
        LocaleListCompat locales22 = Api24Impl.getLocales(configuration);
        if (localeListCompat != null) {
        }
        if (i2 == i3) {
        }
        if (locales != null) {
            i4 |= 8196;
        }
        if (((~i) & i4) != 0) {
            activity = (Activity) obj3;
            if (!activity.isChild()) {
            }
        }
        z3 = false;
        if (z3) {
        }
        z6 = z3;
        if (z6) {
        }
        if (i6 == 0) {
        }
        if (i6 == 3) {
        }
        return z6;
    }

    public final void attachToWindow(Window window) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        if (this.mWindow == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof AppCompatWindowCallback)) {
                AppCompatWindowCallback appCompatWindowCallback = new AppCompatWindowCallback(callback);
                this.mAppCompatWindowCallback = appCompatWindowCallback;
                window.setCallback(appCompatWindowCallback);
                MenuHostHelper obtainStyledAttributes = MenuHostHelper.obtainStyledAttributes(this.mContext, null, sWindowBackgroundStyleable);
                Drawable drawableIfKnown = obtainStyledAttributes.getDrawableIfKnown(0);
                if (drawableIfKnown != null) {
                    window.setBackgroundDrawable(drawableIfKnown);
                }
                obtainStyledAttributes.recycle();
                this.mWindow = window;
                if (Build.VERSION.SDK_INT >= 33 && (onBackInvokedDispatcher = this.mDispatcher) == null) {
                    if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.mBackCallback) != null) {
                        Api33Impl.unregisterOnBackInvokedCallback(onBackInvokedDispatcher, onBackInvokedCallback);
                        this.mBackCallback = null;
                    }
                    Object obj = this.mHost;
                    if (obj instanceof Activity) {
                        Activity activity = (Activity) obj;
                        if (activity.getWindow() != null) {
                            this.mDispatcher = Api33Impl.getOnBackInvokedDispatcher(activity);
                            updateBackInvokedCallbackState();
                            return;
                        }
                    }
                    this.mDispatcher = null;
                    updateBackInvokedCallbackState();
                    return;
                }
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    public final void callOnPanelClosed(int i, PanelFeatureState panelFeatureState, MenuBuilder menuBuilder) {
        if (menuBuilder == null) {
            if (panelFeatureState == null && i >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.mPanels;
                if (i < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i];
                }
            }
            if (panelFeatureState != null) {
                menuBuilder = panelFeatureState.menu;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.isOpen) && !this.mDestroyed) {
            AppCompatWindowCallback appCompatWindowCallback = this.mAppCompatWindowCallback;
            Window.Callback callback = this.mWindow.getCallback();
            appCompatWindowCallback.getClass();
            try {
                appCompatWindowCallback.mOnPanelClosedBypassEnabled = true;
                callback.onPanelClosed(i, menuBuilder);
            } finally {
                appCompatWindowCallback.mOnPanelClosedBypassEnabled = false;
            }
        }
    }

    public final void checkCloseActionMenu(MenuBuilder menuBuilder) {
        ActionMenuPresenter actionMenuPresenter;
        if (this.mClosingActionMenu) {
            return;
        }
        this.mClosingActionMenu = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.mDecorContentParent;
        actionBarOverlayLayout.pullChildren();
        ActionMenuView actionMenuView = actionBarOverlayLayout.mDecorToolbar.mToolbar.mMenuView;
        if (actionMenuView != null && (actionMenuPresenter = actionMenuView.mPresenter) != null) {
            actionMenuPresenter.hideOverflowMenu();
            ActionMenuPresenter.OverflowPopup overflowPopup = actionMenuPresenter.mActionButtonPopup;
            if (overflowPopup != null && overflowPopup.isShowing()) {
                overflowPopup.mPopup.dismiss();
            }
        }
        Window.Callback callback = this.mWindow.getCallback();
        if (callback != null && !this.mDestroyed) {
            callback.onPanelClosed(108, menuBuilder);
        }
        this.mClosingActionMenu = false;
    }

    public final void closePanel(PanelFeatureState panelFeatureState, boolean z) {
        ListMenuDecorView listMenuDecorView;
        DecorContentParent decorContentParent;
        ActionMenuPresenter actionMenuPresenter;
        if (z && panelFeatureState.featureId == 0 && (decorContentParent = this.mDecorContentParent) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) decorContentParent;
            actionBarOverlayLayout.pullChildren();
            ActionMenuView actionMenuView = actionBarOverlayLayout.mDecorToolbar.mToolbar.mMenuView;
            if (actionMenuView != null && (actionMenuPresenter = actionMenuView.mPresenter) != null && actionMenuPresenter.isOverflowMenuShowing()) {
                checkCloseActionMenu(panelFeatureState.menu);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.mContext.getSystemService("window");
        if (windowManager != null && panelFeatureState.isOpen && (listMenuDecorView = panelFeatureState.decorView) != null) {
            windowManager.removeView(listMenuDecorView);
            if (z) {
                callOnPanelClosed(panelFeatureState.featureId, panelFeatureState, null);
            }
        }
        panelFeatureState.isPrepared = false;
        panelFeatureState.isHandled = false;
        panelFeatureState.isOpen = false;
        panelFeatureState.shownPanelView = null;
        panelFeatureState.refreshDecorView = true;
        if (this.mPreparedPanel == panelFeatureState) {
            this.mPreparedPanel = null;
        }
        if (panelFeatureState.featureId == 0) {
            updateBackInvokedCallbackState();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r4.dispatchKeyEvent(r7) != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d6, code lost:
    
        if (r7.hideOverflowMenu() != false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00fa, code lost:
    
        if (r7.showOverflowMenu() != false) goto L91;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        View decorView;
        boolean z;
        boolean z2;
        ActionMenuView actionMenuView;
        ActionMenuPresenter actionMenuPresenter;
        Object obj = this.mHost;
        boolean z3 = true;
        if ((!(obj instanceof KeyEventDispatcher$Component) && !(obj instanceof AppCompatDialog)) || (decorView = this.mWindow.getDecorView()) == null || !BundleKt.dispatchBeforeHierarchy(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                AppCompatWindowCallback appCompatWindowCallback = this.mAppCompatWindowCallback;
                Window.Callback callback = this.mWindow.getCallback();
                appCompatWindowCallback.getClass();
                try {
                    appCompatWindowCallback.mDispatchKeyEventBypassEnabled = true;
                } finally {
                    appCompatWindowCallback.mDispatchKeyEventBypassEnabled = false;
                }
            }
            int keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode != 4) {
                    if (keyCode == 82) {
                        if (keyEvent.getRepeatCount() == 0) {
                            PanelFeatureState panelState = getPanelState(0);
                            if (!panelState.isOpen) {
                                preparePanel(panelState, keyEvent);
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if ((keyEvent.getFlags() & 128) == 0) {
                    z3 = false;
                }
                this.mLongPressBackDown = z3;
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.mActionMode == null) {
                        PanelFeatureState panelState2 = getPanelState(0);
                        DecorContentParent decorContentParent = this.mDecorContentParent;
                        Context context = this.mContext;
                        if (decorContentParent != null) {
                            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) decorContentParent;
                            actionBarOverlayLayout.pullChildren();
                            Toolbar toolbar = actionBarOverlayLayout.mDecorToolbar.mToolbar;
                            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.mMenuView) != null && actionMenuView.mReserveOverflow && !ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.mDecorContentParent;
                                actionBarOverlayLayout2.pullChildren();
                                ActionMenuView actionMenuView2 = actionBarOverlayLayout2.mDecorToolbar.mToolbar.mMenuView;
                                if (actionMenuView2 != null && (actionMenuPresenter = actionMenuView2.mPresenter) != null && actionMenuPresenter.isOverflowMenuShowing()) {
                                    ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.mDecorContentParent;
                                    actionBarOverlayLayout3.pullChildren();
                                    ActionMenuView actionMenuView3 = actionBarOverlayLayout3.mDecorToolbar.mToolbar.mMenuView;
                                    if (actionMenuView3 != null) {
                                        ActionMenuPresenter actionMenuPresenter2 = actionMenuView3.mPresenter;
                                        if (actionMenuPresenter2 != null) {
                                        }
                                    }
                                    z = false;
                                } else {
                                    if (!this.mDestroyed && preparePanel(panelState2, keyEvent)) {
                                        ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.mDecorContentParent;
                                        actionBarOverlayLayout4.pullChildren();
                                        ActionMenuView actionMenuView4 = actionBarOverlayLayout4.mDecorToolbar.mToolbar.mMenuView;
                                        if (actionMenuView4 != null) {
                                            ActionMenuPresenter actionMenuPresenter3 = actionMenuView4.mPresenter;
                                            if (actionMenuPresenter3 != null) {
                                            }
                                        }
                                    }
                                    z = false;
                                }
                                if (z) {
                                    AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                    if (audioManager != null) {
                                        audioManager.playSoundEffect(0);
                                        return true;
                                    }
                                    Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                    return true;
                                }
                            }
                        }
                        boolean z4 = panelState2.isOpen;
                        if (!z4 && !panelState2.isHandled) {
                            if (panelState2.isPrepared) {
                                if (panelState2.refreshMenuContent) {
                                    panelState2.isPrepared = false;
                                    z2 = preparePanel(panelState2, keyEvent);
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    openPanel(panelState2, keyEvent);
                                    z = true;
                                    if (z) {
                                    }
                                }
                            }
                            z = false;
                            if (z) {
                            }
                        } else {
                            closePanel(panelState2, true);
                            z = z4;
                            if (z) {
                            }
                        }
                    }
                }
                return false;
            }
            if (!onBackPressed()) {
                return false;
            }
        }
        return true;
    }

    public final void doInvalidatePanelMenu(int i) {
        PanelFeatureState panelState = getPanelState(i);
        if (panelState.menu != null) {
            Bundle bundle = new Bundle();
            panelState.menu.saveActionViewStates(bundle);
            if (bundle.size() > 0) {
                panelState.frozenActionViewState = bundle;
            }
            panelState.menu.stopDispatchingItemsChanged();
            panelState.menu.clear();
        }
        panelState.refreshMenuContent = true;
        panelState.refreshDecorView = true;
        if ((i == 108 || i == 0) && this.mDecorContentParent != null) {
            PanelFeatureState panelState2 = getPanelState(0);
            panelState2.isPrepared = false;
            preparePanel(panelState2, null);
        }
    }

    public final void ensureSubDecor() {
        ViewGroup viewGroup;
        CharSequence charSequence;
        Context context;
        if (!this.mSubDecorInstalled) {
            Context context2 = this.mContext;
            int[] iArr = R$styleable.AppCompatTheme;
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            if (obtainStyledAttributes.hasValue(117)) {
                int i = 0;
                int i2 = 1;
                if (obtainStyledAttributes.getBoolean(126, false)) {
                    requestWindowFeature(1);
                } else if (obtainStyledAttributes.getBoolean(117, false)) {
                    requestWindowFeature(108);
                }
                if (obtainStyledAttributes.getBoolean(118, false)) {
                    requestWindowFeature(109);
                }
                if (obtainStyledAttributes.getBoolean(119, false)) {
                    requestWindowFeature(10);
                }
                this.mIsFloating = obtainStyledAttributes.getBoolean(0, false);
                obtainStyledAttributes.recycle();
                ensureWindow();
                this.mWindow.getDecorView();
                LayoutInflater from = LayoutInflater.from(context2);
                if (!this.mWindowNoTitle) {
                    if (this.mIsFloating) {
                        viewGroup = (ViewGroup) from.inflate(com.portal.wg.lite.R.layout.abc_dialog_title_material, (ViewGroup) null);
                        this.mOverlayActionBar = false;
                        this.mHasActionBar = false;
                    } else if (this.mHasActionBar) {
                        TypedValue typedValue = new TypedValue();
                        context2.getTheme().resolveAttribute(com.portal.wg.lite.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            context = new ContextThemeWrapper(context2, typedValue.resourceId);
                        } else {
                            context = context2;
                        }
                        viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(com.portal.wg.lite.R.layout.abc_screen_toolbar, (ViewGroup) null);
                        DecorContentParent decorContentParent = (DecorContentParent) viewGroup.findViewById(com.portal.wg.lite.R.id.decor_content_parent);
                        this.mDecorContentParent = decorContentParent;
                        Window.Callback callback = this.mWindow.getCallback();
                        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) decorContentParent;
                        actionBarOverlayLayout.pullChildren();
                        actionBarOverlayLayout.mDecorToolbar.mWindowCallback = callback;
                        if (this.mOverlayActionBar) {
                            ((ActionBarOverlayLayout) this.mDecorContentParent).initFeature(109);
                        }
                        if (this.mFeatureProgress) {
                            ((ActionBarOverlayLayout) this.mDecorContentParent).initFeature(2);
                        }
                        if (this.mFeatureIndeterminateProgress) {
                            ((ActionBarOverlayLayout) this.mDecorContentParent).initFeature(5);
                        }
                    } else {
                        viewGroup = null;
                    }
                } else {
                    viewGroup = this.mOverlayActionMode ? (ViewGroup) from.inflate(com.portal.wg.lite.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(com.portal.wg.lite.R.layout.abc_screen_simple, (ViewGroup) null);
                }
                if (viewGroup != null) {
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(this, i);
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(viewGroup, anonymousClass3);
                    if (this.mDecorContentParent == null) {
                        this.mTitleView = (TextView) viewGroup.findViewById(com.portal.wg.lite.R.id.title);
                    }
                    Method method = ViewUtils.sComputeFitSystemWindowsMethod;
                    try {
                        Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
                        if (!method2.isAccessible()) {
                            method2.setAccessible(true);
                        }
                        method2.invoke(viewGroup, null);
                    } catch (IllegalAccessException e) {
                        Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
                    } catch (NoSuchMethodException unused) {
                        Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
                    } catch (InvocationTargetException e2) {
                        Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
                    }
                    ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.portal.wg.lite.R.id.action_bar_activity_content);
                    ViewGroup viewGroup2 = (ViewGroup) this.mWindow.findViewById(R.id.content);
                    if (viewGroup2 != null) {
                        while (viewGroup2.getChildCount() > 0) {
                            View childAt = viewGroup2.getChildAt(0);
                            viewGroup2.removeViewAt(0);
                            contentFrameLayout.addView(childAt);
                        }
                        viewGroup2.setId(-1);
                        contentFrameLayout.setId(R.id.content);
                        if (viewGroup2 instanceof FrameLayout) {
                            ((FrameLayout) viewGroup2).setForeground(null);
                        }
                    }
                    this.mWindow.setContentView(viewGroup);
                    contentFrameLayout.mAttachListener = new AnonymousClass3(this, i2);
                    this.mSubDecor = viewGroup;
                    Object obj = this.mHost;
                    if (obj instanceof Activity) {
                        charSequence = ((Activity) obj).getTitle();
                    } else {
                        charSequence = this.mTitle;
                    }
                    if (!TextUtils.isEmpty(charSequence)) {
                        DecorContentParent decorContentParent2 = this.mDecorContentParent;
                        if (decorContentParent2 != null) {
                            ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) decorContentParent2;
                            actionBarOverlayLayout2.pullChildren();
                            ToolbarWidgetWrapper toolbarWidgetWrapper = actionBarOverlayLayout2.mDecorToolbar;
                            if (!toolbarWidgetWrapper.mTitleSet) {
                                Toolbar toolbar = toolbarWidgetWrapper.mToolbar;
                                toolbarWidgetWrapper.mTitle = charSequence;
                                if ((toolbarWidgetWrapper.mDisplayOpts & 8) != 0) {
                                    toolbar.setTitle(charSequence);
                                    if (toolbarWidgetWrapper.mTitleSet) {
                                        ViewCompat.setAccessibilityPaneTitle(toolbar.getRootView(), charSequence);
                                    }
                                }
                            }
                        } else {
                            WindowDecorActionBar windowDecorActionBar = this.mActionBar;
                            if (windowDecorActionBar != null) {
                                ToolbarWidgetWrapper toolbarWidgetWrapper2 = windowDecorActionBar.mDecorToolbar;
                                if (!toolbarWidgetWrapper2.mTitleSet) {
                                    Toolbar toolbar2 = toolbarWidgetWrapper2.mToolbar;
                                    toolbarWidgetWrapper2.mTitle = charSequence;
                                    if ((toolbarWidgetWrapper2.mDisplayOpts & 8) != 0) {
                                        toolbar2.setTitle(charSequence);
                                        if (toolbarWidgetWrapper2.mTitleSet) {
                                            ViewCompat.setAccessibilityPaneTitle(toolbar2.getRootView(), charSequence);
                                        }
                                    }
                                }
                            } else {
                                TextView textView = this.mTitleView;
                                if (textView != null) {
                                    textView.setText(charSequence);
                                }
                            }
                        }
                    }
                    ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.mSubDecor.findViewById(R.id.content);
                    View decorView = this.mWindow.getDecorView();
                    contentFrameLayout2.mDecorPadding.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
                    WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                    if (ViewCompat.Api19Impl.isLaidOut(contentFrameLayout2)) {
                        contentFrameLayout2.requestLayout();
                    }
                    TypedArray obtainStyledAttributes2 = context2.obtainStyledAttributes(iArr);
                    if (contentFrameLayout2.mMinWidthMajor == null) {
                        contentFrameLayout2.mMinWidthMajor = new TypedValue();
                    }
                    obtainStyledAttributes2.getValue(124, contentFrameLayout2.mMinWidthMajor);
                    if (contentFrameLayout2.mMinWidthMinor == null) {
                        contentFrameLayout2.mMinWidthMinor = new TypedValue();
                    }
                    obtainStyledAttributes2.getValue(125, contentFrameLayout2.mMinWidthMinor);
                    if (obtainStyledAttributes2.hasValue(122)) {
                        if (contentFrameLayout2.mFixedWidthMajor == null) {
                            contentFrameLayout2.mFixedWidthMajor = new TypedValue();
                        }
                        obtainStyledAttributes2.getValue(122, contentFrameLayout2.mFixedWidthMajor);
                    }
                    if (obtainStyledAttributes2.hasValue(123)) {
                        if (contentFrameLayout2.mFixedWidthMinor == null) {
                            contentFrameLayout2.mFixedWidthMinor = new TypedValue();
                        }
                        obtainStyledAttributes2.getValue(123, contentFrameLayout2.mFixedWidthMinor);
                    }
                    if (obtainStyledAttributes2.hasValue(120)) {
                        if (contentFrameLayout2.mFixedHeightMajor == null) {
                            contentFrameLayout2.mFixedHeightMajor = new TypedValue();
                        }
                        obtainStyledAttributes2.getValue(120, contentFrameLayout2.mFixedHeightMajor);
                    }
                    if (obtainStyledAttributes2.hasValue(121)) {
                        if (contentFrameLayout2.mFixedHeightMinor == null) {
                            contentFrameLayout2.mFixedHeightMinor = new TypedValue();
                        }
                        obtainStyledAttributes2.getValue(121, contentFrameLayout2.mFixedHeightMinor);
                    }
                    obtainStyledAttributes2.recycle();
                    contentFrameLayout2.requestLayout();
                    this.mSubDecorInstalled = true;
                    PanelFeatureState panelState = getPanelState(0);
                    if (!this.mDestroyed && panelState.menu == null) {
                        invalidatePanelMenu(108);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.mHasActionBar + ", windowActionBarOverlay: " + this.mOverlayActionBar + ", android:windowIsFloating: " + this.mIsFloating + ", windowActionModeOverlay: " + this.mOverlayActionMode + ", windowNoTitle: " + this.mWindowNoTitle + " }");
            }
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
    }

    public final void ensureWindow() {
        if (this.mWindow == null) {
            Object obj = this.mHost;
            if (obj instanceof Activity) {
                attachToWindow(((Activity) obj).getWindow());
            }
        }
        if (this.mWindow != null) {
        } else {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final BaseMenuWrapper getAutoTimeNightModeManager(Context context) {
        if (this.mAutoTimeNightModeManager == null) {
            if (MenuHostHelper.sInstance == null) {
                Context applicationContext = context.getApplicationContext();
                MenuHostHelper.sInstance = new MenuHostHelper(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.mAutoTimeNightModeManager = new AutoTimeNightModeManager(MenuHostHelper.sInstance);
        }
        return this.mAutoTimeNightModeManager;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0006, code lost:
    
        if (r2 <= r5) goto L6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PanelFeatureState getPanelState(int i) {
        Object[] objArr;
        PanelFeatureState[] panelFeatureStateArr = this.mPanels;
        if (panelFeatureStateArr != null) {
            int length = panelFeatureStateArr.length;
            objArr = panelFeatureStateArr;
        }
        PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i + 1];
        if (panelFeatureStateArr != null) {
            System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
        }
        this.mPanels = panelFeatureStateArr2;
        objArr = panelFeatureStateArr2;
        PanelFeatureState panelFeatureState = objArr[i];
        if (panelFeatureState == 0) {
            ?? obj = new Object();
            obj.featureId = i;
            obj.refreshDecorView = false;
            objArr[i] = obj;
            return obj;
        }
        return panelFeatureState;
    }

    public final void initWindowDecorActionBar() {
        ensureSubDecor();
        if (this.mHasActionBar && this.mActionBar == null) {
            Object obj = this.mHost;
            if (obj instanceof Activity) {
                this.mActionBar = new WindowDecorActionBar((Activity) obj, this.mOverlayActionBar);
            } else if (obj instanceof Dialog) {
                this.mActionBar = new WindowDecorActionBar((Dialog) obj);
            }
            WindowDecorActionBar windowDecorActionBar = this.mActionBar;
            if (windowDecorActionBar != null) {
                boolean z = this.mEnableDefaultActionBarUp;
                if (!windowDecorActionBar.mDisplayHomeAsUpSet) {
                    windowDecorActionBar.setDisplayHomeAsUpEnabled(z);
                }
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void installViewFactory() {
        LayoutInflater from = LayoutInflater.from(this.mContext);
        if (from.getFactory() == null) {
            from.setFactory2(this);
        } else if (!(from.getFactory2() instanceof AppCompatDelegateImpl)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    public final void invalidatePanelMenu(int i) {
        this.mInvalidatePanelMenuFeatures = (1 << i) | this.mInvalidatePanelMenuFeatures;
        if (!this.mInvalidatePanelMenuPosted) {
            View decorView = this.mWindow.getDecorView();
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            ViewCompat.Api16Impl.postOnAnimation(decorView, this.mInvalidatePanelMenuRunnable);
            this.mInvalidatePanelMenuPosted = true;
        }
    }

    public final int mapNightMode(Context context, int i) {
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i == 3) {
                            if (this.mAutoBatteryNightModeManager == null) {
                                this.mAutoBatteryNightModeManager = new AutoTimeNightModeManager(context);
                            }
                            return this.mAutoBatteryNightModeManager.getApplyableNightMode();
                        }
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return getAutoTimeNightModeManager(context).getApplyableNightMode();
                }
            }
            return i;
        }
        return -1;
    }

    public final boolean onBackPressed() {
        ToolbarWidgetWrapper toolbarWidgetWrapper;
        Toolbar.ExpandedActionViewMenuPresenter expandedActionViewMenuPresenter;
        MenuItemImpl menuItemImpl;
        boolean z = this.mLongPressBackDown;
        this.mLongPressBackDown = false;
        PanelFeatureState panelState = getPanelState(0);
        if (panelState.isOpen) {
            if (!z) {
                closePanel(panelState, true);
                return true;
            }
        } else {
            androidx.appcompat.view.ActionMode actionMode = this.mActionMode;
            if (actionMode != null) {
                actionMode.finish();
                return true;
            }
            initWindowDecorActionBar();
            WindowDecorActionBar windowDecorActionBar = this.mActionBar;
            if (windowDecorActionBar == null || (toolbarWidgetWrapper = windowDecorActionBar.mDecorToolbar) == null || (expandedActionViewMenuPresenter = toolbarWidgetWrapper.mToolbar.mExpandedMenuPresenter) == null || (menuItemImpl = expandedActionViewMenuPresenter.mCurrentExpandedItem) == null) {
                return false;
            }
            if (expandedActionViewMenuPresenter == null) {
                menuItemImpl = null;
            }
            if (menuItemImpl != null) {
                menuItemImpl.collapseActionView();
            }
        }
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void onCreate() {
        String str;
        this.mBaseContextAttached = true;
        applyApplicationSpecificConfig(false, true);
        ensureWindow();
        Object obj = this.mHost;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    str = BundleKt.getParentActivityName(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                WindowDecorActionBar windowDecorActionBar = this.mActionBar;
                if (windowDecorActionBar == null) {
                    this.mEnableDefaultActionBarUp = true;
                } else if (!windowDecorActionBar.mDisplayHomeAsUpSet) {
                    windowDecorActionBar.setDisplayHomeAsUpEnabled(true);
                }
            }
            synchronized (AppCompatDelegate.sActivityDelegatesLock) {
                AppCompatDelegate.removeDelegateFromActives(this);
                AppCompatDelegate.sActivityDelegates.add(new WeakReference(this));
            }
        }
        this.mEffectiveConfiguration = new Configuration(this.mContext.getResources().getConfiguration());
        this.mCreated = true;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:68:0x01dc
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.LayoutInflater.Factory2
    public final android.view.View onCreateView(android.view.View r9, java.lang.String r10, android.content.Context r11, android.util.AttributeSet r12) {
        /*
            Method dump skipped, instructions count: 720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDestroy() {
        AutoTimeNightModeManager autoTimeNightModeManager;
        AutoTimeNightModeManager autoTimeNightModeManager2;
        if (this.mHost instanceof Activity) {
            synchronized (AppCompatDelegate.sActivityDelegatesLock) {
                AppCompatDelegate.removeDelegateFromActives(this);
            }
        }
        if (this.mInvalidatePanelMenuPosted) {
            this.mWindow.getDecorView().removeCallbacks(this.mInvalidatePanelMenuRunnable);
        }
        this.mDestroyed = true;
        if (this.mLocalNightMode != -100) {
            Object obj = this.mHost;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                sLocalNightModes.put(this.mHost.getClass().getName(), Integer.valueOf(this.mLocalNightMode));
                autoTimeNightModeManager = this.mAutoTimeNightModeManager;
                if (autoTimeNightModeManager != null) {
                    autoTimeNightModeManager.cleanup();
                }
                autoTimeNightModeManager2 = this.mAutoBatteryNightModeManager;
                if (autoTimeNightModeManager2 == null) {
                    autoTimeNightModeManager2.cleanup();
                    return;
                }
                return;
            }
        }
        sLocalNightModes.remove(this.mHost.getClass().getName());
        autoTimeNightModeManager = this.mAutoTimeNightModeManager;
        if (autoTimeNightModeManager != null) {
        }
        autoTimeNightModeManager2 = this.mAutoBatteryNightModeManager;
        if (autoTimeNightModeManager2 == null) {
        }
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public final boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
        int i;
        PanelFeatureState panelFeatureState;
        Window.Callback callback = this.mWindow.getCallback();
        if (callback != null && !this.mDestroyed) {
            MenuBuilder rootMenu = menuBuilder.getRootMenu();
            PanelFeatureState[] panelFeatureStateArr = this.mPanels;
            if (panelFeatureStateArr != null) {
                i = panelFeatureStateArr.length;
            } else {
                i = 0;
            }
            int i2 = 0;
            while (true) {
                if (i2 < i) {
                    panelFeatureState = panelFeatureStateArr[i2];
                    if (panelFeatureState != null && panelFeatureState.menu == rootMenu) {
                        break;
                    }
                    i2++;
                } else {
                    panelFeatureState = null;
                    break;
                }
            }
            if (panelFeatureState != null) {
                return callback.onMenuItemSelected(panelFeatureState.featureId, menuItem);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r6.isOverflowMenuShowing() != false) goto L20;
     */
    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMenuModeChange(MenuBuilder menuBuilder) {
        ActionMenuView actionMenuView;
        ActionMenuPresenter actionMenuPresenter;
        ActionMenuPresenter actionMenuPresenter2;
        ActionMenuPresenter actionMenuPresenter3;
        DecorContentParent decorContentParent = this.mDecorContentParent;
        if (decorContentParent != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) decorContentParent;
            actionBarOverlayLayout.pullChildren();
            Toolbar toolbar = actionBarOverlayLayout.mDecorToolbar.mToolbar;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.mMenuView) != null && actionMenuView.mReserveOverflow) {
                if (ViewConfiguration.get(this.mContext).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.mDecorContentParent;
                    actionBarOverlayLayout2.pullChildren();
                    ActionMenuView actionMenuView2 = actionBarOverlayLayout2.mDecorToolbar.mToolbar.mMenuView;
                    if (actionMenuView2 != null) {
                        ActionMenuPresenter actionMenuPresenter4 = actionMenuView2.mPresenter;
                        if (actionMenuPresenter4 != null) {
                            if (actionMenuPresenter4.mPostedOpenRunnable == null) {
                            }
                        }
                    }
                }
                Window.Callback callback = this.mWindow.getCallback();
                ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.mDecorContentParent;
                actionBarOverlayLayout3.pullChildren();
                ActionMenuView actionMenuView3 = actionBarOverlayLayout3.mDecorToolbar.mToolbar.mMenuView;
                if (actionMenuView3 != null && (actionMenuPresenter2 = actionMenuView3.mPresenter) != null && actionMenuPresenter2.isOverflowMenuShowing()) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.mDecorContentParent;
                    actionBarOverlayLayout4.pullChildren();
                    ActionMenuView actionMenuView4 = actionBarOverlayLayout4.mDecorToolbar.mToolbar.mMenuView;
                    if (actionMenuView4 != null && (actionMenuPresenter3 = actionMenuView4.mPresenter) != null) {
                        actionMenuPresenter3.hideOverflowMenu();
                    }
                    if (!this.mDestroyed) {
                        callback.onPanelClosed(108, getPanelState(0).menu);
                        return;
                    }
                    return;
                }
                if (callback != null && !this.mDestroyed) {
                    if (this.mInvalidatePanelMenuPosted && (1 & this.mInvalidatePanelMenuFeatures) != 0) {
                        View decorView = this.mWindow.getDecorView();
                        AnonymousClass2 anonymousClass2 = this.mInvalidatePanelMenuRunnable;
                        decorView.removeCallbacks(anonymousClass2);
                        anonymousClass2.run();
                    }
                    PanelFeatureState panelState = getPanelState(0);
                    MenuBuilder menuBuilder2 = panelState.menu;
                    if (menuBuilder2 != null && !panelState.refreshMenuContent && callback.onPreparePanel(0, panelState.createdPanelView, menuBuilder2)) {
                        callback.onMenuOpened(108, panelState.menu);
                        ActionBarOverlayLayout actionBarOverlayLayout5 = (ActionBarOverlayLayout) this.mDecorContentParent;
                        actionBarOverlayLayout5.pullChildren();
                        ActionMenuView actionMenuView5 = actionBarOverlayLayout5.mDecorToolbar.mToolbar.mMenuView;
                        if (actionMenuView5 != null && (actionMenuPresenter = actionMenuView5.mPresenter) != null) {
                            actionMenuPresenter.showOverflowMenu();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        PanelFeatureState panelState2 = getPanelState(0);
        panelState2.refreshDecorView = true;
        closePanel(panelState2, false);
        openPanel(panelState2, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0176, code lost:
    
        if (r2.mAdapter.getCount() > 0) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0156, code lost:
    
        if (r2 != null) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void openPanel(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        Context context;
        int i;
        ViewGroup.LayoutParams layoutParams;
        boolean z = panelFeatureState.isOpen;
        int i2 = panelFeatureState.featureId;
        if (!z && !this.mDestroyed) {
            Context context2 = this.mContext;
            if (i2 != 0 || (context2.getResources().getConfiguration().screenLayout & 15) != 4) {
                Window.Callback callback = this.mWindow.getCallback();
                if (callback != null && !callback.onMenuOpened(i2, panelFeatureState.menu)) {
                    closePanel(panelFeatureState, true);
                    return;
                }
                WindowManager windowManager = (WindowManager) context2.getSystemService("window");
                if (windowManager != null && preparePanel(panelFeatureState, keyEvent)) {
                    ListMenuDecorView listMenuDecorView = panelFeatureState.decorView;
                    if (listMenuDecorView != null && !panelFeatureState.refreshDecorView) {
                        View view = panelFeatureState.createdPanelView;
                        if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                            i = -1;
                            panelFeatureState.isHandled = false;
                            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                            layoutParams2.gravity = panelFeatureState.gravity;
                            layoutParams2.windowAnimations = panelFeatureState.windowAnimations;
                            windowManager.addView(panelFeatureState.decorView, layoutParams2);
                            panelFeatureState.isOpen = true;
                            if (i2 != 0) {
                                updateBackInvokedCallbackState();
                                return;
                            }
                            return;
                        }
                    } else {
                        if (listMenuDecorView == null) {
                            initWindowDecorActionBar();
                            WindowDecorActionBar windowDecorActionBar = this.mActionBar;
                            if (windowDecorActionBar != null) {
                                context = windowDecorActionBar.getThemedContext();
                            } else {
                                context = null;
                            }
                            if (context != null) {
                                context2 = context;
                            }
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme newTheme = context2.getResources().newTheme();
                            newTheme.setTo(context2.getTheme());
                            newTheme.resolveAttribute(com.portal.wg.lite.R.attr.actionBarPopupTheme, typedValue, true);
                            int i3 = typedValue.resourceId;
                            if (i3 != 0) {
                                newTheme.applyStyle(i3, true);
                            }
                            newTheme.resolveAttribute(com.portal.wg.lite.R.attr.panelMenuListTheme, typedValue, true);
                            int i4 = typedValue.resourceId;
                            if (i4 != 0) {
                                newTheme.applyStyle(i4, true);
                            } else {
                                newTheme.applyStyle(com.portal.wg.lite.R.style.Theme_AppCompat_CompactMenu, true);
                            }
                            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context2, 0);
                            contextThemeWrapper.getTheme().setTo(newTheme);
                            panelFeatureState.listPresenterContext = contextThemeWrapper;
                            TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(R$styleable.AppCompatTheme);
                            panelFeatureState.background = obtainStyledAttributes.getResourceId(86, 0);
                            panelFeatureState.windowAnimations = obtainStyledAttributes.getResourceId(1, 0);
                            obtainStyledAttributes.recycle();
                            panelFeatureState.decorView = new ListMenuDecorView(panelFeatureState.listPresenterContext);
                            panelFeatureState.gravity = 81;
                        } else if (panelFeatureState.refreshDecorView && listMenuDecorView.getChildCount() > 0) {
                            panelFeatureState.decorView.removeAllViews();
                        }
                        View view2 = panelFeatureState.createdPanelView;
                        if (view2 != null) {
                            panelFeatureState.shownPanelView = view2;
                        } else {
                            if (panelFeatureState.menu != null) {
                                if (this.mPanelMenuPresenterCallback == null) {
                                    this.mPanelMenuPresenterCallback = new AnonymousClass3(this, 3);
                                }
                                AnonymousClass3 anonymousClass3 = this.mPanelMenuPresenterCallback;
                                if (panelFeatureState.listMenuPresenter == null) {
                                    ListMenuPresenter listMenuPresenter = new ListMenuPresenter(panelFeatureState.listPresenterContext);
                                    panelFeatureState.listMenuPresenter = listMenuPresenter;
                                    listMenuPresenter.mCallback = anonymousClass3;
                                    MenuBuilder menuBuilder = panelFeatureState.menu;
                                    menuBuilder.addMenuPresenter(listMenuPresenter, menuBuilder.mContext);
                                }
                                ListMenuPresenter listMenuPresenter2 = panelFeatureState.listMenuPresenter;
                                ListMenuDecorView listMenuDecorView2 = panelFeatureState.decorView;
                                if (listMenuPresenter2.mMenuView == null) {
                                    listMenuPresenter2.mMenuView = (ExpandedMenuView) listMenuPresenter2.mInflater.inflate(com.portal.wg.lite.R.layout.abc_expanded_menu_layout, (ViewGroup) listMenuDecorView2, false);
                                    if (listMenuPresenter2.mAdapter == null) {
                                        listMenuPresenter2.mAdapter = new ListMenuPresenter.MenuAdapter();
                                    }
                                    listMenuPresenter2.mMenuView.setAdapter((ListAdapter) listMenuPresenter2.mAdapter);
                                    listMenuPresenter2.mMenuView.setOnItemClickListener(listMenuPresenter2);
                                }
                                ExpandedMenuView expandedMenuView = listMenuPresenter2.mMenuView;
                                panelFeatureState.shownPanelView = expandedMenuView;
                            }
                            panelFeatureState.refreshDecorView = true;
                            return;
                        }
                        if (panelFeatureState.shownPanelView != null) {
                            if (panelFeatureState.createdPanelView == null) {
                                ListMenuPresenter listMenuPresenter3 = panelFeatureState.listMenuPresenter;
                                if (listMenuPresenter3.mAdapter == null) {
                                    listMenuPresenter3.mAdapter = new ListMenuPresenter.MenuAdapter();
                                }
                            }
                            ViewGroup.LayoutParams layoutParams3 = panelFeatureState.shownPanelView.getLayoutParams();
                            if (layoutParams3 == null) {
                                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
                            }
                            panelFeatureState.decorView.setBackgroundResource(panelFeatureState.background);
                            ViewParent parent = panelFeatureState.shownPanelView.getParent();
                            if (parent instanceof ViewGroup) {
                                ((ViewGroup) parent).removeView(panelFeatureState.shownPanelView);
                            }
                            panelFeatureState.decorView.addView(panelFeatureState.shownPanelView, layoutParams3);
                            if (!panelFeatureState.shownPanelView.hasFocus()) {
                                panelFeatureState.shownPanelView.requestFocus();
                            }
                        }
                        panelFeatureState.refreshDecorView = true;
                        return;
                    }
                    i = -2;
                    panelFeatureState.isHandled = false;
                    WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                    layoutParams22.gravity = panelFeatureState.gravity;
                    layoutParams22.windowAnimations = panelFeatureState.windowAnimations;
                    windowManager.addView(panelFeatureState.decorView, layoutParams22);
                    panelFeatureState.isOpen = true;
                    if (i2 != 0) {
                    }
                }
            }
        }
    }

    public final boolean performPanelShortcut(PanelFeatureState panelFeatureState, int i, KeyEvent keyEvent) {
        MenuBuilder menuBuilder;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((!panelFeatureState.isPrepared && !preparePanel(panelFeatureState, keyEvent)) || (menuBuilder = panelFeatureState.menu) == null) {
            return false;
        }
        return menuBuilder.performShortcut(i, keyEvent, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00cb, code lost:
    
        if (r13.menu == null) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean preparePanel(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        boolean z;
        DecorContentParent decorContentParent;
        DecorContentParent decorContentParent2;
        Resources.Theme theme;
        int i;
        boolean z2;
        DecorContentParent decorContentParent3;
        DecorContentParent decorContentParent4;
        if (!this.mDestroyed) {
            boolean z3 = panelFeatureState.isPrepared;
            int i2 = panelFeatureState.featureId;
            if (z3) {
                return true;
            }
            PanelFeatureState panelFeatureState2 = this.mPreparedPanel;
            if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
                closePanel(panelFeatureState2, false);
            }
            Window.Callback callback = this.mWindow.getCallback();
            if (callback != null) {
                panelFeatureState.createdPanelView = callback.onCreatePanelView(i2);
            }
            if (i2 != 0 && i2 != 108) {
                z = false;
            } else {
                z = true;
            }
            if (z && (decorContentParent4 = this.mDecorContentParent) != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) decorContentParent4;
                actionBarOverlayLayout.pullChildren();
                actionBarOverlayLayout.mDecorToolbar.mMenuPrepared = true;
            }
            if (panelFeatureState.createdPanelView == null) {
                MenuBuilder menuBuilder = panelFeatureState.menu;
                if (menuBuilder == null || panelFeatureState.refreshMenuContent) {
                    if (menuBuilder == null) {
                        Context context = this.mContext;
                        if ((i2 == 0 || i2 == 108) && this.mDecorContentParent != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme2 = context.getTheme();
                            theme2.resolveAttribute(com.portal.wg.lite.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                theme = context.getResources().newTheme();
                                theme.setTo(theme2);
                                theme.applyStyle(typedValue.resourceId, true);
                                theme.resolveAttribute(com.portal.wg.lite.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme2.resolveAttribute(com.portal.wg.lite.R.attr.actionBarWidgetTheme, typedValue, true);
                                theme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (theme == null) {
                                    theme = context.getResources().newTheme();
                                    theme.setTo(theme2);
                                }
                                theme.applyStyle(typedValue.resourceId, true);
                            }
                            if (theme != null) {
                                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, 0);
                                contextThemeWrapper.getTheme().setTo(theme);
                                context = contextThemeWrapper;
                            }
                        }
                        MenuBuilder menuBuilder2 = new MenuBuilder(context);
                        menuBuilder2.mCallback = this;
                        MenuBuilder menuBuilder3 = panelFeatureState.menu;
                        if (menuBuilder2 != menuBuilder3) {
                            if (menuBuilder3 != null) {
                                menuBuilder3.removeMenuPresenter(panelFeatureState.listMenuPresenter);
                            }
                            panelFeatureState.menu = menuBuilder2;
                            ListMenuPresenter listMenuPresenter = panelFeatureState.listMenuPresenter;
                            if (listMenuPresenter != null) {
                                menuBuilder2.addMenuPresenter(listMenuPresenter, menuBuilder2.mContext);
                            }
                        }
                    }
                    if (z && (decorContentParent2 = this.mDecorContentParent) != null) {
                        if (this.mActionMenuPresenterCallback == null) {
                            this.mActionMenuPresenterCallback = new AnonymousClass3(this, 2);
                        }
                        ((ActionBarOverlayLayout) decorContentParent2).setMenu(panelFeatureState.menu, this.mActionMenuPresenterCallback);
                    }
                    panelFeatureState.menu.stopDispatchingItemsChanged();
                    if (!callback.onCreatePanelMenu(i2, panelFeatureState.menu)) {
                        MenuBuilder menuBuilder4 = panelFeatureState.menu;
                        if (menuBuilder4 != null) {
                            if (menuBuilder4 != null) {
                                menuBuilder4.removeMenuPresenter(panelFeatureState.listMenuPresenter);
                            }
                            panelFeatureState.menu = null;
                        }
                        if (z && (decorContentParent = this.mDecorContentParent) != null) {
                            ((ActionBarOverlayLayout) decorContentParent).setMenu(null, this.mActionMenuPresenterCallback);
                        }
                    } else {
                        panelFeatureState.refreshMenuContent = false;
                    }
                }
                panelFeatureState.menu.stopDispatchingItemsChanged();
                Bundle bundle = panelFeatureState.frozenActionViewState;
                if (bundle != null) {
                    panelFeatureState.menu.restoreActionViewStates(bundle);
                    panelFeatureState.frozenActionViewState = null;
                }
                if (!callback.onPreparePanel(0, panelFeatureState.createdPanelView, panelFeatureState.menu)) {
                    if (z && (decorContentParent3 = this.mDecorContentParent) != null) {
                        ((ActionBarOverlayLayout) decorContentParent3).setMenu(null, this.mActionMenuPresenterCallback);
                    }
                    panelFeatureState.menu.startDispatchingItemsChanged();
                    return false;
                }
                if (keyEvent != null) {
                    i = keyEvent.getDeviceId();
                } else {
                    i = -1;
                }
                if (KeyCharacterMap.load(i).getKeyboardType() != 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                panelFeatureState.menu.setQwertyMode(z2);
                panelFeatureState.menu.startDispatchingItemsChanged();
            }
            panelFeatureState.isPrepared = true;
            panelFeatureState.isHandled = false;
            this.mPreparedPanel = panelFeatureState;
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final boolean requestWindowFeature(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.mWindowNoTitle && i == 108) {
            return false;
        }
        if (this.mHasActionBar && i == 1) {
            this.mHasActionBar = false;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 5) {
                    if (i != 10) {
                        if (i != 108) {
                            if (i != 109) {
                                return this.mWindow.requestFeature(i);
                            }
                            throwFeatureRequestIfSubDecorInstalled();
                            this.mOverlayActionBar = true;
                            return true;
                        }
                        throwFeatureRequestIfSubDecorInstalled();
                        this.mHasActionBar = true;
                        return true;
                    }
                    throwFeatureRequestIfSubDecorInstalled();
                    this.mOverlayActionMode = true;
                    return true;
                }
                throwFeatureRequestIfSubDecorInstalled();
                this.mFeatureIndeterminateProgress = true;
                return true;
            }
            throwFeatureRequestIfSubDecorInstalled();
            this.mFeatureProgress = true;
            return true;
        }
        throwFeatureRequestIfSubDecorInstalled();
        this.mWindowNoTitle = true;
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void setContentView(View view) {
        ensureSubDecor();
        ViewGroup viewGroup = (ViewGroup) this.mSubDecor.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.mAppCompatWindowCallback.bypassOnContentChanged(this.mWindow.getCallback());
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
        DecorContentParent decorContentParent = this.mDecorContentParent;
        if (decorContentParent != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) decorContentParent;
            actionBarOverlayLayout.pullChildren();
            ToolbarWidgetWrapper toolbarWidgetWrapper = actionBarOverlayLayout.mDecorToolbar;
            if (!toolbarWidgetWrapper.mTitleSet) {
                Toolbar toolbar = toolbarWidgetWrapper.mToolbar;
                toolbarWidgetWrapper.mTitle = charSequence;
                if ((toolbarWidgetWrapper.mDisplayOpts & 8) != 0) {
                    toolbar.setTitle(charSequence);
                    if (toolbarWidgetWrapper.mTitleSet) {
                        ViewCompat.setAccessibilityPaneTitle(toolbar.getRootView(), charSequence);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        WindowDecorActionBar windowDecorActionBar = this.mActionBar;
        if (windowDecorActionBar != null) {
            ToolbarWidgetWrapper toolbarWidgetWrapper2 = windowDecorActionBar.mDecorToolbar;
            if (!toolbarWidgetWrapper2.mTitleSet) {
                Toolbar toolbar2 = toolbarWidgetWrapper2.mToolbar;
                toolbarWidgetWrapper2.mTitle = charSequence;
                if ((toolbarWidgetWrapper2.mDisplayOpts & 8) != 0) {
                    toolbar2.setTitle(charSequence);
                    if (toolbarWidgetWrapper2.mTitleSet) {
                        ViewCompat.setAccessibilityPaneTitle(toolbar2.getRootView(), charSequence);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = this.mTitleView;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b8  */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.lang.Object, androidx.appcompat.view.StandaloneActionMode, androidx.appcompat.view.menu.MenuBuilder$Callback, androidx.appcompat.view.ActionMode] */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final androidx.appcompat.view.ActionMode startSupportActionMode(ActionMode.Callback callback) {
        ViewGroup viewGroup;
        Context context;
        androidx.appcompat.view.ActionMode actionMode = this.mActionMode;
        if (actionMode != null) {
            actionMode.finish();
        }
        int i = 1;
        KeyPair keyPair = new KeyPair(this, i, callback);
        initWindowDecorActionBar();
        WindowDecorActionBar windowDecorActionBar = this.mActionBar;
        int i2 = 0;
        if (windowDecorActionBar != null) {
            WindowDecorActionBar.ActionModeImpl actionModeImpl = windowDecorActionBar.mActionMode;
            if (actionModeImpl != null) {
                actionModeImpl.finish();
            }
            windowDecorActionBar.mOverlayLayout.setHideOnContentScrollEnabled(false);
            windowDecorActionBar.mContextView.killMode();
            WindowDecorActionBar.ActionModeImpl actionModeImpl2 = new WindowDecorActionBar.ActionModeImpl(windowDecorActionBar.mContextView.getContext(), keyPair);
            MenuBuilder menuBuilder = actionModeImpl2.mMenu;
            menuBuilder.stopDispatchingItemsChanged();
            try {
                if (((ActionMode.Callback) actionModeImpl2.mCallback.privateKey).onCreateActionMode(actionModeImpl2, menuBuilder)) {
                    windowDecorActionBar.mActionMode = actionModeImpl2;
                    actionModeImpl2.invalidate();
                    windowDecorActionBar.mContextView.initForMode(actionModeImpl2);
                    windowDecorActionBar.animateToMode(true);
                } else {
                    actionModeImpl2 = null;
                }
                this.mActionMode = actionModeImpl2;
            } finally {
                menuBuilder.startDispatchingItemsChanged();
            }
        }
        if (this.mActionMode == null) {
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.mFadeAnim;
            if (viewPropertyAnimatorCompat != null) {
                viewPropertyAnimatorCompat.cancel();
            }
            androidx.appcompat.view.ActionMode actionMode2 = this.mActionMode;
            if (actionMode2 != null) {
                actionMode2.finish();
            }
            if (this.mActionModeView == null) {
                boolean z = this.mIsFloating;
                Context context2 = this.mContext;
                if (z) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context2.getTheme();
                    theme.resolveAttribute(com.portal.wg.lite.R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context2.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context2, 0);
                        contextThemeWrapper.getTheme().setTo(newTheme);
                        context2 = contextThemeWrapper;
                    }
                    this.mActionModeView = new ActionBarContextView(context2, null);
                    PopupWindow popupWindow = new PopupWindow(context2, (AttributeSet) null, com.portal.wg.lite.R.attr.actionModePopupWindowStyle);
                    this.mActionModePopup = popupWindow;
                    PopupWindowCompat$Api23Impl.setWindowLayoutType(popupWindow, 2);
                    this.mActionModePopup.setContentView(this.mActionModeView);
                    this.mActionModePopup.setWidth(-1);
                    context2.getTheme().resolveAttribute(com.portal.wg.lite.R.attr.actionBarSize, typedValue, true);
                    this.mActionModeView.mContentHeight = TypedValue.complexToDimensionPixelSize(typedValue.data, context2.getResources().getDisplayMetrics());
                    this.mActionModePopup.setHeight(-2);
                    this.mShowActionModePopup = new AnonymousClass2(this, i);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.mSubDecor.findViewById(com.portal.wg.lite.R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        initWindowDecorActionBar();
                        WindowDecorActionBar windowDecorActionBar2 = this.mActionBar;
                        if (windowDecorActionBar2 != null) {
                            context = windowDecorActionBar2.getThemedContext();
                        } else {
                            context = null;
                        }
                        if (context != null) {
                            context2 = context;
                        }
                        viewStubCompat.mInflater = LayoutInflater.from(context2);
                        this.mActionModeView = (ActionBarContextView) viewStubCompat.inflate();
                    }
                }
            }
            if (this.mActionModeView != null) {
                ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2 = this.mFadeAnim;
                if (viewPropertyAnimatorCompat2 != null) {
                    viewPropertyAnimatorCompat2.cancel();
                }
                this.mActionModeView.killMode();
                Context context3 = this.mActionModeView.getContext();
                ActionBarContextView actionBarContextView = this.mActionModeView;
                ?? obj = new Object();
                obj.mContext = context3;
                obj.mContextView = actionBarContextView;
                obj.mCallback = keyPair;
                MenuBuilder menuBuilder2 = new MenuBuilder(actionBarContextView.getContext());
                menuBuilder2.mDefaultShowAsAction = 1;
                obj.mMenu = menuBuilder2;
                menuBuilder2.mCallback = obj;
                if (((ActionMode.Callback) keyPair.privateKey).onCreateActionMode(obj, menuBuilder2)) {
                    obj.invalidate();
                    this.mActionModeView.initForMode(obj);
                    this.mActionMode = obj;
                    if (this.mSubDecorInstalled && (viewGroup = this.mSubDecor) != null) {
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        if (ViewCompat.Api19Impl.isLaidOut(viewGroup)) {
                            this.mActionModeView.setAlpha(0.0f);
                            ViewPropertyAnimatorCompat animate = ViewCompat.animate(this.mActionModeView);
                            animate.alpha(1.0f);
                            this.mFadeAnim = animate;
                            animate.setListener(new AnonymousClass7(i2, this));
                            if (this.mActionModePopup != null) {
                                this.mWindow.getDecorView().post(this.mShowActionModePopup);
                            }
                        }
                    }
                    this.mActionModeView.setAlpha(1.0f);
                    this.mActionModeView.setVisibility(0);
                    if (this.mActionModeView.getParent() instanceof View) {
                        View view = (View) this.mActionModeView.getParent();
                        WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                        ViewCompat.Api20Impl.requestApplyInsets(view);
                    }
                    if (this.mActionModePopup != null) {
                    }
                } else {
                    this.mActionMode = null;
                }
            }
            updateBackInvokedCallbackState();
            this.mActionMode = this.mActionMode;
        }
        updateBackInvokedCallbackState();
        return this.mActionMode;
    }

    public final void throwFeatureRequestIfSubDecorInstalled() {
        if (!this.mSubDecorInstalled) {
        } else {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void updateBackInvokedCallbackState() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.mDispatcher != null && (getPanelState(0).isOpen || this.mActionMode != null)) {
                z = true;
            }
            if (z && this.mBackCallback == null) {
                this.mBackCallback = Api33Impl.registerOnBackPressedCallback(this.mDispatcher, this);
            } else if (!z && (onBackInvokedCallback = this.mBackCallback) != null) {
                Api33Impl.unregisterOnBackInvokedCallback(this.mDispatcher, onBackInvokedCallback);
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class AutoTimeNightModeManager extends BaseMenuWrapper {
        public final /* synthetic */ int $r8$classId = 1;
        public final Object mTwilightManager;

        public AutoTimeNightModeManager(MenuHostHelper menuHostHelper) {
            super(AppCompatDelegateImpl.this);
            this.mTwilightManager = menuHostHelper;
        }

        @Override // androidx.appcompat.view.menu.BaseMenuWrapper
        public final IntentFilter createIntentFilterForBroadcastReceiver() {
            switch (this.$r8$classId) {
                case 0:
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.TIME_SET");
                    intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
                    intentFilter.addAction("android.intent.action.TIME_TICK");
                    return intentFilter;
                default:
                    IntentFilter intentFilter2 = new IntentFilter();
                    intentFilter2.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                    return intentFilter2;
            }
        }

        /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object, androidx.appcompat.app.TwilightCalculator] */
        @Override // androidx.appcompat.view.menu.BaseMenuWrapper
        public final int getApplyableNightMode() {
            Location location;
            boolean z;
            long j;
            Location location2;
            switch (this.$r8$classId) {
                case 0:
                    MenuHostHelper menuHostHelper = (MenuHostHelper) this.mTwilightManager;
                    TwilightManager$TwilightState twilightManager$TwilightState = (TwilightManager$TwilightState) menuHostHelper.mProviderToLifecycleContainers;
                    LocationManager locationManager = (LocationManager) menuHostHelper.mMenuProviders;
                    if (twilightManager$TwilightState.nextUpdate > System.currentTimeMillis()) {
                        z = twilightManager$TwilightState.isNight;
                    } else {
                        Context context = (Context) menuHostHelper.mOnInvalidateMenuCallback;
                        Location location3 = null;
                        if (ContextCompat.checkSelfPermission$1(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                            try {
                            } catch (Exception e) {
                                Log.d("TwilightManager", "Failed to get last known location", e);
                            }
                            if (locationManager.isProviderEnabled("network")) {
                                location2 = locationManager.getLastKnownLocation("network");
                                location = location2;
                            }
                            location2 = null;
                            location = location2;
                        } else {
                            location = null;
                        }
                        if (ContextCompat.checkSelfPermission$1(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                            try {
                                if (locationManager.isProviderEnabled("gps")) {
                                    location3 = locationManager.getLastKnownLocation("gps");
                                }
                            } catch (Exception e2) {
                                Log.d("TwilightManager", "Failed to get last known location", e2);
                            }
                        }
                        if (location3 == null || location == null ? location3 != null : location3.getTime() > location.getTime()) {
                            location = location3;
                        }
                        z = false;
                        if (location != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (TwilightCalculator.sInstance == null) {
                                TwilightCalculator.sInstance = new Object();
                            }
                            TwilightCalculator twilightCalculator = TwilightCalculator.sInstance;
                            twilightCalculator.calculateTwilight(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
                            twilightCalculator.calculateTwilight(currentTimeMillis, location.getLatitude(), location.getLongitude());
                            if (twilightCalculator.state == 1) {
                                z = true;
                            }
                            long j2 = twilightCalculator.sunrise;
                            long j3 = twilightCalculator.sunset;
                            twilightCalculator.calculateTwilight(86400000 + currentTimeMillis, location.getLatitude(), location.getLongitude());
                            long j4 = twilightCalculator.sunrise;
                            if (j2 != -1 && j3 != -1) {
                                if (currentTimeMillis > j3) {
                                    j2 = j4;
                                } else if (currentTimeMillis > j2) {
                                    j2 = j3;
                                }
                                j = j2 + 60000;
                            } else {
                                j = currentTimeMillis + 43200000;
                            }
                            twilightManager$TwilightState.isNight = z;
                            twilightManager$TwilightState.nextUpdate = j;
                        } else {
                            Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                            int i = Calendar.getInstance().get(11);
                            if (i < 6 || i >= 22) {
                                z = true;
                            }
                        }
                    }
                    if (!z) {
                        return 1;
                    }
                    return 2;
                default:
                    if (((PowerManager) this.mTwilightManager).isPowerSaveMode()) {
                        return 2;
                    }
                    return 1;
            }
        }

        @Override // androidx.appcompat.view.menu.BaseMenuWrapper
        public final void onChange() {
            switch (this.$r8$classId) {
                case 0:
                    AppCompatDelegateImpl.this.applyApplicationSpecificConfig(true, true);
                    return;
                default:
                    AppCompatDelegateImpl.this.applyApplicationSpecificConfig(true, true);
                    return;
            }
        }

        public AutoTimeNightModeManager(Context context) {
            super(AppCompatDelegateImpl.this);
            this.mTwilightManager = (PowerManager) context.getApplicationContext().getSystemService("power");
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class Api26Impl {
        public static void generateConfigDelta_colorMode(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            i = configuration.colorMode;
            int i7 = i & 3;
            i2 = configuration2.colorMode;
            int i8 = i2 & 3;
            if (i7 != i8) {
                i6 = configuration3.colorMode;
                configuration3.colorMode = i6 | i8;
            }
            i3 = configuration.colorMode;
            int i9 = i3 & 12;
            i4 = configuration2.colorMode;
            int i10 = i4 & 12;
            if (i9 != i10) {
                i5 = configuration3.colorMode;
                configuration3.colorMode = i5 | i10;
            }
        }

        public static void start(Context context, String str) {
            Intent intent = new Intent(context, (Class<?>) UpdateDownloadService.class);
            intent.putExtra("download_url", str);
            if (Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(intent);
            } else {
                context.startService(intent);
            }
        }

        public static void start(Context context) {
            Intent intent = new Intent(context, (Class<?>) VpnNotificationService.class);
            if (Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(intent);
            } else {
                context.startService(intent);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void setContentView(int i) {
        ensureSubDecor();
        ViewGroup viewGroup = (ViewGroup) this.mSubDecor.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.mContext).inflate(i, viewGroup);
        this.mAppCompatWindowCallback.bypassOnContentChanged(this.mWindow.getCallback());
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ensureSubDecor();
        ViewGroup viewGroup = (ViewGroup) this.mSubDecor.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.mAppCompatWindowCallback.bypassOnContentChanged(this.mWindow.getCallback());
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
