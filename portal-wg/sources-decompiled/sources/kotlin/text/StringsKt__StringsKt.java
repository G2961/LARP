package kotlin.text;

import com.portal.wg.lite.Application$$ExternalSyntheticLambda1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class StringsKt__StringsKt extends StringsKt__StringNumberConversionsJVMKt {
    public static final int getLastIndex(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int indexOf(CharSequence charSequence, String string, int i, boolean z) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(string, i);
        }
        int length = charSequence.length();
        if (i < 0) {
            i = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        IntProgression intProgression = new IntProgression(i, length, 1);
        boolean z2 = charSequence instanceof String;
        int i2 = intProgression.step;
        int i3 = intProgression.last;
        int i4 = intProgression.first;
        if (z2 && (string instanceof String)) {
            if ((i2 <= 0 || i4 > i3) && (i2 >= 0 || i3 > i4)) {
                return -1;
            }
            int i5 = i4;
            while (true) {
                String str = string;
                boolean z3 = z;
                if (regionMatches(0, i5, string.length(), str, (String) charSequence, z3)) {
                    return i5;
                }
                if (i5 == i3) {
                    return -1;
                }
                i5 += i2;
                string = str;
                z = z3;
            }
        } else {
            if ((i2 <= 0 || i4 > i3) && (i2 >= 0 || i3 > i4)) {
                return -1;
            }
            while (!regionMatchesImpl(string, charSequence, i4, string.length(), z)) {
                if (i4 == i3) {
                    return -1;
                }
                i4 += i2;
            }
            return i4;
        }
    }

    public static /* synthetic */ int indexOf$default(CharSequence charSequence, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return indexOf(charSequence, str, i, false);
    }

    public static int lastIndexOf$default(CharSequence charSequence, char c) {
        int lastIndex = getLastIndex(charSequence);
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (!(charSequence instanceof String)) {
            char[] cArr = {c};
            if (charSequence instanceof String) {
                int length = cArr.length;
                if (length != 0) {
                    if (length == 1) {
                        return ((String) charSequence).lastIndexOf(cArr[0], lastIndex);
                    }
                    throw new IllegalArgumentException("Array has more than one element.");
                }
                throw new NoSuchElementException("Array is empty.");
            }
            int lastIndex2 = getLastIndex(charSequence);
            if (lastIndex > lastIndex2) {
                lastIndex = lastIndex2;
            }
            while (-1 < lastIndex) {
                if (ResultKt.equals(cArr[0], charSequence.charAt(lastIndex), false)) {
                    return lastIndex;
                }
                lastIndex--;
            }
            return -1;
        }
        return ((String) charSequence).lastIndexOf(c, lastIndex);
    }

    public static final boolean regionMatches(int i, int i2, int i3, String str, String other, boolean z) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (!z) {
            return str.regionMatches(i, other, i2, i3);
        }
        return str.regionMatches(z, i, other, i2, i3);
    }

    public static final boolean regionMatchesImpl(CharSequence charSequence, CharSequence other, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (i >= 0 && charSequence.length() - i2 >= 0 && i <= other.length() - i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                if (ResultKt.equals(charSequence.charAt(i3), other.charAt(i + i3), z)) {
                }
            }
            return true;
        }
        return false;
    }

    public static List split$default(String str, String[] strArr) {
        if (strArr.length == 1) {
            String str2 = strArr[0];
            if (str2.length() != 0) {
                int indexOf = indexOf(str, str2, 0, false);
                if (indexOf != -1) {
                    ArrayList arrayList = new ArrayList(10);
                    int i = 0;
                    do {
                        arrayList.add(str.subSequence(i, indexOf).toString());
                        i = str2.length() + indexOf;
                        indexOf = indexOf(str, str2, i, false);
                    } while (indexOf != -1);
                    arrayList.add(str.subSequence(i, str.length()).toString());
                    return arrayList;
                }
                return ResultKt.listOf(str.toString());
            }
        }
        List asList = Arrays.asList(strArr);
        Intrinsics.checkNotNullExpressionValue(asList, "asList(...)");
        SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1 sequencesKt___SequencesKt$asIterable$$inlined$Iterable$1 = new SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1(new DelimitedRangesSequence(str, new Application$$ExternalSyntheticLambda1(1, asList)));
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sequencesKt___SequencesKt$asIterable$$inlined$Iterable$1));
        Iterator it = sequencesKt___SequencesKt$asIterable$$inlined$Iterable$1.iterator();
        while (true) {
            DelimitedRangesSequence$iterator$1 delimitedRangesSequence$iterator$1 = (DelimitedRangesSequence$iterator$1) it;
            if (delimitedRangesSequence$iterator$1.hasNext()) {
                IntRange range = (IntRange) delimitedRangesSequence$iterator$1.next();
                Intrinsics.checkNotNullParameter(range, "range");
                arrayList2.add(str.subSequence(range.first, range.last + 1).toString());
            } else {
                return arrayList2;
            }
        }
    }

    public static boolean startsWith(String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (!z) {
            return str.startsWith(str2);
        }
        return regionMatches(0, 0, str2.length(), str, str2, z);
    }

    public static String substringAfterLast$default(String str) {
        int i;
        if ((6 & 2) != 0) {
            i = getLastIndex(str);
        } else {
            i = 0;
        }
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter("/", "string");
        int lastIndexOf = str.lastIndexOf("/", i);
        if (lastIndexOf == -1) {
            return str;
        }
        String substring = str.substring(1 + lastIndexOf, str.length());
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    public static Integer toIntOrNull(String str) {
        boolean z;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length();
        if (length != 0) {
            int i3 = 0;
            char charAt = str.charAt(0);
            int i4 = -2147483647;
            if (charAt < '0') {
                i = 1;
                if (length != 1) {
                    if (charAt != '+') {
                        if (charAt == '-') {
                            i4 = Integer.MIN_VALUE;
                            z = true;
                        } else {
                            return null;
                        }
                    } else {
                        z = false;
                    }
                } else {
                    return null;
                }
            } else {
                z = false;
                i = 0;
            }
            int i5 = -59652323;
            while (i < length) {
                int digit = Character.digit((int) str.charAt(i), 10);
                if (digit >= 0) {
                    if ((i3 < i5 && (i5 != -59652323 || i3 < (i5 = i4 / 10))) || (i2 = i3 * 10) < i4 + digit) {
                        return null;
                    }
                    i3 = i2 - digit;
                    i++;
                } else {
                    return null;
                }
            }
            if (z) {
                return Integer.valueOf(i3);
            }
            return Integer.valueOf(-i3);
        }
        return null;
    }

    public static CharSequence trim(String str) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length() - 1;
        int i2 = 0;
        boolean z2 = false;
        while (i2 <= length) {
            if (!z2) {
                i = i2;
            } else {
                i = length;
            }
            char charAt = str.charAt(i);
            if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                z = false;
            } else {
                z = true;
            }
            if (!z2) {
                if (!z) {
                    z2 = true;
                } else {
                    i2++;
                }
            } else {
                if (!z) {
                    break;
                }
                length--;
            }
        }
        return str.subSequence(i2, length + 1);
    }
}
