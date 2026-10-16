package androidx.preference;

import android.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.AppCompatDelegateImpl;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.collection.internal.Lock;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.CamUtils;
import androidx.core.os.BundleKt;
import androidx.core.view.ViewCompat;
import androidx.databinding.ViewDataBinding;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentManager$3;
import androidx.fragment.app.FragmentManager$LaunchedFragmentInfo;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.fragment.app.FragmentState;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.LiveData$1;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.datepicker.MaterialCalendar;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.BootShutdownReceiver$onReceive$1;
import com.portal.wg.lite.QuickTileService$$ExternalSyntheticLambda0;
import com.portal.wg.lite.activity.SettingsActivity;
import com.portal.wg.lite.activity.SettingsActivity$SettingsFragment$$ExternalSyntheticLambda0;
import com.portal.wg.lite.generated.callback.OnClickListener$Listener;
import com.portal.wg.lite.preference.PreferencesPreferenceDataStore$getBoolean$1;
import com.portal.wg.lite.preference.PreferencesPreferenceDataStore$getString$1;
import com.portal.wg.lite.preference.PreferencesPreferenceDataStore$getStringSet$1;
import com.portal.wg.lite.service.VpnNotificationService;
import com.portal.wg.lite.service.VpnNotificationService$handleResume$1;
import com.portal.wg.lite.util.QrCodeFromFileScanner;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class Preference implements Comparable {
    public final boolean mAllowDividerAbove;
    public final boolean mAllowDividerBelow;
    public boolean mBaseMethodCalled;
    public final AnonymousClass1 mClickListener;
    public final Context mContext;
    public final boolean mCopyingEnabled;
    public final Object mDefaultValue;
    public final String mDependencyKey;
    public boolean mDependencyMet;
    public ArrayList mDependents;
    public boolean mEnabled;
    public Bundle mExtras;
    public final String mFragment;
    public boolean mHasId;
    public final boolean mHasSingleLineTitleAttr;
    public Drawable mIcon;
    public int mIconResId;
    public final boolean mIconSpaceReserved;
    public long mId;
    public Intent mIntent;
    public final String mKey;
    public int mLayoutResId;
    public PreferenceGroupAdapter mListener;
    public SettingsActivity$SettingsFragment$$ExternalSyntheticLambda0 mOnChangeListener;
    public OnPreferenceClickListener mOnClickListener;
    public OnPreferenceCopyListener mOnCopyListener;
    public int mOrder;
    public boolean mParentDependencyMet;
    public PreferenceGroup mParentGroup;
    public final boolean mPersistent;
    public PreferenceManager mPreferenceManager;
    public final boolean mSelectable;
    public final boolean mShouldDisableView;
    public final boolean mSingleLineTitle;
    public CharSequence mSummary;
    public Lock mSummaryProvider;
    public CharSequence mTitle;
    public boolean mVisible;
    public final int mWidgetLayoutResId;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.preference.Preference$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public final Object this$0;

        public /* synthetic */ AnonymousClass1(int i, Object obj) {
            this.$r8$classId = i;
            this.this$0 = obj;
        }

        /* JADX WARN: Type inference failed for: r6v28, types: [com.portal.wg.lite.generated.callback.OnClickListener$Listener, androidx.databinding.ViewDataBinding] */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Message message;
            Message message2;
            Message message3;
            Message message4;
            MenuItemImpl menuItemImpl;
            switch (this.$r8$classId) {
                case 0:
                    ((Preference) this.this$0).performClick(view);
                    return;
                case 1:
                    AlertController alertController = (AlertController) this.this$0;
                    if (view == alertController.mButtonPositive && (message4 = alertController.mButtonPositiveMessage) != null) {
                        message = Message.obtain(message4);
                    } else if (view == alertController.mButtonNegative && (message3 = alertController.mButtonNegativeMessage) != null) {
                        message = Message.obtain(message3);
                    } else if (view == alertController.mButtonNeutral && (message2 = alertController.mButtonNeutralMessage) != null) {
                        message = Message.obtain(message2);
                    } else {
                        message = null;
                    }
                    if (message != null) {
                        message.sendToTarget();
                    }
                    alertController.mHandler.obtainMessage(1, alertController.mDialog).sendToTarget();
                    return;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    ((ActionMode) this.this$0).finish();
                    return;
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    SearchView searchView = (SearchView) this.this$0;
                    SearchView.SearchAutoComplete searchAutoComplete = searchView.mSearchSrcTextView;
                    if (view == searchView.mSearchButton) {
                        searchView.updateViewsVisibility(false);
                        searchAutoComplete.requestFocus();
                        searchAutoComplete.setImeVisibility(true);
                        return;
                    }
                    if (view == searchView.mCloseButton) {
                        if (TextUtils.isEmpty(searchAutoComplete.getText())) {
                            if (searchView.mIconifiedByDefault) {
                                searchView.clearFocus();
                                searchView.updateViewsVisibility(true);
                                return;
                            }
                            return;
                        }
                        searchAutoComplete.setText("");
                        searchAutoComplete.requestFocus();
                        searchAutoComplete.setImeVisibility(true);
                        return;
                    }
                    if (view == searchView.mGoButton) {
                        Editable text = searchAutoComplete.getText();
                        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
                            searchAutoComplete.setImeVisibility(false);
                            searchAutoComplete.dismissDropDown();
                            return;
                        }
                        return;
                    }
                    if (view != searchView.mVoiceButton && view == searchAutoComplete) {
                        searchView.forceSuggestionQuery();
                        return;
                    }
                    return;
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    Toolbar.ExpandedActionViewMenuPresenter expandedActionViewMenuPresenter = ((Toolbar) this.this$0).mExpandedMenuPresenter;
                    if (expandedActionViewMenuPresenter == null) {
                        menuItemImpl = null;
                    } else {
                        menuItemImpl = expandedActionViewMenuPresenter.mCurrentExpandedItem;
                    }
                    if (menuItemImpl != null) {
                        menuItemImpl.collapseActionView();
                        return;
                    }
                    return;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) this.this$0;
                    if (bottomSheetDialog.cancelable && bottomSheetDialog.isShowing()) {
                        if (!bottomSheetDialog.canceledOnTouchOutsideSet) {
                            TypedArray obtainStyledAttributes = bottomSheetDialog.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                            bottomSheetDialog.canceledOnTouchOutside = obtainStyledAttributes.getBoolean(0, true);
                            obtainStyledAttributes.recycle();
                            bottomSheetDialog.canceledOnTouchOutsideSet = true;
                        }
                        if (bottomSheetDialog.canceledOnTouchOutside) {
                            bottomSheetDialog.cancel();
                            return;
                        }
                        return;
                    }
                    return;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    MaterialCalendar materialCalendar = (MaterialCalendar) this.this$0;
                    int i = materialCalendar.calendarSelector;
                    if (i == 2) {
                        materialCalendar.setSelector$1(1);
                        return;
                    } else {
                        if (i == 1) {
                            materialCalendar.setSelector$1(2);
                            return;
                        }
                        return;
                    }
                default:
                    ((ViewDataBinding) this.this$0)._internalCallbackOnClick();
                    return;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(OnClickListener$Listener onClickListener$Listener) {
            this.$r8$classId = 7;
            this.this$0 = (ViewDataBinding) onClickListener$Listener;
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public class BaseSavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR = new FragmentState.AnonymousClass1(13);

        public BaseSavedState(Parcel parcel) {
            super(parcel);
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public interface OnPreferenceClickListener {
        void onPreferenceClick(Preference preference);
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class OnPreferenceCopyListener implements View.OnCreateContextMenuListener, MenuItem.OnMenuItemClickListener {
        public final Preference mPreference;

        public OnPreferenceCopyListener(Preference preference) {
            this.mPreference = preference;
        }

        @Override // android.view.View.OnCreateContextMenuListener
        public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            Preference preference = this.mPreference;
            CharSequence summary = preference.getSummary();
            if (preference.mCopyingEnabled && !TextUtils.isEmpty(summary)) {
                contextMenu.setHeaderTitle(summary);
                contextMenu.add(0, 0, 0, com.portal.wg.lite.R.string.copy).setOnMenuItemClickListener(this);
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public final boolean onMenuItemClick(MenuItem menuItem) {
            Preference preference = this.mPreference;
            ClipboardManager clipboardManager = (ClipboardManager) preference.mContext.getSystemService("clipboard");
            CharSequence summary = preference.getSummary();
            clipboardManager.setPrimaryClip(ClipData.newPlainText("Preference", summary));
            Context context = preference.mContext;
            Toast.makeText(context, context.getString(com.portal.wg.lite.R.string.preference_copied, summary), 0).show();
            return true;
        }
    }

    public Preference(Context context, AttributeSet attributeSet, int i) {
        this.mOrder = Integer.MAX_VALUE;
        this.mEnabled = true;
        this.mSelectable = true;
        this.mPersistent = true;
        this.mDependencyMet = true;
        this.mParentDependencyMet = true;
        this.mVisible = true;
        this.mAllowDividerAbove = true;
        this.mAllowDividerBelow = true;
        this.mSingleLineTitle = true;
        this.mShouldDisableView = true;
        this.mLayoutResId = com.portal.wg.lite.R.layout.preference;
        this.mClickListener = new AnonymousClass1(0, this);
        this.mContext = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Preference, i, 0);
        this.mIconResId = obtainStyledAttributes.getResourceId(23, obtainStyledAttributes.getResourceId(0, 0));
        String string = obtainStyledAttributes.getString(26);
        this.mKey = string == null ? obtainStyledAttributes.getString(6) : string;
        CharSequence text = obtainStyledAttributes.getText(34);
        this.mTitle = text == null ? obtainStyledAttributes.getText(4) : text;
        CharSequence text2 = obtainStyledAttributes.getText(33);
        this.mSummary = text2 == null ? obtainStyledAttributes.getText(7) : text2;
        this.mOrder = obtainStyledAttributes.getInt(28, obtainStyledAttributes.getInt(8, Integer.MAX_VALUE));
        String string2 = obtainStyledAttributes.getString(22);
        this.mFragment = string2 == null ? obtainStyledAttributes.getString(13) : string2;
        this.mLayoutResId = obtainStyledAttributes.getResourceId(27, obtainStyledAttributes.getResourceId(3, com.portal.wg.lite.R.layout.preference));
        this.mWidgetLayoutResId = obtainStyledAttributes.getResourceId(35, obtainStyledAttributes.getResourceId(9, 0));
        this.mEnabled = obtainStyledAttributes.getBoolean(21, obtainStyledAttributes.getBoolean(2, true));
        boolean z = obtainStyledAttributes.getBoolean(30, obtainStyledAttributes.getBoolean(5, true));
        this.mSelectable = z;
        this.mPersistent = obtainStyledAttributes.getBoolean(29, obtainStyledAttributes.getBoolean(1, true));
        String string3 = obtainStyledAttributes.getString(19);
        this.mDependencyKey = string3 == null ? obtainStyledAttributes.getString(10) : string3;
        this.mAllowDividerAbove = obtainStyledAttributes.getBoolean(16, obtainStyledAttributes.getBoolean(16, z));
        this.mAllowDividerBelow = obtainStyledAttributes.getBoolean(17, obtainStyledAttributes.getBoolean(17, z));
        if (obtainStyledAttributes.hasValue(18)) {
            this.mDefaultValue = onGetDefaultValue(obtainStyledAttributes, 18);
        } else if (obtainStyledAttributes.hasValue(11)) {
            this.mDefaultValue = onGetDefaultValue(obtainStyledAttributes, 11);
        }
        this.mShouldDisableView = obtainStyledAttributes.getBoolean(31, obtainStyledAttributes.getBoolean(12, true));
        boolean hasValue = obtainStyledAttributes.hasValue(32);
        this.mHasSingleLineTitleAttr = hasValue;
        if (hasValue) {
            this.mSingleLineTitle = obtainStyledAttributes.getBoolean(32, obtainStyledAttributes.getBoolean(14, true));
        }
        this.mIconSpaceReserved = obtainStyledAttributes.getBoolean(24, obtainStyledAttributes.getBoolean(15, false));
        this.mVisible = obtainStyledAttributes.getBoolean(25, obtainStyledAttributes.getBoolean(25, true));
        this.mCopyingEnabled = obtainStyledAttributes.getBoolean(20, obtainStyledAttributes.getBoolean(20, false));
        obtainStyledAttributes.recycle();
    }

    public static void setEnabledStateOnViews(View view, boolean z) {
        view.setEnabled(z);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                setEnabledStateOnViews(viewGroup.getChildAt(childCount), z);
            }
        }
    }

    public final boolean callChangeListener(Serializable serializable) {
        SettingsActivity$SettingsFragment$$ExternalSyntheticLambda0 settingsActivity$SettingsFragment$$ExternalSyntheticLambda0 = this.mOnChangeListener;
        int i = 1;
        if (settingsActivity$SettingsFragment$$ExternalSyntheticLambda0 != null) {
            int i2 = settingsActivity$SettingsFragment$$ExternalSyntheticLambda0.$r8$classId;
            SettingsActivity.SettingsFragment settingsFragment = settingsActivity$SettingsFragment$$ExternalSyntheticLambda0.f$0;
            switch (i2) {
                case 0:
                    Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) serializable;
                    Context applicationContext = settingsFragment.requireContext().getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext);
                    ResultKt.saveTheme(applicationContext, str);
                    String str2 = Application.USER_AGENT;
                    AwaitKt.launch$default(ResultKt.get().coroutineScope, null, new BootShutdownReceiver$onReceive$1(str, null, i), 3);
                    ResultKt.applyNightMode(str);
                    Intent launchIntentForPackage = applicationContext.getPackageManager().getLaunchIntentForPackage(applicationContext.getPackageName());
                    Intrinsics.checkNotNull(launchIntentForPackage);
                    launchIntentForPackage.addFlags(268468224);
                    settingsFragment.requireActivity().getWindow().getDecorView().post(new QuickTileService$$ExternalSyntheticLambda0(applicationContext, 5, launchIntentForPackage));
                    break;
                default:
                    Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type kotlin.Boolean");
                    boolean booleanValue = ((Boolean) serializable).booleanValue();
                    Context requireContext = settingsFragment.requireContext();
                    if (booleanValue && Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(requireContext, "android.permission.POST_NOTIFICATIONS") != 0) {
                        String[] strArr = {"android.permission.POST_NOTIFICATIONS"};
                        if (settingsFragment.mHost != null) {
                            FragmentManagerImpl parentFragmentManager = settingsFragment.getParentFragmentManager();
                            if (parentFragmentManager.mRequestPermissions != null) {
                                parentFragmentManager.mLaunchedFragments.addLast(new FragmentManager$LaunchedFragmentInfo(settingsFragment.mWho, 100));
                                parentFragmentManager.mRequestPermissions.launch(strArr);
                            } else {
                                parentFragmentManager.mHost.getClass();
                            }
                        } else {
                            throw new IllegalStateException("Fragment " + settingsFragment + " not attached to Activity");
                        }
                    }
                    if (booleanValue) {
                        int i3 = VpnNotificationService.$r8$clinit;
                        AppCompatDelegateImpl.Api26Impl.start(requireContext);
                        break;
                    } else {
                        int i4 = VpnNotificationService.$r8$clinit;
                        requireContext.stopService(new Intent(requireContext, (Class<?>) VpnNotificationService.class));
                        break;
                    }
            }
        }
        return true;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Preference preference = (Preference) obj;
        int i = this.mOrder;
        int i2 = preference.mOrder;
        if (i != i2) {
            return i - i2;
        }
        CharSequence charSequence = this.mTitle;
        CharSequence charSequence2 = preference.mTitle;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference.mTitle.toString());
    }

    public void dispatchRestoreInstanceState(Bundle bundle) {
        Parcelable parcelable;
        String str = this.mKey;
        if (!TextUtils.isEmpty(str) && (parcelable = bundle.getParcelable(str)) != null) {
            this.mBaseMethodCalled = false;
            onRestoreInstanceState(parcelable);
            if (!this.mBaseMethodCalled) {
                throw new IllegalStateException("Derived class did not call super.onRestoreInstanceState()");
            }
        }
    }

    public void dispatchSaveInstanceState(Bundle bundle) {
        String str = this.mKey;
        if (!TextUtils.isEmpty(str)) {
            this.mBaseMethodCalled = false;
            Parcelable onSaveInstanceState = onSaveInstanceState();
            if (this.mBaseMethodCalled) {
                if (onSaveInstanceState != null) {
                    bundle.putParcelable(str, onSaveInstanceState);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Derived class did not call super.onSaveInstanceState()");
        }
    }

    public long getId() {
        return this.mId;
    }

    public final boolean getPersistedBoolean(boolean z) {
        if (shouldPersist()) {
            QrCodeFromFileScanner preferenceDataStore = getPreferenceDataStore();
            String str = this.mKey;
            if (preferenceDataStore != null) {
                if (str != null) {
                    return ((Boolean) AwaitKt.runBlocking$default(new PreferencesPreferenceDataStore$getBoolean$1(preferenceDataStore, FragmentKt.booleanKey(str), z, null, 0))).booleanValue();
                }
            } else {
                return this.mPreferenceManager.getSharedPreferences().getBoolean(str, z);
            }
        }
        return z;
    }

    public final int getPersistedInt(int i) {
        if (shouldPersist()) {
            QrCodeFromFileScanner preferenceDataStore = getPreferenceDataStore();
            String str = this.mKey;
            if (preferenceDataStore != null) {
                if (str != null) {
                    return ((Number) AwaitKt.runBlocking$default(new VpnNotificationService$handleResume$1(preferenceDataStore, new Preferences$Key(str), i, null, 1))).intValue();
                }
            } else {
                return this.mPreferenceManager.getSharedPreferences().getInt(str, i);
            }
        }
        return i;
    }

    public final String getPersistedString(String str) {
        if (shouldPersist()) {
            QrCodeFromFileScanner preferenceDataStore = getPreferenceDataStore();
            String str2 = this.mKey;
            if (preferenceDataStore != null) {
                if (str2 != null) {
                    return (String) AwaitKt.runBlocking$default(new PreferencesPreferenceDataStore$getString$1(preferenceDataStore, FragmentKt.stringKey(str2), str, (Continuation) null));
                }
            } else {
                return this.mPreferenceManager.getSharedPreferences().getString(str2, str);
            }
        }
        return str;
    }

    public final Set getPersistedStringSet(Set set) {
        if (shouldPersist()) {
            QrCodeFromFileScanner preferenceDataStore = getPreferenceDataStore();
            String str = this.mKey;
            if (preferenceDataStore != null) {
                if (str != null) {
                    return (Set) AwaitKt.runBlocking$default(new PreferencesPreferenceDataStore$getStringSet$1(preferenceDataStore, new Preferences$Key(str), set, (Continuation) null));
                }
            } else {
                return this.mPreferenceManager.getSharedPreferences().getStringSet(str, set);
            }
        }
        return set;
    }

    public final QrCodeFromFileScanner getPreferenceDataStore() {
        PreferenceManager preferenceManager = this.mPreferenceManager;
        if (preferenceManager != null) {
            return preferenceManager.mPreferenceDataStore;
        }
        return null;
    }

    public CharSequence getSummary() {
        Lock lock = this.mSummaryProvider;
        if (lock != null) {
            return lock.provideSummary(this);
        }
        return this.mSummary;
    }

    public CharSequence getTitle() {
        return this.mTitle;
    }

    public boolean isEnabled() {
        if (this.mEnabled && this.mDependencyMet && this.mParentDependencyMet) {
            return true;
        }
        return false;
    }

    public void notifyChanged() {
        int indexOf;
        PreferenceGroupAdapter preferenceGroupAdapter = this.mListener;
        if (preferenceGroupAdapter != null && (indexOf = preferenceGroupAdapter.mVisiblePreferences.indexOf(this)) != -1) {
            ((RecyclerView.AdapterDataObservable) preferenceGroupAdapter.mTag).notifyItemRangeChanged(indexOf, 1, this);
        }
    }

    public void notifyDependencyChange(boolean z) {
        ArrayList arrayList = this.mDependents;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                Preference preference = (Preference) arrayList.get(i);
                if (preference.mDependencyMet == z) {
                    preference.mDependencyMet = !z;
                    preference.notifyDependencyChange(preference.shouldDisableDependents());
                    preference.notifyChanged();
                }
            }
        }
    }

    public void onAttached() {
        Preference findPreference;
        String str = this.mDependencyKey;
        if (!TextUtils.isEmpty(str)) {
            PreferenceManager preferenceManager = this.mPreferenceManager;
            if (preferenceManager == null) {
                findPreference = null;
            } else {
                findPreference = preferenceManager.findPreference(str);
            }
            if (findPreference != null) {
                if (findPreference.mDependents == null) {
                    findPreference.mDependents = new ArrayList();
                }
                findPreference.mDependents.add(this);
                boolean shouldDisableDependents = findPreference.shouldDisableDependents();
                if (this.mDependencyMet == shouldDisableDependents) {
                    this.mDependencyMet = !shouldDisableDependents;
                    notifyDependencyChange(shouldDisableDependents());
                    notifyChanged();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Dependency \"" + str + "\" not found for preference \"" + this.mKey + "\" (title: \"" + ((Object) this.mTitle) + "\"");
        }
    }

    public final void onAttachedToHierarchy(PreferenceManager preferenceManager) {
        SharedPreferences sharedPreferences;
        long j;
        this.mPreferenceManager = preferenceManager;
        if (!this.mHasId) {
            synchronized (preferenceManager) {
                j = preferenceManager.mNextId;
                preferenceManager.mNextId = 1 + j;
            }
            this.mId = j;
        }
        Object obj = this.mDefaultValue;
        if (getPreferenceDataStore() != null) {
            onSetInitialValue(obj);
            return;
        }
        if (shouldPersist()) {
            if (this.mPreferenceManager != null && getPreferenceDataStore() == null) {
                sharedPreferences = this.mPreferenceManager.getSharedPreferences();
            } else {
                sharedPreferences = null;
            }
            if (sharedPreferences.contains(this.mKey)) {
                onSetInitialValue(null);
                return;
            }
        }
        if (obj != null) {
            onSetInitialValue(obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        Integer num;
        TextView textView;
        ImageView imageView;
        View findViewById;
        boolean z;
        OnPreferenceCopyListener onPreferenceCopyListener;
        int i;
        View view = preferenceViewHolder.itemView;
        view.setOnClickListener(this.mClickListener);
        view.setId(0);
        TextView textView2 = (TextView) preferenceViewHolder.findViewById(R.id.summary);
        int i2 = 8;
        if (textView2 != null) {
            CharSequence summary = getSummary();
            if (!TextUtils.isEmpty(summary)) {
                textView2.setText(summary);
                textView2.setVisibility(0);
                num = Integer.valueOf(textView2.getCurrentTextColor());
                textView = (TextView) preferenceViewHolder.findViewById(R.id.title);
                boolean z2 = this.mSelectable;
                if (textView != null) {
                    CharSequence title = getTitle();
                    if (!TextUtils.isEmpty(title)) {
                        textView.setText(title);
                        textView.setVisibility(0);
                        if (this.mHasSingleLineTitleAttr) {
                            textView.setSingleLine(this.mSingleLineTitle);
                        }
                        if (!z2 && isEnabled() && num != null) {
                            textView.setTextColor(num.intValue());
                        }
                    } else {
                        textView.setVisibility(8);
                    }
                }
                imageView = (ImageView) preferenceViewHolder.findViewById(R.id.icon);
                boolean z3 = this.mIconSpaceReserved;
                if (imageView != null) {
                    int i3 = this.mIconResId;
                    if (i3 != 0 || this.mIcon != null) {
                        if (this.mIcon == null) {
                            this.mIcon = BundleKt.getDrawable(this.mContext, i3);
                        }
                        Drawable drawable = this.mIcon;
                        if (drawable != null) {
                            imageView.setImageDrawable(drawable);
                        }
                    }
                    if (this.mIcon != null) {
                        imageView.setVisibility(0);
                    } else {
                        if (z3) {
                            i = 4;
                        } else {
                            i = 8;
                        }
                        imageView.setVisibility(i);
                    }
                }
                findViewById = preferenceViewHolder.findViewById(com.portal.wg.lite.R.id.icon_frame);
                if (findViewById == null) {
                    findViewById = preferenceViewHolder.findViewById(R.id.icon_frame);
                }
                if (findViewById != null) {
                    if (this.mIcon != null) {
                        findViewById.setVisibility(0);
                    } else {
                        if (z3) {
                            i2 = 4;
                        }
                        findViewById.setVisibility(i2);
                    }
                }
                if (!this.mShouldDisableView) {
                    setEnabledStateOnViews(view, isEnabled());
                } else {
                    setEnabledStateOnViews(view, true);
                }
                view.setFocusable(z2);
                view.setClickable(z2);
                preferenceViewHolder.mDividerAllowedAbove = this.mAllowDividerAbove;
                preferenceViewHolder.mDividerAllowedBelow = this.mAllowDividerBelow;
                z = this.mCopyingEnabled;
                if (z && this.mOnCopyListener == null) {
                    this.mOnCopyListener = new OnPreferenceCopyListener(this);
                }
                if (!z) {
                    onPreferenceCopyListener = this.mOnCopyListener;
                } else {
                    onPreferenceCopyListener = null;
                }
                view.setOnCreateContextMenuListener(onPreferenceCopyListener);
                view.setLongClickable(z);
                if (!z && !z2) {
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    ViewCompat.Api16Impl.setBackground(view, null);
                    return;
                }
            }
            textView2.setVisibility(8);
        }
        num = null;
        textView = (TextView) preferenceViewHolder.findViewById(R.id.title);
        boolean z22 = this.mSelectable;
        if (textView != null) {
        }
        imageView = (ImageView) preferenceViewHolder.findViewById(R.id.icon);
        boolean z32 = this.mIconSpaceReserved;
        if (imageView != null) {
        }
        findViewById = preferenceViewHolder.findViewById(com.portal.wg.lite.R.id.icon_frame);
        if (findViewById == null) {
        }
        if (findViewById != null) {
        }
        if (!this.mShouldDisableView) {
        }
        view.setFocusable(z22);
        view.setClickable(z22);
        preferenceViewHolder.mDividerAllowedAbove = this.mAllowDividerAbove;
        preferenceViewHolder.mDividerAllowedBelow = this.mAllowDividerBelow;
        z = this.mCopyingEnabled;
        if (z) {
            this.mOnCopyListener = new OnPreferenceCopyListener(this);
        }
        if (!z) {
        }
        view.setOnCreateContextMenuListener(onPreferenceCopyListener);
        view.setLongClickable(z);
        if (!z) {
        }
    }

    public void onDetached() {
        unregisterDependency();
    }

    public Object onGetDefaultValue(TypedArray typedArray, int i) {
        return null;
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        this.mBaseMethodCalled = true;
        if (parcelable != AbsSavedState.EMPTY_STATE && parcelable != null) {
            throw new IllegalArgumentException("Wrong state class -- expecting Preference State");
        }
    }

    public Parcelable onSaveInstanceState() {
        this.mBaseMethodCalled = true;
        return AbsSavedState.EMPTY_STATE;
    }

    public void performClick(View view) {
        PreferenceFragmentCompat preferenceFragmentCompat;
        String str;
        if (isEnabled() && this.mSelectable) {
            onClick();
            OnPreferenceClickListener onPreferenceClickListener = this.mOnClickListener;
            if (onPreferenceClickListener != null) {
                onPreferenceClickListener.onPreferenceClick(this);
                return;
            }
            PreferenceManager preferenceManager = this.mPreferenceManager;
            if (preferenceManager != null && (preferenceFragmentCompat = preferenceManager.mOnPreferenceTreeClickListener) != null && (str = this.mFragment) != null) {
                for (Fragment fragment = preferenceFragmentCompat; fragment != null; fragment = fragment.mParentFragment) {
                }
                Log.w("PreferenceFragment", "onPreferenceStartFragment is not implemented in the parent activity - attempting to use a fallback implementation. You should implement this method so that you can configure the new fragment that will be displayed, and set a transition between the fragments.");
                FragmentManagerImpl parentFragmentManager = preferenceFragmentCompat.getParentFragmentManager();
                if (this.mExtras == null) {
                    this.mExtras = new Bundle();
                }
                Bundle bundle = this.mExtras;
                FragmentManager$3 fragmentFactory = parentFragmentManager.getFragmentFactory();
                preferenceFragmentCompat.requireActivity().getClassLoader();
                Fragment instantiate = fragmentFactory.instantiate(str);
                instantiate.setArguments(bundle);
                instantiate.setTargetFragment(preferenceFragmentCompat);
                BackStackRecord backStackRecord = new BackStackRecord(parentFragmentManager);
                int id = ((View) preferenceFragmentCompat.requireView().getParent()).getId();
                if (id != 0) {
                    backStackRecord.doAddOp(id, instantiate, null, 2);
                    backStackRecord.addToBackStack();
                    backStackRecord.commitInternal(false);
                    return;
                }
                throw new IllegalArgumentException("Must use non-zero containerViewId");
            }
            Intent intent = this.mIntent;
            if (intent != null) {
                this.mContext.startActivity(intent);
            }
        }
    }

    public final void persistString(String str) {
        if (shouldPersist() && !TextUtils.equals(str, getPersistedString(null))) {
            QrCodeFromFileScanner preferenceDataStore = getPreferenceDataStore();
            String str2 = this.mKey;
            if (preferenceDataStore != null) {
                if (str2 != null) {
                    AwaitKt.launch$default((LifecycleCoroutineScopeImpl) preferenceDataStore.contentResolver, null, new PreferencesPreferenceDataStore$getString$1(preferenceDataStore, str, FragmentKt.stringKey(str2), (Continuation) null), 3);
                    return;
                }
                return;
            }
            SharedPreferences.Editor editor = this.mPreferenceManager.getEditor();
            editor.putString(str2, str);
            if (!this.mPreferenceManager.mNoCommit) {
                editor.apply();
            }
        }
    }

    public final void setEnabled(boolean z) {
        if (this.mEnabled != z) {
            this.mEnabled = z;
            notifyDependencyChange(shouldDisableDependents());
            notifyChanged();
        }
    }

    public void setSummary(CharSequence charSequence) {
        if (this.mSummaryProvider == null) {
            if (!TextUtils.equals(this.mSummary, charSequence)) {
                this.mSummary = charSequence;
                notifyChanged();
                return;
            }
            return;
        }
        throw new IllegalStateException("Preference already has a SummaryProvider set.");
    }

    public final void setVisible(boolean z) {
        if (this.mVisible != z) {
            this.mVisible = z;
            PreferenceGroupAdapter preferenceGroupAdapter = this.mListener;
            if (preferenceGroupAdapter != null) {
                Handler handler = preferenceGroupAdapter.mHandler;
                LiveData$1 liveData$1 = preferenceGroupAdapter.mSyncRunnable;
                handler.removeCallbacks(liveData$1);
                handler.post(liveData$1);
            }
        }
    }

    public boolean shouldDisableDependents() {
        return !isEnabled();
    }

    public final boolean shouldPersist() {
        if (this.mPreferenceManager != null && this.mPersistent && !TextUtils.isEmpty(this.mKey)) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        CharSequence title = getTitle();
        if (!TextUtils.isEmpty(title)) {
            sb.append(title);
            sb.append(' ');
        }
        CharSequence summary = getSummary();
        if (!TextUtils.isEmpty(summary)) {
            sb.append(summary);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public final void unregisterDependency() {
        Preference findPreference;
        ArrayList arrayList;
        String str = this.mDependencyKey;
        if (str != null) {
            PreferenceManager preferenceManager = this.mPreferenceManager;
            if (preferenceManager == null) {
                findPreference = null;
            } else {
                findPreference = preferenceManager.findPreference(str);
            }
            if (findPreference != null && (arrayList = findPreference.mDependents) != null) {
                arrayList.remove(this);
            }
        }
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, CamUtils.getAttr(context, com.portal.wg.lite.R.attr.preferenceStyle, R.attr.preferenceStyle));
    }

    public void onSetInitialValue(Object obj) {
    }

    public void onClick() {
    }
}
