package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class DelimitedRangesSequence$iterator$1 implements Iterator, KMappedMarker {
    public int currentStartIndex;
    public IntRange nextItem;
    public int nextSearchIndex;
    public int nextState = -1;
    public final /* synthetic */ DelimitedRangesSequence this$0;

    public DelimitedRangesSequence$iterator$1(DelimitedRangesSequence delimitedRangesSequence) {
        this.this$0 = delimitedRangesSequence;
        int coerceIn = ResultKt.coerceIn(0, delimitedRangesSequence.input.length());
        this.currentStartIndex = coerceIn;
        this.nextSearchIndex = coerceIn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [kotlin.ranges.IntProgression, kotlin.ranges.IntRange] */
    /* JADX WARN: Type inference failed for: r0v8, types: [kotlin.ranges.IntProgression, kotlin.ranges.IntRange] */
    public final void calcNext$1() {
        IntRange intProgression;
        DelimitedRangesSequence delimitedRangesSequence = this.this$0;
        String str = delimitedRangesSequence.input;
        int i = this.nextSearchIndex;
        int i2 = 0;
        if (i < 0) {
            this.nextState = 0;
            this.nextItem = null;
            return;
        }
        if (i > str.length()) {
            this.nextItem = new IntProgression(this.currentStartIndex, StringsKt__StringsKt.getLastIndex(str), 1);
            this.nextSearchIndex = -1;
        } else {
            Pair pair = (Pair) delimitedRangesSequence.getNextMatch.invoke(str, Integer.valueOf(this.nextSearchIndex));
            if (pair == null) {
                this.nextItem = new IntProgression(this.currentStartIndex, StringsKt__StringsKt.getLastIndex(str), 1);
                this.nextSearchIndex = -1;
            } else {
                int intValue = ((Number) pair.first).intValue();
                int intValue2 = ((Number) pair.second).intValue();
                int i3 = this.currentStartIndex;
                if (intValue <= Integer.MIN_VALUE) {
                    intProgression = IntRange.EMPTY;
                } else {
                    intProgression = new IntProgression(i3, intValue - 1, 1);
                }
                this.nextItem = intProgression;
                int i4 = intValue + intValue2;
                this.currentStartIndex = i4;
                if (intValue2 == 0) {
                    i2 = 1;
                }
                this.nextSearchIndex = i4 + i2;
            }
        }
        this.nextState = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.nextState == -1) {
            calcNext$1();
        }
        if (this.nextState == 1) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.nextState == -1) {
            calcNext$1();
        }
        if (this.nextState != 0) {
            IntRange intRange = this.nextItem;
            Intrinsics.checkNotNull(intRange, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.nextItem = null;
            this.nextState = -1;
            return intRange;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
