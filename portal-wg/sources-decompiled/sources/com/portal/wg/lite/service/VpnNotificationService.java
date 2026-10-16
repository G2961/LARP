package com.portal.wg.lite.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat$Builder;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.R;
import com.portal.wg.lite.backend.Statistics;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.databinding.ObservableSortedKeyedArrayList;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.model.TunnelManager;
import com.portal.wg.lite.util.QuantityFormatter;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class VpnNotificationService extends Service {
    public static final /* synthetic */ int $r8$clinit = 0;
    public volatile boolean isPaused;
    public int noTunnelCount;
    public final ContextScope scope;
    public StandaloneCoroutine statsJob;

    public VpnNotificationService() {
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        HandlerContext handlerContext = MainDispatcherLoader.dispatcher;
        JobImpl jobImpl = new JobImpl();
        handlerContext.getClass();
        this.scope = AwaitKt.CoroutineScope(ResultKt.plus(handlerContext, jobImpl));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:(5:11|12|13|(1:15)(1:18)|16)(2:19|20))(1:21))(3:47|(2:49|(2:51|42))|16)|22|(1:24)(4:25|(2:26|(2:28|(2:30|31)(1:44))(2:45|46))|32|(1:(2:36|(2:38|39))(3:40|(3:43|13|(0)(0))|42))(1:34))|16))|53|6|7|(0)(0)|22|(0)(0)|16) */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a6 A[Catch: all -> 0x00c5, TRY_LEAVE, TryCatch #0 {all -> 0x00c5, blocks: (B:12:0x002a, B:13:0x009f, B:18:0x00a6, B:21:0x0037, B:22:0x0055, B:25:0x005d, B:26:0x0061, B:28:0x0067, B:32:0x0076, B:36:0x0080, B:38:0x0087, B:40:0x008e, B:49:0x0044), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d A[Catch: all -> 0x00c5, TryCatch #0 {all -> 0x00c5, blocks: (B:12:0x002a, B:13:0x009f, B:18:0x00a6, B:21:0x0037, B:22:0x0055, B:25:0x005d, B:26:0x0061, B:28:0x0067, B:32:0x0076, B:36:0x0080, B:38:0x0087, B:40:0x008e, B:49:0x0044), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$updateStats(VpnNotificationService vpnNotificationService, ContinuationImpl continuationImpl) {
        VpnNotificationService$updateStats$1 vpnNotificationService$updateStats$1;
        int i;
        Object obj;
        ObservableTunnel observableTunnel;
        Unit unit = Unit.INSTANCE;
        if (continuationImpl instanceof VpnNotificationService$updateStats$1) {
            vpnNotificationService$updateStats$1 = (VpnNotificationService$updateStats$1) continuationImpl;
            int i2 = vpnNotificationService$updateStats$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vpnNotificationService$updateStats$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = vpnNotificationService$updateStats$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = vpnNotificationService$updateStats$1.label;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            observableTunnel = vpnNotificationService$updateStats$1.L$1;
                            ResultKt.throwOnFailure(obj2);
                            Statistics statistics = (Statistics) obj2;
                            if (vpnNotificationService.isPaused) {
                                String string = vpnNotificationService.getString(R.string.notif_status_connected, observableTunnel.name);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                vpnNotificationService.postNotification(string, statistics.totalRx(), statistics.totalTx(), false);
                            }
                            return unit;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                } else {
                    ResultKt.throwOnFailure(obj2);
                    if (!vpnNotificationService.isPaused) {
                        String str = Application.USER_AGENT;
                        TunnelManager tunnelManager = ResultKt.getTunnelManager();
                        vpnNotificationService$updateStats$1.label = 1;
                        obj2 = tunnelManager.tunnels.awaitInternal(vpnNotificationService$updateStats$1);
                        if (obj2 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return unit;
                }
                ObservableSortedKeyedArrayList observableSortedKeyedArrayList = (ObservableSortedKeyedArrayList) obj2;
                if (vpnNotificationService.isPaused) {
                    Iterator it = observableSortedKeyedArrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            if (((ObservableTunnel) obj).state == Tunnel.State.UP) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    ObservableTunnel observableTunnel2 = (ObservableTunnel) obj;
                    if (!vpnNotificationService.isPaused) {
                        if (observableTunnel2 == null) {
                            int i3 = vpnNotificationService.noTunnelCount + 1;
                            vpnNotificationService.noTunnelCount = i3;
                            if (i3 >= 2) {
                                vpnNotificationService.stopForeground(1);
                                vpnNotificationService.stopSelf();
                                return unit;
                            }
                        } else {
                            vpnNotificationService.noTunnelCount = 0;
                            vpnNotificationService$updateStats$1.L$1 = observableTunnel2;
                            vpnNotificationService$updateStats$1.label = 2;
                            Object statisticsAsync = observableTunnel2.getStatisticsAsync(vpnNotificationService$updateStats$1);
                            if (statisticsAsync != coroutineSingletons) {
                                observableTunnel = observableTunnel2;
                                obj2 = statisticsAsync;
                                Statistics statistics2 = (Statistics) obj2;
                                if (vpnNotificationService.isPaused) {
                                }
                            }
                            return coroutineSingletons;
                        }
                    }
                }
                return unit;
            }
        }
        vpnNotificationService$updateStats$1 = new VpnNotificationService$updateStats$1(vpnNotificationService, continuationImpl);
        Object obj22 = vpnNotificationService$updateStats$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = vpnNotificationService$updateStats$1.label;
        if (i == 0) {
        }
        ObservableSortedKeyedArrayList observableSortedKeyedArrayList2 = (ObservableSortedKeyedArrayList) obj22;
        if (vpnNotificationService.isPaused) {
        }
        return unit;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        NotificationChannel notificationChannel = new NotificationChannel("vpn_status_channel", getString(R.string.notif_channel_name), 2);
        notificationChannel.setShowBadge(false);
        notificationChannel.enableLights(false);
        notificationChannel.enableVibration(false);
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
        String string = getString(R.string.notif_status_disconnected);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        postNotification(string, 0L, 0L, false);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        StandaloneCoroutine standaloneCoroutine = this.statsJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.statsJob = null;
        AwaitKt.cancel$default(this.scope);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        String str;
        Continuation continuation = null;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -417821590) {
                if (hashCode != -6672359) {
                    if (hashCode == 1095007982 && str.equals("com.portal.wg.lite.action.VPN_STOP")) {
                        StandaloneCoroutine standaloneCoroutine = this.statsJob;
                        if (standaloneCoroutine != null) {
                            standaloneCoroutine.cancel(null);
                        }
                        this.statsJob = null;
                        AwaitKt.launch$default(this.scope, null, new VpnNotificationService$handleStop$1(this, continuation, 0), 3);
                        return 1;
                    }
                } else if (str.equals("com.portal.wg.lite.action.VPN_RESUME")) {
                    this.isPaused = false;
                    this.noTunnelCount = 0;
                    AwaitKt.launch$default(this.scope, null, new VpnNotificationService$handleResume$1(this, null), 3);
                    return 1;
                }
            } else if (str.equals("com.portal.wg.lite.action.VPN_PAUSE")) {
                this.isPaused = true;
                StandaloneCoroutine standaloneCoroutine2 = this.statsJob;
                if (standaloneCoroutine2 != null) {
                    standaloneCoroutine2.cancel(null);
                }
                this.statsJob = null;
                AwaitKt.launch$default(this.scope, null, new VpnNotificationService$handlePause$1(this, continuation, 0), 3);
                return 1;
            }
        }
        if (!this.isPaused) {
            this.isPaused = false;
            this.noTunnelCount = 0;
            StandaloneCoroutine standaloneCoroutine3 = this.statsJob;
            if (standaloneCoroutine3 != null) {
                standaloneCoroutine3.cancel(null);
            }
            this.statsJob = null;
            this.statsJob = AwaitKt.launch$default(this.scope, null, new VpnNotificationService$handleStop$1(this, continuation, 1), 3);
        }
        return 1;
    }

    public final PendingIntent pendingServiceAction(String str, int i) {
        PendingIntent service = PendingIntent.getService(this, i, new Intent(this, (Class<?>) VpnNotificationService.class).setAction(str), 201326592);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return service;
    }

    public final void postNotification(String str, long j, long j2, boolean z) {
        PendingIntent pendingIntent;
        String string;
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        if (launchIntentForPackage != null) {
            pendingIntent = PendingIntent.getActivity(this, 0, launchIntentForPackage, 67108864);
        } else {
            pendingIntent = null;
        }
        if (j <= 0 && j2 <= 0) {
            string = "";
        } else {
            string = getString(R.string.notif_traffic, QuantityFormatter.formatBytes(j), QuantityFormatter.formatBytes(j2));
        }
        Intrinsics.checkNotNull(string);
        NotificationCompat$Builder notificationCompat$Builder = new NotificationCompat$Builder(this, "vpn_status_channel");
        notificationCompat$Builder.mNotification.icon = R.drawable.ic_notification;
        notificationCompat$Builder.mContentTitle = NotificationCompat$Builder.limitCharSequenceLength(str);
        notificationCompat$Builder.mContentText = NotificationCompat$Builder.limitCharSequenceLength(string);
        notificationCompat$Builder.mContentIntent = pendingIntent;
        notificationCompat$Builder.setFlag(2, true);
        notificationCompat$Builder.mPriority = -1;
        notificationCompat$Builder.mCategory = "service";
        notificationCompat$Builder.mVisibility = 1;
        notificationCompat$Builder.setFlag(8, true);
        if (z) {
            notificationCompat$Builder.addAction(getString(R.string.notif_action_resume), pendingServiceAction("com.portal.wg.lite.action.VPN_RESUME", 3));
            notificationCompat$Builder.addAction(getString(R.string.notif_action_stop), pendingServiceAction("com.portal.wg.lite.action.VPN_STOP", 2));
        } else {
            notificationCompat$Builder.addAction(getString(R.string.notif_action_pause), pendingServiceAction("com.portal.wg.lite.action.VPN_PAUSE", 1));
            notificationCompat$Builder.addAction(getString(R.string.notif_action_stop), pendingServiceAction("com.portal.wg.lite.action.VPN_STOP", 2));
        }
        Notification build = notificationCompat$Builder.build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        if (Build.VERSION.SDK_INT >= 29) {
            startForeground(9001, build, 1);
        } else {
            startForeground(9001, build);
        }
    }
}
