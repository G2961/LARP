package com.portal.wg.lite;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import android.util.Log;
import androidx.collection.internal.Lock;
import androidx.datastore.core.SingleProcessDataStore;
import androidx.datastore.core.SingleProcessDataStore$file$2;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.fragment.app.Fragment;
import com.portal.wg.lite.backend.AwgQuickBackend;
import com.portal.wg.lite.backend.Backend;
import com.portal.wg.lite.configStore.FileConfigStore;
import com.portal.wg.lite.model.TunnelManager;
import com.portal.wg.lite.model.TunnelManager$onCreate$1;
import com.portal.wg.lite.util.NetworkState;
import com.portal.wg.lite.util.NetworkType;
import com.portal.wg.lite.util.QrCodeFromFileScanner;
import com.portal.wg.lite.util.RootShell;
import com.portal.wg.lite.util.ToolsInstaller;
import com.portal.wg.lite.util.UserKnobs;
import com.portal.wg.lite.util.UserKnobs$special$$inlined$map$1;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__CollectKt$launchIn$1;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Application extends android.app.Application {
    public static final String USER_AGENT;
    public static WeakReference weakSelf;
    public Backend backend;
    public final ContextScope coroutineScope;
    public final CompletableDeferredImpl futureBackend = AwaitKt.CompletableDeferred$default();
    public NetworkState networkState;
    public Fragment.AnonymousClass7 preferencesDataStore;
    public RootShell rootShell;
    public ToolsInstaller toolsInstaller;
    public TunnelManager tunnelManager;

    static {
        String str;
        Locale locale = Locale.ENGLISH;
        Integer valueOf = Integer.valueOf(Build.VERSION.SDK_INT);
        String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
        Intrinsics.checkNotNullExpressionValue(SUPPORTED_ABIS, "SUPPORTED_ABIS");
        if (SUPPORTED_ABIS.length == 0) {
            str = "unknown ABI";
        } else {
            str = SUPPORTED_ABIS[0];
        }
        USER_AGENT = String.format(locale, "AmneziaWG/%s (Android %d; %s; %s; %s %s; %s)", Arrays.copyOf(new Object[]{"2.1.10", valueOf, str, Build.BOARD, Build.MANUFACTURER, Build.MODEL, Build.FINGERPRINT}, 7));
    }

    public Application() {
        JobImpl jobImpl = new JobImpl();
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        this.coroutineScope = AwaitKt.CoroutineScope(ResultKt.plus(jobImpl, MainDispatcherLoader.dispatcher.immediate));
        weakSelf = new WeakReference(this);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:(7:11|12|13|14|15|16|(2:18|19)(1:21))(2:24|25))(1:26))(1:48)|27|(3:31|32|(2:34|(2:36|(3:38|(5:41|13|14|15|16)|40)(2:42|43))(2:44|45))(2:46|47))|(0)(0)))|51|6|7|(0)(0)|27|(4:29|31|32|(0)(0))|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0059, code lost:
    
        if (r10 == r6) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0077 A[Catch: Exception -> 0x00ee, TRY_ENTER, TryCatch #1 {Exception -> 0x00ee, blocks: (B:12:0x002c, B:13:0x00ae, B:31:0x0071, B:34:0x0077, B:36:0x0084, B:38:0x0088, B:42:0x00e0, B:43:0x00e5, B:44:0x00e6, B:45:0x00e9, B:46:0x00ea, B:47:0x00ed), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ea A[Catch: Exception -> 0x00ee, TryCatch #1 {Exception -> 0x00ee, blocks: (B:12:0x002c, B:13:0x00ae, B:31:0x0071, B:34:0x0077, B:36:0x0084, B:38:0x0088, B:42:0x00e0, B:43:0x00e5, B:44:0x00e6, B:45:0x00e9, B:46:0x00ea, B:47:0x00ed), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object, com.google.android.material.textfield.TextInputLayout$$ExternalSyntheticLambda1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$determineBackend(Application application, ContinuationImpl continuationImpl) {
        Application$determineBackend$1 application$determineBackend$1;
        Object obj;
        int i;
        Continuation continuation;
        RootShell rootShell;
        AwgQuickBackend awgQuickBackend;
        AwgQuickBackend awgQuickBackend2;
        if (continuationImpl instanceof Application$determineBackend$1) {
            application$determineBackend$1 = (Application$determineBackend$1) continuationImpl;
            int i2 = application$determineBackend$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                application$determineBackend$1.label = i2 - Integer.MIN_VALUE;
                obj = application$determineBackend$1.result;
                i = application$determineBackend$1.label;
                int i3 = 0;
                continuation = null;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            awgQuickBackend = application$determineBackend$1.L$1;
                            AwgQuickBackend awgQuickBackend3 = application$determineBackend$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            awgQuickBackend2 = awgQuickBackend3;
                            awgQuickBackend.multipleTunnels = ((Boolean) obj).booleanValue();
                            try {
                                Preferences$Key preferences$Key = UserKnobs.ENABLE_KERNEL_MODULE;
                                AwaitKt.launch$default(application.coroutineScope, null, new FlowKt__CollectKt$launchIn$1(new QrCodeFromFileScanner((Flow) new UserKnobs$special$$inlined$map$1(((SingleProcessDataStore) ((Fragment.AnonymousClass7) ResultKt.getPreferencesDataStore()).this$0).data, 1), (Function2) new Application$determineBackend$2(awgQuickBackend2, null)), continuation, i3), 3);
                            } catch (Exception unused) {
                            }
                            continuation = awgQuickBackend2;
                            if (continuation == null) {
                                com.portal.wg.lite.backend.GoBackend goBackend = new com.portal.wg.lite.backend.GoBackend(application.getApplicationContext());
                                com.portal.wg.lite.backend.GoBackend.alwaysOnCallback = new Object();
                                return goBackend;
                            }
                            return continuation;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    Preferences$Key preferences$Key2 = UserKnobs.ENABLE_KERNEL_MODULE;
                    UserKnobs$special$$inlined$map$1 userKnobs$special$$inlined$map$1 = new UserKnobs$special$$inlined$map$1(((SingleProcessDataStore) ((Fragment.AnonymousClass7) ResultKt.getPreferencesDataStore()).this$0).data, 0);
                    application$determineBackend$1.label = 1;
                    obj = FlowKt.first(userKnobs$special$$inlined$map$1, application$determineBackend$1);
                }
                if (((Boolean) obj).booleanValue() && new File("/sys/module/amneziawg").exists()) {
                    rootShell = application.rootShell;
                    if (rootShell == null) {
                        rootShell.start();
                        Context applicationContext = application.getApplicationContext();
                        RootShell rootShell2 = application.rootShell;
                        if (rootShell2 != null) {
                            ToolsInstaller toolsInstaller = application.toolsInstaller;
                            if (toolsInstaller != null) {
                                AwgQuickBackend awgQuickBackend4 = new AwgQuickBackend(applicationContext, rootShell2, toolsInstaller);
                                Preferences$Key preferences$Key3 = UserKnobs.ENABLE_KERNEL_MODULE;
                                UserKnobs$special$$inlined$map$1 userKnobs$special$$inlined$map$12 = new UserKnobs$special$$inlined$map$1(((SingleProcessDataStore) ((Fragment.AnonymousClass7) ResultKt.getPreferencesDataStore()).this$0).data, 1);
                                application$determineBackend$1.L$0 = awgQuickBackend4;
                                application$determineBackend$1.L$1 = awgQuickBackend4;
                                application$determineBackend$1.label = 2;
                                Object first = FlowKt.first(userKnobs$special$$inlined$map$12, application$determineBackend$1);
                                if (first != coroutineSingletons) {
                                    awgQuickBackend = awgQuickBackend4;
                                    obj = first;
                                    awgQuickBackend2 = awgQuickBackend;
                                    awgQuickBackend.multipleTunnels = ((Boolean) obj).booleanValue();
                                    Preferences$Key preferences$Key4 = UserKnobs.ENABLE_KERNEL_MODULE;
                                    AwaitKt.launch$default(application.coroutineScope, null, new FlowKt__CollectKt$launchIn$1(new QrCodeFromFileScanner((Flow) new UserKnobs$special$$inlined$map$1(((SingleProcessDataStore) ((Fragment.AnonymousClass7) ResultKt.getPreferencesDataStore()).this$0).data, 1), (Function2) new Application$determineBackend$2(awgQuickBackend2, null)), continuation, i3), 3);
                                    continuation = awgQuickBackend2;
                                }
                                return coroutineSingletons;
                            }
                            Intrinsics.throwUninitializedPropertyAccessException("toolsInstaller");
                            throw null;
                        }
                        Intrinsics.throwUninitializedPropertyAccessException("rootShell");
                        throw null;
                    }
                    Intrinsics.throwUninitializedPropertyAccessException("rootShell");
                    throw null;
                }
                if (continuation == null) {
                }
            }
        }
        application$determineBackend$1 = new Application$determineBackend$1(application, continuationImpl);
        obj = application$determineBackend$1.result;
        i = application$determineBackend$1.label;
        int i32 = 0;
        continuation = null;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i == 0) {
        }
        if (((Boolean) obj).booleanValue()) {
            rootShell = application.rootShell;
            if (rootShell == null) {
            }
        }
        if (continuation == null) {
        }
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.attachBaseContext(context);
    }

    @Override // android.app.Application
    public final void onCreate() {
        Log.i("AmneziaWG/Application", USER_AGENT);
        super.onCreate();
        this.rootShell = new RootShell(getApplicationContext());
        Context applicationContext = getApplicationContext();
        RootShell rootShell = this.rootShell;
        Continuation continuation = null;
        if (rootShell != null) {
            this.toolsInstaller = new ToolsInstaller(applicationContext, rootShell);
            byte b = 0;
            Application$$ExternalSyntheticLambda0 application$$ExternalSyntheticLambda0 = new Application$$ExternalSyntheticLambda0(this, 0);
            DefaultIoScheduler defaultIoScheduler = Dispatchers.IO;
            JobImpl jobImpl = new JobImpl();
            defaultIoScheduler.getClass();
            ContextScope CoroutineScope = AwaitKt.CoroutineScope(ResultKt.plus(defaultIoScheduler, jobImpl));
            this.preferencesDataStore = new Fragment.AnonymousClass7(15, new SingleProcessDataStore(new SingleProcessDataStore$file$2(1, application$$ExternalSyntheticLambda0), ResultKt.listOf(new Application$onCreate$4(EmptyList.INSTANCE, continuation, 1)), new Lock(13), CoroutineScope));
            Context applicationContext2 = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            ResultKt.applyNightMode(ResultKt.getTheme(applicationContext2));
            Preferences$Key preferences$Key = UserKnobs.ENABLE_KERNEL_MODULE;
            FlowKt__CollectKt$launchIn$1 flowKt__CollectKt$launchIn$1 = new FlowKt__CollectKt$launchIn$1(new QrCodeFromFileScanner((Flow) new UserKnobs$special$$inlined$map$1(((SingleProcessDataStore) ((Fragment.AnonymousClass7) ResultKt.getPreferencesDataStore()).this$0).data, 2), (Function2) new Application$onCreate$2(this, continuation, b)), continuation, b);
            ContextScope contextScope = this.coroutineScope;
            AwaitKt.launch$default(contextScope, null, flowKt__CollectKt$launchIn$1, 3);
            Context applicationContext3 = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
            TunnelManager tunnelManager = new TunnelManager(new FileConfigStore(applicationContext3, b));
            this.tunnelManager = tunnelManager;
            AwaitKt.launch$default(ResultKt.getApplicationScope(tunnelManager), null, new TunnelManager$onCreate$1(tunnelManager, null), 3);
            Context applicationContext4 = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
            this.networkState = new NetworkState(applicationContext4, new Application$$ExternalSyntheticLambda1(0, this));
            AwaitKt.launch$default(contextScope, defaultIoScheduler, new Application$onCreate$4(this, continuation, b), 2);
            return;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootShell");
        throw null;
    }

    @Override // android.app.Application
    public final void onTerminate() {
        NetworkState networkState = this.networkState;
        if (networkState != null) {
            if (!networkState.isListenerBound) {
                Log.d("AmneziaWG/NetworkState", "Network listener not bound, nothing to unbind");
            } else {
                Log.d("AmneziaWG/NetworkState", "Unbind network listener");
                try {
                    ((ConnectivityManager) networkState.connectivityManager$delegate.getValue()).unregisterNetworkCallback((ConnectivityManager.NetworkCallback) networkState.networkCallback$delegate.getValue());
                    Log.d("AmneziaWG/NetworkState", "Network listener unbound successfully");
                } catch (IllegalArgumentException e) {
                    Log.w("AmneziaWG/NetworkState", "Callback was not registered", e);
                } catch (SecurityException e2) {
                    Log.e("AmneziaWG/NetworkState", "SecurityException while unbinding network listener", e2);
                } catch (Exception e3) {
                    Log.e("AmneziaWG/NetworkState", "Failed to unbind network listener", e3);
                }
                networkState.isListenerBound = false;
                networkState.currentNetwork = null;
                networkState.currentNetworkType = NetworkType.NONE;
                networkState.validated = false;
            }
            AwaitKt.cancel$default(this.coroutineScope);
            super.onTerminate();
            return;
        }
        Intrinsics.throwUninitializedPropertyAccessException("networkState");
        throw null;
    }
}
