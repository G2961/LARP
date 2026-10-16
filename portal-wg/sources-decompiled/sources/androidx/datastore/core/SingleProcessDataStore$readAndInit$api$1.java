package androidx.datastore.core;

import com.portal.wg.lite.model.TunnelManager$create$2;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class SingleProcessDataStore$readAndInit$api$1 {
    public final /* synthetic */ Ref$ObjectRef $initData;
    public final /* synthetic */ Ref$BooleanRef $initializationComplete;
    public final /* synthetic */ Mutex $updateLock;
    public final /* synthetic */ SingleProcessDataStore this$0;

    public SingleProcessDataStore$readAndInit$api$1(Mutex mutex, Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef, SingleProcessDataStore singleProcessDataStore) {
        this.$updateLock = mutex;
        this.$initializationComplete = ref$BooleanRef;
        this.$initData = ref$ObjectRef;
        this.this$0 = singleProcessDataStore;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b6 A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #1 {all -> 0x0053, blocks: (B:27:0x004f, B:28:0x00ae, B:30:0x00b6), top: B:26:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0095 A[Catch: all -> 0x00d3, TRY_LEAVE, TryCatch #0 {all -> 0x00d3, blocks: (B:40:0x0091, B:42:0x0095, B:45:0x00d6, B:46:0x00dd), top: B:39:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6 A[Catch: all -> 0x00d3, TRY_ENTER, TryCatch #0 {all -> 0x00d3, blocks: (B:40:0x0091, B:42:0x0095, B:45:0x00d6, B:46:0x00dd), top: B:39:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r6v3, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateData(TunnelManager$create$2 tunnelManager$create$2, ContinuationImpl continuationImpl) {
        SingleProcessDataStore$readAndInit$api$1$updateData$1 singleProcessDataStore$readAndInit$api$1$updateData$1;
        int i;
        SingleProcessDataStore singleProcessDataStore;
        MutexImpl mutexImpl;
        Ref$BooleanRef ref$BooleanRef;
        Ref$ObjectRef ref$ObjectRef;
        Function2 function2;
        Mutex mutex;
        Mutex mutex2;
        SingleProcessDataStore singleProcessDataStore2;
        Object obj;
        try {
            if (continuationImpl instanceof SingleProcessDataStore$readAndInit$api$1$updateData$1) {
                singleProcessDataStore$readAndInit$api$1$updateData$1 = (SingleProcessDataStore$readAndInit$api$1$updateData$1) continuationImpl;
                int i2 = singleProcessDataStore$readAndInit$api$1$updateData$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    singleProcessDataStore$readAndInit$api$1$updateData$1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = singleProcessDataStore$readAndInit$api$1$updateData$1.result;
                    i = singleProcessDataStore$readAndInit$api$1$updateData$1.label;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (i == 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    obj = singleProcessDataStore$readAndInit$api$1$updateData$1.L$2;
                                    ref$ObjectRef = (Ref$ObjectRef) singleProcessDataStore$readAndInit$api$1$updateData$1.L$1;
                                    mutex = (Mutex) singleProcessDataStore$readAndInit$api$1$updateData$1.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj2);
                                        ref$ObjectRef.element = obj;
                                        Object obj3 = ref$ObjectRef.element;
                                        ((MutexImpl) mutex).unlock();
                                        return obj3;
                                    } catch (Throwable th) {
                                        th = th;
                                        ((MutexImpl) mutex).unlock();
                                        throw th;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            singleProcessDataStore2 = (SingleProcessDataStore) singleProcessDataStore$readAndInit$api$1$updateData$1.L$2;
                            ref$ObjectRef = (Ref$ObjectRef) singleProcessDataStore$readAndInit$api$1$updateData$1.L$1;
                            mutex2 = (Mutex) singleProcessDataStore$readAndInit$api$1$updateData$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj2);
                                if (Intrinsics.areEqual(obj2, ref$ObjectRef.element)) {
                                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$0 = mutex2;
                                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$1 = ref$ObjectRef;
                                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$2 = obj2;
                                    singleProcessDataStore$readAndInit$api$1$updateData$1.label = 3;
                                    if (singleProcessDataStore2.writeData$datastore_core(obj2, singleProcessDataStore$readAndInit$api$1$updateData$1) != coroutineSingletons) {
                                        obj = obj2;
                                        mutex = mutex2;
                                        ref$ObjectRef.element = obj;
                                        Object obj32 = ref$ObjectRef.element;
                                        ((MutexImpl) mutex).unlock();
                                        return obj32;
                                    }
                                    return coroutineSingletons;
                                }
                                mutex = mutex2;
                                Object obj322 = ref$ObjectRef.element;
                                ((MutexImpl) mutex).unlock();
                                return obj322;
                            } catch (Throwable th2) {
                                th = th2;
                                mutex = mutex2;
                                ((MutexImpl) mutex).unlock();
                                throw th;
                            }
                        }
                        SingleProcessDataStore singleProcessDataStore3 = singleProcessDataStore$readAndInit$api$1$updateData$1.L$4;
                        ref$ObjectRef = singleProcessDataStore$readAndInit$api$1$updateData$1.L$3;
                        ref$BooleanRef = (Ref$BooleanRef) singleProcessDataStore$readAndInit$api$1$updateData$1.L$2;
                        ?? r6 = (Mutex) singleProcessDataStore$readAndInit$api$1$updateData$1.L$1;
                        Function2 function22 = (Function2) singleProcessDataStore$readAndInit$api$1$updateData$1.L$0;
                        ResultKt.throwOnFailure(obj2);
                        singleProcessDataStore = singleProcessDataStore3;
                        function2 = function22;
                        mutexImpl = r6;
                    } else {
                        ResultKt.throwOnFailure(obj2);
                        singleProcessDataStore$readAndInit$api$1$updateData$1.L$0 = tunnelManager$create$2;
                        Mutex mutex3 = this.$updateLock;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.L$1 = mutex3;
                        Ref$BooleanRef ref$BooleanRef2 = this.$initializationComplete;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.L$2 = ref$BooleanRef2;
                        Ref$ObjectRef ref$ObjectRef2 = this.$initData;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.L$3 = ref$ObjectRef2;
                        singleProcessDataStore = this.this$0;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.L$4 = singleProcessDataStore;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.label = 1;
                        mutexImpl = (MutexImpl) mutex3;
                        if (mutexImpl.lock(singleProcessDataStore$readAndInit$api$1$updateData$1) != coroutineSingletons) {
                            ref$BooleanRef = ref$BooleanRef2;
                            ref$ObjectRef = ref$ObjectRef2;
                            function2 = tunnelManager$create$2;
                        }
                        return coroutineSingletons;
                    }
                    if (ref$BooleanRef.element) {
                        Object obj4 = ref$ObjectRef.element;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.L$0 = mutexImpl;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.L$1 = ref$ObjectRef;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.L$2 = singleProcessDataStore;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.L$3 = null;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.L$4 = null;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.label = 2;
                        Object invoke = function2.invoke(obj4, singleProcessDataStore$readAndInit$api$1$updateData$1);
                        if (invoke != coroutineSingletons) {
                            mutex2 = mutexImpl;
                            obj2 = invoke;
                            singleProcessDataStore2 = singleProcessDataStore;
                            if (Intrinsics.areEqual(obj2, ref$ObjectRef.element)) {
                            }
                        }
                        return coroutineSingletons;
                    }
                    throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                }
            }
            if (ref$BooleanRef.element) {
            }
        } catch (Throwable th3) {
            th = th3;
            mutex = mutexImpl;
            ((MutexImpl) mutex).unlock();
            throw th;
        }
        singleProcessDataStore$readAndInit$api$1$updateData$1 = new SingleProcessDataStore$readAndInit$api$1$updateData$1(this, continuationImpl);
        Object obj22 = singleProcessDataStore$readAndInit$api$1$updateData$1.result;
        i = singleProcessDataStore$readAndInit$api$1$updateData$1.label;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i == 0) {
        }
    }
}
