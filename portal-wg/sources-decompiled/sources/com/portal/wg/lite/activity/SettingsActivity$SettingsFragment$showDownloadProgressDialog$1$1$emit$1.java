package com.portal.wg.lite.activity;

import com.portal.wg.lite.util.UpdateProgress;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class SettingsActivity$SettingsFragment$showDownloadProgressDialog$1$1$emit$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SettingsActivity$SettingsFragment$showDownloadProgressDialog$1$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsActivity$SettingsFragment$showDownloadProgressDialog$1$1$emit$1(SettingsActivity$SettingsFragment$showDownloadProgressDialog$1$1 settingsActivity$SettingsFragment$showDownloadProgressDialog$1$1, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = settingsActivity$SettingsFragment$showDownloadProgressDialog$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((UpdateProgress.State) null, (ContinuationImpl) this);
    }
}
