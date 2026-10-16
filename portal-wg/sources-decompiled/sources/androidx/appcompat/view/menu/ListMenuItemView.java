package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.menu.MenuView;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.ViewCompat;
import com.portal.wg.lite.R;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements MenuView.ItemView, AbsListView.SelectionBoundsAdjuster {
    public final Drawable mBackground;
    public CheckBox mCheckBox;
    public LinearLayout mContent;
    public boolean mForceShowIcon;
    public ImageView mGroupDivider;
    public final boolean mHasListDivider;
    public ImageView mIconView;
    public LayoutInflater mInflater;
    public MenuItemImpl mItemData;
    public boolean mPreserveIconSpacing;
    public RadioButton mRadioButton;
    public TextView mShortcutView;
    public final Drawable mSubMenuArrow;
    public ImageView mSubMenuArrowView;
    public final int mTextAppearance;
    public final Context mTextAppearanceContext;
    public TextView mTitleView;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        MenuHostHelper obtainStyledAttributes = MenuHostHelper.obtainStyledAttributes(getContext(), attributeSet, R$styleable.MenuView, R.attr.listMenuViewStyle);
        this.mBackground = obtainStyledAttributes.getDrawable(5);
        TypedArray typedArray = (TypedArray) obtainStyledAttributes.mMenuProviders;
        this.mTextAppearance = typedArray.getResourceId(1, -1);
        this.mPreserveIconSpacing = typedArray.getBoolean(7, false);
        this.mTextAppearanceContext = context;
        this.mSubMenuArrow = obtainStyledAttributes.getDrawable(8);
        TypedArray obtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.mHasListDivider = obtainStyledAttributes2.hasValue(0);
        obtainStyledAttributes.recycle();
        obtainStyledAttributes2.recycle();
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.mGroupDivider;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mGroupDivider.getLayoutParams();
            rect.top = this.mGroupDivider.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public final MenuItemImpl getItemData() {
        return this.mItemData;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x023e  */
    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void initialize(MenuItemImpl menuItemImpl) {
        int i;
        CompoundButton compoundButton;
        View view;
        boolean z;
        int i2;
        Drawable icon;
        boolean z2;
        ImageView imageView;
        ImageView imageView2;
        char c;
        int i3;
        String sb;
        boolean z3;
        char c2;
        char c3;
        this.mItemData = menuItemImpl;
        boolean isVisible = menuItemImpl.isVisible();
        MenuBuilder menuBuilder = menuItemImpl.mMenu;
        int i4 = 8;
        if (isVisible) {
            i = 0;
        } else {
            i = 8;
        }
        setVisibility(i);
        CharSequence charSequence = menuItemImpl.mTitle;
        if (charSequence != null) {
            this.mTitleView.setText(charSequence);
            if (this.mTitleView.getVisibility() != 0) {
                this.mTitleView.setVisibility(0);
            }
        } else if (this.mTitleView.getVisibility() != 8) {
            this.mTitleView.setVisibility(8);
        }
        boolean isCheckable = menuItemImpl.isCheckable();
        if (isCheckable || this.mRadioButton != null || this.mCheckBox != null) {
            if ((this.mItemData.mFlags & 4) != 0) {
                if (this.mRadioButton == null) {
                    if (this.mInflater == null) {
                        this.mInflater = LayoutInflater.from(getContext());
                    }
                    RadioButton radioButton = (RadioButton) this.mInflater.inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                    this.mRadioButton = radioButton;
                    LinearLayout linearLayout = this.mContent;
                    if (linearLayout != null) {
                        linearLayout.addView(radioButton, -1);
                    } else {
                        addView(radioButton, -1);
                    }
                }
                compoundButton = this.mRadioButton;
                view = this.mCheckBox;
            } else {
                if (this.mCheckBox == null) {
                    if (this.mInflater == null) {
                        this.mInflater = LayoutInflater.from(getContext());
                    }
                    CheckBox checkBox = (CheckBox) this.mInflater.inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                    this.mCheckBox = checkBox;
                    LinearLayout linearLayout2 = this.mContent;
                    if (linearLayout2 != null) {
                        linearLayout2.addView(checkBox, -1);
                    } else {
                        addView(checkBox, -1);
                    }
                }
                compoundButton = this.mCheckBox;
                view = this.mRadioButton;
            }
            if (isCheckable) {
                compoundButton.setChecked(this.mItemData.isChecked());
                if (compoundButton.getVisibility() != 0) {
                    compoundButton.setVisibility(0);
                }
                if (view != null && view.getVisibility() != 8) {
                    view.setVisibility(8);
                }
            } else {
                CheckBox checkBox2 = this.mCheckBox;
                if (checkBox2 != null) {
                    checkBox2.setVisibility(8);
                }
                RadioButton radioButton2 = this.mRadioButton;
                if (radioButton2 != null) {
                    radioButton2.setVisibility(8);
                }
            }
        }
        if (menuBuilder.isShortcutsVisible()) {
            if (menuBuilder.isQwertyMode()) {
                c3 = menuItemImpl.mShortcutAlphabeticChar;
            } else {
                c3 = menuItemImpl.mShortcutNumericChar;
            }
            if (c3 != 0) {
                z = true;
                menuBuilder.isQwertyMode();
                if (z) {
                    MenuItemImpl menuItemImpl2 = this.mItemData;
                    MenuBuilder menuBuilder2 = menuItemImpl2.mMenu;
                    if (menuBuilder2.isShortcutsVisible()) {
                        if (menuBuilder2.isQwertyMode()) {
                            c2 = menuItemImpl2.mShortcutAlphabeticChar;
                        } else {
                            c2 = menuItemImpl2.mShortcutNumericChar;
                        }
                        if (c2 != 0) {
                            z3 = true;
                            if (z3) {
                                i2 = 0;
                                if (i2 == 0) {
                                    TextView textView = this.mShortcutView;
                                    MenuItemImpl menuItemImpl3 = this.mItemData;
                                    MenuBuilder menuBuilder3 = menuItemImpl3.mMenu;
                                    Context context = menuBuilder3.mContext;
                                    if (menuBuilder3.isQwertyMode()) {
                                        c = menuItemImpl3.mShortcutAlphabeticChar;
                                    } else {
                                        c = menuItemImpl3.mShortcutNumericChar;
                                    }
                                    if (c == 0) {
                                        sb = "";
                                    } else {
                                        Resources resources = context.getResources();
                                        StringBuilder sb2 = new StringBuilder();
                                        if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                            sb2.append(resources.getString(R.string.abc_prepend_shortcut_label));
                                        }
                                        if (menuBuilder3.isQwertyMode()) {
                                            i3 = menuItemImpl3.mShortcutAlphabeticModifiers;
                                        } else {
                                            i3 = menuItemImpl3.mShortcutNumericModifiers;
                                        }
                                        MenuItemImpl.appendModifier(sb2, i3, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label));
                                        MenuItemImpl.appendModifier(sb2, i3, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label));
                                        MenuItemImpl.appendModifier(sb2, i3, 2, resources.getString(R.string.abc_menu_alt_shortcut_label));
                                        MenuItemImpl.appendModifier(sb2, i3, 1, resources.getString(R.string.abc_menu_shift_shortcut_label));
                                        MenuItemImpl.appendModifier(sb2, i3, 4, resources.getString(R.string.abc_menu_sym_shortcut_label));
                                        MenuItemImpl.appendModifier(sb2, i3, 8, resources.getString(R.string.abc_menu_function_shortcut_label));
                                        if (c != '\b') {
                                            if (c != '\n') {
                                                if (c != ' ') {
                                                    sb2.append(c);
                                                } else {
                                                    sb2.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                                                }
                                            } else {
                                                sb2.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                                            }
                                        } else {
                                            sb2.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                                        }
                                        sb = sb2.toString();
                                    }
                                    textView.setText(sb);
                                }
                                if (this.mShortcutView.getVisibility() != i2) {
                                    this.mShortcutView.setVisibility(i2);
                                }
                                icon = menuItemImpl.getIcon();
                                MenuBuilder menuBuilder4 = this.mItemData.mMenu;
                                z2 = this.mForceShowIcon;
                                if ((!z2 || this.mPreserveIconSpacing) && ((imageView = this.mIconView) != null || icon != null || this.mPreserveIconSpacing)) {
                                    if (imageView == null) {
                                        if (this.mInflater == null) {
                                            this.mInflater = LayoutInflater.from(getContext());
                                        }
                                        ImageView imageView3 = (ImageView) this.mInflater.inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                                        this.mIconView = imageView3;
                                        LinearLayout linearLayout3 = this.mContent;
                                        if (linearLayout3 != null) {
                                            linearLayout3.addView(imageView3, 0);
                                        } else {
                                            addView(imageView3, 0);
                                        }
                                    }
                                    if (icon != null && !this.mPreserveIconSpacing) {
                                        this.mIconView.setVisibility(8);
                                    } else {
                                        ImageView imageView4 = this.mIconView;
                                        if (!z2) {
                                            icon = null;
                                        }
                                        imageView4.setImageDrawable(icon);
                                        if (this.mIconView.getVisibility() != 0) {
                                            this.mIconView.setVisibility(0);
                                        }
                                    }
                                }
                                setEnabled(menuItemImpl.isEnabled());
                                boolean hasSubMenu = menuItemImpl.hasSubMenu();
                                imageView2 = this.mSubMenuArrowView;
                                if (imageView2 != null) {
                                    if (hasSubMenu) {
                                        i4 = 0;
                                    }
                                    imageView2.setVisibility(i4);
                                }
                                setContentDescription(menuItemImpl.mContentDescription);
                            }
                        }
                    }
                    z3 = false;
                    if (z3) {
                    }
                }
                i2 = 8;
                if (i2 == 0) {
                }
                if (this.mShortcutView.getVisibility() != i2) {
                }
                icon = menuItemImpl.getIcon();
                MenuBuilder menuBuilder42 = this.mItemData.mMenu;
                z2 = this.mForceShowIcon;
                if (!z2) {
                }
                if (imageView == null) {
                }
                if (icon != null) {
                }
                ImageView imageView42 = this.mIconView;
                if (!z2) {
                }
                imageView42.setImageDrawable(icon);
                if (this.mIconView.getVisibility() != 0) {
                }
                setEnabled(menuItemImpl.isEnabled());
                boolean hasSubMenu2 = menuItemImpl.hasSubMenu();
                imageView2 = this.mSubMenuArrowView;
                if (imageView2 != null) {
                }
                setContentDescription(menuItemImpl.mContentDescription);
            }
        }
        z = false;
        menuBuilder.isQwertyMode();
        if (z) {
        }
        i2 = 8;
        if (i2 == 0) {
        }
        if (this.mShortcutView.getVisibility() != i2) {
        }
        icon = menuItemImpl.getIcon();
        MenuBuilder menuBuilder422 = this.mItemData.mMenu;
        z2 = this.mForceShowIcon;
        if (!z2) {
        }
        if (imageView == null) {
        }
        if (icon != null) {
        }
        ImageView imageView422 = this.mIconView;
        if (!z2) {
        }
        imageView422.setImageDrawable(icon);
        if (this.mIconView.getVisibility() != 0) {
        }
        setEnabled(menuItemImpl.isEnabled());
        boolean hasSubMenu22 = menuItemImpl.hasSubMenu();
        imageView2 = this.mSubMenuArrowView;
        if (imageView2 != null) {
        }
        setContentDescription(menuItemImpl.mContentDescription);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        ViewCompat.Api16Impl.setBackground(this, this.mBackground);
        TextView textView = (TextView) findViewById(R.id.title);
        this.mTitleView = textView;
        int i = this.mTextAppearance;
        if (i != -1) {
            textView.setTextAppearance(this.mTextAppearanceContext, i);
        }
        this.mShortcutView = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.mSubMenuArrowView = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.mSubMenuArrow);
        }
        this.mGroupDivider = (ImageView) findViewById(R.id.group_divider);
        this.mContent = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.mIconView != null && this.mPreserveIconSpacing) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.mIconView.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }
}
