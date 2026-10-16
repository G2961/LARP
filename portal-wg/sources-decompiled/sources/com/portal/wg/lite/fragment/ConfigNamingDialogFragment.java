package com.portal.wg.lite.fragment;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Window;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.journeyapps.barcodescanner.CaptureManager$$ExternalSyntheticLambda2;
import com.portal.wg.lite.R;
import com.portal.wg.lite.config.BadConfigException;
import com.portal.wg.lite.config.Config;
import com.portal.wg.lite.databinding.ConfigNamingDialogFragmentBinding;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ConfigNamingDialogFragment extends DialogFragment {
    public ConfigNamingDialogFragmentBinding binding;
    public Config config;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String string = requireArguments().getString("config_text");
        Intrinsics.checkNotNull(string);
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        byte[] bytes = string.getBytes(UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        try {
            this.config = Config.parse(new ByteArrayInputStream(bytes));
        } catch (Throwable th) {
            if (!(th instanceof BadConfigException) && !(th instanceof IOException)) {
                throw th;
            }
            throw new IllegalArgumentException("Invalid config passed to ConfigNamingDialogFragment", th);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog() {
        AppCompatActivity requireActivity = requireActivity();
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(requireActivity);
        AlertController.AlertParams alertParams = (AlertController.AlertParams) materialAlertDialogBuilder.P;
        alertParams.mTitle = alertParams.mContext.getText(R.string.import_from_qr_code);
        LayoutInflater layoutInflater = requireActivity.getLayoutInflater();
        int i = ConfigNamingDialogFragmentBinding.$r8$clinit;
        ConfigNamingDialogFragmentBinding configNamingDialogFragmentBinding = (ConfigNamingDialogFragmentBinding) DataBindingUtil.inflate(R.layout.config_naming_dialog_fragment, layoutInflater, null);
        this.binding = configNamingDialogFragmentBinding;
        if (configNamingDialogFragmentBinding != null) {
            configNamingDialogFragmentBinding.executePendingBindings();
            alertParams.mView = configNamingDialogFragmentBinding.mRoot;
        }
        CaptureManager$$ExternalSyntheticLambda2 captureManager$$ExternalSyntheticLambda2 = new CaptureManager$$ExternalSyntheticLambda2(1, this);
        alertParams.mPositiveButtonText = alertParams.mContext.getText(R.string.create_tunnel);
        alertParams.mPositiveButtonListener = captureManager$$ExternalSyntheticLambda2;
        CaptureManager$$ExternalSyntheticLambda2 captureManager$$ExternalSyntheticLambda22 = new CaptureManager$$ExternalSyntheticLambda2(2, this);
        alertParams.mNegativeButtonText = alertParams.mContext.getText(R.string.cancel);
        alertParams.mNegativeButtonListener = captureManager$$ExternalSyntheticLambda22;
        AlertDialog create = materialAlertDialogBuilder.create();
        Window window = create.getWindow();
        if (window != null) {
            window.setSoftInputMode(5);
        }
        return create;
    }
}
