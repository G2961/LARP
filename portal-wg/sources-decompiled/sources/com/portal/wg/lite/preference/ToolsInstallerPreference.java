package com.portal.wg.lite.preference;

import android.content.Context;
import android.util.AttributeSet;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.preference.Preference;
import com.portal.wg.lite.R;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ToolsInstallerPreference extends Preference {
    public State state;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public enum State {
        INITIAL(R.string.tools_installer_initial, true),
        ALREADY(R.string.tools_installer_already, false),
        FAILURE(R.string.tools_installer_failure, true),
        WORKING(R.string.tools_installer_working, false),
        INITIAL_SYSTEM(R.string.tools_installer_initial_system, true),
        SUCCESS_SYSTEM(R.string.tools_installer_success_system, false),
        INITIAL_MAGISK(R.string.tools_installer_initial_magisk, true),
        SUCCESS_MAGISK(R.string.tools_installer_success_magisk, false);

        public final int messageResourceId;
        public final boolean shouldEnableView;

        State(int i, boolean z) {
            this.messageResourceId = i;
            this.shouldEnableView = z;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolsInstallerPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.state = State.INITIAL;
    }

    @Override // androidx.preference.Preference
    public final CharSequence getSummary() {
        String string = this.mContext.getString(this.state.messageResourceId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // androidx.preference.Preference
    public final CharSequence getTitle() {
        String string = this.mContext.getString(R.string.tools_installer_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // androidx.preference.Preference
    public final void onAttached() {
        super.onAttached();
        AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ResultKt.getActivity(this)), null, new ToolsInstallerPreference$onClick$1(this, null, 1), 3);
    }

    @Override // androidx.preference.Preference
    public final void onClick() {
        setState(State.WORKING);
        AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ResultKt.getActivity(this)), null, new ToolsInstallerPreference$onClick$1(this, null, 0), 3);
    }

    public final void setState(State state) {
        if (this.state == state) {
            return;
        }
        this.state = state;
        boolean isEnabled = isEnabled();
        boolean z = state.shouldEnableView;
        if (isEnabled != z) {
            setEnabled(z);
        }
        notifyChanged();
    }
}
