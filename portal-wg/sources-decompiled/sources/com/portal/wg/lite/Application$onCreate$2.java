package com.portal.wg.lite;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Log;
import android.widget.TextView;
import androidx.core.app.NotificationCompat$Builder;
import androidx.core.content.FileProvider;
import androidx.datastore.core.Data;
import androidx.datastore.core.Final;
import androidx.datastore.core.State;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.LifecycleRegistry;
import com.google.zxing.Result;
import com.portal.wg.lite.activity.LogViewerActivity;
import com.portal.wg.lite.fragment.AppListDialogFragment;
import com.portal.wg.lite.fragment.TunnelListFragment;
import com.portal.wg.lite.fragment.TunnelListFragment$$ExternalSyntheticLambda4;
import com.portal.wg.lite.service.UpdateDownloadService;
import com.portal.wg.lite.util.QrCodeFromFileScanner;
import com.portal.wg.lite.util.UpdateChecker;
import com.portal.wg.lite.util.UpdateProgress;
import com.portal.wg.lite.util.UserKnobs;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatcherMatchResult;
import kotlin.text.MatcherMatchResult$groupValues$1;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlowImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Application$onCreate$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object L$0;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Application$onCreate$2(Object obj, Object obj2, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.L$0 = obj;
        this.this$0 = obj2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Application$onCreate$2 application$onCreate$2 = new Application$onCreate$2((Application) this.this$0, continuation, 0);
                application$onCreate$2.L$0 = obj;
                return application$onCreate$2;
            case 1:
                Application$onCreate$2 application$onCreate$22 = new Application$onCreate$2((State) this.this$0, continuation, 1);
                application$onCreate$22.L$0 = obj;
                return application$onCreate$22;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                Application$onCreate$2 application$onCreate$23 = new Application$onCreate$2((LifecycleCoroutineScopeImpl) this.this$0, continuation, 2);
                application$onCreate$23.L$0 = obj;
                return application$onCreate$23;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return new Application$onCreate$2((LogViewerActivity) this.L$0, (StringBuilder) this.this$0, continuation, 3);
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return new Application$onCreate$2((AppListDialogFragment) this.L$0, (List) this.this$0, continuation, 4);
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return new Application$onCreate$2((TunnelListFragment) this.L$0, (String) this.this$0, continuation, 5);
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return new Application$onCreate$2((TextView) this.L$0, (String) this.this$0, continuation, 6);
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                return new Application$onCreate$2((UpdateDownloadService) this.L$0, (File) this.this$0, continuation, 7);
            case 8:
                return new Application$onCreate$2((Exception) this.L$0, (UpdateDownloadService) this.this$0, continuation, 8);
            case 9:
                return new Application$onCreate$2((QrCodeFromFileScanner) this.L$0, (Uri) this.this$0, continuation, 9);
            case 10:
                return new Application$onCreate$2((Throwable) this.L$0, (TunnelListFragment$$ExternalSyntheticLambda4) this.this$0, continuation, 10);
            case 11:
                Application$onCreate$2 application$onCreate$24 = new Application$onCreate$2((Context) this.this$0, continuation, 11);
                application$onCreate$24.L$0 = obj;
                return application$onCreate$24;
            case 12:
                Application$onCreate$2 application$onCreate$25 = new Application$onCreate$2((Boolean) this.this$0, continuation, 12);
                application$onCreate$25.L$0 = obj;
                return application$onCreate$25;
            default:
                Application$onCreate$2 application$onCreate$26 = new Application$onCreate$2((Set) this.this$0, continuation, 13);
                application$onCreate$26.L$0 = obj;
                return application$onCreate$26;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Application$onCreate$2 application$onCreate$2 = (Application$onCreate$2) create((String) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                application$onCreate$2.invokeSuspend(unit);
                return unit;
            case 1:
                return ((Application$onCreate$2) create((State) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                Application$onCreate$2 application$onCreate$22 = (Application$onCreate$2) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit2 = Unit.INSTANCE;
                application$onCreate$22.invokeSuspend(unit2);
                return unit2;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                Application$onCreate$2 application$onCreate$23 = (Application$onCreate$2) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit3 = Unit.INSTANCE;
                application$onCreate$23.invokeSuspend(unit3);
                return unit3;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                Application$onCreate$2 application$onCreate$24 = (Application$onCreate$2) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit4 = Unit.INSTANCE;
                application$onCreate$24.invokeSuspend(unit4);
                return unit4;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                Application$onCreate$2 application$onCreate$25 = (Application$onCreate$2) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit5 = Unit.INSTANCE;
                application$onCreate$25.invokeSuspend(unit5);
                return unit5;
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                Application$onCreate$2 application$onCreate$26 = (Application$onCreate$2) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit6 = Unit.INSTANCE;
                application$onCreate$26.invokeSuspend(unit6);
                return unit6;
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                Application$onCreate$2 application$onCreate$27 = (Application$onCreate$2) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit7 = Unit.INSTANCE;
                application$onCreate$27.invokeSuspend(unit7);
                return unit7;
            case 8:
                Application$onCreate$2 application$onCreate$28 = (Application$onCreate$2) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit8 = Unit.INSTANCE;
                application$onCreate$28.invokeSuspend(unit8);
                return unit8;
            case 9:
                return ((Application$onCreate$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 10:
                Application$onCreate$2 application$onCreate$29 = (Application$onCreate$2) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit9 = Unit.INSTANCE;
                application$onCreate$29.invokeSuspend(unit9);
                return unit9;
            case 11:
                return ((Application$onCreate$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 12:
                Application$onCreate$2 application$onCreate$210 = (Application$onCreate$2) create((MutablePreferences) obj, (Continuation) obj2);
                Unit unit10 = Unit.INSTANCE;
                application$onCreate$210.invokeSuspend(unit10);
                return unit10;
            default:
                Application$onCreate$2 application$onCreate$211 = (Application$onCreate$2) create((MutablePreferences) obj, (Continuation) obj2);
                Unit unit11 = Unit.INSTANCE;
                application$onCreate$211.invokeSuspend(unit11);
                return unit11;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Result scanBitmapForResult;
        String str;
        String str2;
        String str3;
        Object createFailure;
        String str4;
        String str5;
        int i2 = this.$r8$classId;
        boolean z = true;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.this$0;
        switch (i2) {
            case 0:
                String str6 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                Context applicationContext = ((Application) obj2).getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                ResultKt.saveTheme(applicationContext, str6);
                return unit;
            case 1:
                ResultKt.throwOnFailure(obj);
                State state = (State) this.L$0;
                State state2 = (State) obj2;
                if ((state2 instanceof Data) || (state2 instanceof Final) || state != state2) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl = (LifecycleCoroutineScopeImpl) obj2;
                LifecycleRegistry lifecycleRegistry = lifecycleCoroutineScopeImpl.lifecycle;
                if (lifecycleRegistry.state.compareTo(Lifecycle$State.INITIALIZED) >= 0) {
                    lifecycleRegistry.addObserver(lifecycleCoroutineScopeImpl);
                } else {
                    Job job = (Job) coroutineScope.getCoroutineContext().get(Job.Key.$$INSTANCE);
                    if (job != null) {
                        job.cancel(null);
                    }
                }
                return unit;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                StringBuilder sb = (StringBuilder) obj2;
                ResultKt.throwOnFailure(obj);
                LogViewerActivity logViewerActivity = (LogViewerActivity) this.L$0;
                int size = logViewerActivity.rawLogLines.size();
                for (int i3 = 0; i3 < size; i3++) {
                    sb.append((String) logViewerActivity.rawLogLines.get(i3));
                    sb.append('\n');
                }
                return unit;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                ResultKt.throwOnFailure(obj);
                AppListDialogFragment appListDialogFragment = (AppListDialogFragment) this.L$0;
                appListDialogFragment.appData.clear();
                appListDialogFragment.appData.addAll((List) obj2);
                appListDialogFragment.setButtonText();
                return unit;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                ResultKt.throwOnFailure(obj);
                TunnelListFragment tunnelListFragment = (TunnelListFragment) this.L$0;
                ResultKt.importTunnel(tunnelListFragment.getParentFragmentManager(), (String) obj2, new TunnelListFragment$$ExternalSyntheticLambda4(tunnelListFragment, 1));
                return unit;
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                ResultKt.throwOnFailure(obj);
                TextView textView = (TextView) this.L$0;
                textView.setText((String) obj2);
                textView.setVisibility(0);
                return unit;
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                ResultKt.throwOnFailure(obj);
                UpdateDownloadService updateDownloadService = (UpdateDownloadService) this.L$0;
                int i4 = UpdateDownloadService.$r8$clinit;
                NotificationManager nm = updateDownloadService.getNm();
                String string = updateDownloadService.getString(R.string.update_installing);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                nm.notify(9003, updateDownloadService.buildNotification(100, string, false));
                StateFlowImpl stateFlowImpl = UpdateProgress._state;
                UpdateProgress._state.setValue(UpdateProgress.State.Installing.INSTANCE);
                File file = (File) obj2;
                try {
                    Uri uriForFile = FileProvider.getUriForFile(updateDownloadService, updateDownloadService.getPackageName() + ".fileprovider", file);
                    Intrinsics.checkNotNullExpressionValue(uriForFile, "getUriForFile(...)");
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setDataAndType(uriForFile, "application/vnd.android.package-archive");
                    intent.setFlags(268435457);
                    updateDownloadService.startActivity(intent);
                } catch (Exception unused) {
                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("http://2.27.21.192:3000/CYBERPORTAL/app_CYBERPORTAL/releases/tag/portalWG-Lite-APK"));
                    intent2.setFlags(268435456);
                    updateDownloadService.startActivity(intent2);
                }
                return unit;
            case 8:
                UpdateDownloadService updateDownloadService2 = (UpdateDownloadService) obj2;
                ResultKt.throwOnFailure(obj);
                String message = ((Exception) this.L$0).getMessage();
                if (message == null) {
                    message = "Download failed";
                }
                int i5 = UpdateDownloadService.$r8$clinit;
                NotificationManager nm2 = updateDownloadService2.getNm();
                NotificationCompat$Builder notificationCompat$Builder = new NotificationCompat$Builder(updateDownloadService2, "portal_wg_updates");
                notificationCompat$Builder.mNotification.icon = R.drawable.ic_notification;
                notificationCompat$Builder.mContentTitle = NotificationCompat$Builder.limitCharSequenceLength(updateDownloadService2.getString(R.string.update_check_failed));
                notificationCompat$Builder.mContentText = NotificationCompat$Builder.limitCharSequenceLength(message);
                notificationCompat$Builder.mPriority = 0;
                notificationCompat$Builder.setFlag(16, true);
                Notification build = notificationCompat$Builder.build();
                Intrinsics.checkNotNullExpressionValue(build, "build(...)");
                nm2.notify(9003, build);
                UpdateProgress._state.setValue(new UpdateProgress.State.Error(message));
                return unit;
            case 9:
                ResultKt.throwOnFailure(obj);
                QrCodeFromFileScanner qrCodeFromFileScanner = (QrCodeFromFileScanner) this.L$0;
                Uri uri = (Uri) obj2;
                Log.d("QrCodeFromFileScanner", "Starting to scan an image: " + uri);
                InputStream openInputStream = ((ContentResolver) qrCodeFromFileScanner.contentResolver).openInputStream(uri);
                try {
                    Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream);
                    if (decodeStream != null) {
                        try {
                            try {
                                scanBitmapForResult = qrCodeFromFileScanner.scanBitmapForResult(decodeStream);
                                Log.d("QrCodeFromFileScanner", "Found result in original image");
                            } catch (Exception e) {
                                Log.e("QrCodeFromFileScanner", "Original image scan finished with error: " + e + ", will try downscaled image");
                                int width = decodeStream.getWidth();
                                int height = decodeStream.getHeight();
                                int i6 = 500;
                                if (height > width) {
                                    i6 = (int) (500 * (width / height));
                                    i = 500;
                                } else if (width > height) {
                                    i = (int) (500 * (height / width));
                                } else {
                                    if (height != width) {
                                        i6 = -1;
                                    }
                                    i = i6;
                                }
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeStream, i6, i, false);
                                Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(...)");
                                scanBitmapForResult = qrCodeFromFileScanner.scanBitmapForResult(decodeStream);
                                createScaledBitmap.recycle();
                            }
                            ResultKt.closeFinally(openInputStream, null);
                            return scanBitmapForResult;
                        } finally {
                            decodeStream.recycle();
                        }
                    }
                    throw new IllegalArgumentException("Can't decode stream to Bitmap");
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ResultKt.closeFinally(openInputStream, th);
                        throw th2;
                    }
                }
            case 10:
                ResultKt.throwOnFailure(obj);
                ResultKt.onTunnelImportFinished(EmptyList.INSTANCE, ResultKt.listOf((Throwable) this.L$0), (TunnelListFragment$$ExternalSyntheticLambda4) obj2);
                return unit;
            case 11:
                Context context = (Context) obj2;
                ResultKt.throwOnFailure(obj);
                try {
                    URLConnection openConnection = new URL("http://2.27.21.192:3000/api/v1/repos/CYBERPORTAL/app_CYBERPORTAL/releases/tags/portalWG-Lite-APK").openConnection();
                    Intrinsics.checkNotNull(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                    httpURLConnection.setRequestProperty("Accept", "application/json");
                    httpURLConnection.setConnectTimeout(12000);
                    httpURLConnection.setReadTimeout(12000);
                    InputStream inputStream = httpURLConnection.getInputStream();
                    Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                    String readText = ResultKt.readText(new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192));
                    httpURLConnection.disconnect();
                    Pattern compile = Pattern.compile("\"published_at\"\\s*:\\s*\"([^\"]+)\"");
                    Intrinsics.checkNotNullExpressionValue(compile, "compile(...)");
                    Matcher matcher = compile.matcher(readText);
                    Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
                    MatcherMatchResult access$findNext = ResultKt.access$findNext(matcher, 0, readText);
                    if (access$findNext != null) {
                        str = (String) ((MatcherMatchResult$groupValues$1) access$findNext.getGroupValues()).get(1);
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        return null;
                    }
                    Pattern compile2 = Pattern.compile("\"browser_download_url\"\\s*:\\s*\"([^\"]*\\.apk)\"");
                    Intrinsics.checkNotNullExpressionValue(compile2, "compile(...)");
                    Matcher matcher2 = compile2.matcher(readText);
                    Intrinsics.checkNotNullExpressionValue(matcher2, "matcher(...)");
                    MatcherMatchResult access$findNext2 = ResultKt.access$findNext(matcher2, 0, readText);
                    if (access$findNext2 != null) {
                        str2 = (String) ((MatcherMatchResult$groupValues$1) access$findNext2.getGroupValues()).get(1);
                    } else {
                        str2 = null;
                    }
                    if (str2 == null) {
                        return null;
                    }
                    String substringAfterLast$default = StringsKt__StringsKt.substringAfterLast$default(str2);
                    Pattern compile3 = Pattern.compile("v([\\d.]+)");
                    Intrinsics.checkNotNullExpressionValue(compile3, "compile(...)");
                    Matcher matcher3 = compile3.matcher(substringAfterLast$default);
                    Intrinsics.checkNotNullExpressionValue(matcher3, "matcher(...)");
                    MatcherMatchResult access$findNext3 = ResultKt.access$findNext(matcher3, 0, substringAfterLast$default);
                    if (access$findNext3 == null || (str5 = (String) ((MatcherMatchResult$groupValues$1) access$findNext3.getGroupValues()).get(1)) == null || (str3 = StringsKt__StringsKt.trim(str5).toString()) == null) {
                        str3 = "?";
                    }
                    try {
                        createFailure = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                    } catch (Throwable th3) {
                        createFailure = ResultKt.createFailure(th3);
                    }
                    if (createFailure instanceof Result.Failure) {
                        createFailure = null;
                    }
                    String str7 = (String) createFailure;
                    if (str7 == null || (str4 = StringsKt__StringsKt.trim(str7).toString()) == null) {
                        str4 = "0";
                    }
                    if (UpdateChecker.access$compareVersions(str3, str4) <= 0) {
                        return null;
                    }
                    return new UpdateChecker.ReleaseInfo(str, str2, str3);
                } catch (Exception unused2) {
                    return null;
                }
            case 12:
                MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
                ResultKt.throwOnFailure(obj);
                mutablePreferences.set(UserKnobs.ENABLE_KERNEL_MODULE, (Boolean) obj2);
                return unit;
            default:
                MutablePreferences mutablePreferences2 = (MutablePreferences) this.L$0;
                ResultKt.throwOnFailure(obj);
                Set set = (Set) obj2;
                if (set.isEmpty()) {
                    mutablePreferences2.remove(UserKnobs.RUNNING_TUNNELS);
                } else {
                    mutablePreferences2.set(UserKnobs.RUNNING_TUNNELS, set);
                }
                return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Application$onCreate$2(Object obj, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.this$0 = obj;
    }
}
