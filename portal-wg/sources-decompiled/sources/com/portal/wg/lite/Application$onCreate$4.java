package com.portal.wg.lite;

import android.R;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.os.Environment;
import android.service.quicksettings.TileService;
import android.util.Log;
import android.widget.Toast;
import androidx.activity.result.ActivityResultRegistry$2;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.MenuHostHelper;
import androidx.datastore.core.SingleProcessDataStore$data$1;
import androidx.datastore.core.SingleProcessDataStore$readAndInit$api$1;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.emoji2.text.MetadataRepo;
import androidx.fragment.app.FragmentKt;
import com.google.android.material.snackbar.Snackbar;
import com.portal.wg.lite.activity.BaseActivity;
import com.portal.wg.lite.activity.TunnelToggleActivity;
import com.portal.wg.lite.backend.AwgQuickBackend;
import com.portal.wg.lite.backend.Backend;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.config.Config;
import com.portal.wg.lite.databinding.Keyed;
import com.portal.wg.lite.databinding.ObservableKeyedArrayList;
import com.portal.wg.lite.databinding.ObservableSortedKeyedArrayList;
import com.portal.wg.lite.databinding.TunnelEditorFragmentBinding;
import com.portal.wg.lite.databinding.TunnelListFragmentBinding;
import com.portal.wg.lite.fragment.TunnelEditorFragment;
import com.portal.wg.lite.fragment.TunnelListFragment;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.model.TunnelManager;
import com.portal.wg.lite.model.TunnelManager$create$2;
import com.portal.wg.lite.model.TunnelManager$delete$2;
import com.portal.wg.lite.model.TunnelManager$setTunnelName$2;
import com.portal.wg.lite.preference.KernelModuleEnablerPreference;
import com.portal.wg.lite.preference.VersionPreference;
import com.portal.wg.lite.preference.ZipExporterPreference;
import com.portal.wg.lite.service.UpdateDownloadService;
import com.portal.wg.lite.util.ErrorMessages;
import com.portal.wg.lite.util.NetworkState;
import com.portal.wg.lite.util.UpdateProgress;
import com.portal.wg.lite.util.UserKnobs;
import com.portal.wg.lite.viewmodel.ConfigProxy;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.BufferedChannelKt;
import kotlinx.coroutines.channels.ChannelSegment;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Application$onCreate$4 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public Object L$0;
    public int label;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Application$onCreate$4(Preferences$Key preferences$Key, int i, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = 13;
        this.this$0 = preferences$Key;
        this.label = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new Application$onCreate$4((Application) this.this$0, continuation, 0);
            case 1:
                Application$onCreate$4 application$onCreate$4 = new Application$onCreate$4((List) this.this$0, continuation, 1);
                application$onCreate$4.L$0 = obj;
                return application$onCreate$4;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return new Application$onCreate$4((MetadataRepo) this.this$0, continuation, 2);
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return new Application$onCreate$4((Function2) this.L$0, this.this$0, continuation, 3);
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return new Application$onCreate$4((String) this.L$0, (BaseActivity) this.this$0, continuation, 4);
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return new Application$onCreate$4((ObservableTunnel) this.L$0, (TunnelToggleActivity) this.this$0, continuation, 5);
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return new Application$onCreate$4((TunnelEditorFragment) this.this$0, continuation, 6);
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                return new Application$onCreate$4((TunnelListFragment) this.this$0, continuation, 7);
            case 8:
                return new Application$onCreate$4((String) this.L$0, (ObservableTunnel) this.this$0, continuation, 8);
            case 9:
                return new Application$onCreate$4((Tunnel.State) this.L$0, (ObservableTunnel) this.this$0, continuation, 9);
            case 10:
                return new Application$onCreate$4((TunnelManager) this.L$0, (ObservableTunnel) this.this$0, continuation, 10);
            case 11:
                return new Application$onCreate$4((KernelModuleEnablerPreference) this.this$0, continuation, 11);
            case 12:
                Application$onCreate$4 application$onCreate$42 = new Application$onCreate$4((KernelModuleEnablerPreference) this.this$0, continuation, 12);
                application$onCreate$42.L$0 = obj;
                return application$onCreate$42;
            case 13:
                Application$onCreate$4 application$onCreate$43 = new Application$onCreate$4((Preferences$Key) this.this$0, this.label, continuation);
                application$onCreate$43.L$0 = obj;
                return application$onCreate$43;
            case 14:
                return new Application$onCreate$4((ZipExporterPreference) this.this$0, continuation, 14);
            case 15:
                return new Application$onCreate$4((UpdateDownloadService) this.L$0, this.label, (String) this.this$0, continuation);
            case 16:
                return new Application$onCreate$4((MenuHostHelper) this.L$0, (String) this.this$0, continuation, 16);
            default:
                return new Application$onCreate$4((String) this.L$0, (Config) this.this$0, continuation, 17);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return ((Application$onCreate$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((Application$onCreate$4) create((SingleProcessDataStore$readAndInit$api$1) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return ((Application$onCreate$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return ((Application$onCreate$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return ((Application$onCreate$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return ((Application$onCreate$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((Application$onCreate$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((Application$onCreate$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 8:
                return ((Application$onCreate$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 9:
                return ((Application$onCreate$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 10:
                return ((Application$onCreate$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 11:
                return ((Application$onCreate$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 12:
                return ((Application$onCreate$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 13:
                Application$onCreate$4 application$onCreate$4 = (Application$onCreate$4) create((MutablePreferences) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                application$onCreate$4.invokeSuspend(unit);
                return unit;
            case 14:
                return ((Application$onCreate$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 15:
                Application$onCreate$4 application$onCreate$42 = (Application$onCreate$4) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit2 = Unit.INSTANCE;
                application$onCreate$42.invokeSuspend(unit2);
                return unit2;
            case 16:
                return ((Application$onCreate$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((Application$onCreate$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x0226, code lost:
    
        if (r2 == r10) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01ed, code lost:
    
        if (r2 == r10) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0213, code lost:
    
        if (r2 == r10) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x062a, code lost:
    
        if (r2.invoke(r0, r23) != r10) goto L346;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0089, code lost:
    
        if (r2 == r10) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x012a, code lost:
    
        if (r0 == r10) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0270, code lost:
    
        if (kotlinx.coroutines.AwaitKt.withContext(r0, r2, r23) != r10) goto L122;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:285:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x064d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:299:0x062a -> B:248:0x062e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object access$determineBackend;
        Application application;
        AtomicInteger atomicInteger;
        Object obj2;
        SingleProcessDataStore$data$1 singleProcessDataStore$data$1;
        Object obj3;
        Job job;
        BufferedChannel bufferedChannel;
        Throwable th;
        BufferedChannel bufferedChannel2;
        SingleProcessDataStore$data$1 singleProcessDataStore$data$12;
        CancellableContinuationImpl cancellableContinuationImpl;
        Function1 function1;
        ChannelSegment channelSegment;
        Object awaitInternal;
        Object stateAsync;
        TunnelEditorFragment tunnelEditorFragment;
        Object configAsync;
        TunnelListFragmentBinding tunnelListFragmentBinding;
        Object awaitInternal2;
        Object withContext;
        Object tunnelState;
        KernelModuleEnablerPreference kernelModuleEnablerPreference;
        Object backend;
        Object awaitInternal3;
        Object awaitInternal4;
        Object withContext2;
        ZipExporterPreference zipExporterPreference;
        Object awaitInternal5;
        Object withContext3;
        int i = this.$r8$classId;
        KernelModuleEnablerPreference.State state = KernelModuleEnablerPreference.State.ENABLED;
        KernelModuleEnablerPreference.State state2 = KernelModuleEnablerPreference.State.DISABLED;
        int i2 = 0;
        Keyed keyed = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Object obj4 = this.this$0;
        boolean z = true;
        boolean z2 = true;
        switch (i) {
            case 0:
                Application application2 = (Application) obj4;
                int i3 = this.label;
                try {
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 == 2) {
                                ResultKt.throwOnFailure(obj);
                                return unit;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Application application3 = (Application) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        application = application3;
                        access$determineBackend = obj;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        this.L$0 = application2;
                        this.label = 1;
                        access$determineBackend = Application.access$determineBackend(application2, this);
                        if (access$determineBackend != coroutineSingletons) {
                            application = application2;
                        } else {
                            return coroutineSingletons;
                        }
                    }
                    application.backend = (Backend) access$determineBackend;
                    CompletableDeferredImpl completableDeferredImpl = application2.futureBackend;
                    Backend backend2 = application2.backend;
                    Intrinsics.checkNotNull(backend2);
                    completableDeferredImpl.makeCompleting$kotlinx_coroutines_core(backend2);
                    NetworkState networkState = application2.networkState;
                    if (networkState != null) {
                        this.L$0 = null;
                        this.label = 2;
                        if (networkState.bindNetworkListener(this) != coroutineSingletons) {
                            return unit;
                        }
                        return coroutineSingletons;
                    }
                    Intrinsics.throwUninitializedPropertyAccessException("networkState");
                    throw null;
                } catch (Throwable th2) {
                    Log.e("AmneziaWG/Application", Log.getStackTraceString(th2));
                    return unit;
                }
            case 1:
                int i4 = this.label;
                if (i4 != 0) {
                    if (i4 == 1) {
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SingleProcessDataStore$readAndInit$api$1 singleProcessDataStore$readAndInit$api$1 = (SingleProcessDataStore$readAndInit$api$1) this.L$0;
                this.label = 1;
                if (FragmentKt.access$runMigrations((List) obj4, singleProcessDataStore$readAndInit$api$1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return unit;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                MetadataRepo metadataRepo = (MetadataRepo) obj4;
                AtomicInteger atomicInteger2 = (AtomicInteger) metadataRepo.mTypeface;
                int i5 = this.label;
                if (i5 != 0) {
                    if (i5 != 1) {
                        if (i5 == 2) {
                            ResultKt.throwOnFailure(obj);
                            atomicInteger = atomicInteger2;
                            if (atomicInteger.decrementAndGet() == 0) {
                                return unit;
                            }
                            atomicInteger2 = atomicInteger;
                            z = true;
                            job = (Job) ((CoroutineScope) metadataRepo.mMetadataList).getCoroutineContext().get(Job.Key.$$INSTANCE);
                            if (job == null && !job.isActive()) {
                                throw job.getCancellationException();
                            }
                            SingleProcessDataStore$data$1 singleProcessDataStore$data$13 = (SingleProcessDataStore$data$1) metadataRepo.mEmojiCharArray;
                            bufferedChannel = (BufferedChannel) metadataRepo.mRootNode;
                            this.L$0 = singleProcessDataStore$data$13;
                            this.label = z ? 1 : 0;
                            bufferedChannel.getClass();
                            AtomicLongFieldUpdater atomicLongFieldUpdater = BufferedChannel.receivers$FU;
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = BufferedChannel.receiveSegment$FU;
                            ChannelSegment channelSegment2 = (ChannelSegment) atomicReferenceFieldUpdater.get(bufferedChannel);
                            while (!bufferedChannel.isClosed(BufferedChannel.sendersAndCloseStatus$FU.get(bufferedChannel), z)) {
                                long andIncrement = atomicLongFieldUpdater.getAndIncrement(bufferedChannel);
                                long j = BufferedChannelKt.SEGMENT_SIZE;
                                BufferedChannel bufferedChannel3 = bufferedChannel;
                                long j2 = andIncrement / j;
                                int i6 = (int) (andIncrement % j);
                                if (channelSegment2.id != j2) {
                                    bufferedChannel2 = bufferedChannel3;
                                    ChannelSegment findSegmentReceive = bufferedChannel2.findSegmentReceive(j2, channelSegment2);
                                    if (findSegmentReceive == null) {
                                        bufferedChannel = bufferedChannel2;
                                        z = true;
                                    } else {
                                        channelSegment2 = findSegmentReceive;
                                    }
                                } else {
                                    bufferedChannel2 = bufferedChannel3;
                                }
                                ChannelSegment channelSegment3 = channelSegment2;
                                bufferedChannel = bufferedChannel2;
                                Object updateCellReceive = bufferedChannel.updateCellReceive(channelSegment3, i6, andIncrement, null);
                                SafeFlow safeFlow = BufferedChannelKt.SUSPEND;
                                if (updateCellReceive != safeFlow) {
                                    SafeFlow safeFlow2 = BufferedChannelKt.FAILED;
                                    if (updateCellReceive == safeFlow2) {
                                        if (andIncrement < bufferedChannel.getSendersCounter$kotlinx_coroutines_core()) {
                                            channelSegment3.cleanPrev();
                                        }
                                        channelSegment2 = channelSegment3;
                                        z = true;
                                    } else {
                                        atomicInteger = atomicInteger2;
                                        if (updateCellReceive == BufferedChannelKt.SUSPEND_NO_WAITER) {
                                            CancellableContinuationImpl orCreateCancellableContinuation = AwaitKt.getOrCreateCancellableContinuation(ResultKt.intercepted(this));
                                            try {
                                                Object updateCellReceive2 = bufferedChannel.updateCellReceive(channelSegment3, i6, andIncrement, orCreateCancellableContinuation);
                                                cancellableContinuationImpl = orCreateCancellableContinuation;
                                                if (updateCellReceive2 == safeFlow) {
                                                    try {
                                                        cancellableContinuationImpl.invokeOnCancellation(channelSegment3, i6);
                                                        singleProcessDataStore$data$12 = singleProcessDataStore$data$13;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        cancellableContinuationImpl.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
                                                        throw th;
                                                    }
                                                } else {
                                                    if (updateCellReceive2 == safeFlow2) {
                                                        if (andIncrement < bufferedChannel.getSendersCounter$kotlinx_coroutines_core()) {
                                                            channelSegment3.cleanPrev();
                                                        }
                                                        ChannelSegment channelSegment4 = (ChannelSegment) atomicReferenceFieldUpdater.get(bufferedChannel);
                                                        while (!bufferedChannel.isClosed(BufferedChannel.sendersAndCloseStatus$FU.get(bufferedChannel), true)) {
                                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(bufferedChannel);
                                                            long j3 = BufferedChannelKt.SEGMENT_SIZE;
                                                            singleProcessDataStore$data$12 = singleProcessDataStore$data$13;
                                                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                                                            long j4 = andIncrement2 / j3;
                                                            int i7 = (int) (andIncrement2 % j3);
                                                            CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                                                            if (channelSegment4.id != j4) {
                                                                ChannelSegment findSegmentReceive2 = bufferedChannel.findSegmentReceive(j4, channelSegment4);
                                                                if (findSegmentReceive2 == null) {
                                                                    atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                                    singleProcessDataStore$data$13 = singleProcessDataStore$data$12;
                                                                    cancellableContinuationImpl = cancellableContinuationImpl2;
                                                                } else {
                                                                    channelSegment = findSegmentReceive2;
                                                                }
                                                            } else {
                                                                channelSegment = channelSegment4;
                                                            }
                                                            updateCellReceive2 = bufferedChannel.updateCellReceive(channelSegment, i7, andIncrement2, cancellableContinuationImpl2);
                                                            ChannelSegment channelSegment5 = channelSegment;
                                                            cancellableContinuationImpl = cancellableContinuationImpl2;
                                                            if (updateCellReceive2 == BufferedChannelKt.SUSPEND) {
                                                                cancellableContinuationImpl.invokeOnCancellation(channelSegment5, i7);
                                                            } else if (updateCellReceive2 == BufferedChannelKt.FAILED) {
                                                                if (andIncrement2 < bufferedChannel.getSendersCounter$kotlinx_coroutines_core()) {
                                                                    channelSegment5.cleanPrev();
                                                                }
                                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                                channelSegment4 = channelSegment5;
                                                                singleProcessDataStore$data$13 = singleProcessDataStore$data$12;
                                                            } else if (updateCellReceive2 != BufferedChannelKt.SUSPEND_NO_WAITER) {
                                                                channelSegment5.cleanPrev();
                                                                function1 = null;
                                                            } else {
                                                                throw new IllegalStateException("unexpected");
                                                            }
                                                        }
                                                        Throwable th4 = (Throwable) BufferedChannel._closeCause$FU.get(bufferedChannel);
                                                        if (th4 == null) {
                                                            th4 = new NoSuchElementException("Channel was closed");
                                                        }
                                                        cancellableContinuationImpl.resumeWith(ResultKt.createFailure(th4));
                                                        singleProcessDataStore$data$12 = singleProcessDataStore$data$13;
                                                    } else {
                                                        singleProcessDataStore$data$12 = singleProcessDataStore$data$13;
                                                        channelSegment3.cleanPrev();
                                                        function1 = null;
                                                    }
                                                    cancellableContinuationImpl.resume(updateCellReceive2, function1);
                                                }
                                                obj3 = cancellableContinuationImpl.getResult();
                                            } catch (Throwable th5) {
                                                th = th5;
                                                cancellableContinuationImpl = orCreateCancellableContinuation;
                                            }
                                        } else {
                                            singleProcessDataStore$data$12 = singleProcessDataStore$data$13;
                                            channelSegment3.cleanPrev();
                                            obj3 = updateCellReceive;
                                        }
                                        if (obj3 != coroutineSingletons) {
                                            singleProcessDataStore$data$1 = singleProcessDataStore$data$12;
                                            obj2 = null;
                                            this.L$0 = obj2;
                                            this.label = 2;
                                            break;
                                        }
                                        return coroutineSingletons;
                                    }
                                } else {
                                    throw new IllegalStateException("unexpected");
                                }
                            }
                            th = (Throwable) BufferedChannel._closeCause$FU.get(bufferedChannel);
                            if (th == null) {
                                th = new NoSuchElementException("Channel was closed");
                            }
                            int i8 = StackTraceRecoveryKt.$r8$clinit;
                            throw th;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    singleProcessDataStore$data$1 = (SingleProcessDataStore$data$1) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    atomicInteger = atomicInteger2;
                    obj2 = null;
                    obj3 = obj;
                    this.L$0 = obj2;
                    this.label = 2;
                } else {
                    ResultKt.throwOnFailure(obj);
                    if (atomicInteger2.get() <= 0) {
                        throw new IllegalStateException("Check failed.");
                    }
                    job = (Job) ((CoroutineScope) metadataRepo.mMetadataList).getCoroutineContext().get(Job.Key.$$INSTANCE);
                    if (job == null) {
                    }
                    SingleProcessDataStore$data$1 singleProcessDataStore$data$132 = (SingleProcessDataStore$data$1) metadataRepo.mEmojiCharArray;
                    bufferedChannel = (BufferedChannel) metadataRepo.mRootNode;
                    this.L$0 = singleProcessDataStore$data$132;
                    this.label = z ? 1 : 0;
                    bufferedChannel.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = BufferedChannel.receivers$FU;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = BufferedChannel.receiveSegment$FU;
                    ChannelSegment channelSegment22 = (ChannelSegment) atomicReferenceFieldUpdater2.get(bufferedChannel);
                    while (!bufferedChannel.isClosed(BufferedChannel.sendersAndCloseStatus$FU.get(bufferedChannel), z)) {
                    }
                    th = (Throwable) BufferedChannel._closeCause$FU.get(bufferedChannel);
                    if (th == null) {
                    }
                    int i82 = StackTraceRecoveryKt.$r8$clinit;
                    throw th;
                }
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                int i9 = this.label;
                if (i9 != 0) {
                    if (i9 == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Function2 function2 = (Function2) this.L$0;
                this.label = 1;
                Object invoke = function2.invoke(obj4, this);
                if (invoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return invoke;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                BaseActivity baseActivity = (BaseActivity) obj4;
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 == 1) {
                        ResultKt.throwOnFailure(obj);
                        awaitInternal = obj;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    String str = Application.USER_AGENT;
                    TunnelManager tunnelManager = ResultKt.getTunnelManager();
                    this.label = 1;
                    awaitInternal = tunnelManager.tunnels.awaitInternal(this);
                    if (awaitInternal == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                ObservableSortedKeyedArrayList observableSortedKeyedArrayList = (ObservableSortedKeyedArrayList) awaitInternal;
                int indexOfKey = observableSortedKeyedArrayList.indexOfKey((String) this.L$0);
                if (indexOfKey >= 0) {
                    keyed = (Keyed) observableSortedKeyedArrayList.get(indexOfKey);
                }
                ObservableTunnel observableTunnel = (ObservableTunnel) keyed;
                if (observableTunnel == null) {
                    baseActivity.created = true;
                }
                baseActivity.setSelectedTunnel(observableTunnel);
                baseActivity.created = true;
                return unit;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                TunnelToggleActivity tunnelToggleActivity = (TunnelToggleActivity) obj4;
                int i11 = this.label;
                try {
                    if (i11 != 0) {
                        if (i11 == 1) {
                            ResultKt.throwOnFailure(obj);
                            stateAsync = obj;
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        ObservableTunnel observableTunnel2 = (ObservableTunnel) this.L$0;
                        Tunnel.State state3 = Tunnel.State.TOGGLE;
                        this.label = 1;
                        stateAsync = observableTunnel2.setStateAsync(state3, this);
                        if (stateAsync == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    TileService.requestListeningState(tunnelToggleActivity, new ComponentName(tunnelToggleActivity, (Class<?>) QuickTileService.class));
                    tunnelToggleActivity.finishAffinity();
                    return unit;
                } catch (Throwable th6) {
                    TileService.requestListeningState(tunnelToggleActivity, new ComponentName(tunnelToggleActivity, (Class<?>) QuickTileService.class));
                    String string = tunnelToggleActivity.getString(R.string.toggle_error, ErrorMessages.get(th6));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    Log.e("AmneziaWG/TunnelToggleActivity", string, th6);
                    Toast.makeText(tunnelToggleActivity, string, 1).show();
                    tunnelToggleActivity.finishAffinity();
                    return unit;
                }
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                int i12 = this.label;
                try {
                    if (i12 != 0) {
                        if (i12 == 1) {
                            tunnelEditorFragment = (TunnelEditorFragment) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            configAsync = obj;
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        tunnelEditorFragment = (TunnelEditorFragment) obj4;
                        ObservableTunnel observableTunnel3 = tunnelEditorFragment.tunnel;
                        Intrinsics.checkNotNull(observableTunnel3);
                        this.L$0 = tunnelEditorFragment;
                        this.label = 1;
                        configAsync = observableTunnel3.getConfigAsync(this);
                        if (configAsync == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    Config config = (Config) configAsync;
                    TunnelEditorFragmentBinding tunnelEditorFragmentBinding = tunnelEditorFragment.binding;
                    if (tunnelEditorFragmentBinding != null) {
                        tunnelEditorFragmentBinding.setConfig(new ConfigProxy(config));
                        return unit;
                    }
                    return unit;
                } catch (Throwable unused) {
                    return unit;
                }
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                int i13 = this.label;
                if (i13 != 0) {
                    if (i13 == 1) {
                        tunnelListFragmentBinding = (TunnelListFragmentBinding) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        awaitInternal2 = obj;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    tunnelListFragmentBinding = ((TunnelListFragment) obj4).binding;
                    Intrinsics.checkNotNull(tunnelListFragmentBinding);
                    String str2 = Application.USER_AGENT;
                    TunnelManager tunnelManager2 = ResultKt.getTunnelManager();
                    this.L$0 = tunnelListFragmentBinding;
                    this.label = 1;
                    awaitInternal2 = tunnelManager2.tunnels.awaitInternal(this);
                    if (awaitInternal2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                tunnelListFragmentBinding.setTunnels((ObservableKeyedArrayList) awaitInternal2);
                return unit;
            case 8:
                String str3 = (String) this.L$0;
                ObservableTunnel observableTunnel4 = (ObservableTunnel) obj4;
                int i14 = this.label;
                if (i14 != 0) {
                    if (i14 == 1) {
                        ResultKt.throwOnFailure(obj);
                        withContext = obj;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    if (!Intrinsics.areEqual(str3, observableTunnel4.name)) {
                        TunnelManager tunnelManager3 = observableTunnel4.manager;
                        this.label = 1;
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        withContext = AwaitKt.withContext(MainDispatcherLoader.dispatcher.immediate, new TunnelManager$setTunnelName$2(observableTunnel4, tunnelManager3, str3, null), this);
                        if (withContext == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        return observableTunnel4.name;
                    }
                }
                return (String) withContext;
            case 9:
                int i15 = this.label;
                if (i15 != 0) {
                    if (i15 == 1) {
                        ResultKt.throwOnFailure(obj);
                        tunnelState = obj;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    Tunnel.State state4 = (Tunnel.State) this.L$0;
                    ObservableTunnel observableTunnel5 = (ObservableTunnel) obj4;
                    Tunnel.State state5 = observableTunnel5.state;
                    if (state4 != state5) {
                        TunnelManager tunnelManager4 = observableTunnel5.manager;
                        this.label = 1;
                        tunnelState = tunnelManager4.setTunnelState(observableTunnel5, state4, this);
                        if (tunnelState == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        return state5;
                    }
                }
                return (Tunnel.State) tunnelState;
            case 10:
                int i16 = this.label;
                if (i16 != 0) {
                    if (i16 == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                TunnelManager tunnelManager5 = (TunnelManager) this.L$0;
                ObservableTunnel observableTunnel6 = (ObservableTunnel) obj4;
                Intrinsics.checkNotNull(observableTunnel6);
                this.label = 1;
                Object tunnelState2 = tunnelManager5.setTunnelState(observableTunnel6, Tunnel.State.UP, this);
                if (tunnelState2 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return tunnelState2;
            case 11:
                int i17 = this.label;
                if (i17 != 0) {
                    if (i17 == 1) {
                        kernelModuleEnablerPreference = (KernelModuleEnablerPreference) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        backend = obj;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    kernelModuleEnablerPreference = (KernelModuleEnablerPreference) obj4;
                    String str4 = Application.USER_AGENT;
                    this.L$0 = kernelModuleEnablerPreference;
                    this.label = 1;
                    backend = ResultKt.getBackend(this);
                    if (backend == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                if (!(backend instanceof AwgQuickBackend)) {
                    state = state2;
                }
                KernelModuleEnablerPreference.access$setState(kernelModuleEnablerPreference, state);
                return unit;
            case 12:
                KernelModuleEnablerPreference kernelModuleEnablerPreference2 = (KernelModuleEnablerPreference) obj4;
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                int i18 = this.label;
                int i19 = 12;
                try {
                    if (i18 != 0) {
                        if (i18 != 1 && i18 != 2) {
                            if (i18 != 3) {
                                if (i18 != 4) {
                                    if (i18 != 5) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.throwOnFailure(obj);
                                    throw new RuntimeException();
                                }
                                ResultKt.throwOnFailure(obj);
                                DefaultIoScheduler defaultIoScheduler = Dispatchers.IO;
                                VersionPreference.AnonymousClass1.C00011 c00011 = new VersionPreference.AnonymousClass1.C00011(kernelModuleEnablerPreference2, objArr4 == true ? 1 : 0, z ? 1 : 0);
                                this.L$0 = null;
                                this.label = 5;
                                break;
                            } else {
                                ResultKt.throwOnFailure(obj);
                                awaitInternal3 = obj;
                                ObservableSortedKeyedArrayList observableSortedKeyedArrayList2 = (ObservableSortedKeyedArrayList) awaitInternal3;
                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(observableSortedKeyedArrayList2));
                                Iterator it = observableSortedKeyedArrayList2.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(AwaitKt.async$default(coroutineScope, new JobImpl(), new TunnelManager$delete$2.AnonymousClass1((ObservableTunnel) it.next(), objArr3 == true ? 1 : 0, i19)));
                                }
                                this.L$0 = null;
                                this.label = 4;
                                if (AwaitKt.awaitAll(arrayList, this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                DefaultIoScheduler defaultIoScheduler2 = Dispatchers.IO;
                                VersionPreference.AnonymousClass1.C00011 c000112 = new VersionPreference.AnonymousClass1.C00011(kernelModuleEnablerPreference2, objArr4 == true ? 1 : 0, z ? 1 : 0);
                                this.L$0 = null;
                                this.label = 5;
                            }
                        } else {
                            ResultKt.throwOnFailure(obj);
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        KernelModuleEnablerPreference.State state6 = kernelModuleEnablerPreference2.state;
                        if (state6 == state2) {
                            KernelModuleEnablerPreference.access$setState(kernelModuleEnablerPreference2, KernelModuleEnablerPreference.State.ENABLING);
                            Preferences$Key preferences$Key = UserKnobs.ENABLE_KERNEL_MODULE;
                            Boolean bool = Boolean.TRUE;
                            this.L$0 = coroutineScope;
                            this.label = 1;
                            String str5 = Application.USER_AGENT;
                            Object edit = FragmentKt.edit(ResultKt.getPreferencesDataStore(), new Application$onCreate$2(bool, objArr2 == true ? 1 : 0, i19), this);
                            if (edit != coroutineSingletons) {
                                edit = unit;
                                break;
                            }
                        } else if (state6 == state) {
                            KernelModuleEnablerPreference.access$setState(kernelModuleEnablerPreference2, KernelModuleEnablerPreference.State.DISABLING);
                            Preferences$Key preferences$Key2 = UserKnobs.ENABLE_KERNEL_MODULE;
                            Boolean bool2 = Boolean.FALSE;
                            this.L$0 = coroutineScope;
                            this.label = 2;
                            String str6 = Application.USER_AGENT;
                            Object edit2 = FragmentKt.edit(ResultKt.getPreferencesDataStore(), new Application$onCreate$2(bool2, objArr == true ? 1 : 0, i19), this);
                            if (edit2 != coroutineSingletons) {
                                edit2 = unit;
                                break;
                            }
                        }
                        throw new RuntimeException();
                    }
                    String str7 = Application.USER_AGENT;
                    TunnelManager tunnelManager6 = ResultKt.getTunnelManager();
                    this.L$0 = coroutineScope;
                    this.label = 3;
                    awaitInternal3 = tunnelManager6.tunnels.awaitInternal(this);
                    break;
                } catch (Throwable th7) {
                    Log.e("AmneziaWG/KernelModuleEnablerPreference", Log.getStackTraceString(th7));
                    return unit;
                }
                break;
            case 13:
                MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
                ResultKt.throwOnFailure(obj);
                mutablePreferences.set((Preferences$Key) obj4, new Integer(this.label));
                return unit;
            case 14:
                ZipExporterPreference zipExporterPreference2 = (ZipExporterPreference) obj4;
                int i20 = this.label;
                try {
                    if (i20 != 0) {
                        if (i20 != 1) {
                            if (i20 == 2) {
                                ZipExporterPreference zipExporterPreference3 = (ZipExporterPreference) this.L$0;
                                ResultKt.throwOnFailure(obj);
                                zipExporterPreference = zipExporterPreference3;
                                withContext2 = obj;
                                zipExporterPreference.exportedFilePath = (String) withContext2;
                                zipExporterPreference2.notifyChanged();
                                return unit;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        awaitInternal4 = obj;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        String str8 = Application.USER_AGENT;
                        TunnelManager tunnelManager7 = ResultKt.getTunnelManager();
                        this.label = 1;
                        awaitInternal4 = tunnelManager7.tunnels.awaitInternal(this);
                        break;
                    }
                    ObservableSortedKeyedArrayList observableSortedKeyedArrayList3 = (ObservableSortedKeyedArrayList) awaitInternal4;
                    DefaultIoScheduler defaultIoScheduler3 = Dispatchers.IO;
                    TunnelManager$create$2 tunnelManager$create$2 = new TunnelManager$create$2((Object) observableSortedKeyedArrayList3, (Object) zipExporterPreference2, (Continuation) (objArr5 == true ? 1 : 0), 7);
                    this.L$0 = zipExporterPreference2;
                    this.label = 2;
                    withContext2 = AwaitKt.withContext(defaultIoScheduler3, tunnelManager$create$2, this);
                    if (withContext2 != coroutineSingletons) {
                        zipExporterPreference = zipExporterPreference2;
                        zipExporterPreference.exportedFilePath = (String) withContext2;
                        zipExporterPreference2.notifyChanged();
                        return unit;
                    }
                    return coroutineSingletons;
                } catch (Throwable th8) {
                    String string2 = zipExporterPreference2.mContext.getString(R.string.zip_export_error, ErrorMessages.get(th8));
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    Log.e("AmneziaWG/ZipExporterPreference", string2, th8);
                    Snackbar.make(ResultKt.getActivity(zipExporterPreference2).findViewById(R.id.content), string2, 0).show();
                    zipExporterPreference2.setEnabled(true);
                    return unit;
                }
            case 15:
                ResultKt.throwOnFailure(obj);
                UpdateDownloadService updateDownloadService = (UpdateDownloadService) this.L$0;
                int i21 = UpdateDownloadService.$r8$clinit;
                NotificationManager nm = updateDownloadService.getNm();
                int i22 = this.label;
                String str9 = (String) obj4;
                if (i22 >= 0) {
                    z2 = false;
                }
                nm.notify(9003, updateDownloadService.buildNotification(i22, str9, z2));
                StateFlowImpl stateFlowImpl = UpdateProgress._state;
                if (i22 >= 0) {
                    i2 = i22;
                }
                UpdateProgress._state.setValue(new UpdateProgress.State.Downloading(str9, i2));
                return unit;
            case 16:
                MenuHostHelper menuHostHelper = (MenuHostHelper) this.L$0;
                int i23 = this.label;
                Continuation continuation = null;
                if (i23 != 0) {
                    if (i23 != 1) {
                        if (i23 == 2) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    awaitInternal5 = obj;
                } else {
                    ResultKt.throwOnFailure(obj);
                    if (ContextCompat.checkSelfPermission((AppCompatActivity) menuHostHelper.mOnInvalidateMenuCallback, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        ActivityResultRegistry$2 activityResultRegistry$2 = (ActivityResultRegistry$2) menuHostHelper.mMenuProviders;
                        if (activityResultRegistry$2 != null) {
                            activityResultRegistry$2.launch("android.permission.WRITE_EXTERNAL_STORAGE");
                            CompletableDeferredImpl completableDeferredImpl2 = (CompletableDeferredImpl) menuHostHelper.mProviderToLifecycleContainers;
                            if (completableDeferredImpl2 != null) {
                                this.label = 1;
                                awaitInternal5 = completableDeferredImpl2.awaitInternal(this);
                                break;
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("futureGrant");
                                throw null;
                            }
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("activityResult");
                            throw null;
                        }
                    }
                    File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                    DefaultIoScheduler defaultIoScheduler4 = Dispatchers.IO;
                    TunnelManager$create$2.AnonymousClass1 anonymousClass1 = new TunnelManager$create$2.AnonymousClass1(externalStoragePublicDirectory, (String) obj4, menuHostHelper, continuation, 6);
                    this.label = 2;
                    withContext3 = AwaitKt.withContext(defaultIoScheduler4, anonymousClass1, this);
                    if (withContext3 != coroutineSingletons) {
                        return withContext3;
                    }
                    return coroutineSingletons;
                }
                if (!((Boolean) awaitInternal5).booleanValue()) {
                    menuHostHelper.mProviderToLifecycleContainers = AwaitKt.CompletableDeferred$default();
                    return null;
                }
                File externalStoragePublicDirectory2 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                DefaultIoScheduler defaultIoScheduler42 = Dispatchers.IO;
                TunnelManager$create$2.AnonymousClass1 anonymousClass12 = new TunnelManager$create$2.AnonymousClass1(externalStoragePublicDirectory2, (String) obj4, menuHostHelper, continuation, 6);
                this.label = 2;
                withContext3 = AwaitKt.withContext(defaultIoScheduler42, anonymousClass12, this);
                if (withContext3 != coroutineSingletons) {
                }
                return coroutineSingletons;
            default:
                int i24 = this.label;
                if (i24 != 0) {
                    if (i24 == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String str10 = Application.USER_AGENT;
                this.label = 1;
                Object create = ResultKt.getTunnelManager().create((String) this.L$0, (Config) obj4, this);
                if (create == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return create;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Application$onCreate$4(UpdateDownloadService updateDownloadService, int i, String str, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = 15;
        this.L$0 = updateDownloadService;
        this.label = i;
        this.this$0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Application$onCreate$4(Object obj, Object obj2, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.L$0 = obj;
        this.this$0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Application$onCreate$4(Object obj, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.this$0 = obj;
    }
}
