package com.portal.wg.lite.fragment;

import android.util.Log;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;
import com.portal.wg.lite.R;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.util.ErrorMessages;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class BaseFragment$setTunnelStateWithPermissionsResult$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ AppCompatActivity $activity;
    public final /* synthetic */ boolean $checked;
    public final /* synthetic */ ObservableTunnel $tunnel;
    public int label;
    public final /* synthetic */ BaseFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFragment$setTunnelStateWithPermissionsResult$1(ObservableTunnel observableTunnel, boolean z, AppCompatActivity appCompatActivity, BaseFragment baseFragment, Continuation continuation) {
        super(2, continuation);
        this.$tunnel = observableTunnel;
        this.$checked = z;
        this.$activity = appCompatActivity;
        this.this$0 = baseFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BaseFragment$setTunnelStateWithPermissionsResult$1(this.$tunnel, this.$checked, this.$activity, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BaseFragment$setTunnelStateWithPermissionsResult$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Tunnel.State state;
        int i2 = this.label;
        boolean z = this.$checked;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ObservableTunnel observableTunnel = this.$tunnel;
                if (z) {
                    state = Tunnel.State.UP;
                } else {
                    state = Tunnel.State.DOWN;
                }
                this.label = 1;
                Object stateAsync = observableTunnel.setStateAsync(state, this);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (stateAsync == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } catch (Throwable th) {
            String str = ErrorMessages.get(th);
            if (z) {
                i = R.string.error_up;
            } else {
                i = R.string.error_down;
            }
            AppCompatActivity appCompatActivity = this.$activity;
            String string = appCompatActivity.getString(i, str);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            View view = this.this$0.mView;
            if (view != null) {
                Snackbar make = Snackbar.make(view, string, 0);
                make.setAnchorView(view.findViewById(R.id.create_fab));
                make.show();
            } else {
                Toast.makeText(appCompatActivity, string, 1).show();
            }
            Log.e("AmneziaWG/BaseFragment", string, th);
        }
        return Unit.INSTANCE;
    }
}
