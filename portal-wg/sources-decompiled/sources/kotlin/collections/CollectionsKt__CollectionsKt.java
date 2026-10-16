package kotlin.collections;

import java.util.Arrays;
import java.util.List;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class CollectionsKt__CollectionsKt extends ResultKt {
    public static int getLastIndex(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return list.size() - 1;
    }

    public static List listOf(Object... objArr) {
        if (objArr.length > 0) {
            List asList = Arrays.asList(objArr);
            Intrinsics.checkNotNullExpressionValue(asList, "asList(...)");
            return asList;
        }
        return EmptyList.INSTANCE;
    }
}
