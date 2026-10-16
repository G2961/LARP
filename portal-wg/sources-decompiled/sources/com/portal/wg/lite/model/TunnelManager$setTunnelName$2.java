package com.portal.wg.lite.model;

import com.portal.wg.lite.Application;
import com.portal.wg.lite.R;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.databinding.Keyed;
import com.portal.wg.lite.databinding.ObservableSortedKeyedArrayList;
import com.portal.wg.lite.model.TunnelManager$create$2;
import com.portal.wg.lite.model.TunnelManager$delete$2;
import java.io.Serializable;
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
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelManager$setTunnelName$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $name;
    public final /* synthetic */ ObservableTunnel $tunnel;
    public Tunnel.State L$0;
    public Serializable L$1;
    public String L$2;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ TunnelManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TunnelManager$setTunnelName$2(ObservableTunnel observableTunnel, TunnelManager tunnelManager, String str, Continuation continuation) {
        super(2, continuation);
        this.$name = str;
        this.this$0 = tunnelManager;
        this.$tunnel = observableTunnel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TunnelManager$setTunnelName$2(this.$tunnel, this.this$0, this.$name, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TunnelManager$setTunnelName$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d2, code lost:
    
        if (kotlinx.coroutines.AwaitKt.withContext(r0, r5, r16) == r13) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bd A[Catch: all -> 0x0044, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:21:0x003f, B:28:0x00bd), top: B:2:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f3  */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Tunnel.State state;
        boolean z2;
        TunnelManager tunnelManager = this.this$0;
        Application application = tunnelManager.context;
        ObservableSortedKeyedArrayList observableSortedKeyedArrayList = tunnelManager.tunnelMap;
        ?? r4 = this.label;
        Tunnel.State state2 = Tunnel.State.UP;
        String name = this.$name;
        ObservableTunnel observableTunnel = this.$tunnel;
        ?? r12 = 0;
        r12 = 0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            try {
            } catch (Throwable th) {
                th = th;
                this.L$0 = null;
                this.L$1 = th;
                this.L$2 = name;
                this.Z$0 = r4;
                this.label = 4;
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                if (AwaitKt.withContext(MainDispatcherLoader.dispatcher.immediate, new TunnelManager$getTunnelState$2(observableTunnel, null, 0), this) != coroutineSingletons) {
                    r12 = th;
                    z = r4;
                    r4 = z;
                    observableSortedKeyedArrayList.add((Keyed) observableTunnel);
                    if (r4 != 0) {
                    }
                    if (r12 == 0) {
                    }
                }
                return coroutineSingletons;
            }
        } catch (Throwable th2) {
            th = th2;
            name = null;
            this.L$0 = null;
            this.L$1 = th;
            this.L$2 = name;
            this.Z$0 = r4;
            this.label = 4;
            DefaultScheduler defaultScheduler2 = Dispatchers.Default;
            if (AwaitKt.withContext(MainDispatcherLoader.dispatcher.immediate, new TunnelManager$getTunnelState$2(observableTunnel, null, 0), this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (r4 != 0) {
            if (r4 != 1) {
                if (r4 != 2) {
                    if (r4 != 3) {
                        if (r4 == 4) {
                            z = this.Z$0;
                            String str = this.L$2;
                            Throwable th3 = (Throwable) this.L$1;
                            ResultKt.throwOnFailure(obj);
                            name = str;
                            r12 = th3;
                            r4 = z;
                            observableSortedKeyedArrayList.add((Keyed) observableTunnel);
                            if (r4 != 0) {
                                TunnelManager.access$setLastUsedTunnel(tunnelManager, observableTunnel);
                            }
                            if (r12 == 0) {
                                Intrinsics.checkNotNull(name);
                                return name;
                            }
                            throw r12;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z3 = this.Z$0;
                    name = (String) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    r4 = z3;
                    observableSortedKeyedArrayList.add((Keyed) observableTunnel);
                    if (r4 != 0) {
                    }
                    if (r12 == 0) {
                    }
                } else {
                    boolean z4 = this.Z$0;
                    state = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    r4 = z4;
                    observableTunnel.getClass();
                    Intrinsics.checkNotNullParameter(name, "name");
                    observableTunnel.name = name;
                    observableTunnel.notifyPropertyChanged(30);
                    if (state == state2) {
                        DefaultIoScheduler defaultIoScheduler = Dispatchers.IO;
                        TunnelManager$delete$2.AnonymousClass1 anonymousClass1 = new TunnelManager$delete$2.AnonymousClass1(observableTunnel, r12, 11);
                        this.L$0 = null;
                        this.L$1 = name;
                        this.Z$0 = r4;
                        this.label = 3;
                        r4 = r4;
                    }
                    observableSortedKeyedArrayList.add((Keyed) observableTunnel);
                    if (r4 != 0) {
                    }
                    if (r12 == 0) {
                    }
                }
            } else {
                boolean z5 = this.Z$0;
                state = this.L$0;
                ResultKt.throwOnFailure(obj);
                z2 = z5;
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (Tunnel.NAME_PATTERN.matcher(name).matches()) {
                if (observableSortedKeyedArrayList.indexOfKey(name) < 0) {
                    state = observableTunnel.state;
                    boolean equals = observableTunnel.equals(tunnelManager.lastUsedTunnel);
                    if (equals) {
                        TunnelManager.access$setLastUsedTunnel(tunnelManager, null);
                    }
                    observableSortedKeyedArrayList.remove(observableTunnel);
                    z2 = equals;
                    if (state == state2) {
                        DefaultIoScheduler defaultIoScheduler2 = Dispatchers.IO;
                        TunnelManager$delete$2.AnonymousClass1 anonymousClass12 = new TunnelManager$delete$2.AnonymousClass1(observableTunnel, r12, 10);
                        this.L$0 = state;
                        this.Z$0 = equals;
                        this.label = 1;
                        z2 = equals;
                        if (AwaitKt.withContext(defaultIoScheduler2, anonymousClass12, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    throw new IllegalArgumentException(application.getString(R.string.tunnel_error_already_exists, name));
                }
            } else {
                throw new IllegalArgumentException(application.getString(R.string.tunnel_error_invalid_name));
            }
        }
        DefaultIoScheduler defaultIoScheduler3 = Dispatchers.IO;
        TunnelManager$create$2.AnonymousClass1 anonymousClass13 = new TunnelManager$create$2.AnonymousClass1(observableTunnel, tunnelManager, name, (Continuation) null);
        this.L$0 = state;
        this.Z$0 = z2;
        this.label = 2;
        r4 = z2;
        if (AwaitKt.withContext(defaultIoScheduler3, anonymousClass13, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        observableTunnel.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        observableTunnel.name = name;
        observableTunnel.notifyPropertyChanged(30);
        if (state == state2) {
        }
        observableSortedKeyedArrayList.add((Keyed) observableTunnel);
        if (r4 != 0) {
        }
        if (r12 == 0) {
        }
    }
}
