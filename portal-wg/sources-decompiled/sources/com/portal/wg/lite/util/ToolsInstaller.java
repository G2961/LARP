package com.portal.wg.lite.util;

import android.content.Context;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import kotlin.ResultKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ToolsInstaller {
    public static final String[] EXECUTABLES = {"awg", "awg-quick"};
    public static final File INSTALL_DIR;
    public Boolean areToolsAvailable;
    public final Context context;
    public Boolean installAsMagiskModule;
    public final File localBinaryDir;
    public final Object lock = new Object();
    public final RootShell rootShell;

    static {
        File file;
        File[] fileArr = {new File("/system/xbin"), new File("/system/bin")};
        String str = System.getenv("PATH");
        int i = 0;
        if (str == null) {
            file = fileArr[0];
        } else {
            List asList = Arrays.asList(str.split(":"));
            while (true) {
                if (i < 2) {
                    File file2 = fileArr[i];
                    if (asList.contains(file2.getPath()) && file2.isDirectory()) {
                        file = file2;
                        break;
                    }
                    i++;
                } else {
                    file = null;
                    break;
                }
            }
        }
        INSTALL_DIR = file;
    }

    public ToolsInstaller(Context context, RootShell rootShell) {
        this.localBinaryDir = new File(context.getCodeCacheDir(), "bin");
        this.context = context;
        this.rootShell = rootShell;
    }

    public final void ensureToolsAvailable() {
        String str;
        synchronized (this.lock) {
            try {
                if (this.areToolsAvailable == null) {
                    try {
                        if (extract()) {
                            str = "Tools are now extracted into our private binary dir";
                        } else {
                            str = "Tools were already extracted into our private binary dir";
                        }
                        Log.d("AmneziaWG/ToolsInstaller", str);
                        this.areToolsAvailable = Boolean.TRUE;
                    } catch (IOException e) {
                        Log.e("AmneziaWG/ToolsInstaller", "The awg and awg-quick tools are not available", e);
                        this.areToolsAvailable = Boolean.FALSE;
                    }
                }
                if (!this.areToolsAvailable.booleanValue()) {
                    throw new FileNotFoundException("Required tools unavailable");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean extract() {
        String[] strArr;
        File file = this.localBinaryDir;
        file.mkdirs();
        File[] fileArr = new File[2];
        File[] fileArr2 = new File[2];
        boolean z = true;
        int i = 0;
        while (true) {
            strArr = EXECUTABLES;
            if (i >= 2) {
                break;
            }
            fileArr[i] = new File(file, strArr[i]);
            fileArr2[i] = new File(file, strArr[i] + ".tmp");
            z &= fileArr[i].exists();
            i++;
        }
        if (z) {
            return false;
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (ResultKt.extractLibrary(this.context, strArr[i2], fileArr2[i2])) {
                if (fileArr2[i2].setExecutable(true, false)) {
                    if (!fileArr2[i2].renameTo(fileArr[i2])) {
                        throw new IOException("Unable to rename " + fileArr2[i2].getAbsolutePath() + " to " + fileArr[i2].getAbsolutePath());
                    }
                } else {
                    throw new IOException("Unable to mark " + fileArr2[i2].getAbsolutePath() + " as executable");
                }
            } else {
                throw new FileNotFoundException("Unable to find " + strArr[i2]);
            }
        }
        return true;
    }

    public final boolean willInstallAsMagiskModule() {
        boolean z;
        boolean booleanValue;
        synchronized (this.lock) {
            if (this.installAsMagiskModule == null) {
                try {
                    if (this.rootShell.run(null, "[ -d /data/adb/modules -a ! -f /cache/.disable_magisk ]") == OsConstants.EXIT_SUCCESS) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.installAsMagiskModule = Boolean.valueOf(z);
                } catch (Exception unused) {
                    this.installAsMagiskModule = Boolean.FALSE;
                }
            }
            booleanValue = this.installAsMagiskModule.booleanValue();
        }
        return booleanValue;
    }
}
