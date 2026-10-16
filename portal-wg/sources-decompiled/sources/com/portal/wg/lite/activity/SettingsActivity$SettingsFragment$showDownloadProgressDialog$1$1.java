package com.portal.wg.lite.activity;

import android.content.Context;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.AlertDialog;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.portal.wg.lite.R;
import com.portal.wg.lite.activity.SettingsActivity;
import com.portal.wg.lite.util.UpdateProgress;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class SettingsActivity$SettingsFragment$showDownloadProgressDialog$1$1 implements FlowCollector {
    public final /* synthetic */ Context $ctx;
    public final /* synthetic */ AlertDialog $dialog;
    public final /* synthetic */ ProgressBar $progressBar;
    public final /* synthetic */ TextView $statusText;
    public final /* synthetic */ SettingsActivity.SettingsFragment this$0;

    public SettingsActivity$SettingsFragment$showDownloadProgressDialog$1$1(TextView textView, ProgressBar progressBar, SettingsActivity.SettingsFragment settingsFragment, AlertDialog alertDialog, Context context) {
        this.$statusText = textView;
        this.$progressBar = progressBar;
        this.this$0 = settingsFragment;
        this.$dialog = alertDialog;
        this.$ctx = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(UpdateProgress.State state, ContinuationImpl continuationImpl) {
        SettingsActivity$SettingsFragment$showDownloadProgressDialog$1$1$emit$1 settingsActivity$SettingsFragment$showDownloadProgressDialog$1$1$emit$1;
        int i;
        AlertDialog alertDialog;
        if (continuationImpl instanceof SettingsActivity$SettingsFragment$showDownloadProgressDialog$1$1$emit$1) {
            settingsActivity$SettingsFragment$showDownloadProgressDialog$1$1$emit$1 = (SettingsActivity$SettingsFragment$showDownloadProgressDialog$1$1$emit$1) continuationImpl;
            int i2 = settingsActivity$SettingsFragment$showDownloadProgressDialog$1$1$emit$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                settingsActivity$SettingsFragment$showDownloadProgressDialog$1$1$emit$1.label = i2 - Integer.MIN_VALUE;
                Object obj = settingsActivity$SettingsFragment$showDownloadProgressDialog$1$1$emit$1.result;
                i = settingsActivity$SettingsFragment$showDownloadProgressDialog$1$1$emit$1.label;
                UpdateProgress.State.Idle idle = UpdateProgress.State.Idle.INSTANCE;
                Unit unit = Unit.INSTANCE;
                alertDialog = this.$dialog;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (state instanceof UpdateProgress.State.Idle) {
                        return unit;
                    }
                    boolean z = state instanceof UpdateProgress.State.Downloading;
                    TextView textView = this.$statusText;
                    ProgressBar progressBar = this.$progressBar;
                    if (z) {
                        UpdateProgress.State.Downloading downloading = (UpdateProgress.State.Downloading) state;
                        int i3 = downloading.percent;
                        textView.setText(downloading.label);
                        if (i3 > 0) {
                            progressBar.setIndeterminate(false);
                            progressBar.setProgress(i3);
                            return unit;
                        }
                        progressBar.setIndeterminate(true);
                        return unit;
                    }
                    boolean z2 = state instanceof UpdateProgress.State.Installing;
                    SettingsActivity.SettingsFragment settingsFragment = this.this$0;
                    if (z2) {
                        progressBar.setIndeterminate(false);
                        progressBar.setProgress(100);
                        textView.setText(settingsFragment.getString(R.string.update_installing));
                        settingsActivity$SettingsFragment$showDownloadProgressDialog$1$1$emit$1.label = 1;
                        Object delay = AwaitKt.delay(800L, settingsActivity$SettingsFragment$showDownloadProgressDialog$1$1$emit$1);
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (delay == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (state instanceof UpdateProgress.State.Error) {
                            if (alertDialog.isShowing()) {
                                alertDialog.dismiss();
                            }
                            UpdateProgress._state.setValue(idle);
                            MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this.$ctx);
                            String string = settingsFragment.getString(R.string.update_check_failed);
                            AlertController.AlertParams alertParams = (AlertController.AlertParams) materialAlertDialogBuilder.P;
                            alertParams.mTitle = string;
                            alertParams.mMessage = ((UpdateProgress.State.Error) state).message;
                            alertParams.mPositiveButtonText = alertParams.mContext.getText(android.R.string.ok);
                            alertParams.mPositiveButtonListener = null;
                            materialAlertDialogBuilder.create().show();
                            return unit;
                        }
                        throw new RuntimeException();
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (alertDialog.isShowing()) {
                    alertDialog.dismiss();
                }
                UpdateProgress._state.setValue(idle);
                return unit;
            }
        }
        settingsActivity$SettingsFragment$showDownloadProgressDialog$1$1$emit$1 = new SettingsActivity$SettingsFragment$showDownloadProgressDialog$1$1$emit$1(this, continuationImpl);
        Object obj2 = settingsActivity$SettingsFragment$showDownloadProgressDialog$1$1$emit$1.result;
        i = settingsActivity$SettingsFragment$showDownloadProgressDialog$1$1$emit$1.label;
        UpdateProgress.State.Idle idle2 = UpdateProgress.State.Idle.INSTANCE;
        Unit unit2 = Unit.INSTANCE;
        alertDialog = this.$dialog;
        if (i != 0) {
        }
        if (alertDialog.isShowing()) {
        }
        UpdateProgress._state.setValue(idle2);
        return unit2;
    }
}
