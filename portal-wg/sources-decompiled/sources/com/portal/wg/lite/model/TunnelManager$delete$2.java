package com.portal.wg.lite.model;

import android.content.Intent;
import android.net.VpnService;
import android.os.SystemClock;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.fragment.app.FragmentKt;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.material.snackbar.Snackbar;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.R;
import com.portal.wg.lite.backend.Backend;
import com.portal.wg.lite.backend.GoBackend;
import com.portal.wg.lite.backend.Statistics;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.config.Config;
import com.portal.wg.lite.configStore.FileConfigStore;
import com.portal.wg.lite.databinding.Keyed;
import com.portal.wg.lite.databinding.ObservableSortedKeyedArrayList;
import com.portal.wg.lite.fragment.BaseFragment;
import com.portal.wg.lite.fragment.BaseFragment$setTunnelStateWithPermissionsResult$1;
import com.portal.wg.lite.util.ErrorMessages;
import com.portal.wg.lite.util.UserKnobs;
import com.portal.wg.lite.util.UserKnobs$setAppTheme$2;
import com.portal.wg.lite.widget.ToggleSwitch;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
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
public final class TunnelManager$delete$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ ObservableTunnel $tunnel;
    public Object L$0;
    public Object L$1;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ Object this$0;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.portal.wg.lite.model.TunnelManager$delete$2$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ ObservableTunnel $tunnel;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(ObservableTunnel observableTunnel, Continuation continuation, int i) {
            super(2, continuation);
            this.$r8$classId = i;
            this.$tunnel = observableTunnel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    return new AnonymousClass1(this.$tunnel, continuation, 0);
                case 1:
                    return new AnonymousClass1(this.$tunnel, continuation, 1);
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    return new AnonymousClass1(this.$tunnel, continuation, 2);
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    return new AnonymousClass1(this.$tunnel, continuation, 3);
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    return new AnonymousClass1(this.$tunnel, continuation, 4);
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    return new AnonymousClass1(this.$tunnel, continuation, 5);
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    return new AnonymousClass1(this.$tunnel, continuation, 6);
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    return new AnonymousClass1(this.$tunnel, continuation, 7);
                case 8:
                    return new AnonymousClass1(this.$tunnel, continuation, 8);
                case 9:
                    return new AnonymousClass1(this.$tunnel, continuation, 9);
                case 10:
                    return new AnonymousClass1(this.$tunnel, continuation, 10);
                case 11:
                    return new AnonymousClass1(this.$tunnel, continuation, 11);
                case 12:
                    return new AnonymousClass1(this.$tunnel, continuation, 12);
                case 13:
                    return new AnonymousClass1(this.$tunnel, continuation, 13);
                default:
                    return new AnonymousClass1(this.$tunnel, continuation, 14);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation continuation = (Continuation) obj2;
            switch (this.$r8$classId) {
                case 0:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                case 1:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                case 8:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                case 9:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                case 10:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                case 11:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                case 12:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                case 13:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                default:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            int i = this.$r8$classId;
            Tunnel.State state = Tunnel.State.UP;
            Tunnel.State state2 = Tunnel.State.DOWN;
            Object obj2 = Unit.INSTANCE;
            Continuation continuation = null;
            ObservableTunnel observableTunnel = this.$tunnel;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = 1;
            switch (i) {
                case 0:
                    int i3 = this.label;
                    if (i3 != 0) {
                        if (i3 == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        String str2 = Application.USER_AGENT;
                        this.label = 1;
                        obj = ResultKt.getBackend(this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return ((Backend) obj).setState(state2, observableTunnel, null);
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
                    TunnelManager tunnelManager = observableTunnel.manager;
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    Object withContext = AwaitKt.withContext(MainDispatcherLoader.dispatcher.immediate, new TunnelManager$delete$2(observableTunnel, tunnelManager, null), this);
                    if (withContext != coroutineSingletons) {
                        withContext = obj2;
                    }
                    if (withContext != coroutineSingletons) {
                        withContext = obj2;
                    }
                    if (withContext == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return obj2;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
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
                            TunnelManager tunnelManager2 = observableTunnel.manager;
                            this.label = 1;
                            DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                            if (AwaitKt.withContext(MainDispatcherLoader.dispatcher.immediate, new TunnelManager$onCreate$1(observableTunnel, tunnelManager2, (Continuation) null), this) == coroutineSingletons) {
                                obj2 = coroutineSingletons;
                            }
                        }
                    } catch (Throwable th) {
                        Log.e("AmneziaWG/ObservableTunnel", Log.getStackTraceString(th));
                    }
                    return obj2;
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    int i6 = this.label;
                    if (i6 != 0) {
                        if (i6 == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        Config config = observableTunnel.getConfig();
                        if (config == null) {
                            TunnelManager tunnelManager3 = observableTunnel.manager;
                            this.label = 1;
                            DefaultScheduler defaultScheduler3 = Dispatchers.Default;
                            obj = AwaitKt.withContext(MainDispatcherLoader.dispatcher.immediate, new TunnelManager$onCreate$1(observableTunnel, tunnelManager3, (Continuation) null), this);
                            if (obj == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            return config;
                        }
                    }
                    return (Config) obj;
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    int i7 = this.label;
                    if (i7 != 0) {
                        if (i7 == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        Statistics statistics = observableTunnel.statistics;
                        if (statistics == null || SystemClock.elapsedRealtime() - statistics.lastTouched > 900) {
                            AwaitKt.launch$default(ResultKt.getApplicationScope(observableTunnel), null, new AnonymousClass1(observableTunnel, continuation, 5), 3);
                        }
                        Statistics statistics2 = observableTunnel.statistics;
                        if (statistics2 != null && SystemClock.elapsedRealtime() - statistics2.lastTouched <= 900) {
                            return statistics2;
                        }
                        this.label = 1;
                        DefaultScheduler defaultScheduler4 = Dispatchers.Default;
                        obj = AwaitKt.withContext(MainDispatcherLoader.dispatcher.immediate, new TunnelManager$getTunnelState$2(observableTunnel, continuation, i2), this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return (Statistics) obj;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    int i8 = this.label;
                    try {
                        if (i8 != 0) {
                            if (i8 == 1) {
                                ResultKt.throwOnFailure(obj);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            ResultKt.throwOnFailure(obj);
                            this.label = 1;
                            DefaultScheduler defaultScheduler5 = Dispatchers.Default;
                            if (AwaitKt.withContext(MainDispatcherLoader.dispatcher.immediate, new TunnelManager$getTunnelState$2(observableTunnel, continuation, i2), this) == coroutineSingletons) {
                                obj2 = coroutineSingletons;
                            }
                        }
                    } catch (Throwable th2) {
                        Log.e("AmneziaWG/ObservableTunnel", Log.getStackTraceString(th2));
                    }
                    return obj2;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    int i9 = this.label;
                    if (i9 != 0) {
                        if (i9 == 1) {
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
                    return ((Backend) obj).setState(state, observableTunnel, observableTunnel.getConfig());
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    int i10 = this.label;
                    if (i10 != 0) {
                        if (i10 == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        String str4 = Application.USER_AGENT;
                        this.label = 1;
                        obj = ResultKt.getBackend(this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return ((Backend) obj).getState(observableTunnel);
                case 8:
                    int i11 = this.label;
                    if (i11 != 0) {
                        if (i11 == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        String str5 = Application.USER_AGENT;
                        this.label = 1;
                        obj = ResultKt.getBackend(this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return ((Backend) obj).getStatistics(observableTunnel);
                case 9:
                    int i12 = this.label;
                    if (i12 != 0) {
                        if (i12 == 1) {
                            ResultKt.throwOnFailure(obj);
                            return obj2;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Preferences$Key preferences$Key = UserKnobs.ENABLE_KERNEL_MODULE;
                    if (observableTunnel != null) {
                        str = observableTunnel.name;
                    } else {
                        str = null;
                    }
                    this.label = 1;
                    String str6 = Application.USER_AGENT;
                    Object edit = FragmentKt.edit(ResultKt.getPreferencesDataStore(), new UserKnobs$setAppTheme$2(str, continuation, i2), this);
                    if (edit != coroutineSingletons) {
                        edit = obj2;
                    }
                    if (edit == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return obj2;
                case 10:
                    int i13 = this.label;
                    if (i13 != 0) {
                        if (i13 == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        String str7 = Application.USER_AGENT;
                        this.label = 1;
                        obj = ResultKt.getBackend(this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return ((Backend) obj).setState(state2, observableTunnel, null);
                case 11:
                    int i14 = this.label;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        String str8 = Application.USER_AGENT;
                        this.label = 1;
                        obj = ResultKt.getBackend(this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return ((Backend) obj).setState(state, observableTunnel, observableTunnel.getConfig());
                case 12:
                    int i15 = this.label;
                    if (i15 != 0) {
                        if (i15 == 1) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object stateAsync = observableTunnel.setStateAsync(state2, this);
                    if (stateAsync == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return stateAsync;
                case 13:
                    int i16 = this.label;
                    if (i16 != 0) {
                        if (i16 == 1) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object configAsync = observableTunnel.getConfigAsync(this);
                    if (configAsync == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return configAsync;
                default:
                    int i17 = this.label;
                    if (i17 != 0) {
                        if (i17 == 1) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object configAsync2 = observableTunnel.getConfigAsync(this);
                    if (configAsync2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return configAsync2;
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.portal.wg.lite.model.TunnelManager$delete$2$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ ObservableTunnel $tunnel;
        public final /* synthetic */ TunnelManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(TunnelManager tunnelManager, ObservableTunnel observableTunnel, Continuation continuation, int i) {
            super(2, continuation);
            this.$r8$classId = i;
            this.this$0 = tunnelManager;
            this.$tunnel = observableTunnel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    return new AnonymousClass2(this.this$0, this.$tunnel, continuation, 0);
                default:
                    return new AnonymousClass2(this.this$0, this.$tunnel, continuation, 1);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation continuation = (Continuation) obj2;
            switch (this.$r8$classId) {
                case 0:
                    AnonymousClass2 anonymousClass2 = (AnonymousClass2) create(coroutineScope, continuation);
                    Unit unit = Unit.INSTANCE;
                    anonymousClass2.invokeSuspend(unit);
                    return unit;
                default:
                    return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    FileConfigStore fileConfigStore = this.this$0.configStore;
                    String name = this.$tunnel.name;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Log.d("AmneziaWG/FileConfigStore", "Deleting configuration for tunnel ".concat(name));
                    File fileFor = fileConfigStore.fileFor(name);
                    if (fileFor.delete()) {
                        return Unit.INSTANCE;
                    }
                    throw new IOException(fileConfigStore.context.getString(R.string.config_delete_error, fileFor.getName()));
                default:
                    ResultKt.throwOnFailure(obj);
                    FileConfigStore fileConfigStore2 = this.this$0.configStore;
                    String name2 = this.$tunnel.name;
                    Intrinsics.checkNotNullParameter(name2, "name");
                    FileInputStream fileInputStream = new FileInputStream(fileConfigStore2.fileFor(name2));
                    try {
                        Config parse = Config.parse(fileInputStream);
                        fileInputStream.close();
                        return parse;
                    } finally {
                    }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TunnelManager$delete$2(AppCompatActivity appCompatActivity, BaseFragment baseFragment, ObservableTunnel observableTunnel, boolean z, ToggleSwitch toggleSwitch, Continuation continuation) {
        super(2, continuation);
        this.L$0 = appCompatActivity;
        this.L$1 = baseFragment;
        this.$tunnel = observableTunnel;
        this.Z$0 = z;
        this.this$0 = toggleSwitch;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new TunnelManager$delete$2(this.$tunnel, (TunnelManager) this.this$0, continuation);
            default:
                return new TunnelManager$delete$2((AppCompatActivity) this.L$0, (BaseFragment) this.L$1, this.$tunnel, this.Z$0, (ToggleSwitch) this.this$0, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.$r8$classId) {
            case 0:
                return ((TunnelManager$delete$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((TunnelManager$delete$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0144  */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Tunnel.State state;
        boolean z2;
        Object backend;
        Intent prepare;
        int i = this.$r8$classId;
        Continuation continuation = null;
        ?? r4 = "call to 'resume' before 'invoke' with coroutine";
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r6 = 1;
        Unit unit = Unit.INSTANCE;
        Object obj3 = this.this$0;
        int i2 = 0;
        switch (i) {
            case 0:
                TunnelManager tunnelManager = (TunnelManager) obj3;
                ObservableSortedKeyedArrayList observableSortedKeyedArrayList = tunnelManager.tunnelMap;
                int i3 = this.label;
                Tunnel.State state2 = Tunnel.State.UP;
                ObservableTunnel observableTunnel = this.$tunnel;
                try {
                    try {
                    } catch (Throwable th) {
                        th = th;
                        if (r6 == state2) {
                            DefaultIoScheduler defaultIoScheduler = Dispatchers.IO;
                            AnonymousClass1 anonymousClass1 = new AnonymousClass1(observableTunnel, continuation, 6);
                            this.L$0 = null;
                            this.L$1 = th;
                            this.Z$0 = r4;
                            this.label = 3;
                            if (AwaitKt.withContext(defaultIoScheduler, anonymousClass1, this) == obj2) {
                                return obj2;
                            }
                        }
                        z = r4;
                    }
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                z = this.Z$0;
                                th = (Throwable) this.L$1;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    throw th;
                                } catch (Throwable th2) {
                                    th = th2;
                                    observableSortedKeyedArrayList.add((Keyed) observableTunnel);
                                    if (z) {
                                    }
                                    throw th;
                                }
                            }
                            boolean z3 = this.Z$0;
                            Tunnel.State state3 = (Tunnel.State) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            r4 = z3;
                            r6 = state3;
                            obj2 = unit;
                            return obj2;
                        }
                        boolean z4 = this.Z$0;
                        state = (Tunnel.State) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        z2 = z4;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        state = observableTunnel.state;
                        boolean equals = observableTunnel.equals(tunnelManager.lastUsedTunnel);
                        if (equals) {
                            TunnelManager.access$setLastUsedTunnel(tunnelManager, null);
                        }
                        observableSortedKeyedArrayList.remove(observableTunnel);
                        z2 = equals;
                        if (state == state2) {
                            DefaultIoScheduler defaultIoScheduler2 = Dispatchers.IO;
                            AnonymousClass1 anonymousClass12 = new AnonymousClass1(observableTunnel, continuation, i2);
                            this.L$0 = state;
                            this.Z$0 = equals;
                            this.label = 1;
                            z2 = equals;
                            if (AwaitKt.withContext(defaultIoScheduler2, anonymousClass12, this) == obj2) {
                                return obj2;
                            }
                        }
                    }
                    Tunnel.State state4 = state;
                    DefaultIoScheduler defaultIoScheduler3 = Dispatchers.IO;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(tunnelManager, observableTunnel, continuation, i2);
                    this.L$0 = state4;
                    this.Z$0 = z2;
                    this.label = 2;
                    r4 = z2;
                    r6 = state4;
                    if (AwaitKt.withContext(defaultIoScheduler3, anonymousClass2, this) == obj2) {
                        return obj2;
                    }
                    obj2 = unit;
                    return obj2;
                } catch (Throwable th3) {
                    th = th3;
                    z = r4;
                    observableSortedKeyedArrayList.add((Keyed) observableTunnel);
                    if (z) {
                        TunnelManager.access$setLastUsedTunnel(tunnelManager, observableTunnel);
                    }
                    throw th;
                }
            default:
                ToggleSwitch toggleSwitch = (ToggleSwitch) obj3;
                boolean z5 = this.Z$0;
                AppCompatActivity appCompatActivity = (AppCompatActivity) this.L$0;
                BaseFragment baseFragment = (BaseFragment) this.L$1;
                int i4 = this.label;
                if (i4 != 0) {
                    if (i4 == 1) {
                        ResultKt.throwOnFailure(obj);
                        backend = obj;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    String str = Application.USER_AGENT;
                    this.label = 1;
                    backend = ResultKt.getBackend(this);
                    if (backend == obj2) {
                        return obj2;
                    }
                }
                boolean z6 = backend instanceof GoBackend;
                ObservableTunnel observableTunnel2 = this.$tunnel;
                if (z6) {
                    try {
                        prepare = VpnService.prepare(appCompatActivity);
                    } catch (Throwable th4) {
                        String string = appCompatActivity.getString(R.string.error_prepare, ErrorMessages.get(th4));
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        Snackbar make = Snackbar.make(toggleSwitch, string, 0);
                        make.setAnchorView(toggleSwitch.findViewById(R.id.create_fab));
                        make.show();
                        new Integer(Log.e("AmneziaWG/BaseFragment", string, th4));
                    }
                    if (prepare != null) {
                        baseFragment.pendingTunnel = observableTunnel2;
                        baseFragment.pendingTunnelUp = Boolean.valueOf(z5);
                        baseFragment.permissionActivityResultLauncher.launch(prepare);
                        return unit;
                    }
                }
                AppCompatActivity activity = baseFragment.getActivity();
                if (activity != null) {
                    AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity), null, new BaseFragment$setTunnelStateWithPermissionsResult$1(observableTunnel2, z5, activity, baseFragment, null), 3);
                }
                return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TunnelManager$delete$2(ObservableTunnel observableTunnel, TunnelManager tunnelManager, Continuation continuation) {
        super(2, continuation);
        this.$tunnel = observableTunnel;
        this.this$0 = tunnelManager;
    }
}
