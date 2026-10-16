package com.google.android.material.datepicker;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.ScrollView;
import android.widget.Scroller;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.provider.CallbackWithHandler$2;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat$Api15Impl;
import androidx.core.widget.NestedScrollView;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.emoji2.text.MetadataRepo;
import androidx.fragment.app.Fragment;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroupAdapter;
import androidx.preference.PreferenceRecyclerViewAccessibilityDelegate;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper$1;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.IndicatorViewController;
import com.google.android.material.textfield.StartCompoundLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.portal.wg.lite.R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class MaterialCalendar extends PickerFragment {
    public CalendarConstraints calendarConstraints;
    public int calendarSelector;
    public CalendarStyle calendarStyle;
    public Month current;
    public View dayFrame;
    public View monthNext;
    public View monthPrev;
    public RecyclerView recyclerView;
    public int themeResId;
    public View yearFrame;
    public RecyclerView yearSelector;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 extends AccessibilityDelegateCompat {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            boolean z;
            switch (this.$r8$classId) {
                case 1:
                    super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                    NestedScrollView nestedScrollView = (NestedScrollView) view;
                    accessibilityEvent.setClassName(ScrollView.class.getName());
                    if (nestedScrollView.getScrollRange() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    accessibilityEvent.setScrollable(z);
                    accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
                    accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
                    AccessibilityRecordCompat$Api15Impl.setMaxScrollX(accessibilityEvent, nestedScrollView.getScrollX());
                    AccessibilityRecordCompat$Api15Impl.setMaxScrollY(accessibilityEvent, nestedScrollView.getScrollRange());
                    return;
                default:
                    super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                    return;
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            int scrollRange;
            switch (this.$r8$classId) {
                case 0:
                    AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.mInfo;
                    this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    accessibilityNodeInfo.setCollectionInfo(null);
                    return;
                case 1:
                    AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfoCompat.mInfo;
                    this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                    NestedScrollView nestedScrollView = (NestedScrollView) view;
                    accessibilityNodeInfo2.setClassName(ScrollView.class.getName());
                    if (nestedScrollView.isEnabled() && (scrollRange = nestedScrollView.getScrollRange()) > 0) {
                        accessibilityNodeInfo2.setScrollable(true);
                        if (nestedScrollView.getScrollY() > 0) {
                            accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
                            accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_UP);
                        }
                        if (nestedScrollView.getScrollY() < scrollRange) {
                            accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
                            accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_DOWN);
                            return;
                        }
                        return;
                    }
                    return;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    AccessibilityNodeInfo accessibilityNodeInfo3 = accessibilityNodeInfoCompat.mInfo;
                    this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo3);
                    accessibilityNodeInfo3.setScrollable(false);
                    return;
                default:
                    AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfoCompat.mInfo;
                    this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo4);
                    accessibilityNodeInfo4.setCollectionInfo(null);
                    return;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
        
            if (r6 != 16908346) goto L32;
         */
        @Override // androidx.core.view.AccessibilityDelegateCompat
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            switch (this.$r8$classId) {
                case 1:
                    if (super.performAccessibilityAction(view, i, bundle)) {
                        return true;
                    }
                    NestedScrollView nestedScrollView = (NestedScrollView) view;
                    if (nestedScrollView.isEnabled()) {
                        int height = nestedScrollView.getHeight();
                        Rect rect = new Rect();
                        if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                            height = rect.height();
                        }
                        if (i != 4096) {
                            if (i != 8192 && i != 16908344) {
                                break;
                            } else {
                                int max = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                                if (max != nestedScrollView.getScrollY()) {
                                    nestedScrollView.smoothScrollBy(0 - nestedScrollView.getScrollX(), max - nestedScrollView.getScrollY(), true);
                                    return true;
                                }
                            }
                        }
                        int min = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                        if (min != nestedScrollView.getScrollY()) {
                            nestedScrollView.smoothScrollBy(0 - nestedScrollView.getScrollX(), min - nestedScrollView.getScrollY(), true);
                            return true;
                        }
                    }
                    return false;
                default:
                    return super.performAccessibilityAction(view, i, bundle);
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$5, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass5 extends RecyclerView.ItemDecoration {
        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void onDraw(Canvas canvas, RecyclerView recyclerView) {
            if ((recyclerView.mAdapter instanceof YearGridAdapter) && (recyclerView.mLayout instanceof GridLayoutManager)) {
                throw null;
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$6, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass6 extends AccessibilityDelegateCompat {
        public final /* synthetic */ int $r8$classId;
        public final Object this$0;

        public /* synthetic */ AnonymousClass6(int i, Object obj) {
            this.$r8$classId = i;
            this.this$0 = obj;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            switch (this.$r8$classId) {
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                    accessibilityEvent.setChecked(((CheckableImageButton) this.this$0).checked);
                    return;
                default:
                    super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                    return;
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            String string;
            int i;
            RecyclerView recyclerView;
            int i2;
            CharSequence charSequence;
            CharSequence charSequence2;
            CharSequence charSequence3;
            CharSequence charSequence4;
            String str;
            int i3;
            AppCompatTextView appCompatTextView;
            int i4 = this.$r8$classId;
            boolean z = false;
            Object obj = this.this$0;
            View.AccessibilityDelegate accessibilityDelegate = this.mOriginalDelegate;
            switch (i4) {
                case 0:
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.mInfo);
                    MaterialCalendar materialCalendar = (MaterialCalendar) obj;
                    if (materialCalendar.dayFrame.getVisibility() == 0) {
                        string = materialCalendar.getString(R.string.mtrl_picker_toggle_to_year_selection);
                    } else {
                        string = materialCalendar.getString(R.string.mtrl_picker_toggle_to_day_selection);
                    }
                    accessibilityNodeInfoCompat.setHintText(string);
                    return;
                case 1:
                    PreferenceRecyclerViewAccessibilityDelegate preferenceRecyclerViewAccessibilityDelegate = (PreferenceRecyclerViewAccessibilityDelegate) obj;
                    preferenceRecyclerViewAccessibilityDelegate.mDefaultItemDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                    RecyclerView recyclerView2 = preferenceRecyclerViewAccessibilityDelegate.mRecyclerView;
                    recyclerView2.getClass();
                    RecyclerView.ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
                    if (childViewHolderInt != null && (recyclerView = childViewHolderInt.mOwnerRecyclerView) != null) {
                        i = recyclerView.getAdapterPositionFor(childViewHolderInt);
                    } else {
                        i = -1;
                    }
                    ActionMode actionMode = recyclerView2.mAdapter;
                    if (actionMode instanceof PreferenceGroupAdapter) {
                        ((PreferenceGroupAdapter) actionMode).getItem(i);
                        return;
                    }
                    return;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.mInfo;
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    if (((BottomSheetDialog) obj).cancelable) {
                        accessibilityNodeInfoCompat.addAction(1048576);
                        accessibilityNodeInfo.setDismissable(true);
                        return;
                    } else {
                        accessibilityNodeInfo.setDismissable(false);
                        return;
                    }
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.mInfo);
                    MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                    int i5 = MaterialButtonToggleGroup.$r8$clinit;
                    if (view instanceof MaterialButton) {
                        int i6 = 0;
                        for (int i7 = 0; i7 < materialButtonToggleGroup.getChildCount(); i7++) {
                            if (materialButtonToggleGroup.getChildAt(i7) == view) {
                                i2 = i6;
                                accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 1, i2, 1, ((MaterialButton) view).checked));
                                return;
                            } else {
                                if ((materialButtonToggleGroup.getChildAt(i7) instanceof MaterialButton) && materialButtonToggleGroup.isChildVisible(i7)) {
                                    i6++;
                                }
                            }
                        }
                    }
                    i2 = -1;
                    accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 1, i2, 1, ((MaterialButton) view).checked));
                    return;
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfoCompat.mInfo;
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                    CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                    accessibilityNodeInfo2.setCheckable(checkableImageButton.checkable);
                    accessibilityNodeInfo2.setChecked(checkableImageButton.checked);
                    return;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    AccessibilityNodeInfo accessibilityNodeInfo3 = accessibilityNodeInfoCompat.mInfo;
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo3);
                    accessibilityNodeInfo3.setCheckable(((NavigationMenuItemView) obj).checkable);
                    return;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfoCompat.mInfo;
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo4);
                    accessibilityNodeInfoCompat.addAction(1048576);
                    accessibilityNodeInfo4.setDismissable(true);
                    return;
                default:
                    AccessibilityNodeInfo accessibilityNodeInfo5 = accessibilityNodeInfoCompat.mInfo;
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo5);
                    TextInputLayout textInputLayout = (TextInputLayout) obj;
                    EditText editText = textInputLayout.editText;
                    IndicatorViewController indicatorViewController = textInputLayout.indicatorViewController;
                    CharSequence charSequence5 = null;
                    if (editText != null) {
                        charSequence = editText.getText();
                    } else {
                        charSequence = null;
                    }
                    if (textInputLayout.hintEnabled) {
                        charSequence2 = textInputLayout.hint;
                    } else {
                        charSequence2 = null;
                    }
                    if (indicatorViewController.errorEnabled) {
                        charSequence3 = indicatorViewController.errorText;
                    } else {
                        charSequence3 = null;
                    }
                    if (textInputLayout.placeholderEnabled) {
                        charSequence4 = textInputLayout.placeholderText;
                    } else {
                        charSequence4 = null;
                    }
                    int i8 = textInputLayout.counterMaxLength;
                    if (textInputLayout.counterEnabled && textInputLayout.counterOverflowed && (appCompatTextView = textInputLayout.counterView) != null) {
                        charSequence5 = appCompatTextView.getContentDescription();
                    }
                    boolean isEmpty = TextUtils.isEmpty(charSequence);
                    boolean isEmpty2 = TextUtils.isEmpty(charSequence2);
                    boolean z2 = textInputLayout.hintExpanded;
                    boolean isEmpty3 = TextUtils.isEmpty(charSequence3);
                    if (!isEmpty3 || !TextUtils.isEmpty(charSequence5)) {
                        z = true;
                    }
                    if (!isEmpty2) {
                        str = charSequence2.toString();
                    } else {
                        str = "";
                    }
                    StartCompoundLayout startCompoundLayout = textInputLayout.startLayout;
                    AppCompatTextView appCompatTextView2 = startCompoundLayout.prefixTextView;
                    if (appCompatTextView2.getVisibility() == 0) {
                        accessibilityNodeInfo5.setLabelFor(appCompatTextView2);
                        accessibilityNodeInfo5.setTraversalAfter(appCompatTextView2);
                    } else {
                        accessibilityNodeInfo5.setTraversalAfter(startCompoundLayout.startIconView);
                    }
                    if (!isEmpty) {
                        accessibilityNodeInfoCompat.setText(charSequence);
                    } else if (!TextUtils.isEmpty(str)) {
                        accessibilityNodeInfoCompat.setText(str);
                        if (!z2 && charSequence4 != null) {
                            accessibilityNodeInfoCompat.setText(str + ", " + ((Object) charSequence4));
                        }
                    } else if (charSequence4 != null) {
                        accessibilityNodeInfoCompat.setText(charSequence4);
                    }
                    if (!TextUtils.isEmpty(str)) {
                        if (Build.VERSION.SDK_INT >= 26) {
                            accessibilityNodeInfoCompat.setHintText(str);
                        } else {
                            if (!isEmpty) {
                                str = ((Object) charSequence) + ", " + str;
                            }
                            accessibilityNodeInfoCompat.setText(str);
                        }
                        accessibilityNodeInfoCompat.setShowingHintText(isEmpty);
                    }
                    if (charSequence != null && charSequence.length() == i8) {
                        i3 = i8;
                    } else {
                        i3 = -1;
                    }
                    accessibilityNodeInfo5.setMaxTextLength(i3);
                    if (z) {
                        if (isEmpty3) {
                            charSequence3 = charSequence5;
                        }
                        accessibilityNodeInfo5.setError(charSequence3);
                    }
                    AppCompatTextView appCompatTextView3 = indicatorViewController.helperTextView;
                    if (appCompatTextView3 != null) {
                        accessibilityNodeInfo5.setLabelFor(appCompatTextView3);
                    }
                    textInputLayout.endLayout.getEndIconDelegate().onInitializeAccessibilityNodeInfo(accessibilityNodeInfoCompat);
                    return;
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            switch (this.$r8$classId) {
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                    ((TextInputLayout) this.this$0).endLayout.getEndIconDelegate().onPopulateAccessibilityEvent(accessibilityEvent);
                    return;
                default:
                    super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                    return;
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            switch (this.$r8$classId) {
                case 1:
                    return ((PreferenceRecyclerViewAccessibilityDelegate) this.this$0).mDefaultItemDelegate.performAccessibilityAction(view, i, bundle);
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    if (i == 1048576) {
                        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) this.this$0;
                        if (bottomSheetDialog.cancelable) {
                            bottomSheetDialog.cancel();
                            return true;
                        }
                    }
                    return super.performAccessibilityAction(view, i, bundle);
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (i == 1048576) {
                        ((Snackbar) ((BaseTransientBottomBar) this.this$0)).dispatchDismiss(3);
                        return true;
                    }
                    return super.performAccessibilityAction(view, i, bundle);
                default:
                    return super.performAccessibilityAction(view, i, bundle);
            }
        }

        public AnonymousClass6(TextInputLayout textInputLayout) {
            this.$r8$classId = 7;
            this.this$0 = textInputLayout;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = this.mArguments;
        }
        this.themeResId = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("GRID_SELECTOR_KEY") == null) {
            this.calendarConstraints = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
            if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") == null) {
                this.current = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
                return;
            }
            throw new ClassCastException();
        }
        throw new ClassCastException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Object, androidx.recyclerview.widget.RecyclerView$ItemDecoration] */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        final int i2;
        DaysOfWeekAdapter daysOfWeekAdapter;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.themeResId);
        this.calendarStyle = new CalendarStyle(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month month = this.calendarConstraints.start;
        if (MaterialDatePicker.readMaterialCalendarStyleBoolean(contextThemeWrapper, android.R.attr.windowFullscreen)) {
            i = R.layout.mtrl_calendar_vertical;
            i2 = 1;
        } else {
            i = R.layout.mtrl_calendar_horizontal;
            i2 = 0;
        }
        View inflate = cloneInContext.inflate(i, viewGroup, false);
        Resources resources = requireContext().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_days_of_week_height);
        int i3 = MonthAdapter.MAXIMUM_WEEKS;
        inflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_vertical_padding) * (i3 - 1)) + (resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * i3) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) inflate.findViewById(R.id.mtrl_calendar_days_of_week);
        ViewCompat.setAccessibilityDelegate(gridView, new AnonymousClass1(0));
        int i4 = this.calendarConstraints.firstDayOfWeek;
        if (i4 > 0) {
            daysOfWeekAdapter = new DaysOfWeekAdapter(i4);
        } else {
            daysOfWeekAdapter = new DaysOfWeekAdapter();
        }
        gridView.setAdapter((ListAdapter) daysOfWeekAdapter);
        gridView.setNumColumns(month.daysInWeek);
        gridView.setEnabled(false);
        this.recyclerView = (RecyclerView) inflate.findViewById(R.id.mtrl_calendar_months);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(i2) { // from class: com.google.android.material.datepicker.MaterialCalendar.2
            @Override // androidx.recyclerview.widget.LinearLayoutManager
            public final void calculateExtraLayoutSpace(RecyclerView.State state, int[] iArr) {
                int i5 = i2;
                MaterialCalendar materialCalendar = MaterialCalendar.this;
                if (i5 == 0) {
                    iArr[0] = materialCalendar.recyclerView.getWidth();
                    iArr[1] = materialCalendar.recyclerView.getWidth();
                } else {
                    iArr[0] = materialCalendar.recyclerView.getHeight();
                    iArr[1] = materialCalendar.recyclerView.getHeight();
                }
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void smoothScrollToPosition(RecyclerView recyclerView, int i5) {
                CarouselLayoutManager.AnonymousClass1 anonymousClass1 = new CarouselLayoutManager.AnonymousClass1(recyclerView.getContext());
                anonymousClass1.mTargetPosition = i5;
                startSmoothScroll(anonymousClass1);
            }
        });
        this.recyclerView.setTag("MONTHS_VIEW_GROUP_TAG");
        final MonthsPagerAdapter monthsPagerAdapter = new MonthsPagerAdapter(contextThemeWrapper, this.calendarConstraints, new Fragment.AnonymousClass7(26, this));
        this.recyclerView.setAdapter(monthsPagerAdapter);
        int integer = contextThemeWrapper.getResources().getInteger(R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
        this.yearSelector = recyclerView;
        if (recyclerView != null) {
            recyclerView.mHasFixedSize = true;
            recyclerView.setLayoutManager(new GridLayoutManager(integer));
            this.yearSelector.setAdapter(new YearGridAdapter(this));
            RecyclerView recyclerView2 = this.yearSelector;
            ?? obj = new Object();
            UtcDates.getUtcCalendarOf(null);
            UtcDates.getUtcCalendarOf(null);
            recyclerView2.addItemDecoration(obj);
        }
        if (inflate.findViewById(R.id.month_navigation_fragment_toggle) != null) {
            final MaterialButton materialButton = (MaterialButton) inflate.findViewById(R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            ViewCompat.setAccessibilityDelegate(materialButton, new AnonymousClass6(0, this));
            View findViewById = inflate.findViewById(R.id.month_navigation_previous);
            this.monthPrev = findViewById;
            findViewById.setTag("NAVIGATION_PREV_TAG");
            View findViewById2 = inflate.findViewById(R.id.month_navigation_next);
            this.monthNext = findViewById2;
            findViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.yearFrame = inflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
            this.dayFrame = inflate.findViewById(R.id.mtrl_calendar_day_selector_frame);
            setSelector$1(1);
            materialButton.setText(this.current.getLongName());
            this.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.google.android.material.datepicker.MaterialCalendar.7
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView3, int i5) {
                    if (i5 == 0) {
                        recyclerView3.announceForAccessibility(materialButton.getText());
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView3, int i5, int i6) {
                    int findLastVisibleItemPosition;
                    CalendarConstraints calendarConstraints = monthsPagerAdapter.calendarConstraints;
                    MaterialCalendar materialCalendar = MaterialCalendar.this;
                    if (i5 < 0) {
                        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) materialCalendar.recyclerView.mLayout;
                        View findOneVisibleChild = linearLayoutManager.findOneVisibleChild(0, linearLayoutManager.getChildCount(), false);
                        if (findOneVisibleChild == null) {
                            findLastVisibleItemPosition = -1;
                        } else {
                            findLastVisibleItemPosition = RecyclerView.LayoutManager.getPosition(findOneVisibleChild);
                        }
                    } else {
                        findLastVisibleItemPosition = ((LinearLayoutManager) materialCalendar.recyclerView.mLayout).findLastVisibleItemPosition();
                    }
                    Calendar dayCopy = UtcDates.getDayCopy(calendarConstraints.start.firstOfMonth);
                    dayCopy.add(2, findLastVisibleItemPosition);
                    materialCalendar.current = new Month(dayCopy);
                    Calendar dayCopy2 = UtcDates.getDayCopy(calendarConstraints.start.firstOfMonth);
                    dayCopy2.add(2, findLastVisibleItemPosition);
                    dayCopy2.set(5, 1);
                    Calendar dayCopy3 = UtcDates.getDayCopy(dayCopy2);
                    dayCopy3.get(2);
                    dayCopy3.get(1);
                    dayCopy3.getMaximum(7);
                    dayCopy3.getActualMaximum(5);
                    dayCopy3.getTimeInMillis();
                    long timeInMillis = dayCopy3.getTimeInMillis();
                    Locale locale = Locale.getDefault();
                    AtomicReference atomicReference = UtcDates.timeSourceRef;
                    DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
                    instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
                    instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
                    materialButton.setText(instanceForSkeleton.format(new Date(timeInMillis)));
                }
            });
            materialButton.setOnClickListener(new Preference.AnonymousClass1(6, this));
            final int i5 = 0;
            this.monthNext.setOnClickListener(new View.OnClickListener(this) { // from class: com.google.android.material.datepicker.MaterialCalendar.9
                public final /* synthetic */ MaterialCalendar this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int position;
                    switch (i5) {
                        case 0:
                            MaterialCalendar materialCalendar = this.this$0;
                            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) materialCalendar.recyclerView.mLayout;
                            View findOneVisibleChild = linearLayoutManager.findOneVisibleChild(0, linearLayoutManager.getChildCount(), false);
                            if (findOneVisibleChild == null) {
                                position = -1;
                            } else {
                                position = RecyclerView.LayoutManager.getPosition(findOneVisibleChild);
                            }
                            int i6 = position + 1;
                            if (i6 < materialCalendar.recyclerView.mAdapter.getItemCount()) {
                                Calendar dayCopy = UtcDates.getDayCopy(monthsPagerAdapter.calendarConstraints.start.firstOfMonth);
                                dayCopy.add(2, i6);
                                materialCalendar.setCurrentMonth(new Month(dayCopy));
                                return;
                            }
                            return;
                        default:
                            MaterialCalendar materialCalendar2 = this.this$0;
                            int findLastVisibleItemPosition = ((LinearLayoutManager) materialCalendar2.recyclerView.mLayout).findLastVisibleItemPosition() - 1;
                            if (findLastVisibleItemPosition >= 0) {
                                Calendar dayCopy2 = UtcDates.getDayCopy(monthsPagerAdapter.calendarConstraints.start.firstOfMonth);
                                dayCopy2.add(2, findLastVisibleItemPosition);
                                materialCalendar2.setCurrentMonth(new Month(dayCopy2));
                                return;
                            }
                            return;
                    }
                }
            });
            final int i6 = 1;
            this.monthPrev.setOnClickListener(new View.OnClickListener(this) { // from class: com.google.android.material.datepicker.MaterialCalendar.9
                public final /* synthetic */ MaterialCalendar this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int position;
                    switch (i6) {
                        case 0:
                            MaterialCalendar materialCalendar = this.this$0;
                            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) materialCalendar.recyclerView.mLayout;
                            View findOneVisibleChild = linearLayoutManager.findOneVisibleChild(0, linearLayoutManager.getChildCount(), false);
                            if (findOneVisibleChild == null) {
                                position = -1;
                            } else {
                                position = RecyclerView.LayoutManager.getPosition(findOneVisibleChild);
                            }
                            int i62 = position + 1;
                            if (i62 < materialCalendar.recyclerView.mAdapter.getItemCount()) {
                                Calendar dayCopy = UtcDates.getDayCopy(monthsPagerAdapter.calendarConstraints.start.firstOfMonth);
                                dayCopy.add(2, i62);
                                materialCalendar.setCurrentMonth(new Month(dayCopy));
                                return;
                            }
                            return;
                        default:
                            MaterialCalendar materialCalendar2 = this.this$0;
                            int findLastVisibleItemPosition = ((LinearLayoutManager) materialCalendar2.recyclerView.mLayout).findLastVisibleItemPosition() - 1;
                            if (findLastVisibleItemPosition >= 0) {
                                Calendar dayCopy2 = UtcDates.getDayCopy(monthsPagerAdapter.calendarConstraints.start.firstOfMonth);
                                dayCopy2.add(2, findLastVisibleItemPosition);
                                materialCalendar2.setCurrentMonth(new Month(dayCopy2));
                                return;
                            }
                            return;
                    }
                }
            });
        }
        if (!MaterialDatePicker.readMaterialCalendarStyleBoolean(contextThemeWrapper, android.R.attr.windowFullscreen)) {
            MetadataRepo metadataRepo = new MetadataRepo(6);
            RecyclerView recyclerView3 = this.recyclerView;
            SnapHelper$1 snapHelper$1 = (SnapHelper$1) metadataRepo.mEmojiCharArray;
            RecyclerView recyclerView4 = (RecyclerView) metadataRepo.mMetadataList;
            if (recyclerView4 != recyclerView3) {
                if (recyclerView4 != null) {
                    ArrayList arrayList = recyclerView4.mScrollListeners;
                    if (arrayList != null) {
                        arrayList.remove(snapHelper$1);
                    }
                    ((RecyclerView) metadataRepo.mMetadataList).mOnFlingListener = null;
                }
                metadataRepo.mMetadataList = recyclerView3;
                if (recyclerView3 != null) {
                    if (recyclerView3.mOnFlingListener == null) {
                        recyclerView3.addOnScrollListener(snapHelper$1);
                        ((RecyclerView) metadataRepo.mMetadataList).mOnFlingListener = metadataRepo;
                        new Scroller(((RecyclerView) metadataRepo.mMetadataList).getContext(), new DecelerateInterpolator());
                        metadataRepo.snapToTargetExistingView();
                    } else {
                        throw new IllegalStateException("An instance of OnFlingListener already set.");
                    }
                }
            }
        }
        this.recyclerView.scrollToPosition(monthsPagerAdapter.calendarConstraints.start.monthsUntil(this.current));
        ViewCompat.setAccessibilityDelegate(this.recyclerView, new AnonymousClass1(2));
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.themeResId);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.calendarConstraints);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.current);
    }

    public final void setCurrentMonth(Month month) {
        boolean z;
        MonthsPagerAdapter monthsPagerAdapter = (MonthsPagerAdapter) this.recyclerView.mAdapter;
        int monthsUntil = monthsPagerAdapter.calendarConstraints.start.monthsUntil(month);
        int monthsUntil2 = monthsUntil - monthsPagerAdapter.calendarConstraints.start.monthsUntil(this.current);
        boolean z2 = false;
        if (Math.abs(monthsUntil2) > 3) {
            z = true;
        } else {
            z = false;
        }
        if (monthsUntil2 > 0) {
            z2 = true;
        }
        this.current = month;
        if (z && z2) {
            this.recyclerView.scrollToPosition(monthsUntil - 3);
            this.recyclerView.post(new CallbackWithHandler$2(monthsUntil, 2, this));
        } else if (z) {
            this.recyclerView.scrollToPosition(monthsUntil + 3);
            this.recyclerView.post(new CallbackWithHandler$2(monthsUntil, 2, this));
        } else {
            this.recyclerView.post(new CallbackWithHandler$2(monthsUntil, 2, this));
        }
    }

    public final void setSelector$1(int i) {
        this.calendarSelector = i;
        if (i == 2) {
            RecyclerView recyclerView = this.yearSelector;
            recyclerView.mLayout.scrollToPosition(this.current.year - ((YearGridAdapter) recyclerView.mAdapter).materialCalendar.calendarConstraints.start.year);
            this.yearFrame.setVisibility(0);
            this.dayFrame.setVisibility(8);
            this.monthPrev.setVisibility(8);
            this.monthNext.setVisibility(8);
            return;
        }
        if (i == 1) {
            this.yearFrame.setVisibility(8);
            this.dayFrame.setVisibility(0);
            this.monthPrev.setVisibility(0);
            this.monthNext.setVisibility(0);
            setCurrentMonth(this.current);
        }
    }
}
