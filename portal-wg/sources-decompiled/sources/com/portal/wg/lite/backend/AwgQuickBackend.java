package com.portal.wg.lite.backend;

import android.content.Context;
import android.util.Log;
import android.util.Pair;
import androidx.fragment.app.Fragment$$ExternalSyntheticLambda1;
import com.portal.wg.lite.backend.BackendException;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.config.Config;
import com.portal.wg.lite.crypto.Key;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.util.RootShell;
import com.portal.wg.lite.util.ToolsInstaller;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlinx.coroutines.flow.SafeFlow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class AwgQuickBackend implements Backend {
    public Tunnel currentTunnel;
    public final File localTemporaryDir;
    public boolean multipleTunnels;
    public final RootShell rootShell;
    public final HashMap runningConfigs = new HashMap();
    public SafeFlow statusCallback;
    public Thread statusThread;
    public final ToolsInstaller toolsInstaller;

    public AwgQuickBackend(Context context, RootShell rootShell, ToolsInstaller toolsInstaller) {
        this.localTemporaryDir = new File(context.getCacheDir(), "tmp");
        this.rootShell = rootShell;
        this.toolsInstaller = toolsInstaller;
    }

    @Override // com.portal.wg.lite.backend.Backend
    public final Set getRunningTunnelNames() {
        ArrayList arrayList = new ArrayList();
        try {
            this.toolsInstaller.ensureToolsAvailable();
            if (this.rootShell.run(arrayList, "awg show interfaces") == 0 && !arrayList.isEmpty()) {
                String[] split = ((String) arrayList.get(0)).split(" ");
                HashSet hashSet = new HashSet(split.length);
                for (String str : split) {
                    Objects.requireNonNull(str);
                    if (!hashSet.add(str)) {
                        throw new IllegalArgumentException("duplicate element: " + ((Object) str));
                    }
                }
                return Collections.unmodifiableSet(hashSet);
            }
            return Collections.EMPTY_SET;
        } catch (Exception e) {
            Log.w("AmneziaWG/AwgQuickBackend", "Unable to enumerate running tunnels", e);
            return Collections.EMPTY_SET;
        }
    }

    @Override // com.portal.wg.lite.backend.Backend
    public final Tunnel.State getState(Tunnel tunnel) {
        if (getRunningTunnelNames().contains(((ObservableTunnel) tunnel).name)) {
            return Tunnel.State.UP;
        }
        return Tunnel.State.DOWN;
    }

    @Override // com.portal.wg.lite.backend.Backend
    public final Statistics getStatistics(Tunnel tunnel) {
        Statistics statistics = new Statistics();
        ArrayList arrayList = new ArrayList();
        try {
            if (this.rootShell.run(arrayList, "awg show '" + ((ObservableTunnel) tunnel).name + "' dump") == 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String[] split = ((String) it.next()).split("\\t");
                    if (split.length == 8) {
                        try {
                            statistics.add(Key.fromBase64(split[0]), Long.parseLong(split[5]), Long.parseLong(split[6]), Long.parseLong(split[4]) * 1000);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        } catch (Exception unused2) {
        }
        return statistics;
    }

    @Override // com.portal.wg.lite.backend.Backend
    public final String getVersion() {
        ArrayList arrayList = new ArrayList();
        if (this.rootShell.run(arrayList, "cat /sys/module/amneziawg/version") == 0 && !arrayList.isEmpty()) {
            return (String) arrayList.get(0);
        }
        throw new BackendException(BackendException.Reason.UNKNOWN_KERNEL_MODULE_NAME, new Object[0]);
    }

    @Override // com.portal.wg.lite.backend.Backend
    public final Tunnel.State setState(Tunnel.State state, Tunnel tunnel, Config config) {
        Config config2;
        Tunnel.State state2 = getState(tunnel);
        HashMap hashMap = this.runningConfigs;
        Config config3 = (Config) hashMap.get(tunnel);
        HashMap hashMap2 = new HashMap(hashMap);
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
        if ((state == state5 && state2 == state5 && config3 != null && config3 == config) || (state == state4 && state2 == state4)) {
            return state2;
        }
        if (state == state5) {
            this.toolsInstaller.ensureToolsAvailable();
            if (!this.multipleTunnels && state2 == state4) {
                LinkedList<Pair> linkedList = new LinkedList();
                try {
                    for (Map.Entry entry : hashMap2.entrySet()) {
                        setStateInternal(state4, (Tunnel) entry.getKey(), (Config) entry.getValue());
                        linkedList.add(Pair.create((Tunnel) entry.getKey(), (Config) entry.getValue()));
                    }
                } catch (Exception e) {
                    try {
                        for (Pair pair : linkedList) {
                            setStateInternal(state5, (Tunnel) pair.first, (Config) pair.second);
                        }
                    } catch (Exception unused) {
                    }
                    throw e;
                }
            }
            if (state2 == state5) {
                if (config3 == null) {
                    config2 = config;
                } else {
                    config2 = config3;
                }
                setStateInternal(state4, tunnel, config2);
            }
            try {
                setStateInternal(state5, tunnel, config);
                return state;
            } catch (Exception e2) {
                if (state2 == state5 && config3 != null) {
                    try {
                        setStateInternal(state5, tunnel, config3);
                    } catch (Exception unused2) {
                        throw e2;
                    }
                }
                if (!this.multipleTunnels && state2 == state4) {
                    for (Map.Entry entry2 : hashMap2.entrySet()) {
                        setStateInternal(state5, (Tunnel) entry2.getKey(), (Config) entry2.getValue());
                    }
                }
                throw e2;
            }
        }
        if (state == state4) {
            if (config3 != null) {
                config = config3;
            }
            setStateInternal(state4, tunnel, config);
        }
        return state;
    }

    public final void setStateInternal(Tunnel.State state, Tunnel tunnel, Config config) {
        StringBuilder sb = new StringBuilder("Bringing tunnel ");
        ObservableTunnel observableTunnel = (ObservableTunnel) tunnel;
        sb.append(observableTunnel.name);
        sb.append(' ');
        sb.append(state);
        Log.i("AmneziaWG/AwgQuickBackend", sb.toString());
        Objects.requireNonNull(config, "Trying to set state up with a null config");
        File file = new File(this.localTemporaryDir, observableTunnel.name + ".conf");
        FileOutputStream fileOutputStream = new FileOutputStream(file, false);
        try {
            fileOutputStream.write(config.toAwgQuickString().getBytes(StandardCharsets.UTF_8));
            fileOutputStream.close();
            String str = "awg-quick " + state.toString().toLowerCase(Locale.ENGLISH) + " '" + file.getAbsolutePath() + "'";
            Tunnel.State state2 = Tunnel.State.UP;
            if (state == state2) {
                str = "cat /sys/module/amneziawg/version && ".concat(str);
            }
            int run = this.rootShell.run(null, str);
            file.delete();
            if (run == 0) {
                HashMap hashMap = this.runningConfigs;
                if (state == state2) {
                    hashMap.put(tunnel, config);
                    this.currentTunnel = tunnel;
                    Thread thread = this.statusThread;
                    if (thread != null) {
                        thread.interrupt();
                        this.statusThread = null;
                    }
                    Log.d("AmneziaWG/AwgQuickBackend", "Launch status job");
                    Thread thread2 = new Thread(new Fragment$$ExternalSyntheticLambda1(17, this), "StatusJob");
                    this.statusThread = thread2;
                    thread2.start();
                } else {
                    Thread thread3 = this.statusThread;
                    if (thread3 != null) {
                        thread3.interrupt();
                        this.statusThread = null;
                    }
                    hashMap.remove(tunnel);
                    this.currentTunnel = null;
                }
                observableTunnel.onStateChanged(state);
                return;
            }
            throw new BackendException(BackendException.Reason.AWG_QUICK_CONFIG_ERROR_CODE, Integer.valueOf(run));
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // com.portal.wg.lite.backend.Backend
    public final void setStatusCallback(SafeFlow safeFlow) {
        this.statusCallback = safeFlow;
    }
}
