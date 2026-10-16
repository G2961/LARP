package kotlinx.coroutines.flow;

import android.content.Intent;
import android.net.VpnService;
import androidx.core.view.MenuHostHelper;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.Application$onCreate$4;
import com.portal.wg.lite.activity.MainActivity;
import com.portal.wg.lite.activity.TunnelToggleActivity;
import com.portal.wg.lite.backend.AwgQuickBackend;
import com.portal.wg.lite.backend.GoBackend;
import com.portal.wg.lite.databinding.ObservableSortedKeyedArrayList;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.model.TunnelManager;
import com.portal.wg.lite.preference.ToolsInstallerPreference$onClick$1$result$1;
import com.portal.wg.lite.util.GlobalSplitTunnel;
import com.portal.wg.lite.util.QrCodeFromFileScanner;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.internal.NopCollector;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class FlowKt__CollectKt$launchIn$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $this_launchIn;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FlowKt__CollectKt$launchIn$1(Object obj, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.$this_launchIn = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new FlowKt__CollectKt$launchIn$1((QrCodeFromFileScanner) this.$this_launchIn, continuation, 0);
            case 1:
                return new FlowKt__CollectKt$launchIn$1((MainActivity) this.$this_launchIn, continuation, 1);
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return new FlowKt__CollectKt$launchIn$1((ArrayList) this.$this_launchIn, continuation, 2);
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return new FlowKt__CollectKt$launchIn$1((Preference) this.$this_launchIn, continuation, 3);
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return new FlowKt__CollectKt$launchIn$1((TunnelToggleActivity) this.$this_launchIn, continuation, 4);
            default:
                return new FlowKt__CollectKt$launchIn$1((MenuHostHelper) this.$this_launchIn, continuation, 5);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.$r8$classId) {
            case 0:
                return ((FlowKt__CollectKt$launchIn$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((FlowKt__CollectKt$launchIn$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return ((FlowKt__CollectKt$launchIn$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return ((FlowKt__CollectKt$launchIn$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return ((FlowKt__CollectKt$launchIn$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((FlowKt__CollectKt$launchIn$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ca, code lost:
    
        if (kotlinx.coroutines.AwaitKt.withContext(r9, r0, r8) == r5) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00cc, code lost:
    
        r2 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b6, code lost:
    
        if (r9 == r5) goto L52;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        PreferenceGroup preferenceGroup;
        Intent prepare;
        int i = this.$r8$classId;
        Continuation continuation = null;
        Object obj2 = Unit.INSTANCE;
        Object obj3 = this.$this_launchIn;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = 1;
        switch (i) {
            case 0:
                int i3 = this.label;
                if (i3 != 0) {
                    if (i3 == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj2;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                Object collect = ((QrCodeFromFileScanner) obj3).collect(NopCollector.INSTANCE, this);
                if (collect != coroutineSingletons) {
                    collect = obj2;
                }
                if (collect == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return obj2;
            case 1:
                int i4 = this.label;
                if (i4 != 0) {
                    if (i4 == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj2;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (GlobalSplitTunnel.INSTANCE.applyToAllTunnels((MainActivity) obj3, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return obj2;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                ArrayList arrayList = (ArrayList) obj3;
                int i5 = this.label;
                if (i5 != 0) {
                    if (i5 == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    String str = Application.USER_AGENT;
                    this.label = 1;
                    obj = ResultKt.getBackend(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                if (obj instanceof AwgQuickBackend) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((Preference) it.next()).setVisible(true);
                    }
                    return obj2;
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Preference preference = (Preference) it2.next();
                    PreferenceGroup preferenceGroup2 = preference.mParentGroup;
                    if (preferenceGroup2 != null) {
                        preferenceGroup2.removePreference(preference);
                    }
                }
                return obj2;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                int i6 = this.label;
                int i7 = 2;
                try {
                } catch (Throwable unused) {
                    Preference preference2 = (Preference) obj3;
                    if (preference2 != null && (preferenceGroup = preference2.mParentGroup) != null) {
                        preferenceGroup.removePreference(preference2);
                    }
                }
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 == 2) {
                            ResultKt.throwOnFailure(obj);
                            return obj2;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    String str2 = Application.USER_AGENT;
                    this.label = 1;
                    obj = ResultKt.getBackend(this);
                    break;
                }
                if (!(obj instanceof AwgQuickBackend)) {
                    DefaultIoScheduler defaultIoScheduler = Dispatchers.IO;
                    ToolsInstallerPreference$onClick$1$result$1 toolsInstallerPreference$onClick$1$result$1 = new ToolsInstallerPreference$onClick$1$result$1(i7, continuation, i2);
                    this.label = 2;
                    break;
                }
                return obj2;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                TunnelToggleActivity tunnelToggleActivity = (TunnelToggleActivity) obj3;
                int i8 = this.label;
                if (i8 != 0) {
                    if (i8 == 1) {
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
                if ((obj instanceof GoBackend) && (prepare = VpnService.prepare(tunnelToggleActivity)) != null) {
                    tunnelToggleActivity.permissionActivityResultLauncher.launch(prepare);
                    return obj2;
                }
                int i9 = TunnelToggleActivity.$r8$clinit;
                String str4 = Application.USER_AGENT;
                ObservableTunnel observableTunnel = ResultKt.getTunnelManager().lastUsedTunnel;
                if (observableTunnel != null) {
                    AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(tunnelToggleActivity), null, new Application$onCreate$4(observableTunnel, tunnelToggleActivity, continuation, 5), 3);
                    return obj2;
                }
                return obj2;
            default:
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    String str5 = Application.USER_AGENT;
                    TunnelManager tunnelManager = ResultKt.getTunnelManager();
                    this.label = 1;
                    obj = tunnelManager.tunnels.awaitInternal(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                int size = ((ObservableSortedKeyedArrayList) obj).size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((MenuHostHelper) obj3).setItemChecked(i11, true);
                }
                return obj2;
        }
    }
}
