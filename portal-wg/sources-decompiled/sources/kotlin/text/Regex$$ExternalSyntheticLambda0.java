package kotlin.text;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class Regex$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ Regex f$0;
    public final /* synthetic */ String f$1;

    public /* synthetic */ Regex$$ExternalSyntheticLambda0(Regex regex, String str) {
        this.f$0 = regex;
        this.f$1 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Pattern pattern = this.f$0.nativePattern;
        String str = this.f$1;
        Matcher matcher = pattern.matcher(str);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        return ResultKt.access$findNext(matcher, 0, str);
    }
}
