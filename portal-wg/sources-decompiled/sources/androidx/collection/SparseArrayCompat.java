package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class SparseArrayCompat implements Cloneable {
    public /* synthetic */ int[] keys;
    public /* synthetic */ int size;
    public /* synthetic */ Object[] values;

    public SparseArrayCompat() {
        int i;
        int i2 = 4;
        while (true) {
            i = 40;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (40 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 4;
        this.keys = new int[i4];
        this.values = new Object[i4];
    }

    public final void append(int i, Object obj) {
        int i2 = this.size;
        if (i2 != 0 && i <= this.keys[i2 - 1]) {
            int binarySearch = ContainerHelpersKt.binarySearch(this.size, i, this.keys);
            if (binarySearch >= 0) {
                this.values[binarySearch] = obj;
                return;
            }
            int i3 = ~binarySearch;
            int i4 = this.size;
            if (i3 < i4) {
                Object[] objArr = this.values;
                if (objArr[i3] == ArraySetKt.DELETED$1) {
                    this.keys[i3] = i;
                    objArr[i3] = obj;
                    return;
                }
            }
            if (i4 >= this.keys.length) {
                int i5 = (i4 + 1) * 4;
                int i6 = 4;
                while (true) {
                    if (i6 >= 32) {
                        break;
                    }
                    int i7 = (1 << i6) - 12;
                    if (i5 <= i7) {
                        i5 = i7;
                        break;
                    }
                    i6++;
                }
                int i8 = i5 / 4;
                int[] copyOf = Arrays.copyOf(this.keys, i8);
                Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
                this.keys = copyOf;
                Object[] copyOf2 = Arrays.copyOf(this.values, i8);
                Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(this, newSize)");
                this.values = copyOf2;
            }
            int i9 = this.size;
            if (i9 - i3 != 0) {
                int[] iArr = this.keys;
                int i10 = i3 + 1;
                ArraysKt.copyInto(i10, i3, i9, iArr, iArr);
                Object[] objArr2 = this.values;
                ArraysKt.copyInto(objArr2, objArr2, i10, i3, this.size);
            }
            this.keys[i3] = i;
            this.values[i3] = obj;
            this.size++;
            return;
        }
        if (i2 >= this.keys.length) {
            int i11 = (i2 + 1) * 4;
            int i12 = 4;
            while (true) {
                if (i12 >= 32) {
                    break;
                }
                int i13 = (1 << i12) - 12;
                if (i11 <= i13) {
                    i11 = i13;
                    break;
                }
                i12++;
            }
            int i14 = i11 / 4;
            int[] copyOf3 = Arrays.copyOf(this.keys, i14);
            Intrinsics.checkNotNullExpressionValue(copyOf3, "copyOf(this, newSize)");
            this.keys = copyOf3;
            Object[] copyOf4 = Arrays.copyOf(this.values, i14);
            Intrinsics.checkNotNullExpressionValue(copyOf4, "copyOf(this, newSize)");
            this.values = copyOf4;
        }
        this.keys[i2] = i;
        this.values[i2] = obj;
        this.size = i2 + 1;
    }

    public final Object clone() {
        Object clone = super.clone();
        Intrinsics.checkNotNull(clone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        SparseArrayCompat sparseArrayCompat = (SparseArrayCompat) clone;
        sparseArrayCompat.keys = (int[]) this.keys.clone();
        sparseArrayCompat.values = (Object[]) this.values.clone();
        return sparseArrayCompat;
    }

    public final String toString() {
        int i = this.size;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        int i2 = this.size;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(this.keys[i3]);
            sb.append('=');
            Object obj = this.values[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "buffer.toString()");
        return sb2;
    }
}
