package kotlin.text;

import java.util.regex.Matcher;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class Regex$findAll$2 extends FunctionReferenceImpl implements Function1 {
    public static final Regex$findAll$2 INSTANCE = new FunctionReferenceImpl(1, MatcherMatchResult.class, "next", "next()Lkotlin/text/MatchResult;", 0);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        MatcherMatchResult p0 = (MatcherMatchResult) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        String str = p0.input;
        Matcher matcher = p0.matcher;
        int end = matcher.end();
        if (matcher.end() == matcher.start()) {
            i = 1;
        } else {
            i = 0;
        }
        int i2 = end + i;
        if (i2 <= str.length()) {
            Matcher matcher2 = matcher.pattern().matcher(str);
            Intrinsics.checkNotNullExpressionValue(matcher2, "matcher(...)");
            return ResultKt.access$findNext(matcher2, i2, str);
        }
        return null;
    }
}
