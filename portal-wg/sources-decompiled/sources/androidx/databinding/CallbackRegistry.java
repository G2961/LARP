package androidx.databinding;

import androidx.core.os.BundleKt;
import java.util.ArrayList;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class CallbackRegistry implements Cloneable {
    public ArrayList mCallbacks = new ArrayList();
    public long mFirst64Removed = 0;
    public int mNotificationLevel;
    public final BundleKt mNotifier;
    public long[] mRemainderRemoved;

    public CallbackRegistry(BundleKt bundleKt) {
        this.mNotifier = bundleKt;
    }

    public final synchronized void add(Object obj) {
        try {
            if (obj != null) {
                int lastIndexOf = this.mCallbacks.lastIndexOf(obj);
                if (lastIndexOf >= 0) {
                    if (isRemoved(lastIndexOf)) {
                    }
                }
                this.mCallbacks.add(obj);
            } else {
                throw new IllegalArgumentException("callback cannot be null");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Object clone() {
        CallbackRegistry callbackRegistry;
        CloneNotSupportedException e;
        synchronized (this) {
            try {
                callbackRegistry = (CallbackRegistry) super.clone();
            } catch (CloneNotSupportedException e2) {
                callbackRegistry = null;
                e = e2;
            }
            try {
                callbackRegistry.mFirst64Removed = 0L;
                callbackRegistry.mRemainderRemoved = null;
                callbackRegistry.mNotificationLevel = 0;
                callbackRegistry.mCallbacks = new ArrayList();
                int size = this.mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    if (!isRemoved(i)) {
                        callbackRegistry.mCallbacks.add(this.mCallbacks.get(i));
                    }
                }
            } catch (CloneNotSupportedException e3) {
                e = e3;
                e.printStackTrace();
                return callbackRegistry;
            }
        }
        return callbackRegistry;
    }

    public final boolean isRemoved(int i) {
        int i2;
        if (i < 64) {
            if (((1 << i) & this.mFirst64Removed) != 0) {
                return true;
            }
            return false;
        }
        long[] jArr = this.mRemainderRemoved;
        if (jArr == null || (i2 = (i / 64) - 1) >= jArr.length) {
            return false;
        }
        if (((1 << (i % 64)) & jArr[i2]) != 0) {
            return true;
        }
        return false;
    }

    public synchronized void notifyCallbacks(Object obj, int i, Object obj2) {
        try {
            try {
                this.mNotificationLevel++;
                int size = this.mCallbacks.size();
                int length = this.mRemainderRemoved == null ? -1 : r0.length - 1;
                notifyRemainder(obj, i, obj2, length);
                notifyCallbacks(obj, i, obj2, (length + 2) * 64, size, 0L);
                int i2 = this.mNotificationLevel - 1;
                this.mNotificationLevel = i2;
                if (i2 == 0) {
                    long[] jArr = this.mRemainderRemoved;
                    if (jArr != null) {
                        for (int length2 = jArr.length - 1; length2 >= 0; length2--) {
                            long j = this.mRemainderRemoved[length2];
                            if (j != 0) {
                                removeRemovedCallbacks((length2 + 1) * 64, j);
                                this.mRemainderRemoved[length2] = 0;
                            }
                        }
                    }
                    long j2 = this.mFirst64Removed;
                    if (j2 != 0) {
                        removeRemovedCallbacks(0, j2);
                        this.mFirst64Removed = 0L;
                    }
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void notifyRemainder(Object obj, int i, Object obj2, int i2) {
        if (i2 < 0) {
            notifyCallbacks(obj, i, obj2, 0, Math.min(64, this.mCallbacks.size()), this.mFirst64Removed);
            return;
        }
        long j = this.mRemainderRemoved[i2];
        int i3 = (i2 + 1) * 64;
        int min = Math.min(this.mCallbacks.size(), i3 + 64);
        notifyRemainder(obj, i, obj2, i2 - 1);
        notifyCallbacks(obj, i, obj2, i3, min, j);
    }

    public final synchronized void remove(Object obj) {
        try {
            if (this.mNotificationLevel == 0) {
                this.mCallbacks.remove(obj);
            } else {
                int lastIndexOf = this.mCallbacks.lastIndexOf(obj);
                if (lastIndexOf >= 0) {
                    setRemovalBit(lastIndexOf);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void removeRemovedCallbacks(int i, long j) {
        long j2 = Long.MIN_VALUE;
        for (int i2 = i + 63; i2 >= i; i2--) {
            if ((j & j2) != 0) {
                this.mCallbacks.remove(i2);
            }
            j2 >>>= 1;
        }
    }

    public final void setRemovalBit(int i) {
        if (i < 64) {
            this.mFirst64Removed = (1 << i) | this.mFirst64Removed;
            return;
        }
        int i2 = (i / 64) - 1;
        long[] jArr = this.mRemainderRemoved;
        if (jArr == null) {
            this.mRemainderRemoved = new long[this.mCallbacks.size() / 64];
        } else if (jArr.length <= i2) {
            long[] jArr2 = new long[this.mCallbacks.size() / 64];
            long[] jArr3 = this.mRemainderRemoved;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.mRemainderRemoved = jArr2;
        }
        long j = 1 << (i % 64);
        long[] jArr4 = this.mRemainderRemoved;
        jArr4[i2] = j | jArr4[i2];
    }

    public final void notifyCallbacks(Object obj, int i, Object obj2, int i2, int i3, long j) {
        long j2 = 1;
        while (i2 < i3) {
            if ((j & j2) == 0) {
                this.mNotifier.onNotifyCallback(i, this.mCallbacks.get(i2), obj, obj2);
            }
            j2 <<= 1;
            i2++;
        }
    }
}
