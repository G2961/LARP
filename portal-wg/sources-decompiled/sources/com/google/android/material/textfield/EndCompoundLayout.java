package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.os.BundleKt;
import androidx.core.view.MarginLayoutParamsCompat$Api17Impl;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityManagerCompat$Api19Impl;
import androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener;
import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentStateManager;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.TextWatcherAdapter;
import com.google.android.material.internal.ViewUtils;
import com.portal.wg.lite.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class EndCompoundLayout extends LinearLayout {
    public final AccessibilityManager accessibilityManager;
    public EditText editText;
    public final AnonymousClass1 editTextWatcher;
    public final LinkedHashSet endIconChangedListeners;
    public final EndIconDelegates endIconDelegates;
    public final FrameLayout endIconFrame;
    public final int endIconMinSize;
    public int endIconMode;
    public final ColorStateList endIconTintList;
    public final PorterDuff.Mode endIconTintMode;
    public final CheckableImageButton endIconView;
    public final ColorStateList errorIconTintList;
    public final PorterDuff.Mode errorIconTintMode;
    public final CheckableImageButton errorIconView;
    public boolean hintExpanded;
    public CharSequence suffixText;
    public final AppCompatTextView suffixTextView;
    public final TextInputLayout textInputLayout;
    public AccessibilityManagerCompat$TouchExplorationStateChangeListener touchExplorationStateChangeListener;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.google.android.material.textfield.EndCompoundLayout$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 {
        public AnonymousClass2() {
        }

        public final void onEditTextAttached(TextInputLayout textInputLayout) {
            EndCompoundLayout endCompoundLayout = EndCompoundLayout.this;
            AnonymousClass1 anonymousClass1 = endCompoundLayout.editTextWatcher;
            EditText editText = endCompoundLayout.editText;
            if (editText == textInputLayout.editText) {
                return;
            }
            if (editText != null) {
                editText.removeTextChangedListener(anonymousClass1);
                if (endCompoundLayout.editText.getOnFocusChangeListener() == endCompoundLayout.getEndIconDelegate().getOnEditTextFocusChangeListener()) {
                    endCompoundLayout.editText.setOnFocusChangeListener(null);
                }
            }
            EditText editText2 = textInputLayout.editText;
            endCompoundLayout.editText = editText2;
            if (editText2 != null) {
                editText2.addTextChangedListener(anonymousClass1);
            }
            endCompoundLayout.getEndIconDelegate().onEditTextAttached(endCompoundLayout.editText);
            endCompoundLayout.setOnFocusChangeListenersIfNeeded(endCompoundLayout.getEndIconDelegate());
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class EndIconDelegates {
        public final int customEndIconDrawableId;
        public final SparseArray delegates = new SparseArray();
        public final EndCompoundLayout endLayout;
        public final int passwordIconDrawableId;

        public EndIconDelegates(EndCompoundLayout endCompoundLayout, MenuHostHelper menuHostHelper) {
            this.endLayout = endCompoundLayout;
            TypedArray typedArray = (TypedArray) menuHostHelper.mMenuProviders;
            this.customEndIconDrawableId = typedArray.getResourceId(28, 0);
            this.passwordIconDrawableId = typedArray.getResourceId(52, 0);
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.android.material.textfield.EndCompoundLayout$1] */
    public EndCompoundLayout(TextInputLayout textInputLayout, MenuHostHelper menuHostHelper) {
        super(textInputLayout.getContext());
        CharSequence text;
        this.endIconMode = 0;
        this.endIconChangedListeners = new LinkedHashSet();
        this.editTextWatcher = new TextWatcherAdapter() { // from class: com.google.android.material.textfield.EndCompoundLayout.1
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                EndCompoundLayout.this.getEndIconDelegate().afterEditTextChanged();
            }

            @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                EndCompoundLayout.this.getEndIconDelegate().beforeEditTextChanged();
            }
        };
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        this.accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.textInputLayout = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.endIconFrame = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater from = LayoutInflater.from(getContext());
        CheckableImageButton createIconView = createIconView(R.id.text_input_error_icon, from, this);
        this.errorIconView = createIconView;
        CheckableImageButton createIconView2 = createIconView(R.id.text_input_end_icon, from, frameLayout);
        this.endIconView = createIconView2;
        this.endIconDelegates = new EndIconDelegates(this, menuHostHelper);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
        this.suffixTextView = appCompatTextView;
        TypedArray typedArray = (TypedArray) menuHostHelper.mMenuProviders;
        if (typedArray.hasValue(38)) {
            this.errorIconTintList = FragmentKt.getColorStateList(getContext(), menuHostHelper, 38);
        }
        if (typedArray.hasValue(39)) {
            this.errorIconTintMode = ViewUtils.parseTintMode(typedArray.getInt(39, -1), null);
        }
        if (typedArray.hasValue(37)) {
            createIconView.setImageDrawable(menuHostHelper.getDrawable(37));
            updateErrorIconVisibility();
            FragmentKt.applyIconTint(textInputLayout, createIconView, this.errorIconTintList, this.errorIconTintMode);
        }
        createIconView.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        ViewCompat.Api16Impl.setImportantForAccessibility(createIconView, 2);
        createIconView.setClickable(false);
        createIconView.pressable = false;
        createIconView.setFocusable(false);
        if (!typedArray.hasValue(53)) {
            if (typedArray.hasValue(32)) {
                this.endIconTintList = FragmentKt.getColorStateList(getContext(), menuHostHelper, 32);
            }
            if (typedArray.hasValue(33)) {
                this.endIconTintMode = ViewUtils.parseTintMode(typedArray.getInt(33, -1), null);
            }
        }
        if (typedArray.hasValue(30)) {
            setEndIconMode(typedArray.getInt(30, 0));
            if (typedArray.hasValue(27) && createIconView2.getContentDescription() != (text = typedArray.getText(27))) {
                createIconView2.setContentDescription(text);
            }
            boolean z = typedArray.getBoolean(26, true);
            if (createIconView2.checkable != z) {
                createIconView2.checkable = z;
                createIconView2.sendAccessibilityEvent(0);
            }
        } else if (typedArray.hasValue(53)) {
            if (typedArray.hasValue(54)) {
                this.endIconTintList = FragmentKt.getColorStateList(getContext(), menuHostHelper, 54);
            }
            if (typedArray.hasValue(55)) {
                this.endIconTintMode = ViewUtils.parseTintMode(typedArray.getInt(55, -1), null);
            }
            setEndIconMode(typedArray.getBoolean(53, false) ? 1 : 0);
            CharSequence text2 = typedArray.getText(51);
            if (createIconView2.getContentDescription() != text2) {
                createIconView2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize >= 0) {
            if (dimensionPixelSize != this.endIconMinSize) {
                this.endIconMinSize = dimensionPixelSize;
                createIconView2.setMinimumWidth(dimensionPixelSize);
                createIconView2.setMinimumHeight(dimensionPixelSize);
                createIconView.setMinimumWidth(dimensionPixelSize);
                createIconView.setMinimumHeight(dimensionPixelSize);
            }
            if (typedArray.hasValue(31)) {
                ImageView.ScaleType convertScaleType = FragmentKt.convertScaleType(typedArray.getInt(31, -1));
                createIconView2.setScaleType(convertScaleType);
                createIconView.setScaleType(convertScaleType);
            }
            appCompatTextView.setVisibility(8);
            appCompatTextView.setId(R.id.textinput_suffix_text);
            appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
            ViewCompat.Api19Impl.setAccessibilityLiveRegion(appCompatTextView, 1);
            appCompatTextView.setTextAppearance(typedArray.getResourceId(72, 0));
            if (typedArray.hasValue(73)) {
                appCompatTextView.setTextColor(menuHostHelper.getColorStateList(73));
            }
            CharSequence text3 = typedArray.getText(71);
            this.suffixText = TextUtils.isEmpty(text3) ? null : text3;
            appCompatTextView.setText(text3);
            updateSuffixTextVisibility();
            frameLayout.addView(createIconView2);
            addView(appCompatTextView);
            addView(frameLayout);
            addView(createIconView);
            textInputLayout.editTextAttachedListeners.add(anonymousClass2);
            if (textInputLayout.editText != null) {
                anonymousClass2.onEditTextAttached(textInputLayout);
            }
            addOnAttachStateChangeListener(new FragmentStateManager.AnonymousClass1(3, this));
            return;
        }
        throw new IllegalArgumentException("endIconSize cannot be less than 0");
    }

    public final CheckableImageButton createIconView(int i, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i);
        if (FragmentKt.isFontScaleAtLeast1_3(getContext())) {
            MarginLayoutParamsCompat$Api17Impl.setMarginStart((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    public final EndIconDelegate getEndIconDelegate() {
        EndIconDelegate noEndIconDelegate;
        int i = this.endIconMode;
        EndIconDelegates endIconDelegates = this.endIconDelegates;
        SparseArray sparseArray = endIconDelegates.delegates;
        EndIconDelegate endIconDelegate = (EndIconDelegate) sparseArray.get(i);
        if (endIconDelegate == null) {
            EndCompoundLayout endCompoundLayout = endIconDelegates.endLayout;
            if (i != -1) {
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                noEndIconDelegate = new DropdownMenuEndIconDelegate(endCompoundLayout);
                            } else {
                                throw new IllegalArgumentException(Fragment$$ExternalSyntheticOutline0.m("Invalid end icon mode: ", i));
                            }
                        } else {
                            noEndIconDelegate = new ClearTextEndIconDelegate(endCompoundLayout);
                        }
                    } else {
                        noEndIconDelegate = new PasswordToggleEndIconDelegate(endCompoundLayout, endIconDelegates.passwordIconDrawableId);
                    }
                } else {
                    noEndIconDelegate = new NoEndIconDelegate(endCompoundLayout, 0);
                }
            } else {
                noEndIconDelegate = new NoEndIconDelegate(endCompoundLayout, 1);
            }
            sparseArray.append(i, noEndIconDelegate);
            return noEndIconDelegate;
        }
        return endIconDelegate;
    }

    public final int getSuffixTextEndOffset() {
        int marginStart;
        if (!isEndIconVisible() && !isErrorIconVisible()) {
            marginStart = 0;
        } else {
            CheckableImageButton checkableImageButton = this.endIconView;
            marginStart = MarginLayoutParamsCompat$Api17Impl.getMarginStart((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()) + checkableImageButton.getMeasuredWidth();
        }
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        return ViewCompat.Api17Impl.getPaddingEnd(this.suffixTextView) + ViewCompat.Api17Impl.getPaddingEnd(this) + marginStart;
    }

    public final boolean isEndIconVisible() {
        if (this.endIconFrame.getVisibility() == 0 && this.endIconView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final boolean isErrorIconVisible() {
        if (this.errorIconView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void refreshIconState(boolean z) {
        boolean z2;
        boolean isActivated;
        boolean z3;
        EndIconDelegate endIconDelegate = getEndIconDelegate();
        boolean isIconCheckable = endIconDelegate.isIconCheckable();
        boolean z4 = true;
        CheckableImageButton checkableImageButton = this.endIconView;
        if (isIconCheckable && (z3 = checkableImageButton.checked) != endIconDelegate.isIconChecked()) {
            checkableImageButton.setChecked(!z3);
            z2 = true;
        } else {
            z2 = false;
        }
        if ((endIconDelegate instanceof DropdownMenuEndIconDelegate) && (isActivated = checkableImageButton.isActivated()) != ((DropdownMenuEndIconDelegate) endIconDelegate).editTextHasFocus) {
            checkableImageButton.setActivated(!isActivated);
        } else {
            z4 = z2;
        }
        if (!z && !z4) {
            return;
        }
        FragmentKt.refreshIconDrawableState(this.textInputLayout, checkableImageButton, this.endIconTintList);
    }

    public final void setEndIconMode(int i) {
        boolean z;
        Drawable drawable;
        if (this.endIconMode == i) {
            return;
        }
        EndIconDelegate endIconDelegate = getEndIconDelegate();
        AccessibilityManagerCompat$TouchExplorationStateChangeListener accessibilityManagerCompat$TouchExplorationStateChangeListener = this.touchExplorationStateChangeListener;
        AccessibilityManager accessibilityManager = this.accessibilityManager;
        if (accessibilityManagerCompat$TouchExplorationStateChangeListener != null && accessibilityManager != null) {
            AccessibilityManagerCompat$Api19Impl.removeTouchExplorationStateChangeListenerWrapper(accessibilityManager, accessibilityManagerCompat$TouchExplorationStateChangeListener);
        }
        CharSequence charSequence = null;
        this.touchExplorationStateChangeListener = null;
        endIconDelegate.tearDown();
        this.endIconMode = i;
        Iterator it = this.endIconChangedListeners.iterator();
        if (!it.hasNext()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            setEndIconVisible(z);
            EndIconDelegate endIconDelegate2 = getEndIconDelegate();
            int i2 = this.endIconDelegates.customEndIconDrawableId;
            if (i2 == 0) {
                i2 = endIconDelegate2.getIconDrawableResId();
            }
            if (i2 != 0) {
                drawable = BundleKt.getDrawable(getContext(), i2);
            } else {
                drawable = null;
            }
            CheckableImageButton checkableImageButton = this.endIconView;
            checkableImageButton.setImageDrawable(drawable);
            PorterDuff.Mode mode = this.endIconTintMode;
            ColorStateList colorStateList = this.endIconTintList;
            TextInputLayout textInputLayout = this.textInputLayout;
            if (drawable != null) {
                FragmentKt.applyIconTint(textInputLayout, checkableImageButton, colorStateList, mode);
                FragmentKt.refreshIconDrawableState(textInputLayout, checkableImageButton, colorStateList);
            }
            int iconContentDescriptionResId = endIconDelegate2.getIconContentDescriptionResId();
            if (iconContentDescriptionResId != 0) {
                charSequence = getResources().getText(iconContentDescriptionResId);
            }
            if (checkableImageButton.getContentDescription() != charSequence) {
                checkableImageButton.setContentDescription(charSequence);
            }
            boolean isIconCheckable = endIconDelegate2.isIconCheckable();
            if (checkableImageButton.checkable != isIconCheckable) {
                checkableImageButton.checkable = isIconCheckable;
                checkableImageButton.sendAccessibilityEvent(0);
            }
            if (endIconDelegate2.isBoxBackgroundModeSupported(textInputLayout.boxBackgroundMode)) {
                endIconDelegate2.setUp();
                AccessibilityManagerCompat$TouchExplorationStateChangeListener touchExplorationStateChangeListener = endIconDelegate2.getTouchExplorationStateChangeListener();
                this.touchExplorationStateChangeListener = touchExplorationStateChangeListener;
                if (touchExplorationStateChangeListener != null && accessibilityManager != null) {
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    if (ViewCompat.Api19Impl.isAttachedToWindow(this)) {
                        AccessibilityManagerCompat$Api19Impl.addTouchExplorationStateChangeListenerWrapper(accessibilityManager, this.touchExplorationStateChangeListener);
                    }
                }
                checkableImageButton.setOnClickListener(endIconDelegate2.getOnIconClickListener());
                FragmentKt.setIconClickable(checkableImageButton);
                EditText editText = this.editText;
                if (editText != null) {
                    endIconDelegate2.onEditTextAttached(editText);
                    setOnFocusChangeListenersIfNeeded(endIconDelegate2);
                }
                FragmentKt.applyIconTint(textInputLayout, checkableImageButton, colorStateList, mode);
                refreshIconState(true);
                return;
            }
            throw new IllegalStateException("The current box background mode " + textInputLayout.boxBackgroundMode + " is not supported by the end icon mode " + i);
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    public final void setEndIconVisible(boolean z) {
        int i;
        if (isEndIconVisible() != z) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            this.endIconView.setVisibility(i);
            updateEndLayoutVisibility();
            updateSuffixTextViewPadding();
            this.textInputLayout.updateDummyDrawables();
        }
    }

    public final void setOnFocusChangeListenersIfNeeded(EndIconDelegate endIconDelegate) {
        if (this.editText != null) {
            if (endIconDelegate.getOnEditTextFocusChangeListener() != null) {
                this.editText.setOnFocusChangeListener(endIconDelegate.getOnEditTextFocusChangeListener());
            }
            if (endIconDelegate.getOnIconViewFocusChangeListener() != null) {
                this.endIconView.setOnFocusChangeListener(endIconDelegate.getOnIconViewFocusChangeListener());
            }
        }
    }

    public final void updateEndLayoutVisibility() {
        int i;
        boolean z;
        int i2 = 8;
        if (this.endIconView.getVisibility() == 0 && !isErrorIconVisible()) {
            i = 0;
        } else {
            i = 8;
        }
        this.endIconFrame.setVisibility(i);
        if (this.suffixText != null && !this.hintExpanded) {
            z = false;
        } else {
            z = 8;
        }
        if (isEndIconVisible() || isErrorIconVisible() || !z) {
            i2 = 0;
        }
        setVisibility(i2);
    }

    public final void updateErrorIconVisibility() {
        int i;
        CheckableImageButton checkableImageButton = this.errorIconView;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.textInputLayout;
        if (drawable != null && textInputLayout.indicatorViewController.errorEnabled && textInputLayout.shouldShowError()) {
            i = 0;
        } else {
            i = 8;
        }
        checkableImageButton.setVisibility(i);
        updateEndLayoutVisibility();
        updateSuffixTextViewPadding();
        if (this.endIconMode != 0) {
            return;
        }
        textInputLayout.updateDummyDrawables();
    }

    public final void updateSuffixTextViewPadding() {
        int i;
        TextInputLayout textInputLayout = this.textInputLayout;
        if (textInputLayout.editText == null) {
            return;
        }
        if (!isEndIconVisible() && !isErrorIconVisible()) {
            EditText editText = textInputLayout.editText;
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            i = ViewCompat.Api17Impl.getPaddingEnd(editText);
        } else {
            i = 0;
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.editText.getPaddingTop();
        int paddingBottom = textInputLayout.editText.getPaddingBottom();
        WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
        ViewCompat.Api17Impl.setPaddingRelative(this.suffixTextView, dimensionPixelSize, paddingTop, i, paddingBottom);
    }

    public final void updateSuffixTextVisibility() {
        int i;
        AppCompatTextView appCompatTextView = this.suffixTextView;
        int visibility = appCompatTextView.getVisibility();
        boolean z = false;
        if (this.suffixText != null && !this.hintExpanded) {
            i = 0;
        } else {
            i = 8;
        }
        if (visibility != i) {
            EndIconDelegate endIconDelegate = getEndIconDelegate();
            if (i == 0) {
                z = true;
            }
            endIconDelegate.onSuffixVisibilityChanged(z);
        }
        updateEndLayoutVisibility();
        appCompatTextView.setVisibility(i);
        this.textInputLayout.updateDummyDrawables();
    }
}
