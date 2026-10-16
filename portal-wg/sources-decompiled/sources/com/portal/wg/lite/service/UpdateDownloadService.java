package com.portal.wg.lite.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.core.app.NotificationCompat$Builder;
import com.portal.wg.lite.Application$onCreate$2;
import com.portal.wg.lite.R;
import com.portal.wg.lite.model.TunnelManager$onCreate$1;
import com.portal.wg.lite.util.UpdateProgress;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class UpdateDownloadService extends Service {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final ContextScope scope;

    public UpdateDownloadService() {
        DefaultIoScheduler defaultIoScheduler = Dispatchers.IO;
        JobImpl jobImpl = new JobImpl();
        defaultIoScheduler.getClass();
        this.scope = AwaitKt.CoroutineScope(ResultKt.plus(defaultIoScheduler, jobImpl));
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x025e, code lost:
    
        r11 = r17;
        r15 = null;
        r18 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0266, code lost:
    
        kotlin.ResultKt.closeFinally(r7, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0269, code lost:
    
        kotlin.ResultKt.closeFinally(r8, null);
        r18.disconnect();
        r2 = kotlinx.coroutines.Dispatchers.Default;
        r2 = kotlinx.coroutines.internal.MainDispatcherLoader.dispatcher;
        r3 = new com.portal.wg.lite.Application$onCreate$2(r27, r4, r15, 7);
        r5.getClass();
        r5.L$2 = r4;
        r5.L$3 = null;
        r5.L$5 = null;
        r5.L$6 = null;
        r5.L$7 = null;
        r5.L$8 = null;
        r5.L$9 = null;
        r5.L$10 = null;
        r5.L$11 = null;
        r5.L$12 = null;
        r5.I$0 = r18;
        r5.J$0 = r13;
        r5.label = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x029b, code lost:
    
        if (kotlinx.coroutines.AwaitKt.withContext(r2, r3, r5) != r11) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x029f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x02a0, code lost:
    
        r3 = r5;
        r2 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x02a3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x02a4, code lost:
    
        r3 = r0;
        r9 = r8;
        r2 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x02f2, code lost:
    
        if (kotlinx.coroutines.AwaitKt.withContext(r4, r5, r3) == r2) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0168, code lost:
    
        r12.element = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x016a, code lost:
    
        r6 = (r13 > 0 ? 1 : (r13 == 0 ? 0 : -1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x016e, code lost:
    
        if (r6 <= 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0183, code lost:
    
        r21 = r6;
        r6 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0195, code lost:
    
        r7 = java.lang.String.format("%.1f MB", java.util.Arrays.copyOf(new java.lang.Object[]{new java.lang.Float(((float) r0.element) / 1048576.0f)}, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01a2, code lost:
    
        if (r21 <= 0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01a4, code lost:
    
        r19 = r15;
        r10 = java.lang.String.format(" / %.1f MB", java.util.Arrays.copyOf(new java.lang.Object[]{new java.lang.Float(((float) r13) / 1048576.0f)}, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01c2, code lost:
    
        r7 = r7 + r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01d1, code lost:
    
        r10 = kotlinx.coroutines.Dispatchers.Default;
        r10 = kotlinx.coroutines.internal.MainDispatcherLoader.dispatcher;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01d5, code lost:
    
        r11 = new com.portal.wg.lite.Application$onCreate$4(r27, r6, r7, (kotlin.coroutines.Continuation) null);
        r5.getClass();
        r5.L$2 = r4;
        r5.L$3 = r2;
        r5.L$5 = r0;
        r5.L$6 = r12;
        r5.L$7 = r8;
        r5.L$8 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01ea, code lost:
    
        r6 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01ec, code lost:
    
        r5.L$9 = r6;
        r15 = r19;
        r5.L$10 = r15;
        r5.L$11 = r3;
        r5.L$12 = r20;
        r16 = r0;
        r5.I$0 = r18;
        r5.J$0 = r13;
        r18 = r2;
        r2 = r29;
        r5.I$1 = r2;
        r2 = r28;
        r5.I$2 = r2;
        r20 = r2;
        r5.label = 1;
        r10 = kotlinx.coroutines.AwaitKt.withContext(r10, r11, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0215, code lost:
    
        r11 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0217, code lost:
    
        if (r10 != r11) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0219, code lost:
    
        r2 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x021c, code lost:
    
        r16 = r18;
        r0 = r16;
        r10 = r20;
        r7 = r6;
        r6 = r5;
        r5 = r4;
        r4 = r2;
        r8 = r8;
        r12 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0236, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01be, code lost:
    
        r19 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01c0, code lost:
    
        r10 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0241, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0242, code lost:
    
        r6 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0170, code lost:
    
        r21 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0179, code lost:
    
        r6 = (int) ((r0.element * 100) / r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x017b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x017c, code lost:
    
        r3 = r0;
        r6 = r16;
        r2 = r17;
        r8 = r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x025e A[EDGE_INSN: B:102:0x025e->B:103:0x025e BREAK  A[LOOP:0: B:34:0x013b->B:42:0x0245], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0146 A[Catch: all -> 0x025b, TRY_LEAVE, TryCatch #12 {all -> 0x025b, blocks: (B:35:0x013b, B:37:0x0146), top: B:34:0x013b }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [kotlin.jvm.internal.Ref$LongRef] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v3, types: [kotlin.jvm.internal.Ref$IntRef] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [kotlin.jvm.internal.Ref$LongRef] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r6v28, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.io.Closeable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x021c -> B:31:0x0227). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$download(UpdateDownloadService updateDownloadService, String str, String str2, ContinuationImpl continuationImpl) {
        UpdateDownloadService$download$1 updateDownloadService$download$1;
        int i;
        File file;
        InputStream inputStream;
        CoroutineSingletons coroutineSingletons;
        UpdateDownloadService$download$1 updateDownloadService$download$12;
        Throwable th;
        FileOutputStream fileOutputStream;
        InputStream inputStream2;
        FileOutputStream fileOutputStream2;
        HttpURLConnection httpURLConnection;
        Object obj;
        int i2;
        CoroutineSingletons coroutineSingletons2;
        FileOutputStream fileOutputStream3;
        ?? obj2;
        int i3;
        int i4;
        long j;
        byte[] bArr;
        ?? r12;
        InputStream inputStream3;
        String headerField;
        Throwable th2;
        InputStream inputStream4;
        FileOutputStream fileOutputStream4;
        FileOutputStream fileOutputStream5;
        int read;
        FileOutputStream fileOutputStream6;
        Ref$IntRef ref$IntRef;
        FileOutputStream fileOutputStream7;
        if (continuationImpl instanceof UpdateDownloadService$download$1) {
            updateDownloadService$download$1 = (UpdateDownloadService$download$1) continuationImpl;
            int i5 = updateDownloadService$download$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                updateDownloadService$download$1.label = i5 - Integer.MIN_VALUE;
                Object obj3 = updateDownloadService$download$1.result;
                i = updateDownloadService$download$1.label;
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj3);
                    file = new File(updateDownloadService.getExternalFilesDir(null), str2);
                    try {
                        URLConnection openConnection = new URL(str).openConnection();
                        Intrinsics.checkNotNull(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        HttpURLConnection httpURLConnection2 = (HttpURLConnection) openConnection;
                        httpURLConnection2.setInstanceFollowRedirects(true);
                        httpURLConnection2.setConnectTimeout(15000);
                        httpURLConnection2.setReadTimeout(60000);
                        httpURLConnection2.connect();
                        int i6 = 0;
                        while (true) {
                            int responseCode = httpURLConnection2.getResponseCode();
                            if (300 > responseCode || responseCode >= 400 || i6 >= 5 || (headerField = httpURLConnection2.getHeaderField("Location")) == null) {
                                break;
                            }
                            httpURLConnection2.disconnect();
                            URLConnection openConnection2 = new URL(headerField).openConnection();
                            Intrinsics.checkNotNull(openConnection2, "null cannot be cast to non-null type java.net.HttpURLConnection");
                            httpURLConnection2 = (HttpURLConnection) openConnection2;
                            httpURLConnection2.setConnectTimeout(15000);
                            httpURLConnection2.setReadTimeout(60000);
                            httpURLConnection2.connect();
                            i6++;
                        }
                        long contentLengthLong = httpURLConnection2.getContentLengthLong();
                        Object obj4 = new Object();
                        Object obj5 = new Object();
                        inputStream = httpURLConnection2.getInputStream();
                        try {
                            fileOutputStream = new FileOutputStream(file);
                            try {
                                byte[] bArr2 = new byte[16384];
                                httpURLConnection = httpURLConnection2;
                                obj = obj4;
                                i2 = i6;
                                coroutineSingletons2 = coroutineSingletons3;
                                fileOutputStream3 = fileOutputStream;
                                obj2 = new Object();
                                i3 = 0;
                                i4 = 0;
                                j = contentLengthLong;
                                updateDownloadService$download$12 = updateDownloadService$download$1;
                                bArr = bArr2;
                                r12 = obj5;
                                inputStream3 = inputStream;
                                while (true) {
                                    read = inputStream.read(bArr);
                                    obj2.element = read;
                                    int i7 = i2;
                                    if (read != -1) {
                                    }
                                    obj2 = ref$IntRef;
                                    fileOutputStream = fileOutputStream7;
                                    i2 = i7;
                                    fileOutputStream3 = fileOutputStream6;
                                    obj = obj;
                                }
                                th2 = th;
                                coroutineSingletons = coroutineSingletons2;
                                fileOutputStream4 = fileOutputStream5;
                                inputStream4 = inputStream3;
                            } catch (Throwable th3) {
                                th = th3;
                                coroutineSingletons = coroutineSingletons3;
                                updateDownloadService$download$12 = updateDownloadService$download$1;
                                inputStream2 = inputStream;
                                fileOutputStream2 = fileOutputStream;
                                th2 = th;
                                fileOutputStream4 = fileOutputStream2;
                                inputStream4 = inputStream2;
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            coroutineSingletons = coroutineSingletons3;
                            updateDownloadService$download$12 = updateDownloadService$download$1;
                            th = th4;
                            throw th;
                        }
                    } catch (Exception e) {
                        e = e;
                        coroutineSingletons = coroutineSingletons3;
                        file.delete();
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        HandlerContext handlerContext = MainDispatcherLoader.dispatcher;
                        Application$onCreate$2 application$onCreate$2 = new Application$onCreate$2(e, updateDownloadService, null, 8);
                        updateDownloadService$download$1.getClass();
                        updateDownloadService$download$1.L$2 = null;
                        updateDownloadService$download$1.L$3 = null;
                        updateDownloadService$download$1.L$5 = null;
                        updateDownloadService$download$1.L$6 = null;
                        updateDownloadService$download$1.L$7 = null;
                        updateDownloadService$download$1.L$8 = null;
                        updateDownloadService$download$1.L$9 = null;
                        updateDownloadService$download$1.L$10 = null;
                        updateDownloadService$download$1.L$11 = null;
                        updateDownloadService$download$1.L$12 = null;
                        updateDownloadService$download$1.label = 3;
                    }
                    throw th2;
                }
                if (i == 1) {
                    int i8 = updateDownloadService$download$1.I$2;
                    int i9 = updateDownloadService$download$1.I$1;
                    long j2 = updateDownloadService$download$1.J$0;
                    int i10 = updateDownloadService$download$1.I$0;
                    Ref$IntRef ref$IntRef2 = updateDownloadService$download$1.L$12;
                    byte[] bArr3 = updateDownloadService$download$1.L$11;
                    FileOutputStream fileOutputStream8 = updateDownloadService$download$1.L$10;
                    ?? r6 = updateDownloadService$download$1.L$9;
                    InputStream inputStream5 = updateDownloadService$download$1.L$8;
                    ?? r8 = updateDownloadService$download$1.L$7;
                    Ref$LongRef ref$LongRef = updateDownloadService$download$1.L$6;
                    Ref$LongRef ref$LongRef2 = updateDownloadService$download$1.L$5;
                    HttpURLConnection httpURLConnection3 = updateDownloadService$download$1.L$3;
                    File file2 = updateDownloadService$download$1.L$2;
                    try {
                        try {
                            ResultKt.throwOnFailure(obj3);
                            int i11 = i8;
                            HttpURLConnection httpURLConnection4 = httpURLConnection3;
                            int i12 = i10;
                            Ref$LongRef ref$LongRef3 = ref$LongRef2;
                            File file3 = file2;
                            UpdateDownloadService$download$1 updateDownloadService$download$13 = updateDownloadService$download$1;
                            bArr = bArr3;
                            FileOutputStream fileOutputStream9 = fileOutputStream8;
                            fileOutputStream3 = r6;
                            inputStream = inputStream5;
                            Ref$LongRef ref$LongRef4 = ref$LongRef;
                            CoroutineSingletons coroutineSingletons4 = coroutineSingletons3;
                            Ref$IntRef ref$IntRef3 = ref$IntRef2;
                            j = j2;
                            InputStream inputStream6 = r8;
                            i4 = i9;
                            file = file3;
                            updateDownloadService$download$12 = updateDownloadService$download$13;
                            coroutineSingletons2 = coroutineSingletons4;
                            fileOutputStream = fileOutputStream9;
                            i2 = i12;
                            httpURLConnection = httpURLConnection4;
                            i3 = i11;
                            obj = ref$LongRef3;
                            inputStream3 = inputStream6;
                            obj2 = ref$IntRef3;
                            r12 = ref$LongRef4;
                            while (true) {
                                try {
                                    read = inputStream.read(bArr);
                                    obj2.element = read;
                                    int i72 = i2;
                                    if (read != -1) {
                                        break;
                                    }
                                    try {
                                        fileOutputStream.write(bArr, 0, read);
                                        obj.element += obj2.element;
                                        long currentTimeMillis = System.currentTimeMillis();
                                        ref$IntRef = obj2;
                                        fileOutputStream7 = fileOutputStream;
                                        if (currentTimeMillis - r12.element > 300) {
                                            break;
                                        }
                                        obj2 = ref$IntRef;
                                        fileOutputStream = fileOutputStream7;
                                        i2 = i72;
                                        fileOutputStream3 = fileOutputStream6;
                                        obj = obj;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        fileOutputStream5 = fileOutputStream6;
                                    }
                                    fileOutputStream6 = fileOutputStream3;
                                } catch (Throwable th6) {
                                    th = th6;
                                    fileOutputStream5 = fileOutputStream3;
                                }
                            }
                            th2 = th;
                            coroutineSingletons = coroutineSingletons2;
                            fileOutputStream4 = fileOutputStream5;
                            inputStream4 = inputStream3;
                        } catch (Throwable th7) {
                            th = th7;
                            file = file2;
                            updateDownloadService$download$12 = updateDownloadService$download$1;
                            coroutineSingletons = coroutineSingletons3;
                            fileOutputStream2 = r6;
                            inputStream2 = r8;
                            th2 = th;
                            fileOutputStream4 = fileOutputStream2;
                            inputStream4 = inputStream2;
                            throw th2;
                        }
                        throw th2;
                    } catch (Throwable th8) {
                        try {
                            ResultKt.closeFinally(fileOutputStream4, th2);
                            throw th8;
                        } catch (Throwable th9) {
                            th = th9;
                            inputStream = inputStream4;
                            try {
                                throw th;
                            } catch (Throwable th10) {
                                try {
                                    ResultKt.closeFinally(inputStream, th);
                                    throw th10;
                                } catch (Exception e2) {
                                    e = e2;
                                    updateDownloadService$download$1 = updateDownloadService$download$12;
                                    file.delete();
                                    DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                                    HandlerContext handlerContext2 = MainDispatcherLoader.dispatcher;
                                    Application$onCreate$2 application$onCreate$22 = new Application$onCreate$2(e, updateDownloadService, null, 8);
                                    updateDownloadService$download$1.getClass();
                                    updateDownloadService$download$1.L$2 = null;
                                    updateDownloadService$download$1.L$3 = null;
                                    updateDownloadService$download$1.L$5 = null;
                                    updateDownloadService$download$1.L$6 = null;
                                    updateDownloadService$download$1.L$7 = null;
                                    updateDownloadService$download$1.L$8 = null;
                                    updateDownloadService$download$1.L$9 = null;
                                    updateDownloadService$download$1.L$10 = null;
                                    updateDownloadService$download$1.L$11 = null;
                                    updateDownloadService$download$1.L$12 = null;
                                    updateDownloadService$download$1.label = 3;
                                }
                            }
                        }
                    }
                } else {
                    if (i == 2) {
                        File file4 = updateDownloadService$download$1.L$2;
                        try {
                            ResultKt.throwOnFailure(obj3);
                        } catch (Exception e3) {
                            e = e3;
                            file = file4;
                            coroutineSingletons = coroutineSingletons3;
                            file.delete();
                            DefaultScheduler defaultScheduler22 = Dispatchers.Default;
                            HandlerContext handlerContext22 = MainDispatcherLoader.dispatcher;
                            Application$onCreate$2 application$onCreate$222 = new Application$onCreate$2(e, updateDownloadService, null, 8);
                            updateDownloadService$download$1.getClass();
                            updateDownloadService$download$1.L$2 = null;
                            updateDownloadService$download$1.L$3 = null;
                            updateDownloadService$download$1.L$5 = null;
                            updateDownloadService$download$1.L$6 = null;
                            updateDownloadService$download$1.L$7 = null;
                            updateDownloadService$download$1.L$8 = null;
                            updateDownloadService$download$1.L$9 = null;
                            updateDownloadService$download$1.L$10 = null;
                            updateDownloadService$download$1.L$11 = null;
                            updateDownloadService$download$1.L$12 = null;
                            updateDownloadService$download$1.label = 3;
                        }
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj3);
                    }
                    return Unit.INSTANCE;
                }
            }
        }
        updateDownloadService$download$1 = new UpdateDownloadService$download$1(updateDownloadService, continuationImpl);
        Object obj32 = updateDownloadService$download$1.result;
        i = updateDownloadService$download$1.label;
        CoroutineSingletons coroutineSingletons32 = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i != 0) {
        }
    }

    public final Notification buildNotification(int i, String str, boolean z) {
        PendingIntent pendingIntent;
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        if (launchIntentForPackage != null) {
            pendingIntent = PendingIntent.getActivity(this, 0, launchIntentForPackage, 67108864);
        } else {
            pendingIntent = null;
        }
        NotificationCompat$Builder notificationCompat$Builder = new NotificationCompat$Builder(this, "portal_wg_updates");
        notificationCompat$Builder.mNotification.icon = R.drawable.ic_notification;
        notificationCompat$Builder.mContentTitle = NotificationCompat$Builder.limitCharSequenceLength(getString(R.string.update_downloading_title));
        notificationCompat$Builder.mContentText = NotificationCompat$Builder.limitCharSequenceLength(str);
        notificationCompat$Builder.mContentIntent = pendingIntent;
        int coerceIn = ResultKt.coerceIn(i, 100);
        notificationCompat$Builder.mProgressMax = 100;
        notificationCompat$Builder.mProgress = coerceIn;
        notificationCompat$Builder.mProgressIndeterminate = z;
        notificationCompat$Builder.setFlag(2, true);
        notificationCompat$Builder.mPriority = -1;
        notificationCompat$Builder.setFlag(8, true);
        Notification build = notificationCompat$Builder.build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    public final NotificationManager getNm() {
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return (NotificationManager) systemService;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        NotificationChannel notificationChannel = new NotificationChannel("portal_wg_updates", getString(R.string.update_channel_name), 2);
        notificationChannel.setShowBadge(false);
        notificationChannel.enableVibration(false);
        getNm().createNotificationChannel(notificationChannel);
        String string = getString(R.string.update_downloading);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        startForeground(9003, buildNotification(0, string, true));
        StateFlowImpl stateFlowImpl = UpdateProgress._state;
        String string2 = getString(R.string.update_downloading);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        UpdateProgress._state.setValue(new UpdateProgress.State.Downloading(string2, 0));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        AwaitKt.cancel$default(this.scope);
        if (UpdateProgress.state.getValue() instanceof UpdateProgress.State.Downloading) {
            UpdateProgress._state.setValue(UpdateProgress.State.Idle.INSTANCE);
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        String stringExtra;
        if (intent != null && (stringExtra = intent.getStringExtra("download_url")) != null) {
            AwaitKt.launch$default(this.scope, null, new TunnelManager$onCreate$1(this, stringExtra, StringsKt__StringsKt.substringAfterLast$default(stringExtra), null, 12), 3);
            return 2;
        }
        stopSelf();
        return 2;
    }
}
