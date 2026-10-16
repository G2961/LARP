package com.portal.wg.lite.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Locale;
import java.util.regex.Matcher;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.GeneratorSequence;
import kotlin.sequences.GeneratorSequence$iterator$1;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.Regex$$ExternalSyntheticLambda0;
import kotlin.text.Regex$findAll$2;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelComparator implements Comparator {
    public static final TunnelComparator INSTANCE = new Object();

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class NaturalSortString {
        public static final Regex NATURAL_SORT_DIGIT_FINDER = new Regex("\\d+|\\D+");
        public static final Regex WHITESPACE_FINDER = new Regex("\\s");
        public final ArrayList tokens;

        /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
        /* loaded from: classes.dex */
        public final class NaturalSortToken implements Comparable {
            public final Integer maybeNumber;
            public final String maybeString;

            public NaturalSortToken(Integer num, String str) {
                this.maybeString = str;
                this.maybeNumber = num;
            }

            @Override // java.lang.Comparable
            public final int compareTo(NaturalSortToken other) {
                Intrinsics.checkNotNullParameter(other, "other");
                Integer num = other.maybeNumber;
                String str = other.maybeString;
                String str2 = this.maybeString;
                if (str2 != null) {
                    if (str == null || str2.compareTo(str) > 0) {
                        return 1;
                    }
                    return str2.compareTo(str) < 0 ? -1 : 0;
                }
                if (str == null) {
                    Integer num2 = this.maybeNumber;
                    Intrinsics.checkNotNull(num2);
                    int intValue = num2.intValue();
                    Intrinsics.checkNotNull(num);
                    if (intValue >= num.intValue()) {
                        return num2.intValue() > num.intValue() ? 1 : 0;
                    }
                }
                return -1;
            }
        }

        public NaturalSortString(String originalString) {
            Collection collection;
            Intrinsics.checkNotNullParameter(originalString, "originalString");
            this.tokens = new ArrayList();
            Regex regex = WHITESPACE_FINDER;
            regex.getClass();
            Matcher matcher = regex.nativePattern.matcher(originalString);
            if (!matcher.find()) {
                collection = ResultKt.listOf(originalString.toString());
            } else {
                ArrayList arrayList = new ArrayList(10);
                int i = 0;
                do {
                    arrayList.add(originalString.subSequence(i, matcher.start()).toString());
                    i = matcher.end();
                } while (matcher.find());
                arrayList.add(originalString.subSequence(i, originalString.length()).toString());
                collection = arrayList;
            }
            String lowerCase = CollectionsKt.joinToString$default(collection, " ", null, null, null, 62).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Regex regex2 = NATURAL_SORT_DIGIT_FINDER;
            regex2.getClass();
            if (lowerCase.length() >= 0) {
                Regex$$ExternalSyntheticLambda0 regex$$ExternalSyntheticLambda0 = new Regex$$ExternalSyntheticLambda0(regex2, lowerCase);
                Regex$findAll$2 regex$findAll$2 = Regex$findAll$2.INSTANCE;
                GeneratorSequence$iterator$1 generatorSequence$iterator$1 = new GeneratorSequence$iterator$1(new GeneratorSequence(regex$$ExternalSyntheticLambda0));
                while (generatorSequence$iterator$1.hasNext()) {
                    Matcher matcher2 = ((MatcherMatchResult) generatorSequence$iterator$1.next()).matcher;
                    try {
                        String group = matcher2.group();
                        Intrinsics.checkNotNullExpressionValue(group, "group(...)");
                        this.tokens.add(new NaturalSortToken(Integer.valueOf(Integer.parseInt(group)), null));
                    } catch (NumberFormatException unused) {
                        ArrayList arrayList2 = this.tokens;
                        String group2 = matcher2.group();
                        Intrinsics.checkNotNullExpressionValue(group2, "group(...)");
                        arrayList2.add(new NaturalSortToken(null, group2));
                    }
                }
                return;
            }
            throw new IndexOutOfBoundsException("Start index out of bounds: 0, input length: " + lowerCase.length());
        }
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String a = (String) obj;
        String b = (String) obj2;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (a.equals(b)) {
            return 0;
        }
        NaturalSortString naturalSortString = new NaturalSortString(a);
        ArrayList arrayList = new NaturalSortString(b).tokens;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList2 = naturalSortString.tokens;
            if (i == arrayList2.size()) {
                return -1;
            }
            int compareTo = ((NaturalSortString.NaturalSortToken) arrayList2.get(i)).compareTo((NaturalSortString.NaturalSortToken) arrayList.get(i));
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return 1;
    }
}
