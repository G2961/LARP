package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.DrawableUtils;
import androidx.appcompat.widget.SearchView;
import androidx.collection.internal.Lock;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.drawable.DrawableCompat$Api21Impl;
import androidx.core.text.BidiFormatter;
import androidx.core.text.TextDirectionHeuristicsCompat;
import androidx.core.text.TextUtilsCompat;
import androidx.core.view.MarginLayoutParamsCompat$Api17Impl;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat$Api17Impl;
import androidx.customview.view.AbsSavedState;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.Fragment$$ExternalSyntheticLambda1;
import androidx.fragment.app.FragmentKt;
import androidx.lifecycle.LiveData$1;
import androidx.transition.Fade;
import androidx.transition.TransitionManager;
import com.google.android.material.R$styleable;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.CollapsingTextHelper;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.CancelableFontCallback;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.resources.TypefaceUtils;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.CutoutDrawable;
import com.google.android.material.textfield.EndCompoundLayout;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.google.zxing.client.android.BeepManager;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final int[][] EDIT_TEXT_BACKGROUND_RIPPLE_STATE = {new int[]{R.attr.state_pressed}, new int[0]};
    public ValueAnimator animator;
    public boolean areCornerRadiiRtl;
    public MaterialShapeDrawable boxBackground;
    public boolean boxBackgroundApplied;
    public int boxBackgroundColor;
    public final int boxBackgroundMode;
    public int boxCollapsedPaddingTopPx;
    public final int boxLabelCutoutPaddingPx;
    public int boxStrokeColor;
    public final int boxStrokeWidthDefaultPx;
    public final int boxStrokeWidthFocusedPx;
    public int boxStrokeWidthPx;
    public MaterialShapeDrawable boxUnderlineDefault;
    public MaterialShapeDrawable boxUnderlineFocused;
    public final CollapsingTextHelper collapsingTextHelper;
    public final boolean counterEnabled;
    public final int counterMaxLength;
    public final int counterOverflowTextAppearance;
    public final ColorStateList counterOverflowTextColor;
    public boolean counterOverflowed;
    public final int counterTextAppearance;
    public final ColorStateList counterTextColor;
    public final AppCompatTextView counterView;
    public final ColorStateList cursorColor;
    public final ColorStateList cursorErrorColor;
    public final int defaultFilledBackgroundColor;
    public ColorStateList defaultHintTextColor;
    public final int defaultStrokeColor;
    public final int disabledColor;
    public final int disabledFilledBackgroundColor;
    public EditText editText;
    public final LinkedHashSet editTextAttachedListeners;
    public ColorDrawable endDummyDrawable;
    public int endDummyDrawableWidth;
    public final EndCompoundLayout endLayout;
    public final boolean expandedHintEnabled;
    public StateListDrawable filledDropDownMenuBackground;
    public final int focusedFilledBackgroundColor;
    public final int focusedStrokeColor;
    public final ColorStateList focusedTextColor;
    public boolean globalLayoutListenerAdded;
    public CharSequence hint;
    public final boolean hintAnimationEnabled;
    public final boolean hintEnabled;
    public boolean hintExpanded;
    public final int hoveredFilledBackgroundColor;
    public final int hoveredStrokeColor;
    public boolean inDrawableStateChanged;
    public final IndicatorViewController indicatorViewController;
    public final FrameLayout inputFrame;
    public boolean isProvidingHint;
    public final TextInputLayout$$ExternalSyntheticLambda1 lengthCounter;
    public int maxEms;
    public int maxWidth;
    public int minEms;
    public int minWidth;
    public Drawable originalEditTextEndDrawable;
    public CharSequence originalHint;
    public MaterialShapeDrawable outlinedDropDownMenuBackground;
    public boolean placeholderEnabled;
    public final Fade placeholderFadeIn;
    public final Fade placeholderFadeOut;
    public final CharSequence placeholderText;
    public final int placeholderTextAppearance;
    public final ColorStateList placeholderTextColor;
    public AppCompatTextView placeholderTextView;
    public boolean restoringSavedState;
    public ShapeAppearanceModel shapeAppearanceModel;
    public ColorDrawable startDummyDrawable;
    public int startDummyDrawableWidth;
    public final StartCompoundLayout startLayout;
    public final ColorStateList strokeErrorColor;
    public final Rect tmpBoundsRect;
    public final Rect tmpRect;
    public final RectF tmpRectF;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR = new AbsSavedState.AnonymousClass2(10);
        public CharSequence error;
        public boolean isEndIconChecked;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.error = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.isEndIconChecked = parcel.readInt() == 1;
        }

        public final String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.error) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.error, parcel, i);
            parcel.writeInt(this.isEndIconChecked ? 1 : 0);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, com.google.android.material.textfield.TextInputLayout$$ExternalSyntheticLambda1] */
    public TextInputLayout(Context context, AttributeSet attributeSet) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, com.portal.wg.lite.R.attr.textInputStyle, com.portal.wg.lite.R.style.Widget_Design_TextInputLayout), attributeSet, com.portal.wg.lite.R.attr.textInputStyle);
        int i;
        Editable text;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        boolean z;
        Editable text2;
        ColorStateList colorStateList5;
        this.minEms = -1;
        this.maxEms = -1;
        this.minWidth = -1;
        this.maxWidth = -1;
        IndicatorViewController indicatorViewController = new IndicatorViewController(this);
        this.indicatorViewController = indicatorViewController;
        this.lengthCounter = new Object();
        this.tmpRect = new Rect();
        this.tmpBoundsRect = new Rect();
        this.tmpRectF = new RectF();
        this.editTextAttachedListeners = new LinkedHashSet();
        CollapsingTextHelper collapsingTextHelper = new CollapsingTextHelper(this);
        this.collapsingTextHelper = collapsingTextHelper;
        this.globalLayoutListenerAdded = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.inputFrame = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = AnimationUtils.LINEAR_INTERPOLATOR;
        collapsingTextHelper.textSizeInterpolator = linearInterpolator;
        collapsingTextHelper.recalculate(false);
        collapsingTextHelper.positionInterpolator = linearInterpolator;
        collapsingTextHelper.recalculate(false);
        if (collapsingTextHelper.collapsedTextGravity != 8388659) {
            collapsingTextHelper.collapsedTextGravity = 8388659;
            collapsingTextHelper.recalculate(false);
        }
        ViewUtils.checkCompatibleTheme(context2, attributeSet, com.portal.wg.lite.R.attr.textInputStyle, com.portal.wg.lite.R.style.Widget_Design_TextInputLayout);
        int[] iArr = R$styleable.TextInputLayout;
        ViewUtils.checkTextAppearance(context2, attributeSet, iArr, com.portal.wg.lite.R.attr.textInputStyle, com.portal.wg.lite.R.style.Widget_Design_TextInputLayout, 22, 20, 40, 45, 49);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.portal.wg.lite.R.attr.textInputStyle, com.portal.wg.lite.R.style.Widget_Design_TextInputLayout);
        MenuHostHelper menuHostHelper = new MenuHostHelper(context2, obtainStyledAttributes);
        StartCompoundLayout startCompoundLayout = new StartCompoundLayout(this, menuHostHelper);
        this.startLayout = startCompoundLayout;
        this.hintEnabled = obtainStyledAttributes.getBoolean(48, true);
        setHint(obtainStyledAttributes.getText(4));
        this.hintAnimationEnabled = obtainStyledAttributes.getBoolean(47, true);
        this.expandedHintEnabled = obtainStyledAttributes.getBoolean(42, true);
        if (obtainStyledAttributes.hasValue(6)) {
            int i2 = obtainStyledAttributes.getInt(6, -1);
            this.minEms = i2;
            EditText editText = this.editText;
            if (editText != null && i2 != -1) {
                editText.setMinEms(i2);
            }
        } else if (obtainStyledAttributes.hasValue(3)) {
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(3, -1);
            this.minWidth = dimensionPixelSize;
            EditText editText2 = this.editText;
            if (editText2 != null && dimensionPixelSize != -1) {
                editText2.setMinWidth(dimensionPixelSize);
            }
        }
        if (obtainStyledAttributes.hasValue(5)) {
            int i3 = obtainStyledAttributes.getInt(5, -1);
            this.maxEms = i3;
            EditText editText3 = this.editText;
            if (editText3 != null && i3 != -1) {
                editText3.setMaxEms(i3);
            }
        } else if (obtainStyledAttributes.hasValue(2)) {
            int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(2, -1);
            this.maxWidth = dimensionPixelSize2;
            EditText editText4 = this.editText;
            if (editText4 != null && dimensionPixelSize2 != -1) {
                editText4.setMaxWidth(dimensionPixelSize2);
            }
        }
        this.shapeAppearanceModel = ShapeAppearanceModel.builder(context2, attributeSet, com.portal.wg.lite.R.attr.textInputStyle, com.portal.wg.lite.R.style.Widget_Design_TextInputLayout).build();
        this.boxLabelCutoutPaddingPx = context2.getResources().getDimensionPixelOffset(com.portal.wg.lite.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.boxCollapsedPaddingTopPx = obtainStyledAttributes.getDimensionPixelOffset(9, 0);
        int dimensionPixelSize3 = obtainStyledAttributes.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(com.portal.wg.lite.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.boxStrokeWidthDefaultPx = dimensionPixelSize3;
        this.boxStrokeWidthFocusedPx = obtainStyledAttributes.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(com.portal.wg.lite.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.boxStrokeWidthPx = dimensionPixelSize3;
        float dimension = obtainStyledAttributes.getDimension(13, -1.0f);
        float dimension2 = obtainStyledAttributes.getDimension(12, -1.0f);
        float dimension3 = obtainStyledAttributes.getDimension(10, -1.0f);
        float dimension4 = obtainStyledAttributes.getDimension(11, -1.0f);
        ShapeAppearanceModel builder = this.shapeAppearanceModel.toBuilder();
        if (dimension >= 0.0f) {
            builder.topLeftCornerSize = new AbsoluteCornerSize(dimension);
        }
        if (dimension2 >= 0.0f) {
            builder.topRightCornerSize = new AbsoluteCornerSize(dimension2);
        }
        if (dimension3 >= 0.0f) {
            builder.bottomRightCornerSize = new AbsoluteCornerSize(dimension3);
        }
        if (dimension4 >= 0.0f) {
            builder.bottomLeftCornerSize = new AbsoluteCornerSize(dimension4);
        }
        this.shapeAppearanceModel = builder.build();
        ColorStateList colorStateList6 = FragmentKt.getColorStateList(context2, menuHostHelper, 7);
        if (colorStateList6 != null) {
            int defaultColor = colorStateList6.getDefaultColor();
            this.defaultFilledBackgroundColor = defaultColor;
            this.boxBackgroundColor = defaultColor;
            if (colorStateList6.isStateful()) {
                this.disabledFilledBackgroundColor = colorStateList6.getColorForState(new int[]{-16842910}, -1);
                this.focusedFilledBackgroundColor = colorStateList6.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.hoveredFilledBackgroundColor = colorStateList6.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.focusedFilledBackgroundColor = defaultColor;
                ColorStateList colorStateList7 = ContextCompat.getColorStateList(context2, com.portal.wg.lite.R.color.mtrl_filled_background_color);
                this.disabledFilledBackgroundColor = colorStateList7.getColorForState(new int[]{-16842910}, -1);
                this.hoveredFilledBackgroundColor = colorStateList7.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
            i = 0;
        } else {
            i = 0;
            this.boxBackgroundColor = 0;
            this.defaultFilledBackgroundColor = 0;
            this.disabledFilledBackgroundColor = 0;
            this.focusedFilledBackgroundColor = 0;
            this.hoveredFilledBackgroundColor = 0;
        }
        if (obtainStyledAttributes.hasValue(1)) {
            ColorStateList colorStateList8 = menuHostHelper.getColorStateList(1);
            this.focusedTextColor = colorStateList8;
            this.defaultHintTextColor = colorStateList8;
        }
        ColorStateList colorStateList9 = FragmentKt.getColorStateList(context2, menuHostHelper, 14);
        this.focusedStrokeColor = obtainStyledAttributes.getColor(14, i);
        this.defaultStrokeColor = ContextCompat.Api23Impl.getColor(context2, com.portal.wg.lite.R.color.mtrl_textinput_default_box_stroke_color);
        this.disabledColor = ContextCompat.Api23Impl.getColor(context2, com.portal.wg.lite.R.color.mtrl_textinput_disabled_color);
        this.hoveredStrokeColor = ContextCompat.Api23Impl.getColor(context2, com.portal.wg.lite.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateList9 != null) {
            if (colorStateList9.isStateful()) {
                this.defaultStrokeColor = colorStateList9.getDefaultColor();
                this.disabledColor = colorStateList9.getColorForState(new int[]{-16842910}, -1);
                this.hoveredStrokeColor = colorStateList9.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
                this.focusedStrokeColor = colorStateList9.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
            } else if (this.focusedStrokeColor != colorStateList9.getDefaultColor()) {
                this.focusedStrokeColor = colorStateList9.getDefaultColor();
            }
            updateTextInputBoxState();
        }
        if (obtainStyledAttributes.hasValue(15) && this.strokeErrorColor != (colorStateList5 = FragmentKt.getColorStateList(context2, menuHostHelper, 15))) {
            this.strokeErrorColor = colorStateList5;
            updateTextInputBoxState();
        }
        if (obtainStyledAttributes.getResourceId(49, -1) != -1) {
            int resourceId = obtainStyledAttributes.getResourceId(49, 0);
            TextInputLayout textInputLayout = collapsingTextHelper.view;
            TextAppearance textAppearance = new TextAppearance(textInputLayout.getContext(), resourceId);
            ColorStateList colorStateList10 = textAppearance.textColor;
            if (colorStateList10 != null) {
                collapsingTextHelper.collapsedTextColor = colorStateList10;
            }
            float f = textAppearance.textSize;
            if (f != 0.0f) {
                collapsingTextHelper.collapsedTextSize = f;
            }
            ColorStateList colorStateList11 = textAppearance.shadowColor;
            if (colorStateList11 != null) {
                collapsingTextHelper.collapsedShadowColor = colorStateList11;
            }
            collapsingTextHelper.collapsedShadowDx = textAppearance.shadowDx;
            collapsingTextHelper.collapsedShadowDy = textAppearance.shadowDy;
            collapsingTextHelper.collapsedShadowRadius = textAppearance.shadowRadius;
            collapsingTextHelper.collapsedLetterSpacing = textAppearance.letterSpacing;
            CancelableFontCallback cancelableFontCallback = collapsingTextHelper.collapsedFontCallback;
            if (cancelableFontCallback != null) {
                cancelableFontCallback.cancelled = true;
            }
            Fragment.AnonymousClass7 anonymousClass7 = new Fragment.AnonymousClass7(29, collapsingTextHelper);
            textAppearance.createFallbackFont();
            collapsingTextHelper.collapsedFontCallback = new CancelableFontCallback(anonymousClass7, textAppearance.font);
            textAppearance.getFontAsync(textInputLayout.getContext(), collapsingTextHelper.collapsedFontCallback);
            collapsingTextHelper.recalculate(false);
            this.focusedTextColor = collapsingTextHelper.collapsedTextColor;
            if (this.editText != null) {
                updateLabelState(false, false);
                updateInputLayoutMargins();
            }
        }
        this.cursorColor = menuHostHelper.getColorStateList(24);
        this.cursorErrorColor = menuHostHelper.getColorStateList(25);
        int resourceId2 = obtainStyledAttributes.getResourceId(40, 0);
        CharSequence text3 = obtainStyledAttributes.getText(35);
        int i4 = obtainStyledAttributes.getInt(34, 1);
        boolean z2 = obtainStyledAttributes.getBoolean(36, false);
        int resourceId3 = obtainStyledAttributes.getResourceId(45, 0);
        boolean z3 = obtainStyledAttributes.getBoolean(44, false);
        CharSequence text4 = obtainStyledAttributes.getText(43);
        int resourceId4 = obtainStyledAttributes.getResourceId(57, 0);
        CharSequence text5 = obtainStyledAttributes.getText(56);
        boolean z4 = obtainStyledAttributes.getBoolean(18, false);
        int i5 = obtainStyledAttributes.getInt(19, -1);
        if (this.counterMaxLength != i5) {
            if (i5 > 0) {
                this.counterMaxLength = i5;
            } else {
                this.counterMaxLength = -1;
            }
            if (this.counterEnabled && this.counterView != null) {
                EditText editText5 = this.editText;
                if (editText5 == null) {
                    text2 = null;
                } else {
                    text2 = editText5.getText();
                }
                updateCounter(text2);
            }
        }
        this.counterTextAppearance = obtainStyledAttributes.getResourceId(22, 0);
        this.counterOverflowTextAppearance = obtainStyledAttributes.getResourceId(20, 0);
        int i6 = obtainStyledAttributes.getInt(8, 0);
        if (i6 != this.boxBackgroundMode) {
            this.boxBackgroundMode = i6;
            if (this.editText != null) {
                onApplyBoxBackgroundMode();
            }
        }
        indicatorViewController.errorViewContentDescription = text3;
        AppCompatTextView appCompatTextView = indicatorViewController.errorView;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription(text3);
        }
        indicatorViewController.errorViewAccessibilityLiveRegion = i4;
        AppCompatTextView appCompatTextView2 = indicatorViewController.errorView;
        if (appCompatTextView2 != null) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            ViewCompat.Api19Impl.setAccessibilityLiveRegion(appCompatTextView2, i4);
        }
        indicatorViewController.helperTextTextAppearance = resourceId3;
        AppCompatTextView appCompatTextView3 = indicatorViewController.helperTextView;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setTextAppearance(resourceId3);
        }
        indicatorViewController.errorTextAppearance = resourceId2;
        AppCompatTextView appCompatTextView4 = indicatorViewController.errorView;
        if (appCompatTextView4 != null) {
            indicatorViewController.textInputView.setTextAppearanceCompatWithErrorFallback(appCompatTextView4, resourceId2);
        }
        if (this.placeholderTextView == null) {
            AppCompatTextView appCompatTextView5 = new AppCompatTextView(getContext(), null);
            this.placeholderTextView = appCompatTextView5;
            appCompatTextView5.setId(com.portal.wg.lite.R.id.textinput_placeholder);
            ViewCompat.Api16Impl.setImportantForAccessibility(this.placeholderTextView, 2);
            Fade createPlaceholderFadeTransition = createPlaceholderFadeTransition();
            this.placeholderFadeIn = createPlaceholderFadeTransition;
            createPlaceholderFadeTransition.mStartDelay = 67L;
            this.placeholderFadeOut = createPlaceholderFadeTransition();
            int i7 = this.placeholderTextAppearance;
            this.placeholderTextAppearance = i7;
            AppCompatTextView appCompatTextView6 = this.placeholderTextView;
            if (appCompatTextView6 != null) {
                appCompatTextView6.setTextAppearance(i7);
            }
        }
        if (TextUtils.isEmpty(text5)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.placeholderEnabled) {
                setPlaceholderTextEnabled(true);
            }
            this.placeholderText = text5;
        }
        EditText editText6 = this.editText;
        if (editText6 == null) {
            text = null;
        } else {
            text = editText6.getText();
        }
        updatePlaceholderText(text);
        this.placeholderTextAppearance = resourceId4;
        AppCompatTextView appCompatTextView7 = this.placeholderTextView;
        if (appCompatTextView7 != null) {
            appCompatTextView7.setTextAppearance(resourceId4);
        }
        if (obtainStyledAttributes.hasValue(41)) {
            ColorStateList colorStateList12 = menuHostHelper.getColorStateList(41);
            indicatorViewController.errorViewTextColor = colorStateList12;
            AppCompatTextView appCompatTextView8 = indicatorViewController.errorView;
            if (appCompatTextView8 != null && colorStateList12 != null) {
                appCompatTextView8.setTextColor(colorStateList12);
            }
        }
        if (obtainStyledAttributes.hasValue(46)) {
            ColorStateList colorStateList13 = menuHostHelper.getColorStateList(46);
            indicatorViewController.helperTextViewTextColor = colorStateList13;
            AppCompatTextView appCompatTextView9 = indicatorViewController.helperTextView;
            if (appCompatTextView9 != null && colorStateList13 != null) {
                appCompatTextView9.setTextColor(colorStateList13);
            }
        }
        if (obtainStyledAttributes.hasValue(50) && this.focusedTextColor != (colorStateList4 = menuHostHelper.getColorStateList(50))) {
            if (this.defaultHintTextColor == null && collapsingTextHelper.collapsedTextColor != colorStateList4) {
                collapsingTextHelper.collapsedTextColor = colorStateList4;
                z = false;
                collapsingTextHelper.recalculate(false);
            } else {
                z = false;
            }
            this.focusedTextColor = colorStateList4;
            if (this.editText != null) {
                updateLabelState(z, z);
            }
        }
        if (obtainStyledAttributes.hasValue(23) && this.counterTextColor != (colorStateList3 = menuHostHelper.getColorStateList(23))) {
            this.counterTextColor = colorStateList3;
            updateCounterTextAppearanceAndColor();
        }
        if (obtainStyledAttributes.hasValue(21) && this.counterOverflowTextColor != (colorStateList2 = menuHostHelper.getColorStateList(21))) {
            this.counterOverflowTextColor = colorStateList2;
            updateCounterTextAppearanceAndColor();
        }
        if (obtainStyledAttributes.hasValue(58) && this.placeholderTextColor != (colorStateList = menuHostHelper.getColorStateList(58))) {
            this.placeholderTextColor = colorStateList;
            AppCompatTextView appCompatTextView10 = this.placeholderTextView;
            if (appCompatTextView10 != null && colorStateList != null) {
                appCompatTextView10.setTextColor(colorStateList);
            }
        }
        EndCompoundLayout endCompoundLayout = new EndCompoundLayout(this, menuHostHelper);
        this.endLayout = endCompoundLayout;
        boolean z5 = obtainStyledAttributes.getBoolean(0, true);
        menuHostHelper.recycle();
        ViewCompat.Api16Impl.setImportantForAccessibility(this, 2);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26 && i8 >= 26) {
            ViewCompat.Api26Impl.setImportantForAutofill(this, 1);
        }
        frameLayout.addView(startCompoundLayout);
        frameLayout.addView(endCompoundLayout);
        addView(frameLayout);
        setEnabled(z5);
        setHelperTextEnabled(z3);
        setErrorEnabled(z2);
        if (this.counterEnabled != z4) {
            if (z4) {
                AppCompatTextView appCompatTextView11 = new AppCompatTextView(getContext(), null);
                this.counterView = appCompatTextView11;
                appCompatTextView11.setId(com.portal.wg.lite.R.id.textinput_counter);
                this.counterView.setMaxLines(1);
                indicatorViewController.addIndicator(this.counterView, 2);
                MarginLayoutParamsCompat$Api17Impl.setMarginStart((ViewGroup.MarginLayoutParams) this.counterView.getLayoutParams(), getResources().getDimensionPixelOffset(com.portal.wg.lite.R.dimen.mtrl_textinput_counter_margin_start));
                updateCounterTextAppearanceAndColor();
                if (this.counterView != null) {
                    EditText editText7 = this.editText;
                    updateCounter(editText7 != null ? editText7.getText() : null);
                }
            } else {
                indicatorViewController.removeIndicator(this.counterView, 2);
                this.counterView = null;
            }
            this.counterEnabled = z4;
        }
        if (TextUtils.isEmpty(text4)) {
            if (indicatorViewController.helperTextEnabled) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!indicatorViewController.helperTextEnabled) {
            setHelperTextEnabled(true);
        }
        indicatorViewController.cancelCaptionAnimator();
        indicatorViewController.helperText = text4;
        indicatorViewController.helperTextView.setText(text4);
        int i9 = indicatorViewController.captionDisplayed;
        if (i9 != 2) {
            indicatorViewController.captionToShow = 2;
        }
        indicatorViewController.updateCaptionViewsVisibility(i9, indicatorViewController.captionToShow, indicatorViewController.shouldAnimateCaptionView(indicatorViewController.helperTextView, text4));
    }

    public static void recursiveSetEnabled(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                recursiveSetEnabled((ViewGroup) childAt, z);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        boolean z;
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
            FrameLayout frameLayout = this.inputFrame;
            frameLayout.addView(view, layoutParams2);
            frameLayout.setLayoutParams(layoutParams);
            updateInputLayoutMargins();
            EditText editText = (EditText) view;
            if (this.editText == null) {
                EndCompoundLayout endCompoundLayout = this.endLayout;
                if (endCompoundLayout.endIconMode != 3 && !(editText instanceof TextInputEditText)) {
                    Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
                }
                this.editText = editText;
                int i2 = this.minEms;
                if (i2 != -1) {
                    this.minEms = i2;
                    if (i2 != -1) {
                        editText.setMinEms(i2);
                    }
                } else {
                    int i3 = this.minWidth;
                    this.minWidth = i3;
                    if (i3 != -1) {
                        editText.setMinWidth(i3);
                    }
                }
                int i4 = this.maxEms;
                if (i4 != -1) {
                    this.maxEms = i4;
                    EditText editText2 = this.editText;
                    if (editText2 != null && i4 != -1) {
                        editText2.setMaxEms(i4);
                    }
                } else {
                    int i5 = this.maxWidth;
                    this.maxWidth = i5;
                    EditText editText3 = this.editText;
                    if (editText3 != null && i5 != -1) {
                        editText3.setMaxWidth(i5);
                    }
                }
                this.boxBackgroundApplied = false;
                onApplyBoxBackgroundMode();
                MaterialCalendar.AnonymousClass6 anonymousClass6 = new MaterialCalendar.AnonymousClass6(this);
                EditText editText4 = this.editText;
                if (editText4 != null) {
                    ViewCompat.setAccessibilityDelegate(editText4, anonymousClass6);
                }
                Typeface typeface = this.editText.getTypeface();
                CollapsingTextHelper collapsingTextHelper = this.collapsingTextHelper;
                boolean collapsedTypefaceInternal = collapsingTextHelper.setCollapsedTypefaceInternal(typeface);
                if (collapsingTextHelper.expandedTypefaceDefault != typeface) {
                    collapsingTextHelper.expandedTypefaceDefault = typeface;
                    Typeface maybeCopyWithFontWeightAdjustment = TypefaceUtils.maybeCopyWithFontWeightAdjustment(collapsingTextHelper.view.getContext().getResources().getConfiguration(), typeface);
                    collapsingTextHelper.expandedTypefaceBold = maybeCopyWithFontWeightAdjustment;
                    if (maybeCopyWithFontWeightAdjustment == null) {
                        maybeCopyWithFontWeightAdjustment = collapsingTextHelper.expandedTypefaceDefault;
                    }
                    collapsingTextHelper.expandedTypeface = maybeCopyWithFontWeightAdjustment;
                    z = true;
                } else {
                    z = false;
                }
                if (collapsedTypefaceInternal || z) {
                    collapsingTextHelper.recalculate(false);
                }
                float textSize = this.editText.getTextSize();
                if (collapsingTextHelper.expandedTextSize != textSize) {
                    collapsingTextHelper.expandedTextSize = textSize;
                    collapsingTextHelper.recalculate(false);
                }
                int i6 = Build.VERSION.SDK_INT;
                float letterSpacing = this.editText.getLetterSpacing();
                if (collapsingTextHelper.expandedLetterSpacing != letterSpacing) {
                    collapsingTextHelper.expandedLetterSpacing = letterSpacing;
                    collapsingTextHelper.recalculate(false);
                }
                int gravity = this.editText.getGravity();
                int i7 = (gravity & (-113)) | 48;
                if (collapsingTextHelper.collapsedTextGravity != i7) {
                    collapsingTextHelper.collapsedTextGravity = i7;
                    collapsingTextHelper.recalculate(false);
                }
                if (collapsingTextHelper.expandedTextGravity != gravity) {
                    collapsingTextHelper.expandedTextGravity = gravity;
                    collapsingTextHelper.recalculate(false);
                }
                this.editText.addTextChangedListener(new SearchView.AnonymousClass10(2, this));
                if (this.defaultHintTextColor == null) {
                    this.defaultHintTextColor = this.editText.getHintTextColors();
                }
                if (this.hintEnabled) {
                    if (TextUtils.isEmpty(this.hint)) {
                        CharSequence hint = this.editText.getHint();
                        this.originalHint = hint;
                        setHint(hint);
                        this.editText.setHint((CharSequence) null);
                    }
                    this.isProvidingHint = true;
                }
                if (i6 >= 29) {
                    updateCursorColor();
                }
                if (this.counterView != null) {
                    updateCounter(this.editText.getText());
                }
                updateEditTextBackground();
                this.indicatorViewController.adjustIndicatorPadding();
                this.startLayout.bringToFront();
                endCompoundLayout.bringToFront();
                Iterator it = this.editTextAttachedListeners.iterator();
                while (it.hasNext()) {
                    ((EndCompoundLayout.AnonymousClass2) it.next()).onEditTextAttached(this);
                }
                endCompoundLayout.updateSuffixTextViewPadding();
                if (!isEnabled()) {
                    editText.setEnabled(false);
                }
                updateLabelState(false, true);
                return;
            }
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        super.addView(view, i, layoutParams);
    }

    public final void animateToExpansionFraction(float f) {
        CollapsingTextHelper collapsingTextHelper = this.collapsingTextHelper;
        if (collapsingTextHelper.expandedFraction == f) {
            return;
        }
        if (this.animator == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.animator = valueAnimator;
            valueAnimator.setInterpolator(FragmentKt.resolveThemeInterpolator(getContext(), com.portal.wg.lite.R.attr.motionEasingEmphasizedInterpolator, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
            this.animator.setDuration(FragmentKt.resolveThemeDuration(getContext(), com.portal.wg.lite.R.attr.motionDurationMedium4, 167));
            this.animator.addUpdateListener(new TabLayout.AnonymousClass1(3, this));
        }
        this.animator.setFloatValues(collapsingTextHelper.expandedFraction, f);
        this.animator.start();
    }

    public final void applyBoxAttributes() {
        ColorStateList valueOf;
        int i;
        int i2;
        MaterialShapeDrawable materialShapeDrawable = this.boxBackground;
        if (materialShapeDrawable == null) {
            return;
        }
        ShapeAppearanceModel shapeAppearanceModel = materialShapeDrawable.drawableState.shapeAppearanceModel;
        ShapeAppearanceModel shapeAppearanceModel2 = this.shapeAppearanceModel;
        if (shapeAppearanceModel != shapeAppearanceModel2) {
            materialShapeDrawable.setShapeAppearanceModel(shapeAppearanceModel2);
        }
        if (this.boxBackgroundMode == 2 && (i = this.boxStrokeWidthPx) > -1 && (i2 = this.boxStrokeColor) != 0) {
            MaterialShapeDrawable materialShapeDrawable2 = this.boxBackground;
            materialShapeDrawable2.drawableState.strokeWidth = i;
            materialShapeDrawable2.invalidateSelf();
            ColorStateList valueOf2 = ColorStateList.valueOf(i2);
            MaterialShapeDrawable.MaterialShapeDrawableState materialShapeDrawableState = materialShapeDrawable2.drawableState;
            if (materialShapeDrawableState.strokeColor != valueOf2) {
                materialShapeDrawableState.strokeColor = valueOf2;
                materialShapeDrawable2.onStateChange(materialShapeDrawable2.getState());
            }
        }
        int i3 = this.boxBackgroundColor;
        if (this.boxBackgroundMode == 1) {
            i3 = ColorUtils.compositeColors(this.boxBackgroundColor, FragmentKt.getColor(getContext(), com.portal.wg.lite.R.attr.colorSurface, 0));
        }
        this.boxBackgroundColor = i3;
        this.boxBackground.setFillColor(ColorStateList.valueOf(i3));
        MaterialShapeDrawable materialShapeDrawable3 = this.boxUnderlineDefault;
        if (materialShapeDrawable3 != null && this.boxUnderlineFocused != null) {
            if (this.boxStrokeWidthPx > -1 && this.boxStrokeColor != 0) {
                if (this.editText.isFocused()) {
                    valueOf = ColorStateList.valueOf(this.defaultStrokeColor);
                } else {
                    valueOf = ColorStateList.valueOf(this.boxStrokeColor);
                }
                materialShapeDrawable3.setFillColor(valueOf);
                this.boxUnderlineFocused.setFillColor(ColorStateList.valueOf(this.boxStrokeColor));
            }
            invalidate();
        }
        updateEditTextBoxBackgroundIfNeeded();
    }

    public final int calculateLabelMarginTop() {
        float collapsedTextHeight;
        if (!this.hintEnabled) {
            return 0;
        }
        CollapsingTextHelper collapsingTextHelper = this.collapsingTextHelper;
        int i = this.boxBackgroundMode;
        if (i != 0) {
            if (i != 2) {
                return 0;
            }
            collapsedTextHeight = collapsingTextHelper.getCollapsedTextHeight() / 2.0f;
        } else {
            collapsedTextHeight = collapsingTextHelper.getCollapsedTextHeight();
        }
        return (int) collapsedTextHeight;
    }

    public final Fade createPlaceholderFadeTransition() {
        Fade fade = new Fade();
        fade.mDuration = FragmentKt.resolveThemeDuration(getContext(), com.portal.wg.lite.R.attr.motionDurationShort2, 87);
        fade.mInterpolator = FragmentKt.resolveThemeInterpolator(getContext(), com.portal.wg.lite.R.attr.motionEasingLinearInterpolator, AnimationUtils.LINEAR_INTERPOLATOR);
        return fade;
    }

    public final boolean cutoutEnabled() {
        if (this.hintEnabled && !TextUtils.isEmpty(this.hint) && (this.boxBackground instanceof CutoutDrawable)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        CharSequence charSequence;
        EditText editText = this.editText;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.originalHint != null) {
            boolean z = this.isProvidingHint;
            this.isProvidingHint = false;
            CharSequence hint = editText.getHint();
            this.editText.setHint(this.originalHint);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.editText.setHint(hint);
                this.isProvidingHint = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        FrameLayout frameLayout = this.inputFrame;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i2 = 0; i2 < frameLayout.getChildCount(); i2++) {
            View childAt = frameLayout.getChildAt(i2);
            ViewStructure newChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(newChild, i);
            if (childAt == this.editText) {
                if (this.hintEnabled) {
                    charSequence = this.hint;
                } else {
                    charSequence = null;
                }
                newChild.setHint(charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.restoringSavedState = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.restoringSavedState = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        MaterialShapeDrawable materialShapeDrawable;
        Canvas canvas2 = canvas;
        super.draw(canvas);
        boolean z = this.hintEnabled;
        CollapsingTextHelper collapsingTextHelper = this.collapsingTextHelper;
        if (z) {
            TextPaint textPaint = collapsingTextHelper.textPaint;
            RectF rectF = collapsingTextHelper.currentBounds;
            int save = canvas2.save();
            if (collapsingTextHelper.textToDraw != null && rectF.width() > 0.0f && rectF.height() > 0.0f) {
                textPaint.setTextSize(collapsingTextHelper.currentTextSize);
                float f = collapsingTextHelper.currentDrawX;
                float f2 = collapsingTextHelper.currentDrawY;
                float f3 = collapsingTextHelper.scale;
                if (f3 != 1.0f) {
                    canvas2.scale(f3, f3, f, f2);
                }
                if (collapsingTextHelper.maxLines > 1 && !collapsingTextHelper.isRtl) {
                    float lineStart = collapsingTextHelper.currentDrawX - collapsingTextHelper.textLayout.getLineStart(0);
                    int alpha = textPaint.getAlpha();
                    canvas2.translate(lineStart, f2);
                    float f4 = alpha;
                    textPaint.setAlpha((int) (collapsingTextHelper.expandedTextBlend * f4));
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 31) {
                        float f5 = collapsingTextHelper.currentShadowRadius;
                        float f6 = collapsingTextHelper.currentShadowDx;
                        float f7 = collapsingTextHelper.currentShadowDy;
                        int i2 = collapsingTextHelper.currentShadowColor;
                        textPaint.setShadowLayer(f5, f6, f7, ColorUtils.setAlphaComponent(i2, (textPaint.getAlpha() * Color.alpha(i2)) / 255));
                    }
                    collapsingTextHelper.textLayout.draw(canvas2);
                    textPaint.setAlpha((int) (collapsingTextHelper.collapsedTextBlend * f4));
                    if (i >= 31) {
                        float f8 = collapsingTextHelper.currentShadowRadius;
                        float f9 = collapsingTextHelper.currentShadowDx;
                        float f10 = collapsingTextHelper.currentShadowDy;
                        int i3 = collapsingTextHelper.currentShadowColor;
                        textPaint.setShadowLayer(f8, f9, f10, ColorUtils.setAlphaComponent(i3, (Color.alpha(i3) * textPaint.getAlpha()) / 255));
                    }
                    int lineBaseline = collapsingTextHelper.textLayout.getLineBaseline(0);
                    CharSequence charSequence = collapsingTextHelper.textToDrawCollapsed;
                    float f11 = lineBaseline;
                    canvas2.drawText(charSequence, 0, charSequence.length(), 0.0f, f11, textPaint);
                    if (i >= 31) {
                        textPaint.setShadowLayer(collapsingTextHelper.currentShadowRadius, collapsingTextHelper.currentShadowDx, collapsingTextHelper.currentShadowDy, collapsingTextHelper.currentShadowColor);
                    }
                    String trim = collapsingTextHelper.textToDrawCollapsed.toString().trim();
                    if (trim.endsWith("…")) {
                        trim = trim.substring(0, trim.length() - 1);
                    }
                    String str = trim;
                    textPaint.setAlpha(alpha);
                    canvas2 = canvas;
                    canvas2.drawText(str, 0, Math.min(collapsingTextHelper.textLayout.getLineEnd(0), str.length()), 0.0f, f11, (Paint) textPaint);
                } else {
                    canvas2.translate(f, f2);
                    collapsingTextHelper.textLayout.draw(canvas2);
                }
                canvas2.restoreToCount(save);
            }
        }
        if (this.boxUnderlineFocused != null && (materialShapeDrawable = this.boxUnderlineDefault) != null) {
            materialShapeDrawable.draw(canvas2);
            if (this.editText.isFocused()) {
                Rect bounds = this.boxUnderlineFocused.getBounds();
                Rect bounds2 = this.boxUnderlineDefault.getBounds();
                float f12 = collapsingTextHelper.expandedFraction;
                int centerX = bounds2.centerX();
                bounds.left = AnimationUtils.lerp(centerX, bounds2.left, f12);
                bounds.right = AnimationUtils.lerp(centerX, bounds2.right, f12);
                this.boxUnderlineFocused.draw(canvas2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void drawableStateChanged() {
        boolean z;
        ColorStateList colorStateList;
        if (this.inDrawableStateChanged) {
            return;
        }
        boolean z2 = true;
        this.inDrawableStateChanged = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        CollapsingTextHelper collapsingTextHelper = this.collapsingTextHelper;
        if (collapsingTextHelper != null) {
            collapsingTextHelper.state = drawableState;
            ColorStateList colorStateList2 = collapsingTextHelper.collapsedTextColor;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = collapsingTextHelper.expandedTextColor) != null && colorStateList.isStateful())) {
                collapsingTextHelper.recalculate(false);
                z = true;
                if (this.editText != null) {
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    if (!ViewCompat.Api19Impl.isLaidOut(this) || !isEnabled()) {
                        z2 = false;
                    }
                    updateLabelState(z2, false);
                }
                updateEditTextBackground();
                updateTextInputBoxState();
                if (z) {
                    invalidate();
                }
                this.inDrawableStateChanged = false;
            }
        }
        z = false;
        if (this.editText != null) {
        }
        updateEditTextBackground();
        updateTextInputBoxState();
        if (z) {
        }
        this.inDrawableStateChanged = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final int getBaseline() {
        EditText editText = this.editText;
        if (editText != null) {
            return calculateLabelMarginTop() + getPaddingTop() + editText.getBaseline();
        }
        return super.getBaseline();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, com.google.android.material.shape.ShapeAppearanceModel] */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.fragment.app.FragmentKt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [androidx.fragment.app.FragmentKt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.fragment.app.FragmentKt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [androidx.fragment.app.FragmentKt, java.lang.Object] */
    public final MaterialShapeDrawable getDropDownMaterialShapeDrawable(boolean z) {
        float f;
        float dimensionPixelOffset;
        ColorStateList colorStateList;
        int i;
        float dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.portal.wg.lite.R.dimen.mtrl_shape_corner_size_small_component);
        if (z) {
            f = dimensionPixelOffset2;
        } else {
            f = 0.0f;
        }
        EditText editText = this.editText;
        if (editText instanceof MaterialAutoCompleteTextView) {
            dimensionPixelOffset = ((MaterialAutoCompleteTextView) editText).popupElevation;
        } else {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(com.portal.wg.lite.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        }
        int dimensionPixelOffset3 = getResources().getDimensionPixelOffset(com.portal.wg.lite.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        ?? obj = new Object();
        ?? obj2 = new Object();
        ?? obj3 = new Object();
        ?? obj4 = new Object();
        int i2 = 1;
        Lock lock = new Lock(i2);
        Lock lock2 = new Lock(i2);
        Lock lock3 = new Lock(i2);
        Lock lock4 = new Lock(i2);
        AbsoluteCornerSize absoluteCornerSize = new AbsoluteCornerSize(f);
        AbsoluteCornerSize absoluteCornerSize2 = new AbsoluteCornerSize(f);
        AbsoluteCornerSize absoluteCornerSize3 = new AbsoluteCornerSize(dimensionPixelOffset2);
        AbsoluteCornerSize absoluteCornerSize4 = new AbsoluteCornerSize(dimensionPixelOffset2);
        ?? obj5 = new Object();
        obj5.topLeftCorner = obj;
        obj5.topRightCorner = obj2;
        obj5.bottomRightCorner = obj3;
        obj5.bottomLeftCorner = obj4;
        obj5.topLeftCornerSize = absoluteCornerSize;
        obj5.topRightCornerSize = absoluteCornerSize2;
        obj5.bottomRightCornerSize = absoluteCornerSize4;
        obj5.bottomLeftCornerSize = absoluteCornerSize3;
        obj5.topEdge = lock;
        obj5.rightEdge = lock2;
        obj5.bottomEdge = lock3;
        obj5.leftEdge = lock4;
        EditText editText2 = this.editText;
        if (editText2 instanceof MaterialAutoCompleteTextView) {
            colorStateList = ((MaterialAutoCompleteTextView) editText2).dropDownBackgroundTint;
        } else {
            colorStateList = null;
        }
        Context context = getContext();
        if (colorStateList == null) {
            Paint paint = MaterialShapeDrawable.clearPaint;
            TypedValue resolveTypedValueOrThrow = FragmentKt.resolveTypedValueOrThrow(context, com.portal.wg.lite.R.attr.colorSurface, "MaterialShapeDrawable");
            int i3 = resolveTypedValueOrThrow.resourceId;
            if (i3 != 0) {
                i = ContextCompat.Api23Impl.getColor(context, i3);
            } else {
                i = resolveTypedValueOrThrow.data;
            }
            colorStateList = ColorStateList.valueOf(i);
        }
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        materialShapeDrawable.initializeElevationOverlay(context);
        materialShapeDrawable.setFillColor(colorStateList);
        materialShapeDrawable.setElevation(dimensionPixelOffset);
        materialShapeDrawable.setShapeAppearanceModel(obj5);
        MaterialShapeDrawable.MaterialShapeDrawableState materialShapeDrawableState = materialShapeDrawable.drawableState;
        if (materialShapeDrawableState.padding == null) {
            materialShapeDrawableState.padding = new Rect();
        }
        materialShapeDrawable.drawableState.padding.set(0, dimensionPixelOffset3, 0, dimensionPixelOffset3);
        materialShapeDrawable.invalidateSelf();
        return materialShapeDrawable;
    }

    public final int getLabelLeftBoundAlignedWithPrefixAndSuffix(int i, boolean z) {
        int compoundPaddingLeft;
        if (!z) {
            StartCompoundLayout startCompoundLayout = this.startLayout;
            if (startCompoundLayout.prefixText != null) {
                compoundPaddingLeft = startCompoundLayout.getPrefixTextStartOffset();
                return compoundPaddingLeft + i;
            }
        }
        if (z) {
            EndCompoundLayout endCompoundLayout = this.endLayout;
            if (endCompoundLayout.suffixText != null) {
                compoundPaddingLeft = endCompoundLayout.getSuffixTextEndOffset();
                return compoundPaddingLeft + i;
            }
        }
        compoundPaddingLeft = this.editText.getCompoundPaddingLeft();
        return compoundPaddingLeft + i;
    }

    public final int getLabelRightBoundAlignedWithPrefixAndSuffix(int i, boolean z) {
        int compoundPaddingRight;
        if (!z) {
            EndCompoundLayout endCompoundLayout = this.endLayout;
            if (endCompoundLayout.suffixText != null) {
                compoundPaddingRight = endCompoundLayout.getSuffixTextEndOffset();
                return i - compoundPaddingRight;
            }
        }
        if (z) {
            StartCompoundLayout startCompoundLayout = this.startLayout;
            if (startCompoundLayout.prefixText != null) {
                compoundPaddingRight = startCompoundLayout.getPrefixTextStartOffset();
                return i - compoundPaddingRight;
            }
        }
        compoundPaddingRight = this.editText.getCompoundPaddingRight();
        return i - compoundPaddingRight;
    }

    /* JADX WARN: Type inference failed for: r5v30, types: [com.google.android.material.textfield.CutoutDrawable, com.google.android.material.shape.MaterialShapeDrawable] */
    public final void onApplyBoxBackgroundMode() {
        int i = this.boxBackgroundMode;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    if (this.hintEnabled && !(this.boxBackground instanceof CutoutDrawable)) {
                        ShapeAppearanceModel shapeAppearanceModel = this.shapeAppearanceModel;
                        int i2 = CutoutDrawable.$r8$clinit;
                        if (shapeAppearanceModel == null) {
                            shapeAppearanceModel = new ShapeAppearanceModel(0);
                        }
                        CutoutDrawable.CutoutDrawableState cutoutDrawableState = new CutoutDrawable.CutoutDrawableState(shapeAppearanceModel, new RectF());
                        ?? materialShapeDrawable = new MaterialShapeDrawable(cutoutDrawableState);
                        materialShapeDrawable.drawableState = cutoutDrawableState;
                        this.boxBackground = materialShapeDrawable;
                    } else {
                        this.boxBackground = new MaterialShapeDrawable(this.shapeAppearanceModel);
                    }
                    this.boxUnderlineDefault = null;
                    this.boxUnderlineFocused = null;
                } else {
                    throw new IllegalArgumentException(i + " is illegal; only @BoxBackgroundMode constants are supported.");
                }
            } else {
                this.boxBackground = new MaterialShapeDrawable(this.shapeAppearanceModel);
                this.boxUnderlineDefault = new MaterialShapeDrawable();
                this.boxUnderlineFocused = new MaterialShapeDrawable();
            }
        } else {
            this.boxBackground = null;
            this.boxUnderlineDefault = null;
            this.boxUnderlineFocused = null;
        }
        updateEditTextBoxBackgroundIfNeeded();
        updateTextInputBoxState();
        if (i == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.boxCollapsedPaddingTopPx = getResources().getDimensionPixelSize(com.portal.wg.lite.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (FragmentKt.isFontScaleAtLeast1_3(getContext())) {
                this.boxCollapsedPaddingTopPx = getResources().getDimensionPixelSize(com.portal.wg.lite.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.editText != null && i == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.editText;
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                ViewCompat.Api17Impl.setPaddingRelative(editText, ViewCompat.Api17Impl.getPaddingStart(editText), getResources().getDimensionPixelSize(com.portal.wg.lite.R.dimen.material_filled_edittext_font_2_0_padding_top), ViewCompat.Api17Impl.getPaddingEnd(this.editText), getResources().getDimensionPixelSize(com.portal.wg.lite.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (FragmentKt.isFontScaleAtLeast1_3(getContext())) {
                EditText editText2 = this.editText;
                WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                ViewCompat.Api17Impl.setPaddingRelative(editText2, ViewCompat.Api17Impl.getPaddingStart(editText2), getResources().getDimensionPixelSize(com.portal.wg.lite.R.dimen.material_filled_edittext_font_1_3_padding_top), ViewCompat.Api17Impl.getPaddingEnd(this.editText), getResources().getDimensionPixelSize(com.portal.wg.lite.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (i != 0) {
            updateInputLayoutMargins();
        }
        EditText editText3 = this.editText;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                if (i == 2) {
                    if (this.outlinedDropDownMenuBackground == null) {
                        this.outlinedDropDownMenuBackground = getDropDownMaterialShapeDrawable(true);
                    }
                    autoCompleteTextView.setDropDownBackgroundDrawable(this.outlinedDropDownMenuBackground);
                } else if (i == 1) {
                    if (this.filledDropDownMenuBackground == null) {
                        StateListDrawable stateListDrawable = new StateListDrawable();
                        this.filledDropDownMenuBackground = stateListDrawable;
                        int[] iArr = {R.attr.state_above_anchor};
                        if (this.outlinedDropDownMenuBackground == null) {
                            this.outlinedDropDownMenuBackground = getDropDownMaterialShapeDrawable(true);
                        }
                        stateListDrawable.addState(iArr, this.outlinedDropDownMenuBackground);
                        this.filledDropDownMenuBackground.addState(new int[0], getDropDownMaterialShapeDrawable(false));
                    }
                    autoCompleteTextView.setDropDownBackgroundDrawable(this.filledDropDownMenuBackground);
                }
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.collapsingTextHelper.maybeUpdateFontWeightAdjustment(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int max;
        EndCompoundLayout endCompoundLayout = this.endLayout;
        endCompoundLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z = false;
        this.globalLayoutListenerAdded = false;
        if (this.editText != null && this.editText.getMeasuredHeight() < (max = Math.max(endCompoundLayout.getMeasuredHeight(), this.startLayout.getMeasuredHeight()))) {
            this.editText.setMinimumHeight(max);
            z = true;
        }
        boolean updateDummyDrawables = updateDummyDrawables();
        if (!z && !updateDummyDrawables) {
            return;
        }
        this.editText.post(new Fragment$$ExternalSyntheticLambda1(13, this));
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int compoundPaddingTop;
        int compoundPaddingBottom;
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.editText;
        if (editText != null) {
            ThreadLocal threadLocal = DescendantOffsetUtils.matrix;
            int width = editText.getWidth();
            int height = editText.getHeight();
            Rect rect = this.tmpRect;
            rect.set(0, 0, width, height);
            ThreadLocal threadLocal2 = DescendantOffsetUtils.matrix;
            Matrix matrix = (Matrix) threadLocal2.get();
            if (matrix == null) {
                matrix = new Matrix();
                threadLocal2.set(matrix);
            } else {
                matrix.reset();
            }
            DescendantOffsetUtils.offsetDescendantMatrix(this, editText, matrix);
            ThreadLocal threadLocal3 = DescendantOffsetUtils.rectF;
            RectF rectF = (RectF) threadLocal3.get();
            if (rectF == null) {
                rectF = new RectF();
                threadLocal3.set(rectF);
            }
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
            MaterialShapeDrawable materialShapeDrawable = this.boxUnderlineDefault;
            if (materialShapeDrawable != null) {
                int i5 = rect.bottom;
                materialShapeDrawable.setBounds(rect.left, i5 - this.boxStrokeWidthDefaultPx, rect.right, i5);
            }
            MaterialShapeDrawable materialShapeDrawable2 = this.boxUnderlineFocused;
            if (materialShapeDrawable2 != null) {
                int i6 = rect.bottom;
                materialShapeDrawable2.setBounds(rect.left, i6 - this.boxStrokeWidthFocusedPx, rect.right, i6);
            }
            if (this.hintEnabled) {
                float textSize = this.editText.getTextSize();
                CollapsingTextHelper collapsingTextHelper = this.collapsingTextHelper;
                if (collapsingTextHelper.expandedTextSize != textSize) {
                    collapsingTextHelper.expandedTextSize = textSize;
                    collapsingTextHelper.recalculate(false);
                }
                int gravity = this.editText.getGravity();
                int i7 = (gravity & (-113)) | 48;
                if (collapsingTextHelper.collapsedTextGravity != i7) {
                    collapsingTextHelper.collapsedTextGravity = i7;
                    collapsingTextHelper.recalculate(false);
                }
                if (collapsingTextHelper.expandedTextGravity != gravity) {
                    collapsingTextHelper.expandedTextGravity = gravity;
                    collapsingTextHelper.recalculate(false);
                }
                if (this.editText != null) {
                    boolean isLayoutRtl = ViewUtils.isLayoutRtl(this);
                    int i8 = rect.bottom;
                    Rect rect2 = this.tmpBoundsRect;
                    rect2.bottom = i8;
                    int i9 = this.boxBackgroundMode;
                    if (i9 != 1) {
                        if (i9 != 2) {
                            rect2.left = getLabelLeftBoundAlignedWithPrefixAndSuffix(rect.left, isLayoutRtl);
                            rect2.top = getPaddingTop();
                            rect2.right = getLabelRightBoundAlignedWithPrefixAndSuffix(rect.right, isLayoutRtl);
                        } else {
                            rect2.left = this.editText.getPaddingLeft() + rect.left;
                            rect2.top = rect.top - calculateLabelMarginTop();
                            rect2.right = rect.right - this.editText.getPaddingRight();
                        }
                    } else {
                        rect2.left = getLabelLeftBoundAlignedWithPrefixAndSuffix(rect.left, isLayoutRtl);
                        rect2.top = rect.top + this.boxCollapsedPaddingTopPx;
                        rect2.right = getLabelRightBoundAlignedWithPrefixAndSuffix(rect.right, isLayoutRtl);
                    }
                    int i10 = rect2.left;
                    int i11 = rect2.top;
                    int i12 = rect2.right;
                    int i13 = rect2.bottom;
                    Rect rect3 = collapsingTextHelper.collapsedBounds;
                    if (rect3.left != i10 || rect3.top != i11 || rect3.right != i12 || rect3.bottom != i13) {
                        rect3.set(i10, i11, i12, i13);
                        collapsingTextHelper.boundsChanged = true;
                    }
                    if (this.editText != null) {
                        TextPaint textPaint = collapsingTextHelper.tmpPaint;
                        textPaint.setTextSize(collapsingTextHelper.expandedTextSize);
                        textPaint.setTypeface(collapsingTextHelper.expandedTypeface);
                        textPaint.setLetterSpacing(collapsingTextHelper.expandedLetterSpacing);
                        float f = -textPaint.ascent();
                        rect2.left = this.editText.getCompoundPaddingLeft() + rect.left;
                        if (i9 == 1 && this.editText.getMinLines() <= 1) {
                            compoundPaddingTop = (int) (rect.centerY() - (f / 2.0f));
                        } else {
                            compoundPaddingTop = rect.top + this.editText.getCompoundPaddingTop();
                        }
                        rect2.top = compoundPaddingTop;
                        rect2.right = rect.right - this.editText.getCompoundPaddingRight();
                        if (i9 == 1 && this.editText.getMinLines() <= 1) {
                            compoundPaddingBottom = (int) (rect2.top + f);
                        } else {
                            compoundPaddingBottom = rect.bottom - this.editText.getCompoundPaddingBottom();
                        }
                        rect2.bottom = compoundPaddingBottom;
                        int i14 = rect2.left;
                        int i15 = rect2.top;
                        int i16 = rect2.right;
                        Rect rect4 = collapsingTextHelper.expandedBounds;
                        if (rect4.left != i14 || rect4.top != i15 || rect4.right != i16 || rect4.bottom != compoundPaddingBottom) {
                            rect4.set(i14, i15, i16, compoundPaddingBottom);
                            collapsingTextHelper.boundsChanged = true;
                        }
                        collapsingTextHelper.recalculate(false);
                        if (cutoutEnabled() && !this.hintExpanded) {
                            openCutout();
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException();
                }
                throw new IllegalStateException();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        EditText editText;
        super.onMeasure(i, i2);
        boolean z = this.globalLayoutListenerAdded;
        EndCompoundLayout endCompoundLayout = this.endLayout;
        if (!z) {
            endCompoundLayout.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.globalLayoutListenerAdded = true;
        }
        if (this.placeholderTextView != null && (editText = this.editText) != null) {
            this.placeholderTextView.setGravity(editText.getGravity());
            this.placeholderTextView.setPadding(this.editText.getCompoundPaddingLeft(), this.editText.getCompoundPaddingTop(), this.editText.getCompoundPaddingRight(), this.editText.getCompoundPaddingBottom());
        }
        endCompoundLayout.updateSuffixTextViewPadding();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.mSuperState);
        setError(savedState.error);
        if (savedState.isEndIconChecked) {
            post(new LiveData$1(19, this));
        }
        requestLayout();
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, com.google.android.material.shape.ShapeAppearanceModel] */
    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        if (z != this.areCornerRadiiRtl) {
            CornerSize cornerSize = this.shapeAppearanceModel.topLeftCornerSize;
            RectF rectF = this.tmpRectF;
            float cornerSize2 = cornerSize.getCornerSize(rectF);
            float cornerSize3 = this.shapeAppearanceModel.topRightCornerSize.getCornerSize(rectF);
            float cornerSize4 = this.shapeAppearanceModel.bottomLeftCornerSize.getCornerSize(rectF);
            float cornerSize5 = this.shapeAppearanceModel.bottomRightCornerSize.getCornerSize(rectF);
            ShapeAppearanceModel shapeAppearanceModel = this.shapeAppearanceModel;
            FragmentKt fragmentKt = shapeAppearanceModel.topLeftCorner;
            FragmentKt fragmentKt2 = shapeAppearanceModel.topRightCorner;
            FragmentKt fragmentKt3 = shapeAppearanceModel.bottomLeftCorner;
            FragmentKt fragmentKt4 = shapeAppearanceModel.bottomRightCorner;
            Lock lock = new Lock(1);
            Lock lock2 = new Lock(1);
            Lock lock3 = new Lock(1);
            Lock lock4 = new Lock(1);
            AbsoluteCornerSize absoluteCornerSize = new AbsoluteCornerSize(cornerSize3);
            AbsoluteCornerSize absoluteCornerSize2 = new AbsoluteCornerSize(cornerSize2);
            AbsoluteCornerSize absoluteCornerSize3 = new AbsoluteCornerSize(cornerSize5);
            AbsoluteCornerSize absoluteCornerSize4 = new AbsoluteCornerSize(cornerSize4);
            ?? obj = new Object();
            obj.topLeftCorner = fragmentKt2;
            obj.topRightCorner = fragmentKt;
            obj.bottomRightCorner = fragmentKt3;
            obj.bottomLeftCorner = fragmentKt4;
            obj.topLeftCornerSize = absoluteCornerSize;
            obj.topRightCornerSize = absoluteCornerSize2;
            obj.bottomRightCornerSize = absoluteCornerSize4;
            obj.bottomLeftCornerSize = absoluteCornerSize3;
            obj.topEdge = lock;
            obj.rightEdge = lock2;
            obj.bottomEdge = lock3;
            obj.leftEdge = lock4;
            this.areCornerRadiiRtl = z;
            MaterialShapeDrawable materialShapeDrawable = this.boxBackground;
            if (materialShapeDrawable != null && materialShapeDrawable.drawableState.shapeAppearanceModel != obj) {
                this.shapeAppearanceModel = obj;
                applyBoxAttributes();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.material.textfield.TextInputLayout$SavedState, android.os.Parcelable, androidx.customview.view.AbsSavedState] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z;
        CharSequence charSequence;
        ?? absSavedState = new AbsSavedState(super.onSaveInstanceState());
        if (shouldShowError()) {
            IndicatorViewController indicatorViewController = this.indicatorViewController;
            if (indicatorViewController.errorEnabled) {
                charSequence = indicatorViewController.errorText;
            } else {
                charSequence = null;
            }
            absSavedState.error = charSequence;
        }
        EndCompoundLayout endCompoundLayout = this.endLayout;
        if (endCompoundLayout.endIconMode != 0 && endCompoundLayout.endIconView.checked) {
            z = true;
        } else {
            z = false;
        }
        absSavedState.isEndIconChecked = z;
        return absSavedState;
    }

    public final void openCutout() {
        float f;
        float f2;
        float f3;
        RectF rectF;
        float f4;
        int i;
        float f5;
        int i2;
        if (cutoutEnabled()) {
            int width = this.editText.getWidth();
            int gravity = this.editText.getGravity();
            CollapsingTextHelper collapsingTextHelper = this.collapsingTextHelper;
            boolean calculateIsRtl = collapsingTextHelper.calculateIsRtl(collapsingTextHelper.text);
            collapsingTextHelper.isRtl = calculateIsRtl;
            Rect rect = collapsingTextHelper.collapsedBounds;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) != 8388613 && (gravity & 5) != 5) {
                    if (calculateIsRtl) {
                        f = rect.right;
                        f2 = collapsingTextHelper.collapsedTextWidth;
                    } else {
                        i2 = rect.left;
                        f3 = i2;
                    }
                } else if (calculateIsRtl) {
                    i2 = rect.left;
                    f3 = i2;
                } else {
                    f = rect.right;
                    f2 = collapsingTextHelper.collapsedTextWidth;
                }
                float max = Math.max(f3, rect.left);
                rectF = this.tmpRectF;
                rectF.left = max;
                rectF.top = rect.top;
                if (gravity == 17 && (gravity & 7) != 1) {
                    if ((gravity & 8388613) != 8388613 && (gravity & 5) != 5) {
                        if (collapsingTextHelper.isRtl) {
                            i = rect.right;
                            f4 = i;
                        } else {
                            f5 = collapsingTextHelper.collapsedTextWidth;
                            f4 = f5 + max;
                        }
                    } else if (collapsingTextHelper.isRtl) {
                        f5 = collapsingTextHelper.collapsedTextWidth;
                        f4 = f5 + max;
                    } else {
                        i = rect.right;
                        f4 = i;
                    }
                } else {
                    f4 = (width / 2.0f) + (collapsingTextHelper.collapsedTextWidth / 2.0f);
                }
                rectF.right = Math.min(f4, rect.right);
                rectF.bottom = collapsingTextHelper.getCollapsedTextHeight() + rect.top;
                if (rectF.width() <= 0.0f && rectF.height() > 0.0f) {
                    float f6 = rectF.left;
                    float f7 = this.boxLabelCutoutPaddingPx;
                    rectF.left = f6 - f7;
                    rectF.right += f7;
                    rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.boxStrokeWidthPx);
                    CutoutDrawable cutoutDrawable = (CutoutDrawable) this.boxBackground;
                    cutoutDrawable.getClass();
                    cutoutDrawable.setCutout(rectF.left, rectF.top, rectF.right, rectF.bottom);
                    return;
                }
            }
            f = width / 2.0f;
            f2 = collapsingTextHelper.collapsedTextWidth / 2.0f;
            f3 = f - f2;
            float max2 = Math.max(f3, rect.left);
            rectF = this.tmpRectF;
            rectF.left = max2;
            rectF.top = rect.top;
            if (gravity == 17) {
            }
            f4 = (width / 2.0f) + (collapsingTextHelper.collapsedTextWidth / 2.0f);
            rectF.right = Math.min(f4, rect.right);
            rectF.bottom = collapsingTextHelper.getCollapsedTextHeight() + rect.top;
            if (rectF.width() <= 0.0f) {
            }
        }
    }

    @Override // android.view.View
    public final void setEnabled(boolean z) {
        recursiveSetEnabled(this, z);
        super.setEnabled(z);
    }

    public final void setError(CharSequence charSequence) {
        IndicatorViewController indicatorViewController = this.indicatorViewController;
        if (!indicatorViewController.errorEnabled) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            indicatorViewController.cancelCaptionAnimator();
            indicatorViewController.errorText = charSequence;
            indicatorViewController.errorView.setText(charSequence);
            int i = indicatorViewController.captionDisplayed;
            if (i != 1) {
                indicatorViewController.captionToShow = 1;
            }
            indicatorViewController.updateCaptionViewsVisibility(i, indicatorViewController.captionToShow, indicatorViewController.shouldAnimateCaptionView(indicatorViewController.errorView, charSequence));
            return;
        }
        indicatorViewController.hideError();
    }

    public final void setErrorEnabled(boolean z) {
        IndicatorViewController indicatorViewController = this.indicatorViewController;
        TextInputLayout textInputLayout = indicatorViewController.textInputView;
        if (indicatorViewController.errorEnabled == z) {
            return;
        }
        indicatorViewController.cancelCaptionAnimator();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(indicatorViewController.context, null);
            indicatorViewController.errorView = appCompatTextView;
            appCompatTextView.setId(com.portal.wg.lite.R.id.textinput_error);
            indicatorViewController.errorView.setTextAlignment(5);
            int i = indicatorViewController.errorTextAppearance;
            indicatorViewController.errorTextAppearance = i;
            AppCompatTextView appCompatTextView2 = indicatorViewController.errorView;
            if (appCompatTextView2 != null) {
                indicatorViewController.textInputView.setTextAppearanceCompatWithErrorFallback(appCompatTextView2, i);
            }
            ColorStateList colorStateList = indicatorViewController.errorViewTextColor;
            indicatorViewController.errorViewTextColor = colorStateList;
            AppCompatTextView appCompatTextView3 = indicatorViewController.errorView;
            if (appCompatTextView3 != null && colorStateList != null) {
                appCompatTextView3.setTextColor(colorStateList);
            }
            CharSequence charSequence = indicatorViewController.errorViewContentDescription;
            indicatorViewController.errorViewContentDescription = charSequence;
            AppCompatTextView appCompatTextView4 = indicatorViewController.errorView;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setContentDescription(charSequence);
            }
            int i2 = indicatorViewController.errorViewAccessibilityLiveRegion;
            indicatorViewController.errorViewAccessibilityLiveRegion = i2;
            AppCompatTextView appCompatTextView5 = indicatorViewController.errorView;
            if (appCompatTextView5 != null) {
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                ViewCompat.Api19Impl.setAccessibilityLiveRegion(appCompatTextView5, i2);
            }
            indicatorViewController.errorView.setVisibility(4);
            indicatorViewController.addIndicator(indicatorViewController.errorView, 0);
        } else {
            indicatorViewController.hideError();
            indicatorViewController.removeIndicator(indicatorViewController.errorView, 0);
            indicatorViewController.errorView = null;
            textInputLayout.updateEditTextBackground();
            textInputLayout.updateTextInputBoxState();
        }
        indicatorViewController.errorEnabled = z;
    }

    public final void setHelperTextEnabled(boolean z) {
        final IndicatorViewController indicatorViewController = this.indicatorViewController;
        TextInputLayout textInputLayout = indicatorViewController.textInputView;
        if (indicatorViewController.helperTextEnabled == z) {
            return;
        }
        indicatorViewController.cancelCaptionAnimator();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(indicatorViewController.context, null);
            indicatorViewController.helperTextView = appCompatTextView;
            appCompatTextView.setId(com.portal.wg.lite.R.id.textinput_helper_text);
            indicatorViewController.helperTextView.setTextAlignment(5);
            indicatorViewController.helperTextView.setVisibility(4);
            ViewCompat.Api19Impl.setAccessibilityLiveRegion(indicatorViewController.helperTextView, 1);
            int i = indicatorViewController.helperTextTextAppearance;
            indicatorViewController.helperTextTextAppearance = i;
            AppCompatTextView appCompatTextView2 = indicatorViewController.helperTextView;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setTextAppearance(i);
            }
            ColorStateList colorStateList = indicatorViewController.helperTextViewTextColor;
            indicatorViewController.helperTextViewTextColor = colorStateList;
            AppCompatTextView appCompatTextView3 = indicatorViewController.helperTextView;
            if (appCompatTextView3 != null && colorStateList != null) {
                appCompatTextView3.setTextColor(colorStateList);
            }
            indicatorViewController.addIndicator(indicatorViewController.helperTextView, 1);
            indicatorViewController.helperTextView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.google.android.material.textfield.IndicatorViewController.2
                @Override // android.view.View.AccessibilityDelegate
                public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                    super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    EditText editText = IndicatorViewController.this.textInputView.editText;
                    if (editText != null) {
                        accessibilityNodeInfo.setLabeledBy(editText);
                    }
                }
            });
        } else {
            indicatorViewController.cancelCaptionAnimator();
            int i2 = indicatorViewController.captionDisplayed;
            if (i2 == 2) {
                indicatorViewController.captionToShow = 0;
            }
            indicatorViewController.updateCaptionViewsVisibility(i2, indicatorViewController.captionToShow, indicatorViewController.shouldAnimateCaptionView(indicatorViewController.helperTextView, ""));
            indicatorViewController.removeIndicator(indicatorViewController.helperTextView, 1);
            indicatorViewController.helperTextView = null;
            textInputLayout.updateEditTextBackground();
            textInputLayout.updateTextInputBoxState();
        }
        indicatorViewController.helperTextEnabled = z;
    }

    public final void setHint(CharSequence charSequence) {
        if (this.hintEnabled) {
            if (!TextUtils.equals(charSequence, this.hint)) {
                this.hint = charSequence;
                CollapsingTextHelper collapsingTextHelper = this.collapsingTextHelper;
                if (charSequence == null || !TextUtils.equals(collapsingTextHelper.text, charSequence)) {
                    collapsingTextHelper.text = charSequence;
                    collapsingTextHelper.textToDraw = null;
                    Bitmap bitmap = collapsingTextHelper.expandedTitleTexture;
                    if (bitmap != null) {
                        bitmap.recycle();
                        collapsingTextHelper.expandedTitleTexture = null;
                    }
                    collapsingTextHelper.recalculate(false);
                }
                if (!this.hintExpanded) {
                    openCutout();
                }
            }
            sendAccessibilityEvent(2048);
        }
    }

    public final void setPlaceholderTextEnabled(boolean z) {
        if (this.placeholderEnabled == z) {
            return;
        }
        if (z) {
            AppCompatTextView appCompatTextView = this.placeholderTextView;
            if (appCompatTextView != null) {
                this.inputFrame.addView(appCompatTextView);
                this.placeholderTextView.setVisibility(0);
            }
        } else {
            AppCompatTextView appCompatTextView2 = this.placeholderTextView;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setVisibility(8);
            }
            this.placeholderTextView = null;
        }
        this.placeholderEnabled = z;
    }

    public final void setTextAppearanceCompatWithErrorFallback(AppCompatTextView appCompatTextView, int i) {
        try {
            appCompatTextView.setTextAppearance(i);
            if (appCompatTextView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        appCompatTextView.setTextAppearance(com.portal.wg.lite.R.style.TextAppearance_AppCompat_Caption);
        appCompatTextView.setTextColor(ContextCompat.Api23Impl.getColor(getContext(), com.portal.wg.lite.R.color.design_error));
    }

    public final boolean shouldShowError() {
        IndicatorViewController indicatorViewController = this.indicatorViewController;
        if (indicatorViewController.captionToShow == 1 && indicatorViewController.errorView != null && !TextUtils.isEmpty(indicatorViewController.errorText)) {
            return true;
        }
        return false;
    }

    public final void updateCounter(Editable editable) {
        int i;
        boolean z;
        int i2;
        BidiFormatter bidiFormatter;
        BeepManager beepManager;
        String str;
        BeepManager beepManager2;
        char c;
        this.lengthCounter.getClass();
        if (editable != null) {
            i = editable.length();
        } else {
            i = 0;
        }
        boolean z2 = this.counterOverflowed;
        int i3 = this.counterMaxLength;
        AppCompatTextView appCompatTextView = this.counterView;
        String str2 = null;
        if (i3 == -1) {
            appCompatTextView.setText(String.valueOf(i));
            appCompatTextView.setContentDescription(null);
            this.counterOverflowed = false;
        } else {
            if (i > i3) {
                z = true;
            } else {
                z = false;
            }
            this.counterOverflowed = z;
            Context context = getContext();
            if (this.counterOverflowed) {
                i2 = com.portal.wg.lite.R.string.character_counter_overflowed_content_description;
            } else {
                i2 = com.portal.wg.lite.R.string.character_counter_content_description;
            }
            appCompatTextView.setContentDescription(context.getString(i2, Integer.valueOf(i), Integer.valueOf(i3)));
            if (z2 != this.counterOverflowed) {
                updateCounterTextAppearanceAndColor();
            }
            String str3 = BidiFormatter.LRM_STRING;
            Locale locale = Locale.getDefault();
            int i4 = TextUtilsCompat.$r8$clinit;
            if (TextUtilsCompat.Api17Impl.getLayoutDirectionFromLocale(locale) == 1) {
                bidiFormatter = BidiFormatter.DEFAULT_RTL_INSTANCE;
            } else {
                bidiFormatter = BidiFormatter.DEFAULT_LTR_INSTANCE;
            }
            String string = getContext().getString(com.portal.wg.lite.R.string.character_counter_pattern, Integer.valueOf(i), Integer.valueOf(i3));
            bidiFormatter.getClass();
            BeepManager beepManager3 = TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR;
            if (string != null) {
                String str4 = BidiFormatter.RLM_STRING;
                String str5 = BidiFormatter.LRM_STRING;
                boolean z3 = bidiFormatter.mIsRtlContext;
                boolean isRtl = beepManager3.isRtl(string.length(), string);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (isRtl) {
                    beepManager = TextDirectionHeuristicsCompat.RTL;
                } else {
                    beepManager = TextDirectionHeuristicsCompat.LTR;
                }
                boolean isRtl2 = beepManager.isRtl(string.length(), string);
                if (!z3 && (isRtl2 || BidiFormatter.getEntryDir(string) == 1)) {
                    str = str5;
                } else if (!z3 || (isRtl2 && BidiFormatter.getEntryDir(string) != -1)) {
                    str = "";
                } else {
                    str = str4;
                }
                spannableStringBuilder.append((CharSequence) str);
                if (isRtl != z3) {
                    if (isRtl) {
                        c = 8235;
                    } else {
                        c = 8234;
                    }
                    spannableStringBuilder.append(c);
                    spannableStringBuilder.append((CharSequence) string);
                    spannableStringBuilder.append((char) 8236);
                } else {
                    spannableStringBuilder.append((CharSequence) string);
                }
                if (isRtl) {
                    beepManager2 = TextDirectionHeuristicsCompat.RTL;
                } else {
                    beepManager2 = TextDirectionHeuristicsCompat.LTR;
                }
                boolean isRtl3 = beepManager2.isRtl(string.length(), string);
                if (!z3 && (isRtl3 || BidiFormatter.getExitDir(string) == 1)) {
                    str4 = str5;
                } else if (!z3 || (isRtl3 && BidiFormatter.getExitDir(string) != -1)) {
                    str4 = "";
                }
                spannableStringBuilder.append((CharSequence) str4);
                str2 = spannableStringBuilder.toString();
            }
            appCompatTextView.setText(str2);
        }
        if (this.editText != null && z2 != this.counterOverflowed) {
            updateLabelState(false, false);
            updateTextInputBoxState();
            updateEditTextBackground();
        }
    }

    public final void updateCounterTextAppearanceAndColor() {
        int i;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        AppCompatTextView appCompatTextView = this.counterView;
        if (appCompatTextView != null) {
            if (this.counterOverflowed) {
                i = this.counterOverflowTextAppearance;
            } else {
                i = this.counterTextAppearance;
            }
            setTextAppearanceCompatWithErrorFallback(appCompatTextView, i);
            if (!this.counterOverflowed && (colorStateList2 = this.counterTextColor) != null) {
                this.counterView.setTextColor(colorStateList2);
            }
            if (this.counterOverflowed && (colorStateList = this.counterOverflowTextColor) != null) {
                this.counterView.setTextColor(colorStateList);
            }
        }
    }

    public final void updateCursorColor() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.cursorColor;
        if (colorStateList2 == null) {
            Context context = getContext();
            TypedValue resolve = FragmentKt.resolve(context, com.portal.wg.lite.R.attr.colorControlActivated);
            if (resolve != null) {
                int i = resolve.resourceId;
                if (i != 0) {
                    colorStateList2 = ContextCompat.getColorStateList(context, i);
                } else {
                    int i2 = resolve.data;
                    if (i2 != 0) {
                        colorStateList2 = ColorStateList.valueOf(i2);
                    }
                }
            }
            colorStateList2 = null;
        }
        EditText editText = this.editText;
        if (editText != null && editText.getTextCursorDrawable() != null) {
            Drawable mutate = this.editText.getTextCursorDrawable().mutate();
            if ((shouldShowError() || (this.counterView != null && this.counterOverflowed)) && (colorStateList = this.cursorErrorColor) != null) {
                colorStateList2 = colorStateList;
            }
            DrawableCompat$Api21Impl.setTintList(mutate, colorStateList2);
        }
    }

    public final boolean updateDummyDrawables() {
        boolean z;
        if (this.editText == null) {
            return false;
        }
        StartCompoundLayout startCompoundLayout = this.startLayout;
        CheckableImageButton checkableImageButton = null;
        boolean z2 = true;
        if ((startCompoundLayout.startIconView.getDrawable() != null || (startCompoundLayout.prefixText != null && startCompoundLayout.prefixTextView.getVisibility() == 0)) && startCompoundLayout.getMeasuredWidth() > 0) {
            int measuredWidth = startCompoundLayout.getMeasuredWidth() - this.editText.getPaddingLeft();
            if (this.startDummyDrawable == null || this.startDummyDrawableWidth != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.startDummyDrawable = colorDrawable;
                this.startDummyDrawableWidth = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] compoundDrawablesRelative = TextViewCompat$Api17Impl.getCompoundDrawablesRelative(this.editText);
            Drawable drawable = compoundDrawablesRelative[0];
            ColorDrawable colorDrawable2 = this.startDummyDrawable;
            if (drawable != colorDrawable2) {
                TextViewCompat$Api17Impl.setCompoundDrawablesRelative(this.editText, colorDrawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                z = true;
            }
            z = false;
        } else {
            if (this.startDummyDrawable != null) {
                Drawable[] compoundDrawablesRelative2 = TextViewCompat$Api17Impl.getCompoundDrawablesRelative(this.editText);
                TextViewCompat$Api17Impl.setCompoundDrawablesRelative(this.editText, null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.startDummyDrawable = null;
                z = true;
            }
            z = false;
        }
        EndCompoundLayout endCompoundLayout = this.endLayout;
        if ((endCompoundLayout.isErrorIconVisible() || ((endCompoundLayout.endIconMode != 0 && endCompoundLayout.isEndIconVisible()) || endCompoundLayout.suffixText != null)) && endCompoundLayout.getMeasuredWidth() > 0) {
            int measuredWidth2 = endCompoundLayout.suffixTextView.getMeasuredWidth() - this.editText.getPaddingRight();
            if (endCompoundLayout.isErrorIconVisible()) {
                checkableImageButton = endCompoundLayout.errorIconView;
            } else if (endCompoundLayout.endIconMode != 0 && endCompoundLayout.isEndIconVisible()) {
                checkableImageButton = endCompoundLayout.endIconView;
            }
            if (checkableImageButton != null) {
                measuredWidth2 = MarginLayoutParamsCompat$Api17Impl.getMarginStart((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()) + checkableImageButton.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] compoundDrawablesRelative3 = TextViewCompat$Api17Impl.getCompoundDrawablesRelative(this.editText);
            ColorDrawable colorDrawable3 = this.endDummyDrawable;
            if (colorDrawable3 != null && this.endDummyDrawableWidth != measuredWidth2) {
                this.endDummyDrawableWidth = measuredWidth2;
                colorDrawable3.setBounds(0, 0, measuredWidth2, 1);
                TextViewCompat$Api17Impl.setCompoundDrawablesRelative(this.editText, compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], this.endDummyDrawable, compoundDrawablesRelative3[3]);
                return true;
            }
            if (colorDrawable3 == null) {
                ColorDrawable colorDrawable4 = new ColorDrawable();
                this.endDummyDrawable = colorDrawable4;
                this.endDummyDrawableWidth = measuredWidth2;
                colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable2 = compoundDrawablesRelative3[2];
            ColorDrawable colorDrawable5 = this.endDummyDrawable;
            if (drawable2 != colorDrawable5) {
                this.originalEditTextEndDrawable = drawable2;
                TextViewCompat$Api17Impl.setCompoundDrawablesRelative(this.editText, compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], colorDrawable5, compoundDrawablesRelative3[3]);
                return true;
            }
        } else if (this.endDummyDrawable != null) {
            Drawable[] compoundDrawablesRelative4 = TextViewCompat$Api17Impl.getCompoundDrawablesRelative(this.editText);
            if (compoundDrawablesRelative4[2] == this.endDummyDrawable) {
                TextViewCompat$Api17Impl.setCompoundDrawablesRelative(this.editText, compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.originalEditTextEndDrawable, compoundDrawablesRelative4[3]);
            } else {
                z2 = z;
            }
            this.endDummyDrawable = null;
            return z2;
        }
        return z;
    }

    public final void updateEditTextBackground() {
        Drawable background;
        AppCompatTextView appCompatTextView;
        int i;
        EditText editText = this.editText;
        if (editText != null && this.boxBackgroundMode == 0 && (background = editText.getBackground()) != null) {
            int[] iArr = DrawableUtils.CHECKED_STATE_SET;
            Drawable mutate = background.mutate();
            if (shouldShowError()) {
                AppCompatTextView appCompatTextView2 = this.indicatorViewController.errorView;
                if (appCompatTextView2 != null) {
                    i = appCompatTextView2.getCurrentTextColor();
                } else {
                    i = -1;
                }
                mutate.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                return;
            }
            if (this.counterOverflowed && (appCompatTextView = this.counterView) != null) {
                mutate.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(appCompatTextView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
            } else {
                mutate.clearColorFilter();
                this.editText.refreshDrawableState();
            }
        }
    }

    public final void updateEditTextBoxBackgroundIfNeeded() {
        int i;
        Drawable drawable;
        int i2;
        EditText editText = this.editText;
        if (editText != null && this.boxBackground != null) {
            if ((this.boxBackgroundApplied || editText.getBackground() == null) && (i = this.boxBackgroundMode) != 0) {
                EditText editText2 = this.editText;
                if ((editText2 instanceof AutoCompleteTextView) && editText2.getInputType() == 0) {
                    int color = FragmentKt.getColor(this.editText, com.portal.wg.lite.R.attr.colorControlHighlight);
                    int[][] iArr = EDIT_TEXT_BACKGROUND_RIPPLE_STATE;
                    if (i == 2) {
                        Context context = getContext();
                        MaterialShapeDrawable materialShapeDrawable = this.boxBackground;
                        TypedValue resolveTypedValueOrThrow = FragmentKt.resolveTypedValueOrThrow(context, com.portal.wg.lite.R.attr.colorSurface, "TextInputLayout");
                        int i3 = resolveTypedValueOrThrow.resourceId;
                        if (i3 != 0) {
                            i2 = ContextCompat.Api23Impl.getColor(context, i3);
                        } else {
                            i2 = resolveTypedValueOrThrow.data;
                        }
                        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(materialShapeDrawable.drawableState.shapeAppearanceModel);
                        int layer = FragmentKt.layer(color, i2, 0.1f);
                        materialShapeDrawable2.setFillColor(new ColorStateList(iArr, new int[]{layer, 0}));
                        materialShapeDrawable2.setTint(i2);
                        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{layer, i2});
                        MaterialShapeDrawable materialShapeDrawable3 = new MaterialShapeDrawable(materialShapeDrawable.drawableState.shapeAppearanceModel);
                        materialShapeDrawable3.setTint(-1);
                        drawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, materialShapeDrawable2, materialShapeDrawable3), materialShapeDrawable});
                    } else if (i == 1) {
                        MaterialShapeDrawable materialShapeDrawable4 = this.boxBackground;
                        int i4 = this.boxBackgroundColor;
                        drawable = new RippleDrawable(new ColorStateList(iArr, new int[]{FragmentKt.layer(color, i4, 0.1f), i4}), materialShapeDrawable4, materialShapeDrawable4);
                    } else {
                        drawable = null;
                    }
                } else {
                    drawable = this.boxBackground;
                }
                EditText editText3 = this.editText;
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                ViewCompat.Api16Impl.setBackground(editText3, drawable);
                this.boxBackgroundApplied = true;
            }
        }
    }

    public final void updateInputLayoutMargins() {
        if (this.boxBackgroundMode != 1) {
            FrameLayout frameLayout = this.inputFrame;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int calculateLabelMarginTop = calculateLabelMarginTop();
            if (calculateLabelMarginTop != layoutParams.topMargin) {
                layoutParams.topMargin = calculateLabelMarginTop;
                frameLayout.requestLayout();
            }
        }
    }

    public final void updateLabelState(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        ColorStateList colorStateList;
        AppCompatTextView appCompatTextView;
        ColorStateList colorStateList2;
        int i;
        boolean isEnabled = isEnabled();
        EditText editText = this.editText;
        if (editText != null && !TextUtils.isEmpty(editText.getText())) {
            z3 = true;
        } else {
            z3 = false;
        }
        EditText editText2 = this.editText;
        if (editText2 != null && editText2.hasFocus()) {
            z4 = true;
        } else {
            z4 = false;
        }
        ColorStateList colorStateList3 = this.defaultHintTextColor;
        CollapsingTextHelper collapsingTextHelper = this.collapsingTextHelper;
        if (colorStateList3 != null) {
            collapsingTextHelper.setCollapsedAndExpandedTextColor(colorStateList3);
        }
        Editable editable = null;
        if (!isEnabled) {
            ColorStateList colorStateList4 = this.defaultHintTextColor;
            if (colorStateList4 != null) {
                i = colorStateList4.getColorForState(new int[]{-16842910}, this.disabledColor);
            } else {
                i = this.disabledColor;
            }
            collapsingTextHelper.setCollapsedAndExpandedTextColor(ColorStateList.valueOf(i));
        } else if (shouldShowError()) {
            AppCompatTextView appCompatTextView2 = this.indicatorViewController.errorView;
            if (appCompatTextView2 != null) {
                colorStateList2 = appCompatTextView2.getTextColors();
            } else {
                colorStateList2 = null;
            }
            collapsingTextHelper.setCollapsedAndExpandedTextColor(colorStateList2);
        } else if (this.counterOverflowed && (appCompatTextView = this.counterView) != null) {
            collapsingTextHelper.setCollapsedAndExpandedTextColor(appCompatTextView.getTextColors());
        } else if (z4 && (colorStateList = this.focusedTextColor) != null && collapsingTextHelper.collapsedTextColor != colorStateList) {
            collapsingTextHelper.collapsedTextColor = colorStateList;
            collapsingTextHelper.recalculate(false);
        }
        EndCompoundLayout endCompoundLayout = this.endLayout;
        StartCompoundLayout startCompoundLayout = this.startLayout;
        boolean z5 = this.hintAnimationEnabled;
        if (!z3 && this.expandedHintEnabled && (!isEnabled() || !z4)) {
            if (z2 || !this.hintExpanded) {
                ValueAnimator valueAnimator = this.animator;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.animator.cancel();
                }
                if (z && z5) {
                    animateToExpansionFraction(0.0f);
                } else {
                    collapsingTextHelper.setExpansionFraction(0.0f);
                }
                if (cutoutEnabled() && !((CutoutDrawable) this.boxBackground).drawableState.cutoutBounds.isEmpty() && cutoutEnabled()) {
                    ((CutoutDrawable) this.boxBackground).setCutout(0.0f, 0.0f, 0.0f, 0.0f);
                }
                this.hintExpanded = true;
                AppCompatTextView appCompatTextView3 = this.placeholderTextView;
                if (appCompatTextView3 != null && this.placeholderEnabled) {
                    appCompatTextView3.setText((CharSequence) null);
                    TransitionManager.beginDelayedTransition(this.inputFrame, this.placeholderFadeOut);
                    this.placeholderTextView.setVisibility(4);
                }
                startCompoundLayout.hintExpanded = true;
                startCompoundLayout.updateVisibility();
                endCompoundLayout.hintExpanded = true;
                endCompoundLayout.updateSuffixTextVisibility();
                return;
            }
            return;
        }
        if (!z2 && !this.hintExpanded) {
            return;
        }
        ValueAnimator valueAnimator2 = this.animator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.animator.cancel();
        }
        if (z && z5) {
            animateToExpansionFraction(1.0f);
        } else {
            collapsingTextHelper.setExpansionFraction(1.0f);
        }
        this.hintExpanded = false;
        if (cutoutEnabled()) {
            openCutout();
        }
        EditText editText3 = this.editText;
        if (editText3 != null) {
            editable = editText3.getText();
        }
        updatePlaceholderText(editable);
        startCompoundLayout.hintExpanded = false;
        startCompoundLayout.updateVisibility();
        endCompoundLayout.hintExpanded = false;
        endCompoundLayout.updateSuffixTextVisibility();
    }

    public final void updatePlaceholderText(Editable editable) {
        int i;
        this.lengthCounter.getClass();
        if (editable != null) {
            i = editable.length();
        } else {
            i = 0;
        }
        FrameLayout frameLayout = this.inputFrame;
        if (i == 0 && !this.hintExpanded) {
            if (this.placeholderTextView != null && this.placeholderEnabled && !TextUtils.isEmpty(this.placeholderText)) {
                this.placeholderTextView.setText(this.placeholderText);
                TransitionManager.beginDelayedTransition(frameLayout, this.placeholderFadeIn);
                this.placeholderTextView.setVisibility(0);
                this.placeholderTextView.bringToFront();
                announceForAccessibility(this.placeholderText);
                return;
            }
            return;
        }
        AppCompatTextView appCompatTextView = this.placeholderTextView;
        if (appCompatTextView != null && this.placeholderEnabled) {
            appCompatTextView.setText((CharSequence) null);
            TransitionManager.beginDelayedTransition(frameLayout, this.placeholderFadeOut);
            this.placeholderTextView.setVisibility(4);
        }
    }

    public final void updateStrokeErrorColor(boolean z, boolean z2) {
        int defaultColor = this.strokeErrorColor.getDefaultColor();
        int colorForState = this.strokeErrorColor.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.strokeErrorColor.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.boxStrokeColor = colorForState2;
        } else if (z2) {
            this.boxStrokeColor = colorForState;
        } else {
            this.boxStrokeColor = defaultColor;
        }
    }

    public final void updateTextInputBoxState() {
        boolean z;
        AppCompatTextView appCompatTextView;
        int i;
        EditText editText;
        EditText editText2;
        if (this.boxBackground != null && this.boxBackgroundMode != 0) {
            boolean z2 = false;
            if (!isFocused() && ((editText2 = this.editText) == null || !editText2.hasFocus())) {
                z = false;
            } else {
                z = true;
            }
            if (isHovered() || ((editText = this.editText) != null && editText.isHovered())) {
                z2 = true;
            }
            int i2 = -1;
            if (!isEnabled()) {
                this.boxStrokeColor = this.disabledColor;
            } else if (shouldShowError()) {
                if (this.strokeErrorColor != null) {
                    updateStrokeErrorColor(z, z2);
                } else {
                    AppCompatTextView appCompatTextView2 = this.indicatorViewController.errorView;
                    if (appCompatTextView2 != null) {
                        i = appCompatTextView2.getCurrentTextColor();
                    } else {
                        i = -1;
                    }
                    this.boxStrokeColor = i;
                }
            } else if (this.counterOverflowed && (appCompatTextView = this.counterView) != null) {
                if (this.strokeErrorColor != null) {
                    updateStrokeErrorColor(z, z2);
                } else {
                    this.boxStrokeColor = appCompatTextView.getCurrentTextColor();
                }
            } else if (z) {
                this.boxStrokeColor = this.focusedStrokeColor;
            } else if (z2) {
                this.boxStrokeColor = this.hoveredStrokeColor;
            } else {
                this.boxStrokeColor = this.defaultStrokeColor;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                updateCursorColor();
            }
            EndCompoundLayout endCompoundLayout = this.endLayout;
            endCompoundLayout.updateErrorIconVisibility();
            CheckableImageButton checkableImageButton = endCompoundLayout.endIconView;
            TextInputLayout textInputLayout = endCompoundLayout.textInputLayout;
            FragmentKt.refreshIconDrawableState(textInputLayout, endCompoundLayout.errorIconView, endCompoundLayout.errorIconTintList);
            FragmentKt.refreshIconDrawableState(textInputLayout, checkableImageButton, endCompoundLayout.endIconTintList);
            if (endCompoundLayout.getEndIconDelegate() instanceof DropdownMenuEndIconDelegate) {
                if (textInputLayout.shouldShowError() && checkableImageButton.getDrawable() != null) {
                    Drawable mutate = checkableImageButton.getDrawable().mutate();
                    AppCompatTextView appCompatTextView3 = textInputLayout.indicatorViewController.errorView;
                    if (appCompatTextView3 != null) {
                        i2 = appCompatTextView3.getCurrentTextColor();
                    }
                    DrawableCompat$Api21Impl.setTint(mutate, i2);
                    checkableImageButton.setImageDrawable(mutate);
                } else {
                    FragmentKt.applyIconTint(textInputLayout, checkableImageButton, endCompoundLayout.endIconTintList, endCompoundLayout.endIconTintMode);
                }
            }
            StartCompoundLayout startCompoundLayout = this.startLayout;
            FragmentKt.refreshIconDrawableState(startCompoundLayout.textInputLayout, startCompoundLayout.startIconView, startCompoundLayout.startIconTintList);
            if (this.boxBackgroundMode == 2) {
                int i3 = this.boxStrokeWidthPx;
                if (z && isEnabled()) {
                    this.boxStrokeWidthPx = this.boxStrokeWidthFocusedPx;
                } else {
                    this.boxStrokeWidthPx = this.boxStrokeWidthDefaultPx;
                }
                if (this.boxStrokeWidthPx != i3 && cutoutEnabled() && !this.hintExpanded) {
                    if (cutoutEnabled()) {
                        ((CutoutDrawable) this.boxBackground).setCutout(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    openCutout();
                }
            }
            if (this.boxBackgroundMode == 1) {
                if (!isEnabled()) {
                    this.boxBackgroundColor = this.disabledFilledBackgroundColor;
                } else if (z2 && !z) {
                    this.boxBackgroundColor = this.hoveredFilledBackgroundColor;
                } else if (z) {
                    this.boxBackgroundColor = this.focusedFilledBackgroundColor;
                } else {
                    this.boxBackgroundColor = this.defaultFilledBackgroundColor;
                }
            }
            applyBoxAttributes();
        }
    }
}
