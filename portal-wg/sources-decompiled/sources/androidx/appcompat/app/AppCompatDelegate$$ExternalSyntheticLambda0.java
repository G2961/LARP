package androidx.appcompat.app;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import androidx.core.os.BuildCompat;
import androidx.core.os.BundleKt;
import androidx.core.os.LocaleListCompat;
import androidx.core.os.LocaleListPlatformWrapper;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.profileinstaller.Encoding;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.portal.wg.lite.util.BiometricAuthenticator$$ExternalSyntheticLambda0;
import java.lang.ref.WeakReference;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class AppCompatDelegate$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Context f$0;

    public /* synthetic */ AppCompatDelegate$$ExternalSyntheticLambda0(Context context, int i) {
        this.$r8$classId = i;
        this.f$0 = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c6, code lost:
    
        if (r5 != null) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        LocaleListCompat localeListCompat;
        Object obj;
        Context context;
        Handler handler;
        switch (this.$r8$classId) {
            case 0:
                if (Build.VERSION.SDK_INT >= 33) {
                    Context context2 = this.f$0;
                    ComponentName componentName = new ComponentName(context2, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (BuildCompat.isAtLeastT()) {
                            ArraySet arraySet = AppCompatDelegate.sActivityDelegates;
                            arraySet.getClass();
                            ArrayMap.KeyIterator keyIterator = new ArrayMap.KeyIterator(arraySet);
                            while (true) {
                                if (keyIterator.hasNext()) {
                                    AppCompatDelegate appCompatDelegate = (AppCompatDelegate) ((WeakReference) keyIterator.next()).get();
                                    if (appCompatDelegate != null && (context = ((AppCompatDelegateImpl) appCompatDelegate).mContext) != null) {
                                        obj = context.getSystemService("locale");
                                    }
                                } else {
                                    obj = null;
                                }
                            }
                            if (obj != null) {
                                localeListCompat = new LocaleListCompat(new LocaleListPlatformWrapper(AppCompatDelegate.Api33Impl.localeManagerGetApplicationLocales(obj)));
                                if (localeListCompat.mImpl.mLocaleList.isEmpty()) {
                                    String readLocales = BundleKt.readLocales(context2);
                                    Object systemService = context2.getSystemService("locale");
                                    if (systemService != null) {
                                        AppCompatDelegate.Api33Impl.localeManagerSetApplicationLocales(systemService, AppCompatDelegate.Api24Impl.localeListForLanguageTags(readLocales));
                                    }
                                }
                                context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                            }
                            localeListCompat = LocaleListCompat.sEmptyLocaleList;
                            if (localeListCompat.mImpl.mLocaleList.isEmpty()) {
                            }
                            context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                        } else {
                            localeListCompat = AppCompatDelegate.sRequestedAppLocales;
                            break;
                        }
                    }
                }
                AppCompatDelegate.sIsFrameworkSyncChecked = true;
                return;
            case 1:
                if (Build.VERSION.SDK_INT >= 28) {
                    handler = ProfileInstallerInitializer.Handler28Impl.createAsync(Looper.getMainLooper());
                } else {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler.postDelayed(new AppCompatDelegate$$ExternalSyntheticLambda0(this.f$0, 2), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new AppCompatDelegate$$ExternalSyntheticLambda0(this.f$0, 3));
                return;
            default:
                Encoding.writeProfile(this.f$0, new BiometricAuthenticator$$ExternalSyntheticLambda0(1), Encoding.EMPTY_DIAGNOSTICS, false);
                return;
        }
    }

    public /* synthetic */ AppCompatDelegate$$ExternalSyntheticLambda0(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.$r8$classId = 1;
        this.f$0 = context;
    }
}
