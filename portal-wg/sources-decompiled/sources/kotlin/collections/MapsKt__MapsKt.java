package kotlin.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class MapsKt__MapsKt extends ResultKt {
    public static Object getValue(Map map, Enum r3) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Object obj = map.get(r3);
        if (obj == null && !map.containsKey(r3)) {
            throw new NoSuchElementException("Key " + r3 + " is missing in the map.");
        }
        return obj;
    }

    public static int mapCapacity(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map mapOf(Pair... pairArr) {
        if (pairArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(mapCapacity(pairArr.length));
            for (Pair pair : pairArr) {
                linkedHashMap.put(pair.first, pair.second);
            }
            return linkedHashMap;
        }
        return EmptyMap.INSTANCE;
    }

    public static Map toMap(ArrayList arrayList) {
        int size = arrayList.size();
        if (size != 0) {
            if (size != 1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(mapCapacity(arrayList.size()));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    linkedHashMap.put(pair.first, pair.second);
                }
                return linkedHashMap;
            }
            Pair pair2 = (Pair) arrayList.get(0);
            Intrinsics.checkNotNullParameter(pair2, "pair");
            Map singletonMap = Collections.singletonMap(pair2.first, pair2.second);
            Intrinsics.checkNotNullExpressionValue(singletonMap, "singletonMap(...)");
            return singletonMap;
        }
        return EmptyMap.INSTANCE;
    }
}
