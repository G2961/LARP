package com.portal.wg.lite.activity;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.preference.Preference;
import com.portal.wg.lite.R;
import com.portal.wg.lite.activity.SettingsActivity;
import com.portal.wg.lite.model.TunnelManager$onCreate$1;
import kotlinx.coroutines.AwaitKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class SettingsActivity$SettingsFragment$$ExternalSyntheticLambda0 implements Preference.OnPreferenceClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ SettingsActivity.SettingsFragment f$0;

    public /* synthetic */ SettingsActivity$SettingsFragment$$ExternalSyntheticLambda0(SettingsActivity.SettingsFragment settingsFragment, int i) {
        this.$r8$classId = i;
        this.f$0 = settingsFragment;
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public void onPreferenceClick(Preference preference) {
        switch (this.$r8$classId) {
            case 1:
                SettingsActivity.SettingsFragment settingsFragment = this.f$0;
                settingsFragment.startActivity(new Intent(settingsFragment.requireContext(), (Class<?>) LogViewerActivity.class));
                return;
            default:
                SettingsActivity.SettingsFragment settingsFragment2 = this.f$0;
                Context requireContext = settingsFragment2.requireContext();
                preference.setSummary(settingsFragment2.getString(R.string.update_checking));
                preference.setEnabled(false);
                AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(settingsFragment2), null, new TunnelManager$onCreate$1(requireContext, preference, settingsFragment2, null, 1), 3);
                return;
        }
    }
}
