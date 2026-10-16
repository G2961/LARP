package com.portal.wg.lite.fragment;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.appcompat.app.AppCompatDelegateImpl;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.portal.wg.lite.databinding.TunnelListFragmentBinding;
import com.portal.wg.lite.service.VpnNotificationService;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelListFragment$onViewStateRestored$3$1 implements FlowCollector {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    public /* synthetic */ TunnelListFragment$onViewStateRestored$3$1(int i, Object obj) {
        this.$r8$classId = i;
        this.this$0 = obj;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, ContinuationImpl continuationImpl) {
        ExtendedFloatingActionButton extendedFloatingActionButton;
        int i;
        int i2 = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.this$0;
        switch (i2) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                TunnelListFragmentBinding tunnelListFragmentBinding = ((TunnelListFragment) obj2).binding;
                if (tunnelListFragmentBinding != null && (extendedFloatingActionButton = tunnelListFragmentBinding.warpFab) != null) {
                    if (booleanValue) {
                        i = 8;
                    } else {
                        i = 0;
                    }
                    extendedFloatingActionButton.setVisibility(i);
                }
                return unit;
            case 1:
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                Context context = ((TunnelListFragment) obj2).getContext();
                if (context != null) {
                    if (booleanValue2) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                            if (notificationManager != null) {
                                notificationManager.areNotificationsEnabled();
                            }
                            int i3 = VpnNotificationService.$r8$clinit;
                            AppCompatDelegateImpl.Api26Impl.start(context);
                        } else {
                            int i4 = VpnNotificationService.$r8$clinit;
                            AppCompatDelegateImpl.Api26Impl.start(context);
                        }
                    } else {
                        int i5 = VpnNotificationService.$r8$clinit;
                        context.stopService(new Intent(context, (Class<?>) VpnNotificationService.class));
                    }
                }
                return unit;
            default:
                ((Ref$ObjectRef) obj2).element = obj;
                throw new AbortFlowException(this);
        }
    }
}
