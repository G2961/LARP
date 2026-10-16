package com.portal.wg.lite.model;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcelable;
import android.util.Log;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultRegistry$2;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ShareCompat$Api16Impl;
import androidx.core.view.MenuHostHelper;
import androidx.databinding.ViewDataBinding;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences$Key;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.R;
import com.portal.wg.lite.activity.LogViewerActivity;
import com.portal.wg.lite.activity.SettingsActivity;
import com.portal.wg.lite.activity.SettingsActivity$SettingsFragment$showDownloadProgressDialog$1$1;
import com.portal.wg.lite.backend.Backend;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.config.Config;
import com.portal.wg.lite.configStore.FileConfigStore;
import com.portal.wg.lite.crypto.Key;
import com.portal.wg.lite.crypto.KeyPair;
import com.portal.wg.lite.databinding.Keyed;
import com.portal.wg.lite.databinding.ObservableSortedKeyedArrayList;
import com.portal.wg.lite.fragment.AppListDialogFragment;
import com.portal.wg.lite.fragment.TunnelListFragment$$ExternalSyntheticLambda4;
import com.portal.wg.lite.model.TunnelManager$delete$2;
import com.portal.wg.lite.preference.VersionPreference;
import com.portal.wg.lite.preference.ZipExporterPreference;
import com.portal.wg.lite.util.DownloadsFileSaver$DownloadsFile;
import com.portal.wg.lite.util.ErrorMessages;
import com.portal.wg.lite.util.NetworkType;
import com.portal.wg.lite.util.UpdateProgress;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelManager$create$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Object $config;
    public Object $name;
    public final /* synthetic */ int $r8$classId;
    public Object L$0;
    public Object L$1;
    public int label;
    public Object this$0;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.portal.wg.lite.model.TunnelManager$create$2$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Object $config;
        public final /* synthetic */ Object $name;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ObservableTunnel observableTunnel, TunnelManager tunnelManager, String str, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = 3;
            this.this$0 = tunnelManager;
            this.$config = observableTunnel;
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    return new AnonymousClass1((TunnelManager) this.this$0, (String) this.$name, (Config) this.$config, continuation, 0);
                case 1:
                    return new AnonymousClass1((AppListDialogFragment) this.this$0, (PackageManager) this.$name, (ArrayList) this.$config, continuation, 1);
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    return new AnonymousClass1((Throwable) this.this$0, (AppCompatActivity) this.$name, (AppListDialogFragment) this.$config, continuation, 2);
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    return new AnonymousClass1((ObservableTunnel) this.$config, (TunnelManager) this.this$0, (String) this.$name, continuation);
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1((String) this.$name, (Preferences$Key) this.$config, continuation, 4);
                    anonymousClass1.this$0 = obj;
                    return anonymousClass1;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    AnonymousClass1 anonymousClass12 = new AnonymousClass1((Set) this.$name, (Preferences$Key) this.$config, continuation, 5);
                    anonymousClass12.this$0 = obj;
                    return anonymousClass12;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    return new AnonymousClass1((File) this.this$0, (String) this.$name, (MenuHostHelper) this.$config, continuation, 6);
                default:
                    return new AnonymousClass1((List) this.this$0, (ArrayList) this.$name, (TunnelListFragment$$ExternalSyntheticLambda4) this.$config, continuation, 7);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            switch (this.$r8$classId) {
                case 0:
                    return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                case 1:
                    AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
                    Unit unit = Unit.INSTANCE;
                    anonymousClass1.invokeSuspend(unit);
                    return unit;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    AnonymousClass1 anonymousClass12 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
                    Unit unit2 = Unit.INSTANCE;
                    anonymousClass12.invokeSuspend(unit2);
                    return unit2;
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    AnonymousClass1 anonymousClass13 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
                    Unit unit3 = Unit.INSTANCE;
                    anonymousClass13.invokeSuspend(unit3);
                    return unit3;
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    AnonymousClass1 anonymousClass14 = (AnonymousClass1) create((MutablePreferences) obj, (Continuation) obj2);
                    Unit unit4 = Unit.INSTANCE;
                    anonymousClass14.invokeSuspend(unit4);
                    return unit4;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    AnonymousClass1 anonymousClass15 = (AnonymousClass1) create((MutablePreferences) obj, (Continuation) obj2);
                    Unit unit5 = Unit.INSTANCE;
                    anonymousClass15.invokeSuspend(unit5);
                    return unit5;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                default:
                    AnonymousClass1 anonymousClass16 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
                    Unit unit6 = Unit.INSTANCE;
                    anonymousClass16.invokeSuspend(unit6);
                    return unit6;
            }
        }

        /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Drawable defaultActivityIcon;
            String str;
            CharSequence loadLabel;
            int i = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            Object obj2 = this.$config;
            Object obj3 = this.$name;
            switch (i) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    FileConfigStore fileConfigStore = ((TunnelManager) this.this$0).configStore;
                    String name = (String) obj3;
                    Config config = (Config) obj2;
                    Intrinsics.checkNotNull(config);
                    Intrinsics.checkNotNullParameter(name, "name");
                    Log.d("AmneziaWG/FileConfigStore", "Creating configuration for tunnel ".concat(name));
                    File fileFor = fileConfigStore.fileFor(name);
                    if (fileFor.createNewFile()) {
                        FileOutputStream fileOutputStream = new FileOutputStream(fileFor, false);
                        try {
                            String awgQuickString = config.toAwgQuickString();
                            Intrinsics.checkNotNullExpressionValue(awgQuickString, "toAwgQuickString(...)");
                            Charset UTF_8 = StandardCharsets.UTF_8;
                            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                            byte[] bytes = awgQuickString.getBytes(UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            fileOutputStream.write(bytes);
                            fileOutputStream.close();
                            return config;
                        } finally {
                        }
                    } else {
                        throw new IOException(fileConfigStore.context.getString(R.string.config_file_exists_error, fileFor.getName()));
                    }
                case 1:
                    ResultKt.throwOnFailure(obj);
                    AppListDialogFragment appListDialogFragment = (AppListDialogFragment) this.this$0;
                    PackageManager packageManager = (PackageManager) obj3;
                    Intrinsics.checkNotNull(packageManager);
                    ArrayList arrayList = (ArrayList) obj2;
                    for (PackageInfo packageInfo : AppListDialogFragment.access$getPackagesHoldingPermissions(appListDialogFragment, packageManager, new String[]{"android.permission.INTERNET"})) {
                        String packageName = packageInfo.packageName;
                        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                        if (applicationInfo == null || (defaultActivityIcon = applicationInfo.loadIcon(packageManager)) == null) {
                            defaultActivityIcon = packageManager.getDefaultActivityIcon();
                            Intrinsics.checkNotNullExpressionValue(defaultActivityIcon, "getDefaultActivityIcon(...)");
                        }
                        if (applicationInfo == null || (loadLabel = applicationInfo.loadLabel(packageManager)) == null || (str = loadLabel.toString()) == null) {
                            str = packageName;
                        }
                        ApplicationData applicationData = new ApplicationData(defaultActivityIcon, str, packageName, appListDialogFragment.currentlySelectedApps.contains(packageName));
                        arrayList.add(applicationData);
                        applicationData.addOnPropertyChangedCallback(new ViewDataBinding.WeakPropertyListener(appListDialogFragment));
                    }
                    return unit;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    ResultKt.throwOnFailure(obj);
                    Object obj4 = ErrorMessages.BCE_REASON_MAP;
                    AppCompatActivity appCompatActivity = (AppCompatActivity) obj3;
                    String string = appCompatActivity.getString(R.string.error_fetching_apps, ErrorMessages.get((Throwable) this.this$0));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    Toast.makeText(appCompatActivity, string, 1).show();
                    ((AppListDialogFragment) obj2).dismissInternal(true, false);
                    return unit;
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    ResultKt.throwOnFailure(obj);
                    FileConfigStore fileConfigStore2 = ((TunnelManager) this.this$0).configStore;
                    String name2 = ((ObservableTunnel) obj2).name;
                    String replacement = (String) obj3;
                    Context context = fileConfigStore2.context;
                    Intrinsics.checkNotNullParameter(name2, "name");
                    Intrinsics.checkNotNullParameter(replacement, "replacement");
                    Log.d("AmneziaWG/FileConfigStore", "Renaming configuration for tunnel " + name2 + " to " + replacement);
                    File fileFor2 = fileConfigStore2.fileFor(name2);
                    File fileFor3 = fileConfigStore2.fileFor(replacement);
                    if (fileFor3.createNewFile()) {
                        if (!fileFor2.renameTo(fileFor3)) {
                            if (!fileFor3.delete()) {
                                Log.w("AmneziaWG/FileConfigStore", "Couldn't delete marker file for new name ".concat(replacement));
                            }
                            throw new IOException(context.getString(R.string.config_rename_error, fileFor2.getName()));
                        }
                        return unit;
                    }
                    throw new IOException(context.getString(R.string.config_exists_error, replacement));
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    Preferences$Key preferences$Key = (Preferences$Key) obj2;
                    MutablePreferences mutablePreferences = (MutablePreferences) this.this$0;
                    ResultKt.throwOnFailure(obj);
                    String str2 = (String) obj3;
                    if (str2 == null) {
                        mutablePreferences.remove(preferences$Key);
                    } else {
                        mutablePreferences.getClass();
                        mutablePreferences.setUnchecked$datastore_preferences_core(preferences$Key, str2);
                    }
                    return unit;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    Preferences$Key preferences$Key2 = (Preferences$Key) obj2;
                    MutablePreferences mutablePreferences2 = (MutablePreferences) this.this$0;
                    ResultKt.throwOnFailure(obj);
                    Set set = (Set) obj3;
                    if (set != null && !set.isEmpty()) {
                        mutablePreferences2.getClass();
                        mutablePreferences2.setUnchecked$datastore_preferences_core(preferences$Key2, set);
                    } else {
                        mutablePreferences2.remove(preferences$Key2);
                    }
                    return unit;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    AppCompatActivity appCompatActivity2 = (AppCompatActivity) ((MenuHostHelper) obj2).mOnInvalidateMenuCallback;
                    ResultKt.throwOnFailure(obj);
                    File file = (File) this.this$0;
                    File file2 = new File(file, (String) obj3);
                    if (!file.isDirectory() && !file.mkdirs()) {
                        throw new IOException(appCompatActivity2.getString(R.string.create_output_dir_error));
                    }
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                    String absolutePath = file2.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    return new DownloadsFileSaver$DownloadsFile(appCompatActivity2, fileOutputStream2, absolutePath, null);
                default:
                    ResultKt.throwOnFailure(obj);
                    ResultKt.onTunnelImportFinished((List) this.this$0, (ArrayList) obj3, (TunnelListFragment$$ExternalSyntheticLambda4) obj2);
                    return unit;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Object obj, Preferences$Key preferences$Key, Continuation continuation, int i) {
            super(2, continuation);
            this.$r8$classId = i;
            this.$name = obj;
            this.$config = preferences$Key;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Object obj, Object obj2, Object obj3, Continuation continuation, int i) {
            super(2, continuation);
            this.$r8$classId = i;
            this.this$0 = obj;
            this.$name = obj2;
            this.$config = obj3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TunnelManager$create$2(TextView textView, ProgressBar progressBar, SettingsActivity.SettingsFragment settingsFragment, AlertDialog alertDialog, Context context, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = 4;
        this.L$0 = textView;
        this.this$0 = progressBar;
        this.L$1 = settingsFragment;
        this.$name = alertDialog;
        this.$config = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new TunnelManager$create$2((String) this.$name, (TunnelManager) this.this$0, (Config) this.$config, continuation);
            case 1:
                TunnelManager$create$2 tunnelManager$create$2 = new TunnelManager$create$2((List) this.$name, (ArrayList) this.$config, continuation, 1);
                tunnelManager$create$2.L$1 = obj;
                return tunnelManager$create$2;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return new TunnelManager$create$2((Application) this.L$1, (NetworkType) this.$name, (NetworkType) this.$config, continuation);
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return new TunnelManager$create$2((LogViewerActivity) this.this$0, (ActivityResultRegistry$2) this.$config, continuation);
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return new TunnelManager$create$2((TextView) this.L$0, (ProgressBar) this.this$0, (SettingsActivity.SettingsFragment) this.L$1, (AlertDialog) this.$name, (Context) this.$config, continuation);
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return new TunnelManager$create$2((ObservableTunnel) this.$name, (Tunnel.State) this.$config, continuation, 5);
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return new TunnelManager$create$2((ObservableTunnel) this.$name, (TunnelManager) this.L$0, (Tunnel.State) this.$config, continuation);
            default:
                TunnelManager$create$2 tunnelManager$create$22 = new TunnelManager$create$2((ObservableSortedKeyedArrayList) this.$name, (ZipExporterPreference) this.$config, continuation, 7);
                tunnelManager$create$22.L$1 = obj;
                return tunnelManager$create$22;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return ((TunnelManager$create$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((TunnelManager$create$2) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return ((TunnelManager$create$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return ((TunnelManager$create$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                ((TunnelManager$create$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return ((TunnelManager$create$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((TunnelManager$create$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((TunnelManager$create$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:180:0x0498, code lost:
    
        if (r0 == r10) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a6, code lost:
    
        if (r3 == r10) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x008a, code lost:
    
        if (r2 == r10) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:170:0x043f A[Catch: Exception -> 0x03bf, TRY_LEAVE, TryCatch #0 {Exception -> 0x03bf, blocks: (B:168:0x0439, B:170:0x043f, B:219:0x04b3, B:189:0x03b9, B:191:0x03d9, B:192:0x03e4, B:194:0x03ea, B:197:0x03f5, B:202:0x03f9, B:204:0x03ff, B:206:0x0406, B:208:0x03c5, B:210:0x03cd, B:213:0x04cb, B:214:0x04d0, B:166:0x038d, B:167:0x049c, B:171:0x0446, B:176:0x0469, B:179:0x0478, B:186:0x03a5, B:188:0x03b4), top: B:159:0x0379, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c5  */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.util.Iterator, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.portal.wg.lite.model.ObservableTunnel] */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v9, types: [com.portal.wg.lite.model.ObservableTunnel] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:168:0x0498 -> B:156:0x049c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object withContext;
        Object obj2;
        List list;
        Iterator it;
        Object obj3;
        ObservableTunnel observableTunnel;
        Object obj4;
        ObservableTunnel observableTunnel2;
        ?? r11;
        Object awaitInternal;
        String hex;
        ConcurrentHashMap concurrentHashMap;
        Object access$rawLogBytes;
        String str;
        Activity activity;
        Object backend;
        Backend backend2;
        ObservableTunnel observableTunnel3;
        Tunnel.State state;
        Object configAsync;
        Tunnel.State state2;
        Throwable th;
        Object withContext2;
        Object awaitAll;
        List list2;
        Object save;
        int i = this.$r8$classId;
        Tunnel.State state3 = Tunnel.State.DOWN;
        Unit unit = Unit.INSTANCE;
        Tunnel.State state4 = Tunnel.State.UP;
        ?? r5 = 4;
        int i2 = 3;
        ?? r8 = 0;
        r8 = null;
        Throwable th2 = null;
        ArrayList<? extends Parcelable> arrayList = null;
        int i3 = 2;
        Object obj5 = CoroutineSingletons.COROUTINE_SUSPENDED;
        Object obj6 = "call to 'resume' before 'invoke' with coroutine";
        Object obj7 = this.$config;
        switch (i) {
            case 0:
                TunnelManager tunnelManager = (TunnelManager) this.this$0;
                Application application = tunnelManager.context;
                String str2 = (String) this.$name;
                int i4 = this.label;
                if (i4 != 0) {
                    if (i4 == 1) {
                        str2 = (String) this.L$1;
                        tunnelManager = (TunnelManager) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        withContext = obj;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    if (Tunnel.NAME_PATTERN.matcher(str2).matches()) {
                        if (tunnelManager.tunnelMap.indexOfKey(str2) < 0) {
                            DefaultIoScheduler defaultIoScheduler = Dispatchers.IO;
                            AnonymousClass1 anonymousClass1 = new AnonymousClass1(tunnelManager, str2, (Config) obj7, null, 0);
                            this.L$0 = tunnelManager;
                            this.L$1 = str2;
                            this.label = 1;
                            withContext = AwaitKt.withContext(defaultIoScheduler, anonymousClass1, this);
                            if (withContext == obj5) {
                                return obj5;
                            }
                        } else {
                            throw new IllegalArgumentException(application.getString(R.string.tunnel_error_already_exists, str2));
                        }
                    } else {
                        throw new IllegalArgumentException(application.getString(R.string.tunnel_error_invalid_name));
                    }
                }
                tunnelManager.getClass();
                ObservableTunnel observableTunnel4 = new ObservableTunnel(tunnelManager, str2, (Config) withContext, state3);
                tunnelManager.tunnelMap.add((Keyed) observableTunnel4);
                return observableTunnel4;
            case 1:
                int i5 = this.label;
                if (i5 != 0) {
                    if (i5 != 1) {
                        if (i5 == 2) {
                            Iterator it2 = (Iterator) this.L$0;
                            List list3 = (List) this.L$1;
                            ResultKt.throwOnFailure(obj);
                            list = list3;
                            it = it2;
                            obj2 = obj;
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        obj2 = this.this$0;
                        it = (Iterator) this.L$0;
                        list = (List) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        if (((Boolean) obj).booleanValue()) {
                            list.add(new SuspendLambda(1, null));
                            this.L$1 = list;
                            this.L$0 = it;
                            this.this$0 = null;
                            this.label = 2;
                            throw null;
                        }
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    obj2 = this.L$1;
                    list = (ArrayList) obj7;
                    it = ((List) this.$name).iterator();
                }
                if (!it.hasNext()) {
                    return obj2;
                }
                if (it.next() == null) {
                    this.L$1 = list;
                    this.L$0 = it;
                    this.this$0 = obj2;
                    this.label = 1;
                    throw null;
                }
                throw new ClassCastException();
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                int i6 = this.label;
                try {
                    try {
                    } catch (Exception e) {
                        Log.e("AmneziaWG/Application", "Error during network change handling", e);
                        return unit;
                    }
                } catch (Exception e2) {
                    Log.e("AmneziaWG/Application", "Failed to reconnect tunnel " + r8.name, e2);
                    r11 = obj6;
                }
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 != 3) {
                                if (i6 == 4) {
                                    ObservableTunnel observableTunnel5 = (ObservableTunnel) this.this$0;
                                    Object obj8 = (Iterator) this.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    r8 = observableTunnel5;
                                    obj6 = obj8;
                                    Log.i("AmneziaWG/Application", "Successfully reconnected tunnel: " + r8.name);
                                    r11 = obj6;
                                    if (!r11.hasNext()) {
                                        ObservableTunnel observableTunnel6 = (ObservableTunnel) r11.next();
                                        Log.d("AmneziaWG/Application", "Disconnecting tunnel: " + observableTunnel6.name);
                                        this.L$0 = r11;
                                        this.this$0 = observableTunnel6;
                                        this.label = 2;
                                        Object stateAsync = observableTunnel6.setStateAsync(state3, this);
                                        observableTunnel2 = observableTunnel6;
                                        obj4 = r11;
                                        if (stateAsync == obj5) {
                                            return obj5;
                                        }
                                        this.L$0 = obj4;
                                        this.this$0 = observableTunnel2;
                                        this.label = 3;
                                        observableTunnel = observableTunnel2;
                                        obj3 = obj4;
                                        if (AwaitKt.delay(500L, this) == obj5) {
                                            return obj5;
                                        }
                                        Log.d("AmneziaWG/Application", "Reconnecting tunnel: " + observableTunnel.name);
                                        this.L$0 = obj3;
                                        this.this$0 = observableTunnel;
                                        this.label = 4;
                                        Object stateAsync2 = observableTunnel.setStateAsync(state4, this);
                                        r8 = observableTunnel;
                                        obj6 = obj3;
                                        break;
                                    } else {
                                        return unit;
                                    }
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                ObservableTunnel observableTunnel7 = (ObservableTunnel) this.this$0;
                                Object obj9 = (Iterator) this.L$0;
                                ResultKt.throwOnFailure(obj);
                                observableTunnel = observableTunnel7;
                                obj3 = obj9;
                                Log.d("AmneziaWG/Application", "Reconnecting tunnel: " + observableTunnel.name);
                                this.L$0 = obj3;
                                this.this$0 = observableTunnel;
                                this.label = 4;
                                Object stateAsync22 = observableTunnel.setStateAsync(state4, this);
                                r8 = observableTunnel;
                                obj6 = obj3;
                            }
                        } else {
                            ObservableTunnel observableTunnel8 = (ObservableTunnel) this.this$0;
                            Object obj10 = (Iterator) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            observableTunnel2 = observableTunnel8;
                            obj4 = obj10;
                            this.L$0 = obj4;
                            this.this$0 = observableTunnel2;
                            this.label = 3;
                            observableTunnel = observableTunnel2;
                            obj3 = obj4;
                            if (AwaitKt.delay(500L, this) == obj5) {
                            }
                            Log.d("AmneziaWG/Application", "Reconnecting tunnel: " + observableTunnel.name);
                            this.L$0 = obj3;
                            this.this$0 = observableTunnel;
                            this.label = 4;
                            Object stateAsync222 = observableTunnel.setStateAsync(state4, this);
                            r8 = observableTunnel;
                            obj6 = obj3;
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        awaitInternal = obj;
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    TunnelManager tunnelManager2 = ((Application) this.L$1).tunnelManager;
                    if (tunnelManager2 != null) {
                        this.label = 1;
                        awaitInternal = tunnelManager2.tunnels.awaitInternal(this);
                        if (awaitInternal == obj5) {
                            return obj5;
                        }
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("tunnelManager");
                        throw null;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj11 : (Iterable) awaitInternal) {
                    if (((ObservableTunnel) obj11).state == state4) {
                        arrayList2.add(obj11);
                    }
                }
                if (arrayList2.isEmpty()) {
                    Log.d("AmneziaWG/Application", "No active tunnels, skipping reconnection");
                    return unit;
                }
                Log.i("AmneziaWG/Application", "Reconnecting " + arrayList2.size() + " tunnel(s) after network change: " + ((NetworkType) this.$name) + " -> " + ((NetworkType) obj7));
                r11 = arrayList2.iterator();
                if (!r11.hasNext()) {
                }
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                LogViewerActivity logViewerActivity = (LogViewerActivity) this.this$0;
                int i7 = this.label;
                if (i7 != 0) {
                    if (i7 == 1) {
                        hex = (String) this.$name;
                        concurrentHashMap = (ConcurrentHashMap) this.L$0;
                        String str3 = (String) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        str = str3;
                        access$rawLogBytes = obj;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    Pattern pattern = LogViewerActivity.THREADTIME_LINE;
                    logViewerActivity.revokeLastUri();
                    hex = ((Key) new KeyPair(0).privateKey).toHex();
                    concurrentHashMap = LogViewerActivity.LOGS;
                    this.L$1 = hex;
                    this.L$0 = concurrentHashMap;
                    this.$name = hex;
                    this.label = 1;
                    access$rawLogBytes = LogViewerActivity.access$rawLogBytes(logViewerActivity, this);
                    if (access$rawLogBytes == obj5) {
                        return obj5;
                    }
                    str = hex;
                }
                concurrentHashMap.put(hex, access$rawLogBytes);
                logViewerActivity.lastUri = Uri.parse("content://com.portal.wg.lite.exported-log/" + str);
                Intent action = new Intent().setAction("android.intent.action.SEND");
                action.putExtra("androidx.core.app.EXTRA_CALLING_PACKAGE", logViewerActivity.getPackageName());
                action.putExtra("android.support.v4.app.EXTRA_CALLING_PACKAGE", logViewerActivity.getPackageName());
                action.addFlags(524288);
                Context context = logViewerActivity;
                while (true) {
                    if (context instanceof ContextWrapper) {
                        if (context instanceof Activity) {
                            activity = (Activity) context;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                    } else {
                        activity = null;
                    }
                }
                if (activity != null) {
                    ComponentName componentName = activity.getComponentName();
                    action.putExtra("androidx.core.app.EXTRA_CALLING_ACTIVITY", componentName);
                    action.putExtra("android.support.v4.app.EXTRA_CALLING_ACTIVITY", componentName);
                }
                action.setType("text/plain");
                action.putExtra("android.intent.extra.SUBJECT", logViewerActivity.getString(R.string.log_export_subject));
                Uri uri = logViewerActivity.lastUri;
                if (uri != null) {
                    arrayList = new ArrayList<>();
                    arrayList.add(uri);
                }
                CharSequence text = logViewerActivity.getText(R.string.log_export_title);
                if (arrayList != null && arrayList.size() > 1) {
                    action.setAction("android.intent.action.SEND_MULTIPLE");
                    action.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    ShareCompat$Api16Impl.migrateExtraStreamToClipData(action, arrayList);
                } else {
                    action.setAction("android.intent.action.SEND");
                    if (arrayList != null && !arrayList.isEmpty()) {
                        action.putExtra("android.intent.extra.STREAM", arrayList.get(0));
                        ShareCompat$Api16Impl.migrateExtraStreamToClipData(action, arrayList);
                    } else {
                        action.removeExtra("android.intent.extra.STREAM");
                        ShareCompat$Api16Impl.removeClipData(action);
                    }
                }
                Intent addFlags = Intent.createChooser(action, text).addFlags(1);
                Intrinsics.checkNotNullExpressionValue(addFlags, "addFlags(...)");
                logViewerActivity.grantUriPermission("android", logViewerActivity.lastUri, 1);
                ((ActivityResultRegistry$2) obj7).launch(addFlags);
                return unit;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                int i8 = this.label;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    throw new RuntimeException();
                }
                ResultKt.throwOnFailure(obj);
                StateFlowImpl stateFlowImpl = UpdateProgress.state;
                SettingsActivity$SettingsFragment$showDownloadProgressDialog$1$1 settingsActivity$SettingsFragment$showDownloadProgressDialog$1$1 = new SettingsActivity$SettingsFragment$showDownloadProgressDialog$1$1((TextView) this.L$0, (ProgressBar) this.this$0, (SettingsActivity.SettingsFragment) this.L$1, (AlertDialog) this.$name, (Context) obj7);
                this.label = 1;
                stateFlowImpl.collect(settingsActivity$SettingsFragment$showDownloadProgressDialog$1$1, this);
                return obj5;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                int i9 = this.label;
                if (i9 != 0) {
                    if (i9 != 1) {
                        if (i9 == 2) {
                            state = (Tunnel.State) this.L$1;
                            observableTunnel3 = (ObservableTunnel) this.this$0;
                            backend2 = (Backend) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            configAsync = obj;
                            return backend2.setState(state, observableTunnel3, (Config) configAsync);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    backend = obj;
                } else {
                    ResultKt.throwOnFailure(obj);
                    String str4 = Application.USER_AGENT;
                    this.label = 1;
                    backend = ResultKt.getBackend(this);
                    if (backend == obj5) {
                        return obj5;
                    }
                }
                backend2 = (Backend) backend;
                observableTunnel3 = (ObservableTunnel) this.$name;
                state = (Tunnel.State) obj7;
                this.L$0 = backend2;
                this.this$0 = observableTunnel3;
                this.L$1 = state;
                this.label = 2;
                configAsync = observableTunnel3.getConfigAsync(this);
                if (configAsync == obj5) {
                    return obj5;
                }
                return backend2.setState(state, observableTunnel3, (Config) configAsync);
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                TunnelManager tunnelManager3 = (TunnelManager) this.L$0;
                ObservableTunnel observableTunnel9 = (ObservableTunnel) this.$name;
                int i10 = this.label;
                try {
                } catch (Throwable th3) {
                    th2 = th3;
                    state2 = r5;
                }
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            th = (Throwable) this.L$1;
                            Tunnel.State state5 = (Tunnel.State) this.this$0;
                            ResultKt.throwOnFailure(obj);
                            obj5 = state5;
                            if (th != null) {
                                throw th;
                            }
                            return obj5;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Tunnel.State state6 = (Tunnel.State) this.this$0;
                    ResultKt.throwOnFailure(obj);
                    withContext2 = obj;
                    r5 = state6;
                } else {
                    ResultKt.throwOnFailure(obj);
                    Tunnel.State state7 = observableTunnel9.state;
                    DefaultIoScheduler defaultIoScheduler2 = Dispatchers.IO;
                    TunnelManager$create$2 tunnelManager$create$2 = new TunnelManager$create$2(observableTunnel9, (Tunnel.State) obj7, (Continuation) r8, 5);
                    this.this$0 = state7;
                    this.label = 1;
                    withContext2 = AwaitKt.withContext(defaultIoScheduler2, tunnelManager$create$2, this);
                    r5 = state7;
                    if (withContext2 == obj5) {
                        return obj5;
                    }
                }
                Intrinsics.checkNotNullExpressionValue(withContext2, "withContext(...)");
                Tunnel.State state8 = (Tunnel.State) withContext2;
                if (state8 == state4) {
                    try {
                        TunnelManager.access$setLastUsedTunnel(tunnelManager3, observableTunnel9);
                    } catch (Throwable th4) {
                        th2 = th4;
                        state2 = state8;
                        state8 = state2;
                        observableTunnel9.onStateChanged(state8);
                        this.this$0 = state8;
                        this.L$1 = th2;
                        this.label = 2;
                        if (tunnelManager3.saveState(this) != obj5) {
                        }
                        return obj5;
                    }
                }
                observableTunnel9.onStateChanged(state8);
                this.this$0 = state8;
                this.L$1 = th2;
                this.label = 2;
                if (tunnelManager3.saveState(this) != obj5) {
                    obj5 = state8;
                    th = th2;
                    if (th != null) {
                    }
                }
                return obj5;
            default:
                ObservableSortedKeyedArrayList observableSortedKeyedArrayList = (ObservableSortedKeyedArrayList) this.$name;
                ZipExporterPreference zipExporterPreference = (ZipExporterPreference) obj7;
                CoroutineScope coroutineScope = (CoroutineScope) this.L$1;
                int i11 = this.label;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 != 3) {
                                if (i11 != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                Throwable th5 = (Throwable) this.this$0;
                                ResultKt.throwOnFailure(obj);
                                throw th5;
                            }
                            ResultKt.throwOnFailure(obj);
                            return null;
                        }
                        list2 = (List) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        save = obj;
                        DownloadsFileSaver$DownloadsFile downloadsFileSaver$DownloadsFile = (DownloadsFileSaver$DownloadsFile) save;
                        if (downloadsFileSaver$DownloadsFile == null) {
                            DefaultScheduler defaultScheduler = Dispatchers.Default;
                            HandlerContext handlerContext = MainDispatcherLoader.dispatcher.immediate;
                            VersionPreference.AnonymousClass1.C00011 c00011 = new VersionPreference.AnonymousClass1.C00011(zipExporterPreference, r8, i3);
                            this.L$1 = null;
                            this.L$0 = null;
                            this.label = 3;
                            if (AwaitKt.withContext(handlerContext, c00011, this) != obj5) {
                                return null;
                            }
                        } else {
                            try {
                                ZipOutputStream zipOutputStream = new ZipOutputStream(downloadsFileSaver$DownloadsFile.outputStream);
                                try {
                                    int size = list2.size();
                                    for (int i12 = 0; i12 < size; i12++) {
                                        zipOutputStream.putNextEntry(new ZipEntry(((ObservableTunnel) observableSortedKeyedArrayList.get(i12)).name + ".conf"));
                                        String awgQuickString = ((Config) list2.get(i12)).toAwgQuickString();
                                        Intrinsics.checkNotNullExpressionValue(awgQuickString, "toAwgQuickString(...)");
                                        Charset UTF_8 = StandardCharsets.UTF_8;
                                        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                                        byte[] bytes = awgQuickString.getBytes(UTF_8);
                                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                        zipOutputStream.write(bytes);
                                    }
                                    zipOutputStream.closeEntry();
                                    zipOutputStream.close();
                                    return downloadsFileSaver$DownloadsFile.fileName;
                                } finally {
                                }
                            } catch (Throwable th6) {
                                this.L$1 = null;
                                this.L$0 = null;
                                this.this$0 = th6;
                                this.label = 4;
                                if (AwaitKt.withContext(Dispatchers.IO, new VersionPreference.AnonymousClass1.C00011(downloadsFileSaver$DownloadsFile, r8, i2), this) != obj5) {
                                    throw th6;
                                }
                            }
                        }
                        return obj5;
                    }
                    ResultKt.throwOnFailure(obj);
                    awaitAll = obj;
                } else {
                    ResultKt.throwOnFailure(obj);
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(observableSortedKeyedArrayList));
                    Iterator it3 = observableSortedKeyedArrayList.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(AwaitKt.async$default(coroutineScope, new JobImpl(), new TunnelManager$delete$2.AnonymousClass1((ObservableTunnel) it3.next(), r8, 13)));
                    }
                    this.L$1 = null;
                    this.label = 1;
                    awaitAll = AwaitKt.awaitAll(arrayList3, this);
                    break;
                }
                list2 = (List) awaitAll;
                if (!list2.isEmpty()) {
                    MenuHostHelper menuHostHelper = zipExporterPreference.downloadsFileSaver;
                    this.L$1 = null;
                    this.L$0 = list2;
                    this.label = 2;
                    save = menuHostHelper.save("amneziawg-export.zip", "application/zip", this);
                    break;
                } else {
                    throw new IllegalArgumentException(zipExporterPreference.mContext.getString(R.string.no_tunnels_error));
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TunnelManager$create$2(Application application, NetworkType networkType, NetworkType networkType2, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = 2;
        this.L$1 = application;
        this.$name = networkType;
        this.$config = networkType2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TunnelManager$create$2(LogViewerActivity logViewerActivity, ActivityResultRegistry$2 activityResultRegistry$2, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = 3;
        this.this$0 = logViewerActivity;
        this.$config = activityResultRegistry$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TunnelManager$create$2(ObservableTunnel observableTunnel, TunnelManager tunnelManager, Tunnel.State state, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = 6;
        this.$name = observableTunnel;
        this.L$0 = tunnelManager;
        this.$config = state;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TunnelManager$create$2(Object obj, Object obj2, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.$name = obj;
        this.$config = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TunnelManager$create$2(String str, TunnelManager tunnelManager, Config config, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = 0;
        this.$name = str;
        this.this$0 = tunnelManager;
        this.$config = config;
    }
}
