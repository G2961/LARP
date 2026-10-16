package com.portal.wg.lite.activity;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.CallbackRegistry;
import androidx.databinding.ListChangeRegistry;
import androidx.lifecycle.LifecycleOwnerKt;
import com.portal.wg.lite.Application$onCreate$4;
import com.portal.wg.lite.model.ObservableTunnel;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class BaseActivity extends AppCompatActivity {
    public boolean created;
    public ObservableTunnel selectedTunnel;
    public final SelectionChangeRegistry selectionChangeRegistry = new CallbackRegistry(new ListChangeRegistry.AnonymousClass1(2));

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class SelectionChangeRegistry extends CallbackRegistry {
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        int activityThemeRes = ResultKt.getActivityThemeRes(this);
        if (activityThemeRes != 0) {
            setTheme(activityThemeRes);
        }
        super.onCreate(bundle);
        Continuation continuation = null;
        if (bundle != null) {
            str = bundle.getString("selected_tunnel");
        } else if (getIntent() != null) {
            str = getIntent().getStringExtra("selected_tunnel");
        } else {
            str = null;
        }
        if (str != null) {
            AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, new Application$onCreate$4(str, this, continuation, 4), 3);
        } else {
            this.created = true;
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        ObservableTunnel observableTunnel = this.selectedTunnel;
        if (observableTunnel != null) {
            outState.putString("selected_tunnel", observableTunnel.name);
        }
        super.onSaveInstanceState(outState);
    }

    public abstract boolean onSelectedTunnelChanged(ObservableTunnel observableTunnel);

    public final void setSelectedTunnel(ObservableTunnel observableTunnel) {
        ObservableTunnel observableTunnel2 = this.selectedTunnel;
        if (!Intrinsics.areEqual(observableTunnel2, observableTunnel)) {
            this.selectedTunnel = observableTunnel;
            if (this.created) {
                if (!onSelectedTunnelChanged(observableTunnel)) {
                    this.selectedTunnel = observableTunnel2;
                } else {
                    this.selectionChangeRegistry.notifyCallbacks(observableTunnel2, 0, observableTunnel);
                }
            }
        }
    }
}
