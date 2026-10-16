package com.portal.wg.lite;

import com.portal.wg.lite.backend.AwgQuickBackend;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Application$determineBackend$1 extends ContinuationImpl {
    public AwgQuickBackend L$0;
    public AwgQuickBackend L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ Application this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Application$determineBackend$1(Application application, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = application;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return Application.access$determineBackend(this.this$0, this);
    }
}
