package com.portal.wg.lite.fragment;

import androidx.appcompat.view.ActionMode;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.fragment.app.FragmentManager$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class TunnelListFragment$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ TunnelListFragment f$0;

    public /* synthetic */ TunnelListFragment$$ExternalSyntheticLambda4(TunnelListFragment tunnelListFragment, int i) {
        this.$r8$classId = i;
        this.f$0 = tunnelListFragment;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0002. Please report as an issue. */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                FragmentManager$1 addCallback = (FragmentManager$1) obj;
                Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
                ActionMode actionMode = this.f$0.actionMode;
                if (actionMode != null) {
                    actionMode.finish();
                }
                return Unit.INSTANCE;
            case 1:
                this.f$0.showSnackbar((CharSequence) obj);
                return Unit.INSTANCE;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                this.f$0.showSnackbar((CharSequence) obj);
                return Unit.INSTANCE;
            default:
                this.f$0.showSnackbar((CharSequence) obj);
                return Unit.INSTANCE;
        }
    }
}
