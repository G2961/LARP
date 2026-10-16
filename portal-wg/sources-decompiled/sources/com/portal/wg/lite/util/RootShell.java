package com.portal.wg.lite.util;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.UUID;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class RootShell {
    public final File localBinaryDir;
    public final File localTemporaryDir;
    public final Object lock = new Object();
    public final String preamble;
    public Process process;
    public BufferedReader stderr;
    public OutputStreamWriter stdin;
    public BufferedReader stdout;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class RootShellException extends Exception {
        public final Object[] format;
        public final Reason reason;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
        /* loaded from: classes.dex */
        public final class Reason {
            public static final /* synthetic */ Reason[] $VALUES;
            public static final Reason CREATE_BIN_DIR_ERROR;
            public static final Reason CREATE_TEMP_DIR_ERROR;
            public static final Reason NO_ROOT_ACCESS;
            public static final Reason SHELL_EXIT_STATUS_READ_ERROR;
            public static final Reason SHELL_MARKER_COUNT_ERROR;
            public static final Reason SHELL_START_ERROR;

            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, com.portal.wg.lite.util.RootShell$RootShellException$Reason] */
            /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, com.portal.wg.lite.util.RootShell$RootShellException$Reason] */
            /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, com.portal.wg.lite.util.RootShell$RootShellException$Reason] */
            /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, com.portal.wg.lite.util.RootShell$RootShellException$Reason] */
            /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, com.portal.wg.lite.util.RootShell$RootShellException$Reason] */
            /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, com.portal.wg.lite.util.RootShell$RootShellException$Reason] */
            static {
                ?? r0 = new Enum("NO_ROOT_ACCESS", 0);
                NO_ROOT_ACCESS = r0;
                ?? r1 = new Enum("SHELL_MARKER_COUNT_ERROR", 1);
                SHELL_MARKER_COUNT_ERROR = r1;
                ?? r2 = new Enum("SHELL_EXIT_STATUS_READ_ERROR", 2);
                SHELL_EXIT_STATUS_READ_ERROR = r2;
                ?? r3 = new Enum("SHELL_START_ERROR", 3);
                SHELL_START_ERROR = r3;
                ?? r4 = new Enum("CREATE_BIN_DIR_ERROR", 4);
                CREATE_BIN_DIR_ERROR = r4;
                ?? r5 = new Enum("CREATE_TEMP_DIR_ERROR", 5);
                CREATE_TEMP_DIR_ERROR = r5;
                $VALUES = new Reason[]{r0, r1, r2, r3, r4, r5};
            }

            public static Reason valueOf(String str) {
                return (Reason) Enum.valueOf(Reason.class, str);
            }

            public static Reason[] values() {
                return (Reason[]) $VALUES.clone();
            }
        }

        public RootShellException(Reason reason, Object... objArr) {
            this.reason = reason;
            this.format = objArr;
        }
    }

    public RootShell(Context context) {
        File file = new File(context.getCodeCacheDir(), "bin");
        this.localBinaryDir = file;
        File file2 = new File(context.getCacheDir(), "tmp");
        this.localTemporaryDir = file2;
        String packageName = context.getPackageName();
        if (!packageName.contains("'")) {
            this.preamble = String.format("export CALLING_PACKAGE='%s' PATH=\"%s:$PATH\" TMPDIR='%s'; magisk --sqlite \"UPDATE policies SET notification=0, logging=0 WHERE uid=%d\" >/dev/null 2>&1; id -u\n", packageName, file, file2, Integer.valueOf(Process.myUid()));
            return;
        }
        throw new RuntimeException("Impossibly invalid package name contains a single quote");
    }

    public final boolean isRunning() {
        synchronized (this.lock) {
            try {
                Process process = this.process;
                if (process != null) {
                    process.exitValue();
                }
            } catch (IllegalThreadStateException unused) {
                return true;
            }
        }
        return false;
    }

    public final int run(ArrayList arrayList, String str) {
        int i;
        int i2;
        synchronized (this.lock) {
            try {
                start();
                String uuid = UUID.randomUUID().toString();
                Log.v("AmneziaWG/RootShell", "executing: " + str);
                this.stdin.write("echo " + uuid + "; echo " + uuid + " >&2; (" + str + "); ret=$?; echo " + uuid + " $ret; echo " + uuid + " $ret >&2\n");
                this.stdin.flush();
                int i3 = 0;
                while (true) {
                    String readLine = this.stdout.readLine();
                    if (readLine != null) {
                        if (readLine.startsWith(uuid)) {
                            i3++;
                            if (readLine.length() > uuid.length() + 1) {
                                i = Integer.valueOf(readLine.substring(uuid.length() + 1)).intValue();
                                break;
                            }
                        } else if (i3 > 0) {
                            if (arrayList != null) {
                                arrayList.add(readLine);
                            }
                            Log.v("AmneziaWG/RootShell", "stdout: " + readLine);
                        }
                    } else {
                        i = Integer.MIN_VALUE;
                        break;
                    }
                }
                while (true) {
                    String readLine2 = this.stderr.readLine();
                    if (readLine2 != null) {
                        if (readLine2.startsWith(uuid)) {
                            i3++;
                            if (readLine2.length() > uuid.length() + 1) {
                                i2 = Integer.valueOf(readLine2.substring(uuid.length() + 1)).intValue();
                                break;
                            }
                        } else if (i3 > 2) {
                            Log.v("AmneziaWG/RootShell", "stderr: " + readLine2);
                        }
                    } else {
                        i2 = Integer.MAX_VALUE;
                        break;
                    }
                }
                if (i3 == 4) {
                    if (i == i2) {
                        Log.v("AmneziaWG/RootShell", "exit: " + i);
                    } else {
                        throw new RootShellException(RootShellException.Reason.SHELL_EXIT_STATUS_READ_ERROR, new Object[0]);
                    }
                } else {
                    throw new RootShellException(RootShellException.Reason.SHELL_MARKER_COUNT_ERROR, Integer.valueOf(i3));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void start() {
        String readLine;
        String str = System.getenv("PATH");
        if (str != null) {
            for (String str2 : str.split(":")) {
                if (new File(str2, "su").canExecute()) {
                    synchronized (this.lock) {
                        try {
                            if (isRunning()) {
                                return;
                            }
                            if (!this.localBinaryDir.isDirectory() && !this.localBinaryDir.mkdirs()) {
                                throw new RootShellException(RootShellException.Reason.CREATE_BIN_DIR_ERROR, new Object[0]);
                            }
                            if (!this.localTemporaryDir.isDirectory() && !this.localTemporaryDir.mkdirs()) {
                                throw new RootShellException(RootShellException.Reason.CREATE_TEMP_DIR_ERROR, new Object[0]);
                            }
                            try {
                                try {
                                    ProcessBuilder command = new ProcessBuilder(new String[0]).command("su");
                                    command.environment().put("LC_ALL", "C");
                                    try {
                                        this.process = command.start();
                                        OutputStream outputStream = this.process.getOutputStream();
                                        Charset charset = StandardCharsets.UTF_8;
                                        this.stdin = new OutputStreamWriter(outputStream, charset);
                                        this.stdout = new BufferedReader(new InputStreamReader(this.process.getInputStream(), charset));
                                        this.stderr = new BufferedReader(new InputStreamReader(this.process.getErrorStream(), charset));
                                        this.stdin.write(this.preamble);
                                        this.stdin.flush();
                                        String readLine2 = this.stdout.readLine();
                                        if ("0".equals(readLine2)) {
                                            if (!isRunning()) {
                                                do {
                                                    readLine = this.stderr.readLine();
                                                    if (readLine != null) {
                                                        Log.w("AmneziaWG/RootShell", "Root check returned an error: " + readLine);
                                                    } else {
                                                        throw new RootShellException(RootShellException.Reason.SHELL_START_ERROR, Integer.valueOf(this.process.exitValue()));
                                                    }
                                                } while (!readLine.contains("Permission denied"));
                                                throw new RootShellException(RootShellException.Reason.NO_ROOT_ACCESS, new Object[0]);
                                            }
                                            return;
                                        }
                                        Log.w("AmneziaWG/RootShell", "Root check did not return correct UID: " + readLine2);
                                        throw new RootShellException(RootShellException.Reason.NO_ROOT_ACCESS, new Object[0]);
                                    } catch (IOException e) {
                                        RootShellException rootShellException = new RootShellException(RootShellException.Reason.NO_ROOT_ACCESS, new Object[0]);
                                        rootShellException.initCause(e);
                                        throw rootShellException;
                                    }
                                } catch (RootShellException e2) {
                                    e = e2;
                                    synchronized (this.lock) {
                                        try {
                                            Process process = this.process;
                                            if (process != null) {
                                                process.destroy();
                                                this.process = null;
                                            }
                                        } finally {
                                        }
                                    }
                                    throw e;
                                }
                            } catch (IOException e3) {
                                e = e3;
                                synchronized (this.lock) {
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
        throw new RootShellException(RootShellException.Reason.NO_ROOT_ACCESS, new Object[0]);
    }
}
