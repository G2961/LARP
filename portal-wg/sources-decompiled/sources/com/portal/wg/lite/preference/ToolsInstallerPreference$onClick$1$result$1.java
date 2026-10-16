package com.portal.wg.lite.preference;

import android.system.OsConstants;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.util.RootShell;
import com.portal.wg.lite.util.ToolsInstaller;
import java.io.File;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ToolsInstallerPreference$onClick$1$result$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ToolsInstallerPreference$onClick$1$result$1(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.$r8$classId = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new ToolsInstallerPreference$onClick$1$result$1(2, continuation, 0);
            case 1:
                return new ToolsInstallerPreference$onClick$1$result$1(2, continuation, 1);
            default:
                return new ToolsInstallerPreference$onClick$1$result$1(2, continuation, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.$r8$classId) {
            case 0:
                return ((ToolsInstallerPreference$onClick$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case 1:
                ToolsInstallerPreference$onClick$1$result$1 toolsInstallerPreference$onClick$1$result$1 = (ToolsInstallerPreference$onClick$1$result$1) create(coroutineScope, continuation);
                Unit unit = Unit.INSTANCE;
                toolsInstallerPreference$onClick$1$result$1.invokeSuspend(unit);
                return unit;
            default:
                return ((ToolsInstallerPreference$onClick$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x013c, code lost:
    
        if (r0.run(null, r15.toString()) == 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x017e, code lost:
    
        if (r0.run(null, r15.toString()) == 0) goto L71;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i = this.$r8$classId;
        RootShell.RootShellException.Reason reason = RootShell.RootShellException.Reason.NO_ROOT_ACCESS;
        int i2 = 9;
        int i3 = 5;
        switch (i) {
            case 0:
                ResultKt.throwOnFailure(obj);
                String str = Application.USER_AGENT;
                ToolsInstaller toolsInstaller = ResultKt.get().toolsInstaller;
                if (toolsInstaller != null) {
                    RootShell rootShell = toolsInstaller.rootShell;
                    File file = toolsInstaller.localBinaryDir;
                    String[] strArr = ToolsInstaller.EXECUTABLES;
                    File file2 = ToolsInstaller.INSTALL_DIR;
                    if (toolsInstaller.context.getPackageName().startsWith("org.amnezia.")) {
                        if (toolsInstaller.willInstallAsMagiskModule()) {
                            toolsInstaller.extract();
                            StringBuilder sb = new StringBuilder("set -ex; trap 'rm -rf /data/adb/modules/amneziawg' INT TERM EXIT; ");
                            sb.append(String.format("rm -rf /data/adb/modules/amneziawg/; mkdir -p /data/adb/modules/amneziawg%s; ", file2));
                            sb.append("printf 'id=amneziawg\nname=AmneziaWG Command Line Tools\nversion=1.0\nversionCode=1\nauthor=amnezia\ndescription=Command line tools for AmneziaWG\nminMagisk=1500\n' > /data/adb/modules/amneziawg/module.prop; touch /data/adb/modules/amneziawg/auto_mount; ");
                            for (int i4 = 0; i4 < 2; i4++) {
                                String str2 = strArr[i4];
                                File file3 = new File("/data/adb/modules/amneziawg" + file2, str2);
                                sb.append(String.format("cp '%s' '%s'; chmod 755 '%s'; chcon 'u:object_r:system_file:s0' '%s' || true; ", new File(file, str2), file3, file3, file3));
                            }
                            sb.append("trap - INT TERM EXIT;");
                            try {
                                break;
                            } catch (RootShell.RootShellException e) {
                                if (e.reason == reason) {
                                    throw e;
                                }
                            } catch (IOException unused) {
                                break;
                            }
                        } else {
                            if (file2 == null) {
                                i2 = OsConstants.ENOENT;
                            } else {
                                toolsInstaller.extract();
                                StringBuilder sb2 = new StringBuilder("set -ex; trap 'mount -o ro,remount /system' EXIT; mount -o rw,remount /system; ");
                                for (int i5 = 0; i5 < 2; i5++) {
                                    String str3 = strArr[i5];
                                    File file4 = new File(file2, str3);
                                    sb2.append(String.format("cp '%s' '%s'; chmod 755 '%s'; restorecon '%s' || true; ", new File(file, str3), file4, file4, file4));
                                }
                                try {
                                    break;
                                } catch (RootShell.RootShellException e2) {
                                    if (e2.reason == reason) {
                                        throw e2;
                                    }
                                } catch (IOException unused2) {
                                    break;
                                }
                            }
                            i3 = i2;
                        }
                        return new Integer(i3);
                    }
                    throw new SecurityException("The tools may only be installed system-wide from the main AmneziaWG app.");
                }
                Intrinsics.throwUninitializedPropertyAccessException("toolsInstaller");
                throw null;
            case 1:
                ResultKt.throwOnFailure(obj);
                String str4 = Application.USER_AGENT;
                RootShell rootShell2 = ResultKt.get().rootShell;
                if (rootShell2 != null) {
                    rootShell2.start();
                    return Unit.INSTANCE;
                }
                Intrinsics.throwUninitializedPropertyAccessException("rootShell");
                throw null;
            default:
                ResultKt.throwOnFailure(obj);
                String str5 = Application.USER_AGENT;
                ToolsInstaller toolsInstaller2 = ResultKt.get().toolsInstaller;
                if (toolsInstaller2 != null) {
                    File file5 = ToolsInstaller.INSTALL_DIR;
                    if (file5 != null) {
                        StringBuilder sb3 = new StringBuilder();
                        String[] strArr2 = ToolsInstaller.EXECUTABLES;
                        for (int i6 = 0; i6 < 2; i6++) {
                            String str6 = strArr2[i6];
                            sb3.append("cmp -s '" + new File(toolsInstaller2.localBinaryDir, str6).getAbsolutePath() + "' '" + new File(file5, str6).getAbsolutePath() + "' && ");
                        }
                        sb3.append("exit ");
                        int i7 = OsConstants.EALREADY;
                        sb3.append(i7);
                        sb3.append(';');
                        try {
                            if (toolsInstaller2.rootShell.run(null, sb3.toString()) == i7) {
                                if (toolsInstaller2.willInstallAsMagiskModule()) {
                                    i2 = 5;
                                }
                            } else if (toolsInstaller2.willInstallAsMagiskModule()) {
                                i2 = 6;
                            } else {
                                i2 = 10;
                            }
                        } catch (RootShell.RootShellException e3) {
                            if (e3.reason == reason) {
                                throw e3;
                            }
                        } catch (IOException unused3) {
                        }
                        return new Integer(i2);
                    }
                    i2 = 0;
                    return new Integer(i2);
                }
                Intrinsics.throwUninitializedPropertyAccessException("toolsInstaller");
                throw null;
        }
        i2 = 0;
        i3 = i2;
        return new Integer(i3);
        i3 = 0;
        return new Integer(i3);
    }
}
