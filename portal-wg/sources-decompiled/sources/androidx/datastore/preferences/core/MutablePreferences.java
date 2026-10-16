package androidx.datastore.preferences.core;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class MutablePreferences {
    public final AtomicBoolean frozen;
    public final LinkedHashMap preferencesMap;

    public MutablePreferences(LinkedHashMap linkedHashMap, boolean z) {
        this.preferencesMap = linkedHashMap;
        this.frozen = new AtomicBoolean(z);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof MutablePreferences) {
            return Intrinsics.areEqual(this.preferencesMap, ((MutablePreferences) obj).preferencesMap);
        }
        return false;
    }

    public final Object get(Preferences$Key key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.preferencesMap.get(key);
    }

    public final int hashCode() {
        return this.preferencesMap.hashCode();
    }

    public final void remove(Preferences$Key key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.frozen.get()) {
            this.preferencesMap.remove(key);
            return;
        }
        throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
    }

    public final void set(Preferences$Key key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        setUnchecked$datastore_preferences_core(key, obj);
    }

    public final void setUnchecked$datastore_preferences_core(Preferences$Key key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.frozen.get()) {
            if (obj == null) {
                remove(key);
                return;
            }
            boolean z = obj instanceof Set;
            LinkedHashMap linkedHashMap = this.preferencesMap;
            if (z) {
                Set unmodifiableSet = Collections.unmodifiableSet(CollectionsKt.toSet((Iterable) obj));
                Intrinsics.checkNotNullExpressionValue(unmodifiableSet, "unmodifiableSet(value.toSet())");
                linkedHashMap.put(key, unmodifiableSet);
                return;
            }
            linkedHashMap.put(key, obj);
            return;
        }
        throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
    }

    public final String toString() {
        return CollectionsKt.joinToString$default(this.preferencesMap.entrySet(), ",\n", "{\n", "\n}", MutablePreferences$toString$1.INSTANCE, 24);
    }

    public /* synthetic */ MutablePreferences(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
