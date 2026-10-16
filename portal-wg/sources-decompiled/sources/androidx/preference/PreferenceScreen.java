package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import androidx.core.content.res.CamUtils;
import androidx.fragment.app.Fragment;
import com.portal.wg.lite.R;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class PreferenceScreen extends PreferenceGroup {
    public final boolean mShouldUseGeneratedIds;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, CamUtils.getAttr(context, R.attr.preferenceScreenStyle, android.R.attr.preferenceScreenStyle), 0);
        this.mShouldUseGeneratedIds = true;
    }

    @Override // androidx.preference.Preference
    public final void onClick() {
        Fragment fragment;
        if (this.mIntent == null && this.mFragment == null && this.mPreferences.size() != 0 && (fragment = this.mPreferenceManager.mOnNavigateToScreenListener) != null) {
            for (fragment = this.mPreferenceManager.mOnNavigateToScreenListener; fragment != null; fragment = fragment.mParentFragment) {
            }
        }
    }
}
