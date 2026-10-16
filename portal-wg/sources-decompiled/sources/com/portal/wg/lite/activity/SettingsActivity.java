package com.portal.wg.lite.activity;

import android.content.Context;
import android.content.RestrictionsManager;
import android.content.SharedPreferences;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.WindowDecorActionBar;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.preference.CheckBoxPreference;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceInflater;
import androidx.preference.PreferenceManager;
import androidx.preference.PreferenceScreen;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.QuickTileService;
import com.portal.wg.lite.R;
import com.portal.wg.lite.util.AdminKnobs;
import com.portal.wg.lite.util.QrCodeFromFileScanner;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.flow.FlowKt__CollectKt$launchIn$1;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class SettingsActivity extends AppCompatActivity {

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class SettingsFragment extends PreferenceFragmentCompat {
        @Override // androidx.preference.PreferenceFragmentCompat
        public final void onCreatePreferences() {
            Preference findPreference;
            PreferenceGroup preferenceGroup;
            boolean z;
            int i;
            PreferenceGroup preferenceGroup2;
            Preference findPreference2;
            PreferenceGroup preferenceGroup3;
            Bundle applicationRestrictions;
            PreferenceManager preferenceManager = this.mPreferenceManager;
            LifecycleCoroutineScopeImpl lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
            String str = Application.USER_AGENT;
            preferenceManager.mPreferenceDataStore = new QrCodeFromFileScanner(lifecycleScope, ResultKt.getPreferencesDataStore());
            PreferenceManager preferenceManager2 = this.mPreferenceManager;
            if (preferenceManager2 != null) {
                Context requireContext = requireContext();
                PreferenceScreen preferenceScreen = this.mPreferenceManager.mPreferenceScreen;
                int i2 = 1;
                preferenceManager2.mNoCommit = true;
                PreferenceInflater preferenceInflater = new PreferenceInflater(requireContext, preferenceManager2);
                XmlResourceParser xml = requireContext.getResources().getXml(R.xml.preferences);
                try {
                    PreferenceGroup inflate = preferenceInflater.inflate(xml, preferenceScreen);
                    xml.close();
                    PreferenceScreen preferenceScreen2 = (PreferenceScreen) inflate;
                    preferenceScreen2.onAttachedToHierarchy(preferenceManager2);
                    SharedPreferences.Editor editor = preferenceManager2.mEditor;
                    if (editor != null) {
                        editor.apply();
                    }
                    int i3 = 0;
                    preferenceManager2.mNoCommit = false;
                    PreferenceManager preferenceManager3 = this.mPreferenceManager;
                    PreferenceScreen preferenceScreen3 = preferenceManager3.mPreferenceScreen;
                    if (preferenceScreen2 != preferenceScreen3) {
                        if (preferenceScreen3 != null) {
                            preferenceScreen3.onDetached();
                        }
                        preferenceManager3.mPreferenceScreen = preferenceScreen2;
                        this.mHavePrefs = true;
                        if (this.mInitDone) {
                            PreferenceFragmentCompat.AnonymousClass1 anonymousClass1 = this.mHandler;
                            if (!anonymousClass1.hasMessages(1)) {
                                anonymousClass1.obtainMessage(1).sendToTarget();
                            }
                        }
                    }
                    PreferenceManager preferenceManager4 = this.mPreferenceManager;
                    preferenceManager4.mPreferenceScreen.mInitialExpandedChildrenCount = Integer.MAX_VALUE;
                    if ((Build.VERSION.SDK_INT < 33 || QuickTileService.isAdded) && (findPreference = preferenceManager4.findPreference("quick_tile")) != null && (preferenceGroup = findPreference.mParentGroup) != null) {
                        preferenceGroup.removePreference(findPreference);
                    }
                    ListPreference listPreference = (ListPreference) this.mPreferenceManager.findPreference("app_theme");
                    if (listPreference != null) {
                        String str2 = "amoled";
                        String string = requireContext().getSharedPreferences("portal_theme_prefs", 0).getString("app_theme", "amoled");
                        if (string != null) {
                            str2 = string;
                        }
                        Log.d("PortalWG/Theme", "getTheme() = ".concat(str2));
                        listPreference.setValue(str2);
                        listPreference.mOnChangeListener = new SettingsActivity$SettingsFragment$$ExternalSyntheticLambda0(this, i3);
                    }
                    RestrictionsManager restrictionsManager = AdminKnobs.restrictions;
                    if (restrictionsManager != null && (applicationRestrictions = restrictionsManager.getApplicationRestrictions()) != null) {
                        z = applicationRestrictions.getBoolean("disable_config_export", false);
                    } else {
                        z = false;
                    }
                    if (z && (findPreference2 = this.mPreferenceManager.findPreference("zip_exporter")) != null && (preferenceGroup3 = findPreference2.mParentGroup) != null) {
                        preferenceGroup3.removePreference(findPreference2);
                    }
                    Preference[] preferenceArr = {this.mPreferenceManager.findPreference("tools_installer"), this.mPreferenceManager.findPreference("restore_on_boot"), this.mPreferenceManager.findPreference("multiple_tunnels")};
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (true) {
                        i = 3;
                        if (i4 >= 3) {
                            break;
                        }
                        Preference preference = preferenceArr[i4];
                        if (preference != null) {
                            arrayList.add(preference);
                        }
                        i4++;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((Preference) it.next()).setVisible(false);
                    }
                    Continuation continuation = null;
                    int i5 = 2;
                    AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, new FlowKt__CollectKt$launchIn$1(arrayList, continuation, i5), 3);
                    Preference findPreference3 = this.mPreferenceManager.findPreference("log_viewer");
                    if (findPreference3 != null) {
                        findPreference3.mOnClickListener = new SettingsActivity$SettingsFragment$$ExternalSyntheticLambda0(this, i2);
                    }
                    Preference findPreference4 = this.mPreferenceManager.findPreference("check_update");
                    if (findPreference4 != null) {
                        findPreference4.mOnClickListener = new SettingsActivity$SettingsFragment$$ExternalSyntheticLambda0(this, i5);
                    }
                    CheckBoxPreference checkBoxPreference = (CheckBoxPreference) this.mPreferenceManager.findPreference("vpn_notification_enabled");
                    if (checkBoxPreference != null) {
                        checkBoxPreference.mOnChangeListener = new SettingsActivity$SettingsFragment$$ExternalSyntheticLambda0(this, i);
                    }
                    Preference findPreference5 = this.mPreferenceManager.findPreference("kernel_module_enabler");
                    if (new File("/sys/module/amneziawg").exists()) {
                        AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, new FlowKt__CollectKt$launchIn$1(findPreference5, continuation, i), 3);
                        return;
                    } else {
                        if (findPreference5 != null && (preferenceGroup2 = findPreference5.mParentGroup) != null) {
                            preferenceGroup2.removePreference(findPreference5);
                            return;
                        }
                        return;
                    }
                } catch (Throwable th) {
                    xml.close();
                    throw th;
                }
            }
            throw new RuntimeException("This should be called after super.onCreate.");
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int activityThemeRes = ResultKt.getActivityThemeRes(this);
        if (activityThemeRes != 0) {
            setTheme(activityThemeRes);
        }
        super.onCreate(bundle);
        setContentView(R.layout.activity_settings);
        WindowDecorActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
        if (getSupportFragmentManager().findFragmentById(R.id.settings_container) == null) {
            FragmentManagerImpl supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            BackStackRecord backStackRecord = new BackStackRecord(supportFragmentManager);
            backStackRecord.doAddOp(R.id.settings_container, new SettingsFragment(), null, 1);
            backStackRecord.commitInternal(false);
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
