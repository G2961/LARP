package com.portal.wg.lite.widget;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.portal.wg.lite.fragment.TunnelDetailFragment;
import com.portal.wg.lite.fragment.TunnelListFragment;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.SafeFlow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ToggleSwitch extends MaterialSwitch {
    public boolean isRestoringState;
    public SafeFlow listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToggleSwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.isRestoringState = true;
        super.onRestoreInstanceState(state);
        this.isRestoringState = false;
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.Checkable
    public final void setChecked(boolean z) {
        if (z == isChecked()) {
            return;
        }
        if (!this.isRestoringState && this.listener != null) {
            setEnabled(false);
            SafeFlow safeFlow = this.listener;
            Intrinsics.checkNotNull(safeFlow);
            switch (safeFlow.$r8$classId) {
                case 9:
                    ((TunnelDetailFragment) safeFlow.block).setTunnelState(this, z);
                    return;
                default:
                    ((TunnelListFragment) safeFlow.block).setTunnelState(this, z);
                    return;
            }
        }
        super.setChecked(z);
    }

    public final void setCheckedInternal(boolean z) {
        super.setChecked(z);
        setEnabled(true);
    }
}
