package com.portal.wg.lite;

import android.util.Log;
import com.portal.wg.lite.model.TunnelManager$create$2;
import com.portal.wg.lite.util.NetworkType;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.AwaitKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class Application$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ Application$$ExternalSyntheticLambda1(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        Pair pair;
        Object obj4;
        int i = this.$r8$classId;
        Object obj5 = this.f$0;
        switch (i) {
            case 0:
                Application application = (Application) obj5;
                NetworkType oldType = (NetworkType) obj;
                NetworkType newType = (NetworkType) obj2;
                String str = Application.USER_AGENT;
                Intrinsics.checkNotNullParameter(oldType, "oldType");
                Intrinsics.checkNotNullParameter(newType, "newType");
                Log.i("AmneziaWG/Application", "NetworkState callback: Network changed: " + oldType + " -> " + newType);
                Log.i("AmneziaWG/Application", "onNetworkChange called: " + oldType + " -> " + newType);
                if (newType == NetworkType.NONE) {
                    Log.i("AmneziaWG/Application", "Network lost, waiting for new connection...");
                } else {
                    AwaitKt.launch$default(application.coroutineScope, null, new TunnelManager$create$2(application, oldType, newType, (Continuation) null), 3);
                }
                return Unit.INSTANCE;
            default:
                List list = (List) obj5;
                CharSequence DelimitedRangesSequence = (CharSequence) obj;
                int intValue = ((Integer) obj2).intValue();
                Intrinsics.checkNotNullParameter(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
                if (list.size() == 1) {
                    int size = list.size();
                    if (size != 0) {
                        if (size == 1) {
                            String str2 = (String) list.get(0);
                            int indexOf$default = StringsKt__StringsKt.indexOf$default(DelimitedRangesSequence, str2, intValue, 4);
                            if (indexOf$default >= 0) {
                                pair = new Pair(Integer.valueOf(indexOf$default), str2);
                                if (pair == null) {
                                    return null;
                                }
                                return new Pair(pair.first, Integer.valueOf(((String) pair.second).length()));
                            }
                            pair = null;
                            if (pair == null) {
                            }
                        } else {
                            throw new IllegalArgumentException("List has more than one element.");
                        }
                    } else {
                        throw new NoSuchElementException("List is empty.");
                    }
                } else {
                    if (intValue < 0) {
                        intValue = 0;
                    }
                    boolean z = DelimitedRangesSequence instanceof String;
                    int i2 = new IntProgression(intValue, DelimitedRangesSequence.length(), 1).last;
                    if (z) {
                        if (intValue <= i2) {
                            int i3 = intValue;
                            while (true) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        obj4 = it.next();
                                        String str3 = (String) obj4;
                                        if (StringsKt__StringsKt.regionMatches(0, i3, str3.length(), str3, (String) DelimitedRangesSequence, false)) {
                                        }
                                    } else {
                                        obj4 = null;
                                    }
                                }
                                String str4 = (String) obj4;
                                if (str4 != null) {
                                    pair = new Pair(Integer.valueOf(i3), str4);
                                } else if (i3 != i2) {
                                    i3++;
                                }
                            }
                        }
                        pair = null;
                        if (pair == null) {
                        }
                    } else {
                        if (intValue <= i2) {
                            while (true) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        obj3 = it2.next();
                                        String str5 = (String) obj3;
                                        if (StringsKt__StringsKt.regionMatchesImpl(str5, DelimitedRangesSequence, intValue, str5.length(), false)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                String str6 = (String) obj3;
                                if (str6 != null) {
                                    pair = new Pair(Integer.valueOf(intValue), str6);
                                } else if (intValue != i2) {
                                    intValue++;
                                }
                            }
                            if (pair == null) {
                            }
                        }
                        pair = null;
                        if (pair == null) {
                        }
                    }
                }
        }
    }
}
