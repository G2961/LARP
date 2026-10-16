package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.ViewPropertyAnimatorCompatSet;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuPresenter;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ToolbarWidgetWrapper;
import androidx.core.os.BundleKt;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.fragment.app.Fragment;
import com.portal.wg.lite.crypto.KeyPair;
import com.portal.wg.lite.widget.SlashDrawable$$ExternalSyntheticLambda0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class WindowDecorActionBar extends BundleKt {
    public static final AccelerateInterpolator sHideInterpolator = new AccelerateInterpolator();
    public static final DecelerateInterpolator sShowInterpolator = new DecelerateInterpolator();
    public ActionModeImpl mActionMode;
    public ActionBarContainer mContainerView;
    public boolean mContentAnimations;
    public final View mContentView;
    public Context mContext;
    public ActionBarContextView mContextView;
    public int mCurWindowVisibility;
    public ViewPropertyAnimatorCompatSet mCurrentShowAnim;
    public ToolbarWidgetWrapper mDecorToolbar;
    public ActionModeImpl mDeferredDestroyActionMode;
    public KeyPair mDeferredModeDestroyCallback;
    public boolean mDisplayHomeAsUpSet;
    public boolean mHiddenBySystem;
    public final AnonymousClass1 mHideListener;
    public boolean mHideOnContentScroll;
    public boolean mLastMenuVisibility;
    public final ArrayList mMenuVisibilityListeners;
    public boolean mNowShowing;
    public ActionBarOverlayLayout mOverlayLayout;
    public boolean mShowHideAnimationEnabled;
    public final AnonymousClass1 mShowListener;
    public boolean mShowingForMode;
    public Context mThemedContext;
    public final Fragment.AnonymousClass7 mUpdateListener;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.appcompat.app.WindowDecorActionBar$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 extends BundleKt {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ WindowDecorActionBar this$0;

        public /* synthetic */ AnonymousClass1(WindowDecorActionBar windowDecorActionBar, int i) {
            this.$r8$classId = i;
            this.this$0 = windowDecorActionBar;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public final void onAnimationEnd() {
            View view;
            int i = this.$r8$classId;
            WindowDecorActionBar windowDecorActionBar = this.this$0;
            switch (i) {
                case 0:
                    if (windowDecorActionBar.mContentAnimations && (view = windowDecorActionBar.mContentView) != null) {
                        view.setTranslationY(0.0f);
                        windowDecorActionBar.mContainerView.setTranslationY(0.0f);
                    }
                    windowDecorActionBar.mContainerView.setVisibility(8);
                    ActionBarContainer actionBarContainer = windowDecorActionBar.mContainerView;
                    actionBarContainer.mIsTransitioning = false;
                    actionBarContainer.setDescendantFocusability(262144);
                    windowDecorActionBar.mCurrentShowAnim = null;
                    KeyPair keyPair = windowDecorActionBar.mDeferredModeDestroyCallback;
                    if (keyPair != null) {
                        keyPair.onDestroyActionMode(windowDecorActionBar.mDeferredDestroyActionMode);
                        windowDecorActionBar.mDeferredDestroyActionMode = null;
                        windowDecorActionBar.mDeferredModeDestroyCallback = null;
                    }
                    ActionBarOverlayLayout actionBarOverlayLayout = windowDecorActionBar.mOverlayLayout;
                    if (actionBarOverlayLayout != null) {
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        ViewCompat.Api20Impl.requestApplyInsets(actionBarOverlayLayout);
                        return;
                    }
                    return;
                default:
                    windowDecorActionBar.mCurrentShowAnim = null;
                    windowDecorActionBar.mContainerView.requestLayout();
                    return;
            }
        }
    }

    public WindowDecorActionBar(Activity activity, boolean z) {
        new ArrayList();
        this.mMenuVisibilityListeners = new ArrayList();
        this.mCurWindowVisibility = 0;
        this.mContentAnimations = true;
        this.mNowShowing = true;
        this.mHideListener = new AnonymousClass1(this, 0);
        this.mShowListener = new AnonymousClass1(this, 1);
        this.mUpdateListener = new Fragment.AnonymousClass7(2, this);
        View decorView = activity.getWindow().getDecorView();
        init(decorView);
        if (z) {
            return;
        }
        this.mContentView = decorView.findViewById(R.id.content);
    }

    public final void animateToMode(boolean z) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat;
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2;
        long j;
        if (z) {
            if (!this.mShowingForMode) {
                this.mShowingForMode = true;
                updateVisibility(false);
            }
        } else if (this.mShowingForMode) {
            this.mShowingForMode = false;
            updateVisibility(false);
        }
        ActionBarContainer actionBarContainer = this.mContainerView;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        if (ViewCompat.Api19Impl.isLaidOut(actionBarContainer)) {
            if (z) {
                ToolbarWidgetWrapper toolbarWidgetWrapper = this.mDecorToolbar;
                viewPropertyAnimatorCompat = ViewCompat.animate(toolbarWidgetWrapper.mToolbar);
                viewPropertyAnimatorCompat.alpha(0.0f);
                viewPropertyAnimatorCompat.setDuration(100L);
                viewPropertyAnimatorCompat.setListener(new ToolbarWidgetWrapper.AnonymousClass2(toolbarWidgetWrapper, 4));
                viewPropertyAnimatorCompat2 = this.mContextView.setupAnimatorToVisibility(0, 200L);
            } else {
                ToolbarWidgetWrapper toolbarWidgetWrapper2 = this.mDecorToolbar;
                ViewPropertyAnimatorCompat animate = ViewCompat.animate(toolbarWidgetWrapper2.mToolbar);
                animate.alpha(1.0f);
                animate.setDuration(200L);
                animate.setListener(new ToolbarWidgetWrapper.AnonymousClass2(toolbarWidgetWrapper2, 0));
                viewPropertyAnimatorCompat = this.mContextView.setupAnimatorToVisibility(8, 100L);
                viewPropertyAnimatorCompat2 = animate;
            }
            ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet = new ViewPropertyAnimatorCompatSet();
            ArrayList arrayList = viewPropertyAnimatorCompatSet.mAnimators;
            arrayList.add(viewPropertyAnimatorCompat);
            View view = (View) viewPropertyAnimatorCompat.mView.get();
            if (view != null) {
                j = view.animate().getDuration();
            } else {
                j = 0;
            }
            View view2 = (View) viewPropertyAnimatorCompat2.mView.get();
            if (view2 != null) {
                view2.animate().setStartDelay(j);
            }
            arrayList.add(viewPropertyAnimatorCompat2);
            viewPropertyAnimatorCompatSet.start();
            return;
        }
        if (z) {
            this.mDecorToolbar.mToolbar.setVisibility(4);
            this.mContextView.setVisibility(0);
        } else {
            this.mDecorToolbar.mToolbar.setVisibility(0);
            this.mContextView.setVisibility(8);
        }
    }

    public final Context getThemedContext() {
        if (this.mThemedContext == null) {
            TypedValue typedValue = new TypedValue();
            this.mContext.getTheme().resolveAttribute(com.portal.wg.lite.R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.mThemedContext = new ContextThemeWrapper(this.mContext, i);
            } else {
                this.mThemedContext = this.mContext;
            }
        }
        return this.mThemedContext;
    }

    public final void init(View view) {
        String str;
        boolean z;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.portal.wg.lite.R.id.decor_content_parent);
        this.mOverlayLayout = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.mActionBarVisibilityCallback = this;
            if (actionBarOverlayLayout.getWindowToken() != null) {
                actionBarOverlayLayout.mActionBarVisibilityCallback.mCurWindowVisibility = actionBarOverlayLayout.mWindowVisibility;
                int i = actionBarOverlayLayout.mLastSystemUiVisibility;
                if (i != 0) {
                    actionBarOverlayLayout.onWindowSystemUiVisibilityChanged(i);
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    ViewCompat.Api20Impl.requestApplyInsets(actionBarOverlayLayout);
                }
            }
        }
        View findViewById = view.findViewById(com.portal.wg.lite.R.id.action_bar);
        if (findViewById instanceof Toolbar) {
            this.mDecorToolbar = ((Toolbar) findViewById).getWrapper();
            this.mContextView = (ActionBarContextView) view.findViewById(com.portal.wg.lite.R.id.action_context_bar);
            ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.portal.wg.lite.R.id.action_bar_container);
            this.mContainerView = actionBarContainer;
            ToolbarWidgetWrapper toolbarWidgetWrapper = this.mDecorToolbar;
            if (toolbarWidgetWrapper != null && this.mContextView != null && actionBarContainer != null) {
                Context context = toolbarWidgetWrapper.mToolbar.getContext();
                this.mContext = context;
                if ((this.mDecorToolbar.mDisplayOpts & 4) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    this.mDisplayHomeAsUpSet = true;
                }
                int i2 = context.getApplicationInfo().targetSdkVersion;
                this.mDecorToolbar.getClass();
                setHasEmbeddedTabs(context.getResources().getBoolean(com.portal.wg.lite.R.bool.abc_action_bar_embed_tabs));
                TypedArray obtainStyledAttributes = this.mContext.obtainStyledAttributes(null, R$styleable.ActionBar, com.portal.wg.lite.R.attr.actionBarStyle, 0);
                if (obtainStyledAttributes.getBoolean(14, false)) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = this.mOverlayLayout;
                    if (actionBarOverlayLayout2.mOverlayMode) {
                        this.mHideOnContentScroll = true;
                        actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
                    } else {
                        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                    }
                }
                int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
                if (dimensionPixelSize != 0) {
                    ActionBarContainer actionBarContainer2 = this.mContainerView;
                    WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                    ViewCompat.Api21Impl.setElevation(actionBarContainer2, dimensionPixelSize);
                }
                obtainStyledAttributes.recycle();
                return;
            }
            throw new IllegalStateException("WindowDecorActionBar can only be used with a compatible window decor layout");
        }
        if (findViewById != null) {
            str = findViewById.getClass().getSimpleName();
        } else {
            str = "null";
        }
        throw new IllegalStateException("Can't make a decor toolbar out of ".concat(str));
    }

    public final void setDisplayHomeAsUpEnabled(boolean z) {
        int i;
        if (z) {
            i = 4;
        } else {
            i = 0;
        }
        ToolbarWidgetWrapper toolbarWidgetWrapper = this.mDecorToolbar;
        int i2 = toolbarWidgetWrapper.mDisplayOpts;
        this.mDisplayHomeAsUpSet = true;
        toolbarWidgetWrapper.setDisplayOptions((i & 4) | (i2 & (-5)));
    }

    public final void setHasEmbeddedTabs(boolean z) {
        if (!z) {
            this.mDecorToolbar.getClass();
            this.mContainerView.getClass();
        } else {
            this.mContainerView.getClass();
            this.mDecorToolbar.getClass();
        }
        this.mDecorToolbar.getClass();
        this.mDecorToolbar.mToolbar.requestLayout();
        this.mOverlayLayout.getClass();
    }

    public final void updateVisibility(boolean z) {
        boolean z2 = this.mHiddenBySystem;
        boolean z3 = this.mShowingForMode;
        SlashDrawable$$ExternalSyntheticLambda0 slashDrawable$$ExternalSyntheticLambda0 = null;
        Fragment.AnonymousClass7 anonymousClass7 = this.mUpdateListener;
        View view = this.mContentView;
        if (!z3 && z2) {
            if (this.mNowShowing) {
                this.mNowShowing = false;
                ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet = this.mCurrentShowAnim;
                if (viewPropertyAnimatorCompatSet != null) {
                    viewPropertyAnimatorCompatSet.cancel();
                }
                int i = this.mCurWindowVisibility;
                AnonymousClass1 anonymousClass1 = this.mHideListener;
                if (i == 0 && (this.mShowHideAnimationEnabled || z)) {
                    this.mContainerView.setAlpha(1.0f);
                    ActionBarContainer actionBarContainer = this.mContainerView;
                    actionBarContainer.mIsTransitioning = true;
                    actionBarContainer.setDescendantFocusability(393216);
                    ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet2 = new ViewPropertyAnimatorCompatSet();
                    float f = -this.mContainerView.getHeight();
                    if (z) {
                        this.mContainerView.getLocationInWindow(new int[]{0, 0});
                        f -= r12[1];
                    }
                    ViewPropertyAnimatorCompat animate = ViewCompat.animate(this.mContainerView);
                    animate.translationY(f);
                    View view2 = (View) animate.mView.get();
                    if (view2 != null) {
                        if (anonymousClass7 != null) {
                            slashDrawable$$ExternalSyntheticLambda0 = new SlashDrawable$$ExternalSyntheticLambda0(anonymousClass7, view2);
                        }
                        ViewPropertyAnimatorCompat.Api19Impl.setUpdateListener(view2.animate(), slashDrawable$$ExternalSyntheticLambda0);
                    }
                    boolean z4 = viewPropertyAnimatorCompatSet2.mIsStarted;
                    ArrayList arrayList = viewPropertyAnimatorCompatSet2.mAnimators;
                    if (!z4) {
                        arrayList.add(animate);
                    }
                    if (this.mContentAnimations && view != null) {
                        ViewPropertyAnimatorCompat animate2 = ViewCompat.animate(view);
                        animate2.translationY(f);
                        if (!viewPropertyAnimatorCompatSet2.mIsStarted) {
                            arrayList.add(animate2);
                        }
                    }
                    boolean z5 = viewPropertyAnimatorCompatSet2.mIsStarted;
                    if (!z5) {
                        viewPropertyAnimatorCompatSet2.mInterpolator = sHideInterpolator;
                    }
                    if (!z5) {
                        viewPropertyAnimatorCompatSet2.mDuration = 250L;
                    }
                    if (!z5) {
                        viewPropertyAnimatorCompatSet2.mListener = anonymousClass1;
                    }
                    this.mCurrentShowAnim = viewPropertyAnimatorCompatSet2;
                    viewPropertyAnimatorCompatSet2.start();
                    return;
                }
                anonymousClass1.onAnimationEnd();
                return;
            }
            return;
        }
        if (!this.mNowShowing) {
            this.mNowShowing = true;
            ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet3 = this.mCurrentShowAnim;
            if (viewPropertyAnimatorCompatSet3 != null) {
                viewPropertyAnimatorCompatSet3.cancel();
            }
            this.mContainerView.setVisibility(0);
            int i2 = this.mCurWindowVisibility;
            AnonymousClass1 anonymousClass12 = this.mShowListener;
            if (i2 == 0 && (this.mShowHideAnimationEnabled || z)) {
                this.mContainerView.setTranslationY(0.0f);
                float f2 = -this.mContainerView.getHeight();
                if (z) {
                    this.mContainerView.getLocationInWindow(new int[]{0, 0});
                    f2 -= r12[1];
                }
                this.mContainerView.setTranslationY(f2);
                ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet4 = new ViewPropertyAnimatorCompatSet();
                ViewPropertyAnimatorCompat animate3 = ViewCompat.animate(this.mContainerView);
                animate3.translationY(0.0f);
                View view3 = (View) animate3.mView.get();
                if (view3 != null) {
                    if (anonymousClass7 != null) {
                        slashDrawable$$ExternalSyntheticLambda0 = new SlashDrawable$$ExternalSyntheticLambda0(anonymousClass7, view3);
                    }
                    ViewPropertyAnimatorCompat.Api19Impl.setUpdateListener(view3.animate(), slashDrawable$$ExternalSyntheticLambda0);
                }
                boolean z6 = viewPropertyAnimatorCompatSet4.mIsStarted;
                ArrayList arrayList2 = viewPropertyAnimatorCompatSet4.mAnimators;
                if (!z6) {
                    arrayList2.add(animate3);
                }
                if (this.mContentAnimations && view != null) {
                    view.setTranslationY(f2);
                    ViewPropertyAnimatorCompat animate4 = ViewCompat.animate(view);
                    animate4.translationY(0.0f);
                    if (!viewPropertyAnimatorCompatSet4.mIsStarted) {
                        arrayList2.add(animate4);
                    }
                }
                boolean z7 = viewPropertyAnimatorCompatSet4.mIsStarted;
                if (!z7) {
                    viewPropertyAnimatorCompatSet4.mInterpolator = sShowInterpolator;
                }
                if (!z7) {
                    viewPropertyAnimatorCompatSet4.mDuration = 250L;
                }
                if (!z7) {
                    viewPropertyAnimatorCompatSet4.mListener = anonymousClass12;
                }
                this.mCurrentShowAnim = viewPropertyAnimatorCompatSet4;
                viewPropertyAnimatorCompatSet4.start();
            } else {
                this.mContainerView.setAlpha(1.0f);
                this.mContainerView.setTranslationY(0.0f);
                if (this.mContentAnimations && view != null) {
                    view.setTranslationY(0.0f);
                }
                anonymousClass12.onAnimationEnd();
            }
            ActionBarOverlayLayout actionBarOverlayLayout = this.mOverlayLayout;
            if (actionBarOverlayLayout != null) {
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                ViewCompat.Api20Impl.requestApplyInsets(actionBarOverlayLayout);
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class ActionModeImpl extends ActionMode implements MenuBuilder.Callback {
        public final Context mActionModeContext;
        public KeyPair mCallback;
        public WeakReference mCustomView;
        public final MenuBuilder mMenu;

        public ActionModeImpl(Context context, KeyPair keyPair) {
            this.mActionModeContext = context;
            this.mCallback = keyPair;
            MenuBuilder menuBuilder = new MenuBuilder(context);
            menuBuilder.mDefaultShowAsAction = 1;
            this.mMenu = menuBuilder;
            menuBuilder.mCallback = this;
        }

        @Override // androidx.appcompat.view.ActionMode
        public final void finish() {
            WindowDecorActionBar windowDecorActionBar = WindowDecorActionBar.this;
            if (windowDecorActionBar.mActionMode != this) {
                return;
            }
            if (windowDecorActionBar.mHiddenBySystem) {
                windowDecorActionBar.mDeferredDestroyActionMode = this;
                windowDecorActionBar.mDeferredModeDestroyCallback = this.mCallback;
            } else {
                this.mCallback.onDestroyActionMode(this);
            }
            this.mCallback = null;
            windowDecorActionBar.animateToMode(false);
            ActionBarContextView actionBarContextView = windowDecorActionBar.mContextView;
            if (actionBarContextView.mClose == null) {
                actionBarContextView.killMode();
            }
            windowDecorActionBar.mOverlayLayout.setHideOnContentScrollEnabled(windowDecorActionBar.mHideOnContentScroll);
            windowDecorActionBar.mActionMode = null;
        }

        @Override // androidx.appcompat.view.ActionMode
        public final View getCustomView() {
            WeakReference weakReference = this.mCustomView;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.ActionMode
        public final MenuBuilder getMenu() {
            return this.mMenu;
        }

        @Override // androidx.appcompat.view.ActionMode
        public final MenuInflater getMenuInflater() {
            return new SupportMenuInflater(this.mActionModeContext);
        }

        @Override // androidx.appcompat.view.ActionMode
        public final CharSequence getSubtitle() {
            return WindowDecorActionBar.this.mContextView.mSubtitle;
        }

        @Override // androidx.appcompat.view.ActionMode
        public final CharSequence getTitle() {
            return WindowDecorActionBar.this.mContextView.mTitle;
        }

        @Override // androidx.appcompat.view.ActionMode
        public final void invalidate() {
            if (WindowDecorActionBar.this.mActionMode != this) {
                return;
            }
            MenuBuilder menuBuilder = this.mMenu;
            menuBuilder.stopDispatchingItemsChanged();
            try {
                this.mCallback.onPrepareActionMode(this, menuBuilder);
            } finally {
                menuBuilder.startDispatchingItemsChanged();
            }
        }

        @Override // androidx.appcompat.view.ActionMode
        public final boolean isTitleOptional() {
            return WindowDecorActionBar.this.mContextView.mTitleOptional;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public final boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
            KeyPair keyPair = this.mCallback;
            if (keyPair != null) {
                return ((ActionMode.Callback) keyPair.privateKey).onActionItemClicked(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public final void onMenuModeChange(MenuBuilder menuBuilder) {
            if (this.mCallback != null) {
                invalidate();
                ActionMenuPresenter actionMenuPresenter = WindowDecorActionBar.this.mContextView.mActionMenuPresenter;
                if (actionMenuPresenter != null) {
                    actionMenuPresenter.showOverflowMenu();
                }
            }
        }

        @Override // androidx.appcompat.view.ActionMode
        public final void setCustomView(View view) {
            WindowDecorActionBar.this.mContextView.setCustomView(view);
            this.mCustomView = new WeakReference(view);
        }

        @Override // androidx.appcompat.view.ActionMode
        public final void setSubtitle(CharSequence charSequence) {
            ActionBarContextView actionBarContextView = WindowDecorActionBar.this.mContextView;
            actionBarContextView.mSubtitle = charSequence;
            actionBarContextView.initTitle();
        }

        @Override // androidx.appcompat.view.ActionMode
        public final void setTitle(CharSequence charSequence) {
            ActionBarContextView actionBarContextView = WindowDecorActionBar.this.mContextView;
            actionBarContextView.mTitle = charSequence;
            actionBarContextView.initTitle();
            ViewCompat.setAccessibilityPaneTitle(actionBarContextView, charSequence);
        }

        @Override // androidx.appcompat.view.ActionMode
        public final void setTitleOptionalHint(boolean z) {
            this.mTitleOptionalHint = z;
            ActionBarContextView actionBarContextView = WindowDecorActionBar.this.mContextView;
            if (z != actionBarContextView.mTitleOptional) {
                actionBarContextView.requestLayout();
            }
            actionBarContextView.mTitleOptional = z;
        }

        @Override // androidx.appcompat.view.ActionMode
        public final void setSubtitle(int i) {
            setSubtitle(WindowDecorActionBar.this.mContext.getResources().getString(i));
        }

        @Override // androidx.appcompat.view.ActionMode
        public final void setTitle(int i) {
            setTitle(WindowDecorActionBar.this.mContext.getResources().getString(i));
        }
    }

    public WindowDecorActionBar(Dialog dialog) {
        new ArrayList();
        this.mMenuVisibilityListeners = new ArrayList();
        this.mCurWindowVisibility = 0;
        this.mContentAnimations = true;
        this.mNowShowing = true;
        this.mHideListener = new AnonymousClass1(this, 0);
        this.mShowListener = new AnonymousClass1(this, 1);
        this.mUpdateListener = new Fragment.AnonymousClass7(2, this);
        init(dialog.getWindow().getDecorView());
    }
}
