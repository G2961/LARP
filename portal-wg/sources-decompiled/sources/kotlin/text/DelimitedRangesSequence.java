package kotlin.text;

import com.portal.wg.lite.Application$$ExternalSyntheticLambda1;
import java.util.Iterator;
import kotlin.sequences.Sequence;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class DelimitedRangesSequence implements Sequence {
    public final Application$$ExternalSyntheticLambda1 getNextMatch;
    public final String input;

    public DelimitedRangesSequence(String str, Application$$ExternalSyntheticLambda1 application$$ExternalSyntheticLambda1) {
        this.input = str;
        this.getNextMatch = application$$ExternalSyntheticLambda1;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return new DelimitedRangesSequence$iterator$1(this);
    }
}
