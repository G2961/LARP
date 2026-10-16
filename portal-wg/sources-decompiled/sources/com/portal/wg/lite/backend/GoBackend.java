package com.portal.wg.lite.backend;

import android.content.Context;
import android.content.Intent;
import android.net.VpnService;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.OsConstants;
import android.util.Log;
import androidx.collection.ArraySet;
import androidx.fragment.app.Fragment$$ExternalSyntheticLambda1;
import com.google.android.material.textfield.TextInputLayout$$ExternalSyntheticLambda1;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.Application$determineBackend$3$1;
import com.portal.wg.lite.backend.BackendException;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.config.Config;
import com.portal.wg.lite.config.InetEndpoint;
import com.portal.wg.lite.config.InetNetwork;
import com.portal.wg.lite.config.Interface;
import com.portal.wg.lite.config.Interface$$ExternalSyntheticLambda2;
import com.portal.wg.lite.config.Peer;
import com.portal.wg.lite.config.Peer$$ExternalSyntheticLambda1;
import com.portal.wg.lite.config.Peer$$ExternalSyntheticLambda4;
import com.portal.wg.lite.crypto.Key;
import com.portal.wg.lite.crypto.KeyFormatException;
import com.portal.wg.lite.crypto.KeyPair;
import com.portal.wg.lite.model.ObservableTunnel;
import java.io.File;
import java.net.InetAddress;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.flow.SafeFlow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class GoBackend implements Backend {
    public static TextInputLayout$$ExternalSyntheticLambda1 alwaysOnCallback;
    public static KeyPair vpnService = new KeyPair(28);
    public final Context context;
    public Config currentConfig;
    public Tunnel currentTunnel;
    public int currentTunnelHandle = -1;
    public SafeFlow statusCallback;
    public Thread statusThread;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public class VpnService extends android.net.VpnService {
        public GoBackend owner;

        @Override // android.app.Service
        public final void onCreate() {
            KeyPair keyPair = GoBackend.vpnService;
            if (((LinkedBlockingQueue) keyPair.privateKey).offer(this)) {
                ((FutureTask) keyPair.publicKey).run();
            }
            super.onCreate();
        }

        @Override // android.app.Service
        public final void onDestroy() {
            Tunnel tunnel;
            GoBackend goBackend = this.owner;
            if (goBackend != null && (tunnel = goBackend.currentTunnel) != null) {
                int i = goBackend.currentTunnelHandle;
                if (i != -1) {
                    com.portal.wg.lite.GoBackend.awgTurnOff(i);
                }
                GoBackend goBackend2 = this.owner;
                goBackend2.currentTunnel = null;
                goBackend2.currentTunnelHandle = -1;
                goBackend2.currentConfig = null;
                ((ObservableTunnel) tunnel).onStateChanged(Tunnel.State.DOWN);
            }
            GoBackend.vpnService.getClass();
            GoBackend.vpnService = new KeyPair(28);
            super.onDestroy();
        }

        @Override // android.app.Service
        public final int onStartCommand(Intent intent, int i, int i2) {
            KeyPair keyPair = GoBackend.vpnService;
            if (((LinkedBlockingQueue) keyPair.privateKey).offer(this)) {
                ((FutureTask) keyPair.publicKey).run();
            }
            if (intent == null || intent.getComponent() == null || !intent.getComponent().getPackageName().equals(getPackageName())) {
                Log.d("AmneziaWG/GoBackend", "Service started by Always-on VPN feature");
                if (GoBackend.alwaysOnCallback != null) {
                    String str = Application.USER_AGENT;
                    AwaitKt.launch$default(ResultKt.getApplicationScope(ResultKt.get()), null, new Application$determineBackend$3$1(2, null, 0), 3);
                }
            }
            return super.onStartCommand(intent, i, i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if ((r1 instanceof java.lang.RuntimeException) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        throw ((java.lang.RuntimeException) r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        throw new java.lang.RuntimeException(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0044, code lost:
    
        if (r2 == null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GoBackend(Context context) {
        try {
            System.loadLibrary("wg-go");
        } catch (UnsatisfiedLinkError e) {
            e = e;
            Log.d("AmneziaWG/SharedLibraryLoader", "Failed to load library normally, so attempting to extract from apk", e);
            File file = null;
            try {
                try {
                    file = File.createTempFile("lib", ".so", context.getCodeCacheDir());
                    if (ResultKt.extractLibrary(context, "wg-go", file)) {
                        System.load(file.getAbsolutePath());
                        file.delete();
                    }
                } catch (Exception e2) {
                    e = e2;
                    Log.d("AmneziaWG/SharedLibraryLoader", "Failed to load library apk:/wg-go", e);
                }
            } finally {
                if (file != null) {
                    file.delete();
                }
            }
        }
        this.context = context;
    }

    @Override // com.portal.wg.lite.backend.Backend
    public final Set getRunningTunnelNames() {
        if (this.currentTunnel != null) {
            ArraySet arraySet = new ArraySet(0);
            arraySet.add(((ObservableTunnel) this.currentTunnel).name);
            return arraySet;
        }
        return Collections.EMPTY_SET;
    }

    @Override // com.portal.wg.lite.backend.Backend
    public final Tunnel.State getState(Tunnel tunnel) {
        if (this.currentTunnel == tunnel) {
            return Tunnel.State.UP;
        }
        return Tunnel.State.DOWN;
    }

    @Override // com.portal.wg.lite.backend.Backend
    public final Statistics getStatistics(Tunnel tunnel) {
        int i;
        String awgGetConfig;
        Statistics statistics = new Statistics();
        if (tunnel == this.currentTunnel && (i = this.currentTunnelHandle) != -1 && (awgGetConfig = com.portal.wg.lite.GoBackend.awgGetConfig(i)) != null) {
            String[] split = awgGetConfig.split("\\n");
            Key key = null;
            long j = 0;
            long j2 = 0;
            long j3 = 0;
            for (String str : split) {
                if (str.startsWith("public_key=")) {
                    if (key != null) {
                        statistics.add(key, j, j2, j3);
                    }
                    try {
                        key = Key.fromHex(str.substring(11));
                    } catch (KeyFormatException unused) {
                        key = null;
                    }
                    j = 0;
                    j2 = 0;
                } else {
                    if (str.startsWith("rx_bytes=")) {
                        if (key != null) {
                            try {
                                j = Long.parseLong(str.substring(9));
                            } catch (NumberFormatException unused2) {
                                j = 0;
                            }
                        }
                    } else if (str.startsWith("tx_bytes=")) {
                        if (key != null) {
                            try {
                                j2 = Long.parseLong(str.substring(9));
                            } catch (NumberFormatException unused3) {
                                j2 = 0;
                            }
                        }
                    } else if (str.startsWith("last_handshake_time_sec=")) {
                        if (key != null) {
                            try {
                                j3 += Long.parseLong(str.substring(24)) * 1000;
                            } catch (NumberFormatException unused4) {
                            }
                        }
                    } else if (str.startsWith("last_handshake_time_nsec=") && key != null) {
                        j3 += Long.parseLong(str.substring(25)) / 1000000;
                    }
                }
                j3 = 0;
            }
            if (key != null) {
                statistics.add(key, j, j2, j3);
            }
        }
        return statistics;
    }

    @Override // com.portal.wg.lite.backend.Backend
    public final String getVersion() {
        return com.portal.wg.lite.GoBackend.awgVersion();
    }

    @Override // com.portal.wg.lite.backend.Backend
    public final Tunnel.State setState(Tunnel.State state, Tunnel tunnel, Config config) {
        Tunnel.State state2 = getState(tunnel);
        Tunnel.State state3 = Tunnel.State.TOGGLE;
        Tunnel.State state4 = Tunnel.State.DOWN;
        Tunnel.State state5 = Tunnel.State.UP;
        if (state == state3) {
            if (state2 == state5) {
                state = state4;
            } else {
                state = state5;
            }
        }
        if (state == state2 && tunnel == this.currentTunnel && config == this.currentConfig) {
            return state2;
        }
        if (state == state5) {
            Config config2 = this.currentConfig;
            Tunnel tunnel2 = this.currentTunnel;
            if (tunnel2 != null) {
                setStateInternal$1(state4, tunnel2, null);
            }
            try {
                setStateInternal$1(state, tunnel, config);
            } catch (Exception e) {
                if (tunnel2 != null) {
                    setStateInternal$1(state5, tunnel2, config2);
                }
                throw e;
            }
        } else if (state == state4 && tunnel == this.currentTunnel) {
            setStateInternal$1(state4, tunnel, null);
        }
        return getState(tunnel);
    }

    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.portal.wg.lite.backend.Tunnel, com.portal.wg.lite.config.Config] */
    /* JADX WARN: Type inference failed for: r8v3 */
    public final void setStateInternal$1(Tunnel.State newState, Tunnel tunnel, Config config) {
        ?? r8;
        char c;
        StringBuilder sb = new StringBuilder("Bringing tunnel ");
        ObservableTunnel observableTunnel = (ObservableTunnel) tunnel;
        sb.append(observableTunnel.name);
        sb.append(' ');
        sb.append(newState);
        Log.i("AmneziaWG/GoBackend", sb.toString());
        if (newState == Tunnel.State.UP) {
            if (config != null) {
                List<Peer> list = config.peers;
                Interface r10 = config.interfaze;
                Context context = this.context;
                if (android.net.VpnService.prepare(context) == null) {
                    if (((LinkedBlockingQueue) vpnService.privateKey).isEmpty()) {
                        Log.d("AmneziaWG/GoBackend", "Requesting to start VpnService");
                        context.startService(new Intent(context, (Class<?>) VpnService.class));
                    }
                    try {
                        VpnService vpnService2 = (VpnService) ((FutureTask) vpnService.publicKey).get(2L, TimeUnit.SECONDS);
                        vpnService2.owner = this;
                        if (this.currentTunnelHandle != -1) {
                            Log.w("AmneziaWG/GoBackend", "Tunnel already up");
                            return;
                        }
                        int i = 0;
                        loop0: while (true) {
                            c = '\n';
                            if (i >= 10) {
                                break;
                            }
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                InetEndpoint inetEndpoint = (InetEndpoint) ((Peer) it.next()).endpoint.orElse(null);
                                if (inetEndpoint != null) {
                                    String str = inetEndpoint.host;
                                    if (inetEndpoint.getResolved().orElse(null) == null) {
                                        if (i < 9) {
                                            Log.w("AmneziaWG/GoBackend", "DNS host \"" + str + "\" failed to resolve; trying again");
                                            Thread.sleep(1000L);
                                            i++;
                                        } else {
                                            throw new BackendException(BackendException.Reason.DNS_RESOLUTION_FAILURE, str);
                                        }
                                    }
                                }
                            }
                            break loop0;
                        }
                        StringBuilder sb2 = new StringBuilder();
                        r10.getClass();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("private_key=");
                        sb3.append(((Key) r10.keyPair.privateKey).toHex());
                        sb3.append('\n');
                        r10.listenPort.ifPresent(new Interface$$ExternalSyntheticLambda2(sb3, 29));
                        r10.junkPacketCount.ifPresent(new Interface$$ExternalSyntheticLambda2(sb3, 2));
                        r10.junkPacketMinSize.ifPresent(new Interface$$ExternalSyntheticLambda2(sb3, 3));
                        r10.junkPacketMaxSize.ifPresent(new Interface$$ExternalSyntheticLambda2(sb3, 4));
                        r10.initPacketJunkSize.ifPresent(new Interface$$ExternalSyntheticLambda2(sb3, 5));
                        r10.responsePacketJunkSize.ifPresent(new Interface$$ExternalSyntheticLambda2(sb3, 6));
                        r10.cookieReplyPacketJunkSize.ifPresent(new Interface$$ExternalSyntheticLambda2(sb3, 7));
                        r10.transportPacketJunkSize.ifPresent(new Interface$$ExternalSyntheticLambda2(sb3, 8));
                        r10.initPacketMagicHeader.ifPresent(new Interface$$ExternalSyntheticLambda2(sb3, 9));
                        r10.responsePacketMagicHeader.ifPresent(new Interface$$ExternalSyntheticLambda2(sb3, 10));
                        r10.underloadPacketMagicHeader.ifPresent(new Peer$$ExternalSyntheticLambda1(sb3, 1));
                        r10.transportPacketMagicHeader.ifPresent(new Peer$$ExternalSyntheticLambda1(sb3, 2));
                        r10.specialJunkI1.ifPresent(new Peer$$ExternalSyntheticLambda1(sb3, 3));
                        r10.specialJunkI2.ifPresent(new Peer$$ExternalSyntheticLambda1(sb3, 4));
                        r10.specialJunkI3.ifPresent(new Peer$$ExternalSyntheticLambda1(sb3, 5));
                        r10.specialJunkI4.ifPresent(new Peer$$ExternalSyntheticLambda1(sb3, 6));
                        r10.specialJunkI5.ifPresent(new Interface$$ExternalSyntheticLambda2(sb3, 1));
                        sb2.append(sb3.toString());
                        sb2.append("replace_peers=true\n");
                        for (Peer peer : list) {
                            peer.getClass();
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append("public_key=");
                            sb4.append(peer.publicKey.toHex());
                            sb4.append(c);
                            for (InetNetwork inetNetwork : peer.allowedIps) {
                                sb4.append("allowed_ip=");
                                sb4.append(inetNetwork);
                                sb4.append('\n');
                                c = '\n';
                            }
                            peer.endpoint.flatMap(new Peer$$ExternalSyntheticLambda4(0)).ifPresent(new Peer$$ExternalSyntheticLambda1(sb4, 9));
                            peer.persistentKeepalive.ifPresent(new Peer$$ExternalSyntheticLambda1(sb4, 10));
                            peer.preSharedKey.ifPresent(new Peer$$ExternalSyntheticLambda1(sb4, 11));
                            sb2.append(sb4.toString());
                            c = '\n';
                        }
                        String sb5 = sb2.toString();
                        VpnService.Builder builder = new VpnService.Builder(vpnService2);
                        builder.setSession(observableTunnel.name);
                        Iterator it2 = r10.excludedApplications.iterator();
                        while (it2.hasNext()) {
                            builder.addDisallowedApplication((String) it2.next());
                        }
                        Iterator it3 = r10.includedApplications.iterator();
                        while (it3.hasNext()) {
                            builder.addAllowedApplication((String) it3.next());
                        }
                        for (InetNetwork inetNetwork2 : r10.addresses) {
                            builder.addAddress(inetNetwork2.address, inetNetwork2.mask);
                        }
                        Iterator it4 = r10.dnsServers.iterator();
                        while (it4.hasNext()) {
                            builder.addDnsServer(((InetAddress) it4.next()).getHostAddress());
                        }
                        Iterator it5 = r10.dnsSearchDomains.iterator();
                        while (it5.hasNext()) {
                            builder.addSearchDomain((String) it5.next());
                        }
                        Iterator it6 = list.iterator();
                        boolean z = false;
                        while (it6.hasNext()) {
                            for (InetNetwork inetNetwork3 : ((Peer) it6.next()).allowedIps) {
                                int i2 = inetNetwork3.mask;
                                if (i2 == 0) {
                                    z = true;
                                }
                                builder.addRoute(inetNetwork3.address, i2);
                            }
                        }
                        if (!z || list.size() != 1) {
                            builder.allowFamily(OsConstants.AF_INET);
                            builder.allowFamily(OsConstants.AF_INET6);
                        }
                        builder.setMtu(((Integer) r10.mtu.orElse(1280)).intValue());
                        if (Build.VERSION.SDK_INT >= 29) {
                            builder.setMetered(false);
                        }
                        vpnService2.setUnderlyingNetworks(null);
                        builder.setBlocking(true);
                        ParcelFileDescriptor establish = builder.establish();
                        try {
                            if (establish != null) {
                                Log.d("AmneziaWG/GoBackend", "Go backend " + com.portal.wg.lite.GoBackend.awgVersion());
                                this.currentTunnelHandle = com.portal.wg.lite.GoBackend.awgTurnOn(((ObservableTunnel) tunnel).name, establish.detachFd(), sb5);
                                establish.close();
                                int i3 = this.currentTunnelHandle;
                                if (i3 >= 0) {
                                    this.currentTunnel = tunnel;
                                    this.currentConfig = config;
                                    vpnService2.protect(com.portal.wg.lite.GoBackend.awgGetSocketV4(i3));
                                    vpnService2.protect(com.portal.wg.lite.GoBackend.awgGetSocketV6(this.currentTunnelHandle));
                                    Thread thread = this.statusThread;
                                    if (thread != null) {
                                        thread.interrupt();
                                        this.statusThread = null;
                                    }
                                    Log.d("AmneziaWG/GoBackend", "Launch status job");
                                    Thread thread2 = new Thread(new Fragment$$ExternalSyntheticLambda1(18, this), "StatusJob");
                                    this.statusThread = thread2;
                                    thread2.start();
                                } else {
                                    throw new BackendException(BackendException.Reason.GO_ACTIVATION_ERROR_CODE, Integer.valueOf(this.currentTunnelHandle));
                                }
                            } else {
                                throw new BackendException(BackendException.Reason.TUN_CREATION_ERROR, new Object[0]);
                            }
                        } finally {
                        }
                    } catch (TimeoutException e) {
                        BackendException backendException = new BackendException(BackendException.Reason.UNABLE_TO_START_VPN, new Object[0]);
                        backendException.initCause(e);
                        throw backendException;
                    }
                } else {
                    throw new BackendException(BackendException.Reason.VPN_NOT_AUTHORIZED, new Object[0]);
                }
            } else {
                throw new BackendException(BackendException.Reason.TUNNEL_MISSING_CONFIG, new Object[0]);
            }
        } else {
            if (this.currentTunnelHandle == -1) {
                Log.w("AmneziaWG/GoBackend", "Tunnel already down");
                return;
            }
            Thread thread3 = this.statusThread;
            if (thread3 != null) {
                thread3.interrupt();
                r8 = 0;
                this.statusThread = null;
            } else {
                r8 = 0;
            }
            int i4 = this.currentTunnelHandle;
            this.currentTunnel = r8;
            this.currentTunnelHandle = -1;
            this.currentConfig = r8;
            com.portal.wg.lite.GoBackend.awgTurnOff(i4);
            try {
                ((VpnService) ((FutureTask) vpnService.publicKey).get(0L, TimeUnit.NANOSECONDS)).stopSelf();
            } catch (TimeoutException unused) {
            }
        }
        observableTunnel.getClass();
        Intrinsics.checkNotNullParameter(newState, "newState");
        observableTunnel.onStateChanged(newState);
    }

    @Override // com.portal.wg.lite.backend.Backend
    public final void setStatusCallback(SafeFlow safeFlow) {
        this.statusCallback = safeFlow;
    }
}
