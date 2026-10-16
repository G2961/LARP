package com.portal.wg.lite.util;

import com.portal.wg.lite.util.UserKnobs$special$$inlined$map$1;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class UserKnobs$special$$inlined$map$9$2$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UserKnobs$special$$inlined$map$1.AnonymousClass2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserKnobs$special$$inlined$map$9$2$1(UserKnobs$special$$inlined$map$1.AnonymousClass2 anonymousClass2, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = anonymousClass2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
