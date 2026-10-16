package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import androidx.fragment.app.Fragment;
import com.portal.wg.lite.util.BiometricAuthenticator$$ExternalSyntheticLambda0;
import java.io.File;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent != null) {
            String action = intent.getAction();
            if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
                Encoding.writeProfile(context, new BiometricAuthenticator$$ExternalSyntheticLambda0(1), new Fragment.AnonymousClass7(21, this), true);
                return;
            }
            if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
                Bundle extras2 = intent.getExtras();
                if (extras2 != null) {
                    String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                    if ("WRITE_SKIP_FILE".equals(string)) {
                        Fragment.AnonymousClass7 anonymousClass7 = new Fragment.AnonymousClass7(21, this);
                        try {
                            Encoding.noteProfileWrittenFor(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                            anonymousClass7.onResultReceived(10, null);
                            return;
                        } catch (PackageManager.NameNotFoundException e) {
                            anonymousClass7.onResultReceived(7, e);
                            return;
                        }
                    }
                    if ("DELETE_SKIP_FILE".equals(string)) {
                        new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                        Log.d("ProfileInstaller", "RESULT_DELETE_SKIP_FILE_SUCCESS");
                        setResultCode(11);
                        return;
                    }
                    return;
                }
                return;
            }
            if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                Process.sendSignal(Process.myPid(), 10);
                Log.d("ProfileInstaller", "");
                setResultCode(12);
            } else if ("androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) && (extras = intent.getExtras()) != null) {
                String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
                Fragment.AnonymousClass7 anonymousClass72 = new Fragment.AnonymousClass7(21, this);
                if ("DROP_SHADER_CACHE".equals(string2)) {
                    if (Encoding.deleteFilesRecursively(context.createDeviceProtectedStorageContext().getCodeCacheDir())) {
                        anonymousClass72.onResultReceived(14, null);
                        return;
                    } else {
                        anonymousClass72.onResultReceived(15, null);
                        return;
                    }
                }
                anonymousClass72.onResultReceived(16, null);
            }
        }
    }
}
