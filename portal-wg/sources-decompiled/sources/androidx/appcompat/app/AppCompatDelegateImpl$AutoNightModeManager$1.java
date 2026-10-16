package androidx.appcompat.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.view.menu.BaseMenuWrapper;
import com.google.zxing.client.android.AmbientLightManager$$ExternalSyntheticLambda0;
import com.google.zxing.client.android.InactivityTimer;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class AppCompatDelegateImpl$AutoNightModeManager$1 extends BroadcastReceiver {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$1;

    public /* synthetic */ AppCompatDelegateImpl$AutoNightModeManager$1(int i, Object obj) {
        this.$r8$classId = i;
        this.this$1 = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean z;
        switch (this.$r8$classId) {
            case 0:
                ((BaseMenuWrapper) this.this$1).onChange();
                return;
            default:
                if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                    if (intent.getIntExtra("plugged", -1) <= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ((InactivityTimer) this.this$1).handler.post(new AmbientLightManager$$ExternalSyntheticLambda0(this, z, 1));
                    return;
                }
                return;
        }
    }
}
