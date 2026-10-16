package com.portal.wg.lite.activity;

import android.content.pm.PackageManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.collection.CircularArray;
import androidx.core.view.MenuHostHelper;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.recyclerview.widget.GapWorker;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.Application$onCreate$2;
import com.portal.wg.lite.activity.LogViewerActivity;
import com.portal.wg.lite.config.Config;
import com.portal.wg.lite.databinding.ObservableSortedKeyedArrayList;
import com.portal.wg.lite.fragment.AppListDialogFragment;
import com.portal.wg.lite.fragment.TunnelListFragment;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.model.TunnelManager;
import com.portal.wg.lite.model.TunnelManager$create$2;
import com.portal.wg.lite.model.TunnelManager$delete$2;
import com.portal.wg.lite.model.TunnelManager$onCreate$1;
import com.portal.wg.lite.util.DownloadsFileSaver$DownloadsFile;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class LogViewerActivity$saveLog$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Object $exception;
    public Object $outputFile;
    public final /* synthetic */ int $r8$classId;
    public Object L$0;
    public int label;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogViewerActivity$saveLog$2(LogViewerActivity logViewerActivity, Ref$BooleanRef ref$BooleanRef, Ref$IntRef ref$IntRef, ArrayList arrayList, int i, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = 1;
        this.this$0 = logViewerActivity;
        this.L$0 = ref$BooleanRef;
        this.$outputFile = ref$IntRef;
        this.$exception = arrayList;
        this.label = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new LogViewerActivity$saveLog$2((Ref$ObjectRef) this.$outputFile, (LogViewerActivity) this.this$0, (Ref$ObjectRef) this.$exception, continuation);
            case 1:
                return new LogViewerActivity$saveLog$2((LogViewerActivity) this.this$0, (Ref$BooleanRef) this.L$0, (Ref$IntRef) this.$outputFile, (ArrayList) this.$exception, this.label, continuation);
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return new LogViewerActivity$saveLog$2((AppListDialogFragment) this.$outputFile, (PackageManager) this.$exception, (AppCompatActivity) this.this$0, continuation, 2);
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                LogViewerActivity$saveLog$2 logViewerActivity$saveLog$2 = new LogViewerActivity$saveLog$2((HashSet) this.$exception, (TunnelListFragment) this.this$0, continuation);
                logViewerActivity$saveLog$2.L$0 = obj;
                return logViewerActivity$saveLog$2;
            default:
                return new LogViewerActivity$saveLog$2((ObservableTunnel) this.$outputFile, (Config) this.$exception, (TunnelManager) this.this$0, continuation, 4);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.$r8$classId) {
            case 0:
                return ((LogViewerActivity$saveLog$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case 1:
                LogViewerActivity$saveLog$2 logViewerActivity$saveLog$2 = (LogViewerActivity$saveLog$2) create(coroutineScope, continuation);
                Unit unit = Unit.INSTANCE;
                logViewerActivity$saveLog$2.invokeSuspend(unit);
                return unit;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return ((LogViewerActivity$saveLog$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return ((LogViewerActivity$saveLog$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((LogViewerActivity$saveLog$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:184:0x0327, code lost:
    
        if (kotlinx.coroutines.AwaitKt.withContext(kotlinx.coroutines.Dispatchers.IO, new com.portal.wg.lite.preference.VersionPreference.AnonymousClass1.C00011(r2, r7, r4), r19) == r9) goto L166;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object save;
        Ref$ObjectRef ref$ObjectRef;
        OutputStream outputStream;
        Object access$rawLogBytes;
        boolean z;
        RecyclerView recyclerView;
        Continuation continuation;
        ArrayList arrayList;
        Object awaitInternal;
        Object awaitAll;
        TunnelListFragment tunnelListFragment;
        ObservableTunnel observableTunnel;
        Object withContext;
        int i = this.$r8$classId;
        int i2 = 3;
        Unit unit = Unit.INSTANCE;
        Continuation continuation2 = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Object obj2 = this.this$0;
        Object obj3 = this.$exception;
        int i3 = 1;
        switch (i) {
            case 0:
                LogViewerActivity logViewerActivity = (LogViewerActivity) obj2;
                Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) this.$outputFile;
                int i4 = this.label;
                try {
                } catch (Throwable th) {
                    th = th;
                    DownloadsFileSaver$DownloadsFile downloadsFileSaver$DownloadsFile = (DownloadsFileSaver$DownloadsFile) ref$ObjectRef2.element;
                    if (downloadsFileSaver$DownloadsFile != null) {
                        this.L$0 = th;
                        this.label = 3;
                        break;
                    }
                }
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 == 3) {
                                th = (Throwable) this.L$0;
                                ResultKt.throwOnFailure(obj);
                                ((Ref$ObjectRef) obj3).element = th;
                                return unit;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        outputStream = (OutputStream) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        access$rawLogBytes = obj;
                        outputStream.write((byte[]) access$rawLogBytes);
                        return unit;
                    }
                    Ref$ObjectRef ref$ObjectRef3 = (Ref$ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    ref$ObjectRef = ref$ObjectRef3;
                    save = obj;
                } else {
                    ResultKt.throwOnFailure(obj);
                    MenuHostHelper menuHostHelper = logViewerActivity.downloadsFileSaver;
                    this.L$0 = ref$ObjectRef2;
                    this.label = 1;
                    save = menuHostHelper.save("amneziawg-log.txt", "text/plain", this);
                    if (save != coroutineSingletons) {
                        ref$ObjectRef = ref$ObjectRef2;
                    } else {
                        return coroutineSingletons;
                    }
                }
                ref$ObjectRef.element = save;
                DownloadsFileSaver$DownloadsFile downloadsFileSaver$DownloadsFile2 = (DownloadsFileSaver$DownloadsFile) ref$ObjectRef2.element;
                if (downloadsFileSaver$DownloadsFile2 == null) {
                    return null;
                }
                outputStream = downloadsFileSaver$DownloadsFile2.outputStream;
                this.L$0 = outputStream;
                this.label = 2;
                access$rawLogBytes = LogViewerActivity.access$rawLogBytes(logViewerActivity, this);
                if (access$rawLogBytes == coroutineSingletons) {
                    return coroutineSingletons;
                }
                outputStream.write((byte[]) access$rawLogBytes);
                return unit;
            case 1:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.L$0;
                ArrayList arrayList2 = (ArrayList) obj3;
                Ref$IntRef ref$IntRef = (Ref$IntRef) this.$outputFile;
                ResultKt.throwOnFailure(obj);
                LogViewerActivity logViewerActivity2 = (LogViewerActivity) obj2;
                CircularArray circularArray = logViewerActivity2.logLines;
                RecyclerView recyclerView2 = logViewerActivity2.recyclerView;
                if (recyclerView2 != null && !recyclerView2.canScrollVertically(1)) {
                    z = true;
                } else {
                    z = false;
                }
                if (ref$BooleanRef.element) {
                    LogViewerActivity.LogEntryAdapter logEntryAdapter = logViewerActivity2.logAdapter;
                    if (logEntryAdapter != null) {
                        ((RecyclerView.AdapterDataObservable) logEntryAdapter.mTag).notifyItemRangeChanged(ref$IntRef.element - 1, 1, null);
                        ref$BooleanRef.element = false;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("logAdapter");
                        throw null;
                    }
                }
                int size = arrayList2.size() + circularArray.size();
                int i5 = this.label;
                if (size >= i5) {
                    int i6 = (size - i5) + 1;
                    if (i6 <= 0) {
                        circularArray.getClass();
                    } else if (i6 <= circularArray.size()) {
                        int length = ((Object[]) circularArray.elements).length;
                        int i7 = circularArray.head;
                        if (i6 < length - i7) {
                            length = i7 + i6;
                        }
                        while (i7 < length) {
                            ((Object[]) circularArray.elements)[i7] = null;
                            i7++;
                        }
                        int i8 = circularArray.head;
                        int i9 = length - i8;
                        int i10 = i6 - i9;
                        circularArray.head = circularArray.capacityBitmask & (i8 + i9);
                        if (i10 > 0) {
                            for (int i11 = 0; i11 < i10; i11++) {
                                ((Object[]) circularArray.elements)[i11] = null;
                            }
                            circularArray.head = i10;
                        }
                    } else {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    LogViewerActivity.LogEntryAdapter logEntryAdapter2 = logViewerActivity2.logAdapter;
                    if (logEntryAdapter2 != null) {
                        ((RecyclerView.AdapterDataObservable) logEntryAdapter2.mTag).notifyItemRangeRemoved(0, i6);
                        ref$IntRef.element -= i6;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("logAdapter");
                        throw null;
                    }
                }
                Iterator it = arrayList2.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    circularArray.addLast((LogViewerActivity.LogLine) next);
                }
                arrayList2.clear();
                LogViewerActivity.LogEntryAdapter logEntryAdapter3 = logViewerActivity2.logAdapter;
                if (logEntryAdapter3 != null) {
                    ((RecyclerView.AdapterDataObservable) logEntryAdapter3.mTag).notifyItemRangeInserted(ref$IntRef.element, circularArray.size() - ref$IntRef.element);
                    ref$IntRef.element = circularArray.size();
                    if (z && (recyclerView = logViewerActivity2.recyclerView) != null) {
                        recyclerView.scrollToPosition(circularArray.size() - 1);
                    }
                    return unit;
                }
                Intrinsics.throwUninitializedPropertyAccessException("logAdapter");
                throw null;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                AppListDialogFragment appListDialogFragment = (AppListDialogFragment) this.$outputFile;
                int i12 = this.label;
                Continuation continuation3 = null;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    continuation = null;
                }
                if (i12 != 0) {
                    if (i12 != 1) {
                        if (i12 != 2) {
                            if (i12 == 3) {
                                ResultKt.throwOnFailure(obj);
                                return unit;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    arrayList = (ArrayList) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    continuation = null;
                } else {
                    ResultKt.throwOnFailure(obj);
                    ArrayList arrayList3 = new ArrayList();
                    DefaultIoScheduler defaultIoScheduler = Dispatchers.IO;
                    TunnelManager$create$2.AnonymousClass1 anonymousClass1 = new TunnelManager$create$2.AnonymousClass1(appListDialogFragment, (PackageManager) obj3, arrayList3, continuation3, 1);
                    continuation = null;
                    try {
                        this.L$0 = arrayList3;
                        this.label = 1;
                    } catch (Throwable th3) {
                        th = th3;
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        HandlerContext handlerContext = MainDispatcherLoader.dispatcher.immediate;
                        TunnelManager$create$2.AnonymousClass1 anonymousClass12 = new TunnelManager$create$2.AnonymousClass1(th, (AppCompatActivity) obj2, appListDialogFragment, continuation, 2);
                        this.L$0 = continuation;
                        this.label = 3;
                        if (AwaitKt.withContext(handlerContext, anonymousClass12, this) != coroutineSingletons) {
                            return unit;
                        }
                        return coroutineSingletons;
                    }
                    if (AwaitKt.withContext(defaultIoScheduler, anonymousClass1, this) != coroutineSingletons) {
                        arrayList = arrayList3;
                    } else {
                        return coroutineSingletons;
                    }
                }
                int i13 = 4;
                GapWorker.AnonymousClass1 anonymousClass13 = new GapWorker.AnonymousClass1(i13);
                Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
                Intrinsics.checkNotNullExpressionValue(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
                MaterialButtonToggleGroup.AnonymousClass1 anonymousClass14 = new MaterialButtonToggleGroup.AnonymousClass1(i3, anonymousClass13);
                Intrinsics.checkNotNullParameter(arrayList, "<this>");
                if (arrayList.size() > 1) {
                    Collections.sort(arrayList, anonymousClass14);
                }
                DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                HandlerContext handlerContext2 = MainDispatcherLoader.dispatcher.immediate;
                Application$onCreate$2 application$onCreate$2 = new Application$onCreate$2(appListDialogFragment, arrayList, continuation, i13);
                this.L$0 = continuation;
                this.label = 2;
                if (AwaitKt.withContext(handlerContext2, application$onCreate$2, this) != coroutineSingletons) {
                    return unit;
                }
                return coroutineSingletons;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                TunnelListFragment tunnelListFragment2 = (TunnelListFragment) obj2;
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                int i14 = this.label;
                try {
                    if (i14 != 0) {
                        if (i14 != 1) {
                            if (i14 == 2) {
                                TunnelListFragment tunnelListFragment3 = (TunnelListFragment) this.$outputFile;
                                ResultKt.throwOnFailure(obj);
                                tunnelListFragment = tunnelListFragment3;
                                awaitAll = obj;
                                TunnelListFragment.access$onTunnelDeletionFinished(tunnelListFragment, ((List) awaitAll).size(), null);
                                return unit;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        awaitInternal = obj;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        String str = Application.USER_AGENT;
                        TunnelManager tunnelManager = ResultKt.getTunnelManager();
                        this.L$0 = coroutineScope;
                        this.label = 1;
                        awaitInternal = tunnelManager.tunnels.awaitInternal(this);
                        if (awaitInternal == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    ObservableSortedKeyedArrayList observableSortedKeyedArrayList = (ObservableSortedKeyedArrayList) awaitInternal;
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it2 = ((HashSet) obj3).iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        Intrinsics.checkNotNull(num);
                        arrayList4.add(observableSortedKeyedArrayList.get(num.intValue()));
                    }
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4));
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        arrayList5.add(AwaitKt.async$default(coroutineScope, new JobImpl(), new TunnelManager$delete$2.AnonymousClass1((ObservableTunnel) it3.next(), continuation2, i3)));
                    }
                    this.L$0 = null;
                    this.$outputFile = tunnelListFragment2;
                    this.label = 2;
                    awaitAll = AwaitKt.awaitAll(arrayList5, this);
                    if (awaitAll != coroutineSingletons) {
                        tunnelListFragment = tunnelListFragment2;
                        TunnelListFragment.access$onTunnelDeletionFinished(tunnelListFragment, ((List) awaitAll).size(), null);
                        return unit;
                    }
                    return coroutineSingletons;
                } catch (Throwable th4) {
                    TunnelListFragment.access$onTunnelDeletionFinished(tunnelListFragment2, 0, th4);
                    return unit;
                }
            default:
                int i15 = this.label;
                if (i15 != 0) {
                    if (i15 == 1) {
                        observableTunnel = (ObservableTunnel) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        withContext = obj;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    observableTunnel = (ObservableTunnel) this.$outputFile;
                    DefaultIoScheduler defaultIoScheduler2 = Dispatchers.IO;
                    TunnelManager$onCreate$1 tunnelManager$onCreate$1 = new TunnelManager$onCreate$1(observableTunnel, (Config) obj3, (TunnelManager) obj2, (Continuation) null);
                    this.L$0 = observableTunnel;
                    this.label = 1;
                    withContext = AwaitKt.withContext(defaultIoScheduler2, tunnelManager$onCreate$1, this);
                    if (withContext == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                Config config = (Config) withContext;
                observableTunnel.config = config;
                observableTunnel.notifyPropertyChanged(6);
                Intrinsics.checkNotNull(config);
                return config;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LogViewerActivity$saveLog$2(Object obj, Object obj2, Object obj3, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.$outputFile = obj;
        this.$exception = obj2;
        this.this$0 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogViewerActivity$saveLog$2(HashSet hashSet, TunnelListFragment tunnelListFragment, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = 3;
        this.$exception = hashSet;
        this.this$0 = tunnelListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogViewerActivity$saveLog$2(Ref$ObjectRef ref$ObjectRef, LogViewerActivity logViewerActivity, Ref$ObjectRef ref$ObjectRef2, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = 0;
        this.$outputFile = ref$ObjectRef;
        this.this$0 = logViewerActivity;
        this.$exception = ref$ObjectRef2;
    }
}
