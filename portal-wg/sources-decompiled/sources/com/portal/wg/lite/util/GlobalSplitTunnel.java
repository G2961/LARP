package com.portal.wg.lite.util;

import com.portal.wg.lite.config.Config;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.LinesIterator;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class GlobalSplitTunnel {
    public static final GlobalSplitTunnel INSTANCE = new Object();

    public static Config buildConfigWithApps(Config config, Set apps, boolean z) {
        Iterable iterable;
        String str;
        int i;
        boolean equalsIgnoreCase;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(apps, "apps");
        try {
            String awgQuickString = config.toAwgQuickString();
            Intrinsics.checkNotNull(awgQuickString);
            LinesIterator linesIterator = new LinesIterator(awgQuickString);
            if (!linesIterator.hasNext()) {
                iterable = EmptyList.INSTANCE;
            } else {
                Object next = linesIterator.next();
                if (!linesIterator.hasNext()) {
                    iterable = ResultKt.listOf(next);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(next);
                    while (linesIterator.hasNext()) {
                        arrayList.add(linesIterator.next());
                    }
                    iterable = arrayList;
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = iterable.iterator();
            while (true) {
                str = "IncludedApplications";
                i = 1;
                if (!it.hasNext()) {
                    break;
                }
                Object next2 = it.next();
                String obj = StringsKt__StringsKt.trim((String) next2).toString();
                if (!StringsKt__StringsKt.startsWith(obj, "ExcludedApplications", true) && !StringsKt__StringsKt.startsWith(obj, "IncludedApplications", true)) {
                    arrayList2.add(next2);
                }
            }
            ArrayList mutableList = CollectionsKt.toMutableList(arrayList2);
            if (!apps.isEmpty()) {
                if (z) {
                    str = "ExcludedApplications";
                }
                Iterator it2 = mutableList.iterator();
                int i2 = 0;
                while (true) {
                    if (it2.hasNext()) {
                        String obj2 = StringsKt__StringsKt.trim((String) it2.next()).toString();
                        if (obj2 == null) {
                            equalsIgnoreCase = false;
                        } else {
                            equalsIgnoreCase = obj2.equalsIgnoreCase("[Interface]");
                        }
                        if (equalsIgnoreCase) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 >= 0) {
                    i = i2 + 1;
                    while (i < mutableList.size() && !StringsKt__StringsKt.startsWith((String) mutableList.get(i), "[", false)) {
                        i++;
                    }
                }
                mutableList.add(i, str + " = " + CollectionsKt.joinToString$default(apps, ", ", null, null, null, 62));
            }
            byte[] bytes = CollectionsKt.joinToString$default(mutableList, "\n", null, null, null, 62).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return Config.parse(new ByteArrayInputStream(bytes));
        } catch (Exception unused) {
            return config;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:21:0x00a0
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a6 A[Catch: Exception -> 0x00f7, TRY_LEAVE, TryCatch #2 {Exception -> 0x00f7, blocks: (B:16:0x00a0, B:18:0x00a6, B:49:0x0054, B:50:0x0093, B:55:0x007c), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00db A[Catch: Exception -> 0x00f5, TRY_LEAVE, TryCatch #3 {Exception -> 0x00f5, blocks: (B:26:0x00cf, B:28:0x00db), top: B:25:0x00cf }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f5 -> B:15:0x00a0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object applyToAllTunnels(android.content.Context r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.portal.wg.lite.util.GlobalSplitTunnel.applyToAllTunnels(android.content.Context, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
