package com.portal.wg.lite.service;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$LongRef;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class UpdateDownloadService$download$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public int I$2;
    public long J$0;
    public FileOutputStream L$10;
    public byte[] L$11;
    public Ref$IntRef L$12;
    public File L$2;
    public HttpURLConnection L$3;
    public Ref$LongRef L$5;
    public Ref$LongRef L$6;
    public Closeable L$7;
    public InputStream L$8;
    public Closeable L$9;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UpdateDownloadService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateDownloadService$download$1(UpdateDownloadService updateDownloadService, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = updateDownloadService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return UpdateDownloadService.access$download(this.this$0, null, null, this);
    }
}
