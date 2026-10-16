package com.portal.wg.lite.model;

import android.util.Log;
import androidx.datastore.core.SingleProcessDataStore;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.fragment.app.Fragment;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.Application$determineBackend$3$1;
import com.portal.wg.lite.backend.Backend;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.databinding.Keyed;
import com.portal.wg.lite.databinding.ObservableSortedKeyedArrayList;
import com.portal.wg.lite.util.UserKnobs;
import com.portal.wg.lite.util.UserKnobs$special$$inlined$map$1;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelManager$onTunnelsLoaded$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public int label;
    public final /* synthetic */ TunnelManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TunnelManager$onTunnelsLoaded$1(TunnelManager tunnelManager, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.this$0 = tunnelManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new TunnelManager$onTunnelsLoaded$1(this.this$0, continuation, 0);
            case 1:
                return new TunnelManager$onTunnelsLoaded$1(this.this$0, continuation, 1);
            default:
                return new TunnelManager$onTunnelsLoaded$1(this.this$0, continuation, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.$r8$classId) {
            case 0:
                return ((TunnelManager$onTunnelsLoaded$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((TunnelManager$onTunnelsLoaded$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((TunnelManager$onTunnelsLoaded$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f6, code lost:
    
        if (r5.restoreState(true, r9) == r7) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00d5, code lost:
    
        if (r10 == r7) goto L64;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Tunnel.State state;
        int i = this.$r8$classId;
        Keyed keyed = null;
        Object[] objArr = 0;
        int i2 = 2;
        Unit unit = Unit.INSTANCE;
        TunnelManager tunnelManager = this.this$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (i) {
            case 0:
                ObservableSortedKeyedArrayList observableSortedKeyedArrayList = tunnelManager.tunnelMap;
                int i3 = this.label;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            ResultKt.throwOnFailure(obj);
                            tunnelManager.tunnels.makeCompleting$kotlinx_coroutines_core(observableSortedKeyedArrayList);
                            return unit;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    Preferences$Key preferences$Key = UserKnobs.ENABLE_KERNEL_MODULE;
                    String str = Application.USER_AGENT;
                    UserKnobs$special$$inlined$map$1 userKnobs$special$$inlined$map$1 = new UserKnobs$special$$inlined$map$1(((SingleProcessDataStore) ((Fragment.AnonymousClass7) ResultKt.getPreferencesDataStore()).this$0).data, 5);
                    this.label = 1;
                    obj = FlowKt.first(userKnobs$special$$inlined$map$1, this);
                    break;
                }
                String str2 = (String) obj;
                if (str2 != null) {
                    int indexOfKey = observableSortedKeyedArrayList.indexOfKey(str2);
                    if (indexOfKey >= 0) {
                        keyed = (Keyed) observableSortedKeyedArrayList.get(indexOfKey);
                    }
                    TunnelManager.access$setLastUsedTunnel(tunnelManager, (ObservableTunnel) keyed);
                }
                tunnelManager.haveLoaded = true;
                this.label = 2;
                break;
            case 1:
                int i4 = this.label;
                try {
                    if (i4 != 0) {
                        if (i4 == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        DefaultIoScheduler defaultIoScheduler = Dispatchers.IO;
                        Application$determineBackend$3$1 application$determineBackend$3$1 = new Application$determineBackend$3$1(i2, objArr == true ? 1 : 0, i2);
                        this.label = 1;
                        obj = AwaitKt.withContext(defaultIoScheduler, application$determineBackend$3$1, this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    Set set = (Set) obj;
                    Iterator<E> it = tunnelManager.tunnelMap.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        ObservableTunnel observableTunnel = (ObservableTunnel) it.next();
                        if (set.contains(observableTunnel.name)) {
                            state = Tunnel.State.UP;
                        } else {
                            state = Tunnel.State.DOWN;
                        }
                        observableTunnel.onStateChanged(state);
                    }
                    return unit;
                } catch (Throwable th) {
                    Log.e("AmneziaWG/TunnelManager", Log.getStackTraceString(th));
                    return unit;
                }
            default:
                int i5 = this.label;
                try {
                    if (i5 != 0) {
                        if (i5 == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        String str3 = Application.USER_AGENT;
                        this.label = 1;
                        obj = ResultKt.getBackend(this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    ((Backend) obj).setStatusCallback(new SafeFlow(11, tunnelManager));
                    return unit;
                } catch (Throwable th2) {
                    Log.e("AmneziaWG/TunnelManager", "Failed to setup status callbacks", th2);
                    return unit;
                }
        }
    }
}
