package com.portal.wg.lite.fragment;

import android.app.Dialog;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.drawable.DrawableCompat$Api21Impl;
import androidx.core.os.BundleKt;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ObservableArrayList;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentKt;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.tabs.TabLayout;
import com.portal.wg.lite.R;
import com.portal.wg.lite.activity.LogViewerActivity$saveLog$2;
import com.portal.wg.lite.databinding.AppListDialogFragmentBinding;
import com.portal.wg.lite.databinding.ObservableKeyedArrayList;
import com.portal.wg.lite.model.ApplicationData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class AppListDialogFragment extends DialogFragment {
    public MaterialButton confirmButton;
    public boolean initiallyExcluded;
    public TabLayout tabs;
    public final ObservableKeyedArrayList appData = new ObservableArrayList();
    public Object currentlySelectedApps = EmptyList.INSTANCE;

    public static final List access$getPackagesHoldingPermissions(AppListDialogFragment appListDialogFragment, PackageManager packageManager, String[] strArr) {
        if (Build.VERSION.SDK_INT >= 33) {
            List<PackageInfo> packagesHoldingPermissions = packageManager.getPackagesHoldingPermissions(strArr, PackageManager.PackageInfoFlags.of(0L));
            Intrinsics.checkNotNull(packagesHoldingPermissions);
            return packagesHoldingPermissions;
        }
        List<PackageInfo> packagesHoldingPermissions2 = packageManager.getPackagesHoldingPermissions(strArr, 0);
        Intrinsics.checkNotNull(packagesHoldingPermissions2);
        return packagesHoldingPermissions2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Object obj;
        boolean z;
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (obj = bundle2.getStringArrayList("selected_apps")) == null) {
            obj = EmptyList.INSTANCE;
        }
        this.currentlySelectedApps = obj;
        Bundle bundle3 = this.mArguments;
        if (bundle3 != null) {
            z = bundle3.getBoolean("is_excluded");
        } else {
            z = true;
        }
        this.initiallyExcluded = z;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog() {
        TabLayout.Tab tab;
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(requireActivity());
        AlertController.AlertParams alertParams = (AlertController.AlertParams) materialAlertDialogBuilder.P;
        LayoutInflater layoutInflater = requireActivity().getLayoutInflater();
        int i = AppListDialogFragmentBinding.$r8$clinit;
        Continuation continuation = null;
        AppListDialogFragmentBinding appListDialogFragmentBinding = (AppListDialogFragmentBinding) DataBindingUtil.inflate(R.layout.app_list_dialog_fragment, layoutInflater, null);
        Intrinsics.checkNotNullExpressionValue(appListDialogFragmentBinding, "inflate(...)");
        View view = appListDialogFragmentBinding.mRoot;
        appListDialogFragmentBinding.executePendingBindings();
        TabLayout tabLayout = appListDialogFragmentBinding.tabs;
        this.tabs = tabLayout;
        final int i2 = 1;
        if (tabLayout != null) {
            int i3 = !this.initiallyExcluded ? 1 : 0;
            ArrayList arrayList = tabLayout.tabs;
            if (i3 >= 0 && i3 < arrayList.size()) {
                tab = (TabLayout.Tab) arrayList.get(i3);
            } else {
                tab = null;
            }
            tabLayout.selectTab(tab);
            AppListDialogFragment$onCreateDialog$1$1 appListDialogFragment$onCreateDialog$1$1 = new AppListDialogFragment$onCreateDialog$1$1(this);
            ArrayList arrayList2 = tabLayout.selectedListeners;
            if (!arrayList2.contains(appListDialogFragment$onCreateDialog$1$1)) {
                arrayList2.add(appListDialogFragment$onCreateDialog$1$1);
            }
        }
        TypedArray obtainStyledAttributes = alertParams.mContext.obtainStyledAttributes(new int[]{R.attr.colorPrimary});
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        final int i4 = 0;
        int i5 = -1;
        int color = obtainStyledAttributes.getColor(0, -1);
        obtainStyledAttributes.recycle();
        int i6 = requireContext().getResources().getConfiguration().uiMode & 48;
        String str = "amoled";
        String string = requireContext().getSharedPreferences("portal_theme_prefs", 0).getString("app_theme", "amoled");
        if (string != null) {
            str = string;
        }
        Log.d("PortalWG/Theme", "getTheme() = ".concat(str));
        if (!str.equals("system") || i6 != 32) {
            i5 = color;
        }
        int argb = Color.argb(140, Color.red(i5), Color.green(i5), Color.blue(i5));
        TabLayout tabLayout2 = this.tabs;
        if (tabLayout2 != null) {
            tabLayout2.tabSelectedIndicatorColor = i5;
            Drawable drawable = tabLayout2.tabSelectedIndicator;
            if (i5 != 0) {
                DrawableCompat$Api21Impl.setTint(drawable, i5);
            } else {
                DrawableCompat$Api21Impl.setTintList(drawable, null);
            }
            tabLayout2.updateTabViews(false);
            ColorStateList createColorStateList = TabLayout.createColorStateList(argb, i5);
            if (tabLayout2.tabTextColors != createColorStateList) {
                tabLayout2.tabTextColors = createColorStateList;
                ArrayList arrayList3 = tabLayout2.tabs;
                int size = arrayList3.size();
                for (int i7 = 0; i7 < size; i7++) {
                    TabLayout.TabView tabView = ((TabLayout.Tab) arrayList3.get(i7)).view;
                    if (tabView != null) {
                        tabView.update();
                    }
                }
            }
        }
        this.confirmButton = (MaterialButton) view.findViewById(R.id.btn_confirm);
        MaterialButton materialButton = (MaterialButton) view.findViewById(R.id.btn_cancel);
        MaterialButton materialButton2 = (MaterialButton) view.findViewById(R.id.btn_toggle_all);
        MaterialButton materialButton3 = this.confirmButton;
        Intrinsics.checkNotNull(materialButton3);
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new MaterialButton[]{materialButton, materialButton2, materialButton3}).iterator();
        while (it.hasNext()) {
            ((MaterialButton) it.next()).setTextColor(i5);
        }
        materialButton.setOnClickListener(new View.OnClickListener(this) { // from class: com.portal.wg.lite.fragment.AppListDialogFragment$$ExternalSyntheticLambda0
            public final /* synthetic */ AppListDialogFragment f$0;

            {
                this.f$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                boolean z;
                switch (i4) {
                    case 0:
                        this.f$0.dismissInternal(false, false);
                        return;
                    case 1:
                        ObservableKeyedArrayList observableKeyedArrayList = this.f$0.appData;
                        boolean z2 = true;
                        if (observableKeyedArrayList == null || !observableKeyedArrayList.isEmpty()) {
                            Iterator it2 = observableKeyedArrayList.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((ApplicationData) it2.next()).isSelected) {
                                        z2 = false;
                                    }
                                }
                            }
                        }
                        Iterator it3 = observableKeyedArrayList.iterator();
                        while (it3.hasNext()) {
                            ApplicationData applicationData = (ApplicationData) it3.next();
                            applicationData.isSelected = z2;
                            applicationData.notifyPropertyChanged(38);
                        }
                        return;
                    default:
                        ArrayList arrayList4 = new ArrayList();
                        AppListDialogFragment appListDialogFragment = this.f$0;
                        Iterator<E> it4 = appListDialogFragment.appData.iterator();
                        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                        while (it4.hasNext()) {
                            ApplicationData applicationData2 = (ApplicationData) it4.next();
                            if (applicationData2.isSelected) {
                                arrayList4.add(applicationData2.packageName);
                            }
                        }
                        Pair pair = new Pair("selected_apps", arrayList4.toArray(new String[0]));
                        TabLayout tabLayout3 = appListDialogFragment.tabs;
                        if (tabLayout3 != null && tabLayout3.getSelectedTabPosition() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        FragmentKt.setFragmentResult(appListDialogFragment, "request_selection", BundleKt.bundleOf(pair, new Pair("is_excluded", Boolean.valueOf(z))));
                        appListDialogFragment.dismissInternal(false, false);
                        return;
                }
            }
        });
        materialButton2.setOnClickListener(new View.OnClickListener(this) { // from class: com.portal.wg.lite.fragment.AppListDialogFragment$$ExternalSyntheticLambda0
            public final /* synthetic */ AppListDialogFragment f$0;

            {
                this.f$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                boolean z;
                switch (i2) {
                    case 0:
                        this.f$0.dismissInternal(false, false);
                        return;
                    case 1:
                        ObservableKeyedArrayList observableKeyedArrayList = this.f$0.appData;
                        boolean z2 = true;
                        if (observableKeyedArrayList == null || !observableKeyedArrayList.isEmpty()) {
                            Iterator it2 = observableKeyedArrayList.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((ApplicationData) it2.next()).isSelected) {
                                        z2 = false;
                                    }
                                }
                            }
                        }
                        Iterator it3 = observableKeyedArrayList.iterator();
                        while (it3.hasNext()) {
                            ApplicationData applicationData = (ApplicationData) it3.next();
                            applicationData.isSelected = z2;
                            applicationData.notifyPropertyChanged(38);
                        }
                        return;
                    default:
                        ArrayList arrayList4 = new ArrayList();
                        AppListDialogFragment appListDialogFragment = this.f$0;
                        Iterator<E> it4 = appListDialogFragment.appData.iterator();
                        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                        while (it4.hasNext()) {
                            ApplicationData applicationData2 = (ApplicationData) it4.next();
                            if (applicationData2.isSelected) {
                                arrayList4.add(applicationData2.packageName);
                            }
                        }
                        Pair pair = new Pair("selected_apps", arrayList4.toArray(new String[0]));
                        TabLayout tabLayout3 = appListDialogFragment.tabs;
                        if (tabLayout3 != null && tabLayout3.getSelectedTabPosition() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        FragmentKt.setFragmentResult(appListDialogFragment, "request_selection", BundleKt.bundleOf(pair, new Pair("is_excluded", Boolean.valueOf(z))));
                        appListDialogFragment.dismissInternal(false, false);
                        return;
                }
            }
        });
        MaterialButton materialButton4 = this.confirmButton;
        final int i8 = 2;
        if (materialButton4 != null) {
            materialButton4.setOnClickListener(new View.OnClickListener(this) { // from class: com.portal.wg.lite.fragment.AppListDialogFragment$$ExternalSyntheticLambda0
                public final /* synthetic */ AppListDialogFragment f$0;

                {
                    this.f$0 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    boolean z;
                    switch (i8) {
                        case 0:
                            this.f$0.dismissInternal(false, false);
                            return;
                        case 1:
                            ObservableKeyedArrayList observableKeyedArrayList = this.f$0.appData;
                            boolean z2 = true;
                            if (observableKeyedArrayList == null || !observableKeyedArrayList.isEmpty()) {
                                Iterator it2 = observableKeyedArrayList.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (((ApplicationData) it2.next()).isSelected) {
                                            z2 = false;
                                        }
                                    }
                                }
                            }
                            Iterator it3 = observableKeyedArrayList.iterator();
                            while (it3.hasNext()) {
                                ApplicationData applicationData = (ApplicationData) it3.next();
                                applicationData.isSelected = z2;
                                applicationData.notifyPropertyChanged(38);
                            }
                            return;
                        default:
                            ArrayList arrayList4 = new ArrayList();
                            AppListDialogFragment appListDialogFragment = this.f$0;
                            Iterator<E> it4 = appListDialogFragment.appData.iterator();
                            Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                            while (it4.hasNext()) {
                                ApplicationData applicationData2 = (ApplicationData) it4.next();
                                if (applicationData2.isSelected) {
                                    arrayList4.add(applicationData2.packageName);
                                }
                            }
                            Pair pair = new Pair("selected_apps", arrayList4.toArray(new String[0]));
                            TabLayout tabLayout3 = appListDialogFragment.tabs;
                            if (tabLayout3 != null && tabLayout3.getSelectedTabPosition() == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            FragmentKt.setFragmentResult(appListDialogFragment, "request_selection", BundleKt.bundleOf(pair, new Pair("is_excluded", Boolean.valueOf(z))));
                            appListDialogFragment.dismissInternal(false, false);
                            return;
                    }
                }
            });
        }
        appListDialogFragmentBinding.setAppData(this.appData);
        AppCompatActivity activity = getActivity();
        if (activity != null) {
            AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.Default, new LogViewerActivity$saveLog$2(this, activity.getPackageManager(), activity, continuation, 2), 2);
        }
        setButtonText();
        alertParams.mView = view;
        return materialAlertDialogBuilder.create();
    }

    public final void setButtonText() {
        Integer num;
        String str;
        int i = 0;
        ObservableKeyedArrayList observableKeyedArrayList = this.appData;
        if (observableKeyedArrayList == null || !observableKeyedArrayList.isEmpty()) {
            Iterator<E> it = observableKeyedArrayList.iterator();
            while (it.hasNext()) {
                if (((ApplicationData) it.next()).isSelected && (i = i + 1) < 0) {
                    throw new ArithmeticException("Count overflow has happened.");
                }
            }
        }
        MaterialButton materialButton = this.confirmButton;
        if (materialButton != null) {
            if (i == 0) {
                str = getString(R.string.use_all_applications);
            } else {
                TabLayout tabLayout = this.tabs;
                if (tabLayout != null) {
                    num = Integer.valueOf(tabLayout.getSelectedTabPosition());
                } else {
                    num = null;
                }
                if (num != null && num.intValue() == 0) {
                    str = getResources().getQuantityString(R.plurals.exclude_n_applications, i, Integer.valueOf(i));
                } else if (num != null && num.intValue() == 1) {
                    str = getResources().getQuantityString(R.plurals.include_n_applications, i, Integer.valueOf(i));
                } else {
                    str = null;
                }
            }
            materialButton.setText(str);
        }
    }
}
