package com.portal.wg.lite.fragment;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.ActionMode;
import androidx.core.view.MenuHostHelper;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager$1;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.snackbar.Snackbar;
import com.journeyapps.barcodescanner.ScanContract;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.Application$onCreate$2;
import com.portal.wg.lite.Application$onCreate$4;
import com.portal.wg.lite.R;
import com.portal.wg.lite.activity.LogViewerActivity$$ExternalSyntheticLambda1;
import com.portal.wg.lite.backend.Statistics;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.crypto.Key;
import com.portal.wg.lite.databinding.TunnelListFragmentBinding;
import com.portal.wg.lite.databinding.TunnelListItemBinding;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.model.TunnelManager;
import com.portal.wg.lite.model.TunnelManager$onCreate$1;
import com.portal.wg.lite.util.ErrorMessages;
import com.portal.wg.lite.util.QuantityFormatter;
import com.portal.wg.lite.util.WarpGenerator;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelListFragment extends BaseFragment {
    public ActionMode actionMode;
    public FragmentManager$1 backPressedCallback;
    public TunnelListFragmentBinding binding;
    public StandaloneCoroutine statsJob;
    public final MenuHostHelper actionModeListener = new MenuHostHelper(this);
    public final Fragment.AnonymousClass10 tunnelFileImportResultLauncher = (Fragment.AnonymousClass10) registerForActivityResult(new TunnelListFragment$$ExternalSyntheticLambda0(this, 0), new ScanContract(1));
    public final Fragment.AnonymousClass10 qrImportResultLauncher = (Fragment.AnonymousClass10) registerForActivityResult(new TunnelListFragment$$ExternalSyntheticLambda0(this, 1), new ScanContract(0));

    public static final void access$onTunnelDeletionFinished(TunnelListFragment tunnelListFragment, int i, Throwable th) {
        String quantityString;
        ContextWrapper activity = tunnelListFragment.getActivity();
        if (activity == null) {
            String str = Application.USER_AGENT;
            activity = ResultKt.get();
        }
        if (th == null) {
            quantityString = activity.getResources().getQuantityString(R.plurals.delete_success, i, Integer.valueOf(i));
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        } else {
            quantityString = activity.getResources().getQuantityString(R.plurals.delete_error, i, Integer.valueOf(i), ErrorMessages.get(th));
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            Log.e("AmneziaWG/TunnelListFragment", quantityString, th);
        }
        tunnelListFragment.showSnackbar(quantityString);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:43|44|(6:46|47|48|(3:50|51|52)(1:66)|(2:54|55)(1:57)|56)|69|70|(4:73|(3:75|76|77)(1:79)|78|71)|80|81|(1:83)(3:98|(4:101|(3:103|104|105)(1:107)|106|99)|108)|84|(1:88)|89|90|91|92|93|(5:95|17|18|19|(1:114)(0))|37|38) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(6:5|6|7|(1:(1:(5:(1:(1:(3:14|15|16)(2:115|116))(4:117|118|119|120))(4:121|122|123|124)|17|18|19|(5:21|(1:23)(2:25|(2:33|(6:40|41|(19:43|44|(6:46|47|48|(3:50|51|52)(1:66)|(2:54|55)(1:57)|56)|69|70|(4:73|(3:75|76|77)(1:79)|78|71)|80|81|(1:83)(3:98|(4:101|(3:103|104|105)(1:107)|106|99)|108)|84|(1:88)|89|90|91|92|93|(5:95|17|18|19|(1:114)(0))|37|38)|110|37|38)(1:35)))|24|19|(0)(0))(0))(20:125|126|44|(0)|69|70|(1:71)|80|81|(0)(0)|84|(2:86|88)|89|90|91|92|93|(0)|37|38))(2:127|128))(2:130|(1:136)(1:134))|129|(0)(0)))|141|6|7|(0)(0)|129|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x009c, code lost:
    
        if (r1 == r12) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0069, code lost:
    
        r5 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0238, code lost:
    
        if (kotlinx.coroutines.AwaitKt.withContext(r6, r11, r2) == r5) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0218, code lost:
    
        r14 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0219, code lost:
    
        r1 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01f5, code lost:
    
        r5 = r21;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ac A[Catch: all -> 0x0247, TryCatch #1 {all -> 0x0247, blocks: (B:15:0x003c, B:21:0x00ac, B:25:0x00b3, B:28:0x00be, B:31:0x00c3, B:33:0x00d7, B:61:0x01fb, B:35:0x021b, B:118:0x0053, B:128:0x007b, B:129:0x00a1, B:134:0x008c), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0115 A[Catch: all -> 0x0069, TRY_LEAVE, TryCatch #3 {all -> 0x0069, blocks: (B:44:0x00f1, B:46:0x0115, B:122:0x0063, B:126:0x0074), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0155 A[Catch: all -> 0x012b, TryCatch #4 {all -> 0x012b, blocks: (B:52:0x0123, B:54:0x0135, B:56:0x0138, B:70:0x0142, B:71:0x014d, B:73:0x0155, B:76:0x0164, B:81:0x0168, B:84:0x018e, B:86:0x01aa, B:88:0x01b2, B:89:0x01ce, B:98:0x0174, B:99:0x017a, B:101:0x0180), top: B:51:0x0123 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0174 A[Catch: all -> 0x012b, TryCatch #4 {all -> 0x012b, blocks: (B:52:0x0123, B:54:0x0135, B:56:0x0138, B:70:0x0142, B:71:0x014d, B:73:0x0155, B:76:0x0164, B:81:0x0168, B:84:0x018e, B:86:0x01aa, B:88:0x01b2, B:89:0x01ce, B:98:0x0174, B:99:0x017a, B:101:0x0180), top: B:51:0x0123 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00ce -> B:19:0x023c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0238 -> B:18:0x01f2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$updateTunnelStats(TunnelListFragment tunnelListFragment, ContinuationImpl continuationImpl) {
        TunnelListFragment$updateTunnelStats$1 tunnelListFragment$updateTunnelStats$1;
        int i;
        Unit unit;
        CoroutineSingletons coroutineSingletons;
        RecyclerView recyclerView;
        TextView textView;
        int i2;
        HandlerContext handlerContext;
        TunnelListFragment$updateTunnelStats$4 tunnelListFragment$updateTunnelStats$4;
        int i3;
        char c;
        RecyclerView recyclerView2;
        char c2;
        int length;
        int i4;
        Iterator it;
        Iterator it2;
        Comparable comparable;
        Long l;
        String string;
        Object withContext;
        CoroutineSingletons coroutineSingletons2;
        Long l2;
        ObservableTunnel observableTunnel;
        TextView textView2;
        RecyclerView recyclerView3;
        try {
            if (continuationImpl instanceof TunnelListFragment$updateTunnelStats$1) {
                tunnelListFragment$updateTunnelStats$1 = (TunnelListFragment$updateTunnelStats$1) continuationImpl;
                int i5 = tunnelListFragment$updateTunnelStats$1.label;
                if ((i5 & Integer.MIN_VALUE) != 0) {
                    tunnelListFragment$updateTunnelStats$1.label = i5 - Integer.MIN_VALUE;
                    Object obj = tunnelListFragment$updateTunnelStats$1.result;
                    i = tunnelListFragment$updateTunnelStats$1.label;
                    unit = Unit.INSTANCE;
                    char c3 = 4;
                    int i6 = 2;
                    int i7 = 0;
                    boolean z = true;
                    CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (i == 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 4) {
                                        if (i == 5) {
                                            i = tunnelListFragment$updateTunnelStats$1.I$1;
                                            i2 = tunnelListFragment$updateTunnelStats$1.I$0;
                                            recyclerView2 = tunnelListFragment$updateTunnelStats$1.L$0;
                                            ResultKt.throwOnFailure(obj);
                                            c2 = 5;
                                            c = 4;
                                            i3 = 0;
                                            coroutineSingletons = coroutineSingletons3;
                                        } else {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                    } else {
                                        i = tunnelListFragment$updateTunnelStats$1.I$1;
                                        i2 = tunnelListFragment$updateTunnelStats$1.I$0;
                                        recyclerView2 = tunnelListFragment$updateTunnelStats$1.L$0;
                                        ResultKt.throwOnFailure(obj);
                                        c = 4;
                                        i3 = 0;
                                        coroutineSingletons = coroutineSingletons3;
                                        c2 = 5;
                                    }
                                } else {
                                    i = tunnelListFragment$updateTunnelStats$1.I$1;
                                    i2 = tunnelListFragment$updateTunnelStats$1.I$0;
                                    TextView textView3 = tunnelListFragment$updateTunnelStats$1.L$5;
                                    RecyclerView recyclerView4 = tunnelListFragment$updateTunnelStats$1.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    coroutineSingletons = coroutineSingletons3;
                                    recyclerView2 = recyclerView4;
                                    c2 = 5;
                                    i3 = 0;
                                    c = 4;
                                }
                                boolean z2 = true;
                                i2++;
                                coroutineSingletons3 = coroutineSingletons;
                                i7 = i3;
                                c3 = c;
                                z = z2;
                                i6 = 2;
                                if (i2 >= i) {
                                    View childAt = recyclerView2.getChildAt(i2);
                                    if (childAt != null) {
                                        DataBinderMapperImpl dataBinderMapperImpl = DataBindingUtil.sMapper;
                                        TunnelListItemBinding tunnelListItemBinding = (TunnelListItemBinding) ViewDataBinding.getBinding(childAt);
                                        if (tunnelListItemBinding != null && (observableTunnel = tunnelListItemBinding.mItem) != null && (textView2 = (TextView) childAt.findViewById(R.id.tunnel_stats)) != null) {
                                            if (observableTunnel.state == Tunnel.State.UP) {
                                                try {
                                                } catch (Throwable unused) {
                                                    coroutineSingletons = coroutineSingletons3;
                                                    recyclerView = recyclerView2;
                                                    textView = textView2;
                                                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                                                    handlerContext = MainDispatcherLoader.dispatcher;
                                                    i3 = 0;
                                                    tunnelListFragment$updateTunnelStats$4 = new TunnelListFragment$updateTunnelStats$4(textView, null, i3);
                                                    tunnelListFragment$updateTunnelStats$1.L$0 = recyclerView;
                                                    tunnelListFragment$updateTunnelStats$1.L$5 = null;
                                                    tunnelListFragment$updateTunnelStats$1.I$0 = i2;
                                                    tunnelListFragment$updateTunnelStats$1.I$1 = i;
                                                    c = 4;
                                                    tunnelListFragment$updateTunnelStats$1.label = 4;
                                                    if (AwaitKt.withContext(handlerContext, tunnelListFragment$updateTunnelStats$4, tunnelListFragment$updateTunnelStats$1) != coroutineSingletons) {
                                                    }
                                                }
                                                tunnelListFragment$updateTunnelStats$1.L$0 = recyclerView2;
                                                tunnelListFragment$updateTunnelStats$1.L$5 = textView2;
                                                tunnelListFragment$updateTunnelStats$1.I$0 = i2;
                                                tunnelListFragment$updateTunnelStats$1.I$1 = i;
                                                tunnelListFragment$updateTunnelStats$1.label = i6;
                                                Object statisticsAsync = observableTunnel.getStatisticsAsync(tunnelListFragment$updateTunnelStats$1);
                                                if (statisticsAsync != coroutineSingletons3) {
                                                    recyclerView = recyclerView2;
                                                    textView = textView2;
                                                    obj = statisticsAsync;
                                                    Statistics statistics = (Statistics) obj;
                                                    long j = statistics.totalRx();
                                                    long j2 = statistics.totalTx();
                                                    Key[] keyArr = (Key[]) statistics.stats.keySet().toArray(new Key[i7]);
                                                    Intrinsics.checkNotNull(keyArr);
                                                    ArrayList arrayList = new ArrayList();
                                                    length = keyArr.length;
                                                    i4 = i7;
                                                    while (i4 < length) {
                                                        try {
                                                        } catch (Throwable unused2) {
                                                            coroutineSingletons2 = coroutineSingletons3;
                                                        }
                                                        Statistics.PeerStats peerStats = (Statistics.PeerStats) statistics.stats.get(keyArr[i4]);
                                                        if (peerStats != null) {
                                                            coroutineSingletons2 = coroutineSingletons3;
                                                            try {
                                                            } catch (Throwable unused3) {
                                                                coroutineSingletons = coroutineSingletons2;
                                                                DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                                                                handlerContext = MainDispatcherLoader.dispatcher;
                                                                i3 = 0;
                                                                tunnelListFragment$updateTunnelStats$4 = new TunnelListFragment$updateTunnelStats$4(textView, null, i3);
                                                                tunnelListFragment$updateTunnelStats$1.L$0 = recyclerView;
                                                                tunnelListFragment$updateTunnelStats$1.L$5 = null;
                                                                tunnelListFragment$updateTunnelStats$1.I$0 = i2;
                                                                tunnelListFragment$updateTunnelStats$1.I$1 = i;
                                                                c = 4;
                                                                tunnelListFragment$updateTunnelStats$1.label = 4;
                                                                if (AwaitKt.withContext(handlerContext, tunnelListFragment$updateTunnelStats$4, tunnelListFragment$updateTunnelStats$1) != coroutineSingletons) {
                                                                }
                                                            }
                                                            l2 = new Long(peerStats.latestHandshakeEpochMillis);
                                                        } else {
                                                            coroutineSingletons2 = coroutineSingletons3;
                                                            l2 = null;
                                                        }
                                                        if (l2 != null) {
                                                            arrayList.add(l2);
                                                        }
                                                        i4++;
                                                        coroutineSingletons3 = coroutineSingletons2;
                                                    }
                                                    CoroutineSingletons coroutineSingletons4 = coroutineSingletons3;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    it = arrayList.iterator();
                                                    while (it.hasNext()) {
                                                        Object next = it.next();
                                                        if (((Number) next).longValue() > 0) {
                                                            arrayList2.add(next);
                                                        }
                                                    }
                                                    it2 = arrayList2.iterator();
                                                    if (it2.hasNext()) {
                                                        comparable = null;
                                                    } else {
                                                        comparable = (Comparable) it2.next();
                                                        while (it2.hasNext()) {
                                                            Comparable comparable2 = (Comparable) it2.next();
                                                            if (comparable.compareTo(comparable2) < 0) {
                                                                comparable = comparable2;
                                                            }
                                                        }
                                                    }
                                                    l = (Long) comparable;
                                                    string = tunnelListFragment.getString(R.string.tunnel_list_stats, QuantityFormatter.formatBytes(j2), QuantityFormatter.formatBytes(j));
                                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                                    if (l != null && l.longValue() > 0) {
                                                        string = string + "\n" + QuantityFormatter.formatEpochAgo(l.longValue());
                                                    }
                                                    DefaultScheduler defaultScheduler3 = Dispatchers.Default;
                                                    HandlerContext handlerContext2 = MainDispatcherLoader.dispatcher;
                                                    Application$onCreate$2 application$onCreate$2 = new Application$onCreate$2(textView, string, null, 6);
                                                    tunnelListFragment$updateTunnelStats$1.L$0 = recyclerView;
                                                    tunnelListFragment$updateTunnelStats$1.L$5 = textView;
                                                    tunnelListFragment$updateTunnelStats$1.I$0 = i2;
                                                    tunnelListFragment$updateTunnelStats$1.I$1 = i;
                                                    tunnelListFragment$updateTunnelStats$1.label = 3;
                                                    withContext = AwaitKt.withContext(handlerContext2, application$onCreate$2, tunnelListFragment$updateTunnelStats$1);
                                                    coroutineSingletons = coroutineSingletons4;
                                                    if (withContext != coroutineSingletons) {
                                                        recyclerView2 = recyclerView;
                                                        c2 = 5;
                                                        i3 = 0;
                                                        c = 4;
                                                        boolean z22 = true;
                                                        i2++;
                                                        coroutineSingletons3 = coroutineSingletons;
                                                        i7 = i3;
                                                        c3 = c;
                                                        z = z22;
                                                        i6 = 2;
                                                        if (i2 >= i) {
                                                            return unit;
                                                        }
                                                    }
                                                    return coroutineSingletons;
                                                }
                                                coroutineSingletons = coroutineSingletons3;
                                                return coroutineSingletons;
                                            }
                                            c = c3;
                                            i3 = i7;
                                            coroutineSingletons = coroutineSingletons3;
                                            DefaultScheduler defaultScheduler4 = Dispatchers.Default;
                                            HandlerContext handlerContext3 = MainDispatcherLoader.dispatcher;
                                            TunnelListFragment$updateTunnelStats$4 tunnelListFragment$updateTunnelStats$42 = new TunnelListFragment$updateTunnelStats$4(textView2, null, 1);
                                            tunnelListFragment$updateTunnelStats$1.L$0 = recyclerView2;
                                            tunnelListFragment$updateTunnelStats$1.L$5 = null;
                                            tunnelListFragment$updateTunnelStats$1.I$0 = i2;
                                            tunnelListFragment$updateTunnelStats$1.I$1 = i;
                                            c2 = 5;
                                            tunnelListFragment$updateTunnelStats$1.label = 5;
                                        }
                                    }
                                    i3 = i7;
                                    z22 = z;
                                    coroutineSingletons = coroutineSingletons3;
                                    c2 = 5;
                                    c = c3;
                                    i2++;
                                    coroutineSingletons3 = coroutineSingletons;
                                    i7 = i3;
                                    c3 = c;
                                    z = z22;
                                    i6 = 2;
                                    if (i2 >= i) {
                                    }
                                }
                            } else {
                                i = tunnelListFragment$updateTunnelStats$1.I$1;
                                i2 = tunnelListFragment$updateTunnelStats$1.I$0;
                                textView = tunnelListFragment$updateTunnelStats$1.L$5;
                                recyclerView = tunnelListFragment$updateTunnelStats$1.L$0;
                                ResultKt.throwOnFailure(obj);
                                Statistics statistics2 = (Statistics) obj;
                                long j3 = statistics2.totalRx();
                                long j22 = statistics2.totalTx();
                                Key[] keyArr2 = (Key[]) statistics2.stats.keySet().toArray(new Key[i7]);
                                Intrinsics.checkNotNull(keyArr2);
                                ArrayList arrayList3 = new ArrayList();
                                length = keyArr2.length;
                                i4 = i7;
                                while (i4 < length) {
                                }
                                CoroutineSingletons coroutineSingletons42 = coroutineSingletons3;
                                ArrayList arrayList22 = new ArrayList();
                                it = arrayList3.iterator();
                                while (it.hasNext()) {
                                }
                                it2 = arrayList22.iterator();
                                if (it2.hasNext()) {
                                }
                                l = (Long) comparable;
                                string = tunnelListFragment.getString(R.string.tunnel_list_stats, QuantityFormatter.formatBytes(j22), QuantityFormatter.formatBytes(j3));
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                if (l != null) {
                                    string = string + "\n" + QuantityFormatter.formatEpochAgo(l.longValue());
                                }
                                DefaultScheduler defaultScheduler32 = Dispatchers.Default;
                                HandlerContext handlerContext22 = MainDispatcherLoader.dispatcher;
                                Application$onCreate$2 application$onCreate$22 = new Application$onCreate$2(textView, string, null, 6);
                                tunnelListFragment$updateTunnelStats$1.L$0 = recyclerView;
                                tunnelListFragment$updateTunnelStats$1.L$5 = textView;
                                tunnelListFragment$updateTunnelStats$1.I$0 = i2;
                                tunnelListFragment$updateTunnelStats$1.I$1 = i;
                                tunnelListFragment$updateTunnelStats$1.label = 3;
                                withContext = AwaitKt.withContext(handlerContext22, application$onCreate$22, tunnelListFragment$updateTunnelStats$1);
                                coroutineSingletons = coroutineSingletons42;
                                if (withContext != coroutineSingletons) {
                                }
                                return coroutineSingletons;
                            }
                        } else {
                            recyclerView3 = tunnelListFragment$updateTunnelStats$1.L$0;
                            ResultKt.throwOnFailure(obj);
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        TunnelListFragmentBinding tunnelListFragmentBinding = tunnelListFragment.binding;
                        if (tunnelListFragmentBinding != null && (recyclerView3 = tunnelListFragmentBinding.tunnelList) != null) {
                            String str = Application.USER_AGENT;
                            TunnelManager tunnelManager = ResultKt.getTunnelManager();
                            tunnelListFragment$updateTunnelStats$1.L$0 = recyclerView3;
                            tunnelListFragment$updateTunnelStats$1.label = 1;
                            obj = tunnelManager.tunnels.awaitInternal(tunnelListFragment$updateTunnelStats$1);
                        } else {
                            return unit;
                        }
                    }
                    recyclerView2 = recyclerView3;
                    i2 = 0;
                    i = recyclerView3.getChildCount();
                    if (i2 >= i) {
                    }
                }
            }
            if (i == 0) {
            }
            recyclerView2 = recyclerView3;
            i2 = 0;
            i = recyclerView3.getChildCount();
            if (i2 >= i) {
            }
        } catch (Throwable unused4) {
            return unit;
        }
        tunnelListFragment$updateTunnelStats$1 = new TunnelListFragment$updateTunnelStats$1(tunnelListFragment, continuationImpl);
        Object obj2 = tunnelListFragment$updateTunnelStats$1.result;
        i = tunnelListFragment$updateTunnelStats$1.label;
        unit = Unit.INSTANCE;
        char c32 = 4;
        int i62 = 2;
        int i72 = 0;
        boolean z3 = true;
        CoroutineSingletons coroutineSingletons32 = CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    public final void handleWarpGeneration() {
        Pair pair;
        Context requireContext = requireContext();
        List list = WarpGenerator.MIRRORS;
        SharedPreferences sharedPreferences = requireContext.getSharedPreferences("warp_generator_prefs", 0);
        long j = sharedPreferences.getLong("last_success_time", 0L);
        long j2 = sharedPreferences.getLong("last_failure_time", 0L);
        long currentTimeMillis = System.currentTimeMillis();
        long j3 = (j + 3600000) - currentTimeMillis;
        long j4 = (j2 + 180000) - currentTimeMillis;
        if (j3 > 0) {
            pair = new Pair(Boolean.FALSE, Long.valueOf(j3));
        } else if (j4 > 0) {
            pair = new Pair(Boolean.FALSE, Long.valueOf(j4));
        } else {
            pair = new Pair(Boolean.TRUE, 0L);
        }
        boolean booleanValue = ((Boolean) pair.first).booleanValue();
        long longValue = ((Number) pair.second).longValue();
        if (!booleanValue) {
            long j5 = 60000;
            String string = getString(R.string.warp_cooldown, Integer.valueOf((int) (longValue / j5)), Integer.valueOf((int) ((longValue % j5) / 1000)));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            showSnackbar(string);
            return;
        }
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(requireContext);
        AlertController.AlertParams alertParams = (AlertController.AlertParams) materialAlertDialogBuilder.P;
        alertParams.mTitle = alertParams.mContext.getText(R.string.generate_warp_title);
        alertParams.mMessage = alertParams.mContext.getText(R.string.generating_warp);
        alertParams.mCancelable = false;
        AlertDialog create = materialAlertDialogBuilder.create();
        create.show();
        AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, new TunnelManager$onCreate$1(requireContext, create, this, null, 6), 3);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i = TunnelListFragmentBinding.$r8$clinit;
        this.binding = (TunnelListFragmentBinding) DataBindingUtil.inflate(R.layout.tunnel_list_fragment, inflater, viewGroup);
        AddTunnelsSheet addTunnelsSheet = new AddTunnelsSheet();
        TunnelListFragmentBinding tunnelListFragmentBinding = this.binding;
        int i2 = 0;
        if (tunnelListFragmentBinding != null) {
            tunnelListFragmentBinding.warpFab.setOnClickListener(new TunnelListFragment$$ExternalSyntheticLambda2(i2, this));
            tunnelListFragmentBinding.createFab.setOnClickListener(new LogViewerActivity$$ExternalSyntheticLambda1(this, 2, addTunnelsSheet));
            tunnelListFragmentBinding.executePendingBindings();
        }
        OnBackPressedDispatcher onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        Intrinsics.checkNotNullExpressionValue(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
        FragmentManager$1 fragmentManager$1 = new FragmentManager$1(new TunnelListFragment$$ExternalSyntheticLambda4(this, i2));
        onBackPressedDispatcher.addCallback(this, fragmentManager$1);
        this.backPressedCallback = fragmentManager$1;
        fragmentManager$1.setEnabled(false);
        TunnelListFragmentBinding tunnelListFragmentBinding2 = this.binding;
        if (tunnelListFragmentBinding2 != null) {
            return tunnelListFragmentBinding2.mRoot;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.binding = null;
        this.mCalled = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        StandaloneCoroutine standaloneCoroutine = this.statsJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.statsJob = null;
        this.mCalled = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        this.mCalled = true;
        StandaloneCoroutine standaloneCoroutine = this.statsJob;
        Continuation continuation = null;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.statsJob = AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, new TunnelListFragment$startStatsPolling$1(this, continuation, 0), 3);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        MenuHostHelper menuHostHelper = this.actionModeListener;
        menuHostHelper.getClass();
        bundle.putIntegerArrayList("CHECKED_ITEMS", new ArrayList<>((HashSet) menuHostHelper.mOnInvalidateMenuCallback));
    }

    @Override // com.portal.wg.lite.fragment.BaseFragment
    public final void onSelectedTunnelChanged(ObservableTunnel observableTunnel, ObservableTunnel observableTunnel2) {
        if (this.binding == null) {
            return;
        }
        AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, new TunnelManager$onCreate$1(observableTunnel2, this, observableTunnel, null, 7), 3);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ArrayList<Integer> integerArrayList;
        Intrinsics.checkNotNullParameter(view, "view");
        if (bundle != null && (integerArrayList = bundle.getIntegerArrayList("CHECKED_ITEMS")) != null) {
            Iterator<Integer> it = integerArrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Integer next = it.next();
                Intrinsics.checkNotNull(next);
                this.actionModeListener.setItemChecked(next.intValue(), true);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
        if (this.binding == null) {
            return;
        }
        Continuation continuation = null;
        AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, new Application$onCreate$4(this, continuation, 7), 3);
        TunnelListFragmentBinding tunnelListFragmentBinding = this.binding;
        Intrinsics.checkNotNull(tunnelListFragmentBinding);
        tunnelListFragmentBinding.setRowConfigurationHandler(new TunnelListFragment$onViewStateRestored$2(this));
        AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, new TunnelListFragment$startStatsPolling$1(this, continuation, 1), 3);
        AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, new TunnelListFragment$startStatsPolling$1(this, continuation, 2), 3);
    }

    public final void showSnackbar(CharSequence charSequence) {
        TunnelListFragmentBinding tunnelListFragmentBinding = this.binding;
        if (tunnelListFragmentBinding != null) {
            Snackbar make = Snackbar.make(tunnelListFragmentBinding.mainContainer, charSequence, 0);
            make.setAnchorView(tunnelListFragmentBinding.createFab);
            make.show();
        } else {
            Context activity = getActivity();
            if (activity == null) {
                String str = Application.USER_AGENT;
                activity = ResultKt.get();
            }
            Toast.makeText(activity, charSequence, 0).show();
        }
    }
}
