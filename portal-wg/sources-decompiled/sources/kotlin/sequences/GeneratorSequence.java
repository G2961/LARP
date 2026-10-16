package kotlin.sequences;

import java.util.Iterator;
import kotlin.text.Regex$$ExternalSyntheticLambda0;
import kotlin.text.Regex$findAll$2;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class GeneratorSequence implements Sequence {
    public final /* synthetic */ int $r8$classId = 1;
    public final Object getInitialValue;

    public GeneratorSequence(Iterator it) {
        this.getInitialValue = it;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        switch (this.$r8$classId) {
            case 0:
                return new GeneratorSequence$iterator$1(this);
            default:
                return (Iterator) this.getInitialValue;
        }
    }

    public GeneratorSequence(Regex$$ExternalSyntheticLambda0 regex$$ExternalSyntheticLambda0) {
        Regex$findAll$2 regex$findAll$2 = Regex$findAll$2.INSTANCE;
        this.getInitialValue = regex$$ExternalSyntheticLambda0;
    }
}
