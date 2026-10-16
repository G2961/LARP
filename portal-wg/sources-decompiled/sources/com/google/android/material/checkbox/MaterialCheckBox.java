package com.google.android.material.checkbox;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatCompoundButtonHelper;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat$Api21Impl;
import androidx.core.os.BundleKt;
import androidx.core.view.MenuHostHelper;
import androidx.core.widget.CompoundButtonCompat$Api21Impl;
import androidx.core.widget.CompoundButtonCompat$Api23Impl;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentState;
import androidx.transition.Transition;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback$1;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import com.google.android.material.R$styleable;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.floatingactionbutton.BorderDrawable;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.portal.wg.lite.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class MaterialCheckBox extends AppCompatCheckBox {
    public boolean broadcasting;
    public Drawable buttonDrawable;
    public Drawable buttonIconDrawable;
    public final ColorStateList buttonIconTintList;
    public final PorterDuff.Mode buttonIconTintMode;
    public ColorStateList buttonTintList;
    public final boolean centerIfNoTextEnabled;
    public int checkedState;
    public int[] currentStateChecked;
    public CharSequence customStateDescription;
    public final CharSequence errorAccessibilityLabel;
    public final boolean errorShown;
    public ColorStateList materialThemeColorsTintList;
    public CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
    public final LinkedHashSet onCheckedStateChangedListeners;
    public final AnimatedVectorDrawableCompat transitionToUnchecked;
    public final AnonymousClass1 transitionToUncheckedCallback;
    public boolean useMaterialThemeColors;
    public boolean usingMaterialButtonDrawable;
    public static final int[] INDETERMINATE_STATE_SET = {R.attr.state_indeterminate};
    public static final int[] ERROR_STATE_SET = {R.attr.state_error};
    public static final int[][] CHECKBOX_STATES = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public static final int FRAMEWORK_BUTTON_DRAWABLE_RES_ID = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.google.android.material.checkbox.MaterialCheckBox$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 {
        public Animatable2Compat$AnimationCallback$1 mPlatformCallback;

        public AnonymousClass1() {
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR = new FragmentState.AnonymousClass1(21);
        public int checkedState;

        public final String toString() {
            String str;
            StringBuilder sb = new StringBuilder("MaterialCheckBox.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" CheckedState=");
            int i = this.checkedState;
            if (i != 1) {
                if (i != 2) {
                    str = "unchecked";
                } else {
                    str = "indeterminate";
                }
            } else {
                str = "checked";
            }
            sb.append(str);
            sb.append("}");
            return sb.toString();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Integer.valueOf(this.checkedState));
        }
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, R.attr.checkboxStyle);
        new LinkedHashSet();
        this.onCheckedStateChangedListeners = new LinkedHashSet();
        Context context2 = getContext();
        AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat(context2, 0);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
        Drawable drawable = ResourcesCompat.Api21Impl.getDrawable(resources, R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        animatedVectorDrawableCompat.mDelegateDrawable = drawable;
        drawable.setCallback(animatedVectorDrawableCompat.mCallback);
        new BorderDrawable.BorderState(animatedVectorDrawableCompat.mDelegateDrawable.getConstantState());
        this.transitionToUnchecked = animatedVectorDrawableCompat;
        this.transitionToUncheckedCallback = new AnonymousClass1();
        Context context3 = getContext();
        this.buttonDrawable = CompoundButtonCompat$Api23Impl.getButtonDrawable(this);
        ColorStateList colorStateList = this.buttonTintList;
        if (colorStateList == null) {
            if (super.getButtonTintList() != null) {
                colorStateList = super.getButtonTintList();
            } else {
                colorStateList = null;
            }
        }
        this.buttonTintList = colorStateList;
        AppCompatCompoundButtonHelper appCompatCompoundButtonHelper = this.mCompoundButtonHelper;
        if (appCompatCompoundButtonHelper != null) {
            appCompatCompoundButtonHelper.mHasButtonTint = true;
            appCompatCompoundButtonHelper.applyButtonTint();
        }
        ViewUtils.checkCompatibleTheme(context3, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        int[] iArr = R$styleable.MaterialCheckBox;
        ViewUtils.checkTextAppearance(context3, attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        TypedArray obtainStyledAttributes = context3.obtainStyledAttributes(attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        MenuHostHelper menuHostHelper = new MenuHostHelper(context3, obtainStyledAttributes);
        this.buttonIconDrawable = menuHostHelper.getDrawable(2);
        if (this.buttonDrawable != null && FragmentKt.resolveBoolean(context3, R.attr.isMaterial3Theme, false)) {
            int resourceId = obtainStyledAttributes.getResourceId(0, 0);
            int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
            if (resourceId == FRAMEWORK_BUTTON_DRAWABLE_RES_ID && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.buttonDrawable = BundleKt.getDrawable(context3, R.drawable.mtrl_checkbox_button);
                this.usingMaterialButtonDrawable = true;
                if (this.buttonIconDrawable == null) {
                    this.buttonIconDrawable = BundleKt.getDrawable(context3, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.buttonIconTintList = FragmentKt.getColorStateList(context3, menuHostHelper, 3);
        this.buttonIconTintMode = ViewUtils.parseTintMode(obtainStyledAttributes.getInt(4, -1), PorterDuff.Mode.SRC_IN);
        this.useMaterialThemeColors = obtainStyledAttributes.getBoolean(10, false);
        this.centerIfNoTextEnabled = obtainStyledAttributes.getBoolean(6, true);
        this.errorShown = obtainStyledAttributes.getBoolean(9, false);
        this.errorAccessibilityLabel = obtainStyledAttributes.getText(8);
        if (obtainStyledAttributes.hasValue(7)) {
            setCheckedState(obtainStyledAttributes.getInt(7, 0));
        }
        menuHostHelper.recycle();
        refreshButtonDrawable();
    }

    @Override // android.widget.CompoundButton
    public final Drawable getButtonDrawable() {
        return this.buttonDrawable;
    }

    @Override // android.widget.CompoundButton
    public final ColorStateList getButtonTintList() {
        return this.buttonTintList;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        if (this.checkedState == 1) {
            return true;
        }
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.useMaterialThemeColors && this.buttonTintList == null && this.buttonIconTintList == null) {
            this.useMaterialThemeColors = true;
            if (this.materialThemeColorsTintList == null) {
                int color = FragmentKt.getColor(this, R.attr.colorControlActivated);
                int color2 = FragmentKt.getColor(this, R.attr.colorError);
                int color3 = FragmentKt.getColor(this, R.attr.colorSurface);
                int color4 = FragmentKt.getColor(this, R.attr.colorOnSurface);
                this.materialThemeColorsTintList = new ColorStateList(CHECKBOX_STATES, new int[]{FragmentKt.layer(color3, color2, 1.0f), FragmentKt.layer(color3, color, 1.0f), FragmentKt.layer(color3, color4, 0.54f), FragmentKt.layer(color3, color4, 0.38f), FragmentKt.layer(color3, color4, 0.38f)});
            }
            CompoundButtonCompat$Api21Impl.setButtonTintList(this, this.materialThemeColorsTintList);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (this.checkedState == 2) {
            View.mergeDrawableStates(onCreateDrawableState, INDETERMINATE_STATE_SET);
        }
        if (this.errorShown) {
            View.mergeDrawableStates(onCreateDrawableState, ERROR_STATE_SET);
        }
        this.currentStateChecked = DrawableUtils.getCheckedState(onCreateDrawableState);
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable buttonDrawable;
        int i;
        if (this.centerIfNoTextEnabled && TextUtils.isEmpty(getText()) && (buttonDrawable = CompoundButtonCompat$Api23Impl.getButtonDrawable(this)) != null) {
            if (ViewUtils.isLayoutRtl(this)) {
                i = -1;
            } else {
                i = 1;
            }
            int width = ((getWidth() - buttonDrawable.getIntrinsicWidth()) / 2) * i;
            int save = canvas.save();
            canvas.translate(width, 0.0f);
            super.onDraw(canvas);
            canvas.restoreToCount(save);
            if (getBackground() != null) {
                Rect bounds = buttonDrawable.getBounds();
                DrawableCompat$Api21Impl.setHotspotBounds(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
                return;
            }
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.errorShown) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.errorAccessibilityLabel));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCheckedState(savedState.checkedState);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View$BaseSavedState, com.google.android.material.checkbox.MaterialCheckBox$SavedState, android.os.Parcelable] */
    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.checkedState = this.checkedState;
        return baseSavedState;
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback$1] */
    /* JADX WARN: Type inference failed for: r5v4, types: [androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback$1] */
    public final void refreshButtonDrawable() {
        ColorStateList colorStateList;
        Transition.AnonymousClass3 anonymousClass3;
        this.buttonDrawable = DrawableUtils.createTintableMutatedDrawableIfNeeded$1(this.buttonDrawable, this.buttonTintList, CompoundButtonCompat$Api21Impl.getButtonTintMode(this));
        Drawable drawable = this.buttonIconDrawable;
        PorterDuff.Mode mode = this.buttonIconTintMode;
        ColorStateList colorStateList2 = this.buttonIconTintList;
        this.buttonIconDrawable = DrawableUtils.createTintableMutatedDrawableIfNeeded$1(drawable, colorStateList2, mode);
        if (this.usingMaterialButtonDrawable) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = this.transitionToUnchecked;
            if (animatedVectorDrawableCompat != null) {
                AnimatedVectorDrawableCompat.AnimatedVectorDrawableCompatState animatedVectorDrawableCompatState = animatedVectorDrawableCompat.mAnimatedVectorState;
                Drawable drawable2 = animatedVectorDrawableCompat.mDelegateDrawable;
                final AnonymousClass1 anonymousClass1 = this.transitionToUncheckedCallback;
                if (drawable2 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable2;
                    if (anonymousClass1.mPlatformCallback == null) {
                        anonymousClass1.mPlatformCallback = new Animatable2.AnimationCallback() { // from class: androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback$1
                            @Override // android.graphics.drawable.Animatable2.AnimationCallback
                            public final void onAnimationEnd(Drawable drawable3) {
                                ColorStateList colorStateList3 = MaterialCheckBox.this.buttonTintList;
                                if (colorStateList3 != null) {
                                    DrawableCompat$Api21Impl.setTintList(drawable3, colorStateList3);
                                }
                            }

                            @Override // android.graphics.drawable.Animatable2.AnimationCallback
                            public final void onAnimationStart(Drawable drawable3) {
                                MaterialCheckBox materialCheckBox = MaterialCheckBox.this;
                                ColorStateList colorStateList3 = materialCheckBox.buttonTintList;
                                if (colorStateList3 != null) {
                                    DrawableCompat$Api21Impl.setTint(drawable3, colorStateList3.getColorForState(materialCheckBox.currentStateChecked, colorStateList3.getDefaultColor()));
                                }
                            }
                        };
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(anonymousClass1.mPlatformCallback);
                }
                ArrayList arrayList = animatedVectorDrawableCompat.mAnimationCallbacks;
                if (arrayList != null && anonymousClass1 != null) {
                    arrayList.remove(anonymousClass1);
                    if (animatedVectorDrawableCompat.mAnimationCallbacks.size() == 0 && (anonymousClass3 = animatedVectorDrawableCompat.mAnimatorListener) != null) {
                        animatedVectorDrawableCompatState.mAnimatorSet.removeListener(anonymousClass3);
                        animatedVectorDrawableCompat.mAnimatorListener = null;
                    }
                }
                Drawable drawable3 = animatedVectorDrawableCompat.mDelegateDrawable;
                if (drawable3 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable3;
                    if (anonymousClass1.mPlatformCallback == null) {
                        anonymousClass1.mPlatformCallback = new Animatable2.AnimationCallback() { // from class: androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback$1
                            @Override // android.graphics.drawable.Animatable2.AnimationCallback
                            public final void onAnimationEnd(Drawable drawable32) {
                                ColorStateList colorStateList3 = MaterialCheckBox.this.buttonTintList;
                                if (colorStateList3 != null) {
                                    DrawableCompat$Api21Impl.setTintList(drawable32, colorStateList3);
                                }
                            }

                            @Override // android.graphics.drawable.Animatable2.AnimationCallback
                            public final void onAnimationStart(Drawable drawable32) {
                                MaterialCheckBox materialCheckBox = MaterialCheckBox.this;
                                ColorStateList colorStateList3 = materialCheckBox.buttonTintList;
                                if (colorStateList3 != null) {
                                    DrawableCompat$Api21Impl.setTint(drawable32, colorStateList3.getColorForState(materialCheckBox.currentStateChecked, colorStateList3.getDefaultColor()));
                                }
                            }
                        };
                    }
                    animatedVectorDrawable2.registerAnimationCallback(anonymousClass1.mPlatformCallback);
                } else if (anonymousClass1 != null) {
                    if (animatedVectorDrawableCompat.mAnimationCallbacks == null) {
                        animatedVectorDrawableCompat.mAnimationCallbacks = new ArrayList();
                    }
                    if (!animatedVectorDrawableCompat.mAnimationCallbacks.contains(anonymousClass1)) {
                        animatedVectorDrawableCompat.mAnimationCallbacks.add(anonymousClass1);
                        if (animatedVectorDrawableCompat.mAnimatorListener == null) {
                            animatedVectorDrawableCompat.mAnimatorListener = new Transition.AnonymousClass3(2, animatedVectorDrawableCompat);
                        }
                        animatedVectorDrawableCompatState.mAnimatorSet.addListener(animatedVectorDrawableCompat.mAnimatorListener);
                    }
                }
            }
            Drawable drawable4 = this.buttonDrawable;
            if ((drawable4 instanceof AnimatedStateListDrawable) && animatedVectorDrawableCompat != null) {
                ((AnimatedStateListDrawable) drawable4).addTransition(R.id.checked, R.id.unchecked, animatedVectorDrawableCompat, false);
                ((AnimatedStateListDrawable) this.buttonDrawable).addTransition(R.id.indeterminate, R.id.unchecked, animatedVectorDrawableCompat, false);
            }
        }
        Drawable drawable5 = this.buttonDrawable;
        if (drawable5 != null && (colorStateList = this.buttonTintList) != null) {
            DrawableCompat$Api21Impl.setTintList(drawable5, colorStateList);
        }
        Drawable drawable6 = this.buttonIconDrawable;
        if (drawable6 != null && colorStateList2 != null) {
            DrawableCompat$Api21Impl.setTintList(drawable6, colorStateList2);
        }
        super.setButtonDrawable(DrawableUtils.compositeTwoLayeredDrawable(this.buttonDrawable, this.buttonIconDrawable, -1, -1));
        refreshDrawableState();
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public final void setButtonDrawable(int i) {
        setButtonDrawable(BundleKt.getDrawable(getContext(), i));
    }

    @Override // android.widget.CompoundButton
    public final void setButtonTintList(ColorStateList colorStateList) {
        if (this.buttonTintList == colorStateList) {
            return;
        }
        this.buttonTintList = colorStateList;
        refreshButtonDrawable();
    }

    @Override // android.widget.CompoundButton
    public final void setButtonTintMode(PorterDuff.Mode mode) {
        AppCompatCompoundButtonHelper appCompatCompoundButtonHelper = this.mCompoundButtonHelper;
        if (appCompatCompoundButtonHelper != null) {
            appCompatCompoundButtonHelper.mButtonTintMode = mode;
            appCompatCompoundButtonHelper.mHasButtonTintMode = true;
            appCompatCompoundButtonHelper.applyButtonTint();
        }
        refreshButtonDrawable();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void setChecked(boolean z) {
        setCheckedState(z ? 1 : 0);
    }

    public final void setCheckedState(int i) {
        boolean z;
        AutofillManager autofillManager;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.checkedState != i) {
            this.checkedState = i;
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            super.setChecked(z);
            refreshDrawableState();
            setDefaultStateDescription();
            if (!this.broadcasting) {
                this.broadcasting = true;
                LinkedHashSet linkedHashSet = this.onCheckedStateChangedListeners;
                if (linkedHashSet != null) {
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        it.next().getClass();
                        throw new ClassCastException();
                    }
                }
                if (this.checkedState != 2 && (onCheckedChangeListener = this.onCheckedChangeListener) != null) {
                    onCheckedChangeListener.onCheckedChanged(this, isChecked());
                }
                if (Build.VERSION.SDK_INT >= 26 && (autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class)) != null) {
                    autofillManager.notifyValueChanged(this);
                }
                this.broadcasting = false;
            }
        }
    }

    public final void setDefaultStateDescription() {
        String string;
        if (Build.VERSION.SDK_INT >= 30 && this.customStateDescription == null) {
            int i = this.checkedState;
            if (i == 1) {
                string = getResources().getString(R.string.mtrl_checkbox_state_description_checked);
            } else if (i == 0) {
                string = getResources().getString(R.string.mtrl_checkbox_state_description_unchecked);
            } else {
                string = getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
            }
            super.setStateDescription(string);
        }
    }

    @Override // android.widget.CompoundButton
    public final void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.onCheckedChangeListener = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public final void setStateDescription(CharSequence charSequence) {
        this.customStateDescription = charSequence;
        if (charSequence == null) {
            setDefaultStateDescription();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setCheckedState(!isChecked() ? 1 : 0);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public final void setButtonDrawable(Drawable drawable) {
        this.buttonDrawable = drawable;
        this.usingMaterialButtonDrawable = false;
        refreshButtonDrawable();
    }
}
