package com.portal.wg.lite.databinding;

import com.portal.wg.lite.model.TunnelComparator;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.Spliterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ObservableSortedKeyedArrayList extends ObservableKeyedArrayList {
    public final TunnelComparator comparator = TunnelComparator.INSTANCE;
    public final transient KeyList keyList = new KeyList(this);

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class KeyList extends AbstractList implements Set, KMappedMarker {
        public final ObservableSortedKeyedArrayList list;

        public KeyList(ObservableSortedKeyedArrayList observableSortedKeyedArrayList) {
            this.list = observableSortedKeyedArrayList;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i) {
            return ((Keyed) this.list.get(i)).getKey();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Set
        public final int size() {
            return this.list.size();
        }

        @Override // java.util.Collection, java.lang.Iterable, java.util.List, java.util.Set
        public final Spliterator spliterator() {
            Spliterator spliterator = super.spliterator();
            Intrinsics.checkNotNullExpressionValue(spliterator, "spliterator(...)");
            return spliterator;
        }
    }

    @Override // androidx.databinding.ObservableArrayList, java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator it = elements.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (add((Keyed) it.next())) {
                z = true;
            }
        }
        return z;
    }

    public final int indexOfKey(Object obj) {
        int binarySearch = Collections.binarySearch(this.keyList, obj, this.comparator);
        if (binarySearch >= 0) {
            return binarySearch;
        }
        return -1;
    }

    @Override // androidx.databinding.ObservableArrayList, java.util.ArrayList, java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        Keyed element = (Keyed) obj;
        Intrinsics.checkNotNullParameter(element, "element");
        String key = element.getKey();
        String key2 = ((Keyed) get(i)).getKey();
        if (this.comparator.compare(key, key2) != 0 && ((-Collections.binarySearch(this.keyList, element.getKey(), r2)) - 1 < i || i2 > i + 1)) {
            throw new IndexOutOfBoundsException("Wrong index given for element");
        }
        Object obj2 = super.set(i, element);
        Intrinsics.checkNotNullExpressionValue(obj2, "set(...)");
        return (Keyed) obj2;
    }

    @Override // androidx.databinding.ObservableArrayList, java.util.ArrayList, java.util.AbstractList, java.util.List
    public final void add(int i, Keyed element) {
        Intrinsics.checkNotNullParameter(element, "element");
        int i2 = (-Collections.binarySearch(this.keyList, element.getKey(), this.comparator)) - 1;
        if (i2 < 0) {
            throw new IllegalArgumentException("Element with same key already exists in list");
        }
        if (i2 == i) {
            super.add(i, (Object) element);
            return;
        }
        throw new IndexOutOfBoundsException("Wrong index given for element");
    }

    @Override // androidx.databinding.ObservableArrayList, java.util.ArrayList, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            add(i, (Keyed) it.next());
            i++;
        }
        return true;
    }

    @Override // androidx.databinding.ObservableArrayList, java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Keyed element) {
        Intrinsics.checkNotNullParameter(element, "element");
        int i = (-Collections.binarySearch(this.keyList, element.getKey(), this.comparator)) - 1;
        if (i < 0) {
            if (element == get((-i) - 1)) {
                return false;
            }
            throw new IllegalArgumentException("Element with same key already exists in list");
        }
        super.add(i, (Object) element);
        return true;
    }
}
