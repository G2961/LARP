package androidx.core.util;

import androidx.constraintlayout.core.ArrayRow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class Pools$SimplePool {
    public final Object[] mPool;
    public int mPoolSize;

    public Pools$SimplePool(int i) {
        if (i > 0) {
            this.mPool = new Object[i];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    public Object acquire() {
        int i = this.mPoolSize;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.mPool;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.mPoolSize = i - 1;
        return obj;
    }

    public void release(ArrayRow arrayRow) {
        int i = this.mPoolSize;
        Object[] objArr = this.mPool;
        if (i < objArr.length) {
            objArr[i] = arrayRow;
            this.mPoolSize = i + 1;
        }
    }

    public Pools$SimplePool() {
        this.mPool = new Object[256];
    }

    public boolean release(Object obj) {
        int i = 0;
        while (true) {
            int i2 = this.mPoolSize;
            Object[] objArr = this.mPool;
            if (i < i2) {
                if (objArr[i] == obj) {
                    throw new IllegalStateException("Already in the pool!");
                }
                i++;
            } else {
                if (i2 >= objArr.length) {
                    return false;
                }
                objArr[i2] = obj;
                this.mPoolSize = i2 + 1;
                return true;
            }
        }
    }
}
