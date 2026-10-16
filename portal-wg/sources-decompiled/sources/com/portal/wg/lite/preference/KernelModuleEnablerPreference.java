package com.portal.wg.lite.preference;

import android.content.Context;
import android.util.AttributeSet;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.preference.Preference;
import com.portal.wg.lite.Application$onCreate$4;
import com.portal.wg.lite.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class KernelModuleEnablerPreference extends Preference {
    public State state;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public enum State {
        UNKNOWN(0, 0, false, false),
        ENABLED(R.string.module_enabler_enabled_title, R.string.module_enabler_enabled_summary, true, true),
        DISABLED(R.string.module_enabler_disabled_title, R.string.module_enabler_disabled_summary, true, true),
        ENABLING(R.string.module_enabler_disabled_title, R.string.success_application_will_restart, false, true),
        DISABLING(R.string.module_enabler_enabled_title, R.string.success_application_will_restart, false, true);

        public final boolean shouldEnableView;
        public final int summaryResourceId;
        public final int titleResourceId;
        public final boolean visible;

        State(int i, int i2, boolean z, boolean z2) {
            this.titleResourceId = i;
            this.summaryResourceId = i2;
            this.shouldEnableView = z;
            this.visible = z2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KernelModuleEnablerPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.state = State.UNKNOWN;
        setVisible(false);
        AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ResultKt.getActivity(this)), null, new Application$onCreate$4(this, (Continuation) null, 11), 3);
    }

    public static final void access$setState(KernelModuleEnablerPreference kernelModuleEnablerPreference, State state) {
        if (kernelModuleEnablerPreference.state == state) {
            return;
        }
        kernelModuleEnablerPreference.state = state;
        boolean isEnabled = kernelModuleEnablerPreference.isEnabled();
        boolean z = state.shouldEnableView;
        if (isEnabled != z) {
            kernelModuleEnablerPreference.setEnabled(z);
        }
        boolean z2 = kernelModuleEnablerPreference.mVisible;
        boolean z3 = state.visible;
        if (z2 != z3) {
            kernelModuleEnablerPreference.setVisible(z3);
        }
        kernelModuleEnablerPreference.notifyChanged();
    }

    @Override // androidx.preference.Preference
    public final CharSequence getSummary() {
        State state = this.state;
        if (state == State.UNKNOWN) {
            return "";
        }
        String string = this.mContext.getString(state.summaryResourceId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // androidx.preference.Preference
    public final CharSequence getTitle() {
        State state = this.state;
        if (state == State.UNKNOWN) {
            return "";
        }
        String string = this.mContext.getString(state.titleResourceId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // androidx.preference.Preference
    public final void onClick() {
        AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ResultKt.getActivity(this)), null, new Application$onCreate$4(this, (Continuation) null, 12), 3);
    }
}
