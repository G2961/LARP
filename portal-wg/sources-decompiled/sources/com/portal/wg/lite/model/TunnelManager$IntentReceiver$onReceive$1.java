package com.portal.wg.lite.model;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import androidx.datastore.core.SingleProcessDataStore;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.fragment.app.Fragment;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.databinding.Keyed;
import com.portal.wg.lite.databinding.ObservableSortedKeyedArrayList;
import com.portal.wg.lite.util.ErrorMessages;
import com.portal.wg.lite.util.UserKnobs;
import com.portal.wg.lite.util.UserKnobs$special$$inlined$map$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelManager$IntentReceiver$onReceive$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Intent $intent;
    public TunnelManager L$0;
    public String L$1;
    public Tunnel.State L$2;
    public String L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TunnelManager$IntentReceiver$onReceive$1(Intent intent, Context context, Continuation continuation) {
        super(2, continuation);
        this.$intent = intent;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TunnelManager$IntentReceiver$onReceive$1(this.$intent, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TunnelManager$IntentReceiver$onReceive$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d8 A[Catch: all -> 0x0018, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0018, blocks: (B:7:0x0014, B:18:0x00d8), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String action;
        TunnelManager tunnelManager;
        Tunnel.State state;
        String stringExtra;
        Tunnel.State state2;
        TunnelManager tunnelManager2;
        int indexOfKey;
        Keyed keyed;
        ObservableTunnel observableTunnel;
        int i = this.label;
        Intent intent = this.$intent;
        int i2 = 1;
        Continuation continuation = null;
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
        } catch (Throwable th) {
            Toast.makeText(this.$context, ErrorMessages.get(th), 1).show();
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                stringExtra = this.L$3;
                state2 = this.L$2;
                tunnelManager2 = this.L$0;
                ResultKt.throwOnFailure(obj);
                ObservableSortedKeyedArrayList observableSortedKeyedArrayList = (ObservableSortedKeyedArrayList) obj;
                indexOfKey = observableSortedKeyedArrayList.indexOfKey(stringExtra);
                if (indexOfKey < 0) {
                    keyed = (Keyed) observableSortedKeyedArrayList.get(indexOfKey);
                } else {
                    keyed = null;
                }
                observableTunnel = (ObservableTunnel) keyed;
                if (observableTunnel != null) {
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 3;
                    if (tunnelManager2.setTunnelState(observableTunnel, state2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return unit;
            }
            action = this.L$1;
            tunnelManager = this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            String str = Application.USER_AGENT;
            TunnelManager tunnelManager3 = ResultKt.getTunnelManager();
            if (intent != null && (action = intent.getAction()) != null) {
                if ("com.portal.wg.lite.action.REFRESH_TUNNEL_STATES".equals(action)) {
                    AwaitKt.launch$default(ResultKt.getApplicationScope(tunnelManager3), null, new TunnelManager$onTunnelsLoaded$1(tunnelManager3, continuation, i2), 3);
                    return unit;
                }
                Preferences$Key preferences$Key = UserKnobs.ENABLE_KERNEL_MODULE;
                UserKnobs$special$$inlined$map$1 userKnobs$special$$inlined$map$1 = new UserKnobs$special$$inlined$map$1(((SingleProcessDataStore) ((Fragment.AnonymousClass7) ResultKt.getPreferencesDataStore()).this$0).data, 3);
                this.L$0 = tunnelManager3;
                this.L$1 = action;
                this.label = 1;
                Object first = FlowKt.first(userKnobs$special$$inlined$map$1, this);
                if (first != coroutineSingletons) {
                    tunnelManager = tunnelManager3;
                    obj = first;
                }
                return coroutineSingletons;
            }
            return unit;
        }
        if (((Boolean) obj).booleanValue()) {
            if (Intrinsics.areEqual(action, "com.portal.wg.lite.action.SET_TUNNEL_UP")) {
                state = Tunnel.State.UP;
            } else if (Intrinsics.areEqual(action, "com.portal.wg.lite.action.SET_TUNNEL_DOWN")) {
                state = Tunnel.State.DOWN;
            }
            stringExtra = intent.getStringExtra("tunnel");
            if (stringExtra != null) {
                this.L$0 = tunnelManager;
                this.L$1 = null;
                this.L$2 = state;
                this.L$3 = stringExtra;
                this.label = 2;
                Object awaitInternal = tunnelManager.tunnels.awaitInternal(this);
                if (awaitInternal != coroutineSingletons) {
                    state2 = state;
                    obj = awaitInternal;
                    tunnelManager2 = tunnelManager;
                    ObservableSortedKeyedArrayList observableSortedKeyedArrayList2 = (ObservableSortedKeyedArrayList) obj;
                    indexOfKey = observableSortedKeyedArrayList2.indexOfKey(stringExtra);
                    if (indexOfKey < 0) {
                    }
                    observableTunnel = (ObservableTunnel) keyed;
                    if (observableTunnel != null) {
                    }
                }
                return coroutineSingletons;
            }
        }
        return unit;
    }
}
