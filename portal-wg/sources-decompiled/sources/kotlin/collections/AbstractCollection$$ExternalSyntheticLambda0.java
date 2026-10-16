package kotlin.collections;

import android.R;
import androidx.fragment.app.FragmentManager$1;
import androidx.fragment.app.FragmentManager$PopBackStackState;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.material.snackbar.Snackbar;
import com.portal.wg.lite.Application$onCreate$4;
import com.portal.wg.lite.activity.MainActivity;
import com.portal.wg.lite.preference.ZipExporterPreference;
import com.portal.wg.lite.util.BiometricAuthenticator$Result;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class AbstractCollection$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ AbstractCollection$$ExternalSyntheticLambda0(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        int i2 = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Continuation continuation = null;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                if (obj == ((AbstractList) obj2)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 1:
                MainActivity mainActivity = (MainActivity) obj2;
                FragmentManager$1 addCallback = (FragmentManager$1) obj;
                int i3 = MainActivity.$r8$clinit;
                Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
                ArrayList arrayList = mainActivity.getSupportFragmentManager().mBackStack;
                if (arrayList != null) {
                    i = arrayList.size();
                } else {
                    i = 0;
                }
                if (i >= 1) {
                    FragmentManagerImpl supportFragmentManager = mainActivity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    supportFragmentManager.enqueueAction(new FragmentManager$PopBackStackState(supportFragmentManager, -1, 0), false);
                }
                if (i == 1) {
                    mainActivity.setSelectedTunnel(null);
                }
                return unit;
            default:
                ZipExporterPreference zipExporterPreference = (ZipExporterPreference) obj2;
                BiometricAuthenticator$Result it = (BiometricAuthenticator$Result) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!(it instanceof BiometricAuthenticator$Result.Success) && !(it instanceof BiometricAuthenticator$Result.HardwareUnavailableOrDisabled)) {
                    if (it instanceof BiometricAuthenticator$Result.Failure) {
                        Snackbar.make(ResultKt.getActivity(zipExporterPreference).findViewById(R.id.content), ((BiometricAuthenticator$Result.Failure) it).message, -1).show();
                    } else if (!(it instanceof BiometricAuthenticator$Result.Cancelled)) {
                        throw new RuntimeException();
                    }
                } else {
                    zipExporterPreference.setEnabled(false);
                    AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ResultKt.getActivity(zipExporterPreference)), null, new Application$onCreate$4(zipExporterPreference, continuation, 14), 3);
                }
                return unit;
        }
    }
}
