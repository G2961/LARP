package com.portal.wg.lite.config;

import com.portal.wg.lite.config.BadConfigException;
import java.util.function.Supplier;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class Peer$$ExternalSyntheticLambda0 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ CharSequence f$0;

    public /* synthetic */ Peer$$ExternalSyntheticLambda0(int i, CharSequence charSequence) {
        this.$r8$classId = i;
        this.f$0 = charSequence;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.$r8$classId) {
            case 0:
                return new BadConfigException(3, 1, BadConfigException.Reason.SYNTAX_ERROR, this.f$0, null);
            default:
                return new BadConfigException(2, 1, BadConfigException.Reason.SYNTAX_ERROR, this.f$0, null);
        }
    }
}
