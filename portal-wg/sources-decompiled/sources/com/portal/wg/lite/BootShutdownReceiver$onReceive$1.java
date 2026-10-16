package com.portal.wg.lite;

import android.util.Log;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.fragment.app.FragmentKt;
import com.portal.wg.lite.backend.AwgQuickBackend;
import com.portal.wg.lite.model.TunnelManager;
import com.portal.wg.lite.util.UserKnobs;
import com.portal.wg.lite.util.UserKnobs$setAppTheme$2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class BootShutdownReceiver$onReceive$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $action;
    public final /* synthetic */ int $r8$classId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BootShutdownReceiver$onReceive$1(String str, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.$action = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new BootShutdownReceiver$onReceive$1(this.$action, continuation, 0);
            default:
                return new BootShutdownReceiver$onReceive$1(this.$action, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.$r8$classId) {
            case 0:
                return ((BootShutdownReceiver$onReceive$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((BootShutdownReceiver$onReceive$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.$r8$classId;
        int i2 = 0;
        String str = this.$action;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                int i3 = this.label;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2 || i3 == 3) {
                            ResultKt.throwOnFailure(obj);
                            return unit;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    String str2 = Application.USER_AGENT;
                    this.label = 1;
                    obj = ResultKt.getBackend(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                if (obj instanceof AwgQuickBackend) {
                    String str3 = Application.USER_AGENT;
                    TunnelManager tunnelManager = ResultKt.getTunnelManager();
                    if ("android.intent.action.BOOT_COMPLETED".equals(str)) {
                        Log.i("AmneziaWG/BootShutdownReceiver", "Broadcast receiver restoring state (boot)");
                        this.label = 2;
                        if (tunnelManager.restoreState(false, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else if ("android.intent.action.ACTION_SHUTDOWN".equals(str)) {
                        Log.i("AmneziaWG/BootShutdownReceiver", "Broadcast receiver saving state (shutdown)");
                        this.label = 3;
                        if (tunnelManager.saveState(this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                }
                return unit;
            default:
                int i4 = this.label;
                if (i4 != 0) {
                    if (i4 == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    Preferences$Key preferences$Key = UserKnobs.ENABLE_KERNEL_MODULE;
                    this.label = 1;
                    String str4 = Application.USER_AGENT;
                    Object edit = FragmentKt.edit(ResultKt.getPreferencesDataStore(), new UserKnobs$setAppTheme$2(str, null, i2), this);
                    if (edit != coroutineSingletons) {
                        edit = unit;
                    }
                    if (edit == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return unit;
        }
    }
}
