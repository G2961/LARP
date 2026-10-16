package com.portal.wg.lite.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.app.WindowDecorActionBar;
import androidx.core.view.inputmethod.InputConnectionCompat$$ExternalSyntheticLambda0;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.FragmentManager$1;
import androidx.fragment.app.FragmentManager$OnBackStackChangedListener;
import androidx.fragment.app.FragmentManagerImpl;
import com.portal.wg.lite.R;
import com.portal.wg.lite.fragment.AppListDialogFragment;
import com.portal.wg.lite.fragment.TunnelDetailFragment;
import com.portal.wg.lite.fragment.TunnelEditorFragment;
import com.portal.wg.lite.model.ObservableTunnel;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.AbstractCollection$$ExternalSyntheticLambda0;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class MainActivity extends BaseActivity implements FragmentManager$OnBackStackChangedListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public WindowDecorActionBar actionBar;
    public FragmentManager$1 backPressedCallback;

    public final void onBackStackChanged() {
        int i;
        boolean z;
        ArrayList arrayList = getSupportFragmentManager().mBackStack;
        boolean z2 = false;
        if (arrayList != null) {
            i = arrayList.size();
        } else {
            i = 0;
        }
        FragmentManager$1 fragmentManager$1 = this.backPressedCallback;
        if (fragmentManager$1 != null) {
            if (i >= 1) {
                z = true;
            } else {
                z = false;
            }
            fragmentManager$1.setEnabled(z);
        }
        WindowDecorActionBar windowDecorActionBar = this.actionBar;
        if (windowDecorActionBar == null) {
            return;
        }
        if (i >= 1) {
            z2 = true;
        }
        windowDecorActionBar.setDisplayHomeAsUpEnabled(z2);
    }

    @Override // com.portal.wg.lite.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.main_activity);
        this.actionBar = getSupportActionBar();
        FragmentManagerImpl supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.mBackStackChangeListeners == null) {
            supportFragmentManager.mBackStackChangeListeners = new ArrayList();
        }
        supportFragmentManager.mBackStackChangeListeners.add(this);
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        Intrinsics.checkNotNullExpressionValue(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
        FragmentManager$1 fragmentManager$1 = new FragmentManager$1(new AbstractCollection$$ExternalSyntheticLambda0(1, this));
        onBackPressedDispatcher.addCallback(this, fragmentManager$1);
        this.backPressedCallback = fragmentManager$1;
        onBackStackChanged();
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R.menu.main_activity, menu);
        return true;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        if (itemId == 16908332) {
            getOnBackPressedDispatcher().onBackPressed();
            return true;
        }
        if (itemId == R.id.menu_action_edit) {
            FragmentManagerImpl supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            BackStackRecord backStackRecord = new BackStackRecord(supportFragmentManager);
            backStackRecord.doAddOp(R.id.detail_container, new TunnelEditorFragment(), null, 2);
            backStackRecord.mTransition = 4099;
            backStackRecord.addToBackStack();
            backStackRecord.commitInternal(false);
            return true;
        }
        if (itemId == R.id.menu_action_save) {
            return false;
        }
        if (itemId == R.id.menu_split_tunnel) {
            SharedPreferences sharedPreferences = getSharedPreferences("global_split_tunnel", 0);
            Set<String> set = EmptySet.INSTANCE;
            Set<String> stringSet = sharedPreferences.getStringSet("selected_apps", set);
            if (stringSet != null) {
                set = stringSet;
            }
            ArrayList<String> arrayList = new ArrayList<>(set);
            boolean z = getSharedPreferences("global_split_tunnel", 0).getBoolean("is_excluded", true);
            getSupportFragmentManager().setFragmentResultListener("request_selection", this, new InputConnectionCompat$$ExternalSyntheticLambda0(4, this));
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("selected_apps", arrayList);
            bundle.putBoolean("is_excluded", z);
            AppListDialogFragment appListDialogFragment = new AppListDialogFragment();
            appListDialogFragment.setArguments(bundle);
            appListDialogFragment.show(getSupportFragmentManager(), "global_split_tunnel");
            return true;
        }
        if (itemId == R.id.menu_settings) {
            startActivity(new Intent(this, (Class<?>) SettingsActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.portal.wg.lite.activity.BaseActivity
    public final boolean onSelectedTunnelChanged(ObservableTunnel observableTunnel) {
        int i;
        FragmentManagerImpl supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.isStateSaved()) {
            return false;
        }
        ArrayList arrayList = supportFragmentManager.mBackStack;
        if (arrayList != null) {
            i = arrayList.size();
        } else {
            i = 0;
        }
        if (observableTunnel == null) {
            supportFragmentManager.popBackStackImmediate(0, 1);
            return true;
        }
        if (i != 0) {
            if (i != 2) {
                return true;
            }
            supportFragmentManager.popBackStackImmediate();
            return true;
        }
        BackStackRecord backStackRecord = new BackStackRecord(supportFragmentManager);
        backStackRecord.doAddOp(R.id.detail_container, new TunnelDetailFragment(), null, 1);
        backStackRecord.mTransition = 4099;
        backStackRecord.addToBackStack();
        backStackRecord.commitInternal(false);
        return true;
    }
}
