package com.portal.wg.lite.preference;

import android.content.Context;
import android.content.RestrictionsManager;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.core.view.MenuHostHelper;
import androidx.fragment.app.Fragment;
import androidx.preference.Preference;
import com.portal.wg.lite.R;
import com.portal.wg.lite.util.AdminKnobs;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.ResultKt;
import kotlin.collections.AbstractCollection$$ExternalSyntheticLambda0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ZipExporterPreference extends Preference {
    public final MenuHostHelper downloadsFileSaver;
    public String exportedFilePath;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZipExporterPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.downloadsFileSaver = new MenuHostHelper(ResultKt.getActivity(this), 18);
    }

    @Override // androidx.preference.Preference
    public final CharSequence getSummary() {
        String string;
        String str = this.exportedFilePath;
        Context context = this.mContext;
        if (str == null) {
            string = context.getString(R.string.zip_export_summary);
        } else {
            string = context.getString(R.string.zip_export_success, str);
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    @Override // androidx.preference.Preference
    public final CharSequence getTitle() {
        String string = this.mContext.getString(R.string.zip_export_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // androidx.preference.Preference
    public final void onClick() {
        boolean z;
        Bundle applicationRestrictions;
        RestrictionsManager restrictionsManager = AdminKnobs.restrictions;
        if (restrictionsManager != null && (applicationRestrictions = restrictionsManager.getApplicationRestrictions()) != null) {
            z = applicationRestrictions.getBoolean("disable_config_export", false);
        } else {
            z = false;
        }
        if (z) {
            return;
        }
        List fragments = ResultKt.getActivity(this).getSupportFragmentManager().mFragmentStore.getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        if (!fragments.isEmpty()) {
            Fragment fragment = (Fragment) fragments.get(0);
            Intrinsics.checkNotNull(fragment);
            ResultKt.authenticate(R.string.biometric_prompt_zip_exporter_title, fragment, new AbstractCollection$$ExternalSyntheticLambda0(2, this));
            return;
        }
        throw new NoSuchElementException("List is empty.");
    }
}
