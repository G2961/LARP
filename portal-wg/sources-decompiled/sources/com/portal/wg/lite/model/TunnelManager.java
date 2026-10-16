package com.portal.wg.lite.model;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.databinding.BaseObservable;
import androidx.datastore.core.SingleProcessDataStore;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentKt;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.Application$onCreate$2;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.config.Config;
import com.portal.wg.lite.configStore.FileConfigStore;
import com.portal.wg.lite.databinding.ObservableSortedKeyedArrayList;
import com.portal.wg.lite.model.TunnelManager$delete$2;
import com.portal.wg.lite.util.UserKnobs;
import com.portal.wg.lite.util.UserKnobs$special$$inlined$map$1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelManager extends BaseObservable {
    public final FileConfigStore configStore;
    public final Application context;
    public boolean haveLoaded;
    public ObservableTunnel lastUsedTunnel;
    public final ObservableSortedKeyedArrayList tunnelMap;
    public final CompletableDeferredImpl tunnels = AwaitKt.CompletableDeferred$default();

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class IntentReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            AwaitKt.launch$default(ResultKt.getApplicationScope(this), null, new TunnelManager$IntentReceiver$onReceive$1(intent, context, null), 3);
        }
    }

    public TunnelManager(FileConfigStore fileConfigStore) {
        this.configStore = fileConfigStore;
        String str = Application.USER_AGENT;
        this.context = ResultKt.get();
        this.tunnelMap = new ObservableSortedKeyedArrayList();
    }

    public static final void access$setLastUsedTunnel(TunnelManager tunnelManager, ObservableTunnel observableTunnel) {
        if (Intrinsics.areEqual(observableTunnel, tunnelManager.lastUsedTunnel)) {
            return;
        }
        tunnelManager.lastUsedTunnel = observableTunnel;
        tunnelManager.notifyPropertyChanged(27);
        AwaitKt.launch$default(ResultKt.getApplicationScope(tunnelManager), null, new TunnelManager$delete$2.AnonymousClass1(observableTunnel, null, 9), 3);
    }

    public final Object create(String str, Config config, SuspendLambda suspendLambda) {
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        return AwaitKt.withContext(MainDispatcherLoader.dispatcher.immediate, new TunnelManager$create$2(str, this, config, (Continuation) null), suspendLambda);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
    
        if (((java.lang.Boolean) r10).booleanValue() != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0094, code lost:
    
        if (r10 == r6) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006a, code lost:
    
        if (r10 == r6) goto L74;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object restoreState(boolean z, ContinuationImpl continuationImpl) {
        TunnelManager$restoreState$1 tunnelManager$restoreState$1;
        int i;
        if (continuationImpl instanceof TunnelManager$restoreState$1) {
            tunnelManager$restoreState$1 = (TunnelManager$restoreState$1) continuationImpl;
            int i2 = tunnelManager$restoreState$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tunnelManager$restoreState$1.label = i2 - Integer.MIN_VALUE;
                Object obj = tunnelManager$restoreState$1.result;
                i = tunnelManager$restoreState$1.label;
                Unit unit = Unit.INSTANCE;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (i == 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                ResultKt.throwOnFailure(obj);
                                return unit;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z = tunnelManager$restoreState$1.Z$0;
                        ResultKt.throwOnFailure(obj);
                        Set set = (Set) obj;
                        if (!set.isEmpty()) {
                            DefaultIoScheduler defaultIoScheduler = Dispatchers.IO;
                            TunnelManager$onCreate$1 tunnelManager$onCreate$1 = new TunnelManager$onCreate$1(this, set, (Continuation) null);
                            tunnelManager$restoreState$1.Z$0 = z;
                            tunnelManager$restoreState$1.label = 3;
                            if (AwaitKt.withContext(defaultIoScheduler, tunnelManager$onCreate$1, tunnelManager$restoreState$1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                        return unit;
                    }
                    z = tunnelManager$restoreState$1.Z$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    if (this.haveLoaded) {
                        if (!z) {
                            Preferences$Key preferences$Key = UserKnobs.ENABLE_KERNEL_MODULE;
                            String str = Application.USER_AGENT;
                            UserKnobs$special$$inlined$map$1 userKnobs$special$$inlined$map$1 = new UserKnobs$special$$inlined$map$1(((SingleProcessDataStore) ((Fragment.AnonymousClass7) ResultKt.getPreferencesDataStore()).this$0).data, 4);
                            tunnelManager$restoreState$1.Z$0 = z;
                            tunnelManager$restoreState$1.label = 1;
                            obj = FlowKt.first(userKnobs$special$$inlined$map$1, tunnelManager$restoreState$1);
                        }
                        Preferences$Key preferences$Key2 = UserKnobs.ENABLE_KERNEL_MODULE;
                        String str2 = Application.USER_AGENT;
                        UserKnobs$special$$inlined$map$1 userKnobs$special$$inlined$map$12 = new UserKnobs$special$$inlined$map$1(((SingleProcessDataStore) ((Fragment.AnonymousClass7) ResultKt.getPreferencesDataStore()).this$0).data, 6);
                        tunnelManager$restoreState$1.Z$0 = z;
                        tunnelManager$restoreState$1.label = 2;
                        obj = FlowKt.first(userKnobs$special$$inlined$map$12, tunnelManager$restoreState$1);
                    }
                    return unit;
                }
            }
        }
        tunnelManager$restoreState$1 = new TunnelManager$restoreState$1(this, continuationImpl);
        Object obj2 = tunnelManager$restoreState$1.result;
        i = tunnelManager$restoreState$1.label;
        Unit unit2 = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i == 0) {
        }
    }

    public final Object saveState(SuspendLambda suspendLambda) {
        Preferences$Key preferences$Key = UserKnobs.ENABLE_KERNEL_MODULE;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.tunnelMap.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((ObservableTunnel) next).state == Tunnel.State.UP) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((ObservableTunnel) it2.next()).name);
        }
        Set set = CollectionsKt.toSet(arrayList2);
        String str = Application.USER_AGENT;
        Object edit = FragmentKt.edit(ResultKt.getPreferencesDataStore(), new Application$onCreate$2(set, null, 13), suspendLambda);
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (edit != coroutineSingletons) {
            edit = unit;
        }
        if (edit == coroutineSingletons) {
            return edit;
        }
        return unit;
    }

    public final Object setTunnelState(ObservableTunnel observableTunnel, Tunnel.State state, SuspendLambda suspendLambda) {
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        return AwaitKt.withContext(MainDispatcherLoader.dispatcher.immediate, new TunnelManager$create$2(observableTunnel, this, state, (Continuation) null), suspendLambda);
    }
}
