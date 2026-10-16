package androidx.appcompat.app;

import com.portal.wg.lite.QuickTileService$$ExternalSyntheticLambda0;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class AppLocalesStorageHelper$SerialExecutor implements Executor {
    public Runnable mActive;
    public final AppLocalesStorageHelper$ThreadPerTaskExecutor mExecutor;
    public final Object mLock = new Object();
    public final ArrayDeque mTasks = new ArrayDeque();

    public AppLocalesStorageHelper$SerialExecutor(AppLocalesStorageHelper$ThreadPerTaskExecutor appLocalesStorageHelper$ThreadPerTaskExecutor) {
        this.mExecutor = appLocalesStorageHelper$ThreadPerTaskExecutor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.mLock) {
            try {
                this.mTasks.add(new QuickTileService$$ExternalSyntheticLambda0(this, 1, runnable));
                if (this.mActive == null) {
                    scheduleNext();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void scheduleNext() {
        synchronized (this.mLock) {
            try {
                Runnable runnable = (Runnable) this.mTasks.poll();
                this.mActive = runnable;
                if (runnable != null) {
                    this.mExecutor.execute(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
