package kotlinx.coroutines.scheduling;

import androidx.constraintlayout.core.SolverVariable$Type$EnumUnboxingSharedUtility;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.random.Random;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.internal.LockFreeTaskQueue;
import kotlinx.coroutines.internal.ResizableAtomicArray;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class CoroutineScheduler implements Executor, Closeable {
    private volatile int _isTerminated;
    private volatile long controlState;
    public final int corePoolSize;
    public final GlobalQueue globalBlockingQueue;
    public final GlobalQueue globalCpuQueue;
    public final long idleWorkerKeepAliveNs;
    public final int maxPoolSize;
    private volatile long parkedWorkersStack;
    public final String schedulerName;
    public final ResizableAtomicArray workers;
    public static final AtomicLongFieldUpdater parkedWorkersStack$FU = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack");
    public static final AtomicLongFieldUpdater controlState$FU = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState");
    public static final AtomicIntegerFieldUpdater _isTerminated$FU = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated");
    public static final SafeFlow NOT_IN_STACK = new SafeFlow(12, "NOT_IN_STACK");

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class Worker extends Thread {
        public static final AtomicIntegerFieldUpdater workerCtl$FU = AtomicIntegerFieldUpdater.newUpdater(Worker.class, "workerCtl");
        private volatile int indexInArray;
        public final WorkQueue localQueue;
        public boolean mayHaveLocalTasks;
        public long minDelayUntilStealableTaskNs;
        private volatile Object nextParkedWorker;
        public int rngState;
        public int state;
        public final Ref$ObjectRef stolenTask;
        public long terminationDeadline;
        private volatile int workerCtl;

        /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
        public Worker(int i) {
            setDaemon(true);
            this.localQueue = new WorkQueue();
            this.stolenTask = new Object();
            this.state = 4;
            this.nextParkedWorker = CoroutineScheduler.NOT_IN_STACK;
            this.rngState = Random.defaultRandom.nextInt();
            setIndexInArray(i);
        }

        public final Task findTask(boolean z) {
            Task pollGlobalQueues;
            Task pollGlobalQueues2;
            long j;
            int i = this.state;
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            Task task = null;
            boolean z2 = true;
            WorkQueue workQueue = this.localQueue;
            if (i != 1) {
                AtomicLongFieldUpdater atomicLongFieldUpdater = CoroutineScheduler.controlState$FU;
                do {
                    j = atomicLongFieldUpdater.get(coroutineScheduler);
                    if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                        workQueue.getClass();
                        loop1: while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = WorkQueue.lastScheduledTask$FU;
                            Task task2 = (Task) atomicReferenceFieldUpdater.get(workQueue);
                            if (task2 == null || task2.taskContext.taskMode != 1) {
                                break;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(workQueue, task2, null)) {
                                if (atomicReferenceFieldUpdater.get(workQueue) != task2) {
                                    break;
                                }
                            }
                            task = task2;
                        }
                        int i2 = WorkQueue.consumerIndex$FU.get(workQueue);
                        int i3 = WorkQueue.producerIndex$FU.get(workQueue);
                        while (true) {
                            if (i2 == i3 || WorkQueue.blockingTasksInBuffer$FU.get(workQueue) == 0) {
                                break;
                            }
                            i3--;
                            Task tryExtractFromTheMiddle = workQueue.tryExtractFromTheMiddle(i3, true);
                            if (tryExtractFromTheMiddle != null) {
                                task = tryExtractFromTheMiddle;
                                break;
                            }
                        }
                        if (task == null) {
                            Task task3 = (Task) coroutineScheduler.globalBlockingQueue.removeFirstOrNull();
                            if (task3 == null) {
                                return trySteal(1);
                            }
                            return task3;
                        }
                        return task;
                    }
                } while (!CoroutineScheduler.controlState$FU.compareAndSet(coroutineScheduler, j, j - 4398046511104L));
                this.state = 1;
            }
            if (z) {
                if (nextInt(coroutineScheduler.corePoolSize * 2) != 0) {
                    z2 = false;
                }
                if (z2 && (pollGlobalQueues2 = pollGlobalQueues()) != null) {
                    return pollGlobalQueues2;
                }
                workQueue.getClass();
                Task task4 = (Task) WorkQueue.lastScheduledTask$FU.getAndSet(workQueue, null);
                if (task4 == null) {
                    task4 = workQueue.pollBuffer();
                }
                if (task4 != null) {
                    return task4;
                }
                if (!z2 && (pollGlobalQueues = pollGlobalQueues()) != null) {
                    return pollGlobalQueues;
                }
            } else {
                Task pollGlobalQueues3 = pollGlobalQueues();
                if (pollGlobalQueues3 != null) {
                    return pollGlobalQueues3;
                }
            }
            return trySteal(3);
        }

        public final int getIndexInArray() {
            return this.indexInArray;
        }

        public final Object getNextParkedWorker() {
            return this.nextParkedWorker;
        }

        public final int nextInt(int i) {
            int i2 = this.rngState;
            int i3 = i2 ^ (i2 << 13);
            int i4 = i3 ^ (i3 >> 17);
            int i5 = i4 ^ (i4 << 5);
            this.rngState = i5;
            int i6 = i - 1;
            if ((i6 & i) == 0) {
                return i5 & i6;
            }
            return (i5 & Integer.MAX_VALUE) % i;
        }

        public final Task pollGlobalQueues() {
            int nextInt = nextInt(2);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            if (nextInt == 0) {
                Task task = (Task) coroutineScheduler.globalCpuQueue.removeFirstOrNull();
                if (task != null) {
                    return task;
                }
                return (Task) coroutineScheduler.globalBlockingQueue.removeFirstOrNull();
            }
            Task task2 = (Task) coroutineScheduler.globalBlockingQueue.removeFirstOrNull();
            if (task2 != null) {
                return task2;
            }
            return (Task) coroutineScheduler.globalCpuQueue.removeFirstOrNull();
        }

        /* JADX WARN: Code restructure failed: missing block: B:82:0x0004, code lost:
        
            continue;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() {
            long j;
            boolean z;
            loop0: while (true) {
                boolean z2 = false;
                while (CoroutineScheduler._isTerminated$FU.get(CoroutineScheduler.this) == 0 && this.state != 5) {
                    Task findTask = findTask(this.mayHaveLocalTasks);
                    if (findTask != null) {
                        this.minDelayUntilStealableTaskNs = 0L;
                        CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
                        int i = findTask.taskContext.taskMode;
                        this.terminationDeadline = 0L;
                        if (this.state == 3) {
                            this.state = 2;
                        }
                        if (i != 0 && tryReleaseCpu(2) && !coroutineScheduler.tryUnpark() && !coroutineScheduler.tryCreateWorker(CoroutineScheduler.controlState$FU.get(coroutineScheduler))) {
                            coroutineScheduler.tryUnpark();
                        }
                        try {
                            findTask.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        if (i != 0) {
                            CoroutineScheduler.controlState$FU.addAndGet(coroutineScheduler, -2097152L);
                            if (this.state != 5) {
                                this.state = 4;
                            }
                        }
                    } else {
                        this.mayHaveLocalTasks = false;
                        if (this.minDelayUntilStealableTaskNs != 0) {
                            if (!z2) {
                                z2 = true;
                            } else {
                                tryReleaseCpu(3);
                                Thread.interrupted();
                                LockSupport.parkNanos(this.minDelayUntilStealableTaskNs);
                                this.minDelayUntilStealableTaskNs = 0L;
                            }
                        } else {
                            Object obj = this.nextParkedWorker;
                            SafeFlow safeFlow = CoroutineScheduler.NOT_IN_STACK;
                            if (obj != safeFlow) {
                                workerCtl$FU.set(this, -1);
                                while (this.nextParkedWorker != CoroutineScheduler.NOT_IN_STACK) {
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = workerCtl$FU;
                                    if (atomicIntegerFieldUpdater.get(this) == -1) {
                                        CoroutineScheduler coroutineScheduler2 = CoroutineScheduler.this;
                                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = CoroutineScheduler._isTerminated$FU;
                                        if (atomicIntegerFieldUpdater2.get(coroutineScheduler2) == 0 && this.state != 5) {
                                            tryReleaseCpu(3);
                                            Thread.interrupted();
                                            if (this.terminationDeadline == 0) {
                                                j = 2097151;
                                                this.terminationDeadline = System.nanoTime() + CoroutineScheduler.this.idleWorkerKeepAliveNs;
                                            } else {
                                                j = 2097151;
                                            }
                                            LockSupport.parkNanos(CoroutineScheduler.this.idleWorkerKeepAliveNs);
                                            if (System.nanoTime() - this.terminationDeadline >= 0) {
                                                this.terminationDeadline = 0L;
                                                CoroutineScheduler coroutineScheduler3 = CoroutineScheduler.this;
                                                synchronized (coroutineScheduler3.workers) {
                                                    try {
                                                        if (atomicIntegerFieldUpdater2.get(coroutineScheduler3) != 0) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        if (!z) {
                                                            AtomicLongFieldUpdater atomicLongFieldUpdater = CoroutineScheduler.controlState$FU;
                                                            if (((int) (atomicLongFieldUpdater.get(coroutineScheduler3) & j)) > coroutineScheduler3.corePoolSize) {
                                                                if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                                    int i2 = this.indexInArray;
                                                                    setIndexInArray(0);
                                                                    coroutineScheduler3.parkedWorkersStackTopUpdate(this, i2, 0);
                                                                    int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(coroutineScheduler3) & j);
                                                                    if (andDecrement != i2) {
                                                                        Object obj2 = coroutineScheduler3.workers.get(andDecrement);
                                                                        Intrinsics.checkNotNull(obj2);
                                                                        Worker worker = (Worker) obj2;
                                                                        coroutineScheduler3.workers.setSynchronized(i2, worker);
                                                                        worker.setIndexInArray(i2);
                                                                        coroutineScheduler3.parkedWorkersStackTopUpdate(worker, andDecrement, i2);
                                                                    }
                                                                    coroutineScheduler3.workers.setSynchronized(andDecrement, null);
                                                                    this.state = 5;
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th2) {
                                                        throw th2;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                CoroutineScheduler coroutineScheduler4 = CoroutineScheduler.this;
                                if (this.nextParkedWorker == safeFlow) {
                                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = CoroutineScheduler.parkedWorkersStack$FU;
                                    while (true) {
                                        long j2 = atomicLongFieldUpdater2.get(coroutineScheduler4);
                                        int i3 = this.indexInArray;
                                        this.nextParkedWorker = coroutineScheduler4.workers.get((int) (j2 & 2097151));
                                        CoroutineScheduler coroutineScheduler5 = coroutineScheduler4;
                                        if (CoroutineScheduler.parkedWorkersStack$FU.compareAndSet(coroutineScheduler5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                            break;
                                        } else {
                                            coroutineScheduler4 = coroutineScheduler5;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            tryReleaseCpu(5);
        }

        public final void setIndexInArray(int i) {
            String valueOf;
            StringBuilder sb = new StringBuilder();
            sb.append(CoroutineScheduler.this.schedulerName);
            sb.append("-worker-");
            if (i == 0) {
                valueOf = "TERMINATED";
            } else {
                valueOf = String.valueOf(i);
            }
            sb.append(valueOf);
            setName(sb.toString());
            this.indexInArray = i;
        }

        public final void setNextParkedWorker(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean tryReleaseCpu(int i) {
            int i2 = this.state;
            boolean z = true;
            if (i2 != 1) {
                z = false;
            }
            if (z) {
                CoroutineScheduler.controlState$FU.addAndGet(CoroutineScheduler.this, 4398046511104L);
            }
            if (i2 != i) {
                this.state = i;
            }
            return z;
        }

        public final Task trySteal(int i) {
            boolean z;
            long j;
            Task task;
            long j2;
            long j3;
            Task task2;
            int i2;
            AtomicLongFieldUpdater atomicLongFieldUpdater = CoroutineScheduler.controlState$FU;
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            int i3 = (int) (atomicLongFieldUpdater.get(coroutineScheduler) & 2097151);
            Task task3 = null;
            if (i3 < 2) {
                return null;
            }
            int nextInt = nextInt(i3);
            int i4 = 0;
            long j4 = Long.MAX_VALUE;
            while (i4 < i3) {
                nextInt++;
                if (nextInt > i3) {
                    nextInt = 1;
                }
                Worker worker = (Worker) coroutineScheduler.workers.get(nextInt);
                if (worker != null && worker != this) {
                    WorkQueue workQueue = worker.localQueue;
                    if (i == 3) {
                        task = workQueue.pollBuffer();
                        j = 0;
                    } else {
                        workQueue.getClass();
                        int i5 = WorkQueue.consumerIndex$FU.get(workQueue);
                        int i6 = WorkQueue.producerIndex$FU.get(workQueue);
                        if (i == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        while (true) {
                            if (i5 != i6) {
                                j = 0;
                                if (!z || WorkQueue.blockingTasksInBuffer$FU.get(workQueue) != 0) {
                                    int i7 = i5 + 1;
                                    task = workQueue.tryExtractFromTheMiddle(i5, z);
                                    if (task != null) {
                                        break;
                                    }
                                    i5 = i7;
                                } else {
                                    break;
                                }
                            } else {
                                j = 0;
                                break;
                            }
                        }
                        task = task3;
                    }
                    Ref$ObjectRef ref$ObjectRef = this.stolenTask;
                    if (task != null) {
                        ref$ObjectRef.element = task;
                        task2 = task3;
                        j3 = -1;
                        j2 = -1;
                    } else {
                        while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = WorkQueue.lastScheduledTask$FU;
                            Task task4 = (Task) atomicReferenceFieldUpdater.get(workQueue);
                            if (task4 == null) {
                                j2 = -1;
                                break;
                            }
                            j2 = -1;
                            if (task4.taskContext.taskMode == 1) {
                                i2 = 1;
                            } else {
                                i2 = 2;
                            }
                            if ((i2 & i) == 0) {
                                break;
                            }
                            TasksKt.schedulerTimeSource.getClass();
                            WorkQueue workQueue2 = workQueue;
                            long nanoTime = System.nanoTime() - task4.submissionTime;
                            long j5 = TasksKt.WORK_STEALING_TIME_RESOLUTION_NS;
                            if (nanoTime < j5) {
                                j3 = j5 - nanoTime;
                                task2 = null;
                                break;
                            }
                            do {
                                task2 = null;
                                if (atomicReferenceFieldUpdater.compareAndSet(workQueue2, task4, null)) {
                                    ref$ObjectRef.element = task4;
                                    j3 = -1;
                                    break;
                                }
                            } while (atomicReferenceFieldUpdater.get(workQueue2) == task4);
                            workQueue = workQueue2;
                            task3 = null;
                        }
                        j3 = -2;
                        task2 = task3;
                    }
                    if (j3 == j2) {
                        Task task5 = (Task) ref$ObjectRef.element;
                        ref$ObjectRef.element = task2;
                        return task5;
                    }
                    if (j3 > j) {
                        j4 = Math.min(j4, j3);
                    }
                }
                i4++;
                task3 = null;
            }
            if (j4 == Long.MAX_VALUE) {
                j4 = 0;
            }
            this.minDelayUntilStealableTaskNs = j4;
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r4v11, types: [kotlinx.coroutines.scheduling.GlobalQueue, kotlinx.coroutines.internal.LockFreeTaskQueue] */
    /* JADX WARN: Type inference failed for: r4v12, types: [kotlinx.coroutines.scheduling.GlobalQueue, kotlinx.coroutines.internal.LockFreeTaskQueue] */
    public CoroutineScheduler(int i, int i2, long j, String str) {
        this.corePoolSize = i;
        this.maxPoolSize = i2;
        this.idleWorkerKeepAliveNs = j;
        this.schedulerName = str;
        if (i >= 1) {
            if (i2 >= i) {
                if (i2 <= 2097150) {
                    if (j > 0) {
                        this.globalCpuQueue = new LockFreeTaskQueue();
                        this.globalBlockingQueue = new LockFreeTaskQueue();
                        this.workers = new ResizableAtomicArray((i + 1) * 2);
                        this.controlState = i << 42;
                        this._isTerminated = 0;
                        return;
                    }
                    throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
                }
                throw new IllegalArgumentException(("Max pool size " + i2 + " should not exceed maximal supported number of threads 2097150").toString());
            }
            throw new IllegalArgumentException(("Max pool size " + i2 + " should be greater than or equals to core pool size " + i).toString());
        }
        throw new IllegalArgumentException(("Core pool size " + i + " should be at least 1").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0086, code lost:
    
        if (r1 == null) goto L39;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        Worker worker;
        int i;
        Task task;
        if (!_isTerminated$FU.compareAndSet(this, 0, 1)) {
            return;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof Worker) {
            worker = (Worker) currentThread;
        } else {
            worker = null;
        }
        if (worker == null || !Intrinsics.areEqual(CoroutineScheduler.this, this)) {
            worker = null;
        }
        synchronized (this.workers) {
            i = (int) (controlState$FU.get(this) & 2097151);
        }
        if (1 <= i) {
            int i2 = 1;
            while (true) {
                Object obj = this.workers.get(i2);
                Intrinsics.checkNotNull(obj);
                Worker worker2 = (Worker) obj;
                if (worker2 != worker) {
                    while (worker2.isAlive()) {
                        LockSupport.unpark(worker2);
                        worker2.join(10000L);
                    }
                    WorkQueue workQueue = worker2.localQueue;
                    GlobalQueue globalQueue = this.globalBlockingQueue;
                    workQueue.getClass();
                    Task task2 = (Task) WorkQueue.lastScheduledTask$FU.getAndSet(workQueue, null);
                    if (task2 != null) {
                        globalQueue.addLast(task2);
                    }
                    while (true) {
                        Task pollBuffer = workQueue.pollBuffer();
                        if (pollBuffer == null) {
                            break;
                        } else {
                            globalQueue.addLast(pollBuffer);
                        }
                    }
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.globalBlockingQueue.close();
        this.globalCpuQueue.close();
        while (true) {
            if (worker != null) {
                task = worker.findTask(true);
            }
            task = (Task) this.globalCpuQueue.removeFirstOrNull();
            if (task == null && (task = (Task) this.globalBlockingQueue.removeFirstOrNull()) == null) {
                break;
            }
            try {
                task.run();
            } catch (Throwable th) {
                Thread currentThread2 = Thread.currentThread();
                currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
            }
        }
        if (worker != null) {
            worker.tryReleaseCpu(5);
        }
        parkedWorkersStack$FU.set(this, 0L);
        controlState$FU.set(this, 0L);
    }

    public final int createNewWorker() {
        boolean z;
        synchronized (this.workers) {
            try {
                if (_isTerminated$FU.get(this) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = controlState$FU;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.corePoolSize) {
                    return 0;
                }
                if (i >= this.maxPoolSize) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 > 0 && this.workers.get(i3) == null) {
                    Worker worker = new Worker(i3);
                    this.workers.setSynchronized(i3, worker);
                    if (i3 == ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                        int i4 = i2 + 1;
                        worker.start();
                        return i4;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalArgumentException("Failed requirement.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void dispatch(Runnable runnable, TaskContextImpl taskContextImpl) {
        Task taskImpl;
        boolean z;
        long j;
        Worker worker;
        boolean addLast;
        int i;
        TasksKt.schedulerTimeSource.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof Task) {
            taskImpl = (Task) runnable;
            taskImpl.submissionTime = nanoTime;
            taskImpl.taskContext = taskContextImpl;
        } else {
            taskImpl = new TaskImpl(runnable, nanoTime, taskContextImpl);
        }
        if (taskImpl.taskContext.taskMode == 1) {
            z = true;
        } else {
            z = false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = controlState$FU;
        if (z) {
            j = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof Worker) {
            worker = (Worker) currentThread;
        } else {
            worker = null;
        }
        if (worker == null || !Intrinsics.areEqual(CoroutineScheduler.this, this)) {
            worker = null;
        }
        if (worker != null && (i = worker.state) != 5 && (taskImpl.taskContext.taskMode != 0 || i != 2)) {
            worker.mayHaveLocalTasks = true;
            WorkQueue workQueue = worker.localQueue;
            workQueue.getClass();
            taskImpl = (Task) WorkQueue.lastScheduledTask$FU.getAndSet(workQueue, taskImpl);
            if (taskImpl == null) {
                taskImpl = null;
            } else {
                AtomicReferenceArray atomicReferenceArray = workQueue.buffer;
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = WorkQueue.producerIndex$FU;
                if (atomicIntegerFieldUpdater.get(workQueue) - WorkQueue.consumerIndex$FU.get(workQueue) != 127) {
                    if (taskImpl.taskContext.taskMode == 1) {
                        WorkQueue.blockingTasksInBuffer$FU.incrementAndGet(workQueue);
                    }
                    int i2 = atomicIntegerFieldUpdater.get(workQueue) & 127;
                    while (atomicReferenceArray.get(i2) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(i2, taskImpl);
                    atomicIntegerFieldUpdater.incrementAndGet(workQueue);
                    taskImpl = null;
                }
            }
        }
        if (taskImpl != null) {
            if (taskImpl.taskContext.taskMode == 1) {
                addLast = this.globalBlockingQueue.addLast(taskImpl);
            } else {
                addLast = this.globalCpuQueue.addLast(taskImpl);
            }
            if (!addLast) {
                throw new RejectedExecutionException(this.schedulerName + " was terminated");
            }
        }
        if (z) {
            if (!tryUnpark() && !tryCreateWorker(j)) {
                tryUnpark();
                return;
            }
            return;
        }
        if (tryUnpark() || tryCreateWorker(atomicLongFieldUpdater.get(this))) {
            return;
        }
        tryUnpark();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        dispatch(runnable, TasksKt.NonBlockingContext);
    }

    public final void parkedWorkersStackTopUpdate(Worker worker, int i, int i2) {
        while (true) {
            long j = parkedWorkersStack$FU.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object nextParkedWorker = worker.getNextParkedWorker();
                    while (true) {
                        if (nextParkedWorker == NOT_IN_STACK) {
                            i3 = -1;
                            break;
                        }
                        if (nextParkedWorker == null) {
                            i3 = 0;
                            break;
                        }
                        Worker worker2 = (Worker) nextParkedWorker;
                        int indexInArray = worker2.getIndexInArray();
                        if (indexInArray != 0) {
                            i3 = indexInArray;
                            break;
                        }
                        nextParkedWorker = worker2.getNextParkedWorker();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                if (parkedWorkersStack$FU.compareAndSet(this, j, i3 | j2)) {
                    return;
                }
            }
        }
    }

    public final String toString() {
        int i;
        ArrayList arrayList = new ArrayList();
        ResizableAtomicArray resizableAtomicArray = this.workers;
        int currentLength = resizableAtomicArray.currentLength();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 1; i7 < currentLength; i7++) {
            Worker worker = (Worker) resizableAtomicArray.get(i7);
            if (worker != null) {
                WorkQueue workQueue = worker.localQueue;
                workQueue.getClass();
                if (WorkQueue.lastScheduledTask$FU.get(workQueue) != null) {
                    i = (WorkQueue.producerIndex$FU.get(workQueue) - WorkQueue.consumerIndex$FU.get(workQueue)) + 1;
                } else {
                    i = WorkQueue.producerIndex$FU.get(workQueue) - WorkQueue.consumerIndex$FU.get(workQueue);
                }
                int ordinal = SolverVariable$Type$EnumUnboxingSharedUtility.ordinal(worker.state);
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            if (ordinal != 3) {
                                if (ordinal == 4) {
                                    i6++;
                                }
                            } else {
                                i5++;
                                if (i > 0) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(i);
                                    sb.append('d');
                                    arrayList.add(sb.toString());
                                }
                            }
                        } else {
                            i4++;
                        }
                    } else {
                        i3++;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(i);
                        sb2.append('b');
                        arrayList.add(sb2.toString());
                    }
                } else {
                    i2++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(i);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                }
            }
        }
        long j = controlState$FU.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.schedulerName);
        sb4.append('@');
        sb4.append(AwaitKt.getHexAddress(this));
        sb4.append("[Pool Size {core = ");
        int i8 = this.corePoolSize;
        sb4.append(i8);
        sb4.append(", max = ");
        sb4.append(this.maxPoolSize);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i2);
        sb4.append(", blocking = ");
        sb4.append(i3);
        sb4.append(", parked = ");
        sb4.append(i4);
        sb4.append(", dormant = ");
        sb4.append(i5);
        sb4.append(", terminated = ");
        sb4.append(i6);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.globalCpuQueue.getSize());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.globalBlockingQueue.getSize());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i8 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }

    public final boolean tryCreateWorker(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.corePoolSize;
        if (i < i2) {
            int createNewWorker = createNewWorker();
            if (createNewWorker == 1 && i2 > 1) {
                createNewWorker();
            }
            if (createNewWorker > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean tryUnpark() {
        SafeFlow safeFlow;
        int i;
        while (true) {
            long j = parkedWorkersStack$FU.get(this);
            Worker worker = (Worker) this.workers.get((int) (2097151 & j));
            if (worker == null) {
                worker = null;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object nextParkedWorker = worker.getNextParkedWorker();
                while (true) {
                    safeFlow = NOT_IN_STACK;
                    if (nextParkedWorker == safeFlow) {
                        i = -1;
                        break;
                    }
                    if (nextParkedWorker == null) {
                        i = 0;
                        break;
                    }
                    Worker worker2 = (Worker) nextParkedWorker;
                    i = worker2.getIndexInArray();
                    if (i != 0) {
                        break;
                    }
                    nextParkedWorker = worker2.getNextParkedWorker();
                }
                if (i >= 0) {
                    if (parkedWorkersStack$FU.compareAndSet(this, j, i | j2)) {
                        worker.setNextParkedWorker(safeFlow);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (worker == null) {
                return false;
            }
            if (Worker.workerCtl$FU.compareAndSet(worker, -1, 0)) {
                LockSupport.unpark(worker);
                return true;
            }
        }
    }
}
