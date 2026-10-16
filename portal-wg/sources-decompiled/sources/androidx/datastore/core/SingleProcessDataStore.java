package androidx.datastore.core;

import androidx.collection.internal.Lock;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.PreferencesSerializer;
import androidx.emoji2.text.MetadataRepo;
import com.portal.wg.lite.Application$onCreate$4;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class SingleProcessDataStore implements DataStore {
    public static final LinkedHashSet activeFiles = new LinkedHashSet();
    public static final Object activeFilesLock = new Object();
    public final MetadataRepo actor;
    public final Lock corruptionHandler;
    public final SafeFlow data;
    public List initTasks;
    public final SingleProcessDataStore$file$2 produceFile;
    public final String SCRATCH_SUFFIX = ".tmp";
    public final SynchronizedLazyImpl file$delegate = new SynchronizedLazyImpl(new SingleProcessDataStore$file$2(0, this));
    public final StateFlowImpl downstreamFlow = new StateFlowImpl(UnInitialized.INSTANCE);

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class Message {

        /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
        /* loaded from: classes.dex */
        public final class Read extends Message {
            public final State lastState;

            public Read(State state) {
                this.lastState = state;
            }
        }

        /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
        /* loaded from: classes.dex */
        public final class Update extends Message {
            public final CompletableDeferredImpl ack;
            public final CoroutineContext callerContext;
            public final State lastState;
            public final SuspendLambda transform;

            /* JADX WARN: Multi-variable type inference failed */
            public Update(Function2 function2, CompletableDeferredImpl completableDeferredImpl, State state, CoroutineContext callerContext) {
                Intrinsics.checkNotNullParameter(callerContext, "callerContext");
                this.transform = (SuspendLambda) function2;
                this.ack = completableDeferredImpl;
                this.lastState = state;
                this.callerContext = callerContext;
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class UncloseableOutputStream extends OutputStream {
        public final FileOutputStream fileOutputStream;

        public UncloseableOutputStream(FileOutputStream fileOutputStream) {
            this.fileOutputStream = fileOutputStream;
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public final void flush() {
            this.fileOutputStream.flush();
        }

        @Override // java.io.OutputStream
        public final void write(int i) {
            this.fileOutputStream.write(i);
        }

        @Override // java.io.OutputStream
        public final void write(byte[] b) {
            Intrinsics.checkNotNullParameter(b, "b");
            this.fileOutputStream.write(b);
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bytes, int i, int i2) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            this.fileOutputStream.write(bytes, i, i2);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    public SingleProcessDataStore(SingleProcessDataStore$file$2 singleProcessDataStore$file$2, List list, Lock lock, CoroutineScope coroutineScope) {
        this.produceFile = singleProcessDataStore$file$2;
        this.corruptionHandler = lock;
        Continuation continuation = null;
        this.data = new SafeFlow(0, new SingleProcessDataStore$data$1(this, continuation, 0));
        this.initTasks = CollectionsKt.toList(list);
        this.actor = new MetadataRepo(coroutineScope, new SingleProcessDataStore$actor$1(0, this), new SingleProcessDataStore$data$1(this, continuation, 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a0, code lost:
    
        if (r8 != r5) goto L91;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0023 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x004c  */
    /* JADX WARN: Type inference failed for: r1v10, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$handleUpdate(SingleProcessDataStore singleProcessDataStore, Message.Update update, ContinuationImpl continuationImpl) {
        SingleProcessDataStore$handleUpdate$1 singleProcessDataStore$handleUpdate$1;
        int i;
        CompletableDeferredImpl completableDeferredImpl;
        SingleProcessDataStore singleProcessDataStore2;
        Object transformAndWrite;
        CompletableDeferred completableDeferred;
        Throwable m2exceptionOrNullimpl;
        State state;
        if (continuationImpl instanceof SingleProcessDataStore$handleUpdate$1) {
            singleProcessDataStore$handleUpdate$1 = (SingleProcessDataStore$handleUpdate$1) continuationImpl;
            int i2 = singleProcessDataStore$handleUpdate$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$handleUpdate$1.label = i2 - Integer.MIN_VALUE;
                Object obj = singleProcessDataStore$handleUpdate$1.result;
                i = singleProcessDataStore$handleUpdate$1.label;
                boolean z = true;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                CompletableDeferredImpl completableDeferredImpl2 = singleProcessDataStore$handleUpdate$1.L$2;
                                SingleProcessDataStore singleProcessDataStore3 = singleProcessDataStore$handleUpdate$1.L$1;
                                Message.Update update2 = (Message.Update) singleProcessDataStore$handleUpdate$1.L$0;
                                ResultKt.throwOnFailure(obj);
                                completableDeferredImpl = completableDeferredImpl2;
                                singleProcessDataStore2 = singleProcessDataStore3;
                                update = update2;
                            }
                        }
                        CompletableDeferred completableDeferred2 = (CompletableDeferred) singleProcessDataStore$handleUpdate$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        completableDeferred = completableDeferred2;
                    } catch (Throwable th) {
                        th = th;
                        obj = ResultKt.createFailure(th);
                        completableDeferred = singleProcessDataStore;
                        m2exceptionOrNullimpl = Result.m2exceptionOrNullimpl(obj);
                        CompletableDeferredImpl completableDeferredImpl3 = (CompletableDeferredImpl) completableDeferred;
                        if (m2exceptionOrNullimpl != null) {
                        }
                        return Unit.INSTANCE;
                    }
                    m2exceptionOrNullimpl = Result.m2exceptionOrNullimpl(obj);
                    CompletableDeferredImpl completableDeferredImpl32 = (CompletableDeferredImpl) completableDeferred;
                    if (m2exceptionOrNullimpl != null) {
                        completableDeferredImpl32.makeCompleting$kotlinx_coroutines_core(obj);
                    } else {
                        completableDeferredImpl32.getClass();
                        completableDeferredImpl32.makeCompleting$kotlinx_coroutines_core(new CompletedExceptionally(m2exceptionOrNullimpl, false));
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                completableDeferredImpl = update.ack;
                try {
                    state = (State) singleProcessDataStore.downstreamFlow.getValue();
                } catch (Throwable th2) {
                    th = th2;
                    singleProcessDataStore = completableDeferredImpl;
                    obj = ResultKt.createFailure(th);
                    completableDeferred = singleProcessDataStore;
                    m2exceptionOrNullimpl = Result.m2exceptionOrNullimpl(obj);
                    CompletableDeferredImpl completableDeferredImpl322 = (CompletableDeferredImpl) completableDeferred;
                    if (m2exceptionOrNullimpl != null) {
                    }
                    return Unit.INSTANCE;
                }
                if (state instanceof Data) {
                    ?? r1 = update.transform;
                    CoroutineContext coroutineContext = update.callerContext;
                    singleProcessDataStore$handleUpdate$1.L$0 = completableDeferredImpl;
                    singleProcessDataStore$handleUpdate$1.label = 1;
                    transformAndWrite = singleProcessDataStore.transformAndWrite(r1, coroutineContext, singleProcessDataStore$handleUpdate$1);
                    if (transformAndWrite == coroutineSingletons) {
                    }
                    CompletableDeferredImpl completableDeferredImpl4 = completableDeferredImpl;
                    obj = transformAndWrite;
                    completableDeferred = completableDeferredImpl4;
                    m2exceptionOrNullimpl = Result.m2exceptionOrNullimpl(obj);
                    CompletableDeferredImpl completableDeferredImpl3222 = (CompletableDeferredImpl) completableDeferred;
                    if (m2exceptionOrNullimpl != null) {
                    }
                    return Unit.INSTANCE;
                }
                if (!(state instanceof ReadException)) {
                    z = state instanceof UnInitialized;
                }
                if (z) {
                    if (state == update.lastState) {
                        singleProcessDataStore$handleUpdate$1.L$0 = update;
                        singleProcessDataStore$handleUpdate$1.L$1 = singleProcessDataStore;
                        singleProcessDataStore$handleUpdate$1.L$2 = completableDeferredImpl;
                        singleProcessDataStore$handleUpdate$1.label = 2;
                        Object readAndInitOrPropagateAndThrowFailure = singleProcessDataStore.readAndInitOrPropagateAndThrowFailure(singleProcessDataStore$handleUpdate$1);
                        singleProcessDataStore2 = singleProcessDataStore;
                        if (readAndInitOrPropagateAndThrowFailure == coroutineSingletons) {
                        }
                    } else {
                        throw ((ReadException) state).readException;
                    }
                } else {
                    if (state instanceof Final) {
                        throw ((Final) state).finalException;
                    }
                    throw new RuntimeException();
                }
                return coroutineSingletons;
                ?? r12 = update.transform;
                CoroutineContext coroutineContext2 = update.callerContext;
                singleProcessDataStore$handleUpdate$1.L$0 = completableDeferredImpl;
                singleProcessDataStore$handleUpdate$1.L$1 = null;
                singleProcessDataStore$handleUpdate$1.L$2 = null;
                singleProcessDataStore$handleUpdate$1.label = 3;
                transformAndWrite = singleProcessDataStore2.transformAndWrite(r12, coroutineContext2, singleProcessDataStore$handleUpdate$1);
            }
        }
        singleProcessDataStore$handleUpdate$1 = new SingleProcessDataStore$handleUpdate$1(singleProcessDataStore, continuationImpl);
        Object obj2 = singleProcessDataStore$handleUpdate$1.result;
        i = singleProcessDataStore$handleUpdate$1.label;
        boolean z2 = true;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i == 0) {
        }
        ?? r122 = update.transform;
        CoroutineContext coroutineContext22 = update.callerContext;
        singleProcessDataStore$handleUpdate$1.L$0 = completableDeferredImpl;
        singleProcessDataStore$handleUpdate$1.L$1 = null;
        singleProcessDataStore$handleUpdate$1.L$2 = null;
        singleProcessDataStore$handleUpdate$1.label = 3;
        transformAndWrite = singleProcessDataStore2.transformAndWrite(r122, coroutineContext22, singleProcessDataStore$handleUpdate$1);
    }

    @Override // androidx.datastore.core.DataStore
    public final Flow getData() {
        return this.data;
    }

    public final File getFile() {
        return (File) this.file$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r12v8, types: [kotlin.jvm.internal.Ref$BooleanRef, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readAndInit(ContinuationImpl continuationImpl) {
        SingleProcessDataStore$readAndInit$1 singleProcessDataStore$readAndInit$1;
        int i;
        Mutex mutexImpl;
        SingleProcessDataStore singleProcessDataStore;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        List list;
        SingleProcessDataStore singleProcessDataStore2;
        Ref$ObjectRef ref$ObjectRef3;
        SingleProcessDataStore$readAndInit$api$1 singleProcessDataStore$readAndInit$api$1;
        Iterator it;
        Mutex mutex;
        Ref$BooleanRef ref$BooleanRef;
        Ref$ObjectRef ref$ObjectRef4;
        SingleProcessDataStore$readAndInit$1 singleProcessDataStore$readAndInit$12;
        SingleProcessDataStore singleProcessDataStore3;
        MutexImpl mutexImpl2;
        Ref$BooleanRef ref$BooleanRef2;
        Object obj;
        Object obj2;
        int i2;
        if (continuationImpl instanceof SingleProcessDataStore$readAndInit$1) {
            singleProcessDataStore$readAndInit$1 = (SingleProcessDataStore$readAndInit$1) continuationImpl;
            int i3 = singleProcessDataStore$readAndInit$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$readAndInit$1.label = i3 - Integer.MIN_VALUE;
                Object obj3 = singleProcessDataStore$readAndInit$1.result;
                i = singleProcessDataStore$readAndInit$1.label;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (i == 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                Object obj4 = (Mutex) singleProcessDataStore$readAndInit$1.L$3;
                                ref$BooleanRef2 = (Ref$BooleanRef) singleProcessDataStore$readAndInit$1.L$2;
                                ref$ObjectRef4 = (Ref$ObjectRef) singleProcessDataStore$readAndInit$1.L$1;
                                singleProcessDataStore3 = singleProcessDataStore$readAndInit$1.L$0;
                                ResultKt.throwOnFailure(obj3);
                                obj = obj4;
                                try {
                                    ref$BooleanRef2.element = true;
                                    ((MutexImpl) obj).unlock();
                                    StateFlowImpl stateFlowImpl = singleProcessDataStore3.downstreamFlow;
                                    obj2 = ref$ObjectRef4.element;
                                    if (obj2 == null) {
                                        i2 = obj2.hashCode();
                                    } else {
                                        i2 = 0;
                                    }
                                    stateFlowImpl.setValue(new Data(i2, obj2));
                                    return Unit.INSTANCE;
                                } catch (Throwable th) {
                                    ((MutexImpl) obj).unlock();
                                    throw th;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        it = singleProcessDataStore$readAndInit$1.L$5;
                        singleProcessDataStore$readAndInit$api$1 = singleProcessDataStore$readAndInit$1.L$4;
                        ref$BooleanRef = (Ref$BooleanRef) singleProcessDataStore$readAndInit$1.L$3;
                        ref$ObjectRef3 = (Ref$ObjectRef) singleProcessDataStore$readAndInit$1.L$2;
                        mutex = (Mutex) singleProcessDataStore$readAndInit$1.L$1;
                        singleProcessDataStore2 = singleProcessDataStore$readAndInit$1.L$0;
                        ResultKt.throwOnFailure(obj3);
                        while (it.hasNext()) {
                            Function2 function2 = (Function2) it.next();
                            singleProcessDataStore$readAndInit$1.L$0 = singleProcessDataStore2;
                            singleProcessDataStore$readAndInit$1.L$1 = mutex;
                            singleProcessDataStore$readAndInit$1.L$2 = ref$ObjectRef3;
                            singleProcessDataStore$readAndInit$1.L$3 = ref$BooleanRef;
                            singleProcessDataStore$readAndInit$1.L$4 = singleProcessDataStore$readAndInit$api$1;
                            singleProcessDataStore$readAndInit$1.L$5 = it;
                            singleProcessDataStore$readAndInit$1.label = 2;
                            if (function2.invoke(singleProcessDataStore$readAndInit$api$1, singleProcessDataStore$readAndInit$1) == coroutineSingletons) {
                                break;
                            }
                        }
                        singleProcessDataStore$readAndInit$12 = singleProcessDataStore$readAndInit$1;
                        ref$ObjectRef4 = ref$ObjectRef3;
                        singleProcessDataStore3 = singleProcessDataStore2;
                        singleProcessDataStore3.initTasks = null;
                        singleProcessDataStore$readAndInit$12.L$0 = singleProcessDataStore3;
                        singleProcessDataStore$readAndInit$12.L$1 = ref$ObjectRef4;
                        singleProcessDataStore$readAndInit$12.L$2 = ref$BooleanRef;
                        singleProcessDataStore$readAndInit$12.L$3 = mutex;
                        singleProcessDataStore$readAndInit$12.L$4 = null;
                        singleProcessDataStore$readAndInit$12.L$5 = null;
                        singleProcessDataStore$readAndInit$12.label = 3;
                        mutexImpl2 = (MutexImpl) mutex;
                        if (mutexImpl2.lock(singleProcessDataStore$readAndInit$12) != coroutineSingletons) {
                            ref$BooleanRef2 = ref$BooleanRef;
                            obj = mutexImpl2;
                            ref$BooleanRef2.element = true;
                            ((MutexImpl) obj).unlock();
                            StateFlowImpl stateFlowImpl2 = singleProcessDataStore3.downstreamFlow;
                            obj2 = ref$ObjectRef4.element;
                            if (obj2 == null) {
                            }
                            stateFlowImpl2.setValue(new Data(i2, obj2));
                            return Unit.INSTANCE;
                        }
                        return coroutineSingletons;
                    }
                    Ref$ObjectRef ref$ObjectRef5 = (Ref$ObjectRef) singleProcessDataStore$readAndInit$1.L$3;
                    ref$ObjectRef = (Ref$ObjectRef) singleProcessDataStore$readAndInit$1.L$2;
                    mutexImpl = (Mutex) singleProcessDataStore$readAndInit$1.L$1;
                    singleProcessDataStore = singleProcessDataStore$readAndInit$1.L$0;
                    ResultKt.throwOnFailure(obj3);
                    ref$ObjectRef2 = ref$ObjectRef5;
                } else {
                    ResultKt.throwOnFailure(obj3);
                    StateFlowImpl stateFlowImpl3 = this.downstreamFlow;
                    if (!Intrinsics.areEqual(stateFlowImpl3.getValue(), UnInitialized.INSTANCE) && !(stateFlowImpl3.getValue() instanceof ReadException)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    mutexImpl = new MutexImpl();
                    ?? obj5 = new Object();
                    singleProcessDataStore$readAndInit$1.L$0 = this;
                    singleProcessDataStore$readAndInit$1.L$1 = mutexImpl;
                    singleProcessDataStore$readAndInit$1.L$2 = obj5;
                    singleProcessDataStore$readAndInit$1.L$3 = obj5;
                    singleProcessDataStore$readAndInit$1.label = 1;
                    obj3 = readDataOrHandleCorruption(singleProcessDataStore$readAndInit$1);
                    if (obj3 != coroutineSingletons) {
                        singleProcessDataStore = this;
                        ref$ObjectRef = obj5;
                        ref$ObjectRef2 = obj5;
                    }
                    return coroutineSingletons;
                }
                ref$ObjectRef2.element = obj3;
                ?? obj6 = new Object();
                SingleProcessDataStore$readAndInit$api$1 singleProcessDataStore$readAndInit$api$12 = new SingleProcessDataStore$readAndInit$api$1(mutexImpl, obj6, ref$ObjectRef, singleProcessDataStore);
                list = singleProcessDataStore.initTasks;
                if (list != null) {
                    ref$ObjectRef4 = ref$ObjectRef;
                    mutex = mutexImpl;
                    ref$BooleanRef = obj6;
                    singleProcessDataStore$readAndInit$12 = singleProcessDataStore$readAndInit$1;
                    singleProcessDataStore3 = singleProcessDataStore;
                    singleProcessDataStore3.initTasks = null;
                    singleProcessDataStore$readAndInit$12.L$0 = singleProcessDataStore3;
                    singleProcessDataStore$readAndInit$12.L$1 = ref$ObjectRef4;
                    singleProcessDataStore$readAndInit$12.L$2 = ref$BooleanRef;
                    singleProcessDataStore$readAndInit$12.L$3 = mutex;
                    singleProcessDataStore$readAndInit$12.L$4 = null;
                    singleProcessDataStore$readAndInit$12.L$5 = null;
                    singleProcessDataStore$readAndInit$12.label = 3;
                    mutexImpl2 = (MutexImpl) mutex;
                    if (mutexImpl2.lock(singleProcessDataStore$readAndInit$12) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                singleProcessDataStore2 = singleProcessDataStore;
                ref$ObjectRef3 = ref$ObjectRef;
                singleProcessDataStore$readAndInit$api$1 = singleProcessDataStore$readAndInit$api$12;
                it = list.iterator();
                mutex = mutexImpl;
                ref$BooleanRef = obj6;
                while (it.hasNext()) {
                }
                singleProcessDataStore$readAndInit$12 = singleProcessDataStore$readAndInit$1;
                ref$ObjectRef4 = ref$ObjectRef3;
                singleProcessDataStore3 = singleProcessDataStore2;
                singleProcessDataStore3.initTasks = null;
                singleProcessDataStore$readAndInit$12.L$0 = singleProcessDataStore3;
                singleProcessDataStore$readAndInit$12.L$1 = ref$ObjectRef4;
                singleProcessDataStore$readAndInit$12.L$2 = ref$BooleanRef;
                singleProcessDataStore$readAndInit$12.L$3 = mutex;
                singleProcessDataStore$readAndInit$12.L$4 = null;
                singleProcessDataStore$readAndInit$12.L$5 = null;
                singleProcessDataStore$readAndInit$12.label = 3;
                mutexImpl2 = (MutexImpl) mutex;
                if (mutexImpl2.lock(singleProcessDataStore$readAndInit$12) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
        }
        singleProcessDataStore$readAndInit$1 = new SingleProcessDataStore$readAndInit$1(this, continuationImpl);
        Object obj32 = singleProcessDataStore$readAndInit$1.result;
        i = singleProcessDataStore$readAndInit$1.label;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i == 0) {
        }
        ref$ObjectRef2.element = obj32;
        ?? obj62 = new Object();
        SingleProcessDataStore$readAndInit$api$1 singleProcessDataStore$readAndInit$api$122 = new SingleProcessDataStore$readAndInit$api$1(mutexImpl, obj62, ref$ObjectRef, singleProcessDataStore);
        list = singleProcessDataStore.initTasks;
        if (list != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readAndInitOrPropagateAndThrowFailure(ContinuationImpl continuationImpl) {
        SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1 singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1;
        int i;
        SingleProcessDataStore singleProcessDataStore;
        if (continuationImpl instanceof SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1) {
            singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1 = (SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1) continuationImpl;
            int i2 = singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.label = i2 - Integer.MIN_VALUE;
                Object obj = singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.result;
                i = singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.label;
                if (i == 0) {
                    if (i == 1) {
                        singleProcessDataStore = singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                        } catch (Throwable th) {
                            th = th;
                            singleProcessDataStore.downstreamFlow.setValue(new ReadException(th));
                            throw th;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    try {
                        singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.L$0 = this;
                        singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.label = 1;
                        Object readAndInit = readAndInit(singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1);
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (readAndInit == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        singleProcessDataStore = this;
                        singleProcessDataStore.downstreamFlow.setValue(new ReadException(th));
                        throw th;
                    }
                }
                return Unit.INSTANCE;
            }
        }
        singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1 = new SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1(this, continuationImpl);
        Object obj2 = singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.result;
        i = singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.label;
        if (i == 0) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readAndInitOrPropagateFailure(ContinuationImpl continuationImpl) {
        SingleProcessDataStore$readAndInitOrPropagateFailure$1 singleProcessDataStore$readAndInitOrPropagateFailure$1;
        int i;
        SingleProcessDataStore singleProcessDataStore;
        if (continuationImpl instanceof SingleProcessDataStore$readAndInitOrPropagateFailure$1) {
            singleProcessDataStore$readAndInitOrPropagateFailure$1 = (SingleProcessDataStore$readAndInitOrPropagateFailure$1) continuationImpl;
            int i2 = singleProcessDataStore$readAndInitOrPropagateFailure$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$readAndInitOrPropagateFailure$1.label = i2 - Integer.MIN_VALUE;
                Object obj = singleProcessDataStore$readAndInitOrPropagateFailure$1.result;
                i = singleProcessDataStore$readAndInitOrPropagateFailure$1.label;
                if (i == 0) {
                    if (i == 1) {
                        singleProcessDataStore = singleProcessDataStore$readAndInitOrPropagateFailure$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                        } catch (Throwable th) {
                            th = th;
                            singleProcessDataStore.downstreamFlow.setValue(new ReadException(th));
                            return Unit.INSTANCE;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    try {
                        singleProcessDataStore$readAndInitOrPropagateFailure$1.L$0 = this;
                        singleProcessDataStore$readAndInitOrPropagateFailure$1.label = 1;
                        Object readAndInit = readAndInit(singleProcessDataStore$readAndInitOrPropagateFailure$1);
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (readAndInit == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        singleProcessDataStore = this;
                        singleProcessDataStore.downstreamFlow.setValue(new ReadException(th));
                        return Unit.INSTANCE;
                    }
                }
                return Unit.INSTANCE;
            }
        }
        singleProcessDataStore$readAndInitOrPropagateFailure$1 = new SingleProcessDataStore$readAndInitOrPropagateFailure$1(this, continuationImpl);
        Object obj2 = singleProcessDataStore$readAndInitOrPropagateFailure$1.result;
        i = singleProcessDataStore$readAndInitOrPropagateFailure$1.label;
        if (i == 0) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.datastore.core.SingleProcessDataStore$readData$1] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readData(ContinuationImpl continuationImpl) {
        ?? r0;
        int i;
        FileInputStream fileInputStream;
        try {
            if (continuationImpl instanceof SingleProcessDataStore$readData$1) {
                SingleProcessDataStore$readData$1 singleProcessDataStore$readData$1 = (SingleProcessDataStore$readData$1) continuationImpl;
                int i2 = singleProcessDataStore$readData$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    singleProcessDataStore$readData$1.label = i2 - Integer.MIN_VALUE;
                    r0 = singleProcessDataStore$readData$1;
                    Object obj = r0.result;
                    i = r0.label;
                    if (i == 0) {
                        if (i == 1) {
                            fileInputStream = r0.L$1;
                            r0 = r0.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    ResultKt.closeFinally(fileInputStream, th);
                                    throw th2;
                                }
                            }
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        try {
                            fileInputStream = new FileInputStream(getFile());
                            try {
                                PreferencesSerializer preferencesSerializer = PreferencesSerializer.INSTANCE;
                                r0.L$0 = this;
                                r0.L$1 = fileInputStream;
                                r0.label = 1;
                                obj = preferencesSerializer.readFrom(fileInputStream);
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (obj == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                r0 = this;
                                throw th;
                            }
                        } catch (FileNotFoundException e) {
                            e = e;
                            r0 = this;
                            if (!r0.getFile().exists()) {
                                return new MutablePreferences(true);
                            }
                            throw e;
                        }
                    }
                    ResultKt.closeFinally(fileInputStream, null);
                    return obj;
                }
            }
            if (i == 0) {
            }
            ResultKt.closeFinally(fileInputStream, null);
            return obj;
        } catch (FileNotFoundException e2) {
            e = e2;
        }
        r0 = new SingleProcessDataStore$readData$1(this, continuationImpl);
        Object obj2 = r0.result;
        i = r0.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readDataOrHandleCorruption(ContinuationImpl continuationImpl) {
        SingleProcessDataStore$readDataOrHandleCorruption$1 singleProcessDataStore$readDataOrHandleCorruption$1;
        int i;
        SingleProcessDataStore singleProcessDataStore;
        CorruptionException corruptionException;
        if (continuationImpl instanceof SingleProcessDataStore$readDataOrHandleCorruption$1) {
            singleProcessDataStore$readDataOrHandleCorruption$1 = (SingleProcessDataStore$readDataOrHandleCorruption$1) continuationImpl;
            int i2 = singleProcessDataStore$readDataOrHandleCorruption$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$readDataOrHandleCorruption$1.label = i2 - Integer.MIN_VALUE;
                Object obj = singleProcessDataStore$readDataOrHandleCorruption$1.result;
                i = singleProcessDataStore$readDataOrHandleCorruption$1.label;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (i == 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                Object obj2 = singleProcessDataStore$readDataOrHandleCorruption$1.L$1;
                                corruptionException = (CorruptionException) singleProcessDataStore$readDataOrHandleCorruption$1.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    return obj2;
                                } catch (IOException e) {
                                    e = e;
                                }
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            CorruptionException corruptionException2 = (CorruptionException) singleProcessDataStore$readDataOrHandleCorruption$1.L$1;
                            SingleProcessDataStore singleProcessDataStore2 = (SingleProcessDataStore) singleProcessDataStore$readDataOrHandleCorruption$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            try {
                                singleProcessDataStore$readDataOrHandleCorruption$1.L$0 = corruptionException2;
                                singleProcessDataStore$readDataOrHandleCorruption$1.L$1 = obj;
                                singleProcessDataStore$readDataOrHandleCorruption$1.label = 3;
                                if (singleProcessDataStore2.writeData$datastore_core(obj, singleProcessDataStore$readDataOrHandleCorruption$1) != coroutineSingletons) {
                                    return obj;
                                }
                            } catch (IOException e2) {
                                e = e2;
                                corruptionException = corruptionException2;
                            }
                        }
                        ResultKt.addSuppressed(corruptionException, e);
                        throw corruptionException;
                    }
                    singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$readDataOrHandleCorruption$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    } catch (CorruptionException e3) {
                        e = e3;
                        Lock lock = singleProcessDataStore.corruptionHandler;
                        singleProcessDataStore$readDataOrHandleCorruption$1.L$0 = singleProcessDataStore;
                        singleProcessDataStore$readDataOrHandleCorruption$1.L$1 = e;
                        singleProcessDataStore$readDataOrHandleCorruption$1.label = 2;
                        throw e;
                    }
                }
                ResultKt.throwOnFailure(obj);
                try {
                    singleProcessDataStore$readDataOrHandleCorruption$1.L$0 = this;
                    singleProcessDataStore$readDataOrHandleCorruption$1.label = 1;
                    Object readData = readData(singleProcessDataStore$readDataOrHandleCorruption$1);
                    if (readData != coroutineSingletons) {
                        return readData;
                    }
                } catch (CorruptionException e4) {
                    e = e4;
                    singleProcessDataStore = this;
                    Lock lock2 = singleProcessDataStore.corruptionHandler;
                    singleProcessDataStore$readDataOrHandleCorruption$1.L$0 = singleProcessDataStore;
                    singleProcessDataStore$readDataOrHandleCorruption$1.L$1 = e;
                    singleProcessDataStore$readDataOrHandleCorruption$1.label = 2;
                    throw e;
                }
                return coroutineSingletons;
            }
        }
        singleProcessDataStore$readDataOrHandleCorruption$1 = new SingleProcessDataStore$readDataOrHandleCorruption$1(this, continuationImpl);
        Object obj3 = singleProcessDataStore$readDataOrHandleCorruption$1.result;
        i = singleProcessDataStore$readDataOrHandleCorruption$1.label;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i == 0) {
        }
        return coroutineSingletons2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object transformAndWrite(Function2 function2, CoroutineContext coroutineContext, ContinuationImpl continuationImpl) {
        SingleProcessDataStore$transformAndWrite$1 singleProcessDataStore$transformAndWrite$1;
        int i;
        int i2;
        Data data;
        Object obj;
        SingleProcessDataStore singleProcessDataStore;
        Object obj2;
        int i3;
        Object obj3;
        SingleProcessDataStore singleProcessDataStore2;
        if (continuationImpl instanceof SingleProcessDataStore$transformAndWrite$1) {
            singleProcessDataStore$transformAndWrite$1 = (SingleProcessDataStore$transformAndWrite$1) continuationImpl;
            int i4 = singleProcessDataStore$transformAndWrite$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$transformAndWrite$1.label = i4 - Integer.MIN_VALUE;
                Object obj4 = singleProcessDataStore$transformAndWrite$1.result;
                i = singleProcessDataStore$transformAndWrite$1.label;
                int i5 = 0;
                Continuation continuation = null;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            obj3 = singleProcessDataStore$transformAndWrite$1.L$1;
                            singleProcessDataStore2 = singleProcessDataStore$transformAndWrite$1.L$0;
                            ResultKt.throwOnFailure(obj4);
                            StateFlowImpl stateFlowImpl = singleProcessDataStore2.downstreamFlow;
                            if (obj3 != null) {
                                i5 = obj3.hashCode();
                            }
                            stateFlowImpl.setValue(new Data(i5, obj3));
                            return obj3;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = singleProcessDataStore$transformAndWrite$1.L$2;
                    data = (Data) singleProcessDataStore$transformAndWrite$1.L$1;
                    singleProcessDataStore = singleProcessDataStore$transformAndWrite$1.L$0;
                    ResultKt.throwOnFailure(obj4);
                } else {
                    ResultKt.throwOnFailure(obj4);
                    Data data2 = (Data) this.downstreamFlow.getValue();
                    Object obj5 = data2.value;
                    if (obj5 != null) {
                        i2 = obj5.hashCode();
                    } else {
                        i2 = 0;
                    }
                    if (i2 == data2.hashCode) {
                        Object obj6 = data2.value;
                        Application$onCreate$4 application$onCreate$4 = new Application$onCreate$4(function2, obj6, continuation, 3);
                        singleProcessDataStore$transformAndWrite$1.L$0 = this;
                        singleProcessDataStore$transformAndWrite$1.L$1 = data2;
                        singleProcessDataStore$transformAndWrite$1.L$2 = obj6;
                        singleProcessDataStore$transformAndWrite$1.label = 1;
                        Object withContext = AwaitKt.withContext(coroutineContext, application$onCreate$4, singleProcessDataStore$transformAndWrite$1);
                        if (withContext != coroutineSingletons) {
                            data = data2;
                            obj4 = withContext;
                            obj = obj6;
                            singleProcessDataStore = this;
                        }
                        return coroutineSingletons;
                    }
                    throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                }
                obj2 = data.value;
                if (obj2 == null) {
                    i3 = obj2.hashCode();
                } else {
                    i3 = 0;
                }
                if (i3 != data.hashCode) {
                    if (Intrinsics.areEqual(obj, obj4)) {
                        return obj;
                    }
                    singleProcessDataStore$transformAndWrite$1.L$0 = singleProcessDataStore;
                    singleProcessDataStore$transformAndWrite$1.L$1 = obj4;
                    singleProcessDataStore$transformAndWrite$1.L$2 = null;
                    singleProcessDataStore$transformAndWrite$1.label = 2;
                    if (singleProcessDataStore.writeData$datastore_core(obj4, singleProcessDataStore$transformAndWrite$1) != coroutineSingletons) {
                        obj3 = obj4;
                        singleProcessDataStore2 = singleProcessDataStore;
                        StateFlowImpl stateFlowImpl2 = singleProcessDataStore2.downstreamFlow;
                        if (obj3 != null) {
                        }
                        stateFlowImpl2.setValue(new Data(i5, obj3));
                        return obj3;
                    }
                    return coroutineSingletons;
                }
                throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
            }
        }
        singleProcessDataStore$transformAndWrite$1 = new SingleProcessDataStore$transformAndWrite$1(this, continuationImpl);
        Object obj42 = singleProcessDataStore$transformAndWrite$1.result;
        i = singleProcessDataStore$transformAndWrite$1.label;
        int i52 = 0;
        Continuation continuation2 = null;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i == 0) {
        }
        obj2 = data.value;
        if (obj2 == null) {
        }
        if (i3 != data.hashCode) {
        }
    }

    @Override // androidx.datastore.core.DataStore
    public final Object updateData(Function2 function2, Continuation continuation) {
        CompletableDeferredImpl CompletableDeferred$default = AwaitKt.CompletableDeferred$default();
        this.actor.offer(new Message.Update(function2, CompletableDeferred$default, (State) this.downstreamFlow.getValue(), continuation.getContext()));
        return CompletableDeferred$default.awaitInternal(continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a1 A[Catch: IOException -> 0x00b8, TryCatch #1 {IOException -> 0x00b8, blocks: (B:15:0x0093, B:19:0x00a1, B:20:0x00b7, B:27:0x00bf, B:28:0x00c2, B:24:0x00bd), top: B:7:0x0021, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, java.io.File] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object writeData$datastore_core(Object obj, ContinuationImpl continuationImpl) {
        SingleProcessDataStore$writeData$1 singleProcessDataStore$writeData$1;
        int i;
        ?? r4;
        File file;
        FileOutputStream fileOutputStream;
        SingleProcessDataStore singleProcessDataStore;
        FileOutputStream fileOutputStream2;
        try {
            if (continuationImpl instanceof SingleProcessDataStore$writeData$1) {
                singleProcessDataStore$writeData$1 = (SingleProcessDataStore$writeData$1) continuationImpl;
                int i2 = singleProcessDataStore$writeData$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    singleProcessDataStore$writeData$1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = singleProcessDataStore$writeData$1.result;
                    i = singleProcessDataStore$writeData$1.label;
                    Unit unit = Unit.INSTANCE;
                    r4 = 1;
                    if (i == 0) {
                        if (i == 1) {
                            fileOutputStream2 = singleProcessDataStore$writeData$1.L$4;
                            fileOutputStream = singleProcessDataStore$writeData$1.L$2;
                            r4 = singleProcessDataStore$writeData$1.L$1;
                            singleProcessDataStore = singleProcessDataStore$writeData$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj2);
                                r4 = r4;
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    ResultKt.closeFinally(fileOutputStream, th);
                                    throw th2;
                                }
                            }
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj2);
                        File file2 = getFile();
                        File parentFile = file2.getCanonicalFile().getParentFile();
                        if (parentFile != null) {
                            parentFile.mkdirs();
                            if (!parentFile.isDirectory()) {
                                throw new IOException(Intrinsics.stringPlus(file2, "Unable to create parent directories of "));
                            }
                        }
                        file = new File(Intrinsics.stringPlus(this.SCRATCH_SUFFIX, getFile().getAbsolutePath()));
                        try {
                            fileOutputStream = new FileOutputStream(file);
                            try {
                                PreferencesSerializer preferencesSerializer = PreferencesSerializer.INSTANCE;
                                UncloseableOutputStream uncloseableOutputStream = new UncloseableOutputStream(fileOutputStream);
                                singleProcessDataStore$writeData$1.L$0 = this;
                                singleProcessDataStore$writeData$1.L$1 = file;
                                singleProcessDataStore$writeData$1.L$2 = fileOutputStream;
                                singleProcessDataStore$writeData$1.L$4 = fileOutputStream;
                                singleProcessDataStore$writeData$1.label = 1;
                                preferencesSerializer.writeTo(obj, uncloseableOutputStream);
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (unit == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                singleProcessDataStore = this;
                                r4 = file;
                                fileOutputStream2 = fileOutputStream;
                            } catch (Throwable th3) {
                                th = th3;
                                r4 = file;
                                throw th;
                            }
                        } catch (IOException e) {
                            e = e;
                            if (file.exists()) {
                                file.delete();
                            }
                            throw e;
                        }
                    }
                    fileOutputStream2.getFD().sync();
                    ResultKt.closeFinally(fileOutputStream, null);
                    if (!r4.renameTo(singleProcessDataStore.getFile())) {
                        return unit;
                    }
                    throw new IOException("Unable to rename " + r4 + ".This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                }
            }
            if (i == 0) {
            }
            fileOutputStream2.getFD().sync();
            ResultKt.closeFinally(fileOutputStream, null);
            if (!r4.renameTo(singleProcessDataStore.getFile())) {
            }
        } catch (IOException e2) {
            e = e2;
            file = r4;
        }
        singleProcessDataStore$writeData$1 = new SingleProcessDataStore$writeData$1(this, continuationImpl);
        Object obj22 = singleProcessDataStore$writeData$1.result;
        i = singleProcessDataStore$writeData$1.label;
        Unit unit2 = Unit.INSTANCE;
        r4 = 1;
    }
}
