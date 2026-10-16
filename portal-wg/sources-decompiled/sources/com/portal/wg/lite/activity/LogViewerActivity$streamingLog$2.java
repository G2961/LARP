package com.portal.wg.lite.activity;

import android.util.Log;
import androidx.collection.CircularArray;
import com.portal.wg.lite.activity.LogViewerActivity;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class LogViewerActivity$streamingLog$2 extends SuspendLambda implements Function2 {
    public int I$0;
    public int I$1;
    public long J$0;
    public long J$1;
    public Process L$1;
    public BufferedReader L$2;
    public Ref$IntRef L$3;
    public Ref$BooleanRef L$4;
    public ArrayList L$5;
    public int label;
    public final /* synthetic */ LogViewerActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogViewerActivity$streamingLog$2(LogViewerActivity logViewerActivity, Continuation continuation) {
        super(2, continuation);
        this.this$0 = logViewerActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LogViewerActivity$streamingLog$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LogViewerActivity$streamingLog$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01c9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x01ca -> B:8:0x01d0). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Process process;
        long nanoTime;
        long j;
        int i;
        int i2;
        ArrayList arrayList;
        BufferedReader bufferedReader;
        Ref$BooleanRef ref$BooleanRef;
        boolean z;
        Object obj3;
        String readLine;
        Object obj4;
        long j2;
        CircularArray circularArray;
        ArrayList arrayList2;
        long nanoTime2;
        Object withContext;
        CoroutineSingletons coroutineSingletons;
        LogViewerActivity logViewerActivity = this.this$0;
        CircularArray circularArray2 = logViewerActivity.rawLogLines;
        int i3 = this.label;
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            if (i3 == 1) {
                int i4 = this.I$1;
                int i5 = this.I$0;
                long j3 = this.J$1;
                long j4 = this.J$0;
                ArrayList arrayList3 = this.L$5;
                Ref$BooleanRef ref$BooleanRef2 = this.L$4;
                Ref$IntRef ref$IntRef = this.L$3;
                BufferedReader bufferedReader2 = this.L$2;
                obj2 = null;
                process = this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    circularArray = circularArray2;
                    LogViewerActivity logViewerActivity2 = logViewerActivity;
                    int i6 = i5;
                    Ref$BooleanRef ref$BooleanRef3 = ref$BooleanRef2;
                    i2 = i4;
                    arrayList = arrayList3;
                    j = j3;
                    nanoTime = j4;
                    Ref$IntRef ref$IntRef2 = ref$IntRef;
                    bufferedReader = bufferedReader2;
                    boolean z2 = true;
                    logViewerActivity = logViewerActivity2;
                    z = z2;
                    i = i6;
                    circularArray2 = circularArray;
                    ref$BooleanRef = ref$BooleanRef3;
                    obj3 = ref$IntRef2;
                    while (true) {
                        readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            if (process != null) {
                                process.destroy();
                                return unit;
                            }
                        } else {
                            obj4 = obj3;
                            if (circularArray2.size() >= i) {
                                int i7 = circularArray2.head;
                                j2 = nanoTime;
                                if (i7 != circularArray2.tail) {
                                    Object[] objArr = (Object[]) circularArray2.elements;
                                    Object obj5 = objArr[i7];
                                    objArr[i7] = obj2;
                                    circularArray2.head = (i7 + 1) & circularArray2.capacityBitmask;
                                } else {
                                    throw new ArrayIndexOutOfBoundsException();
                                }
                            } else {
                                j2 = nanoTime;
                            }
                            circularArray2.addLast(readLine);
                            LogViewerActivity.LogLine access$parseLine = LogViewerActivity.access$parseLine(logViewerActivity, readLine);
                            if (access$parseLine != null) {
                                arrayList.add(access$parseLine);
                                circularArray = circularArray2;
                                arrayList2 = arrayList;
                            } else if (!arrayList.isEmpty()) {
                                if (!arrayList.isEmpty()) {
                                    LogViewerActivity.LogLine logLine = (LogViewerActivity.LogLine) arrayList.get(CollectionsKt__CollectionsKt.getLastIndex(arrayList));
                                    circularArray = circularArray2;
                                    arrayList2 = arrayList;
                                    String str = logLine.msg + "\n" + readLine;
                                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                                    logLine.msg = str;
                                } else {
                                    throw new NoSuchElementException("List is empty.");
                                }
                            } else {
                                circularArray = circularArray2;
                                arrayList2 = arrayList;
                                CircularArray circularArray3 = logViewerActivity.logLines;
                                if (circularArray3.head != circularArray3.tail) {
                                    LogViewerActivity.LogLine logLine2 = (LogViewerActivity.LogLine) circularArray3.get(circularArray3.size() - 1);
                                    String str2 = logLine2.msg + "\n" + readLine;
                                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                                    logLine2.msg = str2;
                                    ref$BooleanRef.element = z;
                                }
                            }
                            nanoTime2 = System.nanoTime();
                            if (arrayList2.size() >= i2 || nanoTime2 - j2 >= j || !bufferedReader.ready()) {
                                break;
                            }
                            obj3 = obj4;
                            nanoTime = j2;
                            circularArray2 = circularArray;
                            arrayList = arrayList2;
                            z = true;
                        }
                    }
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    HandlerContext handlerContext = MainDispatcherLoader.dispatcher.immediate;
                    BufferedReader bufferedReader3 = bufferedReader;
                    int i8 = i;
                    ArrayList arrayList4 = arrayList2;
                    Ref$IntRef ref$IntRef3 = obj4;
                    LogViewerActivity$saveLog$2 logViewerActivity$saveLog$2 = new LogViewerActivity$saveLog$2(logViewerActivity, ref$BooleanRef, ref$IntRef3, arrayList4, i8, null);
                    this.L$1 = process;
                    this.L$2 = bufferedReader3;
                    this.L$3 = ref$IntRef3;
                    this.L$4 = ref$BooleanRef;
                    this.L$5 = arrayList4;
                    this.J$0 = nanoTime2;
                    logViewerActivity2 = logViewerActivity;
                    Ref$BooleanRef ref$BooleanRef4 = ref$BooleanRef;
                    this.J$1 = 2500000000L;
                    this.I$0 = i8;
                    this.I$1 = i2;
                    z2 = true;
                    this.label = 1;
                    withContext = AwaitKt.withContext(handlerContext, logViewerActivity$saveLog$2, this);
                    coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (withContext == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    arrayList = arrayList4;
                    i6 = i8;
                    nanoTime = nanoTime2;
                    j = 2500000000L;
                    ref$BooleanRef3 = ref$BooleanRef4;
                    bufferedReader = bufferedReader3;
                    ref$IntRef2 = ref$IntRef3;
                    logViewerActivity = logViewerActivity2;
                    z = z2;
                    i = i6;
                    circularArray2 = circularArray;
                    ref$BooleanRef = ref$BooleanRef3;
                    obj3 = ref$IntRef2;
                    while (true) {
                        readLine = bufferedReader.readLine();
                        if (readLine == null) {
                        }
                        obj3 = obj4;
                        nanoTime = j2;
                        circularArray2 = circularArray;
                        arrayList = arrayList2;
                        z = true;
                    }
                    DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                    HandlerContext handlerContext2 = MainDispatcherLoader.dispatcher.immediate;
                    BufferedReader bufferedReader32 = bufferedReader;
                    int i82 = i;
                    ArrayList arrayList42 = arrayList2;
                    Ref$IntRef ref$IntRef32 = obj4;
                    LogViewerActivity$saveLog$2 logViewerActivity$saveLog$22 = new LogViewerActivity$saveLog$2(logViewerActivity, ref$BooleanRef, ref$IntRef32, arrayList42, i82, null);
                    this.L$1 = process;
                    this.L$2 = bufferedReader32;
                    this.L$3 = ref$IntRef32;
                    this.L$4 = ref$BooleanRef;
                    this.L$5 = arrayList42;
                    this.J$0 = nanoTime2;
                    logViewerActivity2 = logViewerActivity;
                    Ref$BooleanRef ref$BooleanRef42 = ref$BooleanRef;
                    this.J$1 = 2500000000L;
                    this.I$0 = i82;
                    this.I$1 = i2;
                    z2 = true;
                    this.label = 1;
                    withContext = AwaitKt.withContext(handlerContext2, logViewerActivity$saveLog$22, this);
                    coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (withContext == coroutineSingletons) {
                    }
                } catch (Throwable th) {
                    th = th;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            obj2 = null;
            ResultKt.throwOnFailure(obj);
            ProcessBuilder command = new ProcessBuilder(new String[0]).command("logcat", "-b", "all", "-v", "threadtime", "*:V");
            Map<String, String> environment = command.environment();
            Intrinsics.checkNotNullExpressionValue(environment, "environment(...)");
            environment.put("LC_ALL", "C");
            try {
                try {
                    Process start = command.start();
                    try {
                        Intrinsics.checkNotNull(start);
                        BufferedReader bufferedReader4 = new BufferedReader(new InputStreamReader(start.getInputStream(), StandardCharsets.UTF_8));
                        Object obj6 = new Object();
                        nanoTime = System.nanoTime();
                        Object obj7 = new Object();
                        j = 500000000;
                        i = 65535;
                        i2 = 16383;
                        process = start;
                        arrayList = new ArrayList();
                        bufferedReader = bufferedReader4;
                        ref$BooleanRef = obj7;
                        z = true;
                        obj3 = obj6;
                        while (true) {
                            readLine = bufferedReader.readLine();
                            if (readLine == null) {
                            }
                            obj3 = obj4;
                            nanoTime = j2;
                            circularArray2 = circularArray;
                            arrayList = arrayList2;
                            z = true;
                        }
                        DefaultScheduler defaultScheduler22 = Dispatchers.Default;
                        HandlerContext handlerContext22 = MainDispatcherLoader.dispatcher.immediate;
                        BufferedReader bufferedReader322 = bufferedReader;
                        int i822 = i;
                        ArrayList arrayList422 = arrayList2;
                        Ref$IntRef ref$IntRef322 = obj4;
                        LogViewerActivity$saveLog$2 logViewerActivity$saveLog$222 = new LogViewerActivity$saveLog$2(logViewerActivity, ref$BooleanRef, ref$IntRef322, arrayList422, i822, null);
                        this.L$1 = process;
                        this.L$2 = bufferedReader322;
                        this.L$3 = ref$IntRef322;
                        this.L$4 = ref$BooleanRef;
                        this.L$5 = arrayList422;
                        this.J$0 = nanoTime2;
                        logViewerActivity2 = logViewerActivity;
                        Ref$BooleanRef ref$BooleanRef422 = ref$BooleanRef;
                        this.J$1 = 2500000000L;
                        this.I$0 = i822;
                        this.I$1 = i2;
                        z2 = true;
                        this.label = 1;
                        withContext = AwaitKt.withContext(handlerContext22, logViewerActivity$saveLog$222, this);
                        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (withContext == coroutineSingletons) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        process = start;
                    }
                } catch (IOException e) {
                    Log.e("AmneziaWG/LogViewerActivity", Log.getStackTraceString(e));
                    return unit;
                }
            } catch (Throwable th3) {
                th = th3;
                process = null;
            }
        }
        if (process != null) {
            process.destroy();
        }
        throw th;
    }
}
