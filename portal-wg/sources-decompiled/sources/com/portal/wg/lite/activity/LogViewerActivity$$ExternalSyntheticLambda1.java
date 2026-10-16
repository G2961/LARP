package com.portal.wg.lite.activity;

import android.view.View;
import androidx.activity.result.ActivityResultRegistry$2;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.material.textview.MaterialTextView;
import com.portal.wg.lite.activity.LogViewerActivity;
import com.portal.wg.lite.fragment.AddTunnelsSheet;
import com.portal.wg.lite.fragment.TunnelListFragment;
import com.portal.wg.lite.fragment.TunnelListFragment$$ExternalSyntheticLambda0;
import com.portal.wg.lite.model.TunnelManager$create$2;
import java.util.regex.Pattern;
import kotlinx.coroutines.AwaitKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class LogViewerActivity$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ LogViewerActivity$$ExternalSyntheticLambda1(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        Object obj = this.f$1;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                LogViewerActivity logViewerActivity = (LogViewerActivity) obj2;
                Pattern pattern = LogViewerActivity.THREADTIME_LINE;
                AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(logViewerActivity), null, new TunnelManager$create$2(logViewerActivity, (ActivityResultRegistry$2) obj, null), 3);
                return;
            case 1:
                ((MaterialTextView) obj2).setSingleLine(!r1.isSingleLine);
                ((LogViewerActivity.LogEntryAdapter.ViewHolder) obj).isSingleLine = !r1.isSingleLine;
                return;
            default:
                TunnelListFragment tunnelListFragment = (TunnelListFragment) obj2;
                AddTunnelsSheet addTunnelsSheet = (AddTunnelsSheet) obj;
                if (tunnelListFragment.getChildFragmentManager().findFragmentByTag("BOTTOM_SHEET") == null) {
                    tunnelListFragment.getChildFragmentManager().setFragmentResultListener("request_new_tunnel", tunnelListFragment.getViewLifecycleOwner(), new TunnelListFragment$$ExternalSyntheticLambda0(tunnelListFragment, 2));
                    FragmentManagerImpl childFragmentManager = tunnelListFragment.getChildFragmentManager();
                    addTunnelsSheet.mDismissed = false;
                    addTunnelsSheet.mShownByMe = true;
                    childFragmentManager.getClass();
                    BackStackRecord backStackRecord = new BackStackRecord(childFragmentManager);
                    backStackRecord.mReorderingAllowed = true;
                    backStackRecord.doAddOp(0, addTunnelsSheet, "BOTTOM_SHEET", 1);
                    if (!backStackRecord.mAddToBackStack) {
                        backStackRecord.mAllowAddToBackStack = false;
                        backStackRecord.mManager.execSingleAction(backStackRecord, false);
                        return;
                    }
                    throw new IllegalStateException("This transaction is already being added to the back stack");
                }
                return;
        }
    }
}
